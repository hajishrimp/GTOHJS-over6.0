package com.gtohjs.machine

import appeng.api.stacks.AEFluidKey
import com.gregtechceu.gtceu.api.data.chemical.ChemicalHelper
import com.gregtechceu.gtceu.api.data.chemical.material.Material
import com.gregtechceu.gtceu.api.gui.GuiTextures
import com.gregtechceu.gtceu.api.gui.widget.IntInputWidget
import com.gregtechceu.gtceu.api.gui.widget.PhantomFluidWidget
import com.gregtechceu.gtceu.api.item.MetaMachineItem
import com.gregtechceu.gtceu.api.machine.MachineDefinition
import com.gregtechceu.gtceu.api.recipe.GTRecipeType
import com.gregtechceu.gtceu.api.transfer.key.KeyInventory
import com.gregtechceu.gtceu.api.transfer.key.Keys
import com.gregtechceu.gtceu.api.transfer.key.StackInventory
import com.gregtechceu.gtceu.uipro.styletemplate.UISizes
import com.gtohjs.machine.WildcardBlacklistSlot.ClickHandler
import com.lowdragmc.lowdraglib.gui.texture.TextTexture
import com.lowdragmc.lowdraglib.gui.widget.*
import com.lowdragmc.lowdraglib.gui.widget.layout.Align
import com.lowdragmc.lowdraglib.misc.ItemStackTransfer
import it.unimi.dsi.fastutil.ints.Int2ReferenceOpenHashMap
import it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet
import net.minecraft.network.chat.Component
import net.minecraft.network.chat.ComponentUtils
import net.minecraft.world.inventory.Slot
import net.minecraft.world.item.ItemStack
import net.minecraftforge.fluids.FluidStack
import java.util.function.Consumer
import java.util.function.Function
import java.util.function.Supplier

/** Shared widget construction for the wildcard provider's synchronized UI. */
internal class WildcardPatternWidgets(
    private val machine: MESuperWildcardPatternBufferPartMachine,
    private val blacklistedItems: StackInventory,
    private val blacklistedItemsStorageTransfer: ItemStackTransfer?,
    private val blacklistedFluids: KeyInventory<AEFluidKey>,
    private val blacklistedAltProcessableMachines: StackInventory,
    private val blacklistedAltProcessableMachinesStorageTransfer: ItemStackTransfer?,
    private val blacklistedMaterials: Int2ReferenceOpenHashMap<Material?>,
    private val blacklistedMaterialSet: ReferenceOpenHashSet<Material?>
) {
    private fun interface GridSlot {
        fun create(index: Int, x: Int, y: Int): Widget?
    }

    fun create(): Widget {
        val widget = WidgetGroup(0, 0, UISizes.CONTENT_WIDTH, GRID_TOP + GRID_HEIGHT)
        widget.addWidget(
            createLabeledConfiguratorWidget(
                0,
                0,
                Supplier { machine.getPatternPriority() },
                Consumer { value: Int? -> machine.setPatternPriority(value!!) },
                WildcardPatternLanguage.LANG_WILDCARD_PATTERN_BUFFER_PRIORITY,
                WildcardPatternLanguage.LANG_WILDCARD_PATTERN_BUFFER_PRIORITY_DESC
            )
        )

        widget.addWidget(
            createLabeledConfiguratorWidget(
                56,
                0,
                Supplier { machine.getMaxFluidsOutput() },
                Consumer { integer: Int? -> machine.setMaxFluidsOutput(integer!!) },
                WildcardPatternLanguage.LANG_WILDCARD_PATTERN_BUFFER_MAX_FLUID_OUTPUT_TYPES,
                WildcardPatternLanguage.LANG_WILDCARD_PATTERN_BUFFER_MAX_FLUID_OUTPUT_TYPES_DESC,
                WildcardPatternLanguage.LANG_WILDCARD_PATTERN_BUFFER_MAX_FLUID_OUTPUT_TYPES_EXAMPLE
            )
        )

        widget.addWidget(
            createLabeledConfiguratorWidget(
                112,
                0,
                Supplier { machine.getMaxItemsOutput() },
                Consumer { integer: Int? -> machine.setMaxItemsOutput(integer!!) },
                WildcardPatternLanguage.LANG_WILDCARD_PATTERN_BUFFER_MAX_ITEM_OUTPUT_TYPES,
                WildcardPatternLanguage.LANG_WILDCARD_PATTERN_BUFFER_MAX_ITEM_OUTPUT_TYPES_DESC,
                WildcardPatternLanguage.LANG_WILDCARD_PATTERN_BUFFER_MAX_ITEM_OUTPUT_TYPES_EXAMPLE
            )
        )

        val labelWidget = LabelWidget(UISizes.CONTENT_WIDTH / 2, 38, WildcardPatternLanguage.LANG_WILDCARD_PATTERN_BUFFER_BLACKLIST)
            .setAlign(Align.CENTER)
            .setHoverTooltips(Component.translatable(WildcardPatternLanguage.LANG_WILDCARD_PATTERN_BUFFER_BLACKLIST_DESC))
        widget.addWidget(labelWidget)
        widget.addWidget(createFluidBlacklistWidget())
        widget.addWidget(createItemBlacklistWidget())
        widget.addWidget(createMachineBlacklistWidget())

        return widget
    }

    private fun createItemBlacklistWidget(): Widget {
        return blacklistGrid(0, 9, GridSlot { index: Int, x: Int, y: Int ->
            WildcardBlacklistSlot.Companion.create(
                WildcardBlacklistSlot.Settings(
                    blacklistedItemsStorageTransfer,
                    index,
                    x * 18,
                    y * 18,
                    false,
                    ClickHandler { slot: Slot?, button: Int, held: ItemStack? ->
                        clickItemSlot(
                            index,
                            slot!!,
                            button,
                            held!!
                        )
                    },
                    Function { stack: ItemStack? -> Companion.itemMaterialTooltip(stack!!) })
            )!!
                .setClearSlotOnRightClick(false).setChangeListener(Runnable { machine.onChanged() })
        })
    }

    private fun clickItemSlot(index: Int, slot: Slot, button: Int, held: ItemStack): ItemStack {
        val previous = slot.getItem().copy()
        val current = itemMaterial(previous)
        val incoming = itemMaterial(held)
        if (incoming == null || button == 1 || button == 2) {
            fillPhantomSlot(slot, ItemStack.EMPTY)
            blacklistedItems.setStackInSlot(index, ItemStack.EMPTY)
            machine.loadBlacklistData()
        } else if (current !== incoming && !blacklistedMaterialSet.contains(incoming)) {
            fillPhantomSlot(slot, held)
            blacklistedItems.setStackInSlot(index, held.copy())
            machine.loadBlacklistData()
        }
        return previous
    }

    private fun createFluidBlacklistWidget(): Widget {
        val shift = blacklistedItems.getSlots()
        return blacklistGrid(1, 9, GridSlot { fluidIndex: Int, x: Int, y: Int ->
            object : PhantomFluidWidget(
                null, 0,
                x * 18, y * 18, 18, 18,
                Supplier {
                    val key = blacklistedFluids.keyAt(fluidIndex)
                    if (key == null) FluidStack.EMPTY else Keys.toFluidStack(key, blacklistedFluids.amountAt(fluidIndex))
                },
                Consumer { fluid ->
                    val shiftedIndex = fluidIndex + shift
                    if (!fluid.isEmpty) {
                        val material = ChemicalHelper.getMaterial(fluid.fluid) ?: return@Consumer
                        for (entry in blacklistedMaterials.int2ReferenceEntrySet()) {
                            if (entry.intKey != shiftedIndex && entry.value === material) return@Consumer
                        }
                    }
                    setFluid(fluidIndex, fluid)
                }
            ) {
                override fun getFullTooltipTexts(): MutableList<Component?> {
                    val superTexts = super.getFullTooltipTexts()
                    val mat = renderedFluid()?.let { ChemicalHelper.getMaterial(it.fluid) }
                    if (mat != null) {
                        superTexts.add(
                            0,
                            Component.translatable("metaitem.tool.tooltip.primary_material", mat.getLocalizedName())
                        )
                    }
                    return superTexts
                }
            }.setShowAmount(false).setBackground(GuiTextures.FLUID_SLOT)
        })
    }

    private fun createMachineBlacklistWidget(): Widget {
        return blacklistGrid(2, 3, GridSlot { index: Int, x: Int, y: Int ->
            WildcardBlacklistSlot.Companion.create(
                WildcardBlacklistSlot.Settings(
                    blacklistedAltProcessableMachinesStorageTransfer,
                    index,
                    x * 18,
                    y * 18,
                    true,
                    ClickHandler { slot: Slot?, button: Int, held: ItemStack? ->
                        clickMachineSlot(
                            index,
                            slot!!,
                            button,
                            held!!
                        )
                    },
                    Function { stack: ItemStack? -> Companion.machineTypeTooltip(stack!!) })
            )!!
                .setClearSlotOnRightClick(false).setChangeListener(Runnable { machine.onChanged() })
        })
    }

    private fun clickMachineSlot(index: Int, slot: Slot, button: Int, held: ItemStack): ItemStack {
        val previous = slot.getItem().copy()
        if (held.isEmpty() || button == 1 || button == 2) {
            fillPhantomSlot(slot, ItemStack.EMPTY)
            blacklistedAltProcessableMachines.setStackInSlot(index, ItemStack.EMPTY)
            machine.loadBlacklistData()
        } else if (held.getItem() is MetaMachineItem && canSetMachine(previous, held)) {
            fillPhantomSlot(slot, held)
            blacklistedAltProcessableMachines.setStackInSlot(index, held.copy())
            machine.loadBlacklistData()
        }
        return previous
    }

    private fun canSetMachine(previous: ItemStack, held: ItemStack): Boolean {
        if (!previous.isEmpty()) return previous.getItem() !== held.getItem()
        return (0 until blacklistedAltProcessableMachines.slots).none {
            blacklistedAltProcessableMachines.getStackInSlot(it).item === held.item
        }
    }

    private fun setFluid(index: Int, fs: FluidStack) {
        val key = Keys.fluid(fs)
        blacklistedFluids.set(index, key, if (key == null) 0L else 1L)
        machine.loadBlacklistData()
        machine.onChanged()
    }

    private fun createLabeledConfiguratorWidget(
        x: Int, y: Int,
        getter: Supplier<Int?>, setter: Consumer<Int?>?,
        labelLangKey: String, vararg descLangKey: String?
    ): Widget {
        val priorityGroup = WidgetGroup(x, y, CONFIG_WIDTH, 30)

        val labelWidget = ImageWidget(
            0, 0, CONFIG_WIDTH, 12,
            TextTexture(Component.translatable(labelLangKey).getString())
                .setType(TextTexture.TextType.LEFT_HIDE)
                .setWidth(CONFIG_WIDTH)
        )
            .setHoverTooltips(
                *descLangKey.map { Component.translatable(it!!) }.toTypedArray())
        priorityGroup.addWidget(labelWidget)

        val priority = getter.get()
        val priorityWidget: Widget? = IntInputWidget(0, 14, CONFIG_WIDTH, 12, getter, setter)
            .setMin(Int.MIN_VALUE)
            .setValue(priority)
        priorityGroup.addWidget(priorityWidget)
        return priorityGroup
    }

    companion object {
        private const val CONFIG_WIDTH = 50
        private const val GRID_LEFT = 5
        private const val GRID_TOP = 54
        private const val GRID_COLUMNS = 2
        private const val GRID_WIDTH = 18 * GRID_COLUMNS + 8
        private const val GRID_HEIGHT = GRID_WIDTH - 2

        private fun blacklistGrid(column: Int, rows: Int, factory: GridSlot): Widget {
            val container = WidgetGroup(GRID_LEFT + column * (GRID_WIDTH + 10), GRID_TOP, GRID_WIDTH, GRID_HEIGHT)
            val scroll = DraggableScrollableWidgetGroup(4, 4, GRID_WIDTH - 8, GRID_HEIGHT - 8)
            for (index in 0..<rows * GRID_COLUMNS) {
                scroll.addWidget(factory.create(index, index % GRID_COLUMNS, index / GRID_COLUMNS))
            }
            container.addWidget(scroll)
            container.setBackground(GuiTextures.BACKGROUND_INVERSE)
            return container
        }

        private fun itemMaterial(stack: ItemStack): Material? {
            val contents = ChemicalHelper.getMaterialStack(stack)
            return if (contents.isEmpty) null else contents.material()
        }

        private fun itemMaterialTooltip(stack: ItemStack): Component? {
            val material = itemMaterial(stack) ?: return null
            return Component.translatable(
                "metaitem.tool.tooltip.primary_material", material.getLocalizedName()
            )
        }

        private fun machineTypeTooltip(stack: ItemStack): Component? {
            val item = stack.getItem() as? MetaMachineItem ?: return null
            val definition: MachineDefinition? = item.getDefinition()
            val types = if (definition == null) null else definition.getRecipeTypes()
            if (types == null) return null
            val labels = types.mapNotNull { type ->
                MESuperWildcardPatternBufferPartMachine.recipeTypeId(type)?.let { id ->
                    Component.translatable("gtceu." + id.path)
                }
            }
            if (labels.isEmpty()) return null
            val joined = labels.reduce { result, label -> result.append(ComponentUtils.DEFAULT_SEPARATOR).append(label) }
            return Component.translatable("gtocore.lang.template.recipes_type.-1712405057", joined)
        }

        private fun fillPhantomSlot(slot: Slot, stackHeld: ItemStack) {
            if (stackHeld.isEmpty()) {
                slot.set(ItemStack.EMPTY)
            } else {
                val phantomStack = stackHeld.copy()
                phantomStack.setCount(1)
                slot.set(phantomStack)
            }
        }
    }
}
