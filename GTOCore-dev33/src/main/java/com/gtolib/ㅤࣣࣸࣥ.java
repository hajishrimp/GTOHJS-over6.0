package com.gtolib;

import appeng.client.Point;
import appeng.client.gui.AEBaseScreen;
import appeng.client.gui.Icon;
import appeng.client.gui.widgets.ConfirmableTextField;
import appeng.client.gui.widgets.IconButton;
import com.gto.ae.client.gui.widgets.AEListBox.ListItem;
import com.gtolib.api.ae2.me2in1.emi.CategoryMappingSubScreen;
import dev.emi.emi.api.recipe.EmiRecipeCategory;
import java.util.function.Consumer;
import lombok.Generated;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.client.renderer.Rect2i;
import net.minecraft.network.chat.Component;

public class ㅤࣣࣸࣥ implements ListItem {
    private boolean ㅤࣦࣵࣥ = true;
    private int ㅤࣺ࣬ࣾ;
    private int ㅤ࣮࣭ࣺ;
    private int ㅤࣦࣨࣻ = 100;
    private int ㅤ࣯ࣴ࣪ = 25;
    private final EmiRecipeCategory ㅤࣱࣳࣥ;
    private String ㅤࣥࣼࣷ;
    final ConfirmableTextField ㅤࣹࣳࣷ;
    private final IconButton ㅤࣲ࣯ࣣ;
    private final CategoryMappingSubScreen ㅤࣲࣦࣻ;

    public ㅤࣣࣸࣥ(EmiRecipeCategory var1, String var2, final CategoryMappingSubScreen var3, Consumer<AbstractWidget> var4) {
        this.ㅤࣱࣳࣥ = var1;
        this.ㅤࣥࣼࣷ = var2;
        this.ㅤࣲࣦࣻ = var3;
        ㅤ࣫࣬ࣧ.ㅤࣦࣵࣥ(var1.id, var2);
        this.ㅤࣹࣳࣷ = new ConfirmableTextField(var3.getStyle(), Minecraft.getInstance().font, 0, 0, 40, 10) {
            public void onClick(double var1, double var3x) {
                super.onClick(var1, var3x);
                var3.setFocused(ㅤࣣࣸࣥ.this.ㅤࣹࣳࣷ);
            }
        };
        this.ㅤࣹࣳࣷ.setBordered(false);
        this.ㅤࣹࣳࣷ.setTextColor(16777215);
        this.ㅤࣹࣳࣷ.setSelectionColor(-16777088);
        this.ㅤࣹࣳࣷ.setValue(this.ㅤࣥࣼࣷ);
        this.ㅤࣹࣳࣷ.setOnConfirm(() -> this.ㅤࣦࣵࣥ(this.ㅤࣹࣳࣷ));
        this.ㅤࣹࣳࣷ.setResponder(var2x -> {
            this.ㅤࣥࣼࣷ = var2x;
            ㅤ࣫࣬ࣧ.ㅤࣦࣵࣥ(var1.id, var2x);
        });
        this.ㅤࣲ࣯ࣣ = new IconButton(var2x -> {
            ㅤ࣫࣬ࣧ.ㅤࣦࣵࣥ(var1.id);
            var3.ㅤࣦࣵࣥ();
        }) {
            protected Icon getIcon() {
                return Icon.CLEAR;
            }
        };
        this.ㅤࣲ࣯ࣣ.setTooltip(Tooltip.create(Component.translatable("gui.tooltips.ae2.Clear")));
    }

    public void setVisible(boolean var1) {
        this.ㅤࣦࣵࣥ = var1;
        this.ㅤࣹࣳࣷ.setVisible(var1);
        this.ㅤࣲ࣯ࣣ.setVisibility(var1);
    }

    public void populateScreen(Consumer<AbstractWidget> var1, Rect2i var2, AEBaseScreen<?> var3) {
        var1.accept(this.ㅤࣹࣳࣷ);
        var1.accept(this.ㅤࣲ࣯ࣣ);
    }

    public boolean isVisible() {
        return this.ㅤࣦࣵࣥ;
    }

    public void setPosition(Point var1) {
        this.ㅤࣺ࣬ࣾ = var1.getX();
        this.ㅤ࣮࣭ࣺ = var1.getY();
    }

    public Rect2i getBounds() {
        return new Rect2i(this.ㅤࣺ࣬ࣾ, this.ㅤ࣮࣭ࣺ, this.ㅤࣦࣨࣻ, this.ㅤ࣯ࣴ࣪);
    }

    public void ㅤࣦࣵࣥ(ConfirmableTextField var1) {
        ㅤ࣫࣬ࣧ.ㅤࣦࣵࣥ(this.ㅤࣱࣳࣥ.id, var1.getValue());
        this.ㅤࣥࣼࣷ = var1.getValue();
    }

    public void onRemove() {
        if (this.ㅤࣹࣳࣷ.isHoveredOrFocused()) {
            this.ㅤࣹࣳࣷ.setFocused(false);
        }

        this.ㅤࣲࣦࣻ.removeWidget(this.ㅤࣹࣳࣷ);
        this.ㅤࣲࣦࣻ.removeWidget(this.ㅤࣲ࣯ࣣ);
    }

    public void drawForegroundLayer(GuiGraphics var1, Rect2i var2, Point var3) {
        if (this.ㅤࣦࣵࣥ) {
            var1.drawString(Minecraft.getInstance().font, this.ㅤࣱࣳࣥ.getName(), var2.getX(), var2.getY(), 16777215);
            var1.pose().pushPose();
            var1.pose().translate(-this.ㅤࣲࣦࣻ.getGuiLeft(), -this.ㅤࣲࣦࣻ.getGuiTop(), 0.0F);
            this.ㅤࣹࣳࣷ.render(var1, var3.getX(), var3.getY(), Minecraft.getInstance().getDeltaFrameTime());
            this.ㅤࣲ࣯ࣣ.render(var1, var3.getX(), var3.getY(), Minecraft.getInstance().getDeltaFrameTime());
            var1.pose().popPose();
        }
    }

    public void updateBeforeRender() {
        this.ㅤࣹࣳࣷ.setX(this.ㅤࣺ࣬ࣾ + this.ㅤࣲࣦࣻ.getGuiLeft());
        this.ㅤࣹࣳࣷ.setY(this.ㅤ࣮࣭ࣺ + this.ㅤࣲࣦࣻ.getGuiTop() + 10);
        this.ㅤࣹࣳࣷ.setWidth(this.ㅤࣦࣨࣻ - 24);
        this.ㅤࣹࣳࣷ.setHeight(this.ㅤ࣯ࣴ࣪ / 2);
        this.ㅤࣲ࣯ࣣ.setY(this.ㅤ࣮࣭ࣺ + this.ㅤࣲࣦࣻ.getGuiTop() + 8);
        this.ㅤࣲ࣯ࣣ.setX(this.ㅤࣺ࣬ࣾ + this.ㅤࣦࣨࣻ - 20 + this.ㅤࣲࣦࣻ.getGuiLeft());
    }

    public boolean onMouseDown(Point var1, int var2) {
        int var3 = this.ㅤࣲࣦࣻ.getGuiLeft() + var1.getX();
        int var4 = this.ㅤࣲࣦࣻ.getGuiTop() + var1.getY();
        return this.ㅤࣹࣳࣷ.mouseClicked(var3, var4, var2) || this.ㅤࣲ࣯ࣣ.mouseClicked(var3, var4, var2);
    }

    public boolean onMouseUp(Point var1, int var2) {
        int var3 = this.ㅤࣲࣦࣻ.getGuiLeft() + var1.getX();
        int var4 = this.ㅤࣲࣦࣻ.getGuiTop() + var1.getY();
        return this.ㅤࣹࣳࣷ.mouseReleased(var3, var4, var2) || this.ㅤࣲ࣯ࣣ.mouseReleased(var3, var4, var2);
    }

    @Generated
    public int ㅤࣦࣵࣥ() {
        return this.ㅤࣺ࣬ࣾ;
    }

    @Generated
    public int ㅤࣺ࣬ࣾ() {
        return this.ㅤ࣮࣭ࣺ;
    }

    @Generated
    public int ㅤ࣮࣭ࣺ() {
        return this.ㅤࣦࣨࣻ;
    }

    @Generated
    public int ㅤࣦࣨࣻ() {
        return this.ㅤ࣯ࣴ࣪;
    }

    @Generated
    public void ㅤࣦࣵࣥ(int var1) {
        this.ㅤࣺ࣬ࣾ = var1;
    }

    @Generated
    public void ㅤࣺ࣬ࣾ(int var1) {
        this.ㅤ࣮࣭ࣺ = var1;
    }

    @Generated
    public void ㅤ࣮࣭ࣺ(int var1) {
        this.ㅤࣦࣨࣻ = var1;
    }

    @Generated
    public void ㅤࣦࣨࣻ(int var1) {
        this.ㅤ࣯ࣴ࣪ = var1;
    }

    @Generated
    public ConfirmableTextField ㅤ࣯ࣴ࣪() {
        return this.ㅤࣹࣳࣷ;
    }

    @Generated
    public IconButton ㅤࣱࣳࣥ() {
        return this.ㅤࣲ࣯ࣣ;
    }
}
