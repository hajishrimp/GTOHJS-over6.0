package com.gtolib;

import com.google.common.collect.Multimap;
import com.google.common.collect.Sets;
import com.google.common.collect.Sets.SetView;
import com.gtolib.utils.TagUtils;
import it.unimi.dsi.fastutil.objects.ObjectList;
import it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.objects.Reference2ReferenceOpenHashMap;
import it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.Supplier;
import net.minecraft.core.Holder;
import net.minecraft.core.Holder.Reference;
import net.minecraft.core.HolderSet.Named;
import net.minecraft.tags.TagKey;
import net.minecraftforge.registries.ForgeRegistry;

public final class ㅤࣺࣤࣻ {
    private ㅤࣺࣤࣻ() {
    }

    public static <T> void ㅤࣦࣵࣥ(ObjectList<T> var0, int var1) {
        if (var0.size() < var1) {
            var0.size(Integer.highestOneBit(var1) << 1);
        }
    }

    public static <T> void ㅤࣦࣵࣥ(
        ㅤࣩ࣫ࣻ<T> var0, Map<TagKey<T>, List<Holder<T>>> var1, Map<T, Reference<T>> var2, Multimap<TagKey<T>, Supplier<T>> var3, ForgeRegistry<T> var4
    ) {
        Reference2ObjectOpenHashMap var5 = new Reference2ObjectOpenHashMap();
        var1.forEach(
            (var1x, var2x) -> var2x.forEach(
                var2xx -> ((ReferenceOpenHashSet)var5.computeIfAbsent((Reference)var2xx, var0xxx -> new ReferenceOpenHashSet())).add(var1x)
            )
        );
        Reference2ReferenceOpenHashMap var6 = new Reference2ReferenceOpenHashMap(var0.gtolib$getTags());
        var1.forEach((var2x, var3x) -> ((Named)var6.computeIfAbsent(var2x, var0::gtolib$createTag)).bind(var3x));
        SetView var7;
        (var7 = Sets.difference(var3.keySet(), var1.keySet()))
            .forEach(
                var5x -> {
                    List var6x;
                    (var6x = var3.get(var5x).stream().map(var1xx -> (Holder)var2.get(var1xx.get())).filter(Objects::nonNull).distinct().toList())
                        .forEach(var2xx -> ((ReferenceOpenHashSet)var5.computeIfAbsent((Reference)var2xx, var0xxx -> new ReferenceOpenHashSet())).add(var5x));
                    ((Named)var6.computeIfAbsent(var5x, var0::gtolib$createTag)).bind(var6x);
                }
            );
        var5.forEach(Reference::bindTags);
        var0.gtolib$setTags(var6);
        ((ㅤ࣮ࣾࣧ)var4).gtolib$onBindTags(var0.gtolib$getTags(), var7);
        if (TagUtils.ㅤࣺ࣬ࣾ) {
            TagUtils.ㅤࣺ࣬ࣾ = false;
            TagUtils.ㅤ࣮࣭ࣺ.forEach(Runnable::run);
            TagUtils.ㅤ࣮࣭ࣺ = null;
        }
    }
}
