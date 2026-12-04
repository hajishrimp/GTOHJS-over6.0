package com.gtolib;

import appeng.api.stacks.GenericStack;
import appeng.api.stacks.KeyCounter;
import appeng.client.gui.me.common.MEStorageScreen;
import appeng.integration.modules.jeirei.EncodingHelper;
import appeng.menu.me.common.GridInventoryEntry;
import appeng.menu.me.common.MEStorageMenu;
import com.gtocore.client.Message.Client;
import com.gtocore.integration.emi.GTEmiEncodingHelper;
import dev.emi.emi.api.EmiApi;
import dev.emi.emi.api.recipe.EmiRecipe;
import it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.screens.inventory.tooltip.ClientTooltipComponent;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

public final class ㅤ࣪࣬ࣴ {
    private static final Comparator<GridInventoryEntry> ㅤࣦࣵࣥ = Comparator.comparing(GridInventoryEntry::isCraftable)
        .thenComparing(GridInventoryEntry::getStoredAmount);

    private ㅤ࣪࣬ࣴ() {
    }

    public static void ㅤࣦࣵࣥ(boolean var0, CallbackInfoReturnable<List<ClientTooltipComponent>> var1) {
        List var2 = (List)var1.getReturnValue();
        if (var0) {
            var2.add(
                ClientTooltipComponent.create(Component.translatable("gtocore.ae.appeng.craft.temp_order").withStyle(ChatFormatting.GRAY).getVisualOrderText())
            );
        }

        var1.setReturnValue(var2);
    }

    public static void ㅤࣦࣵࣥ(boolean var0, EmiRecipe var1, int var2, CallbackInfoReturnable<Boolean> var3) {
        AbstractContainerScreen var4;
        if (var0 && var2 == 2 && (var4 = EmiApi.getHandledScreen()) instanceof MEStorageScreen) {
            MEStorageScreen var5 = (MEStorageScreen)var4;
            var3.setReturnValue(Boolean.TRUE);
            Reference2IntOpenHashMap var6 = EncodingHelper.getIngredientPriorities((MEStorageMenu)var5.getMenu(), ㅤࣦࣵࣥ);
            List var7 = GTEmiEncodingHelper.ofInputs(var1);
            KeyCounter var9 = new KeyCounter();
            Iterator var8 = var7.iterator();

            while (var8.hasNext()) {
                List var10;
                if (!(var10 = (List)var8.next()).isEmpty()) {
                    GenericStack var11 = EncodingHelper.findBestIngredient(var6, var10);
                    var9.add(var11.what(), var11.amount());
                }
            }

            Client.orderItem(var9, 1L);
        }
    }
}
