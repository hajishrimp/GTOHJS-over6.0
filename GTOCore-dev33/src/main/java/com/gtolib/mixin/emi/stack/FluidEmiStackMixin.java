package com.gtolib.mixin.emi.stack;

import appeng.api.stacks.AEFluidKey;
import com.gtolib.api.client.FluidNameOverlay;
import dev.emi.emi.api.stack.FluidEmiStack;
import net.minecraft.client.gui.GuiGraphics;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = FluidEmiStack.class, remap = false)
public abstract class FluidEmiStackMixin {
    @Inject(
        method = "render",
        at = @At(
            value = "INVOKE",
            target = "Ldev/emi/emi/forge/EmiForgePlatform;renderFluid(Ldev/emi/emi/api/stack/FluidEmiStack;Lcom/mojang/blaze3d/vertex/PoseStack;IIF)V",
            shift = Shift.AFTER
        )
    )
    private void gtolib$renderFluidName(GuiGraphics var1, int var2, int var3, float var4, int var5, CallbackInfo var6) {
        FluidNameOverlay.ㅤࣦࣵࣥ(var1, (AEFluidKey)((FluidEmiStack)this).getStackKey(), var2, var3, 16.0F, 16.0F, 0.0F);
    }
}
