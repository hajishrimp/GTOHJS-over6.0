package com.gtolib;

import earth.terrarium.adastra.api.planets.Planet;
import it.unimi.dsi.fastutil.longs.LongSet;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.FullChunkStatus;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.level.chunk.LevelChunkSection;
import net.minecraft.world.level.levelgen.Heightmap.Types;
import net.minecraft.world.level.lighting.LightEngine;

public interface ㅤࣺ࣭࣪ {
    default LongSet gtolib$getPreventUpdate() {
        return null;
    }

    default Planet gtolib$getPlanet() {
        return null;
    }

    default boolean gtolib$isVoid() {
        return false;
    }

    static void ㅤࣦࣵࣥ(Level var0, BlockPos var1, boolean var2, boolean var3) {
        int var4 = var1.getY();
        if (!var0.isOutsideBuildHeight(var4)) {
            LevelChunk var5;
            LevelChunk var10000 = var5 = var0.getChunkAt(var1);
            LevelChunkSection var6;
            if (!(var6 = var10000.getSection(var10000.getSectionIndex(var4))).hasOnlyAir()) {
                if (!var2 && var5.getBlockState(var1).is(Blocks.BEDROCK)) {
                    return;
                }

                BlockState var11 = Blocks.AIR.defaultBlockState();
                int var7 = var1.getX() & 15;
                int var8 = var4 & 15;
                int var9 = var1.getZ() & 15;
                BlockState var13;
                if (!(var13 = var6.setBlockState(var7, var8, var9, var11)).isAir()) {
                    var5.getOrCreateHeightmapUnprimed(Types.MOTION_BLOCKING).update(var7, var4, var9, var11);
                    var5.getOrCreateHeightmapUnprimed(Types.MOTION_BLOCKING_NO_LEAVES).update(var7, var4, var9, var11);
                    var5.getOrCreateHeightmapUnprimed(Types.OCEAN_FLOOR).update(var7, var4, var9, var11);
                    var5.getOrCreateHeightmapUnprimed(Types.WORLD_SURFACE).update(var7, var4, var9, var11);
                    if (var3 && LightEngine.hasDifferentLightProperties(var0, var1, var13, var11)) {
                        var5.getSkyLightSources().update(var5, var7, var4, var9);
                        var0.getChunkSource().getLightEngine().checkBlock(var1);
                    }

                    if (var6.hasOnlyAir()) {
                        var0.getChunkSource().getLightEngine().updateSectionStatus(var1, true);
                    }

                    var13.onRemove(var0, var1, Blocks.AIR.defaultBlockState(), false);
                    if (var13.hasBlockEntity()) {
                        var0.removeBlockEntity(var1);
                    }

                    FullChunkStatus var12;
                    if ((var12 = var5.getFullStatus()) != null && var12.isOrAfter(FullChunkStatus.BLOCK_TICKING) && var0 instanceof ServerLevel) {
                        ServerLevel var10;
                        (var10 = (ServerLevel)var0).getChunkSource().blockChanged(var1);
                    }

                    var5.setUnsaved(true);
                }
            }
        }
    }
}
