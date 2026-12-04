package com.gtolib.implant;

import appeng.api.stacks.AEItemKey;
import com.gtolib.ㅤ࣯ࣶࣺ;
import com.gtolib.api.scope.GTOScopes;
import com.suried.gtoutils.schedule.Cadence;
import com.suried.gtoutils.schedule.Cell;
import com.suried.gtoutils.schedule.ScopeKey;
import com.suried.gtoutils.schedule.Signal;
import java.util.function.Predicate;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult.Type;
import org.jetbrains.annotations.Nullable;

public final class StockSense {
    public static final int REACH = 6;
    private static final ScopeKey<Cell<AEItemKey>> ㅤࣺ࣬ࣾ = ScopeKey.of("implant_stock_target");
    private static final Predicate<Entity> ㅤ࣮࣭ࣺ = var0 -> var0 instanceof ItemEntity;

    private StockSense() {
    }

    static void ㅤࣦࣵࣥ() {
        GTOScopes.PLAYER.install("stock_sense", (var0, var1) -> {
            Cell var2 = Cell.of(null);
            var0.provide(ㅤࣺ࣬ࣾ, var2);
            var0.when(() -> Implants.ㅤࣦࣵࣥ(var1, Implants.STOCK_SENSE), var2x -> {
                var2x.repeat(Cadence.EVERY_TICK, () -> var2.set(ㅤ࣮࣭ࣺ(var1)));
                var2x.onDispose(() -> var2.set(null));
            });
        });
    }

    @Nullable
    public static AEItemKey ㅤࣦࣵࣥ(ServerPlayer var0) {
        Cell var1;
        return (var1 = (Cell)GTOScopes.PLAYER.lookup(var0, ㅤࣺ࣬ࣾ)) == null ? null : (AEItemKey)var1.peek();
    }

    @Nullable
    static Signal ㅤࣺ࣬ࣾ(ServerPlayer var0) {
        Cell var1;
        return (var1 = (Cell)GTOScopes.PLAYER.lookup(var0, ㅤࣺ࣬ࣾ)) == null ? null : var1.changed();
    }

    @Nullable
    private static AEItemKey ㅤ࣮࣭ࣺ(ServerPlayer var0) {
        EntityHitResult var1;
        Entity var2;
        if ((var1 = ㅤ࣯ࣶࣺ.ㅤࣦࣵࣥ(var0, 6.0, ㅤ࣮࣭ࣺ)) != null && (var2 = var1.getEntity()) instanceof ItemEntity) {
            ItemEntity var5;
            return AEItemKey.of((var5 = (ItemEntity)var2).getItem());
        }

        BlockHitResult var3;
        if ((var3 = ㅤ࣯ࣶࣺ.ㅤࣦࣵࣥ(var0, 6.0)).getType() != Type.BLOCK) {
            return null;
        }

        ItemStack var4;
        return (var4 = var0.level().getBlockState(var3.getBlockPos()).getCloneItemStack(var3, var0.level(), var3.getBlockPos(), var0)).isEmpty()
            ? null
            : AEItemKey.of(var4);
    }
}
