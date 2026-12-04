package com.gtolib;

import com.gtolib.cache.CacheManager;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import lombok.Generated;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.resources.IoSupplier;
import org.apache.commons.lang3.ArrayUtils;

public class ㅤࣣࣣࣵ extends ㅤ࣭ࣦࣸ implements ㅤࣳࣽ࣫ {
    private static Map<String, ㅤࣣࣣࣵ> ㅤࣦࣨࣻ = CacheManager.ㅤ࣮࣭ࣺ ? new ConcurrentHashMap<>() : null;
    protected Map<String, byte[]> ㅤࣺ࣬ࣾ = CacheManager.ㅤ࣮࣭ࣺ ? new ConcurrentHashMap<>() : null;
    private boolean ㅤ࣯ࣴ࣪ = false;

    public static ㅤࣣࣣࣵ ㅤࣦࣵࣥ(String var0, Function<PackType, Path> var1) {
        return ㅤࣦࣨࣻ != null ? ㅤࣦࣨࣻ.computeIfAbsent(var0, var2 -> ㅤࣺ࣬ࣾ(var0, var1)) : ㅤࣺ࣬ࣾ(var0, var1);
    }

    private static ㅤࣣࣣࣵ ㅤࣺ࣬ࣾ(String var0, Function<PackType, Path> var1) {
        long var2 = System.currentTimeMillis();
        ㅤࣣࣣࣵ var4;
        (var4 = new ㅤࣣࣣࣵ()).ㅤࣦࣵࣥ(var1);
        GTOCore.LOGGER.info("Loaded {} cached resources tree took {} ms", var0, System.currentTimeMillis() - var2);
        return var4;
    }

    @Override
    protected IoSupplier<InputStream> ㅤࣺ࣬ࣾ(String[] var1, Function<String[], Path> var2) {
        if (this.ㅤ࣯ࣴ࣪ && this.ㅤࣺ࣬ࣾ != null) {
            Path var3 = (Path)var2.apply(var1);
            byte[] var4;
            return (var4 = this.ㅤࣺ࣬ࣾ.computeIfAbsent(var3.toString(), var1x -> {
                if (Files.exists(var3)) {
                    try {
                        return Files.readAllBytes(var3);
                    } catch (Exception var2x) {
                    }
                }

                return ArrayUtils.EMPTY_BYTE_ARRAY;
            })).length > 0 ? () -> new ByteArrayInputStream(var4) : null;
        } else {
            return super.ㅤࣺ࣬ࣾ(var1, var2);
        }
    }

    @Override
    protected ㅤࣰࣾࣼ ㅤࣦࣵࣥ() {
        return this.ㅤࣺ࣬ࣾ == null ? ㅤࣰࣾࣼ.ㅤࣺ࣬ࣾ : new ㅤࣹࣨࣷ();
    }

    @Override
    public void clearCache() {
        this.ㅤࣺ࣬ࣾ = null;
        this.ㅤࣦࣵࣥ.values().forEach(var0 -> {
            if (var0 != null) {
                var0.clearCache();
            }
        });
    }

    @Generated
    public void ㅤࣦࣵࣥ(boolean var1) {
        this.ㅤ࣯ࣴ࣪ = var1;
    }

    static {
        CacheManager.ㅤࣦࣵࣥ(() -> {
            ㅤࣦࣨࣻ.values().forEach(ㅤࣳࣽ࣫::clearCache);
            ㅤࣦࣨࣻ = null;
        });
    }
}
