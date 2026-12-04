package com.gtohjs.machine

import com.gregtechceu.gtceu.api.blockentity.MetaMachineBlockEntity
import com.gregtechceu.gtceu.api.machine.MetaMachine
import com.gtolib.api.wireless.energy.PortKind
import net.minecraft.resources.ResourceLocation

/** Runtime hooks that keep the advanced generator array isolated from GTO's configurable base array. */
object AdvancedGeneratorArraySupport {
    const val INTERNAL_GENERATOR_LIMIT: Int = 16
    const val GENERATION_MULTIPLIER: Double = 2.0
    const val EXTRA_WIRELESS_LOSS: Int = 0

    private val MACHINE_ID = ResourceLocation.parse("gtocore:advanced_generator_array")

    /**
     * Resolves the storage limit used by `GeneratorArrayMachine`'s constructor.
     * The transformed constructor calls this method for both definitions, so the
     * stock generator array must retain its configured difficulty-dependent limit.
     */
    @JvmStatic
    fun resolveLimit(holder: MetaMachineBlockEntity?, configured: Int): Int {
        if (holder != null && holder.definition != null &&
            MACHINE_ID == holder.definition.getId()
        ) {
            return INTERNAL_GENERATOR_LIMIT
        }
        return configured
    }

    /** Keeps the stock difficulty-controlled multiplier intact for the original generator array. */
    @JvmStatic
    fun resolveMultiplier(machine: MetaMachine?, configured: Double): Double {
        return if (isAdvancedArray(machine)) GENERATION_MULTIPLIER else configured
    }

    /** The native port reads its extra loss from the selected kind. */
    @JvmStatic
    fun resolvePortKind(machine: MetaMachine?, configured: PortKind): PortKind {
        return if (isAdvancedArray(machine)) PortKind.HATCH else configured
    }

    private fun isAdvancedArray(machine: MetaMachine?): Boolean {
        return machine != null && machine.definition != null &&
                MACHINE_ID == machine.definition.getId()
    }
}
