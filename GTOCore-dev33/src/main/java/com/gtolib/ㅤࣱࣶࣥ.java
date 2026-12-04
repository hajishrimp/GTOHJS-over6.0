package com.gtolib;

import appeng.api.config.Actionable;
import appeng.api.config.FuzzyMode;
import appeng.api.networking.security.IActionSource;
import appeng.api.networking.storage.IStorageService;
import appeng.api.stacks.AEKey;
import appeng.api.stacks.KeyCounter;

public interface ㅤࣱࣶࣥ {
    static long ㅤࣦࣵࣥ(AEKey var0, long var1, IStorageService var3, Actionable var4, IActionSource var5) {
        KeyCounter var6 = var3.getCachedInventory();
        long var7 = 0L;

        for (AEKey var10 : var6.findFuzzyKey(var0, FuzzyMode.IGNORE_ALL)) {
            if ((var7 += var3.getInventory().extract(var10, var1 - var7, var4, var5)) >= var1) {
                break;
            }
        }

        return var7;
    }
}
