package com.gtolib.mixin.mc.client;

import com.gtolib.drone.client.DroneClient;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffects;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(LightTexture.class)
public abstract class DroneLightTextureMixin {
    @Redirect(
        method = "updateLightTexture",
        at = @At(value = "INVOKE", target = "Lnet/minecraft/client/player/LocalPlayer;hasEffect(Lnet/minecraft/world/effect/MobEffect;)Z")
    )
    private boolean gtolib$droneNightVision(LocalPlayer var1, MobEffect var2) {
        return DroneClient.ㅤࣺ࣬ࣾ() && var2 == MobEffects.NIGHT_VISION || var1.hasEffect(var2);
    }
}
