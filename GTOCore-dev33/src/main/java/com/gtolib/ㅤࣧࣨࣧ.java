package com.gtolib;

import com.gtolib.api.wireless.energy.EnergyAccount;
import com.gtolib.api.wireless.energy.EnergyStats;
import com.gtolib.api.wireless.energy.GridClock;
import com.gtolib.api.wireless.energy.GridNode;
import com.gtolib.api.wireless.energy.GridView;
import org.jetbrains.annotations.Nullable;

public final class ㅤࣧࣨࣧ {
    static final int ㅤࣦࣵࣥ = 0;
    static final int ㅤࣺ࣬ࣾ = 1;
    static final int ㅤ࣮࣭ࣺ = 2;
    public final EnergyStats ㅤࣦࣨࣻ = new EnergyStats();
    private int ㅤ࣯ࣴ࣪ = -1;
    private double ㅤࣱࣳࣥ;
    private double ㅤࣥࣼࣷ;
    private double ㅤࣹࣳࣷ;

    ㅤࣧࣨࣧ() {
    }

    static void ㅤࣦࣵࣥ(EnergyAccount var0, GridNode var1, double var2, double var4) {
        ㅤࣧࣨࣧ var6;
        if ((var6 = ㅤࣦࣵࣥ(var0, var1)) != null) {
            var6.ㅤࣱࣳࣥ += var2;
            var6.ㅤࣹࣳࣷ += var4;
        }
    }

    static void ㅤࣦࣵࣥ(EnergyAccount var0, GridNode var1, double var2) {
        ㅤࣧࣨࣧ var4;
        if ((var4 = ㅤࣦࣵࣥ(var0, var1)) != null) {
            var4.ㅤࣥࣼࣷ += var2;
        }
    }

    @Nullable
    private static ㅤࣧࣨࣧ ㅤࣦࣵࣥ(EnergyAccount var0, GridNode var1) {
        if (var1 == GridNode.ㅤ࣯ࣴ࣪) {
            return null;
        }

        ㅤࣧࣨࣧ var2 = var1.ㅤ࣮ࣩࣳ;
        if (var1.ㅤ࣮ࣩࣳ == null) {
            var1.ㅤ࣮ࣩࣳ = var2 = new ㅤࣧࣨࣧ();
        }

        int var3 = GridClock.second();
        if (var2.ㅤ࣯ࣴ࣪ != var3) {
            var2.ㅤ࣯ࣴ࣪ = var3;
            var0.ㅤࣩࣴࣻ.add(var1);
        }

        return var2;
    }

    public void ㅤࣦࣵࣥ() {
        this.ㅤࣦࣨࣻ.ㅤࣦࣵࣥ(this.ㅤ࣯ࣴ࣪, this.ㅤࣱࣳࣥ, this.ㅤࣥࣼࣷ, this.ㅤࣹࣳࣷ);
        this.ㅤࣱࣳࣥ = 0.0;
        this.ㅤࣥࣼࣷ = 0.0;
        this.ㅤࣹࣳࣷ = 0.0;
    }

    static double ㅤࣦࣵࣥ(@Nullable EnergyStats var0, int var1, int var2, int var3) {
        if (var0 == null) {
            return 0.0;
        }

        if ((var2 = GridView.clampWindow(var2)) == 0) {
            switch (var1) {
                case 0:
                    return var0.ㅤࣦࣵࣥ(var3);
                case 1:
                    return var0.ㅤࣺ࣬ࣾ(var3);
                default:
                    return var0.ㅤ࣮࣭ࣺ(var3);
            }
        } else {
            EnergyStats.Window var5 = var2 == 1 ? EnergyStats.Window.MINUTE : (var2 == 2 ? EnergyStats.Window.HOUR : EnergyStats.Window.DAY);
            switch (var1) {
                case 0:
                    return var0.ㅤࣦࣵࣥ(var5, var3);
                case 1:
                    return var0.ㅤࣺ࣬ࣾ(var5, var3);
                default:
                    return var0.ㅤ࣮࣭ࣺ(var5, var3);
            }
        }
    }

    public static double[] ㅤࣦࣵࣥ(@Nullable EnergyStats var0, int var1, int var2) {
        double[] var3 = new double[4];

        for (int var4 = 0; var4 < var3.length; var4++) {
            var3[var4] = ㅤࣦࣵࣥ(var0, var1, var4, var2);
        }

        return var3;
    }
}
