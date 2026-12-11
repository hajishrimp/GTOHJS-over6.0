package com.gtohjs.adaptivenet

import com.gregtechceu.gtceu.api.machine.multiblock.MultiblockControllerMachine
import com.gregtechceu.gtceu.uiwidgets.multiblock.MultiblockPage
import com.gtolib.`ㅤࣺࣧࣥ` as Dev33StringUtils
import net.minecraft.network.chat.Component
import net.minecraft.network.chat.MutableComponent
import java.util.function.Supplier

/** Shared animated wording for item, tower and Jade views. */
object InfiniteEnergyPresentation {
    @JvmStatic
    fun infiniteText(): MutableComponent = Component.translatable(
        "gtohjs.wireless_energy.infinite_animated",
        Component.literal(rainbow("Infinite")),
        Component.literal(rainbow("无限"))
    )

    @JvmStatic
    fun unitName(): MutableComponent =
        Component.translatable("gtohjs.wireless_energy.unit_name", infiniteText())

    @JvmStatic
    fun decorateCapacity(original: Supplier<Component>, tower: MultiblockControllerMachine): Supplier<Component> =
        Supplier {
            if (usesInfiniteCapacity(tower)) Component.translatable("gtceu.electric.energy_exact", infiniteText())
            else original.get()
        }

    @JvmStatic
    fun decorateThroughput(original: Supplier<Component>, tower: MultiblockControllerMachine): Supplier<Component> =
        Supplier {
            if (usesInfiniteCapacity(tower)) {
                Component.translatable(
                    "gtocore.machine.wireless_energy_substation.throughput.value",
                    Component.translatable("gtceu.electric.power", infiniteText())
                )
            } else original.get()
        }

    @JvmStatic
    fun decorateStorageUnits(original: Supplier<Component>, tower: MultiblockControllerMachine): Supplier<Component> =
        Supplier {
            val nativeUnits = original.get()
            if (!usesInfiniteCapacity(tower)) return@Supplier nativeUnits
            val count = AdaptiveTowerStructure.infiniteUnitCount(tower)
            val infiniteUnits = Component.translatable(
                "gtocore.machine.wireless_energy_substation.unit_count", unitName(), count
            )
            if (nativeUnits == MultiblockPage.NO_VALUE) infiniteUnits
            else nativeUnits.copy().append(" ").append(infiniteUnits)
        }

    private fun usesInfiniteCapacity(tower: MultiblockControllerMachine): Boolean =
        tower.isFormed && AdaptiveTowerStructure.hasInfiniteUnit(tower) &&
            InfiniteWirelessEnergyLifecycle.towerCapacity(tower) >= InfiniteWirelessEnergyUnitBlock.CAPACITY

    // The signed dev33 GTOElements infinity label uses this full_color binding.
    private fun rainbow(text: String): String = Dev33StringUtils.`ㅤࣺ࣬ࣾ`(text)
}
