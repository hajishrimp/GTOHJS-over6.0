package com.gtolib;

import appeng.client.Point;
import appeng.client.gui.me.patternaccess.PatternSlot;
import appeng.client.gui.style.Blitter;
import appeng.client.gui.widgets.AETextField;
import appeng.client.gui.widgets.Scrollbar;
import appeng.client.gui.widgets.TabButton;
import appeng.client.gui.widgets.VerticalButtonBar;
import appeng.client.gui.widgets.TabButton.Style;
import com.gtolib.api.ae2.gui.BlitterHelper;
import com.gtolib.api.ae2.me2in1.Me2in1Menu;
import com.gtolib.api.ae2.me2in1.Me2in1Screen;
import java.util.function.Consumer;
import lombok.Generated;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.renderer.Rect2i;
import net.minecraft.network.chat.Component;
import net.minecraft.world.inventory.Slot;

public class ㅤࣲ࣫ࣥ extends ㅤ࣯ࣵࣷ {
    private final Scrollbar ㅤࣦࣵࣥ = new Scrollbar(Scrollbar.DEFAULT);
    private static final int ㅤࣺ࣬ࣾ = 209;
    private static final int ㅤࣹࣦ࣪ = 51;
    private static final int ㅤࣲࣶࣥ = 12;
    private static final int ㅤࣩࣴࣻ = 18;
    private static final int ㅤ࣮ࣽࣨ = 2;
    private static final int ㅤࣹ࣪ࣵ = 2;
    private static final int ㅤ࣫ࣼࣴ = 34;
    private static final int ㅤࣱࣾࣧ = 27;
    private static final int ㅤࣰࣶࣷ = 141;
    private static final int ㅤࣩ࣭ࣨ = 3;
    private static final int ㅤ࣬ࣾࣨ = 3;
    private static final int ㅤࣲ࣮ࣤ = 9;
    private static final int ㅤࣶࣵࣤ = 209;
    private static final int ㅤࣲࣦࣵ = 47;
    private static final int ㅤࣶࣾࣷ = 15;
    private static final int ㅤ࣬ࣻࣤ = 21;
    private static final int ㅤࣶࣻࣧ = 25;
    private static final Blitter ㅤࣳࣥࣸ;
    private static final Blitter ㅤࣺ࣪ࣼ = (ㅤࣳࣥࣸ = Blitter.texture("guis/ex_pattern_access_terminal.png")).copy().src(0, 0, 6, 6);
    private static final Blitter ㅤࣶࣹࣳ = ㅤࣳࣥࣸ.copy().src(203, 0, 6, 6);
    private static final Blitter ㅤ࣯࣫ࣼ = ㅤࣳࣥࣸ.copy().src(0, 250, 6, 6);
    private static final Blitter ㅤࣣࣻ࣬ = ㅤࣳࣥࣸ.copy().src(184, 250, 6, 6);
    private static final Blitter ㅤࣩࣨࣴ = ㅤࣳࣥࣸ.copy().src(0, 6, 6, 6);
    private static final Blitter ㅤ࣮࣮ࣷ = ㅤࣳࣥࣸ.copy().src(203, 6, 6, 6);
    private static final Blitter ㅤࣲࣹ࣬ = ㅤࣳࣥࣸ.copy().src(6, 0, 6, 6);
    private static final Blitter ㅤࣾࣼࣼ = ㅤࣳࣥࣸ.copy().src(6, 250, 6, 6);
    private static final Blitter ㅤ࣮ࣩࣳ = ㅤࣳࣥࣸ.copy().src(6, 6, 6, 6);
    private static final Blitter ㅤࣥࣨࣻ = ㅤࣳࣥࣸ.copy().src(188, 51, 14, 18);
    private static final Blitter ㅤ࣯ࣸࣨ = ㅤࣳࣥࣸ.copy().src(188, 87, 14, 18);
    private static final Blitter ㅤࣼࣨࣽ = ㅤࣳࣥࣸ.copy().src(188, 141, 14, 18);
    private static final Blitter ㅤࣣࣸࣴ = ㅤࣳࣥࣸ.copy().src(21, 51, 18, 18);
    private static final Blitter ㅤࣦࣻࣧ = ㅤࣳࣥࣸ.copy().src(39, 51, 18, 18);
    private static final Blitter ㅤࣲ࣮࣭ = ㅤࣳࣥࣸ.copy().src(165, 51, 18, 18);
    private static final Blitter ㅤࣧࣼࣤ = ㅤࣳࣥࣸ.copy().src(21, 87, 18, 18);
    private static final Blitter ㅤࣰࣹࣳ = ㅤࣳࣥࣸ.copy().src(39, 87, 18, 18);
    private static final Blitter ㅤࣲࣺ࣬ = ㅤࣳࣥࣸ.copy().src(165, 87, 18, 18);
    private static final Blitter ㅤࣰࣱࣽ = ㅤࣳࣥࣸ.copy().src(21, 123, 18, 18);
    private static final Blitter ㅤ࣪ࣴ࣪ = ㅤࣳࣥࣸ.copy().src(39, 123, 18, 18);
    private static final Blitter ㅤࣲࣵࣴ = ㅤࣳࣥࣸ.copy().src(165, 123, 18, 18);
    private static final Blitter ㅤࣰࣦࣸ = ㅤࣳࣥࣸ.copy().src(21, 69, 18, 18);
    private static final Blitter ㅤࣣࣾࣤ = ㅤࣳࣥࣸ.copy().src(39, 69, 18, 18);
    private static final Blitter ㅤࣶࣶ࣫ = ㅤࣳࣥࣸ.copy().src(165, 69, 18, 18);
    private static final Blitter ㅤࣴ࣫ࣧ = ㅤࣳࣥࣸ.copy().src(21, 25, 10, 25);
    private static final Blitter[] ㅤ࣭ࣺࣧ = new Blitter[]{ㅤࣺ࣪ࣼ, ㅤࣲࣹ࣬, ㅤࣶࣹࣳ, ㅤࣩࣨࣴ, ㅤ࣮ࣩࣳ, ㅤ࣮࣮ࣷ, ㅤ࣯࣫ࣼ, ㅤࣾࣼࣼ, ㅤࣣࣻ࣬};
    private static final Blitter[] ㅤࣱࣲࣼ = new Blitter[]{ㅤࣣࣸࣴ, ㅤࣦࣻࣧ, ㅤࣲ࣮࣭, ㅤࣧࣼࣤ, ㅤࣰࣹࣳ, ㅤࣲࣺ࣬, ㅤࣰࣱࣽ, ㅤ࣪ࣴ࣪, ㅤࣲࣵࣴ};

    public ㅤࣲ࣫ࣥ(Me2in1Screen<?> var1) {
        super(var1, 0, 10, "exPatternTerminalPanel");
        var1.getWidgets().add("exPatternTerminalPanelScrollbar", this.ㅤࣦࣵࣥ(this.ㅤࣦࣵࣥ));
        ㅤ࣭ࣻ࣪.ㅤࣩࣸࣻ var2;
        if ((var2 = ((Me2in1Menu)var1.getMenu()).ㅤ࣭ࣩࣶ() == null ? null : ((Me2in1Menu)var1.getMenu()).ㅤ࣭ࣩࣶ().map().ㅤࣦࣵࣥ(this.ㅤࣩࣨࣴ())) != null) {
            this.ㅤࣺ࣬ࣾ(var2.ㅤࣺ࣬ࣾ, 1);
        }

        this.ㅤࣶࣹࣳ();
    }

    @Override
    public void updateBeforeRender() {
        super.updateBeforeRender();
        boolean var1 = !this.ㅤࣥࣨࣻ() && this.ㅤ࣭ࣤࣳ > 3;
        boolean var2 = this.ㅤ࣭ࣤࣳ > 6;
        AETextField var3 = this.ㅤࣱࣳࣥ.ㅤࣦࣵࣥ();
        AETextField var4 = this.ㅤࣱࣳࣥ.ㅤࣹࣳࣷ();
        AETextField var5 = this.ㅤࣱࣳࣥ.ㅤࣥࣼࣷ();
        if (var3 != null) {
            var3.setVisible(var1 && var2);
            var4.setVisible(var1);
            var5.setVisible(var1);
            var3.active = var1 && var2;
            var4.active = var1;
            var5.active = var1;
            if (var4.getWidth() <= 0) {
                var3.setWidth(141);
                var4.setWidth(141);
                var5.setWidth(141);
            }

            if (var4.getHeight() <= 0) {
                var3.setHeight(9 + 2);
                var4.setHeight(9 + 2);
                var5.setHeight(9 + 2);
            }

            if (var1) {
                var4.setPosition(this.ㅤࣲ࣮ࣤ() + 34, this.ㅤࣶࣵࣤ() + 27);
                var5.setPosition(this.ㅤࣲ࣮ࣤ() + 34, this.ㅤࣶࣵࣤ() + 27 + var3.getHeight() + 7);
            } else if (var4.isFocused() || var5.isFocused()) {
                var4.setFocused(false);
                var5.setFocused(false);
            }

            if (var1 && var2) {
                var3.setPosition(this.ㅤࣲ࣮ࣤ() + this.ㅤ࣬ࣻࣤ() - 64 - 10, this.ㅤࣶࣵࣤ() + 27 + var3.getHeight() + 7);
            } else if (var3.isFocused()) {
                var3.setFocused(false);
            }
        }

        this.ㅤࣦࣵࣥ.setVisible(!this.ㅤࣥࣨࣻ());
        this.ㅤࣦࣵࣥ.setPosition(new Point(this.ㅤࣹࣳࣷ + 47 + 18 * this.ㅤ࣭ࣤࣳ - ㅤࣥࣨࣻ.getSrcWidth() - 6, this.ㅤࣲ࣯ࣣ + 51 + 1));
        this.ㅤࣦࣵࣥ.setHeight(this.ㅤࣲࣦࣻ * 18 - 2);
        this.ㅤࣦࣵࣥ.setCaptureMouseWheel(false);
        this.ㅤࣱࣳࣥ.ㅤ࣮࣭ࣺ();
        this.ㅤࣱࣳࣥ.getVerticalToolbar().buttons.forEach(var1x -> {
            var1x.visible = !this.ㅤࣥࣨࣻ();
            var1x.active = !this.ㅤࣥࣨࣻ();
        });
        this.ㅤࣱࣳࣥ.getVerticalToolbar().setPosition(new Point(this.ㅤࣹࣳࣷ, this.ㅤࣲ࣯ࣣ + 4));
        this.ㅤࣱࣳࣥ.ㅤࣦࣵࣥ.visible = !this.ㅤࣥࣨࣻ();
        this.ㅤࣱࣳࣥ.ㅤࣦࣵࣥ.setPosition(this.ㅤࣲ࣮ࣤ() + this.ㅤ࣬ࣻࣤ() - 25, this.ㅤࣶࣵࣤ() - 4);
        this.ㅤࣱࣳࣥ.ㅤࣦࣵࣥ.setStyle(Style.CORNER);
    }

    public boolean onMouseWheel(Point var1, double var2) {
        return !this.ㅤࣥࣨࣻ() && !this.ㅤࣦࣵࣥ(var1) ? this.ㅤࣦࣵࣥ.onMouseWheel(var1, var2) : false;
    }

    @Override
    public void drawBackgroundLayer(GuiGraphics var1, Rect2i var2, Point var3) {
        if (this.ㅤࣥࣨࣻ()) {
            super.drawBackgroundLayer(var1, var2, var3);
        } else {
            this.ㅤ࣮࣭ࣺ(var3);
            int var9 = this.ㅤࣲ࣮ࣤ();
            int var11 = this.ㅤࣶࣵࣤ();
            BlitterHelper var4 = BlitterHelper.of(var1);
            int var5 = 47 + 18 * this.ㅤ࣭ࣤࣳ;
            var4.ㅤࣺ࣬ࣾ(ㅤ࣭ࣺࣧ, var9, var11, var5, this.ㅤࣲࣶࣥ());
            ㅤࣴ࣫ࣧ.dest(var9 + 21, var11 + 25).blit(var1);
            int var6 = this.ㅤࣦࣵࣥ.getCurrentScroll();
            int var12 = var11 + 51;
            int var7 = ㅤࣥࣨࣻ.getSrcWidth();
            var5 = var9 + var5 - 6 - 1 - var7;
            var4.ㅤࣺ࣬ࣾ(ㅤࣥࣨࣻ, ㅤ࣯ࣸࣨ, ㅤࣼࣨࣽ, var5, var12, var7, 18 * this.ㅤࣲࣦࣻ);
            int var10 = var9 + 15 + 6;
            var4.ㅤࣦࣵࣥ(ㅤࣱࣲࣼ, var10, var12, this.ㅤ࣭ࣤࣳ, this.ㅤࣲࣦࣻ);

            for (int var13 = 0; var13 < this.ㅤࣲࣦࣻ; var13++) {
                for (int var15 = 0; var15 < this.ㅤ࣭ࣤࣳ; var15++) {
                    Me2in1Screen.ㅤ࣯ࣩࣥ var16;
                    if (var6 + var13 < this.ㅤࣱࣳࣥ.ㅤࣲࣶࣥ() && (var16 = this.ㅤࣱࣳࣥ.ㅤࣦࣵࣥ(var6 + var13)) instanceof Me2in1Screen.ㅤࣩࣶࣤ) {
                        Me2in1Screen.ㅤࣩࣶࣤ var17 = (Me2in1Screen.ㅤࣩࣶࣤ)var16;
                        if (var15 < var17.slots()) {
                            boolean var18 = var15 == 0;
                            boolean var8 = var15 == this.ㅤ࣭ࣤࣳ - 1;
                            this.ㅤࣦࣵࣥ(var18, var8).dest(var10 + var15 * 18, var12).blit(var1);
                        }
                    }
                }

                var12 += 18;
            }
        }
    }

    @Override
    public void drawForegroundLayer(GuiGraphics var1, Rect2i var2, Point var3) {
        ((Me2in1Menu)this.ㅤࣱࣳࣥ.getMenu()).slots.removeIf(var0 -> var0 instanceof PatternSlot);
        this.ㅤࣱࣳࣥ.ㅤࣱࣳࣥ().forEach((var0, var1x) -> var1x.setVisibility(false));
        if (this.ㅤࣥࣨࣻ()) {
            super.drawForegroundLayer(var1, var2, var3);
        } else {
            int var4 = this.ㅤࣹࣳࣷ + this.ㅤࣥࣼࣷ() + 21;
            int var5 = this.ㅤࣲ࣯ࣣ + this.ㅤࣹࣳࣷ() + 8;
            Font var6 = Minecraft.getInstance().font;
            Component var7 = this.ㅤࣱࣳࣥ.ㅤࣹࣦ࣪();
            if (this.ㅤࣦࣵࣥ(var1, var4, var5, var6.width(var7), 9)) {
                var1.drawString(var6, var7, var4, var5, ChatFormatting.DARK_GRAY.getColor(), false);
                var1.disableScissor();
            }

            this.ㅤࣱࣳࣥ.ㅤࣦࣵࣥ(var1, this.ㅤࣲ࣮ࣤ(), this.ㅤࣶࣵࣤ(), var3.getX(), var3.getY());
            super.drawForegroundLayer(var1, var2, var3);
        }
    }

    @Override
    public boolean ㅤࣦࣵࣥ(Slot var1) {
        return var1 instanceof PatternSlot;
    }

    @Override
    public void ㅤࣦࣵࣥ(Consumer<Rect2i> var1) {
        super.ㅤࣦࣵࣥ(var1);
        if (!this.ㅤࣥࣨࣻ()) {
            VerticalButtonBar var2;
            if (!(var2 = this.ㅤࣱࣳࣥ.getVerticalToolbar()).buttons.isEmpty()) {
                var1.accept(var2.getBounds());
            }

            TabButton var3 = this.ㅤࣱࣳࣥ.ㅤࣦࣵࣥ;
            var1.accept(new Rect2i(var3.getX() - this.ㅤࣱࣳࣥ.getGuiLeft(), var3.getY() - this.ㅤࣱࣳࣥ.getGuiTop(), var3.getWidth(), var3.getHeight()));
        }
    }

    @Override
    public void ㅤࣺ࣬ࣾ(Consumer<AbstractWidget> var1) {
        super.ㅤࣺ࣬ࣾ(var1);
        AETextField var2;
        if ((var2 = this.ㅤࣱࣳࣥ.ㅤࣹࣳࣷ()) != null) {
            var1.accept(var2);
            var1.accept(this.ㅤࣱࣳࣥ.ㅤࣥࣼࣷ());
        }

        for (Button var3 : this.ㅤࣱࣳࣥ.getVerticalToolbar().buttons) {
            var1.accept(var3);
        }
    }

    @Override
    int ㅤࣥࣼࣷ() {
        return 3;
    }

    @Override
    int ㅤࣹࣳࣷ() {
        return 3;
    }

    public Rect2i getBounds() {
        return this.ㅤࣥࣨࣻ() ? this.ㅤ࣯࣫ࣼ() : new Rect2i(this.ㅤ࣭ࣤࣳ(), this.ㅤࣰࣥࣳ(), this.ㅤ࣬ࣻࣤ(), this.ㅤࣲࣶࣥ());
    }

    @Override
    protected int ㅤࣱࣳࣥ() {
        return 2;
    }

    @Override
    protected int ㅤ࣮࣭ࣺ() {
        return 9;
    }

    @Override
    protected int ㅤ࣯ࣴ࣪() {
        return 2;
    }

    @Override
    protected int ㅤࣺ࣬ࣾ() {
        return 2;
    }

    @Override
    protected int ㅤࣲ࣯ࣣ() {
        return 209;
    }

    @Override
    protected int ㅤࣲࣦࣻ() {
        return 63;
    }

    @Override
    protected int ㅤࣲࣶࣥ() {
        return this.ㅤࣲࣦࣻ() + this.ㅤࣾࣼࣼ() * 18;
    }

    @Override
    protected int ㅤ࣭ࣩࣶ() {
        return -2;
    }

    @Override
    protected int ㅤࣹࣦ࣪() {
        return -2;
    }

    public void ㅤࣩࣴࣻ() {
        this.ㅤࣦࣵࣥ.setHeight(this.ㅤࣲࣦࣻ * 18 - 2);
        this.ㅤࣦࣵࣥ.setRange(0, this.ㅤࣱࣳࣥ.ㅤࣲࣶࣥ() - this.ㅤࣲࣦࣻ, 2);
    }

    private Blitter ㅤࣦࣵࣥ(boolean var1, boolean var2) {
        if (var1) {
            return ㅤࣰࣦࣸ;
        } else {
            return var2 ? ㅤࣶࣶ࣫ : ㅤࣣࣾࣤ;
        }
    }

    @Generated
    public Scrollbar ㅤ࣮ࣽࣨ() {
        return this.ㅤࣦࣵࣥ;
    }
}
