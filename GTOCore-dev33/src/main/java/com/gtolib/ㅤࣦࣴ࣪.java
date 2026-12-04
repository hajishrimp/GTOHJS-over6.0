package com.gtolib;

import appeng.api.stacks.AEKey;

public class ㅤࣦࣴ࣪ extends ㅤࣺࣸࣽ {
    @Override
    protected boolean ㅤࣦࣵࣥ(ㅤ࣯࣬ࣾ var1, AEKey var2) {
        return !var1.ㅤ࣭ࣤࣳ.what().equals(var2) && var1.ㅤࣦࣵࣥ(var2) > 0L;
    }

    @Override
    protected void ㅤࣺ࣬ࣾ(ㅤ࣯࣬ࣾ var1, AEKey var2, long var3) {
        long var7 = Math.min(var1.ㅤࣦࣵࣥ(var2), var3);
        var1.ㅤ࣭ࣩࣶ.add(var2, var7);
        var1.ㅤࣩࣴࣻ.remove(var2, var7);
        if ((var3 = var3 - var7) > 0L) {
            this.ㅤࣦࣵࣥ.ㅤࣦࣵࣥ(var1, var2, var3);
        }
    }
}
