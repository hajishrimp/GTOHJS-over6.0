package com.gtolib;

import it.unimi.dsi.fastutil.HashCommon;
import it.unimi.dsi.fastutil.objects.Reference2LongOpenHashMap;
import it.unimi.dsi.fastutil.objects.Reference2LongMap.Entry;
import java.util.Iterator;
import org.jetbrains.annotations.NotNull;

public class ㅤࣻࣳ࣫<K> extends Reference2LongOpenHashMap<K> implements Iterable<Entry<K>> {
    public ㅤࣻࣳ࣫() {
        super(16, 0.75F);
    }

    public ㅤࣻࣳ࣫(int var1) {
        super(var1, 0.75F);
    }

    @NotNull
    @Override
    public Iterator<Entry<K>> iterator() {
        return this.reference2LongEntrySet().fastIterator();
    }

    public long addTo(K var1, long var2) {
        if (var1 == null) {
            return 0L;
        }

        int var4;
        Object var5;
        Object[] var6;
        if ((var5 = (var6 = this.key)[var4 = HashCommon.mix(System.identityHashCode(var1)) & this.mask]) != null) {
            do {
                if (var5 == var1) {
                    long var7;
                    long var9;
                    if ((var9 = (var7 = this.value[var4]) + var2) < 0L && var2 >= 0L && var7 >= 0L) {
                        this.value[var4] = 9223372036854775807L;
                    } else {
                        this.value[var4] = var9;
                    }

                    return var7;
                }
            } while ((var5 = var6[var4 = var4 + 1 & this.mask]) != null);
        }

        var6[var4] = var1;
        this.value[var4] = var2;
        if (this.size++ >= this.maxFill) {
            this.rehash(HashCommon.arraySize(this.size + 1, this.f));
        }

        return 0L;
    }

    public void ㅤࣦࣵࣥ(int var1) {
        if ((var1 = (int)Math.min(1073741824L, Math.max(2L, HashCommon.nextPowerOfTwo((long)Math.ceil((var1 + this.size) / this.f))))) > this.n) {
            this.rehash(var1);
        }
    }

    public void ㅤࣦࣵࣥ() {
        int var1 = 0;

        for (int var2 = this.value.length; var1 < var2; var1++) {
            this.value[var1] = 0L;
        }
    }
}
