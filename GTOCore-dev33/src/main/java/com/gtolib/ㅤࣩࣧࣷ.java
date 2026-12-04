package com.gtolib;

import appeng.api.crafting.IPatternDetails;
import appeng.api.crafting.IPatternDetails.IInput;
import appeng.api.stacks.AEKey;
import appeng.api.stacks.GenericStack;
import java.util.Collection;
import java.util.Iterator;

public class ㅤࣩࣧࣷ {
    private ㅤ࣯࣬ࣾ ㅤࣦࣵࣥ;

    public ㅤࣩࣧࣷ(ㅤ࣯࣬ࣾ var1) {
        this.ㅤࣦࣵࣥ = var1;
    }

    public ㅤࣩࣧࣷ ㅤࣦࣵࣥ(ㅤ࣯࣬ࣾ var1) {
        this.ㅤࣦࣵࣥ = var1;
        return this;
    }

    public AEKey ㅤࣦࣵࣥ(IInput var1) {
        long var2 = 0L;
        AEKey var4 = var1.getPossibleInputs()[0].what();
        GenericStack[] var10;
        int var5 = (var10 = var1.getPossibleInputs()).length;

        for (int var6 = 0; var6 < var5; var6++) {
            GenericStack var7 = var10[var6];
            long var8;
            if ((var8 = this.ㅤࣦࣵࣥ.ㅤࣦࣵࣥ(var7.what())) > var2) {
                var2 = var8;
                var4 = var7.what();
            }
        }

        return var4;
    }

    public IPatternDetails ㅤࣦࣵࣥ(Collection<IPatternDetails> var1) {
        Iterator var3 = var1.iterator();

        while (var3.hasNext()) {
            IPatternDetails var2;
            if (ㅤ࣪ࣼ࣪.ㅤࣦࣵࣥ(var2 = (IPatternDetails)var3.next(), this.ㅤࣦࣵࣥ)) {
                return var2;
            }
        }

        return null;
    }
}
