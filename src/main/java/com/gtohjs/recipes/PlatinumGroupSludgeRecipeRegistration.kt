package com.gtohjs.recipes

import appeng.api.stacks.AEItemKey
import com.gregtechceu.gtceu.api.recipe.GTRecipeDefinition
import com.gregtechceu.gtceu.api.recipe.content.ContentList
import com.gtohjs.api.RecipeSourceSupport
import com.gtohjs.gtl.GtlPortedRecipeTypeRegistration
import com.gtohjs.util.ModLog.error
import com.gtohjs.util.ModLog.info
import net.minecraft.resources.ResourceLocation
import net.minecraftforge.registries.ForgeRegistries
import kotlin.concurrent.Volatile

object PlatinumGroupSludgeRecipeRegistration {
    private val DUMMY_RECIPE_ID = ResourceLocation.parse("gtceu:default")
    private val RECIPE_ID = ResourceLocation.parse("gtohjs:platinum_refining/platinum_group_sludge_electrolysis")
    private val EXPECTED_INPUTS: Map<ResourceLocation?, Int?> = java.util.Map.of<ResourceLocation?, Int?>(
        id("platinum_group_sludge_dust"), 36
    )
    private val EXPECTED_OUTPUTS: Map<ResourceLocation?, Int?> = java.util.Map.of<ResourceLocation?, Int?>(
        id("platinum_dust"), 4,
        id("palladium_dust"), 4,
        id("ruthenium_dust"), 4,
        id("iridium_dust"), 4,
        id("osmium_dust"), 2,
        id("rhodium_dust"), 3
    )

    @Volatile
    private var state = State.NOT_STARTED

    @Volatile
    private var definition: GTRecipeDefinition? = null

    /** Receives the recipe built directly inside GTO's Data.commonInit bytecode. */
    @Synchronized
    @JvmStatic
    fun accept(candidate: GTRecipeDefinition) {
        if (state == State.REGISTERED || state == State.REGISTERING) {
            info("Skipping duplicate platinum-group sludge recipe result; state={}", state)
            return
        }

        state = State.REGISTERING
        try {
            checkNotNull(candidate) { "GTO RecipeBuilder.save() returned null" }
            check(DUMMY_RECIPE_ID != candidate.id) { "GTO RecipeBuilder.save() returned RecipeDefinition.DUMMY" }
            check(RECIPE_ID == candidate.id) { "Unexpected saved recipe id: " + candidate.id }
            check(candidate.recipeType === GtlPortedRecipeTypeRegistration.platinumRefining()) { "Recipe was not saved to the platinum refining recipe type" }
            check(candidate.eut == 2048L) { "Unexpected recipe EUt: " + candidate.eut }
            check(RecipeSourceSupport.matchesNativeDuration(candidate, 1000)) {
                "Unexpected recipe duration: " + candidate.duration
            }
            check(!(!candidate.fluidInputs.isEmpty() || !candidate.fluidOutputs.isEmpty())) { "Platinum refining recipe unexpectedly contains fluids" }
            check(!(candidate.conditions == null || candidate.conditions.size != 0)) { "Platinum refining recipe unexpectedly contains conditions" }

            val actualInputs = itemMap(candidate.itemInputs)
            val actualOutputs = itemMap(candidate.itemOutputs)
            check(EXPECTED_INPUTS == actualInputs) { "Unexpected recipe inputs: " + actualInputs }
            check(EXPECTED_OUTPUTS == actualOutputs) { "Unexpected recipe outputs: " + actualOutputs }

            definition = candidate
            state = State.REGISTERED
            info(
                "Registered one-stop platinum refining recipe {}; inputs={}, outputs={}, " +
                        "EUt={}, duration={}t",
                definition!!.id, actualInputs, actualOutputs, definition!!.eut, definition!!.duration
            )
        } catch (error: Exception) {
            state = State.FAILED
            definition = null
            error("Platinum refining recipe validation failed", error)
            if (error is RuntimeException) {
                throw error
            }
            throw IllegalStateException("Platinum-group sludge recipe validation failed", error)
        }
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
            result.merge(itemId, Math.toIntExact(contents.amount(index))) { a, b -> Integer.sum(a!!, b!!) }
        }
        return java.util.Map.copyOf<ResourceLocation?, Int?>(result)
    }

    private fun id(path: String): ResourceLocation {
        return ResourceLocation.parse("gtceu:$path")
    }

    @JvmStatic
    fun state(): State {
        return state
    }

    @JvmStatic
    fun definition(): GTRecipeDefinition? {
        return definition
    }

    enum class State {
        NOT_STARTED,
        REGISTERING,
        REGISTERED,
        FAILED
    }
}
