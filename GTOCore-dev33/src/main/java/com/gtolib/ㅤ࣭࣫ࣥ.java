package com.gtolib;

import it.unimi.dsi.fastutil.longs.Long2LongOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2LongMap.Entry;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import net.minecraft.nbt.Tag;

public interface ㅤ࣭࣫ࣥ {
    String ㅤࣦࣵࣥ();

    long ㅤࣺ࣬ࣾ();

    default void ㅤࣦࣵࣥ(Long2LongOpenHashMap var1, long var2) {
        long var4;
        if ((var4 = this.ㅤࣺ࣬ࣾ()) > 0L) {
            ObjectIterator var9 = var1.long2LongEntrySet().fastIterator();

            while (var9.hasNext()) {
                Entry var6 = (Entry)var9.next();
                if (var2 - var6.getLongKey() > var4) {
                    var9.remove();
                }
            }
        }
    }

    default boolean ㅤ࣮࣭ࣺ() {
        return false;
    }

    default void ㅤࣦࣵࣥ(ㅤࣹࣾࣤ var1) {
    }

    Tag ㅤࣦࣨࣻ();

    ㅤ࣭࣫ࣥ ㅤࣦࣵࣥ(Tag var1);
}
