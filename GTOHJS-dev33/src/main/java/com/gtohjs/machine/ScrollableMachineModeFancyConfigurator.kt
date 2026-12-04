package com.gtohjs.machine

import com.gregtechceu.gtceu.api.gui.GuiTextures
import com.gregtechceu.gtceu.api.gui.fancy.FancyMachineUIWidget
import com.gregtechceu.gtceu.api.machine.fancyconfigurator.MachineModeFancyConfigurator
import com.gregtechceu.gtceu.api.machine.feature.IRecipeLogicMachine
import com.lowdragmc.lowdraglib.gui.editor.ColorPattern
import com.lowdragmc.lowdraglib.gui.texture.GuiTextureGroup
import com.lowdragmc.lowdraglib.gui.texture.IGuiTexture
import com.lowdragmc.lowdraglib.gui.texture.ResourceBorderTexture
import com.lowdragmc.lowdraglib.gui.texture.TextTexture
import com.lowdragmc.lowdraglib.gui.util.ClickData
import com.lowdragmc.lowdraglib.gui.widget.ButtonWidget
import com.lowdragmc.lowdraglib.gui.widget.ImageWidget
import com.lowdragmc.lowdraglib.gui.widget.Widget
import java.util.function.Consumer
import java.util.function.Supplier
import kotlin.math.max
import kotlin.math.min

/** A row-snapping version of GTCEu's recipe-mode page with a five-row viewport. */
class ScrollableMachineModeFancyConfigurator(machine: IRecipeLogicMachine?) : MachineModeFancyConfigurator(machine) {
    override fun createMainPage(widget: FancyMachineUIWidget?): Widget {
        val recipeTypes = machine.getAvailableRecipeTypes()
        val visibleRows = max(1, min(MAX_VISIBLE_ROWS, recipeTypes.size))
        val viewportHeight: Int = visibleRows * ROW_HEIGHT

        val page: MachineModeConfigurator = MachineModeConfigurator(
            0, 0, PAGE_WIDTH, viewportHeight + PADDING * 2
        )
        page.setBackground(GuiTextures.BACKGROUND_INVERSE)

        val scrollArea = RowSnappingScrollGroup(
            PADDING, PADDING, PAGE_WIDTH - PADDING * 2, viewportHeight, ROW_HEIGHT
        )
        scrollArea.setYScrollBarWidth(SCROLLBAR_WIDTH)
        scrollArea.setYBarStyle(GuiTextures.SLIDER_BACKGROUND_VERTICAL, GuiTextures.BUTTON)
        scrollArea.setDraggable(false)

        for (i in recipeTypes.indices) {
            val modeIndex = i
            val y: Int = i * ROW_HEIGHT
            scrollArea.addWidget(
                ButtonWidget(
                    0, y, ITEM_WIDTH, ROW_HEIGHT, IGuiTexture.EMPTY,
                    Consumer { clickData: ClickData? -> machine.setActiveRecipeType(modeIndex) })
            )
            scrollArea.addWidget(
                ImageWidget(
                    0, y, ITEM_WIDTH, ROW_HEIGHT,
                    Supplier {
                        GuiTextureGroup(
                            ResourceBorderTexture.BUTTON_COMMON.copy().setColor(
                                if (machine.getActiveRecipeType() == modeIndex)
                                    ColorPattern.CYAN.color
                                else
                                    -1
                            ),
                            TextTexture(recipeTypes[modeIndex].registryName.toLanguageKey())
                                .setWidth(ITEM_WIDTH)
                                .setType(TextTexture.TextType.ROLL)
                        )
                    })
            )
        }

        page.addWidget(scrollArea)
        return page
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
