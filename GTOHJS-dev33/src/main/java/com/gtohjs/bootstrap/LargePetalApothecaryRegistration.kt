package com.gtohjs.bootstrap

import com.gregtechceu.gtceu.GTCEu
import com.gregtechceu.gtceu.api.machine.MultiblockMachineDefinition
import com.gregtechceu.gtceu.api.machine.multiblock.PartAbility
import com.gregtechceu.gtceu.api.machine.multiblockpro.Structure
import com.gregtechceu.gtceu.api.machine.multiblockpro.Symbols
import com.gregtechceu.gtceu.api.pattern.Predicates
import com.gregtechceu.gtceu.api.recipe.GTRecipeType
import com.gregtechceu.gtceu.api.registry.GTRegistries
import com.gregtechceu.gtceu.api.registry.registrate.MachineBuilder
import com.gtocore.api.machine.part.GTOPartAbility
import com.gtocore.common.data.GTORecipeTypes
import com.gtocore.common.machine.mana.multiblock.ElectricManaMultiblockMachine
import com.gtocore.utils.register.MachineRegisterUtils
import com.gtohjs.machine.HyperdimensionalPatternResources
import com.gtohjs.util.ModLog
import com.gtolib.api.recipe.GTORecipeModifiers
import net.minecraft.resources.ResourceLocation

/** Registers the compact mana-garden-derived large petal apothecary. */
object LargePetalApothecaryRegistration {
    private const val PATTERN_NAME = "large_petal_apothecary"
    private const val EXPECTED_CASINGS = 56
    private const val EXPECTED_AIR = 18

    enum class State {
        NOT_STARTED,
        REGISTERING,
        REGISTERED,
        FAILED
    }

    @JvmField
    val MACHINE_ID: ResourceLocation =
            ResourceLocation.parse("gtocore:large_petal_apothecary")

    @Volatile
    private var state = State.NOT_STARTED

    @Volatile
    private var definition: MultiblockMachineDefinition? = null

    /** Called in GTO's native machine-registration window. */
    @JvmStatic
    @Synchronized
    fun register() {
        if (state == State.REGISTERED || state == State.REGISTERING) {
            return
        }

        state = State.REGISTERING
        try {
            LargePetalApothecaryRecipeTypeRegistration.register()
            val existing = GTRegistries.MACHINES.get(MACHINE_ID)
            val created = if (existing != null) {
                val multiblock = existing as? MultiblockMachineDefinition
                    ?: throw IllegalStateException("Existing machine is not a multiblock: " + MACHINE_ID)
                multiblock
            } else {
                MachineRegisterUtils.multiblock(
                                "large_petal_apothecary",
                                "大型花药台",
                                ::ElectricManaMultiblockMachine)
                        .apply {
                            langValue("Large Petal Apothecary")
                            nonYAxisRotation()
                            parallelizableTooltips()
                            // GTM allocates its array from the first type's concrete class
                            // when the field is null. Seed a base array for these mixed types.
                            MachineBuilder::class.java.getDeclaredField("recipeTypes").apply {
                                isAccessible = true
                            }.set(this, emptyArray<GTRecipeType>())
                            recipeTypes(
                                    GTORecipeTypes.MANA_GARDEN_RECIPES,
                                    GTORecipeTypes.MANA_GARDEN_FUEL,
                                    LargePetalApothecaryRecipeTypeRegistration.definition())
                            recipeModifier(GTORecipeModifiers.PARALLEL)
                            block { HyperdimensionalPatternResources.block("botania:livingrock") }
                        }
                        .structure { machine ->
                            val symbols = Symbols.create()
                                .wherePart('A', Predicates.blocks(
                                                HyperdimensionalPatternResources.block("botania:livingrock"))
                                        .or(Predicates.abilities(PartAbility.PARALLEL_HATCH)
                                                .setMaxGlobalLimited(1))
                                        .or(Predicates.abilities(PartAbility.IMPORT_FLUIDS)
                                                .setMaxGlobalLimited(4, 1))
                                        .or(Predicates.abilities(PartAbility.IMPORT_ITEMS)
                                                .setMaxGlobalLimited(4, 1))
                                        .or(Predicates.abilities(PartAbility.EXPORT_FLUIDS)
                                                .setMaxGlobalLimited(4, 1))
                                        .or(Predicates.abilities(PartAbility.EXPORT_ITEMS)
                                                .setMaxGlobalLimited(4, 1))
                                        .or(Predicates.abilities(PartAbility.INPUT_ENERGY))
                                        .or(Predicates.abilities(GTOPartAbility.OUTPUT_MANA))
                                        .or(Predicates.abilities(PartAbility.MAINTENANCE)
                                                .setExactLimit(1)))
                                .where('S', Predicates.controller(machine))
                                .where(' ', Predicates.air())
                            Structure.root(HyperdimensionalPatternResources.piece(PATTERN_NAME)).symbols(symbols).build()
                        }
                        .workableCasingRenderer(
                                ResourceLocation.parse("botania:block/livingrock"),
                                GTCEu.id("block/multiblock/gcym/large_centrifuge"))
                        .register()
                        .also { it.setRenderXEIPreview(true) }
            }
            definition = created

            if (GTRegistries.MACHINES.get(MACHINE_ID) !== created) {
                throw IllegalStateException("GT registry entry does not match: " + MACHINE_ID)
            }
            validate(created, false)
            state = State.REGISTERED
            ModLog.info("Registered {}; structure=5x3x5, controller=(4,1,2), recipeTypes=3, " +
                            "livingrockCasings={}, requiredAir={}",
                    MACHINE_ID, EXPECTED_CASINGS, EXPECTED_AIR)
        } catch (error: Exception) {
            state = State.FAILED
            definition = null
            ModLog.error("Large petal apothecary registration failed", error)
            if (error is RuntimeException) {
                throw error
            }
            throw IllegalStateException("Large petal apothecary registration failed", error)
        }
    }

    private fun validate(candidate: MultiblockMachineDefinition?, buildPattern: Boolean) {
        if (candidate == null || candidate.getRecipeTypes() == null ||
                candidate.getRecipeTypes().size != 3 ||
                candidate.getRecipeTypes()[0] !== GTORecipeTypes.MANA_GARDEN_RECIPES ||
                candidate.getRecipeTypes()[1] !== GTORecipeTypes.MANA_GARDEN_FUEL ||
                candidate.getRecipeTypes()[2] !== LargePetalApothecaryRecipeTypeRegistration.definition()) {
            throw IllegalStateException("Unexpected large petal apothecary recipe types or order")
        }
        validateSymbolCount('A', EXPECTED_CASINGS)
        validateSymbolCount(' ', EXPECTED_AIR)
        validateSymbolCount('S', 1)
        if (!candidate.hasStructure()) {
            throw IllegalStateException("Large petal apothecary pattern supplier was not created")
        }
        if (buildPattern && candidate.getStructure() == null) {
            throw IllegalStateException("Large petal apothecary pattern could not be built")
        }
        if (candidate.getRenderer() == null ||
                !candidate.isRenderXEIPreview()) {
            throw IllegalStateException("Large petal apothecary renderer/preview is missing")
        }
    }

    private fun validateSymbolCount(symbol: Char, expected: Int) {
        val actual = HyperdimensionalPatternResources.countSymbol(PATTERN_NAME, symbol)
        if (actual != expected) {
            throw IllegalStateException("Unexpected '" + symbol + "' count in " + PATTERN_NAME +
                    ": expected=" + expected + ", actual=" + actual)
        }
    }

    @JvmStatic
    @Synchronized
    fun validateLoaded() {
        val definition = definition
        if (state != State.REGISTERED || definition == null) {
            throw IllegalStateException("Large petal apothecary was not registered; state=" + state)
        }
        try {
            validate(definition, true)
            ModLog.info("Validated loaded {}; native structure=5x3x5", MACHINE_ID)
        } catch (error: Exception) {
            state = State.FAILED
            ModLog.error("Loaded large petal apothecary validation failed", error)
            if (error is RuntimeException) {
                throw error
            }
            throw IllegalStateException("Loaded large petal apothecary validation failed", error)
        }
    }

    @JvmStatic
    fun state(): State = state

    @JvmStatic
    fun definition(): MultiblockMachineDefinition? = definition
}
