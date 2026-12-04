package com.gtolib;

import com.gregtechceu.gtceu.uipro.canvas.CanvasItem;
import com.gregtechceu.gtceu.uipro.canvas.CanvasLayer;
import com.gregtechceu.gtceu.uipro.canvas.CanvasPainter;
import com.gregtechceu.gtceu.uipro.canvas.CanvasRect;
import com.gregtechceu.gtceu.uipro.canvas.ScreenPen;
import com.gregtechceu.gtceu.uipro.view.PlanarView;
import com.gtolib.api.quest.Quest;
import com.gtolib.quest.client.book.QuestBookSession;
import com.gtolib.quest.client.book.QuestBookStyle;
import com.gtolib.quest.client.book.QuestIconRenderer;
import com.mojang.blaze3d.vertex.PoseStack;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import java.util.Arrays;
import java.util.function.Supplier;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import org.jetbrains.annotations.Nullable;
import org.joml.Matrix4f;

@OnlyIn(Dist.CLIENT)
final class ㅤࣱ࣬ࣻ implements CanvasLayer {
    private static final int ㅤࣦࣵࣥ = 4;
    private static final int ㅤࣺ࣬ࣾ = 2;
    private static final double ㅤ࣮࣭ࣺ = 0.003;
    private static final float ㅤࣦࣨࣻ = 128.0F;
    private static final int ㅤ࣯ࣴ࣪ = 40;
    private final ㅤࣲࣤ࣪ ㅤࣱࣳࣥ;
    private final PlanarView ㅤࣥࣼࣷ;
    private final Supplier<Quest> ㅤࣹࣳࣷ;
    private final ScreenPen ㅤࣲ࣯ࣣ = new ScreenPen();
    private final ㅤࣴࣻࣵ.ㅤࣩࣸࣻ ㅤࣲࣦࣻ = new ㅤࣴࣻࣵ.ㅤࣩࣸࣻ();
    private final QuestIconRenderer.ㅤࣩࣶࣤ ㅤ࣭ࣤࣳ = new QuestIconRenderer.ㅤࣩࣶࣤ();
    private final int[] ㅤࣰࣥࣳ = new int[3];
    private final int[] ㅤ࣭ࣩࣶ = new int[3];
    private final int[] ㅤࣹࣦ࣪ = new int[3];
    private final int[] ㅤࣲࣶࣥ = new int[3];
    private int[] ㅤࣩࣴࣻ = new int[16];
    private int ㅤ࣮ࣽࣨ;
    private int ㅤࣹ࣪ࣵ;

    ㅤࣱ࣬ࣻ(ㅤࣲࣤ࣪ var1, PlanarView var2, Supplier<Quest> var3) {
        this.ㅤࣱࣳࣥ = var1;
        this.ㅤࣥࣼࣷ = var2;
        this.ㅤࣹࣳࣷ = var3;
    }

    @OnlyIn(Dist.CLIENT)
    public void draw(CanvasPainter var1, @Nullable CanvasItem var2) {
        int var3 = this.ㅤࣱࣳࣥ.ㅤ࣭ࣤࣳ;
        if (this.ㅤࣱࣳࣥ.ㅤ࣭ࣤࣳ != 0) {
            GuiGraphics var40 = var1.graphics();
            this.ㅤࣲ࣯ࣣ.begin(var40, this.ㅤࣥࣼࣷ);
            this.ㅤࣱࣳࣥ.ㅤࣦࣵࣥ(this.ㅤࣲ࣯ࣣ);
            ㅤࣣࣴ࣬ var4 = this.ㅤࣱࣳࣥ.ㅤࣺ࣬ࣾ();
            QuestBookStyle var5;
            QuestBookStyle.ㅤࣩࣸࣻ var6 = (var5 = QuestBookStyle.ㅤࣦࣵࣥ()).ㅤࣺ࣬ࣾ(QuestBookSession.ㅤࣺ࣬ࣾ() || this.ㅤࣱࣳࣥ.ㅤࣺ࣬ࣾ);
            long var8 = this.ㅤࣱࣳࣥ.ㅤࣦࣵࣥ().ㅤࣥࣼࣷ();
            ObjectArrayList var7 = this.ㅤࣱࣳࣥ.ㅤ࣮࣭ࣺ;
            int[] var10 = this.ㅤࣱࣳࣥ.ㅤࣲࣦࣻ;
            Matrix4f var11 = var40.pose().last().pose();
            Quest var12 = this.ㅤࣹࣳࣷ.get();
            int var13 = 0;

            for (int var14 = 0; var14 < var3; var14++) {
                ㅤ࣯ࣤࣸ var15;
                (var15 = (ㅤ࣯ࣤࣸ)var7.get(var10[var14])).ㅤࣣࣾࣤ = null;
                if (var15.ㅤࣶࣵࣤ.ㅤ࣯ࣴ࣪() && var15.ㅤࣺ࣪ࣼ < 4 && var15.ㅤࣺ࣬ࣾ(var4)) {
                    var13 = Math.max(2, var15.ㅤࣺ࣪ࣼ);
                    int var16 = (int)Math.round(var15.ㅤࣣࣻ࣬ - var13 / 2.0);
                    int var17 = (int)Math.round(var15.ㅤࣩࣨࣴ - var13 / 2.0);
                    ㅤࣶࣤ࣫.ㅤࣦࣵࣥ(var40, var4, var16, var17, var16 + var13, var17 + var13, ㅤࣺࣸࣳ.ㅤࣦࣵࣥ(var5, var6, var15.ㅤ࣬ࣻࣤ) | 0xFF000000);
                    var13 = 1;
                }
            }

            if (var13) {
                var40.flush();
            }

            boolean var44 = this.ㅤࣱࣳࣥ.ㅤࣺ࣬ࣾ;
            int var45 = this.ㅤࣱࣳࣥ.ㅤࣺ࣬ࣾ ? var5.ㅤࣣࣾࣤ() : 255;
            var13 = ㅤࣺ࣬ࣾ(var6.nodeFillTop(), var45);
            int var48 = ㅤࣺ࣬ࣾ(var6.nodeFillBottom(), var45);
            int var50 = var44 ? Math.max(var45, var5.ㅤࣶࣶ࣫()) : 255;
            int var18 = ㅤࣺ࣬ࣾ(var6.nodeFillLockedTop(), var50);
            int var19 = ㅤࣺ࣬ࣾ(var6.nodeFillLockedBottom(), var50);
            int var20 = ㅤࣺ࣬ࣾ(var6.nodeFillCompletedTop(), var45);
            int var21 = ㅤࣺ࣬ࣾ(var6.nodeFillCompletedBottom(), var45);
            int var22 = ㅤࣺ࣬ࣾ(var6.nodeFillTechTop(), var45);
            var45 = ㅤࣺ࣬ࣾ(var6.nodeFillTechBottom(), var45);
            int var23 = ㅤࣺ࣬ࣾ(var6.nodeFillTechLockedTop(), var50);
            var50 = ㅤࣺ࣬ࣾ(var6.nodeFillTechLockedBottom(), var50);
            this.ㅤࣦࣵࣥ((byte)0, var13, var48, var18, var19);
            this.ㅤࣦࣵࣥ((byte)1, var22, var45, var23, var50);
            this.ㅤࣦࣵࣥ((byte)2, -3562969);
            var13 = var6.nodeInnerTop();
            var45 = var6.nodeInnerBottom();
            var48 = var6.nodeShadow();
            var50 = var6.nodeOuter();
            var18 = var6.nodeDimOverlay();
            var19 = var6.nodeHoverWash();
            var22 = var5.ㅤࣣ࣮ࣾ();
            double var35 = var5.ㅤࣣࣷ࣬();
            double var37 = var4.ㅤࣹࣳࣷ;
            float var56 = Math.min(1.0F, 128.0F / var3);
            this.ㅤࣱࣳࣥ.ㅤࣦࣵࣥ(var4);
            int var24 = ++this.ㅤࣹ࣪ࣵ;
            this.ㅤ࣮ࣽࣨ = 0;

            for (int var25 = 0; var25 < var3; var25++) {
                ㅤ࣯ࣤࣸ var26;
                if ((var26 = (ㅤ࣯ࣤࣸ)var7.get(var10[var25])).ㅤࣺ࣬ࣾ(var4)) {
                    if ((this.ㅤ࣭ࣤࣳ.ㅤࣦࣵࣥ() > 0 || this.ㅤ࣮ࣽࣨ > 0) && this.ㅤࣦࣵࣥ(var26, var24)) {
                        this.ㅤࣦࣵࣥ(var11, var4, var5, var6, var44, var18, var19, var2);
                        var24 = ++this.ㅤࣹ࣪ࣵ;
                    }

                    int var27 = var26.ㅤࣺ࣪ࣼ;
                    float var28 = var26.ㅤࣣࣻ࣬;
                    float var29 = var26.ㅤࣩࣨࣴ;
                    int var30 = var26.ㅤ࣬ࣻࣤ;
                    boolean var31;
                    int var32 = (var31 = var26.ㅤ࣬ࣻࣤ == 3) ? 2 : 1;
                    int var33 = ㅤࣦࣵࣥ(var5, var6, var44, (byte)var30);
                    ㅤࣴࣻࣵ.ㅤ࣯ࣩࣥ var34 = null;
                    if (var26.ㅤࣶࣵࣤ.ㅤ࣯ࣴ࣪() && var27 >= 4) {
                        var34 = ㅤࣴࣻࣵ.ㅤࣦࣵࣥ(var26.ㅤࣶࣵࣤ, var27);
                        var26.ㅤࣣࣾࣤ = var34;
                        boolean var39 = var30 == 0;
                        this.ㅤࣲࣦࣻ.ㅤࣦࣵࣥ(var11, var4, var34, 4, var28, var29 + ㅤࣴࣻࣵ.ㅤ࣯ࣴ࣪(var27), var27, var48);
                        this.ㅤࣲࣦࣻ.ㅤࣦࣵࣥ(var11, var4, var34, 3, var28, var29, var27, var50);
                        this.ㅤࣲࣦࣻ
                            .ㅤࣦࣵࣥ(
                                var11,
                                var4,
                                var34,
                                0,
                                var28,
                                var29,
                                var27,
                                var39 ? var20 : (var31 ? this.ㅤࣹࣦ࣪[var26.ㅤࣱࣾࣧ] : this.ㅤࣰࣥࣳ[var26.ㅤࣱࣾࣧ]),
                                var39 ? var21 : (var31 ? this.ㅤࣲࣶࣥ[var26.ㅤࣱࣾࣧ] : this.ㅤ࣭ࣩࣶ[var26.ㅤࣱࣾࣧ])
                            );
                        this.ㅤࣲࣦࣻ.ㅤࣦࣵࣥ(var11, var4, var34, 5, var28, var29, var27, var13, var45);
                        this.ㅤࣲࣦࣻ.ㅤࣦࣵࣥ(var11, var4, var34, var32, var28, var29, var27, var33);
                    }

                    boolean var75 = var27 >= var22;
                    var26.ㅤࣲ࣮࣭ = var75;
                    if (var75) {
                        int var63 = (int)Math.round((var28 = (float)(var27 / var37 * var35 * var26.ㅤ࣫ࣼࣴ.ㅤࣱࣾࣧ())) * var37);
                        var30 = Math.floorDiv(var27 - var63, 2);
                        var27 = (int)Math.round(var26.ㅤࣶࣵࣤ.ㅤࣦࣨࣻ() * var27 / 2.0);
                        float var69 = var4.ㅤࣥࣼࣷ(var26.ㅤࣶࣹࣳ + var30);
                        float var72 = var4.ㅤࣹࣳࣷ(var26.ㅤ࣯࣫ࣼ + var30 + var27);
                        if (this.ㅤ࣭ࣤࣳ.ㅤࣦࣵࣥ(var40, var26.ㅤ࣫ࣼࣴ.ㅤࣩࣴࣻ(), var69, var72, var28, var8, var25 * var56, var56)) {
                            var26.ㅤࣥࣨࣻ = var24;
                            var26.ㅤࣼࣨࣽ = var26.ㅤࣶࣹࣳ + var30;
                            var26.ㅤࣣࣸࣴ = var26.ㅤ࣯࣫ࣼ + var30 + var27;
                            var26.ㅤࣦࣻࣧ = var63;
                        } else {
                            this.ㅤࣲࣦࣻ.ㅤࣦࣵࣥ();
                            QuestIconRenderer.ㅤࣦࣵࣥ(var40, var26.ㅤ࣫ࣼࣴ.ㅤࣩࣴࣻ(), var69, var72, var28, var8, var25 * var56, var56);
                        }
                    }

                    if (var34 != null && (var31 && var75 || var26 == var2)) {
                        if (this.ㅤ࣮ࣽࣨ == this.ㅤࣩࣴࣻ.length) {
                            this.ㅤࣩࣴࣻ = Arrays.copyOf(this.ㅤࣩࣴࣻ, this.ㅤ࣮ࣽࣨ << 1);
                        }

                        this.ㅤࣩࣴࣻ[this.ㅤ࣮ࣽࣨ++] = var10[var25];
                        var26.ㅤ࣯ࣸࣨ = var24;
                    }
                }
            }

            this.ㅤࣦࣵࣥ(var11, var4, var5, var6, var44, var18, var19, var2);
            PoseStack var57;
            (var57 = var40.pose()).pushPose();
            var57.translate(0.0F, 0.0F, 160.0F);
            Matrix4f var58 = var57.last().pose();
            int var60 = var6.nodeRingEdge();
            int var62 = var6.nodeHover();
            int var64 = ㅤࣦࣵࣥ(var6.nodeViewing(), var5.ㅤࣹࣼࣵ(), var8);
            boolean var66 = false;

            for (int var67 = 0; var67 < var3; var67++) {
                ㅤ࣯ࣤࣸ var70;
                boolean var73;
                if (((var73 = (var70 = (ㅤ࣯ࣤࣸ)var7.get(var10[var67])) == var2) || var70.ㅤ࣫ࣼࣴ == var12) && var70.ㅤࣺ࣬ࣾ(var4)) {
                    int var74 = var73 ? var62 : var64;
                    ㅤࣴࣻࣵ.ㅤ࣯ࣩࣥ var76 = var70.ㅤࣣࣾࣤ;
                    if (var70.ㅤࣣࣾࣤ != null) {
                        this.ㅤࣲࣦࣻ.ㅤࣦࣵࣥ(var58, var4, var76, 7, var70.ㅤࣣࣻ࣬, var70.ㅤࣩࣨࣴ, var70.ㅤࣺ࣪ࣼ, var60);
                        this.ㅤࣲࣦࣻ.ㅤࣦࣵࣥ(var58, var4, var76, 6, var70.ㅤࣣࣻ࣬, var70.ㅤࣩࣨࣴ, var70.ㅤࣺ࣪ࣼ, var74);
                    } else if (!var70.ㅤࣶࣵࣤ.ㅤ࣯ࣴ࣪()) {
                        ㅤࣦࣵࣥ(var40, var4, var70, var60, var74);
                        var66 = true;
                    }
                }
            }

            this.ㅤࣲࣦࣻ.ㅤࣦࣵࣥ();
            if (var66) {
                var40.flush();
            }

            for (int var68 = 0; var68 < var3; var68++) {
                ㅤ࣯ࣤࣸ var71;
                if ((var71 = (ㅤ࣯ࣤࣸ)var7.get(var10[var68])).ㅤࣧࣼࣤ > 0 && var71.ㅤࣺ࣬ࣾ(var4)) {
                    this.ㅤࣦࣵࣥ(var58, var4, var5, var71);
                }
            }

            this.ㅤࣲࣦࣻ.ㅤࣦࣵࣥ();
            var57.popPose();
            this.ㅤࣲ࣯ࣣ.end();
        }
    }

    private static int ㅤࣦࣵࣥ(QuestBookStyle var0, QuestBookStyle.ㅤࣩࣸࣻ var1, boolean var2, byte var3) {
        return !var2 || var3 != 3 && var3 != 2 ? ㅤࣺࣸࣳ.ㅤࣦࣵࣥ(var0, var1, var3) : var0.ㅤࣴ࣫ࣧ();
    }

    private boolean ㅤࣦࣵࣥ(ㅤ࣯ࣤࣸ var1, int var2) {
        ObjectArrayList var3 = this.ㅤࣱࣳࣥ.ㅤ࣮࣭ࣺ;
        int var4 = var1.ㅤ࣮ࣩࣳ;
        int var5 = var1.ㅤࣶࣹࣳ - var4;
        int var6 = var1.ㅤ࣯࣫ࣼ - var4;
        int var7 = var1.ㅤࣶࣹࣳ + var1.ㅤࣺ࣪ࣼ + var4;
        var4 = var1.ㅤ࣯࣫ࣼ + var1.ㅤࣺ࣪ࣼ + var4;
        int[] var10 = this.ㅤࣱࣳࣥ.ㅤࣦࣵࣥ(var1.ㅤࣹ࣪ࣵ);

        for (int var8 = 0; var8 < var10.length; var8++) {
            ㅤ࣯ࣤࣸ var9;
            if ((var9 = (ㅤ࣯ࣤࣸ)var3.get(var10[var8])).ㅤ࣯ࣸࣨ == var2) {
                if (var5 < var9.ㅤࣶࣹࣳ + var9.ㅤࣺ࣪ࣼ && var7 > var9.ㅤࣶࣹࣳ && var6 < var9.ㅤ࣯࣫ࣼ + var9.ㅤࣺ࣪ࣼ && var4 > var9.ㅤ࣯࣫ࣼ) {
                    return true;
                }
            } else if (var9.ㅤࣥࣨࣻ == var2 && var5 < var9.ㅤࣼࣨࣽ + var9.ㅤࣦࣻࣧ && var7 > var9.ㅤࣼࣨࣽ && var6 < var9.ㅤࣣࣸࣴ + var9.ㅤࣦࣻࣧ && var4 > var9.ㅤࣣࣸࣴ) {
                return true;
            }
        }

        return false;
    }

    private void ㅤࣦࣵࣥ(Matrix4f var1, ㅤࣣࣴ࣬ var2, QuestBookStyle var3, QuestBookStyle.ㅤࣩࣸࣻ var4, boolean var5, int var6, int var7, @Nullable CanvasItem var8) {
        this.ㅤࣲࣦࣻ.ㅤࣦࣵࣥ();
        this.ㅤ࣭ࣤࣳ.ㅤࣺ࣬ࣾ();
        ObjectArrayList var9 = this.ㅤࣱࣳࣥ.ㅤ࣮࣭ࣺ;

        for (int var10 = 0; var10 < this.ㅤ࣮ࣽࣨ; var10++) {
            ㅤ࣯ࣤࣸ var11;
            ㅤࣴࣻࣵ.ㅤ࣯ࣩࣥ var12;
            if ((var12 = (var11 = (ㅤ࣯ࣤࣸ)var9.get(this.ㅤࣩࣴࣻ[var10])).ㅤࣣࣾࣤ) != null) {
                int var13 = var11.ㅤࣺ࣪ࣼ;
                float var14 = var11.ㅤࣣࣻ࣬;
                float var15 = var11.ㅤࣩࣨࣴ;
                if (var11.ㅤ࣬ࣻࣤ == 3 && var11.ㅤࣲ࣮࣭) {
                    this.ㅤࣲࣦࣻ.ㅤࣦࣵࣥ(var1, var2, var12, 0, var14, var15, var13, var6);
                    this.ㅤࣲࣦࣻ.ㅤࣦࣵࣥ(var1, var2, var12, 2, var14, var15, var13, ㅤࣦࣵࣥ(var3, var4, var5, var11.ㅤ࣬ࣻࣤ));
                }

                if (var11 == var8) {
                    this.ㅤࣲࣦࣻ.ㅤࣦࣵࣥ(var1, var2, var12, 0, var14, var15, var13, var7);
                }
            }
        }

        this.ㅤ࣮ࣽࣨ = 0;
        this.ㅤࣲࣦࣻ.ㅤࣦࣵࣥ();
    }

    private static int ㅤࣺ࣬ࣾ(int var0, int var1) {
        return (var0 >>> 24) * var1 / 255 << 24 | var0 & 16777215;
    }

    private void ㅤࣦࣵࣥ(byte var1, int var2, int var3, int var4, int var5) {
        this.ㅤࣰࣥࣳ[var1] = var2;
        this.ㅤ࣭ࣩࣶ[var1] = var3;
        this.ㅤࣹࣦ࣪[var1] = var4;
        this.ㅤࣲࣶࣥ[var1] = var5;
    }

    private void ㅤࣦࣵࣥ(byte var1, int var2) {
        this.ㅤࣦࣵࣥ(var1, ㅤࣦࣵࣥ(this.ㅤࣰࣥࣳ[0], var2), ㅤࣦࣵࣥ(this.ㅤ࣭ࣩࣶ[0], var2), ㅤࣦࣵࣥ(this.ㅤࣹࣦ࣪[0], var2), ㅤࣦࣵࣥ(this.ㅤࣲࣶࣥ[0], var2));
    }

    static int ㅤࣦࣵࣥ(int var0, int var1) {
        byte var2 = 60;
        int var3 = ((var0 >> 16 & 0xFF) * var2 + (var1 >> 16 & 0xFF) * 40) / 100;
        int var4 = ((var0 >> 8 & 0xFF) * var2 + (var1 >> 8 & 0xFF) * 40) / 100;
        var1 = ((var0 & 0xFF) * var2 + (var1 & 0xFF) * 40) / 100;
        return var0 & 0xFF000000 | var3 << 16 | var4 << 8 | var1;
    }

    private static int ㅤࣦࣵࣥ(int var0, int var1, long var2) {
        if (var1 <= 0) {
            return var0;
        }

        double var4 = var1 * (0.5 - 0.5 * Math.sin(var2 * 0.003));
        return Math.max(0, Math.min(255, (int)Math.round((var0 >>> 24) - var4))) << 24 | var0 & 16777215;
    }

    private static void ㅤࣦࣵࣥ(GuiGraphics var0, ㅤࣣࣴ࣬ var1, ㅤ࣯ࣤࣸ var2, int var3, int var4) {
        int var5 = var2.ㅤࣺ࣪ࣼ;
        int var6 = (int)ㅤࣴࣻࣵ.ㅤࣲࣦࣻ(var2.ㅤࣺ࣪ࣼ);
        int var7 = Math.max(1, (int)Math.round(ㅤࣴࣻࣵ.ㅤ࣭ࣤࣳ(var5)));
        int var8 = (int)Math.round(ㅤࣴࣻࣵ.ㅤ࣯ࣴ࣪());
        int var9 = var2.ㅤࣶࣹࣳ;
        int var11 = var2.ㅤ࣯࣫ࣼ;
        int var10 = var9 + var5;
        var5 = var11 + var5;
        ㅤࣶࣤ࣫.ㅤࣦࣵࣥ(var0, var1, var9, var11, var10, var5, var6, var3);
        ㅤࣶࣤ࣫.ㅤࣦࣵࣥ(var0, var1, var9 - var6, var11 - var6, var10 + var6, var5 + var6, var7, var4);
        var4 = var6 + var7;
        ㅤࣶࣤ࣫.ㅤࣦࣵࣥ(var0, var1, var9 - var4, var11 - var4, var10 + var4, var5 + var4, var8, var3);
    }

    private void ㅤࣦࣵࣥ(Matrix4f var1, ㅤࣣࣴ࣬ var2, QuestBookStyle var3, ㅤ࣯ࣤࣸ var4) {
        int var7 = var3.ㅤࣶࣾࣷ();
        int var8 = var3.ㅤࣺ࣬ࣾ(QuestBookSession.ㅤࣺ࣬ࣾ() || this.ㅤࣱࣳࣥ.ㅤࣺ࣬ࣾ).badgeCheckPlate();
        byte var5;
        int var6;
        switch (var4.ㅤࣶࣻࣧ) {
            case 1:
                var5 = 0;
                var6 = var3.ㅤࣩ࣭ࣨ();
                break;
            case 2:
                var5 = 2;
                var6 = var3.ㅤࣶࣵࣤ();
                break;
            case 3:
                var5 = 1;
                var6 = var3.ㅤ࣬ࣾࣨ();
                var7 = var8;
                break;
            case 4:
                var5 = 1;
                var6 = var3.ㅤࣲ࣮ࣤ();
                var7 = var8;
                break;
            default:
                var5 = -1;
                var6 = 0;
        }

        if (var4.ㅤࣰࣹࣳ < 0 && var5 == 1) {
            var5 = -1;
        }

        boolean var11 = var4.ㅤࣳࣥࣸ && var4.ㅤࣲࣺ࣬ >= 0;
        if (var5 >= 0 || var11) {
            int var9 = var4.ㅤࣧࣼࣤ;
            int var10 = var3.ㅤࣵࣽࣴ();
            if (var11) {
                ㅤ࣭ࣻࣤ.ㅤࣦࣵࣥ(this.ㅤࣲࣦࣻ, var1, var2, 3, var4.ㅤࣲࣵࣴ, var4.ㅤࣰࣦࣸ, var9, var3.ㅤࣲࣦࣵ(), var3.ㅤࣶࣻࣧ(), var10);
            }

            if (var5 >= 0) {
                ㅤ࣭ࣻࣤ.ㅤࣦࣵࣥ(this.ㅤࣲࣦࣻ, var1, var2, var5, var4.ㅤࣰࣱࣽ, var4.ㅤ࣪ࣴ࣪, var9, var6, var7, var10);
            }
        }
    }

    @Nullable
    public CanvasItem pick(float var1, float var2) {
        ObjectArrayList var3 = this.ㅤࣱࣳࣥ.ㅤ࣮࣭ࣺ;
        int[] var4 = this.ㅤࣱࣳࣥ.ㅤࣲࣦࣻ;

        for (int var5 = this.ㅤࣱࣳࣥ.ㅤ࣭ࣤࣳ - 1; var5 >= 0; var5--) {
            ㅤ࣯ࣤࣸ var6;
            if ((var6 = (ㅤ࣯ࣤࣸ)var3.get(var4[var5])).hitTest(var1, var2)) {
                return var6;
            }
        }

        return null;
    }

    @Nullable
    public CanvasRect bounds() {
        return this.ㅤࣱࣳࣥ.ㅤࣦࣨࣻ();
    }
}
