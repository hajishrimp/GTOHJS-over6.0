package com.gtolib;

import com.gtolib.api.wireless.energy.EnergyAccount;
import com.gtolib.api.wireless.energy.GridClock;
import com.gtolib.api.wireless.energy.GridNode;
import com.gtolib.api.wireless.energy.SettleResult;
import com.gtolib.api.wireless.energy.U126;
import java.math.BigInteger;
import org.jetbrains.annotations.Nullable;

public final class ㅤࣹࣣ࣯ {
    private static final ㅤࣧࣧࣥ ㅤࣦࣵࣥ = new ㅤࣧࣧࣥ();
    private final ㅤࣧࣧࣥ ㅤࣺ࣬ࣾ = new ㅤࣧࣧࣥ();
    private int ㅤ࣮࣭ࣺ = -2147483648;
    private int ㅤࣦࣨࣻ;
    private int ㅤ࣯ࣴ࣪;
    private int ㅤࣱࣳࣥ;
    private long ㅤࣥࣼࣷ;
    private long ㅤࣹࣳࣷ;
    private SettleResult ㅤࣲ࣯ࣣ = SettleResult.OK;
    private double ㅤࣲࣦࣻ;

    public SettleResult ㅤࣦࣵࣥ(EnergyAccount var1, GridNode var2, int var3, long var4, long var6, int var8, int var9) {
        SettleResult var10 = this.ㅤࣦࣵࣥ(var1, var2, var3, var4, var6, var8, var9, ㅤࣦࣵࣥ);
        ㅤࣦࣵࣥ.ㅤࣦࣵࣥ();
        return var10;
    }

    public SettleResult ㅤࣺ࣬ࣾ(EnergyAccount var1, GridNode var2, int var3, long var4, long var6, int var8, int var9) {
        SettleResult var10;
        if ((var10 = this.ㅤࣦࣵࣥ(var1, var2, var3, var4, var6, var8, var9, this.ㅤࣺ࣬ࣾ)).ㅤࣦࣵࣥ()) {
            ㅤ࣮ࣧ࣫.ㅤࣦࣵࣥ(var1, this.ㅤࣺ࣬ࣾ);
        }

        return var10;
    }

    public double ㅤࣦࣵࣥ(EnergyAccount var1) {
        if (this.ㅤࣺ࣬ࣾ.ㅤࣦࣵࣥ == 0) {
            return 0.0;
        }

        double var2 = this.ㅤࣺ࣬ࣾ.ㅤࣹࣳࣷ;
        if (var1 != EnergyAccount.ㅤࣦࣵࣥ) {
            ㅤ࣮ࣧ࣫.ㅤࣺ࣬ࣾ(var1, this.ㅤࣺ࣬ࣾ);
        }

        this.ㅤࣺ࣬ࣾ.ㅤࣦࣵࣥ();
        return var2;
    }

    @Nullable
    public static long[] ㅤࣦࣵࣥ(BigInteger var0) {
        return var0.signum() > 0 && var0.bitLength() <= 126 ? new long[]{U126.hi(var0), U126.lo(var0)} : null;
    }

    public static SettleResult ㅤࣺ࣬ࣾ(BigInteger var0) {
        return var0.signum() <= 0 ? SettleResult.OK : SettleResult.NO_STORAGE;
    }

    public void ㅤࣦࣵࣥ() {
        this.ㅤࣺ࣬ࣾ.ㅤࣦࣵࣥ();
    }

    public boolean ㅤࣺ࣬ࣾ() {
        return this.ㅤࣺ࣬ࣾ.ㅤࣦࣵࣥ > 0 && this.ㅤࣺ࣬ࣾ.ㅤ࣯ࣴ࣪ && GridClock.tick() < this.ㅤࣺ࣬ࣾ.ㅤ࣮࣭ࣺ;
    }

    public double ㅤ࣮࣭ࣺ() {
        return this.ㅤࣲࣦࣻ;
    }

    private SettleResult ㅤࣦࣵࣥ(EnergyAccount var1, GridNode var2, int var3, long var4, long var6, int var8, int var9, ㅤࣧࣧࣥ var10) {
        var10.ㅤࣦࣵࣥ();
        if (var1 == EnergyAccount.ㅤࣦࣵࣥ) {
            return SettleResult.NO_ACCOUNT;
        }

        var9 = Math.max(0, var9);
        int var11 = GridClock.tick();
        if (this.ㅤ࣮࣭ࣺ == var11 && this.ㅤࣦࣨࣻ == var1.ㅤࣹࣳࣷ && this.ㅤ࣯ࣴ࣪ == var9 && var8 >= this.ㅤࣱࣳࣥ && U126.ㅤࣦࣵࣥ(var4, var6, this.ㅤࣥࣼࣷ, this.ㅤࣹࣳࣷ) >= 0) {
            return this.ㅤࣲ࣯ࣣ;
        }

        SettleResult var12;
        if ((var12 = ㅤࣦࣵࣥ(var1, var2, var3, var4, var6, var8) ? SettleResult.RESERVED : ㅤ࣮ࣧ࣫.ㅤࣦࣵࣥ(var1, var2, var8, var4, var6, var9, var3, var10)).ㅤࣦࣵࣥ()) {
            return var12;
        }

        this.ㅤ࣮࣭ࣺ = var11;
        this.ㅤࣦࣨࣻ = var1.ㅤࣹࣳࣷ;
        this.ㅤ࣯ࣴ࣪ = var9;
        this.ㅤࣱࣳࣥ = var8;
        this.ㅤࣥࣼࣷ = var4;
        this.ㅤࣹࣳࣷ = var6;
        this.ㅤࣲ࣯ࣣ = var12;
        this.ㅤࣲࣦࣻ = var12 == SettleResult.NO_STORAGE ? var10.ㅤࣲ࣯ࣣ : 0.0;
        return var12;
    }

    private static boolean ㅤࣦࣵࣥ(EnergyAccount var0, GridNode var1, int var2, long var3, long var5, int var7) {
        long var8;
        return (var8 = var1.ㅤ࣯ࣴ࣪(var2)) > 0L && ㅤ࣮ࣧ࣫.ㅤࣦࣵࣥ(var0, var1, var7) - var8 < U126.ㅤ࣯ࣴ࣪(var3, var5);
    }
}
