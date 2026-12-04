package com.gtohjs.gtl

import com.gregtechceu.gtceu.GTCEu
import com.gregtechceu.gtceu.api.machine.MultiblockMachineDefinition
import com.gregtechceu.gtceu.api.machine.multiblock.PartAbility
import com.gregtechceu.gtceu.api.machine.multiblockpro.Structure
import com.gregtechceu.gtceu.api.machine.multiblockpro.Symbols
import com.gregtechceu.gtceu.api.pattern.Predicates
import com.gregtechceu.gtceu.api.registry.GTRegistries
import com.gtocore.utils.register.MachineRegisterUtils
import com.gtohjs.machine.ChemicalDistortMachine
import com.gtohjs.machine.HyperdimensionalPatternResources
import com.gtohjs.util.ModLog
import net.minecraft.resources.ResourceLocation

/** GTL 1.2.3.2 geometry; native GTO processing without GTL temperature parallelism. */
object ChemicalDistortRegistration {
    const val PATH = "chemical_distort"
    @JvmField
    val MACHINE_ID: ResourceLocation = ResourceLocation.parse("gtocore:$PATH")
    private const val CASING = "gtceu:inert_machine_casing"
    private var definition: MultiblockMachineDefinition? = null

    @JvmStatic
    @Synchronized
    fun register() {
        if (definition != null) return
        if (GTRegistries.MACHINES.get(MACHINE_ID) != null) {
            throw IllegalStateException("Machine ID already occupied: " + MACHINE_ID)
        }
        definition = MachineRegisterUtils.multiblock(PATH, GtlPortedMachineText.machineNameCn(PATH),
                        ::ChemicalDistortMachine)
                .apply {
                    langValue(GtlPortedMachineText.machineNameEn(PATH))
                    allRotation()
                    recipeTypes(GtlPortedRecipeTypeRegistration.chemicalDistort())
                    parallelizableOverclock()
                    tips(*GtlPortedMachineText.chemicalDistort())
                    block { HyperdimensionalPatternResources.block(CASING) }
                }
                .structure(::pattern)
                .workableCasingRenderer(GTCEu.id("block/casings/solid/machine_casing_inert_ptfe"),
                        GTCEu.id("block/multiblock/fusion_reactor"))
                .register()
        ModLog.info("Registered {}: 11x28x11, dedicated recipes, native checked-temperature coil controller", MACHINE_ID)
    }

    private fun pattern(machine: MultiblockMachineDefinition): Structure {
        val symbols = Symbols.create()
                .where('~', Predicates.controller(machine))
                .wherePart('A', Predicates.blocks(HyperdimensionalPatternResources.block(CASING))
                        .or(Predicates.abilities(PartAbility.IMPORT_ITEMS).setPreviewCount(1))
                        .or(Predicates.abilities(PartAbility.EXPORT_ITEMS).setPreviewCount(1))
                        .or(Predicates.abilities(PartAbility.IMPORT_FLUIDS).setPreviewCount(1))
                        .or(Predicates.abilities(PartAbility.EXPORT_FLUIDS).setPreviewCount(1))
                        .or(Predicates.abilities(PartAbility.PARALLEL_HATCH)
                                .setMaxGlobalLimited(1).setPreviewCount(1))
                        .or(Predicates.abilities(PartAbility.MAINTENANCE).setExactLimit(1)))
                .where('B', Predicates.blocks(HyperdimensionalPatternResources.block(CASING)))
                .where('C', Predicates.blocks(HyperdimensionalPatternResources.block("gtceu:ptfe_pipe_casing")))
                .wherePart('D', Predicates.blocks(HyperdimensionalPatternResources.block(CASING))
                        .or(Predicates.abilities(PartAbility.INPUT_ENERGY).setPreviewCount(1))
                        // GTO wireless 256A..16777216A inputs share the native laser ability.
                        .or(Predicates.abilities(PartAbility.INPUT_LASER).setPreviewCount(1)))
                .where('E', Predicates.heatingCoils())
                .where(' ', Predicates.any())
        return Structure.root(HyperdimensionalPatternResources.piece(PATH)).symbols(symbols).build()
    }

    @JvmStatic
    fun validateLoaded() {
        val definition = definition
        if (definition == null || GTRegistries.MACHINES.get(MACHINE_ID) !== definition
                || definition.getRecipeTypes().size != 1
                || definition.getRecipeTypes()[0] !== GtlPortedRecipeTypeRegistration.chemicalDistort()
                || !definition.hasStructure() || definition.getRenderer() == null) {
            throw IllegalStateException("Invalid Deep Chemical Distorter registration")
        }
        val symbols = charArrayOf('A', 'B', 'C', 'D', 'E', '~', ' ')
        val counts = intArrayOf(55, 240, 120, 2, 26, 1, 2944)
        for (i in symbols.indices) {
            if (HyperdimensionalPatternResources.countSymbol(PATH, symbols[i]) != counts[i]) {
                throw IllegalStateException("Deep Chemical Distorter geometry changed at " + symbols[i])
            }
        }
        if (definition.getStructure() == null) {
            throw IllegalStateException("Deep Chemical Distorter pattern missing")
        }
    }
}
