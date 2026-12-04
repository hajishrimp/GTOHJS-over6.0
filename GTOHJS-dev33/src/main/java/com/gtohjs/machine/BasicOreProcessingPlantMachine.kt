package com.gtohjs.machine

import com.gregtechceu.gtceu.api.GTValues
import com.gregtechceu.gtceu.api.blockentity.MetaMachineBlockEntity
import com.gregtechceu.gtceu.api.recipe.GTRecipe
import com.gregtechceu.gtceu.api.recipe.handler.RecipeHandlerUnit
import com.gregtechceu.gtceu.api.recipe.modifier.ParallelLogic
import com.gtocore.common.machine.multiblock.steam.BaseSteamMultiblockMachine
import javax.annotation.ParametersAreNonnullByDefault
import kotlin.math.max

/** Source-shaped ore processor using native steam containers and native ore recipes. */
@ParametersAreNonnullByDefault
class BasicOreProcessingPlantMachine(holder: MetaMachineBlockEntity) :
    BaseSteamMultiblockMachine(holder, SteamParallelBudget.MAX_PARALLEL, 32, 1.0) {
    override fun getRecipeTier(): Int {
        return max(GTValues.MV, super.getRecipeTier())
    }

    override fun getTier(): Int {
        return max(GTValues.MV, super.getTier())
    }

    override fun getRealRecipe(unit: RecipeHandlerUnit, recipe: GTRecipe): GTRecipe? {
        val eut = recipe.getInputEUt()
        // MV is guaranteed even with an ordinary hatch; advanced native limits remain.
        if (eut <= 0 || eut > GTValues.V[getRecipeTier()]) return null
        val limit = SteamParallelBudget.maximum(energyContainer.getEnergyStored(), eut)
        if (limit == 0) return null
        // The parent only accepts its fixed ceiling. Replace that one call with
        // an affordable ceiling; never parallelize the parent's expanded recipe.
        return ParallelLogic.accurateParallel(this, unit, recipe, limit.toLong())
    }
}
