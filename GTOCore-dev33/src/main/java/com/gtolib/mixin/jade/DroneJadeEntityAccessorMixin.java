package com.gtolib.mixin.jade;

import com.gtolib.drone.DroneServer;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;
import snownee.jade.impl.EntityAccessorImpl;

@Mixin(EntityAccessorImpl.class)
public abstract class DroneJadeEntityAccessorMixin {
    @Redirect(
        method = "lambda$handleRequest$0",
        at = @At(value = "INVOKE", target = "Lnet/minecraft/server/level/ServerPlayer;distanceToSqr(Lnet/minecraft/world/entity/Entity;)D", remap = true),
        remap = false
    )
    private static double gtolib$droneDistance(ServerPlayer var0, Entity var1) {
        return DroneServer.ㅤࣦࣵࣥ(var0, var1);
    }

    @ModifyExpressionValue(method = "lambda$handleRequest$0", at = @At(value = "FIELD", target = "Lsnownee/jade/Jade;MAX_DISTANCE_SQR:I"), remap = false)
    private static int gtolib$droneReach(int var0, @Local(argsOnly = true) ServerPlayer var1) {
        return DroneServer.ㅤࣦࣵࣥ(var1, var0);
    }
}
