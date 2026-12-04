package com.gtolib.api.wireless.energy;

public final class GridClock {
    private static int ㅤࣦࣵࣥ;
    private static int ㅤࣺ࣬ࣾ;

    private GridClock() {
    }

    public static int tick() {
        return ㅤࣦࣵࣥ;
    }

    public static int second() {
        return ㅤࣺ࣬ࣾ;
    }

    static boolean ㅤࣦࣵࣥ(int var0) {
        ㅤࣦࣵࣥ = var0;
        if ((var0 = var0 / 20) == ㅤࣺ࣬ࣾ) {
            return false;
        }

        ㅤࣺ࣬ࣾ = var0;
        return true;
    }
}
