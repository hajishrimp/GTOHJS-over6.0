package com.gtohjs.recipes

import appeng.api.stacks.AEItemKey
import com.gregtechceu.gtceu.api.recipe.GTRecipeDefinition
import com.gregtechceu.gtceu.api.recipe.content.ContentList
import com.gtohjs.GTOHJS
import com.gtohjs.api.RecipeSourceSupport
import com.gtohjs.bootstrap.FragmentWorldCollectionRecipeTypeRegistration
import com.gtohjs.recipes.FragmentWorldCollectionRecipeData.expectedDuration
import com.gtohjs.recipes.FragmentWorldCollectionRecipeData.kind
import com.gtohjs.recipes.FragmentWorldCollectionRecipeData.size
import com.gtohjs.util.ModLog.error
import com.gtohjs.util.ModLog.info
import com.gtolib.api.recipe.RecipeBuilder
import net.minecraft.resources.ResourceLocation
import net.minecraftforge.registries.ForgeRegistries
import java.util.*
import kotlin.concurrent.Volatile

/** Owns the native-window registration and validation of all GTL fragment-world recipes. */
object FragmentWorldCollectionRecipeRegistration {
    private val DUMMY_ID = ResourceLocation.parse("gtceu:default")
    private val DAMASCUS_RAW_ID: ResourceLocation = GTOHJS.id("make_damascus_steel_dust")
    private val OMITTED_GTL_CRYSTALS: Set<ResourceLocation?> = java.util.Set.of<ResourceLocation?>(
        ResourceLocation.parse("gtlcore:mining_crystal"),
        ResourceLocation.parse("gtlcore:treasures_crystal"),
        ResourceLocation.parse("gtlcore:miracle_crystal"),
        ResourceLocation.parse("gtocore:mining_crystal"),
        ResourceLocation.parse("gtocore:treasures_crystal"),
        ResourceLocation.parse("gtocore:miracle_crystal")
    )

    private val DEFINITIONS: MutableMap<ResourceLocation?, GTRecipeDefinition> =
        LinkedHashMap<ResourceLocation?, GTRecipeDefinition>()

    @Volatile
    private var state = State.NOT_STARTED

    @Synchronized
    @JvmStatic
    fun beginInjectedRegistration() {
        check(state == State.NOT_STARTED) { "Fragment-world registration started twice; state=" + state }
        check(size() == FragmentWorldCollectionRecipeData.TOTAL_RECIPE_COUNT) { "Fragment-world static recipe count mismatch" }
        DEFINITIONS.clear()
        state = State.REGISTERING
        info(
            "Beginning native registration of {} GTL fragment-world recipes; " +
                    "omittedUnavailableItems=[mining_crystal, treasures_crystal, miracle_crystal]",
            FragmentWorldCollectionRecipeData.TOTAL_RECIPE_COUNT
        )
    }

    @Synchronized
    @JvmStatic
    fun rawId(index: Int): ResourceLocation {
        requireRegistering()
        return FragmentWorldCollectionRecipeData.rawId(index)
    }

    /** Configures a builder created inline inside GTO's Data.commonInit registration window. */
    @Synchronized
    @JvmStatic
    fun configure(builder: RecipeBuilder?, index: Int) {
        requireRegistering()
        try {
            FragmentWorldCollectionRecipeData.configure(builder, index)
        } catch (error: Exception) {
            fail(
                "Failed to configure fragment-world recipe index=" + index +
                        ", rawId=" + FragmentWorldCollectionRecipeData.rawId(index), error
            )
        }
    }

    /** Receives each inline RecipeBuilder.save() result in the same deterministic order. */
    @Synchronized
    @JvmStatic
    fun accept(candidate: GTRecipeDefinition?) {
        requireRegistering()
        val index = DEFINITIONS.size
        try {
            val accepted = validateCandidate(candidate, index)
            val previous = DEFINITIONS.put(accepted.id, accepted)
            check(previous == null) { "Duplicate fragment-world recipe " + accepted.id }
        } catch (error: Exception) {
            fail("Fragment-world recipe validation failed at index=" + index, error)
        }
    }

    @Synchronized
    @JvmStatic
    fun completeInjectedRegistration() {
        requireRegistering()
        if (DEFINITIONS.size != FragmentWorldCollectionRecipeData.TOTAL_RECIPE_COUNT) {
            state = State.FAILED
            throw IllegalStateException(
                "Expected " + FragmentWorldCollectionRecipeData.TOTAL_RECIPE_COUNT +
                        " fragment-world recipes, accepted " + DEFINITIONS.size
            )
        }

        val counts: MutableMap<FragmentWorldCollectionRecipeData.Kind?, Int?> =
            EnumMap<FragmentWorldCollectionRecipeData.Kind, Int?>(
                FragmentWorldCollectionRecipeData.Kind::class.java
            )
        for (index in 0..<size()) {
            counts.merge(kind(index), 1) { a: Int?, b: Int? -> Integer.sum(a!!, b!!) }
        }
        if (counts.getOrDefault(FragmentWorldCollectionRecipeData.Kind.WORLD, 0) !=
            FragmentWorldCollectionRecipeData.WORLD_RECIPE_COUNT || counts.getOrDefault(
                FragmentWorldCollectionRecipeData.Kind.ORE,
                0
            ) !=
            FragmentWorldCollectionRecipeData.ORE_RECIPE_COUNT || counts.getOrDefault(
                FragmentWorldCollectionRecipeData.Kind.FLUID,
                0
            ) !=
            FragmentWorldCollectionRecipeData.FLUID_RECIPE_COUNT || counts.getOrDefault(
                FragmentWorldCollectionRecipeData.Kind.SPECIAL,
                0
            ) !=
            FragmentWorldCollectionRecipeData.SPECIAL_RECIPE_COUNT || counts.getOrDefault(
                FragmentWorldCollectionRecipeData.Kind.DAMASCUS,
                0
            ) !=
            FragmentWorldCollectionRecipeData.DAMASCUS_RECIPE_COUNT
        ) {
            state = State.FAILED
            throw IllegalStateException("Unexpected fragment-world recipe category counts " + counts)
        }

        state = State.REGISTERED
        info(
            "Registered {} GTL fragment-world recipes; world={}, ores={}, fluids={}, specials={}, " +
                    "damascus={}, omittedUnavailableCrystalEntries=253",
            DEFINITIONS.size,
            counts.get(FragmentWorldCollectionRecipeData.Kind.WORLD),
            counts.get(FragmentWorldCollectionRecipeData.Kind.ORE),
            counts.get(FragmentWorldCollectionRecipeData.Kind.FLUID),
            counts.get(FragmentWorldCollectionRecipeData.Kind.SPECIAL),
            counts.get(FragmentWorldCollectionRecipeData.Kind.DAMASCUS)
        )
    }

    private fun validateCandidate(candidate: GTRecipeDefinition?, index: Int): GTRecipeDefinition {
        check(!(index < 0 || index >= size())) { "Unexpected extra fragment-world recipe " + candidate }
        check(!(candidate == null || DUMMY_ID == candidate.id)) { "Fragment-world RecipeBuilder returned null or DUMMY" }
        val expectedId = savedId(FragmentWorldCollectionRecipeData.rawId(index))
        check(!(expectedId != candidate.id || !candidate.registered)) {
            "Unexpected fragment-world recipe result: expected=" + expectedId +
                    ", actual=" + candidate.id + ", registered=" + candidate.registered
        }
        check(candidate.recipeType === FragmentWorldCollectionRecipeTypeRegistration.definition()) { "Fragment-world recipe was saved to the wrong recipe type" }
        check(
            candidate.eut == 8L &&
            RecipeSourceSupport.matchesNativeDuration(candidate, expectedDuration(index))
        ) {
            "Unexpected power or duration for " + candidate.id +
                    ": EUt=" + candidate.eut + ", duration=" + candidate.duration
        }
        validateNoUnavailableCrystals(candidate.itemInputs, candidate.id, "input")
        validateNoUnavailableCrystals(candidate.itemOutputs, candidate.id, "output")
        return candidate
    }

    private fun validateNoUnavailableCrystals(
        contents: ContentList,
        recipeId: ResourceLocation?,
        direction: String?
    ) {
        for (index in 0 until contents.size()) {
            val key = contents.ingredient(index).displayKey() as? AEItemKey ?: continue
            val id = ForgeRegistries.ITEMS.getKey(key.getItem())
            check(!(id != null && OMITTED_GTL_CRYSTALS.contains(id))) {
                "Unavailable crystal leaked into " + direction + " of " +
                        recipeId + ": " + id
            }
        }
    }

    @Synchronized
    @JvmStatic
    fun validateFinalized() {
        validateTables("finalized")
    }

    @Synchronized
    @JvmStatic
    fun validateLoaded() {
        validateTables("load-complete")
    }

    private fun validateTables(phase: String?) {
        check(
            !(state != State.REGISTERED ||
                    DEFINITIONS.size != FragmentWorldCollectionRecipeData.TOTAL_RECIPE_COUNT)
        ) {
            "Fragment-world recipes were not registered; state=" + state +
                    ", count=" + DEFINITIONS.size
        }
        for (index in 0..<size()) {
            val id = savedId(FragmentWorldCollectionRecipeData.rawId(index))
            val definition: GTRecipeDefinition = DEFINITIONS.get(id)!!
            validateCandidate(definition, index)
            check(
                !(RecipeBuilder.get(id) != definition ||
                        FragmentWorldCollectionRecipeTypeRegistration.definition().recipes.get(id) != definition)
            ) { "Fragment-world recipe tables do not retain " + id }
        }
        info(
            "Validated {} GTL fragment-world recipes at {}; omitted unavailable crystals remain absent",
            DEFINITIONS.size, phase
        )
    }

    private fun savedId(rawId: ResourceLocation): ResourceLocation {
        return RecipeBuilder.getTypeID(rawId, FragmentWorldCollectionRecipeTypeRegistration.definition())
    }

    private fun requireRegistering() {
        check(state == State.REGISTERING) { "Fragment-world registration is not active; state=" + state }
    }

    private fun fail(message: String, error: Throwable) {
        state = State.FAILED
        error(message, error)
        if (error is RuntimeException) {
            throw error
        }
        throw IllegalStateException(message, error)
    }

    @JvmStatic
    fun state(): State {
        return state
    }

    @JvmStatic
    fun recipeCount(): Int {
        return FragmentWorldCollectionRecipeData.TOTAL_RECIPE_COUNT
    }

    @JvmStatic
    fun definitions(): Map<ResourceLocation?, GTRecipeDefinition?> {
        return Collections.unmodifiableMap<ResourceLocation?, GTRecipeDefinition?>(
            LinkedHashMap<ResourceLocation?, GTRecipeDefinition?>(
                DEFINITIONS
            )
        )
    }

    /** Retained for callers that need the previously exposed Damascus definition. */
    @JvmStatic
    fun definition(): GTRecipeDefinition? {
        return DEFINITIONS.get(savedId(DAMASCUS_RAW_ID))
    }

    enum class State {
        NOT_STARTED,
        REGISTERING,
        REGISTERED,
        FAILED
    }
}
