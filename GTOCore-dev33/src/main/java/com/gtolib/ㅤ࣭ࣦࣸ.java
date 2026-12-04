package com.gtolib;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Stream;
import net.minecraft.server.packs.PackType;

public class ㅤ࣭ࣦࣸ extends ㅤ࣪ࣼ࣬ {
    protected final Map<PackType, Path> ㅤ࣮࣭ࣺ = new EnumMap<>(PackType.class);

    protected ㅤ࣭ࣦࣸ() {
    }

    protected void ㅤࣦࣵࣥ(Function<PackType, Path> var1) {
        PackType[] var2;
        int var3 = (var2 = PackType.values()).length;

        for (int var4 = 0; var4 < var3; var4++) {
            PackType var5 = var2[var4];
            ㅤ࣭ࣧ࣬ var6 = this.ㅤࣺ࣬ࣾ();
            this.ㅤࣦࣵࣥ.put(var5, var6);
            Path var7 = (Path)var1.apply(var5);
            this.ㅤ࣮࣭ࣺ.put(var5, var7);

            try (Stream var8 = Files.find(var7, 2147483647, (var0, var1x) -> var1x.isRegularFile())) {
                var8.<Path>map(var1x -> var7.relativize(var1x.toAbsolutePath())).filter(ㅤࣶࣽࣻ::ㅤࣦࣵࣥ).forEach(var2x -> {
                    int var3x = var2x.getNameCount();
                    int var4x = 0;

                    while (var4x < var3x) {
                        if (var6.ㅤࣦࣵࣥ == null) {
                            var6.ㅤࣦࣵࣥ = new HashMap<>();
                        }

                        String var5x = var2x.getName(var4x).toString();
                        var4x++;
                        var6 = (ㅤ࣭ࣧ࣬)var6.ㅤࣦࣵࣥ.computeIfAbsent(var4x < var3x ? var5x.intern() : var5x, var1xx -> this.ㅤࣺ࣬ࣾ());
                    }
                });
            } catch (IOException var11) {
            }

            if (var6.ㅤࣦࣵࣥ()) {
                this.ㅤࣦࣵࣥ.put(var5, null);
            } else {
                var6.ㅤࣦࣵࣥ(this::ㅤࣦࣵࣥ);
            }
        }
    }

    @Override
    protected Path ㅤࣦࣵࣥ(PackType var1, String var2) {
        return this.ㅤ࣮࣭ࣺ.get(var1).resolve(var2);
    }

    protected ㅤ࣭ࣧ࣬ ㅤࣺ࣬ࣾ() {
        return new ㅤ࣭ࣧ࣬();
    }

    protected ㅤࣰࣾࣼ ㅤࣦࣵࣥ() {
        return ㅤࣰࣾࣼ.ㅤࣺ࣬ࣾ;
    }
}
