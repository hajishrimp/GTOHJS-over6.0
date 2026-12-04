package com.gtolib.implant;

import com.gregtechceu.gtceu.api.blockentity.MetaMachineBlockEntity;
import com.gtolib.ㅤ࣯ࣶࣺ;
import com.gtolib.api.scope.GTOScopes;
import com.suried.gtoutils.schedule.Cadence;
import com.suried.gtoutils.schedule.Cell;
import com.suried.gtoutils.schedule.ScopeKey;
import com.suried.gtoutils.schedule.Signal;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult.Type;
import org.jetbrains.annotations.Nullable;

public final class RemoteTouch {
    public static final int RANGE = 32;
    private static final ScopeKey<Cell<BlockPos>> ㅤࣺ࣬ࣾ = ScopeKey.of("implant_remote_target");

    private RemoteTouch() {
    }

    static void ㅤࣦࣵࣥ() {
        GTOScopes.PLAYER.install("remote_touch", (var0, var1) -> {
            Cell var2 = Cell.of(null);
            var0.provide(ㅤࣺ࣬ࣾ, var2);
            var0.when(() -> Implants.ㅤࣦࣵࣥ(var1, Implants.REMOTE_TOUCH), var2x -> {
                var2x.repeat(Cadence.EVERY_TICK, () -> var2.set(ㅤࣦࣵࣥ(var1, (BlockPos)var2.peek())));
                var2x.onDispose(() -> var2.set(null));
            });
        });
    }

    @Nullable
    public static BlockPos ㅤࣦࣵࣥ(ServerPlayer var0) {
        Cell var1;
        return (var1 = (Cell)GTOScopes.PLAYER.lookup(var0, ㅤࣺ࣬ࣾ)) == null ? null : (BlockPos)var1.peek();
    }

    @Nullable
    public static Signal ㅤࣺ࣬ࣾ(ServerPlayer var0) {
        Cell var1;
        return (var1 = (Cell)GTOScopes.PLAYER.lookup(var0, ㅤࣺ࣬ࣾ)) == null ? null : var1.changed();
    }

    @Nullable
    private static BlockPos ㅤࣦࣵࣥ(ServerPlayer var0, @Nullable BlockPos var1) {
        BlockHitResult var2;
        if ((var2 = ㅤ࣯ࣶࣺ.ㅤࣦࣵࣥ(var0, 32.0)).getType() != Type.BLOCK || !(var0.level().getBlockEntity(var2.getBlockPos()) instanceof MetaMachineBlockEntity)) {
            return null;
        } else {
            return var2.getBlockPos().equals(var1) ? var1 : var2.getBlockPos().immutable();
        }
    }
}
