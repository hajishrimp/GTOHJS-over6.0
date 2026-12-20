package com.gtohjs.machine

import com.gregtechceu.gtceu.api.blockentity.MetaMachineBlockEntity
import com.gregtechceu.gtceu.api.capability.IEnergyContainer
import com.gregtechceu.gtceu.api.capability.IWorkable
import com.gregtechceu.gtceu.api.gui.GuiTextures
import com.gregtechceu.gtceu.api.gui.fancy.FancyMachineUIWidget
import com.gregtechceu.gtceu.api.gui.fancy.IFancyUIProvider
import com.gregtechceu.gtceu.api.gui.fancy.TabsWidget
import com.gregtechceu.gtceu.api.machine.MetaMachine
import com.suried.gtoutils.schedule.Task
import com.gregtechceu.gtceu.api.machine.feature.IFancyUIMachine
import com.gregtechceu.gtceu.api.machine.feature.multiblock.IDisplayUIMachine
import com.gregtechceu.gtceu.api.machine.multiblock.MultiblockControllerMachine
import com.gregtechceu.gtceu.api.machine.multiblock.PartAbility
import com.gto.datasynclib.annotations.SaveToDisk
import com.gto.datasynclib.annotations.SyncToClient
import com.gtocore.api.machine.part.GTOPartAbility
import com.gtolib.api.machine.mana.feature.IManaContainerMachine
import com.gtolib.api.machine.mana.trait.NotifiableManaContainer
import com.lowdragmc.lowdraglib.gui.editor.ColorPattern
import com.lowdragmc.lowdraglib.gui.modular.ModularUI
import com.lowdragmc.lowdraglib.gui.texture.*
import com.lowdragmc.lowdraglib.gui.util.ClickData
import com.lowdragmc.lowdraglib.gui.widget.*
import net.minecraft.network.FriendlyByteBuf
import net.minecraft.network.chat.Component
import net.minecraft.world.entity.player.Player
import java.util.*
import java.util.function.Consumer
import java.util.function.Supplier
import kotlin.math.max
import kotlin.math.min

/** Physical bidirectional conversion using the native parts' existing storage. */
class ManaConverterMachine(holder: MetaMachineBlockEntity) : MultiblockControllerMachine(holder), IFancyUIMachine,
    IDisplayUIMachine, IWorkable {
    @field:SaveToDisk(defaultValue = "false")
    @field:SyncToClient(scheduleUpdate = true)
    private var manaToElectricity = false

    @field:SaveToDisk(defaultValue = "true")
    @field:SyncToClient(scheduleUpdate = true)
    private var workingEnabled = true

    @field:SyncToClient
    private var active = false
    private var convertedMana: Long = 0
    private var toMana = ManaConversionTransfer(
        mutableListOf<ManaConversionTransfer.Port?>(),
        mutableListOf<ManaConversionTransfer.Port?>()
    )
    private var toElectricity = ManaConversionTransfer(
        mutableListOf<ManaConversionTransfer.Port?>(),
        mutableListOf<ManaConversionTransfer.Port?>()
    )
    private var conversionSubscription: Task? = null

    override fun isRemote(): Boolean = super<MultiblockControllerMachine>.isRemote()

    override fun onLoad() {
        super.onLoad()
        updateSubscription()
    }

    override fun onUnload() {
        conversionSubscription = Task.cancel(conversionSubscription)
        clearPorts()
        super.onUnload()
    }

    override fun onStructureFormed() {
        super.onStructureFormed()
        val energyInputs = ArrayList<ManaConversionTransfer.Port?>()
        val energyOutputs = ArrayList<ManaConversionTransfer.Port?>()
        val manaInputs = ArrayList<ManaConversionTransfer.Port?>()
        val manaOutputs = ArrayList<ManaConversionTransfer.Port?>()
        val seen = Collections.newSetFromMap<Any?>(IdentityHashMap<Any?, Boolean?>())
        for (part in getParts()) {
            val machine = part.self()
            val block = machine.getBlockState().getBlock()
            val energyIn = PartAbility.INPUT_ENERGY.isApplicable(block)
            val energyOut = PartAbility.OUTPUT_ENERGY.isApplicable(block)
            if (energyIn || energyOut) {
                for (trait in machine.getTraits()) {
                    if (trait is IEnergyContainer && seen.add(trait)) {
                        val port: ManaConversionTransfer.Port = energyPort(trait, machine, energyIn)
                        (if (energyIn) energyInputs else energyOutputs).add(port)
                    }
                }
            }
            val manaIn = GTOPartAbility.INPUT_MANA.isApplicable(block)
            val manaOut = GTOPartAbility.OUTPUT_MANA.isApplicable(block)
            if ((manaIn || manaOut) && machine is IManaContainerMachine) {
                val mana = machine.getManaContainer() as? NotifiableManaContainer
                if (mana != null && seen.add(mana)) {
                    (if (manaIn) manaInputs else manaOutputs).add(manaPort(mana, machine))
                }
            }
        }
        toMana = ManaConversionTransfer(energyInputs, manaOutputs)
        toElectricity = ManaConversionTransfer(energyOutputs, manaInputs)
        updateSubscription()
    }

    override fun onStructureInvalid() {
        clearPorts()
        conversionSubscription = Task.cancel(conversionSubscription)
        super.onStructureInvalid()
    }

    private fun clearPorts() {
        toMana = ManaConversionTransfer(
            mutableListOf<ManaConversionTransfer.Port?>(),
            mutableListOf<ManaConversionTransfer.Port?>()
        )
        toElectricity = ManaConversionTransfer(
            mutableListOf<ManaConversionTransfer.Port?>(),
            mutableListOf<ManaConversionTransfer.Port?>()
        )
        convertedMana = 0
        active = false
    }

    private fun updateSubscription() {
        if (isRemote()) return
        if (isFormed() && workingEnabled) {
            conversionSubscription = subscribeServerTick(conversionSubscription, Runnable { this.convert() }, 1)
        } else {
            conversionSubscription = Task.cancel(conversionSubscription)
        }
    }

    private fun selectedTransfer(): ManaConversionTransfer? {
        return if (manaToElectricity) toElectricity else toMana
    }

    private fun convert() {
        convertedMana = if (isFormed() && workingEnabled)
            selectedTransfer()!!.transfer(!manaToElectricity)
        else
            0
        active = convertedMana > 0
    }

    override fun isWorkingEnabled(): Boolean {
        return workingEnabled
    }

    override fun setWorkingEnabled(enabled: Boolean) {
        if (isRemote() || workingEnabled == enabled) return
        workingEnabled = enabled
        convertedMana = 0
        active = false
        onChanged()
        requestSync()
        updateSubscription()
    }

    private fun setMode(mode: Int) {
        if (isRemote() || mode < 0 || mode > 1 || manaToElectricity == (mode == 1)) return
        manaToElectricity = mode == 1
        convertedMana = 0
        active = false
        onChanged()
        requestSync()
    }

    override fun isActive(): Boolean {
        return active
    }

    override fun getProgress(): Int {
        return if (active) 1 else 0
    }

    override fun getMaxProgress(): Int {
        return 1
    }

    override fun createUI(player: Player?): ModularUI? {
        return super<IFancyUIMachine>.createUI(player)
    }

    override fun createUIWidget(): Widget {
        val screen = DraggableScrollableWidgetGroup(7, 4, 162, 121).setBackground(getScreenTexture())
        screen.addWidget(LabelWidget(4, 5, getDefinition().getDescriptionId()))
        screen.addWidget(
            ComponentPanelWidget(
                4,
                20,
                Consumer { text: MutableList<Component?>? -> this.addDisplayText(text!!) }).setMaxWidthLimit(150)
        )
        return screen
    }

    override fun addDisplayText(text: MutableList<Component?>) {
        text.add(
            Component.translatable(
                PREFIX + "mode", Component.translatable(
                    PREFIX + (if (manaToElectricity) "to_electricity" else "to_mana")
                )
            )
        )
        text.add(Component.translatable(PREFIX + "ratio"))
        val status = if (!isFormed()) "unformed" else if (!workingEnabled)
            "paused"
        else
            if (!selectedTransfer()!!.hasPair()) "missing" else if (active) "running" else "blocked"
        text.add(Component.translatable(PREFIX + "status." + status))
        text.add(Component.translatable(PREFIX + "rate", convertedMana * 2, convertedMana))
    }

    override fun attachSideTabs(tabs: TabsWidget) {
        super<IFancyUIMachine>.attachSideTabs(tabs)
        tabs.attachSubTab(DirectionPage())
    }

    private inner class DirectionPage : IFancyUIProvider {
        override fun getTitle(): Component {
            return Component.translatable(PREFIX + "select_mode")
        }

        override fun getTabIcon(): IGuiTexture {
            return ItemStackTexture(getDefinition().asItem())
        }

        override fun createMainPage(widget: FancyMachineUIWidget?): Widget {
            return DirectionWidget()
        }
    }

    /** Same client-action and state-sync path as the existing intake filter selector. */
    private inner class DirectionWidget : WidgetGroup(0, 0, 140, 44) {
        private var lastMode = -1

        init {
            setBackground(GuiTextures.BACKGROUND_INVERSE)
            for (i in 0..1) {
                val mode = i
                val key: String = PREFIX + (if (mode == 0) "to_mana" else "to_electricity")
                addWidget(
                    ButtonWidget(
                        2, 2 + i * 20, 136, 20, IGuiTexture.EMPTY,
                        Consumer { click: ClickData? ->
                            writeClientAction(
                                0,
                                Consumer { buf: FriendlyByteBuf? -> buf!!.writeVarInt(mode) })
                        })
                )
                addWidget(ImageWidget(2, 2 + i * 20, 136, 20, Supplier {
                    GuiTextureGroup(
                        ResourceBorderTexture.BUTTON_COMMON.copy().setColor(
                            if (manaToElectricity == (mode == 1)) ColorPattern.CYAN.color else -1
                        ),
                        TextTexture(key).setWidth(136).setType(TextTexture.TextType.ROLL)
                    )
                }))
            }
        }

        override fun writeInitialData(buffer: FriendlyByteBuf) {
            buffer.writeVarInt(if (manaToElectricity) 1 else 0)
        }

        override fun readInitialData(buffer: FriendlyByteBuf) {
            manaToElectricity = buffer.readVarInt() == 1
        }

        override fun detectAndSendChanges() {
            super.detectAndSendChanges()
            val mode = if (manaToElectricity) 1 else 0
            if (lastMode != mode) {
                lastMode = mode
                writeUpdateInfo(0, Consumer { buf: FriendlyByteBuf? -> buf!!.writeVarInt(mode) })
            }
        }

        override fun readUpdateInfo(id: Int, buffer: FriendlyByteBuf) {
            if (id == 0) readInitialData(buffer) else super.readUpdateInfo(id, buffer)
        }

        override fun handleClientAction(id: Int, buffer: FriendlyByteBuf) {
            if (id == 0) setMode(buffer.readVarInt()) else super.handleClientAction(id, buffer)
        }
    }

    companion object {
        private const val PREFIX = "gtohjs.mana_converter."
        @JvmStatic
        fun energyPort(
            energy: IEnergyContainer,
            owner: MetaMachine,
            input: Boolean
        ): ManaConversionTransfer.Port {
            return object : ManaConversionTransfer.Port {
                override fun available(extracting: Boolean): Long {
                    val rating: Long = ManaConversionTransfer.Companion.saturatedProduct(
                        if (input) energy.getInputVoltage() else energy.getOutputVoltage(),
                        if (input) energy.getInputAmperage() else energy.getOutputAmperage()
                    )
                    val balance = if (extracting)
                        energy.getEnergyStored()
                    else
                        energy.getEnergyCapacity() - energy.getEnergyStored()
                    return max(0, min(rating, balance))
                }

                override fun change(delta: Long): Long {
                    val changed = energy.changeEnergy(delta)
                    if (changed != 0L) owner.onChanged()
                    return changed
                }

                override fun undo(delta: Long): Long {
                    return change(delta)
                }
            }
        }

        private fun manaPort(mana: NotifiableManaContainer, owner: MetaMachine): ManaConversionTransfer.Port {
            return object : ManaConversionTransfer.Port {
                override fun available(extracting: Boolean): Long {
                    return if (extracting)
                        mana.removeMana(Long.MAX_VALUE, 1, true)
                    else
                        mana.addMana(Long.MAX_VALUE, 1, true)
                }

                override fun change(delta: Long): Long {
                    val changed = if (delta < 0) -mana.removeMana(-delta, 1, false) else mana.addMana(delta, 1, false)
                    notifyChange(changed)
                    return changed
                }

                override fun undo(delta: Long): Long {
                    val changed = if (delta < 0)
                        -mana.removeManaUnrestricted(-delta, false)
                    else
                        mana.addManaUnrestricted(delta, false)
                    notifyChange(changed)
                    return changed
                }

                fun notifyChange(changed: Long) {
                    if (changed != 0L) {
                        mana.notifyListeners()
                        owner.onChanged()
                    }
                }
            }
        }
    }
}
