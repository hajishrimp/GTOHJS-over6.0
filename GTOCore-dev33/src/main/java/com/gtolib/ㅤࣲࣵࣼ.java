package com.gtolib;

import com.gregtechceu.gtceu.api.blockentity.GTBlockEntity;
import com.gregtechceu.gtceu.api.blockentity.MetaMachineBlockEntity;
import com.gregtechceu.gtceu.api.pattern.MultiblockState;
import com.gregtechceu.gtceu.api.pattern.MultiblockWorldData;
import java.util.ArrayList;
import java.util.Map;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.entity.TickingBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.LevelChunk.RebindableTickingBlockEntityWrapper;

public final class ㅤࣲࣵࣼ {
    private ㅤࣲࣵࣼ() {
    }

    public static String ㅤࣦࣵࣥ(Class<?> var0, BlockEntity var1) {
        MetaMachineBlockEntity var2;
        return var1 instanceof MetaMachineBlockEntity ? (var2 = (MetaMachineBlockEntity)var1).metaMachine.getDefinition().toString() : var0.getName();
    }

    public static <T extends BlockEntity> BlockEntityTicker<T> ㅤࣦࣵࣥ(BlockState var0, Level var1, BlockEntityType<T> var2, T var3, ChunkPos var4) {
        return ㅤࣦࣵࣥ(var1, var4, var3) ? null : var0.getTicker(var1, var2);
    }

    private static boolean ㅤࣦࣵࣥ(Level var0, ChunkPos var1, BlockEntity var2) {
        if (var2 instanceof GTBlockEntity) {
            return false;
        }

        ServerLevel var6;
        MultiblockWorldData var7;
        MultiblockState[] var8;
        if (var0 instanceof ServerLevel
            && (var7 = MultiblockWorldData.get(var6 = (ServerLevel)var0)) != null
            && (var8 = var7.getControllersInChunk(var1.toLong())) != null) {
            long var4 = var2.getBlockPos().asLong();
            int var9 = var8.length;

            for (int var10 = 0; var10 < var9; var10++) {
                MultiblockState var3;
                if ((var3 = var8[var10]).blockEntityCache.contains(var4)) {
                    return true;
                }
            }
        }

        return false;
    }

    public static void ㅤࣦࣵࣥ(Map<BlockPos, BlockEntity> var0, Map<BlockPos, RebindableTickingBlockEntityWrapper> var1, TickingBlockEntity var2) {
        ArrayList var3;
        (var3 = new ArrayList(var0.values())).forEach(BlockEntity::onChunkUnloaded);
        var3.forEach(BlockEntity::setRemoved);
        var0.clear();
        ArrayList var5 = new ArrayList(var1.values());
        int var6 = 0;

        for (int var4 = var5.size(); var6 < var4; var6++) {
            ((RebindableTickingBlockEntityWrapper)var5.get(var6)).rebind(var2);
        }

        var1.clear();
    }
}
