package com.gtolib.api.emi.stack;

import com.gtolib.GTOCore;
import dev.emi.emi.api.stack.Comparison;
import dev.emi.emi.api.stack.EmiStack;
import java.util.List;
import lombok.Generated;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.tooltip.ClientTooltipComponent;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;

public class EmiSearchTextStack extends EmiStack {
    private static final ResourceLocation ㅤࣦࣵࣥ = GTOCore.id("search_text");
    private final String ㅤࣺ࣬ࣾ;

    public EmiSearchTextStack(String var1) {
        this.ㅤࣺ࣬ࣾ = var1;
    }

    public Comparison getStrictComparison() {
        return Comparison.COMPARE_STRING;
    }

    public EmiStack copy() {
        return new EmiSearchTextStack(this.ㅤࣺ࣬ࣾ);
    }

    public void render(GuiGraphics var1, int var2, int var3, float var4, int var5) {
        String var6 = this.ㅤࣺ࣬ࣾ.length() > 2 ? this.ㅤࣺ࣬ࣾ.substring(0, 2) : this.ㅤࣺ࣬ࣾ;
        var1.drawString(Minecraft.getInstance().font, var6, var2, var3, 16777215, false);
    }

    public List<ClientTooltipComponent> getTooltip() {
        return List.of(ClientTooltipComponent.create(this.getName().getVisualOrderText()));
    }

    public boolean isEmpty() {
        return this.ㅤࣺ࣬ࣾ.isEmpty();
    }

    public CompoundTag getNbt() {
        CompoundTag var1;
        (var1 = new CompoundTag()).putString("text", this.ㅤࣺ࣬ࣾ);
        return var1;
    }

    public Object getKey() {
        return this.ㅤࣺ࣬ࣾ;
    }

    public ResourceLocation getId() {
        return ㅤࣦࣵࣥ;
    }

    public List<Component> getTooltipText() {
        return List.of(Component.translatable("gtocore.emi.search_text", new Object[]{this.ㅤࣺ࣬ࣾ}), Component.translatable("gtocore.emi.search_text.how_to_use"));
    }

    public Component getName() {
        return Component.literal(this.ㅤࣺ࣬ࣾ);
    }

    public boolean isEqual(EmiStack var1) {
        return var1 instanceof EmiSearchTextStack var2 ? this.ㅤࣺ࣬ࣾ.equals(var2.ㅤࣺ࣬ࣾ) : false;
    }

    @Generated
    public String ㅤࣦࣵࣥ() {
        return this.ㅤࣺ࣬ࣾ;
    }
}
