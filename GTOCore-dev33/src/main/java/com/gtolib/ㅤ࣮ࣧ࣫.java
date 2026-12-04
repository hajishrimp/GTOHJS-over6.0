package com.gtolib;

import com.gtolib.api.wireless.energy.EnergyAccount;
import com.gtolib.api.wireless.energy.GridClock;
import com.gtolib.api.wireless.energy.GridNode;
import com.gtolib.api.wireless.energy.SettleResult;
import com.gtolib.api.wireless.energy.U126;

public final class ㅤ࣮ࣧ࣫ {
    private ㅤ࣮ࣧ࣫() {
    }

    static SettleResult ㅤࣦࣵࣥ(EnergyAccount var0, GridNode var1, int var2, long var3, long var5, int var7, int var8, ㅤࣧࣧࣥ var9) {
        var9.ㅤࣦࣵࣥ();
        if (var3 == 0L && var5 == 0L) {
            return SettleResult.OK;
        }

        if (var2 > var1.ㅤࣩ࣭ࣨ) {
            return SettleResult.NO_COVERAGE;
        }

        var9.ㅤ࣭ࣤࣳ = var1;
        int var10 = GridClock.tick();
        var9.ㅤࣱࣳࣥ = var3;
        var9.ㅤࣥࣼࣷ = var5;
        ㅤࣦࣵࣥ(var1, var2, var3, var5, var7, var9);
        if (!ㅤࣦࣵࣥ(var9) && var1.ㅤ࣬ࣾࣨ.length != 0) {
            if (var7 > 0) {
                ㅤࣦࣵࣥ(var1, var2, var7, var8, var10, var9);
            } else {
                ㅤࣦࣵࣥ(var1, var2, var8, var10, var9);
            }
        }

        if (ㅤࣦࣵࣥ(var9)) {
            var9.ㅤࣲࣦࣻ = var8;
            var9.ㅤ࣯ࣴ࣪ = var7 > 0;
            var9.ㅤࣦࣨࣻ = var7;
            var9.ㅤ࣮࣭ࣺ = var7 > 0 ? (int)Math.min(2147483647L, (long)var10 + var7) : var10;
            return SettleResult.OK;
        } else {
            var9.ㅤࣦࣵࣥ();
            var9.ㅤࣲ࣯ࣣ = ㅤࣦࣵࣥ(var0, var1, var2);
            return var9.ㅤࣲ࣯ࣣ >= U126.ㅤ࣯ࣴ࣪(var3, var5) ? SettleResult.NO_TRANSFER : SettleResult.NO_STORAGE;
        }
    }

    private static boolean ㅤࣦࣵࣥ(ㅤࣧࣧࣥ var0) {
        return var0.ㅤࣱࣳࣥ == 0L && var0.ㅤࣥࣼࣷ == 0L;
    }

    private static void ㅤࣦࣵࣥ(GridNode var0, int var1, long var2, long var4, int var6, ㅤࣧࣧࣥ var7) {
        if (var6 > 0) {
            var0.ㅤࣲࣶࣥ();
        }

        for (int var19 = var0.ㅤࣥࣼࣷ(var1); var19 != 0 && (var2 != 0L || var4 != 0L); var19 &= var19 - 1) {
            int var8 = Integer.numberOfTrailingZeros(var19);
            long var9 = var0.ㅤࣲࣶࣥ[var8];
            long var11 = var0.ㅤࣩࣴࣻ[var8];
            if (var6 > 0) {
                long var13;
                if ((var13 = var0.ㅤ࣭ࣤࣳ(var8)) <= 0L) {
                    continue;
                }

                long var15 = U126.ㅤ࣮࣭ࣺ(var13, var6);
                long var17 = U126.ㅤࣦࣨࣻ(var13, var6);
                if (U126.ㅤࣦࣵࣥ(var9, var11, var15, var17) > 0) {
                    var9 = var15;
                    var11 = var17;
                }
            }

            if (U126.ㅤࣦࣵࣥ(var9, var11, var2, var4) > 0) {
                var9 = var2;
                var11 = var4;
            }

            var7.ㅤࣦࣵࣥ(var0, var8, var9, var11);
            var7.ㅤࣦࣵࣥ(var9, var11);
            long var20 = var4 - var11;
            var2 = var2 - var9 + (var20 >> 63);
            var4 = var20 & 9223372036854775807L;
        }
    }

    private static void ㅤࣦࣵࣥ(GridNode var0, int var1, int var2, int var3, ㅤࣧࣧࣥ var4) {
        if (var4.ㅤࣱࣳࣥ == 0L) {
            long var5 = var4.ㅤࣥࣼࣷ;
            ㅤࣰࣣࣷ var7 = ㅤࣰࣣࣷ.ㅤࣦࣵࣥ;
            if (ㅤࣰࣣࣷ.ㅤࣦࣵࣥ.ㅤࣦࣵࣥ(var0, var1, var5, 0, var2, var3) >= var5) {
                int var8 = 0;

                for (int var10 = var7.ㅤࣦࣨࣻ(); var8 < var10; var8++) {
                    ㅤࣦࣨࣤ var12;
                    if ((var12 = var7.ㅤࣺ࣬ࣾ(var8)).ㅤࣲ࣯ࣣ > 0L) {
                        var4.ㅤࣦࣵࣥ(var12, var12.ㅤࣲ࣯ࣣ);
                    }
                }

                int var9 = 0;

                for (int var11 = var7.ㅤ࣮࣭ࣺ(); var9 < var11; var9++) {
                    GridNode var13;
                    if ((var13 = var7.ㅤࣦࣵࣥ(var9)).ㅤࣩࣨࣴ > 0L) {
                        ㅤࣦࣵࣥ(var13, var1, 0L, var13.ㅤࣩࣨࣴ, 0, var4);
                    }
                }
            }
        }
    }

    private static void ㅤࣦࣵࣥ(GridNode var0, int var1, int var2, int var3, int var4, ㅤࣧࣧࣥ var5) {
        long var6 = U126.ㅤࣦࣵࣥ(var5.ㅤࣱࣳࣥ, var5.ㅤࣥࣼࣷ, var2);
        ㅤࣰࣣࣷ var8 = ㅤࣰࣣࣷ.ㅤࣦࣵࣥ;
        if (ㅤࣰࣣࣷ.ㅤࣦࣵࣥ.ㅤࣦࣵࣥ(var0, var1, var6, var2, var3, var4) >= var6) {
            int var13 = 0;

            for (int var15 = var8.ㅤࣦࣨࣻ(); var13 < var15; var13++) {
                ㅤࣦࣨࣤ var17;
                if ((var17 = var8.ㅤࣺ࣬ࣾ(var13)).ㅤࣲ࣯ࣣ > 0L) {
                    var5.ㅤࣦࣵࣥ(var17, var17.ㅤࣲ࣯ࣣ);
                }
            }

            int var14 = 0;

            for (int var16 = var8.ㅤ࣮࣭ࣺ(); var14 < var16 && !ㅤࣦࣵࣥ(var5); var14++) {
                GridNode var18;
                if ((var18 = var8.ㅤࣦࣵࣥ(var14)).ㅤࣩࣨࣴ > 0L) {
                    long var9 = U126.ㅤ࣮࣭ࣺ(var18.ㅤࣩࣨࣴ, var2);
                    long var11 = U126.ㅤࣦࣨࣻ(var18.ㅤࣩࣨࣴ, var2);
                    if (U126.ㅤࣦࣵࣥ(var9, var11, var5.ㅤࣱࣳࣥ, var5.ㅤࣥࣼࣷ) > 0) {
                        var9 = var5.ㅤࣱࣳࣥ;
                        var11 = var5.ㅤࣥࣼࣷ;
                    }

                    ㅤࣦࣵࣥ(var18, var1, var9, var11, var2, var5);
                }
            }
        }
    }

    public static double ㅤࣦࣵࣥ(EnergyAccount var0, GridNode var1, int var2) {
        int var8 = var0.ㅤࣥࣼࣷ();
        double var4 = var1.ㅤࣰࣥࣳ(var2);
        ㅤ࣯ࣤࣽ[] var9;
        int var3 = (var9 = var1.ㅤ࣬ࣾࣨ).length;

        for (int var6 = 0; var6 < var3; var6++) {
            ㅤ࣯ࣤࣽ var7;
            if ((var7 = var9[var6]).ㅤࣦࣨࣻ >= var2 && var7.ㅤࣦࣵࣥ.ㅤࣶࣾࣷ != var8) {
                var7.ㅤࣦࣵࣥ.ㅤࣶࣾࣷ = var8;
                var4 += var7.ㅤࣦࣵࣥ.ㅤࣰࣥࣳ(var2);
            }
        }

        return var4;
    }

    static void ㅤࣦࣵࣥ(EnergyAccount var0, ㅤࣧࣧࣥ var1) {
        int var2 = GridClock.tick();

        for (int var3 = 0; var3 < var1.ㅤࣦࣵࣥ; var3++) {
            GridNode var4;
            (var4 = var1.ㅤࣰࣥࣳ[var3]).ㅤࣺ࣬ࣾ(var1.ㅤ࣭ࣩࣶ[var3], var1.ㅤࣹࣦ࣪[var3], var1.ㅤࣲࣶࣥ[var3]);
            if (var1.ㅤ࣯ࣴ࣪) {
                var4.ㅤࣦࣵࣥ(var1.ㅤ࣭ࣩࣶ[var3], var1.ㅤࣦࣵࣥ(var3), var1.ㅤ࣮࣭ࣺ);
            }

            var0.ㅤ࣮࣭ࣺ(var4);
        }

        for (int var5 = 0; var5 < var1.ㅤࣺ࣬ࣾ; var5++) {
            if (var1.ㅤ࣯ࣴ࣪) {
                var1.ㅤࣩࣴࣻ[var5].ㅤࣺ࣬ࣾ(var1.ㅤ࣮ࣽࣨ[var5], var1.ㅤ࣮࣭ࣺ, var2);
            } else {
                var1.ㅤࣩࣴࣻ[var5].ㅤࣦࣵࣥ(var1.ㅤ࣮ࣽࣨ[var5], var2, var1.ㅤࣲࣦࣻ);
            }
        }

        if (var1.ㅤࣹࣳࣷ > 0.0) {
            var0.ㅤࣲࣦࣻ.ㅤࣦࣵࣥ(var1.ㅤࣹࣳࣷ);
            ㅤࣧࣨࣧ.ㅤࣦࣵࣥ(var0, var1.ㅤ࣭ࣤࣳ, var1.ㅤࣹࣳࣷ);
        }
    }

    static void ㅤࣺ࣬ࣾ(EnergyAccount var0, ㅤࣧࣧࣥ var1) {
        int var2 = GridClock.tick();

        for (int var3 = 0; var3 < var1.ㅤࣦࣵࣥ; var3++) {
            GridNode var4 = var1.ㅤࣰࣥࣳ[var3];
            if (var1.ㅤ࣯ࣴ࣪) {
                var4.ㅤࣺ࣬ࣾ(var1.ㅤ࣭ࣩࣶ[var3], var1.ㅤࣦࣵࣥ(var3), var1.ㅤ࣮࣭ࣺ);
            }

            if (var0.ㅤࣹࣦ࣪.get(var4.ㅤࣱࣳࣥ) == var4 && var4.ㅤࣲࣦࣻ()) {
                var4.ㅤ࣮࣭ࣺ(var1.ㅤ࣭ࣩࣶ[var3], var1.ㅤࣹࣦ࣪[var3], var1.ㅤࣲࣶࣥ[var3]);
            } else {
                var0.ㅤࣦࣵࣥ(var1.ㅤࣹࣦ࣪[var3], var1.ㅤࣲࣶࣥ[var3]);
                var0.ㅤࣲ࣯ࣣ();
            }
        }

        for (int var5 = 0; var5 < var1.ㅤࣺ࣬ࣾ; var5++) {
            if (var1.ㅤ࣯ࣴ࣪) {
                var1.ㅤࣩࣴࣻ[var5].ㅤ࣮࣭ࣺ(var1.ㅤ࣮ࣽࣨ[var5], var1.ㅤ࣮࣭ࣺ, var2);
            } else {
                var1.ㅤࣩࣴࣻ[var5].ㅤࣦࣵࣥ(var1.ㅤ࣮ࣽࣨ[var5], var2);
            }
        }

        if (var1.ㅤࣹࣳࣷ > 0.0) {
            var0.ㅤࣲࣦࣻ.ㅤࣦࣵࣥ(-var1.ㅤࣹࣳࣷ);
            ㅤࣧࣨࣧ.ㅤࣦࣵࣥ(var0, var1.ㅤ࣭ࣤࣳ, -var1.ㅤࣹࣳࣷ);
        }

        for (int var6 = 0; var6 < var1.ㅤࣦࣵࣥ; var6++) {
            var0.ㅤࣦࣵࣥ(var1.ㅤࣰࣥࣳ[var6]);
            var0.ㅤࣺ࣬ࣾ(var1.ㅤࣰࣥࣳ[var6]);
        }

        var1.ㅤࣦࣵࣥ();
    }
}
