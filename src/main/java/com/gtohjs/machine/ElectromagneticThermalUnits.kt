package com.gtohjs.machine

import com.gtolib.api.machine.heat.HeatHandler
import kotlin.math.max

/** Keeps player-facing Kelvin values separate from GTOLib HeatHandler storage units. */
internal object ElectromagneticThermalUnits {
    const val HEAT_CAPACITY: Double = 2.0
    private const val HEAT_UNITS_PER_KELVIN = 2L

    /**
     * GTOLib recreates these two runtime values while loading. This controller exposes
     * absolute Kelvin, so its private handler must not inherit world ambient temperature.
     */
    @JvmStatic
    fun configureKelvinScale(heatContainer: HeatHandler) {
        heatContainer.ambientTemperature = 0.0
        heatContainer.maxHeat = toHeatUnits(heatContainer.maxTemperature)
    }

    @JvmStatic
    fun toHeatUnits(kelvin: Long): Long {
        val nonNegativeKelvin = max(0L, kelvin)
        return if (nonNegativeKelvin > Long.MAX_VALUE / HEAT_UNITS_PER_KELVIN) Long.MAX_VALUE else nonNegativeKelvin * HEAT_UNITS_PER_KELVIN
    }

    @JvmStatic
    fun toKelvin(heatUnits: Long): Long {
        return max(0L, heatUnits) / HEAT_UNITS_PER_KELVIN
    }
}
