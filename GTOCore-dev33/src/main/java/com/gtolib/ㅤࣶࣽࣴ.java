package com.gtolib;

import org.joml.Vector3f;

final class ㅤࣶࣽࣴ {
    private int ㅤࣦࣵࣥ = 2147483647;
    private int ㅤࣺ࣬ࣾ = 2147483647;
    private int ㅤ࣮࣭ࣺ = 2147483647;
    private int ㅤࣦࣨࣻ = -2147483648;
    private int ㅤ࣯ࣴ࣪ = -2147483648;
    private int ㅤࣱࣳࣥ = -2147483648;

    void ㅤࣦࣵࣥ(int var1, int var2, int var3) {
        this.ㅤࣦࣵࣥ = Math.min(this.ㅤࣦࣵࣥ, var1);
        this.ㅤࣺ࣬ࣾ = Math.min(this.ㅤࣺ࣬ࣾ, var2);
        this.ㅤ࣮࣭ࣺ = Math.min(this.ㅤ࣮࣭ࣺ, var3);
        this.ㅤࣦࣨࣻ = Math.max(this.ㅤࣦࣨࣻ, var1);
        this.ㅤ࣯ࣴ࣪ = Math.max(this.ㅤ࣯ࣴ࣪, var2);
        this.ㅤࣱࣳࣥ = Math.max(this.ㅤࣱࣳࣥ, var3);
    }

    Vector3f ㅤࣦࣵࣥ() {
        return new Vector3f(
            (float)(((double)this.ㅤࣦࣵࣥ + this.ㅤࣦࣨࣻ + 1.0) * 0.5),
            (float)(((double)this.ㅤࣺ࣬ࣾ + this.ㅤ࣯ࣴ࣪ + 1.0) * 0.5),
            (float)(((double)this.ㅤ࣮࣭ࣺ + this.ㅤࣱࣳࣥ + 1.0) * 0.5)
        );
    }

    float ㅤࣦࣵࣥ(float var1, float var2, float var3) {
        double var4 = Math.max(Math.abs((double)this.ㅤࣦࣵࣥ - var1), Math.abs(this.ㅤࣦࣨࣻ + 1.0 - var1));
        double var6 = Math.max(Math.abs((double)this.ㅤࣺ࣬ࣾ - var2), Math.abs(this.ㅤ࣯ࣴ࣪ + 1.0 - var2));
        double var8 = Math.max(Math.abs((double)this.ㅤ࣮࣭ࣺ - var3), Math.abs(this.ㅤࣱࣳࣥ + 1.0 - var3));
        return (float)Math.max(64.0, Math.sqrt(var4 * var4 + var6 * var6 + var8 * var8) + 16.0);
    }

    static float ㅤࣦࣵࣥ(float var0) {
        return Math.max(0.05F, var0 / 1000000.0F);
    }
}
