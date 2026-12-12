package com.gtohjs.recipes

import com.gregtechceu.gtceu.api.data.chemical.ChemicalHelper
import com.gregtechceu.gtceu.api.data.chemical.material.Material
import com.gregtechceu.gtceu.api.data.tag.TagPrefix
import com.gregtechceu.gtceu.api.recipe.GTRecipeDefinition
import appeng.api.stacks.AEFluidKey
import com.gregtechceu.gtceu.api.recipe.content.ContentList
import com.gregtechceu.gtceu.api.recipe.content.KeyIngredient
import com.gregtechceu.gtceu.common.data.GTMaterials
import com.gtocore.common.data.GTORecipeTypes
import com.gtohjs.api.RecipeSourceSupport
import com.gtohjs.GTOHJS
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

/** Registers the four chemical-reactor recipes imported from the recipe editor drafts. */
object ImportedChemicalReactorRecipeRegistration {
    @JvmField
    val TETRAHEDRITE_RAW_ID: ResourceLocation = GTOHJS.id("platinum_group_sludge_from_tetrahedrite")
    @JvmField
    val CHALCOCITE_RAW_ID: ResourceLocation = GTOHJS.id("platinum_group_sludge_from_chalcocite")
    @JvmField
    val BORNITE_RAW_ID: ResourceLocation = GTOHJS.id("platinum_group_sludge_from_bornite")
    @JvmField
    val COOPERITE_RAW_ID: ResourceLocation = GTOHJS.id("platinum_group_sludge_from_cooperite")

    private val DUMMY_RECIPE_ID = ResourceLocation.parse("gtceu:default")
    private const val EU_PER_TICK = 30L
    private const val NITRIC_ACID_AMOUNT = 1000
    private val SPECS: List<RecipeSpec> = java.util.List.of<RecipeSpec>(
        RecipeSpec(
            TETRAHEDRITE_RAW_ID,
            Supplier { GTMaterials.Tetrahedrite },
            4,
            Supplier { GTMaterials.SulfuricCopperSolution },
            110
        ),
        RecipeSpec(
            CHALCOCITE_RAW_ID,
            Supplier { GTMaterials.Chalcocite },
            4,
            Supplier { GTMaterials.SulfuricCopperSolution },
            110
        ),
        RecipeSpec(
            BORNITE_RAW_ID,
            Supplier { GTMaterials.Bornite },
            4,
            Supplier { GTMaterials.SulfuricCopperSolution },
            110
        ),
        RecipeSpec(
            COOPERITE_RAW_ID,
            Supplier { GTMaterials.Cooperite },
            8,
            Supplier { GTMaterials.SulfuricNickelSolution },
            150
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
            info(
                "Beginning native injected chemical-reactor recipe registration; rawIds={}",
                SPECS.stream().map<ResourceLocation?>(RecipeSpec::rawId).toList()
            )
        } catch (error: Exception) {
            state = State.FAILED
            throw registrationFailure("Unable to begin imported chemical-reactor recipe registration", error)
        }
    }

    /** Method-mode catalog metadata for the imported chemical recipe group. */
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
        return GTORecipeTypes.CHEMICAL_RECIPES
    }

    /** Configures only; the shared CoreMod loop owns RecipeBuilder.save(). */
    @JvmStatic
    fun configure(builder: RecipeBuilder?, index: Int) {
        Objects.requireNonNull<RecipeBuilder?>(builder, "Imported chemical recipe builder")
        val spec = SPECS.get(index)
        builder!!.inputItems(ChemicalHelper.get(TagPrefix.dust, spec.inputMaterial(), 1))
            .outputItems(
                ChemicalHelper.get(
                    TagPrefix.dust, GTMaterials.PlatinumGroupSludge,
                    spec.outputDustAmount
                )
            )
            .inputFluids(GTMaterials.NitricAcid, NITRIC_ACID_AMOUNT)
            .outputFluids(spec.outputFluidMaterial().getFluid(NITRIC_ACID_AMOUNT))
            .EUt(EU_PER_TICK)
            .duration(spec.duration)
    }

    @JvmStatic
    fun accept(candidate: GTRecipeDefinition, index: Int) {
        acceptInjected(index, candidate)
    }

    @JvmStatic
    fun acceptTetrahedrite(candidate: GTRecipeDefinition) {
        acceptInjected(0, candidate)
    }

    @JvmStatic
    fun acceptChalcocite(candidate: GTRecipeDefinition) {
        acceptInjected(1, candidate)
    }

    @JvmStatic
    fun acceptBornite(candidate: GTRecipeDefinition) {
        acceptInjected(2, candidate)
    }

    @JvmStatic
    fun acceptCooperite(candidate: GTRecipeDefinition) {
        acceptInjected(3, candidate)
    }

    @Synchronized
    private fun acceptInjected(index: Int, candidate: GTRecipeDefinition) {
        if (state != State.REGISTERING || definitions.size != index) {
            throw registrationFailure(
                "Unexpected native recipe result order at index " + index +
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
                "Accepted native injected recipe {}; input={}, sludge={}, outputFluid={}, EUt={}, " +
                        "duration={}t",
                candidate.id, materialName(spec.inputMaterial()), spec.outputDustAmount,
                materialName(spec.outputFluidMaterial()), candidate.eut, candidate.duration
            )
        } catch (error: Exception) {
            state = State.FAILED
            throw registrationFailure("Native injected recipe validation failed for " + spec.rawId, error)
        }
    }

    /** Called after all four injected save() calls complete inside GTO's own method. */
    @Synchronized
    @JvmStatic
    fun completeInjectedRegistration() {
        if (state != State.REGISTERING || definitions.size != SPECS.size) {
            throw registrationFailure(
                "Imported chemical-reactor recipe registration is incomplete; state=" +
                        state + ", accepted=" + definitions.size, null
            )
        }
        state = State.REGISTERED
        info(
            "Registered {} native injected chemical-reactor recipes; ids={}, EUt={}",
            definitions.size,
            definitions.stream().map<ResourceLocation?> { definition: GTRecipeDefinition? -> definition!!.id }.toList(),
            EU_PER_TICK
        )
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

    private fun validate(spec: RecipeSpec, candidate: GTRecipeDefinition) {
        checkNotNull(candidate) { "GTO RecipeBuilder.save() returned null for " + spec.rawId }
        check(DUMMY_RECIPE_ID != candidate.id) {
            "GTO RecipeBuilder.save() returned RecipeDefinition.DUMMY for " +
                    spec.rawId
        }

        val expectedSavedId = ImportedChemicalReactorRecipeRegistration.savedId(spec.rawId)
        check(expectedSavedId == candidate.id) {
            "Unexpected saved recipe id for " + spec.rawId + ": " +
                    candidate.id + ", expected " + expectedSavedId
        }
        check(candidate.registered) { "Recipe is not marked as registered: " + candidate.id }
        check(candidate.recipeType === GTORecipeTypes.CHEMICAL_RECIPES) {
            "Recipe was not saved to GTO's chemical-reactor recipe type: " +
                    candidate.id
        }
        check(
            !(candidate.recipeCategory == null ||
                    candidate.recipeCategory.getRecipeType() !== GTORecipeTypes.CHEMICAL_RECIPES)
        ) { "Recipe has an incompatible category: " + candidate.id }
        check(candidate.eut == EU_PER_TICK) { "Unexpected recipe EUt for " + candidate.id + ": " + candidate.eut }
        check(RecipeSourceSupport.matchesNativeDuration(candidate, spec.duration)) {
            "Unexpected recipe duration for " + candidate.id + ": " +
                    candidate.duration
        }
        check(candidate.priority == 0) {
            "Unexpected recipe priority for " + candidate.id + ": " +
                    candidate.priority
        }
        check(!(candidate.conditions == null || candidate.conditions.size != 0 || candidate.recipeExtensions == null || candidate.recipeExtensions.size != 0 || candidate.tickRecipeExtensions == null || candidate.tickRecipeExtensions.size != 0)) {
            "Imported recipe unexpectedly contains conditions or extensions: " +
                    candidate.id
        }
        check(!(candidate.data == null || !candidate.data.isEmpty())) { "Imported recipe unexpectedly contains recipe data: " + candidate.id }

        validateDust(candidate.itemInputs, spec.inputMaterial(), 1, true, "input", candidate.id)
        validateDust(
            candidate.itemOutputs, GTMaterials.PlatinumGroupSludge, spec.outputDustAmount, false,
            "output", candidate.id
        )
        validateFluid(candidate.fluidInputs, GTMaterials.NitricAcid, NITRIC_ACID_AMOUNT, "input", candidate.id)
        validateFluid(candidate.fluidOutputs, spec.outputFluidMaterial(), 1000, "output", candidate.id)
    }

    private fun validateDust(
        contents: ContentList?,
        material: Material,
        amount: Int,
        allowUnificationTag: Boolean,
        direction: String?,
        recipeId: ResourceLocation?
    ) {
        check(contents != null && contents.size() == 1) { "Expected exactly one item $direction in $recipeId" }
        validateDeterministic(contents, "item $direction", recipeId)
        check(contents.amount(0) == amount.toLong()) {
            "Unexpected item $direction amount in $recipeId: ${contents.amount(0)}, expected $amount"
        }

        val expectedStack = ChemicalHelper.get(TagPrefix.dust, material)
        check(!expectedStack.isEmpty()) { "Missing dust item for " + materialName(material) }
        val ingredient = contents.ingredient(0)
        check(ingredient.test(expectedStack)) {
            "Unexpected dust $direction in $recipeId: $ingredient"
        }

        val exactIngredient = KeyIngredient.of(expectedStack)
        val exactItem = ingredient.kind() == exactIngredient.kind() && ingredient.key() == exactIngredient.key()
        val expectedTag = if (allowUnificationTag) ChemicalHelper.getTag(TagPrefix.dust, material) else null
        val exactTag = expectedTag != null && ingredient.kind() == KeyIngredient.TAG && ingredient.itemTagKey() == expectedTag
        check(exactItem || exactTag) {
            "Dust $direction does not use the exact material item/tag in $recipeId: $ingredient"
        }
    }

    private fun validateFluid(
        contents: ContentList?,
        material: Material,
        amount: Int,
        direction: String?,
        recipeId: ResourceLocation?
    ) {
        check(contents != null && contents.size() == 1) { "Expected exactly one fluid $direction in $recipeId" }
        validateDeterministic(contents, "fluid $direction", recipeId)
        val key = contents.ingredient(0).displayKey() as? AEFluidKey
        val expectedFluid = material.getFluid()
        if (key == null || key.getFluid() !== expectedFluid || key.getTag() != null || contents.amount(0) != amount.toLong()) {
            val actualFluidId = key?.getFluid()?.let { ForgeRegistries.FLUIDS.getKey(it) }
            throw IllegalStateException(
                "Unexpected fluid $direction in $recipeId: fluid=$actualFluidId, amount=${contents.amount(0)}, " +
                        "expected=${ForgeRegistries.FLUIDS.getKey(expectedFluid)} x $amount"
            )
        }
    }

    private fun validateDeterministic(contents: ContentList, description: String, recipeId: ResourceLocation?) {
        check(contents.chance(0) == ContentList.MAX_CHANCE && contents.boost(0) == 0) {
            "Expected deterministic $description in $recipeId: ${contents.ingredient(0)}"
        }
    }

    private fun validateUniqueRawIds() {
        val ids: MutableSet<ResourceLocation?> = HashSet<ResourceLocation?>()
        for (spec in SPECS) {
            check(!(GTOHJS.MOD_ID != spec.rawId.getNamespace() || !ids.add(spec.rawId))) {
                "Imported recipe raw IDs must be unique GTOHJS IDs: " +
                        spec.rawId
            }
        }
    }

    private fun validateMaterialsAvailable() {
        Objects.requireNonNull(GTMaterials.NitricAcid, "Nitric acid is not registered yet")
        Objects.requireNonNull(
            GTMaterials.PlatinumGroupSludge,
            "Platinum-group sludge is not registered yet"
        )
        for (spec in SPECS) {
            spec.inputMaterial()
            spec.outputFluidMaterial()
        }
    }

    /** Called immediately after GTO publishes the finalized recipe table. */
    @Synchronized
    @JvmStatic
    fun validateFinalized() {
        check(!(state != State.REGISTERED || definitions.size != SPECS.size)) {
            "Imported chemical-reactor recipes were not all registered; state=" +
                    state + ", definitions=" + definitions.size
        }

        try {
            for (index in SPECS.indices) {
                val spec = SPECS.get(index)
                val definition = definitions.get(index)
                validate(spec, definition)

                val id = ImportedChemicalReactorRecipeRegistration.savedId(spec.rawId)
                check(
                    !(RecipeBuilder.get(id) != definition ||
                            GTORecipeTypes.CHEMICAL_RECIPES.recipes.get(id) != definition)
                ) { "GTO recipe tables do not retain " + id }
            }
            info(
                "Validated {} loaded imported chemical-reactor recipes; ids={}", definitions.size,
                definitions.stream().map<ResourceLocation?> { definition: GTRecipeDefinition? -> definition!!.id }
                    .toList())
        } catch (error: Exception) {
            state = State.FAILED
            error("Loaded imported chemical-reactor recipe validation failed", error)
            if (error is RuntimeException) {
                throw error
            }
            throw IllegalStateException("Loaded imported chemical-reactor recipe validation failed", error)
        }
    }

    private fun savedId(rawId: ResourceLocation): ResourceLocation {
        return RecipeBuilder.getTypeID(rawId, GTORecipeTypes.CHEMICAL_RECIPES)
    }

    private fun materialName(material: Material): ResourceLocation {
        val name = material.getResourceLocation()
        checkNotNull(name) { "Unregistered material: " + material }
        return name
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
        val inputMaterialSupplier: Supplier<Material>?,
        val outputDustAmount: Int,
        val outputFluidMaterialSupplier: Supplier<Material>?,
        val duration: Int
    ) {
        fun inputMaterial(): Material {
            return Objects.requireNonNull(
                inputMaterialSupplier!!.get(),
                Supplier { "Input material is not registered yet for " + rawId })
        }

        fun outputFluidMaterial(): Material {
            return Objects.requireNonNull(
                outputFluidMaterialSupplier!!.get(),
                Supplier { "Output fluid material is not registered yet for " + rawId })
        }
    }
}
