package com.gtolib;

public final class ㅤࣺࣵࣥ {
    private int ㅤࣺ࣬ࣾ = -1;
    private int ㅤ࣮࣭ࣺ;
    private int ㅤࣦࣨࣻ;
    boolean ㅤࣦࣵࣥ;

    boolean ㅤࣦࣵࣥ(int var1, int var2, int var3) {
        return this.ㅤࣺ࣬ࣾ == var1 && this.ㅤ࣮࣭ࣺ == var2 && var3 >= this.ㅤࣦࣨࣻ;
    }

    void ㅤࣦࣵࣥ(int var1, int var2, int var3, boolean var4) {
        if (this.ㅤࣺ࣬ࣾ == var1 && this.ㅤ࣮࣭ࣺ == var2) {
            this.ㅤࣦࣨࣻ = Math.min(this.ㅤࣦࣨࣻ, var3);
            this.ㅤࣦࣵࣥ |= var4;
        } else {
            this.ㅤࣺ࣬ࣾ = var1;
            this.ㅤ࣮࣭ࣺ = var2;
            this.ㅤࣦࣨࣻ = var3;
            this.ㅤࣦࣵࣥ = var4;
        }
    }
}
