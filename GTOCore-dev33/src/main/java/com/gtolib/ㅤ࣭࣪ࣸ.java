package com.gtolib;

import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.pipeline.TextureTarget;
import com.mojang.blaze3d.platform.GlStateManager;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.BufferUploader;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.Tesselator;
import com.mojang.blaze3d.vertex.VertexFormat.Mode;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.client.event.ScreenEvent.Closing;
import net.minecraftforge.client.event.ScreenEvent.Render.Pre;
import net.minecraftforge.common.MinecraftForge;
import org.jetbrains.annotations.Nullable;
import org.joml.Matrix4f;
import org.lwjgl.opengl.GL11;

@OnlyIn(Dist.CLIENT)
public final class ㅤ࣭࣪ࣸ {
    @Nullable
    private static Screen ㅤࣦࣵࣥ;
    @Nullable
    private static TextureTarget ㅤࣺ࣬ࣾ;

    private ㅤ࣭࣪ࣸ() {
    }

    public static void ㅤࣦࣵࣥ() {
        MinecraftForge.EVENT_BUS.addListener(ㅤ࣭࣪ࣸ::ㅤࣦࣵࣥ);
        MinecraftForge.EVENT_BUS.addListener(ㅤ࣭࣪ࣸ::ㅤࣦࣵࣥ);
    }

    public static void ㅤࣦࣵࣥ(Screen var0) {
        ㅤࣦࣵࣥ = var0;
    }

    public static boolean ㅤࣺ࣬ࣾ() {
        return ㅤࣦࣵࣥ != null && ㅤࣦࣵࣥ == Minecraft.getInstance().screen;
    }

    public static void ㅤ࣮࣭ࣺ() {
        ㅤࣦࣵࣥ = null;
        if (ㅤࣺ࣬ࣾ != null) {
            ㅤࣺ࣬ࣾ.destroyBuffers();
            ㅤࣺ࣬ࣾ = null;
        }
    }

    private static void ㅤࣦࣵࣥ(Closing var0) {
        if (var0.getScreen() == ㅤࣦࣵࣥ) {
            ㅤ࣮࣭ࣺ();
        }
    }

    private static void ㅤࣦࣵࣥ(Pre var0) {
        if (var0.getScreen() == ㅤࣦࣵࣥ && Minecraft.getInstance().level != null) {
            var0.getGuiGraphics().flush();
            RenderTarget var1 = Minecraft.getInstance().getMainRenderTarget();
            if (ㅤࣺ࣬ࣾ == null) {
                ㅤࣺ࣬ࣾ = new TextureTarget(var1.width, var1.height, false, Minecraft.ON_OSX);
            } else if (ㅤࣺ࣬ࣾ.width != var1.width || ㅤࣺ࣬ࣾ.height != var1.height) {
                ㅤࣺ࣬ࣾ.resize(var1.width, var1.height, Minecraft.ON_OSX);
            }

            GlStateManager._glBindFramebuffer(36008, var1.frameBufferId);
            GlStateManager._glBindFramebuffer(36009, ㅤࣺ࣬ࣾ.frameBufferId);
            GlStateManager._glBlitFrameBuffer(0, 0, var1.width, var1.height, 0, 0, ㅤࣺ࣬ࣾ.width, ㅤࣺ࣬ࣾ.height, 16384, 9728);
            var1.bindWrite(true);
        }
    }

    public static void ㅤࣦࣵࣥ(GuiGraphics var0, int var1, int var2) {
        if (ㅤࣺ࣬ࣾ() && ㅤࣺ࣬ࣾ != null) {
            var0.flush();
            boolean var3 = GL11.glIsEnabled(3042);
            boolean var4 = GL11.glIsEnabled(2929);
            RenderSystem.disableBlend();
            RenderSystem.disableDepthTest();
            RenderSystem.setShader(GameRenderer::getPositionTexShader);
            RenderSystem.setShaderTexture(0, ㅤࣺ࣬ࣾ.getColorTextureId());
            BufferBuilder var5;
            (var5 = Tesselator.getInstance().getBuilder()).begin(Mode.QUADS, DefaultVertexFormat.POSITION_TEX);
            Matrix4f var6 = var0.pose().last().pose();
            var5.vertex(var6, 0.0F, 0.0F, 0.0F).uv(0.0F, 1.0F).endVertex();
            var5.vertex(var6, 0.0F, var2, 0.0F).uv(0.0F, 0.0F).endVertex();
            var5.vertex(var6, var1, var2, 0.0F).uv(1.0F, 0.0F).endVertex();
            var5.vertex(var6, var1, 0.0F, 0.0F).uv(1.0F, 1.0F).endVertex();
            BufferUploader.drawWithShader(var5.end());
            if (var4) {
                RenderSystem.enableDepthTest();
            }

            if (var3) {
                RenderSystem.enableBlend();
            }
        }
    }
}
