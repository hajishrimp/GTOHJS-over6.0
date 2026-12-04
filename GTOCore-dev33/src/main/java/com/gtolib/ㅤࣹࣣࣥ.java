package com.gtolib;

import com.gtocore.client.renderer.RenderHelper;
import com.gtolib.drone.client.DroneClient;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.Tesselator;
import com.mojang.blaze3d.vertex.VertexFormat.Mode;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.client.renderer.MultiBufferSource.BufferSource;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.client.event.RenderLevelStageEvent;
import net.minecraftforge.client.event.RenderLevelStageEvent.Stage;
import org.joml.Matrix3f;
import org.joml.Matrix4f;

final class ㅤࣹࣣࣥ {
    private static final float[] ㅤࣦࣵࣥ = new float[97];
    private static final float[] ㅤࣺ࣬ࣾ = new float[97];

    private ㅤࣹࣣࣥ() {
    }

    static void ㅤࣦࣵࣥ(RenderLevelStageEvent var0) {
        if (DroneClient.ㅤࣺ࣬ࣾ() && var0.getStage() == Stage.AFTER_TRIPWIRE_BLOCKS) {
            Minecraft var1;
            if ((var1 = Minecraft.getInstance()).level != null) {
                PoseStack var2 = var0.getPoseStack();
                Camera var3 = var0.getCamera();
                if (DroneClient.ㅤࣦࣨࣻ() != ㅤࣲ࣭࣫.OBSERVE) {
                    if (DroneClient.ㅤࣦࣨࣻ() == ㅤࣲ࣭࣫.MODEL) {
                        BlockPos var19 = DroneClient.ㅤࣹ࣪ࣵ();
                        BlockPos var22 = DroneClient.ㅤ࣫ࣼࣴ();
                        BlockPos var28;
                        if ((var28 = DroneClient.ㅤࣱࣾࣧ()) != null) {
                            RenderHelper.highlightBlock(var3, var2, 1.0F, 1.0F, 1.0F, var28, var28);
                        }

                        if (var19 != null) {
                            RenderHelper.highlightBlock(var3, var2, 0.2F, 1.0F, 0.3F, var19, var19);
                        }

                        if (var22 != null) {
                            RenderHelper.highlightBlock(var3, var2, 1.0F, 0.5F, 0.1F, var22, var22);
                        }

                        ㅤࣱࣣ࣪ var23;
                        if ((var23 = DroneClient.ㅤ࣮ࣽࣨ()) != null) {
                            int var29 = var23.ㅤࣹࣳࣷ() + 1;
                            if (!var23.circle()) {
                                RenderHelper.highlightBox(
                                    var3,
                                    var2,
                                    0.2F,
                                    0.65F,
                                    1.0F,
                                    0.08F,
                                    0.2F,
                                    0.65F,
                                    1.0F,
                                    0.8F,
                                    2.0F,
                                    true,
                                    var23.ㅤ࣮࣭ࣺ(),
                                    var23.ㅤࣥࣼࣷ(),
                                    var23.ㅤ࣯ࣴ࣪(),
                                    var23.ㅤࣦࣨࣻ() + 1,
                                    var29,
                                    var23.ㅤࣱࣳࣥ() + 1
                                );
                            } else {
                                Vec3 var26 = var3.getPosition();
                                double var10 = var19.getX() + 0.5 - var26.x;
                                double var12 = var19.getZ() + 0.5 - var26.z;
                                float var20 = (float)(var23.ㅤࣥࣼࣷ() - var26.y);
                                float var27 = var29 - var23.ㅤࣥࣼࣷ();
                                float var24 = (float)Math.max(0.5, var23.ㅤࣺ࣬ࣾ());
                                RenderSystem.enableBlend();
                                RenderSystem.defaultBlendFunc();
                                RenderSystem.disableCull();
                                RenderSystem.disableDepthTest();
                                RenderSystem.depthMask(false);
                                RenderSystem.setShader(GameRenderer::getPositionColorShader);
                                BufferBuilder var30;
                                (var30 = Tesselator.getInstance().getBuilder()).begin(Mode.TRIANGLES, DefaultVertexFormat.POSITION_COLOR);
                                RenderHelper.renderCylinder(var2, var30, (float)var10, var20, (float)var12, var24, var27, 96, 0.2F, 0.65F, 1.0F, 0.12F);
                                Tesselator.getInstance().end();
                                RenderSystem.setShader(GameRenderer::getRendertypeLinesShader);
                                RenderSystem.lineWidth(2.0F);
                                var30.begin(Mode.LINES, DefaultVertexFormat.POSITION_COLOR_NORMAL);
                                Matrix4f var5 = var2.last().pose();
                                Matrix3f var25 = var2.last().normal();

                                for (int var6 = 0; var6 < 96; var6++) {
                                    float var7 = (float)(var10 + ㅤࣦࣵࣥ[var6] * var24);
                                    float var8 = (float)(var12 + ㅤࣺ࣬ࣾ[var6] * var24);
                                    float var9 = (float)(var10 + ㅤࣦࣵࣥ[var6 + 1] * var24);
                                    float var14 = (float)(var12 + ㅤࣺ࣬ࣾ[var6 + 1] * var24);
                                    float var15 = var9 - var7;
                                    float var16 = var14 - var8;
                                    float var17;
                                    if ((var17 = (float)Math.sqrt(var15 * var15 + var16 * var16)) != 0.0F) {
                                        var30.vertex(var5, var7, var20, var8)
                                            .color(0.2F, 0.65F, 1.0F, 0.8F)
                                            .normal(var25, var15 / var17, 0.0F, var16 / var17)
                                            .endVertex();
                                        var30.vertex(var5, var9, var20, var14)
                                            .color(0.2F, 0.65F, 1.0F, 0.8F)
                                            .normal(var25, var15 / var17, 0.0F, var16 / var17)
                                            .endVertex();
                                        var30.vertex(var5, var7, var20 + var27, var8)
                                            .color(0.2F, 0.65F, 1.0F, 0.8F)
                                            .normal(var25, var15 / var17, 0.0F, var16 / var17)
                                            .endVertex();
                                        var30.vertex(var5, var9, var20 + var27, var14)
                                            .color(0.2F, 0.65F, 1.0F, 0.8F)
                                            .normal(var25, var15 / var17, 0.0F, var16 / var17)
                                            .endVertex();
                                        if (var6 % 12 == 0) {
                                            var30.vertex(var5, var7, var20, var8).color(0.2F, 0.65F, 1.0F, 0.8F).normal(var25, 0.0F, 1.0F, 0.0F).endVertex();
                                            var30.vertex(var5, var7, var20 + var27, var8)
                                                .color(0.2F, 0.65F, 1.0F, 0.8F)
                                                .normal(var25, 0.0F, 1.0F, 0.0F)
                                                .endVertex();
                                        }
                                    }
                                }

                                Tesselator.getInstance().end();
                                RenderSystem.lineWidth(1.0F);
                                RenderSystem.enableCull();
                                RenderSystem.depthMask(true);
                                RenderSystem.enableDepthTest();
                                RenderSystem.disableBlend();
                            }
                        }
                    }
                } else {
                    ㅤࣲࣩࣧ.ㅤࣦࣵࣥ(var0);
                    BufferSource var18 = var1.renderBuffers().bufferSource();

                    for (DroneClient.ㅤࣩࣸࣻ var4 : DroneClient.ㅤࣥࣼࣷ()) {
                        RenderHelper.highlightBox(
                            var3,
                            var2,
                            0.3F,
                            0.9F,
                            1.0F,
                            0.12F,
                            0.2F,
                            0.8F,
                            1.0F,
                            0.85F,
                            2.0F,
                            true,
                            var4.minX(),
                            var4.minY(),
                            var4.minZ(),
                            var4.maxX(),
                            var4.maxY(),
                            var4.maxZ()
                        );
                        RenderHelper.renderSeeThroughText(
                            var3, var2, (var4.minX() + var4.maxX()) * 0.5, var4.maxY() + 0.5, (var4.minZ() + var4.maxZ()) * 0.5, -10035713, var4.name(), var18
                        );
                    }

                    var18.endBatch();
                }
            }
        }
    }

    static {
        for (int var0 = 0; var0 <= 96; var0++) {
            ㅤࣦࣵࣥ[var0] = (float)Math.cos(var0 * 3.141592653589793 / 48.0);
            ㅤࣺ࣬ࣾ[var0] = (float)Math.sin(var0 * 3.141592653589793 / 48.0);
        }
    }
}
