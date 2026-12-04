package com.gtolib;

import appeng.client.gui.Icon;
import appeng.client.gui.style.Blitter;
import appeng.client.gui.style.TextureTransform;
import appeng.client.gui.widgets.ITooltip;
import appeng.client.gui.widgets.TabButton.Style;
import com.mojang.blaze3d.vertex.PoseStack;
import java.util.Collections;
import java.util.List;
import lombok.Generated;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.Button.OnPress;
import net.minecraft.client.renderer.Rect2i;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;

public class ㅤ࣭࣮ࣨ extends Button implements ITooltip {
    private static final int ㅤࣦࣵࣥ = 22;
    private static final int ㅤࣺ࣬ࣾ = 20;
    private static final int ㅤ࣮࣭ࣺ = 2;
    private static final int ㅤࣦࣨࣻ = 3;
    private static final int ㅤ࣯ࣴ࣪ = 2;
    private static final ㅤ࣭࣮ࣨ.ㅤࣩࣸࣻ ㅤࣱࣳࣥ = new ㅤ࣭࣮ࣨ.ㅤࣩࣸࣻ(Icon.HORIZONTAL_TAB);
    private static final ㅤ࣭࣮ࣨ.ㅤࣩࣸࣻ ㅤࣥࣼࣷ = new ㅤ࣭࣮ࣨ.ㅤࣩࣸࣻ(Icon.HORIZONTAL_TAB_SELECTED);
    private static final ㅤ࣭࣮ࣨ.ㅤࣩࣸࣻ ㅤࣹࣳࣷ = new ㅤ࣭࣮ࣨ.ㅤࣩࣸࣻ(Icon.HORIZONTAL_TAB_FOCUS);
    private Style ㅤࣲ࣯ࣣ = Style.BOX;
    private Icon ㅤࣲࣦࣻ = null;
    private ItemStack ㅤ࣭ࣤࣳ;
    private boolean ㅤࣰࣥࣳ;

    public ㅤ࣭࣮ࣨ(Icon var1, Component var2, OnPress var3) {
        super(0, 0, 22, 22, var2, var3, Button.DEFAULT_NARRATION);
        this.ㅤࣲࣦࣻ = var1;
    }

    public ㅤ࣭࣮ࣨ(ItemStack var1, Component var2, OnPress var3) {
        super(0, 0, 22, 22, var2, var3, Button.DEFAULT_NARRATION);
        this.ㅤ࣭ࣤࣳ = var1;
    }

    public void renderWidget(GuiGraphics var1, int var2, int var3, float var4) {
        if (this.visible) {
            var2 = this.getX() + 3;
            var3 = this.getY() + 3;
            if (this.ㅤࣲ࣯ࣣ == Style.HORIZONTAL) {
                (this.isFocused() ? ㅤࣹࣳࣷ : (this.ㅤࣰࣥࣳ ? ㅤࣥࣼࣷ : ㅤࣱࣳࣥ)).ㅤࣦࣵࣥ(var1, this.getX(), this.getY() + 2, this.ㅤࣰࣥࣳ ? 22 : 20);
                var3 += 2;
            } else {
                (this.ㅤࣲ࣯ࣣ == Style.CORNER
                        ? (this.isFocused() ? Icon.TAB_BUTTON_BACKGROUND_BORDERLESS_FOCUS : Icon.TAB_BUTTON_BACKGROUND_BORDERLESS)
                        : (this.isFocused() ? Icon.TAB_BUTTON_BACKGROUND_FOCUS : Icon.TAB_BUTTON_BACKGROUND))
                    .getBlitter()
                    .dest(this.getX(), this.getY())
                    .blit(var1);
                if (this.ㅤࣲ࣯ࣣ == Style.CORNER) {
                    var2++;
                }
            }

            if (this.ㅤࣲࣦࣻ != null) {
                this.ㅤࣲࣦࣻ.getBlitter().dest(var2, var3).blit(var1);
            }

            if (this.ㅤ࣭ࣤࣳ != null) {
                PoseStack var8;
                (var8 = var1.pose()).pushPose();
                var8.translate(0.0F, 0.0F, 100.0F);
                var1.renderItem(this.ㅤ࣭ࣤࣳ, var2, var3);
                Font var5 = Minecraft.getInstance().font;
                var1.renderItemDecorations(var5, this.ㅤ࣭ࣤࣳ, var2, var3);
                var8.popPose();
            }
        }
    }

    public List<Component> getTooltipMessage() {
        return Collections.singletonList(this.getMessage());
    }

    public Rect2i getTooltipArea() {
        return new Rect2i(this.getX(), this.getY(), this.width, this.height);
    }

    public boolean isTooltipAreaVisible() {
        return this.visible;
    }

    @Generated
    public void ㅤࣦࣵࣥ(Style var1) {
        this.ㅤࣲ࣯ࣣ = var1;
    }

    @Generated
    public Style ㅤࣦࣵࣥ() {
        return this.ㅤࣲ࣯ࣣ;
    }

    @Generated
    public void ㅤࣦࣵࣥ(boolean var1) {
        this.ㅤࣰࣥࣳ = var1;
    }

    @Generated
    public boolean ㅤࣺ࣬ࣾ() {
        return this.ㅤࣰࣥࣳ;
    }

    static final class ㅤࣩࣸࣻ {
        final Blitter ㅤࣦࣵࣥ;
        final Blitter ㅤࣺ࣬ࣾ;
        final Blitter ㅤ࣮࣭ࣺ;
        final Blitter ㅤࣦࣨࣻ;
        final Blitter ㅤ࣯ࣴ࣪;

        ㅤࣩࣸࣻ(Icon var1) {
            int var2 = var1.x;
            int var3 = var1.y;
            this.ㅤࣦࣵࣥ = var1.getBlitter().src(var2 + var1.width - 3, var3, 3, 3).transform(TextureTransform.MIRROR_H);
            this.ㅤࣺ࣬ࣾ = var1.getBlitter().src(var2, var3, 1, 3);
            this.ㅤ࣮࣭ࣺ = var1.getBlitter().src(var2 + var1.width - 3, var3, 3, 3);
            Icon var4 = Icon.TAB_BUTTON_BACKGROUND;
            this.ㅤࣦࣨࣻ = var4.getBlitter().src(var4.x, var4.y + 3, 2, 1);
            this.ㅤ࣯ࣴ࣪ = var1.getBlitter().src(var2, var3 + 3, 20, 1);
        }

        void ㅤࣦࣵࣥ(GuiGraphics var1, int var2, int var3, int var4) {
            this.ㅤࣦࣵࣥ.dest(var2, var3).blit(var1);
            this.ㅤࣺ࣬ࣾ.dest(var2 + 3, var3, 16, 3).blit(var1);
            this.ㅤ࣮࣭ࣺ.dest(var2 + 22 - 3, var3).blit(var1);
            this.ㅤࣦࣨࣻ.dest(var2, var3 + 3, 2, var4 - 3).blit(var1);
            this.ㅤ࣯ࣴ࣪.dest(var2 + 2, var3 + 3, 20, var4 - 3).blit(var1);
        }
    }
}
