package com.gtohjs.gtl

import com.gregtechceu.gtceu.GTCEu
import com.gregtechceu.gtceu.api.machine.MultiblockMachineDefinition
import com.gregtechceu.gtceu.api.machine.multiblock.PartAbility
import com.gregtechceu.gtceu.api.machine.multiblockpro.Structure
import com.gregtechceu.gtceu.api.machine.multiblockpro.Symbols
import com.gregtechceu.gtceu.api.pattern.Predicates
import com.gregtechceu.gtceu.api.recipe.GTRecipeType
import com.gregtechceu.gtceu.api.registry.GTRegistries

import com.gtocore.utils.register.MachineRegisterUtils

import com.gtohjs.machine.HyperdimensionalPatternResources
import com.gtolib.api.recipe.GTORecipeModifiers
import com.gtohjs.util.ModLog
import com.gtolib.api.machine.multiblock.ElectricMultiblockMachine

import net.minecraft.resources.ResourceLocation

import java.util.Arrays

/**
 * 龙式场约束增殖核心（Dragon Field Proliferation Core）。
 *
 * <p>几何来自 GTL-EnhancedCore 2.8.3 的 {@code dragonfieldproliferationcorestructure.pattern.gz}：
 * 78 个切面 x 73 行 x 75 列。按字符逐格搬运，未旋转、未重排——
 * GTL 的 {@code FactoryBlockPattern.start()} 默认方向与本工程 {@code piece()} 的
 * {@code LEFT, UP, FRONT} 一致。
 *
 * <p>沿用 GTO 的 {@link ElectricMultiblockMachine} 与并行仓修饰器。
 */
object DragonFieldProliferationCoreRegistration {

    private const val PATTERN_NAME = "dragon_field_proliferation_core"

    private const val EXPECTED_WIDTH = 75
    private const val EXPECTED_HEIGHT = 73
    private const val EXPECTED_DEPTH = 78

    /** 各符号的确切数量：几何被改动时立即失败，而不是静默变形。 */
    private const val EXPECTED_C_POSITIONS = 1
    private const val EXPECTED_X_POSITIONS = 14
    private const val EXPECTED_A_POSITIONS = 19829
    private const val EXPECTED_B_POSITIONS = 15325
    private const val EXPECTED_D_POSITIONS = 14773
    private const val EXPECTED_E_POSITIONS = 10003
    private const val EXPECTED_F_POSITIONS = 2378
    private const val EXPECTED_G_POSITIONS = 1472
    private const val EXPECTED_I_POSITIONS = 531
    private const val EXPECTED_J_POSITIONS = 92
    private const val EXPECTED_K_POSITIONS = 787
    private const val EXPECTED_L_POSITIONS = 1665
    private const val EXPECTED_N_POSITIONS = 9558
    private const val EXPECTED_O_POSITIONS = 4864
    private const val EXPECTED_P_POSITIONS = 1
    private const val EXPECTED_SPACE_POSITIONS = 345757

    private const val CASING_ID = "gtceu:uhv_machine_casing"

    /** 配方类型：与 GTL 原机器一致；上游已有的直接用原生类型，缺失的用本工程新建类型。 */
    private val EXPECTED_RECIPE_TYPES = arrayOf<GTRecipeType>(
            GtlPortedRecipeTypeRegistration.exoticProliferation(),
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
                            { holder -> ElectricMultiblockMachine(holder) })
                    .apply {
                        langValue(GtlPortedMachineText.machineNameEn(PATTERN_NAME))
                        nonYAxisRotation()
                        recipeTypes(*EXPECTED_RECIPE_TYPES)
                        tips(*GtlPortedMachineText.dragon())
                        parallelizableTooltips()
                        laserTooltips()
                        recipeModifier(GTORecipeModifiers.PARALLEL)
                        block { HyperdimensionalPatternResources.block(CASING_ID) }
                    }
                    .structure(::buildPattern)
                    .workableCasingRenderer(GTCEu.id("block/casings/voltage/uhv/side"), GTCEu.id("block/multiblock/fusion_reactor"))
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
            ModLog.error("龙式场约束增殖核心 registration failed", error)
            throw error
        }
    }

    private fun buildPattern(machine: MultiblockMachineDefinition): Structure {
        val symbols = Symbols.create()
                        .where('C', Predicates.controller(machine))
                        .wherePart('X', Predicates.blocks(HyperdimensionalPatternResources.block("gtceu:uhv_machine_casing"))
                                .or(Predicates.abilities(PartAbility.MAINTENANCE).setMaxGlobalLimited(1).setPreviewCount(1))
                                .or(Predicates.abilities(PartAbility.INPUT_ENERGY).setMinGlobalLimited(1).setMaxGlobalLimited(2).setPreviewCount(1))
                                .or(Predicates.abilities(PartAbility.IMPORT_ITEMS).setPreviewCount(1))
                                .or(Predicates.abilities(PartAbility.IMPORT_FLUIDS).setPreviewCount(1))
                                .or(Predicates.abilities(PartAbility.EXPORT_ITEMS).setPreviewCount(1))
                                .or(Predicates.abilities(PartAbility.PARALLEL_HATCH).setMaxGlobalLimited(1).setPreviewCount(1))
                                .or(Predicates.abilities(PartAbility.INPUT_LASER).setMaxGlobalLimited(2).setPreviewCount(1))
                                )
                        .where('A', Predicates.blocks(HyperdimensionalPatternResources.block("gtceu:uhv_machine_casing")))
                        .where('B', Predicates.blocks(HyperdimensionalPatternResources.block("gtocore:fusion_casing_mk5")))
                        .where('D', Predicates.blocks(HyperdimensionalPatternResources.block("gtceu:fusion_casing_mk3")))
                        .where('E', Predicates.blocks(HyperdimensionalPatternResources.block("gtceu:uev_machine_casing")))
                        .where('F', Predicates.blocks(HyperdimensionalPatternResources.block("gtocore:iridium_casing")))
                        .where('G', Predicates.blocks(HyperdimensionalPatternResources.block("gtceu:fusion_coil")))
                        .where('I', Predicates.blocks(HyperdimensionalPatternResources.block("gtceu:cyan_lamp")))
                        .where('J', Predicates.blocks(HyperdimensionalPatternResources.block("gtceu:fusion_casing_mk2")))
                        .where('K', Predicates.blocks(HyperdimensionalPatternResources.block("gtceu:purple_lamp")))
                        .where('L', Predicates.blocks(HyperdimensionalPatternResources.block("gtceu:fusion_glass")))
                        .where('N', Predicates.blocks(HyperdimensionalPatternResources.block("gtceu:black_metal_sheet")))
                        .where('O', Predicates.blocks(HyperdimensionalPatternResources.block("gtceu:purple_metal_sheet")))
                        .where('P', Predicates.blocks(HyperdimensionalPatternResources.block("gtceu:white_lamp")))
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
        checkSymbol('A', EXPECTED_A_POSITIONS)
        checkSymbol('B', EXPECTED_B_POSITIONS)
        checkSymbol('D', EXPECTED_D_POSITIONS)
        checkSymbol('E', EXPECTED_E_POSITIONS)
        checkSymbol('F', EXPECTED_F_POSITIONS)
        checkSymbol('G', EXPECTED_G_POSITIONS)
        checkSymbol('I', EXPECTED_I_POSITIONS)
        checkSymbol('J', EXPECTED_J_POSITIONS)
        checkSymbol('K', EXPECTED_K_POSITIONS)
        checkSymbol('L', EXPECTED_L_POSITIONS)
        checkSymbol('N', EXPECTED_N_POSITIONS)
        checkSymbol('O', EXPECTED_O_POSITIONS)
        checkSymbol('P', EXPECTED_P_POSITIONS)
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
