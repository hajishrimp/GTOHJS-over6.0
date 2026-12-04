package com.gtohjs.recipes

import com.gregtechceu.gtceu.api.data.chemical.ChemicalHelper
import com.gregtechceu.gtceu.api.data.tag.TagPrefix
import com.gregtechceu.gtceu.api.recipe.GTRecipeDefinition
import com.gregtechceu.gtceu.common.data.GTMaterials
import com.gtocore.common.data.GTORecipeTypes
import com.gtohjs.GTOHJS
import com.gtohjs.api.GTRecipeSource
import com.gtohjs.gtl.GtlPortedRecipeTypeRegistration
import com.gtohjs.util.ModLog
import com.gtolib.api.recipe.RecipeBuilder
import com.gtolib.api.recipe.RecipeType
import net.minecraft.resources.ResourceLocation

/** One-stop platinum processing, exclusive to the platinum refining matrix. */
object PlatinumGroupSludgeRecipes : GTRecipeSource {
    private val rawId = GTOHJS.id("platinum_group_sludge_electrolysis")
    private val legacyId = GTOHJS.id("electrolyzer/platinum_group_sludge_electrolysis")

    override fun rawId(): ResourceLocation = rawId

    override fun recipeType(): RecipeType = GtlPortedRecipeTypeRegistration.platinumRefining() as RecipeType

    override fun begin() {
        var removed = 0
        for (recipe in RecipeBuilder.values().toList()) {
            if (recipe.recipeType === recipeType() || legacyId == recipe.id) {
                RecipeBuilder.remove(recipe.id)
                removed++
            }
        }
        ModLog.info("Cleared {} previous platinum matrix/legacy electrolysis recipes", removed)
    }

    override fun configure(builder: RecipeBuilder) {
        builder.inputItems(ChemicalHelper.get(TagPrefix.dust, GTMaterials.PlatinumGroupSludge, 36))
            .outputItems(ChemicalHelper.get(TagPrefix.dust, GTMaterials.Platinum, 4))
            .outputItems(ChemicalHelper.get(TagPrefix.dust, GTMaterials.Palladium, 4))
            .outputItems(ChemicalHelper.get(TagPrefix.dust, GTMaterials.Ruthenium, 4))
            .outputItems(ChemicalHelper.get(TagPrefix.dust, GTMaterials.Iridium, 4))
            .outputItems(ChemicalHelper.get(TagPrefix.dust, GTMaterials.Osmium, 2))
            .outputItems(ChemicalHelper.get(TagPrefix.dust, GTMaterials.Rhodium, 3))
            .EUt(2048L)
            .duration(1000)
    }

    override fun accept(definition: GTRecipeDefinition, index: Int) {
        PlatinumGroupSludgeRecipeRegistration.accept(definition)
    }

    override fun validateFinalized() {
        val recipe = PlatinumGroupSludgeRecipeRegistration.definition()
        val recipes = recipeType().recipes
        check(recipe != null && recipes.size == 1 && recipes[recipe.id] === recipe &&
            RecipeBuilder.get(legacyId) == null && !GTORecipeTypes.ELECTROLYZER_RECIPES.recipes.containsKey(legacyId)) {
            "Platinum matrix recipe migration did not remain exclusive"
        }
        ModLog.info("Validated exclusive platinum matrix recipe {}; legacy electrolysis recipe absent", recipe.id)
    }
}
