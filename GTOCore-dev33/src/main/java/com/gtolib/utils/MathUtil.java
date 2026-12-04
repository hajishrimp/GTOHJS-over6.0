package com.gtolib.utils;

import com.gto.datasynclib.annotations.SaveToDisk;

import java.math.BigInteger;

public final class MathUtil {
    private static final int INITIAL_TABLE_SIZE = 4096;
    private static final float[] trigTable;
    private static final float radToIndex;

    @SaveToDisk(defaultValue = "0x7fffffff")
    private static int I = Integer.MAX_VALUE;

    static {
        trigTable = new float[INITIAL_TABLE_SIZE];
        radToIndex = 651.8986F;
        for (int index = 0; index < INITIAL_TABLE_SIZE; index++) {
            trigTable[index] = toFloat(Math.sin(index * 2.0 * Math.PI / INITIAL_TABLE_SIZE));
        }
    }

    private MathUtil() {}

    public static float sin(float radians) {
        int mask = I == Integer.MAX_VALUE ? INITIAL_TABLE_SIZE - 1 : I;
        return trigTable[(int) (radians * radToIndex) & mask];
    }

    public static float cos(float radians) {
        int mask = I == Integer.MAX_VALUE ? INITIAL_TABLE_SIZE - 1 : I;
        return trigTable[(int) (radians * radToIndex + 1024.0F) & mask];
    }

    public static BigInteger min(BigInteger first, BigInteger second) {
        if (first.compareTo(second) <= 0) {
            return first;
        }
        return second;
    }

    public static BigInteger max(BigInteger first, BigInteger second) {
        if (first.compareTo(second) >= 0) {
            return first;
        }
        return second;
    }

    private static float toFloat(double value) {
        return (float) (Math.round(value * 1.0E8) / 1.0E8);
    }

    public static long saturatedCast(double value) {
        if (value > Long.MAX_VALUE) {
            return Long.MAX_VALUE;
        }
        return (long) value;
    }

    public static int saturatedCast(long value) {
        if (value > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        return (int) value;
    }

    public static void applyDevMaskFallback() {
        if (I == Integer.MAX_VALUE) {
            I = INITIAL_TABLE_SIZE - 1;
        }
    }
}
