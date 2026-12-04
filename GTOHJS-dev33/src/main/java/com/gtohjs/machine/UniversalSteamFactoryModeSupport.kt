package com.gtohjs.machine

import com.gregtechceu.gtceu.api.GTValues
import com.gregtechceu.gtceu.api.gui.fancy.FancyMachineUIWidget
import com.gregtechceu.gtceu.api.gui.fancy.IFancyUIProvider
import com.gregtechceu.gtceu.api.gui.fancy.TabsWidget
import com.gregtechceu.gtceu.api.gui.fancy.TooltipsPanel
import com.gregtechceu.gtceu.api.machine.MachineDefinition
import com.gregtechceu.gtceu.api.machine.MetaMachine
import com.gregtechceu.gtceu.api.recipe.GTRecipe
import com.gregtechceu.gtceu.api.recipe.GTRecipeType
import com.gregtechceu.gtceu.common.machine.multiblock.steam.SteamParallelMultiblockMachine
import com.gtocore.common.machine.multiblock.steam.BaseSteamMultiblockMachine
import com.lowdragmc.lowdraglib.gui.modular.ModularUI
import com.lowdragmc.lowdraglib.gui.texture.IGuiTexture
import com.lowdragmc.lowdraglib.gui.texture.ItemStackTexture
import com.lowdragmc.lowdraglib.gui.util.ClickData
import com.lowdragmc.lowdraglib.gui.widget.ComponentPanelWidget
import com.lowdragmc.lowdraglib.gui.widget.DraggableScrollableWidgetGroup
import com.lowdragmc.lowdraglib.gui.widget.LabelWidget
import com.lowdragmc.lowdraglib.gui.widget.Widget
import net.minecraft.network.chat.Component
import net.minecraft.resources.ResourceLocation
import net.minecraft.world.entity.player.Player
import java.util.function.BiConsumer
import java.util.function.Consumer
import kotlin.math.max
import kotlin.math.min

/**
 * Keeps the native GTO large-steam controller and supplies the Fancy UI used by
 * large electric multiblocks. The adapter is selected only by machine ID.
 */
object UniversalSteamFactoryModeSupport {
    private val MACHINE_ID = ResourceLocation.parse("gtocore:universal_steam_factory")
    private val MAX_RECIPE_EUT = GTValues.V[GTValues.MV]

    /** Adds the current mode to the native steam display text. */
    @JvmStatic
    fun appendDisplayText(machine: BaseSteamMultiblockMachine, textList: MutableList<Component?>) {
        if (!isUniversalSteamFactory(machine)) {
            return
        }
        val types: Array<out GTRecipeType>? = machine.getAvailableRecipeTypes()
        if (types == null || types.size <= 1) {
            return
        }

        val active = max(0, min(machine.getActiveRecipeType(), types.size - 1))
        val current: GTRecipeType? = types[active]
        val currentId: ResourceLocation? = current?.registryName
        val currentName: Component = if (currentId == null)
            Component.literal("?")
        else
            Component.translatable(currentId.toLanguageKey())
        textList.add(
            Component.translatable(
                "gtohjs.machine.universal_steam_factory.mode",
                active + 1,
                types.size,
                currentName
            )
        )
    }

    /**
     * Returns a Fancy UI only for the universal factory. A null result tells the
     * transformed native method to keep its original steam UI for every other
     * controller.
     */
    @JvmStatic
    fun createFancyUI(machine: SteamParallelMultiblockMachine, player: Player?): ModularUI? {
        val definition = universalDefinition(machine)
        if (definition == null) return null
        return ModularUI(176, 166, machine, player)
            .widget(FancyMachineUIWidget(UniversalSteamFactoryPage(machine, definition), 176, 166))
    }

    /**
     * Keeps high-tier steam hatches from raising this controller's recipe tier
     * above MV. Every other native GTO steam controller passes through unchanged.
     */
    @JvmStatic
    fun isRecipeWithinMvLimit(machine: BaseSteamMultiblockMachine?, recipe: GTRecipe?): Boolean {
        return !isUniversalSteamFactory(machine) ||
                recipe != null && recipe.getInputEUt() <= MAX_RECIPE_EUT
    }

    /** Applies after native steam parallelism, duration scaling and overclocking. */
    @JvmStatic
    fun lockRecipeDuration(machine: BaseSteamMultiblockMachine?, recipe: GTRecipe?): GTRecipe? {
        if (isUniversalSteamFactory(machine) && recipe != null) {
            recipe.duration = 1
        }
        return recipe
    }

    private fun isUniversalSteamFactory(machine: MetaMachine?): Boolean {
        return universalDefinition(machine) != null
    }

    private fun universalDefinition(machine: MetaMachine?): MachineDefinition? {
        val definition = if (machine == null) null else machine.getDefinition()
        return if (definition != null && MACHINE_ID == definition.getId()) definition else null
    }

    private class UniversalSteamFactoryPage(
        private val machine: SteamParallelMultiblockMachine,
        private val definition: MachineDefinition
    ) : IFancyUIProvider {
        override fun createMainPage(widget: FancyMachineUIWidget?): Widget {
            val screenTexture = machine.getScreenTexture()
            val screen = DraggableScrollableWidgetGroup(7, 4, 162, 121)
                .setBackground(screenTexture)
            screen.addWidget(
                LabelWidget(
                    4, 5,
                    machine.self().getBlockState().getBlock().getDescriptionId()
                )
            )
            screen.addWidget(
                ComponentPanelWidget(
                    4,
                    17,
                    Consumer { textList: MutableList<Component?>? -> machine.addDisplayText(textList!!) })
                    .setMaxWidthLimit(150)
                    .clickHandler(BiConsumer { componentData: String?, clickData: ClickData? ->
                        machine.handleDisplayClick(
                            componentData,
                            clickData
                        )
                    })
            )
            return screen
        }

        override fun getTabIcon(): IGuiTexture {
            return ItemStackTexture(definition.asItem())
        }

        override fun getTitle(): Component {
            return Component.translatable(definition.getDescriptionId())
        }

        override fun attachSideTabs(sideTabs: TabsWidget) {
            sideTabs.setMainTab(this)
            val types: Array<out GTRecipeType>? = machine.getAvailableRecipeTypes()
            if (types != null && types.size > 1) {
                sideTabs.attachSubTab(ScrollableMachineModeFancyConfigurator(machine))
            }
        }

        override fun attachTooltips(tooltipsPanel: TooltipsPanel) {
            tooltipsPanel.attachTooltips(machine.self())
        }

        override fun getTabTooltips(): List<Component?> {
            return java.util.List.of<Component?>(getTitle())
        }
    }
}
