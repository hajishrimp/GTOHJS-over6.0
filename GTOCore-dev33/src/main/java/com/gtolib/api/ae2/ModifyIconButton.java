package com.gtolib.api.ae2;

import appeng.client.gui.Icon;
import appeng.client.gui.style.Blitter;
import appeng.client.gui.widgets.ITooltip;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.PoseStack;
import java.util.Collections;
import java.util.List;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.Button.OnPress;
import net.minecraft.client.renderer.Rect2i;
import net.minecraft.network.chat.Component;
import org.jetbrains.annotations.NotNull;

public class ModifyIconButton extends Button implements ITooltip {
    private final ModifyIcon ㅤࣦࣵࣥ;
    private boolean ㅤࣺ࣬ࣾ = true;
    private final Component ㅤ࣮࣭ࣺ;
    private final Component ㅤࣦࣨࣻ;

    public void ㅤࣦࣵࣥ(boolean var1) {
        this.ㅤࣺ࣬ࣾ = var1;
        this.setWidth(var1 ? 8 : 16);
        this.setHeight(var1 ? 8 : 16);
    }

    public ModifyIconButton(OnPress var1, ModifyIcon var2, Component var3, Component var4) {
        super(0, 0, 8, 8, Component.empty(), var1, DEFAULT_NARRATION);
        this.ㅤࣦࣵࣥ = var2;
        this.ㅤ࣮࣭ࣺ = var3;
        this.ㅤࣦࣨࣻ = var4;
    }

    public void setVisibility(boolean var1) {
        this.visible = var1;
        this.active = var1;
    }

    public void renderWidget(@NotNull GuiGraphics var1, int var2, int var3, float var4) {
        if (this.visible) {
            Blitter var5 = this.ㅤࣦࣵࣥ.getBlitter();
            if (!this.active) {
                var5.opacity(0.5F);
            }

            RenderSystem.disableDepthTest();
            RenderSystem.enableBlend();
            if (this.isFocused()) {
                var1.fill(this.getX() - 1, this.getY() - 1, this.getX() + this.width + 1, this.getY(), -1);
                var1.fill(this.getX() - 1, this.getY(), this.getX(), this.getY() + this.height, -1);
                var1.fill(this.getX() + this.width, this.getY(), this.getX() + this.width + 1, this.getY() + this.height, -1);
                var1.fill(this.getX() - 1, this.getY() + this.height, this.getX() + this.width + 1, this.getY() + this.height + 1, -1);
            }

            PoseStack var6;
            (var6 = var1.pose()).pushPose();
            var6.translate(this.getX(), this.getY(), 0.0F);
            if (this.ㅤࣺ࣬ࣾ) {
                var6.scale(0.5F, 0.5F, 1.0F);
            }

            Icon.TOOLBAR_BUTTON_BACKGROUND.getBlitter().dest(0, 0).blit(var1);
            var5.dest(0, 0).blit(var1);
            var6.popPose();
            RenderSystem.enableDepthTest();
        }
    }

    public Rect2i getTooltipArea() {
        int var1 = this.ㅤࣺ࣬ࣾ ? 8 : 16;
        return new Rect2i(this.getX(), this.getY(), var1, var1);
    }

    public boolean isTooltipAreaVisible() {
        return this.visible;
    }

    public List<Component> getTooltipMessage() {
        return Collections.singletonList(Component.empty().append(this.ㅤ࣮࣭ࣺ).append("\n").append(this.ㅤࣦࣨࣻ));
    }
}
