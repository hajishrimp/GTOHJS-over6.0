package com.gtolib;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

public final class ㅤࣲ࣮࣫ {
    public static final int ㅤࣦࣵࣥ = 64;
    private static final char[] ㅤࣺ࣬ࣾ = "0123456789abcdef".toCharArray();

    private ㅤࣲ࣮࣫() {
    }

    public static boolean ㅤࣦࣵࣥ(String var0) {
        if (var0.length() != 64) {
            return false;
        }

        for (int var1 = 0; var1 < 64; var1++) {
            char var2;
            if (((var2 = var0.charAt(var1)) < '0' || var2 > '9') && (var2 < 'a' || var2 > 'f')) {
                return false;
            }
        }

        return true;
    }

    public static String ㅤࣦࣵࣥ(byte[] var0) {
        try {
            byte[] var4;
            char[] var1 = new char[(var4 = MessageDigest.getInstance("SHA-256").digest(var0)).length << 1];

            for (int var2 = 0; var2 < var4.length; var2++) {
                var1[var2 << 1] = ㅤࣺ࣬ࣾ[var4[var2] >> 4 & 15];
                var1[(var2 << 1) + 1] = ㅤࣺ࣬ࣾ[var4[var2] & 15];
            }

            return new String(var1);
        } catch (NoSuchAlgorithmException var3) {
            throw new IllegalStateException(var3);
        }
    }

    public static boolean ㅤࣦࣵࣥ(String var0, byte[] var1) {
        return ㅤࣦࣵࣥ(var0) && var0.equals(ㅤࣦࣵࣥ(var1));
    }
}
