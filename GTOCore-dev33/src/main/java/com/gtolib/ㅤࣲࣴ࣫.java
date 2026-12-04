package com.gtolib;

import appeng.client.Point;
import appeng.client.gui.AEBaseScreen;
import appeng.client.gui.ICompositeWidget;
import appeng.client.gui.Tooltip;
import com.gtolib.api.ae2.me2in1.Me2in1Screen;
import java.util.List;
import java.util.function.Consumer;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.renderer.Rect2i;
import org.jetbrains.annotations.Nullable;

public final class ㅤࣲࣴ࣫ implements ICompositeWidget {
    private final Me2in1Screen<?> ㅤࣦࣵࣥ;
    private final ㅤ࣯ࣵࣷ ㅤࣺ࣬ࣾ;
    private final ICompositeWidget ㅤ࣮࣭ࣺ;

    public ㅤࣲࣴ࣫(Me2in1Screen<?> var1, ㅤ࣯ࣵࣷ var2, ICompositeWidget var3) {
        this.ㅤࣦࣵࣥ = var1;
        this.ㅤࣺ࣬ࣾ = var2;
        this.ㅤ࣮࣭ࣺ = var3;
    }

    public ICompositeWidget ㅤࣦࣵࣥ() {
        return this.ㅤ࣮࣭ࣺ;
    }

    public ㅤ࣯ࣵࣷ ㅤࣺ࣬ࣾ() {
        return this.ㅤࣺ࣬ࣾ;
    }

    private boolean ㅤࣦࣵࣥ(int var1, int var2) {
        return this.ㅤࣦࣵࣥ.ㅤࣦࣵࣥ(this.ㅤࣺ࣬ࣾ, var1, var2, 1, 1);
    }

    public boolean isVisible() {
        return this.ㅤ࣮࣭ࣺ.isVisible();
    }

    public void setPosition(Point var1) {
        this.ㅤ࣮࣭ࣺ.setPosition(var1);
    }

    public void setSize(int var1, int var2) {
        this.ㅤ࣮࣭ࣺ.setSize(var1, var2);
    }

    public Rect2i getBounds() {
        return this.ㅤ࣮࣭ࣺ.getBounds();
    }

    public void addExclusionZones(List<Rect2i> var1, Rect2i var2) {
        this.ㅤ࣮࣭ࣺ.addExclusionZones(var1, var2);
    }

    public void populateScreen(Consumer<AbstractWidget> var1, Rect2i var2, AEBaseScreen<?> var3) {
        this.ㅤ࣮࣭ࣺ.populateScreen(var1, var2, var3);
    }

    public void tick() {
        this.ㅤ࣮࣭ࣺ.tick();
    }

    public void updateBeforeRender() {
        this.ㅤ࣮࣭ࣺ.updateBeforeRender();
    }

    public void drawBackgroundLayer(GuiGraphics var1, Rect2i var2, Point var3) {
        this.ㅤ࣮࣭ࣺ.drawBackgroundLayer(var1, var2, var3);
    }

    public void drawForegroundLayer(GuiGraphics var1, Rect2i var2, Point var3) {
        Rect2i var4 = this.ㅤ࣮࣭ࣺ.getBounds();
        Rect2i var5 = this.ㅤࣺ࣬ࣾ.getBounds();
        int var6 = Math.min(var4.getX(), var5.getX());
        int var7 = Math.min(var4.getY(), var5.getY());
        int var8 = Math.max(var4.getX() + var4.getWidth(), var5.getX() + var5.getWidth());
        int var9 = Math.max(var4.getY() + var4.getHeight(), var5.getY() + var5.getHeight());
        if (this.ㅤࣦࣵࣥ.ㅤࣦࣵࣥ(var1, this.ㅤࣺ࣬ࣾ, var6, var7, var8 - var6, var9 - var7, var4)) {
            this.ㅤ࣮࣭ࣺ.drawForegroundLayer(var1, var2, var3);
            var1.disableScissor();
        }
    }

    public boolean onMouseDown(Point var1, int var2) {
        return this.ㅤࣦࣵࣥ(var1.getX(), var1.getY()) ? false : this.ㅤ࣮࣭ࣺ.onMouseDown(var1, var2);
    }

    public boolean wantsAllMouseDownEvents() {
        return this.ㅤ࣮࣭ࣺ.wantsAllMouseDownEvents();
    }

    public boolean onMouseUp(Point var1, int var2) {
        return this.ㅤ࣮࣭ࣺ.onMouseUp(var1, var2);
    }

    public boolean wantsAllMouseUpEvents() {
        return this.ㅤ࣮࣭ࣺ.wantsAllMouseUpEvents();
    }

    public boolean onMouseDrag(Point var1, int var2) {
        return this.ㅤ࣮࣭ࣺ.onMouseDrag(var1, var2);
    }

    public boolean onMouseWheel(Point var1, double var2) {
        return this.ㅤࣦࣵࣥ(var1.getX(), var1.getY()) ? false : this.ㅤ࣮࣭ࣺ.onMouseWheel(var1, var2);
    }

    public boolean wantsAllMouseWheelEvents() {
        return this.ㅤ࣮࣭ࣺ.wantsAllMouseWheelEvents();
    }

    @Nullable
    public Tooltip getTooltip(int var1, int var2) {
        return this.ㅤࣦࣵࣥ(var1, var2) ? null : this.ㅤ࣮࣭ࣺ.getTooltip(var1, var2);
    }
}
