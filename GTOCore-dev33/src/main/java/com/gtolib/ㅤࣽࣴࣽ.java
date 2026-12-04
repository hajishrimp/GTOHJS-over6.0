package com.gtolib;

import com.gtolib.api.wireless.energy.EnergyAccount;
import com.gtolib.api.wireless.energy.GridClock;
import com.gtolib.api.wireless.energy.GridNode;
import java.math.BigInteger;
import org.jetbrains.annotations.Nullable;

public final class ㅤࣽࣴࣽ {
    private static final ㅤࣽࣴࣽ.ㅤࣩࣸࣻ ㅤࣦࣵࣥ = new ㅤࣽࣴࣽ.ㅤࣩࣸࣻ();

    private ㅤࣽࣴࣽ() {
    }

    public static long ㅤࣦࣵࣥ(EnergyAccount var0, GridNode var1, int var2, long var3, int var5, @Nullable ㅤࣽࣴࣽ.ㅤࣩࣸࣻ var6) {
        long var7;
        if ((var7 = Math.min(var3, var1.ㅤࣹࣳࣷ(var2))) > 0L) {
            ㅤࣦࣵࣥ(var0, var1, var2, var7);
        }

        boolean var9 = var7 < var3 && var1.ㅤࣲࣦࣻ(var2);
        if (var7 < var3 && var1.ㅤ࣬ࣾࣨ.length != 0) {
            int var10 = GridClock.tick();
            if (var1.ㅤࣺ࣪ࣼ.ㅤࣦࣵࣥ(var10, var0.ㅤࣹࣳࣷ, var2)) {
                var9 |= var1.ㅤࣺ࣪ࣼ.ㅤࣦࣵࣥ;
            } else {
                long var11 = var3 - var7;
                ㅤࣰࣣࣷ var15 = ㅤࣰࣣࣷ.ㅤࣦࣵࣥ;
                long var13 = ㅤࣰࣣࣷ.ㅤࣦࣵࣥ.ㅤࣦࣵࣥ(var1, var2, var11, var10);
                var15.ㅤࣦࣵࣥ(var0, var5);
                boolean var16 = var15.ㅤࣺ࣬ࣾ();
                if (var13 < var11) {
                    var1.ㅤࣺ࣪ࣼ.ㅤࣦࣵࣥ(var10, var0.ㅤࣹࣳࣷ, var2, var16);
                }

                var9 |= var16;
                var7 += var13;
            }
        }

        if (var6 != null) {
            var6.ㅤࣦࣵࣥ = var9;
        }

        if (var7 > 0L) {
            var0.ㅤࣲࣦࣻ.ㅤࣦࣵࣥ(var7);
            ㅤࣧࣨࣧ.ㅤࣦࣵࣥ(var0, var1, var7);
        }

        return var7;
    }

    public static long ㅤࣦࣵࣥ(EnergyAccount var0, GridNode var1, long var2, int var4, int var5, @Nullable ㅤࣽࣴࣽ.ㅤࣩࣸࣻ var6) {
        var6 = var6 != null ? var6 : ㅤࣦࣵࣥ;
        long var8 = ㅤࣦࣵࣥ(var0, var1, var2, var4);
        var6.ㅤࣦࣵࣥ = var8 < var2 && var1.ㅤࣰࣥࣳ >= 0 && var1.ㅤࣹࣦ࣪();
        if (var8 < var2 && var1.ㅤ࣬ࣾࣨ.length != 0) {
            int var7 = GridClock.tick();
            if (var1.ㅤࣶࣹࣳ.ㅤࣦࣵࣥ(var7, var0.ㅤࣲ࣯ࣣ, 0)) {
                var6.ㅤࣦࣵࣥ = var6.ㅤࣦࣵࣥ | var1.ㅤࣶࣹࣳ.ㅤࣦࣵࣥ;
            } else {
                long var10 = var2 - var8;
                ㅤࣰࣣࣷ var14 = ㅤࣰࣣࣷ.ㅤࣦࣵࣥ;
                long var12 = ㅤࣰࣣࣷ.ㅤࣦࣵࣥ.ㅤࣦࣵࣥ(var1, var10, var4, -1, var7, true);
                var14.ㅤࣺ࣬ࣾ(var0, var5);
                boolean var15 = var14.ㅤࣺ࣬ࣾ();
                if (var12 < var10) {
                    var1.ㅤࣶࣹࣳ.ㅤࣦࣵࣥ(var7, var0.ㅤࣲ࣯ࣣ, 0, var15);
                }

                var6.ㅤࣦࣵࣥ |= var15;
                var8 += var12;
            }
        }

        return var8;
    }

    private static long ㅤࣦࣵࣥ(EnergyAccount var0, GridNode var1, long var2, int var4) {
        if (var1.ㅤࣰࣥࣳ < 0) {
            return 0L;
        }

        long var5;
        if ((var5 = var1.ㅤࣦࣵࣥ(var2, var4, true)) > 0L) {
            long var7 = ㅤࣦࣵࣥ(var0, var1, var5, var4, true);
            var0.ㅤࣲࣦࣻ.ㅤࣦࣵࣥ(var5, var7);
            ㅤࣧࣨࣧ.ㅤࣦࣵࣥ(var0, var1, var5, var7);
        }

        if (var5 < var2) {
            var1.ㅤ࣬ࣻࣤ = true;
        }

        return var5;
    }

    public static boolean ㅤࣦࣵࣥ(EnergyAccount var0, GridNode var1, BigInteger var2, int var3, boolean var4, int var5) {
        if (var2.signum() <= 0) {
            return true;
        }

        BigInteger var6 = var1.ㅤࣰࣥࣳ >= 0 ? var1.ㅤࣦࣵࣥ(var2, var3) : BigInteger.ZERO;
        if ((var2 = var2.subtract(var6)).bitLength() > 63) {
            return false;
        }

        long var7 = var2.longValue();
        ㅤࣰࣣࣷ var14 = ㅤࣰࣣࣷ.ㅤࣦࣵࣥ;
        if (var7 <= 0L || var1.ㅤ࣬ࣾࣨ.length != 0 && var14.ㅤࣦࣵࣥ(var1, var7, var3, var5, GridClock.tick(), false) >= var7) {
            if (!var4) {
                return true;
            }

            if (var6.signum() > 0) {
                var4 = var1.ㅤࣹࣦ࣪;
                BigInteger var15 = var1.ㅤࣺ࣬ࣾ(var6, var3);
                ㅤࣦࣵࣥ(var0, var1, var4);
                double var9 = var6.doubleValue();
                double var11 = var6.subtract(var15).doubleValue();
                var0.ㅤࣲࣦࣻ.ㅤࣦࣵࣥ(var9, var11);
                ㅤࣧࣨࣧ.ㅤࣦࣵࣥ(var0, var1, var9, var11);
            }

            if (var7 > 0L) {
                if (var1.ㅤࣰࣥࣳ >= 0) {
                    var1.ㅤ࣬ࣻࣤ = true;
                }

                var14.ㅤࣺ࣬ࣾ(var0, var5);
            }

            return true;
        } else {
            return false;
        }
    }

    static void ㅤࣦࣵࣥ(EnergyAccount var0, GridNode var1, int var2, long var3) {
        var1.ㅤࣦࣵࣥ(var2, var3);
        var0.ㅤ࣮࣭ࣺ(var1);
    }

    static long ㅤࣦࣵࣥ(EnergyAccount var0, GridNode var1, long var2, int var4, boolean var5) {
        int var6 = var1.ㅤࣹࣦ࣪;
        long var7 = var1.ㅤࣺ࣬ࣾ(var2, var4, var5);
        ㅤࣦࣵࣥ(var0, var1, var6);
        return var7;
    }

    public static void ㅤࣦࣵࣥ(EnergyAccount var0, GridNode var1, int var2) {
        if ((var1.ㅤࣹࣦ࣪ & ~var2) != 0) {
            var0.ㅤࣦࣵࣥ(var1);
        }
    }

    static final class ㅤࣩࣸࣻ {
        public boolean ㅤࣦࣵࣥ;

        public ㅤࣩࣸࣻ() {
        }
    }
}
