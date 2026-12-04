package com.gtohjs.gtl

import com.gregtechceu.gtceu.GTCEu
import com.gregtechceu.gtceu.api.machine.MultiblockMachineDefinition
import com.gregtechceu.gtceu.api.machine.multiblockpro.Structure
import com.gregtechceu.gtceu.api.machine.multiblockpro.Symbols
import com.gregtechceu.gtceu.api.pattern.Predicates
import com.gregtechceu.gtceu.api.recipe.GTRecipeType
import com.gregtechceu.gtceu.api.registry.GTRegistries

import com.gtocore.common.data.GTORecipeTypes
import com.gtocore.utils.register.MachineRegisterUtils
import com.gregtechceu.gtceu.common.data.GTRecipeTypes

import com.gtohjs.machine.HyperdimensionalPatternResources
import com.gtohjs.util.ModLog
import com.gtolib.api.machine.multiblock.CrossRecipeMultiblockMachine

import net.minecraft.resources.ResourceLocation
import net.minecraft.world.level.block.Blocks

import java.util.Arrays

/**
 * 量子场质谱解离阵列（Quantum Mass Spectrum Array）。
 *
 * <p>几何来自 GTL-EnhancedCore 2.8.3 的 {@code quantum_mass_spectrum_array.pattern.gz}：
 * 19 个切面 x 13 行 x 23 列。按字符逐格搬运，未旋转、未重排——
 * GTL 的 {@code FactoryBlockPattern.start()} 默认方向与本工程 {@code piece()} 的
 * {@code LEFT, UP, FRONT} 一致。
 *
 * <p>GTO 的 {@link CrossRecipeMultiblockMachine} 从并行仓和线程仓执行订单。
 */
object QuantumMassSpectrumArrayRegistration {

    private const val PATTERN_NAME = "quantum_mass_spectrum_array"

    private const val EXPECTED_WIDTH = 23
    private const val EXPECTED_HEIGHT = 13
    private const val EXPECTED_DEPTH = 19

    /** 各符号的确切数量：几何被改动时立即失败，而不是静默变形。 */
    private const val EXPECTED_C_POSITIONS = 1
    private const val EXPECTED_X_POSITIONS = 8
    private const val EXPECTED_Q_POSITIONS = 26
    private const val EXPECTED_A_POSITIONS = 107
    private const val EXPECTED_B_POSITIONS = 330
    private const val EXPECTED_D_POSITIONS = 54
    private const val EXPECTED_G_POSITIONS = 472
    private const val EXPECTED_I_POSITIONS = 1070
    private const val EXPECTED_J_POSITIONS = 144
    private const val EXPECTED_SPACE_POSITIONS = 3469

    private const val CASING_ID = "gtceu:robust_machine_casing"

    /** 配方类型：与 GTL 原机器一致；上游已有的直接用原生类型，缺失的用本工程新建类型。 */
    private val EXPECTED_RECIPE_TYPES = arrayOf<GTRecipeType>(
            GTRecipeTypes.ROCK_BREAKER_RECIPES,
            GTRecipeTypes.ORE_WASHER_RECIPES,
            GTRecipeTypes.CENTRIFUGE_RECIPES,
            GTRecipeTypes.ELECTROLYZER_RECIPES,
            GTRecipeTypes.SIFTER_RECIPES,
            GTRecipeTypes.MACERATOR_RECIPES,
            GTORecipeTypes.DEHYDRATOR_RECIPES,
            GTRecipeTypes.THERMAL_CENTRIFUGE_RECIPES,
            GTRecipeTypes.ELECTROMAGNETIC_SEPARATOR_RECIPES,
            GTRecipeTypes.CHEMICAL_BATH_RECIPES,
            GTORecipeTypes.LAMINATOR_RECIPES,
    )

    enum class State { NOT_STARTED, REGISTERING, REGISTERED, FAILED }

    @JvmField
    val MACHINE_ID: ResourceLocation = ResourceLocation.parse("gtocore:$PATTERN_NAME")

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
                            PATTERN_NAME, GtlPortedMachineText.machineNameCn(PATTERN_NAME),
                            { holder -> OrderAwareElectricMultiblockMachine(holder) })
                    .apply {
                        langValue(GtlPortedMachineText.machineNameEn(PATTERN_NAME))
                        nonYAxisRotation()
                        recipeTypes(*EXPECTED_RECIPE_TYPES)
                        tips(*GtlPortedMachineText.quantum())
                        parallelizableTooltips()
                        multipleRecipesTooltips()
                        block { HyperdimensionalPatternResources.block(CASING_ID) }
                    }
                    .structure(::buildPattern)
                    .workableCasingRenderer(GTCEu.id("block/casings/solid/machine_casing_robust_tungstensteel"), GTCEu.id("block/multiblock/large_miner"))
                    .register()
            definition = created

            if (GTRegistries.MACHINES.get(MACHINE_ID) !== definition) {
                throw IllegalStateException("GT registry entry does not match: " + MACHINE_ID)
            }
            validate(created, false)
            state = State.REGISTERED
            ModLog.info("Registered {}; dimensions={}x{}x{}, recipeTypes={}",
                    MACHINE_ID, EXPECTED_WIDTH, EXPECTED_HEIGHT, EXPECTED_DEPTH,
                    Arrays.toString(EXPECTED_RECIPE_TYPES))
        } catch (error: Exception) {
            state = State.FAILED
            definition = null
            ModLog.error("量子场质谱解离阵列 registration failed", error)
            throw error
        }
    }

    private fun buildPattern(machine: MultiblockMachineDefinition): Structure {
        val hatchFace = PatternBufferPlacementMethods.serviceFace(
                HyperdimensionalPatternResources.block(CASING_ID))
        val symbols = Symbols.create()
                        .where('C', Predicates.controller(machine))
                        .where('X', hatchFace)
                        .where('Q', hatchFace)
                        .where('A', Predicates.blocks(HyperdimensionalPatternResources.block("gtceu:large_scale_assembler_casing")))
                        .where('B', Predicates.blocks(HyperdimensionalPatternResources.block("gtceu:laminated_glass")))
                        .where('D', Predicates.blocks(Blocks.IRON_BLOCK))
                        .where('G', Predicates.blocks(HyperdimensionalPatternResources.block("gtceu:stress_proof_casing")))
                        .where('I', Predicates.blocks(HyperdimensionalPatternResources.block("gtceu:robust_machine_casing")))
                        .where('J', Predicates.blocks(HyperdimensionalPatternResources.block("gtceu:molybdenum_disilicide_coil_block")))
                        .where(' ', Predicates.any())
        return Structure.root(HyperdimensionalPatternResources.piece(PATTERN_NAME)).symbols(symbols).build()
    }

    private fun validate(candidate: MultiblockMachineDefinition, buildPattern: Boolean) {
        if (!Arrays.equals(candidate.getRecipeTypes(), EXPECTED_RECIPE_TYPES)) {
            throw IllegalStateException("Unexpected recipe types for " + MACHINE_ID)
        }
        if (!candidate.hasStructure() || candidate.getRenderer() == null) {
            throw IllegalStateException("Structure, renderer or XEI preview missing for " + MACHINE_ID)
        }
        if (buildPattern && candidate.getStructure() == null) {
            throw IllegalStateException("Pattern did not build for " + MACHINE_ID)
        }
        checkSymbol('C', EXPECTED_C_POSITIONS)
        checkSymbol('X', EXPECTED_X_POSITIONS)
        checkSymbol('Q', EXPECTED_Q_POSITIONS)
        checkSymbol('A', EXPECTED_A_POSITIONS)
        checkSymbol('B', EXPECTED_B_POSITIONS)
        checkSymbol('D', EXPECTED_D_POSITIONS)
        checkSymbol('G', EXPECTED_G_POSITIONS)
        checkSymbol('I', EXPECTED_I_POSITIONS)
        checkSymbol('J', EXPECTED_J_POSITIONS)
        checkSymbol(' ', EXPECTED_SPACE_POSITIONS)
    }

    private fun checkSymbol(symbol: Char, expected: Int) {
        val actual = HyperdimensionalPatternResources.countSymbol(PATTERN_NAME, symbol)
        if (actual != expected) {
            throw IllegalStateException(
                    "Symbol " + symbol + " count changed for " + MACHINE_ID
                            + ": actual=" + actual + ", expected=" + expected)
        }
    }

    @JvmStatic
    fun validateLoaded() {
        val definition = definition
        if (state != State.REGISTERED || definition == null) {
            throw IllegalStateException("Machine not registered: " + MACHINE_ID)
        }
        try {
            validate(definition, true)
        } catch (error: Exception) {
            state = State.FAILED
            throw error
        }
    }

    @JvmStatic
    fun state(): State = state

    @JvmStatic
    fun definition(): MultiblockMachineDefinition? = definition
}
