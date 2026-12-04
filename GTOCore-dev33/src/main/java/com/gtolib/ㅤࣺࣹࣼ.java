package com.gtolib;

import com.gtolib.monitor.client.MonitorHudEditorClient;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

public final class ㅤࣺࣹࣼ extends ㅤࣱࣸࣷ {
    final ㅤ࣯࣮ࣷ ㅤࣱࣳࣥ;
    private int ㅤࣥࣼࣷ = -2147483648;
    private int ㅤࣹࣳࣷ;
    private int ㅤࣲ࣯ࣣ;
    private boolean ㅤࣲࣦࣻ;

    ㅤࣺࣹࣼ(ㅤ࣯࣮ࣷ var1, int var2, int var3) {
        super("monitor.hud", var2, var3);
        this.ㅤࣱࣳࣥ = var1;
        this.setScene(var1x -> this.ㅤࣱࣳࣥ());
        this.setInitialView(var1x -> this.ㅤ࣯ࣴ࣪());
    }

    public ㅤ࣯࣮ࣷ ㅤࣺ࣬ࣾ() {
        return this.ㅤࣱࣳࣥ;
    }

    public boolean ㅤ࣮࣭ࣺ() {
        return this.ㅤࣲࣦࣻ;
    }

    public boolean ㅤࣦࣨࣻ() {
        this.ㅤࣲࣦࣻ = !this.ㅤࣲࣦࣻ;
        return this.ㅤࣲࣦࣻ;
    }

    @OnlyIn(Dist.CLIENT)
    protected void drawGrid(GuiGraphics var1) {
        if (this.ㅤࣲࣦࣻ) {
            PoseStack var2;
            (var2 = var1.pose()).pushPose();
            var2.translate(this.screenOriginX(), this.screenOriginY(), 0.0F);
            var2.scale(this.scale, this.scale, 1.0F);
            ㅤ࣭࣪ࣸ.ㅤࣦࣵࣥ(var1, MonitorHudEditorClient.ㅤࣦࣵࣥ(), MonitorHudEditorClient.ㅤࣺ࣬ࣾ());
            var2.popPose();
        }

        super.drawGrid(var1);
    }

    @OnlyIn(Dist.CLIENT)
    private void ㅤ࣯ࣴ࣪() {
        MonitorHudEditorClient.ㅤࣺ࣬ࣾ(this);
    }

    @OnlyIn(Dist.CLIENT)
    private void ㅤࣱࣳࣥ() {
        MonitorHudEditorClient.ㅤ࣮࣭ࣺ(this);
    }

    @OnlyIn(Dist.CLIENT)
    public void updateScreen() {
        super.updateScreen();
        if (MonitorHudEditorClient.ㅤࣦࣵࣥ(this, this.ㅤࣥࣼࣷ, this.ㅤࣹࣳࣷ, this.ㅤࣲ࣯ࣣ)) {
            this.ㅤࣥࣼࣷ = MonitorHudEditorClient.ㅤ࣮࣭ࣺ();
            this.ㅤࣹࣳࣷ = MonitorHudEditorClient.ㅤࣦࣵࣥ();
            this.ㅤࣲ࣯ࣣ = MonitorHudEditorClient.ㅤࣺ࣬ࣾ();
            this.rebuildScene();
        }
    }

    @OnlyIn(Dist.CLIENT)
    @Override
    protected void ㅤࣦࣵࣥ(double var1, double var3, int var5) {
        MonitorHudEditorClient.ㅤࣦࣵࣥ(this, var1, var3, var5);
    }

    @OnlyIn(Dist.CLIENT)
    @Override
    protected boolean ㅤࣦࣵࣥ(double var1, double var3) {
        return MonitorHudEditorClient.ㅤࣦࣵࣥ(this, var1, var3);
    }

    @OnlyIn(Dist.CLIENT)
    @Override
    protected void ㅤࣦࣵࣥ(double var1, double var3, int var5, boolean var6) {
        MonitorHudEditorClient.ㅤࣦࣵࣥ(this, var1, var3, var5, var6);
    }
}
