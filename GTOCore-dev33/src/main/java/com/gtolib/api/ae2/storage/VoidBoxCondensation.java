package com.gtolib.api.ae2.storage;

import appeng.api.config.CondenserOutput;
import com.gto.datasynclib.annotations.SaveToDisk;
import com.gto.datasynclib.blockentity.SaveToItem;
import com.gtolib.api.annotation.KeepName;

public final class VoidBoxCondensation {
    @SaveToDisk(defaultValue = "0")
    @SaveToItem
    @KeepName
    private int condensationMode;
    @SaveToDisk(defaultValue = "0")
    @SaveToItem(saveOnClone = false)
    @KeepName
    private long condensationRemainder;
    @SaveToDisk(defaultValue = "0")
    @SaveToItem(saveOnClone = false)
    @KeepName
    private long matterBalls;
    @SaveToDisk(defaultValue = "0")
    @SaveToItem(saveOnClone = false)
    @KeepName
    private long singularities;
    private final Runnable ㅤࣦࣵࣥ;
    private final int ㅤࣺ࣬ࣾ;

    public VoidBoxCondensation(Runnable var1, int var2) {
        this.ㅤࣦࣵࣥ = var1;
        this.ㅤࣺ࣬ࣾ = var2;
    }

    public int ㅤࣦࣵࣥ() {
        return this.condensationMode;
    }

    public void ㅤࣦࣵࣥ(int var1) {
        if (var1 != this.condensationMode) {
            this.condensationMode = var1;
            this.ㅤࣺ࣬ࣾ(0L, 1);
            this.ㅤࣦࣵࣥ.run();
        }
    }

    public long getAmount(boolean var1) {
        return var1 ? this.singularities : this.matterBalls;
    }

    public long extract(boolean var1, long var2, boolean var4) {
        long var5;
        if ((var5 = Math.min(var2, this.getAmount(var1))) > 0L && !var4) {
            if (var1) {
                this.singularities -= var5;
            } else {
                this.matterBalls -= var5;
            }

            this.ㅤࣦࣵࣥ.run();
        }

        return var5;
    }

    public void add(long var1, int var3) {
        if (this.condensationMode != 0) {
            this.ㅤࣺ࣬ࣾ(var1, var3);
            this.ㅤࣦࣵࣥ.run();
        }
    }

    private void ㅤࣺ࣬ࣾ(long var1, int var3) {
        int var10000 = switch (this.condensationMode) {
            case 1 -> CondenserOutput.MATTER_BALLS.requiredPower;
            case 2 -> CondenserOutput.SINGULARITY.requiredPower;
            default -> 0;
        };
        int var4 = var10000;
        if (var10000 > 0) {
            long var5 = this.ㅤࣺ࣬ࣾ;
            long var7 = var1 / var3;
            long var9 = this.condensationRemainder + var7 % var4 * var5 + var1 % var3 * var5 / var3;
            long var11 = var4 * var5;
            long var13;
            var13 = (var13 = var7 / var4) + Math.min(var9 / var11, 9223372036854775807L - var13);
            this.condensationRemainder = var9 % var11;
            boolean var19 = this.condensationMode == 2;
            long var15;
            long var17 = (var15 = this.getAmount(var19)) + Math.min(var13, 9223372036854775807L - var15);
            if (var19) {
                this.singularities = var17;
            } else {
                this.matterBalls = var17;
            }
        }
    }
}
