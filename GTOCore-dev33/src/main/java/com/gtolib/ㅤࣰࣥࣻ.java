package com.gtolib;

import it.unimi.dsi.fastutil.longs.Long2LongOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2LongMap.Entry;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import net.minecraft.nbt.LongTag;
import net.minecraft.nbt.Tag;

public class ㅤࣰࣥࣻ implements ㅤ࣭࣫ࣥ {
    private final long ㅤࣦࣵࣥ;

    public ㅤࣰࣥࣻ(long var1) {
        this.ㅤࣦࣵࣥ = var1;
    }

    @Override
    public String ㅤࣦࣵࣥ() {
        return "timing_compression";
    }

    @Override
    public long ㅤࣺ࣬ࣾ() {
        return -1L;
    }

    @Override
    public void ㅤࣦࣵࣥ(Long2LongOpenHashMap var1, long var2) {
        if (var1 != null && !var1.isEmpty()) {
            int var11 = var1.size();
            int var12 = Math.max(16, var11 / 2);
            Long2LongOpenHashMap var13;
            (var13 = new Long2LongOpenHashMap(var12)).defaultReturnValue(0L);
            ObjectIterator var3 = var1.long2LongEntrySet().fastIterator();

            while (var3.hasNext()) {
                Entry var4;
                long var5 = (var4 = (Entry)var3.next()).getLongKey();
                long var7 = var4.getLongValue();
                long var9 = var5 / this.ㅤࣦࣵࣥ * this.ㅤࣦࣵࣥ;
                var13.addTo(var9, var7);
                var3.remove();
            }

            var1.clear();
            var1.putAll(var13);
        }
    }

    @Override
    public Tag ㅤࣦࣨࣻ() {
        return LongTag.valueOf(this.ㅤࣦࣵࣥ);
    }

    @Override
    public ㅤ࣭࣫ࣥ ㅤࣦࣵࣥ(Tag var1) {
        return new ㅤࣰࣥࣻ(((LongTag)var1).getAsLong());
    }
}
