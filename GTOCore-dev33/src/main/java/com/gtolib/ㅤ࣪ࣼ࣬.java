package com.gtolib;

import com.gto.fastcollection.fastutil.OpenCacheHashSet;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Collections;
import java.util.EnumMap;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.PackResources.ResourceOutput;
import net.minecraft.server.packs.resources.IoSupplier;

public abstract class ㅤ࣪ࣼ࣬ {
    protected final Map<PackType, ㅤ࣭ࣧ࣬> ㅤࣦࣵࣥ = new EnumMap<>(PackType.class);

    protected ㅤ࣪ࣼ࣬() {
    }

    protected abstract Path ㅤࣦࣵࣥ(PackType var1, String var2);

    protected ㅤࣺࣻࣤ ㅤࣦࣵࣥ(boolean var1, String[] var2) {
        if ((var5 = var1 ? this.ㅤࣦࣵࣥ.get(PackType.CLIENT_RESOURCES) : this.ㅤࣦࣵࣥ.get(PackType.SERVER_DATA)) == null) {
            return null;
        }

        int var3 = 1;
        int var4 = var2.length;

        while (var3 < var4) {
            ㅤࣺࣻࣤ var6;
            if ((var6 = var5.ㅤࣦࣵࣥ.get(var2[var3++])) == null) {
                return null;
            }

            if (!(var6 instanceof ㅤ࣭ࣧ࣬ var5)) {
                if (var3 == var4) {
                    return var6;
                }

                return null;
            }
        }

        return null;
    }

    public IoSupplier<InputStream> ㅤࣦࣵࣥ(PackType var1, ResourceLocation var2, Function<String[], Path> var3) {
        return this.ㅤࣦࣵࣥ(ㅤࣶࣽࣻ.ㅤࣦࣵࣥ(var1, var2), var3);
    }

    public IoSupplier<InputStream> ㅤࣦࣵࣥ(String[] var1, Function<String[], Path> var2) {
        if (var1.length > 2) {
            String var3 = var1[0];
            boolean var4;
            if ((var4 = "assets".equals(var3)) || "data".equals(var3)) {
                ㅤࣺࣻࣤ var5;
                if ((var5 = this.ㅤࣦࣵࣥ(var4, var1)) != null) {
                    return var5.ㅤࣦࣵࣥ(var1, var2);
                }

                return null;
            }
        }

        return this.ㅤࣺ࣬ࣾ(var1, var2);
    }

    protected IoSupplier<InputStream> ㅤࣺ࣬ࣾ(String[] var1, Function<String[], Path> var2) {
        Path var3;
        return Files.exists(var3 = (Path)var2.apply(var1)) ? IoSupplier.create(var3) : null;
    }

    public void ㅤࣦࣵࣥ(PackType var1, String var2, String var3, ResourceOutput var4) {
        ㅤ࣭ࣧ࣬ var5;
        if ((var5 = this.ㅤࣦࣵࣥ.get(var1)) != null) {
            Object var6;
            if ((var6 = var5.ㅤࣦࣵࣥ.get(var2)) instanceof ㅤ࣭ࣧ࣬) {
                var10 = (ㅤ࣭ࣧ࣬)var6;
                int var7;
                String[] var12;
                if ((var7 = (var12 = ㅤࣶࣽࣻ.ㅤࣦࣵࣥ(var3)).length) == 0) {
                    var10.ㅤࣦࣵࣥ(var2, this.ㅤࣦࣵࣥ(var1, var2), var3, var4);
                } else {
                    int var8 = 0;

                    while (var8 < var7) {
                        String var9;
                        if (!(var9 = var12[var8++]).isEmpty()) {
                            ㅤࣺࣻࣤ var11;
                            if ((var11 = var10.ㅤࣦࣵࣥ.get(var9)) == null) {
                                return;
                            }

                            if (var8 == var7) {
                                var11.ㅤࣦࣵࣥ(var2, this.ㅤࣦࣵࣥ(var1, var2), var3, var4);
                                return;
                            }

                            if (!(var11 instanceof ㅤ࣭ࣧ࣬ var10)) {
                                return;
                            }
                        }
                    }
                }
            }
        }
    }

    public Set<String> ㅤࣦࣵࣥ(PackType var1) {
        ㅤ࣭ࣧ࣬ var3;
        if ((var3 = this.ㅤࣦࣵࣥ.get(var1)) != null) {
            OpenCacheHashSet var2 = new OpenCacheHashSet();
            var3.ㅤࣦࣵࣥ.forEach((var1x, var2x) -> {
                if (var2x instanceof ㅤ࣭ࣧ࣬) {
                    var2.add(var1x);
                }
            });
            return var2;
        } else {
            return Collections.emptySet();
        }
    }
}
