package com.gtolib.monitor.client;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonObject;
import com.gtolib.GTOCore;
import com.gtolib.ㅤ࣭ࣧ࣫;
import com.gtolib.ㅤࣰࣩࣧ;
import com.gtolib.ㅤ࣯ࣺࣴ;
import com.gtolib.ㅤ࣯࣮ࣽ;
import com.gtolib.ㅤࣣࣸࣴ;
import com.gtolib.ㅤࣹࣩࣴ;
import com.gtolib.monitor.MonitorPanelType;
import com.gtolib.monitor.MonitorPanelTypes;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import it.unimi.dsi.fastutil.objects.ObjectListIterator;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.block.model.BlockElementFace;
import net.minecraft.client.renderer.block.model.BlockFaceUV;
import net.minecraft.client.renderer.block.model.FaceBakery;
import net.minecraft.client.renderer.block.model.ItemOverrides;
import net.minecraft.client.renderer.block.model.ItemTransforms;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.client.resources.model.BlockModelRotation;
import net.minecraft.client.resources.model.Material;
import net.minecraft.client.resources.model.ModelBaker;
import net.minecraft.client.resources.model.ModelState;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Direction.AxisDirection;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.BlockAndTintGetter;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.client.ChunkRenderTypeSet;
import net.minecraftforge.client.model.IDynamicBakedModel;
import net.minecraftforge.client.model.IQuadTransformer;
import net.minecraftforge.client.model.QuadTransformers;
import net.minecraftforge.client.model.data.ModelData;
import net.minecraftforge.client.model.data.ModelProperty;
import net.minecraftforge.client.model.geometry.IGeometryBakingContext;
import net.minecraftforge.client.model.geometry.IGeometryLoader;
import net.minecraftforge.client.model.geometry.IUnbakedGeometry;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3f;

@OnlyIn(Dist.CLIENT)
public final class MonitorBusModel {
    public static final MonitorBusModel.ㅤࣺࣾࣴ LOADER = new MonitorBusModel.ㅤࣺࣾࣴ();
    static final float ㅤࣺ࣬ࣾ = 0.3F;
    static final ModelProperty<MonitorBusModel.ㅤ࣮ࣤ࣪> ㅤ࣮࣭ࣺ = new ModelProperty();
    static final ResourceLocation ㅤࣦࣨࣻ = GTOCore.id("block/monitor/bus");
    static final ResourceLocation ㅤ࣯ࣴ࣪ = GTOCore.id("block/monitor/cable_fiber");
    static final ResourceLocation ㅤࣱࣳࣥ = GTOCore.id("block/monitor/cable_sheath");
    static final ResourceLocation ㅤࣥࣼࣷ = GTOCore.id("block/monitor/cable_node");
    static final ResourceLocation ㅤࣹࣳࣷ = GTOCore.id("block/monitor/panel");
    static final ResourceLocation ㅤࣲ࣯ࣣ = GTOCore.id("block/monitor/screen");
    static final ResourceLocation ㅤࣲࣦࣻ = GTOCore.id("block/monitor/frame");
    static final FaceBakery ㅤ࣭ࣤࣳ = new FaceBakery();
    static final Direction[] ㅤࣰࣥࣳ = Direction.values();
    private static final int ㅤ࣭ࣩࣶ = -1;
    private static final float ㅤࣹࣦ࣪ = 1.0F;
    private static final float ㅤࣲࣶࣥ = 2.0F;
    private static final float ㅤࣩࣴࣻ = 0.2F;
    private static final float ㅤ࣮ࣽࣨ = 0.001F;
    private static final float ㅤࣹ࣪ࣵ = 0.01F;
    private static final int ㅤ࣫ࣼࣴ = -2;
    private static final int ㅤࣱࣾࣧ = -1;
    private static final int ㅤࣰࣶࣷ = 0;
    private static final int ㅤࣩ࣭ࣨ = 1;
    private static final int ㅤ࣬ࣾࣨ = 2;
    private static final int ㅤࣲ࣮ࣤ = 3;

    private MonitorBusModel() {
    }

    record ㅤ࣮ࣤ࣪(int cable, int arms, MonitorClient.ㅤࣩࣸࣻ parts) {
        ㅤ࣮ࣤ࣪(int cable, int arms, MonitorClient.ㅤࣩࣸࣻ parts) {
            this.cable = cable;
            this.arms = arms;
            this.parts = parts;
        }
    }

    public static final class ㅤࣩࣶࣤ implements IUnbakedGeometry<MonitorBusModel.ㅤࣩࣶࣤ> {
        public BakedModel bake(
            IGeometryBakingContext var1,
            ModelBaker var2,
            Function<Material, TextureAtlasSprite> var3,
            ModelState var4,
            ItemOverrides var5,
            ResourceLocation var6
        ) {
            Function var8 = var1x -> (TextureAtlasSprite)var3.apply(new Material(TextureAtlas.LOCATION_BLOCKS, var1x));
            ObjectArrayList var9;
            TextureAtlasSprite[] var10 = new TextureAtlasSprite[(var9 = MonitorPanelTypes.ㅤࣦࣵࣥ()).size()];
            TextureAtlasSprite[] var11 = new TextureAtlasSprite[var9.size()];

            for (int var12 = 0; var12 < var10.length; var12++) {
                String var7 = ((MonitorPanelType)var9.get(var12)).id();
                var10[var12] = (TextureAtlasSprite)var8.apply(GTOCore.id("block/monitor/data_" + var7));
                var11[var12] = (TextureAtlasSprite)var8.apply(GTOCore.id("block/monitor/data_" + var7 + "_glow"));
            }

            return new MonitorBusModel.ㅤࣩࣸࣻ(
                (TextureAtlasSprite)var8.apply(MonitorBusModel.ㅤ࣯ࣴ࣪),
                (TextureAtlasSprite)var8.apply(MonitorBusModel.ㅤࣱࣳࣥ),
                (TextureAtlasSprite)var8.apply(MonitorBusModel.ㅤࣥࣼࣷ),
                (TextureAtlasSprite)var8.apply(MonitorBusModel.ㅤࣹࣳࣷ),
                (TextureAtlasSprite)var8.apply(MonitorBusModel.ㅤࣲ࣯ࣣ),
                (TextureAtlasSprite)var8.apply(MonitorBusModel.ㅤࣲࣦࣻ),
                var10,
                var11,
                var1.getTransforms()
            );
        }
    }

    record ㅤࣩࣻࣤ(List<BakedQuad> body, List<BakedQuad> glass, List<BakedQuad> all) {
        ㅤࣩࣻࣤ(List<BakedQuad> body, List<BakedQuad> glass, List<BakedQuad> all) {
            this.body = body;
            this.glass = glass;
            this.all = all;
        }
    }

    static final class ㅤ࣯ࣩࣥ {
        final float[] ㅤࣦࣵࣥ;
        final float[] ㅤࣺ࣬ࣾ;
        final TextureAtlasSprite[] ㅤ࣮࣭ࣺ = new TextureAtlasSprite[6];
        final int[] ㅤࣦࣨࣻ = new int[6];
        final int ㅤ࣯ࣴ࣪;
        final boolean ㅤࣱࣳࣥ;
        int ㅤࣥࣼࣷ;
        int ㅤࣹࣳࣷ = -2;
        @Nullable
        TextureAtlasSprite ㅤࣲ࣯ࣣ;
        int ㅤࣲࣦࣻ = -1;

        ㅤ࣯ࣩࣥ(float[] var1, float[] var2, int var3, boolean var4) {
            this.ㅤࣦࣵࣥ = var1;
            this.ㅤࣺ࣬ࣾ = var2;
            this.ㅤ࣯ࣴ࣪ = var3;
            this.ㅤࣱࣳࣥ = var4;
        }

        MonitorBusModel.ㅤ࣯ࣩࣥ ㅤࣦࣵࣥ(TextureAtlasSprite var1, int var2) {
            for (int var3 = 0; var3 < 6; var3++) {
                this.ㅤ࣮࣭ࣺ[var3] = var1;
                this.ㅤࣦࣨࣻ[var3] = var2;
            }

            return this;
        }

        MonitorBusModel.ㅤ࣯ࣩࣥ ㅤࣦࣵࣥ(Direction var1, TextureAtlasSprite var2, int var3) {
            this.ㅤ࣮࣭ࣺ[var1.get3DDataValue()] = var2;
            this.ㅤࣦࣨࣻ[var1.get3DDataValue()] = var3;
            return this;
        }
    }

    static final class ㅤࣩࣸࣻ implements IDynamicBakedModel {
        private static final ChunkRenderTypeSet ㅤࣦࣵࣥ = ChunkRenderTypeSet.of(new RenderType[]{RenderType.cutoutMipped()});
        private static final ChunkRenderTypeSet ㅤࣺ࣬ࣾ = ChunkRenderTypeSet.of(new RenderType[]{RenderType.cutoutMipped(), RenderType.translucent()});
        private static final IQuadTransformer ㅤ࣮࣭ࣺ = QuadTransformers.settingMaxEmissivity();
        private final TextureAtlasSprite ㅤࣦࣨࣻ;
        private final TextureAtlasSprite ㅤ࣯ࣴ࣪;
        private final TextureAtlasSprite ㅤࣱࣳࣥ;
        private final TextureAtlasSprite ㅤࣥࣼࣷ;
        private final TextureAtlasSprite ㅤࣹࣳࣷ;
        private final TextureAtlasSprite ㅤࣲ࣯ࣣ;
        private final TextureAtlasSprite[] ㅤࣲࣦࣻ;
        private final TextureAtlasSprite[] ㅤ࣭ࣤࣳ;
        private final ItemTransforms ㅤࣰࣥࣳ;
        private final ConcurrentHashMap<MonitorBusModel.ㅤ࣮ࣤ࣪, MonitorBusModel.ㅤࣩࣻࣤ> ㅤ࣭ࣩࣶ = new ConcurrentHashMap<>();

        ㅤࣩࣸࣻ(
            TextureAtlasSprite var1,
            TextureAtlasSprite var2,
            TextureAtlasSprite var3,
            TextureAtlasSprite var4,
            TextureAtlasSprite var5,
            TextureAtlasSprite var6,
            TextureAtlasSprite[] var7,
            TextureAtlasSprite[] var8,
            ItemTransforms var9
        ) {
            this.ㅤࣦࣨࣻ = var1;
            this.ㅤ࣯ࣴ࣪ = var2;
            this.ㅤࣱࣳࣥ = var3;
            this.ㅤࣥࣼࣷ = var4;
            this.ㅤࣹࣳࣷ = var5;
            this.ㅤࣲ࣯ࣣ = var6;
            this.ㅤࣲࣦࣻ = var7;
            this.ㅤ࣭ࣤࣳ = var8;
            this.ㅤࣰࣥࣳ = var9;
        }

        @NotNull
        public ModelData getModelData(@NotNull BlockAndTintGetter var1, @NotNull BlockPos var2, @NotNull BlockState var3, @NotNull ModelData var4) {
            MonitorClient.ㅤࣩࣸࣻ var5;
            if ((var5 = (MonitorClient.ㅤࣩࣸࣻ)var4.get(MonitorClient.ㅤࣦࣵࣥ)) == null) {
                var5 = MonitorClient.ㅤࣩࣸࣻ.ㅤࣦࣵࣥ;
            }

            ㅤ࣭ࣧ࣫ var6;
            BlockEntity var7;
            ㅤ࣯࣮ࣽ[] var8 = (var7 = var1.getBlockEntity(var2)) instanceof ㅤ࣭ࣧ࣫ ? (var6 = (ㅤ࣭ࣧ࣫)var7).ㅤࣦࣵࣥ() : null;
            int var9 = var3.getBlock() instanceof ㅤ࣯ࣺࣴ ? ㅤࣣࣸࣴ.ㅤࣦࣵࣥ(var1, var2, var3, var8) : 0;
            int var10 = var3.getBlock() instanceof ㅤ࣯ࣺࣴ ? (Integer)var3.getValue(ㅤ࣯ࣺࣴ.ㅤࣦࣵࣥ) : 0;
            return var4.derive().with(MonitorBusModel.ㅤ࣮࣭ࣺ, new MonitorBusModel.ㅤ࣮ࣤ࣪(var10, var9, var5)).build();
        }

        @NotNull
        public List<BakedQuad> getQuads(
            @Nullable BlockState var1, @Nullable Direction var2, @NotNull RandomSource var3, @NotNull ModelData var4, @Nullable RenderType var5
        ) {
            if (var2 != null) {
                return Collections.emptyList();
            } else {
                MonitorBusModel.ㅤࣩࣻࣤ var6 = this.ㅤࣦࣵࣥ(var1, var4);
                if (var5 == null) {
                    return var6.all;
                } else if (var5 == RenderType.translucent()) {
                    return var6.glass;
                } else {
                    return var5 == RenderType.cutoutMipped() ? var6.body : Collections.emptyList();
                }
            }
        }

        private MonitorBusModel.ㅤࣩࣻࣤ ㅤࣦࣵࣥ(@Nullable BlockState var1, ModelData var2) {
            MonitorBusModel.ㅤ࣮ࣤ࣪ var5;
            if ((var5 = (MonitorBusModel.ㅤ࣮ࣤ࣪)var2.get(MonitorBusModel.ㅤ࣮࣭ࣺ)) == null) {
                var5 = new MonitorBusModel.ㅤ࣮ࣤ࣪(var1 != null && var1.hasProperty(ㅤ࣯ࣺࣴ.ㅤࣦࣵࣥ) ? (Integer)var1.getValue(ㅤ࣯ࣺࣴ.ㅤࣦࣵࣥ) : 1, 0, MonitorClient.ㅤࣩࣸࣻ.ㅤࣦࣵࣥ);
            }

            MonitorBusModel.ㅤࣩࣻࣤ var3;
            if ((var3 = this.ㅤ࣭ࣩࣶ.get(var5)) != null) {
                return var3;
            }

            if (this.ㅤ࣭ࣩࣶ.size() > 4096) {
                this.ㅤ࣭ࣩࣶ.clear();
            }

            MonitorBusModel.ㅤࣩࣻࣤ var4 = this.ㅤࣦࣵࣥ(var5);
            this.ㅤ࣭ࣩࣶ.put(var5, var4);
            return var4;
        }

        private MonitorBusModel.ㅤࣩࣻࣤ ㅤࣦࣵࣥ(MonitorBusModel.ㅤ࣮ࣤ࣪ var1) {
            ObjectArrayList var2 = new ObjectArrayList();
            MonitorClient.ㅤࣩࣸࣻ var3 = var1.parts;
            if (var1.cable > 0) {
                this.ㅤࣦࣵࣥ(var2, var1);
            }

            Direction[] var9 = MonitorBusModel.ㅤࣰࣥࣳ;
            int var4 = MonitorBusModel.ㅤࣰࣥࣳ.length;

            for (int var5 = 0; var5 < var4; var5++) {
                Direction var6;
                int var7 = (var6 = var9[var5]).get3DDataValue();
                byte var8;
                if ((var8 = var3.kinds()[var7]) == 1) {
                    this.ㅤࣦࣵࣥ(var2, var6, var3.colors()[var7], var3.spins()[var7], var3.borders()[var7]);
                } else if (var8 == 2) {
                    this.ㅤࣦࣵࣥ(var2, var6, var3.colors()[var7], var3.types()[var7]);
                }
            }

            ObjectArrayList var10 = new ObjectArrayList();
            ObjectArrayList var11 = new ObjectArrayList();
            ObjectArrayList var12 = new ObjectArrayList();

            for (int var13 = 0; var13 < var2.size(); var13++) {
                ㅤࣦࣵࣥ(var2, var13, var12, var10, var11);
            }

            ObjectArrayList var14;
            (var14 = new ObjectArrayList(var10.size() + var11.size())).addAll(var10);
            var14.addAll(var11);
            return new MonitorBusModel.ㅤࣩࣻࣤ(List.copyOf(var10), List.copyOf(var11), List.copyOf(var14));
        }

        private void ㅤࣦࣵࣥ(ObjectArrayList<MonitorBusModel.ㅤ࣯ࣩࣥ> var1, MonitorBusModel.ㅤ࣮ࣤ࣪ var2) {
            int var3 = ㅤࣦࣵࣥ(ㅤ࣯ࣺࣴ.ㅤࣺ࣬ࣾ(var2.cable));
            int var4;
            int var5 = (var4 = ㅤࣦࣵࣥ(var2.arms)) >= 0 ? var4 : -1;
            MonitorBusModel.ㅤ࣯ࣩࣥ var6;
            (var6 = new MonitorBusModel.ㅤ࣯ࣩࣥ(new float[]{7.0F, 7.0F, 7.0F}, new float[]{9.0F, 9.0F, 9.0F}, 0, false).ㅤࣦࣵࣥ(this.ㅤࣦࣨࣻ, var3)).ㅤࣹࣳࣷ = var5;
            var1.add(var6);
            MonitorBusModel.ㅤ࣯ࣩࣥ var9;
            (var9 = new MonitorBusModel.ㅤ࣯ࣩࣥ(new float[]{6.0F, 6.0F, 6.0F}, new float[]{10.0F, 10.0F, 10.0F}, 0, true)
                    .ㅤࣦࣵࣥ(var4 >= 0 ? this.ㅤ࣯ࣴ࣪ : this.ㅤࣱࣳࣥ, -1))
                .ㅤࣹࣳࣷ = var5;
            var1.add(var9);
            Direction[] var10 = MonitorBusModel.ㅤࣰࣥࣳ;
            var5 = MonitorBusModel.ㅤࣰࣥࣳ.length;

            for (int var12 = 0; var12 < var5; var12++) {
                Direction var7;
                int var8 = (var7 = var10[var12]).get3DDataValue();
                if ((var2.arms >> var8 & 1) != 0) {
                    float var13 = var2.parts.kinds()[var8] != 0 ? 14.0F : 16.0F;
                    var1.add(ㅤࣦࣵࣥ(var7, 7.0F, 9.0F, var13, this.ㅤࣦࣨࣻ, var3, false));
                    var1.add(ㅤࣦࣵࣥ(var7, 6.0F, 10.0F, var13, this.ㅤ࣯ࣴ࣪, -1, true));
                }
            }
        }

        private static MonitorBusModel.ㅤ࣯ࣩࣥ ㅤࣦࣵࣥ(Direction var0, float var1, float var2, float var3, TextureAtlasSprite var4, int var5, boolean var6) {
            float[] var7 = new float[]{var1, var1, var1};
            float[] var8 = new float[]{var2, var2, var2};
            int var9 = ㅤࣺ࣬ࣾ(var0);
            if (ㅤࣦࣵࣥ(var0)) {
                var7[var9] = var2;
                var8[var9] = var3;
            } else {
                var7[var9] = 16.0F - var3;
                var8[var9] = var1;
            }

            MonitorBusModel.ㅤ࣯ࣩࣥ var10;
            (var10 = new MonitorBusModel.ㅤ࣯ࣩࣥ(var7, var8, 0, var6).ㅤࣦࣵࣥ(var4, var5)).ㅤࣹࣳࣷ = var9;
            if (var3 >= 16.0F) {
                var10.ㅤࣥࣼࣷ = 1 << var0.get3DDataValue();
            }

            return var10;
        }

        private static int ㅤࣦࣵࣥ(int var0) {
            Direction[] var1 = MonitorBusModel.ㅤࣰࣥࣳ;
            int var2 = MonitorBusModel.ㅤࣰࣥࣳ.length;

            for (int var3 = 0; var3 < var2; var3++) {
                Direction var4;
                if (ㅤࣦࣵࣥ(var4 = var1[var3]) && var0 == (1 << var4.get3DDataValue() | 1 << var4.getOpposite().get3DDataValue())) {
                    return ㅤࣺ࣬ࣾ(var4);
                }
            }

            return -1;
        }

        private void ㅤࣦࣵࣥ(ObjectArrayList<MonitorBusModel.ㅤ࣯ࣩࣥ> var1, Direction var2, byte var3, byte var4, byte var5) {
            ㅤࣰࣩࣧ var10 = ㅤࣰࣩࣧ.ㅤࣦࣵࣥ(var2, var4);
            int var6 = 0;
            if ((var5 & 1) != 0) {
                var6 |= 1 << var10.ㅤࣦࣨࣻ().get3DDataValue();
            }

            if ((var5 & 2) != 0) {
                var6 |= 1 << var10.ㅤ࣮࣭ࣺ().get3DDataValue();
            }

            if ((var5 & 4) != 0) {
                var6 |= 1 << var10.ㅤࣦࣵࣥ().get3DDataValue();
            }

            if ((var5 & 8) != 0) {
                var6 |= 1 << var10.ㅤࣺ࣬ࣾ().get3DDataValue();
            }

            var3 = ㅤࣺ࣬ࣾ((byte)var3);
            MonitorBusModel.ㅤ࣯ࣩࣥ var11;
            (var11 = this.ㅤࣦࣵࣥ(var2, 0.0F, 16.0F, this.ㅤࣹࣳࣷ, var3)).ㅤࣥࣼࣷ = 63 & ~(1 << var2.get3DDataValue() | 1 << var2.getOpposite().get3DDataValue() | var6);
            var1.add(var11);
            Direction[] var12 = MonitorBusModel.ㅤࣰࣥࣳ;
            var5 = MonitorBusModel.ㅤࣰࣥࣳ.length;

            for (int var7 = 0; var7 < var5; var7++) {
                Direction var8 = var12[var7];
                if ((var6 >> var8.get3DDataValue() & 1) != 0) {
                    var1.add(this.ㅤࣦࣵࣥ(var2, var8, 0.0F, 16.0F, var3));
                }
            }

            var1.add(ㅤࣦࣵࣥ(var2, 4.0F, 12.0F, 1.0F, 2.0F, 3).ㅤࣦࣵࣥ(this.ㅤࣥࣼࣷ, -1));
        }

        private void ㅤࣦࣵࣥ(ObjectArrayList<MonitorBusModel.ㅤ࣯ࣩࣥ> var1, Direction var2, byte var3, byte var4) {
            var4 = var4 >= 0 && var4 < this.ㅤࣲࣦࣻ.length ? var4 : 0;
            var3 = ㅤࣺ࣬ࣾ((byte)var3);
            MonitorBusModel.ㅤ࣯ࣩࣥ var5;
            (var5 = this.ㅤࣦࣵࣥ(var2, 2.0F, 14.0F, this.ㅤࣲࣦࣻ[var4], var3)).ㅤࣲ࣯ࣣ = this.ㅤ࣭ࣤࣳ[var4];
            var5.ㅤࣲࣦࣻ = var2.get3DDataValue();
            var1.add(var5);
            Direction[] var10 = MonitorBusModel.ㅤࣰࣥࣳ;
            int var11 = MonitorBusModel.ㅤࣰࣥࣳ.length;

            for (int var6 = 0; var6 < var11; var6++) {
                Direction var7;
                if ((var7 = var10[var6]).getAxis() != var2.getAxis()) {
                    var1.add(this.ㅤࣦࣵࣥ(var2, var7, 2.0F, 14.0F, var3));
                }
            }

            var1.add(ㅤࣦࣵࣥ(var2, 4.0F, 12.0F, 1.0F, 2.0F, 3).ㅤࣦࣵࣥ(this.ㅤࣥࣼࣷ, -1));
        }

        private MonitorBusModel.ㅤ࣯ࣩࣥ ㅤࣦࣵࣥ(Direction var1, float var2, float var3, TextureAtlasSprite var4, int var5) {
            return ㅤࣦࣵࣥ(var1, var2, var3, 0.0F, 1.0F, 2).ㅤࣦࣵࣥ(this.ㅤࣲ࣯ࣣ, var5).ㅤࣦࣵࣥ(var1, var4, -1).ㅤࣦࣵࣥ(var1.getOpposite(), this.ㅤࣥࣼࣷ, -1);
        }

        private MonitorBusModel.ㅤ࣯ࣩࣥ ㅤࣦࣵࣥ(Direction var1, Direction var2, float var3, float var4, int var5) {
            MonitorBusModel.ㅤ࣯ࣩࣥ var6 = ㅤࣦࣵࣥ(var1, var3, var4, -0.2F, 1.0F, 1).ㅤࣦࣵࣥ(this.ㅤࣲ࣯ࣣ, var5);
            var5 = ㅤࣺ࣬ࣾ(var2);
            if (ㅤࣦࣵࣥ(var2)) {
                var6.ㅤࣦࣵࣥ[var5] = var4 - 0.3F;
            } else {
                var6.ㅤࣺ࣬ࣾ[var5] = var3 + 0.3F;
            }

            return var6;
        }

        private static MonitorBusModel.ㅤ࣯ࣩࣥ ㅤࣦࣵࣥ(Direction var0, float var1, float var2, float var3, float var4, int var5) {
            float[] var7 = new float[]{var1, var1, var1};
            float[] var8 = new float[]{var2, var2, var2};
            int var6 = ㅤࣺ࣬ࣾ(var0);
            if (ㅤࣦࣵࣥ(var0)) {
                var7[var6] = 16.0F - var4;
                var8[var6] = 16.0F - var3;
            } else {
                var7[var6] = var3;
                var8[var6] = var4;
            }

            return new MonitorBusModel.ㅤ࣯ࣩࣥ(var7, var8, var5, false);
        }

        private static void ㅤࣦࣵࣥ(
            ObjectArrayList<MonitorBusModel.ㅤ࣯ࣩࣥ> var0,
            int var1,
            ObjectArrayList<float[]> var2,
            ObjectArrayList<BakedQuad> var3,
            ObjectArrayList<BakedQuad> var4
        ) {
            MonitorBusModel.ㅤ࣯ࣩࣥ var5 = (MonitorBusModel.ㅤ࣯ࣩࣥ)var0.get(var1);
            Direction[] var6 = MonitorBusModel.ㅤࣰࣥࣳ;
            int var7 = MonitorBusModel.ㅤࣰࣥࣳ.length;

            for (int var8 = 0; var8 < var7; var8++) {
                Direction var9;
                int var10 = (var9 = var6[var8]).get3DDataValue();
                if ((var5.ㅤࣥࣼࣷ >> var10 & 1) == 0) {
                    int var11;
                    int var12 = (var11 = ㅤࣺ࣬ࣾ(var9)) == 0 ? 1 : 0;
                    int var13 = var11 == 2 ? 1 : 2;
                    boolean var14;
                    float var15 = (var14 = ㅤࣦࣵࣥ(var9)) ? var5.ㅤࣺ࣬ࣾ[var11] : var5.ㅤࣦࣵࣥ[var11];
                    var2.clear();
                    var2.add(new float[]{var5.ㅤࣦࣵࣥ[var12], var5.ㅤࣦࣵࣥ[var13], var5.ㅤࣺ࣬ࣾ[var12], var5.ㅤࣺ࣬ࣾ[var13]});

                    for (int var16 = 0; var16 < var0.size() && !var2.isEmpty(); var16++) {
                        MonitorBusModel.ㅤ࣯ࣩࣥ var17 = (MonitorBusModel.ㅤ࣯ࣩࣥ)var0.get(var16);
                        if (var16 != var1
                            && (!var17.ㅤࣱࣳࣥ || var5.ㅤࣱࣳࣥ)
                            && (
                                (
                                        var14
                                            ? var17.ㅤࣦࣵࣥ[var11] <= var15 + 0.001F && var17.ㅤࣺ࣬ࣾ[var11] > var15 + 0.001F
                                            : var17.ㅤࣺ࣬ࣾ[var11] >= var15 - 0.001F && var17.ㅤࣦࣵࣥ[var11] < var15 - 0.001F
                                    )
                                    || Math.abs((var14 ? var17.ㅤࣺ࣬ࣾ[var11] : var17.ㅤࣦࣵࣥ[var11]) - var15) < 0.001F && ㅤࣦࣵࣥ(var17, var16, var5, var1, var10)
                            )) {
                            ㅤࣦࣵࣥ(var2, var17.ㅤࣦࣵࣥ[var12], var17.ㅤࣦࣵࣥ[var13], var17.ㅤࣺ࣬ࣾ[var12], var17.ㅤࣺ࣬ࣾ[var13]);
                        }
                    }

                    ObjectListIterator var21 = var2.iterator();

                    while (var21.hasNext()) {
                        float[] var22 = (float[])var21.next();
                        float[] var18 = (float[])var5.ㅤࣦࣵࣥ.clone();
                        float[] var19 = (float[])var5.ㅤࣺ࣬ࣾ.clone();
                        var18[var12] = var22[0];
                        var18[var13] = var22[1];
                        var19[var12] = var22[2];
                        var19[var13] = var22[3];
                        (var5.ㅤࣱࣳࣥ ? var4 : var3).add(ㅤࣦࣵࣥ(var18, var19, var9, var5.ㅤ࣮࣭ࣺ[var10], var5.ㅤࣦࣨࣻ[var10], var5.ㅤࣹࣳࣷ, true));
                        if (var5.ㅤࣲ࣯ࣣ != null && var10 == var5.ㅤࣲࣦࣻ) {
                            BakedQuad var20 = ㅤࣦࣵࣥ(var18, var19, var9, var5.ㅤࣲ࣯ࣣ, -1, -2, false);
                            ㅤ࣮࣭ࣺ.processInPlace(var20);
                            var3.add(var20);
                        }
                    }
                }
            }
        }

        private static boolean ㅤࣦࣵࣥ(MonitorBusModel.ㅤ࣯ࣩࣥ var0, int var1, MonitorBusModel.ㅤ࣯ࣩࣥ var2, int var3, int var4) {
            if ((var0.ㅤࣥࣼࣷ >> var4 & 1) != 0) {
                return false;
            } else {
                return var0.ㅤࣱࣳࣥ != var2.ㅤࣱࣳࣥ ? !var0.ㅤࣱࣳࣥ : var0.ㅤ࣯ࣴ࣪ > var2.ㅤ࣯ࣴ࣪ || var0.ㅤ࣯ࣴ࣪ == var2.ㅤ࣯ࣴ࣪ && var1 < var3;
            }
        }

        private static void ㅤࣦࣵࣥ(ObjectArrayList<float[]> var0, float var1, float var2, float var3, float var4) {
            for (int var5 = var0.size() - 1; var5 >= 0; var5--) {
                float[] var6 = (float[])var0.get(var5);
                if (!(var3 <= var6[0] + 0.001F) && !(var1 >= var6[2] - 0.001F) && !(var4 <= var6[1] + 0.001F) && !(var2 >= var6[3] - 0.001F)) {
                    var0.remove(var5);
                    if (var1 > var6[0] + 0.001F) {
                        var0.add(new float[]{var6[0], var6[1], var1, var6[3]});
                    }

                    if (var3 < var6[2] - 0.001F) {
                        var0.add(new float[]{var3, var6[1], var6[2], var6[3]});
                    }

                    float var7 = Math.max(var6[0], var1);
                    float var8 = Math.min(var6[2], var3);
                    if (var2 > var6[1] + 0.001F) {
                        var0.add(new float[]{var7, var6[1], var8, var2});
                    }

                    if (var4 < var6[3] - 0.001F) {
                        var0.add(new float[]{var7, var4, var8, var6[3]});
                    }
                }
            }
        }

        private static BakedQuad ㅤࣦࣵࣥ(float[] var0, float[] var1, Direction var2, TextureAtlasSprite var3, int var4, int var5, boolean var6) {
            BlockElementFace var7 = new BlockElementFace(null, -1, "", new BlockFaceUV(ㅤࣦࣵࣥ(var0, var1, var2), 0));
            BakedQuad var8;
            int[] var9 = (var8 = MonitorBusModel.ㅤ࣭ࣤࣳ
                    .bakeQuad(
                        new Vector3f(var0[0], var0[1], var0[2]),
                        new Vector3f(var1[0], var1[1], var1[2]),
                        var7,
                        var3,
                        var2,
                        BlockModelRotation.X0_Y0,
                        null,
                        var6,
                        MonitorBusModel.ㅤࣦࣨࣻ
                    ))
                .getVertices();
            if (var5 != -2) {
                ㅤࣦࣵࣥ(var9, var3, var2, var5);
            }

            if (var4 != -1) {
                int var10 = QuadTransformers.toABGR(var4);

                for (int var11 = 0; var11 < 4; var11++) {
                    var9[var11 * IQuadTransformer.STRIDE + IQuadTransformer.COLOR] = var10;
                }
            }

            return var8;
        }

        private static float[] ㅤࣦࣵࣥ(float[] var0, float[] var1, Direction var2) {
            var0 = switch (var2) {
                case DOWN -> new float[]{var0[0], 16.0F - var1[2], var1[0], 16.0F - var0[2]};
                case UP -> new float[]{var0[0], var0[2], var1[0], var1[2]};
                case NORTH -> new float[]{16.0F - var1[0], 16.0F - var1[1], 16.0F - var0[0], 16.0F - var0[1]};
                case SOUTH -> new float[]{var0[0], 16.0F - var1[1], var1[0], 16.0F - var0[1]};
                case WEST -> new float[]{var0[2], 16.0F - var1[1], var1[2], 16.0F - var0[1]};
                case EAST -> new float[]{16.0F - var1[2], 16.0F - var1[1], 16.0F - var0[2], 16.0F - var0[1]};
                default -> throw new MatchException(null, null);
            };

            for (int var4 = 0; var4 < 4; var4++) {
                var0[var4] = Mth.clamp(var0[var4], 0.0F, 16.0F);
            }

            return var0;
        }

        private static void ㅤࣦࣵࣥ(int[] var0, TextureAtlasSprite var1, Direction var2, int var3) {
            int var8;
            int var4 = (var8 = ㅤࣺ࣬ࣾ(var2)) == 0 ? 1 : 0;
            int var9 = var8 == 2 ? 1 : 2;
            int var5 = var3 == var4 ? var9 : var4;
            int var10 = var3 == var4 ? var4 : var9;

            for (int var11 = 0; var11 < 4; var11++) {
                var4 = var11 * IQuadTransformer.STRIDE;
                float var6 = Float.intBitsToFloat(var0[var4 + IQuadTransformer.POSITION + var5]) * 16.0F;
                float var7 = Float.intBitsToFloat(var0[var4 + IQuadTransformer.POSITION + var10]) * 16.0F;
                var0[var4 + IQuadTransformer.UV0] = Float.floatToRawIntBits(var1.getU(Mth.clamp(var6, 0.01F, 15.99F)));
                var0[var4 + IQuadTransformer.UV0 + 1] = Float.floatToRawIntBits(var1.getV(Mth.clamp(var7, 0.01F, 15.99F)));
            }
        }

        private static boolean ㅤࣦࣵࣥ(Direction var0) {
            return var0.getAxisDirection() == AxisDirection.POSITIVE;
        }

        private static int ㅤࣺ࣬ࣾ(Direction var0) {
            switch (var0.getAxis()) {
                case X:
                    return 0;
                case Y:
                    return 1;
                case Z:
                    return 2;
                default:
                    throw new MatchException(null, null);
            }
        }

        private static int ㅤࣦࣵࣥ(byte var0) {
            return var0 < 0 ? -6643285 : ㅤࣹࣩࣴ.ㅤࣦࣵࣥ(var0);
        }

        private static int ㅤࣺ࣬ࣾ(byte var0) {
            return var0 < 0 ? -10065036 : ㅤࣹࣩࣴ.ㅤࣦࣵࣥ(var0);
        }

        public boolean useAmbientOcclusion() {
            return false;
        }

        public boolean isGui3d() {
            return false;
        }

        public boolean usesBlockLight() {
            return true;
        }

        public boolean isCustomRenderer() {
            return false;
        }

        public TextureAtlasSprite getParticleIcon() {
            return this.ㅤࣥࣼࣷ;
        }

        public TextureAtlasSprite getParticleIcon(@NotNull ModelData var1) {
            return this.ㅤࣥࣼࣷ;
        }

        public ItemOverrides getOverrides() {
            return ItemOverrides.EMPTY;
        }

        public ItemTransforms getTransforms() {
            return this.ㅤࣰࣥࣳ;
        }

        public ChunkRenderTypeSet getRenderTypes(@NotNull BlockState var1, @NotNull RandomSource var2, @NotNull ModelData var3) {
            MonitorBusModel.ㅤ࣮ࣤ࣪ var4;
            return (var4 = (MonitorBusModel.ㅤ࣮ࣤ࣪)var3.get(MonitorBusModel.ㅤ࣮࣭ࣺ)) != null && var4.cable == 0 ? ㅤࣦࣵࣥ : ㅤࣺ࣬ࣾ;
        }
    }

    public static final class ㅤࣺࣾࣴ implements IGeometryLoader<MonitorBusModel.ㅤࣩࣶࣤ> {
        public MonitorBusModel.ㅤࣩࣶࣤ ㅤࣦࣵࣥ(JsonObject var1, JsonDeserializationContext var2) {
            return new MonitorBusModel.ㅤࣩࣶࣤ();
        }
    }
}
