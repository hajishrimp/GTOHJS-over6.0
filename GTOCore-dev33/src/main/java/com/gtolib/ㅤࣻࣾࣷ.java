package com.gtolib;

import appeng.client.Point;
import appeng.client.gui.Icon;
import appeng.client.gui.style.Blitter;
import appeng.client.gui.widgets.ToggleButton;
import appeng.core.localization.ButtonToolTips;
import appeng.core.localization.GuiText;
import appeng.menu.SlotSemantics;
import appeng.menu.slot.FakeSlot;
import appeng.menu.slot.PatternTermSlot;
import com.gtolib.api.ae2.me2in1.Me2in1Menu;
import it.unimi.dsi.fastutil.ints.IntIterator;
import java.util.List;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.Rect2i;
import net.minecraft.network.chat.Component;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

public class ㅤࣻࣾࣷ extends ㅤࣲ࣮ࣴ {
    private static final Blitter ㅤࣲ࣯ࣣ = Blitter.texture("guis/ex_encoding_modes.png").src(0, 0, 126, 68);
    private final ToggleButton ㅤࣲࣦࣻ = this.ㅤ࣮࣭ࣺ();
    private final ToggleButton ㅤ࣭ࣤࣳ;
    private static final int ㅤࣰࣥࣳ = 0;
    private static final int ㅤ࣭ࣩࣶ = 0;
    private static final int ㅤࣹࣦ࣪ = 9;
    private static final int ㅤࣲࣶࣥ = 8;
    private static final int ㅤࣩࣴࣻ = 101;
    private static final int ㅤ࣮ࣽࣨ = 26;
    private static final int ㅤࣹ࣪ࣵ = 76;
    private static final int ㅤ࣫ࣼࣴ = 86;
    private static final int ㅤࣱࣾࣧ = 96;
    private static final int ㅤࣰࣶࣷ = 6;

    public ㅤࣻࣾࣷ(ㅤ࣬ࣵࣷ var1) {
        super(var1);
        this.ㅤࣦࣵࣥ("crafting_substitutions_btn", this.ㅤࣲࣦࣻ);
        this.ㅤ࣭ࣤࣳ = this.ㅤࣥࣼࣷ();
        this.ㅤࣦࣵࣥ("crafting_fluid_substitutions_btn", this.ㅤ࣭ࣤࣳ);
    }

    @Override
    public ItemStack ㅤࣦࣵࣥ() {
        return Items.CRAFTING_TABLE.getDefaultInstance();
    }

    @Override
    public Component ㅤࣺ࣬ࣾ() {
        return GuiText.CraftingPattern.text();
    }

    private ToggleButton ㅤࣥࣼࣷ() {
        ToggleButton var1;
        (var1 = new ToggleButton(Icon.FLUID_SUBSTITUTION_ENABLED, Icon.FLUID_SUBSTITUTION_DISABLED, this.ㅤ࣮࣭ࣺ::ㅤࣺ࣬ࣾ)).setHalfSize(true);
        var1.setTooltipOn(List.of(ButtonToolTips.FluidSubstitutions.text(), ButtonToolTips.FluidSubstitutionsDescEnabled.text()));
        var1.setTooltipOff(List.of(ButtonToolTips.FluidSubstitutions.text(), ButtonToolTips.FluidSubstitutionsDescDisabled.text()));
        return var1;
    }

    @Override
    public void drawBackgroundLayer(GuiGraphics var1, Rect2i var2, Point var3) {
        super.drawBackgroundLayer(var1, var2, var3);
        ㅤࣲ࣯ࣣ.dest(this.ㅤࣥࣼࣷ + var2.getX(), this.ㅤࣹࣳࣷ + var2.getY()).blit(var1);
        int var4 = var2.getX() + var3.getX();
        int var5 = var2.getY() + var3.getY();
        if (this.ㅤ࣮࣭ࣺ.ㅤࣩࣴࣻ() && this.ㅤ࣭ࣤࣳ.isMouseOver(var4, var5)) {
            IntIterator var6 = this.ㅤࣺ࣬ࣾ.ㅤ࣮࣮ࣷ().iterator();

            while (var6.hasNext()) {
                Integer var7 = (Integer)var6.next();
                this.ㅤࣦࣵࣥ(var2, var1, this.ㅤࣺ࣬ࣾ.ㅤࣲࣶࣥ()[var7]);
            }
        }
    }

    private void ㅤࣦࣵࣥ(Rect2i var1, GuiGraphics var2, Slot var3) {
        int var4 = var1.getX() + var3.x;
        int var5 = var1.getY() + var3.y;
        var2.fill(var4, var5, var4 + 16, var5 + 16, 2130771712);
    }

    public void updateBeforeRender() {
        this.ㅤࣱࣳࣥ().setSlotsHidden(SlotSemantics.CRAFTING_GRID, !this.isVisible());
        this.ㅤࣱࣳࣥ().setSlotsHidden(SlotSemantics.CRAFTING_RESULT, !this.isVisible());
        if (this.isVisible()) {
            this.ㅤࣱࣳࣥ().setSlotsHidden(SlotSemantics.CRAFTING_GRID, !this.isVisible());
            this.ㅤࣱࣳࣥ().setSlotsHidden(SlotSemantics.CRAFTING_RESULT, !this.isVisible());
            FakeSlot[] var1;
            int var2 = (var1 = ((Me2in1Menu)this.ㅤࣱࣳࣥ().getMenu()).getEncoding().ㅤࣲࣶࣥ()).length;

            for (int var3 = 0; var3 < var2; var3++) {
                FakeSlot var4;
                (var4 = var1[var3]).setActive(this.ㅤ࣮࣭ࣺ.ㅤࣲࣦࣻ == ㅤࣦ࣮ࣾ.CRAFTING);
            }

            ((Me2in1Menu)this.ㅤࣱࣳࣥ().getMenu()).getEncoding().ㅤࣩࣴࣻ().setActive(this.ㅤ࣮࣭ࣺ.ㅤࣲࣦࣻ == ㅤࣦ࣮ࣾ.CRAFTING);
            this.ㅤࣦࣵࣥ.setPosition(this.ㅤࣦࣨࣻ() + this.ㅤࣥࣼࣷ + 76, this.ㅤࣹࣳࣷ + 6 + this.ㅤ࣯ࣴ࣪());
            this.ㅤࣲࣦࣻ.setState(this.ㅤ࣮࣭ࣺ.ㅤࣲࣶࣥ());
            this.ㅤࣲࣦࣻ.setPosition(this.ㅤࣦࣨࣻ() + this.ㅤࣥࣼࣷ + 86, this.ㅤࣹࣳࣷ + 6 + this.ㅤ࣯ࣴ࣪());
            this.ㅤ࣭ࣤࣳ.setState(this.ㅤ࣮࣭ࣺ.ㅤࣩࣴࣻ());
            this.ㅤ࣭ࣤࣳ.setPosition(this.ㅤࣦࣨࣻ() + this.ㅤࣥࣼࣷ + 96, this.ㅤࣹࣳࣷ + 6 + this.ㅤ࣯ࣴ࣪());

            for (int var5 = 0; var5 < this.ㅤࣺ࣬ࣾ.ㅤࣲࣶࣥ().length; var5++) {
                FakeSlot var7;
                if ((var7 = this.ㅤࣺ࣬ࣾ.ㅤࣲࣶࣥ()[var5]) != null) {
                    this.ㅤࣱࣳࣥ.ㅤࣦࣵࣥ(var7, var5 % 3 * 18 + this.ㅤࣥࣼࣷ + 9, var5 / 3 * 18 + this.ㅤࣹࣳࣷ + 8);
                }
            }

            PatternTermSlot var6;
            if ((var6 = this.ㅤࣺ࣬ࣾ.ㅤࣩࣴࣻ()) != null) {
                this.ㅤࣱࣳࣥ.ㅤࣦࣵࣥ(var6, this.ㅤࣥࣼࣷ + 101, this.ㅤࣹࣳࣷ + 26);
            }
        }
    }

    @Override
    public void ㅤࣦࣵࣥ(boolean var1) {
        super.ㅤࣦࣵࣥ(var1);
        this.ㅤࣲࣦࣻ.setVisibility(var1);
        this.ㅤ࣭ࣤࣳ.setVisibility(var1);
        this.ㅤࣦࣨࣻ.setSlotsHidden(SlotSemantics.CRAFTING_GRID, !var1);
        this.ㅤࣦࣨࣻ.setSlotsHidden(SlotSemantics.CRAFTING_RESULT, !var1);
    }
}
