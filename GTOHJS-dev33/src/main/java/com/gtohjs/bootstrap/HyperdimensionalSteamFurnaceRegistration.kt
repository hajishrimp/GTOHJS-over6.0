package com.gtohjs.bootstrap

import com.gregtechceu.gtceu.GTCEu
import com.gregtechceu.gtceu.api.machine.MultiblockMachineDefinition
import com.gregtechceu.gtceu.api.machine.multiblock.PartAbility
import com.gregtechceu.gtceu.api.machine.multiblockpro.Structure
import com.gregtechceu.gtceu.api.machine.multiblockpro.Symbols
import com.gregtechceu.gtceu.api.pattern.Predicates
import com.gregtechceu.gtceu.api.recipe.GTRecipeType
import com.gregtechceu.gtceu.api.registry.GTRegistries
import com.gtocore.common.data.GTORecipeTypes
import com.gtocore.utils.register.MachineRegisterUtils
import com.gtohjs.machine.HyperdimensionalPatternResources
import com.gtohjs.machine.HyperdimensionalSteamFurnaceMachine
import com.gtohjs.machine.HyperdimensionalTooltips
import com.gtohjs.util.ModLog
import com.gtocore.api.machine.part.GTOPartAbility
import net.minecraft.resources.ResourceLocation

import java.util.Arrays

/** Registers the steam-driven hyperdimensional furnace. */
object HyperdimensionalSteamFurnaceRegistration {
    private const val PATTERN_NAME = "hyperdimensional_steam_furnace"
    private const val EXPECTED_HATCH_POSITIONS = 39
    enum class State { NOT_STARTED, REGISTERING, REGISTERED, FAILED }

    @JvmField
    val MACHINE_ID: ResourceLocation =
            ResourceLocation.parse("gtocore:hyperdimensional_steam_furnace")
    private val EXPECTED_RECIPE_TYPES = arrayOf<GTRecipeType>(
            GTORecipeTypes.FURNACE_RECIPES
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
                            "hyperdimensional_steam_furnace", "超维度蒸汽熔炉",
                            ::HyperdimensionalSteamFurnaceMachine)
                    .apply {
                        langValue("Hyperdimensional Steam Furnace")
                        nonYAxisRotation()
                        recipeTypes(*EXPECTED_RECIPE_TYPES)
                        steamOverclock(0)
                        tips(*HyperdimensionalTooltips.introduction())
                        multipleRecipesTooltips()
                        block { HyperdimensionalPatternResources.block("gtceu:bronze_machine_casing") }
                    }
                    .structure { machine ->
                        val symbols = Symbols.create()
                            .where('S', Predicates.controller(machine))
                            .where('A', Predicates.blocks(
                                    HyperdimensionalPatternResources.block("gtceu:bronze_machine_casing")))
                            // H is the 39-position projection of the reference machine's hatch casing.
                            // All remaining A positions are exact casing blocks.
                            .wherePart('H', Predicates.blocks(
                                            HyperdimensionalPatternResources.block("gtceu:bronze_machine_casing"))
                                    .or(Predicates.abilities(PartAbility.STEAM)
                                            .setExactLimit(1).setPreviewCount(1))
                                    .or(Predicates.abilities(PartAbility.STEAM_IMPORT_ITEMS)
                                            .setMaxGlobalLimited(1).setPreviewCount(1))
                                    .or(Predicates.abilities(PartAbility.STEAM_EXPORT_ITEMS)
                                            .setMaxGlobalLimited(1).setPreviewCount(1))
                                    .or(Predicates.abilities(GTOPartAbility.IMPORT_ITEMS)
                                            .setMaxGlobalLimited(1).setPreviewCount(1))
                                    .or(Predicates.abilities(GTOPartAbility.EXPORT_ITEMS)
                                            .setMaxGlobalLimited(1).setPreviewCount(1)))
                            .where('B', Predicates.blocks(
                                    HyperdimensionalPatternResources.block("gtceu:steam_machine_casing")))
                            .where('C', Predicates.blocks(
                                    HyperdimensionalPatternResources.block("gtceu:bronze_firebox_casing")))
                            .where('D', Predicates.blocks(
                                    HyperdimensionalPatternResources.block(
                                            "gtceu:bronze_frame")))
                            .where(' ', Predicates.any())
                        Structure.root(HyperdimensionalPatternResources.piece(PATTERN_NAME)).symbols(symbols).build()
                    }
                    .workableCasingRenderer(
                            GTCEu.id("block/casings/solid/machine_casing_bronze_plated_bricks"),
                            GTCEu.id("block/multiblock/steam_oven"))
                    .register()
                    .also { it.setRenderXEIPreview(true) }
            definition = created

            if (GTRegistries.MACHINES.get(MACHINE_ID) !== created) {
                throw IllegalStateException("GT registry entry does not match: " + MACHINE_ID)
            }
            validate(created, false)
            state = State.REGISTERED
            ModLog.info("Registered {}; recipeTypes={}, patternFactory=1, dimensions=15x43x15, " +
                            "importedLitematic=true, previews=true",
                    MACHINE_ID, Arrays.toString(EXPECTED_RECIPE_TYPES))
        } catch (error: Exception) {
            state = State.FAILED
            definition = null
            ModLog.error("Hyperdimensional steam furnace registration failed", error)
        }
    }

    private fun validate(candidate: MultiblockMachineDefinition, buildPattern: Boolean) {
        val hatchPositions = HyperdimensionalPatternResources.countSymbol(PATTERN_NAME, 'H')
        if (hatchPositions != EXPECTED_HATCH_POSITIONS) {
            throw IllegalStateException("Expected 39 hyperdimensional steam furnace hatch positions, got " +
                    hatchPositions)
        }
        if (!Arrays.equals(candidate.getRecipeTypes(), EXPECTED_RECIPE_TYPES)) {
            throw IllegalStateException("Unexpected hyperdimensional steam furnace recipe types: " +
                    Arrays.toString(candidate.getRecipeTypes()))
        }
        if (!candidate.hasStructure()) {
            throw IllegalStateException("Hyperdimensional steam furnace pattern supplier was not created")
        }
        if (buildPattern && candidate.getStructure() == null) {
            throw IllegalStateException("Hyperdimensional steam furnace pattern could not be built")
        }
        if (candidate.getRenderer() == null ||
                !candidate.isRenderXEIPreview()) {
            throw IllegalStateException("Hyperdimensional steam furnace renderer/preview is missing")
        }
    }

    @JvmStatic
    @Synchronized
    fun validateLoaded() {
        val definition = definition
        if (state != State.REGISTERED || definition == null) {
            throw IllegalStateException("Hyperdimensional steam furnace was not registered; state=" + state)
        }
        try {
            validate(definition, true)
            ModLog.info("Validated loaded {}; patternBuilt=true, recipeTypes={}", MACHINE_ID,
                    Arrays.toString(EXPECTED_RECIPE_TYPES))
        } catch (error: Exception) {
            state = State.FAILED
            ModLog.error("Loaded hyperdimensional steam furnace validation failed", error)
            if (error is RuntimeException) {
                throw error
            }
            throw IllegalStateException("Loaded hyperdimensional steam furnace validation failed", error)
        }
    }

    @JvmStatic
    fun state(): State = state

    @JvmStatic
    fun definition(): MultiblockMachineDefinition? = definition
}
