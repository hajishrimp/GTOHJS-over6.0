package com.gtolib;

import com.gregtechceu.gtceu.uipro.ILayoutHost;
import com.gregtechceu.gtceu.uipro.elements.ScrollerView;
import com.gregtechceu.gtceu.uipro.render.UIDraw;
import com.gregtechceu.gtceu.uipro.view.Viewport;
import com.mojang.blaze3d.vertex.PoseStack;
import dev.vfyjxf.taffy.style.AlignItems;
import java.util.Collections;
import java.util.List;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

final class ㅤࣰࣧࣳ {
    static final int ㅤࣦࣵࣥ = 1;
    private static final List<Component> ㅤࣺ࣬ࣾ = Collections.singletonList(Component.translatable("gtocore.monitor.editor.resize_window"));
    private final Viewport ㅤ࣮࣭ࣺ;
    private final ScrollerView ㅤࣦࣨࣻ;
    private final int ㅤ࣯ࣴ࣪;
    private final int ㅤࣱࣳࣥ;
    private int ㅤࣥࣼࣷ = -1;
    private boolean ㅤࣹࣳࣷ;
    private double ㅤࣲ࣯ࣣ;
    private double ㅤࣲࣦࣻ;
    private int ㅤ࣭ࣤࣳ;
    private int ㅤࣰࣥࣳ;
    private int ㅤ࣭ࣩࣶ;
    private int ㅤࣹࣦ࣪;

    ㅤࣰࣧࣳ(Viewport var1, ScrollerView var2, int var3, int var4) {
        this.ㅤ࣮࣭ࣺ = var1;
        this.ㅤࣦࣨࣻ = var2;
        this.ㅤ࣯ࣴ࣪ = var3;
        this.ㅤࣱࣳࣥ = var4;
        var1.setResizable(false);
        var2.setResizable(false);
        var2.setViewportInset(1);
        var2.getLayoutStyle().alignSelf(AlignItems.FLEX_START);
    }

    @OnlyIn(Dist.CLIENT)
    boolean ㅤࣦࣵࣥ(double var1, double var3, int var5) {
        if (var5 == 0 && this.ㅤࣺ࣬ࣾ(var1, var3)) {
            this.ㅤࣹࣳࣷ = true;
            this.ㅤࣲ࣯ࣣ = var1;
            this.ㅤࣲࣦࣻ = var3;
            this.ㅤ࣭ࣤࣳ = this.ㅤ࣮࣭ࣺ.getSizeWidth();
            this.ㅤࣰࣥࣳ = this.ㅤ࣮࣭ࣺ.getSizeHeight();
            ILayoutHost var6 = ILayoutHost.of(this.ㅤ࣮࣭ࣺ);
            this.ㅤ࣭ࣩࣶ = ㅤࣺ࣬ࣾ(this.ㅤ࣭ࣤࣳ, var6 == null ? 2147483647 : var6.resizeAllowance(false));
            this.ㅤࣹࣦ࣪ = ㅤࣺ࣬ࣾ(this.ㅤࣰࣥࣳ, var6 == null ? 2147483647 : var6.resizeAllowance(true));
            if (var6 != null) {
                var6.beginInteractiveResize();
            }

            return true;
        } else {
            return false;
        }
    }

    private static int ㅤࣺ࣬ࣾ(int var0, int var1) {
        return var1 == 2147483647 ? 2147483647 : var0 + Math.max(0, var1);
    }

    @OnlyIn(Dist.CLIENT)
    boolean ㅤࣦࣵࣥ(double var1, double var3) {
        if (!this.ㅤࣹࣳࣷ) {
            return false;
        }

        int var5 = Math.max(this.ㅤ࣯ࣴ࣪, Math.min(this.ㅤ࣭ࣩࣶ, this.ㅤ࣭ࣤࣳ + (int)Math.round(var1 - this.ㅤࣲ࣯ࣣ)));
        int var2 = Math.max(this.ㅤࣱࣳࣥ, Math.min(this.ㅤࣹࣦ࣪, this.ㅤࣰࣥࣳ + (int)Math.round(var3 - this.ㅤࣲࣦࣻ)));
        if (var5 != this.ㅤ࣮࣭ࣺ.getSizeWidth() || var2 != this.ㅤ࣮࣭ࣺ.getSizeHeight()) {
            this.ㅤ࣮࣭ࣺ.setPreferredSize(var5, var2);
        }

        return true;
    }

    @OnlyIn(Dist.CLIENT)
    boolean ㅤࣦࣵࣥ() {
        if (!this.ㅤࣹࣳࣷ) {
            return false;
        }

        this.ㅤࣹࣳࣷ = false;
        ILayoutHost var1;
        if ((var1 = ILayoutHost.of(this.ㅤ࣮࣭ࣺ)) != null) {
            var1.endInteractiveResize();
        }

        return true;
    }

    void ㅤࣺ࣬ࣾ() {
        int var1;
        if ((var1 = this.ㅤ࣮࣭ࣺ.getSizeHeight()) > 2 && var1 != this.ㅤࣥࣼࣷ) {
            this.ㅤࣥࣼࣷ = var1;
            this.ㅤࣦࣨࣻ.setAdaptiveHeight(var1 - 2);
        }
    }

    @OnlyIn(Dist.CLIENT)
    void ㅤࣦࣵࣥ(GuiGraphics var1, int var2, int var3) {
        PoseStack var4;
        (var4 = var1.pose()).pushPose();
        var4.translate(0.0F, 0.0F, 320.0F);
        UIDraw.resizeGrip(var1, this.ㅤ࣮࣭ࣺ(), this.ㅤࣦࣨࣻ(), this.ㅤࣹࣳࣷ || this.ㅤࣺ࣬ࣾ((double)var2, (double)var3), false);
        var4.popPose();
    }

    @OnlyIn(Dist.CLIENT)
    List<Component> ㅤࣦࣵࣥ(int var1, int var2) {
        return !this.ㅤࣹࣳࣷ && this.ㅤࣺ࣬ࣾ((double)var1, (double)var2) ? ㅤࣺ࣬ࣾ : Collections.emptyList();
    }

    private int ㅤ࣮࣭ࣺ() {
        return this.ㅤࣦࣨࣻ.getPositionX() + this.ㅤࣦࣨࣻ.getSizeWidth() - 1;
    }

    private int ㅤࣦࣨࣻ() {
        return this.ㅤࣦࣨࣻ.getPositionY() + this.ㅤࣦࣨࣻ.getSizeHeight() - 1;
    }

    private boolean ㅤࣺ࣬ࣾ(double var1, double var3) {
        int var5 = this.ㅤ࣮࣭ࣺ();
        int var6 = this.ㅤࣦࣨࣻ();
        return var1 >= var5 - 6 && var1 < var5 && var3 >= var6 - 6 && var3 < var6;
    }
}
