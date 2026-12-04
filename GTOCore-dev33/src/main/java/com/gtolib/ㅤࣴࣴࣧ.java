package com.gtolib;

import com.gtolib.api.data.Dimension;
import com.gtolib.api.data.GTODimensions;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.biome.Biome;
import org.jetbrains.annotations.Nullable;

public final class ㅤࣴࣴࣧ {
    public static final double ㅤࣦࣵࣥ = 293.15;
    private static final double ㅤࣺ࣬ࣾ = 50.0;
    private static final double ㅤ࣮࣭ࣺ = -0.0065;

    public static double ㅤࣦࣵࣥ(@Nullable Level var0, BlockPos var1) {
        if (var0 == null) {
            return 293.15;
        } else {
            ResourceKey var2;
            if (GTODimensions.ㅤࣦࣨࣻ(var2 = var0.dimension())) {
                Dimension var4;
                return (var4 = Dimension.getIncludingOrbits(var2)) == null ? 3.15 : var4.ㅤࣩ࣭ࣨ();
            } else {
                Dimension var3;
                if ((var3 = Dimension.ㅤ࣮࣭ࣺ(var2)) == null || var3 == Dimension.OVERWORLD) {
                    return ㅤࣺ࣬ࣾ(var0, var1);
                } else {
                    return var3.ㅤ࣯ࣴ࣪() ? ㅤࣦࣵࣥ(var0, var3.ㅤ࣮ࣽࣨ(), var3.ㅤࣹ࣪ࣵ()) : var3.ㅤࣩࣴࣻ();
                }
            }
        }
    }

    private static double ㅤࣺ࣬ࣾ(Level var0, BlockPos var1) {
        double var2 = 293.15;
        float var4 = ((Biome)var0.getBiome(var1).value()).getBaseTemperature();
        double var5;
        var2 = (var5 = var2 + (var4 - 0.8) * 50.0) + (var1.getY() - 64) * -0.0065;
        return ㅤࣦࣵࣥ(var0, var2 + 10.0, var2 - 10.0);
    }

    private static double ㅤࣦࣵࣥ(Level var0, double var1, double var3) {
        double var7 = Math.cos(var0.getDayTime() % 24000L / 24000.0 * 2.0 * 3.141592653589793);
        return var1 * (0.5 + var7 * 0.5) + var3 * (0.5 - var7 * 0.5);
    }
}
