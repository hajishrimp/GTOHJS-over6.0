package com.gtolib.api.wireless.energy;

import java.util.Arrays;

public final class EnergyStats {
    private final EnergyStats.ㅤࣩࣸࣻ ㅤࣦࣵࣥ = new EnergyStats.ㅤࣩࣸࣻ(60, 1);
    private final EnergyStats.ㅤࣩࣸࣻ ㅤࣺ࣬ࣾ = new EnergyStats.ㅤࣩࣸࣻ(60, 60);
    private final EnergyStats.ㅤࣩࣸࣻ ㅤ࣮࣭ࣺ = new EnergyStats.ㅤࣩࣸࣻ(24, 3600);
    private int ㅤࣦࣨࣻ = -1;
    private int ㅤ࣯ࣴ࣪ = -1;
    private double ㅤࣱࣳࣥ;
    private double ㅤࣥࣼࣷ;
    private double ㅤࣹࣳࣷ;

    public void ㅤࣦࣵࣥ(int var1, double var2, double var4, double var6) {
        if (this.ㅤࣦࣨࣻ < 0) {
            this.ㅤࣦࣨࣻ = var1;
        }

        this.ㅤࣦࣵࣥ.ㅤࣦࣵࣥ(var1, var2, var4, var6);
        this.ㅤࣺ࣬ࣾ.ㅤࣦࣵࣥ(var1, var2, var4, var6);
        this.ㅤ࣮࣭ࣺ.ㅤࣦࣵࣥ(var1, var2, var4, var6);
        this.ㅤ࣯ࣴ࣪ = var1;
        this.ㅤࣱࣳࣥ = var2;
        this.ㅤࣥࣼࣷ = var4;
        this.ㅤࣹࣳࣷ = var6;
    }

    public double ㅤࣦࣵࣥ(int var1) {
        return var1 - this.ㅤ࣯ࣴ࣪ <= 1 ? this.ㅤࣱࣳࣥ / 20.0 : 0.0;
    }

    public double ㅤࣺ࣬ࣾ(int var1) {
        return var1 - this.ㅤ࣯ࣴ࣪ <= 1 ? this.ㅤࣥࣼࣷ / 20.0 : 0.0;
    }

    public double ㅤ࣮࣭ࣺ(int var1) {
        return var1 - this.ㅤ࣯ࣴ࣪ <= 1 ? this.ㅤࣹࣳࣷ / 20.0 : 0.0;
    }

    public double ㅤࣦࣵࣥ(EnergyStats.Window var1, int var2) {
        return this.ㅤࣦࣵࣥ(var1).ㅤࣦࣵࣥ(0, var2, this.ㅤࣦࣨࣻ);
    }

    public double ㅤࣺ࣬ࣾ(EnergyStats.Window var1, int var2) {
        return this.ㅤࣦࣵࣥ(var1).ㅤࣦࣵࣥ(1, var2, this.ㅤࣦࣨࣻ);
    }

    public double ㅤ࣮࣭ࣺ(EnergyStats.Window var1, int var2) {
        return this.ㅤࣦࣵࣥ(var1).ㅤࣦࣵࣥ(2, var2, this.ㅤࣦࣨࣻ);
    }

    public double[] ㅤࣦࣵࣥ(EnergyStats.Window var1, boolean var2, int var3) {
        return this.ㅤࣦࣵࣥ(var1).ㅤࣦࣵࣥ(var2 ? 0 : 1, var3);
    }

    private EnergyStats.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(EnergyStats.Window var1) {
        switch (var1) {
            case MINUTE:
                return this.ㅤࣦࣵࣥ;
            case HOUR:
                return this.ㅤࣺ࣬ࣾ;
            case DAY:
                return this.ㅤ࣮࣭ࣺ;
            default:
                throw new MatchException(null, null);
        }
    }

    public enum Window {
        MINUTE,
        HOUR,
        DAY;
    }

    static final class ㅤࣩࣸࣻ {
        private final int ㅤࣦࣵࣥ;
        private final int ㅤࣺ࣬ࣾ;
        private final double[] ㅤ࣮࣭ࣺ;
        private final double[] ㅤࣦࣨࣻ;
        private final double[] ㅤ࣯ࣴ࣪;
        private final int[] ㅤࣱࣳࣥ;

        ㅤࣩࣸࣻ(int var1, int var2) {
            this.ㅤࣦࣵࣥ = var1;
            this.ㅤࣺ࣬ࣾ = var2;
            this.ㅤ࣮࣭ࣺ = new double[var1];
            this.ㅤࣦࣨࣻ = new double[var1];
            this.ㅤ࣯ࣴ࣪ = new double[var1];
            this.ㅤࣱࣳࣥ = new int[var1];
            Arrays.fill(this.ㅤࣱࣳࣥ, -1);
        }

        void ㅤࣦࣵࣥ(int var1, double var2, double var4, double var6) {
            int var9;
            int var8 = (var9 = var1 / this.ㅤࣺ࣬ࣾ) % this.ㅤࣦࣵࣥ;
            if (this.ㅤࣱࣳࣥ[var8] != var9) {
                this.ㅤࣱࣳࣥ[var8] = var9;
                this.ㅤ࣮࣭ࣺ[var8] = 0.0;
                this.ㅤࣦࣨࣻ[var8] = 0.0;
                this.ㅤ࣯ࣴ࣪[var8] = 0.0;
            }

            this.ㅤ࣮࣭ࣺ[var8] = this.ㅤ࣮࣭ࣺ[var8] + var2;
            this.ㅤࣦࣨࣻ[var8] = this.ㅤࣦࣨࣻ[var8] + var4;
            this.ㅤ࣯ࣴ࣪[var8] = this.ㅤ࣯ࣴ࣪[var8] + var6;
        }

        double[] ㅤࣦࣵࣥ(int var1, int var2) {
            var2 /= this.ㅤࣺ࣬ࣾ;
            double[] var7 = var1 == 0 ? this.ㅤ࣮࣭ࣺ : this.ㅤࣦࣨࣻ;
            double[] var3 = new double[this.ㅤࣦࣵࣥ];

            for (int var4 = 0; var4 < this.ㅤࣦࣵࣥ; var4++) {
                int var5;
                if ((var5 = var2 - this.ㅤࣦࣵࣥ + 1 + var4) >= 0) {
                    int var6 = var5 % this.ㅤࣦࣵࣥ;
                    if (this.ㅤࣱࣳࣥ[var6] == var5) {
                        var3[var4] = var7[var6];
                    }
                }
            }

            return var3;
        }

        double ㅤࣦࣵࣥ(int var1, int var2, int var3) {
            if (var3 < 0) {
                return 0.0;
            }

            int var4 = var2 / this.ㅤࣺ࣬ࣾ;
            double[] var9 = var1 == 0 ? this.ㅤ࣮࣭ࣺ : (var1 == 1 ? this.ㅤࣦࣨࣻ : this.ㅤ࣯ࣴ࣪);
            double var5 = 0.0;

            for (int var7 = 0; var7 < this.ㅤࣦࣵࣥ; var7++) {
                int var8;
                if ((var8 = this.ㅤࣱࣳࣥ[var7]) >= 0 && var8 > var4 - this.ㅤࣦࣵࣥ && var8 <= var4) {
                    var5 += var9[var7];
                }
            }

            long var10 = Math.min((long)this.ㅤࣦࣵࣥ * this.ㅤࣺ࣬ࣾ, Math.max(1, var2 - var3));
            return var5 / (var10 * 20L);
        }
    }
}
