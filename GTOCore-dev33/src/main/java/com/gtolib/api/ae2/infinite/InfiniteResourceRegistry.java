package com.gtolib.api.ae2.infinite;

import appeng.api.stacks.AEFluidKey;
import appeng.api.stacks.AEItemKey;
import appeng.api.stacks.AEKey;
import appeng.api.stacks.AEKeySet;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import java.util.Iterator;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.material.Fluid;

public final class InfiniteResourceRegistry {
    private static final ObjectArrayList<AEKey> ㅤࣦࣵࣥ = new ObjectArrayList(8);
    private static final ObjectArrayList<TagKey<Item>> ㅤࣺ࣬ࣾ = new ObjectArrayList(4);
    private static final ObjectArrayList<TagKey<Fluid>> ㅤ࣮࣭ࣺ = new ObjectArrayList(4);
    private static final ObjectArrayList<AEKey> ㅤࣦࣨࣻ = new ObjectArrayList(16);
    private static final AEKeySet<AEKey> ㅤ࣯ࣴ࣪ = new AEKeySet();
    private static final AEKeySet<AEKey> ㅤࣱࣳࣥ = new AEKeySet();
    private static boolean ㅤࣥࣼࣷ;

    private InfiniteResourceRegistry() {
    }

    public static void registerItem(ItemLike var0) {
        ㅤ࣮࣭ࣺ(AEItemKey.of(var0));
    }

    public static void registerFluid(Fluid var0) {
        ㅤ࣮࣭ࣺ(AEFluidKey.of(var0));
    }

    public static void registerItemTag(TagKey<Item> var0) {
        ㅤࣺ࣬ࣾ.add(var0);
        ㅤࣺ࣬ࣾ();
    }

    public static void ㅤࣺ࣬ࣾ(TagKey<Fluid> var0) {
        ㅤ࣮࣭ࣺ.add(var0);
        ㅤࣺ࣬ࣾ();
    }

    public static ObjectArrayList<AEKey> keys() {
        ㅤ࣮࣭ࣺ();
        return ㅤࣦࣨࣻ;
    }

    public static boolean ㅤࣦࣵࣥ(AEKey var0) {
        ㅤ࣮࣭ࣺ();
        return ㅤ࣯ࣴ࣪.containKey(var0);
    }

    public static boolean isDefault(AEKey var0) {
        ㅤ࣮࣭ࣺ();
        return ㅤࣱࣳࣥ.containKey(var0);
    }

    private static void ㅤ࣮࣭ࣺ(AEKey var0) {
        if (var0 != null) {
            ㅤࣦࣵࣥ.add(var0);
            ㅤࣺ࣬ࣾ();
        }
    }

    private static void ㅤࣺ࣬ࣾ() {
        if (ㅤࣥࣼࣷ) {
            ㅤࣥࣼࣷ = false;
            ㅤࣦࣨࣻ.clear();
            ㅤ࣯ࣴ࣪.clear();
            ㅤࣱࣳࣥ.clear();
        }
    }

    private static void ㅤ࣮࣭ࣺ() {
        if (!ㅤࣥࣼࣷ) {
            ㅤࣥࣼࣷ = true;

            for (int var0 = 0; var0 < ㅤࣦࣵࣥ.size(); var0++) {
                AEKey var1;
                if (ㅤࣦࣨࣻ(var1 = (AEKey)ㅤࣦࣵࣥ.get(var0))) {
                    ㅤࣱࣳࣥ.add(var1);
                }
            }

            for (int var3 = 0; var3 < ㅤࣺ࣬ࣾ.size(); var3++) {
                Iterator var5 = BuiltInRegistries.ITEM.getTagOrEmpty((TagKey)ㅤࣺ࣬ࣾ.get(var3)).iterator();

                while (var5.hasNext()) {
                    ㅤࣦࣨࣻ(AEItemKey.of((ItemLike)((Holder)var5.next()).value()));
                }
            }

            for (int var4 = 0; var4 < ㅤ࣮࣭ࣺ.size(); var4++) {
                Iterator var6 = BuiltInRegistries.FLUID.getTagOrEmpty((TagKey)ㅤ࣮࣭ࣺ.get(var4)).iterator();

                while (var6.hasNext()) {
                    ㅤࣦࣨࣻ(AEFluidKey.of((Fluid)((Holder)var6.next()).value()));
                }
            }
        }
    }

    private static boolean ㅤࣦࣨࣻ(AEKey var0) {
        if (var0 != null && ㅤ࣯ࣴ࣪.add(var0)) {
            ㅤࣦࣨࣻ.add(var0);
            return true;
        } else {
            return false;
        }
    }
}
