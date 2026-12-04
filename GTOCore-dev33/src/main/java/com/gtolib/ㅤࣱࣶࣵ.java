package com.gtolib;

import appeng.api.stacks.AEItemKey;
import java.util.Arrays;
import org.jetbrains.annotations.Nullable;

public final class ㅤࣱࣶࣵ {
    public static final int ㅤࣦࣵࣥ = 9;
    public static final int ㅤࣺ࣬ࣾ = 3;
    private final AEItemKey[] ㅤ࣮࣭ࣺ = new AEItemKey[9];

    @Nullable
    public AEItemKey ㅤࣦࣵࣥ(int var1) {
        return var1 >= 0 && var1 < 9 ? this.ㅤ࣮࣭ࣺ[var1] : null;
    }

    public boolean ㅤࣦࣵࣥ(int var1, @Nullable AEItemKey var2) {
        if (var1 >= 0 && var1 < 9) {
            AEItemKey var3;
            if ((var3 = this.ㅤ࣮࣭ࣺ[var1]) == var2) {
                return false;
            }

            this.ㅤ࣮࣭ࣺ[var1] = var2;
            return true;
        } else {
            return false;
        }
    }

    public boolean ㅤࣦࣵࣥ() {
        boolean var1 = false;

        for (int var2 = 0; var2 < 9; var2++) {
            if (this.ㅤ࣮࣭ࣺ[var2] != null) {
                this.ㅤ࣮࣭ࣺ[var2] = null;
                var1 = true;
            }
        }

        return var1;
    }

    public void ㅤࣺ࣬ࣾ(int var1) {
        if (var1 >= 0 && var1 < 9) {
            this.ㅤ࣮࣭ࣺ[var1] = null;
        }
    }

    public boolean ㅤࣺ࣬ࣾ() {
        AEItemKey[] var1 = this.ㅤ࣮࣭ࣺ;
        int var2 = this.ㅤ࣮࣭ࣺ.length;

        for (int var3 = 0; var3 < var2; var3++) {
            AEItemKey var4;
            if ((var4 = var1[var3]) != null) {
                return false;
            }
        }

        return true;
    }

    public int ㅤ࣮࣭ࣺ() {
        int var1 = 0;
        AEItemKey[] var2 = this.ㅤ࣮࣭ࣺ;
        int var3 = this.ㅤ࣮࣭ࣺ.length;

        for (int var4 = 0; var4 < var3; var4++) {
            AEItemKey var5;
            if ((var5 = var2[var4]) != null) {
                var1++;
            }
        }

        return var1;
    }

    public AEItemKey[] ㅤࣦࣨࣻ() {
        return (AEItemKey[])this.ㅤ࣮࣭ࣺ.clone();
    }

    public void ㅤࣦࣵࣥ(@Nullable AEItemKey[] var1) {
        if (var1 == null) {
            this.ㅤࣦࣵࣥ();
        } else {
            for (int var2 = 0; var2 < 9; var2++) {
                this.ㅤ࣮࣭ࣺ[var2] = var2 < var1.length ? var1[var2] : null;
            }
        }
    }

    @Override
    public String toString() {
        return "CraftingGrid" + Arrays.toString(this.ㅤ࣮࣭ࣺ);
    }
}
