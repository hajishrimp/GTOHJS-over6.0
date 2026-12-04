package com.gtolib;

import appeng.api.stacks.AEKey;
import java.util.List;

public class ㅤࣹࣽ࣬ {
    private final ㅤ࣯࣬ࣾ ㅤࣺ࣬ࣾ;
    public final List<List<AEKey>> ㅤࣦࣵࣥ;

    public ㅤࣹࣽ࣬(ㅤ࣯࣬ࣾ var1, List<List<AEKey>> var2) {
        this.ㅤࣦࣵࣥ = var2;
        this.ㅤࣺ࣬ࣾ = var1;
    }

    public void ㅤࣦࣵࣥ() {
        this.ㅤࣺ࣬ࣾ.ㅤࣦࣨࣻ().ifPresent(var1 -> var1.sendSystemMessage(var0));
    }
}
