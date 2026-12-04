package com.gtolib.api.recipe.lookup;

import appeng.api.stacks.AEFluidKey;
import appeng.api.stacks.AEItemKey;
import appeng.api.stacks.AEKey;
import com.gregtechceu.gtceu.api.recipe.GTRecipeType;
import com.gregtechceu.gtceu.api.recipe.content.Circuits;
import com.gregtechceu.gtceu.api.recipe.content.KeyIngredient;
import com.gto.recipesearch.IntLongMap;
import com.gtolib.api.fluid.IFluid;
import com.gtolib.api.item.IItem;
import it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap;
import it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;

public final class MapIngredient {
    public static Reference2ObjectOpenHashMap<IItem, Set<Object>> ㅤࣦࣵࣥ = new Reference2ObjectOpenHashMap();
    public static Reference2IntOpenHashMap<Object> ㅤࣺ࣬ࣾ = new Reference2IntOpenHashMap();
    private static final AtomicInteger ㅤ࣯ࣴ࣪ = new AtomicInteger();
    private static final int[] ㅤࣱࣳࣥ = new int[33];
    private static volatile int ㅤࣥࣼࣷ;
    public static final IngredientConverter<KeyIngredient> INGREDIENT_CONVERTER;
    public static final IngredientConverter<AEItemKey> ITEM_CONVERTER;

    public static boolean isReady() {
        return ㅤࣥࣼࣷ != 0;
    }

    public static void ㅤࣺ࣬ࣾ() {
        ㅤࣥࣼࣷ++;
        GTRecipeType.bumpSearchGeneration();
    }

    public static int getCount(Object var0) {
        return var0 == null ? ㅤ࣯ࣴ࣪.incrementAndGet() : ㅤࣺ࣬ࣾ.computeIfAbsent(var0, var0x -> ㅤ࣯ࣴ࣪.incrementAndGet());
    }

    private static void ㅤࣦࣵࣥ(Item var0, Object var1) {
        Reference2ObjectOpenHashMap var2 = ㅤࣦࣵࣥ;
        if (ㅤࣦࣵࣥ != null) {
            ((Set)var2.computeIfAbsent((IItem)var0, var0x -> new ReferenceOpenHashSet())).add(var1);
        }
    }

    public static void ㅤࣦࣵࣥ(IngredientConverter<KeyIngredient> var0, KeyIngredient var1, long var2, IntLongMap var4) {
        byte var5 = var1.kind();
        if (!var1.isFluid()) {
            if (var5 == 3) {
                var4.add(ㅤࣱࣳࣥ[var1.circuitConfiguration()], 1L);
            } else {
                var0.convert(var1, var2, var4);
            }
        } else {
            AEKey var6;
            if ((var5 == 0 || var5 == 1) && (var6 = var1.key()) instanceof AEFluidKey) {
                AEFluidKey var7 = (AEFluidKey)var6;
                var4.add(((IFluid)var7.getFluid()).gtolib$getOrCreateMapFluid(), var2);
            }
        }
    }

    public static void convertFluid(AEFluidKey var0, long var1, IntLongMap var3) {
        var3.add(((IFluid)var0.getFluid()).gtolib$getMapFluid(), var1);
    }

    static {
        for (int var0 = 0; var0 < 33; var0++) {
            ㅤࣱࣳࣥ[var0] = getCount(null);
        }

        INGREDIENT_CONVERTER = (var0x, var1, var3) -> {
            switch (var0x.kind()) {
                case 0:
                case 1:
                    AEKey var10;
                    if ((var10 = var0x.key()) instanceof AEItemKey) {
                        Item var11;
                        AEItemKey var14;
                        Item var10000 = var11 = (var14 = (AEItemKey)var10).getItem();
                        ㅤࣦࣵࣥ(var10000, var10000);
                        var3.add(getCount(var11), var1);
                    }

                    return;
                case 2:
                    TagKey var4;
                    if ((var4 = var0x.tagKey()) != null) {
                        TagKey var9 = var4;
                        Iterator var13 = BuiltInRegistries.ITEM.getTagOrEmpty(var9).iterator();

                        while (var13.hasNext()) {
                            ㅤࣦࣵࣥ((Item)((Holder)var13.next()).value(), var9);
                        }

                        var3.add(getCount(var9), var1);
                        return;
                    } else {
                        Ingredient var8;
                        if ((var8 = var0x.source()) == null) {
                            return;
                        } else {
                            ItemStack[] var12;
                            int var5 = (var12 = var8.getItems()).length;

                            for (int var6 = 0; var6 < var5; var6++) {
                                ItemStack var7;
                                Item var15;
                                if ((var15 = (var7 = var12[var6]).getItem()) != Items.AIR) {
                                    ㅤࣦࣵࣥ(var15, var8);
                                }
                            }

                            var3.add(getCount(var8), var1);
                        }
                    }
                default:
                    return;
                case 3:
                    var3.add(ㅤࣱࣳࣥ[var0x.circuitConfiguration()], 1L);
            }
        };
        ITEM_CONVERTER = (var0x, var1, var3) -> {
            Item var4;
            int var7;
            if ((var4 = var0x.getItem()) == Circuits.item() && (var7 = Circuits.configOf(var0x.getTag())) >= 0) {
                var3.add(ㅤࣱࣳࣥ[var7], var1);
            } else {
                int[] var8;
                if ((var8 = ((IItem)var4).gtolib$getMapItem()) != null) {
                    for (int var6 : var8) {
                        var3.add(var6, var1);
                    }
                }
            }
        };
    }
}
