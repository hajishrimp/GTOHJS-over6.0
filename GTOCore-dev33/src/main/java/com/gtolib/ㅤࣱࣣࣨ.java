package com.gtolib;

import com.gregtechceu.gtceu.uipro.canvas.CanvasItem;
import com.gregtechceu.gtceu.uipro.canvas.CanvasLayer;
import com.gregtechceu.gtceu.uipro.canvas.CanvasPainter;
import com.gregtechceu.gtceu.uipro.canvas.ScreenPen;
import com.gregtechceu.gtceu.uipro.render.ImageRef;
import com.gregtechceu.gtceu.uipro.render.UIImage;
import com.gregtechceu.gtceu.uipro.view.PlanarView;
import com.gtolib.api.quest.QuestTexture;
import com.gtolib.quest.client.book.QuestBookSession;
import com.gtolib.quest.client.book.QuestBookStyle;
import com.gtolib.quest.client.book.QuestIconRenderer;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import org.jetbrains.annotations.Nullable;
import org.joml.Matrix4f;

@OnlyIn(Dist.CLIENT)
final class ㅤࣱࣣࣨ implements CanvasLayer {
    private static final float ㅤࣦࣵࣥ = 14.0F;
    private static final int ㅤࣺ࣬ࣾ = 1024;
    private final ㅤࣲࣤ࣪ ㅤ࣮࣭ࣺ;
    private final PlanarView ㅤࣦࣨࣻ;
    private final ScreenPen ㅤ࣯ࣴ࣪ = new ScreenPen();
    @Nullable
    private final ImageRef ㅤࣱࣳࣥ;
    private final int ㅤࣥࣼࣷ;

    ㅤࣱࣣࣨ(ㅤࣲࣤ࣪ var1, PlanarView var2) {
        this.ㅤ࣮࣭ࣺ = var1;
        this.ㅤࣦࣨࣻ = var2;
        QuestTexture var3 = var1.ㅤࣦࣵࣥ.ㅤࣲࣶࣥ();
        this.ㅤࣱࣳࣥ = var3 == null ? null : QuestIconRenderer.ㅤࣦࣵࣥ(var3);
        this.ㅤࣥࣼࣷ = 0xFF000000 | var1.ㅤࣦࣵࣥ.ㅤࣹ࣪ࣵ();
    }

    @OnlyIn(Dist.CLIENT)
    public void draw(CanvasPainter var1, @Nullable CanvasItem var2) {
        ㅤࣴࣻࣵ.ㅤࣦࣵࣥ();
        GuiGraphics var16 = var1.graphics();
        this.ㅤ࣯ࣴ࣪.begin(var16, this.ㅤࣦࣨࣻ);
        this.ㅤ࣮࣭ࣺ.ㅤࣦࣵࣥ(this.ㅤ࣯ࣴ࣪);
        ㅤࣣࣴ࣬ var17;
        int var3 = (var17 = this.ㅤ࣮࣭ࣺ.ㅤࣺ࣬ࣾ()).ㅤࣦࣨࣻ;
        int var4 = var17.ㅤ࣯ࣴ࣪;
        int var5 = var17.ㅤࣱࣳࣥ;
        int var6 = var17.ㅤࣥࣼࣷ;
        if (var5 > var3 && var6 > var4) {
            PoseStack var7;
            Matrix4f var8;
            float var9 = Math.round((var8 = (var7 = var16.pose()).last().pose()).m30()) - var8.m30();
            float var25 = Math.round(var8.m31()) - var8.m31();
            var7.pushPose();
            var7.translate(var9, var25, 0.0F);
            QuestBookStyle var26;
            QuestBookStyle.ㅤࣩࣸࣻ var27 = (var26 = QuestBookStyle.ㅤࣦࣵࣥ()).ㅤࣺ࣬ࣾ(QuestBookSession.ㅤࣺ࣬ࣾ());
            ㅤࣶࣤ࣫.ㅤࣦࣵࣥ(var16, var3, var4, var5, var6, var27.canvasFill());
            if (this.ㅤࣱࣳࣥ != null && UIImage.exists(this.ㅤࣱࣳࣥ)) {
                var16.flush();
                UIImage.drawCover(var16, this.ㅤࣱࣳࣥ, var3, var4, var5 - var3, var6 - var4, this.ㅤࣥࣼࣷ);
                var7.popPose();
                this.ㅤ࣯ࣴ࣪.end();
            } else {
                var7.popPose();
                var3 = Math.max(1, var26.ㅤࣲ࣬ࣳ());
                double var10 = 28.0 * var17.ㅤ࣭ࣤࣳ;
                var5 = Math.min(var4 = var26.ㅤࣰࣹࣽ(), var26.ㅤࣧ࣬࣬());
                double var12 = var10 >= var4 ? 1.0 : (var4 != var5 && !(var10 <= var5) ? (var10 - var5) / (var4 - var5) : 0.0);
                var4 = (int)Math.round(((var4 = var27.gridLine()) >>> 24) * var12) << 24 | var4 & 16777215;
                var5 = var27.gridAccent();
                double var14 = 28.0;
                if (var4 >>> 24 == 0) {
                    var14 *= var3;
                    var3 = 1;
                    var6 = Math.max(2, var26.ㅤࣽࣴ࣫());

                    while (var14 * var17.ㅤ࣭ࣤࣳ < var6) {
                        var14 *= 2.0;
                    }
                }

                if (var4 >>> 24 != 0) {
                    ㅤࣦࣵࣥ(var16, var17, var14, var3, false, var4);
                }

                ㅤࣦࣵࣥ(var16, var17, var14, var3, true, var5);
                this.ㅤ࣯ࣴ࣪.end();
            }
        } else {
            this.ㅤ࣯ࣴ࣪.end();
        }
    }

    private static void ㅤࣦࣵࣥ(GuiGraphics var0, ㅤࣣࣴ࣬ var1, double var2, int var4, boolean var5, int var6) {
        int var7 = (int)Math.round(var1.ㅤࣹࣦ࣪);
        int var8 = (int)Math.round(var1.ㅤࣲࣶࣥ);
        int var9 = (int)Math.round(var1.ㅤࣩࣴࣻ);
        int var10 = (int)Math.round(var1.ㅤ࣮ࣽࣨ);
        long var11 = (long)Math.ceil((var1.ㅤ࣯ࣴ࣪(var7) - 14.0) / var2);
        long var13 = (long)Math.floor((var1.ㅤ࣯ࣴ࣪(var9) - 14.0) / var2);
        long var15 = (long)Math.ceil((var1.ㅤࣱࣳࣥ(var8) - 14.0) / var2);
        long var17 = (long)Math.floor((var1.ㅤࣱࣳࣥ(var10) - 14.0) / var2);
        if (var13 - var11 < 1024L) {
            for (long var19 = var11; var19 <= var13; var19++) {
                if (Math.floorMod(var19, var4) == 0 == var5) {
                    int var21 = (int)Math.round(var1.ㅤ࣮࣭ࣺ(14.0 + var19 * var2));
                    ㅤࣶࣤ࣫.ㅤࣦࣵࣥ(var0, var1, var21, var8, var21 + 1, var10, var6);
                }
            }
        }

        if (var17 - var15 < 1024L) {
            for (long var23 = var15; var23 <= var17; var23++) {
                if (Math.floorMod(var23, var4) == 0 == var5) {
                    int var22 = (int)Math.round(var1.ㅤࣦࣨࣻ(14.0 + var23 * var2));
                    ㅤࣶࣤ࣫.ㅤࣦࣵࣥ(var0, var1, var7, var22, var9, var22 + 1, var6);
                }
            }
        }
    }
}
