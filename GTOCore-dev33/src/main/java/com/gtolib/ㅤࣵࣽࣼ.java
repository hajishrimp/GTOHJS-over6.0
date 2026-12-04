package com.gtolib;

import com.gregtechceu.gtceu.uipro.render.UIText;
import com.gtolib.quest.client.book.QuestBookStyle;
import it.unimi.dsi.fastutil.ints.IntArrayList;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.locale.Language;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.FormattedText;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.FormattedCharSequence;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

@OnlyIn(Dist.CLIENT)
public final class ㅤࣵࣽࣼ {
    static final int ㅤࣦࣵࣥ = 160;
    public static final int ㅤࣺ࣬ࣾ = 2;
    public static final int ㅤ࣮࣭ࣺ = 4;
    public static final int ㅤࣦࣨࣻ = 1;
    public static final int ㅤ࣯ࣴ࣪ = 13;
    static final int ㅤࣱࣳࣥ = 2;
    public static final int ㅤࣥࣼࣷ = 7;
    static final int ㅤࣹࣳࣷ = 2;
    static final int ㅤࣲ࣯ࣣ = 9;
    static final int ㅤࣲࣦࣻ = 7;
    static final int ㅤ࣭ࣤࣳ = 10;
    static final int ㅤࣰࣥࣳ = 2;
    private static final int[] ㅤ࣭ࣩࣶ = ㅤࣦࣵࣥ("A.....A", "AA...AA", ".AA.AA.", "..AAA..", ".AA.AA.", "AA...AA", "A.....A");
    private static final int[] ㅤࣹࣦ࣪ = ㅤࣦࣵࣥ("....A..", "...AA..", "..AA...", ".AA....", "..AA...", "...AA..", "....A..");
    private static final int[] ㅤࣲࣶࣥ = ㅤࣦࣵࣥ("..A....", "..AA...", "...AA..", "....AA.", "...AA..", "..AA...", "..A....");
    private static final int[] ㅤࣩࣴࣻ = ㅤࣦࣵࣥ("...A..A", "..AA.AA", ".AA.AA.", "AA.AA..", ".AA.AA.", "..AA.AA", "...A..A");
    private static final int[] ㅤ࣮ࣽࣨ = ㅤࣦࣵࣥ("A..A...", "AA.AA..", ".AA.AA.", "..AA.AA", ".AA.AA.", "AA.AA..", "A..A...");

    private ㅤࣵࣽࣼ() {
    }

    private static int[] ㅤࣦࣵࣥ(String... var0) {
        IntArrayList var1 = new IntArrayList();

        for (int var2 = 0; var2 < var0.length; var2++) {
            String var3 = var0[var2];
            int var4 = 0;

            while (var4 < var3.length()) {
                if (var3.charAt(var4) != 'A') {
                    var4++;
                } else {
                    int var5 = var4;

                    while (var4 < var3.length() && var3.charAt(var4) == 'A') {
                        var4++;
                    }

                    var1.add(var5);
                    var1.add(var2);
                    var1.add(var4 - var5);
                }
            }
        }

        return var1.toIntArray();
    }

    private static void ㅤࣦࣵࣥ(GuiGraphics var0, int[] var1, int var2, int var3, int var4) {
        for (byte var5 = 0; var5 < var1.length; var5 += 3) {
            int var6 = var2 + var1[var5];
            int var7 = var3 + var1[var5 + 1];
            var0.fill(var6, var7, var6 + var1[var5 + 2], var7 + 1, var4);
        }
    }

    public static void ㅤࣦࣵࣥ(GuiGraphics var0, int var1, int var2, int var3, int var4) {
        int var5 = ㅤࣰ࣭ࣼ.ㅤࣦࣵࣥ().ㅤࣶࣾࣷ();
        var3 = var1 + var3;
        var4 = var2 + var4;
        var0.fill(var1 + 4, var4, var3 + 4, var4 + 4, var5);
        var0.fill(var3, var2 + 4, var3 + 4, var4, var5);
    }

    public static void ㅤࣺ࣬ࣾ(GuiGraphics var0, int var1, int var2, int var3, int var4) {
        ㅤࣰ࣭ࣼ var5 = ㅤࣰ࣭ࣼ.ㅤࣦࣵࣥ();
        ㅤࣦࣵࣥ(var0, var1, var2, var3, var4);
        var3 = var1 + var3;
        var4 = var2 + var4;
        var0.fill(var1, var2, var3, var4, var5.ㅤ࣫ࣼࣴ());
        var0.fill(var1 + 1, var2 + 1, var3 - 1, var4 - 1, var5.ㅤࣩ࣭ࣨ());
        var0.fill(var1 + 1, var2 + 1, var3 - 2, var2 + 2, var5.ㅤࣱࣾࣧ());
        var0.fill(var1 + 1, var2 + 2, var1 + 2, var4 - 2, var5.ㅤࣱࣾࣧ());
        var0.fill(var1 + 2, var4 - 2, var3 - 1, var4 - 1, var5.ㅤࣰࣶࣷ());
        var0.fill(var3 - 2, var2 + 2, var3 - 1, var4 - 2, var5.ㅤࣰࣶࣷ());
    }

    public static void ㅤ࣮࣭ࣺ(GuiGraphics var0, int var1, int var2, int var3, int var4) {
        ㅤࣰ࣭ࣼ var5 = ㅤࣰ࣭ࣼ.ㅤࣦࣵࣥ();
        int var6;
        var4 = (var6 = var2 + 2) + var4;
        var0.fill(var1 + 2, var6, var1 + var3 - 2, var4, var5.ㅤ࣬ࣾࣨ());
        var0.fill(var1 + 2, var4, var1 + var3 - 2, var4 + 1, var5.ㅤࣲ࣮ࣤ());
    }

    public static void ㅤࣦࣵࣥ(GuiGraphics var0, int var1, int var2, int var3, int var4, int var5) {
        ㅤࣺ࣬ࣾ(var0, var1, var2, var3, var4);
        if (var5 > 0) {
            ㅤ࣮࣭ࣺ(var0, var1, var2, var3, var5);
        }
    }

    public static void ㅤࣦࣵࣥ(GuiGraphics var0, int var1, int var2, boolean var3) {
        ㅤࣰ࣭ࣼ var4 = ㅤࣰ࣭ࣼ.ㅤࣦࣵࣥ();
        if (var3) {
            ㅤࣺ࣬ࣾ(var0, var4, var1, var2, 13, 13);
        }

        ㅤ࣯ࣴ࣪(var0, var1 + 3, var2 + 3, var3 ? var4.ㅤࣲ࣮࣭() : var4.ㅤࣦࣻࣧ());
    }

    public static void ㅤࣦࣵࣥ(GuiGraphics var0, int var1, int var2, int var3, int var4, boolean var5, boolean var6) {
        ㅤࣰ࣭ࣼ var7 = ㅤࣰ࣭ࣼ.ㅤࣦࣵࣥ();
        var6 = var5 ? (var6 ? var7.ㅤࣲࣹ࣬() : var7.ㅤࣣࣻ࣬()) : var7.ㅤ࣮ࣩࣳ();
        int var8 = var5 ? var7.ㅤࣩࣨࣴ() : var7.ㅤࣥࣨࣻ();
        var5 = var5 ? var7.ㅤ࣮࣮ࣷ() : var7.ㅤ࣯ࣸࣨ();
        var3 = var1 + var3;
        var4 = var2 + var4;
        var0.fill(var1, var2, var3, var4, var6);
        var0.fill(var1, var2, var3 - 1, var2 + 1, var8);
        var0.fill(var1, var2 + 1, var1 + 1, var4 - 1, var8);
        var0.fill(var1 + 1, var4 - 1, var3, var4, var5);
        var0.fill(var3 - 1, var2, var3, var4 - 1, var5);
    }

    public static int ㅤࣦࣵࣥ(boolean var0) {
        ㅤࣰ࣭ࣼ var1 = ㅤࣰ࣭ࣼ.ㅤࣦࣵࣥ();
        return var0 ? var1.ㅤࣾࣼࣼ() : var1.ㅤࣼࣨࣽ();
    }

    static void ㅤࣺ࣬ࣾ(GuiGraphics var0, int var1, int var2, int var3, int var4, boolean var5, boolean var6) {
        ㅤࣰ࣭ࣼ var7 = ㅤࣰ࣭ࣼ.ㅤࣦࣵࣥ();
        if (!var5) {
            var0.fill(var1, var2, var1 + var3, var2 + var4, var7.ㅤࣶࣵࣤ());
            var0.fill(var1 + 1, var2 + 1, var1 + var3 - 1, var2 + var4 - 1, var7.ㅤࣩ࣭ࣨ());
        } else {
            ㅤࣦࣵࣥ(var0, var1, var2, var3, var4, false, false);
            if (var6) {
                ㅤࣺ࣬ࣾ(var0, var7, var1 + 1, var2 + 1, var3 - 2, var4 - 2);
            }
        }
    }

    static int ㅤࣺ࣬ࣾ(boolean var0) {
        ㅤࣰ࣭ࣼ var1 = ㅤࣰ࣭ࣼ.ㅤࣦࣵࣥ();
        return var0 ? var1.ㅤࣦࣨࣻ() : var1.ㅤࣱࣳࣥ();
    }

    static void ㅤࣦࣵࣥ(GuiGraphics var0, ㅤࣰ࣭ࣼ var1, int var2, int var3, int var4, int var5, boolean var6) {
        var4 = var2 + var4;
        var5 = var3 + var5;
        if (var6) {
            var0.fill(var2 - 2, var3 - 2, var4 + 2, var5 + 2, var1.ㅤࣹࣦ࣪());
        }

        var0.fill(var2 - 1, var3 - 1, var4 + 1, var5 + 1, var1.ㅤࣲࣦࣵ());
        var0.fill(var2 - 1, var3 - 1, var4, var5, var1.ㅤࣶࣵࣤ());
        var0.fill(var2, var3, var4, var5, var1.ㅤ࣬ࣾࣨ());
    }

    static int ㅤࣦࣵࣥ(GuiGraphics var0, ㅤࣰ࣭ࣼ var1, Component var2, int var3, int var4, int var5) {
        var4 += 3;
        var0.drawString(UIText.font(), var2, var3, var4, var1.ㅤࣶࣻࣧ(), false);
        ㅤࣦࣵࣥ(var0, var1, var3, var3 + var5, var4 + 10);
        return var4 + 14;
    }

    static int ㅤࣺ࣬ࣾ(GuiGraphics var0, ㅤࣰ࣭ࣼ var1, Component var2, int var3, int var4, int var5) {
        var0.drawString(UIText.font(), ㅤࣦࣵࣥ(var2, var5), var3, var4, var1.ㅤ࣯ࣴ࣪(), false);
        return var4 + 11;
    }

    static void ㅤࣦࣵࣥ(GuiGraphics var0, ㅤࣰ࣭ࣼ var1, int var2, int var3, int var4) {
        var0.fill(var2, var4, var3, var4 + 1, var1.ㅤࣶࣵࣤ());
        var0.fill(var2, var4 + 1, var3, var4 + 2, var1.ㅤࣲࣦࣵ());
    }

    static void ㅤࣺ࣬ࣾ(GuiGraphics var0, ㅤࣰ࣭ࣼ var1, int var2, int var3, int var4) {
        var0.fill(var2, var3, var2 + 1, var4, var1.ㅤࣶࣵࣤ());
        var0.fill(var2 + 1, var3, var2 + 2, var4, var1.ㅤࣲࣦࣵ());
    }

    static void ㅤࣦࣵࣥ(GuiGraphics var0, ㅤࣰ࣭ࣼ var1, int var2, int var3, int var4, int var5) {
        var4 = var2 + var4;
        var5 = var3 + var5;
        var0.fill(var2, var3, var4, var5, var1.ㅤࣲ࣯ࣣ());
        var0.fill(var2, var3, var4 - 1, var3 + 1, var1.ㅤࣲࣦࣻ());
        var0.fill(var2, var3 + 1, var2 + 1, var5 - 1, var1.ㅤࣲࣦࣻ());
        var0.fill(var2 + 1, var5 - 1, var4, var5, var1.ㅤ࣭ࣤࣳ());
        var0.fill(var4 - 1, var3 + 1, var4, var5 - 1, var1.ㅤ࣭ࣤࣳ());
    }

    static void ㅤࣦࣨࣻ(GuiGraphics var0, int var1, int var2, int var3, int var4) {
        var0.fill(var1, var3, var2, var3 + 1, var4);
    }

    static void ㅤ࣯ࣴ࣪(GuiGraphics var0, int var1, int var2, int var3, int var4) {
        var0.fill(var1, var2, var1 + 1, var3, var4);
    }

    static void ㅤࣺ࣬ࣾ(GuiGraphics var0, ㅤࣰ࣭ࣼ var1, int var2, int var3, int var4, int var5) {
        var0.fill(var2, var3, var2 + var4, var3 + var5, var1.ㅤࣹࣳࣷ());
    }

    public static void ㅤ࣮࣭ࣺ(GuiGraphics var0, int var1, int var2, int var3, int var4, boolean var5, boolean var6) {
        ㅤࣰ࣭ࣼ var7 = ㅤࣰ࣭ࣼ.ㅤࣦࣵࣥ();
        if (var5) {
            ㅤࣦࣵࣥ(var0, var7.ㅤ࣭ࣩࣶ(), var7.ㅤࣹࣦ࣪(), var1, var2, var3, var4);
        } else {
            if (var6) {
                ㅤࣺ࣬ࣾ(var0, var7, var1, var2, var3, var4);
            }
        }
    }

    static void ㅤࣦࣵࣥ(GuiGraphics var0, QuestBookStyle.ㅤࣩࣸࣻ var1, int var2, int var3, int var4, int var5) {
        ㅤࣦࣵࣥ(var0, var1.chapterSelectedFill(), var1.chapterSelectedBar(), var2, var3, var4, var5);
    }

    private static void ㅤࣦࣵࣥ(GuiGraphics var0, int var1, int var2, int var3, int var4, int var5, int var6) {
        ㅤࣶࣤ࣫.ㅤࣦࣵࣥ(var0, var3, var4, var3 + var5, var4 + var6, var1);
        ㅤࣶࣤ࣫.ㅤࣦࣵࣥ(var0, var3, var4, var3 + 2, var4 + var6, var2);
    }

    public static int ㅤࣦࣵࣥ(boolean var0, boolean var1) {
        ㅤࣰ࣭ࣼ var2 = ㅤࣰ࣭ࣼ.ㅤࣦࣵࣥ();
        if (!var0) {
            return var2.ㅤࣣࣸࣴ();
        } else {
            return var1 ? var2.ㅤࣲ࣮࣭() : var2.ㅤࣦࣻࣧ();
        }
    }

    public static void ㅤࣦࣵࣥ(GuiGraphics var0, int var1, int var2, int var3) {
        ㅤࣦࣵࣥ(var0, ㅤࣹࣦ࣪, var1, var2, var3);
    }

    public static void ㅤࣺ࣬ࣾ(GuiGraphics var0, int var1, int var2, int var3) {
        ㅤࣦࣵࣥ(var0, ㅤࣲࣶࣥ, var1, var2, var3);
    }

    static void ㅤ࣮࣭ࣺ(GuiGraphics var0, int var1, int var2, int var3) {
        ㅤࣦࣵࣥ(var0, ㅤࣩࣴࣻ, var1, var2, var3);
    }

    static void ㅤࣦࣨࣻ(GuiGraphics var0, int var1, int var2, int var3) {
        ㅤࣦࣵࣥ(var0, ㅤ࣮ࣽࣨ, var1, var2, var3);
    }

    static void ㅤ࣯ࣴ࣪(GuiGraphics var0, int var1, int var2, int var3) {
        ㅤࣦࣵࣥ(var0, ㅤ࣭ࣩࣶ, var1, var2, var3);
    }

    static void ㅤࣦࣵࣥ(GuiGraphics var0, QuestBookStyle var1, int var2, int var3) {
        ㅤࣶࣤ࣫.ㅤࣦࣵࣥ(var0, ㅤࣶࣤ࣫.ㅤࣺ࣬ࣾ, var2, var3, 1, var1.ㅤ࣬ࣾࣨ(), var1.ㅤ࣬ࣾࣨ(), var1.ㅤࣶࣻࣧ(), var1.ㅤࣶࣾࣷ());
    }

    static void ㅤࣺ࣬ࣾ(GuiGraphics var0, QuestBookStyle var1, int var2, int var3) {
        ㅤࣦࣵࣥ(var0, var1, var2 + 18 - 1 - 9, var3 + 1);
    }

    static void ㅤ࣮࣭ࣺ(GuiGraphics var0, QuestBookStyle var1, int var2, int var3) {
        var2 = var2 + 18 - 1 - 8;
        ㅤࣶࣤ࣫.ㅤࣦࣵࣥ(var0, ㅤࣶࣤ࣫.ㅤࣱࣳࣥ, var2, var3 + 1, 1, var1.ㅤࣩ࣭ࣨ(), var1.ㅤࣶࣾࣷ(), var1.ㅤࣶࣻࣧ(), var1.ㅤࣶࣾࣷ());
    }

    static void ㅤࣦࣨࣻ(GuiGraphics var0, QuestBookStyle var1, int var2, int var3) {
        ㅤࣶࣤ࣫.ㅤࣩࣸࣻ var4 = ㅤࣶࣤ࣫.ㅤࣥࣼࣷ;
        ㅤࣶࣤ࣫.ㅤࣦࣵࣥ(var0, var4, var2 - var4.ㅤࣦࣵࣥ(), var3, 1, var1.ㅤࣩ࣭ࣨ(), var1.ㅤࣶࣾࣷ(), var1.ㅤࣶࣻࣧ(), var1.ㅤࣶࣾࣷ());
    }

    static void ㅤࣦࣵࣥ(GuiGraphics var0, ㅤࣰ࣭ࣼ var1, int var2, int var3, boolean var4) {
        int var6 = var4 ? var1.ㅤࣧࣼࣤ() : var1.ㅤࣣࣸࣴ();
        var4 = var2 + 10;
        int var5 = var3 + 10;
        ㅤࣦࣨࣻ(var0, var2, var4, var3, var6);
        ㅤࣦࣨࣻ(var0, var2, var4, var5 - 1, var6);
        ㅤ࣯ࣴ࣪(var0, var2, var3 + 1, var5 - 1, var6);
        ㅤ࣯ࣴ࣪(var0, var4 - 1, var3 + 1, var5 - 1, var6);
    }

    static void ㅤࣱࣳࣥ(GuiGraphics var0, int var1, int var2, int var3) {
        var0.fill(var1 + 3, var2, var1 + 8, var2 + 1, var3);
        var0.fill(var1 + 7, var2 + 1, var1 + 8, var2 + 5, var3);

        for (int var4 = 0; var4 < 6; var4++) {
            var0.fill(var1 + 6 - var4, var2 + 1 + var4, var1 + 7 - var4, var2 + 2 + var4, var3);
        }
    }

    static void ㅤࣦࣵࣥ(GuiGraphics var0, ㅤࣰ࣭ࣼ var1, int var2, int var3, int var4, int var5, int var6) {
        var0.fill(var2, var3, var2 + 2, var3 + var4, var1.ㅤࣲࣺ࣬());
        int var7 = Math.max(6, var4 * var4 / (var4 + var6));
        var3 += (var4 - var7) * var5 / var6;
        var0.fill(var2, var3, var2 + 2, var3 + var7, var1.ㅤࣰࣱࣽ());
    }

    public static FormattedCharSequence ㅤࣦࣵࣥ(Component var0, int var1) {
        Font var2;
        if ((var2 = UIText.font()).width(var0) <= var1) {
            return var0.getVisualOrderText();
        }

        FormattedText var3 = FormattedText.composite(
            new FormattedText[]{var2.substrByWidth(var0, Math.max(0, var1 - var2.width("\u2026"))), FormattedText.of("\u2026")}
        );
        return Language.getInstance().getVisualOrder(var3);
    }

    public static boolean ㅤࣦࣵࣥ(int var0, int var1, int var2, int var3, int var4, int var5) {
        return var0 >= var2 && var1 >= var3 && var0 < var2 + var4 && var1 < var3 + var5;
    }

    public static void ㅤࣦࣵࣥ() {
        Minecraft.getInstance().getSoundManager().play(SimpleSoundInstance.forUI(SoundEvents.UI_BUTTON_CLICK, 1.0F));
    }
}
