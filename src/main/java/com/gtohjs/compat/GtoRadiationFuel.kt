package com.gtohjs.compat

import com.gtocore.common.machine.multiblock.part.RadiationHatchPartMachine
import com.gtohjs.util.ModLog

import java.lang.invoke.MethodHandles
import java.lang.invoke.VarHandle

/** Reads the private fuel timer retained by the dev33 radiation hatch. */
object GtoRadiationFuel {
    private val fuelTime: VarHandle? = resolveFuelTime()

    private fun resolveFuelTime(): VarHandle? {
        try {
            val owner = RadiationHatchPartMachine::class.java
            return MethodHandles.privateLookupIn(owner, MethodHandles.lookup())
                .findVarHandle(owner, "time", Int::class.javaPrimitiveType)
        } catch (error: Throwable) {
            if (error !is ReflectiveOperationException && error !is RuntimeException && error !is LinkageError) {
                throw error
            }
            ModLog.error(
                "Automatic radiation hatch cannot register its part ability because the dev33 fuel timer is unavailable",
                error
            )
            return null
        }
    }

    @JvmStatic
    fun isAvailable(): Boolean = fuelTime != null

    @JvmStatic
    fun isBurning(hatch: RadiationHatchPartMachine?): Boolean {
        val timer = fuelTime ?: return false
        return (timer.get(hatch) as Int) > 0
    }
}
