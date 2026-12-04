package com.gtohjs.bootstrap

import com.gregtechceu.gtceu.GTCEu
import com.gregtechceu.gtceu.api.machine.MultiblockMachineDefinition
import com.gregtechceu.gtceu.api.machine.multiblock.PartAbility
import com.gregtechceu.gtceu.api.machine.multiblockpro.Piece
import com.gregtechceu.gtceu.api.machine.multiblockpro.Structure
import com.gregtechceu.gtceu.api.machine.multiblockpro.Symbols
import com.gregtechceu.gtceu.api.pattern.util.RelativeDirection
import com.gregtechceu.gtceu.api.pattern.Predicates
import com.gregtechceu.gtceu.api.pattern.TraceabilityPredicate
import com.gregtechceu.gtceu.api.registry.GTRegistries
import com.gregtechceu.gtceu.common.data.GTBlocks
import com.gregtechceu.gtceu.common.data.GTRecipeTypes
import com.gtocore.client.renderer.machine.ArrayMachineRenderer
import com.gtocore.common.data.GTOBlocks
import com.gtocore.common.data.GTOMachines
import com.gtocore.utils.register.MachineRegisterUtils
import com.gtohjs.machine.SteamBoilerArrayMachine
import com.gtohjs.util.ModLog
import net.minecraft.network.chat.Component
import net.minecraft.resources.ResourceLocation
import net.minecraft.world.level.block.Blocks
import net.minecraft.world.level.block.Block
import net.minecraft.world.phys.shapes.Shapes

import java.util.Arrays

/** Registers the sixty-four-boiler array with high-pressure and solar boiler support. */
object AdvancedSteamArrayRegistration {
    @JvmField
    val MACHINE_ID: ResourceLocation = ResourceLocation.parse("gtocore:advanced_steam_array")
    const val STORAGE_LIMIT = 64

    private var definition: MultiblockMachineDefinition? = null

    @JvmStatic
    @Synchronized
    fun register() {
        if (definition != null) {
            return
        }
        try {
            val existing = GTRegistries.MACHINES.get(MACHINE_ID)
            if (existing != null) {
                val multiblock = existing as? MultiblockMachineDefinition
                    ?: throw IllegalStateException("Existing machine is not a multiblock: " + MACHINE_ID)
                definition = multiblock
                validate(multiblock, false)
                return
            }

            val created = MachineRegisterUtils.multiblock(
                            "advanced_steam_array",
                            "进阶蒸汽阵列",
                            { holder -> SteamBoilerArrayMachine(holder, STORAGE_LIMIT, true) })
                    .apply {
                        langValue("Advanced Steam Array")
                        nonYAxisRotation()
                        recipeTypes(GTRecipeTypes.DUMMY_RECIPES)
                        tips(Component.translatable("gtohjs.machine.advanced_steam_array.limit", STORAGE_LIMIT))
                        tips(Component.translatable("gtohjs.machine.steam_array.output_bonus"))
                        tips(Component.translatable("gtohjs.machine.advanced_steam_array.allowed_boilers"))
                        tips(Component.translatable("gtohjs.machine.advanced_steam_array.solar_condition"))
                        block(GTBlocks.FIREBOX_STEEL)
                        blockProp { properties ->
                            properties.noOcclusion()
                                .isViewBlocking { _, _, _ -> false }
                        }
                        shape(Shapes.box(0.001, 0.001, 0.001, 0.999, 0.999, 0.999))
                    }
                    .structure { machine ->
                        val body = Piece.start(RelativeDirection.LEFT, RelativeDirection.UP, RelativeDirection.FRONT)
                            .aisle("FFF", "GGG", "HHH")
                            .aisle("FFF", "G#G", "HPH")
                            .aisle("FSF", "GGG", "HHH")
                            .build()
                        val symbols = Symbols.create()
                            .where('S', Predicates.controller(machine))
                            .where('F', Predicates.blocks(GTBlocks.FIREBOX_STEEL.get()))
                            .where('G', Predicates.blocks(Blocks.TINTED_GLASS))
                            .wherePart('H', Predicates.blocks(GTBlocks.CASING_STEEL_SOLID.get())
                                    .or(abilitiesWithoutHeatHatches(PartAbility.IMPORT_FLUIDS)
                                            .setMinGlobalLimited(1))
                                    .or(abilitiesWithoutHeatHatches(PartAbility.EXPORT_FLUIDS)
                                            .setMinGlobalLimited(1))
                                    .or(abilitiesWithoutHeatHatches(
                                            PartAbility.IMPORT_ITEMS,
                                            PartAbility.EXPORT_ITEMS)))
                            .where('P', Predicates.blocks(GTOBlocks.SOLAR_HEAT_COLLECTOR_PIPE_CASING.get()))
                            .where('#', Predicates.air())
                        Structure.root(body).symbols(symbols).build()
                    }
                    .renderer {
                        ArrayMachineRenderer(
                            GTCEu.id("block/casings/solid/machine_casing_solid_steel"),
                            GTCEu.id("block/multiblock/generator/large_steel_boiler"))
                    }
                    .register()
            definition = created

            if (GTRegistries.MACHINES.get(MACHINE_ID) !== created) {
                throw IllegalStateException("GT registry entry does not match: " + MACHINE_ID)
            }
            validate(created, false)
            ModLog.info("Registered {}; storageLimit={}, pattern=3x3x3, solarBoilers=true",
                    MACHINE_ID, STORAGE_LIMIT)
        } catch (error: Exception) {
            definition = null
            ModLog.error("Advanced steam array registration failed", error)
        }
    }

    private fun validate(candidate: MultiblockMachineDefinition, buildPattern: Boolean) {
        if (candidate.getRecipeTypes() == null || candidate.getRecipeTypes().size != 1 ||
                candidate.getRecipeTypes()[0] !== GTRecipeTypes.DUMMY_RECIPES) {
            throw IllegalStateException("Unexpected advanced steam array recipe type")
        }
        if (!candidate.hasStructure()) {
            throw IllegalStateException("Advanced steam array pattern supplier was not created")
        }
        if (buildPattern && candidate.getStructure() == null) {
            throw IllegalStateException("Advanced steam array pattern could not be built")
        }
        if (GTCEu.isClientSide() && candidate.getRenderer() !is ArrayMachineRenderer) {
            throw IllegalStateException("Advanced steam array renderer is not ArrayMachineRenderer")
        }
    }

    private fun abilitiesWithoutHeatHatches(vararg abilities: PartAbility): TraceabilityPredicate {
        val heatHatch = GTOMachines.HEAT_HATCH.get()
        val advancedHeatHatch = GTOMachines.ADVANCED_HEAT_HATCH.get()
        val candidates = Arrays.stream(abilities)
                .flatMap { ability -> ability.getAllBlocks().stream() }
                .filter { block -> block !== heatHatch && block !== advancedHeatHatch }
                .distinct()
                .toArray { arrayOfNulls<Block>(it) }
        if (candidates.size == 0) {
            throw IllegalStateException("No valid hatch candidates remain for " +
                    Arrays.toString(abilities))
        }
        return Predicates.blocks(*candidates)
    }

    @JvmStatic
    @Synchronized
    fun validateLoaded() {
        val definition = definition
        if (definition == null) {
            throw IllegalStateException("Advanced steam array was not registered")
        }
        validate(definition, true)
        ModLog.info("Validated loaded {}; patternBuilt=true", MACHINE_ID)
    }

    @JvmStatic
    fun definition(): MultiblockMachineDefinition? = definition
}
