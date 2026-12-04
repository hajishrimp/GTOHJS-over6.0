package com.gtolib.redstone;

import com.gtocore.common.data.GTOMachines;
import com.gtolib.api.annotation.KeepName;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.suried.gtoutils.level.LevelStore;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.LevelChunk;

public final class TimerBlockStateLookup {
    private static final boolean ㅤࣦࣵࣥ = !"false".equalsIgnoreCase(System.getProperty("gtocore.timerBlockStateLookup"));
    private static final boolean ㅤࣺ࣬ࣾ = Boolean.getBoolean("gtocore.debug.timerBlockStateLookup");
    private static final LevelStore<TimerBlockStateLookup.ㅤࣩࣸࣻ> ㅤ࣮࣭ࣺ = LevelStore.create(TimerBlockStateLookup.ㅤࣩࣸࣻ::new);

    private TimerBlockStateLookup() {
    }

    public static BlockState ㅤࣦࣵࣥ(Level var0, BlockPos var1, Block var2, Operation<BlockState> var3) {
        ServerLevel var5;
        if (var2 == GTOMachines.REDSTONE_TIMER.get() && var0 instanceof ServerLevel && (var5 = (ServerLevel)var0).getServer().isSameThread()) {
            TimerBlockStateLookup.ㅤࣩࣸࣻ var4 = ㅤࣺ࣬ࣾ ? ㅤࣦࣵࣥ(var0) : null;
            if (ㅤࣦࣵࣥ && !var5.isDebug() && !var5.isOutsideBuildHeight(var1)) {
                LevelChunk var6;
                if ((var6 = var5.getChunkSource().getChunkNow(var1.getX() >> 4, var1.getZ() >> 4)) == null) {
                    if (var4 != null) {
                        var4.ㅤࣺ࣬ࣾ++;
                    }

                    return (BlockState)var3.call(new Object[]{var0, var1});
                } else {
                    if (var4 != null) {
                        var4.ㅤࣦࣵࣥ++;
                    }

                    return var6.getBlockState(var1);
                }
            } else {
                if (var4 != null) {
                    var4.ㅤ࣮࣭ࣺ++;
                }

                return (BlockState)var3.call(new Object[]{var0, var1});
            }
        } else {
            return (BlockState)var3.call(new Object[]{var0, var1});
        }
    }

    private static TimerBlockStateLookup.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(Level var0) {
        return (TimerBlockStateLookup.ㅤࣩࣸࣻ)ㅤ࣮࣭ࣺ.get(var0);
    }

    @KeepName
    public static String debug(Level var0) {
        TimerBlockStateLookup.ㅤࣩࣸࣻ var1;
        return "hits=" + (var1 = (TimerBlockStateLookup.ㅤࣩࣸࣻ)ㅤ࣮࣭ࣺ.get(var0)).ㅤࣦࣵࣥ + ", misses=" + var1.ㅤࣺ࣬ࣾ + ", passthrough=" + var1.ㅤ࣮࣭ࣺ;
    }

    static final class ㅤࣩࣸࣻ {
        long ㅤࣦࣵࣥ;
        long ㅤࣺ࣬ࣾ;
        long ㅤ࣮࣭ࣺ;

        private ㅤࣩࣸࣻ() {
        }
    }
}
