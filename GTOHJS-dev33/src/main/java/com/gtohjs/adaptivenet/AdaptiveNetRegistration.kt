package com.gtohjs.adaptivenet

import com.gregtechceu.gtceu.api.GTValues
import com.gregtechceu.gtceu.api.blockentity.MetaMachineBlockEntity
import com.gregtechceu.gtceu.api.machine.MachineDefinition
import com.gregtechceu.gtceu.api.machine.multiblock.PartAbility
import com.gregtechceu.gtceu.api.registry.GTRegistries
import com.gregtechceu.gtceu.client.renderer.machine.WorkableCasingMachineRenderer
import com.gtocore.utils.register.MachineRegisterUtils
import com.gtohjs.client.renderer.ManipulatorCasingRenderer
import net.minecraft.resources.ResourceLocation
import java.util.function.Function
import java.util.function.Supplier
import kotlin.concurrent.Volatile

/** Registers the adaptive terminal and four dev33 grid hatch definitions. */
object AdaptiveNetRegistration {
    @JvmField
    val TERMINAL = PartAbility("adaptive_net_terminal", "block.gtocore.adaptive_net_energy_terminal")
    private val IDS = arrayOf(
        "adaptive_net_energy_input_hatch", "adaptive_net_energy_output_hatch",
        "adaptive_net_laser_target_hatch", "adaptive_net_laser_source_hatch",
        "adaptive_net_energy_terminal"
    )
    private val CASING: ResourceLocation = ManipulatorCasingRenderer.CASING
    private val ENERGY_FRONT = ResourceLocation.parse("gtmthings:block/machine/part/wireless_energy_hatch")
    private val LASER_FRONT = ResourceLocation.parse("gtmthings:block/machine/part/wireless_laser_hatch.target")
    private val TERMINAL_FRONT = ResourceLocation.parse("gtmthings:block/machines/wireless_energy_monitor")

    @Volatile
    private var registered = false

    @Synchronized
    @JvmStatic
    fun register() {
        if (registered) return
        for (id in IDS) {
            check(
                GTRegistries.MACHINES.get(ResourceLocation.parse("gtocore:$id")) == null
            ) { "Adaptive network machine collision: " + id }
        }
        hatch(
            IDS[0], "自适配电网能源仓", "Adaptive Grid Energy Input Hatch",
            AdaptiveTemplateRegistry.Family.ENERGY_INPUT, PartAbility.INPUT_ENERGY, ENERGY_FRONT
        )
        hatch(
            IDS[1], "自适配电网动力仓", "Adaptive Grid Power Output Hatch",
            AdaptiveTemplateRegistry.Family.POWER_OUTPUT, PartAbility.OUTPUT_ENERGY, ENERGY_FRONT
        )
        hatch(
            IDS[2], "自适配电网激光靶仓", "Adaptive Grid Laser Target Hatch",
            AdaptiveTemplateRegistry.Family.LASER_TARGET, PartAbility.INPUT_LASER, LASER_FRONT
        )
        hatch(
            IDS[3], "自适配电网激光源仓", "Adaptive Grid Laser Source Hatch",
            AdaptiveTemplateRegistry.Family.LASER_SOURCE, PartAbility.OUTPUT_LASER, LASER_FRONT
        )
        MachineRegisterUtils.machine(
            IDS[4],
            "自适配电网系统终端",
            Function { holder: MetaMachineBlockEntity -> AdaptiveNetTerminalPartMachine(holder) })
            .langValue("Adaptive Grid Terminal").tier(GTValues.LV).allRotation()
            .abilities(TERMINAL)
            .renderer(Supplier { WorkableCasingMachineRenderer(CASING, TERMINAL_FRONT, false) })
            .register()
        registered = true
    }

    private fun hatch(
        id: String?, chinese: String?, english: String?,
        family: AdaptiveTemplateRegistry.Family,
        ability: PartAbility, front: ResourceLocation?
    ): MachineDefinition {
        return MachineRegisterUtils.machine(
            id, chinese,
            Function { holder: MetaMachineBlockEntity -> AdaptiveNetHatchPartMachine(holder, family) })
            .langValue(english).tier(GTValues.LV).allRotation().abilities(ability)
            .renderer(Supplier { ManipulatorCasingRenderer(GTValues.LV, front) }).register()
    }

    @JvmStatic
    fun validateLoaded() {
        check(registered) { "Adaptive network registration did not run" }
        for (id in IDS) {
            checkNotNull(
                GTRegistries.MACHINES.get(ResourceLocation.parse("gtocore:$id"))
            ) { "Adaptive network machine is missing: " + id }
        }
        AdaptiveTemplateRegistry.build()
    }
}
