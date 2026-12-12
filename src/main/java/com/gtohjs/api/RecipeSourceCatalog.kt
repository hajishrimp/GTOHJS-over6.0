package com.gtohjs.api

import com.gregtechceu.gtceu.api.data.chemical.material.Material
import com.gregtechceu.gtceu.api.recipe.GTRecipeDefinition
import com.gregtechceu.gtceu.data.recipe.builder.ShapedRecipeBuilder
import com.gtohjs.util.ModLog
import com.gtolib.api.recipe.RecipeBuilder
import com.gtolib.api.recipe.RecipeType
import java.util.Objects
import net.minecraft.resources.ResourceLocation
import net.minecraft.server.MinecraftServer

/**
 * The only runtime catalog used by the CoreMod for GTOHJS recipes.
 *
 * <p>It discovers recipe classes packaged under {@code com.gtohjs.recipes},
 * orders them by class name, rejects duplicate raw/final IDs, and presents
 * compact indexed methods for the ASM loop. It deliberately never invokes
 * {@link RecipeBuilder#save()}.</p>
 */
object RecipeSourceCatalog {
    private val dummyId = ResourceLocation.parse("gtceu:default")
    private val gtSources = RecipeSourceDiscovery.discover(GTRecipeBatchSource::class.java)
    private val craftingSources = RecipeSourceDiscovery.discover(CraftingRecipeSource::class.java)
    private val materialSources = RecipeSourceDiscovery.discover(MaterialRecipeSource::class.java)

    private var activeGtEntries = emptyList<GTEntry>()
    private var activeMaterialSources = emptyList<MaterialRecipeSource>()
    private var acceptedDefinitions: MutableList<GTRecipeDefinition> = ArrayList()
    private var gtRegistrationActive = false
    private var activeGtSources = emptyList<GTRecipeBatchSource>()
    private val allGtEntries = ArrayList<GTEntry>()
    private val allGtDefinitions = ArrayList<GTRecipeDefinition>()
    private var lateGtStage = false
    private var lateGtCompleted = false

    @JvmStatic
    @Synchronized
    fun beginGTRegistration() {
        check(!gtRegistrationActive) { "GT recipe registration is already active" }
        allGtEntries.clear()
        allGtDefinitions.clear()
        lateGtCompleted = false
        beginGTRegistration(false)
    }

    /** Reuses the same ASM builder/save loop immediately before native finish(). */
    @JvmStatic
    @Synchronized
    fun beginLateGTRegistration() {
        check(!lateGtCompleted && allGtEntries.isNotEmpty()) {
            "Late GT stage requires the completed initial stage"
        }
        beginGTRegistration(true)
    }

    private fun beginGTRegistration(late: Boolean) {
        check(!gtRegistrationActive) { "GT recipe registration is already active" }
        check(gtSources.isNotEmpty()) { "No GT recipe sources were discovered" }

        val entries = ArrayList<GTEntry>()
        activeGtSources = gtSources.filter { it.afterNativeRecipes() == late }
        lateGtStage = late
        for (source in activeGtSources) {
            source.begin()
            val count = source.recipeCount()
            check(count > 0) { "GT recipe source has no recipes: ${source.javaClass.name}" }
            for (localIndex in 0 until count) {
                val rawId = Objects.requireNonNull(source.rawId(localIndex), "rawId")
                val recipeType = Objects.requireNonNull(source.recipeType(localIndex), "recipeType")
                entries.add(GTEntry(source, localIndex, rawId, recipeType))
            }
        }
        validateGTIds(allGtEntries + entries)
        activeGtEntries = java.util.List.copyOf(entries)
        acceptedDefinitions = ArrayList()
        gtRegistrationActive = true
        ModLog.info(
            "Beginning method-mode GT registration; sources={}, recipes={}",
            activeGtSources.map { it.javaClass.name }, entries.size
        )
    }

    @JvmStatic
    @Synchronized
    fun gtRecipeCount(): Int {
        requireGTRegistration()
        return activeGtEntries.size
    }

    /** Called by injected ASM before it invokes RecipeType.recipeBuilder(rawId). */
    @JvmStatic
    @Synchronized
    fun gtRecipeType(index: Int): RecipeType = gtEntry(index).recipeType

    /** Called by injected ASM before it invokes RecipeType.recipeBuilder(rawId). */
    @JvmStatic
    @Synchronized
    fun gtRawId(index: Int): ResourceLocation = gtEntry(index).rawId

    /** Configures an ASM-created builder. This method never saves the builder. */
    @JvmStatic
    @Synchronized
    fun configureGTRecipe(builder: RecipeBuilder?, index: Int) {
        requireGTRegistration()
        val checkedBuilder = Objects.requireNonNull(builder, "builder")
        val entry = gtEntry(index)
        entry.source.configure(checkedBuilder, entry.localIndex)
    }

    @JvmStatic
    @Synchronized
    fun preserveFinalGTDuration(index: Int): RecipeType? {
        val entry = gtEntry(index)
        return if (entry.source.usesFinalDuration(entry.localIndex)) {
            RecipeSourceSupport.preserveFinalDuration(entry.recipeType)
        } else null
    }

    @JvmStatic
    fun restoreGTDurationRule(type: RecipeType?) = RecipeSourceSupport.restoreDurationRule(type)

    /** Receives the result of the ASM-invoked RecipeBuilder.save() call. */
    @JvmStatic
    @Synchronized
    fun acceptGTRecipe(definition: GTRecipeDefinition?, index: Int) {
        requireGTRegistration()
        check(acceptedDefinitions.size == index) {
            "Unexpected GT recipe result order: index=$index, accepted=${acceptedDefinitions.size}"
        }
        val entry = gtEntry(index)
        val validated = validateGTDefinition(entry.rawId, entry.recipeType, definition)
        entry.source.accept(validated, entry.localIndex)
        acceptedDefinitions.add(validated)
    }

    @JvmStatic
    @Synchronized
    fun completeGTRegistration() {
        requireGTRegistration()
        check(acceptedDefinitions.size == activeGtEntries.size) {
            "GT recipe registration incomplete: accepted=${acceptedDefinitions.size}, expected=${activeGtEntries.size}"
        }
        for (source in activeGtSources) {
            source.complete()
        }
        allGtEntries.addAll(activeGtEntries)
        allGtDefinitions.addAll(acceptedDefinitions)
        if (lateGtStage) lateGtCompleted = true
        gtRegistrationActive = false
        ModLog.info("Registered {} method-mode GT recipes", acceptedDefinitions.size)
    }

    @JvmStatic
    @Synchronized
    fun validateGTFinalized() {
        check(!gtRegistrationActive && lateGtCompleted && allGtDefinitions.size == allGtEntries.size) {
            "GT recipes were not completely registered"
        }
        for ((index, entry) in allGtEntries.withIndex()) {
            val definition = allGtDefinitions[index]
            validateGTDefinition(entry.rawId, entry.recipeType, definition)
            val finalId = RecipeBuilder.getTypeID(entry.rawId, entry.recipeType)
            check(RecipeBuilder.get(finalId) === definition && entry.recipeType.recipes[finalId] === definition) {
                "Final GT recipe tables do not retain $finalId"
            }
        }
        for (source in gtSources) {
            source.validateFinalized()
        }
        ModLog.info("Validated {} method-mode GT recipes after RecipeBuilder.finish()", allGtDefinitions.size)
    }

    /** Called by the CoreMod in Data.commonInit after GT recipe registration starts. */
    @JvmStatic
    @Synchronized
    fun registerCraftingRecipes() {
        check(craftingSources.isNotEmpty()) { "No crafting recipe sources were discovered" }
        val rawIds = HashSet<ResourceLocation>()
        val finalIds = HashSet<ResourceLocation>()
        for (source in craftingSources) {
            val sourceIds: Collection<ResourceLocation?>? = source.rawIds()
            check(!sourceIds.isNullOrEmpty()) { "Crafting source has no raw IDs: ${source.javaClass.name}" }
            for (rawId in sourceIds) {
                check(rawId != null && rawIds.add(rawId)) { "Duplicate crafting raw ID: $rawId" }
                val finalId = ShapedRecipeBuilder(rawId).id
                check(finalIds.add(finalId)) { "Duplicate crafting final ID: $finalId" }
            }
        }
        for (source in craftingSources) {
            source.register()
        }
        ModLog.info(
            "Registered {} method-mode crafting recipes from {} sources", rawIds.size, craftingSources.size
        )
    }

    @JvmStatic
    @Synchronized
    fun validateCraftingServerRecipes(server: MinecraftServer?) {
        for (source in craftingSources) {
            source.validateServerRecipes(server)
        }
    }

    @JvmStatic
    @Synchronized
    fun validateCraftingLoaded() {
        for (source in craftingSources) {
            source.validateLoaded()
        }
    }

    @JvmStatic
    @Synchronized
    fun registeredGTRecipeCount(): Int = allGtDefinitions.size

    /** Starts the per-material dynamic recipe family selected by an injected material callback. */
    @JvmStatic
    @Synchronized
    fun beginMaterialRecipes(material: Material?): Boolean {
        activeMaterialSources = java.util.List.copyOf(materialSources.filter { it.isEligible(material) })
        return activeMaterialSources.isNotEmpty()
    }

    @JvmStatic
    @Synchronized
    fun materialRecipeCount(): Int = activeMaterialSources.size

    @JvmStatic
    @Synchronized
    fun materialRecipeType(material: Material?, index: Int): RecipeType? =
        materialSource(index).recipeType(material)

    @JvmStatic
    @Synchronized
    fun materialRawId(material: Material?, index: Int): ResourceLocation? =
        materialSource(index).rawId(material)

    @JvmStatic
    @Synchronized
    fun configureMaterialRecipe(builder: RecipeBuilder?, material: Material?, index: Int) {
        materialSource(index).configure(builder, material)
    }

    @JvmStatic
    @Synchronized
    fun acceptMaterialRecipe(material: Material?, definition: GTRecipeDefinition?, index: Int) {
        val source = materialSource(index)
        val rawId = source.rawId(material)
        val recipeType = source.recipeType(material)
        source.accept(material, validateGTDefinition(rawId, recipeType, definition))
    }

    @JvmStatic
    @Synchronized
    fun validateMaterialFinalized() {
        for (source in materialSources) {
            source.validateFinalized()
        }
    }

    private fun validateGTIds(entries: List<GTEntry>) {
        val rawIds = HashSet<ResourceLocation>()
        val finalIds = HashSet<ResourceLocation>()
        for (entry in entries) {
            check(rawIds.add(entry.rawId)) { "Duplicate GT raw ID: ${entry.rawId}" }
            val finalId = RecipeBuilder.getTypeID(entry.rawId, entry.recipeType)
            check(finalIds.add(finalId)) { "Duplicate GT final ID: $finalId" }
        }
    }

    private fun validateGTDefinition(
        rawId: ResourceLocation?, recipeType: RecipeType?, definition: GTRecipeDefinition?
    ): GTRecipeDefinition {
        check(definition != null && dummyId != definition.id) {
            "RecipeBuilder.save() returned null or DUMMY for $rawId"
        }
        val expectedId = RecipeBuilder.getTypeID(
            rawId ?: throw NullPointerException("rawId"),
            recipeType ?: throw NullPointerException("recipeType")
        )
        val category = definition.recipeCategory
        check(
            expectedId == definition.id && definition.registered && definition.recipeType === recipeType &&
                category != null && category.recipeType === recipeType
        ) {
            "Recipe was saved with an unexpected ID or type: ${definition.id}"
        }
        return definition
    }

    private fun gtEntry(index: Int): GTEntry {
        requireGTRegistration()
        if (index !in activeGtEntries.indices) throw IndexOutOfBoundsException("GT recipe index: $index")
        return activeGtEntries[index]
    }

    private fun materialSource(index: Int): MaterialRecipeSource {
        if (index !in activeMaterialSources.indices) throw IndexOutOfBoundsException("Material recipe index: $index")
        return activeMaterialSources[index]
    }

    private fun requireGTRegistration() {
        check(gtRegistrationActive) { "GT recipe registration is not active" }
    }

    private data class GTEntry(
        val source: GTRecipeBatchSource,
        val localIndex: Int,
        val rawId: ResourceLocation,
        val recipeType: RecipeType
    )
}
