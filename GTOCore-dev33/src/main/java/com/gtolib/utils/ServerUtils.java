package com.gtolib.utils;

import com.gtolib.ㅤࣦ࣭ࣻ;
import earth.terrarium.adastra.common.utils.ModUtils;
import java.util.UUID;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.server.ServerLifecycleHooks;
import org.jetbrains.annotations.NotNull;

public final class ServerUtils {
    public static final String ㅤࣦࣵࣥ = "server_id";

    private ServerUtils() {
    }

    @NotNull
    public static MinecraftServer getServer() {
        return ServerLifecycleHooks.getCurrentServer();
    }

    @NotNull
    public static CompoundTag ㅤࣺ࣬ࣾ() {
        return ㅤࣦ࣭ࣻ.ㅤࣦࣵࣥ();
    }

    public static void ㅤ࣮࣭ࣺ() {
        ㅤࣦ࣭ࣻ.ㅤࣺ࣬ࣾ.setDirty();
    }

    public static UUID ㅤࣦࣨࣻ() {
        CompoundTag var0;
        if (!(var0 = ㅤࣺ࣬ࣾ()).contains("server_id")) {
            var0.putUUID("server_id", UUID.randomUUID());
            ㅤࣦ࣭ࣻ.ㅤࣺ࣬ࣾ.setDirty();
        }

        return var0.getUUID("server_id");
    }

    public static void ㅤࣦࣵࣥ(MinecraftServer var0, String var1) {
        var0.getCommands().performPrefixedCommand(var0.createCommandSourceStack().withSuppressedOutput(), var1);
    }

    public static void teleportToDimension(ServerLevel var0, Entity var1, Vec3 var2) {
        var1.moveTo(var2);
        ModUtils.teleportToDimension(var1, var0);
    }

    public static void teleportToDimension(MinecraftServer var0, Entity var1, ResourceKey<Level> var2, Vec3 var3) {
        ServerLevel var4;
        if ((var4 = var0.getLevel(var2)) != null) {
            teleportToDimension(var4, var1, var3);
        }
    }

    public static void markServerLangInitialized() {
        ㅤࣦ࣭ࣻ.ㅤࣺ࣬ࣾ.ㅤࣺ࣬ࣾ();
    }

    public static boolean isServerLangInitialized() {
        return ㅤࣦ࣭ࣻ.ㅤࣺ࣬ࣾ.ㅤࣦࣨࣻ();
    }
}
