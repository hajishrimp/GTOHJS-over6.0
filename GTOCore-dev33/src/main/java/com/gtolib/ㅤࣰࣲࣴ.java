package com.gtolib;

import appeng.api.stacks.AEKey;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import it.unimi.dsi.fastutil.objects.Reference2LongMap.Entry;

public class ㅤࣰࣲࣴ implements ㅤࣷࣥࣧ {
    @Override
    public void ㅤࣦࣵࣥ(ㅤ࣯࣬ࣾ var1) {
        for (Entry var3 : var1.ㅤ࣭ࣩࣶ) {
            var1.ㅤࣲࣦࣻ = var1.ㅤࣲࣦࣻ + var3.getLongValue() / ((AEKey)var3.getKey()).getAmountPerByte();
        }

        ObjectIterator var4 = var1.ㅤ࣮ࣽࣨ.object2LongEntrySet().fastIterator();

        while (var4.hasNext()) {
            var1.ㅤࣲࣦࣻ = var1.ㅤࣲࣦࣻ + ((it.unimi.dsi.fastutil.objects.Object2LongMap.Entry)var4.next()).getLongValue();
        }
    }
}
