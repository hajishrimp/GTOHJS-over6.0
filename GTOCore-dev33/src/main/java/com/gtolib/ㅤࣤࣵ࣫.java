package com.gtolib;

import it.unimi.dsi.fastutil.Pair;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.PackResources.ResourceOutput;
import net.minecraft.server.packs.resources.IoSupplier;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

public final class ㅤࣤࣵ࣫ {
    private ㅤࣤࣵ࣫() {
    }

    public static List<Pair<Path, ㅤࣲࣺࣶ>> ㅤࣦࣵࣥ(ㅤ࣮ࣩࣵ var0, List<Path> var1) {
        if (var0.gtolib$getRootTreesCache() != null) {
            return var0.gtolib$getRootTreesCache();
        }

        synchronized (var0) {
            if (var0.gtolib$getRootTreesCache() != null) {
                return var0.gtolib$getRootTreesCache();
            }

            var1 = var1.stream()
                .map(var0x -> Pair.of(var0x, ㅤࣲࣺࣶ.ㅤࣦࣵࣥ("vanilla" + var0x.toString(), true, var1x -> var0x.resolve(var1x.getDirectory()))))
                .toList();
            var0.gtolib$setRootTreesCache(var1);
            return var1;
        }
    }

    public static Map<PackType, List<Pair<Path, ㅤࣲࣺࣶ>>> ㅤࣦࣵࣥ(ㅤ࣮ࣩࣵ var0, Map<PackType, List<Path>> var1) {
        if (var0.gtolib$getTreeForTypeCache() != null) {
            return var0.gtolib$getTreeForTypeCache();
        }

        synchronized (var0) {
            if (var0.gtolib$getTreeForTypeCache() != null) {
                return var0.gtolib$getTreeForTypeCache();
            }

            var0.gtolib$setTreeForTypeCache(new EnumMap<>(PackType.class));

            for (Entry var3 : var1.entrySet()) {
                var0.gtolib$getTreeForTypeCache()
                    .put(
                        (PackType)var3.getKey(),
                        ((List)var3.getValue())
                            .stream()
                            .map(
                                var1x -> Pair.of(
                                    var1x, ㅤࣲࣺࣶ.ㅤࣦࣵࣥ("vanilla_" + ((PackType)var3.getKey()).getDirectory() + var1x.toString(), true, var1xx -> var1x)
                                )
                            )
                            .toList()
                    );
            }

            return var0.gtolib$getTreeForTypeCache();
        }
    }

    public static IoSupplier<InputStream> ㅤࣦࣵࣥ(List<Path> var0) {
        Iterator var2 = var0.iterator();

        while (var2.hasNext()) {
            Path var1;
            if (Files.exists(var1 = ((Path)var2.next()).resolve("pack.mcmeta"))) {
                return IoSupplier.create(var1);
            }
        }

        return null;
    }

    public static void ㅤࣦࣵࣥ(List<Pair<Path, ㅤࣲࣺࣶ>> var0, String[] var1, CallbackInfoReturnable<IoSupplier<InputStream>> var2) {
        Iterator var4 = var0.iterator();

        while (var4.hasNext()) {
            Pair var3;
            IoSupplier var5;
            if ((var5 = ((ㅤࣲࣺࣶ)(var3 = (Pair)var4.next()).right()).ㅤࣦࣵࣥ(var1, var1x -> ㅤࣶࣽࣻ.ㅤࣦࣵࣥ((Path)var3.left(), var1x))) != null) {
                var2.setReturnValue(var5);
                return;
            }
        }

        var2.setReturnValue(null);
    }

    public static void ㅤࣦࣵࣥ(Map<PackType, List<Pair<Path, ㅤࣲࣺࣶ>>> var0, PackType var1, String var2, String var3, ResourceOutput var4, CallbackInfo var5) {
        var5.cancel();
        List var8;
        int var9;
        if ((var9 = (var8 = (List)var0.get(var1)).size()) == 1) {
            ((ㅤࣲࣺࣶ)((Pair)var8.get(0)).right()).ㅤࣦࣵࣥ(var1, var2, var3, var4);
        } else {
            if (var9 > 1) {
                HashMap var6 = new HashMap();

                for (int var7 = 0; var7 < var9 - 1; var7++) {
                    ((ㅤࣲࣺࣶ)((Pair)var8.get(var7)).right()).ㅤࣦࣵࣥ(var1, var2, var3, var6::putIfAbsent);
                }

                if (var6.isEmpty()) {
                    ((ㅤࣲࣺࣶ)((Pair)var8.get(var9 - 1)).right()).ㅤࣦࣵࣥ(var1, var2, var3, var4);
                    return;
                }

                ((ㅤࣲࣺࣶ)((Pair)var8.get(var9 - 1)).right()).ㅤࣦࣵࣥ(var1, var2, var3, var6::putIfAbsent);
                var6.forEach(var4);
            }
        }
    }

    public static void ㅤࣦࣵࣥ(
        Map<PackType, List<Pair<Path, ㅤࣲࣺࣶ>>> var0, PackType var1, ResourceLocation var2, CallbackInfoReturnable<IoSupplier<InputStream>> var3
    ) {
        Iterator var5 = ((List)var0.get(var1)).iterator();

        while (var5.hasNext()) {
            Pair var4;
            IoSupplier var6;
            if ((var6 = ((ㅤࣲࣺࣶ)(var4 = (Pair)var5.next()).right()).ㅤࣦࣵࣥ(var1, var2, var1x -> ㅤࣶࣽࣻ.ㅤࣦࣵࣥ((Path)var4.left(), 1, var1x))) != null) {
                var3.setReturnValue(var6);
                return;
            }
        }

        var3.setReturnValue(null);
    }
}
