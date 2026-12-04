package com.gtohjs.machine

import com.gregtechceu.gtceu.api.blockentity.MetaMachineBlockEntity
import com.gregtechceu.gtceu.api.recipe.GTRecipe
import com.gregtechceu.gtceu.api.recipe.handler.RecipeHandlerUnit
import com.gregtechceu.gtceu.api.recipe.modifier.ParallelLogic
import com.gtolib.api.machine.multiblock.NoEnergyCustomParallelMultiblockMachine
import java.util.function.ToLongFunction

/** No-energy controller with fixed maximum/minimum parallel capacity. */
class HyperdimensionalForgeMachine(holder: MetaMachineBlockEntity?) : NoEnergyCustomParallelMultiblockMachine(
    holder,
    ToLongFunction { machine: NoEnergyCustomParallelMultiblockMachine? -> PARALLEL },
    ToLongFunction { machine: NoEnergyCustomParallelMultiblockMachine? -> PARALLEL }) {
    override fun getRealRecipe(unit: RecipeHandlerUnit, recipe: GTRecipe): GTRecipe? {
        if (HyperdimensionalRecipeSupport.hasOverclockHatch(this)) {
            return null
        }
        val modified = ParallelLogic.accurateParallel(this, unit, recipe, getParallel())
        if (modified != null) {
            modified.duration = 1
        }
        return modified
    }

    companion object {
        const val PARALLEL: Long = 524288L
    }
}
