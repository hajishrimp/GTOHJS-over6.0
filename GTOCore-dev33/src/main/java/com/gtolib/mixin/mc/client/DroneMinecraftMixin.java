package com.gtolib.mixin.mc.client;

import com.gtolib.drone.client.DroneClient;
import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Minecraft.class)
public abstract class DroneMinecraftMixin {
    @Inject(method = "shouldEntityAppearGlowing", at = @At("HEAD"), cancellable = true)
    private void gtolib$highlightDroneTarget(Entity var1, CallbackInfoReturnable<Boolean> var2) {
        if (DroneClient.ㅤࣦࣵࣥ(var1)) {
            var2.setReturnValue(Boolean.TRUE);
        }
    }

    @Inject(method = "startAttack", at = @At("HEAD"), cancellable = true)
    private void gtolib$droneAttack(CallbackInfoReturnable<Boolean> var1) {
        if (DroneClient.ㅤࣺ࣬ࣾ()) {
            DroneClient.ㅤ࣮࣭ࣺ(true);
            var1.setReturnValue(Boolean.FALSE);
        }
    }

    @Inject(method = "startUseItem", at = @At("HEAD"), cancellable = true)
    private void gtolib$droneUse(CallbackInfo var1) {
        if (!DroneClient.ㅤࣺ࣬ࣾ()) {
            if (DroneClient.ㅤ࣮࣭ࣺ()) {
                var1.cancel();
            }
        } else {
            DroneClient.ㅤ࣮࣭ࣺ(false);
            var1.cancel();
        }
    }

    @Inject(method = "continueAttack", at = @At("HEAD"), cancellable = true)
    private void gtolib$droneNoMining(CallbackInfo var1) {
        if (DroneClient.ㅤࣺ࣬ࣾ()) {
            var1.cancel();
        }
    }

    @Inject(method = "pauseGame", at = @At("HEAD"), cancellable = true)
    private void gtolib$exitDrone(CallbackInfo var1) {
        if (DroneClient.ㅤࣺ࣬ࣾ()) {
            Minecraft var2;
            if ((var2 = Minecraft.getInstance()).screen == null && var2.isWindowActive() && InputConstants.isKeyDown(var2.getWindow().getWindow(), 256)) {
                DroneClient.ㅤࣦࣵࣥ(true);
            }

            var1.cancel();
        }
    }
}
