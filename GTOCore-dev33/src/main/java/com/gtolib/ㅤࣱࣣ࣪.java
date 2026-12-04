package com.gtolib;

import net.minecraft.core.BlockPos;

public record ㅤࣱࣣ࣪(BlockPos first, BlockPos second, boolean circle) {
    public ㅤࣱࣣ࣪(BlockPos first, BlockPos second, boolean circle) {
        this.first = first;
        this.second = second;
        this.circle = circle;
    }

    public static float ㅤࣦࣵࣥ(int var0) {
        return 0.15F + 0.1F * (var0 - 3);
    }

    public static int ㅤࣺ࣬ࣾ(int var0) {
        switch (var0) {
            case 3:
                return 64;
            case 4:
                return 256;
            case 5:
                return 512;
            case 14:
                return 2147483647;
            default:
                return 0;
        }
    }

    public static int ㅤ࣮࣭ࣺ(int var0) {
        switch (var0) {
            case 3:
                return 20;
            case 4:
                return 40;
            case 5:
                return 80;
            case 14:
                return 2147483647;
            default:
                return 0;
        }
    }

    public static int ㅤࣦࣨࣻ(int var0) {
        switch (var0) {
            case 3:
                return 4;
            case 4:
                return 8;
            case 5:
                return 16;
            case 14:
                return 256;
            default:
                return 0;
        }
    }

    public static int ㅤ࣯ࣴ࣪(int var0) {
        switch (var0) {
            case 3:
                return 10;
            case 4:
                return 30;
            case 5:
                return 50;
            case 14:
                return 1000;
            default:
                return 0;
        }
    }

    public double ㅤࣦࣵࣥ() {
        double var1 = (double)this.second.getX() - this.first.getX();
        double var3 = (double)this.second.getZ() - this.first.getZ();
        return var1 * var1 + var3 * var3;
    }

    public double ㅤࣺ࣬ࣾ() {
        return Math.sqrt(this.ㅤࣦࣵࣥ());
    }

    public int ㅤ࣮࣭ࣺ() {
        return this.circle ? this.first.getX() - (int)Math.floor(this.ㅤࣺ࣬ࣾ()) : Math.min(this.first.getX(), this.second.getX());
    }

    public int ㅤࣦࣨࣻ() {
        return this.circle ? this.first.getX() + (int)Math.floor(this.ㅤࣺ࣬ࣾ()) : Math.max(this.first.getX(), this.second.getX());
    }

    public int ㅤ࣯ࣴ࣪() {
        return this.circle ? this.first.getZ() - (int)Math.floor(this.ㅤࣺ࣬ࣾ()) : Math.min(this.first.getZ(), this.second.getZ());
    }

    public int ㅤࣱࣳࣥ() {
        return this.circle ? this.first.getZ() + (int)Math.floor(this.ㅤࣺ࣬ࣾ()) : Math.max(this.first.getZ(), this.second.getZ());
    }

    public int ㅤࣥࣼࣷ() {
        return Math.min(this.first.getY(), this.second.getY());
    }

    public int ㅤࣹࣳࣷ() {
        return Math.max(this.first.getY(), this.second.getY());
    }

    public boolean ㅤࣦࣵࣥ(int var1, int var2) {
        if (!this.circle) {
            return var1 >= this.ㅤ࣮࣭ࣺ() && var1 <= this.ㅤࣦࣨࣻ() && var2 >= this.ㅤ࣯ࣴ࣪() && var2 <= this.ㅤࣱࣳࣥ();
        }

        double var3 = (double)var1 - this.first.getX();
        double var5 = (double)var2 - this.first.getZ();
        return var3 * var3 + var5 * var5 <= this.ㅤࣦࣵࣥ();
    }

    public boolean ㅤࣱࣳࣥ(int var1) {
        if (var1 >= 5) {
            return true;
        }

        var1 = ㅤࣺ࣬ࣾ(var1);
        return this.circle ? this.ㅤࣺ࣬ࣾ() * 2.0 <= var1 : (long)this.ㅤࣦࣨࣻ() - this.ㅤ࣮࣭ࣺ() + 1L <= var1 && (long)this.ㅤࣱࣳࣥ() - this.ㅤ࣯ࣴ࣪() + 1L <= var1;
    }
}
