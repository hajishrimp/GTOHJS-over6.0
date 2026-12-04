package com.gtolib;

import com.gtolib.api.wireless.energy.U126;

final class ㅤࣨࣾࣥ {
    public static final int ㅤࣦࣵࣥ = 20;
    private long ㅤࣺ࣬ࣾ;
    private int ㅤ࣮࣭ࣺ;

    public long ㅤࣦࣵࣥ(long var1, int var3) {
        if (var3 != this.ㅤ࣮࣭ࣺ) {
            this.ㅤࣺ࣬ࣾ = this.ㅤࣺ࣬ࣾ(var1, var3);
            this.ㅤ࣮࣭ࣺ = var3;
        }

        return this.ㅤࣺ࣬ࣾ;
    }

    void ㅤࣦࣵࣥ(ㅤࣨࣾࣥ var1) {
        this.ㅤࣺ࣬ࣾ = var1.ㅤࣺ࣬ࣾ;
        this.ㅤ࣮࣭ࣺ = var1.ㅤ࣮࣭ࣺ;
    }

    public void ㅤࣦࣵࣥ(long var1) {
        this.ㅤࣺ࣬ࣾ -= var1;
    }

    public void ㅤࣦࣵࣥ(long var1, long var3) {
        this.ㅤࣺ࣬ࣾ = Math.min(ㅤ࣮࣭ࣺ(var3), U126.ㅤࣥࣼࣷ(this.ㅤࣺ࣬ࣾ, var1));
    }

    public void ㅤࣺ࣬ࣾ(long var1) {
        long var3 = ㅤ࣮࣭ࣺ(var1);
        if (this.ㅤࣺ࣬ࣾ > var3) {
            this.ㅤࣺ࣬ࣾ = var3;
        }
    }

    private long ㅤࣺ࣬ࣾ(long var1, int var3) {
        if (var1 <= 0L) {
            return 0L;
        }

        var3 -= this.ㅤ࣮࣭ࣺ;
        long var4 = U126.ㅤࣱࣳࣥ(var1, var3 >= 0 && var3 <= 20 ? var3 : 20L);
        return Math.min(ㅤ࣮࣭ࣺ(var1), U126.ㅤࣥࣼࣷ(Math.max(0L, this.ㅤࣺ࣬ࣾ), var4));
    }

    private static long ㅤ࣮࣭ࣺ(long var0) {
        return var0 <= 0L ? 0L : U126.ㅤࣱࣳࣥ(var0, 20L);
    }
}
