package com.gtolib.mixin.mc.client;

import com.gtolib.drone.client.DroneClient;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GameRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(GameRenderer.class)
public abstract class DroneGameRendererMixin {
    @Shadow
    private boolean f_109071_;

    @Inject(method = "pick", at = @At("HEAD"), cancellable = true)
    private void gtolib$dronePick(float var1, CallbackInfo var2) {
        if (DroneClient.ㅤࣺ࣬ࣾ()) {
            DroneClient.ㅤࣺ࣬ࣾ(var1);
            var2.cancel();
        }
    }

    @Inject(method = "shouldRenderBlockOutline", at = @At("HEAD"), cancellable = true)
    private void gtolib$droneBlockOutline(CallbackInfoReturnable<Boolean> var1) {
        if (DroneClient.ㅤࣺ࣬ࣾ()) {
            var1.setReturnValue(this.f_109071_ && !Minecraft.getInstance().options.hideGui);
        }
    }

    @Inject(method = "getNightVisionScale", at = @At("HEAD"), cancellable = true)
    private static void gtolib$droneNightVision(CallbackInfoReturnable<Float> var0) {
        if (DroneClient.ㅤࣺ࣬ࣾ()) {
            var0.setReturnValue(1.0F);
        }
    }

    @Inject(method = "renderItemInHand", at = @At("HEAD"), cancellable = true)
    private void gtolib$hideDroneHand(CallbackInfo var1) {
        if (DroneClient.ㅤࣺ࣬ࣾ()) {
            var1.cancel();
        }
    }
}
