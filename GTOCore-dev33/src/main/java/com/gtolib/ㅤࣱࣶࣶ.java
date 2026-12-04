package com.gtolib;

public final class ㅤࣱࣶࣶ {
    public static final int ㅤࣦࣵࣥ = 2;
    public static final int ㅤࣺ࣬ࣾ = 6;
    public static final int ㅤ࣮࣭ࣺ = 4;
    public static final int ㅤࣦࣨࣻ = 6;

    private ㅤࣱࣶࣶ() {
    }

    public static int ㅤࣦࣵࣥ(int var0) {
        return var0 * 40 + 6 + (var0 == 0 ? 4 : 0);
    }

    public static int ㅤࣦࣵࣥ(int var0, int var1) {
        return var0 * 40 - 6 - (var0 >= var1 ? 4 : 0);
    }

    public static float ㅤࣦࣵࣥ(double var0, int var2, int var3) {
        double var4;
        return (var4 = var3 - var2 - 12) <= 0.0 ? 0.5F : (float)Math.max(0.0, Math.min(1.0, (var0 - var2 - 6.0) / var4));
    }
}
