package com.gtohjs.machine

import com.gregtechceu.gtceu.api.blockentity.MetaMachineBlockEntity
import com.gregtechceu.gtceu.api.recipe.GTRecipe
import com.gregtechceu.gtceu.api.recipe.handler.RecipeHandlerUnit
import com.gtocore.common.machine.multiblock.steam.BaseSteamMultiblockMachine

/** Large-steam-compatible controller without a steam vent requirement. */
class HyperdimensionalSteamFurnaceMachine(holder: MetaMachineBlockEntity) :
    BaseSteamMultiblockMachine(holder, MAX_PARALLEL, 32, 1.0) {
    override fun getRealRecipe(unit: RecipeHandlerUnit, recipe: GTRecipe): GTRecipe? {
        if (HyperdimensionalRecipeSupport.hasOverclockHatch(this)) {
            return null
        }
        val modified = super.getRealRecipe(unit, recipe)
        if (modified != null) {
            modified.duration = 1
        }
        return modified
    }

    companion object {
        const val MAX_PARALLEL: Int = 524288
    }
}
