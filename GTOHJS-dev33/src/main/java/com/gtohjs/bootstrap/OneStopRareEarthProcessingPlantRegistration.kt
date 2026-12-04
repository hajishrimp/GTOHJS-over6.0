package com.gtohjs.bootstrap

import com.gregtechceu.gtceu.GTCEu
import com.gregtechceu.gtceu.api.machine.MultiblockMachineDefinition
import com.gregtechceu.gtceu.api.machine.multiblock.PartAbility
import com.gregtechceu.gtceu.api.machine.multiblockpro.Piece
import com.gregtechceu.gtceu.api.machine.multiblockpro.Structure
import com.gregtechceu.gtceu.api.machine.multiblockpro.Symbols
import com.gregtechceu.gtceu.api.pattern.Predicates
import com.gregtechceu.gtceu.api.pattern.util.RelativeDirection
import com.gregtechceu.gtceu.api.registry.GTRegistries
import com.gregtechceu.gtceu.common.data.GTBlocks
import com.gregtechceu.gtceu.common.data.GTMaterials
import com.gtocore.api.pattern.GTOPredicates
import com.gtocore.utils.register.MachineRegisterUtils
import com.gtohjs.util.ModLog
import com.gtolib.api.machine.multiblock.ElectricMultiblockMachine
import net.minecraft.resources.ResourceLocation

/** Registers the multiblock reconstructed from YIZHANSHI.litematic. */
object OneStopRareEarthProcessingPlantRegistration {
    enum class State {
        NOT_STARTED,
        REGISTERING,
        REGISTERED,
        FAILED
    }

    @JvmField
    val MACHINE_ID: ResourceLocation =
            ResourceLocation.parse("gtocore:one_stop_rare_earth_processing_plant")

    @Volatile
    private var state = State.NOT_STARTED

    @Volatile
    private var definition: MultiblockMachineDefinition? = null

    /** Called in the same GTO machine-registration window as the stock isostatic press. */
    @JvmStatic
    @Synchronized
    fun register() {
        if (state == State.REGISTERED || state == State.REGISTERING) {
            return
        }

        state = State.REGISTERING
        try {
            OneStopRareEarthRecipeTypeRegistration.register()
            val existing = GTRegistries.MACHINES.get(MACHINE_ID)
            val created = if (existing != null) {
                val multiblock = existing as? MultiblockMachineDefinition
                    ?: throw IllegalStateException("Existing machine is not a multiblock: " + existing)
                multiblock
            } else {
                MachineRegisterUtils.multiblock(
                                "one_stop_rare_earth_processing_plant",
                                "一站式稀土处理厂",
                                ::ElectricMultiblockMachine)
                        .apply {
                            langValue("One-Stop Rare Earth Processing Plant")
                            nonYAxisRotation()
                            parallelizableTooltips()
                            recipeTypes(OneStopRareEarthRecipeTypeRegistration.definition())
                            parallelizableOverclock()
                            block(GTBlocks.CASING_TITANIUM_STABLE)
                        }
                        .structure { machine ->
                            val body = Piece.start(RelativeDirection.LEFT, RelativeDirection.DOWN, RelativeDirection.FRONT)
                                .aisle("       ", "       ", "       ", "       ", "  AAA  ",
                                        " AAAAA ", " AAAAA ", " AAAAA ", "  AAA  ", "       ")
                                .aisle(" E   E ", " E   E ", " EEEEE ", " EAAAE ", " ABABA ",
                                        "ADDDDDA", "ADDDDDA", "ADDDDDA", " ABABA ", " AAAAA ")
                                .aisle("       ", "       ", " E   E ", " AAAAA ", "AB   BA",
                                        "ADCCCDA", "ADCCCDA", "ADCCCDA", "AB   BA", " AAAAA ")
                                .aisle("       ", "       ", " E   E ", " AAAAA ", "AA   AA",
                                        "ADCFCDA", "ADCFCDA", "ADCFCDA", "AA   AA", " AAAAA ")
                                .aisle("       ", "       ", " E   E ", " AAAAA ", "AB   BA",
                                        "ADCCCDA", "ADCCCDA", "ADCCCDA", "AB   BA", " AAAAA ")
                                .aisle(" E   E ", " E   E ", " EEEEE ", " EAAAE ", " ABABA ",
                                        "ADDDDDA", "ADDDDDA", "ADDDDDA", " ABABA ", " AAAAA ")
                                .aisle("       ", "       ", "       ", "       ", "  AAA  ",
                                        " AAAAA ", " AAAAA ", " AAAAA ", "  AAA  ", "       ")
                                .aisle("       ", "       ", "       ", "       ", "       ",
                                        "  AAA  ", "  ASA  ", "  AAA  ", "       ", "       ")
                                .build()
                            val symbols = Symbols.create()
                                .wherePart('A', Predicates.blocks(GTBlocks.CASING_TITANIUM_STABLE.get())
                                        .or(GTOPredicates.autoAccelerateAbilities(*machine.getRecipeTypes()))
                                        .or(Predicates.abilities(PartAbility.PARALLEL_HATCH)
                                                .setMaxGlobalLimited(1))
                                        .or(Predicates.abilities(PartAbility.MAINTENANCE)
                                                .setExactLimit(1)))
                                .where('B', GTOPredicates.frame(GTMaterials.TungstenSteel))
                                .where('C', Predicates.blocks(GTBlocks.CASING_TITANIUM_PIPE.get()))
                                .where('D', Predicates.blocks(GTBlocks.CASING_TUNGSTENSTEEL_GEARBOX.get()))
                                .where('E', GTOPredicates.frame(GTMaterials.Titanium))
                                .where('F', Predicates.blocks(GTBlocks.CASING_TUNGSTENSTEEL_PIPE.get()))
                                .where('S', Predicates.controller(machine))
                                .where(' ', Predicates.any())
                            Structure.root(body).symbols(symbols).build()
                        }
                        .workableCasingRenderer(
                                GTCEu.id("block/casings/solid/machine_casing_stable_titanium"),
                                GTCEu.id("block/multiblock/gcym/large_material_press"))
                        .register()
                        .also { it.setRenderXEIPreview(true) }
            }
            definition = created

            val registered = GTRegistries.MACHINES.get(MACHINE_ID)
            if (registered !== created) {
                throw IllegalStateException("GT registry entry does not match the registered definition")
            }
            validate(created, false)
            state = State.REGISTERED
            ModLog.info("Registered {}; structure=8x10x7, controller=(7,3,3), recipeType={}, " +
                            "isostaticPressAbilities=true, structure={}, renderXEIPreview={}",
                    MACHINE_ID, OneStopRareEarthRecipeTypeRegistration.definition(),
                    created.hasStructure(), created.isRenderXEIPreview())
        } catch (error: Exception) {
            state = State.FAILED
            definition = null
            ModLog.error("One-stop rare-earth processing plant registration failed", error)
            if (error is RuntimeException) {
                throw error
            }
            throw IllegalStateException("One-stop rare-earth processing plant registration failed", error)
        }
    }

    private fun validate(candidate: MultiblockMachineDefinition?, buildPattern: Boolean) {
        if (candidate == null || candidate.getRecipeTypes() == null ||
                candidate.getRecipeTypes().size != 1 ||
                candidate.getRecipeTypes()[0] !== OneStopRareEarthRecipeTypeRegistration.definition()) {
            throw IllegalStateException("Unexpected rare-earth processing recipe type")
        }
        if (!candidate.hasStructure()) {
            throw IllegalStateException("Rare-earth processing pattern supplier was not created")
        }
        if (buildPattern && candidate.getStructure() == null) {
            throw IllegalStateException("Rare-earth processing pattern could not be built")
        }
        if (candidate.getRenderer() == null) {
            throw IllegalStateException("Rare-earth processing renderer was not created")
        }
        if (!candidate.isRenderXEIPreview()) {
            throw IllegalStateException("Rare-earth processing machine previews are disabled")
        }
    }

    @JvmStatic
    @Synchronized
    fun validateLoaded() {
        val definition = definition
        if (state != State.REGISTERED || definition == null) {
            throw IllegalStateException("Rare-earth processing plant was not registered; state=" + state)
        }
        try {
            validate(definition, true)
            ModLog.info("Validated loaded {}; native structure=8x10x7", MACHINE_ID)
        } catch (error: Exception) {
            state = State.FAILED
            ModLog.error("Loaded rare-earth processing plant validation failed", error)
            if (error is RuntimeException) {
                throw error
            }
            throw IllegalStateException("Loaded rare-earth processing plant validation failed", error)
        }
    }

    @JvmStatic
    fun state(): State = state

    @JvmStatic
    fun definition(): MultiblockMachineDefinition? = definition
}
