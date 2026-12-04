package com.gtolib;

import it.unimi.dsi.fastutil.objects.Object2ObjectMap;
import it.unimi.dsi.fastutil.objects.ObjectSet;
import it.unimi.dsi.fastutil.objects.Reference2ObjectMap;
import it.unimi.dsi.fastutil.objects.Object2ObjectMap.FastEntrySet;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;

public final class ㅤ࣫ࣷࣥ {
    private ㅤ࣫ࣷࣥ() {
    }

    public static <K, V> Iterator<Entry<K, V>> ㅤࣦࣵࣥ(Map<K, V> var0) {
        if (var0 instanceof Object2ObjectMap) {
            Object2ObjectMap var4;
            ObjectSet var5;
            FastEntrySet var6;
            return (var5 = (var4 = (Object2ObjectMap)var0).object2ObjectEntrySet()) instanceof FastEntrySet
                ? (Iterator)(var6 = (FastEntrySet)var5).fastIterator()
                : (Iterator)var5.iterator();
        } else if (var0 instanceof Reference2ObjectMap) {
            Reference2ObjectMap var1;
            ObjectSet var2;
            it.unimi.dsi.fastutil.objects.Reference2ObjectMap.FastEntrySet var3;
            return (var2 = (var1 = (Reference2ObjectMap)var0).reference2ObjectEntrySet()) instanceof it.unimi.dsi.fastutil.objects.Reference2ObjectMap.FastEntrySet
                ? (Iterator)(var3 = (it.unimi.dsi.fastutil.objects.Reference2ObjectMap.FastEntrySet)var2).fastIterator()
                : (Iterator)var2.iterator();
        } else {
            return var0.entrySet().iterator();
        }
    }
}
