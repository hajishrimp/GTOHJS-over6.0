package com.gtolib;

import com.gtolib.api.wireless.energy.GridNode;
import com.gtolib.api.wireless.energy.U126;
import it.unimi.dsi.fastutil.ints.Int2LongOpenHashMap;
import it.unimi.dsi.fastutil.ints.IntHeapPriorityQueue;
import it.unimi.dsi.fastutil.ints.IntIterator;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

public final class ㅤࣦࣨࣤ {
    public final GridNode ㅤࣦࣵࣥ;
    public final GridNode ㅤࣺ࣬ࣾ;
    public int ㅤ࣮࣭ࣺ;
    public long ㅤࣦࣨࣻ;
    int ㅤ࣯ࣴ࣪;
    public ㅤࣦࣨࣤ ㅤࣱࣳࣥ;
    long ㅤࣥࣼࣷ;
    long ㅤࣹࣳࣷ;
    long ㅤࣲ࣯ࣣ;
    public long ㅤࣲࣦࣻ;
    public long ㅤ࣭ࣤࣳ;
    public long ㅤࣰࣥࣳ;
    public long ㅤ࣭ࣩࣶ;
    public int ㅤࣹࣦ࣪ = -2147483648;
    public float ㅤࣲࣶࣥ;
    private final ㅤࣨࣾࣥ ㅤࣩࣴࣻ = new ㅤࣨࣾࣥ();
    private long ㅤ࣮ࣽࣨ;
    private final Int2LongOpenHashMap ㅤࣹ࣪ࣵ = new Int2LongOpenHashMap();
    private final IntHeapPriorityQueue ㅤ࣫ࣼࣴ = new IntHeapPriorityQueue();
    private int ㅤࣱࣾࣧ = 2147483647;
    private final long[] ㅤࣰࣶࣷ = new long[5];
    private final long[] ㅤࣩ࣭ࣨ = new long[5];
    private final long[] ㅤ࣬ࣾࣨ = new long[5];
    @Nullable
    private ㅤࣦࣨࣤ ㅤࣲ࣮ࣤ;
    private int ㅤࣶࣵࣤ = -2147483648;

    ㅤࣦࣨࣤ(GridNode var1, GridNode var2) {
        this.ㅤࣦࣵࣥ = var1;
        this.ㅤࣺ࣬ࣾ = var2;
    }

    public GridNode ㅤࣦࣵࣥ() {
        return this.ㅤࣦࣵࣥ;
    }

    public GridNode ㅤࣺ࣬ࣾ() {
        return this.ㅤࣺ࣬ࣾ;
    }

    public int ㅤ࣮࣭ࣺ() {
        return this.ㅤ࣮࣭ࣺ;
    }

    public long ㅤࣦࣨࣻ() {
        return this.ㅤࣦࣨࣻ;
    }

    public long ㅤࣦࣵࣥ(int var1) {
        this.ㅤࣥࣼࣷ(var1);
        return this.ㅤ࣮ࣽࣨ;
    }

    private long ㅤ࣯ࣴ࣪(int var1) {
        this.ㅤࣥࣼࣷ(var1);
        return this.ㅤࣦࣨࣻ - this.ㅤ࣮ࣽࣨ;
    }

    long ㅤࣺ࣬ࣾ(int var1) {
        return this.ㅤࣩࣴࣻ.ㅤࣦࣵࣥ(this.ㅤ࣯ࣴ࣪(var1), var1);
    }

    void ㅤࣦࣵࣥ(long var1, int var3, int var4) {
        this.ㅤࣩࣴࣻ.ㅤࣦࣵࣥ(this.ㅤ࣯ࣴ࣪(var3), var3);
        this.ㅤࣩࣴࣻ.ㅤࣦࣵࣥ(var1);
        this.ㅤࣱࣳࣥ(var3);
        this.ㅤࣰࣶࣷ[var4] = U126.ㅤࣥࣼࣷ(this.ㅤࣰࣶࣷ[var4], var1);
        long var5 = this.ㅤ࣭ࣤࣳ + var1;
        this.ㅤࣲࣦࣻ = U126.ㅤࣥࣼࣷ(this.ㅤࣲࣦࣻ, var5 >>> 63);
        this.ㅤ࣭ࣤࣳ = var5 & 9223372036854775807L;
    }

    double ㅤ࣯ࣴ࣪() {
        return U126.ㅤ࣯ࣴ࣪(this.ㅤࣲࣦࣻ, this.ㅤ࣭ࣤࣳ);
    }

    long ㅤࣦࣵࣥ(int var1, int var2) {
        this.ㅤࣱࣳࣥ(var2);
        return this.ㅤ࣬ࣾࣨ[var1];
    }

    private void ㅤࣱࣳࣥ(int var1) {
        if (var1 != this.ㅤࣶࣵࣤ) {
            int var2;
            boolean var3 = (var2 = var1 - this.ㅤࣶࣵࣤ) > 0 && var2 <= 20;
            long var4 = 0L;

            for (int var6 = this.ㅤࣰࣶࣷ.length - 1; var6 >= 0; var6--) {
                this.ㅤ࣬ࣾࣨ[var6] = var4;
                this.ㅤࣩ࣭ࣨ[var6] = var3 ? Math.max(this.ㅤࣰࣶࣷ[var6] >> var2 - 1, this.ㅤࣩ࣭ࣨ[var6] >> var2) : 0L;
                this.ㅤࣰࣶࣷ[var6] = 0L;
                var4 = U126.ㅤࣥࣼࣷ(var4, this.ㅤࣩ࣭ࣨ[var6]);
            }

            this.ㅤࣶࣵࣤ = var1;
        }
    }

    void ㅤࣦࣵࣥ(ㅤࣦࣨࣤ var1, int var2) {
        this.ㅤࣩࣴࣻ.ㅤࣦࣵࣥ(var1.ㅤࣩࣴࣻ);
        this.ㅤ࣮ࣽࣨ = var1.ㅤ࣮ࣽࣨ;
        this.ㅤࣹ࣪ࣵ.putAll(var1.ㅤࣹ࣪ࣵ);
        IntIterator var3 = var1.ㅤࣹ࣪ࣵ.keySet().iterator();

        while (var3.hasNext()) {
            this.ㅤ࣫ࣼࣴ.enqueue(var3.nextInt());
        }

        this.ㅤࣱࣾࣧ = var1.ㅤࣱࣾࣧ;
        var1.ㅤࣱࣳࣥ(var2);
        System.arraycopy(var1.ㅤࣩ࣭ࣨ, 0, this.ㅤࣩ࣭ࣨ, 0, this.ㅤࣩ࣭ࣨ.length);
        System.arraycopy(var1.ㅤ࣬ࣾࣨ, 0, this.ㅤ࣬ࣾࣨ, 0, this.ㅤ࣬ࣾࣨ.length);
        this.ㅤࣶࣵࣤ = var2;
        this.ㅤࣲࣦࣻ = var1.ㅤࣲࣦࣻ;
        this.ㅤ࣭ࣤࣳ = var1.ㅤ࣭ࣤࣳ;
        this.ㅤࣰࣥࣳ = var1.ㅤࣰࣥࣳ;
        this.ㅤ࣭ࣩࣶ = var1.ㅤ࣭ࣩࣶ;
        this.ㅤࣹࣦ࣪ = var1.ㅤࣹࣦ࣪;
        this.ㅤࣲࣶࣥ = var1.ㅤࣲࣶࣥ;
        var1.ㅤࣲ࣮ࣤ = this;
    }

    boolean ㅤ࣮࣭ࣺ(int var1) {
        return this.ㅤࣦࣵࣥ(var1) == 0L;
    }

    void ㅤࣦࣵࣥ(long var1, int var3) {
        if (this.ㅤࣲ࣮ࣤ != null) {
            this.ㅤࣲ࣮ࣤ.ㅤࣦࣵࣥ(var1, var3);
        } else {
            this.ㅤࣩࣴࣻ.ㅤࣦࣵࣥ(this.ㅤ࣯ࣴ࣪(var3), var3);
            this.ㅤࣩࣴࣻ.ㅤࣦࣵࣥ(var1, this.ㅤ࣯ࣴ࣪(var3));
            long var4 = this.ㅤ࣭ࣤࣳ - var1;
            long var6 = this.ㅤࣲࣦࣻ + (var4 >> 63);
            this.ㅤࣲࣦࣻ = Math.max(0L, var6);
            this.ㅤ࣭ࣤࣳ = var6 < 0L ? 0L : var4 & 9223372036854775807L;
        }
    }

    long ㅤࣦࣨࣻ(int var1) {
        return Math.max(0L, this.ㅤ࣯ࣴ࣪(var1));
    }

    void ㅤࣺ࣬ࣾ(long var1, int var3, int var4) {
        if (var1 > 0L && var3 > var4) {
            this.ㅤࣩࣴࣻ.ㅤࣦࣵࣥ(this.ㅤ࣯ࣴ࣪(var4), var4);
            if (this.ㅤࣹ࣪ࣵ.addTo(var3, var1) == 0L) {
                this.ㅤ࣫ࣼࣴ.enqueue(var3);
            }

            this.ㅤ࣮ࣽࣨ += var1;
            if (var3 < this.ㅤࣱࣾࣧ) {
                this.ㅤࣱࣾࣧ = var3;
            }

            this.ㅤࣩࣴࣻ.ㅤࣺ࣬ࣾ(Math.max(0L, this.ㅤࣦࣨࣻ - this.ㅤ࣮ࣽࣨ));
        }
    }

    void ㅤ࣮࣭ࣺ(long var1, int var3, int var4) {
        if (this.ㅤࣲ࣮ࣤ != null) {
            this.ㅤࣲ࣮ࣤ.ㅤ࣮࣭ࣺ(var1, var3, var4);
        } else {
            long var5;
            if ((var5 = this.ㅤࣹ࣪ࣵ.get(var3)) > 0L) {
                long var7 = Math.min(var5, var1);
                if (var5 <= var1) {
                    this.ㅤࣹ࣪ࣵ.remove(var3);
                } else {
                    this.ㅤࣹ࣪ࣵ.put(var3, var5 - var1);
                }

                this.ㅤࣩࣴࣻ.ㅤࣦࣵࣥ(this.ㅤ࣯ࣴ࣪(var4), var4);
                this.ㅤ࣮ࣽࣨ -= var7;
            }
        }
    }

    private void ㅤࣥࣼࣷ(int var1) {
        if (var1 >= this.ㅤࣱࣾࣧ) {
            while (!this.ㅤ࣫ࣼࣴ.isEmpty() && this.ㅤ࣫ࣼࣴ.firstInt() <= var1) {
                this.ㅤ࣮ࣽࣨ = this.ㅤ࣮ࣽࣨ - this.ㅤࣹ࣪ࣵ.remove(this.ㅤ࣫ࣼࣴ.dequeueInt());
            }

            this.ㅤࣱࣾࣧ = this.ㅤ࣫ࣼࣴ.isEmpty() ? 2147483647 : this.ㅤ࣫ࣼࣴ.firstInt();
            if (this.ㅤ࣮ࣽࣨ < 0L) {
                this.ㅤ࣮ࣽࣨ = 0L;
            }
        }
    }

    void ㅤࣦࣵࣥ(int var1, long var2) {
        this.ㅤ࣮࣭ࣺ = var1;
        this.ㅤࣦࣨࣻ = var2;
        this.ㅤࣩࣴࣻ.ㅤࣺ࣬ࣾ(Math.max(0L, var2 - this.ㅤ࣮ࣽࣨ));
    }

    record ㅤࣩࣸࣻ(ResourceKey<Level> from, ResourceKey<Level> to) {
        ㅤࣩࣸࣻ(ResourceKey<Level> from, ResourceKey<Level> to) {
            this.from = from;
            this.to = to;
        }
    }
}
