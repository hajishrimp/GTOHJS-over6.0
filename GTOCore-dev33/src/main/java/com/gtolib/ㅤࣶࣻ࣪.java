package com.gtolib;

import appeng.api.stacks.AEKey;
import appeng.api.stacks.AEKeyLongMap;
import appeng.api.stacks.KeyCounter;

public final class ㅤࣶࣻ࣪ implements ㅤࣩ࣮࣬ {
    private final ㅤࣩ࣮࣬ ㅤࣦࣵࣥ;
    private final AEKeyLongMap<AEKey> ㅤࣺ࣬ࣾ;

    public ㅤࣶࣻ࣪(ㅤࣩ࣮࣬ var1, AEKeyLongMap<AEKey> var2) {
        this.ㅤࣦࣵࣥ = var1;
        this.ㅤࣺ࣬ࣾ = var2;
    }

    public AEKeyLongMap<AEKey> ㅤࣺ࣬ࣾ() {
        return this.ㅤࣺ࣬ࣾ;
    }

    @Override
    public long ㅤࣦࣵࣥ(AEKey var1) {
        return this.ㅤࣺ࣬ࣾ.containsKey(var1) ? Math.max(0L, this.ㅤࣺ࣬ࣾ.getLong(var1)) : this.ㅤࣦࣵࣥ.ㅤࣦࣵࣥ(var1);
    }

    @Override
    public long ㅤࣦࣵࣥ(AEKey var1, long var2, boolean var4) {
        return 0L;
    }

    @Override
    public long ㅤࣺ࣬ࣾ(AEKey var1, long var2, boolean var4) {
        return 0L;
    }

    @Override
    public KeyCounter ㅤࣦࣵࣥ() {
        return this.ㅤࣦࣵࣥ.ㅤࣦࣵࣥ();
    }

    public long ㅤࣦࣵࣥ(AEKey var1, long var2) {
        if (var2 <= 0L) {
            return 0L;
        }

        long var4;
        long var6 = Math.min(var4 = this.ㅤࣦࣵࣥ(var1), var2);
        this.ㅤࣺ࣬ࣾ.put(var1, var4 - var6);
        return var6;
    }
}
