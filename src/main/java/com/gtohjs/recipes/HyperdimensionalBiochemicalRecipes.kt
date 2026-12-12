package com.gtohjs.recipes

import com.gregtechceu.gtceu.api.recipe.GTRecipeDefinition
import com.gregtechceu.gtceu.api.recipe.content.ContentList
import com.gregtechceu.gtceu.common.data.GTRecipeDataKeys
import com.gregtechceu.gtceu.utils.GTUtil
import com.gtocore.common.data.GTORecipeDataKeys
import com.gtocore.common.data.GTORecipeTypes
import com.gtocore.common.data.GTOItems
import com.gtohjs.api.GTRecipeBatchSource
import com.gtohjs.api.RecipeSourceSupport
import com.gtohjs.bootstrap.HyperdimensionalBiochemicalRecipeTypeRegistration
import com.gtohjs.item.GTOHJSItems
import com.gtohjs.util.ModLog
import com.gtolib.api.recipe.RecipeBuilder
import com.gtolib.api.recipe.RecipeType
import java.util.function.Supplier
import net.minecraft.resources.ResourceLocation
import net.minecraft.world.item.Item

/** Native-derived families using the existing deferred catalog and ASM save loop. */
object HyperdimensionalBiochemicalRecipes : GTRecipeBatchSource {
    private data class Family(val type: RecipeType, val marker: Supplier<Item>, val removeRadiation: Boolean)
    private data class Entry(val source: GTRecipeDefinition, val family: Family)
    private data class Batch(val name: String, val source: GTRecipeDefinition, val eut: Long)

    private var sources: List<Entry> = emptyList()
    private var batches: List<Batch> = emptyList()
    private val accepted = ArrayList<GTRecipeDefinition>()

    override fun afterNativeRecipes(): Boolean = true

    override fun usesFinalDuration(index: Int): Boolean = true

    override fun begin() {
        val families = listOf(
            Family(GTORecipeTypes.BIOCHEMICAL_EXTRACTION_RECIPES, GTOHJSItems.BIOCHEMICAL_EXTRACTION_MARKER, false),
            Family(GTORecipeTypes.BIOCHEMICAL_REACTION_RECIPES, GTOHJSItems.BIOCHEMICAL_REACTION_MARKER, true),
            Family(GTORecipeTypes.INCUBATOR_RECIPES, GTOHJSItems.INCUBATOR_MARKER, true)
        )
        sources = buildList {
            for (family in families) {
                val nativeRecipes = RecipeBuilder.values().filter { it.recipeType === family.type }
                    .sortedBy { it.id.toString() }
                check(nativeRecipes.isNotEmpty()) { "Missing native biochemical recipes: ${family.type}" }
                for (recipe in nativeRecipes) {
                    check(recipe.duration > 0 &&
                        recipe.itemInputs.size() + 1 <= HyperdimensionalBiochemicalRecipeTypeRegistration.ITEM_INPUTS) {
                        "Unsupported biochemical input/duration: ${recipe.id}"
                    }
                    add(Entry(recipe, family))
                }
                ModLog.info("Hyperdimensional biochemical source {}: {} recipes", family.type, nativeRecipes.size)
            }
        }
        batches = listOf(
            batch("biological_cells", 491520L, 491520L, 4000, 8, 1),
            batch("tcetieseaweedextract", 7864320L, 491520L, 5000, 8, 3),
            batch("mutagen", 491520L, 122880L, 2000, 2, 1),
            batch("stem_cells", 1966080L, 122880L, 600, 8, 4),
            batch("agar_dust", 1966080L, 122880L, 2500, 3, 4)
        )
        accepted.clear()
    }

    private fun batch(name: String, sourceEut: Long, eut: Long, duration: Int, items: Int, fluids: Int): Batch {
        val type = GTORecipeTypes.NANITES_INTEGRATED_PROCESSING_CENTER_RECIPES
        val id = RecipeBuilder.getTypeID(ResourceLocation.parse("gtceu:$name"), type)
        val source = RecipeBuilder.get(id)
        check(source != null && source.registered && source.recipeType === type &&
            source.eut == sourceEut && RecipeSourceSupport.matchesNativeDuration(source, duration) &&
            source.data.getInt(GTORecipeDataKeys.MODULE) == 2 && source.data.getInt(GTRecipeDataKeys.EBF_TEMP) > 0 &&
            source.itemInputs.ingredients().count(ChemicalDistortRecipes::isNanite) == 1 &&
            source.itemOutputs.ingredients().count(ChemicalDistortRecipes::isNanite) == 1 &&
            source.itemInputs.size() == items + 1 && source.fluidInputs.size() == fluids &&
            items <= HyperdimensionalBiochemicalRecipeTypeRegistration.ITEM_INPUTS && source.conditions.isEmpty()) {
            "Unexpected native biochemical batch contract: $id"
        }
        return Batch(name, source, eut)
    }

    override fun recipeCount(): Int = sources.size + batches.size

    override fun rawId(index: Int): ResourceLocation {
        if (index >= sources.size) {
            return ResourceLocation.parse("gtohjs:biochemical_batch/${batches[index - sources.size].name}")
        }
        val id = sources[index].source.id
        return ResourceLocation.parse("gtohjs:hyperdimensional_biochemical/${id.namespace}/${id.path}")
    }

    override fun recipeType(index: Int): RecipeType =
        checkNotNull(HyperdimensionalBiochemicalRecipeTypeRegistration.definition()) {
            "Hyperdimensional biochemical recipe type is unavailable"
        }

    override fun configure(builder: RecipeBuilder, index: Int) {
        if (index >= sources.size) {
            val batch = batches[index - sources.size]
            val source = batch.source
            builder.itemInputs.addAll(batchItemInputs(source.itemInputs))
            builder.itemOutputs.addAll(ChemicalDistortRecipes.withoutNanites(source.itemOutputs))
            builder.fluidInputs.addAll(source.fluidInputs)
            builder.fluidOutputs.addAll(source.fluidOutputs)
            builder.addCondition(source.conditions.asList())
            source.recipeExtensions.forEach { builder.addExtension(it) }
            source.tickRecipeExtensions.forEach { builder.addTickExtension(it) }
            source.data.clone().fastForEach { key, value ->
                if (key !== GTORecipeDataKeys.MODULE && key !== GTRecipeDataKeys.EBF_TEMP &&
                    key !== GTORecipeDataKeys.FILTER_CASING) builder.addData(key, value)
            }
            builder.addData(GTORecipeDataKeys.FILTER_CASING, 2)
            // These are exclusive nanite-center batches, not the half-duration source families.
            builder.EUt(batch.eut).duration(source.duration)
                .priority(source.priority).chanceFunction(source.chanceFunction)
            return
        }
        val entry = sources[index]
        val source = entry.source
        builder.itemInputs.addAll(source.itemInputs)
        builder.itemOutputs.addAll(source.itemOutputs)
        builder.fluidInputs.addAll(source.fluidInputs)
        builder.fluidOutputs.addAll(source.fluidOutputs)
        builder.notConsumable(entry.family.marker)
        builder.addCondition(source.conditions.asList())
        source.recipeExtensions.forEach { builder.addExtension(it) }
        source.tickRecipeExtensions.forEach { builder.addTickExtension(it) }
        source.data.clone().fastForEach { key, value ->
            if (!entry.family.removeRadiation || key !== GTORecipeDataKeys.RADIOACTIVITY) {
                builder.addData(key, value)
            }
        }
        builder.duration((source.duration / 2).coerceAtLeast(1)).EUt(source.eut)
            .priority(source.priority).tier(source.tier).chanceFunction(source.chanceFunction)
    }

    override fun accept(recipe: GTRecipeDefinition, index: Int) {
        if (index >= sources.size) {
            check(accepted.size == index) { "Biochemical batch registration order changed" }
            validateBatch(recipe, index)
            accepted.add(recipe)
            return
        }
        val entry = sources[index]
        val source = entry.source
        val inputCount = source.itemInputs.size()
        check(accepted.size == index && recipe.eut == source.eut &&
            recipe.duration == (source.duration / 2).coerceAtLeast(1) &&
            recipe.tier == source.tier && recipe.priority == source.priority &&
            recipe.chanceFunction === source.chanceFunction && recipe.itemInputs.size() == inputCount + 1 &&
            (!entry.family.removeRadiation || !recipe.data.containsKey(GTORecipeDataKeys.RADIOACTIVITY))) {
            "Invalid derived biochemical recipe: ${recipe.id}"
        }
        ChemicalDistortRecipes.validateContents(source.itemInputs, recipe.itemInputs.range(0, inputCount))
        ChemicalDistortRecipes.validateContents(source.itemOutputs, recipe.itemOutputs)
        ChemicalDistortRecipes.validateContents(source.fluidInputs, recipe.fluidInputs)
        ChemicalDistortRecipes.validateContents(source.fluidOutputs, recipe.fluidOutputs)
        val alternatives = recipe.itemInputs.ingredient(inputCount).items
        check(recipe.itemInputs.chance(inputCount) == 0 && recipe.itemInputs.amount(inputCount) == 1L &&
            alternatives.size == 1 &&
            alternatives[0].item === entry.family.marker.get()) {
            "Missing nonconsumable biochemical marker: ${recipe.id}"
        }
        check(source.conditions.contentEquals(recipe.conditions) &&
            source.recipeExtensions.contentEquals(recipe.recipeExtensions) &&
            source.tickRecipeExtensions.contentEquals(recipe.tickRecipeExtensions)) {
            "Biochemical conditions/extensions changed: ${source.id}"
        }
        validateData(entry, recipe)
        accepted.add(recipe)
    }

    private fun batchItemInputs(source: ContentList): ContentList {
        val inputs = ChemicalDistortRecipes.withoutNanites(source)
        val result = inputs.toBuilder()
        for (index in 0 until inputs.size()) {
            val ingredient = inputs.ingredient(index)
            val alternatives = ingredient.items
            if (alternatives.size == 1 && alternatives[0].`is`(GTOItems.GLACIO_SPIRIT.get())) {
                // Exclusive stem-cell batches always consume the shard.
                result.set(index, ingredient, inputs.amount(index), ContentList.MAX_CHANCE, 0)
            }
        }
        return result.build()
    }

    private fun validateBatch(recipe: GTRecipeDefinition?, index: Int) {
        val batch = batches[index - sources.size]
        val source = batch.source
        val id = RecipeBuilder.getTypeID(rawId(index), recipeType(index))
        check(recipe != null && recipe.registered && id == recipe.id &&
            recipe.recipeType === recipeType(index) && recipe.eut == batch.eut &&
            recipe.tier == GTUtil.getTierByVoltage(batch.eut).toInt() &&
            recipe.duration == source.duration && recipe.priority == source.priority &&
            recipe.chanceFunction === source.chanceFunction && !recipe.data.containsKey(GTORecipeDataKeys.MODULE) &&
            !recipe.data.containsKey(GTRecipeDataKeys.EBF_TEMP) && recipe.data.getInt(GTORecipeDataKeys.FILTER_CASING) == 2) {
            "Invalid exclusive biochemical batch: $id"
        }
        ChemicalDistortRecipes.validateContents(batchItemInputs(source.itemInputs), recipe.itemInputs)
        ChemicalDistortRecipes.validateContents(
            ChemicalDistortRecipes.withoutNanites(source.itemOutputs), recipe.itemOutputs)
        ChemicalDistortRecipes.validateContents(source.fluidInputs, recipe.fluidInputs)
        ChemicalDistortRecipes.validateContents(source.fluidOutputs, recipe.fluidOutputs)
        check(source.conditions.contentEquals(recipe.conditions) &&
            source.recipeExtensions.contentEquals(recipe.recipeExtensions) &&
            source.tickRecipeExtensions.contentEquals(recipe.tickRecipeExtensions)) {
            "Biochemical batch conditions/extensions changed: $id"
        }
        source.data.fastForEach { key, value ->
            if (key === GTORecipeDataKeys.MODULE || key === GTRecipeDataKeys.EBF_TEMP ||
                key === GTORecipeDataKeys.FILTER_CASING) return@fastForEach
            check(recipe.data.containsKey(key) && value == recipe.data.get(key)) { "Biochemical batch data changed: $id / $key" }
        }
    }

    private fun validateData(entry: Entry, recipe: GTRecipeDefinition) {
        entry.source.data.fastForEach { key, value ->
            if (entry.family.removeRadiation && key === GTORecipeDataKeys.RADIOACTIVITY) return@fastForEach
            check(recipe.data.containsKey(key) && value == recipe.data.get(key)) {
                "Native biochemical data changed: ${recipe.id} / $key"
            }
        }
    }

    override fun complete() {
        check(accepted.size == recipeCount()) { "Incomplete biochemical recipe family" }
        ModLog.info("Registered {} derived biochemical recipes and {} exclusive batches; native recipes preserved",
            sources.size, batches.size)
    }

    override fun validateFinalized() {
        complete()
        for ((source) in sources) {
            check(RecipeBuilder.get(source.id) === source && source.recipeType.recipes[source.id] === source) {
                "Native biochemical recipe was removed: ${source.id}"
            }
        }
        for (index in sources.size until recipeCount()) {
            validateBatch(accepted[index], index)
            val source = batches[index - sources.size].source
            check(RecipeBuilder.get(source.id) === source && source.recipeType.recipes[source.id] === source &&
                source.data.getInt(GTORecipeDataKeys.MODULE) == 2 && source.data.getInt(GTRecipeDataKeys.EBF_TEMP) > 0) {
                "Native nanite-center recipe was modified or removed: ${source.id}"
            }
        }
    }
}
