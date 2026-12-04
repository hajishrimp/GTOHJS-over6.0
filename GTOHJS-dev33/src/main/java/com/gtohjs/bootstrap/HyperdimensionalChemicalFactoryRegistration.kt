package com.gtohjs.bootstrap

import com.gregtechceu.gtceu.GTCEu
import com.gregtechceu.gtceu.api.machine.MultiblockMachineDefinition
import com.gregtechceu.gtceu.api.machine.multiblock.PartAbility
import com.gregtechceu.gtceu.api.machine.multiblockpro.Structure
import com.gregtechceu.gtceu.api.machine.multiblockpro.Symbols
import com.gregtechceu.gtceu.api.pattern.Predicates
import com.gregtechceu.gtceu.api.recipe.GTRecipeType
import com.gregtechceu.gtceu.api.registry.GTRegistries
import com.gtocore.api.machine.part.GTOPartAbility
import com.gtocore.common.data.GTORecipeTypes
import com.gtocore.utils.register.MachineRegisterUtils
import com.gtohjs.machine.HyperdimensionalCoilMachine
import com.gtohjs.machine.HyperdimensionalPatternResources
import com.gtohjs.machine.HyperdimensionalTooltips
import com.gtohjs.util.ModLog
import net.minecraft.resources.ResourceLocation

import java.util.Arrays

/** Registers the filtered, vacuum-capable hyperdimensional chemical factory. */
object HyperdimensionalChemicalFactoryRegistration {
    private const val PATTERN_NAME = "hyperdimensional_chemical_factory"
    private const val EXPECTED_HATCH_POSITIONS = 27
    private const val EXPECTED_FORBIDDEN_ROTOR_POSITIONS = 0
    enum class State { NOT_STARTED, REGISTERING, REGISTERED, FAILED }

    @JvmField
    val MACHINE_ID: ResourceLocation =
            ResourceLocation.parse("gtocore:hyperdimensional_chemical_factory")
    private val EXPECTED_RECIPE_TYPES = arrayOf<GTRecipeType>(
            GTORecipeTypes.LARGE_CHEMICAL_RECIPES,
            GTORecipeTypes.POLYMERIZATION_REACTOR_RECIPES
    )
    @Volatile
    private var state = State.NOT_STARTED

    @Volatile
    private var definition: MultiblockMachineDefinition? = null

    @JvmStatic
    @Synchronized
    fun register() {
        if (state == State.REGISTERED || state == State.REGISTERING) {
            return
        }
        state = State.REGISTERING
        try {
            val existing = GTRegistries.MACHINES.get(MACHINE_ID)
            if (existing != null) {
                val multiblock = existing as? MultiblockMachineDefinition
                    ?: throw IllegalStateException("Existing machine is not a multiblock: " + MACHINE_ID)
                definition = multiblock
                validate(multiblock, false)
                state = State.REGISTERED
                return
            }

            val created = MachineRegisterUtils.multiblock(
                            "hyperdimensional_chemical_factory", "超维度化工厂",
                            { holder -> HyperdimensionalCoilMachine(holder, false) })
                    .apply {
                        langValue("Hyperdimensional Chemical Factory")
                        allRotation()
                        recipeTypes(*EXPECTED_RECIPE_TYPES)
                        tips(*HyperdimensionalTooltips.introduction(), *HyperdimensionalTooltips.customMultithreading())
                        laserTooltips()
                        block { HyperdimensionalPatternResources.block("gtceu:inert_machine_casing") }
                    }
                    .structure { machine ->
                        val symbols = Symbols.create()
                            .where('S', Predicates.controller(machine))
                            .where('A', Predicates.blocks(
                                    HyperdimensionalPatternResources.block("gtceu:inert_machine_casing")))
                            // H is the explicit 27-position service face marked by diamonds in the overlay model.
                            // All optional hatches are accepted only at H.
                            // Maintenance is mandatory; amplification and overclock abilities remain excluded.
                            .wherePart('H', Predicates.blocks(
                                            HyperdimensionalPatternResources.block("gtceu:inert_machine_casing"))
                                    .or(Predicates.abilities(PartAbility.INPUT_ENERGY)
                                            .setMaxGlobalLimited(2).setPreviewCount(1))
                                    .or(Predicates.abilities(PartAbility.INPUT_LASER)
                                            .setMaxGlobalLimited(2).setPreviewCount(1))
                                    .or(Predicates.abilities(GTOPartAbility.IMPORT_ITEMS)
                                            .setPreviewCount(1))
                                    .or(Predicates.abilities(GTOPartAbility.EXPORT_ITEMS)
                                            .setPreviewCount(1))
                                    .or(Predicates.abilities(GTOPartAbility.IMPORT_FLUIDS)
                                            .setPreviewCount(1))
                                    .or(Predicates.abilities(GTOPartAbility.EXPORT_FLUIDS)
                                            .setPreviewCount(1))
                                    .or(Predicates.abilities(GTOPartAbility.CATALYST_HATCH)
                                            .setMaxGlobalLimited(2).setPreviewCount(1))
                                    .or(Predicates.abilities(PartAbility.MAINTENANCE)
                                            .setExactLimit(1).setPreviewCount(1)))
                            .where('B', Predicates.blocks(
                                    HyperdimensionalPatternResources.block(
                                            "gtocore:strengthen_the_base_block")))
                            .where('C', Predicates.blocks(
                                    HyperdimensionalPatternResources.block(
                                            "gtocore:pressure_containment_casing")))
                            .where('D', Predicates.blocks(
                                    HyperdimensionalPatternResources.block(
                                            "gtocore:naquadah_reinforced_plant_casing")))
                            .where('E', Predicates.heatingCoils())
                            .where('F', Predicates.blocks(
                                    HyperdimensionalPatternResources.block("gtocore:chemical_grade_glass")))
                            .where('G', Predicates.blocks(
                                    HyperdimensionalPatternResources.block("gtceu:ptfe_pipe_casing")))
                            .where('I', Predicates.blocks(
                                    HyperdimensionalPatternResources.block("gtceu:stainless_steel_frame")))
                            .where('J', Predicates.blocks(
                                    HyperdimensionalPatternResources.block("gtceu:hv_machine_casing")))
                            .where('K', Predicates.blocks(
                                    HyperdimensionalPatternResources.block(
                                            "gtceu:tungstensteel_pipe_casing")))
                            .where('T', Predicates.blocks(
                                    HyperdimensionalPatternResources.block("gtceu:naquadah_frame")))
                            .where(' ', Predicates.any())
                        Structure.root(HyperdimensionalPatternResources.piece(PATTERN_NAME)).symbols(symbols).build()
                    }
                    .workableCasingRenderer(
                            GTCEu.id("block/casings/solid/machine_casing_inert_ptfe"),
                            GTCEu.id("block/machines/chemical_reactor"))
                    .register()
                    .also { it.setRenderXEIPreview(true) }
            definition = created

            if (GTRegistries.MACHINES.get(MACHINE_ID) !== created) {
                throw IllegalStateException("GT registry entry does not match: " + MACHINE_ID)
            }
            validate(created, false)
            state = State.REGISTERED
            ModLog.info("Registered {}; recipeTypes={}, patternFactory=1, dimensions=49x34x39, " +
                            "importedFinalLitematic=true, " +
                            "explicitDiamondHatches={}, " +
                            "forbiddenRotors={}, previews=true, cleanroomFilters=false, " +
                            "maintenanceHatch=true, vacuumTier=4, overclockHatch=false, " +
                            "customParallelAndThread=true, coilCapacityLimit=false, " +
                            "maxCustomParallel={}, maxCustomThread={}",
                    MACHINE_ID, Arrays.toString(EXPECTED_RECIPE_TYPES),
                    EXPECTED_HATCH_POSITIONS,
                    EXPECTED_FORBIDDEN_ROTOR_POSITIONS,
                    HyperdimensionalCoilMachine.MAX_CUSTOM_PARALLEL,
                    HyperdimensionalCoilMachine.MAX_CUSTOM_THREAD)
        } catch (error: Exception) {
            state = State.FAILED
            definition = null
            ModLog.error("Hyperdimensional chemical factory registration failed", error)
        }
    }

    private fun validate(candidate: MultiblockMachineDefinition, buildPattern: Boolean) {
        val hatchPositions = HyperdimensionalPatternResources.countSymbol(PATTERN_NAME, 'H')
        if (hatchPositions != EXPECTED_HATCH_POSITIONS) {
            throw IllegalStateException("Expected " + EXPECTED_HATCH_POSITIONS +
                    " hyperdimensional chemical factory hatch positions, got " + hatchPositions)
        }
        val rotorPositions = HyperdimensionalPatternResources.countSymbol(PATTERN_NAME, 'R')
        if (rotorPositions != EXPECTED_FORBIDDEN_ROTOR_POSITIONS) {
            throw IllegalStateException("Forbidden hyperdimensional chemical factory rotor positions: " +
                    rotorPositions)
        }
        if (!Arrays.equals(candidate.getRecipeTypes(), EXPECTED_RECIPE_TYPES)) {
            throw IllegalStateException("Unexpected hyperdimensional chemical factory recipe types: " +
                    Arrays.toString(candidate.getRecipeTypes()))
        }
        if (!candidate.hasStructure()) {
            throw IllegalStateException("Hyperdimensional chemical factory pattern supplier was not created")
        }
        if (buildPattern && candidate.getStructure() == null) {
            throw IllegalStateException("Hyperdimensional chemical factory pattern could not be built")
        }
        if (candidate.getRenderer() == null ||
                !candidate.isRenderXEIPreview()) {
            throw IllegalStateException("Hyperdimensional chemical factory renderer/preview is missing")
        }
    }

    @JvmStatic
    @Synchronized
    fun validateLoaded() {
        val definition = definition
        if (state != State.REGISTERED || definition == null) {
            throw IllegalStateException("Hyperdimensional chemical factory was not registered; state=" + state)
        }
        try {
            validate(definition, true)
            ModLog.info("Validated loaded {}; patternBuilt=true, recipeTypes={}, " +
                            "customParallelAndThread=true, coilCapacityLimit=false, " +
                            "maxCustomParallel={}, maxCustomThread={}",
                    MACHINE_ID, Arrays.toString(EXPECTED_RECIPE_TYPES),
                    HyperdimensionalCoilMachine.MAX_CUSTOM_PARALLEL,
                    HyperdimensionalCoilMachine.MAX_CUSTOM_THREAD)
        } catch (error: Exception) {
            state = State.FAILED
            ModLog.error("Loaded hyperdimensional chemical factory validation failed", error)
            if (error is RuntimeException) {
                throw error
            }
            throw IllegalStateException("Loaded hyperdimensional chemical factory validation failed", error)
        }
    }

    @JvmStatic
    fun state(): State = state

    @JvmStatic
    fun definition(): MultiblockMachineDefinition? = definition
}
