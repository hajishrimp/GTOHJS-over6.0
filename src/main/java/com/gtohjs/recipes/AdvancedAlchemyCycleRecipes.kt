package com.gtohjs.recipes

import com.gregtechceu.gtceu.GTCEu
import com.gregtechceu.gtceu.api.data.chemical.ChemicalHelper
import com.gregtechceu.gtceu.api.data.tag.TagPrefix
import com.gregtechceu.gtceu.api.recipe.GTRecipeDefinition
import com.gregtechceu.gtceu.api.recipe.content.ContentList
import com.gregtechceu.gtceu.api.recipe.content.KeyIngredient
import com.gtocore.common.data.GTOMaterials
import com.gtocore.common.data.GTORecipeTypes
import com.gtohjs.GTOHJS
import com.gtohjs.api.GTRecipeBatchSource
import com.gtohjs.api.RecipeSourceSupport
import com.gtohjs.bootstrap.AdvancedAlchemyCauldronRegistration
import com.gtolib.api.recipe.RecipeBuilder
import com.gtolib.api.recipe.RecipeType
import net.minecraft.resources.ResourceLocation

/** Consolidates the existing dev33 inputs using the Advanced Alchemy Cauldron's chance rules. */
object AdvancedAlchemyCycleRecipes : GTRecipeBatchSource {
    private const val GAIA_BATCH = 4
    private val paths = listOf("gaia_spirit_batch", "heroic_fluids_batch")
    private val durations = intArrayOf(800, 200)

    override fun afterNativeRecipes() = true
    override fun recipeCount() = paths.size
    override fun rawId(index: Int): ResourceLocation = GTOHJS.id(paths[index])
    override fun recipeType(index: Int): RecipeType = AdvancedAlchemyCauldronRegistration.cycleRecipeType
    override fun begin() = Unit
    override fun complete() = Unit

    override fun configure(builder: RecipeBuilder, index: Int) {
        when (index) {
            0 -> configureGaia(builder)
            1 -> configureHeroic(builder)
            else -> error("Unknown advanced alchemy recipe index $index")
        }
        builder.duration(durations[index])
    }

    private fun configureGaia(builder: RecipeBuilder) {
        val unstable = nativeRecipe("alchemy_unstable_gaia_soul")
        val infusion = nativeRecipe("life_essence", GTORecipeTypes.MANA_INFUSER_RECIPES)
        val batch = List(GAIA_BATCH) { unstable }
        mergeInputs(builder.itemInputs, batch.map { it.itemInputs })
        mergeInputs(builder.fluidInputs, batch.map { it.fluidInputs })
        builder.notConsumable(ChemicalHelper.getItem(TagPrefix.block, GTOMaterials.Gaia))
        builder.notConsumable(RecipeSourceSupport.itemStack("botania:life_essence", GAIA_BATCH, null))
        check(infusion.itemOutputs.size() == 1) { "Unexpected native Gaia Spirit output" }
        builder.itemOutputs.add(infusion.itemOutputs.ingredient(0), infusion.itemOutputs.amount(0) * GAIA_BATCH)
        // Four industrial infusions cost 80,000 mana at the default duration.
        builder.`ㅤࣦࣨࣻ`(100L)
    }

    private fun configureHeroic(builder: RecipeBuilder) {
        val sources = listOf(nativeRecipe("heros_brawlers"), nativeRecipe("heros_breach"), nativeRecipe("heros_splendor"))
        mergeInputs(builder.itemInputs, sources.map { it.itemInputs })
        mergeInputs(builder.fluidInputs, sources.map { it.fluidInputs })
        for (source in sources) {
            val output = source.fluidOutputs
            check(output.size() == 1) { "Unexpected native Hero fluid output: ${source.id}" }
            builder.fluidOutputs.add(output.ingredient(0), output.amount(0))
        }
        builder.`ㅤࣦࣨࣻ`(96L)
    }

    private fun nativeRecipe(path: String, type: RecipeType = GTORecipeTypes.ALCHEMY_CAULDRON_RECIPES): GTRecipeDefinition {
        val id = RecipeBuilder.getTypeID(GTCEu.id(path), type)
        val recipe: GTRecipeDefinition? = RecipeBuilder.get(id)
        check(recipe != null && recipe.registered && recipe.recipeType === type) { "Missing native recipe $id" }
        return recipe
    }

    private fun mergeInputs(target: ContentList.Builder, lists: List<ContentList>) {
        val consumed = linkedMapOf<KeyIngredient, Long>()
        val catalysts = linkedMapOf<KeyIngredient, Long>()
        for (list in lists) {
            for (index in 0 until list.size()) {
                val ingredient = list.ingredient(index)
                val amount = list.amount(index)
                if (list.chance(index) == ContentList.MAX_CHANCE) {
                    consumed.merge(ingredient, amount, Long::plus)
                } else {
                    catalysts.merge(ingredient, amount, ::maxOf)
                }
            }
        }
        consumed.forEach { (ingredient, amount) -> target.add(ingredient, amount) }
        catalysts.forEach { (ingredient, amount) -> target.add(ingredient, amount, 0, 0) }
    }

    override fun accept(definition: GTRecipeDefinition, index: Int) {
        val gaia = index == 0
        check(RecipeSourceSupport.matchesNativeDuration(definition, durations[index]) &&
            definition.itemInputs.size() == (if (gaia) 7 else 13) && definition.tickRecipeExtensions.size == 1) {
            "Unexpected item inputs or duration for ${definition.id}"
        }
        check(definition.fluidInputs.size() == (if (gaia) 1 else 7) &&
            definition.itemOutputs.size() == (if (gaia) 1 else 0) &&
            definition.fluidOutputs.size() == (if (gaia) 0 else 3)) {
            "Unexpected outputs or fluid inputs for ${definition.id}"
        }
    }
}
