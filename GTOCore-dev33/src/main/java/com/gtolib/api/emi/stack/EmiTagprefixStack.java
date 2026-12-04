package com.gtolib.api.emi.stack;

import com.gregtechceu.gtceu.api.data.chemical.ChemicalHelper;
import com.gregtechceu.gtceu.api.data.chemical.material.Material;
import com.gregtechceu.gtceu.api.data.tag.TagPrefix;
import com.gregtechceu.gtceu.api.fluids.store.FluidStorageKey;
import com.gregtechceu.gtceu.api.registry.GTRegistries;
import com.gtolib.GTOCore;
import com.gtolib.ㅤࣦ࣫ࣼ;
import com.gtolib.api.client.FluidNameOverlay;
import dev.emi.emi.api.stack.Comparison;
import dev.emi.emi.api.stack.EmiStack;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import lombok.Generated;
import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.tooltip.ClientTooltipComponent;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class EmiTagprefixStack extends EmiStack {
    private static final Comparison ㅤࣺ࣬ࣾ = Comparison.of(
        (var0, var1) -> var0 instanceof EmiTagprefixStack && var1 instanceof EmiTagprefixStack && var0.getKey() == var1.getKey(),
        var0 -> System.identityHashCode(var0.getKey())
    );
    @Nullable
    private final TagPrefix ㅤ࣮࣭ࣺ;
    @Nullable
    private final FluidStorageKey ㅤࣦࣨࣻ;
    private final boolean ㅤ࣯ࣴ࣪;
    @Nullable
    private EmiStack ㅤࣱࣳࣥ;
    public static final Set<TagPrefix> ㅤࣦࣵࣥ = new ReferenceOpenHashSet(
        new TagPrefix[]{
            TagPrefix.dye,
            TagPrefix.rock,
            TagPrefix.surfaceRock,
            TagPrefix.log,
            TagPrefix.planks,
            TagPrefix.slab,
            TagPrefix.stairs,
            TagPrefix.fence,
            TagPrefix.fenceGate,
            TagPrefix.door
        }
    );

    public Comparison getStrictComparison() {
        return ㅤࣺ࣬ࣾ;
    }

    public EmiTagprefixStack(@NotNull TagPrefix var1) {
        this.ㅤ࣮࣭ࣺ = var1;
        this.ㅤࣦࣨࣻ = null;
        this.ㅤ࣯ࣴ࣪ = false;
    }

    public EmiTagprefixStack(@NotNull FluidStorageKey var1) {
        this.ㅤ࣮࣭ࣺ = null;
        this.ㅤࣦࣨࣻ = var1;
        this.ㅤ࣯ࣴ࣪ = true;
    }

    public EmiStack copy() {
        return this.ㅤ࣯ࣴ࣪ ? new EmiTagprefixStack(this.ㅤࣦࣨࣻ) : new EmiTagprefixStack(this.ㅤ࣮࣭ࣺ);
    }

    public void render(GuiGraphics var1, int var2, int var3, float var4, int var5) {
        if (this.ㅤ࣯ࣴ࣪) {
            TagPrefixRenderer.ㅤࣦࣵࣥ(var1, var2, var3, var4, this.ㅤࣦࣨࣻ);
            if ((var5 & 1) != 0) {
                FluidNameOverlay.render(var1, this, var2, var3, 16.0F, 16.0F, 0.0F);
            }
        } else {
            TagPrefixRenderer.ㅤࣦࣵࣥ(var1, var2, var3, var4, this.ㅤ࣮࣭ࣺ);
        }
    }

    public boolean isEmpty() {
        return this.ㅤ࣯ࣴ࣪ ? this.ㅤࣦࣨࣻ == null : this.ㅤ࣮࣭ࣺ == null;
    }

    public CompoundTag getNbt() {
        return null;
    }

    public Object getKey() {
        return this.ㅤ࣯ࣴ࣪ ? this.ㅤࣦࣨࣻ : this.ㅤ࣮࣭ࣺ;
    }

    public ResourceLocation getId() {
        return this.ㅤ࣯ࣴ࣪ ? this.ㅤࣦࣨࣻ.getResourceLocation() : GTOCore.id("item/" + this.ㅤ࣮࣭ࣺ.getLowerCaseName());
    }

    public List<Component> getTooltipText() {
        return List.of(this.getName());
    }

    public List<ClientTooltipComponent> getTooltip() {
        List var1 = List.of(
            this.getName(),
            Component.translatable("gtocore.emi.tagprefix.tooltip").withStyle(ChatFormatting.DARK_GRAY),
            Component.translatable("gtocore.emi.tagprefix.tooltip.1").withStyle(ChatFormatting.DARK_GRAY),
            Component.translatable("gtocore.emi.tagprefix.tooltip.2").withStyle(ChatFormatting.DARK_GRAY)
        );
        ObjectArrayList var2 = new ObjectArrayList(var1.size());

        for (Component var3 : var1) {
            var2.add(ClientTooltipComponent.create(var3.getVisualOrderText()));
        }

        return var2;
    }

    public Component getName() {
        return ㅤࣦ࣫ࣼ.ㅤࣦࣵࣥ(this.ㅤ࣯ࣴ࣪, this.ㅤ࣮࣭ࣺ, this.ㅤࣦࣨࣻ);
    }

    @Nullable
    public EmiStack ㅤࣦࣵࣥ() {
        if (this.ㅤࣱࣳࣥ != null) {
            return this.ㅤࣱࣳࣥ;
        }

        Set var1 = GTRegistries.MATERIALS.values();
        if (this.ㅤ࣯ࣴ࣪) {
            Iterator var3 = var1.iterator();

            while (var3.hasNext()) {
                Material var2;
                if ((var2 = (Material)var3.next()).hasFluid() && var2.getFluid(this.ㅤࣦࣨࣻ) != null) {
                    this.ㅤࣱࣳࣥ = EmiStack.of(var2.getFluid(this.ㅤࣦࣨࣻ));
                    break;
                }
            }
        } else {
            for (Material var5 : var1) {
                ItemStack var6;
                if (!(var6 = ChemicalHelper.get(this.ㅤ࣮࣭ࣺ, var5)).isEmpty()) {
                    this.ㅤࣱࣳࣥ = EmiStack.of(var6);
                    break;
                }
            }
        }

        return this.ㅤࣱࣳࣥ;
    }

    @Nullable
    @Generated
    public TagPrefix ㅤࣺ࣬ࣾ() {
        return this.ㅤ࣮࣭ࣺ;
    }

    @Nullable
    @Generated
    public FluidStorageKey ㅤ࣮࣭ࣺ() {
        return this.ㅤࣦࣨࣻ;
    }

    @Generated
    public boolean ㅤࣦࣨࣻ() {
        return this.ㅤ࣯ࣴ࣪;
    }
}
