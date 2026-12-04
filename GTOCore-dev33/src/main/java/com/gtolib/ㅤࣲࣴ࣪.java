package com.gtolib;

import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

public final class ㅤࣲࣴ࣪ {
    private ㅤࣲࣴ࣪() {
    }

    public static Vec3 ㅤࣦࣵࣥ(Vec3 var0) {
        Vec3 var1 = Math.abs(var0.y) < 0.999 ? new Vec3(0.0, 1.0, 0.0) : new Vec3(1.0, 0.0, 0.0);
        return var0.cross(var1).normalize();
    }

    public static Vec3 ㅤࣦࣵࣥ(Vec3 var0, Vec3 var1) {
        return var0.subtract(var1.scale(2.0 * var0.dot(var1)));
    }

    @Nullable
    public static Vec3 ㅤࣦࣵࣥ(Vec3 var0, Vec3 var1, double var2, double var4) {
        if (var0.dot(var1) > 0.0) {
            var1 = var1.scale(-1.0);
        }

        double var6 = var2 / var4;
        double var8 = -var0.dot(var1);
        double var10;
        return (var10 = 1.0 - var6 * var6 * Math.max(0.0, 1.0 - var8 * var8)) < 0.0
            ? null
            : var0.scale(var6).add(var1.scale(var6 * var8 - Math.sqrt(var10))).normalize();
    }

    public static Vec3 ㅤࣦࣵࣥ(Vec3 var0, Vec3 var1, Vec3 var2) {
        double var3;
        if ((var3 = Math.clamp(var1.dot(var2), -1.0, 1.0)) < -0.999999999) {
            return var0;
        }

        var1 = var1.cross(var2);
        return var0.add(var1.cross(var0)).add(var1.cross(var1.cross(var0)).scale(1.0 / (var3 + 1.0)));
    }
}
