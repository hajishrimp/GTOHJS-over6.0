package com.gtohjs.bootstrap

import com.gregtechceu.gtceu.GTCEu
import com.gregtechceu.gtceu.api.gui.GuiTextures
import com.gregtechceu.gtceu.api.machine.MultiblockMachineDefinition
import com.gregtechceu.gtceu.api.machine.multiblock.PartAbility
import com.gregtechceu.gtceu.api.machine.multiblockpro.Structure
import com.gregtechceu.gtceu.api.machine.multiblockpro.Symbols
import com.gregtechceu.gtceu.api.pattern.Predicates
import com.gregtechceu.gtceu.api.pattern.TraceabilityPredicate
import com.gregtechceu.gtceu.api.registry.GTRegistries
import com.gregtechceu.gtceu.common.data.GTBlocks
import com.gregtechceu.gtceu.common.data.GTSoundEntries
import com.gtocore.api.machine.part.GTOPartAbility
import com.gtocore.client.renderer.machine.ArrayMachineRenderer
import com.gtocore.common.data.GTORecipeTypes
import com.gtocore.common.data.GTOMachines
import com.gtocore.utils.register.MachineRegisterUtils
import com.gtohjs.machine.AdvancedAlchemyCauldronMachine
import com.gtohjs.machine.HyperdimensionalPatternResources
import com.gtohjs.util.ModLog
import com.gtolib.api.recipe.GTORecipeModifiers
import com.gtolib.api.recipe.RecipeType
import com.gtolib.utils.register.RecipeTypeRegisterUtils
import com.lowdragmc.lowdraglib.gui.texture.ProgressTexture.FillDirection.LEFT_TO_RIGHT
import net.minecraft.network.chat.Component
import net.minecraft.resources.ResourceLocation
import net.minecraft.world.level.block.Block

/** Registers the multiblock reconstructed from the advanced cauldron litematic. */
object AdvancedAlchemyCauldronRegistration {
    private const val PATTERN_NAME = "advanced_alchemy_cauldron"
    private const val CYCLE_TYPE_PATH = "advanced_alchemy_cycles"
    private const val EXPECTED_FIREBOXES = 25
    private const val EXPECTED_CASINGS = 31
    private const val EXPECTED_PIPES = 4
    private const val EXPECTED_IGNORED_SPACES = 14

    enum class State {
        NOT_STARTED,
        REGISTERING,
        REGISTERED,
        FAILED
    }

    @JvmField
    val MACHINE_ID: ResourceLocation =
            ResourceLocation.parse("gtocore:advanced_alchemy_cauldron")

    @Volatile
    private var state = State.NOT_STARTED

    @Volatile
    private var definition: MultiblockMachineDefinition? = null

    lateinit var cycleRecipeType: RecipeType
        private set

    fun registerCycleRecipeType() {
        val native = GTORecipeTypes.ALCHEMY_CAULDRON_RECIPES
        cycleRecipeType = RecipeTypeRegisterUtils.register(CYCLE_TYPE_PATH, "高级炼金循环", native.group).apply {
            setMaxIOSize(13, 1, 7, 3)
            setProgressBar(GuiTextures.PROGRESS_BAR_BATH, LEFT_TO_RIGHT)
            setSound(GTSoundEntries.COOLING)
        }
    }

    @JvmStatic
    @Synchronized
    fun register() {
        if (state == State.REGISTERED || state == State.REGISTERING) {
            return
        }

        state = State.REGISTERING
        try {
            val existing = GTRegistries.MACHINES.get(MACHINE_ID)
            val created = if (existing != null) {
                val multiblock = existing as? MultiblockMachineDefinition
                    ?: throw IllegalStateException("Existing machine is not a multiblock: " + MACHINE_ID)
                multiblock
            } else {
                MachineRegisterUtils.multiblock(
                                "advanced_alchemy_cauldron",
                                "高级炼金锅",
                                ::AdvancedAlchemyCauldronMachine)
                        .apply {
                            langValue("Advanced Alchemy Cauldron")
                            nonYAxisRotation()
                            parallelizableTooltips()
                            tips(
                                    Component.translatable(
                                            "gtohjs.machine.advanced_alchemy_cauldron.chance_inputs"),
                                    Component.translatable(
                                            "gtohjs.machine.advanced_alchemy_cauldron.chance_outputs"),
                                    Component.translatable(
                                            "gtohjs.machine.advanced_alchemy_cauldron.no_bathing"))
                            recipeTypes(GTORecipeTypes.ALCHEMY_CAULDRON_RECIPES, cycleRecipeType)
                            recipeModifier(GTORecipeModifiers.PARALLEL)
                            block(GTBlocks.CASING_STEEL_SOLID)
                        }
                        .structure { machine ->
                            val symbols = Symbols.create()
                                .where('A', Predicates.blocks(GTBlocks.FIREBOX_STEEL.get()))
                                .where('B', Predicates.blocks(GTBlocks.CASING_STEEL_SOLID.get())
                                        .or(Predicates.abilities(PartAbility.PARALLEL_HATCH)
                                                .setMaxGlobalLimited(1).setPreviewCount(1))
                                        .or(abilitiesWithoutHeatHatches(PartAbility.IMPORT_FLUIDS)
                                                .setMaxGlobalLimited(4).setPreviewCount(1))
                                        .or(abilitiesWithoutHeatHatches(PartAbility.IMPORT_ITEMS)
                                                .setMaxGlobalLimited(4).setPreviewCount(1))
                                        .or(Predicates.abilities(PartAbility.EXPORT_FLUIDS)
                                                .setMaxGlobalLimited(4).setPreviewCount(1))
                                        .or(Predicates.abilities(PartAbility.EXPORT_ITEMS)
                                                .setMaxGlobalLimited(4).setPreviewCount(1))
                                        .or(Predicates.abilities(PartAbility.INPUT_ENERGY)
                                                .setPreviewCount(1))
                                        .or(Predicates.abilities(GTOPartAbility.INPUT_MANA)
                                                .setPreviewCount(1))
                                        .or(Predicates.abilities(PartAbility.MAINTENANCE)
                                                .setExactLimit(1).setPreviewCount(1)))
                                .where('C', Predicates.blocks(GTBlocks.CASING_STEEL_PIPE.get()))
                                .where('S', Predicates.controller(machine))
                                .where(' ', Predicates.any())
                            Structure.root(HyperdimensionalPatternResources.piece(PATTERN_NAME)).symbols(symbols).build()
                        }
                        .renderer {
                            ArrayMachineRenderer(
                                GTCEu.id("block/casings/solid/machine_casing_solid_steel"),
                                GTCEu.id("block/multiblock/processing_array"))
                        }
                        .register()
                        .also { it.setRenderXEIPreview(true) }
            }
            definition = created

            if (GTRegistries.MACHINES.get(MACHINE_ID) !== created) {
                throw IllegalStateException("GT registry entry does not match: " + MACHINE_ID)
            }
            validate(created, false)
            state = State.REGISTERED
            ModLog.info("Registered {}; structure=5x3x5, controller=(0,1,2), " +
                            "recipeType={}, chanceInputsNonConsumable=true, chanceOutputsGuaranteed=true",
                    MACHINE_ID, GTORecipeTypes.ALCHEMY_CAULDRON_RECIPES)
        } catch (error: Exception) {
            state = State.FAILED
            definition = null
            ModLog.error("Advanced alchemy cauldron registration failed", error)
            if (error is RuntimeException) {
                throw error
            }
            throw IllegalStateException("Advanced alchemy cauldron registration failed", error)
        }
    }

    private fun validate(candidate: MultiblockMachineDefinition?, buildPattern: Boolean) {
        if (candidate == null || candidate.getRecipeTypes() == null ||
                candidate.getRecipeTypes().size != 2 ||
                candidate.getRecipeTypes()[0] !== GTORecipeTypes.ALCHEMY_CAULDRON_RECIPES ||
                candidate.getRecipeTypes()[1] !== cycleRecipeType ||
                GTRegistries.RECIPE_TYPES.get(GTCEu.id(CYCLE_TYPE_PATH)) !== cycleRecipeType) {
            throw IllegalStateException("Unexpected advanced alchemy cauldron recipe types")
        }
        validateSymbolCount('A', EXPECTED_FIREBOXES)
        validateSymbolCount('B', EXPECTED_CASINGS)
        validateSymbolCount('C', EXPECTED_PIPES)
        validateSymbolCount(' ', EXPECTED_IGNORED_SPACES)
        validateSymbolCount('S', 1)
        if (!candidate.hasStructure()) {
            throw IllegalStateException("Advanced alchemy cauldron pattern supplier was not created")
        }
        if (buildPattern && candidate.getStructure() == null) {
            throw IllegalStateException("Advanced alchemy cauldron pattern could not be built")
        }
        if (candidate.getRenderer() == null ||
                !candidate.isRenderXEIPreview()) {
            throw IllegalStateException("Advanced alchemy cauldron renderer/preview is missing")
        }
    }

    private fun validateSymbolCount(symbol: Char, expected: Int) {
        val actual = HyperdimensionalPatternResources.countSymbol(PATTERN_NAME, symbol)
        if (actual != expected) {
            throw IllegalStateException("Unexpected '" + symbol + "' count in " + PATTERN_NAME +
                    ": expected=" + expected + ", actual=" + actual)
        }
    }

    private fun abilitiesWithoutHeatHatches(ability: PartAbility): TraceabilityPredicate {
        val heatHatch = GTOMachines.HEAT_HATCH.get()
        val advancedHeatHatch = GTOMachines.ADVANCED_HEAT_HATCH.get()
        val candidates = ability.getAllBlocks().stream()
                .filter { block -> block !== heatHatch && block !== advancedHeatHatch }
                .toArray { arrayOfNulls<Block>(it) }
        if (candidates.size == 0) {
            throw IllegalStateException("No candidates remain after excluding heat hatches from " + ability)
        }
        return Predicates.blocks(*candidates)
    }

    @JvmStatic
    @Synchronized
    fun validateLoaded() {
        val definition = definition
        if (state != State.REGISTERED || definition == null) {
            throw IllegalStateException("Advanced alchemy cauldron was not registered; state=" + state)
        }
        try {
            validate(definition, true)
            ModLog.info("Validated loaded {} and its native structure", MACHINE_ID)
        } catch (error: Exception) {
            state = State.FAILED
            ModLog.error("Loaded advanced alchemy cauldron validation failed", error)
            if (error is RuntimeException) {
                throw error
            }
            throw IllegalStateException("Loaded advanced alchemy cauldron validation failed", error)
        }
    }

    @JvmStatic
    fun state(): State = state

    @JvmStatic
    fun definition(): MultiblockMachineDefinition? = definition
}
