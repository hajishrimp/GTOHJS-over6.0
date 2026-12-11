package com.gtohjs.machine

import com.gregtechceu.gtceu.api.GTValues
import com.gregtechceu.gtceu.api.blockentity.MetaMachineBlockEntity
import com.gregtechceu.gtceu.api.capability.IEnergyContainer
import com.gregtechceu.gtceu.api.recipe.handler.IO
import com.gtolib.api.machine.feature.multiblock.IParallelMachine
import com.gtolib.api.machine.multiblock.CoilMultiblockMachine
import com.gtolib.utils.MachineUtils
import kotlin.math.max

/** Native checked-temperature processing with the approved voltage-based parallel cap. */
class ChemicalDistortMachine(holder: MetaMachineBlockEntity?) : CoilMultiblockMachine(holder, false, true),
    IParallelMachine {
    private var inputContainers: Array<IEnergyContainer> = emptyArray()

    val highestRatedInputVoltage: Long
        /** Individual ratings avoid amperage and multi-hatch aggregate-voltage promotion. */
        get() {
            var voltage = 0L
            for (input in inputContainers) {
                voltage = max(voltage, input.getInputVoltage())
            }
            return voltage
        }

    override fun onStructureFormed() {
        super.onStructureFormed()
        inputContainers = getCapabilitiesFlat(IO.IN, IEnergyContainer::class.java)
    }

    override fun onStructureInvalid() {
        inputContainers = emptyArray()
        super.onStructureInvalid()
    }

    override fun onUnload() {
        inputContainers = emptyArray()
        super.onUnload()
    }

    override fun getMaxParallel(): Long {
        if (this.highestRatedInputVoltage <= GTValues.V[GTValues.LuV]) {
            return LOW_VOLTAGE_PARALLEL
        }
        return MachineUtils.getHatchParallel(this)
    }

    override fun getMinParallel(): Long {
        return IParallelMachine.MIN_PARALLEL
    }

    companion object {
        const val LOW_VOLTAGE_PARALLEL: Long = 2000L
    }
}
