package com.gtolib;

import appeng.api.behaviors.ContainerItemStrategies;
import appeng.api.behaviors.EmptyingAction;
import appeng.api.stacks.GenericStack;
import appeng.client.Point;
import appeng.client.gui.AEBaseScreen;
import appeng.client.gui.ICompositeWidget;
import appeng.client.gui.Tooltip;
import appeng.core.AEConfig;
import appeng.core.localization.ButtonToolTips;
import appeng.core.localization.Tooltips;
import com.gtolib.api.ae2.me2in1.Me2in1Menu;
import com.gtolib.api.ae2.me2in1.Me2in1Screen;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.ChatFormatting;
import net.minecraft.client.renderer.Rect2i;
import net.minecraft.network.chat.Component;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.Nullable;
import vazkii.botania.mixin.client.AbstractContainerScreenAccessor;

public class ㅤ࣭ࣴࣧ implements ICompositeWidget {
    private final Me2in1Screen<?> ㅤࣦࣵࣥ;
    private final ㅤࣦࣷࣷ ㅤࣺ࣬ࣾ;
    private final ㅤ࣬ࣵࣷ ㅤ࣮࣭ࣺ;

    public ㅤ࣭ࣴࣧ(Me2in1Screen<?> var1) {
        this.ㅤࣦࣵࣥ = var1;
        this.ㅤ࣮࣭ࣺ = new ㅤ࣬ࣵࣷ(var1);
        this.ㅤࣺ࣬ࣾ = new ㅤࣦࣷࣷ(var1);
        var1.getWidgets().add("PatternEncodingModule_encodePanel", this.ㅤ࣮࣭ࣺ);
        var1.getWidgets().add("PatternEncodingModule_bufferPanel", this.ㅤࣺ࣬ࣾ);
    }

    private ㅤࣵࣤ࣪ ㅤ࣯ࣴ࣪() {
        return ((Me2in1Menu)this.ㅤࣦࣵࣥ.getMenu()).getEncoding();
    }

    public AEBaseScreen<?> ㅤࣦࣵࣥ() {
        return this.ㅤࣦࣵࣥ;
    }

    public void setPosition(Point var1) {
    }

    public void setSize(int var1, int var2) {
    }

    public Rect2i getBounds() {
        return new Rect2i(0, 0, 126, 68);
    }

    @Nullable
    public Tooltip getTooltip(int var1, int var2) {
        Slot var3 = ((AbstractContainerScreenAccessor)this.ㅤࣦࣵࣥ).getHoveredSlot();
        if (((Me2in1Menu)this.ㅤࣦࣵࣥ.getMenu()).getCarried().isEmpty() && this.ㅤ࣯ࣴ࣪().ㅤࣦࣵࣥ(var3)) {
            ArrayList var5 = new ArrayList<>(this.ㅤࣦࣵࣥ.getTooltipFromContainerItem(var3.getItem()));
            GenericStack var4;
            if ((var4 = GenericStack.fromItemStack(var3.getItem())) != null) {
                var5.add(Tooltips.getAmountTooltip(ButtonToolTips.Amount, var4));
            }

            var5.add(Tooltips.getSetAmountTooltip());
            return new Tooltip(var5);
        } else {
            return null;
        }
    }

    @Nullable
    public EmptyingAction ㅤࣦࣵࣥ(Slot var1, ItemStack var2) {
        return this.ㅤ࣯ࣴ࣪().ㅤࣺ࣬ࣾ(var1) ? ContainerItemStrategies.getEmptyingAction(var2) : null;
    }

    public List<Component> ㅤࣦࣵࣥ(ItemStack var1) {
        ArrayList var3 = new ArrayList();
        Slot var2;
        if ((var2 = ((AbstractContainerScreenAccessor)this.ㅤࣦࣵࣥ).getHoveredSlot()) != null && this.ㅤࣦࣵࣥ.ㅤࣦࣵࣥ(var2)) {
            (var3 = new ArrayList(var3)).add(ButtonToolTips.Craftable.text().withStyle(ChatFormatting.DARK_GRAY));
        }

        return var3;
    }

    public void ㅤࣺ࣬ࣾ() {
        if (AEConfig.instance().isClearGridOnClose()) {
            this.ㅤ࣯ࣴ࣪().ㅤࣱࣳࣥ();
            this.ㅤ࣯ࣴ࣪().ㅤࣥࣼࣷ();
        }
    }

    public void ㅤ࣮࣭ࣺ() {
        ((Me2in1Menu)this.ㅤࣦࣵࣥ.getMenu()).ㅤ࣮࣭ࣺ(this.ㅤࣺ࣬ࣾ);
        ((Me2in1Menu)this.ㅤࣦࣵࣥ.getMenu()).ㅤ࣮࣭ࣺ(this.ㅤ࣮࣭ࣺ);
    }

    public void ㅤࣦࣨࣻ() {
        this.ㅤࣺ࣬ࣾ.ㅤࣩ࣭ࣨ();
        this.ㅤࣺ࣬ࣾ.ㅤ࣬ࣾࣨ();
        this.ㅤ࣮࣭ࣺ.ㅤࣩ࣭ࣨ();
        this.ㅤ࣮࣭ࣺ.ㅤ࣬ࣾࣨ();
    }
}
