package com.gtohjs.recipes

import com.gregtechceu.gtceu.api.data.chemical.ChemicalHelper
import com.gregtechceu.gtceu.api.data.chemical.material.Material
import com.gregtechceu.gtceu.api.data.tag.TagPrefix
import com.gregtechceu.gtceu.api.recipe.GTRecipeDefinition
import appeng.api.stacks.AEFluidKey
import appeng.api.stacks.AEItemKey
import com.gregtechceu.gtceu.api.recipe.content.ContentList
import com.gregtechceu.gtceu.common.data.GTMaterials
import com.gtocore.common.data.GTOMaterials
import com.gtohjs.api.RecipeSourceSupport
import com.gtohjs.GTOHJS
import com.gtohjs.bootstrap.OneStopRareEarthRecipeTypeRegistration
import com.gtohjs.util.ModLog.error
import com.gtohjs.util.ModLog.errorf
import com.gtohjs.util.ModLog.info
import com.gtolib.api.recipe.RecipeBuilder
import com.gtolib.api.recipe.RecipeType
import net.minecraft.resources.ResourceLocation
import net.minecraftforge.registries.ForgeRegistries
import java.util.*
import java.util.function.Supplier
import kotlin.concurrent.Volatile

/** Validates the three recipe-editor drafts injected into GTO's native recipe loading window. */
object OneStopRareEarthRecipeRegistration {
    @JvmField
    val MONAZITE_RAW_ID: ResourceLocation = GTOHJS.id("rare_earth_dust_from_monazite")
    @JvmField
    val BASTNASITE_RAW_ID: ResourceLocation = GTOHJS.id("rare_earth_dust_from_bastnasite")
    @JvmField
    val OXIDES_RAW_ID: ResourceLocation = GTOHJS.id("lanthanum_oxide_dust")

    private val DUMMY_RECIPE_ID = ResourceLocation.parse("gtceu:default")
    private const val EU_PER_TICK = 1920L
    private val SPECS: List<RecipeSpec> = java.util.List.of<RecipeSpec>(
        RecipeSpec(
            MONAZITE_RAW_ID,
            java.util.List.of<DustSpec>(
                dust(Supplier { GTMaterials.Monazite }, 20),
                dust(Supplier { GTMaterials.Salt }, 2),
                dust(Supplier { GTMaterials.Saltpeter }, 40)
            ),
            java.util.List.of<DustSpec>(dust(Supplier { GTMaterials.RareEarth }, 5)),
            java.util.List.of<FluidSpec>(
                fluid(Supplier { GTMaterials.Acetone }, 2000),
                fluid(Supplier { GTMaterials.NitricAcid }, 6000),
                fluid(Supplier { GTMaterials.Water }, 4000)
            ),
            1100
        ),
        RecipeSpec(
            BASTNASITE_RAW_ID,
            java.util.List.of<DustSpec>(
                dust(Supplier { GTMaterials.Bastnasite }, 5),
                dust(Supplier { GTMaterials.Saltpeter }, 2)
            ),
            java.util.List.of<DustSpec>(dust(Supplier { GTMaterials.RareEarth }, 4)),
            java.util.List.of<FluidSpec>(
                fluid(Supplier { GTMaterials.HydrofluoricAcid }, 2000),
                fluid(Supplier { GTMaterials.HydrochloricAcid }, 1000),
                fluid(Supplier { GTMaterials.Acetone }, 2000),
                fluid(Supplier { GTMaterials.Water }, 2000),
                fluid(Supplier { GTMaterials.NitricAcid }, 1800),
                fluid(Supplier { GTMaterials.Steam }, 1000)
            ),
            1200
        ),
        RecipeSpec(
            OXIDES_RAW_ID,
            java.util.List.of<DustSpec>(dust(Supplier { GTMaterials.RareEarth }, 6)),
            java.util.List.of<DustSpec>(
                dust(Supplier { GTOMaterials.LanthanumOxide }, 1),
                dust(Supplier { GTOMaterials.PraseodymiumOxide }, 1),
                dust(Supplier { GTOMaterials.NeodymiumOxide }, 1),
                dust(Supplier { GTOMaterials.CeriumOxide }, 1),
                dust(Supplier { GTOMaterials.EuropiumOxide }, 1),
                dust(Supplier { GTOMaterials.GadoliniumOxide }, 1),
                dust(Supplier { GTOMaterials.SamariumOxide }, 1),
                dust(Supplier { GTOMaterials.TerbiumOxide }, 1),
                dust(Supplier { GTOMaterials.DysprosiumOxide }, 1),
                dust(Supplier { GTOMaterials.HolmiumOxide }, 1),
                dust(Supplier { GTOMaterials.ErbiumOxide }, 1),
                dust(Supplier { GTOMaterials.ThuliumOxide }, 1),
                dust(Supplier { GTOMaterials.YtterbiumOxide }, 1),
                dust(Supplier { GTOMaterials.LutetiumOxide }, 1),
                dust(Supplier { GTOMaterials.ScandiumOxide }, 1),
                dust(Supplier { GTOMaterials.YttriumOxide }, 1),
                dust(Supplier { GTOMaterials.PromethiumOxide }, 1),
                dust(Supplier { GTMaterials.SodiumHydroxide }, 1)
            ),
            java.util.List.of<FluidSpec>(
                fluid(Supplier { GTMaterials.NitricAcid }, 1000),
                fluid(Supplier { GTMaterials.Water }, 3000),
                fluid(Supplier { GTMaterials.HydrochloricAcid }, 6000)
            ),
            440
        )
    )

    @Volatile
    private var state = State.NOT_STARTED

    @Volatile
    private var definitions: List<GTRecipeDefinition> = mutableListOf<GTRecipeDefinition>()

    /** Called immediately before the native builders injected into GTO's Data.commonInit method. */
    @Synchronized
    @JvmStatic
    fun beginInjectedRegistration() {
        state = State.REGISTERING
        definitions = mutableListOf<GTRecipeDefinition>()
        try {
            validateUniqueRawIds()
            validateMaterialsAvailable()
            validateRecipeLimits()
            info(
                "Beginning native injected one-stop rare-earth recipe registration; rawIds={}",
                SPECS.stream().map<ResourceLocation?>(RecipeSpec::rawId).toList()
            )
        } catch (error: Exception) {
            state = State.FAILED
            throw registrationFailure("Unable to begin one-stop rare-earth recipe registration", error)
        }
    }

    /** Method-mode catalog metadata for the one-stop rare-earth recipe group. */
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
        rawId(index)
        return OneStopRareEarthRecipeTypeRegistration.definition()
    }

    /** Configures only; the shared CoreMod loop owns RecipeBuilder.save(). */
    @JvmStatic
    fun configure(builder: RecipeBuilder?, index: Int) {
        Objects.requireNonNull<RecipeBuilder?>(builder, "One-stop rare-earth recipe builder")
        val spec = SPECS.get(index)
        for (input in spec.itemInputs!!) {
            builder!!.inputItems(TagPrefix.dust, input.material(), input.amount)
        }
        for (output in spec.itemOutputs!!) {
            builder!!.outputItems(TagPrefix.dust, output.material(), output.amount)
        }
        for (input in spec.fluidInputs!!) {
            builder!!.inputFluids(input.material(), input.amount)
        }
        builder!!.EUt(EU_PER_TICK).duration(spec.duration)
    }

    @JvmStatic
    fun accept(candidate: GTRecipeDefinition, index: Int) {
        acceptInjected(index, candidate)
    }

    @JvmStatic
    fun acceptMonazite(candidate: GTRecipeDefinition) {
        acceptInjected(0, candidate)
    }

    @JvmStatic
    fun acceptBastnasite(candidate: GTRecipeDefinition) {
        acceptInjected(1, candidate)
    }

    @JvmStatic
    fun acceptOxides(candidate: GTRecipeDefinition) {
        acceptInjected(2, candidate)
    }

    @Synchronized
    private fun acceptInjected(index: Int, candidate: GTRecipeDefinition) {
        if (state != State.REGISTERING || definitions.size != index) {
            throw registrationFailure(
                "Unexpected one-stop recipe result order at index " + index +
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
                "Accepted native injected one-stop recipe {}; itemInputs={}, itemOutputs={}, " +
                        "fluidInputs={}, EUt={}, duration={}t",
                candidate.id, actualItemMap(candidate.itemInputs, candidate.id, "input"),
                actualItemMap(candidate.itemOutputs, candidate.id, "output"),
                actualFluidMap(candidate.fluidInputs, candidate.id, "input"),
                candidate.eut, candidate.duration
            )
        } catch (error: Exception) {
            state = State.FAILED
            throw registrationFailure(
                "Native injected one-stop recipe validation failed for " + spec.rawId,
                error
            )
        }
    }

    /** Called after all three injected save() calls complete inside GTO's own method. */
    @Synchronized
    @JvmStatic
    fun completeInjectedRegistration() {
        if (state != State.REGISTERING || definitions.size != SPECS.size) {
            throw registrationFailure(
                "One-stop rare-earth recipe registration is incomplete; state=" + state +
                        ", accepted=" + definitions.size, null
            )
        }
        state = State.REGISTERED
        info(
            "Registered {} native injected one-stop rare-earth recipes; ids={}, EUt={}",
            definitions.size,
            definitions.stream().map<ResourceLocation?> { definition: GTRecipeDefinition? -> definition!!.id }.toList(),
            EU_PER_TICK
        )
    }

    private fun validate(spec: RecipeSpec, candidate: GTRecipeDefinition) {
        checkNotNull(candidate) { "GTO RecipeBuilder.save() returned null for " + spec.rawId }
        check(DUMMY_RECIPE_ID != candidate.id) {
            "GTO RecipeBuilder.save() returned RecipeDefinition.DUMMY for " +
                    spec.rawId
        }

        val expectedSavedId = OneStopRareEarthRecipeRegistration.savedId(spec.rawId)
        check(expectedSavedId == candidate.id) {
            "Unexpected saved recipe id for " + spec.rawId + ": " +
                    candidate.id + ", expected " + expectedSavedId
        }
        check(candidate.registered) { "Recipe is not marked as registered: " + candidate.id }
        check(candidate.recipeType === OneStopRareEarthRecipeTypeRegistration.definition()) {
            "Recipe was not saved to the one-stop rare-earth recipe type: " +
                    candidate.id
        }
        check(
            !(candidate.recipeCategory == null ||
                    candidate.recipeCategory.getRecipeType() !== OneStopRareEarthRecipeTypeRegistration.definition())
        ) { "Recipe has an incompatible category: " + candidate.id }
        check(candidate.eut == EU_PER_TICK && RecipeSourceSupport.matchesNativeDuration(candidate, spec.duration)) {
            "Unexpected power or duration for " + candidate.id +
                    ": EUt=" + candidate.eut + ", duration=" + candidate.duration
        }
        check(!(candidate.priority != 0 || candidate.conditions == null || candidate.conditions.size != 0 || candidate.recipeExtensions == null || candidate.recipeExtensions.size != 0 || candidate.tickRecipeExtensions == null || candidate.tickRecipeExtensions.size != 0)) {
            "One-stop recipe unexpectedly contains priority, conditions, or " +
                    "extensions: " + candidate.id
        }
        check(!(candidate.data == null || !candidate.data.isEmpty())) { "One-stop recipe unexpectedly contains recipe data: " + candidate.id }

        assertMapEquals(
            OneStopRareEarthRecipeRegistration.expectedItemMap(spec.itemInputs!!),
            actualItemMap(candidate.itemInputs, candidate.id, "input"), "item inputs", candidate.id
        )
        assertMapEquals(
            OneStopRareEarthRecipeRegistration.expectedItemMap(spec.itemOutputs!!),
            actualItemMap(candidate.itemOutputs, candidate.id, "output"), "item outputs", candidate.id
        )
        assertMapEquals(
            OneStopRareEarthRecipeRegistration.expectedFluidMap(spec.fluidInputs!!),
            actualFluidMap(candidate.fluidInputs, candidate.id, "input"), "fluid inputs", candidate.id
        )
        assertMapEquals(
            java.util.Map.of<ResourceLocation?, Int?>(), actualFluidMap(candidate.fluidOutputs, candidate.id, "output"),
            "fluid outputs", candidate.id
        )
    }

    private fun expectedItemMap(specs: List<DustSpec>): Map<ResourceLocation?, Int?> {
        val result: MutableMap<ResourceLocation?, Int?> = LinkedHashMap<ResourceLocation?, Int?>()
        for (spec in specs) {
            val material = spec.material()
            val stack = ChemicalHelper.get(TagPrefix.dust, material, spec.amount)
            val itemId = if (stack.isEmpty()) null else ForgeRegistries.ITEMS.getKey(stack.getItem())
            checkNotNull(itemId) { "Missing registered dust item for " + materialName(material) }
            result.merge(itemId, spec.amount) { a: Int?, b: Int? -> Integer.sum(a!!, b!!) }
        }
        return java.util.Map.copyOf<ResourceLocation?, Int?>(result)
    }

    private fun actualItemMap(
        contents: ContentList,
        recipeId: ResourceLocation?,
        direction: String?
    ): Map<ResourceLocation?, Int?> {
        val result: MutableMap<ResourceLocation?, Int?> = LinkedHashMap<ResourceLocation?, Int?>()
        for (index in 0 until contents.size()) {
            validateDeterministic(contents, index, "item $direction", recipeId)
            val key = contents.ingredient(index).displayKey() as? AEItemKey
            val itemId = key?.getItem()?.let { ForgeRegistries.ITEMS.getKey(it) }
            checkNotNull(itemId) { "Empty or unregistered item " + direction + " in " + recipeId }
            result.merge(itemId, Math.toIntExact(contents.amount(index))) { a, b -> Integer.sum(a!!, b!!) }
        }
        return java.util.Map.copyOf<ResourceLocation?, Int?>(result)
    }

    private fun expectedFluidMap(specs: List<FluidSpec>): Map<ResourceLocation?, Int?> {
        val result: MutableMap<ResourceLocation?, Int?> = LinkedHashMap<ResourceLocation?, Int?>()
        for (spec in specs) {
            val material = spec.material()
            val fluid = material.getFluid()
            val fluidId = if (fluid == null) null else ForgeRegistries.FLUIDS.getKey(fluid)
            checkNotNull(fluidId) { "Missing registered fluid for " + materialName(material) }
            result.merge(fluidId, spec.amount) { a: Int?, b: Int? -> Integer.sum(a!!, b!!) }
        }
        return java.util.Map.copyOf<ResourceLocation?, Int?>(result)
    }

    private fun actualFluidMap(
        contents: ContentList,
        recipeId: ResourceLocation?,
        direction: String?
    ): Map<ResourceLocation?, Int?> {
        val result: MutableMap<ResourceLocation?, Int?> = LinkedHashMap<ResourceLocation?, Int?>()
        for (index in 0 until contents.size()) {
            validateDeterministic(contents, index, "fluid $direction", recipeId)
            val key = contents.ingredient(index).displayKey() as? AEFluidKey
            val fluidId = key?.getFluid()?.let { ForgeRegistries.FLUIDS.getKey(it) }
            check(fluidId != null && key?.getTag() == null) { "Invalid fluid $direction in $recipeId" }
            result.merge(fluidId, Math.toIntExact(contents.amount(index))) { a, b -> Integer.sum(a!!, b!!) }
        }
        return java.util.Map.copyOf<ResourceLocation?, Int?>(result)
    }

    private fun validateDeterministic(contents: ContentList, index: Int, description: String, recipeId: ResourceLocation?) {
        check(contents.chance(index) == ContentList.MAX_CHANCE && contents.boost(index) == 0 && contents.amount(index) > 0) {
            "Expected deterministic positive $description in $recipeId: ${contents.ingredient(index)}"
        }
    }

    private fun assertMapEquals(
        expected: Map<ResourceLocation?, Int?>,
        actual: Map<ResourceLocation?, Int?>?,
        description: String?,
        recipeId: ResourceLocation?
    ) {
        check(expected == actual) {
            "Unexpected " + description + " in " + recipeId + ": " + actual +
                    ", expected " + expected
        }
    }

    private fun validateUniqueRawIds() {
        val ids: MutableSet<ResourceLocation?> = HashSet<ResourceLocation?>()
        for (spec in SPECS) {
            check(!(GTOHJS.MOD_ID != spec.rawId.getNamespace() || !ids.add(spec.rawId))) {
                "One-stop recipe raw IDs must be unique GTOHJS IDs: " +
                        spec.rawId
            }
        }
    }

    private fun validateMaterialsAvailable() {
        for (spec in SPECS) {
            OneStopRareEarthRecipeRegistration.expectedItemMap(spec.itemInputs!!)
            OneStopRareEarthRecipeRegistration.expectedItemMap(spec.itemOutputs!!)
            OneStopRareEarthRecipeRegistration.expectedFluidMap(spec.fluidInputs!!)
        }
    }

    private fun validateRecipeLimits() {
        for (spec in SPECS) {
            check(!(spec.itemInputs!!.size > OneStopRareEarthRecipeTypeRegistration.ITEM_INPUTS || spec.itemOutputs!!.size > OneStopRareEarthRecipeTypeRegistration.ITEM_OUTPUTS || spec.fluidInputs!!.size > OneStopRareEarthRecipeTypeRegistration.FLUID_INPUTS)) { "Recipe exceeds one-stop I/O limits: " + spec.rawId }
        }
    }

    /** Called immediately after GTO publishes the finalized recipe table. */
    @Synchronized
    @JvmStatic
    fun validateFinalized() {
        check(!(state != State.REGISTERED || definitions.size != SPECS.size)) {
            "One-stop recipes were not all registered; state=" + state +
                    ", definitions=" + definitions.size
        }

        try {
            for (index in SPECS.indices) {
                val spec = SPECS.get(index)
                val definition = definitions.get(index)
                validate(spec, definition)
                val id = OneStopRareEarthRecipeRegistration.savedId(spec.rawId)
                check(
                    !(RecipeBuilder.get(id) != definition ||
                            OneStopRareEarthRecipeTypeRegistration.definition().recipes.get(id) != definition)
                ) { "GTO recipe tables do not retain " + id }
            }
            info(
                "Validated {} loaded one-stop rare-earth recipes; ids={}", definitions.size,
                definitions.stream().map<ResourceLocation?> { definition: GTRecipeDefinition? -> definition!!.id }
                    .toList())
        } catch (error: Exception) {
            state = State.FAILED
            error("Loaded one-stop rare-earth recipe validation failed", error)
            if (error is RuntimeException) {
                throw error
            }
            throw IllegalStateException("Loaded one-stop rare-earth recipe validation failed", error)
        }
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

    private fun savedId(rawId: ResourceLocation): ResourceLocation {
        return RecipeBuilder.getTypeID(rawId, OneStopRareEarthRecipeTypeRegistration.definition())
    }

    private fun materialName(material: Material): ResourceLocation {
        val name = material.getResourceLocation()
        checkNotNull(name) { "Unregistered material: " + material }
        return name
    }

    private fun dust(material: Supplier<Material>?, amount: Int): DustSpec {
        return DustSpec(material, amount)
    }

    private fun fluid(material: Supplier<Material>?, amount: Int): FluidSpec {
        return FluidSpec(material, amount)
    }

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
        val itemInputs: List<DustSpec>?,
        val itemOutputs: List<DustSpec>?,
        val fluidInputs: List<FluidSpec>?,
        val duration: Int
    )

    @JvmRecord
    private data class DustSpec(val materialSupplier: Supplier<Material>?, val amount: Int) {
        fun material(): Material {
            return Objects.requireNonNull(materialSupplier!!.get(), "Dust material is not registered yet")
        }
    }

    @JvmRecord
    private data class FluidSpec(val materialSupplier: Supplier<Material>?, val amount: Int) {
        fun material(): Material {
            return Objects.requireNonNull(materialSupplier!!.get(), "Fluid material is not registered yet")
        }
    }
}
