package com.gtolib;

import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

public final class ㅤࣰࣽࣧ extends ㅤࣱࣸࣷ {
    final ㅤࣾࣨࣸ ㅤࣱࣳࣥ;
    public int ㅤࣥࣼࣷ = -2147483648;

    ㅤࣰࣽࣧ(ㅤࣾࣨࣸ var1, int var2, int var3) {
        super("monitor.editor", var2, var3);
        this.ㅤࣱࣳࣥ = var1;
        this.setScene(var1x -> this.ㅤࣦࣨࣻ());
        this.setInitialView(var0 -> var0.fitView());
    }

    public ㅤࣾࣨࣸ ㅤࣺ࣬ࣾ() {
        return this.ㅤࣱࣳࣥ;
    }

    @OnlyIn(Dist.CLIENT)
    private void ㅤࣦࣨࣻ() {
        ㅤࣦࣹ࣪.ㅤࣦࣵࣥ(this);
    }

    @OnlyIn(Dist.CLIENT)
    public void updateScreen() {
        super.updateScreen();
        ㅤࣺࣣࣻ var1;
        if ((var1 = this.ㅤࣱࣳࣥ.ㅤࣦࣵࣥ()) != null && var1.ㅤࣥࣼࣷ != this.ㅤࣥࣼࣷ) {
            this.ㅤࣥࣼࣷ = var1.ㅤࣥࣼࣷ;
            this.rebuildScene();
        }
    }

    @OnlyIn(Dist.CLIENT)
    @Override
    protected void ㅤࣦࣵࣥ(double var1, double var3, int var5) {
        ㅤࣦࣹ࣪.ㅤࣦࣵࣥ(this, var1, var3, var5);
    }

    @OnlyIn(Dist.CLIENT)
    @Override
    protected boolean ㅤࣦࣵࣥ(double var1, double var3) {
        return ㅤࣦࣹ࣪.ㅤࣦࣵࣥ(this, var1, var3);
    }

    @OnlyIn(Dist.CLIENT)
    @Override
    protected void ㅤࣦࣵࣥ(double var1, double var3, int var5, boolean var6) {
        ㅤࣦࣹ࣪.ㅤࣦࣵࣥ(this, var1, var3, var5, var6);
    }

    @OnlyIn(Dist.CLIENT)
    public void ㅤ࣮࣭ࣺ() {
        this.rebuildScene();
    }
}
