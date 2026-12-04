package com.gtolib;

import appeng.api.stacks.AEKey;

public class ㅤࣺ࣬࣪ extends ㅤࣺࣸࣽ {
    @Override
    protected boolean ㅤࣦࣵࣥ(ㅤ࣯࣬ࣾ var1, AEKey var2) {
        return var1.ㅤ࣮࣭ࣺ().map(var1x -> var1x.canEmitFor(var2)).orElse(Boolean.FALSE);
    }

    @Override
    protected void ㅤࣺ࣬ࣾ(ㅤ࣯࣬ࣾ var1, AEKey var2, long var3) {
        var1.ㅤࣹࣦ࣪.add(var2, var3);
        var1.ㅤࣩࣴࣻ.remove(var2, var3);
    }
}
