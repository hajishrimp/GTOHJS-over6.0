package com.gtohjs.client

import appeng.items.tools.powered.AbstractPortableCell
import com.gtohjs.GTOHJS
import com.gtohjs.item.GTOHJSItems
import net.minecraft.world.item.ItemStack
import net.minecraftforge.api.distmarker.Dist
import net.minecraftforge.client.event.RegisterColorHandlersEvent
import net.minecraftforge.eventbus.api.SubscribeEvent
import net.minecraftforge.fml.common.Mod

/** Reuses AE2's LED and housing tint behavior for the two custom portable cells. */
@Mod.EventBusSubscriber(modid = GTOHJS.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = [Dist.CLIENT])
class GTOHJSItemColorRegistration private constructor() {
    companion object {
        @JvmStatic
        @SubscribeEvent
        fun registerItemColors(event: RegisterColorHandlersEvent.Item) {
            event.register(
                GTOHJSItemColorRegistration::portableCellColor,
                GTOHJSItems.NORMAL_AE_COMPONENT_PACK.get(),
                GTOHJSItems.SUPER_AE_COMPONENT_PACK.get()
            )
        }

        private fun portableCellColor(stack: ItemStack, tintIndex: Int): Int =
            AbstractPortableCell.getColor(stack, tintIndex)
    }
}
