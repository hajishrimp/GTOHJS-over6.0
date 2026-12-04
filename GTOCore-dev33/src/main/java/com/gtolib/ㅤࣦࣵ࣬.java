package com.gtolib;

import appeng.api.crafting.IPatternDetails;
import appeng.api.crafting.IPatternDetails.IInput;
import appeng.api.stacks.AEKey;
import appeng.api.stacks.GenericStack;
import java.util.ArrayList;

public class ㅤࣦࣵ࣬ extends ㅤࣺࣸࣽ {
    @Override
    protected boolean ㅤࣦࣵࣥ(ㅤ࣯࣬ࣾ var1, AEKey var2) {
        return var1.ㅤ࣮࣭ࣺ().map(var1x -> var1x.isCraftable(var2)).orElse(Boolean.FALSE);
    }

    @Override
    protected void ㅤࣺ࣬ࣾ(ㅤ࣯࣬ࣾ var1, AEKey var2, long var3) {
        ArrayList var5 = var1.ㅤࣱࣳࣥ.ㅤࣺ࣬ࣾ(var2).ㅤࣺ࣬ࣾ();
        IPatternDetails var18;
        if ((var18 = var1.ㅤ࣮࣭ࣺ.ㅤࣦࣵࣥ(var5)) == null) {
            if (this.ㅤࣦࣵࣥ != null) {
                this.ㅤࣦࣵࣥ.ㅤࣦࣵࣥ(var1, var2, var3);
            } else {
                var1.ㅤࣲࣶࣥ.add(var2, var3);
                var1.ㅤࣩࣴࣻ.remove(var2, var3);
            }
        } else {
            long var7 = ㅤ࣪ࣼ࣪.ㅤࣦࣵࣥ(var18, var2);
            long var9 = ㅤ࣪ࣼ࣪.ㅤࣦࣵࣥ(var3, var7);
            var1.ㅤ࣮ࣽࣨ.addTo(var18, var9);
            IInput[] var19;
            int var6 = (var19 = var18.getInputs()).length;

            for (int var20 = 0; var20 < var6; var20++) {
                IInput var8 = var19[var20];
                AEKey var11 = var1.ㅤ࣮࣭ࣺ.ㅤࣦࣵࣥ(var8);
                GenericStack[] var12;
                int var13 = (var12 = var8.getPossibleInputs()).length;

                for (int var14 = 0; var14 < var13; var14++) {
                    GenericStack var15;
                    if ((var15 = var12[var14]).what().equals(var11)) {
                        long var16 = var15.amount() * var8.getMultiplier() * var9;
                        var1.ㅤࣩࣴࣻ.add(var11, var16);
                        break;
                    }
                }
            }

            var1.ㅤࣩࣴࣻ.remove(var2, var3);
            if (this.ㅤࣦࣵࣥ != null) {
                this.ㅤࣦࣵࣥ.ㅤࣦࣵࣥ(var1, var2, 0L);
            }
        }
    }
}
