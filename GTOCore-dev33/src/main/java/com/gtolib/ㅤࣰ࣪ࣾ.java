package com.gtolib;

import com.lowdragmc.lowdraglib.client.bakedpipeline.Quad;
import com.lowdragmc.lowdraglib.client.bakedpipeline.Submap;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.BlockAndTintGetter;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.client.model.BakedModelWrapper;
import net.minecraftforge.client.model.data.ModelData;
import net.minecraftforge.client.model.data.ModelProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class ㅤࣰ࣪ࣾ extends BakedModelWrapper<BakedModel> {
    private static final ModelProperty<BlockPos> ㅤࣺ࣬ࣾ = new ModelProperty();
    public static final ModelProperty<ModelData> ㅤࣦࣵࣥ = new ModelProperty();
    private final List<ㅤࣰ࣪ࣾ.ㅤࣩࣸࣻ> ㅤ࣮࣭ࣺ;

    public ㅤࣰ࣪ࣾ(BakedModel var1, List<ㅤࣰ࣪ࣾ.ㅤࣩࣸࣻ> var2) {
        super(var1);
        this.ㅤ࣮࣭ࣺ = var2;
    }

    @NotNull
    public ModelData getModelData(@NotNull BlockAndTintGetter var1, @NotNull BlockPos var2, @NotNull BlockState var3, @NotNull ModelData var4) {
        ModelData var5;
        return (var5 = this.originalModel.getModelData(var1, var2, var3, var4)).derive().with(ㅤࣺ࣬ࣾ, var2).with(ㅤࣦࣵࣥ, var5).build();
    }

    @NotNull
    public List<BakedQuad> getQuads(
        @Nullable BlockState var1, @Nullable Direction var2, @NotNull RandomSource var3, @NotNull ModelData var4, @Nullable RenderType var5
    ) {
        ModelData var6;
        if ((var6 = (ModelData)var4.get(ㅤࣦࣵࣥ)) == null) {
            var6 = ModelData.EMPTY;
        }

        if (this.ㅤ࣮࣭ࣺ.isEmpty()) {
            return this.originalModel.getQuads(var1, var2, var3, var6, var5);
        }

        List var12 = this.originalModel.getQuads(var1, var2, var3, var6, null);
        if (this.ㅤ࣮࣭ࣺ.isEmpty()) {
            return var12;
        }

        BlockPos var16;
        if ((var16 = (BlockPos)var4.get(ㅤࣺ࣬ࣾ)) == null) {
            var16 = BlockPos.ZERO;
        }

        ArrayList var18 = new ArrayList(this.ㅤ࣮࣭ࣺ.size());
        int var19 = 0;
        boolean var20 = false;

        for (ㅤࣰ࣪ࣾ.ㅤࣩࣸࣻ var8 : this.ㅤ࣮࣭ࣺ) {
            ArrayList var9 = new ArrayList();

            for (BakedQuad var11 : var12) {
                if (var8.ㅤࣦࣵࣥ(var11)) {
                    var9.add(var11);
                }
            }

            var18.add(var9);
            if (!var9.isEmpty()) {
                var19 += var9.size();
                var20 |= var8.replaceSource();
            }
        }

        if (var19 == 0) {
            return var12;
        }

        ArrayList var21 = new ArrayList(var12.size() + var19);
        if (var20) {
            for (BakedQuad var24 : var12) {
                if (!this.ㅤࣦࣵࣥ(var24)) {
                    var21.add(var24);
                }
            }
        } else {
            var21.addAll(var12);
        }

        int var23;
        int var25;
        if (var2 != null) {
            switch (var2) {
                case DOWN:
                case UP:
                    var23 = var16.getX();
                    var25 = var16.getZ();
                    break;
                case SOUTH:
                    var23 = var16.getX();
                    var25 = -var16.getY();
                    break;
                case NORTH:
                    var23 = -var16.getX();
                    var25 = -var16.getY();
                    break;
                case WEST:
                    var23 = var16.getZ();
                    var25 = -var16.getY();
                    break;
                case EAST:
                    var23 = -var16.getZ();
                    var25 = -var16.getY();
                    break;
                default:
                    throw new IllegalStateException("Unexpected value: " + var2);
            }
        } else {
            var23 = var16.getX();
            var25 = var16.getY();
        }

        for (int var26 = 0; var26 < this.ㅤ࣮࣭ࣺ.size(); var26++) {
            ㅤࣰ࣪ࣾ.ㅤࣩࣸࣻ var27 = this.ㅤ࣮࣭ࣺ.get(var26);
            List var13;
            if (!(var13 = (List)var18.get(var26)).isEmpty()) {
                Submap var15 = var27.ㅤࣦࣵࣥ(var23, var25);

                for (BakedQuad var17 : var13) {
                    var21.add(Quad.from(var17, var27.depthOffset()).transformUVs(var27.targetSprite(), var15).rebake());
                }
            }
        }

        return var21;
    }

    public List<BakedQuad> getQuads(@Nullable BlockState var1, @Nullable Direction var2, RandomSource var3) {
        return this.getQuads(var1, var2, var3, ModelData.EMPTY, null);
    }

    private boolean ㅤࣦࣵࣥ(BakedQuad var1) {
        Iterator var2 = this.ㅤ࣮࣭ࣺ.iterator();

        while (var2.hasNext()) {
            ㅤࣰ࣪ࣾ.ㅤࣩࣸࣻ var3;
            if ((var3 = (ㅤࣰ࣪ࣾ.ㅤࣩࣸࣻ)var2.next()).replaceSource() && var3.ㅤࣦࣵࣥ(var1)) {
                return true;
            }
        }

        return false;
    }

    static boolean ㅤࣦࣵࣥ(TextureAtlasSprite var0, TextureAtlasSprite var1) {
        return var0 == var1 || var0.atlasLocation().equals(var1.atlasLocation()) && var0.contents().name().equals(var1.contents().name());
    }

    public record ㅤࣩࣸࣻ(TextureAtlasSprite sourceSprite, TextureAtlasSprite targetSprite, @Nullable Integer tintIndex, int columns, int rows, boolean wrap, boolean replaceSource, float depthOffset) {
        public ㅤࣩࣸࣻ(TextureAtlasSprite sourceSprite, TextureAtlasSprite targetSprite, Integer tintIndex, int columns, int rows, boolean wrap, boolean replaceSource, float depthOffset) {
            this.sourceSprite = sourceSprite;
            this.targetSprite = targetSprite;
            this.tintIndex = tintIndex;
            this.columns = columns;
            this.rows = rows;
            this.wrap = wrap;
            this.replaceSource = replaceSource;
            this.depthOffset = depthOffset;
        }

        public boolean ㅤࣦࣵࣥ(BakedQuad var1) {
            return !ㅤࣰ࣪ࣾ.ㅤࣦࣵࣥ(var1.getSprite(), this.sourceSprite) ? false : this.tintIndex == null || var1.getTintIndex() == this.tintIndex;
        }

        public Submap ㅤࣦࣵࣥ(int var1, int var2) {
            int var3;
            if ((var3 = this.columns * this.rows) == 1) {
                return Submap.FULL_TEXTURE;
            }

            var1 = this.wrap ? Math.floorMod(var1, this.columns) : Mth.clamp(var1, 0, this.columns - 1);
            var2 = this.wrap ? Math.floorMod(var2, this.rows) : Mth.clamp(var2, 0, this.rows - 1);
            var1 %= this.columns;
            var2 %= this.rows;
            float var9 = 16.0F / this.columns;
            float var4 = 16.0F / this.rows;
            return new Submap(var9, var4, var1 * var9, var2 * var4);
        }
    }
}
