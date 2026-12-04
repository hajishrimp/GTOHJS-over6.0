package com.gtolib;

import com.gtolib.api.beam.IBeamEnergySource;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import it.unimi.dsi.fastutil.objects.Reference2LongOpenHashMap;
import it.unimi.dsi.fastutil.objects.Reference2LongMap.Entry;

public final class ㅤࣻࣳࣵ {
    private final Reference2LongOpenHashMap<IBeamEnergySource> ㅤࣦࣵࣥ = new Reference2LongOpenHashMap();

    public boolean ㅤࣦࣵࣥ(IBeamEnergySource var1, long var2) {
        long var4 = this.ㅤࣦࣵࣥ.getLong(var1);
        if (var2 >= 0L && var2 <= var1.availableBeamEnergy() - var4) {
            this.ㅤࣦࣵࣥ.put(var1, var4 + var2);
            return true;
        } else {
            return false;
        }
    }

    public void ㅤࣦࣵࣥ() {
        ObjectIterator var1 = this.ㅤࣦࣵࣥ.reference2LongEntrySet().fastIterator();

        while (var1.hasNext()) {
            Entry var2;
            ((IBeamEnergySource)(var2 = (Entry)var1.next()).getKey()).consumeBeamEnergy(var2.getLongValue());
        }

        this.ㅤࣦࣵࣥ.clear();
    }
}
