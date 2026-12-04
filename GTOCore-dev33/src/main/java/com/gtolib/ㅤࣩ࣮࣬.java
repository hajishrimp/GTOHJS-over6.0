package com.gtolib;

import appeng.api.config.FuzzyMode;
import appeng.api.stacks.AEKey;
import appeng.api.stacks.KeyCounter;
import org.jetbrains.annotations.Nullable;

public interface ㅤࣩ࣮࣬ {
    long ㅤࣦࣵࣥ(AEKey var1);

    long ㅤࣦࣵࣥ(AEKey var1, long var2, boolean var4);

    long ㅤࣺ࣬ࣾ(AEKey var1, long var2, boolean var4);

    KeyCounter ㅤࣦࣵࣥ();

    @Nullable
    default AEKey ㅤࣺ࣬ࣾ(AEKey var1) {
        if (this.ㅤࣦࣵࣥ(var1) > 0L) {
            return var1;
        }

        if (!ㅤ࣭࣫࣪.ㅤࣦࣵࣥ(var1)) {
            return null;
        }

        for (AEKey var2 : this.ㅤࣦࣵࣥ().findFuzzyKey(var1, FuzzyMode.IGNORE_ALL)) {
            if (this.ㅤࣦࣵࣥ(var2) > 0L) {
                return var2;
            }
        }

        return null;
    }
}
