package com.gtolib;

import com.gregtechceu.gtceu.uipro.canvas.CanvasView;
import com.lowdragmc.lowdraglib.gui.texture.ResourceTexture;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

public abstract class ㅤࣱࣸࣷ extends CanvasView {
    public static final ResourceTexture ㅤࣦࣵࣥ;
    public static final ResourceTexture ㅤࣺ࣬ࣾ = (ㅤࣦࣵࣥ = new ResourceTexture(GTOCore.id("textures/gui/monitor/editor_icons.png")))
        .getSubTexture(0.0, 0.0, 0.3333333333333333, 1.0);
    public static final ResourceTexture ㅤ࣮࣭ࣺ = ㅤࣦࣵࣥ.getSubTexture(0.3333333333333333, 0.0, 0.3333333333333333, 1.0);
    public static final ResourceTexture ㅤࣦࣨࣻ = ㅤࣦࣵࣥ.getSubTexture(0.6666666666666666, 0.0, 0.3333333333333333, 1.0);
    public int ㅤ࣯ࣴ࣪ = -1;

    protected ㅤࣱࣸࣷ(String var1, int var2, int var3) {
        super(var1, var2, var3);
    }

    public void ㅤࣦࣵࣥ() {
        this.ㅤ࣯ࣴ࣪ = -1;
    }

    @OnlyIn(Dist.CLIENT)
    protected abstract void ㅤࣦࣵࣥ(double var1, double var3, int var5);

    @OnlyIn(Dist.CLIENT)
    protected abstract boolean ㅤࣦࣵࣥ(double var1, double var3);

    @OnlyIn(Dist.CLIENT)
    protected abstract void ㅤࣦࣵࣥ(double var1, double var3, int var5, boolean var6);

    @OnlyIn(Dist.CLIENT)
    protected boolean onViewPress(double var1, double var3, int var5) {
        if (!this.isOverChild(var1, var3)) {
            this.ㅤࣦࣵࣥ(var1, var3, var5);
        }

        return super.onViewPress(var1, var3, var5);
    }

    @OnlyIn(Dist.CLIENT)
    protected void onViewDrag(double var1, double var3, int var5, double var6, double var8) {
        if (this.gesture.button() == 1) {
            if (this.gesture.drag(var1, var3)) {
                this.offsetX = this.gesture.panX(var1, this.scale);
                this.offsetY = this.gesture.panY(var3, this.scale);
                this.clampView();
                this.onViewChanged();
            }
        } else if (!this.ㅤࣦࣵࣥ(var1, var3)) {
            super.onViewDrag(var1, var3, var5, var6, var8);
        }
    }

    @OnlyIn(Dist.CLIENT)
    protected void onViewRelease(double var1, double var3, int var5, boolean var6) {
        this.ㅤࣦࣵࣥ(var1, var3, var5, var6);
        super.onViewRelease(var1, var3, var5, var6);
    }

    @OnlyIn(Dist.CLIENT)
    public void ㅤࣺ࣬ࣾ(double var1, double var3) {
        this.gesture.press(0, var1, var3, this.offsetX, this.offsetY);
    }

    @OnlyIn(Dist.CLIENT)
    public void panBy(float var1, float var2) {
        this.offsetX += var1;
        this.offsetY += var2;
        this.clampView();
        this.onViewChanged();
    }

    public float ㅤࣦࣵࣥ(double var1) {
        return this.toWorldX(var1);
    }

    public float ㅤࣺ࣬ࣾ(double var1) {
        return this.toWorldY(var1);
    }
}
