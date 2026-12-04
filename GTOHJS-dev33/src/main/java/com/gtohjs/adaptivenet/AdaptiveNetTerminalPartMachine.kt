package com.gtohjs.adaptivenet

import com.gregtechceu.gtceu.api.GTValues
import com.gregtechceu.gtceu.api.blockentity.MetaMachineBlockEntity
import com.gregtechceu.gtceu.api.gui.GuiTextures
import com.gregtechceu.gtceu.api.gui.fancy.TabsWidget
import com.gregtechceu.gtceu.api.gui.widget.LongInputWidget
import com.gregtechceu.gtceu.api.gui.widget.SlotWidget
import com.suried.gtoutils.schedule.Task
import com.gregtechceu.gtceu.api.machine.feature.IMachineLife
import com.gregtechceu.gtceu.api.machine.multiblock.part.MultiblockPartMachine
import com.gregtechceu.gtceu.api.transfer.item.CustomItemStackHandler
import com.gregtechceu.gtceu.utils.FormattingUtil
import com.gto.datasynclib.annotations.SaveToDisk
import com.gtocore.common.machine.multiblock.storage.WirelessEnergySubstationMachine
import com.gtohjs.adaptivenet.AdaptiveTeamAccess.sameTeam
import com.gtohjs.client.renderer.AdaptiveNetFrequencyIcon
import com.hepdd.gtmthings.api.gui.widget.AlignComponentPanelWidget
import com.hepdd.gtmthings.api.gui.widget.AlignLabelWidget
import com.hepdd.gtmthings.api.gui.widget.FixedDraggableScrollableWidgetGroup
import com.hepdd.gtmthings.api.misc.WirelessEnergyContainer
import com.hepdd.gtmthings.utils.FormatUtil
import com.lowdragmc.lowdraglib.gui.editor.ColorPattern
import com.lowdragmc.lowdraglib.gui.texture.IGuiTexture
import com.lowdragmc.lowdraglib.gui.texture.ResourceTexture
import com.lowdragmc.lowdraglib.gui.widget.LabelWidget
import com.lowdragmc.lowdraglib.gui.widget.Widget
import com.lowdragmc.lowdraglib.gui.widget.WidgetGroup
import net.minecraft.ChatFormatting
import net.minecraft.core.GlobalPos
import net.minecraft.network.chat.Component
import net.minecraft.network.chat.Style
import net.minecraft.server.level.ServerLevel
import net.minecraft.world.Containers
import net.minecraft.world.InteractionHand
import net.minecraft.world.entity.player.Player
import net.minecraft.world.item.ItemStack
import net.minecraft.world.phys.BlockHitResult
import java.util.*
import java.util.function.Consumer
import java.util.function.Supplier
import java.util.function.UnaryOperator
import kotlin.math.min

/** Tower-only frequency and four physical template slots for the 0.5.6 ledger. */
class AdaptiveNetTerminalPartMachine(holder: MetaMachineBlockEntity) : MultiblockPartMachine(holder), IMachineLife {
    @field:SaveToDisk
    private var frequency: Long = 0

    @field:SaveToDisk
    private val templates: CustomItemStackHandler
    private var reservationSubscription: Task? = null
    private var displayLedger: WirelessEnergyContainer? = null
    private var displayText: List<Component?>? = null

    init {
        templates = object : CustomItemStackHandler(4) {
            override fun getSlotLimit(slot: Int): Int {
                return 64
            }

            override fun isItemValid(slot: Int, stack: ItemStack): Boolean {
                return slot >= 0 && slot < FAMILIES.size && AdaptiveTemplateRegistry.of(stack, FAMILIES[slot]) != null
            }
        }
        templates.setOnContentsChanged(Runnable { this.changedTemplates() })
    }

    fun frequency(): Long {
        return frequency
    }

    fun tower(): WirelessEnergySubstationMachine? {
        for (controller in getControllers()) {
            if (controller is WirelessEnergySubstationMachine && controller.isFormed()) return controller
        }
        return null
    }

    fun towerOwner(): UUID? {
        val tower = tower()
        return if (tower == null) null else tower.getOwnerUUID()
    }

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
        val owner = towerOwner()
        val position = globalPos()
        if (owner == null || position == null) return
        val registry: FrequencyRegistry = FrequencyRegistry.get(level.getServer())
        val saved = registry.reserved(frequency)
        if (saved != null && saved.terminal == position && (owner != saved.owner)) {
            registry.rebind(frequency, frequency, FrequencyRegistry.Entry(position, owner))
        }
    }

    override fun onMachineRemoved() {
        reservationSubscription = Task.cancel(reservationSubscription)
        val level = getLevel()
        if (level is ServerLevel) {
            val position = globalPos()
            if (position != null) FrequencyRegistry.get(level.getServer()).release(frequency, position)
            for (i in 0..<templates.getSlots()) {
                val stack = templates.getStackInSlot(i)
                if (!stack.isEmpty()) {
                    Containers.dropItemStack(
                        level,
                        getPos().getX().toDouble(),
                        getPos().getY().toDouble(),
                        getPos().getZ().toDouble(),
                        stack.copy()
                    )
                    templates.setStackInSlot(i, ItemStack.EMPTY)
                }
            }
        }
    }

    fun setFrequency(player: Player, next: Long): Boolean {
        val level = getLevel() as? ServerLevel ?: return false
        if (next < 0 || !canConfigure(player)) return false
        return changeFrequency(level, next, player)
    }

    private fun setFrequencyFromUI(next: Long) {
        val level = getLevel() as? ServerLevel ?: return
        changeFrequency(level, next, null)
    }

    private fun changeFrequency(level: ServerLevel, next: Long, player: Player?): Boolean {
        val position = globalPos()
        if (position == null || next < 0) return false
        if (!FrequencyRegistry.get(level.getServer()).rebind(
                frequency, next, FrequencyRegistry.Entry(position, towerOwner())
            )
        ) {
            if (player != null) player.displayClientMessage(
                Component.translatable("gtocore.adaptive_net.frequency_taken"), true
            )
            return false
        }
        frequency = next
        displayText = null
        onChanged()
        requestSync()
        return true
    }

    fun canConfigure(player: Player): Boolean {
        var owner = towerOwner()
        val level = getLevel()
        if (owner == null && level is ServerLevel) {
            val saved: FrequencyRegistry.Entry? =
                FrequencyRegistry.get(level.getServer()).reserved(frequency)
            if (saved != null) owner = saved.owner
        }
        return owner == null || sameTeam(owner, player.getUUID())
    }

    override fun shouldOpenUI(
        player: Player, hand: InteractionHand?,
        hit: BlockHitResult?
    ): Boolean {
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
            )
                .withStyle(UnaryOperator { style: Style? -> style!!.withColor(GTValues.VCM[tier]) })
        }
    }

    fun power(family: AdaptiveTemplateRegistry.Family?): Power {
        val stack = templates.getStackInSlot(slot(family))
        val spec = AdaptiveTemplateRegistry.of(stack, family)
        if (spec == null || spec.voltage <= 0) return Power(0, 0, 0, 0)
        val voltage = spec.voltage
        val amps = min(saturatedProduct(spec.amperage, stack.getCount().toLong()), Long.MAX_VALUE / voltage)
        return Power(spec.tier, voltage, amps, voltage * amps)
    }

    private fun changedTemplates() {
        if (!isRemote()) {
            displayText = null
            onChanged()
            requestSync()
        }
    }

    override fun createUIWidget(): Widget? {
        val page = WidgetGroup(0, 0, DISPLAY_WIDTH + 16, 125)
        page.addWidget(
            FixedDraggableScrollableWidgetGroup(4, 4, DISPLAY_WIDTH + 8, 117)
                .setBackground(GuiTextures.DISPLAY)
                .setYScrollBarWidth(2)
                .setYBarStyle(null, ColorPattern.T_WHITE.rectTexture().setRadius(1f))
                .addWidget(
                    AlignLabelWidget(
                        DISPLAY_WIDTH / 2 + 4, 5,
                        holder.getBlockState().getBlock().getDescriptionId()
                    ).setTextAlign(AlignLabelWidget.ALIGN_CENTER)
                )
                .addWidget(
                    AlignComponentPanelWidget(
                        4,
                        17,
                        Consumer { lines: MutableList<Component?>? -> this.addDisplayText(lines!!) })
                        .setMaxWidthLimit(DISPLAY_WIDTH)
                )
        )
        return page.setBackground(GuiTextures.BACKGROUND_INVERSE)
    }

    private fun addDisplayText(lines: MutableList<Component?>) {
        if (isRemote()) return
        val tower = tower()
        val ledger = if (tower == null || tower.getOwnerUUID() == null) null else tower.getWirelessEnergyContainer()
        if (displayText == null || ledger !== displayLedger || holder.getOffsetTimer() % 10 == 0) {
            displayLedger = ledger
            val text = ArrayList<Component?>()
            text.add(Component.translatable("gtocore.adaptive_net.frequency", frequency))
            text.add(
                Component.translatable(if (ledger == null) "gtocore.adaptive_net.no_tower" else "gtocore.adaptive_net.connected")
                    .withStyle(if (ledger == null) ChatFormatting.RED else ChatFormatting.GREEN)
            )
            val stat = if (ledger == null) null else ledger.getEnergyStat()
            text.add(
                Component.translatable(
                    "gtocore.adaptive_net.grid_input",
                    if (stat == null) "--" else FormatUtil.formatBigDecimalNumberOrSic(stat.getAvgInput())
                )
            )
            text.add(
                Component.translatable(
                    "gtocore.adaptive_net.grid_output",
                    if (stat == null) "--" else FormatUtil.formatBigDecimalNumberOrSic(stat.getAvgOutput())
                )
            )
            text.add(
                Component.translatable(
                    "gtocore.adaptive_net.grid_net",
                    if (stat == null) "--" else FormatUtil.formatBigDecimalNumberOrSic(stat.getAvgEnergy())
                )
            )
            for (family in FAMILIES) {
                val configured = power(family)
                text.add(
                    Component.translatable(
                        "gtocore.adaptive_net.template_configuration",
                        Component.translatable(
                            "gtocore.adaptive_net.family." +
                                    family!!.name.lowercase()
                        ),
                        configured.voltageText(), configured.amperage,
                        FormattingUtil.formatNumbers(configured.euPerTick),
                        FormattingUtil.formatNumbers(configured.bufferCapacity())
                    )
                )
            }
            displayText = java.util.List.copyOf<Component?>(text)
        }
        lines.addAll(displayText!!)
    }

    override fun attachSideTabs(tabs: TabsWidget) {
        super.attachSideTabs(tabs)
        tabs.attachSubTab(
            AdaptiveNetTab(
                Component.translatable("gtocore.adaptive_net.frequency_page"),
                AdaptiveNetFrequencyIcon, Supplier { this.frequencyPage() })
        )
        tabs.attachSubTab(
            AdaptiveNetTab(
                Component.translatable("gtocore.adaptive_net.adaptive_page"),
                ADAPTIVE_ICON, Supplier { this.templatePage() })
        )
    }

    private fun frequencyPage(): Widget {
        val page = WidgetGroup(0, 0, 158, 50)
        page.addWidget(LabelWidget(5, 5, "gtocore.adaptive_net.frequency_page"))
        page.addWidget(
            LongInputWidget(
                5, 23, 148, 14,
                Supplier { this.frequency() }, Consumer { next: Long? -> this.setFrequencyFromUI(next!!) }).setMin(0L)
                .setMax(Long.MAX_VALUE)
        )
        return page
    }

    private fun templatePage(): Widget {
        val page = WidgetGroup(0, 0, 158, 69)
        for (i in FAMILIES.indices) {
            val x = 10 + i * 39
            page.addWidget(SlotWidget(templates, i, x, 22, true, true))
        }
        page.addWidget(LabelWidget(5, 5, "gtocore.adaptive_net.adaptive_page"))
        page.addWidget(LabelWidget(5, 49, "gtocore.adaptive_net.template_hint"))
        return page
    }

    companion object {
        private const val DISPLAY_WIDTH = 220
        private val ADAPTIVE_ICON: IGuiTexture? = ResourceTexture("gtohjs:textures/gui/dev15_widget_icons.png")
            .getSubTexture(0.25, 16.0 / 45, 0.25, 1.0 / 45)
        private val FAMILIES = arrayOf<AdaptiveTemplateRegistry.Family?>(
            AdaptiveTemplateRegistry.Family.POWER_OUTPUT,
            AdaptiveTemplateRegistry.Family.ENERGY_INPUT,
            AdaptiveTemplateRegistry.Family.LASER_SOURCE,
            AdaptiveTemplateRegistry.Family.LASER_TARGET
        )

        private fun slot(family: AdaptiveTemplateRegistry.Family?): Int {
            for (i in FAMILIES.indices) if (FAMILIES[i] == family) return i
            throw IllegalArgumentException("Unsupported adaptive template family: " + family)
        }

        private fun saturatedProduct(first: Long, second: Long): Long {
            try {
                return Math.multiplyExact(first, second)
            } catch (ignored: ArithmeticException) {
                return Long.MAX_VALUE
            }
        }
    }
}
