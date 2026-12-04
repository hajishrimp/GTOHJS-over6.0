package com.gtolib;

import appeng.client.Point;
import appeng.client.gui.style.Blitter;
import appeng.client.gui.widgets.ToggleButton;
import appeng.core.localization.GuiText;
import appeng.menu.SlotSemantics;
import com.gtolib.api.ae2.me2in1.Me2in1Menu;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.Rect2i;
import net.minecraft.network.chat.Component;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.item.crafting.SmithingRecipe;
import net.minecraft.world.level.Level;

public class ㅤࣨࣼࣷ extends ㅤࣲ࣮ࣴ {
    private static final Blitter ㅤࣲ࣯ࣣ = Blitter.texture("guis/ex_encoding_modes.png").src(128, 70, 126, 68);
    private final ToggleButton ㅤࣲࣦࣻ = this.ㅤ࣮࣭ࣺ();
    private final Slot ㅤ࣭ࣤࣳ = new Slot(new SimpleContainer(1), 0, 0, 0);
    private static final int ㅤࣰࣥࣳ = 0;
    private static final int ㅤ࣭ࣩࣶ = 0;
    private static final int ㅤࣹࣦ࣪ = 48;
    private static final int ㅤࣲࣶࣥ = 30;
    private static final int ㅤࣩࣴࣻ = 12;
    private static final int ㅤ࣮ࣽࣨ = 102;
    private static final int ㅤࣹ࣪ࣵ = 26;
    private static final int ㅤ࣫ࣼࣴ = 68;
    private static final int ㅤࣱࣾࣧ = 20;

    public ㅤࣨࣼࣷ(ㅤ࣬ࣵࣷ var1) {
        super(var1);
        ((Me2in1Menu)this.ㅤࣦࣨࣻ.getMenu()).addClientSideSlot(this.ㅤ࣭ࣤࣳ, SlotSemantics.SMITHING_TABLE_RESULT);
    }

    @Override
    public ItemStack ㅤࣦࣵࣥ() {
        return Items.SMITHING_TABLE.getDefaultInstance();
    }

    @Override
    public Component ㅤࣺ࣬ࣾ() {
        return GuiText.SmithingTablePattern.text();
    }

    @Override
    public void drawBackgroundLayer(GuiGraphics var1, Rect2i var2, Point var3) {
        super.drawBackgroundLayer(var1, var2, var3);
        ㅤࣲ࣯ࣣ.dest(this.ㅤࣥࣼࣷ + var2.getX(), this.ㅤࣹࣳࣷ + var2.getY()).blit(var1);
    }

    public void updateBeforeRender() {
        this.ㅤࣦࣨࣻ.setSlotsHidden(SlotSemantics.SMITHING_TABLE_TEMPLATE, !this.isVisible());
        this.ㅤࣦࣨࣻ.setSlotsHidden(SlotSemantics.SMITHING_TABLE_BASE, !this.isVisible());
        this.ㅤࣦࣨࣻ.setSlotsHidden(SlotSemantics.SMITHING_TABLE_ADDITION, !this.isVisible());
        this.ㅤࣦࣨࣻ.setSlotsHidden(SlotSemantics.SMITHING_TABLE_RESULT, !this.isVisible());
        if (this.isVisible()) {
            this.ㅤࣦࣵࣥ.setPosition(this.ㅤࣦࣨࣻ() + this.ㅤࣥࣼࣷ + 68, this.ㅤࣹࣳࣷ + 20 + this.ㅤ࣯ࣴ࣪());
            this.ㅤࣲࣦࣻ.setState(this.ㅤ࣮࣭ࣺ.ㅤࣲࣶࣥ());
            this.ㅤࣲࣦࣻ.setPosition(100 + this.ㅤࣥࣼࣷ, 80 + this.ㅤࣹࣳࣷ);
            SimpleContainer var1;
            (var1 = new SimpleContainer(3)).setItem(0, this.ㅤࣺ࣬ࣾ.ㅤࣱࣾࣧ().getItem());
            var1.setItem(1, this.ㅤࣺ࣬ࣾ.ㅤࣰࣶࣷ().getItem());
            var1.setItem(2, this.ㅤࣺ࣬ࣾ.ㅤࣩ࣭ࣨ().getItem());
            this.ㅤࣱࣳࣥ.ㅤࣦࣵࣥ(this.ㅤࣺ࣬ࣾ.ㅤࣩ࣭ࣨ(), 48 + this.ㅤࣥࣼࣷ, 26 + this.ㅤࣹࣳࣷ);
            this.ㅤࣱࣳࣥ.ㅤࣦࣵࣥ(this.ㅤࣺ࣬ࣾ.ㅤࣰࣶࣷ(), 30 + this.ㅤࣥࣼࣷ, 26 + this.ㅤࣹࣳࣷ);
            this.ㅤࣱࣳࣥ.ㅤࣦࣵࣥ(this.ㅤࣺ࣬ࣾ.ㅤࣱࣾࣧ(), 12 + this.ㅤࣥࣼࣷ, 26 + this.ㅤࣹࣳࣷ);
            this.ㅤࣱࣳࣥ.ㅤࣦࣵࣥ(this.ㅤ࣭ࣤࣳ, 102 + this.ㅤࣥࣼࣷ, 26 + this.ㅤࣹࣳࣷ);
            Level var2;
            SmithingRecipe var3;
            if ((var3 = (SmithingRecipe)(var2 = this.ㅤࣺ࣬ࣾ.getPlayer().level()).getRecipeManager().getRecipeFor(RecipeType.SMITHING, var1, var2).orElse(null))
                == null) {
                this.ㅤ࣭ࣤࣳ.set(ItemStack.EMPTY);
            } else {
                this.ㅤ࣭ࣤࣳ.set(var3.assemble(var1, var2.registryAccess()));
            }
        }
    }

    @Override
    public void ㅤࣦࣵࣥ(boolean var1) {
        super.ㅤࣦࣵࣥ(var1);
        this.ㅤࣦࣵࣥ.setVisibility(var1);
        this.ㅤࣲࣦࣻ.setVisibility(var1);
        this.ㅤࣦࣨࣻ.setSlotsHidden(SlotSemantics.SMITHING_TABLE_TEMPLATE, !var1);
        this.ㅤࣦࣨࣻ.setSlotsHidden(SlotSemantics.SMITHING_TABLE_BASE, !var1);
        this.ㅤࣦࣨࣻ.setSlotsHidden(SlotSemantics.SMITHING_TABLE_ADDITION, !var1);
        this.ㅤࣦࣨࣻ.setSlotsHidden(SlotSemantics.SMITHING_TABLE_RESULT, !var1);
    }
}
