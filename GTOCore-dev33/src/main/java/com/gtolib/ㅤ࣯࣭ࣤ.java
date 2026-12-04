package com.gtolib;

public final class ㅤ࣯࣭ࣤ {
    private int ㅤࣦࣵࣥ;
    private int ㅤࣺ࣬ࣾ;
    private int ㅤ࣮࣭ࣺ;
    private int ㅤࣦࣨࣻ;

    public void ㅤࣦࣵࣥ() {
        this.ㅤࣦࣵࣥ = this.ㅤ࣮࣭ࣺ = -2147483648;
        this.ㅤࣺ࣬ࣾ = this.ㅤࣦࣨࣻ = 2147483647;
    }

    public void ㅤࣦࣵࣥ(int var1, int var2, int var3, int var4, int var5, int var6) {
        this.ㅤࣦࣵࣥ(-var1, var5 - var1 - var3, -var2, var6 - var2 - var4);
    }

    public void ㅤࣦࣵࣥ(int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, boolean var9, boolean var10) {
        this.ㅤࣦࣵࣥ(var9 ? -var1 : var7 - var3, var9 ? var3 - var7 : var5 - var1 - var3, var10 ? -var2 : var8 - var4, var10 ? var4 - var8 : var6 - var2 - var4);
    }

    private void ㅤࣦࣵࣥ(int var1, int var2, int var3, int var4) {
        this.ㅤࣦࣵࣥ = Math.max(this.ㅤࣦࣵࣥ, var1);
        this.ㅤࣺ࣬ࣾ = Math.min(this.ㅤࣺ࣬ࣾ, var2);
        this.ㅤ࣮࣭ࣺ = Math.max(this.ㅤ࣮࣭ࣺ, var3);
        this.ㅤࣦࣨࣻ = Math.min(this.ㅤࣦࣨࣻ, var4);
    }

    public int ㅤࣦࣵࣥ(int var1) {
        return Math.clamp(var1, this.ㅤࣦࣵࣥ, this.ㅤࣺ࣬ࣾ);
    }

    public int ㅤࣺ࣬ࣾ(int var1) {
        return Math.clamp(var1, this.ㅤ࣮࣭ࣺ, this.ㅤࣦࣨࣻ);
    }
}
