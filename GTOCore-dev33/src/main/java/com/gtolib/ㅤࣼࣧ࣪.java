package com.gtolib;

import appeng.api.crafting.IPatternDetails;
import appeng.api.stacks.AEItemKey;
import appeng.api.stacks.AEKey;
import appeng.api.stacks.GenericStack;
import appeng.crafting.pattern.AECraftingPattern;
import appeng.menu.AutoCraftingMenu;
import com.gto.fastcollection.fastutil.O2OOpenCacheHashMap;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import it.unimi.dsi.fastutil.objects.ObjectBidirectionalIterator;
import it.unimi.dsi.fastutil.objects.Reference2LongLinkedOpenHashMap;
import it.unimi.dsi.fastutil.objects.Reference2LongMap.Entry;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import net.minecraft.core.NonNullList;
import net.minecraft.network.chat.Component;
import net.minecraft.world.inventory.TransientCraftingContainer;
import net.minecraft.world.item.ItemStack;

public final class ㅤࣼࣧ࣪ {
    private static final O2OOpenCacheHashMap<IPatternDetails, List<GenericStack>> ㅤࣦࣵࣥ = new O2OOpenCacheHashMap();
    private static final O2OOpenCacheHashMap<IPatternDetails, List<GenericStack>> ㅤࣺ࣬ࣾ = new O2OOpenCacheHashMap();

    private ㅤࣼࣧ࣪() {
    }

    public static List<GenericStack> ㅤࣦࣵࣥ(IPatternDetails var0, GenericStack[] var1) {
        List var2;
        if ((var2 = (List)ㅤࣦࣵࣥ.get(var0)) != null) {
            return var2;
        }

        List var3 = ㅤࣦࣵࣥ(var1);
        ㅤࣦࣵࣥ.put(var0, var3);
        return var3;
    }

    public static List<GenericStack> ㅤࣺ࣬ࣾ(IPatternDetails var0, GenericStack[] var1) {
        List var2;
        if ((var2 = (List)ㅤࣺ࣬ࣾ.get(var0)) != null) {
            return var2;
        }

        List var3 = ㅤࣦࣵࣥ(var1);
        ㅤࣺ࣬ࣾ.put(var0, var3);
        return var3;
    }

    public static List<GenericStack> ㅤࣦࣵࣥ(GenericStack[] var0) {
        Reference2LongLinkedOpenHashMap var1 = new Reference2LongLinkedOpenHashMap(var0.length);
        int var2 = var0.length;

        for (int var3 = 0; var3 < var2; var3++) {
            GenericStack var4;
            if ((var4 = var0[var3]) != null) {
                var1.addTo(var4.what(), var4.amount());
            }
        }

        if (var1.isEmpty()) {
            throw new IllegalStateException(Component.translatable("gtocore.crafting2.error.empty_pattern").getString());
        }

        ObjectArrayList var5 = new ObjectArrayList(var1.size());
        ObjectBidirectionalIterator var6 = var1.reference2LongEntrySet().fastIterator();

        while (var6.hasNext()) {
            Entry var7 = (Entry)var6.next();
            var5.add(new GenericStack((AEKey)var7.getKey(), var7.getLongValue()));
        }

        return var5;
    }

    public static <T> List<T> ㅤࣦࣵࣥ(List<T> var0, T var1) {
        int var2;
        if ((var2 = var0.size()) == 0) {
            throw new IllegalArgumentException(Component.translatable("gtocore.crafting2.error.empty_list").getString());
        }

        int var3;
        if ((var3 = var0.indexOf(var1)) == -1) {
            throw new IllegalArgumentException(Component.translatable("gtocore.crafting2.error.not_in_list", new Object[]{String.valueOf(var1)}).getString());
        }

        if (var2 != 1 && var3 != 0) {
            var1 = new ObjectArrayList(var2);
            if (var0 instanceof RandomAccess) {
                for (int var4 = 0; var4 < var2; var4++) {
                    var1.add(var0.get((var3 + var4) % var2));
                }
            } else {
                ListIterator var7 = var0.listIterator(var3);

                while (var7.hasNext()) {
                    var1.add(var7.next());
                }

                Iterator var8 = var0.iterator();

                for (int var5 = 0; var5 < var3 && var8.hasNext(); var5++) {
                    var1.add(var8.next());
                }
            }

            return var1;
        } else {
            return var0;
        }
    }

    public static GenericStack[] ㅤࣦࣵࣥ(AECraftingPattern var0, boolean var1) {
        if (var1 && var0.canSubstituteFluids) {
            GenericStack[] var5 = (GenericStack[])var0.getSparseInputs().clone();
            NonNullList var2 = var0.getRemainingItems(ㅤࣺ࣬ࣾ(var0));

            for (int var3 = 0; var3 < 9; var3++) {
                GenericStack var4;
                if (!((ItemStack)var2.get(var3)).isEmpty() && (var4 = var0.getValidFluid(var3)) != null) {
                    var5[var3] = var4;
                }
            }

            return var5;
        } else {
            return var0.getSparseInputs();
        }
    }

    public static boolean ㅤࣦࣵࣥ(AECraftingPattern var0) {
        NonNullList var1 = var0.getRemainingItems(ㅤࣺ࣬ࣾ(var0));
        if (!var0.canSubstituteFluids) {
            Iterator var3 = var1.iterator();

            while (var3.hasNext()) {
                if (!((ItemStack)var3.next()).isEmpty()) {
                    return true;
                }
            }

            return false;
        } else {
            for (int var2 = 0; var2 < 9; var2++) {
                if (!((ItemStack)var1.get(var2)).isEmpty() && var0.getValidFluid(var2) == null) {
                    return true;
                }
            }

            return false;
        }
    }

    public static TransientCraftingContainer ㅤࣺ࣬ࣾ(AECraftingPattern var0) {
        TransientCraftingContainer var1 = new TransientCraftingContainer(new AutoCraftingMenu(), 3, 3);
        GenericStack[] var4 = var0.getSparseInputs();

        for (int var2 = 0; var2 < 9; var2++) {
            GenericStack var3 = var4[var2];
            AEKey var5;
            AEItemKey var6;
            var1.setItem(var2, var3 != null && (var5 = var3.what()) instanceof AEItemKey ? (var6 = (AEItemKey)var5).toStack() : ItemStack.EMPTY);
        }

        return var1;
    }
}
