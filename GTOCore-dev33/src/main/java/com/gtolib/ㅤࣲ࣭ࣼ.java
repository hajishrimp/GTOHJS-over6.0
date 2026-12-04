package com.gtolib;

import com.gtolib.cache.CacheManager;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Path;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.resources.IoSupplier;

public class ㅤࣲ࣭ࣼ extends ㅤ࣪ࣼ࣬ {
    private static Map<String, ㅤࣲ࣭ࣼ> ㅤࣺ࣬ࣾ = CacheManager.ㅤ࣮࣭ࣺ ? new ConcurrentHashMap<>() : null;
    private final Map<String, byte[]> ㅤ࣮࣭ࣺ = new HashMap<>();

    public static ㅤࣲ࣭ࣼ ㅤࣦࣵࣥ(String var0, ZipFile var1) {
        return ㅤࣺ࣬ࣾ != null ? ㅤࣺ࣬ࣾ.computeIfAbsent(var0, var2 -> ㅤࣺ࣬ࣾ(var0, var1)) : ㅤࣺ࣬ࣾ(var0, var1);
    }

    private static ㅤࣲ࣭ࣼ ㅤࣺ࣬ࣾ(String var0, ZipFile var1) {
        long var2 = System.currentTimeMillis();
        ㅤࣲ࣭ࣼ var4 = new ㅤࣲ࣭ࣼ();
        Enumeration var5 = var1.entries();

        while (var5.hasMoreElements()) {
            ZipEntry var6;
            if (!(var6 = (ZipEntry)var5.nextElement()).isDirectory()) {
                String var7 = var6.getName();

                try (InputStream var15 = var1.getInputStream(var6)) {
                    byte[] var8 = var15.readAllBytes();
                    String[] var9;
                    if ((var9 = ㅤࣶࣽࣻ.ㅤࣦࣵࣥ(var7)).length > 2) {
                        String var10 = var9[0];
                        boolean var11;
                        if ((var11 = "assets".equals(var10)) || "data".equals(var10)) {
                            var4.ㅤࣦࣵࣥ(var11, var9, var8);
                            continue;
                        }
                    }

                    var4.ㅤ࣮࣭ࣺ.put(var7, var8);
                } catch (IOException var14) {
                    GTOCore.LOGGER.error("Failed to load resource {}", var7, var14);
                }
            }
        }

        GTOCore.LOGGER.info("Loaded {} zip resources tree took {}ms", var0, System.currentTimeMillis() - var2);
        return var4;
    }

    private ㅤࣲ࣭ࣼ() {
    }

    private void ㅤࣦࣵࣥ(boolean var1, String[] var2, byte[] var3) {
        ㅤ࣭ࣧ࣬ var7 = this.ㅤࣦࣵࣥ.computeIfAbsent(var1 ? PackType.CLIENT_RESOURCES : PackType.SERVER_DATA, var0 -> new ㅤ࣭ࣧ࣬());
        int var4 = 1;
        int var5 = var2.length;

        while (var4 < var5) {
            if (var7.ㅤࣦࣵࣥ == null) {
                var7.ㅤࣦࣵࣥ = new HashMap<>();
            }

            String var6 = var2[var4++];
            if (var4 == var5) {
                var7.ㅤࣦࣵࣥ.put(var6, new ㅤ࣮ࣤࣳ(var3));
            } else {
                var7 = (ㅤ࣭ࣧ࣬)var7.ㅤࣦࣵࣥ.computeIfAbsent(var6, var0 -> new ㅤ࣭ࣧ࣬());
            }
        }
    }

    @Override
    protected Path ㅤࣦࣵࣥ(PackType var1, String var2) {
        return null;
    }

    @Override
    protected IoSupplier<InputStream> ㅤࣺ࣬ࣾ(String[] var1, Function<String[], Path> var2) {
        byte[] var3;
        return (var3 = this.ㅤ࣮࣭ࣺ.get(String.join("/", var1))) == null ? null : () -> new ByteArrayInputStream(var3);
    }

    static {
        CacheManager.ㅤࣦࣵࣥ(() -> ㅤࣺ࣬ࣾ = null);
    }
}
