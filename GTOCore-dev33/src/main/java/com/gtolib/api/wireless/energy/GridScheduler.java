package com.gtolib.api.wireless.energy;

import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import java.util.Arrays;

public final class GridScheduler {
    public static final int ㅤࣦࣵࣥ = 5;
    public static final int ㅤࣺ࣬ࣾ = 2;
    public static final String ㅤ࣮࣭ࣺ = "2";
    private static final int[] ㅤࣦࣨࣻ = new int[]{1, 2, 4, 5, 10, 20};
    final ObjectArrayList<GridScheduler.ㅤࣩࣸࣻ>[][] ㅤ࣯ࣴ࣪ = new ObjectArrayList[5][ㅤࣦࣨࣻ.length];
    private GridScheduler.ㅤࣩࣸࣻ[] ㅤࣱࣳࣥ = new GridScheduler.ㅤࣩࣸࣻ[64];

    GridScheduler() {
        for (int var1 = 0; var1 < 5; var1++) {
            for (int var2 = 0; var2 < ㅤࣦࣨࣻ.length; var2++) {
                this.ㅤ࣯ࣴ࣪[var1][var2] = new ObjectArrayList();
            }
        }
    }

    static int ㅤࣦࣵࣥ(int var0) {
        for (int var1 = ㅤࣦࣨࣻ.length - 1; var1 >= 0; var1--) {
            if (ㅤࣦࣨࣻ[var1] <= var0) {
                return var1;
            }
        }

        return 0;
    }

    public static int clampPriority(int var0) {
        return Math.max(0, Math.min(4, var0));
    }

    void ㅤ࣮࣭ࣺ(int var1) {
        for (int var2 = 4; var2 >= 0; var2--) {
            for (int var3 = 0; var3 < ㅤࣦࣨࣻ.length; var3++) {
                ObjectArrayList var4;
                int var5;
                if (Math.floorMod(var1, ㅤࣦࣨࣻ[var3]) == 0 && (var5 = (var4 = this.ㅤ࣯ࣴ࣪[var2][var3]).size()) != 0) {
                    if (this.ㅤࣱࣳࣥ.length < var5) {
                        this.ㅤࣱࣳࣥ = new GridScheduler.ㅤࣩࣸࣻ[Math.max(var5, this.ㅤࣱࣳࣥ.length << 1)];
                    }

                    var4.toArray(this.ㅤࣱࣳࣥ);
                    int var8 = Math.floorMod(var1 / ㅤࣦࣨࣻ[var3], var5);

                    for (int var6 = 0; var6 < var5; var6++) {
                        GridScheduler.ㅤࣩࣸࣻ var7;
                        if ((var7 = this.ㅤࣱࣳࣥ[(var8 + var6) % var5]).ㅤࣺ࣬ࣾ == this && var7.ㅤ࣮࣭ࣺ == var2 && var7.ㅤࣦࣨࣻ == var3 && var7.ㅤࣱࣳࣥ != var1) {
                            var7.ㅤࣱࣳࣥ = var1;
                            var7.ㅤ࣮࣭ࣺ();
                        }
                    }

                    Arrays.fill(this.ㅤࣱࣳࣥ, 0, var5, null);
                }
            }
        }
    }

    static final class ㅤࣩࣸࣻ {
        private final Runnable ㅤࣦࣵࣥ;
        GridScheduler ㅤࣺ࣬ࣾ;
        int ㅤ࣮࣭ࣺ = 2;
        int ㅤࣦࣨࣻ = -1;
        private int ㅤ࣯ࣴ࣪ = -1;
        int ㅤࣱࣳࣥ = -2147483648;

        ㅤࣩࣸࣻ(Runnable var1) {
            this.ㅤࣦࣵࣥ = var1;
        }

        boolean ㅤࣦࣵࣥ() {
            return this.ㅤ࣯ࣴ࣪ >= 0;
        }

        void ㅤࣦࣵࣥ(int var1) {
            if ((var1 = GridScheduler.clampPriority(var1)) != this.ㅤ࣮࣭ࣺ && WirelessGrid.ㅤ࣯ࣴ࣪()) {
                int var2 = this.ㅤࣦࣨࣻ;
                this.ㅤࣺ࣬ࣾ();
                this.ㅤ࣮࣭ࣺ = var1;
                if (var2 >= 0) {
                    this.ㅤࣺ࣬ࣾ(var2);
                }
            }
        }

        void ㅤࣺ࣬ࣾ(int var1) {
            GridScheduler var2;
            if ((var2 = WirelessGrid.ㅤࣦࣨࣻ()) != null) {
                if (this.ㅤ࣯ࣴ࣪ < 0 || this.ㅤࣦࣨࣻ != var1 || this.ㅤࣺ࣬ࣾ != var2) {
                    this.ㅤࣺ࣬ࣾ();
                    ObjectArrayList var3 = var2.ㅤ࣯ࣴ࣪[this.ㅤ࣮࣭ࣺ][var1];
                    this.ㅤࣺ࣬ࣾ = var2;
                    this.ㅤࣦࣨࣻ = var1;
                    this.ㅤ࣯ࣴ࣪ = var3.size();
                    var3.add(this);
                }
            }
        }

        void ㅤࣺ࣬ࣾ() {
            if (this.ㅤ࣯ࣴ࣪ >= 0 && WirelessGrid.ㅤ࣯ࣴ࣪()) {
                ObjectArrayList var1 = this.ㅤࣺ࣬ࣾ.ㅤ࣯ࣴ࣪[this.ㅤ࣮࣭ࣺ][this.ㅤࣦࣨࣻ];
                GridScheduler.ㅤࣩࣸࣻ var2;
                if (this.ㅤ࣯ࣴ࣪ < var1.size() && var1.get(this.ㅤ࣯ࣴ࣪) == this && (var2 = (GridScheduler.ㅤࣩࣸࣻ)var1.remove(var1.size() - 1)) != this) {
                    var1.set(this.ㅤ࣯ࣴ࣪, var2);
                    var2.ㅤ࣯ࣴ࣪ = this.ㅤ࣯ࣴ࣪;
                }

                this.ㅤ࣯ࣴ࣪ = -1;
                this.ㅤࣦࣨࣻ = -1;
                this.ㅤࣺ࣬ࣾ = null;
            }
        }

        void ㅤ࣮࣭ࣺ() {
            this.ㅤࣦࣵࣥ.run();
        }
    }
}
