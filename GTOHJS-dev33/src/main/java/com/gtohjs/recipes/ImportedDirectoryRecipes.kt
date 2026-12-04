package com.gtohjs.recipes

import com.gregtechceu.gtceu.api.recipe.GTRecipeDefinition
import com.gtohjs.api.GTRecipeBatchSource
import com.gtolib.api.recipe.RecipeBuilder
import com.gtolib.api.recipe.RecipeType
import net.minecraft.resources.ResourceLocation

/** Imported-directory recipes with material entries and universal circuit tags preserved. */
object ImportedDirectoryRecipes : GTRecipeBatchSource {
    override fun begin() =
        ImportedRecipeDirectoryRegistration.beginInjectedRegistration()

    override fun recipeCount(): Int =
        ImportedRecipeDirectoryRegistration.recipeCount()

    override fun rawId(index: Int): ResourceLocation =
        ImportedRecipeDirectoryRegistration.rawId(index)

    override fun recipeType(index: Int): RecipeType =
        ImportedRecipeDirectoryRegistration.recipeType(index)

    override fun configure(builder: RecipeBuilder, index: Int) =
        ImportedRecipeDirectoryRegistration.configure(builder, index)

    override fun accept(definition: GTRecipeDefinition, index: Int) =
        ImportedRecipeDirectoryRegistration.accept(definition, index)

    override fun complete() =
        ImportedRecipeDirectoryRegistration.completeInjectedRegistration()

    override fun validateFinalized() =
        ImportedRecipeDirectoryRegistration.validateFinalized()
}
