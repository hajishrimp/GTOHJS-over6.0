package com.gtohjs.machine

import com.gregtechceu.gtceu.api.GTValues
import com.gregtechceu.gtceu.api.blockentity.MetaMachineBlockEntity
import com.gregtechceu.gtceu.api.capability.GTCapability
import com.gregtechceu.gtceu.api.gui.fancy.TabsWidget
import com.suried.gtoutils.schedule.Task
import com.gregtechceu.gtceu.api.machine.TieredMachine
import com.gregtechceu.gtceu.api.machine.feature.IExplosionMachine
import com.gregtechceu.gtceu.api.machine.feature.IFancyUIMachine
import com.gto.datasynclib.annotations.SaveToDisk
import com.gto.datasynclib.annotations.SyncToClient
import com.gtolib.api.capability.IHeatContainer
import com.gtolib.api.machine.heat.HeatHandler
import com.gtolib.api.machine.heat.feature.IHeatContainerMachine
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

/** Unpowered standalone form that holds its configured thermal condition exactly. */
class ElectromagneticThermalControlMachine(holder: MetaMachineBlockEntity) : TieredMachine(holder, GTValues.MV),
    IFancyUIMachine, IHeatContainerMachine, IExplosionMachine, ElectromagneticThermalControlUI.Host {
    @field:SaveToDisk
    @field:SyncToClient
    private val heatContainer: HeatHandler

    @field:SaveToDisk(defaultValue = "300")
    @field:SyncToClient(scheduleUpdate = true)
    private var targetTemperature: Long = DEFAULT_TEMPERATURE

    @field:SaveToDisk
    @field:SyncToClient(scheduleUpdate = true)
    private var heatOutputFacing: Direction? = Direction.UP

    private var temperatureSubscription: Task? = null

    init {
        heatContainer = HeatHandler(
            holder, MAX_TEMPERATURE,
            ElectromagneticThermalUnits.HEAT_CAPACITY, 4.0, 0.01
        )
        ElectromagneticThermalUnits.configureKelvinScale(heatContainer)
        heatContainer.setSideIOCondition(Predicate { side: Direction? -> side == getHeatOutputFacing() })
        heatContainer.addChangedListener(Runnable { this.lockTemperature() })
    }

    override fun isRemote(): Boolean = super<TieredMachine>.isRemote()

    override fun onLoad() {
        super.onLoad()
        heatContainer.onLoad()
        ElectromagneticThermalUnits.configureKelvinScale(heatContainer)
        if (!isRemote()) {
            lockTemperature()
            temperatureSubscription = subscribeServerTick(
                temperatureSubscription, Runnable { this.lockTemperature() }, 1
            )
        }
    }

    override fun onUnload() {
        temperatureSubscription = Task.cancel(temperatureSubscription)
        heatContainer.onUnLoad()
        super.onUnload()
    }

    override fun <T> getGTCapability(
        capability: Class<T?>,
        side: Direction?
    ): Any? {
        if (capability == IHeatContainer::class.java) {
            return if (testHeatCapability(side)) heatContainer else GTCapability.EMPTY
        }
        return super<TieredMachine>.getGTCapability<T?>(capability, side)
    }

    override fun getHeatContainer(): HeatHandler {
        return heatContainer
    }

    override fun getTargetTemperature(): Long {
        return targetTemperature
    }

    override fun setTargetTemperature(target: Long) {
        if (isRemote()) return
        val next = max(0L, min(MAX_TEMPERATURE, target))
        if (next == targetTemperature) {
            lockTemperature()
            return
        }
        targetTemperature = next
        lockTemperature()
        onChanged()
        requestSync()
    }

    override fun getHeatOutputFacing(): Direction {
        return (if (heatOutputFacing == null) net.minecraft.core.Direction.UP else heatOutputFacing)!!
    }

    override fun setHeatOutputFacing(direction: Direction?) {
        if (isRemote()) return
        val next = if (direction == null) Direction.UP else direction
        if (next == getHeatOutputFacing()) return
        heatOutputFacing = next
        clearDirectionCache()
        onChanged()
        requestSync()
    }

    private fun lockTemperature() {
        if (isRemote()) return
        ElectromagneticThermalUnits.configureKelvinScale(heatContainer)
        val targetHeat = this.targetHeat
        if (heatContainer.getCurrentHeat() != targetHeat) {
            heatContainer.setCurrentHeat(targetHeat)
        }
    }

    private val targetHeat: Long
        get() = ElectromagneticThermalUnits.toHeatUnits(targetTemperature)

    fun restoreSettings(target: Long, outputFacing: Direction?) {
        targetTemperature = max(0L, min(MAX_TEMPERATURE, target))
        heatOutputFacing = if (outputFacing == null) Direction.UP else outputFacing
        lockTemperature()
        clearDirectionCache()
        onChanged()
        requestSync()
    }

    override fun onScrewdriverClick(
        player: Player, hand: InteractionHand,
        gridSide: Direction, hitResult: BlockHitResult
    ): InteractionResult {
        if (player.isShiftKeyDown()) return InteractionResult.PASS
        if (isRemote()) return InteractionResult.SUCCESS
        val switched = ElectromagneticThermalModeSwitcher.toHatch(this)
        if (!switched) return InteractionResult.FAIL
        player.displayClientMessage(
            Component.translatable(
                "gtohjs.machine.electromagnetic_thermal_control.switched_hatch"
            ), true
        )
        return InteractionResult.CONSUME
    }

    override fun createUIWidget(): Widget {
        return ElectromagneticThermalControlUI.createTemperatureWidget(this)
    }

    override fun attachSideTabs(sideTabs: TabsWidget) {
        super<IFancyUIMachine>.attachSideTabs(sideTabs)
        ElectromagneticThermalControlUI.attachHeatOutputControls(sideTabs, this, this)
    }

    companion object {
        @JvmField
        val MAX_TEMPERATURE: Long = ElectromagneticThermalControlHatchPartMachine.Companion.MAX_TEMPERATURE
        @JvmField
        val DEFAULT_TEMPERATURE: Long = ElectromagneticThermalControlHatchPartMachine.Companion.DEFAULT_TEMPERATURE
    }
}
