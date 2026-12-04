package com.gtolib;

import appeng.api.config.ActionItems;
import appeng.client.Point;
import appeng.client.gui.style.Blitter;
import appeng.client.gui.widgets.ActionButton;
import appeng.client.gui.widgets.Scrollbar;
import appeng.core.localization.GuiText;
import appeng.menu.SlotSemantics;
import appeng.menu.slot.FakeSlot;
import com.gtolib.api.ae2.ModifyIcon;
import com.gtolib.api.ae2.ModifyIconButton;
import com.gtolib.api.ae2.gui.BlitterHelper;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.Rect2i;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import org.jetbrains.annotations.NotNull;

public class ㅤࣲࣴ࣬ extends ㅤࣲ࣮ࣴ {
    private static final Blitter[] ㅤࣲࣶࣥ = new Blitter[]{
        ㅤࣦࣵࣥ(0, 0, 34, 25),
        ㅤࣦࣵࣥ(34, 0, 18, 25),
        ㅤࣦࣵࣥ(52, 0, 74, 25),
        ㅤࣦࣵࣥ(0, 25, 34, 18),
        ㅤࣦࣵࣥ(34, 25, 18, 18),
        ㅤࣦࣵࣥ(52, 25, 74, 18),
        ㅤࣦࣵࣥ(0, 43, 34, 25),
        ㅤࣦࣵࣥ(34, 43, 18, 25),
        ㅤࣦࣵࣥ(52, 43, 74, 25)
    };
    private static final Blitter[] ㅤࣩࣴࣻ = new Blitter[]{
        ㅤࣺ࣬ࣾ(0, 0, 34, 25),
        ㅤࣺ࣬ࣾ(34, 0, 18, 25),
        ㅤࣺ࣬ࣾ(52, 0, 88, 25),
        ㅤࣺ࣬ࣾ(0, 25, 34, 18),
        ㅤࣺ࣬ࣾ(34, 25, 18, 18),
        ㅤࣺ࣬ࣾ(52, 25, 88, 18),
        ㅤࣺ࣬ࣾ(0, 43, 34, 43),
        ㅤࣺ࣬ࣾ(34, 43, 18, 43),
        ㅤࣺ࣬ࣾ(52, 43, 88, 43)
    };
    protected final ActionButton ㅤࣲ࣯ࣣ;
    protected final Scrollbar ㅤࣲࣦࣻ;
    protected final ActionButton ㅤ࣭ࣤࣳ;
    protected final ModifyIconButton[] ㅤࣰࣥࣳ = new ModifyIconButton[6];
    protected final ModifyIconButton ㅤ࣭ࣩࣶ;
    protected final ModifyIconButton ㅤࣹࣦ࣪;
    private boolean[] ㅤ࣮ࣽࣨ;
    private static final int ㅤࣹ࣪ࣵ = 0;
    private static final int ㅤ࣫ࣼࣴ = 0;
    private static final int ㅤࣱࣾࣧ = 71;
    private static final int ㅤࣰࣶࣷ = 6;
    private static final int ㅤࣩ࣭ࣨ = 71;
    private static final int ㅤ࣬ࣾࣨ = 17;
    private static final int ㅤࣲ࣮ࣤ = 119;
    private static final int ㅤࣶࣵࣤ = 6;
    private static final int ㅤࣲࣦࣵ = 119;
    private static final int ㅤࣶࣾࣷ = 17;
    private static final int ㅤ࣬ࣻࣤ = 8;
    private static final int ㅤࣶࣻࣧ = 8;
    private static final int ㅤࣳࣥࣸ = 17;
    private static final int ㅤࣺ࣪ࣼ = 8;
    private static final int ㅤࣶࣹࣳ = 101;
    private static final int ㅤ࣯࣫ࣼ = 8;
    private static final int ㅤࣣࣻ࣬ = 91;
    private static final int ㅤࣩࣨࣴ = 28;
    private static final int ㅤ࣮࣮ࣷ = 33;
    private static final int ㅤࣲࣹ࣬ = -9;
    private static final int ㅤࣾࣼࣼ = -12;

    private static Blitter ㅤࣦࣵࣥ(int var0, int var1, int var2, int var3) {
        return Blitter.texture("guis/ex_encoding_modes.png").src(var0, var1 + 70, var2, var3);
    }

    private static Blitter ㅤࣺ࣬ࣾ(int var0, int var1, int var2, int var3) {
        return Blitter.texture("guis/encoding_module.png").src(var0, var1, var2, var3);
    }

    public ㅤࣲࣴ࣬(ㅤ࣬ࣵࣷ var1) {
        super(var1);
        int[] var4 = new int[]{-2, 2, -3, 3, -5, 5};

        for (int var2 = 0; var2 < this.ㅤࣰࣥࣳ.length; var2++) {
            int var3 = var4[var2];
            this.ㅤࣰࣥࣳ[var2] = this.ㅤࣦࣵࣥ(var3);
            this.ㅤࣦࣵࣥ("modifyButton" + var3 + this.getClass().getSimpleName(), this.ㅤࣰࣥࣳ[var2]);
        }

        this.ㅤ࣭ࣩࣶ = new ModifyIconButton(
            var1x -> this.ㅤ࣮࣭ࣺ.gtolib$clearSecOutput(),
            ModifyIcon.CLEAR_SEC_OUTPUT,
            Component.translatable("gtocore.pattern.clearSecOutput"),
            Component.translatable("gtocore.pattern.tooltip.clearSecOutput")
        );
        this.ㅤࣦࣵࣥ("clearSecOutput" + this.getClass().getSimpleName(), this.ㅤ࣭ࣩࣶ);
        this.ㅤࣹࣦ࣪ = new ModifyIconButton(var1x -> this.ㅤ࣮࣭ࣺ.getEncoding().ㅤࣦࣵࣥ(), ModifyIcon.RECORD_RECIPE_INFO, Component.empty(), Component.empty()) {
            @NotNull
            @Override
            public List<Component> getTooltipMessage() {
                return Collections.singletonList(ㅤࣲࣴ࣬.this.ㅤ࣮࣭ࣺ.getEncoding().ㅤࣺ࣬ࣾ());
            }
        };
        this.ㅤࣦࣵࣥ("recordRecipeBtn" + this.getClass().getSimpleName(), this.ㅤࣹࣦ࣪);
        this.ㅤࣲ࣯ࣣ = new ActionButton(ActionItems.CYCLE_PROCESSING_OUTPUT, var1x -> this.ㅤࣺ࣬ࣾ.ㅤࣹࣳࣷ());
        this.ㅤࣲ࣯ࣣ.setHalfSize(true);
        this.ㅤࣦࣵࣥ("cycleOutputBtn" + this.getClass().getSimpleName(), this.ㅤࣲ࣯ࣣ);
        this.ㅤ࣭ࣤࣳ = new ActionButton(ActionItems.CYCLE_PROCESSING_OUTPUT, var1x -> this.ㅤࣺ࣬ࣾ.ㅤࣲࣦࣻ());
        this.ㅤ࣭ࣤࣳ.setHalfSize(true);
        this.ㅤࣦࣵࣥ("cycleInputBtn" + this.getClass().getSimpleName(), this.ㅤ࣭ࣤࣳ);
        this.ㅤࣲࣦࣻ = new Scrollbar(Scrollbar.SMALL);
        this.ㅤࣲࣦࣻ.setRange(0, this.ㅤࣺ࣬ࣾ.ㅤ࣮ࣽࣨ().length / 3 - 3, 1);
        this.ㅤࣲࣦࣻ.setCaptureMouseWheel(false);
        this.ㅤࣦࣨࣻ.getWidgets().add("processingEncodingModeScrollbar" + this.getClass().getSimpleName(), this.ㅤࣱࣳࣥ.ㅤࣦࣵࣥ(this.ㅤࣲࣦࣻ));
    }

    public void updateBeforeRender() {
        this.ㅤࣦࣨࣻ.setSlotsHidden(SlotSemantics.PROCESSING_INPUTS, !this.isVisible());
        this.ㅤࣦࣨࣻ.setSlotsHidden(SlotSemantics.PROCESSING_OUTPUTS, !this.isVisible());
        if (!this.isVisible()) {
            FakeSlot[] var12;
            int var16 = (var12 = this.ㅤࣺ࣬ࣾ.ㅤ࣮ࣽࣨ()).length;

            for (int var20 = 0; var20 < var16; var20++) {
                FakeSlot var23;
                (var23 = var12[var20]).setActive(false);
            }

            var16 = (var12 = this.ㅤࣺ࣬ࣾ.ㅤࣹ࣪ࣵ()).length;

            for (int var21 = 0; var21 < var16; var21++) {
                FakeSlot var24;
                (var24 = var12[var21]).setActive(false);
            }
        } else {
            int var1 = this.ㅤࣦࣨࣻ() + this.ㅤࣥࣼࣷ;
            int var2 = this.ㅤ࣯ࣴ࣪() + this.ㅤࣹࣳࣷ;
            this.ㅤࣦࣵࣥ.setPosition(var1 + this.ㅤࣥࣼࣷ() + 71, var2 + 6);
            this.ㅤࣹࣦ࣪.setPosition(var1 + 71 + 9 + this.ㅤࣥࣼࣷ(), var2 + 6);
            AtomicInteger var3 = new AtomicInteger(0);
            ModifyIconButton[] var4 = this.ㅤࣰࣥࣳ;
            int var5 = this.ㅤࣰࣥࣳ.length;

            for (int var6 = 0; var6 < var5; var6++) {
                ModifyIconButton var7;
                (var7 = var4[var6])
                    .setPosition(var1 + 91 + (var3.get() % 2 == 0 ? 0 : 28) + this.ㅤࣥࣼࣷ(), var2 + 33 + var3.getAndIncrement() / 2 * 11 + this.ㅤࣹࣳࣷ());
            }

            this.ㅤ࣭ࣩࣶ.setPosition(var1 + 119 + this.ㅤࣥࣼࣷ(), var2 + 17);
            this.ㅤࣲ࣯ࣣ.setPosition(var1 + 119 + this.ㅤࣥࣼࣷ(), var2 + 6);
            this.ㅤ࣭ࣤࣳ.setPosition(var1 + 71 + this.ㅤࣥࣼࣷ(), var2 + 17);
            this.ㅤࣲࣦࣻ.setPosition(new Point(this.ㅤࣥࣼࣷ + 8, this.ㅤࣹࣳࣷ + 8));
            this.ㅤࣲࣦࣻ.setSize(18, 52 + this.ㅤࣹࣳࣷ());
            int var22 = this.ㅤࣱࣳࣥ.ㅤ࣮ࣩࣳ() + 3;
            var5 = this.ㅤࣱࣳࣥ.ㅤࣾࣼࣼ() + 3;
            int var26;
            int var27 = ((var26 = this.ㅤࣺ࣬ࣾ.ㅤ࣮ࣽࣨ().length) + var22 - 1) / var22;
            var1 = this.ㅤࣺ࣬ࣾ.ㅤࣹ࣪ࣵ().length;
            var1 = Math.max(var27, var1);
            this.ㅤࣲࣦࣻ.setRange(0, Math.max(0, var1 - var5), 1);
            this.ㅤ࣮ࣽࣨ = new boolean[var22 * var5];

            for (int var10 = 0; var10 < var26; var10++) {
                FakeSlot var14 = this.ㅤࣺ࣬ࣾ.ㅤ࣮ࣽࣨ()[var10];
                int var18;
                boolean var28 = (var18 = var10 / var22 - this.ㅤࣲࣦࣻ.getCurrentScroll()) >= 0 && var18 < var5;
                var14.setActive(var28);
                if (var28) {
                    this.ㅤ࣮ࣽࣨ[var18 * var22 + var10 % var22] = true;
                }

                this.ㅤࣱࣳࣥ.ㅤࣦࣵࣥ(var14, this.ㅤࣥࣼࣷ + var10 % var22 * 18 + 17, -this.ㅤࣲࣦࣻ.getCurrentScroll() * 18 + var10 / var22 * 18 + this.ㅤࣹࣳࣷ + 8);
            }

            for (int var11 = 0; var11 < this.ㅤࣺ࣬ࣾ.ㅤࣹ࣪ࣵ().length; var11++) {
                FakeSlot var15 = this.ㅤࣺ࣬ࣾ.ㅤࣹ࣪ࣵ()[var11];
                int var19 = var11 - this.ㅤࣲࣦࣻ.getCurrentScroll();
                var15.setActive(var19 >= 0 && var19 < var5);
                this.ㅤࣱࣳࣥ.ㅤࣦࣵࣥ(var15, this.ㅤࣥࣼࣷ + 101 + this.ㅤࣥࣼࣷ(), -this.ㅤࣲࣦࣻ.getCurrentScroll() * 18 + var11 * 18 + this.ㅤࣹࣳࣷ + 8);
            }
        }
    }

    protected int ㅤࣥࣼࣷ() {
        return this.ㅤࣱࣳࣥ.ㅤ࣮ࣩࣳ() * 18;
    }

    protected int ㅤࣹࣳࣷ() {
        return this.ㅤࣱࣳࣥ.ㅤࣾࣼࣼ() * 18;
    }

    @Override
    public void drawBackgroundLayer(GuiGraphics var1, Rect2i var2, Point var3) {
        BlitterHelper var4;
        (var4 = BlitterHelper.of(var1)).ㅤࣦࣵࣥ(ㅤࣩࣴࣻ, this.ㅤࣥࣼࣷ + var2.getX() + -9, this.ㅤࣹࣳࣷ + var2.getY() + -12, this.ㅤࣱࣳࣥ.ㅤ࣮ࣩࣳ() + 3, this.ㅤࣱࣳࣥ.ㅤࣾࣼࣼ() + 3);
        var4.ㅤࣦࣵࣥ(ㅤࣲࣶࣥ, this.ㅤࣥࣼࣷ + var2.getX(), this.ㅤࣹࣳࣷ + var2.getY(), this.ㅤࣱࣳࣥ.ㅤ࣮ࣩࣳ() + 3, this.ㅤࣱࣳࣥ.ㅤࣾࣼࣼ() + 3);
        if (this.ㅤ࣮ࣽࣨ != null) {
            for (int var7 = 0; var7 < this.ㅤ࣮ࣽࣨ.length; var7++) {
                if (!this.ㅤ࣮ࣽࣨ[var7]) {
                    int var5 = var7 / (this.ㅤࣱࣳࣥ.ㅤ࣮ࣩࣳ() + 3);
                    int var6 = var7 % (this.ㅤࣱࣳࣥ.ㅤ࣮ࣩࣳ() + 3);
                    var1.fill(
                        this.ㅤࣥࣼࣷ + var6 * 18 + var2.getX() + 17,
                        this.ㅤࣹࣳࣷ + var5 * 18 + var2.getY() + 8,
                        this.ㅤࣥࣼࣷ + var6 * 18 + var2.getX() + 17 + 16,
                        this.ㅤࣹࣳࣷ + var5 * 18 + var2.getY() + 8 + 16,
                        2130706432
                    );
                }
            }
        }

        this.ㅤࣲࣦࣻ.drawBackgroundLayer(var1, var2, var3);
    }

    public void drawForegroundLayer(GuiGraphics var1, Rect2i var2, Point var3) {
        super.drawForegroundLayer(var1, var2, var3);
        this.ㅤࣲࣦࣻ.drawForegroundLayer(var1, var2, var3);
    }

    public boolean onMouseWheel(Point var1, double var2) {
        return this.ㅤࣲࣦࣻ.onMouseWheel(var1, var2);
    }

    @Override
    public ItemStack ㅤࣦࣵࣥ() {
        return Items.FURNACE.getDefaultInstance();
    }

    @Override
    public Component ㅤࣺ࣬ࣾ() {
        return GuiText.ProcessingPattern.text();
    }

    @Override
    public Rect2i getBounds() {
        return new Rect2i(this.ㅤࣥࣼࣷ, this.ㅤࣹࣳࣷ, 126 + this.ㅤࣥࣼࣷ(), 68 + this.ㅤࣹࣳࣷ());
    }

    @Override
    public void ㅤࣦࣵࣥ(boolean var1) {
        super.ㅤࣦࣵࣥ(var1);
        this.ㅤࣲࣦࣻ.setVisible(var1);
        this.ㅤࣲ࣯ࣣ.setVisibility(var1 && this.ㅤࣺ࣬ࣾ.ㅤࣲ࣯ࣣ());
        this.ㅤ࣭ࣤࣳ.setVisibility(var1 && this.ㅤࣺ࣬ࣾ.ㅤ࣭ࣤࣳ());
        ModifyIconButton[] var2 = this.ㅤࣰࣥࣳ;
        int var3 = this.ㅤࣰࣥࣳ.length;

        for (int var4 = 0; var4 < var3; var4++) {
            ModifyIconButton var5;
            (var5 = var2[var4]).setVisibility(var1);
        }

        this.ㅤ࣭ࣩࣶ.setVisibility(var1 && this.ㅤࣺ࣬ࣾ.ㅤࣲ࣯ࣣ());
        this.ㅤࣹࣦ࣪.setVisibility(var1);
        this.ㅤࣦࣨࣻ.setSlotsHidden(SlotSemantics.PROCESSING_INPUTS, !var1);
        this.ㅤࣦࣨࣻ.setSlotsHidden(SlotSemantics.PROCESSING_OUTPUTS, !var1);
    }

    private ModifyIconButton ㅤࣦࣵࣥ(int var1) {
        String var2 = var1 < 0 ? "divide" : "multiply";
        int var3 = Math.abs(var1);
        return new ModifyIconButton(
            var2x -> this.ㅤ࣮࣭ࣺ.gtolib$modifyPatter(var1),
            ModifyIcon.ㅤࣦࣵࣥ(var1),
            Component.translatable("gtocore.pattern." + var2, new Object[]{var3}),
            Component.translatable("gtocore.pattern.tooltip." + var2, new Object[]{var3})
        );
    }
}
