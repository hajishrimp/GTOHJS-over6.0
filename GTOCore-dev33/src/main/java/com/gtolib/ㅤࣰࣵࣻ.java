package com.gtolib;

import appeng.api.stacks.AEKey;
import appeng.api.stacks.AEKeyLongMap;
import appeng.api.stacks.KeyCounter;
import it.unimi.dsi.fastutil.objects.Reference2LongMap.Entry;
import java.util.Iterator;
import net.minecraft.network.chat.Component;

public final class ㅤࣰࣵࣻ {
    private ㅤࣰࣵࣻ() {
    }

    public static long ㅤࣦࣵࣥ(KeyCounter var0, AEKey var1, long var2) {
        if (var2 < 0L) {
            throw new IllegalArgumentException(Component.translatable("gtocore.crafting2.error.negative_remove", new Object[]{var2}).getString());
        }

        long var4;
        if ((var4 = Math.min(var2, var0.get(var1))) > 0L) {
            var0.remove(var1, var4);
        }

        return var4;
    }

    public static void ㅤࣺ࣬ࣾ(KeyCounter var0, AEKey var1, long var2) {
        if (var2 < 0L) {
            throw new IllegalArgumentException(Component.translatable("gtocore.crafting2.error.negative_add", new Object[]{var2}).getString());
        }

        if (var2 > 0L) {
            var0.add(var1, var2);
        }
    }

    public static void ㅤࣦࣵࣥ(KeyCounter var0, KeyCounter var1) {
        var0.addAll(var1);
    }

    public static ㅤࣦࣶ࣫ ㅤ࣮࣭ࣺ(KeyCounter var0, AEKey var1, long var2) {
        if (var2 < 0L) {
            throw new IllegalArgumentException(Component.translatable("gtocore.crafting2.error.negative_produced", new Object[]{var2}).getString());
        }

        long var4;
        if ((var4 = Math.min(var2, var0.get(var1))) > 0L) {
            var0.remove(var1, var4);
        }

        return new ㅤࣦࣶ࣫(var4, var2 - var4);
    }

    public static long ㅤࣦࣵࣥ(KeyCounter var0, AEKey var1) {
        return var0.get(var1);
    }

    public static AEKeyLongMap<AEKey> ㅤࣦࣵࣥ(KeyCounter var0) {
        AEKeyLongMap var1 = new AEKeyLongMap(var0.size());
        Iterator var3 = var0.iterator();

        while (var3.hasNext()) {
            Entry var2;
            if ((var2 = (Entry)var3.next()).getLongValue() > 0L) {
                var1.put((AEKey)var2.getKey(), var2.getLongValue());
            }
        }

        return var1;
    }
}
