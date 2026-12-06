package com.gtohjs.bootstrap

import com.gregtechceu.gtceu.GTCEu
import com.gregtechceu.gtceu.api.machine.MultiblockMachineDefinition
import com.gregtechceu.gtceu.api.machine.multiblock.PartAbility
import com.gregtechceu.gtceu.api.machine.multiblockpro.Piece
import com.gregtechceu.gtceu.api.machine.multiblockpro.Structure
import com.gregtechceu.gtceu.api.machine.multiblockpro.Symbols
import com.gregtechceu.gtceu.api.pattern.util.RelativeDirection
import com.gregtechceu.gtceu.api.pattern.Predicates
import com.gregtechceu.gtceu.api.registry.GTRegistries
import com.gregtechceu.gtceu.api.tooltip.StatKind
import com.gregtechceu.gtceu.api.tooltip.Tips
import com.gregtechceu.gtceu.common.data.GTBlocks
import com.gregtechceu.gtceu.common.data.GTMachines
import com.gregtechceu.gtceu.common.data.GTRecipeTypes
import com.gtocore.client.renderer.machine.ArrayMachineRenderer
import com.gtocore.common.machine.multiblock.generator.GeneratorArrayMachine
import com.gtocore.utils.register.MachineRegisterUtils
import com.gtohjs.machine.AdvancedGeneratorArraySupport
import com.gtohjs.util.ModLog
import com.gtolib.api.lang.GTOAttributes
import net.minecraft.network.chat.Component
import net.minecraft.resources.ResourceLocation
import net.minecraft.world.phys.shapes.Shapes

/** Registers a generator array whose internal generator stack is fixed at sixteen machines. */
object AdvancedGeneratorArrayRegistration {
    enum class State {
        NOT_STARTED,
        REGISTERING,
        REGISTERED,
        FAILED
    }

    @JvmField
    val MACHINE_ID: ResourceLocation =
            ResourceLocation.parse("gtocore:advanced_generator_array")

    @Volatile
    private var state = State.NOT_STARTED

    @Volatile
    private var definition: MultiblockMachineDefinition? = null

    /** Called in the same GTO machine-registration window as the stock generator array. */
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
                            "advanced_generator_array",
                            "进阶发电阵列",
                            ::GeneratorArrayMachine)
                    .apply {
                        langValue("Advanced Generator Array")
                        nonYAxisRotation()
                        recipeTypes(GTRecipeTypes.DUMMY_RECIPES)
                        generator()
                        tips(Component.translatable(
                                "gtohjs.machine.advanced_generator_array.generation_multiplier"))
                        tips(Component.translatable(
                                "gtohjs.machine.advanced_generator_array.wireless_loss"))
                        tips(Component.translatable(
                                "gtohjs.machine.advanced_generator_array.lossless_bank"))
                        tips(Component.translatable(
                                "gtohjs.machine.advanced_generator_array.limit",
                                AdvancedGeneratorArraySupport.INTERNAL_GENERATOR_LIMIT))
                        attribute(GTOAttributes.ORDER_RECIPE_TYPES, Tips.stat(StatKind.RECIPE_TYPE,
                                Component.empty().append(Component.translatable("gtceu.steam_turbine"))
                                        .append(", ").append(Component.translatable("gtceu.combustion_generator"))
                                        .append(", ").append(Component.translatable("gtceu.gas_turbine"))
                                        .append(", ").append(Component.translatable("gtceu.semi_fluid_generator"))
                                        .append(", ").append(Component.translatable("gtceu.rocket_engine"))
                                        .append(", ").append(Component.translatable("gtceu.naquadah_reactor"))))
                        block(GTBlocks.CASING_STEEL_SOLID)
                        blockProp { properties ->
                            properties.noOcclusion()
                                .isViewBlocking { _, _, _ -> false }
                        }
                        shape(Shapes.box(0.001, 0.001, 0.001, 0.999, 0.999, 0.999))
                    }
                    .structure { machine ->
                        val body = Piece.start(RelativeDirection.LEFT, RelativeDirection.UP, RelativeDirection.FRONT)
                            .aisle("XXX", "CCC", "XXX")
                            .aisle("XXX", "C#C", "XXX")
                            .aisle("XSX", "CCC", "XXX")
                            .build()
                        val symbols = Symbols.create()
                            .where('S', Predicates.controller(machine))
                            .wherePart('X', Predicates.blocks(GTBlocks.CASING_STEEL_SOLID.get())
                                    .or(Predicates.blocks(GTMachines.CONTROL_HATCH.get())
                                            .setMaxGlobalLimited(1)
                                            .setPreviewCount(0))
                                    .or(Predicates.abilities(PartAbility.IMPORT_FLUIDS)
                                            .setMaxGlobalLimited(4))
                                    .or(Predicates.abilities(PartAbility.OUTPUT_ENERGY)
                                            .setMaxGlobalLimited(1))
                                    .or(Predicates.abilities(PartAbility.MAINTENANCE)
                                            .setExactLimit(1)))
                            .where('C', Predicates.blocks(GTBlocks.CASING_TEMPERED_GLASS.get()))
                            .where('#', Predicates.air())
                        Structure.root(body).symbols(symbols).build()
                    }
                    .renderer {
                        ArrayMachineRenderer(
                            GTCEu.id("block/casings/solid/machine_casing_solid_steel"),
                            GTCEu.id("block/multiblock/processing_array"))
                    }
                    .register()
            definition = created

            if (GTRegistries.MACHINES.get(MACHINE_ID) !== created) {
                throw IllegalStateException("GT registry entry does not match: " + MACHINE_ID)
            }
            validate(created, false)
            state = State.REGISTERED
            ModLog.info("Registered {}; internalGeneratorLimit={}, generationMultiplier={}, extraWirelessLoss={}, pattern=3x3x3, renderer={}",
                    MACHINE_ID, AdvancedGeneratorArraySupport.INTERNAL_GENERATOR_LIMIT,
                    AdvancedGeneratorArraySupport.GENERATION_MULTIPLIER,
                    AdvancedGeneratorArraySupport.EXTRA_WIRELESS_LOSS,
                    created.getRenderer())
        } catch (error: Exception) {
            state = State.FAILED
            definition = null
            ModLog.error("Advanced generator array registration failed", error)
        }
    }

    private fun validate(candidate: MultiblockMachineDefinition, buildPattern: Boolean) {
        if (candidate.getRecipeTypes() == null || candidate.getRecipeTypes().size != 1 ||
                candidate.getRecipeTypes()[0] !== GTRecipeTypes.DUMMY_RECIPES) {
            throw IllegalStateException("Unexpected advanced generator array recipe type")
        }
        if (!candidate.hasStructure()) {
            throw IllegalStateException("Advanced generator array pattern supplier was not created")
        }
        if (buildPattern && candidate.getStructure() == null) {
            throw IllegalStateException("Advanced generator array pattern could not be built")
        }
        if (GTCEu.isClientSide() && candidate.getRenderer() !is ArrayMachineRenderer) {
            throw IllegalStateException("Advanced generator array renderer does not match the stock array")
        }
    }

    @JvmStatic
    @Synchronized
    fun validateLoaded() {
        val definition = definition
        if (state != State.REGISTERED || definition == null) {
            throw IllegalStateException("Advanced generator array was not registered; state=" + state)
        }
        try {
            validate(definition, true)
            ModLog.info("Validated loaded {}; patternBuilt=true, internalGeneratorLimit={}, generationMultiplier={}, extraWirelessLoss={}",
                    MACHINE_ID, AdvancedGeneratorArraySupport.INTERNAL_GENERATOR_LIMIT,
                    AdvancedGeneratorArraySupport.GENERATION_MULTIPLIER,
                    AdvancedGeneratorArraySupport.EXTRA_WIRELESS_LOSS)
        } catch (error: Exception) {
            state = State.FAILED
            ModLog.error("Loaded advanced generator array validation failed", error)
            if (error is RuntimeException) {
                throw error
            }
            throw IllegalStateException("Loaded advanced generator array validation failed", error)
        }
    }

    @JvmStatic
    fun state(): State = state

    @JvmStatic
    fun definition(): MultiblockMachineDefinition? = definition
}
