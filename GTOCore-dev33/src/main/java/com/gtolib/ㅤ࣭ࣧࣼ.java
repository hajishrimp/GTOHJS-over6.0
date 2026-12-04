package com.gtolib;

import com.gto.fastcollection.cache.primitive.ByteCache;
import com.gtolib.mixin.lowdraglib.CustomBakedModelAccessor;
import com.lowdragmc.lowdraglib.client.bakedpipeline.Quad;
import com.lowdragmc.lowdraglib.client.bakedpipeline.Submap;
import com.lowdragmc.lowdraglib.client.model.ModelFactory;
import com.lowdragmc.lowdraglib.client.model.custommodel.Connections;
import com.lowdragmc.lowdraglib.client.model.custommodel.CustomBakedModel;
import com.lowdragmc.lowdraglib.client.model.custommodel.LDLMetadataSection;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.BlockAndTintGetter;
import net.minecraft.world.level.block.state.BlockState;

public final class ㅤ࣭ࣧࣼ {
    private ㅤ࣭ࣧࣼ() {
    }

    public static List<BakedQuad> ㅤࣦࣵࣥ(
        List<BakedQuad> var0,
        BakedModel var1,
        ByteCache<List<BakedQuad>>[] var2,
        BlockAndTintGetter var3,
        BlockPos var4,
        BlockState var5,
        @Nullable Direction var6,
        RandomSource var7
    ) {
        Connections var10 = Connections.checkConnections(var3, var4, var5, var6);
        if (var6 == null) {
            if (var0.isEmpty()) {
                synchronized (var0) {
                    if (var0.isEmpty()) {
                        var0.addAll(CustomBakedModel.buildCustomQuads(var10, var1.getQuads(var5, null, var7), 0.0F));
                    }
                }
            }

            return var0;
        } else {
            int var11 = var6.ordinal();
            ByteCache var9;
            if ((var9 = var2[var11]) == null) {
                var9 = new ByteCache();
                var2[var11] = var9;
            }

            return (List<BakedQuad>)var9.getCache(
                (byte)var10.hashCode(), var5x -> CustomBakedModel.buildCustomQuads(var10, var1.getQuads(var5, var6, var7), 0.0F)
            );
        }
    }

    public static List<BakedQuad> ㅤࣦࣵࣥ(Connections var0, List<BakedQuad> var1, float var2) {
        LinkedList var3 = new LinkedList();
        Iterator var12 = var1.iterator();

        while (var12.hasNext()) {
            BakedQuad var4;
            LDLMetadataSection var5;
            TextureAtlasSprite var6;
            if ((
                    var6 = (var5 = LDLMetadataSection.getMetadata((var4 = (BakedQuad)var12.next()).getSprite())).connection == null
                        ? null
                        : ModelFactory.getBlockSprite(var5.connection)
                )
                == null) {
                var3.add(CustomBakedModelAccessor.makeQuad(var4, var5, var2).rebake());
            } else {
                int[] var7 = var0.getSubmapIndices();
                Quad[] var13;
                int var8 = (var13 = CustomBakedModelAccessor.makeQuad(var4, var5, var2).derotate().subdivide(4)).length;

                for (int var9 = 0; var9 < var8; var9++) {
                    Quad var10;
                    if ((var10 = var13[var9]) != null) {
                        int var11 = var10.getUvs().normalize().getQuadrant();
                        if ((var10 = var10.grow().transformUVs(var7[var11] > 15 ? var4.getSprite() : var6, Submap.uvs[var7[var11]])) != null) {
                            var3.add(var10.rebake());
                        }
                    }
                }
            }
        }

        return var3;
    }
}
