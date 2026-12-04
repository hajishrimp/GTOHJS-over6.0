package com.gtolib;

import com.google.common.base.Joiner;
import java.nio.file.Path;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.PackType;

public final class ㅤࣶࣽࣻ {
    private static final Joiner ㅤࣦࣵࣥ = Joiner.on('/');
    private static final ConcurrentHashMap<String, String[]> ㅤࣺ࣬ࣾ = new ConcurrentHashMap<>();

    private ㅤࣶࣽࣻ() {
    }

    public static Path ㅤࣦࣵࣥ(Path var0, int var1, String... var2) {
        int var3;

        return switch (var3 = var2.length - var1) {
            case 0 -> {
            }
            case 1 -> var0.resolve(var2[var1]);
            default -> {
                String[] var4 = new String[--var3];
                System.arraycopy(var2, var1 + 1, var4, 0, var3);
                yield var0.resolve(var0.getFileSystem().getPath(var2[var1], var4));
            }
        };
    }

    public static Path ㅤࣦࣵࣥ(Path var0, String... var1) {
        int var2;

        return switch (var2 = var1.length) {
            case 0 -> {
            }
            case 1 -> var0.resolve(var1[0]);
            default -> {
                String[] var3 = new String[--var2];
                System.arraycopy(var1, 1, var3, 0, var2);
                yield var0.resolve(var0.getFileSystem().getPath(var1[0], var3));
            }
        };
    }

    public static String[] ㅤࣦࣵࣥ(String var0) {
        return ㅤࣺ࣬ࣾ.computeIfAbsent(var0, var1 -> {
            String[] var2 = var0.split("/");

            for (int var3 = 0; var3 < var2.length; var3++) {
                var2[var3] = var2[var3].intern();
            }

            return var2;
        });
    }

    public static boolean ㅤࣦࣵࣥ(Path var0) {
        if (var0.getFileName() != null && var0.getNameCount() != 0) {
            String var2;
            if ((var2 = ㅤࣦࣵࣥ.join(var0)).isEmpty()) {
                return false;
            }

            for (int var1 = 0; var1 < var2.length(); var1++) {
                if (!ResourceLocation.validPathChar(var2.charAt(var1))) {
                    return false;
                }
            }

            return true;
        } else {
            return false;
        }
    }

    public static String[] ㅤࣦࣵࣥ(PackType var0, ResourceLocation var1) {
        String[] var2;
        int var3;
        String[] var4;
        (var4 = new String[(var3 = (var2 = var1.getPath().split("/")).length) + 2])[0] = var0.getDirectory();
        var4[1] = var1.getNamespace();
        System.arraycopy(var2, 0, var4, 2, var3);
        return var4;
    }

    public static String[] ㅤࣦࣵࣥ(ResourceLocation var0) {
        String[] var1;
        int var2;
        String[] var3;
        (var3 = new String[(var2 = (var1 = var0.getPath().split("/")).length) + 1])[0] = var0.getNamespace();
        System.arraycopy(var1, 0, var3, 1, var2);
        return var3;
    }
}
