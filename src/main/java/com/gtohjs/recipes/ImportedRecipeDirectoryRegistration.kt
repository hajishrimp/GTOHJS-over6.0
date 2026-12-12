package com.gtohjs.recipes

import com.gregtechceu.gtceu.api.data.chemical.ChemicalHelper
import com.gregtechceu.gtceu.api.data.chemical.material.Material
import com.gregtechceu.gtceu.api.data.tag.TagPrefix
import com.gregtechceu.gtceu.api.machine.MachineDefinition
import com.gregtechceu.gtceu.api.recipe.GTRecipeDefinition
import com.gregtechceu.gtceu.api.recipe.content.ContentList
import com.gregtechceu.gtceu.api.recipe.content.KeyIngredient
import com.gregtechceu.gtceu.common.data.GTItems
import com.gregtechceu.gtceu.common.data.GTMaterials
import com.gregtechceu.gtceu.data.recipe.CustomTags
import com.gtocore.api.data.tag.GTOTagPrefix
import com.gtocore.common.data.GTOMaterials
import com.gtocore.common.data.GTORecipeTypes
import com.gtocore.common.data.machines.GCYMMachines
import com.gtocore.common.data.machines.MultiBlockA
import com.gtohjs.api.RecipeSourceSupport
import com.gtohjs.GTOHJS
import com.gtohjs.util.ModLog.error
import com.gtohjs.util.ModLog.errorf
import com.gtohjs.util.ModLog.info
import com.gtolib.api.recipe.RecipeBuilder
import com.gtolib.api.recipe.RecipeType
import net.minecraft.resources.ResourceLocation
import net.minecraft.tags.TagKey
import net.minecraft.world.item.Item
import net.minecraft.world.item.Items
import net.minecraftforge.registries.ForgeRegistries
import java.util.*
import java.util.function.Supplier
import kotlin.concurrent.Volatile

/** Imports the current recipe-editor drafts inside GTO's native recipe-building window. */
object ImportedRecipeDirectoryRegistration {
    @JvmField
    val LARGE_PETAL_APOTHECARY_RAW_ID: ResourceLocation = GTOHJS.id("large_petal_apothecary")
    @JvmField
    val HYPERDIMENSIONAL_CHEMICAL_FACTORY_RAW_ID: ResourceLocation = GTOHJS.id("hyperdimensional_chemical_factory")
    @JvmField
    val HYPERDIMENSIONAL_SMELTER_RAW_ID: ResourceLocation = GTOHJS.id("hyperdimensional_smelter")

    private val DUMMY_RECIPE_ID = ResourceLocation.parse("gtceu:default")
    private val SPECS: List<RecipeSpec> = java.util.List.of<RecipeSpec>(
        ImportedRecipeDirectoryRegistration.RecipeSpec(
            LARGE_PETAL_APOTHECARY_RAW_ID,
            GTORecipeTypes.ASSEMBLER_RECIPES,
            java.util.List.of<ItemSpec>(
                material(TagPrefix.frameGt, Supplier { GTOMaterials.Livingsteel }, 2),
                material(TagPrefix.block, Supplier { GTOMaterials.Livingrock }, 8),
                item("botania:apothecary_default", 1),
                material(TagPrefix.ingot, Supplier { GTOMaterials.Manasteel }, 4),
                material(TagPrefix.gem, Supplier { GTOMaterials.ManaDiamond }, 8),
                material(TagPrefix.plate, Supplier { GTOMaterials.InfusedGold }, 2),
                item("botania:fluix_mana_pool", 1),
                material(TagPrefix.ingot, Supplier { GTOMaterials.OriginalBronze }, 4)
            ),
            java.util.List.of<ItemSpec>(item("gtocore:large_petal_apothecary", 1)),
            mutableListOf<FluidSpec>(),
            7L,
            400
        ),
        RecipeSpec(
            HYPERDIMENSIONAL_CHEMICAL_FACTORY_RAW_ID,
            GTORecipeTypes.ASSEMBLY_LINE_RECIPES,
            java.util.List.of<ItemSpec>(
                machine(Supplier { MultiBlockA.CHEMICAL_PLANT }, 64),
                material(TagPrefix.foil, Supplier { GTMaterials.Polytetrafluoroethylene }, 64),
                tag(CustomTags.ZPM_CIRCUITS, 16),
                item(Supplier { GTItems.ELECTRIC_MOTOR_ZPM.get() }, 64),
                item(Supplier { GTItems.FIELD_GENERATOR_LuV.get() }, 32),
                material(TagPrefix.rod, Supplier { GTMaterials.Polytetrafluoroethylene }, 64),
                material(TagPrefix.plateDouble, Supplier { GTMaterials.Naquadria }, 32),
                material(TagPrefix.pipeNonupleFluid, Supplier { GTMaterials.Polytetrafluoroethylene }, 64),
                material(TagPrefix.plateDouble, Supplier { GTMaterials.WatertightSteel }, 32)
            ),
            java.util.List.of<ItemSpec>(item("gtocore:hyperdimensional_chemical_factory", 1)),
            java.util.List.of<FluidSpec>(
                fluid(Supplier { GTMaterials.SolderingAlloy }, 5760),
                fluid(Supplier { GTMaterials.Polytetrafluoroethylene }, 11520)
            ),
            122880L,
            1000
        ),
        RecipeSpec(
            HYPERDIMENSIONAL_SMELTER_RAW_ID,
            GTORecipeTypes.ASSEMBLY_LINE_RECIPES,
            java.util.List.of<ItemSpec>(
                material(TagPrefix.frameGt, Supplier { GTMaterials.Naquadah }, 64),
                machine(Supplier { GCYMMachines.MEGA_BLAST_FURNACE }, 64),
                machine(Supplier { GCYMMachines.MEGA_ALLOY_BLAST_SMELTER }, 64),
                item(Supplier { GTItems.FIELD_GENERATOR_ZPM.get() }, 64),
                item(Supplier { GTItems.FLUID_REGULATOR_LuV.get() }, 64),
                tag(CustomTags.ZPM_CIRCUITS, 64),
                material(
                    TagPrefix.wireGtHex,
                    Supplier { GTMaterials.EnrichedNaquadahTriniumEuropiumDuranide }, 64
                ),
                material(GTOTagPrefix.NANITES, Supplier { GTMaterials.Carbon }, 64),
                material(TagPrefix.plateDense, Supplier { GTMaterials.TungstenSteel }, 32),
                material(TagPrefix.plateDense, Supplier { GTMaterials.RhodiumPlatedPalladium }, 32),
                material(TagPrefix.plateDense, Supplier { GTMaterials.NaquadahAlloy }, 32),
                material(TagPrefix.plateDense, Supplier { GTMaterials.Darmstadtium }, 32),
                material(TagPrefix.plateDouble, Supplier { GTMaterials.Gallium }, 64),
                material(TagPrefix.plateDouble, Supplier { GTMaterials.Chromium }, 64),
                material(TagPrefix.plateDouble, Supplier { GTMaterials.Cobalt }, 64),
                material(TagPrefix.plateDouble, Supplier { GTOMaterials.AbyssalAlloy }, 64)
            ),
            java.util.List.of<ItemSpec>(item("gtocore:hyperdimensional_smelter", 1)),
            java.util.List.of<FluidSpec>(
                fluid(Supplier { GTMaterials.Cobalt }, 11520),
                fluid(Supplier { GTMaterials.Niobium }, 11520),
                fluid(Supplier { GTMaterials.Astatine }, 11520),
                fluid(Supplier { GTOMaterials.AbyssalAlloy }, 11520)
            ),
            122880L,
            1200
        )
    )

    @Volatile
    private var state = State.NOT_STARTED

    @Volatile
    private var definitions: List<GTRecipeDefinition> = mutableListOf<GTRecipeDefinition>()

    /** Called immediately before the three injected native builders. */
    @Synchronized
    @JvmStatic
    fun beginInjectedRegistration() {
        state = State.REGISTERING
        definitions = mutableListOf<GTRecipeDefinition>()
        try {
            validateUniqueRawIds()
            for (spec in SPECS) {
                validateExpectedResources(spec)
            }
            info(
                "Beginning recipe-directory import; rawIds={}, circuitTags={}",
                SPECS.stream().map<ResourceLocation?>(RecipeSpec::rawId).toList(),
                java.util.List.of<String?>(
                    HYPERDIMENSIONAL_CHEMICAL_FACTORY_RAW_ID.toString() + "=16x" +
                            CustomTags.ZPM_CIRCUITS.location(),
                    HYPERDIMENSIONAL_SMELTER_RAW_ID.toString() + "=64x" +
                            CustomTags.ZPM_CIRCUITS.location()
                )
            )
        } catch (error: Exception) {
            state = State.FAILED
            throw registrationFailure("Unable to begin recipe-directory import", error)
        }
    }

    /** Method-mode catalog metadata for the three imported-directory recipes. */
    @JvmStatic
    fun recipeCount(): Int {
        return SPECS.size
    }

    @JvmStatic
    fun rawId(index: Int): ResourceLocation {
        return SPECS.get(index).rawId
    }

    @JvmStatic
    fun recipeType(index: Int): RecipeType {
        return SPECS.get(index).recipeType
    }

    @JvmStatic
    fun configure(builder: RecipeBuilder?, index: Int) {
        val recipeBuilder = requireNotNull(builder) { "Imported recipe builder at index $index" }
        val spec = SPECS[index]
        for (item in spec.itemInputs) recipeBuilder.inputItems(item.ingredient(), item.amount.toLong())
        for (item in spec.itemOutputs) recipeBuilder.outputItems(item.ingredient(), item.amount.toLong())
        for (fluid in spec.fluidInputs) recipeBuilder.inputFluids(fluid.material().getFluid(fluid.amount))
        recipeBuilder.EUt(spec.eut).duration(spec.duration)
    }

    @JvmStatic
    fun accept(candidate: GTRecipeDefinition, index: Int) {
        acceptInjected(index, candidate)
    }

    @JvmStatic
    fun configureLargePetalApothecary(builder: RecipeBuilder?) = configure(builder, 0)

    @JvmStatic
    fun configureHyperdimensionalChemicalFactory(builder: RecipeBuilder?) = configure(builder, 1)

    @JvmStatic
    fun configureHyperdimensionalSmelter(builder: RecipeBuilder?) = configure(builder, 2)

    @JvmStatic
    fun acceptLargePetalApothecary(candidate: GTRecipeDefinition) {
        acceptInjected(0, candidate)
    }

    @JvmStatic
    fun acceptHyperdimensionalChemicalFactory(candidate: GTRecipeDefinition) {
        acceptInjected(1, candidate)
    }

    @JvmStatic
    fun acceptHyperdimensionalSmelter(candidate: GTRecipeDefinition) {
        acceptInjected(2, candidate)
    }

    @Synchronized
    private fun acceptInjected(index: Int, candidate: GTRecipeDefinition) {
        if (state != State.REGISTERING || definitions.size != index) {
            throw registrationFailure(
                "Unexpected imported recipe result order at index " + index +
                        "; state=" + state + ", accepted=" + definitions.size, null
            )
        }
        val spec = SPECS.get(index)
        try {
            validate(spec, candidate)
            val accepted = ArrayList(definitions)
            accepted.add(candidate)
            definitions = java.util.List.copyOf(accepted)
            info(
                "Accepted imported recipe {}; type={}, itemInputs={}, fluidInputs={}, EUt={}, duration={}t",
                candidate.id, spec.recipeType, candidate.itemInputs.size(), candidate.fluidInputs.size(),
                candidate.eut, candidate.duration
            )
        } catch (error: Exception) {
            state = State.FAILED
            throw registrationFailure("Imported recipe validation failed for " + spec.rawId, error)
        }
    }

    /** Called after all three injected save() calls complete. */
    @Synchronized
    @JvmStatic
    fun completeInjectedRegistration() {
        if (state != State.REGISTERING || definitions.size != SPECS.size) {
            throw registrationFailure(
                "Recipe-directory import is incomplete; state=" + state +
                        ", accepted=" + definitions.size, null
            )
        }
        state = State.REGISTERED
        info(
            "Registered {} recipe-directory recipes; ids={}", definitions.size,
            definitions.stream().map<ResourceLocation?> { definition: GTRecipeDefinition? -> definition!!.id }.toList()
        )
    }

    private fun validate(spec: RecipeSpec, candidate: GTRecipeDefinition) {
        checkNotNull(candidate) { "GTO RecipeBuilder.save() returned null for " + spec.rawId }
        check(DUMMY_RECIPE_ID != candidate.id) {
            "GTO RecipeBuilder.save() returned the dummy recipe for " +
                    spec.rawId
        }
        val expectedId = savedId(spec)
        check(expectedId == candidate.id) {
            "Unexpected saved recipe id for " + spec.rawId + ": " +
                    candidate.id + ", expected " + expectedId
        }
        check(!(!candidate.registered || candidate.recipeType !== spec.recipeType || candidate.recipeCategory == null || candidate.recipeCategory.getRecipeType() !== spec.recipeType)) { "Imported recipe has an invalid type/category: " + candidate.id }
        check(candidate.eut == spec.eut && RecipeSourceSupport.matchesNativeDuration(candidate, spec.duration)) {
            "Unexpected power or duration for " + candidate.id +
                    ": EUt=" + candidate.eut + ", duration=" + candidate.duration
        }
        check(!(candidate.priority != 0 || candidate.conditions == null || candidate.conditions.size != 0 || candidate.recipeExtensions == null || candidate.recipeExtensions.size != 0 || candidate.tickRecipeExtensions == null || candidate.tickRecipeExtensions.size != 0 || candidate.data == null || !candidate.data.isEmpty())) { "Imported recipe contains unexpected metadata: " + candidate.id }

        validateItems(candidate.itemInputs, spec.itemInputs, candidate.id, "input")
        validateItems(candidate.itemOutputs, spec.itemOutputs, candidate.id, "output")
        val fluids = ContentList.Builder(spec.fluidInputs.size)
        for (fluid in spec.fluidInputs) {
            val stack = fluid.material().getFluid(fluid.amount)
            fluids.add(KeyIngredient.of(stack), fluid.amount.toLong())
        }
        ChemicalDistortRecipes.validateContents(fluids.build(), candidate.fluidInputs)
        check(candidate.fluidOutputs.isEmpty()) { "Unexpected fluid output in ${candidate.id}" }
    }

    private fun validateItems(actual: ContentList, expected: List<ItemSpec>, recipeId: ResourceLocation, direction: String) {
        check(actual.size() == expected.size) { "Unexpected item $direction count in $recipeId" }
        for ((index, item) in expected.withIndex()) {
            check(actual.amount(index) == item.amount.toLong() &&
                actual.chance(index) == ContentList.MAX_CHANCE && actual.boost(index) == 0 &&
                actual.ingredient(index) == item.ingredient()) {
                "Unexpected item $direction #$index in $recipeId"
            }
        }
    }

    private fun validateExpectedResources(spec: RecipeSpec) {
        for (item in spec.itemInputs + spec.itemOutputs) {
            check(item.amount > 0 && item.ingredient().isItem) { "Missing imported recipe item for ${spec.rawId}" }
        }
        for (fluid in spec.fluidInputs) {
            check(fluid.amount > 0 && !fluid.material().getFluid(fluid.amount).isEmpty) {
                "Missing imported recipe fluid for ${spec.rawId}"
            }
        }
    }

    private fun validateUniqueRawIds() {
        val ids: MutableSet<ResourceLocation?> = HashSet<ResourceLocation?>()
        for (spec in SPECS) {
            check(!(GTOHJS.MOD_ID != spec.rawId.getNamespace() || !ids.add(spec.rawId))) {
                "Imported raw recipe IDs must be unique GTOHJS IDs: " +
                        spec.rawId
            }
        }
    }

    @Synchronized
    @JvmStatic
    fun validateFinalized() {
        validateFinalTables("finalized")
    }

    @Synchronized
    @JvmStatic
    fun validateLoaded() {
        validateFinalTables("load-complete")
    }

    private fun validateFinalTables(phase: String?) {
        check(!(state != State.REGISTERED || definitions.size != SPECS.size)) {
            "Recipe-directory recipes were not all registered; state=" + state +
                    ", definitions=" + definitions.size
        }
        try {
            for (index in SPECS.indices) {
                val spec = SPECS.get(index)
                val definition = definitions.get(index)
                validate(spec, definition)
                val id = savedId(spec)
                check(!(RecipeBuilder.get(id) != definition || spec.recipeType.recipes.get(id) != definition)) { "GTO recipe tables do not retain " + id }
            }
            info(
                "Validated {} recipe-directory recipes at {}; ids={}, ZPMCircuitInputs=[16,64]",
                definitions.size, phase,
                definitions.stream().map<ResourceLocation?> { definition: GTRecipeDefinition? -> definition!!.id }
                    .toList())
        } catch (error: Exception) {
            state = State.FAILED
            throw registrationFailure("Recipe-directory final validation failed at " + phase, error)
        }
    }

    private fun savedId(spec: RecipeSpec): ResourceLocation {
        return RecipeBuilder.getTypeID(spec.rawId, spec.recipeType)
    }

    private fun requiredItem(rawId: String): Item {
        val id = ResourceLocation.tryParse(rawId)
        val item = id?.let(ForgeRegistries.ITEMS::getValue)
        check(!(id == null || item == null || item === Items.AIR || (id != ForgeRegistries.ITEMS.getKey(item)))) { "Required imported recipe item is missing: " + rawId }
        return item
    }

    private fun registrationFailure(message: String, error: Throwable?): IllegalStateException {
        if (error == null) {
            errorf(message)
            return IllegalStateException(message)
        }
        error(message, error)
        if (error is IllegalStateException) {
            return error
        }
        return IllegalStateException(message, error)
    }

    private fun material(prefix: TagPrefix, material: Supplier<Material>, amount: Int): ItemSpec =
        ItemSpec(Supplier {
            val resolved = material.get()
            val item = ChemicalHelper.getItem(prefix, resolved)
            check(item != null && item !== Items.AIR) { "Missing material item: $prefix / ${resolved.getResourceLocation()}" }
            KeyIngredient.item(item)
        }, amount)

    private fun item(rawId: String, amount: Int): ItemSpec =
        item(Supplier { requiredItem(rawId) }, amount)

    private fun item(item: Supplier<out Item?>, amount: Int): ItemSpec =
        ItemSpec(Supplier { KeyIngredient.item(requireNotNull(item.get())) }, amount)

    private fun machine(machine: Supplier<out MachineDefinition?>, amount: Int): ItemSpec =
        ItemSpec(Supplier { KeyIngredient.item(requireNotNull(machine.get()).asItem()) }, amount)

    private fun tag(tag: TagKey<Item>, amount: Int): ItemSpec =
        ItemSpec(Supplier { KeyIngredient.itemTag(tag) }, amount)

    private fun fluid(material: Supplier<Material>, amount: Int): FluidSpec =
        FluidSpec(material, amount)

    @JvmStatic
    fun state(): State {
        return state
    }

    @JvmStatic
    fun definitions(): List<GTRecipeDefinition> {
        return definitions
    }

    enum class State {
        NOT_STARTED,
        REGISTERING,
        REGISTERED,
        FAILED
    }

    @JvmRecord
    private data class RecipeSpec(
        val rawId: ResourceLocation,
        val recipeType: RecipeType,
        val itemInputs: List<ItemSpec>,
        val itemOutputs: List<ItemSpec>,
        val fluidInputs: List<FluidSpec>,
        val eut: Long,
        val duration: Int
    )

    @JvmRecord
    private data class ItemSpec(val ingredientSupplier: Supplier<KeyIngredient>, val amount: Int) {
        fun ingredient(): KeyIngredient = ingredientSupplier.get()
    }

    @JvmRecord
    private data class FluidSpec(val materialSupplier: Supplier<Material>, val amount: Int) {
        fun material(): Material = materialSupplier.get()
    }
}
