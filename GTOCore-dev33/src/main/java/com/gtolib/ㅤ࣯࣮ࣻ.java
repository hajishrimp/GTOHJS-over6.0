package com.gtolib;

import appeng.api.stacks.KeyCounter;
import appeng.crafting.CraftingPlan;
import it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap;

public class ㅤ࣯࣮ࣻ implements ㅤࣷࣥࣧ {
    @Override
    public void ㅤࣦࣵࣥ(ㅤ࣯࣬ࣾ var1) {
        KeyCounter var2 = ㅤ࣪ࣼ࣪.ㅤࣦࣵࣥ(var1.ㅤ࣭ࣩࣶ);
        KeyCounter var3 = ㅤ࣪ࣼ࣪.ㅤࣦࣵࣥ(var1.ㅤࣹࣦ࣪);
        KeyCounter var4 = ㅤ࣪ࣼ࣪.ㅤࣦࣵࣥ(var1.ㅤࣲࣶࣥ);
        Object2LongOpenHashMap var5 = ㅤ࣪ࣼ࣪.ㅤࣦࣵࣥ(var1.ㅤ࣮ࣽࣨ);
        var1.ㅤࣹ࣪ࣵ = new CraftingPlan(var1.ㅤ࣭ࣤࣳ, var1.ㅤࣲࣦࣻ, var1.ㅤࣰࣥࣳ, false, var2, var3, var4, var5);
    }
}
