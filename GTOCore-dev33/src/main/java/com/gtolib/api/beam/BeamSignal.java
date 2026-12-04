package com.gtolib.api.beam;

public final class BeamSignal {
    public double ㅤࣦࣵࣥ;
    public double ㅤࣺ࣬ࣾ;
    public double ㅤ࣮࣭ࣺ;

    public void ㅤࣦࣵࣥ() {
        this.ㅤࣦࣵࣥ = this.ㅤࣺ࣬ࣾ = this.ㅤ࣮࣭ࣺ = 0.0;
    }

    public void ㅤࣦࣵࣥ(double var1, double var3) {
        this.ㅤࣦࣵࣥ = var1;
        this.ㅤࣺ࣬ࣾ = var1 * Math.cos(var3 * 2.0);
        this.ㅤ࣮࣭ࣺ = var1 * Math.sin(var3 * 2.0);
    }

    public void ㅤࣦࣵࣥ(BeamSignal var1) {
        this.ㅤࣦࣵࣥ = var1.ㅤࣦࣵࣥ;
        this.ㅤࣺ࣬ࣾ = var1.ㅤࣺ࣬ࣾ;
        this.ㅤ࣮࣭ࣺ = var1.ㅤ࣮࣭ࣺ;
    }

    public void ㅤࣺ࣬ࣾ(BeamSignal var1) {
        this.ㅤࣦࣵࣥ = this.ㅤࣦࣵࣥ + var1.ㅤࣦࣵࣥ;
        this.ㅤࣺ࣬ࣾ = this.ㅤࣺ࣬ࣾ + var1.ㅤࣺ࣬ࣾ;
        this.ㅤ࣮࣭ࣺ = this.ㅤ࣮࣭ࣺ + var1.ㅤ࣮࣭ࣺ;
    }

    public void ㅤࣦࣵࣥ(double var1) {
        double var3 = Math.cos(var1 * 2.0);
        double var5 = Math.sin(var1 * 2.0);
        double var7 = this.ㅤࣺ࣬ࣾ;
        this.ㅤࣺ࣬ࣾ = var3 * var7 - var5 * this.ㅤ࣮࣭ࣺ;
        this.ㅤ࣮࣭ࣺ = var5 * var7 + var3 * this.ㅤ࣮࣭ࣺ;
    }

    public double ㅤࣺ࣬ࣾ(double var1) {
        return Math.clamp((this.ㅤࣦࣵࣥ + this.ㅤࣺ࣬ࣾ * Math.cos(var1 * 2.0) + this.ㅤ࣮࣭ࣺ * Math.sin(var1 * 2.0)) * 0.5, 0.0, this.ㅤࣦࣵࣥ);
    }

    public void ㅤ࣮࣭ࣺ(double var1) {
        this.ㅤࣦࣵࣥ(this.ㅤࣺ࣬ࣾ(var1), var1);
    }

    public double ㅤࣺ࣬ࣾ() {
        return 0.5 * Math.atan2(this.ㅤ࣮࣭ࣺ, this.ㅤࣺ࣬ࣾ);
    }

    public double ㅤ࣮࣭ࣺ() {
        return this.ㅤࣦࣵࣥ <= 0.0 ? 0.0 : Math.min(1.0, Math.hypot(this.ㅤࣺ࣬ࣾ, this.ㅤ࣮࣭ࣺ) / this.ㅤࣦࣵࣥ);
    }

    public long ㅤࣦࣨࣻ() {
        return toLong(this.ㅤࣦࣵࣥ);
    }

    public static long toLong(double var0) {
        if (var0 <= 0.0) {
            return 0L;
        } else {
            return var0 >= 9.223372036854776E18 ? 9223372036854775807L : (long)Math.floor(var0);
        }
    }
}
