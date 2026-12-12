package com.gtohjs.recipes

import appeng.api.stacks.AEItemKey
import com.gregtechceu.gtceu.api.recipe.GTRecipeDefinition
import com.gregtechceu.gtceu.api.recipe.content.ContentList
import com.gtocore.common.data.GTORecipeTypes
import com.gtohjs.api.RecipeSourceSupport
import com.gtohjs.GTOHJS
import com.gtohjs.util.ModLog.error
import com.gtohjs.util.ModLog.errorf
import com.gtohjs.util.ModLog.info
import com.gtolib.api.recipe.RecipeBuilder
import net.minecraft.resources.ResourceLocation
import net.minecraftforge.registries.ForgeRegistries
import kotlin.concurrent.Volatile

object MEInputAssemblyRecipeRegistration {
    private val DUMMY_RECIPE_ID = ResourceLocation.parse("gtceu:default")
    private val SPECS: List<RecipeSpec> = java.util.List.of<RecipeSpec>(
        RecipeSpec(
            GTOHJS.id("me_stocking_input_assembly"),
            java.util.Map.of<ResourceLocation?, Int?>(
                id("gtceu", "luv_dual_input_hatch"), 1,
                id("gtocore", "me_input_assembly"), 1,
                id("ae2", "cable_interface"), 4,
                id("gtceu", "luv_conveyor_module"), 1,
                id("gtceu", "luv_electric_pump"), 1,
                id("ae2", "speed_card"), 4,
                id("gtceu", "luv_sensor"), 1
            ),
            java.util.Map.of<ResourceLocation?, Int?>(id("gtocore", "me_stocking_input_assembly"), 1),
            30720L,
            300
        )
    )

    @Volatile
    private var state = State.NOT_STARTED

    @Volatile
    private var definitions: List<GTRecipeDefinition> = mutableListOf<GTRecipeDefinition>()

    /** Called immediately before the native stocking builder injected into GTO's Data.commonInit method. */
    @Synchronized
    @JvmStatic
    fun beginInjectedRegistration() {
        state = State.REGISTERING
        definitions = mutableListOf<GTRecipeDefinition>()
        try {
            validateUniqueRawIds()
            validateItemsAvailable()
            info(
                "Beginning native ME stocking input assembly recipe registration; rawIds={}",
                SPECS.stream().map<ResourceLocation?>(RecipeSpec::rawId).toList()
            )
        } catch (error: Exception) {
            state = State.FAILED
            throw registrationFailure("Unable to begin ME input assembly recipe registration", error)
        }
    }

    @JvmStatic
    fun acceptStockingInputAssembly(candidate: GTRecipeDefinition) {
        acceptInjected(0, candidate)
    }

    @Synchronized
    private fun acceptInjected(index: Int, candidate: GTRecipeDefinition) {
        if (state != State.REGISTERING || definitions.size != index) {
            throw registrationFailure(
                "Unexpected ME assembly recipe result order at index " + index +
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
                "Accepted native ME stocking assembly recipe {}; inputs={}, output={}, EUt={}, duration={}t",
                candidate.id, spec.inputs, spec.outputs, candidate.eut, candidate.duration
            )
        } catch (error: Exception) {
            state = State.FAILED
            throw registrationFailure("Native ME stocking assembly recipe validation failed for " + spec.rawId, error)
        }
    }

    @Synchronized
    @JvmStatic
    fun completeInjectedRegistration() {
        if (state != State.REGISTERING || definitions.size != SPECS.size) {
            throw registrationFailure(
                "ME stocking input assembly recipe registration is incomplete; state=" + state +
                        ", accepted=" + definitions.size, null
            )
        }
        state = State.REGISTERED
        info(
            "Registered {} native ME input assembly recipes; ids={}", definitions.size,
            definitions.stream().map<ResourceLocation?> { definition: GTRecipeDefinition? -> definition!!.id }.toList()
        )
    }

    private fun validate(spec: RecipeSpec, candidate: GTRecipeDefinition) {
        checkNotNull(candidate) { "GTO RecipeBuilder.save() returned null for " + spec.rawId }
        check(DUMMY_RECIPE_ID != candidate.id) {
            "GTO RecipeBuilder.save() returned RecipeDefinition.DUMMY for " +
                    spec.rawId
        }

        val expectedSavedId = MEInputAssemblyRecipeRegistration.savedId(spec.rawId!!)
        check(expectedSavedId == candidate.id) {
            "Unexpected saved recipe id for " + spec.rawId + ": " +
                    candidate.id + ", expected " + expectedSavedId
        }
        check(candidate.registered) { "Recipe is not marked as registered: " + candidate.id }
        check(candidate.recipeType === GTORecipeTypes.ASSEMBLER_RECIPES) {
            "Recipe was not saved to GTO's assembler recipe type: " +
                    candidate.id
        }
        check(
            !(candidate.recipeCategory == null ||
                    candidate.recipeCategory.getRecipeType() !== GTORecipeTypes.ASSEMBLER_RECIPES)
        ) { "Recipe has an incompatible category: " + candidate.id }
        check(candidate.eut == spec.eut && RecipeSourceSupport.matchesNativeDuration(candidate, spec.duration)) {
            "Unexpected power or duration for " + candidate.id +
                    ": EUt=" + candidate.eut + ", duration=" + candidate.duration
        }
        check(candidate.priority == 0) {
            "Unexpected recipe priority for " + candidate.id + ": " +
                    candidate.priority
        }
        check(!(candidate.conditions == null || candidate.conditions.size != 0 || candidate.recipeExtensions == null || candidate.recipeExtensions.size != 0 || candidate.tickRecipeExtensions == null || candidate.tickRecipeExtensions.size != 0)) {
            "ME assembly recipe unexpectedly contains conditions or extensions: " +
                    candidate.id
        }
        check(!(candidate.data == null || !candidate.data.isEmpty())) { "ME assembly recipe unexpectedly contains recipe data: " + candidate.id }
        check(!(!candidate.fluidInputs.isEmpty() || !candidate.fluidOutputs.isEmpty())) { "ME assembly recipe unexpectedly contains fluids: " + candidate.id }

        val actualInputs = itemMap(candidate.itemInputs)
        val actualOutputs = itemMap(candidate.itemOutputs)
        check(spec.inputs == actualInputs) { "Unexpected inputs for " + candidate.id + ": " + actualInputs }
        check(spec.outputs == actualOutputs) { "Unexpected outputs for " + candidate.id + ": " + actualOutputs }
    }

    private fun itemMap(contents: ContentList): Map<ResourceLocation?, Int?> {
        val result: MutableMap<ResourceLocation?, Int?> = LinkedHashMap<ResourceLocation?, Int?>()
        for (index in 0 until contents.size()) {
            val ingredient = contents.ingredient(index)
            check(contents.chance(index) == ContentList.MAX_CHANCE && contents.boost(index) == 0) {
                "Expected deterministic item content: $ingredient"
            }
            val key = ingredient.displayKey() as? AEItemKey
            val itemId = key?.getItem()?.let { ForgeRegistries.ITEMS.getKey(it) }
            checkNotNull(itemId) { "Recipe contains an empty or unregistered item: $ingredient" }
            result.merge(itemId, Math.toIntExact(contents.amount(index))) { x, y -> Math.addExact(x!!, y!!) }
        }
        return java.util.Map.copyOf<ResourceLocation?, Int?>(result)
    }

    private fun validateUniqueRawIds() {
        val ids: MutableSet<ResourceLocation?> = HashSet<ResourceLocation?>()
        for (spec in SPECS) {
            check(!(GTOHJS.MOD_ID != spec.rawId!!.getNamespace() || !ids.add(spec.rawId))) {
                "ME assembly raw recipe IDs must be unique GTOHJS IDs: " +
                        spec.rawId
            }
        }
    }

    private fun validateItemsAvailable() {
        for (spec in SPECS) {
            for (itemId in spec.inputs!!.keys) {
                requireItem(itemId)
            }
            for (itemId in spec.outputs!!.keys) {
                requireItem(itemId)
            }
        }
    }

    private fun requireItem(itemId: ResourceLocation?) {
        check(ForgeRegistries.ITEMS.containsKey(itemId)) { "Required recipe item is not registered: " + itemId }
    }

    /** Called immediately after GTO publishes its finalized recipe table. */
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
            "ME input assembly recipes were not all registered; state=" + state +
                    ", definitions=" + definitions.size
        }
        try {
            for (index in SPECS.indices) {
                val spec = SPECS.get(index)
                val definition = definitions.get(index)
                validate(spec, definition)
                val id = MEInputAssemblyRecipeRegistration.savedId(spec.rawId!!)
                check(
                    !(RecipeBuilder.get(id) != definition ||
                            GTORecipeTypes.ASSEMBLER_RECIPES.recipes.get(id) != definition)
                ) { "GTO assembler recipe tables do not retain " + id }
            }
            info(
                "Validated {} ME input assembly recipes at {}; ids={}", definitions.size, phase,
                definitions.stream().map<ResourceLocation?> { definition: GTRecipeDefinition? -> definition!!.id }
                    .toList())
        } catch (error: Exception) {
            state = State.FAILED
            throw registrationFailure("ME input assembly final recipe validation failed at " + phase, error)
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
        return RecipeBuilder.getTypeID(rawId, GTORecipeTypes.ASSEMBLER_RECIPES)
    }

    private fun id(namespace: String, path: String): ResourceLocation {
        return ResourceLocation.parse("$namespace:$path")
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
        val rawId: ResourceLocation?,
        val inputs: Map<ResourceLocation?, Int?>?,
        val outputs: Map<ResourceLocation?, Int?>?,
        val eut: Long,
        val duration: Int
    )
}
