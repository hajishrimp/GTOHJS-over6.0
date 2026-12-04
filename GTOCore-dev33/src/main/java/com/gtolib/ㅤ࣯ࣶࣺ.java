package com.gtolib;

import appeng.api.networking.IGrid;
import appeng.blockentity.networking.WirelessAccessPointBlockEntity;
import appeng.items.tools.powered.WirelessTerminalItem;
import java.util.Iterator;
import java.util.function.Predicate;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.ClipContext.Block;
import net.minecraft.world.level.ClipContext.Fluid;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;
import org.jetbrains.annotations.Nullable;

public final class ㅤ࣯ࣶࣺ {
    public static final Predicate<Entity> ㅤࣦࣵࣥ = var0 -> var0 instanceof LivingEntity && var0.isAlive() && !var0.isSpectator();

    private ㅤ࣯ࣶࣺ() {
    }

    public static BlockHitResult ㅤࣦࣵࣥ(Player var0, double var1) {
        return ㅤࣦࣵࣥ(var0, var0.getEyePosition(), var0.getLookAngle(), var1);
    }

    public static BlockHitResult ㅤࣦࣵࣥ(Player var0, double var1, float var3) {
        return ㅤࣦࣵࣥ(var0, var0.getEyePosition(var3), var0.getViewVector(var3), var1);
    }

    private static BlockHitResult ㅤࣦࣵࣥ(Player var0, Vec3 var1, Vec3 var2, double var3) {
        return var0.level().clip(new ClipContext(var1, var1.add(var2.scale(var3)), Block.OUTLINE, Fluid.NONE, var0));
    }

    @Nullable
    public static EntityHitResult ㅤࣦࣵࣥ(Player var0, double var1, Predicate<Entity> var3) {
        return ㅤࣦࣵࣥ(var0, var0.getEyePosition(), var0.getLookAngle(), var1, var3);
    }

    @Nullable
    public static EntityHitResult ㅤࣦࣵࣥ(Player var0, double var1, Predicate<Entity> var3, float var4) {
        return ㅤࣦࣵࣥ(var0, var0.getEyePosition(var4), var0.getViewVector(var4), var1, var3);
    }

    @Nullable
    private static EntityHitResult ㅤࣦࣵࣥ(Player var0, Vec3 var1, Vec3 var2, double var3, Predicate<Entity> var5) {
        BlockHitResult var6;
        double var7 = (var6 = ㅤࣦࣵࣥ(var0, var1, var2, var3)).getType() == Type.BLOCK ? var1.distanceToSqr(var6.getLocation()) : var3 * var3;
        var2 = var1.add(var2.scale(var3));
        return ProjectileUtil.getEntityHitResult(var0, var1, var2, new AABB(var1, var2).inflate(1.0), var5, var7);
    }

    public static Vec3 ㅤࣺ࣬ࣾ(Player var0, double var1) {
        BlockHitResult var3;
        return (var3 = ㅤࣦࣵࣥ(var0, var1)).getType() == Type.BLOCK ? var3.getLocation() : var0.getEyePosition().add(var0.getLookAngle().scale(var1));
    }

    public static Vec3 ㅤࣺ࣬ࣾ(Player var0, double var1, Predicate<Entity> var3) {
        return ㅤࣺ࣬ࣾ(var0, var0.getEyePosition(), var0.getLookAngle(), var1, var3);
    }

    public static Vec3 ㅤࣺ࣬ࣾ(Player var0, double var1, Predicate<Entity> var3, float var4) {
        return ㅤࣺ࣬ࣾ(var0, var0.getEyePosition(var4), var0.getViewVector(var4), var1, var3);
    }

    private static Vec3 ㅤࣺ࣬ࣾ(Player var0, Vec3 var1, Vec3 var2, double var3, Predicate<Entity> var5) {
        BlockHitResult var6;
        boolean var7 = (var6 = ㅤࣦࣵࣥ(var0, var1, var2, var3)).getType() == Type.BLOCK;
        var2 = var1.add(var2.scale(var3));
        EntityHitResult var8;
        if ((
                var8 = ProjectileUtil.getEntityHitResult(
                    var0, var1, var2, new AABB(var1, var2).inflate(1.0), var5, var7 ? var1.distanceToSqr(var6.getLocation()) : var3 * var3
                )
            )
            != null) {
            return var8.getLocation();
        } else {
            return var7 ? var6.getLocation() : var2;
        }
    }

    @Nullable
    public static IGrid ㅤࣦࣵࣥ(ServerPlayer var0) {
        Inventory var1 = var0.getInventory();
        int var2 = 0;

        for (int var3 = var1.getContainerSize(); var2 < var3; var2++) {
            ItemStack var4;
            Item var5;
            WirelessTerminalItem var6;
            IGrid var7;
            if (!(var4 = var1.getItem(var2)).isEmpty()
                && (var5 = var4.getItem()) instanceof WirelessTerminalItem
                && (var7 = (var6 = (WirelessTerminalItem)var5).getLinkedGrid(var4, var0.level(), null)) != null
                && ㅤࣦࣵࣥ(var7, var0)) {
                return var7;
            }
        }

        return null;
    }

    private static boolean ㅤࣦࣵࣥ(IGrid var0, ServerPlayer var1) {
        Iterator var5 = var0.getMachines(WirelessAccessPointBlockEntity.class).iterator();

        while (var5.hasNext()) {
            WirelessAccessPointBlockEntity var2;
            if ((var2 = (WirelessAccessPointBlockEntity)var5.next()).isActive() && var2.getLevel() == var1.level()) {
                double var3 = var2.getRange();
                if (var2.getBlockPos().distToCenterSqr(var1.position()) <= var3 * var3) {
                    return true;
                }
            }
        }

        return false;
    }
}
