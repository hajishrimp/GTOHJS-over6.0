package com.gtolib.mixin.mc.client;

import com.gtolib.ㅤࣲࣩࣧ;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.minecraft.client.renderer.chunk.RenderChunkRegion;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(RenderChunkRegion.class)
public abstract class DroneRenderChunkRegionMixin {
    @ModifyReturnValue(method = "getBlockState", at = @At("RETURN"))
    private BlockState gtolib$inspectionTerrain(BlockState var1, BlockPos var2) {
        return ㅤࣲࣩࣧ.ㅤࣦࣵࣥ(var2.asLong()) ? Blocks.AIR.defaultBlockState() : var1;
    }
}
