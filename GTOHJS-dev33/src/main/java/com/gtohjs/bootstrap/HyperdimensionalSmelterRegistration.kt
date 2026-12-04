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
import com.gtolib.GTOCore
import net.minecraft.resources.ResourceLocation

import java.util.Arrays

/** Registers the coil-driven hyperdimensional blast/alloy smelter. */
object HyperdimensionalSmelterRegistration {
    private const val PATTERN_NAME = "hyperdimensional_smelter"
    private const val EXPECTED_HATCH_POSITIONS = 27
    private const val EXPECTED_MUFFLER_POSITIONS = 5
    private const val EXPECTED_COIL_POSITIONS = 825
    private const val EXPECTED_FORBIDDEN_ROTOR_POSITIONS = 0
    enum class State { NOT_STARTED, REGISTERING, REGISTERED, FAILED }

    @JvmField
    val MACHINE_ID: ResourceLocation =
            ResourceLocation.parse("gtocore:hyperdimensional_smelter")
    private val EXPECTED_RECIPE_TYPES = arrayOf<GTRecipeType>(
            GTORecipeTypes.BLAST_RECIPES,
            GTORecipeTypes.ALLOY_BLAST_RECIPES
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
                            "hyperdimensional_smelter", "超维度冶炼炉",
                            { holder -> HyperdimensionalCoilMachine(holder, true) })
                    .apply {
                        langValue("Hyperdimensional Smelter")
                        nonYAxisRotation()
                        recipeTypes(*EXPECTED_RECIPE_TYPES)
                        tips(*HyperdimensionalTooltips.introduction(), *HyperdimensionalTooltips.customMultithreading())
                        laserTooltips()
                        block { HyperdimensionalPatternResources.block("gtocore:naquadah_alloy_casing") }
                    }
                    .structure { machine ->
                        val symbols = Symbols.create()
                            .where('S', Predicates.controller(machine))
                            .where('A', Predicates.blocks(
                                    HyperdimensionalPatternResources.block(
                                            "gtceu:high_temperature_smelting_casing")))
                            .where('B', Predicates.blocks(
                                    HyperdimensionalPatternResources.block(
                                            "gtocore:naquadah_alloy_casing")))
                            // H reuses the chemical factory's 7x4 controller service face.
                            // Deliberately omit parallel, accelerate, thread and overclock abilities.
                            .wherePart('H', Predicates.blocks(
                                            HyperdimensionalPatternResources.block(
                                                    "gtocore:naquadah_alloy_casing"))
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
                                    .or(Predicates.abilities(PartAbility.MAINTENANCE)
                                            .setExactLimit(1).setPreviewCount(1)))
                            // The five ME markers are candidate positions; exactly one must be a muffler.
                            .wherePart('M', Predicates.blocks(
                                            HyperdimensionalPatternResources.block(
                                                    "gtocore:naquadah_alloy_casing"))
                                    .or(Predicates.abilities(PartAbility.MUFFLER)
                                            .setExactLimit(1).setPreviewCount(1)))
                            .where('C', Predicates.blocks(
                                    HyperdimensionalPatternResources.block("gtceu:ptfe_pipe_casing")))
                            .where('D', Predicates.heatingCoils())
                            .where('E', Predicates.blocks(
                                    HyperdimensionalPatternResources.block("gtceu:naquadah_frame")))
                            .where('F', Predicates.blocks(
                                    HyperdimensionalPatternResources.block(
                                            "gtceu:tungstensteel_pipe_casing")))
                            .where('G', Predicates.blocks(
                                    HyperdimensionalPatternResources.block(
                                            "gtceu:extreme_engine_intake_casing")))
                            .where('I', Predicates.blocks(
                                    HyperdimensionalPatternResources.block(
                                            "gtceu:heat_vent")))
                            .where('J', Predicates.blocks(
                                    HyperdimensionalPatternResources.block(
                                            "gtceu:engine_intake_casing")))
                            .where(' ', Predicates.any())
                        Structure.root(HyperdimensionalPatternResources.piece(PATTERN_NAME)).symbols(symbols).build()
                    }
                    .workableCasingRenderer(
                            ResourceLocation.parse("gtocore:block/casings/hyper_mechanical_casing"),
                            GTCEu.id("block/multiblock/gcym/blast_alloy_smelter"))
                    .register()
                    .also { it.setRenderXEIPreview(true) }
            definition = created

            if (GTRegistries.MACHINES.get(MACHINE_ID) !== created) {
                throw IllegalStateException("GT registry entry does not match: " + MACHINE_ID)
            }
            validate(created, false)
            state = State.REGISTERED
            ModLog.info("Registered {}; recipeTypes={}, patternFactory=1, dimensions=49x34x39, " +
                            "finalLitematic=true, chemicalFactoryServiceFace={}, mufflerCandidates={}, " +
                            "coils={}, forbiddenRotors={}, previews=true, overclockHatch=false, " +
                            "customParallelAndThread=true, coilCapacityLimit=false, " +
                            "maxCustomParallel={}, maxCustomThread={}",
                    MACHINE_ID, Arrays.toString(EXPECTED_RECIPE_TYPES), EXPECTED_HATCH_POSITIONS,
                    EXPECTED_MUFFLER_POSITIONS, EXPECTED_COIL_POSITIONS,
                    EXPECTED_FORBIDDEN_ROTOR_POSITIONS,
                    HyperdimensionalCoilMachine.MAX_CUSTOM_PARALLEL,
                    HyperdimensionalCoilMachine.MAX_CUSTOM_THREAD)
        } catch (error: Exception) {
            state = State.FAILED
            definition = null
            ModLog.error("Hyperdimensional smelter registration failed", error)
        }
    }

    private fun validate(candidate: MultiblockMachineDefinition, buildPattern: Boolean) {
        val hatchPositions = HyperdimensionalPatternResources.countSymbol(PATTERN_NAME, 'H')
        if (hatchPositions != EXPECTED_HATCH_POSITIONS) {
            throw IllegalStateException("Expected " + EXPECTED_HATCH_POSITIONS +
                    " hyperdimensional smelter hatch positions, got " + hatchPositions)
        }
        val mufflerPositions = HyperdimensionalPatternResources.countSymbol(PATTERN_NAME, 'M')
        if (mufflerPositions != EXPECTED_MUFFLER_POSITIONS) {
            throw IllegalStateException("Expected " + EXPECTED_MUFFLER_POSITIONS +
                    " hyperdimensional smelter muffler candidates, got " + mufflerPositions)
        }
        val coilPositions = HyperdimensionalPatternResources.countSymbol(PATTERN_NAME, 'D')
        if (coilPositions != EXPECTED_COIL_POSITIONS) {
            throw IllegalStateException("Expected " + EXPECTED_COIL_POSITIONS +
                    " hyperdimensional smelter coil positions, got " + coilPositions)
        }
        val rotorPositions = HyperdimensionalPatternResources.countSymbol(PATTERN_NAME, 'R')
        if (rotorPositions != EXPECTED_FORBIDDEN_ROTOR_POSITIONS) {
            throw IllegalStateException("Forbidden hyperdimensional smelter rotor positions: " +
                    rotorPositions)
        }
        if (!Arrays.equals(candidate.getRecipeTypes(), EXPECTED_RECIPE_TYPES)) {
            throw IllegalStateException("Unexpected hyperdimensional smelter recipe types: " +
                    Arrays.toString(candidate.getRecipeTypes()))
        }
        if (!candidate.hasStructure()) {
            throw IllegalStateException("Hyperdimensional smelter pattern supplier was not created")
        }
        if (buildPattern && candidate.getStructure() == null) {
            throw IllegalStateException("Hyperdimensional smelter pattern could not be built")
        }
        if (candidate.getRenderer() == null ||
                !candidate.isRenderXEIPreview()) {
            throw IllegalStateException("Hyperdimensional smelter renderer/preview is missing")
        }
    }

    @JvmStatic
    @Synchronized
    fun validateLoaded() {
        val definition = definition
        if (state != State.REGISTERED || definition == null) {
            throw IllegalStateException("Hyperdimensional smelter was not registered; state=" + state)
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
            ModLog.error("Loaded hyperdimensional smelter validation failed", error)
            if (error is RuntimeException) {
                throw error
            }
            throw IllegalStateException("Loaded hyperdimensional smelter validation failed", error)
        }
    }

    @JvmStatic
    fun state(): State = state

    @JvmStatic
    fun definition(): MultiblockMachineDefinition? = definition
}
