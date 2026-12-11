package com.gtohjs.recipes

import com.gregtechceu.gtceu.api.recipe.GTRecipeDefinition
import com.gtohjs.api.GTRecipeBatchSource
import com.gtohjs.bootstrap.FragmentWorldCollectionRecipeTypeRegistration
import com.gtolib.api.recipe.RecipeBuilder
import com.gtolib.api.recipe.RecipeType
import net.minecraft.resources.ResourceLocation

/** Complete fragment-world family, including chance, circuits, fluids, and dimension constraints. */
object FragmentWorldRecipes : GTRecipeBatchSource {
    override fun begin() =
        FragmentWorldCollectionRecipeRegistration.beginInjectedRegistration()

    override fun recipeCount(): Int =
        FragmentWorldCollectionRecipeRegistration.recipeCount()

    override fun rawId(index: Int): ResourceLocation =
        FragmentWorldCollectionRecipeRegistration.rawId(index)

    override fun recipeType(index: Int): RecipeType =
        checkNotNull(FragmentWorldCollectionRecipeTypeRegistration.definition()) { "Fragment-world recipe type is unavailable" }

    override fun configure(builder: RecipeBuilder, index: Int) =
        FragmentWorldCollectionRecipeRegistration.configure(builder, index)

    override fun accept(definition: GTRecipeDefinition, index: Int) =
        FragmentWorldCollectionRecipeRegistration.accept(definition)

    override fun complete() =
        FragmentWorldCollectionRecipeRegistration.completeInjectedRegistration()

    override fun validateFinalized() =
        FragmentWorldCollectionRecipeRegistration.validateFinalized()
}
