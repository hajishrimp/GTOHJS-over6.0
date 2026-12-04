package com.gtolib.mixin.mc.client;

import com.gtolib.drone.client.DroneClient;
import net.minecraft.client.MouseHandler;
import net.minecraft.client.player.LocalPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(MouseHandler.class)
public abstract class DroneMouseHandlerMixin {
    @Redirect(method = "turnPlayer", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/player/LocalPlayer;turn(DD)V"))
    private void gtolib$turnDroneCamera(LocalPlayer var1, double var2, double var4) {
        DroneClient.ㅤࣦࣵࣥ(var1, var2, var4);
    }
}
