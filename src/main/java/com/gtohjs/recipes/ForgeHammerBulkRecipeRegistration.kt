package com.gtohjs.recipes

import com.gregtechceu.gtceu.api.data.chemical.ChemicalHelper
import com.gregtechceu.gtceu.api.data.chemical.material.Material
import com.gregtechceu.gtceu.api.data.chemical.material.properties.IngotProperty
import com.gregtechceu.gtceu.api.data.chemical.material.properties.PropertyKey
import com.gregtechceu.gtceu.api.data.tag.TagPrefix
import com.gregtechceu.gtceu.api.recipe.GTRecipeDefinition
import appeng.api.stacks.AEItemKey
import com.gregtechceu.gtceu.api.recipe.content.ContentList
import com.gtocore.common.data.GTORecipeTypes
import com.gtohjs.api.RecipeSourceSupport
import com.gtohjs.GTOHJS
import com.gtohjs.util.ModLog.error
import com.gtohjs.util.ModLog.info
import com.gtolib.api.recipe.RecipeBuilder
import net.minecraft.resources.ResourceLocation
import net.minecraft.world.item.ItemStack
import net.minecraftforge.registries.ForgeRegistries
import kotlin.concurrent.Volatile
import kotlin.math.max
import kotlin.math.min

/**
 * Receives the recipes built inline in GTO's material recipe generator.
 *
 *
 * A wildcard ingot ingredient cannot select a material-dependent dust
 * output.  The coremod therefore calls the inline cluster-mill builder once
 * for every material handled by `GTOMaterialRecipeHandler.processIngot`.
 */
object ForgeHammerBulkRecipeRegistration {
    const val AMOUNT: Int = 64
    const val EU_PER_TICK: Long = 16L
    private val DUMMY_RECIPE_ID = ResourceLocation.parse("gtceu:default")
    private val DEFINITIONS: MutableMap<ResourceLocation?, GTRecipeDefinition?> =
        LinkedHashMap<ResourceLocation?, GTRecipeDefinition?>()
    private val RAW_IDS: MutableSet<ResourceLocation?> = HashSet<ResourceLocation?>()

    @Volatile
    private var state = State.NOT_STARTED

    @Volatile
    private var injectionObserved = false

    @Volatile
    private var skippedMaterials = 0

    /**
     * Guard used by the injected bytecode before it allocates a builder.
     * The method deliberately accepts every generated ingot, including
     * materials marked NO_SMASHING; only missing item forms are skipped.
     */
    @Synchronized
    @JvmStatic
    fun isEligible(material: Material?): Boolean {
        injectionObserved = true
        if (material == null || !material.hasProperty<IngotProperty?>(PropertyKey.INGOT)) {
            skippedMaterials++
            return false
        }

        val ingot = ChemicalHelper.get(TagPrefix.ingot, material, AMOUNT)
        val dust = ChemicalHelper.get(TagPrefix.dust, material, AMOUNT)
        if (ingot.isEmpty() || dust.isEmpty()) {
            skippedMaterials++
            return false
        }

        val rawId = rawId(material)
        if (!RAW_IDS.add(rawId)) {
            return false
        }
        state = State.REGISTERING
        return true
    }

    /** Returns the stable raw ID passed to GTOlib's RecipeType recipeBuilder. */
    @JvmStatic
    fun rawId(material: Material?): ResourceLocation {
        val name = if (material == null || material.getName() == null)
            "unknown"
        else
            material.getName().lowercase()
        return GTOHJS.id("ingot_to_dust_64_$name")
    }

    /** Matches the duration convention used by GTO's generated cluster recipes. */
    @JvmStatic
    fun duration(material: Material?): Int {
        val mass = if (material == null) 1L else material.getMass()
        return max(1L, min(Int.MAX_VALUE.toLong(), mass / 2L)).toInt()
    }

    /** Receives the result of the inline RecipeBuilder.save() call. */
    @Synchronized
    @JvmStatic
    fun accept(material: Material?, candidate: GTRecipeDefinition?) {
        try {
            check(!(material == null || candidate == null)) { "Bulk cluster recipe builder returned null" }
            check(DUMMY_RECIPE_ID != candidate.id) { "Bulk cluster recipe builder returned RecipeDefinition.DUMMY" }
            val rawId = rawId(material)
            val savedId = RecipeBuilder.getTypeID(rawId, GTORecipeTypes.CLUSTER_RECIPES)
            check(savedId == candidate.id) {
                "Unexpected bulk cluster recipe id " + candidate.id +
                        ", expected " + savedId
            }
            check(candidate.recipeType === GTORecipeTypes.CLUSTER_RECIPES) {
                "Bulk recipe was saved to an unexpected recipe type: " +
                        candidate.recipeType
            }
            check(candidate.eut == EU_PER_TICK && RecipeSourceSupport.matchesNativeDuration(candidate, duration(material))) {
                "Unexpected bulk cluster power/duration for " + rawId +
                        ": EUt=" + candidate.eut + ", duration=" + candidate.duration
            }
            validateContents(material, candidate)
            DEFINITIONS.put(rawId, candidate)
            state = State.REGISTERED
        } catch (error: Exception) {
            state = State.FAILED
            error("Bulk cluster recipe validation failed", error)
            if (error is RuntimeException) {
                throw error
            }
            throw IllegalStateException("Bulk cluster recipe validation failed", error)
        }
    }

    private fun validateContents(material: Material, candidate: GTRecipeDefinition) {
        check(candidate.itemInputs.size() == 1 && candidate.itemOutputs.size() == 1 &&
                candidate.fluidInputs.isEmpty() && candidate.fluidOutputs.isEmpty()) {
            "Bulk cluster recipe has unexpected I/O lists: " + candidate.id
        }

        val expectedIngot = ChemicalHelper.get(TagPrefix.ingot, material, 1)
        val expectedDust = ChemicalHelper.get(TagPrefix.dust, material, 1)
        validateItemContent(candidate.itemInputs, expectedIngot, "input", candidate.id)
        validateItemContent(candidate.itemOutputs, expectedDust, "output", candidate.id)
    }

    private fun validateItemContent(
        contents: ContentList, expected: ItemStack,
        direction: String?, recipeId: ResourceLocation?
    ) {
        check(contents.chance(0) == ContentList.MAX_CHANCE && contents.boost(0) == 0 && contents.amount(0) == AMOUNT.toLong()) {
            "Unexpected bulk cluster $direction content in $recipeId"
        }
        val actual = (contents.ingredient(0).displayKey() as? AEItemKey)?.getItem()
        if (actual == null || expected.isEmpty() || actual !== expected.getItem()) {
            val actualId = actual?.let { ForgeRegistries.ITEMS.getKey(it) }
            val expectedId = if (expected.isEmpty()) null else ForgeRegistries.ITEMS.getKey(expected.getItem())
            throw IllegalStateException(
                "Unexpected bulk cluster " + direction + " item in " + recipeId +
                        ": actual=" + actualId + ", expected=" + expectedId
            )
        }
    }

    /** Called after GTO publishes the finalized recipe table. */
    @Synchronized
    @JvmStatic
    fun validateFinalized() {
        if (!injectionObserved) {
            state = State.FAILED
            throw IllegalStateException("GTO material recipe injection was not observed")
        }
        if (DEFINITIONS.isEmpty()) {
            state = State.FAILED
            throw IllegalStateException("No bulk cluster recipes were generated")
        }

        try {
            for (entry in DEFINITIONS.entries) {
                val savedId = RecipeBuilder.getTypeID(entry.key!!, GTORecipeTypes.CLUSTER_RECIPES)
                val retained = RecipeBuilder.get(savedId)
                check(retained == entry.value) { "Finalized recipe table lost " + savedId }
            }
            state = State.REGISTERED
            info(
                "Validated {} bulk cluster recipes (64 ingots -> 64 dust); skippedMaterials={}",
                DEFINITIONS.size, skippedMaterials
            )
        } catch (error: Exception) {
            state = State.FAILED
            error("Finalized bulk cluster recipe validation failed", error)
            if (error is RuntimeException) {
                throw error
            }
            throw IllegalStateException("Finalized bulk cluster recipe validation failed", error)
        }
    }

    @Synchronized
    @JvmStatic
    fun validateLoaded() {
        check(!(state != State.REGISTERED || DEFINITIONS.isEmpty())) {
            "Bulk cluster recipes were not registered; state=" + state +
                    ", count=" + DEFINITIONS.size
        }
        info("Loaded {} bulk cluster recipes; state={}", DEFINITIONS.size, state)
    }

    @JvmStatic
    fun state(): State {
        return state
    }

    @JvmStatic
    fun definitions(): MutableList<GTRecipeDefinition?> {
        return ArrayList<GTRecipeDefinition?>(DEFINITIONS.values)
    }

    enum class State {
        NOT_STARTED,
        REGISTERING,
        REGISTERED,
        FAILED
    }
}
