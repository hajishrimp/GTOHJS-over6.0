package com.gtohjs.adaptivenet

import com.gregtechceu.gtceu.api.GTValues
import com.gregtechceu.gtceu.api.blockentity.MetaMachineBlockEntity
import com.gregtechceu.gtceu.api.capability.IEnergyInfoProvider
import com.gregtechceu.gtceu.api.gui.fancy.TabsWidget
import com.gregtechceu.gtceu.api.machine.feature.IFancyUIMachine
import com.gregtechceu.gtceu.api.machine.feature.IMachineLife
import com.gregtechceu.gtceu.api.machine.multiblock.MultiblockControllerMachine
import com.gregtechceu.gtceu.api.machine.multiblock.part.MultiblockPartMachine
import com.gregtechceu.gtceu.api.transfer.key.StackInventory
import com.gregtechceu.gtceu.uipro.LayoutStyle
import com.gregtechceu.gtceu.uipro.elements.Form
import com.gregtechceu.gtceu.uipro.elements.ItemSlot
import com.gregtechceu.gtceu.uipro.elements.NumberField
import com.gregtechceu.gtceu.uipro.elements.SlotGrid
import com.gregtechceu.gtceu.uiwidgets.display.MachineDisplay
import com.gregtechceu.gtceu.utils.FormattingUtil
import com.gto.datasynclib.annotations.SaveToDisk
import com.gtohjs.adaptivenet.AdaptiveTeamAccess.sameTeam
import com.gtohjs.client.renderer.AdaptiveNetFrequencyIcon
import com.lowdragmc.lowdraglib.gui.texture.IGuiTexture
import com.lowdragmc.lowdraglib.gui.texture.ResourceTexture
import com.lowdragmc.lowdraglib.gui.widget.Widget
import com.suried.gtoutils.schedule.Task
import net.minecraft.ChatFormatting
import net.minecraft.core.GlobalPos
import net.minecraft.network.chat.Component
import net.minecraft.network.chat.Style
import net.minecraft.resources.ResourceLocation
import net.minecraft.server.level.ServerLevel
import net.minecraft.world.Containers
import net.minecraft.world.InteractionHand
import net.minecraft.world.entity.player.Player
import net.minecraft.world.item.ItemStack
import net.minecraft.world.phys.BlockHitResult
import java.util.UUID
import java.util.function.Supplier
import java.util.function.UnaryOperator
import kotlin.math.min

/** Tower-only frequency and four physical templates shared by hatches on that frequency. */
class AdaptiveNetTerminalPartMachine(holder: MetaMachineBlockEntity) :
    MultiblockPartMachine(holder), IFancyUIMachine, IMachineLife {
    @field:SaveToDisk
    private var frequency: Long = 0

    // StackInventory uses the original slot-indexed item payload and GTM's legacy decoder.
    @field:SaveToDisk
    private val templates: StackInventory = object : StackInventory(FAMILIES.size) {
        override fun isItemValid(slot: Int, stack: ItemStack): Boolean {
            val family = FAMILIES.getOrNull(slot) ?: return false
            return AdaptiveTemplateRegistry.of(stack, family) != null
        }
    }
    private var reservationSubscription: Task? = null

    init {
        templates.setOnContentsChanged {
            if (!isRemote()) {
                onChanged()
                requestSync()
            }
        }
    }

    fun frequency(): Long = frequency

    fun tower(): MultiblockControllerMachine? {
        for (controller in getControllers()) {
            if (controller is MultiblockControllerMachine && controller.isFormed() &&
                controller.getDefinition().getId() == TOWER_ID
            ) return controller
        }
        return null
    }

    fun towerOwner(): UUID? = tower()?.getOwnerUUID()

    fun globalPos(): GlobalPos? {
        val level = getLevel() as? ServerLevel ?: return null
        return GlobalPos.of(level.dimension(), getPos())
    }

    override fun onLoad() {
        super.onLoad()
        val level = getLevel()
        if (level is ServerLevel && frequency > 0) {
            val position = globalPos()
            if (position != null) FrequencyRegistry.get(level.getServer()).rebind(
                frequency, frequency, FrequencyRegistry.Entry(position, towerOwner())
            )
        }
        if (!isRemote()) reservationSubscription = subscribeServerTick(
            reservationSubscription, Runnable { this.refreshReservation() }, 20
        )
    }

    override fun onUnload() {
        reservationSubscription = Task.cancel(reservationSubscription)
        super.onUnload()
    }

    private fun refreshReservation() {
        val level = getLevel() as? ServerLevel ?: return
        if (frequency <= 0) return
        val owner = towerOwner() ?: return
        val position = globalPos() ?: return
        val registry = FrequencyRegistry.get(level.getServer())
        val saved = registry.reserved(frequency)
        if (saved != null && saved.terminal == position && owner != saved.owner) {
            registry.rebind(frequency, frequency, FrequencyRegistry.Entry(position, owner))
        }
    }

    override fun onMachineRemoved() {
        reservationSubscription = Task.cancel(reservationSubscription)
        val level = getLevel() as? ServerLevel ?: return
        val position = globalPos()
        if (position != null) FrequencyRegistry.get(level.getServer()).release(frequency, position)
        val pos = getPos()
        for (i in 0..<templates.getSlots()) {
            val stack = templates.getStackInSlot(i)
            if (!stack.isEmpty()) {
                Containers.dropItemStack(
                    level, pos.getX().toDouble(), pos.getY().toDouble(), pos.getZ().toDouble(), stack.copy()
                )
                templates.setStackInSlot(i, ItemStack.EMPTY)
            }
        }
    }

    fun setFrequency(player: Player, next: Long): Boolean {
        val level = getLevel() as? ServerLevel ?: return false
        if (next < 0 || !canConfigure(player)) return false
        val position = globalPos() ?: return false
        if (!FrequencyRegistry.get(level.getServer()).rebind(
                frequency, next, FrequencyRegistry.Entry(position, towerOwner())
            )
        ) {
            player.displayClientMessage(Component.translatable("gtocore.adaptive_net.frequency_taken"), true)
            return false
        }
        frequency = next
        onChanged()
        requestSync()
        return true
    }

    fun canConfigure(player: Player): Boolean {
        if (isRemoved()) return false
        var owner = towerOwner()
        val level = getLevel()
        if (owner == null && level is ServerLevel) {
            owner = FrequencyRegistry.get(level.getServer()).reserved(frequency)?.owner
        }
        return owner == null || sameTeam(owner, player.getUUID())
    }

    override fun shouldOpenUI(player: Player, hand: InteractionHand?, hit: BlockHitResult?): Boolean {
        return canConfigure(player)
    }

    @JvmRecord
    data class Power(val tier: Int, val voltage: Long, val amperage: Long, val euPerTick: Long) {
        fun bufferCapacity(): Long {
            return if (euPerTick > Long.MAX_VALUE / 64) Long.MAX_VALUE else euPerTick * 64
        }

        fun voltageText(): Component {
            if (voltage == 0L) return Component.literal("--").withStyle(ChatFormatting.GRAY)
            return Component.translatable(
                "gtocore.adaptive_net.voltage_tier",
                GTValues.VN[tier], FormattingUtil.formatNumbers(voltage)
            ).withStyle(UnaryOperator { style: Style? -> style!!.withColor(GTValues.VCM[tier]) })
        }
    }

    fun power(family: AdaptiveTemplateRegistry.Family?): Power {
        val slot = FAMILIES.indexOf(family)
        require(slot >= 0) { "Unsupported adaptive template family: " + family }
        val stack = templates.getStackInSlot(slot)
        val spec = AdaptiveTemplateRegistry.of(stack, family)
        if (spec == null || spec.voltage <= 0) return Power(0, 0, 0, 0)
        val voltage = spec.voltage
        val amps = min(saturatedProduct(spec.amperage, stack.getCount().toLong()), Long.MAX_VALUE / voltage)
        return Power(spec.tier, voltage, amps, voltage * amps)
    }

    override fun createUIWidget(): Widget = MachineDisplay.page(this, this::addDisplayText)

    private fun addDisplayText(lines: MutableList<Component>) {
        if (isRemote()) return
        val connectedTower = tower()?.takeIf { it.getOwnerUUID() != null }
        val grid = connectedTower as? IEnergyInfoProvider
        val input = grid?.getInputPerSec()?.div(TICKS_PER_SECOND)
        val output = grid?.getOutputPerSec()?.div(TICKS_PER_SECOND)
        val net = if (input != null && output != null) input - output else null
        lines.add(Component.translatable("gtocore.adaptive_net.frequency", frequency))
        lines.add(
            Component.translatable(
                if (connectedTower == null) "gtocore.adaptive_net.no_tower" else "gtocore.adaptive_net.connected"
            ).withStyle(if (connectedTower == null) ChatFormatting.RED else ChatFormatting.GREEN)
        )
        lines.add(Component.translatable("gtocore.adaptive_net.grid_input", formatRate(input)))
        lines.add(Component.translatable("gtocore.adaptive_net.grid_output", formatRate(output)))
        lines.add(Component.translatable("gtocore.adaptive_net.grid_net", formatRate(net)))
        for (family in FAMILIES) {
            val configured = power(family)
            lines.add(
                Component.translatable(
                    "gtocore.adaptive_net.template_configuration",
                    Component.translatable("gtocore.adaptive_net.family." + family.name.lowercase()),
                    configured.voltageText(), configured.amperage,
                    FormattingUtil.formatNumbers(configured.euPerTick),
                    FormattingUtil.formatNumbers(configured.bufferCapacity())
                )
            )
        }
    }

    private fun formatRate(value: Double?): String = value?.let { FormattingUtil.formatNumbers(it) } ?: "--"

    override fun attachSideTabs(tabs: TabsWidget) {
        super<IFancyUIMachine>.attachSideTabs(tabs)
        tabs.attachSubTab(
            AdaptiveNetTab(
                Component.translatable("gtocore.adaptive_net.frequency_page"),
                AdaptiveNetFrequencyIcon, Supplier { frequencyPage() }
            )
        )
        tabs.attachSubTab(
            AdaptiveNetTab(
                Component.translatable("gtocore.adaptive_net.adaptive_page"),
                ADAPTIVE_ICON, Supplier { templatePage() }
            )
        )
    }

    private fun frequencyPage(): Widget {
        val page = Form.page()
        val field = NumberField.ofLong(
            LayoutStyle.AUTO, { frequency() },
            { next -> page.gui?.entityPlayer?.let { setFrequency(it, next) } },
            0L, Long.MAX_VALUE
        )
        return page.addChild(Form.numberRow(Component.translatable("gtocore.adaptive_net.frequency_page"), field))
    }

    private fun templatePage(): Widget {
        val page = Form.page()
        val slots = SlotGrid.of(FAMILIES.size, FAMILIES.size) { index ->
            ItemSlot.of(templates, index).disabled(
                { page.gui?.entityPlayer?.let { !canConfigure(it) } ?: true }, null
            )
        }
        return page.addChildren(
            slots, Form.label(Component.translatable("gtocore.adaptive_net.template_hint"))
        )
    }

    companion object {
        private const val TICKS_PER_SECOND = 20.0
        private val TOWER_ID = ResourceLocation.parse("gtocore:wireless_energy_substation")
        private val ADAPTIVE_ICON: IGuiTexture = ResourceTexture("gtohjs:textures/gui/dev15_widget_icons.png")
            .getSubTexture(0.25, 16.0 / 45, 0.25, 1.0 / 45)
        private val FAMILIES = arrayOf(
            AdaptiveTemplateRegistry.Family.POWER_OUTPUT,
            AdaptiveTemplateRegistry.Family.ENERGY_INPUT,
            AdaptiveTemplateRegistry.Family.LASER_SOURCE,
            AdaptiveTemplateRegistry.Family.LASER_TARGET
        )

        private fun saturatedProduct(first: Long, second: Long): Long {
            try {
                return Math.multiplyExact(first, second)
            } catch (ignored: ArithmeticException) {
                return Long.MAX_VALUE
            }
        }
    }
}
