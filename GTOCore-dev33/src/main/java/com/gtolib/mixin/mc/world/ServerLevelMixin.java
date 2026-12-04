package com.gtolib.mixin.mc.world;

import com.gtolib.ㅤࣺ࣭࣪;
import com.gtolib.redstone.TimerBlockStateLookup;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.entity.PersistentEntitySectionManager;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(value = ServerLevel.class, priority = 0)
public abstract class ServerLevelMixin implements ㅤࣺ࣭࣪ {
    @Shadow
    @Final
    public PersistentEntitySectionManager<Entity> f_143244_;

    @Overwrite
    public boolean m_201918_(BlockPos var1) {
        return this.gtolib$isVoid() ? false : this.f_143244_.canPositionTick(var1);
    }

    @Overwrite
    public boolean m_201916_(ChunkPos var1) {
        return this.gtolib$isVoid() ? false : this.f_143244_.canPositionTick(var1);
    }

    @WrapOperation(
        method = "updateNeighborsAtExceptFromFacing",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/server/level/ServerLevel;getBlockState(Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;"
        )
    )
    private BlockState gtolib$readTimerEventState(ServerLevel var1, BlockPos var2, Operation<BlockState> var3, BlockPos var4, Block var5, Direction var6) {
        return TimerBlockStateLookup.ㅤࣦࣵࣥ(var1, var2, var5, var3);
    }
}
