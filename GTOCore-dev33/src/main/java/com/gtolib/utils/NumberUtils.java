package com.gtolib.utils;

import appeng.api.stacks.AEKeyType;
import com.gregtechceu.gtceu.api.GTValues;
import com.gregtechceu.gtceu.utils.FormattingUtil;
import java.io.Serializable;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;

public final class NumberUtils {
    private static final DecimalFormat ㅤࣦࣵࣥ = new DecimalFormat("#.##", DecimalFormatSymbols.getInstance(Locale.ROOT));
    private static final DecimalFormat ㅤࣺ࣬ࣾ = new DecimalFormat("#,##0.#", DecimalFormatSymbols.getInstance(Locale.ROOT));
    private static final DecimalFormat ㅤ࣮࣭ࣺ = new DecimalFormat("#,##0.###", DecimalFormatSymbols.getInstance(Locale.ROOT));

    private NumberUtils() {
    }

    public static String formatDouble(double var0) {
        if (var0 < 1000.0) {
            return ㅤࣦࣵࣥ.format(var0);
        } else if (var0 < 1000000.0) {
            return ㅤࣦࣵࣥ.format(var0 / 1000.0) + "K";
        } else if (var0 < 1.0E9) {
            return ㅤࣦࣵࣥ.format(var0 / 1000000.0) + "M";
        } else if (var0 < 1.0E12) {
            return ㅤࣦࣵࣥ.format(var0 / 1.0E9) + "G";
        } else if (var0 < 1.0E15) {
            return ㅤࣦࣵࣥ.format(var0 / 1.0E12) + "T";
        } else if (var0 < 1.0E18) {
            return ㅤࣦࣵࣥ.format(var0 / 1.0E15) + "P";
        } else if (var0 < 1.0E21) {
            return ㅤࣦࣵࣥ.format(var0 / 1.0E18) + "E";
        } else if (var0 < 1.0E24) {
            return ㅤࣦࣵࣥ.format(var0 / 1.0E21) + "Z";
        } else if (var0 < 1.0E27) {
            return ㅤࣦࣵࣥ.format(var0 / 1.0E24) + "Y";
        } else if (var0 < 1.0E30) {
            return ㅤࣦࣵࣥ.format(var0 / 1.0E27) + "R";
        } else {
            return var0 < 1.0E33 ? ㅤࣦࣵࣥ.format(var0 / 1.0E30) + "Q" : "Infinity";
        }
    }

    public static String formatLong(long var0) {
        if (var0 < 1000L) {
            return ㅤࣦࣵࣥ.format(var0);
        } else if (var0 < 1000000L) {
            return ㅤࣦࣵࣥ.format(var0 / 1000.0) + "K";
        } else if (var0 < 1000000000L) {
            return ㅤࣦࣵࣥ.format(var0 / 1000000.0) + "M";
        } else if (var0 < 1000000000000L) {
            return ㅤࣦࣵࣥ.format(var0 / 1.0E9) + "G";
        } else if (var0 < 1000000000000000L) {
            return ㅤࣦࣵࣥ.format(var0 / 1.0E12) + "T";
        } else {
            return var0 < 1000000000000000000L ? ㅤࣦࣵࣥ.format(var0 / 1.0E15) + "P" : ㅤࣦࣵࣥ.format(var0 / 1.0E18) + "E";
        }
    }

    public static String formatLongToKorM(long var0) {
        long var2 = Math.abs(var0);
        Serializable var4 = var0 < 0L ? "-" : "";
        if (var2 < 1000L) {
            return String.valueOf(var0);
        }

        if (var2 < 1000000L) {
            return String.format(Locale.ROOT, "%s%.2fK", var4, var2 / 1000.0);
        }

        double var5 = var2 / 1000000.0;
        int var3;
        String var8;
        String var9;
        String var11;
        if ((var3 = (var8 = String.format(Locale.ROOT, "%.2f", var5)).indexOf(46)) != -1) {
            var11 = var8.substring(0, var3);
            var9 = var8.substring(var3);
        } else {
            var11 = var8;
            var9 = ".00";
        }

        StringBuilder var10 = new StringBuilder();
        int var6 = var11.length() - 1;

        for (int var7 = 0; var6 >= 0; var7++) {
            if (var7 > 0 && var7 % 3 == 0) {
                var10.insert(0, ',');
            }

            var10.insert(0, var11.charAt(var6));
            var6--;
        }

        return var4 + var10 + var9 + "M" + " (%s)".formatted(FormattingUtil.formatNumberReadable(var0, false, ㅤࣺ࣬ࣾ, null));
    }

    public static String ㅤࣦࣵࣥ(AEKeyType var0, long var1) {
        int var3;
        return (var3 = var0.getAmountPerUnit()) == 1000
            ? FormattingUtil.formatNumberReadable(var1, true, ㅤ࣮࣭ࣺ, var0.getUnitSymbol())
            : FormattingUtil.formatNumberReadable(var3 > 1 ? (double)var1 / var3 : var1, false, ㅤ࣮࣭ࣺ, var0.getUnitSymbol());
    }

    public static MutableComponent numberText(double var0) {
        return Component.literal(formatDouble(var0));
    }

    public static MutableComponent numberText(long var0) {
        return Component.literal(formatLong(var0));
    }

    public static int chanceOccurrences(int var0, int var1, int var2) {
        int var3 = 0;

        for (int var4 = 0; var4 < var0; var4++) {
            if (var3 == var2) {
                return var2;
            }

            if (GTValues.RNG.nextInt(var1) == 0) {
                var3++;
            }
        }

        return var3;
    }
}
