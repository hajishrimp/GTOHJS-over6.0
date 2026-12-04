package com.gtolib;

import appeng.api.stacks.AEKey;
import appeng.api.stacks.AEKeyObjectMap;
import appeng.api.stacks.AEKeyType;
import appeng.api.stacks.KeyCounter;
import com.gregtechceu.gtceu.api.machine.MetaMachine;
import com.gregtechceu.gtceu.api.transfer.key.IKeyHandler;
import com.gtolib.api.machine.storage.CompartmentStorageMachine;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import it.unimi.dsi.fastutil.objects.ObjectListIterator;
import it.unimi.dsi.fastutil.objects.Reference2ObjectMap.Entry;

public final class ㅤࣹࣺࣼ<K extends AEKey> implements IKeyHandler<K> {
    private final AEKeyType<K> ㅤࣦࣵࣥ;
    private final ObjectArrayList<ㅤࣴࣨ࣪.ㅤࣩࣸࣻ> ㅤࣺ࣬ࣾ = new ObjectArrayList();
    private final AEKeyObjectMap<K, ObjectArrayList<ㅤࣴࣨ࣪.ㅤࣩࣸࣻ>> ㅤ࣮࣭ࣺ = new AEKeyObjectMap();
    private final ObjectArrayList<ㅤࣴࣨ࣪.ㅤࣩࣸࣻ> ㅤࣦࣨࣻ = new ObjectArrayList();

    ㅤࣹࣺࣼ(AEKeyType<K> var1) {
        this.ㅤࣦࣵࣥ = var1;
    }

    void ㅤࣦࣵࣥ(ㅤࣴࣨ࣪.ㅤࣩࣸࣻ var1) {
        this.ㅤࣺ࣬ࣾ.add(var1);
        this.ㅤ࣮࣭ࣺ(var1);
    }

    void ㅤࣺ࣬ࣾ(ㅤࣴࣨ࣪.ㅤࣩࣸࣻ var1) {
        this.ㅤࣺ࣬ࣾ.remove(var1);
        this.ㅤࣦࣨࣻ(var1);
    }

    void ㅤࣦࣵࣥ() {
        this.ㅤࣺ࣬ࣾ.clear();
        this.ㅤ࣮࣭ࣺ.clear();
        this.ㅤࣦࣨࣻ.clear();
    }

    private void ㅤ࣮࣭ࣺ(ㅤࣴࣨ࣪.ㅤࣩࣸࣻ var1) {
        AEKey var2 = var1.ㅤ࣮࣭ࣺ;
        if (var1.ㅤ࣮࣭ࣺ == null) {
            this.ㅤࣦࣨࣻ.add(var1);
        } else {
            ((ObjectArrayList)this.ㅤ࣮࣭ࣺ.computeIfAbsent(var2, var0 -> new ObjectArrayList(2))).add(var1);
        }
    }

    private void ㅤࣦࣨࣻ(ㅤࣴࣨ࣪.ㅤࣩࣸࣻ var1) {
        if (var1.ㅤ࣮࣭ࣺ == null) {
            this.ㅤࣦࣨࣻ.remove(var1);
        } else {
            ObjectArrayList var2;
            (var2 = (ObjectArrayList)this.ㅤ࣮࣭ࣺ.get(var1.ㅤ࣮࣭ࣺ)).remove(var1);
            if (var2.isEmpty()) {
                this.ㅤ࣮࣭ࣺ.remove(var1.ㅤ࣮࣭ࣺ);
            }
        }
    }

    void ㅤࣦࣵࣥ(ㅤࣴࣨ࣪.ㅤࣩࣸࣻ var1, AEKey var2) {
        this.ㅤࣦࣨࣻ(var1);
        var1.ㅤ࣮࣭ࣺ = var2;
        this.ㅤ࣮࣭ࣺ(var1);
    }

    private IKeyHandler<K> ㅤ࣯ࣴ࣪(ㅤࣴࣨ࣪.ㅤࣩࣸࣻ var1) {
        return (IKeyHandler<K>)var1.ㅤࣦࣵࣥ.ㅤࣱࣳࣥ();
    }

    public AEKeyType<K> keyType() {
        return this.ㅤࣦࣵࣥ;
    }

    public int size() {
        return this.ㅤࣺ࣬ࣾ.size();
    }

    public K keyAt(int var1) {
        return (K)(var1 >= 0 && var1 < this.size() ? this.ㅤ࣯ࣴ࣪((ㅤࣴࣨ࣪.ㅤࣩࣸࣻ)this.ㅤࣺ࣬ࣾ.get(var1)).keyAt(((ㅤࣴࣨ࣪.ㅤࣩࣸࣻ)this.ㅤࣺ࣬ࣾ.get(var1)).ㅤࣺ࣬ࣾ) : null);
    }

    public long amountAt(int var1) {
        return var1 >= 0 && var1 < this.size() ? this.ㅤ࣯ࣴ࣪((ㅤࣴࣨ࣪.ㅤࣩࣸࣻ)this.ㅤࣺ࣬ࣾ.get(var1)).amountAt(((ㅤࣴࣨ࣪.ㅤࣩࣸࣻ)this.ㅤࣺ࣬ࣾ.get(var1)).ㅤࣺ࣬ࣾ) : 0L;
    }

    public long slotLimit(int var1) {
        return var1 >= 0 && var1 < this.size() ? this.ㅤ࣯ࣴ࣪((ㅤࣴࣨ࣪.ㅤࣩࣸࣻ)this.ㅤࣺ࣬ࣾ.get(var1)).slotLimit(((ㅤࣴࣨ࣪.ㅤࣩࣸࣻ)this.ㅤࣺ࣬ࣾ.get(var1)).ㅤࣺ࣬ࣾ) : 0L;
    }

    public long insert(int var1, K var2, long var3, boolean var5) {
        return var1 >= 0 && var1 < this.size() ? this.ㅤ࣯ࣴ࣪((ㅤࣴࣨ࣪.ㅤࣩࣸࣻ)this.ㅤࣺ࣬ࣾ.get(var1)).insert(((ㅤࣴࣨ࣪.ㅤࣩࣸࣻ)this.ㅤࣺ࣬ࣾ.get(var1)).ㅤࣺ࣬ࣾ, var2, var3, var5) : 0L;
    }

    public long extract(int var1, K var2, long var3, boolean var5) {
        return var1 >= 0 && var1 < this.size()
            ? this.ㅤ࣯ࣴ࣪((ㅤࣴࣨ࣪.ㅤࣩࣸࣻ)this.ㅤࣺ࣬ࣾ.get(var1)).extract(((ㅤࣴࣨ࣪.ㅤࣩࣸࣻ)this.ㅤࣺ࣬ࣾ.get(var1)).ㅤࣺ࣬ࣾ, var2, var3, var5)
            : 0L;
    }

    public long insert(K var1, long var2, boolean var4) {
        ObjectArrayList var5 = (ObjectArrayList)this.ㅤ࣮࣭ࣺ.get(var1);
        long var6 = this.ㅤࣦࣵࣥ(var5, (K)var1, var2, var4, false);
        var6 = this.ㅤࣦࣵࣥ(this.ㅤࣦࣨࣻ, (K)var1, var6, var4, false);
        var6 = this.ㅤࣦࣵࣥ(var5, (K)var1, var6, var4);
        var6 = this.ㅤࣦࣵࣥ(this.ㅤࣦࣨࣻ, (K)var1, var6, var4);
        if (var5 == null) {
            var5 = (ObjectArrayList)this.ㅤ࣮࣭ࣺ.get(var1);
        }

        var6 = this.ㅤࣦࣵࣥ(var5, (K)var1, var6, var4, true);
        var6 = this.ㅤࣦࣵࣥ(this.ㅤࣦࣨࣻ, (K)var1, var6, var4, true);
        return var2 - var6;
    }

    private long ㅤࣦࣵࣥ(ObjectArrayList<ㅤࣴࣨ࣪.ㅤࣩࣸࣻ> var1, K var2, long var3, boolean var5) {
        if (var1 == null) {
            return var3;
        }

        for (int var6 = var1.size() - 1; var6 >= 0 && var3 > 0L; var6--) {
            ㅤࣴࣨ࣪.ㅤࣩࣸࣻ var7;
            MetaMachine var8;
            CompartmentStorageMachine var9;
            if ((var8 = (var7 = (ㅤࣴࣨ࣪.ㅤࣩࣸࣻ)var1.get(var6)).ㅤࣦࣵࣥ.ㅤࣦࣵࣥ) instanceof CompartmentStorageMachine
                && (var9 = (CompartmentStorageMachine)var8).ㅤࣺ࣬ࣾ(var7.ㅤࣺ࣬ࣾ)) {
                var3 -= var9.ㅤࣦࣵࣥ(var7.ㅤࣺ࣬ࣾ, var2, var3, var5);
            }
        }

        return var3;
    }

    private long ㅤࣦࣵࣥ(ObjectArrayList<ㅤࣴࣨ࣪.ㅤࣩࣸࣻ> var1, K var2, long var3, boolean var5, boolean var6) {
        if (var1 == null) {
            return var3;
        }

        for (int var7 = var1.size() - 1; var7 >= 0 && var3 > 0L; var7--) {
            ㅤࣴࣨ࣪.ㅤࣩࣸࣻ var8;
            if ((var8 = (ㅤࣴࣨ࣪.ㅤࣩࣸࣻ)var1.get(var7)).ㅤࣦࣵࣥ.ㅤࣺ࣬ࣾ(var8.ㅤࣺ࣬ࣾ) == var6) {
                var3 -= this.ㅤ࣯ࣴ࣪(var8).insert(var8.ㅤࣺ࣬ࣾ, var2, var3, var5);
            }
        }

        return var3;
    }

    public long extract(K var1, long var2, boolean var4) {
        ObjectArrayList var5;
        if ((var5 = (ObjectArrayList)this.ㅤ࣮࣭ࣺ.get(var1)) == null) {
            return 0L;
        }

        long var6 = var2;

        for (int var8 = var5.size() - 1; var8 >= 0 && var6 > 0L; var8--) {
            var6 -= this.ㅤ࣯ࣴ࣪((ㅤࣴࣨ࣪.ㅤࣩࣸࣻ)var5.get(var8)).extract(((ㅤࣴࣨ࣪.ㅤࣩࣸࣻ)var5.get(var8)).ㅤࣺ࣬ࣾ, var1, var6, var4);
        }

        return var2 - var6;
    }

    public long count(K var1) {
        ObjectArrayList var2;
        return (var2 = (ObjectArrayList)this.ㅤ࣮࣭ࣺ.get(var1)) == null ? 0L : this.ㅤࣦࣵࣥ(var2);
    }

    private long ㅤࣦࣵࣥ(ObjectArrayList<ㅤࣴࣨ࣪.ㅤࣩࣸࣻ> var1) {
        long var2 = 0L;
        ObjectListIterator var7 = var1.iterator();

        while (var7.hasNext()) {
            ㅤࣴࣨ࣪.ㅤࣩࣸࣻ var4 = (ㅤࣴࣨ࣪.ㅤࣩࣸࣻ)var7.next();
            long var5 = this.ㅤ࣯ࣴ࣪(var4).amountAt(var4.ㅤࣺ࣬ࣾ);
            if (9223372036854775807L - var2 < var5) {
                return 9223372036854775807L;
            }

            var2 += var5;
        }

        return var2;
    }

    public void getAvailableStacks(KeyCounter var1) {
        for (Entry var3 : this.ㅤ࣮࣭ࣺ) {
            long var4;
            if ((var4 = this.ㅤࣦࣵࣥ((ObjectArrayList<ㅤࣴࣨ࣪.ㅤࣩࣸࣻ>)var3.getValue())) > 0L) {
                var1.add((AEKey)var3.getKey(), var4);
            }
        }
    }

    public boolean isDirectKey() {
        return true;
    }
}
