package com.gtohjs.recipes

import com.gregtechceu.gtceu.api.recipe.GTRecipeDefinition
import com.gtohjs.api.GTRecipeBatchSource
import com.gtolib.api.recipe.RecipeBuilder
import com.gtolib.api.recipe.RecipeType
import net.minecraft.resources.ResourceLocation

/** Recipe-editor chemical drafts migrated from CoreMod-specific ASM builders. */
object ImportedChemicalRecipes : GTRecipeBatchSource {
    override fun begin() =
        ImportedChemicalReactorRecipeRegistration.beginInjectedRegistration()

    override fun recipeCount(): Int =
        ImportedChemicalReactorRecipeRegistration.recipeCount()

    override fun rawId(index: Int): ResourceLocation =
        ImportedChemicalReactorRecipeRegistration.rawId(index)

    override fun recipeType(index: Int): RecipeType =
        ImportedChemicalReactorRecipeRegistration.recipeType(index)

    override fun configure(builder: RecipeBuilder, index: Int) =
        ImportedChemicalReactorRecipeRegistration.configure(builder, index)

    override fun accept(definition: GTRecipeDefinition, index: Int) =
        ImportedChemicalReactorRecipeRegistration.accept(definition, index)

    override fun complete() =
        ImportedChemicalReactorRecipeRegistration.completeInjectedRegistration()

    override fun validateFinalized() =
        ImportedChemicalReactorRecipeRegistration.validateFinalized()
}
