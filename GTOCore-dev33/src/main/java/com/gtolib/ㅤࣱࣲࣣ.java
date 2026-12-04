package com.gtolib;

import appeng.client.gui.style.Blitter;
import appeng.client.gui.style.TextureTransform;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.Rect2i;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

@OnlyIn(Dist.CLIENT)
public final class ㅤࣱࣲࣣ {
    private final Blitter ㅤࣦࣵࣥ;
    private final Blitter ㅤࣺ࣬ࣾ;
    private final Blitter ㅤ࣮࣭ࣺ;
    private int ㅤࣦࣨࣻ = 255;
    private int ㅤ࣯ࣴ࣪ = 255;
    private int ㅤࣱࣳࣥ = 255;
    private int ㅤࣥࣼࣷ = 255;
    private Rect2i ㅤࣹࣳࣷ = new Rect2i(0, 0, 0, 0);
    private boolean ㅤࣲ࣯ࣣ = true;
    private TextureTransform ㅤࣲࣦࣻ = TextureTransform.NONE;
    private int ㅤ࣭ࣤࣳ;

    ㅤࣱࣲࣣ(Blitter var1, Blitter var2, Blitter var3) {
        this.ㅤࣦࣵࣥ = var1;
        this.ㅤࣺ࣬ࣾ = var2;
        this.ㅤ࣮࣭ࣺ = var3;
    }

    public static ㅤࣱࣲࣣ ㅤࣦࣵࣥ(Blitter var0, int var1, int var2) {
        int var3 = var0.getSrcX();
        int var4 = var0.getSrcY();
        int var5 = var0.getSrcWidth();
        int var6 = var0.getSrcHeight();
        return new ㅤࣱࣲࣣ(
            var0.copy().src(var3, var4, var5, var1), var0.copy().src(var3, var4 + var6 - var2, var5, var2), var0.copy().src(var3, var4 + var1, var5, 1)
        );
    }

    public ㅤࣱࣲࣣ ㅤࣦࣵࣥ(int var1, int var2) {
        this.ㅤࣹࣳࣷ = new Rect2i(var1, var2, 0, 0);
        return this;
    }

    public void ㅤࣦࣵࣥ(GuiGraphics var1, int var2) {
        if (var2 > 0) {
            this.ㅤࣦࣵࣥ(var1, this.ㅤࣦࣵࣥ);
            if (var2 > 1) {
                for (int var3 = 0; var3 < var2 - 2; var3++) {
                    this.ㅤࣦࣵࣥ(var1, this.ㅤ࣮࣭ࣺ);
                }
            }

            this.ㅤࣦࣵࣥ(var1, this.ㅤࣺ࣬ࣾ);
        }
    }

    public void ㅤࣺ࣬ࣾ(GuiGraphics var1, int var2) {
        if (var2 <= this.ㅤࣦࣵࣥ.getSrcHeight() + this.ㅤࣺ࣬ࣾ.getSrcHeight()) {
            GTOCore.LOGGER
                .warn(
                    "Fixed height {} is too small for the blitter group with head height {} and tail height {}",
                    new Object[]{var2, this.ㅤࣦࣵࣥ.getSrcHeight(), this.ㅤࣺ࣬ࣾ.getSrcHeight()}
                );
        } else {
            var2 = var2 - this.ㅤࣦࣵࣥ.getSrcHeight() - this.ㅤࣺ࣬ࣾ.getSrcHeight();
            this.ㅤࣦࣵࣥ(var1, var2);
        }
    }

    private void ㅤࣦࣵࣥ(GuiGraphics var1, Blitter var2) {
        var1.pose().pushPose();
        var1.pose().translate(0.0F, 0.0F, this.ㅤ࣭ࣤࣳ);
        var2.dest(this.ㅤࣹࣳࣷ).color(this.ㅤࣦࣨࣻ, this.ㅤ࣯ࣴ࣪, this.ㅤࣱࣳࣥ, this.ㅤࣥࣼࣷ).blending(this.ㅤࣲ࣯ࣣ).transform(this.ㅤࣲࣦࣻ).blit(var1);
        var1.pose().popPose();
        this.ㅤࣹࣳࣷ = new Rect2i(this.ㅤࣹࣳࣷ.getX(), this.ㅤࣹࣳࣷ.getY() + var2.getSrcHeight(), this.ㅤࣹࣳࣷ.getWidth(), 0);
    }

    public ㅤࣱࣲࣣ ㅤࣦࣵࣥ() {
        ㅤࣱࣲࣣ var1;
        (var1 = new ㅤࣱࣲࣣ(this.ㅤࣦࣵࣥ.copy(), this.ㅤࣺ࣬ࣾ.copy(), this.ㅤ࣮࣭ࣺ.copy())).ㅤࣦࣨࣻ = this.ㅤࣦࣨࣻ;
        var1.ㅤ࣯ࣴ࣪ = this.ㅤ࣯ࣴ࣪;
        var1.ㅤࣱࣳࣥ = this.ㅤࣱࣳࣥ;
        var1.ㅤࣥࣼࣷ = this.ㅤࣥࣼࣷ;
        var1.ㅤࣹࣳࣷ = this.ㅤࣹࣳࣷ;
        var1.ㅤࣲ࣯ࣣ = this.ㅤࣲ࣯ࣣ;
        var1.ㅤࣲࣦࣻ = this.ㅤࣲࣦࣻ;
        var1.ㅤ࣭ࣤࣳ = this.ㅤ࣭ࣤࣳ;
        return var1;
    }
}
