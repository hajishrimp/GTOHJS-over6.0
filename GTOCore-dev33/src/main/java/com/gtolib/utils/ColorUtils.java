package com.gtolib.utils;

public final class ColorUtils {
    private ColorUtils() {
    }

    public static int getInterpolatedColor(int var0, int var1, float var2) {
        int var3 = var0 >>> 24;
        int var4 = var0 >> 16 & 0xFF;
        int var5 = var0 >> 8 & 0xFF;
        var0 &= 255;
        int var6 = var1 >>> 24;
        int var7 = var1 >> 16 & 0xFF;
        int var8 = var1 >> 8 & 0xFF;
        var1 &= 255;
        var3 = (int)(var3 + var2 * (var6 - var3));
        var4 = (int)(var4 + var2 * (var7 - var4));
        var5 = (int)(var5 + var2 * (var8 - var5));
        var0 = (int)(var0 + var2 * (var1 - var0));
        return var4 << 16 | var5 << 8 | var0 | var3 << 24;
    }

    public static int createARGBColor(int var0, int var1) {
        int var2 = var0 >> 16 & 0xFF;
        int var3 = var0 >> 8 & 0xFF;
        var0 &= 255;
        return var1 << 24 | var2 << 16 | var3 << 8 | var0;
    }

    public static int[] generateStepGradient(int var0, int var1, int var2, int var3) {
        if (var3 < 2) {
            throw new IllegalArgumentException("\u9636\u68af\u6570\u5fc5\u987b\u81f3\u5c11\u4e3a2");
        }

        int[] var4;
        (var4 = new int[var3])[0] = var0 | var2 << 24;
        var4[var3 - 1] = var1 | var2 << 24;
        int var5 = var0 >> 16 & 0xFF;
        int var6 = var0 >> 8 & 0xFF;
        var0 &= 255;
        int var7 = var1 >> 16 & 0xFF;
        int var8 = var1 >> 8 & 0xFF;
        var1 &= 255;

        for (int var9 = 1; var9 < var3 - 1; var9++) {
            float var10 = (float)var9 / (var3 - 1);
            int var11 = ㅤࣺ࣬ࣾ(var5, var7, var10);
            int var12 = ㅤࣺ࣬ࣾ(var6, var8, var10);
            int var15 = ㅤࣺ࣬ࣾ(var0, var1, var10);
            var4[var9] = var2 << 24 | var11 << 16 | var12 << 8 | var15;
        }

        return var4;
    }

    private static int ㅤࣺ࣬ࣾ(int var0, int var1, float var2) {
        return Math.round(var0 + (var1 - var0) * var2);
    }
}
