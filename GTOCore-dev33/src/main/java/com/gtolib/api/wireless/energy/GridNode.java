package com.gtolib.api.wireless.energy;

import com.gtolib.ㅤ࣯ࣤࣽ;
import com.gtolib.ㅤࣧࣨࣧ;
import com.gtolib.ㅤࣦࣨࣤ;
import com.gtolib.ㅤࣲࣧࣸ;
import com.gtolib.ㅤࣳࣾࣷ;
import com.gtolib.ㅤࣺࣵࣥ;
import com.suried.gtoutils.schedule.WaitList;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.function.Consumer;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

public final class GridNode {
    static final int ㅤࣦࣵࣥ = 15;
    public static final ㅤ࣯ࣤࣽ[] ㅤࣺ࣬ࣾ = new ㅤ࣯ࣤࣽ[0];
    public static final ㅤࣦࣨࣤ[] ㅤ࣮࣭ࣺ = new ㅤࣦࣨࣤ[0];
    public static final GridNode[] ㅤࣦࣨࣻ = new GridNode[0];
    public static final GridNode ㅤ࣯ࣴ࣪ = new GridNode(null);
    private static final Consumer<EnergyPort> ㅤࣦࣻࣧ = EnergyPort::ㅤࣥࣼࣷ;
    @Nullable
    public final ResourceKey<Level> ㅤࣱࣳࣥ;
    public long ㅤࣥࣼࣷ;
    public long ㅤࣹࣳࣷ;
    long ㅤࣲ࣯ࣣ;
    long ㅤࣲࣦࣻ;
    int ㅤ࣭ࣤࣳ;
    public int ㅤࣰࣥࣳ = -1;
    int ㅤ࣭ࣩࣶ;
    public int ㅤࣹࣦ࣪;
    public final long[] ㅤࣲࣶࣥ = new long[15];
    public final long[] ㅤࣩࣴࣻ = new long[15];
    final long[] ㅤ࣮ࣽࣨ = new long[15];
    final long[] ㅤࣹ࣪ࣵ = new long[15];
    final int[] ㅤ࣫ࣼࣴ = new int[15];
    final long[] ㅤࣱࣾࣧ = new long[15];
    final long[] ㅤࣰࣶࣷ = new long[15];
    private final long[] ㅤࣲ࣮࣭ = new long[15];
    private final long[] ㅤࣧࣼࣤ = new long[15];
    private final double[] ㅤࣰࣹࣳ = new double[15];
    private final double[] ㅤࣲࣺ࣬ = new double[15];
    private final long[] ㅤࣰࣱࣽ = new long[15];
    private final long[] ㅤ࣪ࣴ࣪ = new long[15];
    private int ㅤࣲࣵࣴ = -2147483648;
    private int ㅤࣰࣦࣸ = -2147483648;
    @Nullable
    private ㅤࣲࣧࣸ ㅤࣣࣾࣤ;
    public int ㅤࣩ࣭ࣨ = -1;
    public ㅤ࣯ࣤࣽ[] ㅤ࣬ࣾࣨ = ㅤࣺ࣬ࣾ;
    public ㅤࣦࣨࣤ[] ㅤࣲ࣮ࣤ = ㅤ࣮࣭ࣺ;
    public boolean ㅤࣶࣵࣤ;
    public int ㅤࣲࣦࣵ;
    public int ㅤࣶࣾࣷ = -1;
    public boolean ㅤ࣬ࣻࣤ;
    public GridNode[] ㅤࣶࣻࣧ = ㅤࣦࣨࣻ;
    final WaitList<EnergyPort> ㅤࣳࣥࣸ = new WaitList();
    private final long[] ㅤࣶࣶ࣫ = new long[5];
    private final long[] ㅤࣴ࣫ࣧ = new long[5];
    public final ㅤࣺࣵࣥ ㅤࣺ࣪ࣼ = new ㅤࣺࣵࣥ();
    public final ㅤࣺࣵࣥ ㅤࣶࣹࣳ = new ㅤࣺࣵࣥ();
    public long ㅤ࣯࣫ࣼ;
    public long ㅤࣣࣻ࣬;
    public long ㅤࣩࣨࣴ;
    public long ㅤ࣮࣮ࣷ;
    @Nullable
    public ㅤࣦࣨࣤ ㅤࣲࣹ࣬;
    public boolean ㅤࣾࣼࣼ;
    @Nullable
    public ㅤࣧࣨࣧ ㅤ࣮ࣩࣳ;
    long ㅤࣥࣨࣻ;
    long ㅤ࣯ࣸࣨ;
    int ㅤࣼࣨࣽ = -2147483648;
    float ㅤࣣࣸࣴ;

    GridNode(@Nullable ResourceKey<Level> var1) {
        this.ㅤࣱࣳࣥ = var1;
    }

    @Nullable
    public ResourceKey<Level> ㅤࣦࣵࣥ() {
        return this.ㅤࣱࣳࣥ;
    }

    public int ㅤࣺ࣬ࣾ() {
        return this.ㅤࣰࣥࣳ;
    }

    public int ㅤ࣮࣭ࣺ() {
        return this.ㅤࣩ࣭ࣨ;
    }

    public BigInteger ㅤࣦࣨࣻ() {
        return U126.ㅤࣦࣵࣥ(Math.max(0L, this.ㅤࣥࣼࣷ), this.ㅤࣹࣳࣷ);
    }

    public BigInteger ㅤ࣯ࣴ࣪() {
        return U126.ㅤࣦࣵࣥ(this.ㅤࣲ࣯ࣣ, this.ㅤࣲࣦࣻ);
    }

    public double ㅤࣱࣳࣥ() {
        return U126.ㅤ࣯ࣴ࣪(Math.max(0L, this.ㅤࣥࣼࣷ), this.ㅤࣹࣳࣷ);
    }

    public double ㅤࣥࣼࣷ() {
        return U126.ㅤ࣯ࣴ࣪(this.ㅤࣲ࣯ࣣ, this.ㅤࣲࣦࣻ);
    }

    @Nullable
    public EnergyStats ㅤࣹࣳࣷ() {
        return this.ㅤ࣮ࣩࣳ == null ? null : this.ㅤ࣮ࣩࣳ.ㅤࣦࣨࣻ;
    }

    public long ㅤࣦࣵࣥ(int var1) {
        return this.ㅤࣱࣾࣧ[var1];
    }

    public long ㅤࣺ࣬ࣾ(int var1) {
        return this.ㅤࣰࣶࣷ[var1];
    }

    public long ㅤ࣮࣭ࣺ(int var1) {
        this.ㅤࣲࣶࣥ();
        return U126.ㅤࣥࣼࣷ(this.ㅤࣰࣱࣽ[var1], this.ㅤ࣭ࣩࣶ(var1));
    }

    public long ㅤࣦࣨࣻ(int var1) {
        this.ㅤࣲࣶࣥ();
        return this.ㅤ࣪ࣴ࣪[var1];
    }

    public int throughputBanks() {
        int var1 = 0;

        for (int var2 = 0; var2 < 15; var2++) {
            if (this.ㅤࣱࣾࣧ[var2] != 0L) {
                var1 |= 1 << var2;
            }
        }

        return var1;
    }

    public boolean ㅤࣲࣦࣻ() {
        return this.ㅤࣲ࣯ࣣ != 0L || this.ㅤࣲࣦࣻ != 0L;
    }

    public boolean ㅤ࣭ࣤࣳ() {
        return this.ㅤࣹࣦ࣪ == 0;
    }

    void ㅤࣰࣥࣳ() {
        if (!this.ㅤࣳࣥࣸ.isEmpty()) {
            this.ㅤࣳࣥࣸ.fire(ㅤࣦࣻࣧ);
        }
    }

    void ㅤ࣭ࣩࣶ() {
        this.ㅤࣰࣥࣳ();
        GridNode[] var1 = this.ㅤࣶࣻࣧ;
        int var2 = this.ㅤࣶࣻࣧ.length;

        for (int var3 = 0; var3 < var2; var3++) {
            GridNode var4;
            if (!(var4 = var1[var3]).ㅤࣳࣥࣸ.isEmpty()) {
                var4.ㅤࣳࣥࣸ.fire(ㅤࣦࣻࣧ);
            }
        }
    }

    public void ㅤࣦࣵࣥ(int var1, long var2, long var4) {
        this.ㅤࣶࣶ࣫[var1] = this.ㅤࣶࣶ࣫[var1] + var2;
        this.ㅤࣴ࣫ࣧ[var1] = this.ㅤࣴ࣫ࣧ[var1] + var4;
    }

    public long ㅤ࣯ࣴ࣪(int var1) {
        return ㅤࣦࣵࣥ(this.ㅤࣶࣶ࣫, var1);
    }

    long ㅤࣱࣳࣥ(int var1) {
        return ㅤࣦࣵࣥ(this.ㅤࣴ࣫ࣧ, var1);
    }

    private static long ㅤࣦࣵࣥ(long[] var0, int var1) {
        long var2 = 0L;
        var1++;

        while (var1 < var0.length) {
            var2 = U126.ㅤࣥࣼࣷ(var2, var0[var1]);
            var1++;
        }

        return var2;
    }

    public int ㅤࣥࣼࣷ(int var1) {
        int var2 = this.ㅤ࣭ࣩࣶ & this.ㅤࣹࣦ࣪;
        if (var1 <= 0) {
            return var2;
        } else {
            return var1 >= 15 ? 0 : var2 & -1 << var1;
        }
    }

    public long ㅤࣹࣳࣷ(int var1) {
        this.ㅤࣲࣶࣥ();
        long var2 = 0L;

        for (int var5 = this.ㅤࣥࣼࣷ(var1); var5 != 0; var5 &= var5 - 1) {
            int var4 = Integer.numberOfTrailingZeros(var5);
            var2 = U126.ㅤࣥࣼࣷ(var2, Math.min(this.ㅤࣹࣦ࣪(var4), this.ㅤࣲ࣮࣭[var4]));
        }

        return var2;
    }

    public long ㅤࣲ࣯ࣣ(int var1) {
        long var2 = 0L;

        for (int var5 = this.ㅤࣥࣼࣷ(var1); var5 != 0; var5 &= var5 - 1) {
            int var4 = Integer.numberOfTrailingZeros(var5);
            if (this.ㅤࣲࣶࣥ[var4] != 0L) {
                return 9223372036854775807L;
            }

            if ((var2 += this.ㅤࣩࣴࣻ[var4]) < 0L) {
                return 9223372036854775807L;
            }
        }

        return var2;
    }

    public boolean ㅤࣲࣦࣻ(int var1) {
        this.ㅤࣲࣶࣥ();

        for (int var3 = this.ㅤࣥࣼࣷ(var1); var3 != 0; var3 &= var3 - 1) {
            int var2 = Integer.numberOfTrailingZeros(var3);
            if (this.ㅤࣱࣾࣧ[var2] > 0L && this.ㅤࣲ࣮࣭[var2] == 0L) {
                return true;
            }
        }

        return false;
    }

    public boolean ㅤࣹࣦ࣪() {
        this.ㅤࣲࣶࣥ();

        for (int var1 = this.ㅤ࣭ࣩࣶ; var1 != 0; var1 &= var1 - 1) {
            int var2 = Integer.numberOfTrailingZeros(var1);
            if (this.ㅤࣰࣶࣷ[var2] > 0L && this.ㅤࣧࣼࣤ[var2] == 0L && this.ㅤࣲࣶࣥ(var2) > 0L) {
                return true;
            }
        }

        return false;
    }

    public long ㅤ࣭ࣤࣳ(int var1) {
        return Math.max(0L, this.ㅤࣱࣾࣧ[var1] - this.ㅤ࣭ࣩࣶ(var1));
    }

    private long ㅤ࣭ࣩࣶ(int var1) {
        return this.ㅤࣣࣾࣤ == null ? 0L : this.ㅤࣣࣾࣤ.ㅤࣦࣵࣥ(var1, this.ㅤࣲࣵࣴ);
    }

    public void ㅤࣦࣵࣥ(int var1, long var2, int var4) {
        this.ㅤࣲࣶࣥ();
        if (this.ㅤࣣࣾࣤ == null) {
            this.ㅤࣣࣾࣤ = new ㅤࣲࣧࣸ();
        }

        this.ㅤࣣࣾࣤ.ㅤࣦࣵࣥ(var1, var2, var4, this.ㅤࣲࣵࣴ);
        this.ㅤࣲ࣮࣭[var1] = Math.min(this.ㅤࣲ࣮࣭[var1], U126.ㅤࣱࣳࣥ(this.ㅤ࣭ࣤࣳ(var1), 20L));
    }

    public void ㅤࣺ࣬ࣾ(int var1, long var2, int var4) {
        this.ㅤࣲࣶࣥ();
        if (this.ㅤࣣࣾࣤ != null) {
            this.ㅤࣣࣾࣤ.ㅤࣺ࣬ࣾ(var1, var2, var4, this.ㅤࣲࣵࣴ);
        }
    }

    public void ㅤࣲࣶࣥ() {
        int var1;
        if ((var1 = GridClock.tick()) != this.ㅤࣲࣵࣴ) {
            int var2;
            if ((var2 = var1 - this.ㅤࣲࣵࣴ) < 0 || var2 > 20) {
                var2 = 20;
            }

            this.ㅤࣲࣵࣴ = var1;
            int var3;
            boolean var4 = (var3 = var1 - this.ㅤࣰࣦࣸ) < 0 || var3 >= 20;

            for (int var5 = 0; var5 < 15; var5++) {
                this.ㅤࣲ࣮࣭[var5] = ㅤࣦࣵࣥ(this.ㅤࣲ࣮࣭[var5], this.ㅤ࣭ࣤࣳ(var5), var2);
                this.ㅤࣧࣼࣤ[var5] = ㅤࣦࣵࣥ(this.ㅤࣧࣼࣤ[var5], this.ㅤࣰࣶࣷ[var5], var2);
                if (var4) {
                    boolean var6 = var3 > 0 && var3 <= 40;
                    this.ㅤࣰࣱࣽ[var5] = var6 ? (long)(this.ㅤࣰࣹࣳ[var5] / var3) : 0L;
                    this.ㅤ࣪ࣴ࣪[var5] = var6 ? (long)(this.ㅤࣲࣺ࣬[var5] / var3) : 0L;
                    this.ㅤࣰࣹࣳ[var5] = 0.0;
                    this.ㅤࣲࣺ࣬[var5] = 0.0;
                }
            }

            if (var4) {
                this.ㅤࣰࣦࣸ = var1;
            }
        }
    }

    private static long ㅤࣦࣵࣥ(long var0, long var2, int var4) {
        return var2 <= 0L ? 0L : Math.min(U126.ㅤࣱࣳࣥ(var2, 20L), U126.ㅤࣥࣼࣷ(var0, U126.ㅤࣱࣳࣥ(var2, var4)));
    }

    private long ㅤࣹࣦ࣪(int var1) {
        return this.ㅤࣲࣶࣥ[var1] != 0L ? 9223372036854775807L : this.ㅤࣩࣴࣻ[var1];
    }

    public double ㅤࣰࣥࣳ(int var1) {
        double var2 = 0.0;

        for (int var5 = this.ㅤࣥࣼࣷ(var1); var5 != 0; var5 &= var5 - 1) {
            int var4 = Integer.numberOfTrailingZeros(var5);
            var2 += U126.ㅤ࣯ࣴ࣪(this.ㅤࣲࣶࣥ[var4], this.ㅤࣩࣴࣻ[var4]);
        }

        return var2;
    }

    public long ㅤࣦࣵࣥ(int var1, int var2) {
        this.ㅤࣲࣶࣥ();
        long var3 = 0L;

        for (int var6 = this.ㅤࣥࣼࣷ(var1); var6 != 0; var6 &= var6 - 1) {
            int var5 = Integer.numberOfTrailingZeros(var6);
            var3 = U126.ㅤࣥࣼࣷ(var3, Math.min(U126.ㅤࣦࣵࣥ(this.ㅤࣲࣶࣥ[var5], this.ㅤࣩࣴࣻ[var5], var2), this.ㅤ࣭ࣤࣳ(var5)));
        }

        return var3;
    }

    public void ㅤࣦࣵࣥ(int var1, long var2) {
        this.ㅤࣲࣶࣥ();

        for (int var7 = this.ㅤࣥࣼࣷ(var1); var7 != 0 && var2 > 0L; var7 &= var7 - 1) {
            int var4 = Integer.numberOfTrailingZeros(var7);
            long var5;
            if ((var5 = Math.min(U126.ㅤࣦࣵࣥ(this.ㅤࣲࣶࣥ[var4], this.ㅤࣩࣴࣻ[var4], var2), this.ㅤࣲ࣮࣭[var4])) > 0L) {
                this.ㅤࣥࣼࣷ(var4, 0L, var5);
                this.ㅤࣲ࣮࣭[var4] = this.ㅤࣲ࣮࣭[var4] - var5;
                this.ㅤࣰࣹࣳ[var4] = this.ㅤࣰࣹࣳ[var4] + var5;
                var2 -= var5;
            }
        }
    }

    public void ㅤࣺ࣬ࣾ(int var1, long var2, long var4) {
        this.ㅤࣥࣼࣷ(var1, var2, var4);
    }

    public long ㅤࣦࣵࣥ(long var1, int var3, boolean var4) {
        if (var4) {
            this.ㅤࣲࣶࣥ();
        }

        long var5 = var1;
        int var7 = this.ㅤ࣭ࣩࣶ;

        while (var7 != 0 && var5 > 0L) {
            int var8 = 31 - Integer.numberOfLeadingZeros(var7);
            var7 ^= 1 << var8;
            var5 -= ㅤࣳࣾࣷ.ㅤࣦࣵࣥ(this.ㅤࣲࣶࣥ(var8), var4 ? Math.min(var5, this.ㅤࣧࣼࣤ[var8]) : var5, ㅤࣳࣾࣷ.ㅤࣦࣵࣥ(this.ㅤ࣫ࣼࣴ[var8], var3));
        }

        return var1 - var5;
    }

    public long ㅤࣺ࣬ࣾ(long var1, int var3, boolean var4) {
        if (var4) {
            this.ㅤࣲࣶࣥ();
        }

        long var5 = var1;
        long var7 = 0L;
        int var15 = this.ㅤ࣭ࣩࣶ;

        while (var15 != 0 && var5 > 0L) {
            int var9 = 31 - Integer.numberOfLeadingZeros(var15);
            var15 ^= 1 << var9;
            int var10 = ㅤࣳࣾࣷ.ㅤࣦࣵࣥ(this.ㅤ࣫ࣼࣴ[var9], var3);
            long var11;
            if ((var11 = ㅤࣳࣾࣷ.ㅤࣦࣵࣥ(this.ㅤࣲࣶࣥ(var9), var4 ? Math.min(var5, this.ㅤࣧࣼࣤ[var9]) : var5, var10)) > 0L) {
                long var13 = ㅤࣳࣾࣷ.ㅤࣦࣵࣥ(var11, var10);
                this.ㅤࣱࣳࣥ(var9, 0L, var11 - var13);
                if (var4) {
                    this.ㅤࣧࣼࣤ[var9] = this.ㅤࣧࣼࣤ[var9] - var11;
                    this.ㅤࣲࣺ࣬[var9] = this.ㅤࣲࣺ࣬[var9] + var11;
                }

                var7 += var13;
                var5 -= var11;
            }
        }

        if (var5 > 0L) {
            int var16 = Math.max(0, this.ㅤࣰࣥࣳ);
            long var17 = ㅤࣳࣾࣷ.ㅤࣦࣵࣥ(var5, ㅤࣳࣾࣷ.ㅤࣦࣵࣥ(this.ㅤ࣫ࣼࣴ[var16], var3));
            this.ㅤࣱࣳࣥ(var16, 0L, var5 - var17);
            if (var4) {
                this.ㅤࣧࣼࣤ[var16] = Math.max(0L, this.ㅤࣧࣼࣤ[var16] - var5);
                this.ㅤࣲࣺ࣬[var16] = this.ㅤࣲࣺ࣬[var16] + var5;
            }

            var7 += var17;
        }

        return var7;
    }

    public BigInteger ㅤࣦࣵࣥ(BigInteger var1, int var2) {
        return this.ㅤࣦࣵࣥ(var1, var2, false);
    }

    public BigInteger ㅤࣺ࣬ࣾ(BigInteger var1, int var2) {
        return this.ㅤࣦࣵࣥ(var1, var2, true);
    }

    private BigInteger ㅤࣦࣵࣥ(BigInteger var1, int var2, boolean var3) {
        BigInteger var4 = var1;
        BigInteger var5 = BigInteger.ZERO;
        int var6 = this.ㅤ࣭ࣩࣶ;

        while (var6 != 0 && var4.signum() > 0) {
            int var7 = 31 - Integer.numberOfLeadingZeros(var6);
            var6 ^= 1 << var7;
            int var8;
            BigInteger var9;
            if ((var8 = ㅤࣳࣾࣷ.ㅤࣦࣵࣥ(this.ㅤ࣫ࣼࣴ[var7], var2)) < 1000
                && (var9 = U126.ㅤࣦࣵࣥ(this.ㅤ࣮ࣽࣨ[var7], this.ㅤࣹ࣪ࣵ[var7]).subtract(U126.ㅤࣦࣵࣥ(this.ㅤࣲࣶࣥ[var7], this.ㅤࣩࣴࣻ[var7]))).signum() > 0) {
                BigInteger var10 = var4.min(var9.multiply(BigInteger.valueOf(1000L)).divide(BigInteger.valueOf(1000 - var8)));

                while (var10.signum() > 0 && ㅤࣳࣾࣷ.ㅤࣦࣵࣥ(var10, var8).compareTo(var9) > 0) {
                    var10 = var10.subtract(BigInteger.ONE);
                }

                if (var10.signum() > 0) {
                    if (var3) {
                        BigInteger var11 = ㅤࣳࣾࣷ.ㅤࣦࣵࣥ(var10, var8);
                        this.ㅤࣱࣳࣥ(var7, U126.hi(var11), U126.lo(var11));
                        var5 = var5.add(var11);
                    }

                    var4 = var4.subtract(var10);
                }
            }
        }

        return var3 ? var5 : var1.subtract(var4);
    }

    public void ㅤࣦࣵࣥ(long var1, long var3, @Nullable EnergyAccount var5) {
        int var6 = this.ㅤ࣭ࣩࣶ;

        while (var6 != 0 && (var1 != 0L || var3 != 0L)) {
            int var7 = 31 - Integer.numberOfLeadingZeros(var6);
            var6 ^= 1 << var7;
            long var8 = this.ㅤࣹ࣪ࣵ[var7] - this.ㅤࣩࣴࣻ[var7];
            long var10 = this.ㅤ࣮ࣽࣨ[var7] - this.ㅤࣲࣶࣥ[var7] + (var8 >> 63);
            var8 &= 9223372036854775807L;
            if (var10 >= 0L && (var10 != 0L || var8 != 0L)) {
                if (U126.ㅤࣦࣵࣥ(var10, var8, var1, var3) > 0) {
                    var10 = var1;
                    var8 = var3;
                }

                this.ㅤࣱࣳࣥ(var7, var10, var8);
                long var12 = var3 - var8;
                var1 = var1 - var10 + (var12 >> 63);
                var3 = var12 & 9223372036854775807L;
            }
        }

        if (var1 != 0L || var3 != 0L) {
            if (var5 != null) {
                var5.ㅤࣦࣵࣥ(var1, var3);
            } else {
                this.ㅤࣱࣳࣥ(Math.max(0, this.ㅤࣰࣥࣳ), var1, var3);
            }
        }
    }

    public void ㅤ࣮࣭ࣺ(int var1, long var2, long var4) {
        if ((this.ㅤ࣭ࣩࣶ & 1 << var1) != 0) {
            this.ㅤࣱࣳࣥ(var1, var2, var4);
        } else {
            this.ㅤࣦࣵࣥ(var2, var4, null);
        }
    }

    public void ㅤࣦࣨࣻ(int var1, long var2, long var4) {
        this.ㅤࣱࣳࣥ(var1, var2, var4);
    }

    void ㅤࣦࣵࣥ(int var1, BigInteger var2, BigInteger var3) {
        if (var2.signum() > 0) {
            this.ㅤࣥࣼࣷ(var1, U126.hi(var2), U126.lo(var2));
        }

        long var4 = U126.hi(var3);
        long var6 = U126.lo(var3);
        long var8 = this.ㅤࣹ࣪ࣵ[var1] - var6;
        long var10 = this.ㅤ࣮ࣽࣨ[var1] - var4 + (var8 >> 63);
        this.ㅤ࣮ࣽࣨ[var1] = Math.max(0L, var10);
        this.ㅤࣹ࣪ࣵ[var1] = var10 < 0L ? 0L : var8 & 9223372036854775807L;
        var8 = this.ㅤࣲࣦࣻ - var6;
        var10 = this.ㅤࣲ࣯ࣣ - var4 + (var8 >> 63);
        this.ㅤࣲ࣯ࣣ = Math.max(0L, var10);
        this.ㅤࣲࣦࣻ = var10 < 0L ? 0L : var8 & 9223372036854775807L;
        this.ㅤࣱࣾࣧ();
    }

    void ㅤࣦࣵࣥ(GridNode var1) {
        for (int var2 = this.ㅤࣹࣦ࣪; var2 != 0; var2 &= var2 - 1) {
            int var3 = Integer.numberOfTrailingZeros(var2);
            var1.ㅤࣱࣳࣥ(var3, this.ㅤࣲࣶࣥ[var3], this.ㅤࣩࣴࣻ[var3]);
        }

        this.ㅤࣹ࣪ࣵ();
    }

    public void ㅤࣦࣵࣥ(EnergyAccount var1) {
        if (this.ㅤ࣭ࣩࣶ != 0) {
            long var2 = 0L;
            long var4 = 0L;

            for (int var6 = this.ㅤࣹࣦ࣪; var6 != 0; var6 &= var6 - 1) {
                int var7 = Integer.numberOfTrailingZeros(var6);
                long var8 = this.ㅤࣩࣴࣻ[var7] - this.ㅤࣹ࣪ࣵ[var7];
                long var10 = this.ㅤࣲࣶࣥ[var7] - this.ㅤ࣮ࣽࣨ[var7] + (var8 >> 63);
                var8 &= 9223372036854775807L;
                if (var10 >= 0L && (var10 != 0L || var8 != 0L)) {
                    this.ㅤࣥࣼࣷ(var7, var10, var8);
                    long var12 = var4 + var8;
                    var2 = U126.ㅤࣥࣼࣷ(U126.ㅤࣥࣼࣷ(var2, var10), var12 >>> 63);
                    var4 = var12 & 9223372036854775807L;
                }
            }

            if (var2 != 0L || var4 != 0L) {
                this.ㅤࣦࣵࣥ(var2, var4, var1);
            }
        }
    }

    void ㅤࣩࣴࣻ() {
        for (int var1 = this.ㅤࣹࣦ࣪; var1 != 0; var1 &= var1 - 1) {
            int var2 = Integer.numberOfTrailingZeros(var1);
            long var3 = this.ㅤࣩࣴࣻ[var2] - this.ㅤࣹ࣪ࣵ[var2];
            long var5 = this.ㅤࣲࣶࣥ[var2] - this.ㅤ࣮ࣽࣨ[var2] + (var3 >> 63);
            var3 &= 9223372036854775807L;
            if (var5 >= 0L && (var5 != 0L || var3 != 0L)) {
                this.ㅤࣥࣼࣷ(var2, var5, var3);
            }
        }
    }

    long[] ㅤ࣮ࣽࣨ() {
        long[] var1 = new long[30];

        for (int var2 = 0; var2 < 15; var2++) {
            var1[var2 << 1] = this.ㅤࣲࣶࣥ[var2];
            var1[var2 << 1 | 1] = this.ㅤࣩࣴࣻ[var2];
        }

        return var1;
    }

    void ㅤࣦࣵࣥ(long[] var1) {
        this.ㅤࣹ࣪ࣵ();

        for (int var2 = 0; var2 < 15; var2++) {
            if (var1[var2 << 1] != 0L || var1[var2 << 1 | 1] != 0L) {
                this.ㅤࣱࣳࣥ(var2, var1[var2 << 1], var1[var2 << 1 | 1]);
            }
        }
    }

    public void ㅤࣹ࣪ࣵ() {
        Arrays.fill(this.ㅤࣲࣶࣥ, 0L);
        Arrays.fill(this.ㅤࣩࣴࣻ, 0L);
        this.ㅤࣥࣼࣷ = 0L;
        this.ㅤࣹࣳࣷ = 0L;
        this.ㅤࣹࣦ࣪ = 0;
    }

    public void ㅤ࣫ࣼࣴ() {
        Arrays.fill(this.ㅤ࣮ࣽࣨ, 0L);
        Arrays.fill(this.ㅤࣹ࣪ࣵ, 0L);
        Arrays.fill(this.ㅤ࣫ࣼࣴ, 0);
        Arrays.fill(this.ㅤࣱࣾࣧ, 0L);
        Arrays.fill(this.ㅤࣰࣶࣷ, 0L);
        this.ㅤࣲ࣯ࣣ = 0L;
        this.ㅤࣲࣦࣻ = 0L;
        this.ㅤ࣭ࣩࣶ = 0;
        this.ㅤࣰࣥࣳ = -1;
        this.ㅤ࣭ࣤࣳ = 0;
    }

    public void ㅤ࣯ࣴ࣪(int var1, long var2, long var4) {
        long var6 = this.ㅤࣹ࣪ࣵ[var1] + var4;
        this.ㅤ࣮ࣽࣨ[var1] = U126.ㅤࣥࣼࣷ(U126.ㅤࣥࣼࣷ(this.ㅤ࣮ࣽࣨ[var1], var2), var6 >>> 63);
        this.ㅤࣹ࣪ࣵ[var1] = var6 & 9223372036854775807L;
        var6 = this.ㅤࣲࣦࣻ + var4;
        this.ㅤࣲ࣯ࣣ = U126.ㅤࣥࣼࣷ(U126.ㅤࣥࣼࣷ(this.ㅤࣲ࣯ࣣ, var2), var6 >>> 63);
        this.ㅤࣲࣦࣻ = var6 & 9223372036854775807L;
    }

    public void ㅤࣺ࣬ࣾ(int var1, long var2) {
        this.ㅤࣱࣾࣧ[var1] = U126.ㅤࣥࣼࣷ(this.ㅤࣱࣾࣧ[var1], var2);
        this.ㅤࣰࣶࣷ[var1] = U126.ㅤࣥࣼࣷ(this.ㅤࣰࣶࣷ[var1], var2);
    }

    public void ㅤࣺ࣬ࣾ(int var1, int var2) {
        this.ㅤ࣫ࣼࣴ[var1] = var2;
    }

    public void ㅤࣱࣾࣧ() {
        int var1 = 0;

        for (int var2 = 0; var2 < 15; var2++) {
            if (this.ㅤ࣮ࣽࣨ[var2] != 0L || this.ㅤࣹ࣪ࣵ[var2] != 0L) {
                var1 |= 1 << var2;
            }
        }

        this.ㅤ࣭ࣩࣶ = var1;
        this.ㅤࣰࣥࣳ = var1 == 0 ? -1 : 31 - Integer.numberOfLeadingZeros(var1);
        double var4 = this.ㅤࣥࣼࣷ();
        this.ㅤ࣭ࣤࣳ = var4 > 0.0 ? (int)Math.min(1000L, Math.round(this.ㅤࣰࣶࣷ() / var4)) : 0;
    }

    double ㅤࣰࣶࣷ() {
        double var1 = 0.0;

        for (int var3 = this.ㅤ࣭ࣩࣶ; var3 != 0; var3 &= var3 - 1) {
            int var4 = Integer.numberOfTrailingZeros(var3);
            var1 += U126.ㅤ࣯ࣴ࣪(this.ㅤ࣮ࣽࣨ[var4], this.ㅤࣹ࣪ࣵ[var4]) * this.ㅤ࣫ࣼࣴ[var4];
        }

        return var1;
    }

    private long ㅤࣲࣶࣥ(int var1) {
        long var2 = this.ㅤࣹ࣪ࣵ[var1] - this.ㅤࣩࣴࣻ[var1];
        long var4;
        if ((var4 = this.ㅤ࣮ࣽࣨ[var1] - this.ㅤࣲࣶࣥ[var1] + (var2 >> 63)) < 0L) {
            return 0L;
        } else {
            return var4 != 0L ? 9223372036854775807L : var2 & 9223372036854775807L;
        }
    }

    private void ㅤࣱࣳࣥ(int var1, long var2, long var4) {
        long var6 = this.ㅤࣩࣴࣻ[var1] + var4;
        this.ㅤࣲࣶࣥ[var1] = U126.ㅤࣥࣼࣷ(U126.ㅤࣥࣼࣷ(this.ㅤࣲࣶࣥ[var1], var2), var6 >>> 63);
        this.ㅤࣩࣴࣻ[var1] = var6 & 9223372036854775807L;
        var6 = this.ㅤࣹࣳࣷ + var4;
        this.ㅤࣥࣼࣷ = U126.ㅤࣥࣼࣷ(U126.ㅤࣥࣼࣷ(this.ㅤࣥࣼࣷ, var2), var6 >>> 63);
        this.ㅤࣹࣳࣷ = var6 & 9223372036854775807L;
        this.ㅤࣩࣴࣻ(var1);
    }

    private void ㅤࣥࣼࣷ(int var1, long var2, long var4) {
        if (U126.ㅤࣦࣵࣥ(var2, var4, this.ㅤࣲࣶࣥ[var1], this.ㅤࣩࣴࣻ[var1]) > 0) {
            var2 = this.ㅤࣲࣶࣥ[var1];
            var4 = this.ㅤࣩࣴࣻ[var1];
        }

        long var6 = this.ㅤࣩࣴࣻ[var1] - var4;
        this.ㅤࣲࣶࣥ[var1] = this.ㅤࣲࣶࣥ[var1] - var2 + (var6 >> 63);
        this.ㅤࣩࣴࣻ[var1] = var6 & 9223372036854775807L;
        var6 = this.ㅤࣹࣳࣷ - var4;
        long var8 = this.ㅤࣥࣼࣷ - var2 + (var6 >> 63);
        this.ㅤࣥࣼࣷ = Math.max(0L, var8);
        this.ㅤࣹࣳࣷ = var8 < 0L ? 0L : var6 & 9223372036854775807L;
        this.ㅤࣩࣴࣻ(var1);
    }

    private void ㅤࣩࣴࣻ(int var1) {
        if (this.ㅤࣲࣶࣥ[var1] == 0L && this.ㅤࣩࣴࣻ[var1] == 0L) {
            this.ㅤࣹࣦ࣪ &= ~(1 << var1);
        } else {
            this.ㅤࣹࣦ࣪ |= 1 << var1;
        }
    }
}
