package com.gtohjs.api

import com.gtohjs.GTOHJS
import net.minecraftforge.fml.ModList

import java.io.IOException
import java.lang.reflect.InvocationTargetException
import java.lang.reflect.Modifier
import java.net.URISyntaxException
import java.net.URL
import java.nio.file.FileSystemNotFoundException
import java.nio.file.Files
import java.nio.file.Path
import java.nio.file.Paths
import java.util.TreeSet
import java.util.jar.JarFile

/** Discovers direct recipe providers from Java and Kotlin outputs or the packaged mod. */
internal object RecipeSourceDiscovery {
    const val PACKAGE_NAME = "com.gtohjs.recipes"
    private val packagePath = PACKAGE_NAME.replace('.', '/')

    @JvmStatic
    fun <T> discover(sourceType: Class<T>): List<T> {
        val loader = RecipeSourceDiscovery::class.java.classLoader
        val sources = ArrayList<T>()
        for (className in classNames()) {
            try {
                val candidate = Class.forName(className, false, loader)
                if (!sourceType.isAssignableFrom(candidate) || candidate.isInterface) {
                    continue
                }
                sources.add(instantiate(candidate.asSubclass(sourceType)))
            } catch (error: ReflectiveOperationException) {
                val cause = (error as? InvocationTargetException)?.cause
                if (cause is Error) throw cause
                throw IllegalStateException("Invalid ${sourceType.simpleName} class $className", error)
            }
        }
        return java.util.List.copyOf(sources)
    }

    @JvmStatic
    @Throws(ReflectiveOperationException::class)
    fun <T> instantiate(provider: Class<out T>): T {
        try {
            return provider.getConstructor().newInstance()
        } catch (missingConstructor: NoSuchMethodException) {
            val singleton = provider.getField("INSTANCE")
            val modifiers = singleton.modifiers
            if (singleton.type != provider || singleton.declaringClass != provider ||
                !Modifier.isStatic(modifiers) || !Modifier.isFinal(modifiers)
            ) {
                throw missingConstructor
            }
            val instance = singleton.get(null)
                ?: throw InstantiationException("Null recipe singleton: ${provider.name}")
            return provider.cast(instance)
        }
    }

    private fun classNames(): List<String> {
        try {
            val location = codeLocation(RecipeSourceDiscovery::class.java)
            val root = toPath(location)
            val names = TreeSet<String>()
            if (root != null && location?.protocol == "file" && Files.isRegularFile(root)) {
                scanJar(root, names)
            } else {
                // Keep one anchor in each of the compiler output directories.
                scanClassDirectories(names, GTRecipeBatchSource::class.java, RecipeSourceDiscovery::class.java)
                if (names.isEmpty()) {
                    val modFile = ModList.get()?.getModFileById(GTOHJS.MOD_ID)
                        ?: throw IllegalStateException("No class output or Forge mod file for GTOHJS recipe discovery")
                    scanDirectory(modFile.file.findResource(packagePath), names)
                }
            }
            check(names.isNotEmpty()) { "No classes in recipe package $PACKAGE_NAME" }
            return java.util.List.copyOf(names)
        } catch (error: IOException) {
            throw IllegalStateException("Unable to discover recipe source classes", error)
        } catch (error: URISyntaxException) {
            throw IllegalStateException("Unable to discover recipe source classes", error)
        }
    }

    @JvmStatic
    @Throws(IOException::class, URISyntaxException::class)
    fun scanClassDirectories(names: MutableCollection<String>, vararg anchors: Class<*>) {
        for (anchor in anchors) {
            val directory = toPath(codeLocation(anchor))?.resolve(packagePath) ?: continue
            if (Files.isDirectory(directory)) scanDirectory(directory, names)
        }
    }

    private fun codeLocation(anchor: Class<*>): URL? = anchor.protectionDomain.codeSource?.location

    private fun scanJar(root: Path, names: MutableCollection<String>) {
        val prefix = "$packagePath/"
        JarFile(root.toFile()).use { jar ->
            jar.stream().map { it.name }
                .filter { it.startsWith(prefix) }
                .map { it.substring(prefix.length) }
                .filter { '/' !in it && isTopLevelClass(it) }
                .map(::binaryName)
                .forEach(names::add)
        }
    }

    private fun toPath(location: URL?): Path? {
        if (location == null) return null
        return try {
            Paths.get(location.toURI())
        } catch (_: FileSystemNotFoundException) {
            null
        }
    }

    @JvmStatic
    @Throws(IOException::class)
    fun scanDirectory(directory: Path?, names: MutableCollection<String>) {
        check(directory != null && Files.isDirectory(directory)) {
            "Missing GTOHJS recipe source directory $packagePath; resolved path: $directory"
        }
        Files.list(directory).use { files ->
            files.map { it.fileName.toString() }
                .filter(::isTopLevelClass)
                .map(::binaryName)
                .forEach(names::add)
        }
    }

    private fun isTopLevelClass(name: String): Boolean = name.endsWith(".class") && '$' !in name

    private fun binaryName(fileName: String): String = "$PACKAGE_NAME.${fileName.removeSuffix(".class")}"
}
