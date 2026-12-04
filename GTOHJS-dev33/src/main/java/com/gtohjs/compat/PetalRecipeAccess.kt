package com.gtohjs.compat

import com.gregtechceu.gtceu.api.recipe.GTRecipeType
import com.gregtechceu.gtceu.api.recipe.category.GTRecipeCategory
import net.minecraft.world.item.crafting.Ingredient
import net.minecraft.world.item.crafting.Recipe

import java.lang.reflect.InvocationTargetException
import java.lang.reflect.Method

/** Resolves Botania and GTCEu methods whose return types are absent from the addon's compile classpath. */
object PetalRecipeAccess {
    private val reagentGetters = getters("getReagent")
    private val categoryGetters = getters("getCategoryMap")

    private fun getters(name: String) = object : ClassValue<Method>() {
        override fun computeValue(type: Class<*>): Method {
            try {
                return type.getMethod(name)
            } catch (error: NoSuchMethodException) {
                throw IllegalStateException("Missing $name on ${type.name}", error)
            }
        }
    }

    @JvmStatic
    fun removeCategory(type: GTRecipeType, category: GTRecipeCategory?) {
        try {
            val categories = categoryGetters.get(type.javaClass).invoke(type) as? MutableMap<*, *>
                ?: throw IllegalStateException("GT recipe category map has an unexpected type")
            categories.remove(category)
        } catch (error: InvocationTargetException) {
            val cause = error.cause
            if (cause is Error) throw cause
            throw IllegalStateException("Unable to reset the petal-apothecary category", cause)
        } catch (error: ReflectiveOperationException) {
            throw IllegalStateException("Unable to access the GT recipe category map", error)
        }
    }

    @JvmStatic
    fun getReagent(recipe: Recipe<*>): Ingredient {
        val id = recipe.id
        try {
            val method = reagentGetters.get(recipe.javaClass)
            check(method.parameterCount == 0 && Ingredient::class.java.isAssignableFrom(method.returnType)) {
                "Invalid getReagent signature on ${recipe.javaClass.name}"
            }
            val reagent = method.invoke(recipe) as? Ingredient
            check(reagent != null && !reagent.isEmpty) { "Empty petal-apothecary reagent: $id" }
            return reagent
        } catch (error: InvocationTargetException) {
            val cause = error.cause
            if (cause is Error) throw cause
            throw IllegalStateException("getReagent failed for $id", cause)
        } catch (error: ReflectiveOperationException) {
            throw IllegalStateException("Recipe does not expose public getReagent(): $id", error)
        }
    }
}
