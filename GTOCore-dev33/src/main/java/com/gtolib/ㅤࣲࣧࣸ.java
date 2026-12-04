package com.gtolib;

import com.gtolib.api.wireless.energy.U126;
import it.unimi.dsi.fastutil.longs.Long2LongOpenHashMap;
import it.unimi.dsi.fastutil.longs.LongHeapPriorityQueue;

public final class ㅤࣲࣧࣸ {
    private static final int ㅤࣦࣵࣥ = 4;
    private final long[] ㅤࣺ࣬ࣾ = new long[15];
    private final Long2LongOpenHashMap ㅤ࣮࣭ࣺ = new Long2LongOpenHashMap();
    private final LongHeapPriorityQueue ㅤࣦࣨࣻ = new LongHeapPriorityQueue();
    private int ㅤ࣯ࣴ࣪ = 2147483647;

    private static long ㅤࣺ࣬ࣾ(int var0, int var1) {
        return (long)var0 << 4 | var1;
    }

    public long ㅤࣦࣵࣥ(int var1, int var2) {
        this.ㅤࣦࣵࣥ(var2);
        return this.ㅤࣺ࣬ࣾ[var1];
    }

    public void ㅤࣦࣵࣥ(int var1, long var2, int var4, int var5) {
        if (var2 > 0L && var4 > var5) {
            this.ㅤࣦࣵࣥ(var5);
            long var6 = ㅤࣺ࣬ࣾ(var4, var1);
            if (this.ㅤ࣮࣭ࣺ.addTo(var6, var2) == 0L) {
                this.ㅤࣦࣨࣻ.enqueue(var6);
            }

            this.ㅤࣺ࣬ࣾ[var1] = U126.ㅤࣥࣼࣷ(this.ㅤࣺ࣬ࣾ[var1], var2);
            if (var4 < this.ㅤ࣯ࣴ࣪) {
                this.ㅤ࣯ࣴ࣪ = var4;
            }
        }
    }

    public void ㅤࣺ࣬ࣾ(int var1, long var2, int var4, int var5) {
        this.ㅤࣦࣵࣥ(var5);
        long var6 = ㅤࣺ࣬ࣾ(var4, var1);
        long var8;
        if ((var8 = this.ㅤ࣮࣭ࣺ.get(var6)) > 0L) {
            long var10 = Math.min(var8, var2);
            if (var8 <= var2) {
                this.ㅤ࣮࣭ࣺ.remove(var6);
            } else {
                this.ㅤ࣮࣭ࣺ.put(var6, var8 - var2);
            }

            this.ㅤࣺ࣬ࣾ[var1] = Math.max(0L, this.ㅤࣺ࣬ࣾ[var1] - var10);
        }
    }

    private void ㅤࣦࣵࣥ(int var1) {
        if (var1 >= this.ㅤ࣯ࣴ࣪) {
            while (!this.ㅤࣦࣨࣻ.isEmpty() && (int)(this.ㅤࣦࣨࣻ.firstLong() >>> 4) <= var1) {
                long var2;
                int var4 = (int)((var2 = this.ㅤࣦࣨࣻ.dequeueLong()) & 15L);
                this.ㅤࣺ࣬ࣾ[var4] = Math.max(0L, this.ㅤࣺ࣬ࣾ[var4] - this.ㅤ࣮࣭ࣺ.remove(var2));
            }

            this.ㅤ࣯ࣴ࣪ = this.ㅤࣦࣨࣻ.isEmpty() ? 2147483647 : (int)(this.ㅤࣦࣨࣻ.firstLong() >>> 4);
        }
    }
}
