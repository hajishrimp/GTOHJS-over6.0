package com.gtohjs.machine

import com.lowdragmc.lowdraglib.gui.widget.DraggableScrollableWidgetGroup
import net.minecraft.util.Mth
import net.minecraftforge.api.distmarker.Dist
import net.minecraftforge.api.distmarker.OnlyIn
import kotlin.math.max

/** Shared scrolling only; mode synchronization remains in its native adapter. */
internal open class RowSnappingScrollGroup constructor(
    x: Int,
    y: Int,
    width: Int,
    height: Int,
    private val rowHeight: Int
) : DraggableScrollableWidgetGroup(x, y, width, height) {
    @OnlyIn(Dist.CLIENT)
    override fun mouseWheelMove(mouseX: Double, mouseY: Double, wheelDelta: Double): Boolean {
        if (!isMouseOverElement(mouseX, mouseY) || !isScrollable() || wheelDelta == 0.0) {
            return super.mouseWheelMove(mouseX, mouseY, wheelDelta)
        }

        val maxOffset = max(0, getMaxHeight() - getSize().height)
        if (maxOffset == 0) {
            return super.mouseWheelMove(mouseX, mouseY, wheelDelta)
        }

        val direction = if (wheelDelta > 0) -1 else 1
        setScrollYOffset(
            Mth.clamp(
                getScrollYOffset() + direction * rowHeight,
                0,
                maxOffset
            )
        )
        return true
    }

    @OnlyIn(Dist.CLIENT)
    override fun mouseReleased(mouseX: Double, mouseY: Double, button: Int): Boolean {
        val handled = super.mouseReleased(mouseX, mouseY, button)
        val maxOffset = max(0, getMaxHeight() - getSize().height)
        val snappedOffset = Math.round(getScrollYOffset() / rowHeight.toFloat()) * rowHeight
        setScrollYOffset(Mth.clamp(snappedOffset, 0, maxOffset))
        return handled
    }
}
