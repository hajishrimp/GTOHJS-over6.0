package com.gtolib;

import com.gtolib.api.client.IrisState;
import com.gtolib.implant.client.ImplantClient;
import com.mojang.blaze3d.pipeline.TextureTarget;
import com.mojang.blaze3d.platform.GlStateManager;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.BufferUploader;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.Tesselator;
import com.mojang.blaze3d.vertex.VertexSorting;
import com.mojang.blaze3d.vertex.VertexFormat.Mode;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectLinkedOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectMap.Entry;
import it.unimi.dsi.fastutil.objects.ObjectBidirectionalIterator;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import java.util.Iterator;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.MultiBufferSource.BufferSource;
import net.minecraft.network.chat.Component;
import net.minecraft.util.Mth;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import org.joml.Matrix4f;
import org.joml.Vector4f;
import org.lwjgl.opengl.GL11;

@OnlyIn(Dist.CLIENT)
public final class ㅤࣹࣦࣥ {
    private static final Long2ObjectLinkedOpenHashMap<ㅤࣹࣦࣥ.ㅤࣩࣸࣻ> ㅤࣦࣵࣥ = new Long2ObjectLinkedOpenHashMap();
    private static final BufferSource ㅤࣺ࣬ࣾ = MultiBufferSource.immediate(new BufferBuilder(256));
    private static final Component ㅤ࣮࣭ࣺ = Component.translatable("gtocore.monitor.screen.empty");
    private static final int ㅤࣦࣨࣻ = 4194304;
    private static final int ㅤ࣯ࣴ࣪ = 25165824;
    private static final int ㅤࣱࣳࣥ = 4;
    private static final int[] ㅤࣥࣼࣷ = new int[4];
    private static final Matrix4f ㅤࣹࣳࣷ = new Matrix4f();
    private static final Vector4f ㅤࣲ࣯ࣣ = new Vector4f();
    private static int ㅤࣲࣦࣻ;
    private static long ㅤ࣭ࣤࣳ;
    private static int ㅤࣰࣥࣳ;

    private ㅤࣹࣦࣥ() {
    }

    public static void ㅤࣦࣵࣥ() {
        ㅤ࣭ࣤࣳ++;
        ㅤࣰࣥࣳ = 0;
    }

    private static boolean ㅤࣦࣵࣥ(ㅤࣺࣣࣻ var0) {
        Iterator var2 = var0.ㅤ࣭ࣤࣳ.iterator();

        while (var2.hasNext()) {
            if (((ㅤࣺࣣࣻ.ㅤࣩࣸࣻ)var2.next()).ㅤࣺ࣬ࣾ()) {
                return true;
            }
        }

        return false;
    }

    public static void ㅤࣦࣵࣥ(
        long var0, ㅤࣺࣣࣻ var2, Int2ObjectMap<ㅤ࣬ࣷࣾ> var3, int var4, int var5, int var6, int var7, int var8, PoseStack var9, float var10, float var11
    ) {
        var7 *= 40;
        var8 *= 40;
        float var12 = ㅤࣦࣵࣥ(var9, var10, var11, var7, var8);
        ㅤࣹࣦࣥ.ㅤࣩࣸࣻ var13;
        boolean var14;
        if ((
                var14 = (var13 = (ㅤࣹࣦࣥ.ㅤࣩࣸࣻ)ㅤࣦࣵࣥ.getAndMoveToLast(var0)) == null
                    || var12 > var13.ㅤࣺ࣬ࣾ
                    || var12 <= var13.ㅤࣺ࣬ࣾ / 4.0F
                    || var13.ㅤࣦࣵࣥ.width != Math.max(1, Math.round(var7 * var13.ㅤࣺ࣬ࣾ))
                    || var13.ㅤࣦࣵࣥ.height != Math.max(1, Math.round(var8 * var13.ㅤࣺ࣬ࣾ))
            )
            && ㅤࣰࣥࣳ >= 4) {
            if (var13 == null) {
                return;
            }

            var14 = 0;
        }

        if (var14) {
            var14 = GL11.glGetInteger(36006);
            int var15 = GL11.glGetInteger(36010);
            GL11.glGetIntegerv(2978, ㅤࣥࣼࣷ);
            int var16 = ㅤࣥࣼࣷ[0];
            int var17 = ㅤࣥࣼࣷ[1];
            int var18 = ㅤࣥࣼࣷ[2];
            int var19 = ㅤࣥࣼࣷ[3];
            boolean var20 = IrisState.mainBound();
            if (var13 != null) {
                ㅤࣲࣦࣻ = ㅤࣲࣦࣻ - var13.ㅤࣦࣵࣥ.width * var13.ㅤࣦࣵࣥ.height;
                var13.ㅤࣦࣵࣥ.destroyBuffers();
            }

            boolean var21 = GL11.glIsEnabled(2929);
            int var22 = Math.max(1, Math.round(var7 * var12));
            int var23 = Math.max(1, Math.round(var8 * var12));
            var13 = new ㅤࣹࣦࣥ.ㅤࣩࣸࣻ(var22, var23, var12);
            ㅤࣦࣵࣥ.put(var0, var13);
            ㅤࣲࣦࣻ += var22 * var23;
            ㅤ࣮࣭ࣺ();
            GlStateManager._glBindFramebuffer(36008, var15);
            GlStateManager._glBindFramebuffer(36009, var14);
            IrisState.restoreMainBound(var20);
            RenderSystem.viewport(var16, var17, var18, var19);
            if (var21) {
                RenderSystem.enableDepthTest();
            } else {
                RenderSystem.disableDepthTest();
            }
        }

        var13.ㅤࣲ࣯ࣣ = ㅤ࣭ࣤࣳ;
        var14 = ㅤࣦࣥࣼ.ㅤࣦࣵࣥ();
        if (var13.ㅤࣹࣳࣷ != var14 && !ㅤࣦࣵࣥ(var2)) {
            var13.ㅤࣹࣳࣷ = var14;
        }

        int var28 = ImplantClient.ㅤ࣮࣭ࣺ();
        if ((var13.ㅤ࣮࣭ࣺ != var2.ㅤࣥࣼࣷ || var13.ㅤࣦࣨࣻ != var4 || var13.ㅤ࣯ࣴ࣪ != var5 || var13.ㅤࣱࣳࣥ != var6 || var13.ㅤࣥࣼࣷ != var28 || var13.ㅤࣹࣳࣷ != var14)
            && ㅤࣰࣥࣳ < 4) {
            ㅤࣰࣥࣳ++;
            ㅤࣦࣵࣥ(var13, var2, var3, var5, var6, var7, var8);
            var13.ㅤࣱࣳࣥ = var6;
            var13.ㅤࣥࣼࣷ = var28;
            var13.ㅤࣹࣳࣷ = var14;
            var13.ㅤ࣮࣭ࣺ = var2.ㅤࣥࣼࣷ;
            var13.ㅤࣦࣨࣻ = var4;
            var13.ㅤ࣯ࣴ࣪ = var5;
        }

        boolean var29 = GL11.glIsEnabled(3042);
        RenderSystem.enableBlend();
        RenderSystem.disableCull();
        RenderSystem.defaultBlendFunc();
        RenderSystem.enablePolygonOffset();
        RenderSystem.polygonOffset(-1.0F, -10.0F);
        RenderSystem.setShaderTexture(0, var13.ㅤࣦࣵࣥ.getColorTextureId());
        RenderSystem.setShader(GameRenderer::getPositionTexShader);
        BufferBuilder var30;
        (var30 = Tesselator.getInstance().getBuilder()).begin(Mode.QUADS, DefaultVertexFormat.POSITION_TEX);
        Matrix4f var31 = var9.last().pose();
        float var32 = 0.01875F;
        float var33 = 0.01875F / var10;
        float var34 = 1.0F - var33;
        float var35 = var32 / var11;
        float var36 = 1.0F - var35;
        var30.vertex(var31, var32, var32, 0.0F).uv(var33, var36).endVertex();
        var30.vertex(var31, var32, var11 - var32, 0.0F).uv(var33, var35).endVertex();
        var30.vertex(var31, var10 - var32, var11 - var32, 0.0F).uv(var34, var35).endVertex();
        var30.vertex(var31, var10 - var32, var32, 0.0F).uv(var34, var36).endVertex();
        BufferUploader.drawWithShader(var30.end());
        RenderSystem.polygonOffset(0.0F, 0.0F);
        RenderSystem.disablePolygonOffset();
        RenderSystem.enableCull();
        if (!var29) {
            RenderSystem.disableBlend();
        }
    }

    private static void ㅤ࣮࣭ࣺ() {
        ObjectBidirectionalIterator var0 = ㅤࣦࣵࣥ.long2ObjectEntrySet().iterator();

        Entry var1;
        while ((ㅤࣲࣦࣻ > 25165824 || ㅤࣦࣵࣥ.size() > 24) && var0.hasNext() && ((ㅤࣹࣦࣥ.ㅤࣩࣸࣻ)(var1 = (Entry)var0.next()).getValue()).ㅤࣲ࣯ࣣ < ㅤ࣭ࣤࣳ - 1L) {
            ㅤࣲࣦࣻ = ㅤࣲࣦࣻ - ((ㅤࣹࣦࣥ.ㅤࣩࣸࣻ)var1.getValue()).ㅤࣦࣵࣥ.width * ((ㅤࣹࣦࣥ.ㅤࣩࣸࣻ)var1.getValue()).ㅤࣦࣵࣥ.height;
            ((ㅤࣹࣦࣥ.ㅤࣩࣸࣻ)var1.getValue()).ㅤࣦࣵࣥ.destroyBuffers();
            var0.remove();
        }
    }

    public static void ㅤࣦࣵࣥ(long var0) {
        ㅤࣹࣦࣥ.ㅤࣩࣸࣻ var3;
        if ((var3 = (ㅤࣹࣦࣥ.ㅤࣩࣸࣻ)ㅤࣦࣵࣥ.remove(var0)) != null) {
            ㅤࣲࣦࣻ = ㅤࣲࣦࣻ - var3.ㅤࣦࣵࣥ.width * var3.ㅤࣦࣵࣥ.height;
            int var1 = GL11.glGetInteger(36006);
            int var2 = GL11.glGetInteger(36010);
            var3.ㅤࣦࣵࣥ.destroyBuffers();
            GlStateManager._glBindFramebuffer(36008, var2);
            GlStateManager._glBindFramebuffer(36009, var1);
        }
    }

    public static void ㅤࣺ࣬ࣾ() {
        if (!ㅤࣦࣵࣥ.isEmpty()) {
            int var0 = GL11.glGetInteger(36006);
            int var1 = GL11.glGetInteger(36010);
            ObjectIterator var2 = ㅤࣦࣵࣥ.values().iterator();

            while (var2.hasNext()) {
                ((ㅤࣹࣦࣥ.ㅤࣩࣸࣻ)var2.next()).ㅤࣦࣵࣥ.destroyBuffers();
            }

            ㅤࣦࣵࣥ.clear();
            ㅤࣲࣦࣻ = 0;
            GlStateManager._glBindFramebuffer(36008, var1);
            GlStateManager._glBindFramebuffer(36009, var0);
        }
    }

    private static float ㅤࣦࣵࣥ(PoseStack var0, float var1, float var2, int var3, int var4) {
        float var5 = Math.min(
            (float)Math.min(4096, RenderSystem.maxSupportedTextureSize()) / Math.max(var3, var4), (float)Math.sqrt(4194304.0 / ((double)var3 * var4))
        );
        GL11.glGetIntegerv(2978, ㅤࣥࣼࣷ);
        ㅤࣹࣳࣷ.set(RenderSystem.getProjectionMatrix()).mul(RenderSystem.getModelViewMatrix()).mul(var0.last().pose());
        float var12 = 0.25F;

        for (int var6 = 0; var6 < 4; var6++) {
            ㅤࣲ࣯ࣣ.set((var6 & 1) == 0 ? 0.0F : var1, (var6 & 2) == 0 ? 0.0F : var2, 0.0F, 1.0F).mul(ㅤࣹࣳࣷ);
            if (ㅤࣲ࣯ࣣ.w <= 0.05F) {
                return Math.min(var5, 1.0F);
            }

            float var7 = 1.0F / ㅤࣲ࣯ࣣ.w;
            float var8 = ㅤࣲ࣯ࣣ.x * var7;
            float var9 = ㅤࣲ࣯ࣣ.y * var7;
            float var10 = (ㅤࣹࣳࣷ.m00() - var8 * ㅤࣹࣳࣷ.m03()) * var7 * ㅤࣥࣼࣷ[2] / 2.0F;
            float var11 = (ㅤࣹࣳࣷ.m01() - var9 * ㅤࣹࣳࣷ.m03()) * var7 * ㅤࣥࣼࣷ[3] / 2.0F;
            var8 = (ㅤࣹࣳࣷ.m10() - var8 * ㅤࣹࣳࣷ.m13()) * var7 * ㅤࣥࣼࣷ[2] / 2.0F;
            var7 = (ㅤࣹࣳࣷ.m11() - var9 * ㅤࣹࣳࣷ.m13()) * var7 * ㅤࣥࣼࣷ[3] / 2.0F;
            var12 = Math.max(Math.max(var12, 2.0F * (float)Math.hypot(var10, var11) * var1 / var3), 2.0F * (float)Math.hypot(var8, var7) * var2 / var4);
        }

        float var13 = var12 >= 1.0F ? Mth.smallestEncompassingPowerOfTwo(Mth.ceil(var12)) : (var12 > 0.5F ? 1.0F : 0.5F);
        return Math.min(var5, var13);
    }

    private static void ㅤࣦࣵࣥ(ㅤࣹࣦࣥ.ㅤࣩࣸࣻ var0, ㅤࣺࣣࣻ var1, Int2ObjectMap<ㅤ࣬ࣷࣾ> var2, int var3, int var4, int var5, int var6) {
        TextureTarget var7 = var0.ㅤࣦࣵࣥ;
        int[] var8 = new int[4];
        GL11.glGetIntegerv(2978, var8);
        int var9 = GL11.glGetInteger(36006);
        int var10 = GL11.glGetInteger(36010);
        boolean var11 = GL11.glIsEnabled(2929);
        boolean var12 = GL11.glGetBoolean(2930);
        boolean var13 = IrisState.mainBound();
        float var14 = RenderSystem.getShaderFogStart();
        float var15 = RenderSystem.getShaderFogEnd();
        VertexSorting var16 = RenderSystem.getVertexSorting();
        Matrix4f var17 = new Matrix4f(RenderSystem.getProjectionMatrix());
        PoseStack var18;
        (var18 = RenderSystem.getModelViewStack()).pushPose();

        try {
            int var19 = -16053234;
            var7.setClearColor((var19 >> 16 & 0xFF) / 255.0F, (var19 >> 8 & 0xFF) / 255.0F, (var19 & 0xFF) / 255.0F, 1.0F);
            var7.clear(Minecraft.ON_OSX);
            var7.bindWrite(false);
            RenderSystem.viewport(0, 0, var7.width, var7.height);
            RenderSystem.disableDepthTest();
            RenderSystem.setShaderFogStart(1.0E9F);
            RenderSystem.setShaderFogEnd(2.0E9F);
            RenderSystem.setProjectionMatrix(new Matrix4f().setOrtho(0.0F, var7.width, var7.height, 0.0F, 1000.0F, 21000.0F), VertexSorting.ORTHOGRAPHIC_Z);
            var18.setIdentity();
            var18.translate(0.0F, 0.0F, -11000.0F);
            RenderSystem.applyModelViewMatrix();
            GuiGraphics var30;
            (var30 = new GuiGraphics(Minecraft.getInstance(), ㅤࣺ࣬ࣾ)).pose().scale(var0.ㅤࣺ࣬ࣾ, var0.ㅤࣺ࣬ࣾ, 1.0F);
            int var29 = var5 / 40;
            var19 = var6 / 40;

            for (int var20 = 0; var20 < 2; var20++) {
                Iterator var21 = var1.ㅤ࣭ࣤࣳ.iterator();

                while (var21.hasNext()) {
                    ㅤࣺࣣࣻ.ㅤࣩࣸࣻ var22;
                    if ((var22 = (ㅤࣺࣣࣻ.ㅤࣩࣸࣻ)var21.next()).ㅤࣦࣵࣥ() == (var20 == 0) && var22.ㅤࣦࣵࣥ(var29, var19)) {
                        int var23 = ㅤࣲࣦ࣫.ㅤࣦࣵࣥ(var22.x());
                        int var24 = ㅤࣲࣦ࣫.ㅤࣦࣵࣥ(var22.y());
                        int var25 = ㅤࣲࣦ࣫.ㅤࣦࣵࣥ(var22.x() + var22.w(), var29);
                        int var26 = ㅤࣲࣦ࣫.ㅤࣦࣵࣥ(var22.y() + var22.h(), var19);
                        ㅤࣲࣦ࣫.ㅤࣦࣵࣥ(var30, var22, (ㅤ࣬ࣷࣾ)var2.get(var22.id()), var23, var24, var25 - var23, var26 - var24, false, false);
                        if (var22.id() == var3) {
                            ㅤࣲࣦ࣫.ㅤࣦࣵࣥ(var30, var22, (ㅤ࣬ࣷࣾ)var2.get(var22.id()), var4, var23, var24, var25 - var23, var26 - var24);
                        }
                    }
                }
            }

            if (var1.ㅤ࣭ࣤࣳ.isEmpty()) {
                ㅤࣲࣦ࣫.ㅤࣦࣵࣥ(var30, ㅤ࣮࣭ࣺ, 0, 0, var5, var6);
            }

            var30.flush();
        } finally {
            var18.popPose();
            RenderSystem.applyModelViewMatrix();
            RenderSystem.setProjectionMatrix(var17, var16);
            RenderSystem.setShaderFogStart(var14);
            RenderSystem.setShaderFogEnd(var15);
            GlStateManager._glBindFramebuffer(36008, var10);
            GlStateManager._glBindFramebuffer(36009, var9);
            IrisState.restoreMainBound(var13);
            RenderSystem.viewport(var8[0], var8[1], var8[2], var8[3]);
            RenderSystem.depthMask(var12);
            if (var11) {
                RenderSystem.enableDepthTest();
            } else {
                RenderSystem.disableDepthTest();
            }
        }
    }

    static final class ㅤࣩࣸࣻ {
        final TextureTarget ㅤࣦࣵࣥ;
        final float ㅤࣺ࣬ࣾ;
        int ㅤ࣮࣭ࣺ = -2147483648;
        int ㅤࣦࣨࣻ = -2147483648;
        int ㅤ࣯ࣴ࣪ = -1;
        int ㅤࣱࣳࣥ = -1;
        int ㅤࣥࣼࣷ = -2147483648;
        int ㅤࣹࣳࣷ = -2147483648;
        long ㅤࣲ࣯ࣣ;

        ㅤࣩࣸࣻ(int var1, int var2, float var3) {
            this.ㅤࣦࣵࣥ = new TextureTarget(var1, var2, false, Minecraft.ON_OSX);
            this.ㅤࣦࣵࣥ.setFilterMode(9728);
            this.ㅤࣺ࣬ࣾ = var3;
        }
    }
}
