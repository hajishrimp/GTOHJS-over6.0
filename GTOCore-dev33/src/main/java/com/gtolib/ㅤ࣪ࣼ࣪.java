package com.gtolib;

import appeng.api.crafting.IPatternDetails;
import appeng.api.crafting.IPatternDetails.IInput;
import appeng.api.stacks.AEKey;
import appeng.api.stacks.AEKeySet;
import appeng.api.stacks.GenericStack;
import appeng.api.stacks.KeyCounter;
import com.gto.fastcollection.fastutil.O2LOpenCacheHashMap;
import it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import it.unimi.dsi.fastutil.objects.Object2LongMap.Entry;
import java.util.Iterator;
import java.util.List;

public final class ㅤ࣪ࣼ࣪ {
    public static boolean ㅤࣦࣵࣥ(IPatternDetails var0, ㅤ࣯࣬ࣾ var1) {
        AEKeySet var2 = ㅤࣦࣵࣥ(var0);
        boolean var3 = false;
        IInput[] var4;
        int var5 = (var4 = var0.getInputs()).length;

        for (int var6 = 0; var6 < var5; var6++) {
            IInput var7;
            AEKey var8 = (var7 = var4[var6]).getPossibleInputs()[0].what();
            if (var2.contains(var8)) {
                var3 = true;
                var1.ㅤࣹࣳࣷ.ㅤࣦࣵࣥ.add(List.of(var8, var8));
            }
        }

        return !var3 && var0.getPrimaryOutput().amount() > 0L;
    }

    private static AEKeySet<AEKey> ㅤࣦࣵࣥ(IPatternDetails var0) {
        GenericStack[] var5 = var0.getOutputs();
        AEKeySet var1 = new AEKeySet(var5.length);

        for (GenericStack var4 : var5) {
            var1.add(var4.what());
        }

        return var1;
    }

    public static long ㅤࣦࣵࣥ(IPatternDetails var0, AEKey var1) {
        GenericStack[] var5;
        int var2 = (var5 = var0.getOutputs()).length;

        for (int var3 = 0; var3 < var2; var3++) {
            GenericStack var4;
            if ((var4 = var5[var3]).what().equals(var1)) {
                return var4.amount();
            }
        }

        return 0L;
    }

    public static long ㅤࣦࣵࣥ(long var0, long var2) {
        return (var0 + var2 - 1L) / var2;
    }

    public static KeyCounter ㅤࣦࣵࣥ(KeyCounter var0) {
        var0.removeZeros();
        KeyCounter var1;
        (var1 = new KeyCounter()).addAll(var0);
        return var1;
    }

    public static Object2LongOpenHashMap<IPatternDetails> ㅤࣦࣵࣥ(Object2LongOpenHashMap<IPatternDetails> var0) {
        O2LOpenCacheHashMap var2;
        ObjectIterator var1 = (var2 = new O2LOpenCacheHashMap(var0)).object2LongEntrySet().fastIterator();

        while (var1.hasNext()) {
            if (((Entry)var1.next()).getLongValue() < 1L) {
                var1.remove();
            }
        }

        return var2;
    }

    public static boolean ㅤࣦࣵࣥ(ㅤࣩࣻࣤ var0) {
        if (var0 == null) {
            return false;
        }

        Iterator var2 = var0.iterator();

        while (var2.hasNext()) {
            ㅤࣣࣵࣼ var1;
            if ((var1 = (ㅤࣣࣵࣼ)((it.unimi.dsi.fastutil.objects.Reference2ObjectMap.Entry)var2.next()).getValue()) != null && var1.ㅤࣺ࣬ࣾ().size() > 1) {
                return true;
            }
        }

        return false;
    }
}
