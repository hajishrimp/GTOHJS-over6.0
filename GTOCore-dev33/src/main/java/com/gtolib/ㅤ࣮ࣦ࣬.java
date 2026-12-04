package com.gtolib;

import appeng.client.Point;
import appeng.client.gui.Tooltip;
import appeng.client.gui.style.Blitter;
import appeng.menu.SlotSemantics;
import com.gtolib.api.ae2.me2in1.Me2in1Menu;
import com.gtolib.api.ae2.me2in1.Me2in1Screen;
import java.util.List;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.Rect2i;
import net.minecraft.network.chat.Component;
import net.minecraft.world.inventory.Slot;
import org.jetbrains.annotations.Nullable;

public class ㅤ࣮ࣦ࣬ extends ㅤ࣯ࣵࣷ {
    private static final Blitter ㅤࣦࣵࣥ;
    private static final Blitter ㅤࣺ࣬ࣾ = (ㅤࣦࣵࣥ = Blitter.texture("guis/me2in1_player_inv.png", 176, 100)).copy().src(0, 0, 176, 14);
    private static final Blitter ㅤࣹࣦ࣪ = ㅤࣦࣵࣥ.copy().src(0, 14, 176, 86);
    private static final int ㅤࣲࣶࣥ = 176;
    private static final int ㅤࣩࣴࣻ = 100;
    private static final int ㅤ࣮ࣽࣨ = 14;
    private static final int ㅤࣹ࣪ࣵ = 6;
    private static final int ㅤ࣫ࣼࣴ = 14;
    private static final int ㅤࣱࣾࣧ = 18;
    private static final int ㅤࣰࣶࣷ = 14;
    private static final int ㅤࣩ࣭ࣨ = 76;
    private static final int ㅤ࣬ࣾࣨ = 7;
    private static final int ㅤࣲ࣮ࣤ = 1;

    public ㅤ࣮ࣦ࣬(Me2in1Screen<?> var1) {
        super(var1, 15, 172, "PlayerInvPanel");
    }

    @Override
    public void updateBeforeRender() {
        super.updateBeforeRender();
        boolean var1 = this.ㅤࣥࣨࣻ();
        this.ㅤࣱࣳࣥ.setSlotsHidden(SlotSemantics.PLAYER_INVENTORY, var1);
        this.ㅤࣱࣳࣥ.setSlotsHidden(SlotSemantics.PLAYER_HOTBAR, var1);
        if (!var1) {
            this.ㅤࣦࣵࣥ(((Me2in1Menu)this.ㅤࣱࣳࣥ.getMenu()).getSlots(SlotSemantics.PLAYER_INVENTORY), 14, 18);
            this.ㅤࣦࣵࣥ(((Me2in1Menu)this.ㅤࣱࣳࣥ.getMenu()).getSlots(SlotSemantics.PLAYER_HOTBAR), 14, 76);
        }
    }

    private void ㅤࣦࣵࣥ(List<Slot> var1, int var2, int var3) {
        for (int var4 = 0; var4 < var1.size(); var4++) {
            this.ㅤࣦࣵࣥ((Slot)var1.get(var4), this.ㅤࣹࣳࣷ + var2 + var4 % 9 * 18, this.ㅤࣲ࣯ࣣ + var3 + var4 / 9 * 18);
        }
    }

    @Override
    public void drawBackgroundLayer(GuiGraphics var1, Rect2i var2, Point var3) {
        super.drawBackgroundLayer(var1, var2, var3);
        if (!this.ㅤࣥࣨࣻ()) {
            ㅤࣹࣦ࣪.dest(this.ㅤࣲ࣮ࣤ(), this.ㅤࣶࣵࣤ() + 14).blit(var1);
            ㅤࣺ࣬ࣾ.dest(this.ㅤࣲ࣮ࣤ(), this.ㅤࣶࣵࣤ()).blit(var1);
        }
    }

    @Override
    public void drawForegroundLayer(GuiGraphics var1, Rect2i var2, Point var3) {
        Font var4 = Minecraft.getInstance().font;
        int var5 = this.ㅤࣹࣳࣷ + this.ㅤࣥࣼࣷ();
        int var6 = this.ㅤࣲ࣯ࣣ + this.ㅤࣹࣳࣷ();
        if (this.ㅤࣥࣨࣻ()) {
            var1.drawString(var4, ㅤ࣮ࣽࣨ(), var5 + 20, var6 + 4, ChatFormatting.WHITE.getColor(), true);
        } else {
            if (this.ㅤࣦࣵࣥ(var1, var5 + 18, var6 + 4, var4.width(ㅤ࣮ࣽࣨ()), 9)) {
                var1.drawString(var4, ㅤ࣮ࣽࣨ(), var5 + 18, var6 + 4, ChatFormatting.DARK_GRAY.getColor(), false);
                var1.disableScissor();
            }

            super.drawForegroundLayer(var1, var2, var3);
        }
    }

    @Nullable
    public Tooltip getTooltip(int var1, int var2) {
        return this.ㅤࣥࣨࣻ() ? new Tooltip(new Component[]{ㅤ࣮ࣽࣨ()}) : super.getTooltip(var1, var2);
    }

    public Rect2i getBounds() {
        return this.ㅤࣥࣨࣻ() ? this.ㅤ࣯࣫ࣼ() : new Rect2i(this.ㅤ࣭ࣤࣳ(), this.ㅤࣰࣥࣳ(), this.ㅤ࣬ࣻࣤ(), this.ㅤࣲࣶࣥ());
    }

    @Override
    protected Rect2i ㅤ࣯࣫ࣼ() {
        Font var1 = Minecraft.getInstance().font;
        int var2 = this.ㅤࣹࣳࣷ + this.ㅤࣥࣼࣷ();
        int var3 = this.ㅤࣲ࣯ࣣ + this.ㅤࣹࣳࣷ();
        int var4 = var1.width(ㅤ࣮ࣽࣨ());
        return new Rect2i(var2, var3, var4 + 20, 16);
    }

    @Override
    int ㅤࣥࣼࣷ() {
        return 7;
    }

    @Override
    int ㅤࣹࣳࣷ() {
        return 1;
    }

    @Override
    protected int ㅤࣦࣵࣥ() {
        return 0;
    }

    @Override
    protected int ㅤࣦࣨࣻ() {
        return 0;
    }

    @Override
    protected boolean ㅤࣺ࣬ࣾ(Point var1) {
        return false;
    }

    @Override
    protected int ㅤ࣭ࣤࣳ() {
        return this.ㅤࣹࣳࣷ + 6;
    }

    @Override
    protected int ㅤࣲ࣯ࣣ() {
        return 176;
    }

    @Override
    protected int ㅤࣲࣦࣻ() {
        return 100;
    }

    private static Component ㅤ࣮ࣽࣨ() {
        return Component.translatable("container.inventory");
    }
}
