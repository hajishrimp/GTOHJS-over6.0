package com.gtohjs.machine

import com.gregtechceu.gtceu.api.gui.GuiTextures
import com.gregtechceu.gtceu.api.gui.fancy.FancyMachineUIWidget
import com.gregtechceu.gtceu.api.gui.fancy.IFancyUIProvider
import com.gregtechceu.gtceu.api.gui.fancy.TabsWidget
import com.gregtechceu.gtceu.api.machine.MetaMachine
import com.gregtechceu.gtceu.uipro.elements.Form
import com.gregtechceu.gtceu.uipro.elements.NumberField
import com.gregtechceu.gtceu.uiwidgets.number.NumberSettingPage
import com.gregtechceu.gtceu.uiwidgets.side.MachineSide
import com.lowdragmc.lowdraglib.gui.texture.IGuiTexture
import com.lowdragmc.lowdraglib.gui.widget.Widget
import net.minecraft.core.Direction
import net.minecraft.network.chat.Component

/** Shared temperature controls and the standalone form's heat-output tab. */
internal object ElectromagneticThermalControlUI {
    @JvmStatic
    fun createTemperatureWidget(host: TemperatureHost): Widget {
        return NumberSettingPage.create(
            Component.translatable("gtohjs.machine.electromagnetic_thermal_control.target"),
            host::getTargetTemperature,
            host::setTargetTemperature,
            { 0L },
            { ElectromagneticThermalControlHatchPartMachine.MAX_TEMPERATURE },
            *NumberField.DEFAULT_STEPS
        )
    }

    @JvmStatic
    fun attachHeatOutputControls(sideTabs: TabsWidget, machine: MetaMachine, host: Host) {
        sideTabs.attachSubTab(object : IFancyUIProvider {
            override fun getTitle(): Component =
                Component.translatable("gtohjs.machine.electromagnetic_thermal_control.machine_control")

            override fun getTabIcon(): IGuiTexture = GuiTextures.BUTTON_FLUID_OUTPUT

            override fun createMainPage(widget: FancyMachineUIWidget?): Widget {
                val sides = MachineSide.entries
                return Form.page().addChild(Form.choiceRow(
                    Component.translatable("gtohjs.machine.electromagnetic_thermal_control.heat_direction"),
                    sides.size,
                    { index -> Component.translatable(sides[index].translationKey) },
                    { MachineSide.of(machine, host.getHeatOutputFacing()).ordinal },
                    { index -> sides.getOrNull(index)?.let { host.setHeatOutputFacing(it.toDirection(machine)) } }
                ))
            }
        })
    }

    internal interface TemperatureHost {
        fun getTargetTemperature(): Long
        fun setTargetTemperature(target: Long)
    }

    internal interface Host : TemperatureHost {
        fun getHeatOutputFacing(): Direction
        fun setHeatOutputFacing(direction: Direction?)
    }
}
