package com.gtolib.mixin.mc.entity;

import com.gtolib.drone.DroneServer;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.network.ServerGamePacketListenerImpl;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.AnvilMenu;
import net.minecraft.world.inventory.MerchantMenu;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ServerGamePacketListenerImpl.class)
public abstract class DronePlayerPacketMixin {
    @Shadow
    public ServerPlayer f_9743_;

    @WrapOperation(
        method = {"handleContainerClick", "handleSetBeaconPacket", "handlePlaceRecipe", "handleContainerButtonClick"},
        at = @At(value = "INVOKE", target = "Lnet/minecraft/world/inventory/AbstractContainerMenu;stillValid(Lnet/minecraft/world/entity/player/Player;)Z"),
        require = 4
    )
    private boolean gtolib$validateDroneMenu(AbstractContainerMenu var1, Player var2, Operation<Boolean> var3) {
        return DroneServer.ㅤࣦࣵࣥ((ServerPlayer)var2, var1, var3);
    }

    @WrapOperation(
        method = "handleRenameItem",
        at = @At(value = "INVOKE", target = "Lnet/minecraft/world/inventory/AnvilMenu;stillValid(Lnet/minecraft/world/entity/player/Player;)Z")
    )
    private boolean gtolib$validateDroneAnvil(AnvilMenu var1, Player var2, Operation<Boolean> var3) {
        return DroneServer.ㅤࣦࣵࣥ((ServerPlayer)var2, var1, var3);
    }

    @WrapOperation(
        method = "handleSelectTrade",
        at = @At(value = "INVOKE", target = "Lnet/minecraft/world/inventory/MerchantMenu;stillValid(Lnet/minecraft/world/entity/player/Player;)Z")
    )
    private boolean gtolib$validateDroneMerchant(MerchantMenu var1, Player var2, Operation<Boolean> var3) {
        return DroneServer.ㅤࣦࣵࣥ((ServerPlayer)var2, var1, var3);
    }

    @Inject(method = {"handlePlayerAction", "handleUseItemOn", "handleUseItem", "handleInteract"}, at = @At("HEAD"), cancellable = true)
    private void gtolib$blockDroneBodyActions(CallbackInfo var1) {
        if (this.f_9743_.server.isSameThread() && DroneServer.ㅤࣺ࣬ࣾ(this.f_9743_)) {
            var1.cancel();
        }
    }
}
