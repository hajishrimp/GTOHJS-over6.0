package com.gtolib;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.ComponentContents;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.Style;
import net.minecraft.network.chat.TextColor;
import net.minecraft.network.chat.contents.LiteralContents;
import org.jetbrains.annotations.Nullable;

public final class ㅤࣩ࣯ࣴ {
    private static final String ㅤࣦࣵࣥ = " ";
    private static final String ㅤࣺ࣬ࣾ = "  ";
    private static final int ㅤ࣮࣭ࣺ = ChatFormatting.GRAY.getColor();

    private ㅤࣩ࣯ࣴ() {
    }

    public static MutableComponent ㅤࣦࣵࣥ(String var0, Object var1) {
        return ㅤࣦࣵࣥ(Component.translatable(var0), var1);
    }

    public static MutableComponent ㅤࣦࣵࣥ(Component var0, Object var1) {
        return Component.empty().append(var0.copy().withStyle(ChatFormatting.GRAY)).append(" ").append(ㅤࣦࣵࣥ(var1));
    }

    public static MutableComponent ㅤࣦࣵࣥ(Object var0, Component var1) {
        return Component.empty().append(ㅤࣦࣵࣥ(var0)).append(" ").append(var1.copy().withStyle(ChatFormatting.GRAY));
    }

    public static int ㅤࣦࣵࣥ(Component var0) {
        int[] var1 = new int[]{0, -1};
        var0.visit((var1x, var2) -> {
            TextColor var3 = var1x.getColor();
            if (var1[1] < 0 && var3 != null && var3.getValue() == ㅤ࣮࣭ࣺ) {
                var1[1] = var1[0];
            }

            var1[0] += var2.length();
            return Optional.empty();
        }, Style.EMPTY);
        return var1[1] < 0 ? var1[0] : var1[1];
    }

    public static MutableComponent ㅤࣦࣵࣥ(Object... var0) {
        MutableComponent var1 = Component.empty();

        for (int var2 = 0; var2 < var0.length; var2++) {
            if (var2 > 0) {
                var1.append("  ");
            }

            var1.append(ㅤࣦࣵࣥ(var0[var2]));
        }

        return var1;
    }

    @Nullable
    public static List<Component> ㅤࣺ࣬ࣾ(Component var0) {
        List var1;
        int var2;
        if ((var2 = (var1 = var0.getSiblings()).size()) >= 3 && (var2 & 1) != 0 && ㅤࣦࣵࣥ(var0, "")) {
            ArrayList var5 = new ArrayList(var2 / 2 + 1);

            for (int var3 = 0; var3 < var2; var3++) {
                Component var4 = (Component)var1.get(var3);
                if ((var3 & 1) == 0) {
                    var5.add(var4);
                } else if (!ㅤࣦࣵࣥ(var4, "  ") || !var4.getSiblings().isEmpty()) {
                    return null;
                }
            }

            return var5;
        } else {
            return null;
        }
    }

    private static boolean ㅤࣦࣵࣥ(Component var0, String var1) {
        ComponentContents var2;
        return (var2 = var0.getContents()) == ComponentContents.EMPTY ? var1.isEmpty() : var2 instanceof LiteralContents var3 && var1.equals(var3.text());
    }

    private static Component ㅤࣦࣵࣥ(Object var0) {
        Component var1;
        return (Component)(var0 instanceof Component ? (var1 = (Component)var0) : Component.literal(String.valueOf(var0)));
    }
}
