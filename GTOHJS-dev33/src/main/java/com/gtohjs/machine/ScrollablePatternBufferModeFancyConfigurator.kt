package com.gtohjs.machine

import com.gregtechceu.gtceu.api.gui.GuiTextures
import com.gregtechceu.gtceu.api.gui.fancy.FancyMachineUIWidget
import com.gregtechceu.gtceu.api.recipe.GTRecipeType
import com.gtocore.api.gui.configurators.MultiMachineModeFancyConfigurator
import com.lowdragmc.lowdraglib.gui.editor.ColorPattern
import com.lowdragmc.lowdraglib.gui.texture.GuiTextureGroup
import com.lowdragmc.lowdraglib.gui.texture.IGuiTexture
import com.lowdragmc.lowdraglib.gui.texture.ResourceBorderTexture
import com.lowdragmc.lowdraglib.gui.texture.TextTexture
import com.lowdragmc.lowdraglib.gui.util.ClickData
import com.lowdragmc.lowdraglib.gui.widget.ButtonWidget
import com.lowdragmc.lowdraglib.gui.widget.ImageWidget
import com.lowdragmc.lowdraglib.gui.widget.Widget
import com.lowdragmc.lowdraglib.gui.widget.WidgetGroup
import net.minecraft.network.FriendlyByteBuf
import java.util.function.Consumer
import java.util.function.Supplier
import kotlin.math.max
import kotlin.math.min

/** GTO mode tab with a five-row viewport and row-snapping mouse-wheel scrolling. */
class ScrollablePatternBufferModeFancyConfigurator(
    recipeTypes: MutableList<GTRecipeType?>,
    selected: GTRecipeType?,
    onChange: Consumer<GTRecipeType?>
) : MultiMachineModeFancyConfigurator(recipeTypes, selected, onChange) {
    private val modeCount: Int

    init {
        this.modeCount = if (recipeTypes.isEmpty())
            1
        else
            (recipeTypes.size + 1
                    + (if (selected != null && !recipeTypes.contains(selected)) 1 else 0))
    }

    override fun createMainPage(widget: FancyMachineUIWidget?): Widget {
        val visibleRows = max(1, min(MAX_VISIBLE_ROWS, modeCount))
        val viewportHeight: Int = visibleRows * ROW_HEIGHT
        val page = WidgetGroup(0, 0, PAGE_WIDTH, viewportHeight + PADDING * 2)
        page.setBackground(GuiTextures.BACKGROUND_INVERSE)

        val scrollArea = SynchronizedModeScrollGroup(
            PADDING, PADDING, PAGE_WIDTH - PADDING * 2, viewportHeight
        )
        scrollArea.setYScrollBarWidth(SCROLLBAR_WIDTH)
        scrollArea.setYBarStyle(GuiTextures.SLIDER_BACKGROUND_VERTICAL, GuiTextures.BUTTON)
        scrollArea.setDraggable(false)

        for (i in 0..<modeCount) {
            val modeIndex = i
            val y: Int = i * ROW_HEIGHT
            scrollArea.addWidget(
                ButtonWidget(
                    0, y, ITEM_WIDTH, ROW_HEIGHT, IGuiTexture.EMPTY,
                    Consumer { clickData: ClickData? -> setMode(modeIndex) })
            )
            scrollArea.addWidget(
                ImageWidget(
                    0, y, ITEM_WIDTH, ROW_HEIGHT,
                    Supplier {
                        GuiTextureGroup(
                            ResourceBorderTexture.BUTTON_COMMON.copy().setColor(
                                if (getCurrentMode() == modeIndex) ColorPattern.CYAN.color else -1
                            ),
                            TextTexture(getLanguageKey(modeIndex))
                                .setWidth(ITEM_WIDTH)
                                .setType(TextTexture.TextType.ROLL)
                        )
                    })
            )
        }

        page.addWidget(scrollArea)
        return page
    }

    private inner class SynchronizedModeScrollGroup(x: Int, y: Int, width: Int, height: Int) :
        RowSnappingScrollGroup(x, y, width, height, ROW_HEIGHT) {
        override fun writeInitialData(buffer: FriendlyByteBuf) {
            buffer.writeVarInt(getCurrentMode())
        }

        override fun readInitialData(buffer: FriendlyByteBuf) {
            setMode(buffer.readVarInt())
        }

        override fun detectAndSendChanges() {
            writeUpdateInfo(0, Consumer { buffer: FriendlyByteBuf? -> buffer!!.writeVarInt(getCurrentMode()) })
        }

        override fun readUpdateInfo(id: Int, buffer: FriendlyByteBuf) {
            if (id == 0) {
                setMode(buffer.readVarInt())
            }
        }
    }

    companion object {
        private const val MAX_VISIBLE_ROWS = 5
        private const val ROW_HEIGHT = 20
        private const val PAGE_WIDTH = 140
        private const val PADDING = 2
        private const val SCROLLBAR_WIDTH = 8
        private val ITEM_WIDTH: Int = PAGE_WIDTH - PADDING * 2 - SCROLLBAR_WIDTH
    }
}
