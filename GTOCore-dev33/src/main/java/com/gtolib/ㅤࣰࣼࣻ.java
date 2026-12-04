package com.gtolib;

import com.gregtechceu.gtceu.integration.xei.widgets.GTRecipeWidget;
import com.gregtechceu.gtceu.uipro.data.SyncValue;
import com.gregtechceu.gtceu.uipro.data.UIChannel.Host;
import com.lowdragmc.lowdraglib.gui.texture.IGuiTexture;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

final class ㅤࣰࣼࣻ implements IGuiTexture {
    private final SyncValue<Integer> ㅤࣦࣵࣥ;
    private final SyncValue<Long> ㅤࣺ࣬ࣾ;
    private final boolean ㅤ࣮࣭ࣺ;
    private int ㅤࣦࣨࣻ = -1;
    private long ㅤ࣯ࣴ࣪ = -1L;
    private IGuiTexture ㅤࣱࣳࣥ = IGuiTexture.EMPTY;

    ㅤࣰࣼࣻ(Host var1, ㅤࣱࣲ࣮.ㅤࣩࣶࣤ var2) {
        this.ㅤࣦࣵࣥ = var1.addSyncValue(SyncValue.ofInt(() -> var2.ㅤࣥࣼࣷ && !var2.ㅤ࣮࣭ࣺ ? 0 : var2.ㅤ࣯ࣴ࣪, 10000));
        this.ㅤࣺ࣬ࣾ = var1.addSyncValue(SyncValue.ofLong(() -> var2.ㅤࣦࣵࣥ.amountAt(var2.ㅤࣺ࣬ࣾ), 0L));
        this.ㅤ࣮࣭ࣺ = var2.ㅤࣦࣨࣻ;
    }

    @OnlyIn(Dist.CLIENT)
    public void draw(GuiGraphics var1, int var2, int var3, float var4, float var5, int var6, int var7) {
        long var8;
        if ((var8 = (Long)this.ㅤࣺ࣬ࣾ.getValue()) > 0L) {
            int var10;
            if ((var10 = (Integer)this.ㅤࣦࣵࣥ.getValue()) != this.ㅤࣦࣨࣻ || var8 != this.ㅤ࣯ࣴ࣪) {
                this.ㅤࣦࣨࣻ = var10;
                this.ㅤ࣯ࣴ࣪ = var8;
                this.ㅤࣱࣳࣥ = GTRecipeWidget.contentOverlay(var10, 0, this.ㅤ࣮࣭ࣺ ? var8 : -1L, 0, 0, null);
            }

            this.ㅤࣱࣳࣥ.draw(var1, var2, var3, var4, var5, var6, var7);
        }
    }
}
