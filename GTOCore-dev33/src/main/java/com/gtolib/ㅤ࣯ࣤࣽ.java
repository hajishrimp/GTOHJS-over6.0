package com.gtolib;

import appeng.api.config.ActionItems;
import appeng.client.Point;
import appeng.client.gui.style.Blitter;
import appeng.client.gui.widgets.ActionButton;
import appeng.menu.SlotSemantics;
import appeng.menu.slot.FakeSlot;
import com.gtocore.common.data.GTOMachines;
import com.gtolib.api.ae2.ModifyIconButton;
import com.gtolib.api.annotation.DataGeneratorScanned;
import com.gtolib.api.annotation.language.RegisterLanguage;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.Rect2i;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;

@DataGeneratorScanned
public class ㅤ࣯ࣤࣽ extends ㅤࣲࣴ࣬ {
    private static final int ㅤࣲࣶࣥ = -9999;
    private static final Blitter ㅤࣩࣴࣻ = Blitter.texture("guis/encoding_module.png").src(0, 112, 180, 50);
    @RegisterLanguage(cn = "\u6279\u91cf\u7f16\u7801", en = "Batch Encoding")
    private static final Component ㅤ࣮ࣽࣨ = Component.translatable("gtocore.machine.batch_encoding_tab_tooltip");
    private final ActionButton ㅤࣹ࣪ࣵ = new ActionButton(ActionItems.CLOSE, var1x -> this.ㅤࣺ࣬ࣾ.ㅤࣥࣼࣷ());
    private static final int ㅤ࣫ࣼࣴ = -49;
    private static final int ㅤࣱࣾࣧ = 72;
    private static final int ㅤࣰࣶࣷ = -39;
    private static final int ㅤࣩ࣭ࣨ = 87;
    private static final int ㅤ࣬ࣾࣨ = 110;
    private static final int ㅤࣲ࣮ࣤ = 106;

    public ㅤ࣯ࣤࣽ(ㅤ࣬ࣵࣷ var1) {
        super(var1);
        this.ㅤࣹ࣪ࣵ.setHalfSize(true);
        this.ㅤࣦࣵࣥ("clearFilterBtn", this.ㅤࣹ࣪ࣵ);
    }

    @Override
    public void drawBackgroundLayer(GuiGraphics var1, Rect2i var2, Point var3) {
        super.drawBackgroundLayer(var1, var2, var3);
        ㅤࣩࣴࣻ.dest(this.ㅤࣥࣼࣷ + var2.getX() + -49 + this.ㅤࣥࣼࣷ(), this.ㅤࣹࣳࣷ + var2.getY() + 72 + this.ㅤࣹࣳࣷ()).blit(var1);
    }

    @Override
    public void updateBeforeRender() {
        super.updateBeforeRender();
        this.ㅤࣦࣨࣻ.setSlotsHidden(ㅤࣶ࣭ࣤ.ㅤࣦࣵࣥ, !this.isVisible());
        if (!this.isVisible()) {
            FakeSlot[] var5;
            int var6 = (var5 = this.ㅤࣺ࣬ࣾ.ㅤ࣬ࣾࣨ()).length;

            for (int var3 = 0; var3 < var6; var3++) {
                FakeSlot var4;
                (var4 = var5[var3]).setActive(false);
                this.ㅤࣱࣳࣥ.ㅤࣦࣵࣥ(var4, -9999, -9999);
            }
        } else {
            for (int var1 = 0; var1 < this.ㅤࣺ࣬ࣾ.ㅤ࣬ࣾࣨ().length; var1++) {
                FakeSlot var2 = this.ㅤࣺ࣬ࣾ.ㅤ࣬ࣾࣨ()[var1];
                this.ㅤࣱࣳࣥ.ㅤࣦࣵࣥ(var2, this.ㅤࣥࣼࣷ + var1 * 18 + -39 + this.ㅤࣱࣳࣥ.ㅤ࣮ࣩࣳ() * 18, this.ㅤࣹࣳࣷ + 87 + this.ㅤࣱࣳࣥ.ㅤࣾࣼࣼ() * 18);
                var2.setActive(true);
            }

            this.ㅤࣹ࣪ࣵ.setPosition(this.ㅤࣥࣼࣷ + this.ㅤࣦࣨࣻ() + 110 + this.ㅤࣱࣳࣥ.ㅤ࣮ࣩࣳ() * 18, this.ㅤࣹࣳࣷ + this.ㅤ࣯ࣴ࣪() + 106 + this.ㅤࣱࣳࣥ.ㅤࣾࣼࣼ() * 18);
        }
    }

    @Override
    public void ㅤࣦࣵࣥ(boolean var1) {
        this.ㅤ࣯ࣴ࣪ = var1;
        this.ㅤࣲࣦࣻ.setVisible(var1);
        this.ㅤࣦࣵࣥ.setVisibility(var1);
        this.ㅤ࣭ࣩࣶ.setVisibility(var1 && this.ㅤࣺ࣬ࣾ.ㅤࣲ࣯ࣣ());
        this.ㅤࣲ࣯ࣣ.setVisibility(var1 && this.ㅤࣺ࣬ࣾ.ㅤࣲ࣯ࣣ());
        this.ㅤ࣭ࣤࣳ.setVisibility(var1 && this.ㅤࣺ࣬ࣾ.ㅤ࣭ࣤࣳ());
        ModifyIconButton[] var2 = this.ㅤࣰࣥࣳ;
        int var3 = this.ㅤࣰࣥࣳ.length;

        for (int var4 = 0; var4 < var3; var4++) {
            ModifyIconButton var5;
            (var5 = var2[var4]).setVisibility(var1);
        }

        this.ㅤࣹ࣪ࣵ.setVisibility(var1);
        this.ㅤࣹࣦ࣪.setVisibility(var1);
        this.ㅤࣦࣨࣻ.setSlotsHidden(SlotSemantics.PROCESSING_OUTPUTS, !var1);
        this.ㅤࣦࣨࣻ.setSlotsHidden(SlotSemantics.PROCESSING_INPUTS, !var1);
        this.ㅤࣦࣨࣻ.setSlotsHidden(ㅤࣶ࣭ࣤ.ㅤࣦࣵࣥ, !var1);
    }

    @Override
    public ItemStack ㅤࣦࣵࣥ() {
        return GTOMachines.THREAD_HATCH[8].asStack();
    }

    @Override
    public Component ㅤࣺ࣬ࣾ() {
        return ㅤ࣮ࣽࣨ;
    }
}
