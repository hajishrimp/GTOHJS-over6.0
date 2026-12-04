package com.gtolib.mixin.jade;

import com.gtolib.drone.DroneServer;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Vec3i;
import net.minecraft.server.level.ServerPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;
import snownee.jade.impl.BlockAccessorImpl;

@Mixin(BlockAccessorImpl.class)
public abstract class DroneJadeBlockAccessorMixin {
    @Redirect(
        method = "lambda$handleRequest$0",
        at = @At(value = "INVOKE", target = "Lnet/minecraft/core/BlockPos;distSqr(Lnet/minecraft/core/Vec3i;)D", remap = true),
        remap = false
    )
    private static double gtolib$droneDistance(BlockPos var0, Vec3i var1, @Local(argsOnly = true) ServerPlayer var2) {
        return DroneServer.ㅤࣦࣵࣥ(var2, var0);
    }

    @ModifyExpressionValue(method = "lambda$handleRequest$0", at = @At(value = "FIELD", target = "Lsnownee/jade/Jade;MAX_DISTANCE_SQR:I"), remap = false)
    private static int gtolib$droneReach(int var0, @Local(argsOnly = true) ServerPlayer var1) {
        return DroneServer.ㅤࣦࣵࣥ(var1, var0);
    }
}
