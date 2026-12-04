package com.gtolib;

import com.gtolib.api.wireless.energy.GridClock;

public final class ㅤࣴࣤࣸ {
    private static final int ㅤࣦࣵࣥ = 20;
    private double ㅤࣺ࣬ࣾ;
    private double ㅤ࣮࣭ࣺ;
    private int ㅤࣦࣨࣻ = -2147483648;
    private double ㅤ࣯ࣴ࣪;
    private double ㅤࣱࣳࣥ;

    public void ㅤࣦࣵࣥ(long var1) {
        this.ㅤࣺ࣬ࣾ += var1;
    }

    public void ㅤࣺ࣬ࣾ(long var1) {
        this.ㅤ࣮࣭ࣺ += var1;
    }

    public void ㅤ࣮࣭ࣺ(long var1) {
        this.ㅤ࣮࣭ࣺ = this.ㅤ࣮࣭ࣺ - Math.min(this.ㅤ࣮࣭ࣺ, var1);
    }

    public double ㅤࣦࣵࣥ() {
        this.ㅤ࣮࣭ࣺ();
        return this.ㅤ࣯ࣴ࣪;
    }

    public double ㅤࣺ࣬ࣾ() {
        this.ㅤ࣮࣭ࣺ();
        return this.ㅤࣱࣳࣥ;
    }

    private void ㅤ࣮࣭ࣺ() {
        int var1 = GridClock.tick();
        if (this.ㅤࣦࣨࣻ == -2147483648) {
            this.ㅤࣦࣨࣻ = var1;
            this.ㅤࣺ࣬ࣾ = 0.0;
            this.ㅤ࣮࣭ࣺ = 0.0;
        } else {
            int var2;
            if ((var2 = var1 - this.ㅤࣦࣨࣻ) >= 20) {
                this.ㅤ࣯ࣴ࣪ = this.ㅤࣺ࣬ࣾ / var2;
                this.ㅤࣱࣳࣥ = this.ㅤ࣮࣭ࣺ / var2;
                this.ㅤࣦࣨࣻ = var1;
                this.ㅤࣺ࣬ࣾ = 0.0;
                this.ㅤ࣮࣭ࣺ = 0.0;
            }
        }
    }
}
