package com.gtohjs.recipes

import com.gregtechceu.gtceu.api.recipe.GTRecipeDefinition
import com.gtocore.common.data.GTORecipeTypes
import com.gtohjs.GTOHJS
import com.gtohjs.api.GTRecipeBatchSource
import com.gtolib.api.recipe.RecipeBuilder
import com.gtolib.api.recipe.RecipeType
import net.minecraft.resources.ResourceLocation

/** ME input-assembly recipe parameters; builder saving remains in injected ASM. */
object MEAssemblyRecipes : GTRecipeBatchSource {
    private val basicRawId = GTOHJS.id("me_input_assembly")
    private val stockingRawId = GTOHJS.id("me_stocking_input_assembly")

    override fun begin() = MEInputAssemblyRecipeRegistration.beginInjectedRegistration()

    override fun recipeCount(): Int = 2

    override fun rawId(index: Int): ResourceLocation = when (index) {
        0 -> basicRawId
        1 -> stockingRawId
        else -> throw IndexOutOfBoundsException("ME assembly recipe index: $index")
    }

    override fun recipeType(index: Int): RecipeType {
        rawId(index)
        return GTORecipeTypes.ASSEMBLER_RECIPES
    }

    override fun configure(builder: RecipeBuilder, index: Int) {
        when (index) {
            0 -> builder.inputItems("gtceu:ev_dual_input_hatch", 1)
                .inputItems("ae2:cable_interface", 1)
                .inputItems("ae2:speed_card", 1)
                .outputItems("gtocore:me_input_assembly", 1)
                .EUt(480L)
                .duration(300)
            1 -> builder.inputItems("gtceu:luv_dual_input_hatch", 1)
                .inputItems("gtocore:me_input_assembly", 1)
                .inputItems("ae2:cable_interface", 4)
                .inputItems("gtceu:luv_conveyor_module", 1)
                .inputItems("gtceu:luv_electric_pump", 1)
                .inputItems("ae2:speed_card", 4)
                .inputItems("gtceu:luv_sensor", 1)
                .outputItems("gtocore:me_stocking_input_assembly", 1)
                .EUt(30720L)
                .duration(300)
            else -> throw IndexOutOfBoundsException("ME assembly recipe index: $index")
        }
    }

    override fun accept(definition: GTRecipeDefinition, index: Int) {
        if (index == 1) MEInputAssemblyRecipeRegistration.acceptStockingInputAssembly(definition)
    }

    override fun complete() = MEInputAssemblyRecipeRegistration.completeInjectedRegistration()

    override fun validateFinalized() = MEInputAssemblyRecipeRegistration.validateFinalized()
}
