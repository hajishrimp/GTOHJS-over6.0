package com.gtolib.mixin.emi.stack;

import com.gtolib.ㅤࣰࣷࣽ;
import dev.emi.emi.api.stack.EmiStack;
import java.util.List;
import net.minecraft.client.gui.screens.inventory.tooltip.ClientTooltipComponent;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.material.Fluid;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(EmiStack.class)
public final class EmiStackMixin {
    @Shadow(remap = false)
    public static EmiStack of(Fluid var0, long var1) {
        return null;
    }

    @Inject(method = "of(Lnet/minecraft/world/item/ItemStack;)Ldev/emi/emi/api/stack/EmiStack;", at = @At("HEAD"), cancellable = true, remap = false)
    private static void onItemStackOf(ItemStack var0, CallbackInfoReturnable<EmiStack> var1) {
        ㅤࣰࣷࣽ.ㅤࣦࣵࣥ(var0, var1);
    }

    @Inject(method = "of(Lnet/minecraft/world/item/ItemStack;J)Ldev/emi/emi/api/stack/EmiStack;", at = @At("HEAD"), cancellable = true, remap = false)
    private static void onItemStackOfWithAmount(ItemStack var0, long var1, CallbackInfoReturnable<EmiStack> var3) {
        ㅤࣰࣷࣽ.ㅤࣦࣵࣥ(var0, var1, var3);
    }

    @Inject(method = "getTooltip", at = @At("RETURN"), remap = false, require = 0)
    private void gtceu$addTooltip(CallbackInfoReturnable<List<ClientTooltipComponent>> var1) {
        ㅤࣰࣷࣽ.ㅤࣦࣵࣥ((EmiStack)this, var1);
    }
}
