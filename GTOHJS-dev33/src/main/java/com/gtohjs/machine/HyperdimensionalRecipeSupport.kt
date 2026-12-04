package com.gtohjs.machine

import com.gregtechceu.gtceu.api.machine.multiblock.MultiblockControllerMachine
import com.gregtechceu.gtceu.api.recipe.GTRecipe
import com.gregtechceu.gtceu.api.recipe.handler.IRecipeHandlerHolder
import com.gregtechceu.gtceu.api.recipe.handler.RecipeHandlerUnit
import com.gregtechceu.gtceu.api.recipe.modifier.RecipeModifier
import com.gtocore.api.machine.part.GTOPartAbility

/** Shared runtime guards for the hyperdimensional controllers. */
object HyperdimensionalRecipeSupport {
    @JvmField
    val ONE_TICK: RecipeModifier =
        RecipeModifier { holder: IRecipeHandlerHolder?, unit: RecipeHandlerUnit?, recipe: GTRecipe? ->
            if (recipe != null) {
                recipe.duration = 1
            }
            recipe
        }

    /** Defense in depth for worlds saved with a stale/older pattern cache. */
    @JvmStatic
    fun hasOverclockHatch(machine: MultiblockControllerMachine): Boolean {
        for (part in machine.getParts()) {
            if (part != null && part.self() != null &&
                GTOPartAbility.OVERCLOCK_HATCH.isApplicable(part.self().getBlockState().getBlock())
            ) {
                return true
            }
        }
        return false
    }
}
