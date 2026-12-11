package com.gtohjs.item

import appeng.api.stacks.AEItemKey
import appeng.api.stacks.AEKey
import appeng.api.stacks.AEKeyLongMap
import appeng.api.stacks.AEKeyType
import appeng.api.storage.StorageCells
import appeng.items.contents.PortableCellMenuHost
import appeng.items.storage.StorageTier
import appeng.items.tools.powered.PortableCellItem
import appeng.menu.me.common.MEStorageMenu
import com.gtohjs.GTOHJS
import com.gtohjs.util.ModLog.error
import com.gtohjs.util.ModLog.info
import com.gtolib.api.ae2.storage.CellDataStorage
import net.minecraft.ChatFormatting
import net.minecraft.core.BlockPos
import net.minecraft.nbt.CompoundTag
import net.minecraft.network.chat.Component
import net.minecraft.resources.ResourceLocation
import net.minecraft.world.InteractionHand
import net.minecraft.world.InteractionResult
import net.minecraft.world.InteractionResultHolder
import net.minecraft.world.entity.Entity
import net.minecraft.world.entity.player.Player
import net.minecraft.world.item.Item
import net.minecraft.world.item.ItemStack
import net.minecraft.world.item.Items
import net.minecraft.world.item.TooltipFlag
import net.minecraft.world.item.context.UseOnContext
import net.minecraft.world.level.Level
import net.minecraftforge.api.distmarker.Dist
import net.minecraftforge.api.distmarker.OnlyIn
import net.minecraftforge.registries.ForgeRegistries
import java.util.*
import java.util.concurrent.ConcurrentHashMap

/**
 * A normal AE2 portable item cell with a one-time, server-side GTO external-storage preload.
 *
 *
 * The GTO mixin stores the actual key map outside the ItemStack.  Consequently this class
 * never copies a source cell's UUID and never uses the capacity-limited interactive insert path
 * for the requested preload.
 */
class PreloadedPortableCellItem(
    packageName: String?, contentIds: List<ResourceLocation?>?,
    contentVersion: Int, migrationContentIds: List<ResourceLocation?>?,
    properties: Properties, defaultColor: Int
) : PortableCellItem(
    AEKeyType.items(), PORTABLE_CELL_TYPES, MEStorageMenu.PORTABLE_ITEM_CELL_TYPE,
    StorageTier.SIZE_256K, properties.stacksTo(1), defaultColor
) {
    private val packageName: String
    private val contentIds: List<ResourceLocation?>
    private val contentVersion: Int
    private val migrationContentIds: List<ResourceLocation?>

    constructor(
        packageName: String?, contentIds: List<ResourceLocation?>?,
        properties: Properties, defaultColor: Int
    ) : this(
        packageName,
        contentIds,
        LEGACY_CONTENT_VERSION,
        mutableListOf<ResourceLocation?>(),
        properties,
        defaultColor
    )

    init {
        require(!(packageName == null || !packageName.matches("[a-z0-9_]+".toRegex()))) { "Invalid component-pack name: " + packageName }
        require(!(contentIds == null || contentIds.isEmpty())) { "A component pack must contain at least one item type" }
        require(contentVersion >= LEGACY_CONTENT_VERSION) { "Invalid component-pack content version: " + contentVersion }
        require(
            !(migrationContentIds == null || !contentIds.containsAll(migrationContentIds) || HashSet<ResourceLocation?>(
                migrationContentIds
            ).size != migrationContentIds.size)
        ) { "Invalid component-pack migration contents: " + packageName }
        this.packageName = packageName
        this.contentIds = java.util.List.copyOf<ResourceLocation?>(contentIds)
        this.contentVersion = contentVersion
        this.migrationContentIds = java.util.List.copyOf<ResourceLocation?>(migrationContentIds)
    }

    override fun getRecipeId(): ResourceLocation {
        // There is intentionally no disassembly recipe; this stable ID prevents the AE2 base
        // class from receiving a null recipe ID when alternate-use disassembly is attempted.
        return GTOHJS.id("component_pack/" + packageName)
    }

    override fun getDefaultInstance(): ItemStack {
        val stack = super.getDefaultInstance()
        setAEMaxPower(stack, FULL_POWER)
        setAECurrentPower(stack, FULL_POWER)
        return stack
    }

    override fun inventoryTick(stack: ItemStack, level: Level, entity: Entity, slotId: Int, isSelected: Boolean) {
        if (!level.isClientSide()) {
            ensureInitialized(stack, level)
        }
        super.inventoryTick(stack, level, entity, slotId, isSelected)
    }

    override fun use(level: Level, player: Player, hand: InteractionHand): InteractionResultHolder<ItemStack?> {
        val stack = player.getItemInHand(hand)
        if (!level.isClientSide() && !ensureInitialized(stack, level)) {
            player.displayClientMessage(
                Component.translatable(
                    "gtohjs.item.ae_component_pack.initialization_failed"
                ), true
            )
            return InteractionResultHolder<ItemStack?>(InteractionResult.FAIL, stack)
        }
        return super.use(level, player, hand)
    }

    override fun getMenuHost(
        player: Player, inventorySlot: Int, stack: ItemStack,
        pos: BlockPos?
    ): PortableCellMenuHost? {
        if (!player.level().isClientSide() && !ensureInitialized(stack, player.level())) {
            return null
        }
        return super.getMenuHost(player, inventorySlot, stack, pos)
    }

    override fun onItemUseFirst(stack: ItemStack, context: UseOnContext): InteractionResult? {
        if (!context.getLevel().isClientSide() && !ensureInitialized(stack, context.getLevel())) {
            return InteractionResult.FAIL
        }
        return super.onItemUseFirst(stack, context)
    }

    @OnlyIn(Dist.CLIENT)
    override fun appendHoverText(
        stack: ItemStack, level: Level?, lines: MutableList<Component?>,
        advancedTooltips: TooltipFlag
    ) {
        super.appendHoverText(stack, level, lines, advancedTooltips)
        lines.add(
            Component.translatable("gtohjs.item." + packageName + ".tooltip.0")
                .withStyle(ChatFormatting.AQUA)
        )
        lines.add(
            Component.translatable("gtohjs.item.ae_component_pack.tooltip.amount")
                .withStyle(ChatFormatting.GRAY)
        )
        lines.add(
            Component.translatable("gtohjs.item.ae_component_pack.tooltip.power")
                .withStyle(ChatFormatting.GRAY)
        )
        lines.add(
            Component.translatable("gtohjs.item.ae_component_pack.tooltip.portable")
                .withStyle(ChatFormatting.GRAY)
        )
    }

    /** Returns the immutable source-key list used for this pack. */
    fun contentIds(): List<ResourceLocation?> {
        return contentIds
    }

    fun packageName(): String {
        return packageName
    }

    private fun ensureInitialized(stack: ItemStack, level: Level): Boolean {
        if (level.isClientSide()) {
            return true
        }

        val tag = stack.getOrCreateTag()
        if (tag.getBoolean(INITIALIZED) && tag.hasUUID(CELL_UUID)) {
            val storedVersion = if (tag.contains(CONTENT_VERSION))
                tag.getInt(CONTENT_VERSION)
            else
                LEGACY_CONTENT_VERSION
            if (storedVersion >= contentVersion) {
                return true
            }
            return migrateContents(stack, tag, storedVersion, level)
        }

        try {
            val items = resolveContentItems()
            if (items == null) {
                return false
            }

            val uuid = findUnusedStorageUuid()
            if (uuid == null) {
                reportFailure("uuid", IllegalStateException("Could not allocate a fresh cell UUID"))
                return false
            }

            val storage = CellDataStorage.get(uuid)
            if (storage === CellDataStorage.EMPTY) {
                reportFailure("storage", IllegalStateException("GTO cell storage is unavailable"))
                return false
            }

            val map = AEKeyLongMap<AEKey>(contentIds.size)
            for (item in items) {
                val key = AEItemKey.of(item)
                if (key == null) {
                    reportFailure("key:" + item, IllegalStateException("Could not create AE item key"))
                    return false
                }
                map.set(key, AEComponentPackContents.AMOUNT_PER_TYPE)
            }
            val totalBytes = calculateStoredBytes(map)

            // This is the GTO-authoritative external store.  Do not call StorageCell.insert:
            // the modified BasicCellInventory deliberately enforces the normal 256K admission
            // limit there, while this requested one-time preload is explicitly over-capacity.
            storage.setStoredMap(map)
            storage.setBytes(totalBytes)
            storage.cache.invalidateCache()
            storage.markDirty()

            // Temporarily attach the fresh UUID so the real GTO/AE2 StorageCell implementation
            // can recalculate the byte/type summaries.  The marker is written only after every
            // verification succeeds.
            tag.putUUID(CELL_UUID, uuid)
            val cell = StorageCells.getCellInventory(stack, null)
            if (cell == null) {
                clearInitializationTag(tag)
                reportFailure("cell", IllegalStateException("AE2 did not expose a cell inventory"))
                return false
            }
            cell.persist()
            storage.cache.invalidateCache()

            val expectedBytes = totalBytes.toLong()
            val authoritativeMap = storage.getStoredMap()
            if (tag.getInt(USED_TYPES) != contentIds.size || tag.getLong(USED_BYTES) != expectedBytes ||
                map.size != contentIds.size || authoritativeMap == null || authoritativeMap.size != map.size
            ) {
                clearInitializationTag(tag)
                reportFailure(
                    "summary", IllegalStateException(
                        "GTO did not recalculate the expected byte/type summary"
                    )
                )
                return false
            }

            for (entry in map) {
                if (authoritativeMap.getAmount(entry.key) != AEComponentPackContents.AMOUNT_PER_TYPE) {
                    clearInitializationTag(tag)
                    reportFailure("amount", IllegalStateException("Preload amount was changed"))
                    return false
                }
            }

            setAEMaxPower(stack, FULL_POWER)
            setAECurrentPower(stack, FULL_POWER)
            tag.putBoolean(INITIALIZED, true)
            tag.putInt(CONTENT_VERSION, contentVersion)
            storage.markDirty()
            info(
                "Initialized AE component pack {}: uuid={}, types={}, bytes={}, amountPerType={}, power={}",
                packageName, uuid, map.size, expectedBytes,
                AEComponentPackContents.AMOUNT_PER_TYPE, FULL_POWER
            )
            return true
        } catch (error: Exception) {
            clearInitializationTag(tag)
            reportFailure("exception", error)
            return false
        } catch (error: Error) {
            clearInitializationTag(tag)
            throw error
        }
    }

    private fun migrateContents(stack: ItemStack, tag: CompoundTag, storedVersion: Int, level: Level): Boolean {
        if (storedVersion < LEGACY_CONTENT_VERSION || storedVersion >= contentVersion || migrationContentIds.isEmpty()) {
            reportFailure(
                "migration-version", IllegalStateException(
                    "Unsupported component-pack migration " + storedVersion + " -> " + contentVersion
                )
            )
            return false
        }

        try {
            val additions = resolveContentItems(migrationContentIds)
            if (additions == null) {
                return false
            }

            val uuid = tag.getUUID(CELL_UUID)
            val storage = CellDataStorage.get(uuid)
            if (storage === CellDataStorage.EMPTY || storage.getStoredMap() == null) {
                reportFailure(
                    "migration-storage", IllegalStateException(
                        "Existing GTO cell storage is unavailable"
                    )
                )
                return false
            }

            val originalMap = AEKeyLongMap<AEKey>(storage.getStoredMap())
            val mergedMap = AEKeyLongMap(originalMap)
            val originalBytes = storage.getBytes()
            val originalSummaryBytes = tag.getLong(USED_BYTES)
            val originalSummaryTypes = tag.getInt(USED_TYPES)
            var addedTypes = 0
            val server = level.getServer()
            if (server == null) {
                reportFailure(
                    "migration-server", IllegalStateException(
                        "The component-pack migration requires a running server"
                    )
                )
                return false
            }

            for (item in additions) {
                val key = AEItemKey.of(item)
                if (key == null) {
                    reportFailure(
                        "migration-key:" + item,
                        IllegalStateException("Could not create AE item key")
                    )
                    return false
                }
                if (!mergedMap.containsKey(key)) {
                    mergedMap.set(key, AEComponentPackContents.AMOUNT_PER_TYPE)
                    addedTypes++
                }
            }

            val totalBytes = calculateStoredBytes(mergedMap)
            try {
                storage.setStoredMap(mergedMap)
                storage.setBytes(totalBytes)
                storage.cache.invalidateCache()
                storage.markDirty()

                val cell = StorageCells.getCellInventory(stack, null)
                checkNotNull(cell) { "AE2 did not expose the existing cell inventory" }
                cell.persist()
                storage.cache.invalidateCache()

                val expectedBytes = totalBytes.toLong()
                check(
                    !(tag.getInt(USED_TYPES) != mergedMap.size
                            || tag.getLong(USED_BYTES) != expectedBytes)
                ) { "GTO did not recalculate the migrated byte/type summary" }

                val authoritativeMap = storage.getStoredMap()
                check(!(authoritativeMap == null || authoritativeMap.size != mergedMap.size)) { "The authoritative migrated key set changed" }
                for (entry in originalMap) {
                    val key = entry.key
                    check(
                        !(!authoritativeMap.containsKey(key)
                                || authoritativeMap.getAmount(key) != entry.longValue)
                    ) { "An existing component amount changed during migration: " + key }
                }
                for (entry in mergedMap) {
                    val key = entry.key
                    check(
                        !(!authoritativeMap.containsKey(key)
                                || authoritativeMap.getAmount(key) != entry.longValue)
                    ) { "The authoritative migrated amount differs: " + key }
                }
                for (item in additions) {
                    val key = AEItemKey.of(item)
                    checkNotNull(key) { "A migrated component key was lost" }
                    val expectedAmount = if (originalMap.containsKey(key))
                        originalMap.getAmount(key)
                    else
                        AEComponentPackContents.AMOUNT_PER_TYPE
                    check(authoritativeMap.getAmount(key) == expectedAmount) { "A migrated component has the wrong amount: " + key }
                }

                // Persist the external cell file while the ItemStack still advertises its old version. If a
                // crash happens after this save, the next load safely repeats the idempotent merge.
                check(
                    !(!server.saveEverything(
                        true,
                        false,
                        false
                    ) || storage.isDirty())
                ) { "GTO did not durably save the migrated external storage" }
                tag.putInt(CONTENT_VERSION, contentVersion)
                info(
                    "Migrated AE component pack {}: uuid={}, version={}->{}, addedTypes={}, totalTypes={}",
                    packageName, uuid, storedVersion, contentVersion, addedTypes, mergedMap.size
                )
                return true
            } catch (migrationError: Exception) {
                try {
                    restoreMigratedStorage(
                        storage, originalMap, originalBytes, tag,
                        originalSummaryTypes, originalSummaryBytes
                    )
                    if (!server.saveEverything(true, false, false) || storage.isDirty()) {
                        migrationError.addSuppressed(
                            IllegalStateException(
                                "Failed to durably save the component-pack rollback"
                            )
                        )
                    }
                } catch (rollbackError: Exception) {
                    migrationError.addSuppressed(rollbackError)
                } catch (rollbackError: Error) {
                    rollbackError.addSuppressed(migrationError)
                    throw rollbackError
                }
                throw migrationError
            } catch (migrationError: Error) {
                try {
                    restoreMigratedStorage(
                        storage, originalMap, originalBytes, tag,
                        originalSummaryTypes, originalSummaryBytes
                    )
                    if (!server.saveEverything(true, false, false) || storage.isDirty()) {
                        migrationError.addSuppressed(
                            IllegalStateException(
                                "Failed to durably save the component-pack rollback"
                            )
                        )
                    }
                } catch (rollbackError: Exception) {
                    migrationError.addSuppressed(rollbackError)
                } catch (rollbackError: Error) {
                    if (rollbackError !== migrationError) rollbackError.addSuppressed(migrationError)
                    throw rollbackError
                }
                throw migrationError
            }
        } catch (error: Exception) {
            reportFailure("migration-exception", error)
            return false
        }
    }

    private fun calculateStoredBytes(map: AEKeyLongMap<AEKey>): Double {
        var totalBytes = 0.0
        for (entry in map) {
            totalBytes += entry.longValue.toDouble() / entry.key.amountPerByte
        }
        return totalBytes
    }

    private fun restoreMigratedStorage(
        storage: CellDataStorage, originalMap: AEKeyLongMap<AEKey>,
        originalBytes: Double, tag: CompoundTag,
        originalSummaryTypes: Int, originalSummaryBytes: Long
    ) {
        storage.setStoredMap(originalMap)
        storage.setBytes(originalBytes)
        storage.cache.invalidateCache()
        storage.markDirty()
        tag.putInt(USED_TYPES, originalSummaryTypes)
        tag.putLong(USED_BYTES, originalSummaryBytes)
    }

    private fun resolveContentItems(ids: List<ResourceLocation?> = contentIds): MutableList<Item>? {
        val result: MutableList<Item> = ArrayList<Item>(ids.size)
        for (id in ids) {
            val item = ForgeRegistries.ITEMS.getValue(id)
            if (item == null || item === Items.AIR) {
                reportFailure("missing:" + id, IllegalStateException("Required item is not registered: " + id))
                return null
            }
            result.add(item)
        }
        return result
    }

    private fun findUnusedStorageUuid(): UUID? {
        for (attempt in 0..7) {
            val candidate = UUID.randomUUID()
            val storage = CellDataStorage.get(candidate)
            if (storage !== CellDataStorage.EMPTY &&
                (storage.getStoredMap() == null || storage.getStoredMap().isEmpty())
            ) {
                return candidate
            }
        }
        return null
    }

    private fun clearInitializationTag(tag: CompoundTag) {
        tag.remove(CELL_UUID)
        tag.remove(USED_BYTES)
        tag.remove(USED_TYPES)
        tag.remove(INITIALIZED)
        tag.remove(CONTENT_VERSION)
    }

    private fun reportFailure(reason: String?, error: Throwable) {
        val key = packageName + ":" + reason
        if (REPORTED_FAILURES.add(key)) {
            error("Failed to initialize AE component pack " + packageName + " (" + reason + ")", error)
        }
    }

    companion object {
        private const val CELL_UUID = "u"
        private const val USED_BYTES = "byte"
        private const val USED_TYPES = "type"
        private const val INITIALIZED = "gtohjs:component_pack_initialized"
        private const val CONTENT_VERSION = "gtohjs:component_pack_content_version"
        private const val LEGACY_CONTENT_VERSION = 1
        private const val FULL_POWER = 20000.0
        private const val PORTABLE_CELL_TYPES = 18
        private val REPORTED_FAILURES: MutableSet<String?> = ConcurrentHashMap.newKeySet<String?>()
    }
}
