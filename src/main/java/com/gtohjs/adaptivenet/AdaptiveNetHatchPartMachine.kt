package com.gtohjs.adaptivenet

import com.gregtechceu.gtceu.api.blockentity.MetaMachineBlockEntity
import com.gregtechceu.gtceu.api.capability.GTCapability
import com.gregtechceu.gtceu.api.machine.feature.IMachineLife
import com.gregtechceu.gtceu.api.machine.multiblock.part.WorkableTieredIOPartMachine
import com.gregtechceu.gtceu.api.machine.trait.NotifiableEnergyContainer
import com.gregtechceu.gtceu.api.machine.trait.NotifiableLaserContainer
import com.gregtechceu.gtceu.api.recipe.handler.IO
import com.gregtechceu.gtceu.uiwidgets.display.MachineDisplay
import com.gregtechceu.gtceu.uiwidgets.multiblock.ControlPanel
import com.gregtechceu.gtceu.utils.FormattingUtil
import com.gto.datasynclib.annotations.SaveToDisk
import com.gto.datasynclib.annotations.SyncToClient
import com.gtohjs.adaptivenet.AdaptiveNetTerminalPartMachine.Power
import com.gtohjs.adaptivenet.NetDataStickBehavior.tryBindOnPlacement
import com.lowdragmc.lowdraglib.gui.widget.Widget
import net.minecraft.core.Direction
import net.minecraft.network.chat.Component
import net.minecraft.server.level.ServerLevel
import net.minecraft.world.InteractionHand
import net.minecraft.world.entity.LivingEntity
import net.minecraft.world.entity.player.Player
import net.minecraft.world.item.ItemStack
import net.minecraft.world.phys.BlockHitResult
import java.util.UUID
import java.util.function.Consumer
import java.util.function.Predicate
import kotlin.math.max
import kotlin.math.min

/** Four adaptive energy hatches transfer through the dev33 grid of the bound tower. */
class AdaptiveNetHatchPartMachine(holder: MetaMachineBlockEntity, private val family: AdaptiveTemplateRegistry.Family) :
    WorkableTieredIOPartMachine(
        holder, 1, if (isOutput(
                family
            )
        ) IO.OUT else IO.IN
    ), IMachineLife {
    @field:SaveToDisk
    private val container: NotifiableEnergyContainer

    @field:SaveToDisk
    @field:SyncToClient
    private var frequency: Long = 0

    @field:SaveToDisk
    @field:SyncToClient
    private var connected = false

    @field:SyncToClient
    private var configuredTier = 0

    @field:SyncToClient
    private var effectiveRate: Long = 0

    @field:SaveToDisk
    private var placedOwner: UUID? = null

    @field:SaveToDisk
    private var priority = 2
    private var applied: Power = ZERO
    private var wirelessPort: AdaptiveWirelessPort? = null

    init {
        container = if (isLaser(family))
            NotifiableLaserContainer(this, 0, 0, 0, 0, 0)
        else
            NotifiableEnergyContainer(this, 0, 0, 0, 0, 0)
        container.setCapabilityValidator(Predicate { side: Direction? -> side == null })
        container.setSideInputCondition(Predicate { side: Direction? -> false })
        container.setSideOutputCondition(Predicate { side: Direction? -> false })
    }

    fun frequency(): Long {
        return frequency
    }

    fun connected(): Boolean {
        return connected
    }

    override fun getTier(): Int {
        return configuredTier
    }

    fun family(): AdaptiveTemplateRegistry.Family {
        return family
    }

    fun appliedPower(): Power {
        return applied
    }

    fun bufferedEnergy(): Long {
        return container.getEnergyStored()
    }

    fun bufferCapacity(): Long {
        return container.getEnergyCapacity()
    }

    fun priority(): Int {
        return priority
    }

    fun effectiveThroughput(): Long {
        return effectiveRate
    }

    fun setPriority(next: Int) {
        val bounded = max(0, min(4, next))
        if (priority == bounded) return
        priority = bounded
        wirelessPort?.setPriority(bounded)
        if (!isRemote()) AdaptiveLedgerScheduler.priorityChanged()
        onChanged()
        requestSync()
    }

    override fun shouldOpenUI(player: Player, hand: InteractionHand?, hit: BlockHitResult?): Boolean {
        return placedOwner == null || placedOwner == player.getUUID() || sameTeam(player.getUUID())
    }

    override fun <T> getGTCapability(cap: Class<T?>, side: Direction?): Any? {
        if (side == null && cap == (if (isLaser(family)) GTCapability.LASER else GTCapability.ENERGY_CONTAINER)) {
            return container
        }
        return super<WorkableTieredIOPartMachine>.getGTCapability<T?>(cap, side)
    }

    override fun onLoad() {
        super.onLoad()
        if (!isRemote()) {
            if (placedOwner == null) placedOwner = getOwnerUUID()
            AdaptiveLedgerScheduler.register(this)
        }
    }

    override fun onUnload() {
        if (!isRemote()) {
            AdaptiveLedgerScheduler.unregister(this)
            releasePort()
        }
        super.onUnload()
    }

    override fun onMachineRemoved() {
        disconnect()
        if (!isRemote()) AdaptiveLedgerScheduler.unregister(this)
    }

    override fun onMachinePlaced(placer: LivingEntity?, stack: ItemStack?) {
        if (placer != null) placedOwner = placer.getUUID()
        if (placer is Player && !tryBindOnPlacement(placer, this)) {
            changeFrequency(0)
        }
    }

    fun setFrequency(player: Player, next: Long): Boolean {
        // Flash writes must be positive; zero remains an explicit UI-only disconnect.
        val level = getLevel() as? ServerLevel ?: return false
        if (next <= 0 || !sameTeam(player.getUUID())) return false
        val entry: FrequencyRegistry.Entry? = FrequencyRegistry.get(level.getServer()).reserved(next)
        if (entry == null || entry.owner == null || !sameTeam(entry.owner)) return false
        changeFrequency(next)
        return true
    }

    private fun changeFrequency(next: Long) {
        val level = getLevel() as? ServerLevel ?: return
        if (next < 0) return
        val entry: FrequencyRegistry.Entry? = FrequencyRegistry.get(level.getServer()).reserved(next)
        if (next != 0L && (entry == null || !sameTeam(entry.owner))) return
        frequency = next
        disconnect()
        onChanged()
        requestSync()
        tickNetwork()
    }

    private fun sameTeam(owner: UUID?): Boolean {
        return owner != null && placedOwner != null && AdaptiveTeamAccess.sameTeam(owner, placedOwner!!)
    }

    fun tickNetwork() {
        val level = getLevel() as? ServerLevel ?: return
        val connection: FrequencyRegistry.Connection? =
            FrequencyRegistry.get(level.getServer()).active(frequency, level.getServer())
        val towerOwner = connection?.tower?.getOwnerUUID()
        val towerLevel = connection?.tower?.getLevel() as? ServerLevel
        if (connection == null || towerOwner == null || towerLevel == null || !sameTeam(towerOwner)) {
            disconnect()
            return
        }
        val spec = connection.terminal.power(family)
        if (!connected || spec != applied) {
            connected = true
            applySpec(spec)
            requestSync()
        }
        val port = if (spec.euPerTick > 0) {
            val current = wirelessPort
            if (current != null && current.matches(towerOwner, towerLevel, spec.tier)) {
                current
            } else {
                releasePort()
                AdaptiveWirelessPort(towerOwner, towerLevel, spec.tier).also {
                    it.setPriority(priority)
                    wirelessPort = it
                }
            }
        } else {
            releasePort()
            null
        }
        val nextRate = min(applied.euPerTick, port?.transferLimit(io === IO.IN) ?: 0L)
        if (effectiveRate != nextRate) {
            effectiveRate = nextRate
            requestSync()
        }
        if (port != null && isWorkingEnabled()) transfer(port, effectiveRate)
        if (container.getEnergyCapacity() > applied.bufferCapacity()
            && container.getEnergyStored() <= applied.bufferCapacity()
        ) {
            applySpec(applied)
        }
    }

    private fun disconnect() {
        releasePort()
        effectiveRate = 0
        if (connected) {
            connected = false
            // The hatch is a real local buffer. A tower unloading must not void its EU.
            requestSync()
        }
    }

    private fun releasePort() {
        wirelessPort?.release()
        wirelessPort = null
    }

    private fun applySpec(spec: Power) {
        applied = spec
        configuredTier = spec.tier
        // A template change may lower the normal capacity while old EU is still
        // buffered. Keep that energy available to drain instead of deleting it.
        val capacity = max(spec.bufferCapacity(), container.getEnergyStored())
        if (io === IO.IN) container.resetBasicInfo(capacity, spec.voltage, spec.amperage, 0, 0)
        else container.resetBasicInfo(capacity, 0, 0, spec.voltage, spec.amperage)
        // An unconfigured container has IO.NONE and caches NO_DATA in the native
        // part. Discard that cache before controllers rebuild their energy lists.
        setRecipeHandlerUnit(null)
        for (controller in getControllers()) controller.onStructureFormed()
        onChanged()
    }

    private fun transfer(port: AdaptiveWirelessPort, limit: Long) {
        if (limit <= 0) return
        val stored = container.getEnergyStored()
        if (io === IO.IN) {
            val room = container.getEnergyCapacity() - stored
            val requested = min(limit, room)
            if (requested <= 0) return
            val taken = port.withdraw(requested)
            if (taken > 0) container.setEnergyStored(stored + taken)
        } else {
            val requested = min(stored, limit)
            if (requested <= 0) return
            val sent = port.deposit(requested)
            if (sent > 0) container.setEnergyStored(stored - sent)
        }
    }

    override fun createUIWidget(): Widget {
        return MachineDisplay.page(this, ::addDisplayText, Consumer<ControlPanel> { controls ->
            controls.addNumber(
                Component.translatable("gtocore.adaptive_net.frequency_page"),
                { frequency() }, ::changeFrequency, 0L, Long.MAX_VALUE
            )
            controls.addInt(
                Component.translatable("gtocore.adaptive_net.priority_setting"),
                { priority() }, ::setPriority, 0, 4
            )
        })
    }

    private fun addDisplayText(lines: MutableList<Component>) {
        if (isRemote()) return
        lines.add(Component.translatable(if (connected) "gtocore.adaptive_net.connected" else "gtocore.adaptive_net.no_tower"))
        lines.add(
            Component.translatable(
                "gtocore.adaptive_net.template_configuration",
                Component.translatable("gtocore.adaptive_net.family." + family.name.lowercase()),
                applied.voltageText(), applied.amperage, FormattingUtil.formatNumbers(applied.euPerTick),
                FormattingUtil.formatNumbers(applied.bufferCapacity())
            )
        )
        lines.add(
            Component.translatable(
                "gtocore.adaptive_net.buffer_energy",
                FormattingUtil.formatNumbers(bufferedEnergy()), FormattingUtil.formatNumbers(bufferCapacity())
            )
        )
        lines.add(
            Component.translatable(
                "gtocore.adaptive_net.throughput_limit",
                FormattingUtil.formatNumbers(effectiveThroughput())
            )
        )
        if (bufferCapacity() > applied.bufferCapacity()) {
            lines.add(Component.translatable("gtocore.adaptive_net.retained_buffer"))
        }
    }

    companion object {
        private val ZERO = Power(0, 0, 0, 0)

        private fun isOutput(family: AdaptiveTemplateRegistry.Family?): Boolean {
            return family == AdaptiveTemplateRegistry.Family.POWER_OUTPUT ||
                    family == AdaptiveTemplateRegistry.Family.LASER_SOURCE
        }

        private fun isLaser(family: AdaptiveTemplateRegistry.Family?): Boolean {
            return family == AdaptiveTemplateRegistry.Family.LASER_SOURCE ||
                    family == AdaptiveTemplateRegistry.Family.LASER_TARGET
        }
    }
}
