package com.gtohjs.gtl

import com.gregtechceu.gtceu.GTCEu
import com.gregtechceu.gtceu.api.GTValues
import com.gregtechceu.gtceu.api.machine.MultiblockMachineDefinition
import com.gregtechceu.gtceu.api.machine.multiblock.PartAbility
import com.gregtechceu.gtceu.api.machine.multiblockpro.Structure
import com.gregtechceu.gtceu.api.machine.multiblockpro.Symbols
import com.gregtechceu.gtceu.api.pattern.Predicates
import com.gregtechceu.gtceu.api.recipe.GTRecipeType
import com.gregtechceu.gtceu.api.registry.GTRegistries
import com.gregtechceu.gtceu.common.data.GTMachines

import com.gtocore.common.data.GTORecipeTypes
import com.gtocore.utils.register.MachineRegisterUtils

import com.gtohjs.machine.HyperdimensionalPatternResources
import com.gtohjs.util.ModLog
import com.gtolib.api.machine.multiblock.ElectricMultiblockMachine

import net.minecraft.resources.ResourceLocation

import java.util.Arrays

/**
 * 中子控制工厂（Neutron Control Factory）。
 *
 * <p>几何来自 GTL-EnhancedCore 2.8.3 的 {@code zzkzgc.pattern.gz}：
 * 13 个切面 x 21 行 x 15 列。按字符逐格搬运，未旋转、未重排——
 * GTL 的 {@code FactoryBlockPattern.start()} 默认方向与本工程 {@code piece()} 的
 * {@code LEFT, UP, FRONT} 一致。
 *
 * <p>GTL 的 EVT 能耗与固定 2048 并行由 {@link NeutronFactoryRecipeSupport} 实现；
 * 控制器沿用 GTO 的 {@link ElectricMultiblockMachine}。
 */
object NeutronControlFactoryRegistration {

    private const val PATTERN_NAME = "neutron_control_factory"

    private const val EXPECTED_WIDTH = 15
    private const val EXPECTED_HEIGHT = 21
    private const val EXPECTED_DEPTH = 13

    /** 各符号的确切数量：几何被改动时立即失败，而不是静默变形。 */
    private const val EXPECTED_C_POSITIONS = 1
    private const val EXPECTED_A_POSITIONS = 1
    private const val EXPECTED_B_POSITIONS = 802
    private const val EXPECTED_D_POSITIONS = 10
    private const val EXPECTED_E_POSITIONS = 560
    private const val EXPECTED_F_POSITIONS = 425
    private const val EXPECTED_G_POSITIONS = 392
    private const val EXPECTED_I_POSITIONS = 20
    private const val EXPECTED_SPACE_POSITIONS = 1884

    private const val CASING_ID = "gtocore:process_machine_casing"

    /** 配方类型：与 GTL 原机器一致；上游已有的直接用原生类型，缺失的用本工程新建类型。 */
    private val EXPECTED_RECIPE_TYPES = arrayOf<GTRecipeType>(
            GTORecipeTypes.NEUTRON_ACTIVATOR_RECIPES,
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
                        tips(*GtlPortedMachineText.neutron())
                        specialParallelizableTooltips()
                        recipeModifier(NeutronFactoryRecipeSupport.NEUTRON_FACTORY)
                        block { HyperdimensionalPatternResources.block(CASING_ID) }
                    }
                    .structure(::buildPattern)
                    .workableCasingRenderer(GTCEu.id("block/casings/solid/machine_casing_solid_steel"), GTCEu.id("block/multiblock/fusion_reactor"))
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
            ModLog.error("中子控制工厂 registration failed", error)
            throw error
        }
    }

    private fun buildPattern(machine: MultiblockMachineDefinition): Structure {
        val symbols = Symbols.create()
                        .where('C', Predicates.controller(machine))
                        .wherePart('A', Predicates.blocks(GTMachines.MUFFLER_HATCH[GTValues.ZPM].get())
                                .setMinGlobalLimited(1).setMaxGlobalLimited(1).setPreviewCount(1))
                        .where('B', Predicates.blocks(HyperdimensionalPatternResources.block("gtocore:process_machine_casing")))
                        .wherePart('D', Predicates.blocks(HyperdimensionalPatternResources.block("gtocore:process_machine_casing"))
                                .or(Predicates.abilities(PartAbility.MAINTENANCE).setMaxGlobalLimited(1).setPreviewCount(1))
                                .or(Predicates.abilities(PartAbility.INPUT_ENERGY).setMinGlobalLimited(1).setMaxGlobalLimited(2).setPreviewCount(1))
                                .or(Predicates.abilities(PartAbility.IMPORT_ITEMS).setMaxGlobalLimited(4).setPreviewCount(1))
                                .or(Predicates.abilities(PartAbility.EXPORT_ITEMS).setMaxGlobalLimited(4).setPreviewCount(1))
                                .or(Predicates.abilities(PartAbility.IMPORT_FLUIDS).setMaxGlobalLimited(4).setPreviewCount(1))
                                .or(Predicates.abilities(PartAbility.EXPORT_FLUIDS).setMaxGlobalLimited(4).setPreviewCount(1))
                                )
                        .where('E', Predicates.blocks(HyperdimensionalPatternResources.block("gtceu:laminated_glass")))
                        .where('F', Predicates.blocks(HyperdimensionalPatternResources.block("ae2:quartz_glass")))
                        .where('G', Predicates.blocks(HyperdimensionalPatternResources.block("gtocore:speeding_pipe")))
                        .where('I', Predicates.blocks(HyperdimensionalPatternResources.block("gtceu:hssg_coil_block")))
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
        checkSymbol('A', EXPECTED_A_POSITIONS)
        checkSymbol('B', EXPECTED_B_POSITIONS)
        checkSymbol('D', EXPECTED_D_POSITIONS)
        checkSymbol('E', EXPECTED_E_POSITIONS)
        checkSymbol('F', EXPECTED_F_POSITIONS)
        checkSymbol('G', EXPECTED_G_POSITIONS)
        checkSymbol('I', EXPECTED_I_POSITIONS)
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
