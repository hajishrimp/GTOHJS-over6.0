package com.gtohjs.recipes

import com.gregtechceu.gtceu.api.recipe.GTRecipeDefinition
import com.gtohjs.api.GTRecipeBatchSource
import com.gtolib.api.recipe.RecipeBuilder
import com.gtolib.api.recipe.RecipeType
import net.minecraft.resources.ResourceLocation

/** One-stop rare-earth recipe parameters, including all GTO oxide outputs. */
object OneStopRareEarthRecipes : GTRecipeBatchSource {
    override fun begin() =
        OneStopRareEarthRecipeRegistration.beginInjectedRegistration()

    override fun recipeCount(): Int =
        OneStopRareEarthRecipeRegistration.recipeCount()

    override fun rawId(index: Int): ResourceLocation =
        OneStopRareEarthRecipeRegistration.rawId(index)

    override fun recipeType(index: Int): RecipeType =
        OneStopRareEarthRecipeRegistration.recipeType(index)

    override fun configure(builder: RecipeBuilder, index: Int) =
        OneStopRareEarthRecipeRegistration.configure(builder, index)

    override fun accept(definition: GTRecipeDefinition, index: Int) =
        OneStopRareEarthRecipeRegistration.accept(definition, index)

    override fun complete() =
        OneStopRareEarthRecipeRegistration.completeInjectedRegistration()

    override fun validateFinalized() =
        OneStopRareEarthRecipeRegistration.validateFinalized()
}
