package com.gtolib;

import com.gregtechceu.gtceu.uipro.Horizontal;
import com.gregtechceu.gtceu.uipro.ILocalUI;
import com.gregtechceu.gtceu.uipro.UIElement;
import com.gregtechceu.gtceu.uipro.elements.Button;
import com.gregtechceu.gtceu.uipro.elements.ButtonGroup;
import com.gregtechceu.gtceu.uipro.elements.DecimalField;
import com.gregtechceu.gtceu.uipro.elements.Form;
import com.gregtechceu.gtceu.uipro.elements.InfoIcon;
import com.gregtechceu.gtceu.uipro.elements.NumberField;
import com.gregtechceu.gtceu.uipro.elements.TextLine;
import com.gregtechceu.gtceu.uipro.styletemplate.UIStyleManager;
import com.gregtechceu.gtceu.uipro.styletemplate.UITheme;
import com.gregtechceu.gtceu.uipro.styletemplate.UITheme.ButtonVariant;
import com.gtolib.drone.client.DroneClient;
import com.gtolib.monitor.client.MonitorHudScreen;
import com.lowdragmc.lowdraglib.gui.modular.IUIHolder;
import com.lowdragmc.lowdraglib.gui.modular.ModularUI;
import com.lowdragmc.lowdraglib.gui.modular.ModularUIGuiContainer;
import com.lowdragmc.lowdraglib.gui.texture.IGuiTexture;
import com.lowdragmc.lowdraglib.gui.widget.Widget;
import com.mojang.blaze3d.platform.Window;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.renderer.Rect2i;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import org.joml.Vector3f;

public final class ㅤࣱࣤࣨ extends ModularUIGuiContainer {
    private static final int ㅤࣦࣵࣥ = 162;
    static final ㅤࣺࣸࣽ[] ㅤࣺ࣬ࣾ = ㅤࣺࣸࣽ.values();
    static final ㅤࣣࣤࣾ.ㅤ࣯ࣩࣥ[] ㅤ࣮࣭ࣺ = new ㅤࣣࣤࣾ.ㅤ࣯ࣩࣥ[]{ㅤࣣࣤࣾ.ㅤ࣯ࣩࣥ.APNG, ㅤࣣࣤࣾ.ㅤ࣯ࣩࣥ.GIF};
    private final Screen ㅤࣦࣨࣻ;
    final ㅤࣰ࣮ࣸ ㅤ࣯ࣴ࣪ = DroneClient.ㅤࣲࣶࣥ();
    final float ㅤࣱࣳࣥ;
    final Rect2i ㅤࣥࣼࣷ = new Rect2i(0, 0, 1, 1);
    private final ㅤࣱࣤࣨ.ㅤࣩࣸࣻ ㅤࣹࣳࣷ;
    private final ModularUI ㅤࣲ࣯ࣣ;
    boolean ㅤࣲࣦࣻ;
    double ㅤ࣭ࣤࣳ;
    double ㅤࣰࣥࣳ = 6.0;
    int ㅤ࣭ࣩࣶ = 50;
    int ㅤࣹࣦ࣪ = 90;
    int ㅤࣲࣶࣥ;
    int ㅤࣩࣴࣻ;
    ㅤࣣࣤࣾ.ㅤ࣯ࣩࣥ ㅤ࣮ࣽࣨ = ㅤࣣࣤࣾ.ㅤ࣯ࣩࣥ.APNG;
    ㅤࣶࣴࣸ ㅤࣹ࣪ࣵ;
    Component ㅤ࣫ࣼࣴ = Component.empty();
    private boolean ㅤࣱࣾࣧ;

    public ㅤࣱࣤࣨ(Screen var1, Rect2i var2) {
        super(ㅤࣦࣵࣥ(), -1);
        this.ㅤࣦࣨࣻ = var1 instanceof MonitorHudScreen ? null : var1;
        this.ㅤࣱࣳࣥ = (float)var2.getWidth() / var2.getHeight();
        this.ㅤ࣭ࣤࣳ = 90.0F - this.ㅤ࣯ࣴ࣪.ㅤࣦࣨࣻ().yaw();
        this.ㅤࣹࣳࣷ = new ㅤࣱࣤࣨ.ㅤࣩࣸࣻ();
        this.modularUI.widget(this.ㅤࣹࣳࣷ);
        this.modularUI.initWidgets();
        this.ㅤࣲ࣯ࣣ = this.ㅤ࣯ࣴ࣪.ㅤࣦࣵࣥ(this.modularUI);
    }

    private static ModularUI ㅤࣦࣵࣥ() {
        Minecraft var0;
        Window var1 = (var0 = Minecraft.getInstance()).getWindow();
        return new ModularUI(var1.getGuiScaledWidth(), var1.getGuiScaledHeight(), IUIHolder.EMPTY, var0.player);
    }

    public void init() {
        if (!this.ㅤࣱࣾࣧ) {
            UIStyleManager.pushOverride(UIStyleManager.STARFIELD_ID, UIStyleManager.STARFIELD_ID);
            this.ㅤࣱࣾࣧ = true;
        }

        this.modularUI.setSize(this.width, this.height);
        this.ㅤࣹࣳࣷ.layout(var1 -> var1.size(this.width, this.height));
        super.init();
    }

    boolean ㅤࣺ࣬ࣾ() {
        return this.ㅤࣹ࣪ࣵ != null && !this.ㅤࣹ࣪ࣵ.ㅤࣦࣵࣥ();
    }

    private void ㅤ࣮࣭ࣺ() {
        this.ㅤࣹࣳࣷ.ㅤࣹࣳࣷ.ㅤࣺ࣬ࣾ();
        this.ㅤࣹࣳࣷ.ㅤࣦࣵࣥ();
        int var1 = (int)Math.round(this.ㅤࣰࣥࣳ * 1000.0);
        int var2 = this.ㅤ࣭ࣩࣶ;
        if (this.ㅤࣲࣦࣻ && this.ㅤ࣮ࣽࣨ == ㅤࣣࣤࣾ.ㅤ࣯ࣩࣥ.GIF) {
            var1 = Math.max(10, Math.round(var1 / 10.0F) * 10);
            var2 = Math.max(10, Math.round(var2 / 10.0F) * 10);
        }

        int var3 = (var1 + var2 - 1) / var2;
        if (!this.ㅤࣲࣦࣻ || var3 >= 2 && var3 <= 3600) {
            if (!this.ㅤࣲࣦࣻ || this.ㅤࣦࣨࣻ()) {
                this.ㅤࣹࣳࣷ.ㅤࣹࣳࣷ.ㅤࣦࣵࣥ();
                int[] var4;
                if ((var4 = this.ㅤ࣯ࣴ࣪.ㅤࣦࣵࣥ(this.ㅤࣥࣼࣷ, this.ㅤ࣯ࣴ࣪.ㅤࣥࣼࣷ())) == null) {
                    this.ㅤ࣫ࣼࣴ = this.ㅤ࣯ࣴ࣪.ㅤࣺ࣬ࣾ();
                } else {
                    this.ㅤࣹ࣪ࣵ = new ㅤࣶࣴࣸ(
                        this.ㅤ࣯ࣴ࣪, var4[0], var4[1], var1, var2, this.ㅤࣲࣦࣻ ? this.ㅤ࣮ࣽࣨ : ㅤࣣࣤࣾ.ㅤ࣯ࣩࣥ.PNG, this.ㅤࣹࣦ࣪, this.ㅤࣲࣶࣥ, this.ㅤࣩࣴࣻ, this.ㅤ࣭ࣤࣳ
                    );
                    this.ㅤࣰࣥࣳ = var1 / 1000.0;
                    this.ㅤ࣭ࣩࣶ = var2;
                    this.ㅤ࣫ࣼࣴ = Component.empty();
                }
            }
        } else {
            this.ㅤ࣫ࣼࣴ = Component.translatable("gtocore.drone.orbit_invalid");
        }
    }

    private boolean ㅤࣦࣨࣻ() {
        Vector3f var1;
        if (Math.hypot((var1 = this.ㅤ࣯ࣴ࣪.ㅤ࣯ࣴ࣪().sub(this.ㅤ࣯ࣴ࣪.ㅤࣱࣳࣥ())).x, var1.z) < Math.max(0.001, var1.length() * 1.0E-5)) {
            this.ㅤ࣫ࣼࣴ = Component.translatable("gtocore.drone.orbit_position");
            return false;
        } else {
            return true;
        }
    }

    void ㅤ࣯ࣴ࣪() {
        if (this.ㅤ࣯ࣴ࣪.ㅤ࣮࣭ࣺ() && this.ㅤࣦࣨࣻ()) {
            this.ㅤ࣯ࣴ࣪.ㅤࣦࣵࣥ(new ㅤ࣬ࣧ࣪(this.ㅤ࣯ࣴ࣪.ㅤࣱࣳࣥ(), this.ㅤ࣯ࣴ࣪.ㅤ࣯ࣴ࣪(), this.ㅤ࣭ࣤࣳ).ㅤࣦࣵࣥ(0.0));
            this.ㅤ࣫ࣼࣴ = Component.empty();
        }
    }

    private void ㅤࣱࣳࣥ() {
        if (this.ㅤࣹ࣪ࣵ != null) {
            this.ㅤࣹ࣪ࣵ.ㅤ࣮࣭ࣺ();
            this.ㅤ࣫ࣼࣴ = this.ㅤࣹ࣪ࣵ.ㅤࣺ࣬ࣾ();
        }
    }

    public void containerTick() {
        if (DroneClient.ㅤࣺ࣬ࣾ() && DroneClient.ㅤࣦࣨࣻ() == ㅤࣲ࣭࣫.MODEL) {
            super.containerTick();
        } else {
            this.minecraft.setScreen(null);
        }
    }

    public void renderBackground(GuiGraphics var1) {
    }

    public boolean isPauseScreen() {
        return false;
    }

    public void onClose() {
        this.ㅤࣱࣳࣥ();
        this.minecraft.setScreen(DroneClient.ㅤࣺ࣬ࣾ() && DroneClient.ㅤࣦࣨࣻ() == ㅤࣲ࣭࣫.MODEL ? this.ㅤࣦࣨࣻ : null);
    }

    public void removed() {
        this.ㅤࣹࣳࣷ.ㅤࣹࣳࣷ.ㅤࣺ࣬ࣾ();
        this.ㅤࣱࣳࣥ();
        this.ㅤ࣯ࣴ࣪.ㅤࣦࣵࣥ(this.ㅤࣲ࣯ࣣ);
        super.removed();
        if (this.ㅤࣱࣾࣧ) {
            UIStyleManager.popOverride();
            this.ㅤࣱࣾࣧ = false;
        }
    }

    final class ㅤ࣯ࣩࣥ extends UIElement {
        private int ㅤࣺ࣬ࣾ = -1;

        ㅤ࣯ࣩࣥ() {
            this.layout(var0 -> var0.width(0.0F).minWidth(1.0F).flex(1.0F));
        }

        void ㅤࣦࣵࣥ() {
            int var1 = Math.max(1, this.getSizeWidth());
            int var2 = Math.max(1, this.getSizeHeight());
            int var3 = Math.max(1, Math.min(var1, (int)(var2 * ㅤࣱࣤࣨ.this.ㅤࣱࣳࣥ)));
            int var4 = Math.max(1, Math.min(var2, (int)(var3 / ㅤࣱࣤࣨ.this.ㅤࣱࣳࣥ)));
            ㅤࣱࣤࣨ.this.ㅤࣥࣼࣷ.setPosition(this.getPositionX() + (var1 - var3) / 2, this.getPositionY() + (var2 - var4) / 2);
            ㅤࣱࣤࣨ.this.ㅤࣥࣼࣷ.setWidth(var3);
            ㅤࣱࣤࣨ.this.ㅤࣥࣼࣷ.setHeight(var4);
        }

        void ㅤࣺ࣬ࣾ() {
            if (this.ㅤࣺ࣬ࣾ >= 0) {
                ㅤࣱࣤࣨ.this.ㅤ࣯ࣴ࣪.ㅤࣺ࣬ࣾ(-1.0, -1.0, this.ㅤࣺ࣬ࣾ);
                this.ㅤࣺ࣬ࣾ = -1;
            }
        }

        public boolean mouseClicked(double var1, double var3, int var5) {
            if (ㅤࣱࣤࣨ.this.ㅤࣺ࣬ࣾ() || !this.isPointerOver(var1, var3) || !ㅤࣱࣤࣨ.this.ㅤࣥࣼࣷ.contains((int)var1, (int)var3)) {
                return false;
            }

            if (!ㅤࣱࣤࣨ.this.ㅤ࣯ࣴ࣪.ㅤࣦࣵࣥ(var1, var3, var5)) {
                return false;
            }

            this.ㅤࣺ࣬ࣾ = var5;
            return true;
        }

        public boolean mouseDragged(double var1, double var3, int var5, double var6, double var8) {
            return !ㅤࣱࣤࣨ.this.ㅤࣺ࣬ࣾ() && this.ㅤࣺ࣬ࣾ == var5 && ㅤࣱࣤࣨ.this.ㅤ࣯ࣴ࣪.ㅤࣦࣵࣥ(var1, var3, var5, var6, var8);
        }

        public boolean mouseReleased(double var1, double var3, int var5) {
            if (this.ㅤࣺ࣬ࣾ != var5) {
                return false;
            }

            this.ㅤࣺ࣬ࣾ = -1;
            return ㅤࣱࣤࣨ.this.ㅤ࣯ࣴ࣪.ㅤࣺ࣬ࣾ(var1, var3, var5);
        }

        public boolean mouseWheelMove(double var1, double var3, double var5) {
            return !ㅤࣱࣤࣨ.this.ㅤࣺ࣬ࣾ()
                && this.isPointerOver(var1, var3)
                && ㅤࣱࣤࣨ.this.ㅤࣥࣼࣷ.contains((int)var1, (int)var3)
                && ㅤࣱࣤࣨ.this.ㅤ࣯ࣴ࣪.ㅤࣦࣵࣥ(var1, var3, var5);
        }

        public void drawInBackground(GuiGraphics var1, int var2, int var3, float var4) {
            super.drawInBackground(var1, var2, var3, var4);
            this.ㅤࣦࣵࣥ();
            ㅤࣱࣤࣨ.this.ㅤ࣯ࣴ࣪.ㅤࣦࣵࣥ(var1, ㅤࣱࣤࣨ.this.ㅤࣥࣼࣷ, var2, var3, var4, !ㅤࣱࣤࣨ.this.ㅤࣺ࣬ࣾ() && this.isPointerOver(var2, var3) && !this.isTextInputFocused());
            if (ㅤࣱࣤࣨ.this.ㅤࣺ࣬ࣾ()) {
                ㅤࣱࣤࣨ.this.ㅤࣹ࣪ࣵ.ㅤࣦࣵࣥ(var1, var4);
                ㅤࣱࣤࣨ.this.ㅤ࣫ࣼࣴ = ㅤࣱࣤࣨ.this.ㅤࣹ࣪ࣵ.ㅤࣺ࣬ࣾ();
            }
        }
    }

    final class ㅤࣩࣸࣻ extends UIElement implements ILocalUI {
        private final DecimalField ㅤࣺ࣬ࣾ;
        private final DecimalField ㅤ࣮࣭ࣺ;
        private final NumberField ㅤࣦࣨࣻ;
        private final NumberField ㅤ࣯ࣴ࣪;
        private final NumberField ㅤࣱࣳࣥ;
        private final NumberField ㅤࣥࣼࣷ;
        final ㅤࣱࣤࣨ.ㅤ࣯ࣩࣥ ㅤࣹࣳࣷ = ㅤࣱࣤࣨ.this.new ㅤ࣯ࣩࣥ();
        private final UIElement ㅤࣲ࣯ࣣ;
        private final InfoIcon ㅤࣲࣦࣻ;

        ㅤࣩࣸࣻ() {
            this.setClientSideWidget();
            this.layout(var1x -> var1x.column().size(ㅤࣱࣤࣨ.this.modularUI.getWidth(), ㅤࣱࣤࣨ.this.modularUI.getHeight()).paddingAll(6.0F).gapAll(4.0F));
            this.setBackground(new IGuiTexture[]{UITheme.WINDOW});
            UIElement var2 = TextLine.constant(-1, Component.translatable("gtocore.drone.capture"))
                .setTextAlign(Horizontal.CENTER)
                .layout(var0 -> var0.flex(1.0F));
            this.ㅤࣲࣦࣻ = InfoIcon.info(new Component[]{Component.translatable("gtocore.drone.orbit_info")});
            this.ㅤࣲࣦࣻ.setDisplay(ㅤࣱࣤࣨ.this.ㅤࣲࣦࣻ);
            var2 = UIElement.centeredRow(14)
                .addChildren(new Widget[]{var2, InfoIcon.info(new Component[]{Component.translatable("gtocore.drone.capture_info")}), this.ㅤࣲࣦࣻ});
            ButtonGroup var3;
            (var3 = ButtonGroup.single(
                        2,
                        var0 -> Component.translatable(var0 == 0 ? "gtocore.drone.capture_image_mode" : "gtocore.drone.capture_orbit_mode"),
                        () -> ㅤࣱࣤࣨ.this.ㅤࣲࣦࣻ ? 1 : 0,
                        this::ㅤࣦࣵࣥ
                    )
                    .horizontal())
                .layout(var0 -> var0.width(162.0F));
            ButtonGroup var4;
            (var4 = ButtonGroup.single(
                        ㅤࣱࣤࣨ.ㅤࣺ࣬ࣾ.length,
                        var0 -> Component.translatable("gtocore.drone.capture_scale", new Object[]{ㅤࣱࣤࣨ.ㅤࣺ࣬ࣾ[var0].scale}),
                        () -> ㅤࣱࣤࣨ.this.ㅤ࣯ࣴ࣪.ㅤࣥࣼࣷ().ordinal(),
                        var1x -> ㅤࣱࣤࣨ.this.ㅤ࣯ࣴ࣪.ㅤࣦࣵࣥ(ㅤࣱࣤࣨ.ㅤࣺ࣬ࣾ[var1x])
                    )
                    .compact())
                .layout(var0 -> var0.width(162.0F).gapAll(0.0F));

            for (int var5 = 0; var5 < ㅤࣱࣤࣨ.ㅤࣺ࣬ࣾ.length; var5++) {
                Button var6;
                (var6 = (Button)var4.widgets.get(var5)).layout(var0 -> var0.width(0.0F).flex(1.0F));
                var6.tooltips(new Component[]{ㅤࣱࣤࣨ.ㅤࣺ࣬ࣾ[var5].tooltip});
            }

            this.ㅤࣺ࣬ࣾ = DecimalField.of(
                162, () -> ㅤࣱࣤࣨ.this.ㅤࣰࣥࣳ, var1x -> ㅤࣱࣤࣨ.this.ㅤࣰࣥࣳ = var1x, 0.1, 3600.0, 0.001, new long[]{100L, 1000L, 10000L, 100000L}
            );
            this.ㅤ࣮࣭ࣺ = DecimalField.of(162, () -> ㅤࣱࣤࣨ.this.ㅤ࣭ࣤࣳ, var1x -> {
                ㅤࣱࣤࣨ.this.ㅤ࣭ࣤࣳ = var1x;
                ㅤࣱࣤࣨ.this.ㅤ࣯ࣴ࣪();
            }, 0.1, 179.9, 0.1, new long[]{1L, 10L, 100L, 1000L});
            this.ㅤࣦࣨࣻ = NumberField.ofInt(162, () -> ㅤࣱࣤࣨ.this.ㅤ࣭ࣩࣶ, var1x -> ㅤࣱࣤࣨ.this.ㅤ࣭ࣩࣶ = var1x, 1, 60000);
            this.ㅤ࣯ࣴ࣪ = NumberField.ofInt(162, () -> ㅤࣱࣤࣨ.this.ㅤࣹࣦ࣪, var1x -> ㅤࣱࣤࣨ.this.ㅤࣹࣦ࣪ = var1x, 1, 100);
            this.ㅤࣱࣳࣥ = NumberField.ofInt(162, () -> ㅤࣱࣤࣨ.this.ㅤࣲࣶࣥ, var1x -> ㅤࣱࣤࣨ.this.ㅤࣲࣶࣥ = var1x, 0, 8192);
            this.ㅤࣥࣼࣷ = NumberField.ofInt(162, () -> ㅤࣱࣤࣨ.this.ㅤࣩࣴࣻ, var1x -> ㅤࣱࣤࣨ.this.ㅤࣩࣴࣻ = var1x, 0, 8192);
            ButtonGroup var11;
            (var11 = ButtonGroup.single(
                        ㅤࣱࣤࣨ.ㅤ࣮࣭ࣺ.length,
                        var0 -> Component.literal(ㅤࣱࣤࣨ.ㅤ࣮࣭ࣺ[var0].name()),
                        () -> ㅤࣱࣤࣨ.this.ㅤ࣮ࣽࣨ.ordinal(),
                        var1x -> ㅤࣱࣤࣨ.this.ㅤ࣮ࣽࣨ = ㅤࣱࣤࣨ.ㅤ࣮࣭ࣺ[var1x]
                    )
                    .compact())
                .layout(var0 -> var0.width(96.0F));
            this.ㅤࣲ࣯ࣣ = UIElement.column(162)
                .layout(var0 -> var0.gapAll(2.0F))
                .addChildren(
                    new Widget[]{
                        Form.numberRow(Component.translatable("gtocore.drone.orbit_polar"), this.ㅤ࣮࣭ࣺ, new Component[0]),
                        (Widget)Button.text(162, Component.translatable("gtocore.drone.orbit_align")).setOnClientClick(() -> {
                            this.ㅤ࣮࣭ࣺ.getField().commitDraft();
                            ㅤࣱࣤࣨ.this.ㅤ࣯ࣴ࣪();
                        }).clientDisabled(() -> !ㅤࣱࣤࣨ.this.ㅤ࣯ࣴ࣪.ㅤ࣮࣭ࣺ()),
                        Form.numberRow(Component.translatable("gtocore.drone.orbit_seconds"), this.ㅤࣺ࣬ࣾ, new Component[0]),
                        Form.numberRow(Component.translatable("gtocore.drone.orbit_interval"), this.ㅤࣦࣨࣻ, new Component[0]),
                        Form.controlRow(Component.translatable("gtocore.drone.orbit_format"), var11, new Component[0])
                    }
                );
            this.ㅤࣲ࣯ࣣ.setDisplay(ㅤࣱࣤࣨ.this.ㅤࣲࣦࣻ);
            UIElement var12 = ((UIElement)Form.page().layout(var0 -> var0.width(162.0F).gapAll(2.0F).flexShrink(0.0F)).clientDisabled(ㅤࣱࣤࣨ.this::ㅤࣺ࣬ࣾ))
                .addChildren(
                    new Widget[]{
                        var3,
                        UIElement.column(-1)
                            .layout(var0 -> var0.gapAll(2.0F))
                            .addChildren(new Widget[]{Form.fieldLabel(Component.translatable("gtocore.drone.capture_resolution"), new Component[0]), var4}),
                        Form.numberRow(Component.translatable("gtocore.drone.orbit_quality"), this.ㅤ࣯ࣴ࣪, new Component[0]),
                        Form.numberRow(Component.translatable("gtocore.drone.orbit_width"), this.ㅤࣱࣳࣥ, new Component[0]),
                        Form.numberRow(Component.translatable("gtocore.drone.orbit_height"), this.ㅤࣥࣼࣷ, new Component[0]),
                        this.ㅤࣲ࣯ࣣ
                    }
                );
            UIElement var9 = UIElement.row(0).layout(var0 -> var0.flex(1.0F).minHeight(1.0F).gapAll(4.0F)).addChildren(new Widget[]{var12, this.ㅤࣹࣳࣷ});
            TextLine var10 = TextLine.of(-1, () -> ㅤࣱࣤࣨ.this.ㅤ࣫ࣼࣴ);
            UIElement var7 = UIElement.centeredRow(14)
                .addChildren(
                    new Widget[]{
                        (Widget)Button.text(96, Component.translatable("gtocore.drone.orbit_start"))
                            .setVariant(ButtonVariant.CONFIRM)
                            .setOnClientClick(ㅤࣱࣤࣨ.this::ㅤ࣮࣭ࣺ)
                            .clientDisabled(() -> ㅤࣱࣤࣨ.this.ㅤࣺ࣬ࣾ() || !ㅤࣱࣤࣨ.this.ㅤ࣯ࣴ࣪.ㅤ࣮࣭ࣺ()),
                        (Widget)Button.text(48, CommonComponents.GUI_CANCEL).setOnClientClick(ㅤࣱࣤࣨ.this::ㅤࣱࣳࣥ).clientDisabled(() -> !ㅤࣱࣤࣨ.this.ㅤࣺ࣬ࣾ()),
                        UIElement.flexSpacer(),
                        Button.text(48, CommonComponents.GUI_BACK).setOnClientClick(ㅤࣱࣤࣨ.this::onClose)
                    }
                );
            this.addChildren(new Widget[]{var2, var9, var10, var7});
        }

        void ㅤࣦࣵࣥ() {
            this.ㅤ࣯ࣴ࣪.getField().commitDraft();
            this.ㅤࣱࣳࣥ.getField().commitDraft();
            this.ㅤࣥࣼࣷ.getField().commitDraft();
            if (ㅤࣱࣤࣨ.this.ㅤࣲࣦࣻ) {
                this.ㅤ࣮࣭ࣺ.getField().commitDraft();
                this.ㅤࣺ࣬ࣾ.getField().commitDraft();
                this.ㅤࣦࣨࣻ.getField().commitDraft();
            }
        }

        private void ㅤࣦࣵࣥ(int var1) {
            this.ㅤࣹࣳࣷ.ㅤࣺ࣬ࣾ();
            this.ㅤࣦࣵࣥ();
            ㅤࣱࣤࣨ.this.ㅤࣲࣦࣻ = var1 == 1;
            this.ㅤࣲ࣯ࣣ.setDisplay(ㅤࣱࣤࣨ.this.ㅤࣲࣦࣻ);
            this.ㅤࣲࣦࣻ.setDisplay(ㅤࣱࣤࣨ.this.ㅤࣲࣦࣻ);
            ㅤࣱࣤࣨ.this.ㅤ࣫ࣼࣴ = Component.empty();
        }
    }
}
