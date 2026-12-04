package com.gtolib;

import com.gregtechceu.gtceu.api.machine.MetaMachine;
import com.gtolib.api.beam.IBeamOperator;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

public final class ㅤࣰ࣯ࣼ implements ㅤࣺࣽ࣪ {
    private final Level ㅤࣦࣵࣥ;
    private final LongOpenHashSet ㅤࣺ࣬ࣾ;

    public ㅤࣰ࣯ࣼ(Level var1, LongOpenHashSet var2) {
        this.ㅤࣦࣵࣥ = var1;
        this.ㅤࣺ࣬ࣾ = var2;
    }

    @Override
    public int ㅤࣦࣵࣥ() {
        return this.ㅤࣦࣵࣥ.getMinBuildHeight();
    }

    @Override
    public int ㅤࣺ࣬ࣾ() {
        return this.ㅤࣦࣵࣥ.getMaxBuildHeight();
    }

    @Override
    public boolean ㅤࣦࣵࣥ(BlockPos var1) {
        return !this.ㅤࣺ࣬ࣾ.contains(ChunkPos.asLong(var1)) && this.ㅤࣦࣵࣥ.isLoaded(var1);
    }

    @Nullable
    @Override
    public IBeamOperator ㅤࣺ࣬ࣾ(BlockPos var1) {
        MetaMachine var2;
        IBeamOperator var3;
        return (var2 = MetaMachine.getMachine(this.ㅤࣦࣵࣥ, var1)) instanceof IBeamOperator ? (var3 = (IBeamOperator)var2) : null;
    }

    @Override
    public boolean ㅤ࣮࣭ࣺ(BlockPos var1) {
        return this.ㅤࣦࣵࣥ.getBlockState(var1).isSolidRender(this.ㅤࣦࣵࣥ, var1);
    }
}
