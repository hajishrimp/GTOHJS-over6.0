package com.gtohjs.machine

import appeng.api.config.Actionable
import appeng.api.networking.IGridNodeListener
import appeng.api.stacks.AEFluidKey
import appeng.api.stacks.AEItemKey
import appeng.api.stacks.GenericStack
import appeng.api.storage.MEStorage
import com.gregtechceu.gtceu.api.blockentity.MetaMachineBlockEntity
import com.gregtechceu.gtceu.api.gui.fancy.ConfiguratorPanel
import com.gregtechceu.gtceu.api.gui.fancy.TabsWidget
import com.suried.gtoutils.schedule.Task
import com.gregtechceu.gtceu.api.machine.fancyconfigurator.CircuitFancyConfigurator
import com.gregtechceu.gtceu.api.machine.feature.IDataStickInteractable
import com.gregtechceu.gtceu.api.machine.trait.CircuitHandler
import com.gregtechceu.gtceu.api.machine.trait.NotifiableInventory
import com.gregtechceu.gtceu.api.recipe.content.Circuits
import com.gregtechceu.gtceu.api.recipe.handler.IFilteredHandler
import com.gregtechceu.gtceu.api.recipe.handler.IO
import com.gregtechceu.gtceu.api.recipe.handler.RecipeHandlerUnit
import com.gregtechceu.gtceu.uipro.styletemplate.UISizes
import com.gto.datasynclib.annotations.SaveToDisk
import com.gtocore.common.machine.multiblock.part.ae.StatusTrackedMEPartMachine
import com.gtocore.common.machine.multiblock.part.ae.slots.ExportOnlyAEFluidList
import com.gtocore.common.machine.multiblock.part.ae.slots.ExportOnlyAEItemList
import com.gtocore.common.machine.multiblock.part.ae.widget.AEFluidConfigWidget
import com.gtocore.common.machine.multiblock.part.ae.widget.AEItemConfigWidget
import com.lowdragmc.lowdraglib.gui.widget.LabelWidget
import com.lowdragmc.lowdraglib.gui.widget.Widget
import com.lowdragmc.lowdraglib.gui.widget.WidgetGroup
import com.lowdragmc.lowdraglib.utils.Position
import com.gto.ae.helpers.facility_management.WorkingStatus
import net.minecraft.MethodsReturnNonnullByDefault
import net.minecraft.nbt.CompoundTag
import net.minecraft.network.chat.Component
import net.minecraft.world.InteractionResult
import net.minecraft.world.entity.player.Player
import net.minecraft.world.item.ItemStack
import java.util.function.Consumer
import java.util.function.Supplier
import javax.annotation.ParametersAreNonnullByDefault

@ParametersAreNonnullByDefault
@MethodsReturnNonnullByDefault
open class MEInputAssemblyPartMachine constructor(holder: MetaMachineBlockEntity) :
    StatusTrackedMEPartMachine(holder, IO.IN), IDataStickInteractable {
    private var autoIOSubscription: Task? = null

    @field:SaveToDisk
    @JvmField
    protected val itemHandler: ExportOnlyAEItemList

    @field:SaveToDisk
    @JvmField
    protected val fluidHandler: ExportOnlyAEFluidList

    @field:SaveToDisk
    @JvmField
    protected val circuitInventory: NotifiableInventory<AEItemKey>

    @field:SaveToDisk(defaultValue = "0")
    private var priority = 0

    init {
        itemHandler = createItemHandler()
        fluidHandler = createFluidHandler()
        circuitInventory = CircuitHandler.create(this)
        itemHandler.addChangedListener(Runnable { this.rebuildConfiguredSetting() })
        fluidHandler.addChangedListener(Runnable { this.rebuildConfiguredSetting() })
    }

    protected open fun createItemHandler(): ExportOnlyAEItemList {
        return ExportOnlyAEItemList(this, CONFIG_SIZE)
    }

    protected open fun createFluidHandler(): ExportOnlyAEFluidList {
        return ExportOnlyAEFluidList(this, CONFIG_SIZE)
    }

    protected fun rebuildConfiguredSetting() {
        getConfiguredSetting().clear()
        for (slot in itemHandler.getInventory()) {
            val stack = slot.getStock()
            if (stack != null && stack.what() is AEItemKey && stack.amount() > 0) {
                getConfiguredSetting().set(stack.what(), stack.amount())
            }
        }
        for (slot in fluidHandler.getInventory()) {
            val stack = slot.getStock()
            if (stack != null && stack.what() is AEFluidKey && stack.amount() > 0) {
                getConfiguredSetting().set(stack.what(), stack.amount())
            }
        }
    }

    open fun getPriority(): Int {
        return priority
    }

    private fun setPriority(priority: Int) {
        if (priority == Int.MIN_VALUE) {
            return
        }
        this.priority = priority
        itemHandler.setPriority(priority)
        fluidHandler.setPriority(priority)
        circuitInventory.setPriority(priority)
        RecipeHandlerUnit.notify(this)
    }

    override fun onLoad() {
        super.onLoad()
        itemHandler.setPriority(priority)
        fluidHandler.setPriority(priority)
        circuitInventory.setPriority(priority)
    }

    override fun attachSideTabs(sideTabs: TabsWidget) {
        super.attachSideTabs(sideTabs)
        sideTabs.attachSubTab(
            IFilteredHandler.createPriorityConfigurator(
                Supplier { this.getPriority() },
                Consumer { priority: Int? -> this.setPriority(priority!!) })
        )
    }

    override fun setWorkingEnabled(workingEnabled: Boolean) {
        super.setWorkingEnabled(workingEnabled)
        updateInventorySubscription()
    }

    override fun onMainNodeStateChanged(reason: IGridNodeListener.State) {
        super.onMainNodeStateChanged(reason)
        updateInventorySubscription()
    }

    override fun onMachineRemoved() {
        flushInventory()
    }

    private fun autoIO() {
        setStatus(if (throughputCounter.map.isEmpty()) WorkingStatus.IDLE else WorkingStatus.WORKING)
        throughputCounter.tickRefresh()
        if (updateMEStatus()) {
            syncME()
            updateInventorySubscription()
        }
    }

    protected open fun syncME() {
        val grid = getMainNode().getGrid()
        if (grid == null) {
            return
        }
        val network = grid.getStorageService().getInventory()
        syncItems(network)
        syncFluids(network)
    }

    private fun syncItems(network: MEStorage) {
        for (slot in itemHandler.getInventory()) {
            val excess = slot.exceedStack()
            if (excess != null) {
                val inserted = network.insert(excess.what(), excess.amount(), Actionable.MODULATE, actionSourceField)
                throughputCounter.add(excess.what(), inserted)
                slot.extract(if (inserted > 0) inserted else excess.amount(), false, true)
                if (inserted > 0) {
                    continue
                }
            }
            val request = slot.requestStack()
            if (request != null) {
                val extracted =
                    network.extract(request.what(), request.amount(), Actionable.MODULATE, actionSourceField)
                throughputCounter.remove(request.what(), extracted)
                if (extracted > 0) {
                    slot.addStack(GenericStack(request.what(), extracted))
                }
            }
        }
    }

    private fun syncFluids(network: MEStorage) {
        for (slot in fluidHandler.getInventory()) {
            val excess = slot.exceedStack()
            if (excess != null) {
                val inserted = network.insert(excess.what(), excess.amount(), Actionable.MODULATE, actionSourceField)
                throughputCounter.add(excess.what(), inserted)
                slot.extract(if (inserted > 0) inserted else excess.amount(), false, true)
                if (inserted > 0) {
                    continue
                }
            }
            val request = slot.requestStack()
            if (request != null) {
                val extracted =
                    network.extract(request.what(), request.amount(), Actionable.MODULATE, actionSourceField)
                throughputCounter.remove(request.what(), extracted)
                if (extracted > 0) {
                    slot.addStack(GenericStack(request.what(), extracted))
                }
            }
        }
    }

    protected open fun updateInventorySubscription() {
        if (isWorkingEnabled() && onlineField) {
            autoIOSubscription = subscribeServerTick(autoIOSubscription, Runnable { this.autoIO() }, 40)
        } else if (autoIOSubscription != null) {
            setStatus(WorkingStatus.IDLE)
            autoIOSubscription = Task.cancel(autoIOSubscription)
        }
    }

    protected open fun flushInventory() {
        val grid = getMainNode().getGrid()
        if (grid == null) {
            return
        }
        val network = grid.getStorageService().getInventory()
        for (slot in itemHandler.getInventory()) {
            val stock = slot.getStock()
            if (stock != null) {
                network.insert(stock.what(), stock.amount(), Actionable.MODULATE, actionSourceField)
            }
        }
        for (slot in fluidHandler.getInventory()) {
            val stock = slot.getStock()
            if (stock != null) {
                network.insert(stock.what(), stock.amount(), Actionable.MODULATE, actionSourceField)
            }
        }
    }

    override fun attachConfigurators(configuratorPanel: ConfiguratorPanel) {
        super.attachConfigurators(configuratorPanel)
        configuratorPanel.attachConfigurators(CircuitFancyConfigurator(circuitInventory.storage))
    }

    override fun createUIWidget(): Widget {
        val group = WidgetGroup(Position(0, 0))
        group.addWidget(
            LabelWidget(
                3, 0,
                Supplier { if (onlineField) "gtceu.gui.me_network.online" else "gtceu.gui.me_network.offline" })
        )
        group.addWidget(AEItemConfigWidget(3, 10, itemHandler, UISizes.SLOTS_PER_ROW))
        group.addWidget(AEFluidConfigWidget(3, 84, fluidHandler, UISizes.SLOTS_PER_ROW))
        return group
    }

    override fun onDataStickShiftUse(player: Player, dataStick: ItemStack): InteractionResult {
        if (!isRemote()) {
            val root = CompoundTag()
            root.put(this.configKey, writeConfigToTag())
            dataStick.setTag(root)
            dataStick.setHoverName(
                Component.translatable(
                    "gtceu.machine.me.import_part.data_stick.name",
                    Component.translatable(getDefinition().getDescriptionId())
                )
            )
            player.sendSystemMessage(Component.translatable("gtceu.machine.me.import_copy_settings"))
        }
        return InteractionResult.SUCCESS
    }

    override fun onDataStickUse(player: Player, dataStick: ItemStack): InteractionResult {
        val root = dataStick.getTag()
        if (root == null || !root.contains(this.configKey)) {
            return InteractionResult.PASS
        }
        if (!isRemote()) {
            readConfigFromTag(root.getCompound(this.configKey))
            updateInventorySubscription()
            player.sendSystemMessage(Component.translatable("gtceu.machine.me.import_paste_settings"))
        }
        return InteractionResult.sidedSuccess(isRemote())
    }

    protected open fun writeConfigToTag(): CompoundTag {
        val tag = CompoundTag()
        tag.putBoolean("DistinctBuses", isDistinct())
        val circuit = Circuits.get(circuitInventory.storage, 0)
        if (circuit >= 0) tag.putByte("GhostCircuit", circuit.toByte())
        val itemConfigs = CompoundTag()
        for (i in itemHandler.getInventory().indices) {
            val config = itemHandler.getInventory()[i].getConfig()
            if (config != null) {
                itemConfigs.put(i.toString(), GenericStack.writeTag(config))
            }
        }
        tag.put("ItemConfigStacks", itemConfigs)
        val fluidConfigs = CompoundTag()
        for (i in fluidHandler.getInventory().indices) {
            val config = fluidHandler.getInventory()[i].getConfig()
            if (config != null) {
                fluidConfigs.put(i.toString(), GenericStack.writeTag(config))
            }
        }
        tag.put("FluidConfigStacks", fluidConfigs)
        return tag
    }

    protected open fun readConfigFromTag(tag: CompoundTag) {
        if (tag.contains("DistinctBuses")) {
            setDistinct(tag.getBoolean("DistinctBuses"))
        }
        val circuit = if (tag.contains("GhostCircuit")) tag.getByte("GhostCircuit").toInt() else -1
        Circuits.set(circuitInventory.storage, 0, circuit.takeIf { it in 0..Circuits.MAX } ?: -1)
        readItemConfigs(tag.getCompound("ItemConfigStacks"))
        readFluidConfigs(tag.getCompound("FluidConfigStacks"))
    }

    private fun readItemConfigs(configs: CompoundTag) {
        for (i in itemHandler.getInventory().indices) {
            val key = i.toString()
            itemHandler.getInventory()[i].setConfig(
                if (configs.contains(key)) GenericStack.readTag(configs.getCompound(key)) else null
            )
        }
    }

    private fun readFluidConfigs(configs: CompoundTag) {
        for (i in fluidHandler.getInventory().indices) {
            val key = i.toString()
            fluidHandler.getInventory()[i].setConfig(
                if (configs.contains(key)) GenericStack.readTag(configs.getCompound(key)) else null
            )
        }
    }

    private val configKey: String
        get() = getDefinition().getId().getPath()

    companion object {
        protected const val CONFIG_SIZE: Int = 16
    }
}
