package com.gtolib.implant;

import com.gregtechceu.gtceu.api.tooltip.ElectricText;
import com.gregtechceu.gtceu.common.blockentity.CableBlockEntity;
import com.gtocore.common.data.GTOBlockEntityIndexes;
import com.gtolib.ㅤࣾࣽ࣬;
import com.gtolib.api.scope.GTOScopes;
import com.suried.gtoutils.schedule.Cadence;
import com.suried.gtoutils.spatial.BlockRange;
import it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2IntOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2FloatMap.Entry;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import net.minecraft.server.level.ServerPlayer;

public final class CurrentVision {
    public static final int RADIUS = 12;
    private static final int ㅤࣺ࣬ࣾ = 4;
    private static final int ㅤ࣮࣭ࣺ = 5;
    private static final int ㅤࣦࣨࣻ = 96;

    private CurrentVision() {
    }

    static void ㅤࣦࣵࣥ() {
        GTOScopes.PLAYER.install("current_vision", (var0, var1) -> var0.when(() -> Implants.ㅤࣦࣵࣥ(var1, Implants.CURRENT_VISION), var1x -> {
            Long2FloatOpenHashMap var2 = new Long2FloatOpenHashMap();
            Long2IntOpenHashMap var3 = new Long2IntOpenHashMap();
            int[] var4 = new int[]{0};
            var1x.repeat(Cadence.every(4), () -> {
                ㅤࣦࣵࣥ(var1, var2, var3);
                if (++var4[0] >= 5) {
                    var4[0] = 0;
                    ㅤࣺ࣬ࣾ(var1, var2, var3);
                    var2.clear();
                    var3.clear();
                }
            });
            var1x.onDispose(() -> {
                var2.clear();
                ㅤࣺ࣬ࣾ(var1, var2, var3);
            });
        }));
    }

    private static void ㅤࣦࣵࣥ(ServerPlayer var0, Long2FloatOpenHashMap var1, Long2IntOpenHashMap var2) {
        GTOBlockEntityIndexes.CABLES.forEach(var0.level(), var0.blockPosition(), BlockRange.sphere(12), null, var2x -> {
            float var3;
            if (!((var3 = (float)var2x.getCurrentAmperage()) <= 0.0F)) {
                long var4 = var2x.getBlockPos().asLong();
                if (var3 > var1.get(var4)) {
                    var1.put(var4, var3);
                }

                var2.put(var4, ㅤࣦࣵࣥ(var2x));
            }
        });
    }

    private static int ㅤࣦࣵࣥ(CableBlockEntity var0) {
        long var1;
        int var3 = ElectricText.tierOf((var1 = var0.getCurrentVoltage()) > 0L ? var1 : var0.getMaxVoltage());
        return (int)Math.min(16777215L, var0.getMaxAmperage()) << 8 | var3 & 0xFF;
    }

    private static void ㅤࣺ࣬ࣾ(ServerPlayer var0, Long2FloatOpenHashMap var1, Long2IntOpenHashMap var2) {
        ㅤࣾࣽ࣬.ㅤࣦࣵࣥ(var0, var2x -> {
            var2x.writeByte(1);
            int var3 = Math.min(96, var1.size());
            var2x.writeVarInt(var3);
            ObjectIterator var6 = var1.long2FloatEntrySet().fastIterator();

            for (int var4 = 0; var4 < var3 && var6.hasNext(); var4++) {
                Entry var5 = (Entry)var6.next();
                var2x.writeLong(var5.getLongKey());
                var2x.writeFloat(var5.getFloatValue());
                var2x.writeVarInt(var2.get(var5.getLongKey()));
            }
        });
    }
}
