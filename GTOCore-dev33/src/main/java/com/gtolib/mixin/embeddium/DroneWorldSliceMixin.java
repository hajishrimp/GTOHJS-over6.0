package com.gtolib.mixin.embeddium;

import com.gtolib.ㅤࣲࣩࣧ;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;

@Pseudo
@Mixin(targets = "me.jellysquid.mods.sodium.client.world.WorldSlice", remap = false)
public abstract class DroneWorldSliceMixin {
    @ModifyReturnValue(method = "getBlockState(III)Lnet/minecraft/world/level/block/state/BlockState;", at = @At("RETURN"))
    private BlockState gtolib$inspectionTerrain(BlockState var1, int var2, int var3, int var4) {
        return ㅤࣲࣩࣧ.ㅤࣦࣵࣥ(BlockPos.asLong(var2, var3, var4)) ? Blocks.AIR.defaultBlockState() : var1;
    }
}
