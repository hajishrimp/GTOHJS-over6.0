package com.gtohjs.machine

import appeng.api.stacks.AEItemKey
import com.gregtechceu.gtceu.api.machine.MachineDefinition
import com.gregtechceu.gtceu.api.machine.MultiblockMachineDefinition
import com.gregtechceu.gtceu.api.machine.feature.multiblock.IMaintenanceMachine
import com.gregtechceu.gtceu.api.machine.multiblock.WorkableMultiblockMachine
import com.gregtechceu.gtceu.api.machine.trait.NotifiableInventory
import com.gregtechceu.gtceu.api.recipe.GTRecipe
import com.gregtechceu.gtceu.api.recipe.handler.IRecipeHandlerHolder
import com.gregtechceu.gtceu.api.recipe.handler.RecipeHandlerUnit
import com.gregtechceu.gtceu.api.recipe.modifier.RecipeModifier
import com.gregtechceu.gtceu.common.data.GTMachines
import com.gtocore.common.data.GTOMachines
import com.gtocore.common.data.GTORecipeDataKeys
import net.minecraft.world.item.Item

/** Adds only the maintenance filter gate, preserving the native coil controller and modifiers. */
object HyperdimensionalBiochemicalRecipeSupport {
    private var installed: MultiblockMachineDefinition? = null

    @Synchronized
    @JvmStatic
    fun install(definition: MultiblockMachineDefinition) {
        if (installed === definition) return
        val nativeModifier = definition.getRecipeModifier()
        definition.setRecipeModifier(RecipeModifier { machine: IRecipeHandlerHolder?, unit: RecipeHandlerUnit?, recipe: GTRecipe? ->
            val required = recipe!!.data.getInt(GTORecipeDataKeys.FILTER_CASING)
            if (required > 0 && (machine !is WorkableMultiblockMachine || maintenanceFilterTier(machine) < required)) return@RecipeModifier null
            nativeModifier.applyModifier(machine!!, unit!!, recipe)
        })
        installed = definition
    }

    @JvmStatic
    fun maintenanceFilterTier(controller: WorkableMultiblockMachine): Int {
        for (part in controller.getParts()) {
            if (part !is IMaintenanceMachine) continue
            val definition = part.self().getDefinition()
            val fixed = fixedTier(definition)
            if (fixed > 0) return fixed
            if (definition !== GTOMachines.MODULAR_CONFIGURATION_MAINTENANCE_HATCH) return 0
            // The native modular hatch accepts these three items only in its cleanroom module slot.
            for (trait in part.self().getTraits()) {
                if (trait !is NotifiableInventory<*>) continue
                for (slot in 0 until trait.size()) {
                    val item = (trait.keyAt(slot) as? AEItemKey)?.item ?: continue
                    val tier = moduleTier(item)
                    if (tier > 0) return tier
                }
            }
            return 0
        }
        return 0
    }

    private fun fixedTier(definition: MachineDefinition?): Int = when {
        definition === GTMachines.CLEANING_MAINTENANCE_HATCH ||
            definition === GTOMachines.CLEANING_CONFIGURATION_MAINTENANCE_HATCH -> 1
        definition === GTOMachines.STERILE_CLEANING_MAINTENANCE_HATCH ||
            definition === GTOMachines.STERILE_CONFIGURATION_CLEANING_MAINTENANCE_HATCH -> 2
        definition === GTOMachines.LAW_CLEANING_MAINTENANCE_HATCH ||
            definition === GTOMachines.LAW_CONFIGURATION_CLEANING_MAINTENANCE_HATCH -> 3
        else -> 0
    }

    private fun moduleTier(item: Item): Int = when {
        item === GTOMachines.CLEANING_CONFIGURATION_MAINTENANCE_HATCH.asItem() -> 1
        item === GTOMachines.STERILE_CONFIGURATION_CLEANING_MAINTENANCE_HATCH.asItem() -> 2
        item === GTOMachines.LAW_CONFIGURATION_CLEANING_MAINTENANCE_HATCH.asItem() -> 3
        else -> 0
    }
}
