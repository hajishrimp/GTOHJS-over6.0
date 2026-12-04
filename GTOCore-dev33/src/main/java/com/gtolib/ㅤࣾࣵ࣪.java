package com.gtolib;

import com.gtolib.api.wireless.energy.U126;

public final class ㅤࣾࣵ࣪ {
    public long ㅤࣦࣵࣥ;
    public long ㅤࣺ࣬ࣾ;
    public int ㅤ࣮࣭ࣺ = -1;
    public long ㅤࣦࣨࣻ;
    public int ㅤ࣯ࣴ࣪ = -1;

    public long ㅤࣦࣵࣥ(long var1, int var3) {
        if (var3 > this.ㅤ࣮࣭ࣺ) {
            this.ㅤ࣮࣭ࣺ = var3;
        }

        long var4 = Math.min(var1, this.ㅤࣦࣵࣥ);
        this.ㅤࣦࣵࣥ -= var4;
        this.ㅤࣺ࣬ࣾ = U126.ㅤࣥࣼࣷ(this.ㅤࣺ࣬ࣾ, var1);
        return var4;
    }

    public void ㅤࣦࣵࣥ(long var1) {
        if (var1 > 0L) {
            this.ㅤࣦࣵࣥ = U126.ㅤࣥࣼࣷ(this.ㅤࣦࣵࣥ, var1);
        }
    }

    public long ㅤࣺ࣬ࣾ(long var1) {
        return Math.max(0L, Math.min(var1, U126.ㅤࣱࣳࣥ(var1, 21L) - this.ㅤࣦࣨࣻ));
    }

    public boolean ㅤ࣮࣭ࣺ(long var1) {
        return this.ㅤࣦࣨࣻ <= U126.ㅤࣱࣳࣥ(var1, 20L) && var1 <= 9223372036854775807L - this.ㅤࣦࣨࣻ;
    }

    public void ㅤࣺ࣬ࣾ(long var1, int var3) {
        this.ㅤࣦࣨࣻ = U126.ㅤࣥࣼࣷ(this.ㅤࣦࣨࣻ, var1);
        if (var3 > this.ㅤ࣯ࣴ࣪) {
            this.ㅤ࣯ࣴ࣪ = var3;
        }
    }

    public int ㅤࣦࣵࣥ(int var1) {
        return Math.max(var1, Math.max(this.ㅤ࣮࣭ࣺ, this.ㅤ࣯ࣴ࣪));
    }

    public void ㅤࣦࣨࣻ(long var1) {
        this.ㅤࣦࣨࣻ -= var1;
        if (this.ㅤࣦࣨࣻ <= 0L) {
            this.ㅤ࣯ࣴ࣪ = -1;
        }
    }

    public long ㅤࣦࣵࣥ() {
        return this.ㅤࣺ࣬ࣾ - this.ㅤࣦࣵࣥ;
    }

    public void ㅤࣺ࣬ࣾ() {
        this.ㅤ࣮࣭ࣺ = -1;
        this.ㅤࣺ࣬ࣾ = 0L;
    }

    public void ㅤ࣮࣭ࣺ() {
        this.ㅤࣦࣵࣥ = 0L;
        this.ㅤࣺ࣬ࣾ = 0L;
        this.ㅤࣦࣨࣻ = 0L;
        this.ㅤ࣮࣭ࣺ = -1;
        this.ㅤ࣯ࣴ࣪ = -1;
    }
}
