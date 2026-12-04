package com.gtolib;

import appeng.api.config.FuzzyMode;
import appeng.api.stacks.AEFluidKey;
import appeng.api.stacks.AEItemKey;
import appeng.api.stacks.AEKey;
import appeng.api.stacks.KeyCounter;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import it.unimi.dsi.fastutil.objects.Object2LongMap.Entry;
import java.util.Iterator;

public final class ㅤ࣮ࣻࣽ extends ㅤࣣࣤࣾ {
    public final ㅤࣣࣷࣥ ㅤࣦࣵࣥ;
    public final ㅤࣦࣣࣨ ㅤࣺ࣬ࣾ;
    public final ㅤࣣࣤࣾ ㅤ࣮࣭ࣺ;
    public KeyCounter ㅤࣦࣨࣻ;

    public ㅤ࣮ࣻࣽ(AEKey var1, ㅤࣣࣷࣥ var2, ㅤࣦࣣࣨ var3, ㅤࣣࣤࣾ var4) {
        super(var1);
        this.ㅤࣦࣵࣥ = var2;
        this.ㅤࣺ࣬ࣾ = var3;
        this.ㅤ࣮࣭ࣺ = var4;
    }

    @Override
    public void ㅤࣦࣵࣥ() {
        super.ㅤࣦࣵࣥ();
        this.ㅤࣦࣨࣻ = new KeyCounter();
    }

    public long bytes() {
        long var1 = 0L;
        ObjectIterator var3 = this.ㅤࣲࣦࣻ.object2LongEntrySet().iterator();

        while (var3.hasNext()) {
            Entry var4 = (Entry)var3.next();
            var1 += var4.getLongValue();
        }

        Iterator var7 = this.ㅤ࣭ࣩࣶ.iterator();

        while (var7.hasNext()) {
            it.unimi.dsi.fastutil.objects.Reference2LongMap.Entry var8;
            long var5 = (var8 = (it.unimi.dsi.fastutil.objects.Reference2LongMap.Entry)var7.next()).getLongValue();
            if (var8.getKey() instanceof AEItemKey) {
                var1 += var5 << 2;
            } else if (var8.getKey() instanceof AEFluidKey) {
                var1 += (long)(var5 / 100.0 * 4.0);
            } else {
                var1 += var5 << 1;
            }
        }

        return var1;
    }

    public boolean simulation() {
        return false;
    }

    public boolean multiplePaths() {
        return false;
    }

    public void ㅤࣦࣵࣥ(AEKey var1, long var2) {
        this.ㅤࣦࣨࣻ.add(var1, var2);
    }

    public void ㅤࣺ࣬ࣾ(AEKey var1, long var2) {
        this.ㅤࣦࣵࣥ.ㅤࣦࣨࣻ.add(var1, var2);
    }

    public long ㅤ࣮࣭ࣺ(AEKey var1, long var2) {
        return this.ㅤࣦࣵࣥ(var1, var2, null, true);
    }

    public long ㅤࣦࣵࣥ(AEKey var1, long var2, FuzzyMode var4, boolean var5) {
        long var6 = var2;
        long var8;
        if ((var8 = Math.min(this.ㅤࣦࣨࣻ.get(var1), var6)) > 0L) {
            var6 -= var8;
            this.ㅤࣦࣨࣻ.remove(var1, var8);
        }

        if (var4 != null && var6 > 0L) {
            for (Entry var11 : this.ㅤࣦࣨࣻ.findFuzzy(var1, var4)) {
                if (var6 <= 0L) {
                    break;
                }

                long var12;
                if ((var12 = Math.min(var11.getLongValue(), var6)) > 0L) {
                    var6 -= var12;
                    this.ㅤࣦࣨࣻ.remove((AEKey)var11.getKey(), var12);
                }
            }
        }

        if (var6 > 0L && var5) {
            if (this.ㅤࣦࣵࣥ.ㅤࣺ࣬ࣾ(var1)) {
                ㅤࣰࣵࣻ.ㅤࣺ࣬ࣾ(this.ㅤࣦࣵࣥ.ㅤࣩࣴࣻ, var1, var6);
            } else {
                long var14;
                if ((var14 = this.ㅤࣦࣵࣥ.ㅤࣦࣵࣥ(var1, var6, false)) > 0L) {
                    this.ㅤࣦࣵࣥ.ㅤ࣭ࣤࣳ.add(var1, var14);
                    this.ㅤࣦࣵࣥ.ㅤ࣯ࣴ࣪.set(true);
                }
            }
        }

        return var6;
    }
}
