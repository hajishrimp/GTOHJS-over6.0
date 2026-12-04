package com.gtolib;

import appeng.api.stacks.AEFluidKey;
import appeng.api.stacks.AEItemKey;
import appeng.api.stacks.AEKey;
import it.unimi.dsi.fastutil.objects.Reference2LongMap.Entry;
import java.util.Iterator;
import org.jetbrains.annotations.Nullable;

public final class ㅤࣺࣧࣼ {
    private ㅤࣺࣧࣼ() {
    }

    @Nullable
    public static AEKey ㅤࣦࣵࣥ(ㅤࣨ࣫ࣼ var0, @Nullable AEItemKey var1, ㅤࣩ࣮࣬ var2, boolean var3) {
        if (var3 && var0.ㅤࣺ࣬ࣾ()) {
            long var4 = Math.max(1L, var0.ㅤ࣮࣭ࣺ());
            AEKey[] var9;
            int var6 = (var9 = var0.ㅤ࣯ࣴ࣪()).length;

            for (int var7 = 0; var7 < var6; var7++) {
                AEKey var8 = var9[var7];
                if (var2.ㅤࣦࣵࣥ(var8) >= var4) {
                    return var8;
                }
            }
        }

        AEKey var12;
        if (var1 != null && var0.ㅤࣦࣵࣥ(var1.getReadOnlyStack()) && (var12 = var2.ㅤࣺ࣬ࣾ(var1)) != null) {
            return var12;
        }

        AEKey[] var13;
        int var5 = (var13 = var0.ㅤࣦࣨࣻ()).length;

        for (int var10 = 0; var10 < var5; var10++) {
            AEKey var16;
            AEKey var18;
            if (!(var16 = var13[var10]).equals(var1) && (var18 = var2.ㅤࣺ࣬ࣾ(var16)) != null) {
                return var18;
            }
        }

        if (var0.ㅤࣺ࣬ࣾ()) {
            Iterator var14 = var2.ㅤࣦࣵࣥ().iterator();

            while (var14.hasNext()) {
                Entry var15;
                Object var17;
                if ((var15 = (Entry)var14.next()).getLongValue() > 0L && (var17 = var15.getKey()) instanceof AEItemKey) {
                    AEItemKey var11 = (AEItemKey)var17;
                    if (var0.ㅤࣦࣵࣥ(var11.getReadOnlyStack())) {
                        return var11;
                    }
                }
            }
        }

        return null;
    }

    public static long ㅤࣦࣵࣥ(ㅤࣨ࣫ࣼ var0, @Nullable AEKey var1) {
        return var1 instanceof AEFluidKey ? Math.max(1L, var0.ㅤ࣮࣭ࣺ()) : Math.max(1L, var0.ㅤࣦࣵࣥ());
    }
}
