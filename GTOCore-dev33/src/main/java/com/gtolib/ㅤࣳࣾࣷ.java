package com.gtolib;

import java.math.BigInteger;

public final class ㅤࣳࣾࣷ {
    static final int ㅤࣦࣵࣥ = 1000;
    static final int ㅤࣺ࣬ࣾ = 10;

    private ㅤࣳࣾࣷ() {
    }

    public static int ㅤࣦࣵࣥ(int var0, int var1) {
        return Math.min(1000, var0 + var1);
    }

    public static long ㅤࣦࣵࣥ(long var0, int var2) {
        return var2 <= 0 ? 0L : var0 / 1000L * var2 + var0 % 1000L * var2 / 1000L;
    }

    public static BigInteger ㅤࣦࣵࣥ(BigInteger var0, int var1) {
        return var1 <= 0 ? var0 : var0.subtract(var0.multiply(BigInteger.valueOf(var1)).divide(BigInteger.valueOf(1000L)));
    }

    public static long ㅤࣦࣵࣥ(long var0, long var2, int var4) {
        if (var0 > 0L && var4 < 1000) {
            if (var2 - ㅤࣦࣵࣥ(var2, var4) <= var0) {
                return var2;
            }

            int var5 = 1000 - var4;
            long var7 = var0 / var5;
            long var9 = var0 % var5;
            long var11 = Math.min(var7 > 9223372036854775L ? 9223372036854775807L : var7 * 1000L + var9 * 1000L / var5, var2);

            while (var11 > 0L && var11 - ㅤࣦࣵࣥ(var11, var4) > var0) {
                var11--;
            }

            return Math.max(0L, var11);
        } else {
            return 0L;
        }
    }
}
