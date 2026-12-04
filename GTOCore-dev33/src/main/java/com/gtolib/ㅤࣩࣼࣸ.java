package com.gtolib;

import com.gtolib.api.beam.Beam;
import com.gtolib.api.beam.BeamManager;
import com.gtolib.api.beam.BeamProperties;
import com.mojang.blaze3d.platform.GlStateManager.DestFactor;
import com.mojang.blaze3d.platform.GlStateManager.SourceFactor;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.Tesselator;
import com.mojang.blaze3d.vertex.VertexFormat.Mode;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import java.util.Collection;
import java.util.Iterator;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.client.event.RenderLevelStageEvent;
import net.minecraftforge.client.event.RenderLevelStageEvent.Stage;
import net.minecraftforge.common.MinecraftForge;
import org.jetbrains.annotations.Nullable;
import org.joml.Matrix4f;

@OnlyIn(Dist.CLIENT)
public final class ㅤࣩࣼࣸ {
    private static final int[] ㅤࣦࣵࣥ = new int[]{300, 425, 550, 675, 800};
    private static final int[] ㅤࣺ࣬ࣾ = new int[]{8388863, 255, 65280, 16776960, 16711680};
    private static final double ㅤ࣮࣭ࣺ = 1.0E-12;
    private static boolean ㅤࣦࣨࣻ;

    private ㅤࣩࣼࣸ() {
    }

    public static synchronized void ㅤࣦࣵࣥ() {
        if (!ㅤࣦࣨࣻ) {
            ㅤࣦࣨࣻ = true;
            MinecraftForge.EVENT_BUS.addListener(ㅤࣩࣼࣸ::ㅤࣦࣵࣥ);
        }
    }

    private static void ㅤࣦࣵࣥ(RenderLevelStageEvent var0) {
        if (var0.getStage() == Stage.AFTER_TRANSLUCENT_BLOCKS) {
            ClientLevel var1;
            if ((var1 = Minecraft.getInstance().level) != null) {
                BeamManager var10;
                if ((var10 = BeamManager.getIfPresent(var1)) != null) {
                    Collection var11;
                    if (!(var11 = var10.ㅤ࣮࣭ࣺ()).isEmpty()) {
                        PoseStack var2 = var0.getPoseStack();
                        Vec3 var3 = var0.getCamera().getPosition();
                        var2.pushPose();
                        var2.translate(-var3.x, -var3.y, -var3.z);
                        RenderSystem.enableBlend();
                        RenderSystem.blendFunc(SourceFactor.SRC_ALPHA, DestFactor.ONE);
                        RenderSystem.depthMask(false);
                        RenderSystem.disableCull();
                        RenderSystem.setShader(GameRenderer::getPositionColorShader);
                        BufferBuilder var4;
                        Tesselator var13;
                        (var4 = (var13 = Tesselator.getInstance()).getBuilder()).begin(Mode.QUADS, DefaultVertexFormat.POSITION_COLOR);
                        Matrix4f var5 = var2.last().pose();
                        Iterator var12 = var11.iterator();

                        while (var12.hasNext()) {
                            ㅤࣩࣼࣸ.ㅤ࣯ࣩࣥ[] var6;
                            int var7 = (var6 = ㅤࣦࣵࣥ((Beam)var12.next()).segments).length;

                            for (int var8 = 0; var8 < var7; var8++) {
                                ㅤࣩࣼࣸ.ㅤ࣯ࣩࣥ var9 = var6[var8];
                                if (var0.getFrustum().isVisible(var9.bounds)) {
                                    ㅤࣦࣵࣥ(var5, var4, var9);
                                }
                            }
                        }

                        var13.end();
                        RenderSystem.enableCull();
                        RenderSystem.depthMask(true);
                        RenderSystem.defaultBlendFunc();
                        RenderSystem.disableBlend();
                        var2.popPose();
                    }
                }
            }
        }
    }

    private static void ㅤࣦࣵࣥ(Matrix4f var0, BufferBuilder var1, ㅤࣩࣼࣸ.ㅤ࣯ࣩࣥ var2) {
        ㅤࣦࣵࣥ(var1, var0, var2.startPositive, var2.red, var2.green, var2.blue, var2.startAlpha);
        ㅤࣦࣵࣥ(var1, var0, var2.endPositive, var2.red, var2.green, var2.blue, var2.endAlpha);
        ㅤࣦࣵࣥ(var1, var0, var2.endNegative, var2.red, var2.green, var2.blue, var2.endAlpha);
        ㅤࣦࣵࣥ(var1, var0, var2.startNegative, var2.red, var2.green, var2.blue, var2.startAlpha);
    }

    private static ㅤࣩࣼࣸ.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(Beam var0) {
        Object var1;
        if ((var1 = (ㅤࣩࣼࣸ.ㅤࣩࣸࣻ)var0.ㅤࣰࣥࣳ()) instanceof ㅤࣩࣼࣸ.ㅤࣩࣸࣻ) {
            ㅤࣩࣼࣸ.ㅤࣩࣸࣻ var3;
            return var3 = var1;
        } else {
            var1 = ㅤࣩࣼࣸ.ㅤࣩࣸࣻ.ㅤࣦࣵࣥ(var0);
            var0.ㅤࣦࣵࣥ(var1);
            return var1;
        }
    }

    static double ㅤࣦࣵࣥ(double var0) {
        return Math.log(var0 + 1.0) * 0.025 / 16.0;
    }

    static float ㅤࣺ࣬ࣾ(double var0) {
        return Math.max((float)(0.8 - 0.8 * Math.exp(-var0 * 0.005 / 16.0)), 0.02F);
    }

    private static void ㅤࣦࣵࣥ(BufferBuilder var0, Matrix4f var1, Vec3 var2, float var3, float var4, float var5, float var6) {
        var0.vertex(var1, (float)var2.x, (float)var2.y, (float)var2.z).color(var3, var4, var5, var6).endVertex();
    }

    static Vec3 ㅤࣦࣵࣥ(Vec3 var0, Vec3 var1, float var2) {
        if (Math.abs(var2) <= 1.0E-7F) {
            return var0;
        }

        double var3 = Math.sin(var2);
        double var5 = Math.cos(var2);
        return var0.scale(var5).add(var1.cross(var0).scale(var3)).add(var1.scale(var1.dot(var0) * (1.0 - var5)));
    }

    public static int ㅤࣦࣵࣥ(int var0) {
        if (var0 <= ㅤࣦࣵࣥ[0]) {
            return ㅤࣺ࣬ࣾ[0];
        }

        int var1 = ㅤࣦࣵࣥ.length - 1;
        if (var0 >= ㅤࣦࣵࣥ[var1]) {
            return ㅤࣺ࣬ࣾ[var1];
        }

        for (int var2 = 0; var2 < var1; var2++) {
            int var3 = ㅤࣦࣵࣥ[var2];
            int var4 = ㅤࣦࣵࣥ[var2 + 1];
            if (var0 <= var4) {
                float var5 = (float)(var0 - var3) / (var4 - var3);
                return ㅤࣦࣵࣥ(ㅤࣺ࣬ࣾ[var2], ㅤࣺ࣬ࣾ[var2 + 1], var5);
            }
        }

        return ㅤࣺ࣬ࣾ[var1];
    }

    private static int ㅤࣦࣵࣥ(int var0, int var1, float var2) {
        int var3 = (int)Mth.lerp(var2, var0 >> 16 & 0xFF, var1 >> 16 & 0xFF);
        int var4 = (int)Mth.lerp(var2, var0 >> 8 & 0xFF, var1 >> 8 & 0xFF);
        var0 = (int)Mth.lerp(var2, var0 & 0xFF, var1 & 0xFF);
        return var3 << 16 | var4 << 8 | var0;
    }

    record ㅤ࣯ࣩࣥ(AABB bounds, Vec3 startPositive, Vec3 endPositive, Vec3 endNegative, Vec3 startNegative, float red, float green, float blue, float startAlpha, float endAlpha) {
        ㅤ࣯ࣩࣥ(AABB bounds, Vec3 startPositive, Vec3 endPositive, Vec3 endNegative, Vec3 startNegative, float red, float green, float blue, float startAlpha, float endAlpha) {
            this.bounds = bounds;
            this.startPositive = startPositive;
            this.endPositive = endPositive;
            this.endNegative = endNegative;
            this.startNegative = startNegative;
            this.red = red;
            this.green = green;
            this.blue = blue;
            this.startAlpha = startAlpha;
            this.endAlpha = endAlpha;
        }

        @Nullable
        static ㅤࣩࣼࣸ.ㅤ࣯ࣩࣥ ㅤࣦࣵࣥ(ㅤ࣭࣫ࣤ var0) {
            BeamProperties var1 = var0.ㅤ࣮࣭ࣺ.ㅤࣦࣵࣥ();
            if (var0.ㅤࣩࣴࣻ <= 0.0F) {
                return null;
            } else {
                Vec3 var2 = var0.ㅤ࣮࣭ࣺ.ㅤࣺ࣬ࣾ();
                Vec3 var3 = var0.ㅤࣦࣨࣻ;
                Vec3 var4;
                double var5;
                if ((var5 = (var4 = var0.ㅤࣦࣨࣻ.subtract(var2)).lengthSqr()) <= 1.0E-12) {
                    return null;
                } else {
                    var4 = var4.scale(1.0 / Math.sqrt(var5));
                    double var7;
                    if (Double.isFinite(var7 = ㅤࣩࣼࣸ.ㅤࣦࣵࣥ(var0.ㅤࣩࣴࣻ)) && !(var7 <= 0.0)) {
                        Vec3 var14 = Math.abs(var4.y) < 0.999 ? new Vec3(0.0, 1.0, 0.0) : new Vec3(1.0, 0.0, 0.0);
                        var4 = ㅤࣩࣼࣸ.ㅤࣦࣵࣥ(var4.cross(var14).normalize(), var4, var1.ㅤࣱࣳࣥ).scale(var7);
                        float var9 = ㅤࣩࣼࣸ.ㅤࣺ࣬ࣾ(var0.ㅤࣩࣴࣻ);
                        int var10;
                        float var15 = ((var10 = ㅤࣩࣼࣸ.ㅤࣦࣵࣥ(var1.ㅤ࣯ࣴ࣪)) >> 16 & 0xFF) / 255.0F;
                        float var6 = (var10 >> 8 & 0xFF) / 255.0F;
                        float var11 = (var10 & 0xFF) / 255.0F;
                        return new ㅤࣩࣼࣸ.ㅤ࣯ࣩࣥ(
                            new AABB(var2, var3).inflate(var7),
                            var2.add(var4),
                            var3.add(var4),
                            var3.subtract(var4),
                            var2.subtract(var4),
                            var15,
                            var6,
                            var11,
                            var9,
                            var9
                        );
                    } else {
                        return null;
                    }
                }
            }
        }
    }

    record ㅤࣩࣸࣻ(ㅤࣩࣼࣸ.ㅤ࣯ࣩࣥ[] segments) {
        private ㅤࣩࣸࣻ(ㅤࣩࣼࣸ.ㅤ࣯ࣩࣥ[] segments) {
            this.segments = segments;
        }

        static ㅤࣩࣼࣸ.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(Beam var0) {
            ObjectArrayList var1 = new ObjectArrayList(var0.ㅤࣺ࣬ࣾ().size());

            for (int var2 = 0; var2 < var0.ㅤࣺ࣬ࣾ().size(); var2++) {
                ㅤࣩࣼࣸ.ㅤ࣯ࣩࣥ var3;
                if ((var3 = ㅤࣩࣼࣸ.ㅤ࣯ࣩࣥ.ㅤࣦࣵࣥ((ㅤ࣭࣫ࣤ)var0.ㅤࣺ࣬ࣾ().get(var2))) != null) {
                    var1.add(var3);
                }
            }

            return new ㅤࣩࣼࣸ.ㅤࣩࣸࣻ((ㅤࣩࣼࣸ.ㅤ࣯ࣩࣥ[])var1.toArray(ㅤࣩࣼࣸ.ㅤ࣯ࣩࣥ[]::new));
        }
    }
}
