package com.gtolib;

import appeng.api.config.ActionItems;
import appeng.client.Point;
import appeng.client.gui.ICompositeWidget;
import appeng.client.gui.Icon;
import appeng.client.gui.style.Blitter;
import appeng.client.gui.widgets.ActionButton;
import appeng.client.gui.widgets.ToggleButton;
import appeng.core.localization.ButtonToolTips;
import com.gtolib.api.ae2.me2in1.Me2in1Menu;
import com.gtolib.api.ae2.me2in1.Me2in1Screen;
import java.util.List;
import lombok.Generated;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.renderer.Rect2i;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;

public abstract class ㅤࣲ࣮ࣴ implements ICompositeWidget {
    private static final Blitter ㅤࣲ࣯ࣣ = Blitter.texture("guis/encoding_module.png").src(0, 0, 140, 86);
    protected final ActionButton ㅤࣦࣵࣥ;
    protected final ㅤࣵࣤ࣪ ㅤࣺ࣬ࣾ;
    protected final Me2in1Menu ㅤ࣮࣭ࣺ;
    protected final Me2in1Screen<?> ㅤࣦࣨࣻ;
    protected boolean ㅤ࣯ࣴ࣪ = false;
    protected final ㅤ࣬ࣵࣷ ㅤࣱࣳࣥ;
    protected int ㅤࣥࣼࣷ;
    protected int ㅤࣹࣳࣷ;
    private static final int ㅤࣲࣦࣻ = -9;
    private static final int ㅤ࣭ࣤࣳ = -12;

    public ㅤࣲ࣮ࣴ(ㅤ࣬ࣵࣷ var1) {
        this.ㅤࣦࣨࣻ = var1.ㅤࣣࣻ࣬();
        this.ㅤࣱࣳࣥ = var1;
        this.ㅤ࣮࣭ࣺ = (Me2in1Menu)this.ㅤࣦࣨࣻ.getMenu();
        this.ㅤࣺ࣬ࣾ = this.ㅤ࣮࣭ࣺ.getEncoding();
        this.ㅤࣦࣵࣥ = new ActionButton(ActionItems.CLOSE, var1x -> this.ㅤࣺ࣬ࣾ.ㅤࣱࣳࣥ());
        this.ㅤࣦࣵࣥ.setHalfSize(true);
        this.ㅤࣦࣵࣥ("clearBtn" + this.getClass().getSimpleName(), this.ㅤࣦࣵࣥ);
    }

    protected final void ㅤࣦࣵࣥ(String var1, AbstractWidget var2) {
        this.ㅤࣦࣨࣻ.ㅤ࣮ࣽࣨ().put(var1, this.ㅤࣱࣳࣥ.ㅤࣦࣵࣥ(var2));
    }

    public abstract ItemStack ㅤࣦࣵࣥ();

    public abstract Component ㅤࣺ࣬ࣾ();

    public void setPosition(Point var1) {
        this.ㅤࣥࣼࣷ = var1.getX();
        this.ㅤࣹࣳࣷ = var1.getY();
    }

    public void drawBackgroundLayer(GuiGraphics var1, Rect2i var2, Point var3) {
        ㅤࣲ࣯ࣣ.dest(this.ㅤࣥࣼࣷ + var2.getX() + -9, this.ㅤࣹࣳࣷ + var2.getY() + -12).blit(var1);
    }

    public void setSize(int var1, int var2) {
    }

    public Rect2i getBounds() {
        return new Rect2i(this.ㅤࣥࣼࣷ, this.ㅤࣹࣳࣷ, 126, 68);
    }

    public void ㅤࣦࣵࣥ(boolean var1) {
        this.ㅤ࣯ࣴ࣪ = var1;
        this.ㅤࣦࣵࣥ.setVisibility(var1);
    }

    public boolean isVisible() {
        return this.ㅤ࣯ࣴ࣪;
    }

    protected ToggleButton ㅤ࣮࣭ࣺ() {
        ToggleButton var1;
        (var1 = new ToggleButton(Icon.SUBSTITUTION_ENABLED, Icon.SUBSTITUTION_DISABLED, this.ㅤࣺ࣬ࣾ::ㅤ࣮࣭ࣺ)).setHalfSize(true);
        var1.setTooltipOn(List.of(ButtonToolTips.SubstitutionsOn.text(), ButtonToolTips.SubstitutionsDescEnabled.text()));
        var1.setTooltipOff(List.of(ButtonToolTips.SubstitutionsOff.text(), ButtonToolTips.SubstitutionsDescDisabled.text()));
        return var1;
    }

    protected int ㅤࣦࣨࣻ() {
        return this.ㅤࣦࣨࣻ.getGuiLeft();
    }

    protected int ㅤ࣯ࣴ࣪() {
        return this.ㅤࣦࣨࣻ.getGuiTop();
    }

    @Generated
    public Me2in1Screen<?> ㅤࣱࣳࣥ() {
        return this.ㅤࣦࣨࣻ;
    }
}
