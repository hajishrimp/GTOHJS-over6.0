package com.gtohjs.compat

import com.google.common.collect.ImmutableSet
import com.gregtechceu.gtceu.api.recipe.GTRecipeDefinition

import java.lang.reflect.Constructor
import java.lang.reflect.InvocationTargetException
import java.util.Collections
import java.util.IdentityHashMap
import java.util.function.Function

/** Client-side adapter for the GTOCore 0.5.6-beta prebuilt recipe displays. */
object GtoClientRecipeCache {
    private val lastInjected = Collections.newSetFromMap(IdentityHashMap<Any?, Boolean>())

    @JvmStatic
    @Synchronized
    @Throws(ReflectiveOperationException::class)
    fun replacePetalRecipes(recipes: List<@JvmSuppressWildcards GTRecipeDefinition>): Int {
        val cacheOwner = Class.forName("com.gtocore.common.data.GTORecipes")
        val cacheField = cacheOwner.getField("EMI_RECIPES")
        val currentEntries = cacheField.get(null) as? Iterable<*>
            ?: throw IllegalStateException("GTOCore client recipe cache is not initialized")

        val merged = LinkedHashSet<Any?>()
        for (entry in currentEntries) {
            if (entry !in lastInjected) merged.add(entry)
        }

        val category = resolveClientCategory(recipes[0])
        val displayConstructor = resolveDisplayConstructor(category)
        val injectedEntries = Collections.newSetFromMap(IdentityHashMap<Any?, Boolean>())
        for (recipe in recipes) {
            val display = try {
                displayConstructor.newInstance(recipe, category)
            } catch (error: InvocationTargetException) {
                val cause = error.cause
                if (cause is Error) throw cause
                throw error
            }
            merged.add(display)
            injectedEntries.add(display)
        }

        cacheField.set(null, ImmutableSet.copyOf(merged))
        lastInjected.clear()
        lastInjected.addAll(injectedEntries)
        return injectedEntries.size
    }

    private fun resolveClientCategory(recipe: GTRecipeDefinition): Any {
        val categoryClass = Class.forName("com.gregtechceu.gtceu.integration.emi.recipe.GTRecipeEMICategory")
        val rawFactory = categoryClass.getField("CATEGORIES").get(null)
        @Suppress("UNCHECKED_CAST")
        val factory = rawFactory as? Function<Any?, Any?>
            ?: throw IllegalStateException("GT client category factory has an unexpected type")
        return factory.apply(recipe.recipeType.category)
            ?: throw IllegalStateException("GT client category factory returned null")
    }

    private fun resolveDisplayConstructor(category: Any): Constructor<*> {
        val displayClass = Class.forName("com.gtocore.integration.emi.GTEMIRecipe")
        for (constructor in displayClass.constructors) {
            val parameters = constructor.parameterTypes
            if (parameters.size == 2 && parameters[0] == GTRecipeDefinition::class.java &&
                parameters[1].isInstance(category)
            ) {
                return constructor
            }
        }
        throw NoSuchMethodException("GTOCore GTEMIRecipe(GTRecipeDefinition, category)")
    }
}
