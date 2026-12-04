package com.gtolib;

import com.gtolib.api.data.Dimension;
import com.gtolib.api.wireless.energy.GridDemo;
import it.unimi.dsi.fastutil.objects.ObjectList;

public final class ㅤࣤࣳࣾ {
    private static final int[] ㅤࣦࣵࣥ = new int[]{30, 14, 22, 18, 26};
    private static final int[] ㅤࣺ࣬ࣾ = new int[]{20, 28, 16, 24};

    private ㅤࣤࣳࣾ() {
    }

    public static void ㅤࣦࣵࣥ(GridDemo.Scenario var0, ㅤࣩࣾࣴ var1) {
        switch (var0) {
            case SOLAR:
                ㅤࣦࣵࣥ(var1);
                return;
            case REALMS:
                ㅤࣺ࣬ࣾ(var1);
                return;
            case SATURATED:
                ㅤ࣮࣭ࣺ(var1);
                return;
            case LARGE:
                ㅤࣦࣨࣻ(var1);
            case EMPTY:
        }
    }

    private static void ㅤࣦࣵࣥ(ㅤࣩࣾࣴ var0) {
        var0.ㅤࣦࣵࣥ(Dimension.OVERWORLD, 72, 10, 0.8)
            .ㅤࣦࣵࣥ(Dimension.ㅤ࣮࣭ࣺ, 64, 9, 0.3)
            .ㅤࣦࣵࣥ(Dimension.ㅤࣦࣨࣻ, 62, 7, 0.0)
            .ㅤࣦࣵࣥ(Dimension.ㅤ࣯ࣴ࣪, 60, 8, 1.0)
            .ㅤࣦࣵࣥ(Dimension.ㅤࣥࣼࣷ, 58, 6, 0.05)
            .ㅤࣦࣵࣥ(Dimension.ㅤ࣭ࣤࣳ, 66, 9, 0.55)
            .ㅤࣦࣵࣥ(Dimension.ㅤ࣭ࣩࣶ, 56, 5, 0.15)
            .ㅤࣦࣵࣥ(Dimension.ㅤࣲࣶࣥ, 64, 9, 0.45)
            .ㅤࣦࣵࣥ(Dimension.THE_NETHER, 60, 8, 0.7)
            .ㅤࣦࣵࣥ(Dimension.ㅤࣱࣾࣧ, 56, 5, 0.2)
            .ㅤࣦࣵࣥ(Dimension.ㅤ࣬ࣾࣨ, 50, 4, 0.95);
        var0.ㅤࣦࣵࣥ(Dimension.OVERWORLD, Dimension.ㅤ࣮࣭ࣺ, 10, 2)
            .ㅤࣦࣵࣥ(Dimension.ㅤ࣮࣭ࣺ, Dimension.ㅤࣦࣨࣻ, 7)
            .ㅤࣦࣵࣥ(Dimension.OVERWORLD, Dimension.ㅤ࣯ࣴ࣪, 9)
            .ㅤࣦࣵࣥ(Dimension.ㅤ࣯ࣴ࣪, Dimension.ㅤࣱࣳࣥ, 6)
            .ㅤࣦࣵࣥ(Dimension.ㅤࣦࣨࣻ, Dimension.ㅤࣥࣼࣷ, 6)
            .ㅤࣦࣵࣥ(Dimension.ㅤࣥࣼࣷ, Dimension.ㅤࣹࣳࣷ, 5)
            .ㅤࣦࣵࣥ(Dimension.ㅤࣹࣳࣷ, Dimension.ㅤࣲ࣯ࣣ, 5)
            .ㅤࣦࣵࣥ(Dimension.ㅤࣲ࣯ࣣ, Dimension.ㅤ࣭ࣤࣳ, 8)
            .ㅤࣦࣵࣥ(Dimension.ㅤ࣭ࣤࣳ, Dimension.ㅤࣲࣦࣻ, 6)
            .ㅤࣦࣵࣥ(Dimension.ㅤࣦࣨࣻ, Dimension.ㅤ࣭ࣤࣳ, 6)
            .ㅤࣦࣵࣥ(Dimension.OVERWORLD, Dimension.ㅤ࣭ࣤࣳ, 3)
            .ㅤࣦࣵࣥ(Dimension.ㅤ࣭ࣤࣳ, Dimension.ㅤ࣭ࣩࣶ, 5)
            .ㅤࣦࣵࣥ(Dimension.OVERWORLD, Dimension.THE_NETHER, 8)
            .ㅤࣦࣵࣥ(Dimension.THE_NETHER, Dimension.ㅤࣱࣾࣧ, 5)
            .ㅤࣦࣵࣥ(Dimension.THE_NETHER, Dimension.ㅤ࣬ࣾࣨ, 3)
            .ㅤࣦࣵࣥ(Dimension.OVERWORLD, Dimension.ㅤࣲࣶࣥ, 9)
            .ㅤࣦࣵࣥ(Dimension.ㅤࣲࣶࣥ, Dimension.ㅤࣹࣦ࣪, 7);
        var0.ㅤࣦࣵࣥ(Dimension.ㅤࣦࣨࣻ, 17179869184L)
            .ㅤࣦࣵࣥ(Dimension.ㅤࣹࣳࣷ, 2097152L)
            .ㅤࣦࣵࣥ(Dimension.ㅤࣱࣾࣧ, 32768L)
            .ㅤࣦࣵࣥ(Dimension.ㅤࣱࣳࣥ, 131072L)
            .ㅤࣦࣵࣥ(Dimension.ㅤࣹࣦ࣪, 4194304L)
            .ㅤࣦࣵࣥ(Dimension.ㅤࣲࣦࣻ, 524288L);
        var0.ㅤࣺ࣬ࣾ(Dimension.THE_NETHER, 1048576L).ㅤࣺ࣬ࣾ(Dimension.ㅤ࣭ࣤࣳ, 262144L).ㅤࣺ࣬ࣾ(Dimension.ㅤ࣭ࣩࣶ, 65536L);
    }

    private static void ㅤࣺ࣬ࣾ(ㅤࣩࣾࣴ var0) {
        var0.ㅤࣦࣵࣥ(Dimension.OVERWORLD, 68, 9, 0.6)
            .ㅤࣦࣵࣥ(Dimension.THE_NETHER, 64, 9, 0.85)
            .ㅤࣦࣵࣥ(Dimension.ㅤࣱࣾࣧ, 62, 8, 0.4)
            .ㅤࣦࣵࣥ(Dimension.OTHERSIDE, 60, 7, 0.1)
            .ㅤࣦࣵࣥ(Dimension.ALFHEIM, 58, 7, 0.0)
            .ㅤࣦࣵࣥ(Dimension.ㅤࣰࣶࣷ, 56, 6, 0.65)
            .ㅤࣦࣵࣥ(Dimension.ㅤࣩ࣭ࣨ, 54, 5, 1.0)
            .ㅤࣦࣵࣥ(Dimension.ㅤ࣬ࣾࣨ, 60, 8, 0.3);
        var0.ㅤࣦࣵࣥ(Dimension.THE_NETHER, Dimension.ㅤࣱࣾࣧ, 8)
            .ㅤࣦࣵࣥ(Dimension.ㅤࣱࣾࣧ, Dimension.OTHERSIDE, 7)
            .ㅤࣦࣵࣥ(Dimension.OTHERSIDE, Dimension.ALFHEIM, 6)
            .ㅤࣦࣵࣥ(Dimension.ALFHEIM, Dimension.ㅤࣰࣶࣷ, 6)
            .ㅤࣦࣵࣥ(Dimension.ㅤࣰࣶࣷ, Dimension.ㅤࣩ࣭ࣨ, 5)
            .ㅤࣦࣵࣥ(Dimension.ㅤࣩ࣭ࣨ, Dimension.ㅤ࣬ࣾࣨ, 5)
            .ㅤࣦࣵࣥ(Dimension.ㅤ࣬ࣾࣨ, Dimension.ㅤࣲ࣮ࣤ, 7)
            .ㅤࣦࣵࣥ(Dimension.ㅤࣲ࣮ࣤ, Dimension.THE_NETHER, 7)
            .ㅤࣦࣵࣥ(Dimension.OVERWORLD, Dimension.THE_NETHER, 9, 2)
            .ㅤࣦࣵࣥ(Dimension.OVERWORLD, Dimension.ㅤ࣬ࣾࣨ, 8)
            .ㅤࣦࣵࣥ(Dimension.OVERWORLD, Dimension.ALFHEIM, 4);
        var0.ㅤࣦࣵࣥ(Dimension.ALFHEIM, 4194304L).ㅤࣦࣵࣥ(Dimension.ㅤࣲ࣮ࣤ, 1048576L).ㅤࣦࣵࣥ(Dimension.ㅤࣱࣾࣧ, 262144L);
        var0.ㅤࣺ࣬ࣾ(Dimension.ㅤࣩ࣭ࣨ, 524288L).ㅤࣺ࣬ࣾ(Dimension.THE_NETHER, 2097152L);
    }

    private static void ㅤ࣮࣭ࣺ(ㅤࣩࣾࣴ var0) {
        var0.ㅤࣦࣵࣥ(Dimension.OVERWORLD, 72, 12, 0.9).ㅤࣦࣵࣥ(Dimension.ㅤࣲࣶࣥ, 66, 10, 0.9);
        var0.ㅤࣦࣵࣥ(Dimension.OVERWORLD, Dimension.ㅤ࣮࣭ࣺ, 4, 2)
            .ㅤࣦࣵࣥ(Dimension.ㅤ࣮࣭ࣺ, Dimension.ㅤࣦࣨࣻ, 3)
            .ㅤࣦࣵࣥ(Dimension.OVERWORLD, Dimension.ㅤ࣯ࣴ࣪, 5)
            .ㅤࣦࣵࣥ(Dimension.ㅤ࣯ࣴ࣪, Dimension.ㅤࣱࣳࣥ, 2)
            .ㅤࣦࣵࣥ(Dimension.ㅤࣦࣨࣻ, Dimension.ㅤࣥࣼࣷ, 1)
            .ㅤࣦࣵࣥ(Dimension.OVERWORLD, Dimension.ㅤ࣭ࣤࣳ, 6)
            .ㅤࣦࣵࣥ(Dimension.OVERWORLD, Dimension.ㅤࣲࣶࣥ, 7)
            .ㅤࣦࣵࣥ(Dimension.ㅤࣲࣶࣥ, Dimension.ㅤࣹࣦ࣪, 5)
            .ㅤࣦࣵࣥ(Dimension.OVERWORLD, Dimension.THE_NETHER, 5);
        Dimension[] var1;
        int var2 = (var1 = new Dimension[]{Dimension.ㅤ࣮࣭ࣺ, Dimension.ㅤࣦࣨࣻ, Dimension.ㅤ࣯ࣴ࣪, Dimension.ㅤࣱࣳࣥ, Dimension.ㅤࣥࣼࣷ, Dimension.ㅤࣹࣦ࣪, Dimension.ㅤ࣭ࣤࣳ}).length;

        for (int var3 = 0; var3 < var2; var3++) {
            Dimension var4 = var1[var3];
            var0.ㅤࣦࣵࣥ(var4, 1073741824L);
        }

        var0.ㅤࣺ࣬ࣾ(Dimension.THE_NETHER, 268435456L);
    }

    private static void ㅤࣦࣨࣻ(ㅤࣩࣾࣴ var0) {
        ObjectList var1;
        int var2 = (var1 = Dimension.all()).size();
        int var3 = 0;
        int var4 = 0;

        for (int var5 = 0; var5 < var2; var5++) {
            Dimension var6 = (Dimension)var1.get(var5);
            switch (var5 % 6) {
                case 0:
                    var0.ㅤࣦࣵࣥ(var6, 70 + var5 % 4, 12, 0.95);
                    break;
                case 1:
                    var0.ㅤࣦࣵࣥ(var6, 56 + var5 % 6, 6 + var5 % 5, 0.3 + var5 % 5 * 0.1);
                    break;
                case 2:
                case 5:
                    var0.ㅤࣦࣵࣥ(var6, 52 + var5 % 8, 4 + var5 % 6, 0.0);
                case 3:
                case 4:
            }

            int var7;
            if ((var7 = var5 % 6) == 2 || var7 == 3 || var7 == 5) {
                var0.ㅤࣦࣵࣥ(var6, 1L << ㅤࣦࣵࣥ[var3++ % ㅤࣦࣵࣥ.length]);
            }

            if (var7 == 4) {
                var0.ㅤࣺ࣬ࣾ(var6, 1L << ㅤࣺ࣬ࣾ[var4++ % ㅤࣺ࣬ࣾ.length]);
            }

            var0.ㅤࣦࣵࣥ(var6, (Dimension)var1.get((var5 + 1) % var2), 4 + var5 % 9);
            var0.ㅤࣦࣵࣥ(var6, (Dimension)var1.get((var5 + 3) % var2), 3 + var5 * 3 % 10);
            if (var5 % 2 == 0) {
                var0.ㅤࣦࣵࣥ(var6, (Dimension)var1.get((var5 + 7) % var2), 5 + var5 % 8);
            }

            if (var5 % 4 == 0) {
                var0.ㅤࣦࣵࣥ(var6, (Dimension)var1.get((var5 + 1) % var2), 6 + var5 % 7);
            }
        }
    }
}
