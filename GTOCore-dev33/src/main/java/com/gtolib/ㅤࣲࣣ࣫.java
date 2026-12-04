package com.gtolib;

import java.util.Arrays;
import net.minecraft.ChatFormatting;

public final class ㅤࣲࣣ࣫ {
    public static final int ㅤࣦࣵࣥ = 4;
    public static final int ㅤࣺ࣬ࣾ = 64;
    public static final int ㅤ࣮࣭ࣺ = 16;
    public static final char ㅤࣦࣨࣻ = '.';
    public static final int ㅤ࣯ࣴ࣪ = 4104;
    private static final int[] ㅤࣱࣳࣥ = ㅤࣦࣵࣥ();

    private ㅤࣲࣣ࣫() {
    }

    private static int[] ㅤࣦࣵࣥ() {
        int[] var0 = new int[16];
        ChatFormatting[] var1 = ChatFormatting.values();

        for (int var2 = 0; var2 < 16; var2++) {
            Integer var3 = var1[var2].getColor();
            var0[var2] = var3 == null ? 0 : var3;
        }

        return var0;
    }

    public static int ㅤࣦࣵࣥ(int var0) {
        return Math.max(1, Math.min(64, var0 << 2));
    }

    public static int ㅤࣦࣵࣥ(String var0) {
        int var1 = var0.indexOf(44);
        int var2 = var0.indexOf(59);
        return var1 > 0 && var2 > var1 ? ㅤࣺ࣬ࣾ(var0, 0, var1) : -1;
    }

    public static int ㅤࣺ࣬ࣾ(String var0) {
        int var1 = var0.indexOf(44);
        int var2 = var0.indexOf(59);
        return var1 > 0 && var2 > var1 ? ㅤࣺ࣬ࣾ(var0, var1 + 1, var2) : -1;
    }

    private static int ㅤࣺ࣬ࣾ(String var0, int var1, int var2) {
        if (var2 - var1 > 0 && var2 - var1 <= 2) {
            int var3 = 0;

            while (var1 < var2) {
                char var4;
                if ((var4 = var0.charAt(var1)) < '0' || var4 > '9') {
                    return -1;
                }

                var3 = var3 * 10 + var4 - 48;
                var1++;
            }

            return var3;
        } else {
            return -1;
        }
    }

    public static boolean ㅤ࣮࣭ࣺ(String var0) {
        if (var0.isEmpty()) {
            return true;
        }

        if (var0.length() > 4104) {
            return false;
        }

        int var1 = ㅤࣦࣵࣥ(var0);
        int var2 = ㅤࣺ࣬ࣾ(var0);
        if (var1 > 0 && var2 > 0 && var1 <= 64 && var2 <= 64) {
            int var3 = var0.indexOf(59) + 1;
            if (var0.length() - var3 != var1 * var2) {
                return false;
            }

            for (int var4 = var3; var4 < var0.length(); var4++) {
                if (ㅤࣦࣵࣥ(var0.charAt(var4)) < -1) {
                    return false;
                }
            }

            return true;
        } else {
            return false;
        }
    }

    public static int ㅤࣦࣵࣥ(char var0) {
        if (var0 == '.') {
            return -1;
        }

        int var1;
        return (var1 = Character.digit(var0, 16)) >= 0 && !Character.isUpperCase(var0) ? var1 : -2;
    }

    public static char ㅤࣺ࣬ࣾ(int var0) {
        return var0 >= 0 && var0 < 16 ? Character.forDigit(var0, 16) : '.';
    }

    public static int ㅤࣺ࣬ࣾ(char var0) {
        int var1;
        return (var1 = ㅤࣦࣵࣥ(var0)) < 0 ? 0 : 0xFF000000 | ㅤࣱࣳࣥ[var1];
    }

    public static int ㅤ࣮࣭ࣺ(int var0) {
        return ㅤࣱࣳࣥ[Math.floorMod(var0, 16)];
    }

    public static char[] ㅤࣦࣵࣥ(String var0, int var1, int var2) {
        char[] var3;
        Arrays.fill(var3 = new char[var1 * var2], '.');
        if (!var0.isEmpty() && ㅤ࣮࣭ࣺ(var0)) {
            int var4 = ㅤࣦࣵࣥ(var0);
            int var5 = ㅤࣺ࣬ࣾ(var0);
            int var6 = var0.indexOf(59) + 1;

            for (int var7 = 0; var7 < var2; var7++) {
                int var8 = var7 * var5 / var2;

                for (int var9 = 0; var9 < var1; var9++) {
                    var3[var7 * var1 + var9] = var0.charAt(var6 + var8 * var4 + var9 * var4 / var1);
                }
            }

            return var3;
        } else {
            return var3;
        }
    }

    public static String ㅤࣦࣵࣥ(int var0, int var1, char[] var2) {
        boolean var3 = true;
        char[] var4 = var2;
        int var5 = var2.length;

        for (int var6 = 0; var6 < var5; var6++) {
            char var7;
            if ((var7 = var4[var6]) != '.') {
                var3 = false;
                break;
            }
        }

        return var3 ? "" : var0 + "," + var1 + ";" + new String(var2);
    }
}
