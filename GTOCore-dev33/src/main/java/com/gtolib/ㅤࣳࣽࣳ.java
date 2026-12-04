package com.gtolib;

import appeng.api.networking.crafting.CalculationStrategy;
import appeng.api.stacks.AEKey;
import appeng.api.stacks.GenericStack;
import it.unimi.dsi.fastutil.objects.Reference2LongMap.Entry;
import java.util.Iterator;

public class ㅤࣳࣽࣳ implements ㅤࣷࣥࣧ {
    @Override
    public void ㅤࣦࣵࣥ(ㅤ࣯࣬ࣾ var1) {
        if (var1.ㅤࣺ࣬ࣾ.equals(CalculationStrategy.REPORT_MISSING_ITEMS)) {
            var1.ㅤࣦࣵࣥ(ㅤࣦࣵࣥ(var1, var1.ㅤ࣭ࣤࣳ.amount()).temporaryContext);
        } else {
            if (var1.ㅤࣺ࣬ࣾ.equals(CalculationStrategy.CRAFT_LESS)) {
                long var2 = 0L;
                long var4 = var1.ㅤ࣭ࣤࣳ.amount();
                ㅤࣳࣽࣳ.ㅤࣩࣸࣻ var6;
                if ((var6 = ㅤࣦࣵࣥ(var1, var4)).success) {
                    var1.ㅤࣦࣵࣥ(var6.temporaryContext);
                    return;
                }

                while (var2 <= var4) {
                    long var7 = var2 + (var4 - var2 + 1L) / 2L;
                    ㅤࣳࣽࣳ.ㅤࣩࣸࣻ var9;
                    if ((var9 = ㅤࣦࣵࣥ(var1, var7)).success) {
                        var6 = var9;
                        var2 = var7 + 1L;
                    } else {
                        var4 = var7 - 1L;
                    }
                }

                var1.ㅤࣦࣵࣥ(var6.temporaryContext);
            }
        }
    }

    private static ㅤࣳࣽࣳ.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(ㅤ࣯࣬ࣾ var0, long var1) {
        ㅤ࣯࣬ࣾ var3;
        (var3 = var0.ㅤࣦࣵࣥ()).ㅤ࣭ࣤࣳ = new GenericStack(var3.ㅤ࣭ࣤࣳ.what(), var1);
        var3.ㅤࣩࣴࣻ.add(var3.ㅤ࣭ࣤࣳ.what(), var1);
        ㅤࣺࣸࣽ var4 = ㅤࣺࣸࣽ.ㅤࣩࣸࣻ.ㅤࣦࣵࣥ(new ㅤࣺ࣬࣪(), new ㅤࣦࣴ࣪(), new ㅤࣦࣵ࣬());

        for (AEKey var6 : var0.ㅤࣥࣼࣷ) {
            long var7 = var3.ㅤࣩࣴࣻ.get(var6);
            var4.ㅤࣦࣵࣥ(var3, var6, var7);
        }

        for (AEKey var12 : var0.ㅤࣥࣼࣷ) {
            long var13 = var3.ㅤࣩࣴࣻ.get(var12);
            var3.ㅤࣩࣴࣻ.remove(var12, var13);
            var3.ㅤࣲࣶࣥ.add(var12, var13);
        }

        var3.ㅤࣲࣶࣥ.removeZeros();
        Iterator var11 = var3.ㅤࣲࣶࣥ.iterator();

        while (var11.hasNext()) {
            if (((Entry)var11.next()).getLongValue() <= 0L) {
                var11.remove();
            }
        }

        boolean var9;
        if (var3.ㅤࣲࣶࣥ.isEmpty() && var1 > 0L) {
            var3.ㅤࣰࣥࣳ = false;
            var9 = true;
        } else {
            var3.ㅤࣰࣥࣳ = true;
            var9 = false;
        }

        return new ㅤࣳࣽࣳ.ㅤࣩࣸࣻ(var9, var3);
    }

    record ㅤࣩࣸࣻ(boolean success, ㅤ࣯࣬ࣾ temporaryContext) {
        ㅤࣩࣸࣻ(boolean success, ㅤ࣯࣬ࣾ temporaryContext) {
            this.success = success;
            this.temporaryContext = temporaryContext;
        }
    }
}
