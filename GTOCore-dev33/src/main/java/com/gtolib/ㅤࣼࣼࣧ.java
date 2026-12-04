package com.gtolib;

import appeng.api.config.Actionable;
import appeng.api.config.FuzzyMode;
import appeng.api.networking.security.IActionSource;
import appeng.api.stacks.AEItemKey;
import appeng.api.stacks.AEKey;
import appeng.api.stacks.KeyCounter;
import appeng.api.storage.MEStorage;
import com.gregtechceu.gtceu.api.transfer.key.KeyInventory;
import it.unimi.dsi.fastutil.longs.LongCollection;
import it.unimi.dsi.fastutil.longs.LongIterator;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import it.unimi.dsi.fastutil.objects.ObjectListIterator;
import java.util.List;
import org.jetbrains.annotations.Nullable;

public final class ㅤࣼࣼࣧ implements ㅤࣩ࣮࣬ {
    private final ObjectArrayList<MEStorage> ㅤࣦࣵࣥ = new ObjectArrayList();
    private final KeyCounter ㅤࣺ࣬ࣾ = new KeyCounter();
    @Nullable
    private KeyInventory<AEItemKey> ㅤ࣮࣭ࣺ;
    private boolean ㅤࣦࣨࣻ = true;

    public void ㅤࣦࣵࣥ(List<? extends MEStorage> var1, @Nullable KeyInventory<AEItemKey> var2) {
        this.ㅤࣦࣵࣥ.clear();
        this.ㅤࣦࣵࣥ.addAll(var1);
        this.ㅤ࣮࣭ࣺ = var2;
        this.ㅤࣦࣨࣻ = true;
    }

    public void ㅤࣺ࣬ࣾ() {
        this.ㅤࣦࣨࣻ = true;
    }

    public int ㅤ࣮࣭ࣺ() {
        return this.ㅤࣦࣵࣥ.size();
    }

    @Nullable
    public KeyInventory<AEItemKey> ㅤࣦࣨࣻ() {
        return this.ㅤ࣮࣭ࣺ;
    }

    @Override
    public KeyCounter ㅤࣦࣵࣥ() {
        if (!this.ㅤࣦࣨࣻ) {
            return this.ㅤࣺ࣬ࣾ;
        }

        this.ㅤࣺ࣬ࣾ.clear();
        KeyInventory var1 = this.ㅤ࣮࣭ࣺ;
        if (this.ㅤ࣮࣭ࣺ != null) {
            int var2 = 0;

            for (int var3 = var1.size(); var2 < var3; var2++) {
                AEItemKey var4 = (AEItemKey)var1.keyAt(var2);
                long var5 = var1.amountAt(var2);
                if (var4 != null && var5 > 0L) {
                    this.ㅤࣺ࣬ࣾ.add(var4, var5);
                }
            }
        }

        ObjectListIterator var7 = this.ㅤࣦࣵࣥ.iterator();

        while (var7.hasNext()) {
            ((MEStorage)var7.next()).getAvailableStacks(this.ㅤࣺ࣬ࣾ);
        }

        this.ㅤࣦࣨࣻ = false;
        return this.ㅤࣺ࣬ࣾ;
    }

    @Override
    public long ㅤࣦࣵࣥ(AEKey var1) {
        long var2;
        if ((var2 = this.ㅤࣦࣵࣥ().get(var1)) <= 0L && ㅤ࣭࣫࣪.ㅤࣦࣵࣥ(var1)) {
            LongCollection var6;
            if ((var6 = this.ㅤࣦࣵࣥ().findFuzzyValue(var1, FuzzyMode.IGNORE_ALL)).isEmpty()) {
                return 0L;
            }

            long var4 = 0L;
            LongIterator var7 = var6.iterator();

            while (var7.hasNext()) {
                var4 += var7.nextLong();
            }

            return var4;
        } else {
            return var2;
        }
    }

    @Override
    public long ㅤࣦࣵࣥ(AEKey var1, long var2, boolean var4) {
        if (var2 <= 0L) {
            return 0L;
        }

        long var5;
        if ((var5 = this.ㅤ࣮࣭ࣺ(var1, var2, var4)) < var2 && ㅤ࣭࣫࣪.ㅤࣦࣵࣥ(var1)) {
            long var7 = var2 - var5;

            for (AEKey var6 : this.ㅤࣦࣵࣥ().findFuzzyKey(var1, FuzzyMode.IGNORE_ALL)) {
                if (var7 <= 0L) {
                    break;
                }

                long var9;
                if (var6 != var1 && (var9 = this.ㅤ࣮࣭ࣺ(var6, var7, var4)) > 0L) {
                    var7 -= var9;
                }
            }

            return var2 - var7;
        } else {
            return var5;
        }
    }

    private long ㅤ࣮࣭ࣺ(AEKey var1, long var2, boolean var4) {
        long var5 = var2;
        KeyInventory var7 = this.ㅤ࣮࣭ࣺ;
        if (this.ㅤ࣮࣭ࣺ != null && var1 instanceof AEItemKey var8) {
            var5 -= var7.extract(var8, var5, var4);
        }

        int var12 = 0;

        for (int var9 = this.ㅤࣦࣵࣥ.size(); var12 < var9 && var5 > 0L; var12++) {
            long var10;
            if ((var10 = ((MEStorage)this.ㅤࣦࣵࣥ.get(var12)).extract(var1, var5, var4 ? Actionable.SIMULATE : Actionable.MODULATE, IActionSource.empty())) > 0L) {
                var5 -= var10;
            }
        }

        long var13 = var2 - var5;
        if (!var4 && var13 > 0L && !this.ㅤࣦࣨࣻ) {
            this.ㅤࣺ࣬ࣾ.remove(var1, var13);
        }

        return var13;
    }

    @Override
    public long ㅤࣺ࣬ࣾ(AEKey var1, long var2, boolean var4) {
        if (var2 <= 0L) {
            return 0L;
        }

        KeyInventory var5 = this.ㅤ࣮࣭ࣺ;
        if (this.ㅤ࣮࣭ࣺ != null && var1 instanceof AEItemKey var6) {
            long var7 = var5.insert(var6, var2, var4);
            if (!var4 && var7 > 0L && !this.ㅤࣦࣨࣻ) {
                this.ㅤࣺ࣬ࣾ.add(var1, var7);
            }

            return var7;
        } else {
            return 0L;
        }
    }
}
