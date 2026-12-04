package com.gtolib.mixin.ae2;

import appeng.api.stacks.AEFluidKey;
import com.gtolib.api.client.FluidNameOverlay;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(targets = "appeng.init.client.InitStackRenderHandlers$FluidKeyRenderHandler", remap = false)
public abstract class FluidKeyRenderHandlerMixin {
    @Inject(method = "drawInGui(Lnet/minecraft/client/Minecraft;Lnet/minecraft/client/gui/GuiGraphics;IILappeng/api/stacks/AEFluidKey;)V", at = @At("RETURN"))
    private void gtolib$renderFluidName(Minecraft var1, GuiGraphics var2, int var3, int var4, AEFluidKey var5, CallbackInfo var6) {
        FluidNameOverlay.ㅤࣦࣵࣥ(var2, var5, var3, var4, 16.0F, 16.0F, 0.0F);
    }
}
