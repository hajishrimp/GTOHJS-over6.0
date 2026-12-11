package com.gtohjs.recipes

import com.gregtechceu.gtceu.api.data.chemical.material.Material
import com.gregtechceu.gtceu.api.data.tag.TagPrefix
import com.gregtechceu.gtceu.api.recipe.GTRecipeDefinition
import com.gtocore.common.data.GTORecipeTypes
import com.gtohjs.api.MaterialRecipeSource
import com.gtolib.api.recipe.RecipeBuilder
import com.gtolib.api.recipe.RecipeType
import net.minecraft.resources.ResourceLocation

/** Dynamic material recipe family: 64 ingots to 64 dust in the cluster mill. */
object BulkIngotToDustRecipes : MaterialRecipeSource {
    override fun isEligible(material: Material): Boolean = ForgeHammerBulkRecipeRegistration.isEligible(material)

    override fun rawId(material: Material): ResourceLocation = ForgeHammerBulkRecipeRegistration.rawId(material)

    override fun recipeType(material: Material): RecipeType = GTORecipeTypes.CLUSTER_RECIPES

    override fun configure(builder: RecipeBuilder, material: Material) {
        builder.inputItems(TagPrefix.ingot, material, ForgeHammerBulkRecipeRegistration.AMOUNT)
            .outputItems(TagPrefix.dust, material, ForgeHammerBulkRecipeRegistration.AMOUNT)
            .EUt(ForgeHammerBulkRecipeRegistration.EU_PER_TICK)
            .duration(ForgeHammerBulkRecipeRegistration.duration(material))
    }

    override fun accept(material: Material, definition: GTRecipeDefinition) =
        ForgeHammerBulkRecipeRegistration.accept(material, definition)

    override fun validateFinalized() = ForgeHammerBulkRecipeRegistration.validateFinalized()
}
