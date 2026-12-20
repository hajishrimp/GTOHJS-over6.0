package com.gtohjs.recipes

import com.gregtechceu.gtceu.api.data.chemical.material.Material
import com.gregtechceu.gtceu.api.fluids.store.FluidStorageKeys
import com.gregtechceu.gtceu.api.recipe.GTRecipeDefinition
import com.gregtechceu.gtceu.api.recipe.content.ContentList
import com.gregtechceu.gtceu.api.recipe.content.KeyIngredient
import com.gregtechceu.gtceu.common.data.GTItems
import com.gregtechceu.gtceu.common.data.GTMaterials
import com.gtocore.common.data.GTOItems
import com.gtocore.common.data.GTOMaterials
import com.gtohjs.GTOHJS
import com.gtohjs.api.GTRecipeBatchSource
import com.gtohjs.api.RecipeSourceSupport
import com.gtohjs.bootstrap.WaterPurificationPlantRegistration
import com.gtolib.api.recipe.RecipeBuilder
import com.gtolib.api.recipe.RecipeType
import net.minecraft.resources.ResourceLocation
import net.minecraft.world.item.DyeColor
import net.minecraft.world.item.ItemStack

/** Guaranteed successful batches using the dev33 water grades in their original order. */
object WaterPurificationRecipes : GTRecipeBatchSource {
    private const val BATCH_MULTIPLIER = 100
    private const val NATIVE_TICKS = 2400
    private const val FLOCCULANT = 1_000_000
    private const val LIQUID_HELIUM = 5007
    private const val HELIUM_PLASMA = 249
    // Native classified water recipes have no EU/t. Use the corresponding native units' assembler voltages.
    private val voltages = longArrayOf(480, 480, 1920, 7680, 30_720, 122_880, 524_288, 2_097_152)
    private val lenses = listOf(DyeColor.RED, DyeColor.ORANGE, DyeColor.BROWN, DyeColor.YELLOW,
            DyeColor.GREEN, DyeColor.CYAN, DyeColor.BLUE, DyeColor.PURPLE, DyeColor.MAGENTA, DyeColor.PINK)

    private lateinit var waters: List<Material>

    override fun begin() {
        waters = listOf(GTMaterials.Water, GTOMaterials.FilteredSater, GTOMaterials.OzoneWater,
                GTOMaterials.FlocculentWater, GTOMaterials.PHNeutralWater, GTOMaterials.ExtremeTemperatureWater,
                GTOMaterials.ElectricEquilibriumWater, GTOMaterials.DegassedWater, GTOMaterials.BaryonicPerfectionWater)
    }

    override fun recipeCount() = voltages.size
    override fun rawId(index: Int): ResourceLocation = GTOHJS.id("water_purification/grade_${index + 1}")
    override fun recipeType(index: Int): RecipeType = WaterPurificationPlantRegistration.recipeType
    override fun complete() = Unit

    private fun batchSize(index: Int): Int = BATCH_MULTIPLIER * when (index) {
        1 -> 10_000 // Native ozone cost is one mB per 10,000 mB of feed water.
        2 -> 100_000 // Bulk flocculation against the fixed native reagent dose.
        else -> 1000
    }

    override fun configure(builder: RecipeBuilder, index: Int) {
        val water = batchSize(index)
        builder.inputFluids(waters[index], water)
        builder.outputFluids(waters[index + 1].getFluid(water * 9 / 10))
        when (index) {
            1 -> builder.inputFluids(GTOMaterials.Ozone, BATCH_MULTIPLIER)
            2 -> {
                builder.inputFluids(GTOMaterials.PolyAluminiumChloride, FLOCCULANT * BATCH_MULTIPLIER)
                builder.outputFluids(GTOMaterials.FlocculationWasteSolution.getFluid(FLOCCULANT * BATCH_MULTIPLIER))
            }
            3 -> builder.inputFluids(GTMaterials.HydrochloricAcid, BATCH_MULTIPLIER)
            4 -> {
                builder.inputFluids(GTMaterials.Helium.getFluid(FluidStorageKeys.LIQUID, LIQUID_HELIUM * BATCH_MULTIPLIER))
                builder.inputFluids(GTMaterials.Helium.getFluid(FluidStorageKeys.PLASMA, HELIUM_PLASMA * BATCH_MULTIPLIER))
                builder.outputFluids(GTMaterials.Helium.getFluid((LIQUID_HELIUM + HELIUM_PLASMA) * BATCH_MULTIPLIER))
            }
            5 -> lenses.forEach {
                val lens = KeyIngredient.of(ItemStack(GTItems.GLASS_LENSES.getValue(it).get()))
                builder.notConsumable(lens, BATCH_MULTIPLIER.toLong())
            }
            7 -> {
                builder.inputItems(KeyIngredient.of(ItemStack(GTOItems.UP_QUARK_RELEASING_CATALYST.get())),
                        BATCH_MULTIPLIER.toLong())
                builder.inputItems(KeyIngredient.of(ItemStack(GTOItems.DOWN_QUARK_RELEASING_CATALYST.get())),
                        BATCH_MULTIPLIER.toLong())
                builder.inputFluids(GTOMaterials.QuarkGluon.getFluid(FluidStorageKeys.PLASMA, 288 * BATCH_MULTIPLIER))
                builder.outputItems(KeyIngredient.of(ItemStack(GTOItems.UNALIGNED_QUARK_RELEASING_CATALYST.get())),
                        2L * BATCH_MULTIPLIER)
                builder.outputFluids(GTOMaterials.StableBaryonicMatter.getFluid(1000 * BATCH_MULTIPLIER))
            }
        }
        builder.EUt(voltages[index]).duration(NATIVE_TICKS)
    }

    override fun accept(definition: GTRecipeDefinition, index: Int) {
        val water = batchSize(index)
        check(definition.eut == voltages[index] && RecipeSourceSupport.matchesNativeDuration(definition, NATIVE_TICKS) &&
                containsFluid(definition.fluidInputs, waters[index], water) &&
                containsFluid(definition.fluidOutputs, waters[index + 1], water * 9 / 10)) {
            "Invalid water purification recipe: ${definition.id}"
        }
        if (index == 5) {
            val inputs = definition.itemInputs
            check(inputs.size() == lenses.size && (0 until inputs.size()).all {
                inputs.chance(it) == 0 && inputs.amount(it) == BATCH_MULTIPLIER.toLong()
            }) {
                "Purification lenses must be reusable and supplied in full: ${definition.id}"
            }
        }
    }

    private fun containsFluid(contents: ContentList, material: Material, amount: Int): Boolean {
        return (0 until contents.size()).any { slot ->
            contents.amount(slot) == amount.toLong() && contents.chance(slot) == ContentList.MAX_CHANCE &&
                    contents.ingredient(slot).getFluids(1).single().fluid === material.getFluid()
        }
    }
}
