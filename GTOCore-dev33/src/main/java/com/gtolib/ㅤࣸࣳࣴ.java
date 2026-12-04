package com.gtolib;

import com.lowdragmc.lowdraglib.utils.DummyWorld;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.FluidState;
import org.jetbrains.annotations.Nullable;

final class ㅤࣸࣳࣴ extends DummyWorld {
    final Long2ObjectOpenHashMap<BlockState> ㅤࣦࣵࣥ = new Long2ObjectOpenHashMap(4096);
    final Long2ObjectOpenHashMap<BlockEntity> ㅤࣺ࣬ࣾ = new Long2ObjectOpenHashMap(64);
    private final int ㅤ࣮࣭ࣺ;
    private final int ㅤࣦࣨࣻ;

    ㅤࣸࣳࣴ(Level var1) {
        super(var1);
        this.ㅤ࣮࣭ࣺ = var1.getHeight();
        this.ㅤࣦࣨࣻ = var1.getMinBuildHeight();
    }

    public BlockState getBlockState(BlockPos var1) {
        BlockState var2;
        return (var2 = (BlockState)this.ㅤࣦࣵࣥ.get(var1.asLong())) == null ? Blocks.AIR.defaultBlockState() : var2;
    }

    @Nullable
    public BlockEntity getBlockEntity(BlockPos var1) {
        return (BlockEntity)this.ㅤࣺ࣬ࣾ.get(var1.asLong());
    }

    @Nullable
    public BlockEntity getExistingBlockEntity(BlockPos var1) {
        return (BlockEntity)this.ㅤࣺ࣬ࣾ.get(var1.asLong());
    }

    public FluidState getFluidState(BlockPos var1) {
        return this.getBlockState(var1).getFluidState();
    }

    public int getMinBuildHeight() {
        return this.ㅤ࣮࣭ࣺ == 0 ? super.getMinBuildHeight() : this.ㅤࣦࣨࣻ;
    }

    public int getHeight() {
        return this.ㅤ࣮࣭ࣺ == 0 ? super.getHeight() : this.ㅤ࣮࣭ࣺ;
    }
}
