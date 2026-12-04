package com.gtohjs.machine

import appeng.api.config.Actionable
import appeng.api.networking.IGridNodeListener
import appeng.api.stacks.*
import appeng.api.storage.MEStorage
import com.gto.recipesearch.IntLongMap
import com.gregtechceu.gtceu.api.blockentity.MetaMachineBlockEntity
import com.gregtechceu.gtceu.api.machine.feature.multiblock.IMultiController
import com.gregtechceu.gtceu.api.recipe.GTRecipeType
import com.gregtechceu.gtceu.api.recipe.content.KeyIngredient
import com.gregtechceu.gtceu.api.recipe.handler.PlanScratch
import com.gregtechceu.gtceu.api.recipe.handler.RecipeHandlerUnit
import com.gregtechceu.gtceu.integration.ae2.machine.feature.multiblock.IMEStockingPart
import com.gto.datasynclib.annotations.SaveToDisk
import com.gtocore.common.machine.multiblock.part.ae.slots.ExportOnlyAEFluidList
import com.gtocore.common.machine.multiblock.part.ae.slots.ExportOnlyAEItemList
import com.gtocore.common.machine.multiblock.part.ae.slots.ExportOnlyAESlot
import com.gtohjs.util.ModLog.error
import com.gtohjs.util.ModLog.errorf
import com.suried.gtoutils.schedule.Schedulers
import net.minecraft.MethodsReturnNonnullByDefault
import net.minecraft.core.Direction
import net.minecraft.nbt.CompoundTag
import net.minecraft.network.chat.Component
import net.minecraft.server.level.ServerLevel
import net.minecraft.world.InteractionHand
import net.minecraft.world.InteractionResult
import net.minecraft.world.entity.player.Player
import net.minecraft.world.item.ItemStack
import net.minecraft.world.phys.BlockHitResult
import java.util.*
import javax.annotation.ParametersAreNonnullByDefault

@ParametersAreNonnullByDefault
@MethodsReturnNonnullByDefault
class MEStockingInputAssemblyPartMachine(holder: MetaMachineBlockEntity) : MEInputAssemblyPartMachine(holder) {
    @field:SaveToDisk(defaultValue = "0")
    private var autoPullMode = 0

    override fun createItemHandler(): ExportOnlyAEItemList {
        return StockingItemList(this, MEInputAssemblyPartMachine.Companion.CONFIG_SIZE)
    }

    override fun createFluidHandler(): ExportOnlyAEFluidList {
        return StockingFluidList(this, MEInputAssemblyPartMachine.Companion.CONFIG_SIZE)
    }

    val isItemAutoPull: Boolean
        get() = autoPullMode == AUTO_PULL_BOTH || autoPullMode == AUTO_PULL_ITEMS

    val isFluidAutoPull: Boolean
        get() = autoPullMode == AUTO_PULL_BOTH || autoPullMode == AUTO_PULL_FLUIDS

    override fun syncME() {
        if (!isDistinct()) {
            validateConfiguredSlots()
        }
        refreshItemStocks()
        refreshFluidStocks()
    }

    override fun flushInventory() {
        // Stocking handlers expose the network inventory directly and own no refundable contents.
    }

    override fun setWorkingEnabled(workingEnabled: Boolean) {
        super.setWorkingEnabled(workingEnabled)
        if (isRemote()) {
            return
        }
        if (!workingEnabled || !onlineField) {
            invalidateNetworkSnapshots()
        } else {
            syncME()
            RecipeHandlerUnit.notify(this)
        }
    }

    override fun onMainNodeStateChanged(reason: IGridNodeListener.State) {
        super.onMainNodeStateChanged(reason)
        if (isRemote()) {
            return
        }
        if (!isWorkingEnabled() || !onlineField || getMainNode().getGrid() == null) {
            invalidateNetworkSnapshots()
        } else {
            syncME()
            RecipeHandlerUnit.notify(this)
        }
    }

    private fun invalidateNetworkSnapshots() {
        clearItemStocks(this.isItemAutoPull)
        clearFluidStocks(this.isFluidAutoPull)
        rebuildConfiguredSetting()
        RecipeHandlerUnit.notify(this)
    }

    fun refreshItemStocks() {
        val grid = getMainNode().getGrid()
        if (!onlineField || grid == null) {
            clearItemStocks(this.isItemAutoPull)
            return
        }
        val storage = grid.getStorageService().getInventory()
        if (this.isItemAutoPull) {
            try {
                val network = grid.getStorageService().getCachedInventory().getMap()
                refreshAutoItems(network, storage)
            } catch (error: RuntimeException) {
                clearItemStocks(true)
                RecipeHandlerUnit.notify(this)
                error("Unable to refresh automatic ME item inventory", error)
            }
        } else {
            refreshConfiguredItems(storage)
        }
    }

    fun refreshFluidStocks() {
        val grid = getMainNode().getGrid()
        if (!onlineField || grid == null) {
            clearFluidStocks(this.isFluidAutoPull)
            return
        }
        val storage = grid.getStorageService().getInventory()
        if (this.isFluidAutoPull) {
            try {
                val network = grid.getStorageService().getCachedInventory().getMap()
                refreshAutoFluids(network, storage)
            } catch (error: RuntimeException) {
                clearFluidStocks(true)
                RecipeHandlerUnit.notify(this)
                error("Unable to refresh automatic ME fluid inventory", error)
            }
        } else {
            refreshConfiguredFluids(storage)
        }
    }

    private fun refreshConfiguredItems(network: MEStorage) {
        for (slot in itemHandler.getInventory()) {
            val config = slot.getConfig()
            if (config == null || config.what() !is AEItemKey) {
                slot.setStock(null)
                continue
            }
            val amount = network.extract(
                config.what(), Long.MAX_VALUE, Actionable.SIMULATE, actionSourceField
            )
            slot.setStock(if (amount > 0) GenericStack(config.what(), amount) else null)
        }
    }

    private fun refreshConfiguredFluids(network: MEStorage) {
        for (slot in fluidHandler.getInventory()) {
            val config = slot.getConfig()
            if (config == null || config.what() !is AEFluidKey) {
                slot.setStock(null)
                continue
            }
            val amount = network.extract(
                config.what(), Long.MAX_VALUE, Actionable.SIMULATE, actionSourceField
            )
            slot.setStock(if (amount > 0) GenericStack(config.what(), amount) else null)
        }
    }

    private fun refreshAutoItems(network: AEKeyLongMap<AEKey>, storage: MEStorage) {
        val occupied = configuredKeysInOtherParts(false)
        val largest = PriorityQueue(MEInputAssemblyPartMachine.CONFIG_SIZE, STOCK_AMOUNT_ORDER)
        for (entry in network) {
            if (entry.key !is AEItemKey || entry.getLongValue() <= 0) {
                continue
            }
            val stack = GenericStack(entry.key, entry.getLongValue())
            if (!occupied.contains(stack.what())) {
                offerLargest(largest, stack)
            }
        }
        writeAutoItems(largest, storage)
    }

    private fun refreshAutoFluids(network: AEKeyLongMap<AEKey>, storage: MEStorage) {
        val occupied = configuredKeysInOtherParts(true)
        val largest = PriorityQueue(MEInputAssemblyPartMachine.CONFIG_SIZE, STOCK_AMOUNT_ORDER)
        for (entry in network) {
            if (entry.key !is AEFluidKey || entry.getLongValue() <= 0) {
                continue
            }
            val stack = GenericStack(entry.key, entry.getLongValue())
            if (!occupied.contains(stack.what())) {
                offerLargest(largest, stack)
            }
        }
        writeAutoFluids(largest, storage)
    }

    private fun writeAutoItems(queue: PriorityQueue<GenericStack>, storage: MEStorage) {
        val stacks = ArrayList(queue)
        stacks.sortWith(STOCK_AMOUNT_ORDER.reversed())
        val slots = itemHandler.getInventory()
        for (i in slots.indices) {
            val stack = if (i < stacks.size) stacks.get(i) else null
            slots[i].setConfig(if (stack == null) null else GenericStack(stack.what(), 1))
            val available = if (stack == null) 0 else storage.extract(
                stack.what(), Long.MAX_VALUE, Actionable.SIMULATE, actionSourceField
            )
            slots[i].setStock(if (available > 0) GenericStack(stack!!.what(), available) else null)
        }
    }

    private fun writeAutoFluids(queue: PriorityQueue<GenericStack>, storage: MEStorage) {
        val stacks = ArrayList(queue)
        stacks.sortWith(STOCK_AMOUNT_ORDER.reversed())
        val slots = fluidHandler.getInventory()
        for (i in slots.indices) {
            val stack = if (i < stacks.size) stacks.get(i) else null
            slots[i].setConfig(if (stack == null) null else GenericStack(stack.what(), 1))
            val available = if (stack == null) 0 else storage.extract(
                stack.what(), Long.MAX_VALUE, Actionable.SIMULATE, actionSourceField
            )
            slots[i].setStock(if (available > 0) GenericStack(stack!!.what(), available) else null)
        }
    }

    private fun clearItemStocks(clearConfig: Boolean) {
        for (slot in itemHandler.getInventory()) {
            if (clearConfig) {
                slot.setConfig(null)
            }
            slot.setStock(null)
        }
    }

    private fun clearFluidStocks(clearConfig: Boolean) {
        for (slot in fluidHandler.getInventory()) {
            if (clearConfig) {
                slot.setConfig(null)
            }
            slot.setStock(null)
        }
    }

    fun testConfiguredInOtherPart(config: GenericStack?, fluid: Boolean): Boolean {
        if (config == null || config.amount() <= 0) return false
        return configuredKeysInOtherParts(fluid).contains(config.what())
    }

    private fun configuredKeysInOtherParts(fluid: Boolean): MutableSet<AEKey?> {
        val keys: MutableSet<AEKey?> = HashSet<AEKey?>()
        if (!isFormed()) {
            return keys
        }
        for (controller in getControllers()) {
            for (part in controller.getParts()) {
                if (part === this) continue
                if (part is MEStockingInputAssemblyPartMachine) {
                    if (fluid) {
                        for (slot in part.fluidHandler.getInventory()) {
                            if (slot.getConfig() != null) keys.add(slot.getConfig()!!.what())
                        }
                    } else {
                        for (slot in part.itemHandler.getInventory()) {
                            if (slot.getConfig() != null) keys.add(slot.getConfig()!!.what())
                        }
                    }
                } else if (part is IMEStockingPart) {
                    val slots = part.getSlotList()
                    for (i in 0..<slots.getConfigurableSlots()) {
                        val config = slots.getConfigurableSlot(i).getConfig()
                        if (config != null) keys.add(config.what())
                    }
                }
            }
        }
        return keys
    }

    override fun addedToController(controller: IMultiController) {
        super.addedToController(controller)
        val level = getLevel()
        if (level is ServerLevel) {
            Schedulers.of(level).schedule { validateConfiguredSlots() }
        }
    }

    override fun removedFromController(controller: IMultiController) {
        if (this.isItemAutoPull) {
            clearItemStocks(true)
        }
        if (this.isFluidAutoPull) {
            clearFluidStocks(true)
        }
        super.removedFromController(controller)
    }

    override fun setDistinct(isDistinct: Boolean) {
        super.setDistinct(isDistinct)
        if (!isRemote() && !isDistinct) {
            validateConfiguredSlots()
        }
    }

    private fun validateConfiguredSlots() {
        for (slot in itemHandler.getInventory()) {
            val config = slot.getConfig()
            if (config != null && testConfiguredInOtherPart(config, false)) {
                slot.setConfig(null)
                slot.setStock(null)
            }
        }
        for (slot in fluidHandler.getInventory()) {
            val config = slot.getConfig()
            if (config != null && testConfiguredInOtherPart(config, true)) {
                slot.setConfig(null)
                slot.setStock(null)
            }
        }
    }

    private fun setAutoPullMode(mode: Int) {
        val nextMode = Math.floorMod(mode, 4)
        val oldItemAutoPull = this.isItemAutoPull
        val oldFluidAutoPull = this.isFluidAutoPull
        val newItemAutoPull = nextMode == AUTO_PULL_BOTH || nextMode == AUTO_PULL_ITEMS
        val newFluidAutoPull = nextMode == AUTO_PULL_BOTH || nextMode == AUTO_PULL_FLUIDS
        autoPullMode = nextMode
        if (oldItemAutoPull != newItemAutoPull) {
            clearItemStocks(true)
        }
        if (oldFluidAutoPull != newFluidAutoPull) {
            clearFluidStocks(true)
        }
        if (!isRemote() && updateMEStatus()) {
            syncME()
            updateInventorySubscription()
        }
    }

    override fun onScrewdriverClick(
        player: Player,
        hand: InteractionHand,
        gridSide: Direction,
        hitResult: BlockHitResult
    ): InteractionResult {
        if (!isRemote()) {
            setAutoPullMode(autoPullMode + 1)
            player.sendSystemMessage(
                Component.translatable(
                    "gtohjs.machine.me_stocking_input_assembly.mode." + autoPullMode
                )
            )
        }
        return InteractionResult.sidedSuccess(isRemote())
    }

    override fun writeConfigToTag(): CompoundTag {
        val tag = super.writeConfigToTag()
        tag.putInt("AutoPullMode", autoPullMode)
        if (this.isItemAutoPull) {
            tag.remove("ItemConfigStacks")
        }
        if (this.isFluidAutoPull) {
            tag.remove("FluidConfigStacks")
        }
        return tag
    }

    override fun readConfigFromTag(tag: CompoundTag) {
        setAutoPullMode(tag.getInt("AutoPullMode"))
        super.readConfigFromTag(tag)
        if (!isRemote() && updateMEStatus()) {
            syncME()
        }
    }

    private fun networkStorage(): MEStorage? =
        getMainNode().getGrid()?.getStorageService()?.getInventory()

    /** Commits the native slot reservations against AE and refunds them if a peer handler fails. */
    private class ExtractionPlan(private val assembly: MEStockingInputAssemblyPartMachine) {
        private val extracted = LinkedHashMap<AEKey, Long>()

        fun commit(
            plan: PlanScratch, member: Int, fluid: Boolean, slots: Array<out ExportOnlyAESlot>
        ): Boolean {
            extracted.clear()
            val network = assembly.networkStorage() ?: return false
            val demand = LinkedHashMap<AEKey, Long>()
            for (row in 0..<plan.logSize()) {
                if (plan.logMember(row) != member || plan.logIsFluid(row) != fluid || !plan.logConsumes(row)) {
                    continue
                }
                val key = slots[plan.logToken(row)].getConfig()?.what() ?: return false
                demand.merge(key, plan.logAmount(row), Math::addExact)
            }
            for ((key, requested) in demand) {
                val taken = network.extract(key, requested, Actionable.MODULATE, assembly.actionSourceField)
                if (taken > 0L) {
                    extracted[key] = taken
                    assembly.throughputCounter.remove(key, taken)
                }
                if (taken != requested) {
                    rollback(network)
                    return false
                }
            }
            return true
        }

        fun rollback(network: MEStorage? = assembly.networkStorage()) {
            for ((key, amount) in extracted) {
                val restored = network?.insert(key, amount, Actionable.MODULATE, assembly.actionSourceField) ?: 0L
                if (restored > 0L) assembly.throughputCounter.add(key, restored)
                if (restored != amount) {
                    errorf(
                        "ME assembly extraction rollback was incomplete for {}: restored={}, expected={}",
                        key, restored, amount
                    )
                }
            }
            extracted.clear()
        }
    }

    private class StockingItemList(private val assembly: MEStockingInputAssemblyPartMachine, slots: Int) :
        ExportOnlyAEItemList(assembly, slots) {
        private val extraction = ExtractionPlan(assembly)

        private fun refresh(): Boolean {
            if (!assembly.isWorkingEnabled() || !assembly.onlineField || assembly.networkStorage() == null) {
                return false
            }
            assembly.refreshItemStocks()
            return true
        }

        override fun available(type: AEKeyType<*>, ingredient: KeyIngredient): Long =
            if (refresh()) super.available(type, ingredient) else 0L

        override fun reserveInput(
            plan: PlanScratch, member: Int, type: AEKeyType<*>, entry: Int,
            ingredient: KeyIngredient, need: Long, consume: Boolean
        ): Long = if (consume && refresh()) super.reserveInput(plan, member, type, entry, ingredient, need, true) else 0L

        override fun commitInput(plan: PlanScratch, member: Int, type: AEKeyType<*>): Boolean {
            val success = extraction.commit(plan, member, false, getInventory())
            refresh()
            onContentsChanged()
            return success
        }

        override fun rollbackInput(plan: PlanScratch, member: Int, type: AEKeyType<*>) {
            extraction.rollback()
            refresh()
            onContentsChanged()
        }

        override fun forEachKey(type: AEKeyType<*>, visitor: KeyVisitor): Boolean =
            refresh() && super.forEachKey(type, visitor)

        override fun fillSearchMap(type: GTRecipeType, map: IntLongMap) {
            if (refresh()) super.fillSearchMap(type, map)
        }

        override fun hasStackInConfig(stack: GenericStack, checkExternal: Boolean): Boolean =
            super.hasStackInConfig(stack, false) || (checkExternal && assembly.testConfiguredInOtherPart(stack, false))

        override fun isAutoPull(): Boolean = assembly.isItemAutoPull

        override fun isStocking(): Boolean = true
    }

    private class StockingFluidList(private val assembly: MEStockingInputAssemblyPartMachine, slots: Int) :
        ExportOnlyAEFluidList(assembly, slots) {
        private val extraction = ExtractionPlan(assembly)

        private fun refresh(): Boolean {
            if (!assembly.isWorkingEnabled() || !assembly.onlineField || assembly.networkStorage() == null) {
                return false
            }
            assembly.refreshFluidStocks()
            return true
        }

        override fun available(type: AEKeyType<*>, ingredient: KeyIngredient): Long =
            if (refresh()) super.available(type, ingredient) else 0L

        override fun reserveInput(
            plan: PlanScratch, member: Int, type: AEKeyType<*>, entry: Int,
            ingredient: KeyIngredient, need: Long, consume: Boolean
        ): Long = if (consume && refresh()) super.reserveInput(plan, member, type, entry, ingredient, need, true) else 0L

        override fun commitInput(plan: PlanScratch, member: Int, type: AEKeyType<*>): Boolean {
            val success = extraction.commit(plan, member, true, getInventory())
            refresh()
            onContentsChanged()
            return success
        }

        override fun rollbackInput(plan: PlanScratch, member: Int, type: AEKeyType<*>) {
            extraction.rollback()
            refresh()
            onContentsChanged()
        }

        override fun forEachKey(type: AEKeyType<*>, visitor: KeyVisitor): Boolean =
            refresh() && super.forEachKey(type, visitor)

        override fun fillSearchMap(type: GTRecipeType, map: IntLongMap) {
            if (refresh()) super.fillSearchMap(type, map)
        }

        override fun hasStackInConfig(stack: GenericStack, checkExternal: Boolean): Boolean =
            super.hasStackInConfig(stack, false) || (checkExternal && assembly.testConfiguredInOtherPart(stack, true))

        override fun isAutoPull(): Boolean = assembly.isFluidAutoPull

        override fun isStocking(): Boolean = true
    }

    companion object {
        private const val AUTO_PULL_DISABLED = 0
        private const val AUTO_PULL_BOTH = 1
        private const val AUTO_PULL_ITEMS = 2
        private const val AUTO_PULL_FLUIDS = 3

        private val STOCK_AMOUNT_ORDER = Comparator.comparingLong<GenericStack>(GenericStack::amount)

        private fun offerLargest(queue: PriorityQueue<GenericStack>, stack: GenericStack) {
            if (queue.size < MEInputAssemblyPartMachine.CONFIG_SIZE) {
                queue.offer(stack)
            } else if (queue.peek()?.let { it.amount() < stack.amount() } == true) {
                queue.poll()
                queue.offer(stack)
            }
        }
    }
}
