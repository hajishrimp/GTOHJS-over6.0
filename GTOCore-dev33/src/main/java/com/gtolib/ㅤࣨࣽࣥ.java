package com.gtolib;

import appeng.api.crafting.IPatternDetails;
import appeng.api.crafting.IPatternDetails.IInput;
import appeng.api.stacks.AEKey;
import appeng.api.stacks.AEKeySet;
import appeng.core.AELog;
import java.util.Iterator;
import java.util.LinkedList;

public class ㅤࣨࣽࣥ implements ㅤࣷࣥࣧ {
    @Override
    public void ㅤࣦࣵࣥ(ㅤ࣯࣬ࣾ var1) {
        var1.ㅤࣱࣳࣥ = ㅤࣺ࣬ࣾ(var1);
    }

    private static ㅤࣩࣻࣤ ㅤࣺ࣬ࣾ(ㅤ࣯࣬ࣾ var0) {
        ㅤࣩࣻࣤ var1 = new ㅤࣩࣻࣤ();
        AEKeySet var2 = new AEKeySet();
        LinkedList var3 = new LinkedList();
        AEKey var4 = var0.ㅤ࣭ࣤࣳ.what();
        var3.offer(var4);
        var2.add(var4);

        while (!var3.isEmpty()) {
            var4 = (AEKey)var3.poll();
            ㅤࣣࣵࣼ var5 = var1.ㅤࣦࣵࣥ(var4);
            if (var0.ㅤࣺ࣬ࣾ().isEmpty()) {
                AELog.craftingDebug("(G.T.O Optimized)Grid invalid, skipping pattern search for: " + var4, new Object[0]);
            } else if (var0.ㅤ࣮࣭ࣺ().isPresent()) {
                Iterator var12 = var0.ㅤ࣮࣭ࣺ().get().getCraftingFor(var4).iterator();

                while (var12.hasNext()) {
                    IPatternDetails var6;
                    if (ㅤ࣪ࣼ࣪.ㅤࣦࣵࣥ(var6 = (IPatternDetails)var12.next(), var0)) {
                        var5.ㅤࣦࣵࣥ(var6);
                        IInput[] var13;
                        int var7 = (var13 = var6.getInputs()).length;

                        for (int var8 = 0; var8 < var7; var8++) {
                            IInput var9 = var13[var8];
                            AEKey var10 = var0.ㅤ࣮࣭ࣺ.ㅤࣦࣵࣥ(var9);
                            if (var2.add(var10)) {
                                var3.offer(var10);
                            }

                            var5.ㅤࣦࣵࣥ(var10, var9.getMultiplier());
                        }
                    }
                }
            }
        }

        return var1;
    }
}
