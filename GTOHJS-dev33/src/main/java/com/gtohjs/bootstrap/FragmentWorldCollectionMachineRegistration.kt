package com.gtohjs.bootstrap

import com.gregtechceu.gtceu.GTCEu
import com.gregtechceu.gtceu.api.GTValues
import com.gregtechceu.gtceu.api.machine.MachineDefinition
import com.gregtechceu.gtceu.api.machine.MultiblockMachineDefinition
import com.gregtechceu.gtceu.api.machine.SimpleTieredMachine
import com.gregtechceu.gtceu.api.machine.multiblock.PartAbility
import com.gregtechceu.gtceu.api.machine.multiblockpro.Piece
import com.gregtechceu.gtceu.api.machine.multiblockpro.Structure
import com.gregtechceu.gtceu.api.machine.multiblockpro.Symbols
import com.gregtechceu.gtceu.api.pattern.util.RelativeDirection
import com.gregtechceu.gtceu.api.pattern.Predicates
import com.gregtechceu.gtceu.api.recipe.modifier.RecipeModifier
import com.gregtechceu.gtceu.api.registry.GTRegistries
import com.gregtechceu.gtceu.common.data.GTBlocks
import com.gregtechceu.gtceu.common.data.machines.GTMachineUtils
import com.gtocore.utils.register.MachineRegisterUtils
import com.gtohjs.GTOHJS
import com.gtohjs.util.ModLog
import com.gtolib.api.machine.feature.multiblock.IParallelMachine
import com.gtolib.api.machine.multiblock.CustomParallelMultiblockMachine
import com.gtolib.api.recipe.GTORecipeModifiers
import net.minecraft.network.chat.Component
import net.minecraft.resources.ResourceLocation

/** Rebuilds GTL's fragment-world collector definitions through GTO's native builders. */
object FragmentWorldCollectionMachineRegistration {
    enum class State {
        NOT_STARTED,
        REGISTERING,
        REGISTERED,
        FAILED
    }

    @JvmField
    val SINGLE_MACHINE_ID: ResourceLocation =
            ResourceLocation.parse("gtocore:ulv_fragment_world_collection_machine")
    @JvmField
    val LARGE_MACHINE_ID: ResourceLocation =
            ResourceLocation.parse("gtocore:large_fragment_world_collection_machine")

    @Volatile
    private var state = State.NOT_STARTED

    @Volatile
    private var singleDefinition: MachineDefinition? = null
    @Volatile
    private var largeDefinition: MultiblockMachineDefinition? = null

    /** Called in the same early registration window as the stock GTO machines. */
    @JvmStatic
    @Synchronized
    fun register() {
        if (state == State.REGISTERED || state == State.REGISTERING) {
            return
        }

        state = State.REGISTERING
        try {
            FragmentWorldCollectionRecipeTypeRegistration.register()
            singleDefinition = registerSingle()
            largeDefinition = registerLarge()
            validate(false)
            state = State.REGISTERED
            ModLog.info("Registered fragment-world machines {} and {}; singleTank={}mB, " +
                            "largeCustomParallel=1..{}",
                    SINGLE_MACHINE_ID, LARGE_MACHINE_ID,
                    GTMachineUtils.largeTankSizeFunction.applyAsInt(GTValues.ULV),
                    IParallelMachine.MAX_PARALLEL)
        } catch (error: Exception) {
            state = State.FAILED
            singleDefinition = null
            largeDefinition = null
            ModLog.error("Fragment-world machine registration failed", error)
            if (error is RuntimeException) {
                throw error
            }
            throw IllegalStateException("Fragment-world machine registration failed", error)
        }
    }

    private fun registerSingle(): MachineDefinition {
        val existing = GTRegistries.MACHINES.get(SINGLE_MACHINE_ID)
        if (existing != null) {
            return existing
        }
        return MachineRegisterUtils.machine(
                        "ulv_fragment_world_collection_machine",
                        "碎片世界采集器",
                        { holder -> SimpleTieredMachine(
                                holder, GTValues.ULV, GTMachineUtils.largeTankSizeFunction) })
                .tier(GTValues.ULV)
                .langValue("Fragment World Collection Machine")
                .editableUI(SimpleTieredMachine.EDITABLE_UI_CREATOR.apply(
                        GTOHJS.id("fragment_world_collection"),
                        FragmentWorldCollectionRecipeTypeRegistration.definition()))
                .nonYAxisRotation()
                .recipeType(FragmentWorldCollectionRecipeTypeRegistration.definition())
                .recipeModifier(GTORecipeModifiers.UPGRADE_OVERCLOCK)
                .workableTieredHullRenderer(GTOHJS.id("block/machines/fragment_world_collection_machine"))
                .tips(Component.translatable("gtohjs.machine.fragment_world_collection.tooltip"))
                .register()
    }

    private fun registerLarge(): MultiblockMachineDefinition {
        val existing = GTRegistries.MACHINES.get(LARGE_MACHINE_ID)
        if (existing != null) {
            val multiblock = existing as? MultiblockMachineDefinition
                ?: throw IllegalStateException("Existing large collector is not a multiblock: " + existing)
            return multiblock
        }

        return MachineRegisterUtils.multiblock(
                        "large_fragment_world_collection_machine",
                        "大型碎片世界采集器",
                        CustomParallelMultiblockMachine.createParallel { IParallelMachine.MAX_PARALLEL })
                .apply {
                    langValue("Large Fragment World Collection Machine")
                    allRotation()
                    recipeTypes(FragmentWorldCollectionRecipeTypeRegistration.definition())
                    recipeModifiers(
                            RecipeModifier.multiplier(256.0, 0.25),
                            GTORecipeModifiers.PARALLEL)
                    specialParallelizableTooltips()
                    tips(Component.translatable("gtohjs.machine.hyperdimensional.parallel_limit",
                            IParallelMachine.MAX_PARALLEL))
                    tips(Component.translatable(
                            "gtohjs.machine.large_fragment_world_collection.energy_multiplier"))
                    tips(Component.translatable(
                            "gtohjs.machine.large_fragment_world_collection.duration_multiplier"))
                    tips(Component.translatable(
                            "gtohjs.machine.large_fragment_world_collection.custom_parallel_control"))
                    block(GTBlocks.CASING_TITANIUM_STABLE)
                }
                .structure { machine ->
                    val body = Piece.start(RelativeDirection.LEFT, RelativeDirection.UP, RelativeDirection.FRONT)
                        .aisle("AAA", "AXA", "XXX", "XXX", "XXX", "AXA", "AAA")
                        .aisle("AOA", "XXX", "XXX", "XXX", "XXX", "XXX", "AIA")
                        .aisle("AAA", "AXA", "XXX", "XSX", "XXX", "AXA", "AAA")
                        .build()
                    val symbols = Symbols.create()
                        .where('S', Predicates.controller(machine))
                        .wherePart('X', Predicates.blocks(GTBlocks.CASING_TITANIUM_STABLE.get())
                                .or(Predicates.abilities(PartAbility.INPUT_ENERGY)
                                        .setExactLimit(1)
                                        .setPreviewCount(1)))
                        .wherePart('I', Predicates.abilities(PartAbility.IMPORT_ITEMS)
                                .setPreviewCount(1))
                        .wherePart('O', Predicates.abilities(PartAbility.EXPORT_ITEMS)
                                .setPreviewCount(1))
                        .where('A', Predicates.any())
                    Structure.root(body).symbols(symbols).build()
                }
                .workableCasingRenderer(
                        GTCEu.id("block/casings/solid/machine_casing_stable_titanium"),
                        GTCEu.id("block/multiblock/gcym/large_extractor"))
                .register()
                .also { it.setRenderXEIPreview(true) }
    }

    private fun validate(buildPattern: Boolean) {
        val singleDefinition = singleDefinition ?: throw IllegalStateException("Fragment-world machine registry identity mismatch")
        val largeDefinition = largeDefinition ?: throw IllegalStateException("Fragment-world machine registry identity mismatch")
        if (GTRegistries.MACHINES.get(SINGLE_MACHINE_ID) !== singleDefinition ||
                GTRegistries.MACHINES.get(LARGE_MACHINE_ID) !== largeDefinition) {
            throw IllegalStateException("Fragment-world machine registry identity mismatch")
        }
        if (singleDefinition.getRecipeTypes() == null || singleDefinition.getRecipeTypes().size != 1 ||
                singleDefinition.getRecipeTypes()[0] !=
                        FragmentWorldCollectionRecipeTypeRegistration.definition()) {
            throw IllegalStateException("Unexpected single collector recipe type")
        }
        if (largeDefinition.getRecipeTypes() == null || largeDefinition.getRecipeTypes().size != 1 ||
                largeDefinition.getRecipeTypes()[0] !=
                        FragmentWorldCollectionRecipeTypeRegistration.definition()) {
            throw IllegalStateException("Unexpected large collector recipe type")
        }
        if (!largeDefinition.hasStructure() ||
                largeDefinition.getRenderer() == null) {
            throw IllegalStateException("Large collector pattern or renderer is missing")
        }
        if (buildPattern && largeDefinition.getStructure() == null) {
            throw IllegalStateException("Large collector pattern could not be built")
        }
        if (!largeDefinition.isRenderXEIPreview()) {
            throw IllegalStateException("Large collector previews are disabled")
        }
    }

    @JvmStatic
    @Synchronized
    fun validateLoaded() {
        if (state != State.REGISTERED || singleDefinition == null || largeDefinition == null) {
            throw IllegalStateException("Fragment-world machines were not registered; state=" + state)
        }
        validate(true)
        ModLog.info("Validated fragment-world machines and the native multiblock structure")
    }

    @JvmStatic
    fun state(): State = state

    @JvmStatic
    fun singleDefinition(): MachineDefinition? = singleDefinition

    @JvmStatic
    fun largeDefinition(): MultiblockMachineDefinition? = largeDefinition
}
