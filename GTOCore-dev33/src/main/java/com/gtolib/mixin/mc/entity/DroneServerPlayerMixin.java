package com.gtolib.mixin.mc.entity;

import com.gtolib.drone.DroneServer;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(ServerPlayer.class)
public abstract class DroneServerPlayerMixin {
    @WrapOperation(
        method = "tick",
        at = @At(value = "INVOKE", target = "Lnet/minecraft/world/inventory/AbstractContainerMenu;stillValid(Lnet/minecraft/world/entity/player/Player;)Z")
    )
    private boolean gtolib$validateDroneMenu(AbstractContainerMenu var1, Player var2, Operation<Boolean> var3) {
        return DroneServer.ㅤࣦࣵࣥ((ServerPlayer)var2, var1, var3);
    }
}
