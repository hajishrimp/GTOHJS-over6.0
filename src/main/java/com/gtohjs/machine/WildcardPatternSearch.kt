package com.gtohjs.machine

import appeng.api.stacks.AEFluidKey
import appeng.api.stacks.AEItemKey
import appeng.api.stacks.AEKey
import appeng.api.stacks.GenericStack
import appeng.crafting.pattern.AEProcessingPattern
import com.gto.recipesearch.IntLongMap
import com.gregtechceu.gtceu.api.data.chemical.material.Material
import com.gregtechceu.gtceu.api.recipe.GTRecipeDefinition
import com.gregtechceu.gtceu.api.recipe.GTRecipeType
import com.gregtechceu.gtceu.api.recipe.content.ContentList
import com.gregtechceu.gtceu.api.recipe.handler.IO
import com.gregtechceu.gtceu.api.recipe.handler.RecipeHandlerUnit
import com.gto.datasynclib.util.holder.ObjHolder
import com.gtolib.api.ae2.MyPatternDetailsHelper
import com.gtolib.api.ae2.stacks.TagPrefixKey
import com.hepdd.gtmthings.common.item.VirtualItemProviderBehavior
import com.hepdd.gtmthings.data.CustomItems
import it.unimi.dsi.fastutil.ints.IntSet
import it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap
import java.util.*
import java.util.function.BiPredicate
import kotlin.math.max
import kotlin.math.min

/** Compiles wildcard templates and matches them against the source slot's recipe inputs. */
internal class WildcardPatternSearch(
    private val sharedSearchHandlers: Array<out RecipeHandlerUnit?>, private val blacklistedAltProcessableItemIds: IntSet,
    private val blacklistedAltProcessableFluidIds: IntSet
) {
    fun newContext(selectedType: GTRecipeType?, availableTypes: MutableCollection<GTRecipeType?>?): SearchContext {
        return WildcardPatternSearch.SearchContext(sharedSearchHandlers, selectedType, availableTypes)
    }

    fun validatePattern(
        inputMap: IntLongMap?, sparseOutput: Array<out GenericStack?>,
        context: SearchContext, maxItemsOutput: Int, maxFluidsOutput: Int
    ): AEProcessingPattern? {
        val valid = ObjHolder<GTRecipeDefinition?>()
        if (context.selectedType == null) {
            if (!context.availableTypes.isEmpty()) {
                for (rt in context.availableTypes) {
                    if (context.searchRecipe(
                            rt,
                            inputMap,
                            BiPredicate { u: RecipeHandlerUnit?, r: GTRecipeDefinition? ->
                                if (checkProb(r!!)) {
                                    valid.value = r
                                    context.selectedType = r.recipeType
                                    return@BiPredicate true
                                }
                                false
                            })
                    ) break
                }
            }
        } else {
            context.searchRecipe(
                context.selectedType,
                inputMap,
                BiPredicate { u: RecipeHandlerUnit?, r: GTRecipeDefinition? ->
                    if (checkProb(r!!)) {
                        valid.value = r
                        return@BiPredicate true
                    }
                    false
                })
        }
        if (valid.value == null) return null
        val outPattern: AEProcessingPattern?
        if (context.converted.containsKey(valid.value)) {
            outPattern = context.converted.get(valid.value)
        } else {
            outPattern = MyPatternDetailsHelper.convertFromGTRecipe(valid.value, maxItemsOutput, maxFluidsOutput)
            context.converted.put(valid.value, outPattern)
        }
        // outPattern的output 需要包含 sparseOutput的所有东西
        if (outPattern != null) {
            val outSparse = outPattern.getSparseOutputs()
            for (required in sparseOutput) {
                val reqStack = checkNotNull(required)
                var found = false
                for (outStack in outSparse) {
                    if (reqStack.what() === outStack.what() && reqStack.amount() <= outStack.amount()) {
                        found = true
                    }
                    val key = outStack.what()
                    if (key is AEItemKey) {
                        val id: Int = key.getUid()
                        if (blacklistedAltProcessableItemIds.contains(id)) {
                            return null
                        }
                    } else if (key is AEFluidKey) {
                        val id: Int = key.getUid()
                        if (blacklistedAltProcessableFluidIds.contains(id)) {
                            return null
                        }
                    }
                }
                if (!found) {
                    return null
                }
            }
            return outPattern
        }
        return null
    }

    private fun checkProb(recipe: GTRecipeDefinition): Boolean {
        val items = recipe.itemInputs
        for (index in 0 until items.size()) {
            val chance = items.chance(index)
            if (chance != ContentList.MAX_CHANCE && chance != 0) return false
        }
        val fluids = recipe.fluidInputs
        for (index in 0 until fluids.size()) {
            val chance = fluids.chance(index)
            if (chance != ContentList.MAX_CHANCE && chance != 0) return false
        }
        return true
    }

    private class SearchRecipeHandlerUnit : RecipeHandlerUnit(IO.IN, null) {
        private var inputMap: IntLongMap? = IntLongMap.EMPTY

        fun use(inputMap: IntLongMap?) {
            this.inputMap = inputMap
        }

        fun clear() {
            this.inputMap = IntLongMap.EMPTY
        }

        override fun getSearchMap(type: GTRecipeType): IntLongMap? {
            return inputMap
        }
    }

    internal class SearchContext(
        private val sharedSearchHandlers: Array<out RecipeHandlerUnit?>, var selectedType: GTRecipeType?,
        availableTypes: MutableCollection<GTRecipeType?>?
    ) {
        private val sharedInputCache = Reference2ObjectOpenHashMap<GTRecipeType?, Array<IntLongMap?>?>()
        private val searchHolder = SearchRecipeHandlerUnit()
        val converted: MutableMap<GTRecipeDefinition?, AEProcessingPattern?> =
            IdentityHashMap<GTRecipeDefinition?, AEProcessingPattern?>()
        private val tagKeys: MutableMap<TagPrefixKey?, AEKey?> = HashMap<TagPrefixKey?, AEKey?>()
        val availableTypes: MutableList<GTRecipeType?>

        init {
            this.availableTypes =
                if (availableTypes == null) mutableListOf<GTRecipeType?>() else availableTypes.stream()
                    .filter { obj: GTRecipeType? -> Objects.nonNull(obj) }.toList()
        }

        fun nextMaterial() {
            tagKeys.clear()
        }

        fun resolve(prefix: TagPrefixKey, material: Material?): AEKey? {
            if (!tagKeys.containsKey(prefix)) tagKeys.put(prefix, prefix.getFromMaterial(material))
            return tagKeys.get(prefix)
        }

        fun searchRecipe(
            type: GTRecipeType?,
            inputMap: IntLongMap?,
            canHandle: BiPredicate<RecipeHandlerUnit?, GTRecipeDefinition?>?
        ): Boolean {
            searchHolder.use(inputMap)
            try {
                return searchHolder.findRecipe(type, canHandle)
            } finally {
                searchHolder.clear()
            }
        }

        fun prepareWorkingInput(type: GTRecipeType, wildcardInput: IntLongMap, slotIndex: Int): IntLongMap {
            var cachedInputs = sharedInputCache.get(type)
            if (cachedInputs == null) {
                cachedInputs = arrayOfNulls<IntLongMap>(sharedSearchHandlers.size)
                sharedInputCache.put(type, cachedInputs)
            }
            val sourceIndex = max(0, min(slotIndex, sharedSearchHandlers.size - 1))
            var cachedInput = cachedInputs[sourceIndex]
            if (cachedInput == null) {
                cachedInput = IntLongMap()
                sharedSearchHandlers[sourceIndex]!!.getSearchMap(type).addTo(cachedInput)
                cachedInputs[sourceIndex] = cachedInput
            }
            val workingInput = IntLongMap()
            cachedInput.addTo(workingInput)
            wildcardInput.addTo(workingInput)
            return workingInput
        }
    }

    @JvmRecord
    private data class TagPrefixRequirement(val key: TagPrefixKey, val amount: Long)

    internal class WildcardPatternTemplate(pattern: AEProcessingPattern) {
        private val fixedInputKeys: Array<GenericStack>
        private val tagInputs: Array<TagPrefixRequirement>
        private val fixedOutputKeys: Array<GenericStack?>
        private val tagOutputs: Array<TagPrefixRequirement>
        private val fixedInputCache = Reference2ObjectOpenHashMap<GTRecipeType?, IntLongMap>()
        private var fixedInputGeneration = GTRecipeType.searchGeneration()

        init {
            val fixedInputs = ArrayList<GenericStack>()
            val inputTags = ArrayList<TagPrefixRequirement>()
            for (stack in pattern.getSparseInputs()) {
                val key = stack.what()
                if (key is TagPrefixKey) {
                    inputTags.add(TagPrefixRequirement(key, stack.amount()))
                } else {
                    fixedInputs.add(stack)
                }
            }
            fixedInputKeys = fixedInputs.toTypedArray()
            tagInputs = inputTags.toTypedArray()

            val fixedOutputs = ArrayList<GenericStack>()
            val outputTags = ArrayList<TagPrefixRequirement>()
            for (stack in pattern.getSparseOutputs()) {
                val key = stack.what()
                if (key is TagPrefixKey) {
                    outputTags.add(TagPrefixRequirement(key, stack.amount()))
                } else {
                    fixedOutputs.add(stack)
                }
            }
            tagOutputs = outputTags.toTypedArray()
            fixedOutputKeys = fixedOutputs.toTypedArray()
        }

        fun tryBuildSearchMap(material: Material?, context: SearchContext, sourceIndex: Int): IntLongMap? {
            val activeType: GTRecipeType? = getCurrentSearchType(context)
            if (activeType == null) {
                return null
            }
            val generation = GTRecipeType.searchGeneration()
            if (fixedInputGeneration != generation) {
                fixedInputCache.clear()
                fixedInputGeneration = generation
            }
            val wildcardInput = fixedInputCache.computeIfAbsent(activeType) { buildFixedInputMap(activeType) }
            val working = context.prepareWorkingInput(activeType, wildcardInput, sourceIndex)
            for (requirement in tagInputs) {
                val what = context.resolve(requirement.key, material)
                if (what == null) {
                    return null
                }
                addSearchKey(activeType, working, what)
            }
            return working
        }

        fun tryResolveOutputs(material: Material?, context: SearchContext): Array<GenericStack?>? {
            val resolvedOutputs = fixedOutputKeys.copyOf<GenericStack?>(fixedOutputKeys.size + tagOutputs.size)
            for (i in tagOutputs.indices) {
                val requirement = tagOutputs[i]
                val what = context.resolve(requirement.key, material)
                if (what == null) {
                    return null
                }
                resolvedOutputs[fixedOutputKeys.size + i] = GenericStack(what, requirement.amount)
            }
            return resolvedOutputs
        }

        private fun buildFixedInputMap(type: GTRecipeType): IntLongMap {
            val map = IntLongMap()
            for (stack in fixedInputKeys) {
                addSearchKey(type, map, stack.what())
            }
            return map
        }
    }

    companion object {
        private fun addSearchKey(type: GTRecipeType, map: IntLongMap, key: AEKey?) {
            val normalized = normalizeSearchKey(key)
            if (normalized != null) {
                type.convertKey(normalized, Int.MAX_VALUE.toLong(), map)
            }
        }

        private fun normalizeSearchKey(key: AEKey?): AEKey? {
            if (key is AEItemKey && key.getItem() === CustomItems.VIRTUAL_ITEM_PROVIDER.get() && key.getTag() != null &&
                key.getTag()!!.contains("n")
            ) {
                val virtualItem = VirtualItemProviderBehavior.getVirtualItem(key.getReadOnlyStack())
                if (virtualItem.isEmpty()) {
                    return null
                }
                return AEItemKey.of(virtualItem)
            }
            return key
        }

        private fun getCurrentSearchType(context: SearchContext): GTRecipeType? {
            if (context.selectedType != null) return context.selectedType
            return if (context.availableTypes.isEmpty()) null else context.availableTypes.get(0)
        }
    }
}
