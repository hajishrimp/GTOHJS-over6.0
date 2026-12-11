package com.gtohjs.machine

import appeng.api.networking.IGrid
import appeng.api.networking.IGridNodeListener
import appeng.api.stacks.AEFluidKey
import appeng.api.stacks.AEItemKey
import appeng.api.stacks.AEKey
import appeng.api.stacks.AEKeyType
import appeng.api.stacks.AEKeyTypes
import appeng.api.storage.StorageHelper
import com.gregtechceu.gtceu.api.blockentity.MetaMachineBlockEntity
import com.gregtechceu.gtceu.api.gui.fancy.TabsWidget
import com.suried.gtoutils.schedule.Task
import com.gregtechceu.gtceu.api.recipe.handler.IO
import com.gregtechceu.gtceu.api.recipe.handler.IRecipeHandler
import com.gregtechceu.gtceu.api.recipe.handler.PlanScratch
import com.gregtechceu.gtceu.api.recipe.handler.RecipeHandlerUnit
import com.gregtechceu.gtceu.integration.ae2.utils.KeyStorage
import com.gregtechceu.gtceu.uipro.UIElement
import com.gregtechceu.gtceu.uipro.elements.Button
import com.gregtechceu.gtceu.uipro.elements.ConfirmButton
import com.gregtechceu.gtceu.uipro.elements.PageView
import com.gregtechceu.gtceu.uipro.elements.SlotGrid
import com.gregtechceu.gtceu.uipro.elements.Stepper
import com.gregtechceu.gtceu.uipro.styletemplate.UISizes
import com.gregtechceu.gtceu.uipro.styletemplate.UITheme
import com.gto.datasynclib.annotations.SaveToDisk
import com.gtocore.api.gui.configurators.MultiMachineModeFancyConfigurator
import com.gtocore.common.machine.multiblock.part.ae.MEPatternPartMachine
import com.gtocore.common.machine.multiblock.part.ae.PatternBufferType
import com.gtohjs.config.MEPatternBufferConfig
import com.lowdragmc.lowdraglib.gui.widget.Widget
import net.minecraft.nbt.CompoundTag
import net.minecraft.nbt.ListTag
import net.minecraft.nbt.Tag
import java.util.function.Consumer

/**
 * Adds long-capacity item and fluid output buffers to GTO's pattern-buffer input
 * implementation. Outputs are inserted into the connected ME network immediately;
 * anything the network cannot currently accept remains persisted for retry.
 */
abstract class MEOutputCapablePatternBufferPartMachine protected constructor(
    holder: MetaMachineBlockEntity,
    type: PatternBufferType
) : MEPatternBufferRecipeTypeAdapter(holder, type), MEPatternBufferOutputAccess {
    @field:SaveToDisk
    private val gtohjsOutputItems = KeyStorage()

    @field:SaveToDisk
    private val gtohjsOutputFluids = KeyStorage()

    private val gtohjsOutputHandler: IRecipeHandler
    private val gtohjsRecipeHandlers: List<RecipeHandlerUnit>
    private var gtohjsOutputSubscription: Task? = null

    init {
        gtohjsOutputHandler = OutputHandler(this)
        val handlers = ArrayList<RecipeHandlerUnit>(super.getRecipeHandlers())
        handlers.add(RecipeHandlerUnit.of(IO.OUT, this, java.util.List.of<IRecipeHandler>(gtohjsOutputHandler)))
        gtohjsRecipeHandlers = java.util.List.copyOf<RecipeHandlerUnit>(handlers)
    }

    override fun getRecipeHandlers(): List<RecipeHandlerUnit> {
        return gtohjsRecipeHandlers
    }

    override fun `gtohjs$getOutputHandler`(): IRecipeHandler {
        return gtohjsOutputHandler
    }

    override fun attachSideTabs(sideTabs: TabsWidget) {
        val tabs = sideTabs.subTabs
        val firstNewTab = tabs.size
        super.attachSideTabs(sideTabs)
        val modeTab = (firstNewTab until tabs.size).firstOrNull {
            tabs[it] is MultiMachineModeFancyConfigurator
        } ?: return
        tabs[modeTab] = ScrollablePatternBufferModeFancyConfigurator(
            getRecipeTypes(), recipeType, Consumer(::setRecipeType)
        )
    }

    override fun createUIWidget(): Widget {
        val slotCount = getPatternInventory().slots
        if (slotCount == 0) return super.createUIWidget()

        val columns = MEPatternBufferConfig.columnsFor(this)
        val rows = MEPatternBufferConfig.rowsFor(this)
        val slotsPerPage = columns * rows
        val pageCount = (slotCount + slotsPerPage - 1) / slotsPerPage
        val gridWidth = columns * UISizes.SLOT_SIZE
        val width = maxOf(UISizes.CONTENT_WIDTH, gridWidth)
        val visibleRows = minOf(rows, (slotCount + columns - 1) / columns)
        val root = UIElement.column(width).layout { it.gapAll(UISizes.SECTION_GAP.toFloat()) }
        val pages = PageView(width, visibleRows * UISizes.SLOT_SIZE)

        for (start in 0 until slotCount step slotsPerPage) {
            val count = minOf(slotsPerPage, slotCount - start)
            pages.addPage { page ->
                page.layout { it.alignCenter() }
                val grid = SlotGrid.of(columns, count) { slot -> createPatternSlot(start + slot) }
                page.addChild(grid.layout { it.width(gridWidth.toFloat()) })
            }
        }
        root.addChild(pages)

        val cacheActions = hasRecipeCacheButtons()
        if (pageCount == 1 && !cacheActions) return root

        val footer = UIElement.centeredRow(UISizes.CONTROL_HEIGHT).layout { it.width(width.toFloat()) }
        if (pageCount > 1) {
            footer.addChild(
                Stepper.of(UISizes.VALUE_WIDTH, pages::getPage, pages::selectPage, 0, pageCount - 1)
                    .setFormatter { "${it + 1}/$pageCount" }
            )
        }
        footer.addChild(UIElement.flexSpacer())
        if (cacheActions) attachRecipeCacheButtons(footer)
        return root.addChild(footer)
    }

    private fun attachRecipeCacheButtons(footer: UIElement) {
        footer.addChildren(
            Button.text(UISizes.BUTTON_WIDTH, MEPatternPartMachine.CLEAR_MACHINE_RECIPE_CACHE)
                .setOnServerClick(Runnable(::clearMachineRecipeCache))
                .tooltips(MEPatternPartMachine.CLEAR_MACHINE_RECIPE_CACHE_TOOLTIP),
            ConfirmButton.of(UISizes.BUTTON_WIDTH, MEPatternPartMachine.CLEAR_PATTERN_RECIPE_CACHE)
                .setOnServerConfirm(::clearPatternRecipeCache)
                .setVariant(UITheme.ButtonVariant.DANGER)
                .tooltips(MEPatternPartMachine.CLEAR_PATTERN_RECIPE_CACHE_TOOLTIP)
        )
    }

    override fun onLoad() {
        super.onLoad()
        gtohjsFlushOutputs()
    }

    override fun onUnload() {
        gtohjsStopOutputSubscription()
        super.onUnload()
    }

    override fun onMainNodeStateChanged(reason: IGridNodeListener.State) {
        super.onMainNodeStateChanged(reason)
        gtohjsFlushOutputs()
    }

    override fun onMachineRemoved() {
        gtohjsFlushOutputs()
        super.onMachineRemoved()
    }

    override fun saveToItem(tag: CompoundTag) {
        super.saveToItem(tag)
        tag.put(ITEM_OUTPUT_TAG, gtohjsWriteStorage(gtohjsOutputItems))
        tag.put(FLUID_OUTPUT_TAG, gtohjsWriteStorage(gtohjsOutputFluids))
    }

    override fun loadFromItem(tag: CompoundTag) {
        // Dev33 already bounds the native slot list and accepts legacy slot tags.
        super.loadFromItem(tag)
        gtohjsReadStorage(
            tag.getList(ITEM_OUTPUT_TAG, Tag.TAG_COMPOUND.toInt()),
            gtohjsOutputItems,
            AEItemKey::class.java
        )
        gtohjsReadStorage(
            tag.getList(FLUID_OUTPUT_TAG, Tag.TAG_COMPOUND.toInt()),
            gtohjsOutputFluids,
            AEFluidKey::class.java
        )
    }

    private fun gtohjsAcceptOutput(key: AEKey, amount: Long, overflow: KeyStorage) {
        overflow.storage.insert(key, amount)
        overflow.onChanged()
        onChanged()
        gtohjsFlushOutputs()
    }

    private fun gtohjsFlushOutputs() {
        if (isRemote()) {
            return
        }
        val grid = getMainNode().getGrid()
        if (grid != null) {
            gtohjsFlushStorage(grid, gtohjsOutputItems)
            gtohjsFlushStorage(grid, gtohjsOutputFluids)
        }
        gtohjsUpdateOutputSubscription()
    }

    private fun gtohjsFlushStorage(grid: IGrid, storage: KeyStorage) {
        var changed = false
        val iterator = storage.iterator()
        while (iterator.hasNext()) {
            val entry = iterator.next()
            val amount = entry.longValue
            val inserted = StorageHelper.poweredInsert(
                grid.energyService, grid.storageService.inventory, entry.key, amount, actionSource
            )
            if (inserted <= 0) continue
            changed = true
            if (inserted >= amount) iterator.remove()
            else entry.setValue(amount - inserted)
        }
        if (changed) {
            storage.onChanged()
            onChanged()
        }
    }

    private fun gtohjsUpdateOutputSubscription() {
        if (isRemote()) {
            return
        }
        if (!gtohjsOutputItems.isEmpty() || !gtohjsOutputFluids.isEmpty()) {
            gtohjsOutputSubscription = subscribeServerTick(
                gtohjsOutputSubscription,
                Runnable { this.gtohjsFlushOutputs() },
                20
            )
        } else {
            gtohjsStopOutputSubscription()
        }
    }

    private fun gtohjsStopOutputSubscription() {
        gtohjsOutputSubscription = Task.cancel(gtohjsOutputSubscription)
    }

    private class OutputHandler(private val owner: MEOutputCapablePatternBufferPartMachine) : IRecipeHandler {
        override fun handlesItems(): Boolean = true

        override fun handlesFluids(): Boolean = true

        override fun isInfiniteCapacity(type: AEKeyType<*>): Boolean =
            type === AEKeyTypes.ITEMS || type === AEKeyTypes.FLUIDS

        override fun reserveOutput(
            plan: PlanScratch, member: Int, type: AEKeyType<*>, entry: Int, key: AEKey, amount: Long
        ): Long = if (isInfiniteCapacity(type) && key.type === type) amount else 0L

        override fun insertOutput(type: AEKeyType<*>, key: AEKey, amount: Long): Long {
            if (amount <= 0L || key.type !== type) return 0L
            val storage = when (type) {
                AEKeyTypes.ITEMS -> owner.gtohjsOutputItems
                AEKeyTypes.FLUIDS -> owner.gtohjsOutputFluids
                else -> return 0L
            }
            owner.gtohjsAcceptOutput(key, amount, storage)
            return amount
        }
    }

    companion object {
        private const val ITEM_OUTPUT_TAG = "gtohjsOutputItems"
        private const val FLUID_OUTPUT_TAG = "gtohjsOutputFluids"

        private fun gtohjsWriteStorage(storage: KeyStorage): ListTag {
            val result = ListTag()
            for (entry in storage) {
                if (entry.longValue > 0L) {
                    val value = CompoundTag()
                    value.put("key", entry.key.toTagGeneric())
                    value.putLong("amount", entry.longValue)
                    result.add(value)
                }
            }
            return result
        }

        private fun gtohjsReadStorage(values: ListTag, storage: KeyStorage, keyType: Class<out AEKey?>) {
            storage.storage.clear()
            for (value in values) {
                if (value is CompoundTag) {
                    val key = AEKey.fromTagGeneric(value.getCompound("key"))
                    val amount = value.getLong("amount")
                    if (keyType.isInstance(key) && amount > 0L) storage.storage.insert(key, amount)
                }
            }
            storage.onChanged()
        }
    }
}
