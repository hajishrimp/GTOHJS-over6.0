package com.gtolib;

import appeng.api.stacks.GenericStack;
import com.gtolib.api.ae2.stacks.IGenericStack;

final class ㅤࣨࣻ࣫ {
    private final GenericStack[] ㅤࣺ࣬ࣾ;
    final GenericStack[] ㅤࣦࣵࣥ;

    private ㅤࣨࣻ࣫(GenericStack[] var1, long var2) {
        this.ㅤࣺ࣬ࣾ = var1;
        this.ㅤࣦࣵࣥ = new GenericStack[var1.length];

        for (int var4 = 0; var4 < var1.length; var4++) {
            if (var1[var4] == null) {
                this.ㅤࣦࣵࣥ[var4] = null;
            } else {
                this.ㅤࣦࣵࣥ[var4] = new GenericStack(var1[var4].what(), var1[var4].amount() * var2);
            }
        }
    }

    static ㅤࣨࣻ࣫ ㅤࣦࣵࣥ(GenericStack[] var0, long var1) {
        return new ㅤࣨࣻ࣫(var0, var1);
    }

    void ㅤࣦࣵࣥ(long var1) {
        for (int var3 = 0; var3 < this.ㅤࣺ࣬ࣾ.length; var3++) {
            GenericStack var4;
            if ((var4 = this.ㅤࣺ࣬ࣾ[var3]) != null) {
                IGenericStack.ㅤࣦࣵࣥ(this.ㅤࣦࣵࣥ[var3]).ㅤࣦࣵࣥ(var4.amount() * var1);
            }
        }
    }
}
