package com.gtohjs.machine

import com.gregtechceu.gtceu.api.GTValues
import com.gregtechceu.gtceu.api.gui.fancy.IFancyUIProvider
import com.gregtechceu.gtceu.api.machine.MetaMachine
import com.gregtechceu.gtceu.api.machine.feature.IFancyUIMachine
import com.gregtechceu.gtceu.api.machine.feature.IRecipeLogicMachine
import com.gregtechceu.gtceu.api.recipe.GTRecipe
import com.gregtechceu.gtceu.api.recipe.GTRecipeType
import com.gtocore.common.machine.multiblock.steam.BaseSteamMultiblockMachine
import net.minecraft.network.chat.Component
import net.minecraft.resources.ResourceLocation
import kotlin.math.max
import kotlin.math.min

/** Adds the universal factory's mode page and recipe rules to the native steam controller. */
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

    @JvmStatic
    fun adaptModeTab(tab: IFancyUIProvider, machine: IFancyUIMachine): IFancyUIProvider {
        if (machine is IRecipeLogicMachine && isUniversalSteamFactory(machine.self())) {
            return ScrollableMachineModeFancyConfigurator(machine)
        }
        return tab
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

    private fun isUniversalSteamFactory(machine: MetaMachine?): Boolean =
        machine?.definition?.id == MACHINE_ID
}
