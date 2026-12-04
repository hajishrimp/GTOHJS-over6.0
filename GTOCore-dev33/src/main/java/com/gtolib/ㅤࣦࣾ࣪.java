package com.gtolib;

import appeng.client.Point;
import appeng.client.gui.Tooltip;
import appeng.client.gui.style.Blitter;
import appeng.client.gui.widgets.Scrollbar;
import appeng.core.localization.GuiText;
import appeng.menu.SlotSemantics;
import appeng.menu.slot.FakeSlot;
import com.gregtechceu.gtceu.utils.GTUtil;
import java.util.List;
import java.util.Objects;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.Rect2i;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.core.RegistryAccess;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.StonecutterRecipe;
import org.jetbrains.annotations.Nullable;

public final class ㅤࣦࣾ࣪ extends ㅤࣲ࣮ࣴ {
    private static final Blitter ㅤࣲ࣯ࣣ;
    private static final Blitter ㅤࣲࣦࣻ = (ㅤࣲ࣯ࣣ = Blitter.texture("guis/ex_encoding_modes.png").src(0, 141, 126, 68)).copy().src(126, 141, 16, 18);
    private static final Blitter ㅤ࣭ࣤࣳ = ㅤࣲ࣯ࣣ.copy().src(126, 159, 16, 18);
    private static final Blitter ㅤࣰࣥࣳ = ㅤࣲ࣯ࣣ.copy().src(126, 177, 16, 18);
    private static final int ㅤ࣭ࣩࣶ = 4;
    private static final int ㅤࣹࣦ࣪ = 3;
    private final Scrollbar ㅤࣲࣶࣥ = new Scrollbar(Scrollbar.SMALL);
    private static final int ㅤࣩࣴࣻ = 0;
    private static final int ㅤ࣮ࣽࣨ = 0;
    private static final int ㅤࣹ࣪ࣵ = 110;
    private static final int ㅤ࣫ࣼࣴ = 8;
    private static final int ㅤࣱࣾࣧ = 31;
    private static final int ㅤࣰࣶࣷ = 24;
    private static final int ㅤࣩ࣭ࣨ = 12;
    private static final int ㅤ࣬ࣾࣨ = 25;
    private static final int ㅤࣲ࣮ࣤ = 44;
    private static final int ㅤࣶࣵࣤ = 8;

    public ㅤࣦࣾ࣪(ㅤ࣬ࣵࣷ var1) {
        super(var1);
        this.ㅤࣲࣶࣥ.setRange(0, 0, 4);
        this.ㅤࣲࣶࣥ.setCaptureMouseWheel(false);
    }

    public void updateBeforeRender() {
        this.ㅤࣱࣳࣥ().setSlotsHidden(SlotSemantics.STONECUTTING_INPUT, !this.isVisible());
        if (this.isVisible()) {
            this.ㅤࣦࣵࣥ.setPosition(31 + this.ㅤࣥࣼࣷ + this.ㅤࣦࣨࣻ(), this.ㅤࣹࣳࣷ + this.ㅤ࣯ࣴ࣪() + 24);
            int var1 = (this.ㅤࣺ࣬ࣾ.ㅤࣶࣹࣳ().size() + 4 - 1) / 4;
            this.ㅤࣲࣶࣥ.setRange(0, var1 - 3, 3);
            this.ㅤࣲࣶࣥ.setPosition(new Point(this.ㅤࣥࣼࣷ + 110, this.ㅤࣹࣳࣷ + 8));
            this.ㅤࣲࣶࣥ.setSize(18, 52);
            FakeSlot var2 = this.ㅤࣺ࣬ࣾ.ㅤ࣫ࣼࣴ();
            this.ㅤࣱࣳࣥ.ㅤࣦࣵࣥ(var2, this.ㅤࣥࣼࣷ + 12, this.ㅤࣹࣳࣷ + 25);
        }
    }

    @Override
    public void drawBackgroundLayer(GuiGraphics var1, Rect2i var2, Point var3) {
        super.drawBackgroundLayer(var1, var2, var3);
        ㅤࣲ࣯ࣣ.dest(this.ㅤࣥࣼࣷ + var2.getX(), this.ㅤࣹࣳࣷ + var2.getY()).blit(var1);
        this.ㅤࣲࣶࣥ.drawBackgroundLayer(var1, var2, var3);
        this.ㅤࣦࣵࣥ(var1, var2, var3);
    }

    public void drawForegroundLayer(GuiGraphics var1, Rect2i var2, Point var3) {
        super.drawForegroundLayer(var1, var2, var3);
        this.ㅤࣲࣶࣥ.drawForegroundLayer(var1, var2, var3);
    }

    private RegistryAccess ㅤࣥࣼࣷ() {
        return Objects.requireNonNull(GTUtil.getClientLevel()).registryAccess();
    }

    private void ㅤࣦࣵࣥ(GuiGraphics var1, Rect2i var2, Point var3) {
        List var4 = this.ㅤࣺ࣬ࣾ.ㅤࣶࣹࣳ();
        int var5;
        int var6 = (var5 = this.ㅤࣲࣶࣥ.getCurrentScroll() << 2) + 12;
        ResourceLocation var7 = this.ㅤ࣮࣭ࣺ.ㅤ࣮ࣽࣨ();

        for (int var8 = var5; var8 < var6 && var8 < var4.size(); var8++) {
            Rect2i var9 = this.ㅤࣦࣵࣥ(var8 - var5);
            StonecutterRecipe var10 = (StonecutterRecipe)var4.get(var8);
            int var11 = var7 != null && var7.equals(var10.getId());
            Blitter var12 = ㅤࣲࣦࣻ;
            if (var11) {
                var12 = ㅤ࣭ࣤࣳ;
            } else if (var3.isIn(var9)) {
                var12 = ㅤࣰࣥࣳ;
            }

            var11 = var2.getX() + var9.getX();
            int var13 = var2.getY() + var9.getY();
            var12.dest(var11, var13 - 1).blit(var1);
            ItemStack var14 = var10.getResultItem(this.ㅤࣥࣼࣷ());
            var1.renderItem(var14, var11, var13);
            var1.renderItemDecorations(Minecraft.getInstance().font, var14, var11, var13);
        }
    }

    public boolean onMouseDown(Point var1, int var2) {
        StonecutterRecipe var3;
        if ((var3 = this.ㅤࣦࣵࣥ(var1)) != null) {
            this.ㅤࣺ࣬ࣾ.ㅤࣦࣵࣥ(var3.getId());
            Minecraft.getInstance().getSoundManager().play(SimpleSoundInstance.forUI(SoundEvents.UI_STONECUTTER_SELECT_RECIPE, 1.0F));
            return true;
        } else {
            return false;
        }
    }

    @Nullable
    public Tooltip getTooltip(int var1, int var2) {
        StonecutterRecipe var3;
        if ((var3 = this.ㅤࣦࣵࣥ(new Point(var1, var2))) != null) {
            List var4 = this.ㅤࣦࣨࣻ.getTooltipFromContainerItem(var3.getResultItem(this.ㅤࣥࣼࣷ()));
            return new Tooltip(var4);
        } else {
            return null;
        }
    }

    @Nullable
    private StonecutterRecipe ㅤࣦࣵࣥ(Point var1) {
        List var2;
        if (!(var2 = this.ㅤࣺ࣬ࣾ.ㅤࣶࣹࣳ()).isEmpty()) {
            int var3;
            int var4 = (var3 = this.ㅤࣲࣶࣥ.getCurrentScroll() << 2) + 12;

            for (int var5 = var3; var5 < var4 && var5 < var2.size(); var5++) {
                Rect2i var6 = this.ㅤࣦࣵࣥ(var5 - var3);
                if (var1.isIn(var6)) {
                    return (StonecutterRecipe)var2.get(var5);
                }
            }
        }

        return null;
    }

    private Rect2i ㅤࣦࣵࣥ(int var1) {
        int var2 = var1 % 4;
        var1 /= 4;
        var2 = this.ㅤࣥࣼࣷ + 44 + var2 * ㅤࣲࣦࣻ.getSrcWidth();
        var1 = this.ㅤࣹࣳࣷ + 8 + var1 * ㅤࣲࣦࣻ.getSrcHeight();
        return new Rect2i(var2, var1, ㅤࣲࣦࣻ.getSrcWidth(), ㅤࣲࣦࣻ.getSrcHeight());
    }

    public boolean onMouseWheel(Point var1, double var2) {
        return this.ㅤࣲࣶࣥ.onMouseWheel(var1, var2);
    }

    @Override
    public ItemStack ㅤࣦࣵࣥ() {
        return new ItemStack(Items.STONECUTTER);
    }

    @Override
    public Component ㅤࣺ࣬ࣾ() {
        return GuiText.StonecuttingPattern.text();
    }

    @Override
    public void ㅤࣦࣵࣥ(boolean var1) {
        super.ㅤࣦࣵࣥ(var1);
        this.ㅤࣲࣶࣥ.setVisible(var1);
        this.ㅤࣦࣨࣻ.setSlotsHidden(SlotSemantics.STONECUTTING_INPUT, !var1);
    }
}
