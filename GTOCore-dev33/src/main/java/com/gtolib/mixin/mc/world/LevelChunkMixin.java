package com.gtolib.mixin.mc.world;

import com.gtolib.ㅤࣲࣵࣼ;
import com.llamalad7.mixinextras.sugar.Local;
import java.util.Map;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Registry;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelHeightAccessor;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.entity.TickingBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.level.chunk.LevelChunkSection;
import net.minecraft.world.level.chunk.UpgradeData;
import net.minecraft.world.level.chunk.LevelChunk.RebindableTickingBlockEntityWrapper;
import net.minecraft.world.level.levelgen.blending.BlendingData;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(value = LevelChunk.class, priority = 0)
public abstract class LevelChunkMixin extends ChunkAccess {
    @Mutable
    @Shadow
    @Final
    private Map<BlockPos, RebindableTickingBlockEntityWrapper> f_156362_;
    @Shadow
    @Final
    private static TickingBlockEntity f_156361_;

    public LevelChunkMixin(
        ChunkPos var1,
        UpgradeData var2,
        LevelHeightAccessor var3,
        Registry<Biome> var4,
        long var5,
        @Nullable LevelChunkSection[] var7,
        @Nullable BlendingData var8
    ) {
        super(var1, var2, var3, var4, var5, var7, var8);
    }

    @Redirect(method = "getBlockEntityNbtForSaving", at = @At(value = "INVOKE", target = "Ljava/lang/Class;getName()Ljava/lang/String;", remap = false))
    public String getBlockEntityClass(Class<?> var1, @Local(name = "blockentity") BlockEntity var2) {
        return ㅤࣲࣵࣼ.ㅤࣦࣵࣥ(var1, var2);
    }

    @Redirect(
        method = "updateBlockEntityTicker",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/world/level/block/state/BlockState;getTicker(Lnet/minecraft/world/level/Level;Lnet/minecraft/world/level/block/entity/BlockEntityType;)Lnet/minecraft/world/level/block/entity/BlockEntityTicker;"
        )
    )
    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(BlockState var1, Level var2, BlockEntityType<T> var3, @Local(argsOnly = true) T var4) {
        return ㅤࣲࣵࣼ.ㅤࣦࣵࣥ(var1, var2, var3, (T)var4, this.getPos());
    }

    @Overwrite
    public void m_187957_() {
        ㅤࣲࣵࣼ.ㅤࣦࣵࣥ(this.blockEntities, this.f_156362_, f_156361_);
    }
}
