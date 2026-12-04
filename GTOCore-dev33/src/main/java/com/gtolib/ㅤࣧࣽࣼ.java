package com.gtolib;

import it.unimi.dsi.fastutil.ints.IntArrayList;
import it.unimi.dsi.fastutil.ints.IntArrays;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import java.util.Arrays;

final class ㅤࣧࣽࣼ {
    static final int ㅤࣦࣵࣥ = 8;
    private static final int ㅤࣺ࣬ࣾ = 64;
    private final ㅤࣧࣽࣼ.ㅤ࣯ࣩࣥ ㅤ࣮࣭ࣺ;
    private final long[] ㅤࣦࣨࣻ;
    private final int[] ㅤ࣯ࣴ࣪;
    private final int[][] ㅤࣱࣳࣥ;
    private final int[] ㅤࣥࣼࣷ;
    private int ㅤࣹࣳࣷ;
    private final int[] ㅤࣲ࣯ࣣ;
    private final boolean[] ㅤࣲࣦࣻ;
    private final IntArrayList ㅤ࣭ࣤࣳ;
    private final IntArrayList ㅤࣰࣥࣳ = new IntArrayList();

    private ㅤࣧࣽࣼ(ㅤࣧࣽࣼ.ㅤ࣯ࣩࣥ var1) {
        int var2 = var1.ㅤࣦࣵࣥ();
        this.ㅤ࣮࣭ࣺ = var1;
        this.ㅤࣦࣨࣻ = new long[var1.arcFrom.length];
        this.ㅤ࣯ࣴ࣪ = ㅤࣺ࣬ࣾ(var1.arcTier);
        this.ㅤࣱࣳࣥ = new int[this.ㅤ࣯ࣴ࣪.length][];

        for (int var3 = 0; var3 < this.ㅤ࣯ࣴ࣪.length; var3++) {
            this.ㅤࣱࣳࣥ[var3] = ㅤࣦࣵࣥ(var1, this.ㅤ࣯ࣴ࣪[var3]);
        }

        this.ㅤࣥࣼࣷ = new int[var2];
        this.ㅤࣲ࣯ࣣ = new int[var2];
        this.ㅤࣲࣦࣻ = new boolean[var2];
        this.ㅤ࣭ࣤࣳ = new IntArrayList(var2);
    }

    static ㅤࣧࣽࣼ.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(ㅤࣧࣽࣼ.ㅤ࣯ࣩࣥ var0) {
        return new ㅤࣧࣽࣼ(var0).ㅤࣦࣵࣥ();
    }

    private ㅤࣧࣽࣼ.ㅤࣩࣸࣻ ㅤࣦࣵࣥ() {
        int var1;
        int[][] var2 = new int[var1 = this.ㅤ࣮࣭ࣺ.ㅤࣦࣵࣥ()][];
        int[][][] var3 = new int[var1][][];
        int[] var4 = new int[var1];
        ObjectArrayList var5 = new ObjectArrayList();
        IntArrayList var6 = new IntArrayList();

        for (int var7 = 0; var7 < var1; var7++) {
            var5.clear();
            var6.clear();

            for (int var8 = 0; var8 < var1; var8++) {
                if (var8 != var7
                    && this.ㅤ࣮࣭ࣺ.nodeTier[var8] >= 0
                    && this.ㅤ࣯ࣴ࣪.length > 0
                    && this.ㅤࣱࣳࣥ[this.ㅤ࣯ࣴ࣪.length - 1][var8] == this.ㅤࣱࣳࣥ[this.ㅤ࣯ࣴ࣪.length - 1][var7]) {
                    this.ㅤࣦࣵࣥ(var8, var7, var5, var6);
                }
            }

            int[] var16 = new int[var5.size()];
            int var9 = 0;

            while (var9 < var16.length) {
                var16[var9] = var9++;
            }

            IntArrays.quickSort(var16, (var2x, var3x) -> {
                int var4x = ((int[])var5.get(var2x)).length;
                int var5x = ((int[])var5.get(var3x)).length;
                return var4x != var5x ? Integer.compare(var4x, var5x) : Long.compare(this.ㅤࣦࣵࣥ((int[])var5.get(var3x)), this.ㅤࣦࣵࣥ((int[])var5.get(var2x)));
            });
            var2[var7] = new int[var16.length];
            var3[var7] = new int[var16.length][];
            var9 = this.ㅤ࣮࣭ࣺ.nodeTier[var7];

            for (int var10 = 0; var10 < var16.length; var10++) {
                int[] var11 = (int[])var5.get(var16[var10]);
                int var12 = var6.getInt(var16[var10]);
                var2[var7][var10] = var12;
                var3[var7][var10] = var11;
                var12 = this.ㅤ࣮࣭ࣺ.nodeTier[var12];

                for (int var15 : var11) {
                    var12 = Math.min(var12, this.ㅤ࣮࣭ࣺ.arcTier[var15]);
                }

                var9 = Math.max(var9, var12);
            }

            var4[var7] = var9;
        }

        return new ㅤࣧࣽࣼ.ㅤࣩࣸࣻ(var2, var3, var4);
    }

    private long ㅤࣦࣵࣥ(int[] var1) {
        long var2 = 9223372036854775807L;

        for (int var6 : var1) {
            var2 = Math.min(var2, this.ㅤ࣮࣭ࣺ.arcBudget[var6]);
        }

        return var2;
    }

    private void ㅤࣦࣵࣥ(int var1, int var2, ObjectArrayList<int[]> var3, IntArrayList var4) {
        int var5 = var3.size();
        int var6 = 0;
        int var7 = 0;
        int var8 = this.ㅤ࣮࣭ࣺ.nodeTier[var1];

        for (int var9 = 0; var9 < this.ㅤ࣯ࣴ࣪.length && var6 < 64 && var7 < 8; var9++) {
            int var10;
            if (((var10 = this.ㅤ࣯ࣴ࣪[var9]) <= var8 || var9 + 1 >= this.ㅤ࣯ࣴ࣪.length || this.ㅤ࣯ࣴ࣪[var9 + 1] < var8)
                && this.ㅤࣱࣳࣥ[var9][var1] == this.ㅤࣱࣳࣥ[var9][var2]) {
                this.ㅤࣺ࣬ࣾ();
                int var11 = var6;

                while (var6 < 64 && this.ㅤࣦࣵࣥ(var1, var2, var10)) {
                    var6++;
                }

                int[] var12;
                if (var6 != var11) {
                    while (var7 < 8 && (var12 = this.ㅤࣺ࣬ࣾ(var1, var2, var10)) != null) {
                        if (!ㅤࣦࣵࣥ(var3, var5, var12)) {
                            var7++;
                            var3.add(var12);
                            var4.add(var1);
                        }
                    }
                }
            }
        }
    }

    private void ㅤࣺ࣬ࣾ() {
        int var1 = 0;

        for (int var2 = this.ㅤࣰࣥࣳ.size(); var1 < var2; var1++) {
            this.ㅤࣦࣨࣻ[this.ㅤࣰࣥࣳ.getInt(var1)] = 0L;
        }

        this.ㅤࣰࣥࣳ.clear();
    }

    private long ㅤࣦࣵࣥ(int var1) {
        return this.ㅤ࣮࣭ࣺ.arcBudget[var1] - this.ㅤࣦࣨࣻ[var1];
    }

    private static boolean ㅤࣦࣵࣥ(ObjectArrayList<int[]> var0, int var1, int[] var2) {
        int var3 = var0.size();

        while (var1 < var3) {
            if (Arrays.equals((int[])var0.get(var1), var2)) {
                return true;
            }

            var1++;
        }

        return false;
    }

    private boolean ㅤࣦࣵࣥ(int var1, int var2, int var3) {
        this.ㅤ࣭ࣤࣳ.clear();
        this.ㅤ࣭ࣤࣳ.add(var1);
        int var4 = ++this.ㅤࣹࣳࣷ;
        this.ㅤࣥࣼࣷ[var1] = var4;
        boolean var5 = false;

        for (int var6 = 0; var6 < this.ㅤ࣭ࣤࣳ.size() && !var5; var6++) {
            int var7 = this.ㅤ࣭ࣤࣳ.getInt(var6);
            int[] var8;
            int var9 = (var8 = this.ㅤ࣮࣭ࣺ.out[var7]).length;

            for (int var10 = 0; var10 < var9; var10++) {
                int var11 = var8[var10];
                int var12 = this.ㅤ࣮࣭ࣺ.arcTo[var11];
                if (this.ㅤࣥࣼࣷ[var12] != var4 && this.ㅤ࣮࣭ࣺ.arcTier[var11] >= var3 && this.ㅤࣦࣵࣥ(var11) > 0L) {
                    this.ㅤࣥࣼࣷ[var12] = var4;
                    this.ㅤࣲ࣯ࣣ[var12] = var11;
                    this.ㅤࣲࣦࣻ[var12] = false;
                    if (var12 == var2) {
                        var5 = true;
                    }

                    this.ㅤ࣭ࣤࣳ.add(var12);
                }
            }

            var9 = (var8 = this.ㅤ࣮࣭ࣺ.in[var7]).length;

            for (int var20 = 0; var20 < var9; var20++) {
                int var21 = var8[var20];
                int var22 = this.ㅤ࣮࣭ࣺ.arcFrom[var21];
                if (this.ㅤࣥࣼࣷ[var22] != var4 && this.ㅤࣦࣨࣻ[var21] > 0L) {
                    this.ㅤࣥࣼࣷ[var22] = var4;
                    this.ㅤࣲ࣯ࣣ[var22] = var21;
                    this.ㅤࣲࣦࣻ[var22] = true;
                    this.ㅤ࣭ࣤࣳ.add(var22);
                }
            }
        }

        if (!var5) {
            return false;
        }

        long var13 = 9223372036854775807L;
        int var15 = var2;

        while (var15 != var1) {
            int var18 = this.ㅤࣲ࣯ࣣ[var15];
            var13 = Math.min(var13, this.ㅤࣲࣦࣻ[var15] ? this.ㅤࣦࣨࣻ[var18] : this.ㅤࣦࣵࣥ(var18));
            var15 = this.ㅤࣲࣦࣻ[var15] ? this.ㅤ࣮࣭ࣺ.arcTo[var18] : this.ㅤ࣮࣭ࣺ.arcFrom[var18];
        }

        var15 = var2;

        while (var15 != var1) {
            int var19 = this.ㅤࣲ࣯ࣣ[var15];
            if (this.ㅤࣦࣨࣻ[var19] == 0L) {
                this.ㅤࣰࣥࣳ.add(var19);
            }

            this.ㅤࣦࣨࣻ[var19] = this.ㅤࣦࣨࣻ[var19] + (this.ㅤࣲࣦࣻ[var15] ? -var13 : var13);
            var15 = this.ㅤࣲࣦࣻ[var15] ? this.ㅤ࣮࣭ࣺ.arcTo[var19] : this.ㅤ࣮࣭ࣺ.arcFrom[var19];
        }

        return true;
    }

    private int[] ㅤࣺ࣬ࣾ(int var1, int var2, int var3) {
        int var4 = ++this.ㅤࣹࣳࣷ;
        this.ㅤ࣭ࣤࣳ.clear();
        this.ㅤ࣭ࣤࣳ.add(var1);
        this.ㅤࣥࣼࣷ[var1] = var4;

        for (int var5 = 0; var5 < this.ㅤ࣭ࣤࣳ.size() && this.ㅤࣥࣼࣷ[var2] != var4; var5++) {
            int[] var6;
            int var7 = (var6 = this.ㅤ࣮࣭ࣺ.out[this.ㅤ࣭ࣤࣳ.getInt(var5)]).length;

            for (int var8 = 0; var8 < var7; var8++) {
                int var9 = var6[var8];
                int var10 = this.ㅤ࣮࣭ࣺ.arcTo[var9];
                if (this.ㅤࣥࣼࣷ[var10] != var4 && this.ㅤ࣮࣭ࣺ.arcTier[var9] >= var3 && this.ㅤࣦࣨࣻ[var9] > 0L) {
                    this.ㅤࣥࣼࣷ[var10] = var4;
                    this.ㅤࣲ࣯ࣣ[var10] = var9;
                    this.ㅤ࣭ࣤࣳ.add(var10);
                }
            }
        }

        if (this.ㅤࣥࣼࣷ[var2] != var4) {
            return null;
        }

        int var11 = 0;
        long var12 = 9223372036854775807L;

        for (int var13 = var2; var13 != var1; var13 = this.ㅤ࣮࣭ࣺ.arcFrom[this.ㅤࣲ࣯ࣣ[var13]]) {
            var11++;
            var12 = Math.min(var12, this.ㅤࣦࣨࣻ[this.ㅤࣲ࣯ࣣ[var13]]);
        }

        int[] var14 = new int[var11];

        for (int var15 = var2; var15 != var1; var15 = this.ㅤ࣮࣭ࣺ.arcFrom[this.ㅤࣲ࣯ࣣ[var15]]) {
            var14[--var11] = this.ㅤࣲ࣯ࣣ[var15];
            this.ㅤࣦࣨࣻ[this.ㅤࣲ࣯ࣣ[var15]] = this.ㅤࣦࣨࣻ[this.ㅤࣲ࣯ࣣ[var15]] - var12;
        }

        return var14;
    }

    private static int[] ㅤࣺ࣬ࣾ(int[] var0) {
        boolean[] var1 = new boolean[15];
        int var2 = 0;

        for (int var5 : var0) {
            if (!var1[var5]) {
                var1[var5] = true;
                var2++;
            }
        }

        var0 = new int[var2];
        int var7 = 14;
        int var8 = 0;

        while (var7 >= 0) {
            if (var1[var7]) {
                var0[var8++] = var7;
            }

            var7--;
        }

        return var0;
    }

    private static int[] ㅤࣦࣵࣥ(ㅤࣧࣽࣼ.ㅤ࣯ࣩࣥ var0, int var1) {
        int var2;
        int[] var3 = new int[var2 = var0.ㅤࣦࣵࣥ()];
        int var4 = 0;

        while (var4 < var2) {
            var3[var4] = var4++;
        }

        for (int var7 = 0; var7 < var0.arcFrom.length; var7++) {
            if (var0.arcTier[var7] >= var1) {
                int var5 = ㅤࣦࣵࣥ(var3, var0.arcFrom[var7]);
                int var6 = ㅤࣦࣵࣥ(var3, var0.arcTo[var7]);
                if (var5 != var6) {
                    var3[var5] = var6;
                }
            }
        }

        for (int var8 = 0; var8 < var2; var8++) {
            var3[var8] = ㅤࣦࣵࣥ(var3, var8);
        }

        return var3;
    }

    private static int ㅤࣦࣵࣥ(int[] var0, int var1) {
        while (var0[var1] != var1) {
            var0[var1] = var0[var0[var1]];
            var1 = var0[var1];
        }

        return var1;
    }

    record ㅤ࣯ࣩࣥ(int[] nodeTier, int[] arcFrom, int[] arcTo, int[] arcTier, long[] arcBudget, int[][] out, int[][] in) {
        ㅤ࣯ࣩࣥ(int[] nodeTier, int[] arcFrom, int[] arcTo, int[] arcTier, long[] arcBudget, int[][] out, int[][] in) {
            this.nodeTier = nodeTier;
            this.arcFrom = arcFrom;
            this.arcTo = arcTo;
            this.arcTier = arcTier;
            this.arcBudget = arcBudget;
            this.out = out;
            this.in = in;
        }

        int ㅤࣦࣵࣥ() {
            return this.nodeTier.length;
        }
    }

    record ㅤࣩࣸࣻ(int[][] sources, int[][][] paths, int[] reach) {
        ㅤࣩࣸࣻ(int[][] sources, int[][][] paths, int[] reach) {
            this.sources = sources;
            this.paths = paths;
            this.reach = reach;
        }
    }
}
