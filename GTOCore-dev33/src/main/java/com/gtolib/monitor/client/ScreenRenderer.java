package com.gtolib.monitor.client;

import com.gtolib.ㅤࣹࣦࣥ;
import com.gtolib.ㅤࣦࣥࣼ;
import com.gtolib.ㅤ࣭ࣧ࣫;
import com.gtolib.ㅤࣰࣩࣧ;
import com.gtolib.ㅤࣩࣼࣸ;
import com.gtolib.ㅤ࣬ࣷࣾ;
import com.gtolib.ㅤ࣯࣮ࣽ;
import com.gtolib.ㅤࣦࣸࣴ;
import com.mojang.blaze3d.vertex.PoseStack;
import it.unimi.dsi.fastutil.longs.LongIterator;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.core.Direction;
import net.minecraft.core.BlockPos.MutableBlockPos;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.client.event.RenderLevelStageEvent;
import net.minecraftforge.client.event.ClientPlayerNetworkEvent.LoggingOut;
import net.minecraftforge.client.event.RenderLevelStageEvent.Stage;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.level.LevelEvent.Unload;
import org.joml.Matrix4f;

@OnlyIn(Dist.CLIENT)
public final class ScreenRenderer {
    private static final float ㅤࣦࣵࣥ = 0.0025F;
    private static final ㅤࣰࣩࣧ[] ㅤࣺ࣬ࣾ = new ㅤࣰࣩࣧ[24];
    private static final Matrix4f ㅤ࣮࣭ࣺ = new Matrix4f();
    private static final MutableBlockPos ㅤࣦࣨࣻ = new MutableBlockPos();

    private ScreenRenderer() {
    }

    public static void init() {
        MinecraftForge.EVENT_BUS.addListener(ScreenRenderer::ㅤࣦࣵࣥ);
        MinecraftForge.EVENT_BUS.addListener(ScreenRenderer::ㅤࣦࣵࣥ);
        MinecraftForge.EVENT_BUS.addListener(ScreenRenderer::ㅤࣦࣵࣥ);
        MinecraftForge.EVENT_BUS.addListener(ㅤࣦࣸࣴ::ㅤࣦࣵࣥ);
    }

    private static void ㅤࣦࣵࣥ(LoggingOut var0) {
        MonitorHudClient.ㅤࣺ࣬ࣾ();
        ㅤࣦࣥࣼ.ㅤ࣮࣭ࣺ();
        ㅤࣦࣸࣴ.ㅤࣦࣨࣻ();
    }

    private static void ㅤࣦࣵࣥ(Unload var0) {
        if (var0.getLevel().isClientSide()) {
            MonitorClient.ㅤࣺ࣬ࣾ.ㅤ࣮࣭ࣺ();
        }
    }

    private static void ㅤࣦࣵࣥ(RenderLevelStageEvent var0) {
        if (var0.getStage() == Stage.AFTER_BLOCK_ENTITIES) {
            Minecraft var1;
            ClientLevel var2;
            if ((var2 = (var1 = Minecraft.getInstance()).level) != null) {
                LongOpenHashSet var3;
                if (!(var3 = MonitorClient.ㅤࣺ࣬ࣾ.ㅤࣺ࣬ࣾ()).isEmpty()) {
                    ㅤࣹࣦࣥ.ㅤࣦࣵࣥ();
                    long var4 = -9223372036854775808L;
                    int var6 = -1;
                    int var7 = -1;
                    HitResult var8 = var1.hitResult;
                    BlockHitResult var47;
                    if (var1.hitResult instanceof BlockHitResult && (var47 = (BlockHitResult)var8).getType() == Type.BLOCK) {
                        ㅤࣩࣼࣸ.ㅤ࣯ࣩࣥ var50;
                        ㅤ࣬ࣷࣾ var9 = (var50 = ㅤࣩࣼࣸ.ㅤࣦࣵࣥ(var2, var47.getBlockPos(), var47.getDirection(), var47.getLocation())) == null
                            ? null
                            : (ㅤ࣬ࣷࣾ)MonitorClient.ㅤࣺ࣬ࣾ.ㅤ࣮࣭ࣺ(var50.anchor(), var50.side()).get(var50.card().id());
                        int var10 = var50 == null ? -1 : var50.ㅤࣺ࣬ࣾ(var9);
                        if (var50 != null && (var10 >= 0 || var50.ㅤࣦࣵࣥ(var9))) {
                            var4 = MonitorClient.ㅤࣦࣵࣥ(var50.anchor(), var50.side());
                            var6 = var50.card().id();
                            var7 = var10;
                        }
                    }

                    Vec3 var48 = var0.getCamera().getPosition();
                    PoseStack var51 = var0.getPoseStack();
                    Frustum var52 = var0.getFrustum();
                    LongIterator var53 = var3.iterator();

                    while (var53.hasNext()) {
                        long var12 = var53.nextLong();
                        MutableBlockPos var45 = ㅤࣦࣨࣻ.set(Math.floorDiv(var12, 6));
                        Direction var49 = MonitorClient.ㅤࣺ࣬ࣾ(var12);
                        BlockEntity var11;
                        ㅤ࣯࣮ࣽ var55;
                        if (var2.isLoaded(var45)
                            && (var11 = var2.getBlockEntity(var45)) instanceof ㅤ࣭ࣧ࣫
                            && (var55 = (var11 = var11).ㅤࣦࣵࣥ(var49)) != null
                            && var55.ㅤࣲࣦࣻ()) {
                            ㅤࣰࣩࣧ var14;
                            Direction var15 = (var14 = ㅤࣺ࣬ࣾ[(var49.get3DDataValue() << 2) + (var55.ㅤࣹࣳࣷ & 3)]).ㅤ࣮࣭ࣺ();
                            Direction var56 = var14.ㅤࣺ࣬ࣾ();
                            int var16 = var45.getX() + var15.getStepX() * (var55.ㅤ࣭ࣩࣶ - 1) + var56.getStepX() * (var55.ㅤࣹࣦ࣪ - 1);
                            int var17 = var45.getY() + var15.getStepY() * (var55.ㅤ࣭ࣩࣶ - 1) + var56.getStepY() * (var55.ㅤࣹࣦ࣪ - 1);
                            int var18 = var45.getZ() + var15.getStepZ() * (var55.ㅤ࣭ࣩࣶ - 1) + var56.getStepZ() * (var55.ㅤࣹࣦ࣪ - 1);
                            double var19 = Math.min(var45.getX(), var16);
                            double var21 = Math.min(var45.getY(), var17);
                            double var23 = Math.min(var45.getZ(), var18);
                            double var25 = Math.max(var45.getX(), var16) + 1;
                            double var27 = Math.max(var45.getY(), var17) + 1;
                            double var29 = Math.max(var45.getZ(), var18) + 1;
                            double var31 = Math.max(32, Math.max(var55.ㅤ࣭ࣩࣶ, var55.ㅤࣹࣦ࣪) * 6);
                            double var33 = Math.max(Math.max(var19 - var48.x, var48.x - var25), 0.0);
                            double var35 = Math.max(Math.max(var21 - var48.y, var48.y - var27), 0.0);
                            double var37 = Math.max(Math.max(var23 - var48.z, var48.z - var29), 0.0);
                            if (!(var33 * var33 + var35 * var35 + var37 * var37 > var31 * var31)
                                && (var52 == null || var52.isVisible(new AABB(var19, var21, var23, var25, var27, var29)))) {
                                double var39 = var45.getX() + 0.5 + var49.getStepX() * 0.5024999999441206 - var15.getStepX() * 0.5 - var56.getStepX() * 0.5;
                                double var41 = var45.getY() + 0.5 + var49.getStepY() * 0.5024999999441206 - var15.getStepY() * 0.5 - var56.getStepY() * 0.5;
                                double var43 = var45.getZ() + 0.5 + var49.getStepZ() * 0.5024999999441206 - var15.getStepZ() * 0.5 - var56.getStepZ() * 0.5;
                                if (!((var48.x - var39) * var49.getStepX() + (var48.y - var41) * var49.getStepY() + (var48.z - var43) * var49.getStepZ() <= 0.0)
                                    )
                                 {
                                    var51.pushPose();
                                    var51.translate(var39 - var48.x, var41 - var48.y, var43 - var48.z);
                                    var51.mulPoseMatrix(
                                        ㅤ࣮࣭ࣺ.set(
                                            var15.getStepX(),
                                            var15.getStepY(),
                                            var15.getStepZ(),
                                            0.0F,
                                            var56.getStepX(),
                                            var56.getStepY(),
                                            var56.getStepZ(),
                                            0.0F,
                                            var49.getStepX(),
                                            var49.getStepY(),
                                            var49.getStepZ(),
                                            0.0F,
                                            0.0F,
                                            0.0F,
                                            0.0F,
                                            1.0F
                                        )
                                    );
                                    MonitorClient.ㅤ࣯ࣩࣥ var46 = MonitorClient.ㅤࣺ࣬ࣾ.ㅤࣺ࣬ࣾ(var45, var49);
                                    ㅤࣹࣦࣥ.ㅤࣦࣵࣥ(
                                        var12,
                                        var55.ㅤ࣮ࣽࣨ,
                                        var46.ㅤࣦࣵࣥ,
                                        var46.ㅤࣺ࣬ࣾ,
                                        var12 == var4 ? var6 : -1,
                                        var12 == var4 ? var7 : -1,
                                        var55.ㅤ࣭ࣩࣶ << 2,
                                        var55.ㅤࣹࣦ࣪ << 2,
                                        var51,
                                        var55.ㅤ࣭ࣩࣶ,
                                        var55.ㅤࣹࣦ࣪
                                    );
                                    var51.popPose();
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    static {
        Direction[] var0;
        int var1 = (var0 = Direction.values()).length;

        for (int var2 = 0; var2 < var1; var2++) {
            Direction var3 = var0[var2];

            for (int var4 = 0; var4 < 4; var4++) {
                ㅤࣺ࣬ࣾ[(var3.get3DDataValue() << 2) + var4] = ㅤࣰࣩࣧ.ㅤࣦࣵࣥ(var3, var4);
            }
        }
    }
}
