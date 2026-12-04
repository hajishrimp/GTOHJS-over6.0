package com.gtolib.api.wireless.energy;

import java.math.BigInteger;

public final class U126 {
    public static final long ㅤࣦࣵࣥ = 9223372036854775807L;
    private static final BigInteger ㅤࣺ࣬ࣾ = BigInteger.valueOf(9223372036854775807L);
    private static final double ㅤ࣮࣭ࣺ = 9.223372036854776E18;

    private U126() {
    }

    public static BigInteger ㅤࣦࣵࣥ(long var0, long var2) {
        return var0 == 0L ? BigInteger.valueOf(var2) : BigInteger.valueOf(var0).shiftLeft(63).or(BigInteger.valueOf(var2));
    }

    public static long hi(BigInteger var0) {
        if (var0.signum() <= 0) {
            return 0L;
        } else {
            return var0.bitLength() > 126 ? 9223372036854775807L : var0.shiftRight(63).longValue();
        }
    }

    public static long lo(BigInteger var0) {
        if (var0.signum() <= 0) {
            return 0L;
        } else {
            return var0.bitLength() > 126 ? 9223372036854775807L : var0.and(ㅤࣺ࣬ࣾ).longValue();
        }
    }

    public static long ㅤࣺ࣬ࣾ(long var0, long var2) {
        return var0 != 0L ? 9223372036854775807L : var2;
    }

    public static int ㅤࣦࣵࣥ(long var0, long var2, long var4, long var6) {
        if (var0 != var4) {
            return var0 < var4 ? -1 : 1;
        } else {
            return Long.compare(var2, var6);
        }
    }

    public static long ㅤ࣮࣭ࣺ(long var0, long var2) {
        return Math.multiplyHigh(var0, var2) << 1 | var0 * var2 >>> 63;
    }

    public static long ㅤࣦࣨࣻ(long var0, long var2) {
        return var0 * var2 & 9223372036854775807L;
    }

    public static double ㅤ࣯ࣴ࣪(long var0, long var2) {
        return var0 * 9.223372036854776E18 + var2;
    }

    public static double ㅤࣺ࣬ࣾ(long var0, long var2, long var4, long var6) {
        long var8 = var2 - var6;
        long var10;
        return (var10 = var0 - var4 + (var8 >> 63)) < 0L ? 0.0 : ㅤ࣯ࣴ࣪(var10, var8 & 9223372036854775807L);
    }

    public static double ㅤ࣮࣭ࣺ(long var0, long var2, long var4, long var6) {
        return ㅤࣦࣵࣥ(var0, var2, var4, var6) >= 0 ? ㅤࣺ࣬ࣾ(var0, var2, var4, var6) : -ㅤࣺ࣬ࣾ(var4, var6, var0, var2);
    }

    public static long ㅤࣱࣳࣥ(long var0, long var2) {
        long var4 = Math.multiplyHigh(var0, var2);
        long var6 = var0 * var2;
        return var4 == 0L && var6 >= 0L ? var6 : 9223372036854775807L;
    }

    public static long ㅤࣥࣼࣷ(long var0, long var2) {
        long var4;
        return (var4 = var0 + var2) < 0L ? 9223372036854775807L : var4;
    }

    public static long ㅤࣦࣵࣥ(long var0, long var2, int var4) {
        if (var0 == 0L) {
            long var23 = var2 / var4;
            return var2 % var4 == 0L ? var23 : var23 + 1L;
        } else {
            long var5 = var0 >>> 1;
            long var7 = var0 << 63 | var2;
            long var9 = (var5 >>> 32) / var4;
            long var13;
            long var15 = (var13 = (var5 >>> 32) % var4 << 32 | var5 & 4294967295L) / var4;
            long var11;
            long var26;
            long var17 = (var26 = (var11 = var13 % var4) << 32 | var7 >>> 32) / var4;
            long var19 = (var13 = (var11 = var26 % var4) << 32 | var7 & 4294967295L) / var4;
            var11 = var13 % var4;
            if (var9 == 0L && var15 == 0L && var17 >>> 31 == 0L) {
                long var21 = var17 << 32 | var19;
                return var11 == 0L ? var21 : ㅤࣥࣼࣷ(var21, 1L);
            } else {
                return 9223372036854775807L;
            }
        }
    }

    public static long ㅤࣦࣵࣥ(long var0, long var2, long var4) {
        return var0 == 0L && var2 <= var4 ? var2 : var4;
    }
}
