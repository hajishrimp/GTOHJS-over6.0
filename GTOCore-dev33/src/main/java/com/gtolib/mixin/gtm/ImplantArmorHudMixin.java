package com.gtolib.mixin.gtm;

import com.gregtechceu.gtceu.client.HudGuiOverlay;
import com.gtolib.ㅤࣦࣩࣸ;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = HudGuiOverlay.class, remap = false)
public abstract class ImplantArmorHudMixin {
    @Inject(method = "renderHUDMetaArmor", at = @At("HEAD"), cancellable = true)
    private static void gtolib$implantHud(ItemStack var0, GuiGraphics var1, CallbackInfo var2) {
        if (ㅤࣦࣩࣸ.ㅤࣦࣵࣥ(var0)) {
            var2.cancel();
        }
    }
}
