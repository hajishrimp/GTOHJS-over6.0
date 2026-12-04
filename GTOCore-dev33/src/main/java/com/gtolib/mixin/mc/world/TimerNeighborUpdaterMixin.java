package com.gtolib.mixin.mc.world;

import com.gtolib.redstone.TimerBlockStateLookup;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

public final class TimerNeighborUpdaterMixin {
    private TimerNeighborUpdaterMixin() {
    }

    @Mixin(targets = "net.minecraft.world.level.redstone.CollectingNeighborUpdater$MultiNeighborUpdate")
    public abstract static class Multi {
        @Shadow
        @Final
        private Block f_230693_;

        @WrapOperation(
            method = "runNext",
            at = @At(
                value = "INVOKE",
                target = "Lnet/minecraft/world/level/Level;getBlockState(Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;"
            )
        )
        private BlockState gtolib$readTimerNeighbor(Level var1, BlockPos var2, Operation<BlockState> var3) {
            return TimerBlockStateLookup.ㅤࣦࣵࣥ(var1, var2, this.f_230693_, var3);
        }
    }

    @Mixin(targets = "net.minecraft.world.level.redstone.CollectingNeighborUpdater$SimpleNeighborUpdate")
    public abstract static class Simple {
        @Shadow
        @Final
        private Block f_230726_;

        @WrapOperation(
            method = "runNext",
            at = @At(
                value = "INVOKE",
                target = "Lnet/minecraft/world/level/Level;getBlockState(Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;"
            )
        )
        private BlockState gtolib$readTimerNeighbor(Level var1, BlockPos var2, Operation<BlockState> var3) {
            return TimerBlockStateLookup.ㅤࣦࣵࣥ(var1, var2, this.f_230726_, var3);
        }
    }
}
