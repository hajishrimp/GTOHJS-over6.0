package com.gtohjs.bootstrap

import com.gregtechceu.gtceu.GTCEu
import com.gregtechceu.gtceu.api.GTValues
import com.gregtechceu.gtceu.api.machine.MultiblockMachineDefinition
import com.gregtechceu.gtceu.api.machine.multiblockpro.Structure
import com.gregtechceu.gtceu.api.machine.multiblockpro.Symbols
import com.gregtechceu.gtceu.api.pattern.Predicates
import com.gregtechceu.gtceu.api.recipe.GTRecipeType
import com.gregtechceu.gtceu.api.registry.GTRegistries
import com.gregtechceu.gtceu.common.data.GTBlocks
import com.gtocore.api.machine.part.GTOPartAbility
import com.gtocore.common.data.GTORecipeTypes
import com.gtocore.common.data.GTOMachines
import com.gtocore.common.machine.multiblock.steam.LargeSteamMultiblockMachine
import com.gtocore.utils.register.MachineRegisterUtils
import com.gtohjs.machine.HyperdimensionalPatternResources
import com.gtohjs.util.ModLog
import net.minecraft.resources.ResourceLocation

import java.util.Arrays

import com.gregtechceu.gtceu.api.machine.multiblock.PartAbility.STEAM
import com.gregtechceu.gtceu.api.machine.multiblock.PartAbility.STEAM_EXPORT_ITEMS
import com.gregtechceu.gtceu.api.machine.multiblock.PartAbility.STEAM_IMPORT_ITEMS

/** Registers the user-supplied universal steam factory structure draft. */
object UniversalSteamFactoryRegistration {
    private const val PATTERN_NAME = "universal_steam_factory"
    private const val EXPECTED_CASING_POSITIONS = 80
    private const val EXPECTED_FRAME_POSITIONS = 2
    private const val EXPECTED_PIPE_POSITIONS = 4
    private const val EXPECTED_GEARBOX_POSITIONS = 1
    private const val EXPECTED_INTEGRAL_FRAMEWORK_POSITIONS = 1
    private const val EXPECTED_CONTROLLER_POSITIONS = 1
    private val MAX_RECIPE_EUT = GTValues.V[GTValues.MV].toInt()
    private const val LOCKED_RECIPE_DURATION = 1
    private const val EXPECTED_RECIPE_TYPE_COUNT = 17

    enum class State {
        NOT_STARTED,
        REGISTERING,
        REGISTERED,
        FAILED
    }

    @JvmField
    val MACHINE_ID: ResourceLocation =
            ResourceLocation.parse("gtocore:universal_steam_factory")
    private val EXPECTED_RECIPE_TYPES = arrayOf<GTRecipeType>(
            GTORecipeTypes.BENDER_RECIPES,
            GTORecipeTypes.ROLLING_RECIPES,
            GTORecipeTypes.WIREMILL_RECIPES,
            GTORecipeTypes.LOOM_RECIPES,
            GTORecipeTypes.FLUID_SOLIDFICATION_RECIPES,
            GTORecipeTypes.LATHE_RECIPES,
            GTORecipeTypes.EXTRACTOR_RECIPES,
            GTORecipeTypes.PACKER_RECIPES,
            GTORecipeTypes.UNPACKER_RECIPES,
            GTORecipeTypes.EXTRUDER_RECIPES,
            GTORecipeTypes.FORMING_PRESS_RECIPES,
            GTORecipeTypes.CLUSTER_RECIPES,
            GTORecipeTypes.FORGE_HAMMER_RECIPES,
            GTORecipeTypes.CHEMICAL_BATH_RECIPES,
            GTORecipeTypes.CIRCUIT_ASSEMBLER_RECIPES,
            GTORecipeTypes.MIXER_RECIPES,
            GTORecipeTypes.CENTRIFUGE_RECIPES
    )
    @Volatile
    private var state = State.NOT_STARTED

    @Volatile
    private var definition: MultiblockMachineDefinition? = null

    /** Called in GTO's machine registration window. */
    @JvmStatic
    @Synchronized
    fun register() {
        if (state == State.REGISTERED || state == State.REGISTERING) {
            ModLog.info("Skipping duplicate universal steam factory registration; state={}", state)
            return
        }

        state = State.REGISTERING
        ModLog.info("Registering {} on thread {}", MACHINE_ID, Thread.currentThread().getName())
        try {
            val existing = GTRegistries.MACHINES.get(MACHINE_ID)
            if (existing != null) {
                val multiblock = existing as? MultiblockMachineDefinition
                    ?: throw IllegalStateException("Existing machine is not a multiblock: " + existing)
                definition = multiblock
                validate(multiblock, false)
                state = State.REGISTERED
                ModLog.info("Universal steam factory already exists; using {}", multiblock)
                return
            }

            val created = MachineRegisterUtils.multiblock(
                            "universal_steam_factory",
                    "通用蒸汽厂",
                            { holder -> LargeSteamMultiblockMachine(holder, MAX_RECIPE_EUT) })
                    .apply {
                        langValue("Universal Steam Factory")
                        nonYAxisRotation()
                        largeSteamRuleTooltips()
                        recipeTypes(*EXPECTED_RECIPE_TYPES)
                        multipleRecipesTooltips()
                        steamOverclock(GTValues.MV)
                        block(GTBlocks.CASING_BRONZE_BRICKS)
                    }
                    .structure { machine ->
                        val symbols = Symbols.create()
                            .wherePart('A', Predicates.blocks(GTBlocks.CASING_BRONZE_BRICKS.get())
                                    .or(Predicates.abilities(STEAM)
                                            .setExactLimit(1)
                                            .setPreviewCount(1))
                                    .or(Predicates.abilities(STEAM_IMPORT_ITEMS)
                                            .setMaxGlobalLimited(1)
                                            .setPreviewCount(1))
                                    .or(Predicates.abilities(STEAM_EXPORT_ITEMS)
                                            .setMaxGlobalLimited(1)
                                            .setPreviewCount(1))
                                    .or(Predicates.abilities(GTOPartAbility.STEAM_IMPORT_FLUIDS)
                                            .setMaxGlobalLimited(1)
                                            .setPreviewCount(1))
                                    .or(Predicates.abilities(GTOPartAbility.STEAM_EXPORT_FLUIDS)
                                            .setMaxGlobalLimited(1)
                                            .setPreviewCount(1))
                                    .or(Predicates.blocks(GTOMachines.STEAM_VENT_HATCH.get())
                                            .setExactLimit(1)
                                            .setPreviewCount(1))
                                    // Base item I/O abilities expand to every registered ordinary bus tier.
                                    .or(Predicates.abilities(GTOPartAbility.IMPORT_ITEMS)
                                            .setMaxGlobalLimited(1)
                                            .setPreviewCount(1))
                                    .or(Predicates.abilities(GTOPartAbility.EXPORT_ITEMS)
                                            .setMaxGlobalLimited(4))
                                    .or(Predicates.abilities(GTOPartAbility.IMPORT_FLUIDS)
                                            .setMaxGlobalLimited(1))
                                    .or(Predicates.abilities(GTOPartAbility.EXPORT_FLUIDS)
                                            .setMaxGlobalLimited(4)))
                            .where('S', Predicates.controller(machine))
                            .where('F', Predicates.blocks(HyperdimensionalPatternResources.block(
                                    "gtceu:bronze_frame")))
                            .where('P', Predicates.blocks(GTBlocks.CASING_BRONZE_PIPE.get()))
                            .where('G', Predicates.blocks(GTBlocks.CASING_BRONZE_GEARBOX.get()))
                            .where('I', Predicates.blocks(HyperdimensionalPatternResources.block(
                                    "gtohjs:integral_bronze_framework")))
                            .where(' ', Predicates.any())
                        Structure.root(HyperdimensionalPatternResources.piece(PATTERN_NAME)).symbols(symbols).build()
                    }
                    .workableCasingRenderer(
                            GTCEu.id("block/casings/solid/machine_casing_bronze_plated_bricks"),
                            GTCEu.id("block/multiblock/steam_oven"))
                    .register()
                    .also { it.setRenderXEIPreview(true) }
            definition = created

            val registered = GTRegistries.MACHINES.get(MACHINE_ID)
            if (registered !== created) {
                throw IllegalStateException("GT registry entry does not match the registered definition")
            }
            validate(created, false)
            state = State.REGISTERED
            ModLog.info("Registered {} as {}; recipeTypes={}, patternResource={}, dimensions=5x5x5, " +
                            "largeSteam=true, maxRecipeTier=MV, maxRecipeEUt={}, recipeDuration={}t, " +
                            "renderXEIPreview={}, renderer={}",
                    MACHINE_ID, created, Arrays.toString(EXPECTED_RECIPE_TYPES), PATTERN_NAME,
                    MAX_RECIPE_EUT, LOCKED_RECIPE_DURATION,
                    created.isRenderXEIPreview(),
                    GTCEu.id("block/multiblock/steam_oven"))
        } catch (error: Exception) {
            state = State.FAILED
            definition = null
            ModLog.error("Universal steam factory registration failed", error)
        }
    }

    private fun validate(candidate: MultiblockMachineDefinition, buildPattern: Boolean) {
        validatePatternSymbols()
        if (EXPECTED_RECIPE_TYPES.size != EXPECTED_RECIPE_TYPE_COUNT) {
            throw IllegalStateException("Unexpected universal steam factory mode count: " +
                    EXPECTED_RECIPE_TYPES.size + "; expected " + EXPECTED_RECIPE_TYPE_COUNT)
        }
        if (candidate.getRecipeTypes() == null ||
                !Arrays.equals(candidate.getRecipeTypes(), EXPECTED_RECIPE_TYPES)) {
            throw IllegalStateException("Unexpected universal steam factory recipe types: " +
                    Arrays.toString(candidate.getRecipeTypes()))
        }
        if (!candidate.hasStructure()) {
            throw IllegalStateException("Universal steam factory pattern supplier was not created")
        }
        if (buildPattern && candidate.getStructure() == null) {
            throw IllegalStateException("Universal steam factory pattern could not be built")
        }
        if (candidate.getRenderer() == null) {
            throw IllegalStateException("Universal steam factory renderer was not created")
        }
        if (!candidate.isRenderXEIPreview()) {
            throw IllegalStateException("Universal steam factory XEI preview is disabled")
        }
    }

    private fun validatePatternSymbols() {
        assertSymbolCount('A', EXPECTED_CASING_POSITIONS)
        assertSymbolCount('F', EXPECTED_FRAME_POSITIONS)
        assertSymbolCount('P', EXPECTED_PIPE_POSITIONS)
        assertSymbolCount('G', EXPECTED_GEARBOX_POSITIONS)
        assertSymbolCount('I', EXPECTED_INTEGRAL_FRAMEWORK_POSITIONS)
        assertSymbolCount('S', EXPECTED_CONTROLLER_POSITIONS)
    }

    private fun assertSymbolCount(symbol: Char, expected: Int) {
        val actual = HyperdimensionalPatternResources.countSymbol(PATTERN_NAME, symbol)
        if (actual != expected) {
            throw IllegalStateException("Unexpected '" + symbol + "' count in " + PATTERN_NAME +
                    ": " + actual + "; expected " + expected)
        }
    }

    @JvmStatic
    @Synchronized
    fun validateLoaded() {
        val definition = definition
        if (state != State.REGISTERED || definition == null) {
            throw IllegalStateException("Universal steam factory was not registered; state=" + state)
        }
        try {
            validate(definition, true)
            ModLog.info("Validated loaded {}; patternBuilt=true, recipeTypes={}, patternResource={}, " +
                            "dimensions=5x5x5, maxRecipeTier=MV, maxRecipeEUt={}, recipeDuration={}t, " +
                            "renderXEIPreview={}",
                    MACHINE_ID, Arrays.toString(EXPECTED_RECIPE_TYPES), PATTERN_NAME,
                    MAX_RECIPE_EUT, LOCKED_RECIPE_DURATION,
                    definition.isRenderXEIPreview())
        } catch (error: Exception) {
            state = State.FAILED
            ModLog.error("Loaded universal steam factory validation failed", error)
            if (error is RuntimeException) {
                throw error
            }
            throw IllegalStateException("Loaded universal steam factory validation failed", error)
        }
    }

    @JvmStatic
    fun state(): State = state

    @JvmStatic
    fun definition(): MultiblockMachineDefinition? = definition
}
