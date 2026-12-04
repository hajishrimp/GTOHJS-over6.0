package com.gtohjs.methods;

import com.gtocore.api.wireless.energy.ProviderRegistry;
import com.gtocore.common.blockentity.WirelessEnergyUnitBlockEntity;
import com.gregtechceu.gtceu.api.GTValues;
import com.gregtechceu.gtceu.api.item.IDataComponentItem;
import com.gregtechceu.gtceu.api.machine.MetaMachine;
import com.google.common.collect.Multimap;
import com.gtohjs.data.GTOHJSBlocks;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.ItemStack;

/** Extends dev19's unit charge handoff to the addon's MAX block at any glass tier. */
public final class InfiniteWirelessEnergyLifecycle {
    private InfiniteWirelessEnergyLifecycle() {}

    public static void absorb(MetaMachine tower, Multimap<Integer, BlockPos> positions) {
        if (!(tower.getLevel() instanceof ServerLevel level)) return;
        var charged = new ArrayList<BlockPos>();
        var total = BigInteger.ZERO;
        for (var pos : positions.get(GTValues.MAX)) {
            if (!level.isLoaded(pos) || level.getBlockState(pos).getBlock() != GTOHJSBlocks.INFINITE_WIRELESS_ENERGY_UNIT.get() ||
                    !(level.getBlockEntity(pos) instanceof WirelessEnergyUnitBlockEntity unit)) continue;
            var stored = stored(unit);
            if (stored.signum() <= 0) continue;
            charged.add(pos);
            total = total.add(stored);
        }
        if (charged.isEmpty() || !ProviderRegistry.chargeTower(tower, total)) return;
        for (var pos : charged) level.removeBlockEntity(pos);
    }

    public static BigInteger release(MetaMachine tower, WirelessEnergyUnitBlockEntity.Snapshot snapshot,
                                     BlockPos first, BigInteger left) {
        if (snapshot == null || left.signum() <= 0 || !(tower.getLevel() instanceof ServerLevel level)) return left;
        if (first != null && snapshot.units().containsEntry(GTValues.MAX, first)) {
            left = fill(level, first, left);
        }
        for (var pos : snapshot.units().get(GTValues.MAX)) {
            if (left.signum() <= 0) break;
            if (!pos.equals(first)) left = fill(level, pos, left);
        }
        return left;
    }

    private static BigInteger fill(ServerLevel level, BlockPos pos, BigInteger left) {
        if (!level.isLoaded(pos) || level.getBlockState(pos).getBlock() != GTOHJSBlocks.INFINITE_WIRELESS_ENERGY_UNIT.get() ||
                !(level.getBlockEntity(pos) instanceof WirelessEnergyUnitBlockEntity unit)) return left;
        var current = stored(unit);
        var room = InfiniteWirelessEnergyMethods.CAPACITY.subtract(current);
        if (room.signum() <= 0) return left;
        var put = room.min(left);
        var stack = new ItemStack(GTOHJSBlocks.INFINITE_WIRELESS_ENERGY_UNIT.get());
        IDataComponentItem.set(stack, WirelessEnergyUnitBlockEntity.ENERGY, current.add(put));
        WirelessEnergyUnitBlockEntity.onPlaced(level, pos, stack);
        return left.subtract(put);
    }

    private static BigInteger stored(WirelessEnergyUnitBlockEntity unit) {
        var stack = new ItemStack(GTOHJSBlocks.INFINITE_WIRELESS_ENERGY_UNIT.get());
        WirelessEnergyUnitBlockEntity.withEnergy(List.of(stack), unit, stack.getItem());
        var value = WirelessEnergyUnitBlockEntity.stored(stack);
        return value == null ? BigInteger.ZERO : value;
    }
}
