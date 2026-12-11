package com.gtohjs.machine

import com.gregtechceu.gtceu.api.block.MetaMachineBlock
import com.gregtechceu.gtceu.api.data.RotationState
import com.gregtechceu.gtceu.api.machine.MachineDefinition
import com.gregtechceu.gtceu.api.machine.MetaMachine
import com.gtohjs.bootstrap.ThermalAndIntakeHatchRegistration.thermalDefinition
import com.gtohjs.bootstrap.ThermalAndIntakeHatchRegistration.thermalMachineDefinition
import net.minecraft.core.Direction

/** Replaces the hatch and standalone definitions while retaining thermal settings. */
internal object ElectromagneticThermalModeSwitcher {
    @JvmStatic
    fun toMachine(source: ElectromagneticThermalControlHatchPartMachine): Boolean {
        val targetTemperature = source.configuredTemperature
        val outputFacing = source.getStoredHeatOutputFacing()
        source.destroyContentsForFormSwitch()
        if (!replace(source, thermalMachineDefinition())) return false
        val replacement = MetaMachine.getMachine(source.getLevel(), source.getPos())
        if (replacement is ElectromagneticThermalControlMachine) {
            replacement.restoreSettings(targetTemperature, outputFacing)
            return true
        }
        return false
    }

    @JvmStatic
    fun toHatch(source: ElectromagneticThermalControlMachine): Boolean {
        val target = source.getTargetTemperature()
        val outputFacing = source.getHeatOutputFacing()
        if (!replace(source, thermalDefinition())) return false
        return restoreHatch(source, target, outputFacing)
    }

    private fun restoreHatch(source: MetaMachine, temperature: Long, outputFacing: Direction?): Boolean {
        val replacement = MetaMachine.getMachine(source.getLevel(), source.getPos())
        if (replacement is ElectromagneticThermalControlHatchPartMachine) {
            replacement.restoreMachineSettings(temperature, outputFacing)
            return true
        }
        return false
    }

    private fun replace(source: MetaMachine, target: MachineDefinition?): Boolean {
        val level = source.getLevel()
        if (level == null || level.isClientSide || target == null) return false
        val front = source.getFrontFacing()
        var targetState = target.defaultBlockState()
        val targetBlock = targetState.getBlock()
        if (targetBlock is MetaMachineBlock &&
            targetBlock.rotationState != RotationState.NONE
        ) {
            targetState = targetState.setValue<Direction?, Direction?>(targetBlock.rotationState.property, front)
        }
        return level.setBlock(source.getPos(), targetState, 3)
    }
}
