package com.gtolib;

import com.google.gson.JsonParseException;
import it.unimi.dsi.fastutil.objects.Reference2ReferenceOpenHashMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import net.minecraft.client.renderer.block.model.BlockModel;
import net.minecraft.client.renderer.block.model.ItemOverrides;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.client.resources.model.Material;
import net.minecraft.client.resources.model.ModelBaker;
import net.minecraft.client.resources.model.ModelState;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.client.model.geometry.BlockGeometryBakingContext;
import net.minecraftforge.client.model.geometry.IGeometryBakingContext;
import net.minecraftforge.client.model.geometry.IUnbakedGeometry;
import net.minecraftforge.client.model.geometry.UnbakedGeometryHelper;

public final class ㅤࣸ࣪ࣸ implements IUnbakedGeometry<ㅤࣸ࣪ࣸ> {
    private final List<ㅤࣸ࣪ࣸ.ㅤࣩࣸࣻ> ㅤࣦࣵࣥ;

    public ㅤࣸ࣪ࣸ(List<ㅤࣸ࣪ࣸ.ㅤࣩࣸࣻ> var1) {
        this.ㅤࣦࣵࣥ = var1;
    }

    public BakedModel bake(
        IGeometryBakingContext var1, ModelBaker var2, Function<Material, TextureAtlasSprite> var3, ModelState var4, ItemOverrides var5, ResourceLocation var6
    ) {
        if (!(var1 instanceof BlockGeometryBakingContext var12)) {
            throw new IllegalStateException("gtocore:y_layered requires a block model baking context");
        } else {
            BlockModel var13;
            if ((var13 = var12.owner).parent == null) {
                throw new IllegalStateException("gtocore:y_layered requires a parent model to supply base geometry");
            }

            var4 = UnbakedGeometryHelper.composeRootTransformIntoModelState(var4, var1.getRootTransform());
            BlockModel var7;
            BakedModel var8 = (var7 = ㅤࣦࣵࣥ(var13, var1)).bake(var2, var7, var3, var4, var6, var1.isGui3d());
            ArrayList var9 = new ArrayList(this.ㅤࣦࣵࣥ.size());

            for (ㅤࣸ࣪ࣸ.ㅤࣩࣸࣻ var14 : this.ㅤࣦࣵࣥ) {
                var9.add(var14.ㅤࣦࣵࣥ(var13, var3));
            }

            return new ㅤࣰ࣪ࣾ(var8, List.copyOf(var9));
        }
    }

    private static BlockModel ㅤࣦࣵࣥ(BlockModel var0, IGeometryBakingContext var1) {
        BlockModel var2;
        (var2 = new BlockModel(
                var0.getParentLocation(),
                Collections.emptyList(),
                new HashMap(var0.textureMap),
                var0.hasAmbientOcclusion,
                var0.getGuiLight(),
                var0.getTransforms(),
                List.copyOf(var0.getOverrides())
            ))
            .parent = ㅤࣦࣵࣥ(var0.parent, new Reference2ReferenceOpenHashMap());
        var2.name = var0.name + "#gtocore_y_layered";
        if (var1.getRenderTypeHint() != null) {
            var2.customData.setRenderTypeHint(var1.getRenderTypeHint());
        }

        if (var1.getRenderTypeFastHint() != null) {
            var2.customData.setRenderTypeFastHint(var1.getRenderTypeFastHint());
        }

        var2.customData.setGui3d(var1.isGui3d());
        return var2;
    }

    private static BlockModel ㅤࣦࣵࣥ(BlockModel var0, Map<BlockModel, BlockModel> var1) {
        if (var0 == null) {
            return null;
        }

        BlockModel var2;
        if ((var2 = (BlockModel)var1.get(var0)) != null) {
            return var2;
        }

        (var2 = new BlockModel(
                var0.getParentLocation(),
                List.copyOf(var0.getElements()),
                new HashMap(var0.textureMap),
                var0.hasAmbientOcclusion,
                var0.getGuiLight(),
                var0.getTransforms(),
                List.copyOf(var0.getOverrides())
            ))
            .name = var0.name + "#gtocore_y_layered_clone";
        var1.put(var0, var2);
        var2.parent = ㅤࣦࣵࣥ(var0.parent, var1);
        return var2;
    }

    static final class ㅤࣩࣸࣻ {
        private final String ㅤࣦࣵࣥ;
        private final String ㅤࣺ࣬ࣾ;
        private final Integer ㅤ࣮࣭ࣺ;
        private final int ㅤࣦࣨࣻ;
        private final int ㅤ࣯ࣴ࣪;
        private final boolean ㅤࣱࣳࣥ;
        private final boolean ㅤࣥࣼࣷ;
        private final float ㅤࣹࣳࣷ;

        public ㅤࣩࣸࣻ(String var1, String var2, Integer var3, int var4, int var5, boolean var6, boolean var7, float var8) {
            this.ㅤࣦࣵࣥ = var1;
            this.ㅤࣺ࣬ࣾ = var2;
            this.ㅤ࣮࣭ࣺ = var3;
            this.ㅤࣦࣨࣻ = var4;
            this.ㅤ࣯ࣴ࣪ = var5;
            this.ㅤࣱࣳࣥ = var6;
            this.ㅤࣥࣼࣷ = var7;
            this.ㅤࣹࣳࣷ = var8;
        }

        ㅤࣰ࣪ࣾ.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(BlockModel var1, Function<Material, TextureAtlasSprite> var2) {
            return new ㅤࣰ࣪ࣾ.ㅤࣩࣸࣻ(ㅤࣦࣵࣥ(var1, var2, this.ㅤࣦࣵࣥ), ㅤࣦࣵࣥ(var1, var2, this.ㅤࣺ࣬ࣾ), this.ㅤ࣮࣭ࣺ, this.ㅤࣦࣨࣻ, this.ㅤ࣯ࣴ࣪, this.ㅤࣱࣳࣥ, this.ㅤࣥࣼࣷ, this.ㅤࣹࣳࣷ);
        }

        private static TextureAtlasSprite ㅤࣦࣵࣥ(BlockModel var0, Function<Material, TextureAtlasSprite> var1, String var2) {
            if (ㅤࣦࣵࣥ(var2)) {
                String var4 = var2.startsWith("#") ? var2.substring(1) : var2;
                return (TextureAtlasSprite)var1.apply(var0.getMaterial(var4));
            } else {
                ResourceLocation var3;
                if ((var3 = ResourceLocation.tryParse(var2)) == null) {
                    throw new JsonParseException("Invalid texture reference for gtocore:y_layered: " + var2);
                } else {
                    return (TextureAtlasSprite)var1.apply(new Material(TextureAtlas.LOCATION_BLOCKS, var3));
                }
            }
        }

        private static boolean ㅤࣦࣵࣥ(String var0) {
            return var0.startsWith("#") || !var0.contains(":") && !var0.contains("/");
        }
    }
}
