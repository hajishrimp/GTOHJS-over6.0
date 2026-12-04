package com.gtolib;

import com.gtolib.cache.CacheManager;
import com.gtolib.utils.FileUtils;
import com.gtolib.utils.GTOUtils;
import it.unimi.dsi.fastutil.Pair;
import java.nio.file.Path;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.packs.PackType;

public class ㅤࣲࣺࣶ extends ㅤࣣࣣࣵ {
    private static Map<String, ㅤࣲࣺࣶ> ㅤࣦࣨࣻ = CacheManager.ㅤ࣮࣭ࣺ ? new ConcurrentHashMap<>() : null;
    private static Map<String, ㅤࣲࣺࣶ> ㅤ࣯ࣴ࣪ = CacheManager.ㅤ࣮࣭ࣺ ? new ConcurrentHashMap<>() : null;
    private static boolean ㅤࣱࣳࣥ;

    public static ㅤࣲࣺࣶ ㅤࣦࣵࣥ(String var0, boolean var1, Function<PackType, Path> var2) {
        Map var3;
        return (var3 = var1 ? ㅤࣦࣨࣻ : ㅤ࣯ࣴ࣪) != null ? var3.computeIfAbsent(var0, var3x -> ㅤࣺ࣬ࣾ(var0, var1, var2)) : ㅤࣺ࣬ࣾ(var0, var1, var2);
    }

    private static ㅤࣲࣺࣶ ㅤࣺ࣬ࣾ(String var0, boolean var1, Function<PackType, Path> var2) {
        long var3 = System.currentTimeMillis();
        ㅤࣲࣺࣶ var5 = new ㅤࣲࣺࣶ();
        Pair var9;
        if (var1 && CacheManager.ㅤࣦࣵࣥ != null && (var9 = CacheManager.ㅤࣦࣵࣥ.get(var0)) != null) {
            var5.ㅤࣦࣵࣥ.put(PackType.CLIENT_RESOURCES, (ㅤ࣭ࣧ࣬)((Map)var9.right()).get(PackType.CLIENT_RESOURCES));
            var5.ㅤࣦࣵࣥ.put(PackType.SERVER_DATA, (ㅤ࣭ࣧ࣬)((Map)var9.right()).get(PackType.SERVER_DATA));
            var5.ㅤࣺ࣬ࣾ = (Map<String, byte[]>)var9.left();
        }

        if (var5.ㅤࣦࣵࣥ.isEmpty()) {
            FileUtils.ㅤࣺ࣬ࣾ(CacheManager.getCacheFile(var0 + ".bin"), var1x -> {
                ㅤࣰࣩࣺ var2x;
                ㅤࣰࣩࣺ var3x;
                if ((var2x = ㅤࣰࣩࣺ.ㅤࣦࣵࣥ(var1x, var5::ㅤࣦࣵࣥ)) != null && (var3x = ㅤࣰࣩࣺ.ㅤࣦࣵࣥ(var1x, var5::ㅤࣦࣵࣥ)) != null) {
                    var5.ㅤࣦࣵࣥ.put(PackType.CLIENT_RESOURCES, var2x instanceof ㅤࣰࣾࣼ ? null : (ㅤ࣭ࣧ࣬)var2x);
                    var5.ㅤࣦࣵࣥ.put(PackType.SERVER_DATA, var3x instanceof ㅤࣰࣾࣼ ? null : (ㅤ࣭ࣧ࣬)var3x);
                }
            });
        }

        if (var5.ㅤࣦࣵࣥ.isEmpty()) {
            var5.ㅤࣦࣵࣥ(var2);
            GTOUtils.asyncExecute(() -> FileUtils.ㅤࣦࣵࣥ(CacheManager.getCacheFile(var0 + ".bin"), var1xx -> {
                Iterator var3x = var5.ㅤࣦࣵࣥ.values().iterator();

                while (var3x.hasNext()) {
                    ㅤ࣭ࣧ࣬ var2x;
                    if ((var2x = (ㅤ࣭ࣧ࣬)var3x.next()) instanceof ㅤࣱࣴࣥ) {
                        ㅤࣱࣴࣥ var4;
                        (var4 = (ㅤࣱࣴࣥ)var2x).ㅤࣦࣵࣥ(var1xx, false);
                    } else {
                        var1xx.writeByte(0);
                    }
                }
            }));
        } else {
            PackType[] var10;
            int var6 = (var10 = PackType.values()).length;

            for (int var7 = 0; var7 < var6; var7++) {
                PackType var8 = var10[var7];
                var5.ㅤ࣮࣭ࣺ.put(var8, (Path)var2.apply(var8));
            }
        }

        GTOCore.LOGGER.info("Loaded {} saveable resources tree took {} ms", var0, System.currentTimeMillis() - var3);
        return var5;
    }

    @Override
    protected ㅤ࣭ࣧ࣬ ㅤࣺ࣬ࣾ() {
        return new ㅤࣱࣴࣥ();
    }

    @Override
    protected ㅤࣰࣾࣼ ㅤࣦࣵࣥ() {
        return this.ㅤࣺ࣬ࣾ == null ? ㅤࣰࣾࣼ.ㅤࣺ࣬ࣾ : new ㅤࣦࣽࣨ();
    }

    public static synchronized void ㅤ࣮࣭ࣺ() {
        if (!ㅤࣱࣳࣥ) {
            ㅤࣱࣳࣥ = true;
            CacheManager.ㅤࣦࣵࣥ = null;
            FileUtils.ㅤࣦࣵࣥ(CacheManager.getCacheFile("resources"), var0 -> {
                long var1 = System.currentTimeMillis();
                var0.writeVarInt(ㅤࣦࣨࣻ.size());
                ㅤࣦࣨࣻ.forEach((var1x, var2) -> {
                    var0.writeUtf(var1x);
                    var2.ㅤࣦࣵࣥ(var0);
                });
                GTOCore.LOGGER.info("Saved cached resources took {} ms", System.currentTimeMillis() - var1);
            });
        }
    }

    private void ㅤࣦࣵࣥ(FriendlyByteBuf var1) {
        CacheManager.ㅤࣺ࣬ࣾ.encode(var1, this.ㅤࣺ࣬ࣾ);
        Iterator var2 = this.ㅤࣦࣵࣥ.values().iterator();

        while (var2.hasNext()) {
            ㅤ࣭ࣧ࣬ var3;
            if ((var3 = (ㅤ࣭ࣧ࣬)var2.next()) instanceof ㅤࣱࣴࣥ) {
                ㅤࣱࣴࣥ var4;
                (var4 = (ㅤࣱࣴࣥ)var3).ㅤࣦࣵࣥ(var1, true);
            } else {
                var1.writeByte(0);
            }
        }
    }

    static {
        CacheManager.ㅤࣦࣵࣥ(() -> {
            ㅤ࣯ࣴ࣪.values().forEach(ㅤࣳࣽ࣫::clearCache);
            ㅤ࣯ࣴ࣪ = null;
        });
        CacheManager.ㅤࣦࣵࣥ(() -> {
            ㅤࣦࣨࣻ.values().forEach(ㅤࣳࣽ࣫::clearCache);
            ㅤࣦࣨࣻ = null;
        });
    }
}
