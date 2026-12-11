package com.gtohjs.cover

import com.gregtechceu.gtceu.api.capability.ICoverable
import com.gregtechceu.gtceu.api.cover.CoverBehavior
import com.gregtechceu.gtceu.api.cover.CoverDefinition
import com.gregtechceu.gtceu.api.machine.MetaMachine
import com.gregtechceu.gtceu.api.machine.feature.IRecipeLogicMachine
import com.gregtechceu.gtceu.api.machine.feature.multiblock.IMaintenanceMachine
import com.gregtechceu.gtceu.api.machine.feature.multiblock.IMultiController
import com.gregtechceu.gtceu.api.machine.feature.multiblock.IMultiPart
import net.minecraft.core.Direction
import net.minecraft.server.level.ServerPlayer
import net.minecraft.world.item.ItemStack

/** A passive cover that grants tier-three vacuum to its supported host. */
class VacuumCoverBehavior(
    definition: CoverDefinition,
    coverHolder: ICoverable,
    attachedSide: Direction
) : CoverBehavior(definition, coverHolder, attachedSide) {
    override fun canAttach(): Boolean {
        val machine = MetaMachine.getMachine(coverHolder.holder())
        if (machine == null) {
            return false
        }

        // Maintenance parts normally reject a front cover. This cover is deliberately allowed there.
        if (machine is IMaintenanceMachine) {
            return true
        }

        // Other multiblock controllers and parts are outside this cover's supported host contract.
        if (machine is IMultiController || machine is IMultiPart) {
            return false
        }
        return super.canAttach()
    }

    override fun onAttached(itemStack: ItemStack, player: ServerPlayer) {
        super.onAttached(itemStack, player)
        refreshRecipeLogic()
    }

    override fun onRemoved() {
        refreshRecipeLogic()
    }

    private fun refreshRecipeLogic() {
        val machine = MetaMachine.getMachine(coverHolder.holder())
        if (machine is IRecipeLogicMachine) {
            machine.recipeLogic.markLastRecipeDirty()
            machine.recipeLogic.updateTickSubscription()
        }
        if (machine is IMultiPart) {
            for (controller in machine.controllers) {
                if (controller is IRecipeLogicMachine) {
                    controller.recipeLogic.markLastRecipeDirty()
                    controller.recipeLogic.updateTickSubscription()
                }
            }
        }
    }

    companion object {
        const val VACUUM_TIER = 3
    }
}
