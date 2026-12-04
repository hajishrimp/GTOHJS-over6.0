package com.gtolib.mixin.jade;

import com.gtolib.drone.client.DroneClient;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import snownee.jade.overlay.RayTracing;

@Mixin(RayTracing.class)
public abstract class DroneJadeRayTracingMixin {
    @ModifyVariable(method = "rayTrace", at = @At("HEAD"), argsOnly = true, remap = false)
    private double gtolib$droneReach(double var1) {
        return DroneClient.ㅤࣺ࣬ࣾ() ? DroneClient.ㅤࣩ࣭ࣨ() : var1;
    }
}
