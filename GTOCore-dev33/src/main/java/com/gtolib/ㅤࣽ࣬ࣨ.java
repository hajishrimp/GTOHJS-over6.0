package com.gtolib;

import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import it.unimi.dsi.fastutil.objects.ObjectList;
import it.unimi.dsi.fastutil.objects.ObjectLists;

public final class ㅤࣽ࣬ࣨ {
    private static final double ㅤ࣭ࣤࣳ = 1.0E-6;
    private static final int ㅤࣰࣥࣳ = 96;
    private static final double ㅤ࣭ࣩࣶ = Math.sqrt(2.0);
    private static final double ㅤࣹࣦ࣪ = 0.3;
    private static final double ㅤࣲࣶࣥ = 0.72;
    private static final double ㅤࣩࣴࣻ = 0.22;
    private static final double[] ㅤ࣮ࣽࣨ = new double[8];
    private static final double[] ㅤࣹ࣪ࣵ = new double[8];
    private static final double[] ㅤ࣫ࣼࣴ = new double[5];
    private static final double[] ㅤࣱࣾࣧ = new double[5];
    private static final double ㅤࣰࣶࣷ;
    private static final double ㅤࣩ࣭ࣨ;
    private static final double[] ㅤ࣬ࣾࣨ = new double[6];
    private static final double[] ㅤࣲ࣮ࣤ = new double[6];
    private static final double ㅤࣶࣵࣤ;
    private static final double ㅤࣲࣦࣵ = 1.14;
    private static final double ㅤࣶࣾࣷ = 1.118;
    private static final double ㅤ࣬ࣻࣤ = 0.118;
    private static final byte ㅤࣶࣻࣧ = 0;
    private static final byte ㅤࣳࣥࣸ = 1;
    private static final byte ㅤࣺ࣪ࣼ = 2;
    private static final byte ㅤࣶࣹࣳ = 3;
    private static final byte ㅤ࣯࣫ࣼ = 4;
    private static final byte ㅤࣣࣻ࣬ = 5;
    private static final byte ㅤࣩࣨࣴ = 6;
    private static final byte ㅤ࣮࣮ࣷ = 7;
    private static final byte ㅤࣲࣹ࣬ = 8;
    private static final byte ㅤࣾࣼࣼ = 9;
    private static final ObjectArrayList<ㅤࣽ࣬ࣨ> ㅤ࣮ࣩࣳ;
    private static final ObjectList<ㅤࣽ࣬ࣨ> ㅤࣥࣨࣻ = ObjectLists.unmodifiable(ㅤ࣮ࣩࣳ = new ObjectArrayList());
    public static final ㅤࣽ࣬ࣨ ㅤࣦࣵࣥ;
    public static final ㅤࣽ࣬ࣨ ㅤࣺ࣬ࣾ;
    public static final ㅤࣽ࣬ࣨ ㅤ࣮࣭ࣺ;
    public static final ㅤࣽ࣬ࣨ ㅤࣦࣨࣻ;
    public static final ㅤࣽ࣬ࣨ ㅤ࣯ࣴ࣪;
    public static final ㅤࣽ࣬ࣨ ㅤࣱࣳࣥ;
    public static final ㅤࣽ࣬ࣨ ㅤࣥࣼࣷ;
    public static final ㅤࣽ࣬ࣨ ㅤࣹࣳࣷ;
    public static final ㅤࣽ࣬ࣨ ㅤࣲ࣯ࣣ;
    public static final ㅤࣽ࣬ࣨ ㅤࣲࣦࣻ;
    private final String ㅤ࣯ࣸࣨ;
    private final byte ㅤࣼࣨࣽ;
    private final int ㅤࣣࣸࣴ;
    private double ㅤࣦࣻࣧ = 0.0 / 0.0;

    private ㅤࣽ࣬ࣨ(String var1, byte var2) {
        this.ㅤ࣯ࣸࣨ = var1;
        this.ㅤࣼࣨࣽ = var2;
        this.ㅤࣣࣸࣴ = ㅤ࣮ࣩࣳ.size();
        ㅤ࣮ࣩࣳ.add(this);
    }

    private static void ㅤࣦࣵࣥ(double[] var0, double[] var1) {
        int var2 = var0.length;

        for (int var3 = 0; var3 < var2; var3++) {
            double var4 = -1.5707963267948966 + 6.283185307179586 * (var3 + 0.5) / var2;
            var0[var3] = Math.cos(var4);
            var1[var3] = Math.sin(var4);
        }
    }

    public static ObjectList<ㅤࣽ࣬ࣨ> ㅤࣦࣵࣥ() {
        return ㅤࣥࣨࣻ;
    }

    public String ㅤࣺ࣬ࣾ() {
        return this.ㅤ࣯ࣸࣨ;
    }

    public int ㅤ࣮࣭ࣺ() {
        return this.ㅤࣣࣸࣴ;
    }

    public double ㅤࣦࣨࣻ() {
        double var1 = this.ㅤࣦࣻࣧ;
        if (Double.isNaN(this.ㅤࣦࣻࣧ)) {
            double var3 = 0.0;
            int var8 = 0;

            for (int var2 = 0; var2 < 96; var2++) {
                double var6 = (var2 + 0.5) * 2.0 / 96.0 - 1.0;

                for (int var5 = 0; var5 < 96; var5++) {
                    if (this.ㅤࣦࣵࣥ((var5 + 0.5) * 2.0 / 96.0 - 1.0, var6)) {
                        var3 += var6;
                        var8++;
                    }
                }
            }

            var1 = var8 != 0 && this.ㅤ࣯ࣴ࣪() ? var3 / var8 : 0.0;
            this.ㅤࣦࣻࣧ = var1;
        }

        return var1;
    }

    public boolean ㅤ࣯ࣴ࣪() {
        return this.ㅤࣼࣨࣽ != 9;
    }

    public boolean ㅤࣦࣵࣥ(double var1, double var3) {
        switch (this.ㅤࣼࣨࣽ) {
            case 0:
                if (var1 * var1 + var3 * var3 <= 1.000001) {
                    return true;
                }

                return false;
            case 1:
            default:
                if (Math.abs(var1) <= 1.000001 && Math.abs(var3) <= 1.000001) {
                    return true;
                }

                return false;
            case 2:
                return ㅤࣺ࣬ࣾ(var1, var3);
            case 3:
                if (Math.abs(var1) + Math.abs(var3) <= 1.000001) {
                    return true;
                }

                return false;
            case 4:
                return ㅤࣦࣵࣥ(ㅤ࣫ࣼࣴ, ㅤࣱࣾࣧ, ㅤࣰࣶࣷ, var1, var3 - ㅤࣩ࣭ࣨ);
            case 5:
                return ㅤࣦࣵࣥ(ㅤ࣬ࣾࣨ, ㅤࣲ࣮ࣤ, ㅤࣶࣵࣤ, var1, var3);
            case 6:
                if (Math.abs(var1) <= 1.000001 && Math.abs(var3) <= 1.000001 && Math.abs(var1) + Math.abs(var3) <= ㅤ࣭ࣩࣶ + 1.0E-6) {
                    return true;
                }

                return false;
            case 7:
                return ㅤ࣮࣭ࣺ(var1, var3);
            case 8:
                return ㅤࣦࣨࣻ(var1, var3);
        }
    }

    private static boolean ㅤࣺ࣬ࣾ(double var0, double var2) {
        double var4 = Math.abs(var0);
        double var6 = Math.abs(var2);
        if (!(var4 > 1.000001) && !(var6 > 1.000001)) {
            double var8 = Math.max(var4 - 0.7, 0.0);
            double var10 = Math.max(var6 - 0.7, 0.0);
            return var8 * var8 + var10 * var10 <= 0.090001;
        } else {
            return false;
        }
    }

    private static boolean ㅤࣦࣵࣥ(double[] var0, double[] var1, double var2, double var4, double var6) {
        for (int var8 = 0; var8 < var0.length; var8++) {
            if (var4 * var0[var8] + var6 * var1[var8] > var2 + 1.0E-6) {
                return false;
            }
        }

        return true;
    }

    private static boolean ㅤ࣮࣭ࣺ(double var0, double var2) {
        double var4 = var0 * 1.14;
        double var6 = -var2 * 1.118 + 0.118;
        double var8;
        double var10000 = var8 = var4 * var4 + var6 * var6 - 1.0;
        return var10000 * var10000 * var8 - var4 * var4 * var6 * var6 * var6 <= 1.0E-6;
    }

    private static boolean ㅤࣦࣨࣻ(double var0, double var2) {
        double var4;
        if ((var4 = var0 * var0 + var2 * var2) <= 0.518401) {
            return true;
        }

        if (var4 > 1.000001) {
            return false;
        }

        for (int var10 = 0; var10 < 8; var10++) {
            if (!(var0 * ㅤ࣮ࣽࣨ[var10] + var2 * ㅤࣹ࣪ࣵ[var10] <= 0.0) && Math.abs(-var0 * ㅤࣹ࣪ࣵ[var10] + var2 * ㅤ࣮ࣽࣨ[var10]) <= 0.220001) {
                return true;
            }
        }

        return false;
    }

    @Override
    public String toString() {
        return this.ㅤ࣯ࣸࣨ;
    }

    static {
        for (int var0 = 0; var0 < 8; var0++) {
            double var1 = 0.7853981633974483 * var0;
            ㅤ࣮ࣽࣨ[var0] = Math.cos(var1);
            ㅤࣹ࣪ࣵ[var0] = Math.sin(var1);
        }

        double var3;
        ㅤࣰࣶࣷ = (var3 = 2.0 / (2.0 * Math.sin(Math.toRadians(72.0)))) * Math.cos(0.6283185307179586);
        ㅤࣩ࣭ࣨ = var3 * (1.0 - Math.cos(0.6283185307179586)) / 2.0;
        ㅤࣦࣵࣥ(ㅤ࣫ࣼࣴ, ㅤࣱࣾࣧ);
        ㅤࣶࣵࣤ = Math.cos(0.5235987755982988);
        ㅤࣦࣵࣥ(ㅤ࣬ࣾࣨ, ㅤࣲ࣮ࣤ);
        ㅤࣦࣵࣥ = new ㅤࣽ࣬ࣨ("circle", (byte)0);
        ㅤࣺ࣬ࣾ = new ㅤࣽ࣬ࣨ("square", (byte)1);
        ㅤ࣮࣭ࣺ = new ㅤࣽ࣬ࣨ("rsquare", (byte)2);
        ㅤࣦࣨࣻ = new ㅤࣽ࣬ࣨ("diamond", (byte)3);
        ㅤ࣯ࣴ࣪ = new ㅤࣽ࣬ࣨ("pentagon", (byte)4);
        ㅤࣱࣳࣥ = new ㅤࣽ࣬ࣨ("hexagon", (byte)5);
        ㅤࣥࣼࣷ = new ㅤࣽ࣬ࣨ("octagon", (byte)6);
        ㅤࣹࣳࣷ = new ㅤࣽ࣬ࣨ("heart", (byte)7);
        ㅤࣲ࣯ࣣ = new ㅤࣽ࣬ࣨ("gear", (byte)8);
        ㅤࣲࣦࣻ = new ㅤࣽ࣬ࣨ("none", (byte)9);
    }
}
