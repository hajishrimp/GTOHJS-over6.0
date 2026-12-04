package com.gtolib.mixin.mc.client;

import com.gtolib.drone.client.DroneClient;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.client.player.LocalPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LocalPlayer.class)
public abstract class DroneLocalPlayerMixin {
    @Inject(
        method = "aiStep",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraftforge/client/ForgeHooksClient;onMovementInputUpdate(Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/client/player/Input;)V",
            shift = Shift.AFTER,
            remap = false
        )
    )
    private void gtolib$suppressDroneBodyInput(CallbackInfo var1) {
        DroneClient.ㅤࣦࣵࣥ(((LocalPlayer)this).input);
    }

    @ModifyExpressionValue(
        method = {"serverAiStep", "sendPosition"},
        at = @At(value = "INVOKE", target = "Lnet/minecraft/client/player/LocalPlayer;isControlledCamera()Z")
    )
    private boolean gtolib$keepDroneBodyUpdating(boolean var1) {
        return var1 || DroneClient.ㅤࣺ࣬ࣾ();
    }
}
