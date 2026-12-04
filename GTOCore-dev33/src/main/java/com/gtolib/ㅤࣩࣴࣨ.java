package com.gtolib;

import com.gregtechceu.gtceu.uipro.animation.UIClock;
import com.gregtechceu.gtceu.uipro.canvas.CanvasItem;
import com.gregtechceu.gtceu.uipro.canvas.CanvasLayer;
import com.gregtechceu.gtceu.uipro.canvas.CanvasPainter;
import com.gregtechceu.gtceu.uipro.canvas.ScreenPen;
import com.gregtechceu.gtceu.uipro.view.PlanarView;
import com.gtolib.api.quest.Quest;
import com.gtolib.api.quest.QuestRouting;
import com.gtolib.quest.client.book.QuestBookSession;
import com.gtolib.quest.client.book.QuestBookStyle;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.BufferUploader;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.Tesselator;
import com.mojang.blaze3d.vertex.VertexFormat.Mode;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import java.util.function.Supplier;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import org.jetbrains.annotations.Nullable;
import org.joml.Matrix4f;

@OnlyIn(Dist.CLIENT)
final class ㅤࣩࣴࣨ implements CanvasLayer {
    private static final byte ㅤ࣮࣭ࣺ = 0;
    private static final byte ㅤࣦࣨࣻ = 1;
    private static final byte ㅤ࣯ࣴ࣪ = 2;
    private static final byte ㅤࣱࣳࣥ = 0;
    private static final byte ㅤࣥࣼࣷ = 1;
    private static final byte ㅤࣹࣳࣷ = 0;
    private static final byte ㅤࣲ࣯ࣣ = 2;
    private static final byte ㅤࣲࣦࣻ = 4;
    private static final byte ㅤ࣭ࣤࣳ = 6;
    private static final float[] ㅤࣰࣥࣳ = new float[]{3.4F, 2.2F};
    private static final int ㅤ࣭ࣩࣶ = 30;
    private static final int ㅤࣹࣦ࣪ = 12;
    private static final float ㅤࣲࣶࣥ = 1.0F;
    private static final double ㅤࣩࣴࣻ = 0.001;
    private static final byte ㅤ࣮ࣽࣨ = 0;
    private static final byte ㅤࣹ࣪ࣵ = 1;
    private static final byte ㅤ࣫ࣼࣴ = 2;
    private static final float ㅤࣱࣾࣧ = 0.69F;
    private static final float ㅤࣰࣶࣷ = 0.86F;
    private static final byte ㅤࣩ࣭ࣨ = 1;
    private static final byte ㅤ࣬ࣾࣨ = 2;
    private final ㅤࣲࣤ࣪ ㅤࣲ࣮ࣤ;
    private final PlanarView ㅤࣶࣵࣤ;
    private final Supplier<Quest> ㅤࣲࣦࣵ;
    private final ScreenPen ㅤࣶࣾࣷ = new ScreenPen();
    private final float[] ㅤ࣬ࣻࣤ;
    private final float[] ㅤࣶࣻࣧ;
    private final byte[] ㅤࣳࣥࣸ;
    private final byte[] ㅤࣺ࣪ࣼ;
    static final int ㅤࣦࣵࣥ = -3562969;
    static final int ㅤࣺ࣬ࣾ = -11565370;
    private final int[] ㅤࣶࣹࣳ;
    private final int[] ㅤ࣯࣫ࣼ;
    private final int[] ㅤࣣࣻ࣬;
    private final int[] ㅤࣩࣨࣴ;
    private final int[] ㅤ࣮࣮ࣷ;
    private final int[] ㅤࣲࣹ࣬;
    private final float[] ㅤࣾࣼࣼ;
    private final float[] ㅤ࣮ࣩࣳ;
    private final float[] ㅤࣥࣨࣻ;
    private final float[] ㅤ࣯ࣸࣨ;
    private final float[] ㅤࣼࣨࣽ;
    private final float[] ㅤࣣࣸࣴ;
    private final byte[] ㅤࣦࣻࣧ;
    private final float[] ㅤࣲ࣮࣭;
    private final float[] ㅤࣧࣼࣤ;
    private final float[] ㅤࣰࣹࣳ;
    private final float[] ㅤࣲࣺ࣬;
    private final float[] ㅤࣰࣱࣽ;
    private final byte[] ㅤ࣪ࣴ࣪;
    private final int[] ㅤࣲࣵࣴ;
    private final byte[] ㅤࣰࣦࣸ;
    private final float[] ㅤࣣࣾࣤ;
    private final float[] ㅤࣶࣶ࣫;
    private final int[] ㅤࣴ࣫ࣧ = new int[3];
    private final int[] ㅤ࣭ࣺࣧ = new int[3];

    ㅤࣩࣴࣨ(ㅤࣲࣤ࣪ var1, PlanarView var2, Supplier<Quest> var3) {
        this.ㅤࣲ࣮ࣤ = var1;
        this.ㅤࣶࣵࣤ = var2;
        this.ㅤࣲࣦࣵ = var3;
        int var38 = var1.ㅤࣦࣨࣻ.length;
        this.ㅤ࣬ࣻࣤ = new float[var38];
        this.ㅤࣶࣻࣧ = new float[var38];
        this.ㅤࣳࣥࣸ = new byte[var38];
        this.ㅤࣺ࣪ࣼ = new byte[var38];
        this.ㅤࣶࣹࣳ = new int[var38];
        this.ㅤ࣯࣫ࣼ = new int[var38];
        this.ㅤࣣࣻ࣬ = new int[var38];
        this.ㅤࣩࣨࣴ = new int[var38];
        this.ㅤ࣮࣮ࣷ = new int[var38];
        this.ㅤࣲࣹ࣬ = new int[var38];
        this.ㅤࣾࣼࣼ = new float[var38];
        this.ㅤ࣮ࣩࣳ = new float[var38];
        this.ㅤࣥࣨࣻ = new float[var38];
        this.ㅤ࣯ࣸࣨ = new float[var38];
        this.ㅤࣼࣨࣽ = new float[var38];
        this.ㅤࣣࣸࣴ = new float[var38];
        this.ㅤࣦࣻࣧ = new byte[var38];
        this.ㅤࣲ࣮࣭ = new float[var38];
        this.ㅤࣧࣼࣤ = new float[var38];
        this.ㅤࣰࣹࣳ = new float[var38];
        this.ㅤࣲࣺ࣬ = new float[var38];
        this.ㅤࣰࣱࣽ = new float[var38];
        this.ㅤ࣪ࣴ࣪ = new byte[var38];
        this.ㅤࣲࣵࣴ = new int[var38];
        this.ㅤࣰࣦࣸ = new byte[var38];
        this.ㅤࣣࣾࣤ = new float[var38];
        this.ㅤࣶࣶ࣫ = new float[var38];
        ObjectArrayList var39 = var1.ㅤ࣮࣭ࣺ;
        boolean var4 = var1.ㅤࣦࣵࣥ.ㅤࣶࣾࣷ() == QuestRouting.OCTILINEAR;
        boolean var5 = !var1.ㅤࣦࣵࣥ.ㅤࣰࣥࣳ().isEmpty();
        int[] var6 = new int[var39.size()];
        int[] var7 = new int[var39.size()];

        for (int var8 = 0; var8 < var38; var8++) {
            var6[var1.ㅤ࣯ࣴ࣪[var8]]++;
            var7[var1.ㅤࣦࣨࣻ[var8]]++;
        }

        for (int var40 = 0; var40 < var38; var40++) {
            ㅤ࣯ࣤࣸ var9 = (ㅤ࣯ࣤࣸ)var39.get(var1.ㅤࣦࣨࣻ[var40]);
            ㅤ࣯ࣤࣸ var10 = (ㅤ࣯ࣤࣸ)var39.get(var1.ㅤ࣯ࣴ࣪[var40]);
            double var12 = var9.ㅤࣩ࣭ࣨ - var10.ㅤࣩ࣭ࣨ;
            double var14 = var9.ㅤ࣬ࣾࣨ - var10.ㅤ࣬ࣾࣨ;
            double var16 = Math.abs(var12);
            double var18 = Math.abs(var14);
            if (var4 && Math.min(var16, var18) > 0.001 && Math.abs(var16 - var18) > 0.001) {
                this.ㅤࣦࣻࣧ[var40] = (byte)(var6[var1.ㅤ࣯ࣴ࣪[var40]] >= 2 || !var5 && var7[var1.ㅤࣦࣨࣻ[var40]] <= 1 ? 1 : 2);
                if (var5) {
                    int var43 = this.ㅤࣦࣻࣧ[var40] == 2 ? 1 : 2;
                    if (this.ㅤࣦࣵࣥ(var10, var9, (byte)var43) < this.ㅤࣦࣵࣥ(var10, var9, this.ㅤࣦࣻࣧ[var40])) {
                        this.ㅤࣦࣻࣧ[var40] = (byte)var43;
                    }
                }

                double var44 = Math.sqrt(0.5);
                double var22 = Math.signum(var12);
                double var24 = Math.signum(var14);
                double var26 = var16 > var18 ? var22 : 0.0;
                double var28 = var16 > var18 ? 0.0 : var24;
                boolean var11;
                double var30 = (var11 = this.ㅤࣦࣻࣧ[var40] == 1) ? var22 * var44 : var26;
                double var32 = var11 ? var24 * var44 : var28;
                double var34 = var11 ? var26 : var22 * var44;
                double var36 = var11 ? var28 : var24 * var44;
                this.ㅤ࣬ࣻࣤ[var40] = (float)(var10.ㅤࣲ࣮ࣤ * ㅤࣦࣵࣥ(var10.ㅤࣶࣵࣤ, var30, var32));
                this.ㅤࣶࣻࣧ[var40] = (float)(var9.ㅤࣲ࣮ࣤ * ㅤࣦࣵࣥ(var9.ㅤࣶࣵࣤ, -var34, -var36));
            } else {
                double var20;
                if (!((var20 = Math.sqrt(var12 * var12 + var14 * var14)) <= 0.0)) {
                    var12 /= var20;
                    var14 /= var20;
                    this.ㅤ࣬ࣻࣤ[var40] = (float)(var10.ㅤࣲ࣮ࣤ * ㅤࣦࣵࣥ(var10.ㅤࣶࣵࣤ, var12, var14));
                    this.ㅤࣶࣻࣧ[var40] = (float)(var9.ㅤࣲ࣮ࣤ * ㅤࣦࣵࣥ(var9.ㅤࣶࣵࣤ, -var12, -var14));
                }
            }
        }

        this.ㅤࣦࣵࣥ(var38);
    }

    private int ㅤࣦࣵࣥ(ㅤ࣯ࣤࣸ var1, ㅤ࣯ࣤࣸ var2, byte var3) {
        float var4 = var1.ㅤࣩ࣭ࣨ;
        float var5 = var1.ㅤ࣬ࣾࣨ;
        float var6 = var2.ㅤࣩ࣭ࣨ;
        float var7 = var2.ㅤ࣬ࣾࣨ;
        float var8 = var6 - var4;
        float var9 = var7 - var5;
        float var10 = Math.abs(var8);
        float var11 = Math.abs(var9);
        var8 = Math.signum(var8);
        var9 = Math.signum(var9);
        boolean var12 = var3 == 1;
        float var14;
        if (var10 > var11) {
            var14 = var12 ? var4 + var8 * var11 : var6 - var8 * var11;
            var8 = var12 ? var7 : var5;
        } else {
            var14 = var12 ? var6 : var4;
            var8 = var12 ? var5 + var9 * var10 : var7 - var9 * var10;
        }

        int var18 = 0;
        ObjectArrayList var19 = this.ㅤࣲ࣮ࣤ.ㅤ࣮࣭ࣺ;

        for (int var20 = 0; var20 < var19.size(); var20++) {
            ㅤ࣯ࣤࣸ var21;
            if ((var21 = (ㅤ࣯ࣤࣸ)var19.get(var20)) != var1 && var21 != var2) {
                float var13 = 28.0F * (var21.ㅤࣲ࣮ࣤ > 12.0F ? 0.86F : 0.69F);
                if (ㅤࣦࣵࣥ(var21.ㅤࣩ࣭ࣨ, var21.ㅤ࣬ࣾࣨ, var4, var5, var14, var8) < var13 || ㅤࣦࣵࣥ(var21.ㅤࣩ࣭ࣨ, var21.ㅤ࣬ࣾࣨ, var14, var8, var6, var7) < var13) {
                    var18++;
                }
            }
        }

        return var18;
    }

    private static float ㅤࣦࣵࣥ(float var0, float var1, float var2, float var3, float var4, float var5) {
        var4 -= var2;
        var5 -= var3;
        float var6;
        var6 = (var6 = var4 * var4 + var5 * var5) <= 0.0F ? 0.0F : Math.max(0.0F, Math.min(1.0F, ((var0 - var2) * var4 + (var1 - var3) * var5) / var6));
        var0 = var2 + var4 * var6 - var0;
        var1 = var3 + var5 * var6 - var1;
        return (float)Math.sqrt(var0 * var0 + var1 * var1);
    }

    private void ㅤࣦࣵࣥ(int var1) {
        ObjectArrayList var2 = this.ㅤࣲ࣮ࣤ.ㅤ࣮࣭ࣺ;
        float[] var3 = new float[var1];
        float[] var4 = new float[var1];
        float[] var5 = new float[var1];
        float[] var6 = new float[var1];
        float[] var7 = new float[var1];
        float[] var8 = new float[var1];

        for (int var9 = 0; var9 < var1; var9++) {
            ㅤ࣯ࣤࣸ var10 = (ㅤ࣯ࣤࣸ)var2.get(this.ㅤࣲ࣮ࣤ.ㅤ࣯ࣴ࣪[var9]);
            ㅤ࣯ࣤࣸ var11 = (ㅤ࣯ࣤࣸ)var2.get(this.ㅤࣲ࣮ࣤ.ㅤࣦࣨࣻ[var9]);
            var3[var9] = var10.ㅤࣩ࣭ࣨ;
            var4[var9] = var10.ㅤ࣬ࣾࣨ;
            var7[var9] = var11.ㅤࣩ࣭ࣨ;
            var8[var9] = var11.ㅤ࣬ࣾࣨ;
            if (this.ㅤࣦࣻࣧ[var9] != 0) {
                float var12 = var7[var9] - var3[var9];
                float var16 = var8[var9] - var4[var9];
                float var19 = Math.abs(var12);
                float var13 = Math.abs(var16);
                var12 = Math.signum(var12);
                float var17 = Math.signum(var16);
                boolean var14 = this.ㅤࣦࣻࣧ[var9] == 1;
                if (var19 > var13) {
                    var5[var9] = var14 ? var3[var9] + var12 * var13 : var7[var9] - var12 * var13;
                    var6[var9] = var14 ? var8[var9] : var4[var9];
                } else {
                    var5[var9] = var14 ? var7[var9] : var3[var9];
                    var6[var9] = var14 ? var4[var9] + var17 * var19 : var8[var9] - var17 * var19;
                }
            }
        }

        for (int var15 = 0; var15 < var1; var15++) {
            if (this.ㅤࣦࣻࣧ[var15] != 0) {
                for (int var18 = 0; var18 < var1 && this.ㅤ࣪ࣴ࣪[var15] == 0; var18++) {
                    if (var18 != var15 && this.ㅤ࣪ࣴ࣪[var18] == 0) {
                        if (this.ㅤࣲ࣮ࣤ.ㅤࣦࣨࣻ[var18] == this.ㅤࣲ࣮ࣤ.ㅤࣦࣨࣻ[var15]) {
                            float var20 = this.ㅤࣦࣻࣧ[var18] == 0 ? var3[var18] : var5[var18];
                            float var23 = this.ㅤࣦࣻࣧ[var18] == 0 ? var4[var18] : var6[var18];
                            if (ㅤࣺ࣬ࣾ(var5[var15], var6[var15], var20, var23, var7[var18], var8[var18])
                                && ㅤࣦࣵࣥ(var5[var15], var6[var15], var7[var15], var8[var15], var20, var23, var7[var18], var8[var18])) {
                                this.ㅤ࣪ࣴ࣪[var15] = 1;
                                this.ㅤࣲࣵࣴ[var15] = var18;
                            }
                        } else if (this.ㅤࣲ࣮ࣤ.ㅤ࣯ࣴ࣪[var18] == this.ㅤࣲ࣮ࣤ.ㅤ࣯ࣴ࣪[var15]) {
                            float var21 = this.ㅤࣦࣻࣧ[var18] == 0 ? var7[var18] : var5[var18];
                            float var24 = this.ㅤࣦࣻࣧ[var18] == 0 ? var8[var18] : var6[var18];
                            if (ㅤࣺ࣬ࣾ(var5[var15], var6[var15], var3[var18], var4[var18], var21, var24)
                                && ㅤࣦࣵࣥ(var3[var15], var4[var15], var5[var15], var6[var15], var3[var18], var4[var18], var21, var24)) {
                                this.ㅤ࣪ࣴ࣪[var15] = 2;
                                this.ㅤࣲࣵࣴ[var15] = var18;
                            }
                        }
                    }
                }
            }
        }
    }

    private static boolean ㅤࣺ࣬ࣾ(float var0, float var1, float var2, float var3, float var4, float var5) {
        var4 -= var2;
        var5 -= var3;
        float var6;
        if ((var6 = var4 * var4 + var5 * var5) <= 0.0F) {
            return false;
        }

        float var7;
        return Math.abs((var0 - var2) * var5 - (var1 - var3) * var4) > 0.01F * (float)Math.sqrt(var6)
            ? false
            : (var7 = ((var0 - var2) * var4 + (var1 - var3) * var5) / var6) > 1.0E-4F && var7 < 0.9999F;
    }

    private static boolean ㅤࣦࣵࣥ(float var0, float var1, float var2, float var3, float var4, float var5, float var6, float var7) {
        var0 = var2 - var0;
        var1 = var3 - var1;
        var2 = var6 - var4;
        var3 = var7 - var5;
        return Math.abs(var0 * var3 - var1 * var2) <= 0.01F * (float)Math.sqrt((var0 * var0 + var1 * var1) * (var2 * var2 + var3 * var3))
            && var0 * var2 + var1 * var3 > 0.0F;
    }

    private static double ㅤࣦࣵࣥ(ㅤࣽ࣬ࣨ var0, double var1, double var3) {
        double var5 = 1.0 / Math.max(Math.abs(var1), Math.abs(var3));
        if (!var0.ㅤ࣯ࣴ࣪()) {
            return var5;
        }

        double var7 = 0.0;
        double var9 = var5;

        for (int var13 = 0; var13 < 12; var13++) {
            double var11 = (var7 + var9) / 2.0;
            if (var0.ㅤࣦࣵࣥ(var11 * var1, var11 * var3)) {
                var7 = var11;
            } else {
                var9 = var11;
            }
        }

        return var7;
    }

    @OnlyIn(Dist.CLIENT)
    public void draw(CanvasPainter var1, @Nullable CanvasItem var2) {
        if (this.ㅤࣲ࣮ࣤ.ㅤࣦࣨࣻ.length != 0) {
            GuiGraphics var10 = var1.graphics();
            this.ㅤࣶࣾࣷ.begin(var10, this.ㅤࣶࣵࣤ);
            this.ㅤࣲ࣮ࣤ.ㅤࣦࣵࣥ(this.ㅤࣶࣾࣷ);
            ㅤࣣࣴ࣬ var3 = this.ㅤࣲ࣮ࣤ.ㅤࣺ࣬ࣾ();
            QuestBookStyle var4 = QuestBookStyle.ㅤࣦࣵࣥ();
            double var6 = 24.0 * var3.ㅤ࣭ࣤࣳ;
            double var8;
            int var5 = (int)Math.ceil(var8 = Math.max(1.0, var4.ㅤࣣࣸࣳ() * var6));
            int var15 = ㅤࣦࣵࣥ(var4, var5);
            float var7 = (float)(var8 / var5);
            Quest var16 = this.ㅤࣲࣦࣵ.get();
            ㅤ࣯ࣤࣸ var12;
            Quest var13 = var2 instanceof ㅤ࣯ࣤࣸ ? (var12 = (ㅤ࣯ࣤࣸ)var2).ㅤ࣫ࣼࣴ : null;
            this.ㅤࣦࣵࣥ(var3, var4, var5, var16, var13);
            int var14 = this.ㅤࣴ࣫ࣧ[1];
            int var17 = this.ㅤࣴ࣫ࣧ[2];
            if (var14 + var17 == 0) {
                this.ㅤࣶࣾࣷ.end();
            } else {
                var10.flush();
                Matrix4f var11 = var10.pose().last().pose();
                if (var14 > 0) {
                    this.ㅤࣦࣵࣥ(var11, var3, var4, (byte)1, var5, var15, var7, var4.ㅤࣹࣼࣻ());
                }

                if (var17 > 0) {
                    this.ㅤࣦࣵࣥ(var11, var3, var4, (byte)2, var5, var15, var7, var4.ㅤ࣯ࣥ࣪());
                }

                this.ㅤࣶࣾࣷ.end();
            }
        }
    }

    private void ㅤࣦࣵࣥ(ㅤࣣࣴ࣬ var1, QuestBookStyle var2, int var3, @Nullable Quest var4, @Nullable Quest var5) {
        ObjectArrayList var6 = this.ㅤࣲ࣮ࣤ.ㅤ࣮࣭ࣺ;
        int var7 = this.ㅤࣦࣵࣥ(var2).lineCompleted();
        int var8 = this.ㅤࣦࣵࣥ(var2).lineDefault();
        int var9 = this.ㅤࣦࣵࣥ(var2).lineRequires();
        int var10 = this.ㅤࣦࣵࣥ(var2).lineRequiredFor();
        int var11 = this.ㅤࣦࣵࣥ(var2).lineChevron();
        int var12 = var2.ㅤࣺࣸࣥ();
        int var13 = var2.ㅤࣩࣶࣷ();
        int var14;
        int var15 = QuestBookStyle.ㅤࣺ࣬ࣾ(var14 = this.ㅤࣲ࣮ࣤ.ㅤࣺ࣬ࣾ ? var2.ㅤ࣮ࣹࣴ() : this.ㅤࣦࣵࣥ(var2).lineUnderlay(), var12);
        int var16 = var2.ㅤࣩࣺ࣮();
        boolean var17 = !this.ㅤࣦࣵࣥ();
        double var18 = var1.ㅤ࣭ࣤࣳ;
        double var20 = var3 + 2 * var2.ㅤ࣭ࣥࣽ() + 2;
        double var22 = var1.ㅤࣹࣦ࣪ - var20;
        double var24 = var1.ㅤࣲࣶࣥ - var20;
        double var26 = var1.ㅤࣩࣴࣻ + var20;
        double var28 = var1.ㅤ࣮ࣽࣨ + var20;

        for (int var42 = 0; var42 < 3; var42++) {
            this.ㅤࣴ࣫ࣧ[var42] = this.ㅤ࣭ࣺࣧ[var42] = 0;
        }

        for (int var43 = 0; var43 < this.ㅤࣳࣥࣸ.length; var43++) {
            this.ㅤࣳࣥࣸ[var43] = 0;
            this.ㅤࣰࣦࣸ[var43] = 0;
            ㅤ࣯ࣤࣸ var45 = (ㅤ࣯ࣤࣸ)var6.get(this.ㅤࣲ࣮ࣤ.ㅤࣦࣨࣻ[var43]);
            ㅤ࣯ࣤࣸ var48 = (ㅤ࣯ࣤࣸ)var6.get(this.ㅤࣲ࣮ࣤ.ㅤ࣯ࣴ࣪[var43]);
            if (var45.ㅤࣶࣾࣷ && var48.ㅤࣶࣾࣷ && !var48.ㅤ࣫ࣼࣴ.ㅤࣲ࣮࣭()) {
                int var21 = ㅤࣦࣵࣥ(var45.ㅤ࣫ࣼࣴ, var4, var5);
                int var30 = ㅤࣦࣵࣥ(var48.ㅤ࣫ࣼࣴ, var4, var5);
                if (!var45.ㅤ࣫ࣼࣴ.ㅤࣦࣻࣧ() || (var21 || var30) && var45.ㅤ࣫ࣼࣴ == var5) {
                    int var31 = var14;
                    boolean var33 = false;
                    byte var32;
                    if ((var21 || var30) && !var45.ㅤ࣫ࣼࣴ.ㅤࣦࣻࣧ()) {
                        var32 = 2;
                        var30 = var21 = var21 ? var9 : var10;
                    } else {
                        var32 = 1;
                        var30 = (var33 = !this.ㅤࣲ࣮ࣤ.ㅤࣹࣳࣷ[var43]) ? (this.ㅤࣲ࣮ࣤ.ㅤࣱࣳࣥ[var43] ? -3562969 : var8) : var7;
                        var21 = var33 && this.ㅤࣲ࣮ࣤ.ㅤࣥࣼࣷ[var43] && !this.ㅤࣲ࣮ࣤ.ㅤࣱࣳࣥ[var43] ? -11565370 : var30;
                        if (this.ㅤࣲ࣮ࣤ.ㅤࣲ࣯ࣣ[var43]) {
                            var21 = QuestBookStyle.ㅤࣺ࣬ࣾ(var21, var12);
                            var30 = QuestBookStyle.ㅤࣺ࣬ࣾ(var30, var12);
                            var31 = var15;
                        }
                    }

                    float var34 = var48.ㅤ࣮࣮ࣷ;
                    float var35 = var48.ㅤࣲࣹ࣬;
                    float var36 = var45.ㅤ࣮࣮ࣷ;
                    float var37 = var45.ㅤࣲࣹ࣬;
                    if (!(Math.max(var34, var36) < var22)
                        && !(Math.min(var34, var36) > var26)
                        && !(Math.max(var35, var37) < var24)
                        && !(Math.min(var35, var37) > var28)) {
                        double var38 = this.ㅤ࣬ࣻࣤ[var43] * var18 + Math.max(1.0, ㅤࣴࣻࣵ.ㅤࣲ࣯ࣣ(var48.ㅤࣺ࣪ࣼ));
                        double var40 = this.ㅤࣶࣻࣧ[var43] * var18 + Math.max(1.0, ㅤࣴࣻࣵ.ㅤࣲ࣯ࣣ(var45.ㅤࣺ࣪ࣼ));
                        boolean var49 = var48.ㅤࣶࣵࣤ.ㅤ࣯ࣴ࣪();
                        boolean var46 = var45.ㅤࣶࣵࣤ.ㅤ࣯ࣴ࣪();
                        if (this.ㅤࣦࣻࣧ[var43] != 0 && this.ㅤࣺ࣬ࣾ(var43, var34, var35, var36, var37, var38, var40, var49, var46)
                            || this.ㅤࣦࣵࣥ(var43, var34, var35, var36, var37, var38, var40, var49, var46)) {
                            int var47 = var3 < var16 ? 0 : 1;
                            this.ㅤࣳࣥࣸ[var43] = var32;
                            this.ㅤࣺ࣪ࣼ[var43] = (byte)var47;
                            this.ㅤࣶࣹࣳ[var43] = var30;
                            this.ㅤ࣯࣫ࣼ[var43] = var17 ? var21 : QuestBookStyle.ㅤࣦࣵࣥ(var21, var13);
                            this.ㅤࣣࣻ࣬[var43] = var21;
                            this.ㅤࣩࣨࣴ[var43] = var31;
                            boolean var50 = var33 || var17;
                            this.ㅤ࣮࣮ࣷ[var43] = var50 ? var11 : this.ㅤ࣯࣫ࣼ[var43];
                            this.ㅤࣲࣹ࣬[var43] = var50 ? var11 : var21;
                            this.ㅤࣴ࣫ࣧ[var32]++;
                            if (var47 == 1) {
                                this.ㅤ࣭ࣺࣧ[var32]++;
                            }
                        }
                    }
                }
            }
        }

        for (int var44 = 0; var44 < this.ㅤࣳࣥࣸ.length; var44++) {
            if (this.ㅤࣳࣥࣸ[var44] != 0 && this.ㅤ࣪ࣴ࣪[var44] != 0 && !(this.ㅤࣰࣱࣽ[var44] <= 0.0F) && this.ㅤࣦࣵࣥ(var44, this.ㅤࣲࣵࣴ[var44])) {
                this.ㅤࣰࣦࣸ[var44] = this.ㅤ࣪ࣴ࣪[var44];
                if (this.ㅤ࣪ࣴ࣪[var44] == 1) {
                    this.ㅤࣣࣾࣤ[var44] = this.ㅤࣰࣹࣳ[var44];
                    this.ㅤࣶࣶ࣫[var44] = this.ㅤࣲࣺ࣬[var44];
                    this.ㅤࣰࣱࣽ[var44] = 0.0F;
                } else {
                    this.ㅤࣣࣾࣤ[var44] = this.ㅤࣥࣨࣻ[var44];
                    this.ㅤࣶࣶ࣫[var44] = this.ㅤ࣯ࣸࣨ[var44];
                    this.ㅤࣣࣸࣴ[var44] = this.ㅤࣣࣸࣴ[var44] + this.ㅤࣼࣨࣽ[var44];
                    this.ㅤࣾࣼࣼ[var44] = this.ㅤࣲ࣮࣭[var44];
                    this.ㅤ࣮ࣩࣳ[var44] = this.ㅤࣧࣼࣤ[var44];
                    this.ㅤࣥࣨࣻ[var44] = this.ㅤࣰࣹࣳ[var44];
                    this.ㅤ࣯ࣸࣨ[var44] = this.ㅤࣲࣺ࣬[var44];
                    this.ㅤࣼࣨࣽ[var44] = this.ㅤࣰࣱࣽ[var44];
                    this.ㅤࣰࣱࣽ[var44] = 0.0F;
                }
            }
        }
    }

    private boolean ㅤࣦࣵࣥ(int var1, int var2) {
        if (this.ㅤࣳࣥࣸ[var2] == 0) {
            return false;
        } else {
            return this.ㅤࣳࣥࣸ[var2] == 2 && this.ㅤࣳࣥࣸ[var1] == 1 ? true : this.ㅤࣳࣥࣸ[var2] == this.ㅤࣳࣥࣸ[var1] && this.ㅤࣶࣹࣳ[var2] == this.ㅤࣶࣹࣳ[var1];
        }
    }

    private boolean ㅤࣦࣵࣥ(int var1, float var2, float var3, float var4, float var5, double var6, double var8, boolean var10, boolean var11) {
        boolean var12;
        boolean var13 = !(var12 = Math.abs(var3 - var5) <= 1.0F) && Math.abs(var2 - var4) <= 1.0F;
        if (var12) {
            var3 = var5 = (var3 + var5) / 2.0F;
        } else if (var13) {
            var2 = var4 = (var2 + var4) / 2.0F;
        }

        var4 -= var2;
        var5 -= var3;
        float var19;
        if (!((var19 = (float)Math.sqrt(var4 * var4 + var5 * var5)) <= 0.0F) && !(var6 + var8 >= var19)) {
            float var18 = var10 ? 0.0F : (float)var6;
            float var7 = var11 ? var19 : (float)(var19 - var8);
            var4 /= var19;
            var5 /= var19;
            this.ㅤࣾࣼࣼ[var1] = var2 + var4 * var18;
            this.ㅤ࣮ࣩࣳ[var1] = var3 + var5 * var18;
            this.ㅤࣥࣨࣻ[var1] = var4;
            this.ㅤ࣯ࣸࣨ[var1] = var5;
            this.ㅤࣼࣨࣽ[var1] = var7 - var18;
            this.ㅤࣰࣱࣽ[var1] = 0.0F;
            this.ㅤࣣࣸࣴ[var1] = var18;
            return true;
        } else {
            return false;
        }
    }

    private boolean ㅤࣺ࣬ࣾ(int var1, float var2, float var3, float var4, float var5, double var6, double var8, boolean var10, boolean var11) {
        boolean var12 = this.ㅤࣦࣻࣧ[var1] == 1;
        boolean var13 = Math.abs(var4 - var2) > Math.abs(var5 - var3);
        float var14 = var4 - var2;
        float var15 = var5 - var3;
        float var16 = Math.abs(var14);
        float var17 = Math.abs(var15);
        if (!(Math.min(var16, var17) <= 1.0F) && !(Math.abs(var16 - var17) <= 1.0F)) {
            var14 = Math.signum(var14);
            var15 = Math.signum(var15);
            float var20;
            float var21;
            if (var13) {
                var21 = var12 ? var2 + var14 * var17 : var4 - var14 * var17;
                var20 = var12 ? var5 : var3;
            } else {
                var21 = var12 ? var4 : var2;
                var20 = var12 ? var3 + var15 * var16 : var5 - var15 * var16;
            }

            var14 = (float)Math.hypot(var21 - var2, var20 - var3);
            var15 = (float)Math.hypot(var4 - var21, var5 - var20);
            if (!(var6 >= var14) && !(var8 >= var15)) {
                float var18 = var10 ? 0.0F : (float)var6;
                float var7 = var11 ? 0.0F : (float)var8;
                float var19 = (var21 - var2) / var14;
                float var9 = (var20 - var3) / var14;
                this.ㅤࣾࣼࣼ[var1] = var2 + var19 * var18;
                this.ㅤ࣮ࣩࣳ[var1] = var3 + var9 * var18;
                this.ㅤࣥࣨࣻ[var1] = var19;
                this.ㅤ࣯ࣸࣨ[var1] = var9;
                this.ㅤࣼࣨࣽ[var1] = var14 - var18;
                this.ㅤࣲ࣮࣭[var1] = var21;
                this.ㅤࣧࣼࣤ[var1] = var20;
                this.ㅤࣰࣹࣳ[var1] = (var4 - var21) / var15;
                this.ㅤࣲࣺ࣬[var1] = (var5 - var20) / var15;
                this.ㅤࣰࣱࣽ[var1] = var15 - var7;
                this.ㅤࣣࣸࣴ[var1] = var18;
                return true;
            } else {
                return false;
            }
        } else {
            return false;
        }
    }

    private boolean ㅤࣦࣵࣥ() {
        return QuestBookSession.ㅤࣺ࣬ࣾ() || this.ㅤࣲ࣮ࣤ.ㅤࣺ࣬ࣾ;
    }

    private QuestBookStyle.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(QuestBookStyle var1) {
        return var1.ㅤࣺ࣬ࣾ(this.ㅤࣦࣵࣥ());
    }

    private void ㅤࣦࣵࣥ(Matrix4f var1, ㅤࣣࣴ࣬ var2, QuestBookStyle var3, byte var4, int var5, int var6, float var7, double var8) {
        int var10 = Math.max(0, var3.ㅤ࣭ࣥࣽ());
        float var11 = var5 * var7 / 2.0F;
        if ((this.ㅤࣲ࣮ࣤ.ㅤࣺ࣬ࣾ ? var3.ㅤ࣮ࣹࣴ() : this.ㅤࣦࣵࣥ(var3).lineUnderlay()) >>> 24 != 0) {
            this.ㅤࣦࣵࣥ(var1, var2, ㅤࣶࣾࣾ.ㅤࣦࣵࣥ(var5 + 2 * var10), var4, (byte)0, 0.0, var7, var11);
        }

        if (!this.ㅤࣲ࣮ࣤ.ㅤࣦࣵࣥ.ㅤࣰࣥࣳ().isEmpty()) {
            float[] var14 = ㅤࣰࣥࣳ;
            var10 = ㅤࣰࣥࣳ.length;

            for (int var12 = 0; var12 < var10; var12++) {
                float var13 = var14[var12];
                this.ㅤࣦࣵࣥ(var1, var2, ㅤࣶࣾࣾ.ㅤࣦࣵࣥ(Math.round(var5 * var13)), var4, (byte)6, 0.0, var7, var11);
            }
        }

        boolean var15 = this.ㅤࣦࣵࣥ();
        this.ㅤࣦࣵࣥ(var1, var2, var15 ? ㅤࣶࣾࣾ.ㅤࣦࣵࣥ(var5, var6, false) : ㅤࣶࣾࣾ.ㅤࣦࣵࣥ(var5), var4, (byte)2, 0.0, var7, var11);
        if (this.ㅤ࣭ࣺࣧ[var4] > 0) {
            this.ㅤࣦࣵࣥ(var1, var2, ㅤࣶࣾࣾ.ㅤࣦࣵࣥ(var5, var6, true), var4, (byte)4, ㅤࣦࣵࣥ(var8), var7, var11);
        }
    }

    private void ㅤࣦࣵࣥ(Matrix4f var1, ㅤࣣࣴ࣬ var2, ㅤࣶࣾࣾ.ㅤ࣯ࣩࣥ var3, byte var4, byte var5, double var6, float var8, float var9) {
        BufferBuilder var10 = null;
        float var11 = var3.extent() * var8 / 2.0F;
        double var12 = var3.span() * var8;

        for (int var38 = 0; var38 < this.ㅤࣳࣥࣸ.length; var38++) {
            if (this.ㅤࣳࣥࣸ[var38] == var4 && ㅤࣦࣵࣥ(this.ㅤࣺ࣪ࣼ[var38], var5) && (var5 != 6 || this.ㅤࣲ࣮ࣤ.ㅤࣱࣳࣥ[var38])) {
                if (var10 == null) {
                    var10 = ㅤࣺ࣬ࣾ();
                }

                int var14;
                int var15;
                if (var5 == 0) {
                    var14 = var15 = this.ㅤࣩࣨࣴ[var38];
                } else if (var5 == 6) {
                    var14 = var15 = (this.ㅤࣣࣻ࣬[var38] >>> 24) * 30 / 255 << 24 | this.ㅤࣣࣻ࣬[var38] & 16777215;
                } else if (var5 == 4) {
                    var14 = this.ㅤ࣮࣮ࣷ[var38];
                    var15 = this.ㅤࣲࣹ࣬[var38];
                } else {
                    var14 = this.ㅤ࣯࣫ࣼ[var38];
                    var15 = this.ㅤࣣࣻ࣬[var38];
                }

                float var16;
                float var17;
                if (var3.span() == 1) {
                    var17 = 0.5F;
                    var16 = 0.5F;
                } else {
                    double var19;
                    double var21 = Math.floor(var19 = this.ㅤࣣࣸࣴ[var38] / var12 - var6);
                    var16 = (float)(var19 - var21);
                    var17 = (float)(var19 + (this.ㅤࣼࣨࣽ[var38] + this.ㅤࣰࣱࣽ[var38]) / var12 - var21);
                }

                float var39 = this.ㅤࣥࣨࣻ[var38];
                float var20;
                float var40 = -(var20 = this.ㅤ࣯ࣸࣨ[var38]) * var11;
                float var22 = var39 * var11;
                float var18 = this.ㅤࣾࣼࣼ[var38];
                float var23 = this.ㅤ࣮ࣩࣳ[var38];
                if (this.ㅤࣰࣱࣽ[var38] <= 0.0F) {
                    float var24 = var18 + var39 * this.ㅤࣼࣨࣽ[var38];
                    float var25 = var23 + var20 * this.ㅤࣼࣨࣽ[var38];
                    float var26 = 0.0F;
                    float var27 = 0.0F;
                    float var28 = 0.0F;
                    float var29 = 0.0F;
                    if (this.ㅤࣰࣦࣸ[var38] != 0) {
                        boolean var30;
                        float var31 = (var30 = this.ㅤࣰࣦࣸ[var38] == 1) ? -var39 : var39;
                        float var32 = var30 ? -var20 : var20;
                        float var33 = -this.ㅤࣶࣶ࣫[var38];
                        float var34 = this.ㅤࣣࣾࣤ[var38];
                        if (var33 * var31 + var34 * var32 < 0.0F) {
                            var33 = -var33;
                            var34 = -var34;
                        }

                        float var35 = var33 * var31 + var34 * var32;
                        float var36 = var33 * var40 + var34 * var22;
                        if (var35 > 0.1F) {
                            float var37 = (var9 + var36) / var35;
                            var35 = (var9 - var36) / var35;
                            if (var30) {
                                var28 = -var37;
                                var29 = -var35;
                            } else {
                                var26 = var37;
                                var27 = var35;
                            }
                        }
                    }

                    float var47 = this.ㅤࣼࣨࣽ[var38] > 0.0F ? (var17 - var16) / this.ㅤࣼࣨࣽ[var38] : 0.0F;
                    ㅤࣦࣵࣥ(var10, var1, var2, var18 - var40 + var39 * var26, var23 - var22 + var20 * var26, var14, var16 + var47 * var26, 0.0F);
                    ㅤࣦࣵࣥ(var10, var1, var2, var18 + var40 + var39 * var27, var23 + var22 + var20 * var27, var14, var16 + var47 * var27, 1.0F);
                    ㅤࣦࣵࣥ(var10, var1, var2, var24 + var40 + var39 * var29, var25 + var22 + var20 * var29, var15, var17 + var47 * var29, 1.0F);
                    ㅤࣦࣵࣥ(var10, var1, var2, var24 - var40 + var39 * var28, var25 - var22 + var20 * var28, var15, var17 + var47 * var28, 0.0F);
                } else {
                    float var41 = this.ㅤࣼࣨࣽ[var38] / (this.ㅤࣼࣨࣽ[var38] + this.ㅤࣰࣱࣽ[var38]);
                    float var42 = var16 + (var17 - var16) * var41;
                    int var43 = ㅤࣦࣵࣥ(var14, var15, var41);
                    float var44 = this.ㅤࣰࣹࣳ[var38];
                    float var45;
                    float var46 = -(var45 = this.ㅤࣲࣺ࣬[var38]) * var11;
                    float var48 = var44 * var11;
                    float var49 = this.ㅤࣲ࣮࣭[var38];
                    float var50 = this.ㅤࣧࣼࣤ[var38];
                    float var51 = var40 + var46;
                    float var53 = var22 + var48;
                    float var56 = (float)Math.sqrt(var51 * var51 + var53 * var53);
                    float var58 = var11 * var11 / ((var51 * var40 + var53 * var22) / var56);
                    var51 = var51 / var56 * var58;
                    var53 = var53 / var56 * var58;
                    float var59 = var49 + var44 * this.ㅤࣰࣱࣽ[var38];
                    var56 = var50 + var45 * this.ㅤࣰࣱࣽ[var38];
                    ㅤࣦࣵࣥ(var10, var1, var2, var18 - var40, var23 - var22, var14, var16, 0.0F);
                    ㅤࣦࣵࣥ(var10, var1, var2, var18 + var40, var23 + var22, var14, var16, 1.0F);
                    ㅤࣦࣵࣥ(var10, var1, var2, var49 + var51, var50 + var53, var43, var42, 1.0F);
                    ㅤࣦࣵࣥ(var10, var1, var2, var49 - var51, var50 - var53, var43, var42, 0.0F);
                    ㅤࣦࣵࣥ(var10, var1, var2, var49 - var51, var50 - var53, var43, var42, 0.0F);
                    ㅤࣦࣵࣥ(var10, var1, var2, var49 + var51, var50 + var53, var43, var42, 1.0F);
                    ㅤࣦࣵࣥ(var10, var1, var2, var59 + var46, var56 + var48, var15, var17, 1.0F);
                    ㅤࣦࣵࣥ(var10, var1, var2, var59 - var46, var56 - var48, var15, var17, 0.0F);
                }
            }
        }

        ㅤࣦࣵࣥ(var10, var3);
    }

    private static boolean ㅤࣦࣵࣥ(byte var0, byte var1) {
        switch (var1) {
            case 0:
            case 2:
            case 6:
                return true;
            default:
                return var0 == 1;
        }
    }

    private static BufferBuilder ㅤࣺ࣬ࣾ() {
        BufferBuilder var0;
        (var0 = Tesselator.getInstance().getBuilder()).begin(Mode.QUADS, DefaultVertexFormat.POSITION_COLOR_TEX);
        return var0;
    }

    private static void ㅤࣦࣵࣥ(@Nullable BufferBuilder var0, ㅤࣶࣾࣾ.ㅤ࣯ࣩࣥ var1) {
        if (var0 != null) {
            var1.ㅤࣦࣵࣥ();
            RenderSystem.setShader(GameRenderer::getPositionColorTexShader);
            RenderSystem.enableBlend();
            RenderSystem.defaultBlendFunc();
            BufferUploader.drawWithShader(var0.end());
            RenderSystem.disableBlend();
        }
    }

    private static void ㅤࣦࣵࣥ(BufferBuilder var0, Matrix4f var1, ㅤࣣࣴ࣬ var2, float var3, float var4, int var5, float var6, float var7) {
        var0.vertex(var1, var2.ㅤࣥࣼࣷ(var3), var2.ㅤࣹࣳࣷ(var4), 0.0F)
            .color(var5 >> 16 & 0xFF, var5 >> 8 & 0xFF, var5 & 0xFF, var5 >>> 24)
            .uv(var6, var7)
            .endVertex();
    }

    private static int ㅤࣦࣵࣥ(QuestBookStyle var0, int var1) {
        return Math.max(2, (int)Math.round(var0.ㅤࣣࣸࣥ() * var1));
    }

    private static double ㅤࣦࣵࣥ(double var0) {
        if (var0 == 0.0) {
            return 0.0;
        }

        double var10000 = UIClock.millis() / 1000.0 * var0;
        return var10000 - Math.floor(var10000);
    }

    private static int ㅤࣦࣵࣥ(int var0, int var1, float var2) {
        int var3 = ㅤࣺ࣬ࣾ(var0 >>> 24, var1 >>> 24, var2);
        int var4 = ㅤࣺ࣬ࣾ(var0 >> 16 & 0xFF, var1 >> 16 & 0xFF, var2);
        int var5 = ㅤࣺ࣬ࣾ(var0 >> 8 & 0xFF, var1 >> 8 & 0xFF, var2);
        var0 = ㅤࣺ࣬ࣾ(var0 & 0xFF, var1 & 0xFF, var2);
        return var3 << 24 | var4 << 16 | var5 << 8 | var0;
    }

    private static int ㅤࣺ࣬ࣾ(int var0, int var1, float var2) {
        return Math.round(var0 + (var1 - var0) * var2);
    }

    private static boolean ㅤࣦࣵࣥ(Quest var0, @Nullable Quest var1, @Nullable Quest var2) {
        return var0 == var1 || var0 == var2;
    }
}
