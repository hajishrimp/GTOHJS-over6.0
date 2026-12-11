package com.gtohjs.bootstrap

import com.gregtechceu.gtceu.GTCEu
import com.gregtechceu.gtceu.api.GTValues
import com.gregtechceu.gtceu.api.machine.MultiblockMachineDefinition
import com.gregtechceu.gtceu.api.machine.multiblock.PartAbility
import com.gregtechceu.gtceu.api.machine.multiblockpro.Structure
import com.gregtechceu.gtceu.api.machine.multiblockpro.Symbols
import com.gregtechceu.gtceu.api.pattern.Predicates
import com.gregtechceu.gtceu.api.pattern.TraceabilityPredicate
import com.gregtechceu.gtceu.api.registry.GTRegistries
import com.gregtechceu.gtceu.common.data.GTBlocks
import com.gtocore.api.machine.part.GTOPartAbility
import com.gtocore.common.data.GTOMachines
import com.gtocore.common.machine.multiblock.steam.LargeSteamMultiblockMachine
import com.gtocore.utils.register.MachineRegisterUtils
import com.gtohjs.machine.HyperdimensionalPatternResources
import com.gtohjs.util.ModLog
import net.minecraft.network.chat.Component
import net.minecraft.resources.ResourceLocation
import net.minecraft.world.level.block.Blocks

/** The supplied botanical structure using native large-steam processing. */
object LargeSteamPetalApothecaryRegistration {
    private const val PATTERN = "large_steam_petal_apothecary"
    @JvmField
    val MACHINE_ID: ResourceLocation = ResourceLocation.parse("gtocore:" + PATTERN)
    enum class State { NOT_STARTED, REGISTERING, REGISTERED, FAILED }
    @Volatile
    private var state = State.NOT_STARTED

    @Volatile
    private var definition: MultiblockMachineDefinition? = null

    @JvmStatic
    @Synchronized
    fun register() {
        if (state == State.REGISTERED || state == State.REGISTERING) return
        state = State.REGISTERING
        try {
            LargePetalApothecaryRecipeTypeRegistration.register()
            val existing = GTRegistries.MACHINES.get(MACHINE_ID)
            if (existing != null) {
                val multi = existing as? MultiblockMachineDefinition
                    ?: throw IllegalStateException("Existing machine is not a multiblock: " + MACHINE_ID)
                definition = multi
            } else {
                definition = MachineRegisterUtils.multiblock(PATTERN, "大型蒸汽花药台",
                                { holder -> LargeSteamMultiblockMachine(holder, GTValues.V[GTValues.LV].toInt()) })
                        .apply {
                            langValue("Large Steam Petal Apothecary")
                            nonYAxisRotation()
                            largeSteamRuleTooltips()
                            recipeTypes(LargePetalApothecaryRecipeTypeRegistration.definition())
                            steamOverclock(GTValues.LV)
                            tips(Component.translatable("gtohjs.machine.large_steam_petal_apothecary.recipes"),
                                    Component.translatable("gtohjs.machine.large_steam_petal_apothecary.parts"),
                                    Component.translatable("gtohjs.machine.large_steam_petal_apothecary.structure"))
                            block(GTBlocks.CASING_BRONZE_BRICKS)
                        }
                        .structure { machine ->
                            val symbols = Symbols.create()
                                .where('S', Predicates.controller(machine))
                                .wherePart('A', serviceCasing())
                                .where('L', Predicates.blocks(Blocks.LIME_STAINED_GLASS))
                                .where('P', Predicates.blocks(GTBlocks.CASING_BRONZE_PIPE.get()))
                                .where('G', Predicates.blocks(GTBlocks.CASING_BRONZE_GEARBOX.get()))
                                .where('B', Predicates.blocks(HyperdimensionalPatternResources.block(
                                        "gtceu:bronze_machine_casing")))
                                .where('.', Predicates.any())
                            Structure.root(HyperdimensionalPatternResources.piece(PATTERN)).symbols(symbols).build()
                        }
                        .workableCasingRenderer(
                                GTCEu.id("block/casings/solid/machine_casing_bronze_plated_bricks"),
                                GTCEu.id("block/multiblock/steam_oven"))
                        .register()
                        .also { it.setRenderXEIPreview(true) }
            }
            validate(false)
            state = State.REGISTERED
            ModLog.info("Registered {}; dimensions=9x7x7, native large steam, shared petal recipe type",
                    MACHINE_ID)
        } catch (error: Exception) {
            state = State.FAILED
            definition = null
            throw IllegalStateException("Large steam petal apothecary registration failed", error)
        }
    }

    private fun serviceCasing(): TraceabilityPredicate {
        return Predicates.blocks(GTBlocks.CASING_BRONZE_BRICKS.get())
                .or(Predicates.abilities(PartAbility.STEAM).setExactLimit(1).setPreviewCount(1))
                // One predicate per combined ability family gives a shared count across bus types.
                .or(Predicates.abilities(PartAbility.STEAM_IMPORT_ITEMS, GTOPartAbility.IMPORT_ITEMS)
                        .setMinGlobalLimited(1).setMaxGlobalLimited(5).setPreviewCount(5))
                .or(Predicates.abilities(PartAbility.STEAM_EXPORT_ITEMS, GTOPartAbility.EXPORT_ITEMS)
                        .setExactLimit(1).setPreviewCount(1))
                .or(Predicates.blocks(GTOMachines.STEAM_VENT_HATCH.get())
                        .setExactLimit(1).setPreviewCount(1))
    }

    private fun validate(buildPattern: Boolean) {
        val definition = definition
        val symbols = charArrayOf('A', 'L', 'P', 'G', 'B', 'S', '.')
        val counts = intArrayOf(126, 7, 20, 5, 2, 1, 280)
        for (i in symbols.indices) {
            if (HyperdimensionalPatternResources.countSymbol(PATTERN, symbols[i]) != counts[i]) {
                throw IllegalStateException("Steam petal pattern count differs: " + symbols[i])
            }
        }
        if (definition == null || GTRegistries.MACHINES.get(MACHINE_ID) !== definition ||
                definition.getRecipeTypes() == null || definition.getRecipeTypes().size != 1 ||
                definition.getRecipeTypes()[0] !== LargePetalApothecaryRecipeTypeRegistration.definition() ||
                !definition.hasStructure() ||
                definition.getRenderer() == null ||
                !definition.isRenderXEIPreview()) {
            throw IllegalStateException("Invalid large steam petal apothecary definition")
        }
        if (buildPattern && definition.getStructure() == null) {
            throw IllegalStateException("Large steam petal apothecary pattern could not be built")
        }
    }

    @JvmStatic
    @Synchronized
    fun validateLoaded() {
        if (state != State.REGISTERED || definition == null) {
            throw IllegalStateException("Large steam petal apothecary was not registered: " + state)
        }
        validate(true)
        ModLog.info("Validated loaded {}; patternBuilt=true", MACHINE_ID)
    }

    @JvmStatic
    fun state(): State = state
    @JvmStatic
    fun definition(): MultiblockMachineDefinition? = definition
}
