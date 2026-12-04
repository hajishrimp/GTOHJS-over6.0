package com.gtolib.mixin.mc.world;

import com.gtolib.drone.DroneServer;
import net.minecraft.core.SectionPos;
import net.minecraft.server.level.ChunkMap;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.entity.EntityAccess;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(value = ChunkMap.class, priority = 1100)
public abstract class DroneChunkMapMixin {
    @Redirect(
        method = {"updatePlayerStatus", "updatePlayerPos", "move"},
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/core/SectionPos;of(Lnet/minecraft/world/level/entity/EntityAccess;)Lnet/minecraft/core/SectionPos;"
        )
    )
    private SectionPos gtolib$droneSection(EntityAccess var1) {
        return DroneServer.ㅤࣦࣵࣥ(var1);
    }

    @Redirect(method = {"updatePlayerStatus", "move"}, at = @At(value = "INVOKE", target = "Lnet/minecraft/server/level/ServerPlayer;getBlockX()I"))
    private int gtolib$droneX(ServerPlayer var1) {
        return DroneServer.ㅤࣺ࣬ࣾ(var1);
    }

    @Redirect(method = {"updatePlayerStatus", "move"}, at = @At(value = "INVOKE", target = "Lnet/minecraft/server/level/ServerPlayer;getBlockZ()I"))
    private int gtolib$droneZ(ServerPlayer var1) {
        return DroneServer.ㅤ࣮࣭ࣺ(var1);
    }
}
