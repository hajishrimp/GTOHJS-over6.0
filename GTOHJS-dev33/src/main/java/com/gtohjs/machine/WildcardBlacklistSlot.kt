package com.gtohjs.machine

import com.lowdragmc.lowdraglib.gui.widget.PhantomSlotWidget
import com.lowdragmc.lowdraglib.misc.ItemStackTransfer
import net.minecraft.network.chat.Component
import net.minecraft.world.inventory.ClickType
import net.minecraft.world.inventory.Slot
import net.minecraft.world.item.ItemStack
import net.minecraftforge.fml.DistExecutor
import java.util.function.Function
import java.util.function.Supplier

/** Backend for identical phantom-slot actions on the client and server. */
internal open class WildcardBlacklistSlot constructor(private val settings: Settings) : PhantomSlotWidget(
    settings.items, settings.index, settings.x, settings.y
) {
    @JvmRecord
    internal data class Settings(
        val items: ItemStackTransfer?, val index: Int, val x: Int, val y: Int, val machineFilter: Boolean,
        val click: ClickHandler?, val tooltip: Function<ItemStack?, Component?>?
    )

    internal fun interface ClickHandler {
        fun click(slot: Slot?, button: Int, held: ItemStack?): ItemStack?
    }

    val isMachineFilter: Boolean
        get() = settings.machineFilter

    override fun slotClickPhantom(slot: Slot?, button: Int, type: ClickType?, held: ItemStack?): ItemStack? {
        return settings.click!!.click(slot, button, held)
    }

    override fun areItemsEqual(first: ItemStack, second: ItemStack): Boolean {
        return if (settings.machineFilter) first.getItem() === second.getItem() else super.areItemsEqual(first, second)
    }

    override fun getFullTooltipTexts(): MutableList<Component?> {
        val text = super.getFullTooltipTexts()
        if (slotReference != null) {
            val detail = settings.tooltip!!.apply(slotReference!!.getItem())
            if (detail != null) text.add(0, detail)
        }
        return text
    }

    companion object {
        @JvmStatic
        fun create(settings: Settings): WildcardBlacklistSlot? {
            return DistExecutor.unsafeRunForDist<WildcardBlacklistSlot?>(
                Supplier { Supplier { WildcardBlacklistClientSlot.Companion.create(settings) } },
                Supplier { Supplier { WildcardBlacklistSlot(settings) } })
        }
    }
}
