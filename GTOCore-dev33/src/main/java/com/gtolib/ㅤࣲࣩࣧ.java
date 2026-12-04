package com.gtolib;

import com.gregtechceu.gtceu.uipro.view.scene.SceneView.Camera;
import com.gregtechceu.gtceu.uiwidgets.structure.StructureScene;
import com.gtocore.client.renderer.RenderHelper;
import com.gtolib.drone.client.DroneClient;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexBuffer;
import com.mojang.blaze3d.vertex.BufferBuilder.RenderedBuffer;
import com.mojang.blaze3d.vertex.VertexBuffer.Usage;
import com.mojang.blaze3d.vertex.VertexFormat.Mode;
import committee.nova.mods.renderblender.api.client.render.buffer.AlphaOverrideVertexConsumer;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.longs.LongArrayList;
import it.unimi.dsi.fastutil.longs.LongIterator;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import it.unimi.dsi.fastutil.longs.Long2ObjectMap.Entry;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.block.BlockRenderDispatcher;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.core.BlockPos;
import net.minecraft.core.SectionPos;
import net.minecraft.core.BlockPos.MutableBlockPos;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.client.event.RenderLevelStageEvent;
import net.minecraftforge.client.model.data.ModelData;
import org.jetbrains.annotations.Nullable;
import org.joml.Matrix4f;
import org.joml.Vector3f;

public final class ㅤࣲࣩࣧ {
    static final StructureScene ㅤࣦࣵࣥ = new StructureScene("drone_inspection", 100, 100, true);
    static final Matrix4f ㅤࣺ࣬ࣾ = new Matrix4f();
    private static final PoseStack ㅤࣹࣳࣷ = new PoseStack();
    private static final MutableBlockPos ㅤࣲ࣯ࣣ = new MutableBlockPos();
    private static final RandomSource ㅤࣲࣦࣻ = RandomSource.create();
    private static final BufferBuilder ㅤ࣭ࣤࣳ = new BufferBuilder(262144);
    private static final AlphaOverrideVertexConsumer ㅤࣰࣥࣳ = new AlphaOverrideVertexConsumer(ㅤ࣭ࣤࣳ, 0.28);
    private static final Long2ObjectOpenHashMap<BlockState> ㅤ࣭ࣩࣶ = new Long2ObjectOpenHashMap(0);
    private static final Long2ObjectOpenHashMap<BlockEntity> ㅤࣹࣦ࣪ = new Long2ObjectOpenHashMap(0);
    private static final LongOpenHashSet ㅤࣲࣶࣥ = new LongOpenHashSet(16);
    private static final double ㅤࣩࣴࣻ = Math.tan(Math.toRadians(30.0));
    private static final double ㅤ࣮ࣽࣨ = 1.15;
    @Nullable
    private static volatile LongOpenHashSet ㅤࣹ࣪ࣵ;
    @Nullable
    static AABB ㅤ࣮࣭ࣺ;
    @Nullable
    static ㅤࣰ࣯ࣶ.ㅤࣩࣸࣻ ㅤࣦࣨࣻ;
    @Nullable
    private static BlockPos ㅤ࣫ࣼࣴ;
    @Nullable
    private static LongArrayList ㅤࣱࣾࣧ;
    @Nullable
    private static ㅤࣸࣳࣴ ㅤࣰࣶࣷ;
    @Nullable
    private static AABB ㅤࣩ࣭ࣨ;
    private static int ㅤ࣬ࣾࣨ;
    private static int ㅤࣲ࣮ࣤ;
    @Nullable
    private static VertexBuffer ㅤࣶࣵࣤ;
    private static int ㅤࣲࣦࣵ;
    private static int ㅤࣶࣾࣷ;
    private static int ㅤ࣬ࣻࣤ;
    private static boolean ㅤࣶࣻࣧ;
    private static boolean ㅤࣳࣥࣸ;
    private static long ㅤࣺ࣪ࣼ;
    static double ㅤ࣯ࣴ࣪;
    static double ㅤࣱࣳࣥ;
    static double ㅤࣥࣼࣷ;

    private ㅤࣲࣩࣧ() {
    }

    public static boolean ㅤࣦࣵࣥ(long var0) {
        LongOpenHashSet var2 = ㅤࣹ࣪ࣵ;
        return ㅤࣹ࣪ࣵ != null && var2.contains(var0);
    }

    public static void ㅤࣦࣵࣥ() {
        LongOpenHashSet var0 = ㅤࣹ࣪ࣵ;
        ㅤࣹ࣪ࣵ = null;
        ㅤࣦࣵࣥ(var0);
        if (ㅤࣶࣵࣤ != null) {
            ㅤࣶࣵࣤ.close();
        }

        if (ㅤࣶࣻࣧ) {
            ㅤ࣭ࣤࣳ.discard();
        }

        ㅤࣶࣵࣤ = null;
        ㅤࣳࣥࣸ = false;
        ㅤࣶࣻࣧ = false;
        ㅤࣲࣶࣥ.clear();
        ㅤࣰࣶࣷ = null;
        ㅤࣩ࣭ࣨ = null;
        ㅤࣱࣾࣧ = null;
        ㅤ࣫ࣼࣴ = null;
        ㅤ࣮࣭ࣺ = null;
        ㅤࣦࣨࣻ = null;
        ㅤ࣪ࣳࣨ.ㅤࣺ࣬ࣾ();
        ㅤࣦࣵࣥ.showLive(ㅤ࣭ࣩࣶ, ㅤࣹࣦ࣪, -1.0F);
        ㅤࣦࣵࣥ.dispose();
    }

    public static void ㅤࣦࣵࣥ(BlockPos var0) {
        ㅤࣦࣵࣥ(var0.getX(), var0.getY(), var0.getZ(), var0.getX(), var0.getY(), var0.getZ());
    }

    public static void ㅤࣦࣵࣥ(int var0, int var1, int var2, int var3, int var4, int var5) {
        AABB var6 = ㅤ࣮࣭ࣺ;
        if (ㅤ࣮࣭ࣺ != null && var6.intersects(var0, var1, var2, var3 + 1, var4 + 1, var5 + 1)) {
            ㅤࣳࣥࣸ = true;
        }
    }

    private static void ㅤࣦࣵࣥ(@Nullable LongOpenHashSet var0) {
        if (var0 != null && Minecraft.getInstance().level != null) {
            LongOpenHashSet var1 = new LongOpenHashSet();
            LongIterator var8 = var0.iterator();

            while (var8.hasNext()) {
                long var3;
                int var5 = BlockPos.getX(var3 = var8.nextLong());
                int var2 = BlockPos.getY(var3);
                int var10 = BlockPos.getZ(var3);

                for (int var4 = var5 - 1 >> 4; var4 <= var5 + 1 >> 4; var4++) {
                    for (int var6 = var2 - 1 >> 4; var6 <= var2 + 1 >> 4; var6++) {
                        for (int var7 = var10 - 1 >> 4; var7 <= var10 + 1 >> 4; var7++) {
                            var1.add(SectionPos.asLong(var4, var6, var7));
                        }
                    }
                }
            }

            LevelRenderer var9 = Minecraft.getInstance().levelRenderer;
            LongIterator var11 = var1.iterator();

            while (var11.hasNext()) {
                long var12 = var11.nextLong();
                var9.setSectionDirty(SectionPos.x(var12), SectionPos.y(var12), SectionPos.z(var12));
            }
        }
    }

    public static void ㅤࣦࣵࣥ(FriendlyByteBuf var0) {
        int var1 = var0.readVarInt();
        short var2 = var0.readUnsignedByte();
        if (DroneClient.ㅤࣺ࣬ࣾ() && DroneClient.ㅤࣦࣨࣻ() == ㅤࣲ࣭࣫.OBSERVE) {
            if (var2 == 0) {
                ㅤࣲࣦࣵ = var1;
                ㅤࣦࣵࣥ();
            } else if (var2 == 1) {
                ㅤࣦࣵࣥ();
                ㅤࣲࣦࣵ = var1;
                ㅤ࣫ࣼࣴ = var0.readBlockPos();
                ㅤࣶࣾࣷ = var0.readVarInt();
                ㅤࣱࣾࣧ = new LongArrayList(ㅤࣶࣾࣷ);
                ㅤ࣬ࣻࣤ = 0;
            } else if (var1 == ㅤࣲࣦࣵ && var2 == 2 && ㅤࣱࣾࣧ != null && ㅤ࣫ࣼࣴ != null) {
                var1 = var0.readVarInt();

                for (int var4 = 0; var4 < var1; var4++) {
                    ㅤࣱࣾࣧ.add(BlockPos.asLong(ㅤ࣫ࣼࣴ.getX() + var0.readVarInt(), ㅤ࣫ࣼࣴ.getY() + var0.readVarInt(), ㅤ࣫ࣼࣴ.getZ() + var0.readVarInt()));
                }

                if (ㅤࣱࣾࣧ.size() == ㅤࣶࣾࣷ) {
                    ㅤࣺ࣬ࣾ();
                }
            } else {
                if (var1 == ㅤࣲࣦࣵ && var2 == 3) {
                    ㅤࣦࣨࣻ = ㅤࣰ࣯ࣶ.ㅤࣩࣸࣻ.ㅤࣺ࣬ࣾ(var0);
                }
            }
        }
    }

    private static void ㅤࣺ࣬ࣾ() {
        Minecraft var0 = Minecraft.getInstance();
        ㅤࣰࣶࣷ = new ㅤࣸࣳࣴ(var0.level);
        ㅤ࣭ࣤࣳ.begin(Mode.QUADS, DefaultVertexFormat.BLOCK);
        ㅤࣶࣻࣧ = true;
        ㅤࣳࣥࣸ = false;
        ㅤࣲࣶࣥ.clear();
        ㅤ࣬ࣻࣤ = 0;
    }

    private static void ㅤ࣮࣭ࣺ() {
        if (ㅤࣶࣻࣧ && ㅤࣰࣶࣷ != null && ㅤࣱࣾࣧ != null && ㅤ࣫ࣼࣴ != null) {
            Minecraft var0;
            BlockRenderDispatcher var1 = (var0 = Minecraft.getInstance()).getBlockRenderer();
            MutableBlockPos var2 = ㅤࣲ࣯ࣣ;

            for (int var3 = Math.min(ㅤࣱࣾࣧ.size(), ㅤ࣬ࣻࣤ + 256); ㅤ࣬ࣻࣤ < var3; ㅤ࣬ࣻࣤ++) {
                var2.set(ㅤࣱࣾࣧ.getLong(ㅤ࣬ࣻࣤ));
                if (!var0.level.hasChunkAt(var2)) {
                    ㅤࣲࣶࣥ.add(ChunkPos.asLong(var2.getX() >> 4, var2.getZ() >> 4));
                } else {
                    BlockState var4;
                    if (!(var4 = var0.level.getBlockState(var2)).isAir()) {
                        int var5 = var2.getX() - ㅤ࣫ࣼࣴ.getX();
                        int var6 = var2.getY() - ㅤ࣫ࣼࣴ.getY();
                        int var7 = var2.getZ() - ㅤ࣫ࣼࣴ.getZ();
                        ㅤࣰࣶࣷ.ㅤࣦࣵࣥ.put(BlockPos.asLong(var5, var6, var7), var4);
                        Block var9;
                        if ((var9 = var4.getBlock()) instanceof EntityBlock) {
                            EntityBlock var8 = (EntityBlock)var9;
                            BlockPos var29 = new BlockPos(var5, var6, var7);
                            BlockEntity var10 = var0.level.getBlockEntity(var2);
                            BlockEntity var11;
                            if ((var11 = var8.newBlockEntity(var29, var4)) != null) {
                                var11.setLevel(ㅤࣰࣶࣷ);
                                ㅤࣰࣶࣷ.ㅤࣺ࣬ࣾ.put(var29.asLong(), var11);
                                if (var10 != null) {
                                    var11.handleUpdateTag(var10.getUpdateTag());
                                }
                            }
                        }

                        if (var4.getRenderShape() == RenderShape.MODEL) {
                            ㅤࣹࣳࣷ.pushPose();
                            ㅤࣹࣳࣷ.translate(var5, var6, var7);
                            BakedModel var27 = var1.getBlockModel(var4);
                            ModelData var30;
                            if ((var30 = var0.level.getModelDataManager().getAt(var2)) == null) {
                                var30 = ModelData.EMPTY;
                            }

                            ModelData var31 = var27.getModelData(var0.level, var2, var4, var30);
                            ㅤࣲࣦࣻ.setSeed(var4.getSeed(var2));

                            for (RenderType var35 : var27.getRenderTypes(var4, ㅤࣲࣦࣻ, var31)) {
                                var1.renderBatched(var4, var2, var0.level, ㅤࣹࣳࣷ, ㅤࣰࣥࣳ, true, ㅤࣲࣦࣻ, var31, var35);
                            }

                            ㅤࣹࣳࣷ.popPose();
                        }
                    }
                }
            }

            if (ㅤ࣬ࣻࣤ == ㅤࣱࣾࣧ.size()) {
                RenderedBuffer var23 = ㅤ࣭ࣤࣳ.endOrDiscardIfEmpty();
                if (ㅤࣶࣵࣤ != null) {
                    ㅤࣶࣵࣤ.close();
                }

                ㅤࣶࣵࣤ = null;
                if (var23 != null) {
                    (ㅤࣶࣵࣤ = new VertexBuffer(Usage.STATIC)).bind();
                    ㅤࣶࣵࣤ.upload(var23);
                    VertexBuffer.unbind();
                }

                ㅤࣶࣻࣧ = false;
                ㅤࣺ࣪ࣼ = var0.level.getGameTime();
                LongOpenHashSet var24 = new LongOpenHashSet(ㅤࣰࣶࣷ.ㅤࣦࣵࣥ.size());
                int var25 = ㅤ࣫ࣼࣴ.getX();
                int var26 = ㅤ࣫ࣼࣴ.getY();
                int var28 = ㅤ࣫ࣼࣴ.getZ();
                int var32 = var25 + 1;
                int var34 = var26 + 1;
                int var36 = var28 + 1;

                for (int var15 = 0; var15 < ㅤࣱࣾࣧ.size(); var15++) {
                    long var12;
                    int var14 = BlockPos.getX(var12 = ㅤࣱࣾࣧ.getLong(var15));
                    int var18 = BlockPos.getY(var12);
                    int var20 = BlockPos.getZ(var12);
                    var25 = Math.min(var25, var14);
                    var26 = Math.min(var26, var18);
                    var28 = Math.min(var28, var20);
                    var32 = Math.max(var32, var14 + 1);
                    var34 = Math.max(var34, var18 + 1);
                    var36 = Math.max(var36, var20 + 1);
                }

                ObjectIterator var16 = ㅤࣰࣶࣷ.ㅤࣦࣵࣥ.long2ObjectEntrySet().fastIterator();

                while (var16.hasNext()) {
                    long var13;
                    Entry var37;
                    int var19 = BlockPos.getX(var13 = (var37 = (Entry)var16.next()).getLongKey()) + ㅤ࣫ࣼࣴ.getX();
                    int var21 = BlockPos.getY(var13) + ㅤ࣫ࣼࣴ.getY();
                    int var22 = BlockPos.getZ(var13) + ㅤ࣫ࣼࣴ.getZ();
                    if (((BlockState)var37.getValue()).getRenderShape() == RenderShape.MODEL) {
                        var24.add(BlockPos.asLong(var19, var21, var22));
                    }
                }

                ㅤ࣮࣭ࣺ = new AABB(var25, var26, var28, var32, var34, var36);
                LongOpenHashSet var17 = ㅤࣹ࣪ࣵ;
                ㅤࣹ࣪ࣵ = var24;
                if (var17 == null || !var17.equals(var24)) {
                    ㅤࣦࣵࣥ(var17);
                    ㅤࣦࣵࣥ(var24);
                }
            }
        }
    }

    static void ㅤࣦࣵࣥ(int var0, int var1) {
        AABB var2 = ㅤ࣮࣭ࣺ;
        if (!ㅤࣶࣻࣧ && (ㅤࣩ࣭ࣨ != var2 || ㅤ࣬ࣾࣨ != var0 || ㅤࣲ࣮ࣤ != var1)) {
            ㅤࣩ࣭ࣨ = var2;
            ㅤ࣬ࣾࣨ = var0;
            ㅤࣲ࣮ࣤ = var1;
            Camera var3;
            double var4 = Math.toRadians((var3 = ㅤࣦࣵࣥ.camera()).pitch());
            double var6 = Math.toRadians(var3.yaw());
            double var8 = Math.abs(Math.sin(var4));
            double var10 = Math.abs(Math.cos(var4));
            double var12 = Math.abs(Math.sin(var6));
            double var14 = Math.abs(Math.cos(var6));
            double var16 = var2.getXsize() * 0.5;
            double var18 = var2.getYsize() * 0.5;
            double var20 = var2.getZsize() * 0.5;
            double var22 = var8 * var16 + var10 * var20;
            double var24 = var12 * (var10 * var16 + var8 * var20) + var14 * var18;
            double var26 = var14 * (var10 * var16 + var8 * var20) + var12 * var18;
            double var28 = ㅤࣩࣴࣻ * var0 / var1;
            float var30 = (float)(var26 + 1.15 * Math.max(var22 / var28, var24 / ㅤࣩࣴࣻ));
            Vector3f var31 = new Vector3f(
                (float)((var2.minX + var2.maxX) * 0.5 - ㅤ࣫ࣼࣴ.getX()),
                (float)((var2.minY + var2.maxY) * 0.5 - ㅤ࣫ࣼࣴ.getY()),
                (float)((var2.minZ + var2.maxZ) * 0.5 - ㅤ࣫ࣼࣴ.getZ())
            );
            ㅤࣦࣵࣥ.recenter(new Camera(var31, var3.yaw(), var3.pitch(), var30));
            ㅤࣦࣵࣥ.showLive(ㅤࣰࣶࣷ.ㅤࣦࣵࣥ, ㅤࣰࣶࣷ.ㅤࣺ࣬ࣾ, var30);
        }
    }

    static void ㅤࣦࣵࣥ(RenderLevelStageEvent var0) {
        if (DroneClient.ㅤࣺ࣬ࣾ() && DroneClient.ㅤࣦࣨࣻ() == ㅤࣲ࣭࣫.OBSERVE) {
            ClientLevel var1 = Minecraft.getInstance().level;
            if (!ㅤࣶࣻࣧ && ㅤࣱࣾࣧ != null && (ㅤࣳࣥࣸ || !ㅤࣲࣶࣥ.isEmpty()) && var1.getGameTime() - ㅤࣺ࣪ࣼ >= 20L) {
                ㅤࣺ࣪ࣼ = var1.getGameTime();
                if (!ㅤࣳࣥࣸ) {
                    LongIterator var2 = ㅤࣲࣶࣥ.iterator();

                    while (var2.hasNext()) {
                        long var3 = var2.nextLong();
                        if (var1.hasChunk(ChunkPos.getX(var3), ChunkPos.getZ(var3))) {
                            ㅤࣳࣥࣸ = true;
                            break;
                        }
                    }
                }

                if (ㅤࣳࣥࣸ) {
                    ㅤࣺ࣬ࣾ();
                }
            }

            ㅤ࣮࣭ࣺ();
            if (ㅤ࣮࣭ࣺ != null && ㅤ࣫ࣼࣴ != null) {
                net.minecraft.client.Camera var6;
                Vec3 var7;
                ㅤ࣯ࣴ࣪ = (var7 = (var6 = var0.getCamera()).getPosition()).x;
                ㅤࣱࣳࣥ = var7.y;
                ㅤࣥࣼࣷ = var7.z;
                ㅤࣺ࣬ࣾ.set(var0.getProjectionMatrix()).mul(var0.getPoseStack().last().pose());
                if (ㅤࣶࣵࣤ != null) {
                    PoseStack var4;
                    (var4 = var0.getPoseStack()).pushPose();
                    var4.translate(ㅤ࣫ࣼࣴ.getX() - var7.x, ㅤ࣫ࣼࣴ.getY() - var7.y, ㅤ࣫ࣼࣴ.getZ() - var7.z);
                    RenderType var5;
                    (var5 = RenderType.translucent()).setupRenderState();
                    RenderSystem.depthMask(false);
                    RenderSystem.disableCull();
                    ㅤࣶࣵࣤ.bind();
                    ㅤࣶࣵࣤ.drawWithShader(var4.last().pose(), var0.getProjectionMatrix(), RenderSystem.getShader());
                    VertexBuffer.unbind();
                    var5.clearRenderState();
                    RenderSystem.depthMask(true);
                    RenderSystem.enableCull();
                    var4.popPose();
                }

                RenderHelper.highlightBox(
                    var6,
                    var0.getPoseStack(),
                    1.0F,
                    0.8F,
                    0.25F,
                    0.025F,
                    1.0F,
                    0.8F,
                    0.25F,
                    0.95F,
                    2.0F,
                    true,
                    ㅤ࣮࣭ࣺ.minX,
                    ㅤ࣮࣭ࣺ.minY,
                    ㅤ࣮࣭ࣺ.minZ,
                    ㅤ࣮࣭ࣺ.maxX,
                    ㅤ࣮࣭ࣺ.maxY,
                    ㅤ࣮࣭ࣺ.maxZ
                );
            }
        }
    }

    static {
        ㅤࣦࣵࣥ.setRememberView(false);
        ㅤࣦࣵࣥ.setSelectable(false);
        ㅤࣦࣵࣥ.setSelectionBox(false);
    }
}
