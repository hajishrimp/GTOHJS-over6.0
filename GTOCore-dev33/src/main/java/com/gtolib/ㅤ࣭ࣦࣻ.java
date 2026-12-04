package com.gtolib;

import appeng.api.crafting.IPatternDetails.IInput;
import appeng.api.stacks.AEKey;
import appeng.api.stacks.GenericStack;
import com.gtolib.api.ae2.stacks.IGenericStack;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

final class ㅤ࣭ࣦࣻ implements IInput {
    private final IInput ㅤࣦࣵࣥ;
    private final GenericStack[] ㅤࣺ࣬ࣾ;

    private ㅤ࣭ࣦࣻ(IInput var1, long var2) {
        this.ㅤࣦࣵࣥ = var1;
        GenericStack[] var5 = var1.getPossibleInputs();
        this.ㅤࣺ࣬ࣾ = new GenericStack[var5.length];

        for (int var4 = 0; var4 < var5.length; var4++) {
            this.ㅤࣺ࣬ࣾ[var4] = new GenericStack(var5[var4].what(), var5[var4].amount() * var2);
        }
    }

    static ㅤ࣭ࣦࣻ[] ㅤࣦࣵࣥ(IInput[] var0, long var1) {
        ㅤ࣭ࣦࣻ[] var3 = new ㅤ࣭ࣦࣻ[var0.length];

        for (int var4 = 0; var4 < var0.length; var4++) {
            var3[var4] = new ㅤ࣭ࣦࣻ(var0[var4], var1);
        }

        return var3;
    }

    static void ㅤࣦࣵࣥ(ㅤ࣭ࣦࣻ[] var0, long var1) {
        int var3 = var0.length;

        for (int var4 = 0; var4 < var3; var4++) {
            ㅤ࣭ࣦࣻ var5;
            GenericStack[] var6 = (var5 = var0[var4]).ㅤࣦࣵࣥ.getPossibleInputs();

            for (int var7 = 0; var7 < var6.length; var7++) {
                IGenericStack.ㅤࣦࣵࣥ(var5.ㅤࣺ࣬ࣾ[var7]).ㅤࣦࣵࣥ(var6[var7].amount() * var1);
            }
        }
    }

    public GenericStack[] getPossibleInputs() {
        return this.ㅤࣺ࣬ࣾ;
    }

    public long getMultiplier() {
        return this.ㅤࣦࣵࣥ.getMultiplier();
    }

    public boolean isValid(AEKey var1, Level var2) {
        return this.ㅤࣦࣵࣥ.isValid(var1, var2);
    }

    @Nullable
    public AEKey getRemainingKey(AEKey var1) {
        return null;
    }
}
