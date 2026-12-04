package com.gtolib.api.ae2.gui;

import appeng.client.gui.style.Blitter;
import net.minecraft.client.gui.GuiGraphics;

public final class BlitterHelper {
    private final GuiGraphics ㅤࣦࣵࣥ;
    private static final Blitter ㅤࣺ࣬ࣾ = Blitter.texture("guis/slots_generic.png", 72, 72);
    private static final Blitter[] ㅤ࣮࣭ࣺ = new Blitter[]{
        ㅤࣺ࣬ࣾ.copy().src(0, 0, 9, 9),
        ㅤࣺ࣬ࣾ.copy().src(9, 0, 18, 9),
        ㅤࣺ࣬ࣾ.copy().src(27, 0, 9, 9),
        ㅤࣺ࣬ࣾ.copy().src(0, 9, 9, 18),
        ㅤࣺ࣬ࣾ.copy().src(9, 9, 18, 18),
        ㅤࣺ࣬ࣾ.copy().src(27, 9, 9, 18),
        ㅤࣺ࣬ࣾ.copy().src(0, 27, 9, 9),
        ㅤࣺ࣬ࣾ.copy().src(9, 27, 18, 9),
        ㅤࣺ࣬ࣾ.copy().src(27, 27, 9, 9)
    };

    private BlitterHelper(GuiGraphics var1) {
        this.ㅤࣦࣵࣥ = var1;
    }

    public static BlitterHelper of(GuiGraphics var0) {
        return new BlitterHelper(var0);
    }

    public void ㅤࣦࣵࣥ(Blitter var1, Blitter var2, Blitter var3, int var4, int var5, int var6, int var7) {
        int var8 = var1.getSrcWidth();
        int var9 = var3.getSrcWidth();
        var6 = Math.max(0, var6 - var8 - var9);
        this.ㅤࣦࣵࣥ(var1, var4, var5, var8, var7);
        this.ㅤࣦࣵࣥ(var2, var4 + var8, var5, var6, var7);
        this.ㅤࣦࣵࣥ(var3, var4 + var8 + var6, var5, var9, var7);
    }

    public void ㅤࣺ࣬ࣾ(Blitter var1, Blitter var2, Blitter var3, int var4, int var5, int var6, int var7) {
        int var8 = var1.getSrcHeight();
        int var9 = var3.getSrcHeight();
        var7 = Math.max(0, var7 - var8 - var9);
        this.ㅤࣦࣵࣥ(var1, var4, var5, var6, var8);
        this.ㅤࣦࣵࣥ(var2, var4, var5 + var8, var6, var7);
        this.ㅤࣦࣵࣥ(var3, var4, var5 + var8 + var7, var6, var9);
    }

    public void ㅤࣦࣵࣥ(Blitter[] var1, int var2, int var3, int var4, int var5) {
        ㅤࣦࣵࣥ(var1);
        if (var4 > 0 && var5 > 0) {
            int var6 = var1[0].getSrcWidth();
            int var7 = var1[1].getSrcWidth();
            int var8 = var1[2].getSrcWidth();
            int var9 = var1[0].getSrcHeight();
            int var10 = var1[3].getSrcHeight();
            int var11 = var1[6].getSrcHeight();

            for (int var12 = 0; var12 < var5; var12++) {
                int var13 = var12 == 0 ? 0 : (var12 == var5 - 1 ? 6 : 3);
                int var14 = var12 == 0 ? var9 : (var12 == var5 - 1 ? var11 : var10);
                int var15 = var2;

                for (int var16 = 0; var16 < var4; var16++) {
                    int var17 = var16 == 0 ? 0 : (var16 == var4 - 1 ? 2 : 1);
                    int var18 = var16 == 0 ? var6 : (var16 == var4 - 1 ? var8 : var7);
                    this.ㅤࣦࣵࣥ(var1[var13 + var17], var15, var3, var18, var14);
                    var15 += var18;
                }

                var3 += var14;
            }
        }
    }

    public void ㅤࣦࣵࣥ(int var1, int var2, int var3, int var4) {
        this.ㅤࣦࣵࣥ(ㅤ࣮࣭ࣺ, var1, var2, var3 + 1, var4 + 1);
    }

    public void ㅤࣺ࣬ࣾ(Blitter[] var1, int var2, int var3, int var4, int var5) {
        ㅤࣦࣵࣥ(var1);
        int var6 = var1[0].getSrcHeight();
        int var7 = var1[6].getSrcHeight();
        var5 = Math.max(0, var5 - var6 - var7);
        this.ㅤࣦࣵࣥ(var1[0], var1[1], var1[2], var2, var3, var4, var6);
        this.ㅤࣦࣵࣥ(var1[3], var1[4], var1[5], var2, var3 + var6, var4, var5);
        this.ㅤࣦࣵࣥ(var1[6], var1[7], var1[8], var2, var3 + var6 + var5, var4, var7);
    }

    private static void ㅤࣦࣵࣥ(Blitter[] var0) {
        if (var0 == null || var0.length != 9) {
            throw new IllegalArgumentException("Expected exactly 9 blitters");
        }
    }

    private void ㅤࣦࣵࣥ(Blitter var1, int var2, int var3, int var4, int var5) {
        if (var4 > 0 && var5 > 0) {
            var1.copy().dest(var2, var3, var4, var5).blit(this.ㅤࣦࣵࣥ);
        }
    }
}
