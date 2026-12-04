package com.gtohjs.adaptivenet

import com.gregtechceu.gtceu.api.GTValues
import com.gregtechceu.gtceu.api.machine.MetaMachine
import com.gtocore.common.block.WirelessEnergyUnitBlock
import com.gtocore.common.machine.multiblock.storage.WirelessEnergySubstationMachine
import com.gtohjs.util.ModLog.info
import com.gtolib.api.wireless.ExtendWirelessEnergyContainer
import net.minecraft.core.BlockPos
import net.minecraft.core.GlobalPos
import net.minecraft.server.level.ServerLevel
import net.minecraft.world.level.BlockGetter
import java.math.BigInteger

/** Moves charge between HJS unit items and the 0.5.6 team ledger on tower changes. */
object InfiniteWirelessEnergyLifecycle {
    /** The first native tier read gates capacity by glass; the second keeps the real MAX group. */
    @JvmStatic
    fun capacityGlassTier(block: WirelessEnergyUnitBlock): Int {
        return if (block is InfiniteWirelessEnergyUnitBlock) 0 else block.getTier()
    }

    /** Called after the native tower has consumed its BlockData and initialized the ledger. */
    @JvmStatic
    fun apply(tower: WirelessEnergySubstationMachine) {
        val level = tower.getLevel() as? ServerLevel ?: return
        if (!AdaptiveTowerStructure.hasInfiniteUnit(tower)) return
        val ledger = tower.getWirelessEnergyContainer()
        if (ledger == null) return
        ledger.setCapacity(InfiniteWirelessEnergyUnitBlock.CAPACITY)
        ledger.setLoss(0)
        ledger.setRate(Long.MAX_VALUE)
        ledger.setBindPos(GlobalPos.of(level.dimension(), tower.getPos()))
        ledger.getDimension().put(level.dimension().location(), GTValues.MAX)
        absorb(tower)
        info(
            "Infinite unit tower at {}: units={}, capacity={}, rate={}, loss={}, voltageTier={}",
            tower.getPos(), AdaptiveTowerStructure.infinitePositions(tower).size,
            ledger.getCapacity(), ledger.getRate(), ledger.getLoss(),
            ledger.getDimension().getInt(level.dimension().location())
        )
    }

    /** Native periodic refresh must not narrow the huge capacity calculation to a wrapped long. */
    @JvmStatic
    fun hasInfiniteTower(level: BlockGetter?, pos: BlockPos): Boolean {
        if (level == null) return false
        val tower = MetaMachine.getMachine(level, pos) as? WirelessEnergySubstationMachine ?: return false
        return tower.isFormed() && AdaptiveTowerStructure.hasInfiniteUnit(tower)
    }

    @JvmStatic
    fun absorb(tower: WirelessEnergySubstationMachine) {
        val level = tower.getLevel() as? ServerLevel ?: return
        val ledger = tower.getWirelessEnergyContainer()
        if (ledger == null) return
        for (pos in AdaptiveTowerStructure.infinitePositions(tower).filterNotNull().sortedBy { it.asLong() }) {
            val unit = level.getBlockEntity(pos) as? InfiniteWirelessEnergyUnitBlockEntity ?: continue
            unit.setTowerPos(tower.getPos())
            val room = ledger.getCapacity().subtract(ledger.getStorage()).max(BigInteger.ZERO)
            val offered: BigInteger = unit.stored().min(room)
            if (offered.signum() <= 0) continue
            // Clear the block first; both the block entity and ledger are marked dirty.
            unit.setStored(unit.stored().subtract(offered))
            val accepted = ledger.unrestrictedAddEnergy(offered)
            if (accepted.compareTo(offered) < 0) unit.setStored(unit.stored().add(offered.subtract(accepted)))
        }
    }

    @JvmStatic
    fun release(tower: WirelessEnergySubstationMachine) {
        val level = tower.getLevel() as? ServerLevel ?: return
        val ledger = tower.getWirelessEnergyContainer()
        if (ledger == null) return
        for (pos in AdaptiveTowerStructure.infinitePositions(tower).filterNotNull().sortedBy { it.asLong() }) {
            val unit = level.getBlockEntity(pos) as? InfiniteWirelessEnergyUnitBlockEntity ?: continue
            charge(ledger, unit)
        }
    }

    @JvmStatic
    fun chargeOnBreak(level: ServerLevel, unit: InfiniteWirelessEnergyUnitBlockEntity) {
        val towerPos = unit.towerPos()
        if (towerPos == null || !level.isLoaded(towerPos)) return
        val machine = MetaMachine.getMachine(level, towerPos)
        if (machine is WirelessEnergySubstationMachine && machine.isFormed() &&
            AdaptiveTowerStructure.infinitePositions(machine).contains(unit.getBlockPos())
        ) {
            val ledger = machine.getWirelessEnergyContainer()
            if (ledger != null) charge(ledger, unit)
        }
    }

    private fun charge(
        ledger: ExtendWirelessEnergyContainer,
        unit: InfiniteWirelessEnergyUnitBlockEntity
    ) {
        val room = InfiniteWirelessEnergyUnitBlock.CAPACITY.subtract(unit.stored())
        if (room.signum() <= 0) return
        val taken = ledger.unrestrictedRemoveEnergy(room.min(ledger.getStorage()))
        if (taken.signum() > 0) unit.setStored(unit.stored().add(taken))
    }
}
