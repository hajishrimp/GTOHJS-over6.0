package com.gtolib.mixin.emi.screen;

import appeng.api.stacks.AEFluidKey;
import com.gtolib.api.client.FluidNameOverlay;
import com.llamalad7.mixinextras.sugar.Local;
import dev.emi.emi.api.stack.FluidEmiStack;
import dev.emi.emi.api.widget.Bounds;
import dev.emi.emi.api.widget.TankWidget;
import net.minecraft.client.gui.GuiGraphics;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = TankWidget.class, remap = false)
public abstract class TankWidgetMixin {
    @Inject(method = "drawStack", at = @At(value = "RETURN", ordinal = 0))
    private void gtolib$renderFluidName(
        GuiGraphics var1, int var2, int var3, float var4, CallbackInfo var5, @Local(name = "fes") FluidEmiStack var6, @Local(name = "bounds") Bounds var7
    ) {
        FluidNameOverlay.ㅤࣦࣵࣥ(var1, (AEFluidKey)var6.getStackKey(), var7.x() + 1, var7.y() + 1, var7.width() - 2, var7.height() - 2, 0.0F);
    }
}
