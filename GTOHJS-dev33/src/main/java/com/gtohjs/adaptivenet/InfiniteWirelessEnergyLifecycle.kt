package com.gtohjs.adaptivenet

import com.google.common.collect.Multimap
import com.gregtechceu.gtceu.api.GTValues
import com.gregtechceu.gtceu.api.machine.MetaMachine
import com.gregtechceu.gtceu.api.machine.multiblock.MultiblockControllerMachine
import com.gtolib.`ㅤࣱ࣯࣪` as ProviderRegistry
import com.gtolib.`ㅤࣹࣺ࣪`.`ㅤࣩࣶࣤ` as ProviderUnit
import com.gtolib.`ㅤ࣬ࣥࣧ` as WirelessGrid
import net.minecraft.core.BlockPos
import net.minecraft.server.level.ServerLevel
import net.minecraft.world.level.chunk.LevelChunk
import java.math.BigInteger
import java.util.WeakHashMap

/** Extends the dev33 tower provider and stores its released charge in the addon units. */
object InfiniteWirelessEnergyLifecycle {
    // The tower clears its structure before the native delayed release runs.
    private val registeredUnits = WeakHashMap<MetaMachine, List<BlockPos>>()
    private val infiniteUnit = ProviderUnit(
        ProviderUnit.`ㅤࣦࣵࣥ`, 1, InfiniteWirelessEnergyUnitBlock.CAPACITY, 0
    )

    @JvmStatic
    fun resolveTier(nativeTier: Int, tower: MultiblockControllerMachine): Int =
        if (AdaptiveTowerStructure.hasInfiniteUnit(tower)) GTValues.MAX else nativeTier

    @JvmStatic
    fun resolveThroughput(nativeThroughput: Long, tower: MultiblockControllerMachine): Long =
        if (AdaptiveTowerStructure.hasInfiniteUnit(tower)) Long.MAX_VALUE else nativeThroughput

    @JvmStatic
    fun register(tower: MetaMachine, nativeUnits: List<ProviderUnit>, tier: Int, throughput: Long) {
        val controller = tower as MultiblockControllerMachine
        val positions = AdaptiveTowerStructure.infinitePositions(controller)
        if (positions.isEmpty()) {
            registeredUnits.remove(tower)
            ProviderRegistry.`ㅤࣦࣵࣥ`(tower, nativeUnits, tier, throughput)
            return
        }
        val orderedPositions = positions.sortedBy(BlockPos::asLong)
        registeredUnits[tower] = orderedPositions
        ProviderRegistry.`ㅤࣦࣵࣥ`(tower, nativeUnits + infiniteUnit, tier, throughput)
        absorb(tower, orderedPositions)
    }

    @JvmStatic
    fun containsStorageUnit(nativeUnits: Multimap<*, *>, pos: BlockPos, tower: MetaMachine): Boolean =
        nativeUnits.containsValue(pos) || registeredUnits[tower]?.contains(pos) == true

    /** Runs after the native first-block attempt. Its caller removes the charge from the grid. */
    @JvmStatic
    fun storeCharge(tower: MetaMachine, first: BlockPos?, available: BigInteger): BigInteger {
        val positions = (if (first == null) registeredUnits.remove(tower) else registeredUnits[tower])
            ?: return available
        val level = tower.getLevel() as? ServerLevel ?: return available
        var remaining = available
        if (first != null && first in positions) remaining = store(level, first, remaining)
        for (pos in positions) {
            if (remaining.signum() <= 0) break
            if (pos != first) remaining = store(level, pos, remaining)
        }
        return remaining
    }

    internal fun towerCharge(tower: MetaMachine): BigInteger? =
        ProviderRegistry.`ㅤࣺ࣬ࣾ`(tower)?.`ㅤࣦࣵࣥ`()

    internal fun towerCapacity(tower: MetaMachine): BigInteger = ProviderRegistry.`ㅤࣦࣵࣥ`(tower)

    private fun absorb(tower: MetaMachine, positions: List<BlockPos>) {
        val level = tower.getLevel() as? ServerLevel ?: return
        val node = WirelessGrid.`ㅤ࣮࣭ࣺ`(tower.getOwnerUUID()).`ㅤࣦࣵࣥ`(level.dimension())
        // Native chargeTower credits the full amount when it returns true. Bound
        // it by the representable node room before clearing any stored charge.
        var room = InfiniteWirelessEnergyUnitBlock.CAPACITY.subtract(node.`ㅤࣦࣨࣻ`())
        for (pos in positions) {
            if (room.signum() <= 0) break
            val unit = loadedUnit(level, pos) ?: continue
            val offered = unit.stored().min(room)
            if (offered.signum() > 0 && ProviderRegistry.`ㅤࣺ࣬ࣾ`(tower, offered)) {
                unit.setStored(unit.stored().subtract(offered))
                room = room.subtract(offered)
            }
        }
    }

    private fun store(level: ServerLevel, pos: BlockPos, available: BigInteger): BigInteger {
        val unit = loadedUnit(level, pos) ?: return available
        val stored = unit.stored()
        val accepted = available.min(InfiniteWirelessEnergyUnitBlock.CAPACITY.subtract(stored))
        if (accepted.signum() > 0) unit.setStored(stored.add(accepted))
        return available.subtract(accepted)
    }

    private fun loadedUnit(level: ServerLevel, pos: BlockPos): InfiniteWirelessEnergyUnitBlockEntity? {
        val chunk = level.chunkSource.getChunkNow(pos.x shr 4, pos.z shr 4) ?: return null
        return chunk.getBlockEntity(pos, LevelChunk.EntityCreationType.CHECK) as? InfiniteWirelessEnergyUnitBlockEntity
    }
}
