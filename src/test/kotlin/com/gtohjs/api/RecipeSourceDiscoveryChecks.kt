package com.gtohjs.api

import com.gtohjs.recipes.DiscoveryJavaFixture
import com.gtohjs.recipes.DiscoveryObjectFixture
import java.lang.reflect.InvocationTargetException
import java.nio.file.Path

internal object RecipeSourceDiscoveryChecks {
    fun run() {
        val root = Path.of(javaClass.protectionDomain.codeSource.location.toURI())
        val fixturePackage = root.resolve("com/gtohjs/api")
        val discovered = ArrayList<String>()
        RecipeSourceDiscovery.scanDirectory(fixturePackage, discovered)
        check("com.gtohjs.recipes.RecipeSourceDiscoveryChecks" in discovered && discovered.none { '$' in it }) {
            "Recipe discovery failed to select top-level classes: $discovered"
        }
        verifyMissingDirectory(null)
        verifyMissingDirectory(fixturePackage.resolve("missing-package"))
        verifyMixedOutputs()
    }

    private fun verifyMissingDirectory(directory: Path?) {
        try {
            RecipeSourceDiscovery.scanDirectory(directory, ArrayList())
            throw AssertionError("Discovery accepted a missing recipe directory")
        } catch (error: IllegalStateException) {
            if (!error.message.orEmpty().contains("Missing GTOHJS recipe source directory")) throw error
        }
    }

    private fun verifyMixedOutputs() {
        val names = sortedSetOf<String>()
        RecipeSourceDiscovery.scanClassDirectories(names, DiscoveryJavaFixture::class.java, DiscoveryObjectFixture::class.java)
        val fixtures = setOf(DiscoveryJavaFixture::class.java.name, DiscoveryObjectFixture::class.java.name)
        check(names.containsAll(fixtures) && names.none { '$' in it }) {
            "Mixed recipe class discovery failed: $names"
        }

        check(RecipeSourceDiscovery.instantiate(DiscoveryObjectFixture::class.java) === DiscoveryObjectFixture) {
            "Discovery did not reuse the Kotlin object"
        }
        check(RecipeSourceDiscovery.instantiate(DiscoveryJavaFixture::class.java).javaClass == DiscoveryJavaFixture::class.java) {
            "Discovery did not construct the Java provider"
        }
        try {
            RecipeSourceDiscovery.instantiate(RejectingConstructor::class.java)
            throw AssertionError("Discovery hid a provider's failing constructor")
        } catch (error: InvocationTargetException) {
            if (error.cause !is IllegalStateException) throw error
        }
        try {
            RecipeSourceDiscovery.instantiate(InvalidSingleton::class.java)
            throw AssertionError("Discovery accepted a mutable INSTANCE field")
        } catch (_: NoSuchMethodException) {
            // Only a public, static, final INSTANCE of the provider's own type is accepted.
        }
    }

    class RejectingConstructor {
        init {
            throw IllegalStateException("fixture failure")
        }
    }

    class InvalidSingleton private constructor() {
        companion object {
            @JvmField
            var INSTANCE = InvalidSingleton()
        }
    }

    // Its generated class file must not be discovered.
    private class NestedFixture
}
