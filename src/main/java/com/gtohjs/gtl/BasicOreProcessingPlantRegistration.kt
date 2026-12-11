package com.gtohjs.gtl

import com.gregtechceu.gtceu.GTCEu
import com.gregtechceu.gtceu.api.machine.MultiblockMachineDefinition
import com.gregtechceu.gtceu.api.machine.multiblock.PartAbility
import com.gregtechceu.gtceu.api.machine.multiblockpro.Structure
import com.gregtechceu.gtceu.api.machine.multiblockpro.Symbols
import com.gregtechceu.gtceu.api.pattern.Predicates
import com.gregtechceu.gtceu.api.pattern.TraceabilityPredicate
import com.gregtechceu.gtceu.api.registry.GTRegistries
import com.gregtechceu.gtceu.common.data.GTBlocks
import com.gtocore.api.machine.part.GTOPartAbility
import com.gtocore.common.data.GTORecipeTypes
import com.gtocore.utils.register.MachineRegisterUtils
import com.gtolib.api.machine.MultiblockDefinition
import com.gtohjs.machine.BasicOreProcessingPlantMachine
import com.gtohjs.machine.HyperdimensionalPatternResources
import com.gtohjs.util.ModLog
import net.minecraft.network.chat.Component
import net.minecraft.resources.ResourceLocation
import net.minecraft.world.level.block.Blocks

/** Exact EnhancedCore ore-plant geometry, adapted to the confirmed steam contract. */
object BasicOreProcessingPlantRegistration {
    private const val PATTERN = "basic_ore_processing_plant"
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
            val existing = GTRegistries.MACHINES.get(MACHINE_ID)
            if (existing != null) {
                val multi = existing as? MultiblockMachineDefinition
                    ?: throw IllegalStateException("Existing ore plant is not a multiblock: " + MACHINE_ID)
                definition = multi
            } else {
                definition = MachineRegisterUtils.multiblock(PATTERN, "基础矿石处理厂",
                                ::BasicOreProcessingPlantMachine)
                        .apply {
                            langValue("Basic Ore Processing Plant")
                            nonYAxisRotation()
                            recipeTypes(GTORecipeTypes.INTEGRATED_ORE_PROCESSOR)
                            // A machine item has no installed hatch. Do not hide native ore
                            // recipes behind a fixed XEI tier; runtime checks the real hatch.
                            maxTier(-1)
                            tips(Component.translatable("gtohjs.machine.basic_ore_processing_plant.operation"),
                                    Component.translatable("gtohjs.machine.basic_ore_processing_plant.voltage"),
                                    Component.translatable("gtohjs.machine.basic_ore_processing_plant.steam"),
                                    Component.translatable("gtohjs.machine.basic_ore_processing_plant.fluids"))
                            block(GTBlocks.CASING_BRONZE_BRICKS)
                        }
                        .structure { machine ->
                            val service = serviceCasing()
                            val symbols = Symbols.create()
                                    .where('C', Predicates.controller(machine))
                                    .wherePart('B', service)
                                    .wherePart('X', service)
                                    .where('A', Predicates.blocks(
                                            HyperdimensionalPatternResources.block("gtceu:bronze_frame")))
                                    .where('D', Predicates.blocks(GTBlocks.CASING_BRONZE_GEARBOX.get()))
                                    .where('P', Predicates.blocks(GTBlocks.CASING_BRONZE_PIPE.get()))
                                    .where('E', Predicates.blocks(Blocks.WATER))
                                    .where(' ', Predicates.any())
                            Structure.root(HyperdimensionalPatternResources.piece(PATTERN)).symbols(symbols).build()
                        }
                        .workableCasingRenderer(
                                GTCEu.id("block/casings/solid/machine_casing_bronze_plated_bricks"),
                                GTCEu.id("block/multiblock/steam_grinder"))
                        .register()
                        .also { it.setRenderXEIPreview(true) }
            }
            validate(false)
            state = State.REGISTERED
            ModLog.info("Registered {}; dimensions=7x6x12, steam=true, maxParallel=2000", MACHINE_ID)
        } catch (error: Exception) {
            state = State.FAILED
            definition = null
            ModLog.error("Basic ore processing plant registration failed", error)
        }
    }

    private fun serviceCasing(): TraceabilityPredicate {
        return Predicates.blocks(GTBlocks.CASING_BRONZE_BRICKS.get())
                .or(Predicates.abilities(PartAbility.STEAM).setExactLimit(1).setPreviewCount(1))
                .or(Predicates.abilities(PartAbility.STEAM_IMPORT_ITEMS, GTOPartAbility.IMPORT_ITEMS)
                        .setMinGlobalLimited(1).setPreviewCount(1))
                .or(Predicates.abilities(PartAbility.STEAM_EXPORT_ITEMS, GTOPartAbility.EXPORT_ITEMS)
                        .setMinGlobalLimited(1).setPreviewCount(1))
                .or(Predicates.abilities(GTOPartAbility.STEAM_IMPORT_FLUIDS, GTOPartAbility.IMPORT_FLUIDS)
                        .setPreviewCount(1))
                .or(Predicates.abilities(GTOPartAbility.STEAM_EXPORT_FLUIDS, GTOPartAbility.EXPORT_FLUIDS))
    }

    private fun validate(buildPattern: Boolean) {
        val definition = definition
        val symbols = charArrayOf('B', 'X', 'A', 'D', 'P', 'E', 'C', ' ')
        val counts = intArrayOf(185, 5, 42, 50, 20, 32, 1, 169)
        for (i in symbols.indices) {
            if (HyperdimensionalPatternResources.countSymbol(PATTERN, symbols[i]) != counts[i]) {
                throw IllegalStateException("Ore plant pattern symbol count differs: " + symbols[i])
            }
        }
        if (GTRegistries.MACHINES.get(MACHINE_ID) !== definition ||
                definition !is MultiblockDefinition ||
                definition.maxTier != -1 ||
                definition.getRecipeTypes().size != 1 ||
                definition.getRecipeTypes()[0] !== GTORecipeTypes.INTEGRATED_ORE_PROCESSOR ||
                !definition.hasStructure() ||
                definition.getRenderer() == null ||
                !definition.isRenderXEIPreview()) {
            throw IllegalStateException("Invalid basic ore processing plant definition")
        }
        if (buildPattern && definition.getStructure() == null) {
            throw IllegalStateException("Basic ore processing plant pattern could not be built")
        }
    }

    @JvmStatic
    @Synchronized
    fun validateLoaded() {
        if (state != State.REGISTERED || definition == null) {
            throw IllegalStateException("Basic ore processing plant was not registered: " + state)
        }
        validate(true)
        ModLog.info("Validated loaded {}; patternBuilt=true, recipeType={}",
                MACHINE_ID, GTORecipeTypes.INTEGRATED_ORE_PROCESSOR)
    }
}
