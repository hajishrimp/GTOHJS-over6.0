package com.gtolib;

import appeng.api.stacks.AEKey;
import appeng.integration.modules.emi.EmiStackHelper;
import com.gregtechceu.gtceu.api.item.DrumMachineItem;
import com.gregtechceu.gtceu.common.data.GTItems;
import com.gtocore.config.GTOConfig;
import com.gtocore.integration.emi.research.EmiResearchHelper;
import com.gtocore.integration.emi.research.ResearchTagEmiStack;
import com.gtocore.integration.emi.research.TechNodeEmiStack;
import com.gtolib.api.player.IEnhancedPlayer;
import dev.emi.emi.api.stack.EmiStack;
import it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet;
import java.util.List;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.inventory.tooltip.ClientTooltipComponent;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.FluidUtil;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

public final class ㅤࣰࣷࣽ {
    private static final ReferenceOpenHashSet<Item> ㅤࣦࣵࣥ = new ReferenceOpenHashSet(
        new Item[]{
            GTItems.FLUID_CELL.asItem(),
            GTItems.FLUID_CELL_UNIVERSAL.asItem(),
            GTItems.FLUID_CELL_LARGE_STEEL.asItem(),
            GTItems.FLUID_CELL_LARGE_ALUMINIUM.asItem(),
            GTItems.FLUID_CELL_LARGE_STAINLESS_STEEL.asItem(),
            GTItems.FLUID_CELL_LARGE_TITANIUM.asItem(),
            GTItems.FLUID_CELL_GLASS_VIAL.asItem()
        }
    );

    private ㅤࣰࣷࣽ() {
    }

    public static void ㅤࣦࣵࣥ(ItemStack var0, CallbackInfoReturnable<EmiStack> var1) {
        EmiStack var2;
        if ((var2 = ㅤࣦࣵࣥ(var0)) != null) {
            var1.setReturnValue(var2);
        }
    }

    public static void ㅤࣦࣵࣥ(ItemStack var0, long var1, CallbackInfoReturnable<EmiStack> var3) {
        EmiStack var4;
        if (var1 == 1L && (var4 = ㅤࣦࣵࣥ(var0)) != null) {
            var3.setReturnValue(var4);
        }
    }

    @Nullable
    private static EmiStack ㅤࣦࣵࣥ(@NotNull ItemStack var0) {
        FluidStack var1;
        return var0.hasTag()
                && (var0.getItem() instanceof DrumMachineItem || ㅤࣦࣵࣥ.contains(var0.getItem()))
                && !(var1 = FluidUtil.getFluidContained(var0).orElse(FluidStack.EMPTY)).isEmpty()
            ? EmiStack.of(var1.getFluid(), var1.getTag(), var1.getAmount())
            : null;
    }

    public static void ㅤࣦࣵࣥ(EmiStack var0, CallbackInfoReturnable<List<ClientTooltipComponent>> var1) {
        LocalPlayer var2 = Minecraft.getInstance().player;
        if (GTOConfig.INSTANCE.gamePlay.showAEAmountTooltipEverywhereEmi && var2 != null && !ㅤࣩࣸࣻ.ㅤࣺ࣬ࣾ) {
            EmiStack var3 = var0;
            if (var0 instanceof ResearchTagEmiStack) {
                ResearchTagEmiStack var6 = (ResearchTagEmiStack)var3;
                ((List)var1.getReturnValue()).add(ClientTooltipComponent.create(EmiResearchHelper.getResearchTagTeamTotal(var6.tag).getVisualOrderText()));
            } else {
                var3 = var0;
                if (var0 instanceof TechNodeEmiStack) {
                    TechNodeEmiStack var5 = (TechNodeEmiStack)var3;
                    ((List)var1.getReturnValue()).add(ClientTooltipComponent.create(EmiResearchHelper.getTechNodeState(var5.data).getVisualOrderText()));
                } else {
                    AEKey var4;
                    if ((var4 = EmiStackHelper.toAEKey(var0)) != null) {
                        IEnhancedPlayer.fetchClientAEData(var2, var4);
                        if (IEnhancedPlayer.isClientAEReachable(var2)) {
                            ((List)var1.getReturnValue())
                                .add(
                                    ClientTooltipComponent.create(
                                        IEnhancedPlayer.getClientAEStatusText(var2, var4).withStyle(ChatFormatting.DARK_GRAY).getVisualOrderText()
                                    )
                                );
                        }
                    }
                }
            }
        }
    }
}
