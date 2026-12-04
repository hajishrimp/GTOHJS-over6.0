package com.gtohjs.bootstrap

import com.gregtechceu.gtceu.GTCEu
import com.gregtechceu.gtceu.api.machine.MultiblockMachineDefinition
import com.gregtechceu.gtceu.api.machine.multiblock.PartAbility
import com.gregtechceu.gtceu.api.machine.multiblockpro.Structure
import com.gregtechceu.gtceu.api.machine.multiblockpro.Symbols
import com.gregtechceu.gtceu.api.pattern.Predicates
import com.gregtechceu.gtceu.api.recipe.GTRecipeType
import com.gregtechceu.gtceu.api.registry.GTRegistries
import com.gtocore.api.pattern.GTOPredicates
import com.gtocore.api.machine.part.GTOPartAbility
import com.gtocore.common.data.GTOMaterials
import com.gtocore.utils.register.MachineRegisterUtils
import com.gtohjs.machine.HyperdimensionalPatternResources
import com.gtohjs.machine.HyperdimensionalBiochemicalRecipeSupport
import com.gtohjs.util.ModLog
import com.gtolib.api.machine.MultiblockDefinition
import com.gtolib.api.machine.multiblock.CoilCrossRecipeMultiblockMachine
import net.minecraft.resources.ResourceLocation
import net.minecraft.network.chat.Component

import java.util.Arrays

/** Registers the litematic-backed hyperdimensional biochemical factory. */
object HyperdimensionalBiochemicalFactoryRegistration {
    enum class State { NOT_STARTED, REGISTERING, REGISTERED, FAILED }

    @JvmField
    val MACHINE_ID: ResourceLocation =
            ResourceLocation.parse("gtocore:hyperdimensional_biochemical_factory")
    private const val PATTERN_NAME = "hyperdimensional_biochemical_factory"
    private const val EXPECTED_SERVICE_POSITIONS = 190
    private const val EXPECTED_COIL_POSITIONS = 432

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
            HyperdimensionalBiochemicalRecipeTypeRegistration.register()
            val existing = GTRegistries.MACHINES.get(MACHINE_ID)
            if (existing != null) {
                val multiblock = existing as? MultiblockMachineDefinition
                    ?: throw IllegalStateException("Existing machine is not a multiblock: " + MACHINE_ID)
                definition = multiblock
                HyperdimensionalBiochemicalRecipeSupport.install(multiblock)
                validate(multiblock, false)
                state = State.REGISTERED
                return
            }

            val created = MachineRegisterUtils.multiblock(
                            "hyperdimensional_biochemical_factory", "超维度生化工厂",
                            CoilCrossRecipeMultiblockMachine::createCoilParallel)
                    .apply {
                        langValue("Hyperdimensional Biochemical Factory")
                        allRotation()
                        recipeTypes(HyperdimensionalBiochemicalRecipeTypeRegistration.definition())
                        coilParallelTooltips()
                        laserTooltips()
                        multipleRecipesTooltips()
                        tips(Component.translatable("gtohjs.machine.hyperdimensional_biochemical.recipes"),
                                Component.translatable("gtohjs.machine.hyperdimensional_biochemical.conditions"),
                                Component.translatable("gtohjs.machine.hyperdimensional_biochemical.filters"))
                        block { HyperdimensionalPatternResources.block("gtceu:clean_machine_casing") }
                    }
                    .structure { machine ->
                        val symbols = Symbols.create()
                            .where('S', Predicates.controller(machine))
                            .where('A', Predicates.blocks(
                                    HyperdimensionalPatternResources.block("gtceu:clean_machine_casing")))
                            .where('B', Predicates.blocks(
                                    HyperdimensionalPatternResources.block(
                                            "gtocore:oxidation_resistant_hastelloy_n_mechanical_casing")))
                            .where('C', Predicates.blocks(
                                    HyperdimensionalPatternResources.block(
                                            "gtocore:biological_mechanical_casing")))
                            .where('D', Predicates.blocks(
                                    HyperdimensionalPatternResources.block("gtceu:luv_hermetic_casing")))
                            .where('E', Predicates.blocks(
                                    HyperdimensionalPatternResources.block("gtceu:high_power_casing")))
                            .where('F', Predicates.blocks(
                                    HyperdimensionalPatternResources.block("gtceu:filter_casing")))
                            .where('G', Predicates.blocks(
                                    HyperdimensionalPatternResources.block(
                                            "gtocore:chemical_corrosion_resistant_pipe_casing")))
                            .wherePart('H', Predicates.blocks(
                                            HyperdimensionalPatternResources.block(
                                                    "gtceu:clean_machine_casing"))
                                    .or(GTOPredicates.autoThreadLaserAbilities(*machine.getRecipeTypes()))
                                    .or(Predicates.abilities(GTOPartAbility.CATALYST_HATCH)
                                            .setMaxGlobalLimited(2).setPreviewCount(1))
                                    .or(Predicates.abilities(PartAbility.MAINTENANCE)
                                            .setExactLimit(1).setPreviewCount(1)))
                            .where('I', Predicates.blocks(
                                    HyperdimensionalPatternResources.block("gtceu:plascrete")))
                            .where('J', Predicates.blocks(
                                    HyperdimensionalPatternResources.block(
                                            "gtceu:inert_machine_casing")))
                            .where('K', Predicates.blocks(
                                    HyperdimensionalPatternResources.block("gtceu:cleanroom_glass")))
                            .where('L', Predicates.blocks(
                                    HyperdimensionalPatternResources.block("gtceu:ptfe_pipe_casing")))
                            .where('M', GTOPredicates.frame(GTOMaterials.HastelloyN))
                            .where('N', Predicates.blocks(
                                    HyperdimensionalPatternResources.block("minecraft:glass")))
                            .where('O', Predicates.blocks(
                                    HyperdimensionalPatternResources.block(
                                            "gtceu:sterilizing_filter_casing")))
                            .where('P', Predicates.heatingCoils())
                            .where('Q', Predicates.blocks(
                                    HyperdimensionalPatternResources.block("minecraft:sponge")))
                            .where(' ', Predicates.any())
                        Structure.root(HyperdimensionalPatternResources.piece(PATTERN_NAME)).symbols(symbols).build()
                    }
                    .workableCasingRenderer(
                            GTCEu.id("block/casings/solid/machine_casing_clean_stainless_steel"),
                            ResourceLocation.parse("gtocore:block/multiblock/general0"))
                    .register()
                    .also { it.setRenderXEIPreview(true) }
            definition = created

            HyperdimensionalBiochemicalRecipeSupport.install(created)
            if (GTRegistries.MACHINES.get(MACHINE_ID) !== created) {
                throw IllegalStateException("GT registry entry does not match: " + MACHINE_ID)
            }
            validate(created, false)
            state = State.REGISTERED
            ModLog.info("Registered {}; recipeType={}, patternFactory=1, dimensions=43x22x49, " +
                            "servicePositions={}, cupronickelCoils={}, previews=true, nativeChemicalComplexRuntime=true",
                    MACHINE_ID, HyperdimensionalBiochemicalRecipeTypeRegistration.definition(),
                    EXPECTED_SERVICE_POSITIONS, EXPECTED_COIL_POSITIONS)
        } catch (error: Exception) {
            state = State.FAILED
            definition = null
            ModLog.error("Hyperdimensional biochemical factory registration failed", error)
            if (error is RuntimeException) {
                throw error
            }
            throw IllegalStateException("Hyperdimensional biochemical factory registration failed", error)
        }
    }

    private fun validate(candidate: MultiblockMachineDefinition?, buildPattern: Boolean) {
        val expectedRecipeTypes = arrayOf<GTRecipeType>(
                HyperdimensionalBiochemicalRecipeTypeRegistration.definition()
        )
        if (candidate == null || !Arrays.equals(candidate.getRecipeTypes(), expectedRecipeTypes)) {
            throw IllegalStateException("Unexpected hyperdimensional biochemical factory recipe type")
        }
        if (HyperdimensionalPatternResources.countSymbol(PATTERN_NAME, 'H') != EXPECTED_SERVICE_POSITIONS ||
                HyperdimensionalPatternResources.countSymbol(PATTERN_NAME, 'P') != EXPECTED_COIL_POSITIONS) {
            throw IllegalStateException("Hyperdimensional biochemical factory pattern marker counts are invalid")
        }
        if (!candidate.hasStructure()) {
            throw IllegalStateException("Hyperdimensional biochemical factory pattern supplier was not created")
        }
        if (buildPattern && candidate.getStructure() == null) {
            throw IllegalStateException("Hyperdimensional biochemical factory pattern could not be built")
        }
        if (candidate.getRenderer() == null ||
                !candidate.isRenderXEIPreview()) {
            throw IllegalStateException("Hyperdimensional biochemical factory renderer/preview is missing")
        }
        check(candidate is MultiblockDefinition) { "Hyperdimensional biochemical factory is not a native GTO definition" }
    }

    @JvmStatic
    @Synchronized
    fun validateLoaded() {
        val definition = definition
        if (state != State.REGISTERED || definition == null) {
            throw IllegalStateException("Hyperdimensional biochemical factory was not registered; state=" + state)
        }
        try {
            validate(definition, true)
            ModLog.info("Validated loaded {}; patternBuilt=true, recipeType={}, servicePositions={}, " +
                            "cupronickelCoils={}, nativeChemicalComplexRuntime=true",
                    MACHINE_ID, HyperdimensionalBiochemicalRecipeTypeRegistration.definition(),
                    EXPECTED_SERVICE_POSITIONS, EXPECTED_COIL_POSITIONS)
        } catch (error: Exception) {
            state = State.FAILED
            ModLog.error("Loaded hyperdimensional biochemical factory validation failed", error)
            if (error is RuntimeException) {
                throw error
            }
            throw IllegalStateException("Loaded hyperdimensional biochemical factory validation failed", error)
        }
    }

    @JvmStatic
    fun state(): State = state

    @JvmStatic
    fun definition(): MultiblockMachineDefinition? = definition
}
