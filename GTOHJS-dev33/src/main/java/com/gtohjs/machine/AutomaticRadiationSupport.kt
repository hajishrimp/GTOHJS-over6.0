package com.gtohjs.machine

import com.gregtechceu.gtceu.api.machine.MachineDefinition
import com.gtocore.common.machine.multiblock.part.RadiationHatchPartMachine
import com.gtohjs.compat.GtoRadiationFuel.isAvailable
import com.gtohjs.compat.GtoRadiationFuel.isBurning
import net.minecraft.resources.ResourceLocation
import java.util.*
import kotlin.math.max

/** Adapts only the new definition; the native machine continues to consume and time radioactive fuel. */
object AutomaticRadiationSupport {
    @JvmField
    val ID: ResourceLocation = ResourceLocation.parse("gtocore:auto_radiation_hatch")
    private val DOSES: MutableMap<RadiationHatchPartMachine?, Int?> =
        Collections.synchronizedMap<RadiationHatchPartMachine?, Int?>(WeakHashMap<RadiationHatchPartMachine?, Int?>())

    private fun automatic(hatch: RadiationHatchPartMachine): Boolean {
        val definition: MachineDefinition? = hatch.getDefinition()
        return definition != null && ID == definition.getId()
    }

    @JvmStatic
    fun radioactivity(nativeValue: Int, hatch: RadiationHatchPartMachine): Int {
        if (!automatic(hatch) || !isAvailable()) return nativeValue
        if (!isBurning(hatch)) {
            DOSES.remove(hatch)
            return 0
        }
        return DOSES.getOrDefault(hatch, 0)!!
    }

    @JvmStatic
    fun calibrate(nativeValue: Int, hatches: MutableSet<*>, required: Int): Int {
        if (!isAvailable()) return nativeValue
        var available = false
        for (part in hatches) {
            if (part is RadiationHatchPartMachine && automatic(part)) {
                if (isBurning(part)) {
                    DOSES.put(part, max(0, required))
                    available = true
                } else {
                    DOSES.remove(part)
                }
            }
        }
        return if (available) max(0, required) else nativeValue
    }
}
