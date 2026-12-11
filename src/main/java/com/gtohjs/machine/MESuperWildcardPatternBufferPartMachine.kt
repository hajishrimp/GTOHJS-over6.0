package com.gtohjs.machine

import appeng.api.crafting.IPatternDetails
import appeng.api.networking.crafting.ICraftingProvider
import appeng.api.stacks.AEFluidKey
import appeng.api.stacks.AEItemKey
import appeng.api.stacks.KeyCounter
import appeng.crafting.pattern.AEProcessingPattern
import appeng.crafting.pattern.ProcessingPatternItem
import com.gregtechceu.gtceu.api.blockentity.MetaMachineBlockEntity
import com.gregtechceu.gtceu.api.data.chemical.ChemicalHelper
import com.gregtechceu.gtceu.api.data.chemical.material.Material
import com.gregtechceu.gtceu.api.item.MetaMachineItem
import com.gregtechceu.gtceu.api.machine.MachineDefinition
import com.gregtechceu.gtceu.api.machine.feature.multiblock.IMultiController
import com.gregtechceu.gtceu.api.machine.feature.multiblock.IMultiPart
import com.gregtechceu.gtceu.api.machine.multiblock.MultiblockControllerMachine
import com.gregtechceu.gtceu.api.recipe.GTRecipeType
import com.gregtechceu.gtceu.api.recipe.handler.IO
import com.gregtechceu.gtceu.api.recipe.handler.RecipeHandlerUnit
import com.gregtechceu.gtceu.api.registry.GTRegistries
import com.gregtechceu.gtceu.api.transfer.key.KeyInventory
import com.gregtechceu.gtceu.api.transfer.key.Keys
import com.gregtechceu.gtceu.api.transfer.key.StackInventory
import com.gregtechceu.gtceu.uipro.Level
import com.gregtechceu.gtceu.uipro.UIElement
import com.gregtechceu.gtceu.uipro.elements.StatusPanel
import com.gregtechceu.gtceu.uipro.styletemplate.UISizes
import com.gto.datasynclib.annotations.SaveToDisk
import com.gtocore.common.machine.multiblock.part.ae.MEPatternPartMachine
import com.gtocore.config.GTOConfig
import com.gtocore.common.machine.multiblock.part.ae.PatternBufferType
import com.gtohjs.machine.wildcard.*
import com.gtohjs.machine.wildcard.WildcardRebuildScheduler.cached
import com.gtohjs.machine.wildcard.WildcardRebuildScheduler.epoch
import com.gtohjs.machine.wildcard.WildcardRebuildScheduler.remember
import com.gtohjs.util.ModLog
import com.gtolib.api.ae2.MyPatternDetailsHelper
import com.gtolib.api.ae2.pattern.IParallelPatternDetails
import com.gtolib.api.recipe.RecipeType
import com.lowdragmc.lowdraglib.gui.widget.Widget
import com.lowdragmc.lowdraglib.misc.ItemStackTransfer
import it.unimi.dsi.fastutil.ints.Int2ReferenceOpenHashMap
import it.unimi.dsi.fastutil.ints.IntOpenHashSet
import it.unimi.dsi.fastutil.ints.IntSet
import it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet
import net.minecraft.nbt.CompoundTag
import net.minecraft.nbt.ListTag
import net.minecraft.nbt.NbtIo
import net.minecraft.nbt.StringTag
import net.minecraft.network.chat.Component
import net.minecraft.resources.ResourceLocation
import net.minecraft.world.item.ItemStack
import net.minecraftforge.fluids.FluidStack
import java.io.*
import java.util.*
import java.util.function.BooleanSupplier
import kotlin.math.max
import kotlin.math.min

/**
 * A multi-slot variant of GTOCore's wildcard pattern provider.
 *
 *
 * The implementation intentionally follows GTOCore's wildcard search and
 * blacklist behavior, but takes its capacity from the dedicated HJS config.
 * Each generated detail is associated with the source pattern slot so a
 * multi-slot provider routes crafting pushes to the correct internal slot.
 */
class MESuperWildcardPatternBufferPartMachine(holder: MetaMachineBlockEntity, type: PatternBufferType) :
    MEOutputCapablePatternBufferPartMachine(holder, type) {
    private var published = PublishedPatterns.Companion.EMPTY
    private val rebuildCoordinator: WildcardRebuildCoordinator?
    private var loaded = false

    @field:SaveToDisk
    private var autoDetectedRecipeType = false
    private var scannedPatterns = 0

    @field:SaveToDisk
    private var patternPriority = 0

    @field:SaveToDisk
    private var maxFluidsOutput = 1

    @field:SaveToDisk
    private var maxItemsOutput = 1

    @field:SaveToDisk
    private val blacklistedItems: StackInventory

    @field:SaveToDisk
    private val blacklistedItemsStorageTransfer: ItemStackTransfer

    @field:SaveToDisk
    private val blacklistedFluids: KeyInventory<AEFluidKey>

    @field:SaveToDisk
    private val blacklistedAltProcessableMachines: StackInventory

    @field:SaveToDisk
    private val blacklistedAltProcessableMachinesStorageTransfer: ItemStackTransfer
    private val blacklistedMaterials = Int2ReferenceOpenHashMap<Material?>()
    private val blacklistedMaterialSet = ReferenceOpenHashSet<Material?>()
    private val blacklistedAltProcessableItemIds: IntSet = IntOpenHashSet()
    private val blacklistedAltProcessableFluidIds: IntSet = IntOpenHashSet()
    private val search: WildcardPatternSearch
    private val sourceSlotHints: MutableMap<IPatternDetails?, Int?> = HashMap<IPatternDetails?, Int?>()

    @JvmRecord
    private data class PublishedPatterns(
        val patterns: List<IPatternDetails>,
        val routes: PatternRoutes<IPatternDetails>?
    ) {
        companion object {
            val EMPTY = PublishedPatterns(emptyList(), PatternRoutes<IPatternDetails>())
        }
    }

    init {
        blacklistedItems = StackInventory(18)
        blacklistedItemsStorageTransfer = ItemStackTransfer(36)
        blacklistedFluids = KeyInventory.fluids(18, 1)
        blacklistedAltProcessableMachines = StackInventory(6)
        blacklistedAltProcessableMachinesStorageTransfer = ItemStackTransfer(6)


        for (internalSlot in getInternalInventory()) {
            internalSlot.shareTank.addChangedListener(Runnable { this.requestPatternUpdate() })
            val requestPatternUpdateIfUnlocked = Runnable {
                if (!internalSlot.isLock()) {
                    requestPatternUpdate()
                }
            }
            internalSlot.circuitInventory.addChangedListener(requestPatternUpdateIfUnlocked)
            internalSlot.shareInventory.addChangedListener(requestPatternUpdateIfUnlocked)
            internalSlot.setShouldLockRecipe(false)
        }
        shareInventory.addChangedListener(Runnable { this.requestPatternUpdate() })
        circuitInventorySimulated.addChangedListener(Runnable { this.requestPatternUpdate() })
        shareTank.addChangedListener(Runnable { this.requestPatternUpdate() })
        val sharedSearchHandlers = getInternalInventory().map { slot ->
                RecipeHandlerUnit.of(
                    IO.IN,
                    slot.circuitInventory, slot.shareInventory, slot.shareTank,
                    circuitInventorySimulated, shareInventory, shareTank
                )
            }
            .toTypedArray()
        search = WildcardPatternSearch(
            sharedSearchHandlers, blacklistedAltProcessableItemIds,
            blacklistedAltProcessableFluidIds
        )
        rebuildCoordinator = WildcardRebuildCoordinator(object : WildcardRebuildCoordinator.Driver {
            override fun isAttached(): Boolean {
                return loaded && !isRemote()
            }

            override fun createTask(revision: Long, epoch: Long): WildcardRebuildCoordinator.Task? {
                if (getGrid() == null) return null
                return RebuildTask(revision, epoch)
            }

            override fun clearPublished() {
                published = PublishedPatterns.Companion.EMPTY
                scannedPatterns = 0
                if (loaded) ICraftingProvider.requestUpdate(getMainNode())
            }

            override fun rebuildFailed(error: Exception) {
                ModLog.errorf("Wildcard pattern rebuild failed at {}; retrying with backoff", getPos(), error)
            }

            override fun published() {
                ICraftingProvider.requestUpdate(getMainNode())
            }
        }, WildcardRebuildScheduler.HOST)
    }

    override fun getPatternPriority(): Int {
        return patternPriority
    }

    fun setPatternPriority(value: Int) {
        if (patternPriority != value) {
            patternPriority = value
            requestPatternUpdate()
        }
    }

    fun getMaxFluidsOutput(): Int {
        return maxFluidsOutput
    }

    fun getMaxItemsOutput(): Int {
        return maxItemsOutput
    }

    override fun patternFilter(stack: ItemStack): Boolean {
        val f = stack.getItem() is ProcessingPatternItem
        if (!f) return false
        return MEPatternPartMachine.checkDuplicatedPattern(this, stack)
    }

    override fun decodePattern(stack: ItemStack, index: Int): IPatternDetails? {
        val pattern = MyPatternDetailsHelper.decodePattern(stack, holder, getGrid())
        if (pattern == null) return null
        return IParallelPatternDetails.of(pattern, getLevel(), 1L)
    }

    override fun onLoad() {
        super.onLoad()
        loaded = true
        loadBlacklistData()
    }

    override fun onUnload() {
        loaded = false
        rebuildCoordinator!!.detach()
        super.onUnload()
    }

    override fun onMachineRemoved() {
        loaded = false
        rebuildCoordinator!!.detach()
        super.onMachineRemoved()
    }

    override fun removedFromController(controller: IMultiController) {
        super.removedFromController(controller)
        requestPatternUpdate()
    }

    override fun setRecipeType(type: GTRecipeType?) {
        autoDetectedRecipeType = false
        super.setRecipeType(type)
        requestPatternUpdate()
    }

    override fun setAvailableRecipeTypes(types: Array<out GTRecipeType>) {
        super.setAvailableRecipeTypes(types)
        requestPatternUpdate()
    }

    override fun addedToController(controller: IMultiController) {
        super.addedToController(controller)
        requestPatternUpdate()
    }

    override fun onDetailsPostInit() {
        requestPatternUpdate()
    }

    override fun onPatternChange(index: Int) {
        super.onPatternChange(index)
        requestPatternUpdate()
    }

    private fun requestPatternUpdate() {
        // Native constructors may invoke an override before subclass initialization.
        if (rebuildCoordinator == null || isRemote()) return
        rebuildCoordinator.request()
    }

    override fun pushPattern(patternDetails: IPatternDetails, inputHolder: Array<out KeyCounter>): Boolean {
        rebuildCoordinator!!.ensureCurrent()
        if (!rebuildCoordinator.isPublished()) return false
        return rebuildCoordinator.batchPushChanges(BooleanSupplier {
            val snapshot = published
            val sourceIndex = snapshot.routes!!.source(patternDetails)
            if (sourceIndex != null && sourceIndex >= 0 && sourceIndex < getInternalInventory().size) {
                return@BooleanSupplier getInternalInventory()[sourceIndex].pushPattern(patternDetails, inputHolder)
            }
            val sourceSlot = getDetailsSlotMap()[patternDetails]
            sourceSlot != null && sourceSlot.pushPattern(patternDetails, inputHolder)
        })
    }

    fun setMaxFluidsOutput(integer: Int) {
        val last = this.maxFluidsOutput
        maxFluidsOutput = max(0, integer)
        if (last != this.maxFluidsOutput) {
            requestPatternUpdate()
        }
    }

    fun setMaxItemsOutput(integer: Int) {
        val last = this.maxItemsOutput
        maxItemsOutput = max(0, integer)
        if (last != this.maxItemsOutput) {
            requestPatternUpdate()
        }
    }

    fun loadBlacklistData() {
        blacklistedMaterials.clear()
        blacklistedMaterialSet.clear()
        blacklistedAltProcessableItemIds.clear()
        blacklistedAltProcessableFluidIds.clear()
        val itemSlots = blacklistedItems.slots
        for (i in 0 until itemSlots) {
            val stack = blacklistedItems.getStackInSlot(i)
            if (stack.isEmpty) continue
            val contents = ChemicalHelper.getMaterialStack(stack)
            if (!contents.isEmpty) {
                val mat = contents.material()
                blacklistedMaterials.put(i, mat)
                blacklistedMaterialSet.add(mat)
            }
        }
        for (i in 0 until blacklistedFluids.size()) {
            val fluid = blacklistedFluids.keyAt(i) ?: continue
            val mat = ChemicalHelper.getMaterial(fluid.fluid) ?: continue
            blacklistedMaterials.put(itemSlots + i, mat)
            blacklistedMaterialSet.add(mat)
        }
        for (i in 0 until blacklistedAltProcessableMachines.slots) {
            val item = blacklistedAltProcessableMachines.getStackInSlot(i).item as? MetaMachineItem ?: continue
            val definition: MachineDefinition? = item.getDefinition()
            val recipeTypes = if (definition == null) null else definition.getRecipeTypes()
            if (recipeTypes == null) continue
            for (rt in recipeTypes) {
                if (rt !is RecipeType) continue
                blacklistedAltProcessableItemIds.addAll(rt.itemsCanBeProduced)
                blacklistedAltProcessableFluidIds.addAll(rt.fluidsCanBeProduced)
            }
        }
        requestPatternUpdate()
    }

    private fun sourcePatterns(): List<IPatternDetails> {
        val patterns: List<IPatternDetails> = super.getAvailablePatterns()
        return if (patterns.isEmpty()) readInv() else patterns
    }

    override fun getAvailablePatterns(): List<IPatternDetails> {
        if (rebuildCoordinator == null || !loaded) return emptyList()
        rebuildCoordinator.ensureCurrent()
        return if (rebuildCoordinator.isPublished()) published.patterns else emptyList()
    }

    /** Item serialization intentionally omits locked catalysts; read active handlers. */
    @Throws(IOException::class)
    private fun cacheKey(context: WildcardPatternSearch.SearchContext): WildcardCacheKey? {
        val selected: ResourceLocation? = recipeTypeId(context.selectedType)
        if (context.selectedType != null && selected == null) return null
        val types = ListTag()
        for (type in context.availableTypes) {
            val id: ResourceLocation? = recipeTypeId(type)
            if (id == null) return null
            types.add(StringTag.valueOf(id.toString()))
        }
        val tag = CompoundTag()
        tag.put("patterns", getPatternInventory().serializeNBT())
        tag.put("sharedItems", shareInventory.storage.serializeNBT())
        tag.put("sharedCircuit", circuitInventorySimulated.storage.serializeNBT())
        tag.put("sharedFluids", shareTank.storage.serializeNBT())
        val slots = ListTag()
        for (slot in getInternalInventory()) {
            val contents = CompoundTag()
            contents.put("circuit", slot.circuitInventory.storage.serializeNBT())
            contents.put("items", slot.shareInventory.storage.serializeNBT())
            contents.put("fluids", slot.shareTank.storage.serializeNBT())
            slots.add(contents)
        }
        tag.put("privateSlots", slots)
        tag.put("materialItems", blacklistedItems.serializeNBT())
        tag.put("materialFluids", blacklistedFluids.serializeNBT())
        tag.put("alternativeMachines", blacklistedAltProcessableMachines.serializeNBT())
        tag.putInt("itemOutputLimit", maxItemsOutput)
        tag.putInt("fluidOutputLimit", maxFluidsOutput)
        tag.putInt("capacity", getInternalInventory().size)
        tag.putLong("epoch", epoch())
        tag.putString("selectedType", if (selected == null) "" else selected.toString())
        tag.put("availableTypes", types)
        return WildcardCacheKey(encodeTag(tag))
    }

    /** One source slot/material pair, or one cached pattern restoration, per step. */
    private inner class RebuildTask(private val revision: Long, private val epoch: Long) :
        WildcardRebuildCoordinator.Task {
        private val key: WildcardCacheKey?
        private val selection: WildcardRecipeSelection<GTRecipeType?>
        private val context: WildcardPatternSearch.SearchContext
        private val templates: Array<WildcardPatternSearch.WildcardPatternTemplate?>
        private val templateSlots: IntArray
        private val materials: MutableIterator<Material?>
        private val result = ArrayList<IPatternDetails>()
        private val routes = PatternRoutes<IPatternDetails>()
        private val encoded: MutableList<EncodedWildcardPattern?> = ArrayList<EncodedWildcardPattern?>()
        private val hit: WildcardCacheEntry?
        private val started = System.nanoTime()
        private var material: Material? = null
        private var slot = 0
        private var restored = 0
        private var payloadBytes: Long = 0
        private var cacheable = true
        private var cancelled = false

        init {
            selection = WildcardRecipeSelection.forRebuild<GTRecipeType?>(recipeType, autoDetectedRecipeType)
            context = search.newContext(selection.requestedType, getRecipeTypes())
            try {
                key = cacheKey(context)
            } catch (error: IOException) {
                throw UncheckedIOException(error)
            }
            hit = if (key == null) null else cached(key)
            if (hit != null) {
                templates = arrayOfNulls<WildcardPatternSearch.WildcardPatternTemplate>(0)
                templateSlots = IntArray(0)
                materials = Collections.emptyIterator<Material?>()
                if (hit.selectedType != null) {
                    val selectedId = ResourceLocation.tryParse(hit.selectedType)
                    checkNotNull(selectedId) { "Invalid cached recipe type id" }
                    context.selectedType = GTRegistries.RECIPE_TYPES.get(selectedId)
                    checkNotNull(context.selectedType) { "Cached recipe type no longer exists" }
                }
            } else {
                val patterns = sourcePatterns()
                templates = arrayOfNulls<WildcardPatternSearch.WildcardPatternTemplate>(patterns.size)
                templateSlots = IntArray(patterns.size)
                for (i in patterns.indices) {
                    val pattern = patterns.get(i)
                    if (pattern is AEProcessingPattern) {
                        templates[i] = WildcardPatternSearch.WildcardPatternTemplate(pattern)
                        val source = getDetailsSlotMap()[pattern]
                        templateSlots[i] =
                            (if (source != null) source.index else sourceSlotHints.getOrDefault(pattern, -1))!!
                    } else {
                        templateSlots[i] = -1
                    }
                }
                materials = GTRegistries.MATERIALS.values().iterator()
            }
        }

        override fun advance(): Boolean {
            if (cancelled || !rebuildCoordinator!!.isCurrent(revision, epoch)) return false
            try {
                if (hit != null) {
                    if (restored < hit.patterns.size) {
                        val cached = hit.patterns.get(restored++)
                        val definition = AEItemKey.fromTag(decodeTag(cached.payload()))
                        checkNotNull(definition) { "Invalid cached AE pattern" }
                        addPattern(AEProcessingPattern(definition), cached.sourceSlot, false)
                        return false
                    }
                    return publish()
                }
                if (templates.size == 0) return publish()
                if (material == null) {
                    if (!materials.hasNext()) return publish()
                    material = materials.next()
                    context.nextMaterial()
                    slot = 0
                    // Skips still consume a queue visit and its elapsed-time budget.
                    if (blacklistedMaterialSet.contains(material)) {
                        material = null
                        return false
                    }
                }
                val current = slot++
                val template = templates[current]
                val sourceSlot = templateSlots[current]
                if (template != null && sourceSlot >= 0 && sourceSlot < getInternalInventory().size) {
                    val input = template.tryBuildSearchMap(material, context, sourceSlot)
                    val output = template.tryResolveOutputs(material, context)
                    if (input != null && output != null) {
                        val raw = search.validatePattern(input, output, context, maxItemsOutput, maxFluidsOutput)
                        if (raw != null) addPattern(raw, sourceSlot, true)
                    }
                }
                if (slot == templates.size) material = null
                return false
            } catch (error: IOException) {
                throw UncheckedIOException(error)
            }
        }

        @Throws(IOException::class)
        fun addPattern(raw: AEProcessingPattern, sourceSlot: Int, encode: Boolean) {
            check(!(sourceSlot < 0 || sourceSlot >= getInternalInventory().size)) { "Invalid wildcard source slot: " + sourceSlot }
            val converted = checkNotNull(IParallelPatternDetails.of(convertPattern(raw, sourceSlot), getLevel(), 1L)) {
                "Could not publish wildcard pattern for source slot $sourceSlot"
            }
            result.add(converted)
            routes.add(converted, sourceSlot)
            if (encode && cacheable && key != null) {
                val payload: ByteArray = encodeTag(raw.getDefinition().toTag())
                if (encoded.size >= WildcardResultCache.MAX_PATTERNS ||
                    payloadBytes + payload.size + key.size > WildcardResultCache.MAX_BYTES
                ) {
                    cacheable = false
                    encoded.clear()
                } else {
                    encoded.add(EncodedWildcardPattern(sourceSlot, payload))
                    payloadBytes += payload.size.toLong()
                }
            }
        }

        fun publish(): Boolean {
            if (!rebuildCoordinator!!.isCurrent(revision, epoch)) return false
            autoDetectedRecipeType = selection.isAutomaticResult(context.selectedType)
            recipeType = context.selectedType
            published = PublishedPatterns(Collections.unmodifiableList(result), routes)
            scannedPatterns = result.size
            // Early empty results and unnamed recipe types cannot be restored from the shared cache.
            val selected: ResourceLocation? = recipeTypeId(context.selectedType)
            if (key != null && hit == null && cacheable && !encoded.isEmpty() && (context.selectedType == null || selected != null)) {
                remember(
                    key, WildcardCacheEntry(
                        Collections.unmodifiableList<EncodedWildcardPattern>(encoded),
                        if (selected == null) null else selected.toString(),
                        payloadBytes
                    )
                )
            }
            if (GTOConfig.INSTANCE.devMode.aeLog) {
                ModLog.info(
                    "Wildcard rebuild at {}: patterns={}, cacheHit={}, elapsedMs={}",
                    getPos(), result.size, hit != null, (System.nanoTime() - started) / 1000000.0
                )
            }
            return true
        }

        override fun cancel() {
            cancelled = true
        }
    }

    override fun loadFromItem(tag: CompoundTag) {
        // The parent loader restores shared inventories, circuit state and
        // pending ME output as well as safely clipping the variable slot list.
        super.loadFromItem(tag)
        if (tag.contains("patternPriority", 3)) {
            patternPriority = tag.getInt("patternPriority")
        }
        if (tag.contains("maxFluidsOutput", 3)) {
            maxFluidsOutput = max(0, tag.getInt("maxFluidsOutput"))
        }
        if (tag.contains("maxItemsOutput", 3)) {
            maxItemsOutput = max(0, tag.getInt("maxItemsOutput"))
        }
        blacklistedItemsStorageTransfer.deserializeNBT(tag.getCompound("blacklistedItems"))
        for (i in 0 until blacklistedItems.slots) {
            blacklistedItems.setStackInSlot(i, blacklistedItemsStorageTransfer.getStackInSlot(i))
        }
        val fluidsTag = tag.getList("blacklistedFluids", 10)
        blacklistedFluids.clear()
        for (i in 0 until min(fluidsTag.size, blacklistedFluids.size())) {
            val fluid = FluidStack.loadFluidStackFromNBT(fluidsTag.getCompound(i))
            blacklistedFluids.set(i, Keys.fluid(fluid), fluid.amount.toLong())
        }
        blacklistedAltProcessableMachinesStorageTransfer.deserializeNBT(tag.getCompound("blacklistedAltProcessableMachines"))
        for (i in 0 until blacklistedAltProcessableMachines.slots) {
            blacklistedAltProcessableMachines.setStackInSlot(i, blacklistedAltProcessableMachinesStorageTransfer.getStackInSlot(i))
        }
        loadBlacklistData()
    }

    override fun saveToItem(tag: CompoundTag) {
        super.saveToItem(tag)
        tag.putInt("patternPriority", patternPriority)
        tag.putInt("maxFluidsOutput", maxFluidsOutput)
        tag.putInt("maxItemsOutput", maxItemsOutput)
        tag.put("blacklistedItems", blacklistedItemsStorageTransfer.serializeNBT())
        val fluidsTag = ListTag()
        for (i in 0 until blacklistedFluids.size()) {
            val key = blacklistedFluids.keyAt(i)
            val fluid = if (key == null) FluidStack.EMPTY else Keys.toFluidStack(key, blacklistedFluids.amountAt(i))
            fluidsTag.add(fluid.writeToNBT(CompoundTag()))
        }
        tag.put("blacklistedFluids", fluidsTag)
        tag.put("blacklistedAltProcessableMachines", blacklistedAltProcessableMachinesStorageTransfer.serializeNBT())
    }

    private fun readInv(): List<IPatternDetails> {
        val details = ArrayList<IPatternDetails>()
        sourceSlotHints.clear()
        val patternInventory = getPatternInventory()
        for (index in 0..<patternInventory.getSlots()) {
            val pattern = patternInventory.getStackInSlot(index)
            val decoded = decodePattern(pattern, index)
            if (decoded != null) {
                details.add(decoded)
                sourceSlotHints.put(decoded, index)
            }
        }
        return details
    }

    override fun createUIWidget(): Widget {
        val root = UIElement.column(UISizes.CONTENT_WIDTH).layout { it.gapAll(UISizes.SECTION_GAP.toFloat()) }
        val status = StatusPanel(root.contentWidth)
        val loadedPatternsKey = WildcardPatternLanguage.LANG_WILDCARD_PATTERN_BUFFER_LOADED_PATTERNS
        status.addLine(Component.translatable(loadedPatternsKey)) {
            Component.translatable("$loadedPatternsKey.value", scannedPatterns)
        }.bindLevel { if (scannedPatterns > 0) Level.GOOD else Level.NORMAL }
        val controls = WildcardPatternWidgets(
            this, blacklistedItems, blacklistedItemsStorageTransfer, blacklistedFluids,
            blacklistedAltProcessableMachines, blacklistedAltProcessableMachinesStorageTransfer,
            blacklistedMaterials, blacklistedMaterialSet
        ).create()
        return root.addChildren(status, super.createUIWidget(), controls)
    }

    companion object {
        @Throws(IOException::class)
        private fun encodeTag(tag: CompoundTag): ByteArray {
            val bytes = ByteArrayOutputStream()
            NbtIo.write(tag, DataOutputStream(bytes))
            return bytes.toByteArray()
        }

        @Throws(IOException::class)
        private fun decodeTag(bytes: ByteArray): CompoundTag {
            return NbtIo.read(DataInputStream(ByteArrayInputStream(bytes)))
        }

        @JvmStatic
        fun recipeTypeId(type: GTRecipeType?): ResourceLocation? {
            return if (type == null) null else type.registryName
        }

        @JvmStatic
        fun onMultiblockRecipeTypeChange(machine: MultiblockControllerMachine) {
            Arrays.stream<IMultiPart?>(machine.getParts())
                .filter { obj: IMultiPart? -> MESuperWildcardPatternBufferPartMachine::class.java.isInstance(obj) }
                .map<MESuperWildcardPatternBufferPartMachine?> { obj: IMultiPart? ->
                    MESuperWildcardPatternBufferPartMachine::class.java.cast(
                        obj
                    )
                }
                .forEach { obj: MESuperWildcardPatternBufferPartMachine? -> obj!!.requestPatternUpdate() }
        }
    }
}
