package com.gtohjs.machine

import com.gregtechceu.gtceu.api.GTValues
import com.gregtechceu.gtceu.api.blockentity.MetaMachineBlockEntity
import com.gregtechceu.gtceu.api.machine.feature.IExplosionMachine
import com.gregtechceu.gtceu.api.machine.feature.IRecipeLogicMachine
import com.gregtechceu.gtceu.api.machine.trait.NotifiableInventory
import com.gregtechceu.gtceu.api.machine.trait.NotifiableStackInventory
import com.gto.datasynclib.annotations.SaveToDisk
import com.gtocore.api.machine.part.IHeatContainerPart
import com.gtohjs.machine.ElectromagneticThermalControlUI.TemperatureHost
import com.gtolib.api.machine.heat.HeatHandler
import com.gtolib.api.machine.part.WorkableAmountConfigurationPartMachine
import com.lowdragmc.lowdraglib.gui.widget.Widget
import net.minecraft.core.Direction
import net.minecraft.network.chat.Component
import net.minecraft.world.InteractionHand
import net.minecraft.world.InteractionResult
import net.minecraft.world.entity.player.Player
import net.minecraft.world.phys.BlockHitResult
import java.util.function.Predicate
import kotlin.math.max
import kotlin.math.min

/** A configurable MV heat hatch whose selected Kelvin temperature is exposed to GTO heat recipes. */
class ElectromagneticThermalControlHatchPartMachine
    (holder: MetaMachineBlockEntity?) :
    WorkableAmountConfigurationPartMachine(holder, GTValues.MV, 0L, MAX_TEMPERATURE), IHeatContainerPart,
    IExplosionMachine, TemperatureHost {
    @field:SaveToDisk
    private val heatContainer: HeatHandler

    @field:SaveToDisk
    private var storedHeatOutputFacing: Direction? = Direction.UP

    init {
        current = DEFAULT_TEMPERATURE
        heatContainer = HeatHandler(
            holder, MAX_TEMPERATURE,
            ElectromagneticThermalUnits.HEAT_CAPACITY, 4.0, 0.01
        )
        ElectromagneticThermalUnits.configureKelvinScale(heatContainer)
        heatContainer.setSideIOCondition(Predicate { side: Direction? -> side == getFrontFacing() })
        heatContainer.addChangedListener(Runnable {
            ElectromagneticThermalUnits.configureKelvinScale(heatContainer)
            val configuredTemperature = this.configuredTemperature
            val configuredHeat = ElectromagneticThermalUnits.toHeatUnits(configuredTemperature)
            if (heatContainer.getCurrentHeat() != configuredHeat) {
                heatContainer.setCurrentHeat(configuredHeat)
            }
            for (controller in getControllers()) {
                if (controller is IRecipeLogicMachine) {
                    controller.getRecipeLogic().updateTickSubscription()
                }
            }
        })
    }

    override fun onLoad() {
        super.onLoad()
        heatContainer.onLoad()
        ElectromagneticThermalUnits.configureKelvinScale(heatContainer)
        onAmountChange(getCurrent())
    }

    override fun onUnload() {
        super.onUnload()
        heatContainer.onUnLoad()
    }

    override fun onAmountChange(amount: Long) {
        val selected = max(0L, min(MAX_TEMPERATURE, amount))
        ElectromagneticThermalUnits.configureKelvinScale(heatContainer)
        heatContainer.setCurrentHeat(ElectromagneticThermalUnits.toHeatUnits(selected))
    }

    override fun getHeatContainer(): HeatHandler {
        return heatContainer
    }

    val configuredTemperature: Long
        get() = getCurrent()

    override fun getTargetTemperature(): Long {
        return this.configuredTemperature
    }

    override fun setTargetTemperature(target: Long) {
        if (isRemote()) return
        val next = max(0L, min(MAX_TEMPERATURE, target))
        if (next == this.configuredTemperature) return
        current = next
        onAmountChange(next)
        onChanged()
        requestSync()
    }

    fun restoreMachineSettings(temperature: Long, outputFacing: Direction?) {
        current = max(0L, min(MAX_TEMPERATURE, temperature))
        storedHeatOutputFacing = if (outputFacing == null) Direction.UP else outputFacing
        onAmountChange(current)
        onChanged()
    }

    fun getStoredHeatOutputFacing(): Direction {
        return (if (storedHeatOutputFacing == null) net.minecraft.core.Direction.UP else storedHeatOutputFacing)!!
    }

    override fun createUIWidget(): Widget {
        return ElectromagneticThermalControlUI.createTemperatureWidget(this)
    }

    /** Interrupts the attached controller and destroys all item/fluid contents before conversion. */
    fun destroyContentsForFormSwitch() {
        for (trait in getTraits()) {
            when (trait) {
                is NotifiableInventory<*> -> trait.storage.clear()
                is NotifiableStackInventory -> trait.storage.clear()
            }
        }
        for (controller in getControllers()) {
            if (controller is IRecipeLogicMachine) {
                controller.getRecipeLogic().interruptRecipe()
                controller.getRecipeLogic().updateTickSubscription()
            }
        }
    }

    override fun onScrewdriverClick(
        player: Player, hand: InteractionHand,
        gridSide: Direction, hitResult: BlockHitResult
    ): InteractionResult {
        if (player.isShiftKeyDown()) return InteractionResult.PASS
        if (isRemote()) return InteractionResult.SUCCESS
        if (ElectromagneticThermalModeSwitcher.toMachine(this)) {
            player.displayClientMessage(
                Component.translatable(
                    "gtohjs.machine.electromagnetic_thermal_control.switched_machine"
                ), true
            )
            return InteractionResult.CONSUME
        }
        return InteractionResult.FAIL
    }

    companion object {
        const val MAX_TEMPERATURE: Long = 3600L
        const val DEFAULT_TEMPERATURE: Long = 300L
    }
}
