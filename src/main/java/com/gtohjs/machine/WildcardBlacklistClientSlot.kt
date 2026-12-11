package com.gtohjs.machine

import com.gregtechceu.gtceu.api.gui.GuiTextures
import com.gregtechceu.gtceu.integration.ae2.gui.widget.list.AEListGridWidget
import com.lowdragmc.lowdraglib.gui.util.DrawerHelper
import net.minecraft.ChatFormatting
import net.minecraft.client.gui.GuiGraphics
import net.minecraft.network.chat.Component
import net.minecraft.world.item.ItemStack
import net.minecraftforge.api.distmarker.Dist
import net.minecraftforge.api.distmarker.OnlyIn

@OnlyIn(Dist.CLIENT)
internal class WildcardBlacklistClientSlot private constructor(settings: Settings) : WildcardBlacklistSlot(settings) {
    override fun drawInBackground(graphics: GuiGraphics, mouseX: Int, mouseY: Int, partialTicks: Float) {
        super.drawInBackground(graphics, mouseX, mouseY, partialTicks)
        val position = getPosition()
        GuiTextures.SLOT.draw(graphics, mouseX, mouseY, position.x.toFloat(), position.y.toFloat(), 18, 18)
        GuiTextures.CONFIG_ARROW_DARK.draw(graphics, mouseX, mouseY, position.x.toFloat(), position.y.toFloat(), 18, 18)
        val stackX = position.x + 1
        val stackY = position.y + 1
        val stack: ItemStack?
        if (getHandler() != null) {
            stack = getHandler()!!.getItem()
            DrawerHelper.drawItemStack(graphics, stack, stackX, stackY, -0x1, null)
        }
        if (isMouseOver(position.x, position.y + 18, 18, 18, mouseX.toDouble(), mouseY.toDouble())) {
            AEListGridWidget.drawSelectionOverlay(graphics, stackX, stackY + 18, 16, 16)
        }
    }

    override fun drawInForeground(graphics: GuiGraphics, mouseX: Int, mouseY: Int, partialTicks: Float) {
        super.drawInForeground(graphics, mouseX, mouseY, partialTicks)
        if (!isMachineFilter || slotReference == null || !drawHoverTips || gui == null || !isMouseOverElement(
                mouseX.toDouble(),
                mouseY.toDouble()
            ) || getHoverElement(mouseX.toDouble(), mouseY.toDouble()) !== this
        ) return
        val stack = slotReference!!.getItem()
        if (stack.isEmpty()) {
            gui.getModularUIGui().setHoverTooltip(
                java.util.List.of<Component?>(
                    Component.translatable(WildcardPatternLanguage.LANG_WILDCARD_PATTERN_BUFFER_MACHINE_FILTER_SLOTS)
                        .withStyle(ChatFormatting.WHITE),
                    Component.translatable(WildcardPatternLanguage.LANG_WILDCARD_PATTERN_BUFFER_MACHINE_FILTER_SLOTS_DESC_1)
                        .withStyle(ChatFormatting.GRAY),
                    Component.translatable(WildcardPatternLanguage.LANG_WILDCARD_PATTERN_BUFFER_MACHINE_FILTER_SLOTS_DESC_2)
                        .withStyle(ChatFormatting.GRAY),
                    Component.translatable(WildcardPatternLanguage.LANG_WILDCARD_PATTERN_BUFFER_MACHINE_FILTER_SLOTS_DESC_3)
                        .withStyle(ChatFormatting.GRAY)
                ),
                stack, null, stack.getTooltipImage().orElse(null)
            )
        }
    }

    companion object {
        @JvmStatic
        fun create(settings: Settings): WildcardBlacklistSlot {
            return WildcardBlacklistClientSlot(settings)
        }
    }
}
