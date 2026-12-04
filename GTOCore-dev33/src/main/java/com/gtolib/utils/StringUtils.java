package com.gtolib.utils;

import java.util.regex.Pattern;
import net.minecraft.ChatFormatting;

public final class StringUtils {
    public static final String ㅤࣦࣵࣥ = "";
    private static final String[] ㅤࣺ࣬ࣾ = new String[]{"\u96f6", "\u4e00", "\u4e8c", "\u4e09", "\u56db", "\u4e94", "\u516d", "\u4e03", "\u516b", "\u4e5d"};

    private StringUtils() {
    }

    public static String ㅤࣦࣵࣥ(int var0) {
        if (var0 >= 0 && var0 <= 9) {
            return ㅤࣺ࣬ࣾ[var0];
        } else {
            throw new IllegalArgumentException("Number must be between 0 and 9");
        }
    }

    public static String[] decompose(String var0) {
        return ㅤࣺ࣬ࣾ(':', var0);
    }

    private static String[] ㅤࣺ࣬ࣾ(char var0, String var1) {
        String[] var2 = new String[]{var1, ""};
        if ((var0 = var1.indexOf(var0)) >= 0) {
            var2[1] = var1.substring(var0 + 1);
            if (var0 > 0) {
                var2[0] = var1.substring(0, var0);
            }
        }

        return var2;
    }

    public static String[] ㅤࣦࣵࣥ(char var0, String var1) {
        String[] var2 = new String[]{var1, ""};
        if ((var0 = var1.lastIndexOf(var0)) >= 0) {
            var2[1] = var1.substring(var0 + 1);
            var2[0] = var1.substring(0, var0);
        }

        return var2;
    }

    public static boolean containsWithWildcard(String[] var0, String var1) {
        int var2 = var0.length;

        for (int var3 = 0; var3 < var2; var3++) {
            String var4;
            if (Pattern.matches(var4 = var0[var3], var1)) {
                return true;
            }
        }

        return false;
    }

    public static String full_color(String var0) {
        return ㅤࣦࣵࣥ(
            var0,
            new ChatFormatting[]{
                ChatFormatting.RED,
                ChatFormatting.GOLD,
                ChatFormatting.YELLOW,
                ChatFormatting.GREEN,
                ChatFormatting.AQUA,
                ChatFormatting.BLUE,
                ChatFormatting.LIGHT_PURPLE
            },
            80.0
        );
    }

    public static String dark_purplish_red(String var0) {
        return ㅤࣦࣵࣥ(var0, new ChatFormatting[]{ChatFormatting.DARK_PURPLE, ChatFormatting.DARK_RED}, 160.0);
    }

    public static String white_blue(String var0) {
        return ㅤࣦࣵࣥ(
            var0,
            new ChatFormatting[]{
                ChatFormatting.BLUE,
                ChatFormatting.BLUE,
                ChatFormatting.BLUE,
                ChatFormatting.BLUE,
                ChatFormatting.WHITE,
                ChatFormatting.BLUE,
                ChatFormatting.WHITE,
                ChatFormatting.WHITE,
                ChatFormatting.BLUE,
                ChatFormatting.WHITE,
                ChatFormatting.WHITE,
                ChatFormatting.BLUE,
                ChatFormatting.RED,
                ChatFormatting.WHITE
            },
            80.0
        );
    }

    public static String purplish_red(String var0) {
        return ㅤࣦࣵࣥ(var0, new ChatFormatting[]{ChatFormatting.LIGHT_PURPLE, ChatFormatting.DARK_PURPLE}, 160.0);
    }

    public static String golden(String var0) {
        return ㅤࣦࣵࣥ(var0, new ChatFormatting[]{ChatFormatting.YELLOW, ChatFormatting.GOLD}, 160.0);
    }

    public static String dark_green(String var0) {
        return ㅤࣦࣵࣥ(var0, new ChatFormatting[]{ChatFormatting.GREEN, ChatFormatting.DARK_GREEN}, 160.0);
    }

    private static String ㅤࣦࣵࣥ(String var0, ChatFormatting[] var1, double var2) {
        StringBuilder var4 = new StringBuilder(var0.length() * 3);
        if (var2 <= 0.0) {
            var2 = 0.001;
        }

        int var6 = (int)Math.floor((System.currentTimeMillis() & 16383L) / var2) % var1.length;

        for (int var3 = 0; var3 < var0.length(); var3++) {
            char var5 = var0.charAt(var3);
            var4.append(var1[(var1.length + var3 - var6) % var1.length].toString());
            var4.append(var5);
        }

        return var4.toString();
    }
}
