package com.gtolib.quest.client.book;

import com.gregtechceu.gtceu.uipro.render.ImageRef;
import com.gregtechceu.gtceu.uipro.render.UIImage;
import com.gtolib.api.quest.QuestIcon;
import com.gtolib.api.quest.QuestTexture;
import com.mojang.blaze3d.platform.Lighting;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.PoseStack.Pose;
import it.unimi.dsi.fastutil.objects.Reference2ByteOpenHashMap;
import it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap;
import java.util.Arrays;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.MultiBufferSource.BufferSource;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.material.Fluid;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.client.extensions.common.IClientFluidTypeExtensions;
import org.jetbrains.annotations.Nullable;
import org.joml.Matrix3f;
import org.joml.Matrix4f;

@OnlyIn(Dist.CLIENT)
public final class QuestIconRenderer {
    private static final float ㅤࣦࣵࣥ = 175.0F;
    private static final float ㅤࣺ࣬ࣾ = 0.8F;
    private static final Reference2ObjectOpenHashMap<QuestTexture, ImageRef> ㅤ࣮࣭ࣺ = new Reference2ObjectOpenHashMap();
    private static final Reference2ObjectOpenHashMap<Fluid, QuestIconRenderer.ㅤࣩࣸࣻ> ㅤࣦࣨࣻ = new Reference2ObjectOpenHashMap();
    private static final Reference2ByteOpenHashMap<Item> ㅤ࣯ࣴ࣪ = new Reference2ByteOpenHashMap();

    private QuestIconRenderer() {
    }

    public static double ㅤࣦࣵࣥ() {
        return Minecraft.getInstance().getWindow().getGuiScale();
    }

    public static float ㅤࣦࣵࣥ(float var0, float var1, double var2) {
        return (float)(Math.round((var0 + var1) * var2) / var2 - var1);
    }

    public static ImageRef ㅤࣦࣵࣥ(QuestTexture var0) {
        ImageRef var1;
        if ((var1 = (ImageRef)ㅤ࣮࣭ࣺ.get(var0)) == null) {
            var1 = var0.ㅤࣺ࣬ࣾ() ? ImageRef.sprite(var0.ㅤࣦࣵࣥ()) : ImageRef.file(var0.ㅤࣦࣵࣥ());
            ㅤ࣮࣭ࣺ.put(var0, var1);
        }

        return var1;
    }

    public static ItemStack ㅤࣦࣵࣥ(QuestIcon var0, long var1) {
        QuestIcon var3;
        return (var3 = var0.ㅤࣦࣵࣥ(var1)).ㅤ࣯ࣴ࣪() ? var3.ㅤࣲࣦࣻ() : ItemStack.EMPTY;
    }

    public static void ㅤࣦࣵࣥ(GuiGraphics var0, QuestIcon var1, float var2, float var3, float var4, long var5) {
        if (!(var4 <= 0.0F) && !var1.ㅤࣦࣨࣻ()) {
            if ((var1 = var1.ㅤࣦࣵࣥ(var5)).ㅤ࣯ࣴ࣪()) {
                ㅤࣦࣵࣥ(var0, var1.ㅤࣲࣦࣻ(), var2, var3, var4);
            } else if (var1.ㅤࣱࣳࣥ()) {
                QuestTexture var9;
                if ((var9 = var1.ㅤ࣭ࣤࣳ()) != null) {
                    UIImage.draw(var0, ㅤࣦࣵࣥ(var9), var2, var3, var4, var4, -1);
                }
            } else {
                QuestIconRenderer.ㅤࣩࣸࣻ var8;
                if (var1.ㅤࣥࣼࣷ() && (var8 = ㅤࣦࣵࣥ(var1.ㅤࣰࣥࣳ())) != null) {
                    UIImage.draw(var0, var8.sprite, var2, var3, var4, var4, var8.argb);
                }
            }
        }
    }

    public static void ㅤࣦࣵࣥ(GuiGraphics var0, QuestIcon var1, float var2, float var3, float var4, long var5, float var7, float var8) {
        PoseStack var9;
        (var9 = var0.pose()).pushPose();
        var9.translate(0.0F, 0.0F, var7);
        var9.last().pose().scale(1.0F, 1.0F, var8 * 0.8F / 175.0F);
        ㅤࣦࣵࣥ(var0, var1, var2, var3, var4, var5);
        var9.popPose();
    }

    static boolean ㅤࣦࣵࣥ(ItemStack var0) {
        Item var1 = var0.getItem();
        byte var2;
        if ((var2 = ㅤ࣯ࣴ࣪.getByte(var1)) != 0) {
            return var2 > 0;
        }

        boolean var3 = !Minecraft.getInstance().getItemRenderer().getModel(var0, null, null, 0).usesBlockLight();
        ㅤ࣯ࣴ࣪.put(var1, (byte)(var3 ? 1 : -1));
        return var3;
    }

    public static void ㅤࣦࣵࣥ(GuiGraphics var0, QuestIcon var1, float var2, float var3, float var4, long var5, int var7) {
        float var8 = Math.max(0, Math.min(100, var7)) / 100.0F;
        var0.flush();
        RenderSystem.setShaderColor(var8, var8, var8, 1.0F);
        ㅤࣦࣵࣥ(var0, var1, var2, var3, var4, var5);
        var0.flush();
        RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
    }

    public static void ㅤࣦࣵࣥ(GuiGraphics var0, ItemStack var1, float var2, float var3, float var4) {
        if (!var1.isEmpty() && !(var4 <= 0.0F)) {
            if (var4 == 16.0F && var2 == (int)var2 && var3 == (int)var3) {
                var0.renderItem(var1, (int)var2, (int)var3);
            } else {
                PoseStack var5;
                (var5 = var0.pose()).pushPose();
                var5.translate(var2, var3, 0.0F);
                var5.scale(var4 / 16.0F, var4 / 16.0F, 1.0F);
                var0.renderItem(var1, 0, 0);
                var5.popPose();
            }
        }
    }

    @Nullable
    private static QuestIconRenderer.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(@Nullable Fluid var0) {
        if (var0 == null) {
            return null;
        }

        QuestIconRenderer.ㅤࣩࣸࣻ var1;
        if ((var1 = (QuestIconRenderer.ㅤࣩࣸࣻ)ㅤࣦࣨࣻ.get(var0)) == null) {
            ResourceLocation var2;
            IClientFluidTypeExtensions var3;
            if ((var2 = (var3 = IClientFluidTypeExtensions.of(var0)).getStillTexture()) == null) {
                return null;
            }

            int var4 = var3.getTintColor();
            var1 = new QuestIconRenderer.ㅤࣩࣸࣻ(ImageRef.sprite(var2), var4 >>> 24 == 0 ? var4 | 0xFF000000 : var4);
            ㅤࣦࣨࣻ.put(var0, var1);
        }

        return var1;
    }

    public static void clearCaches() {
        ㅤ࣮࣭ࣺ.clear();
        ㅤࣦࣨࣻ.clear();
        ㅤ࣯ࣴ࣪.clear();
    }

    @OnlyIn(Dist.CLIENT)
    static final class ㅤ࣮ࣤ࣪ extends GuiGraphics {
        ㅤ࣮ࣤ࣪(Minecraft var1, BufferSource var2) {
            super(var1, var2);
        }

        public void flush() {
        }

        void ㅤࣦࣵࣥ() {
            RenderSystem.disableDepthTest();
            this.bufferSource().endBatch();
            RenderSystem.enableDepthTest();
        }
    }

    @OnlyIn(Dist.CLIENT)
    public static final class ㅤࣩࣶࣤ {
        private final QuestIconRenderer.ㅤ࣯ࣩࣥ ㅤࣦࣵࣥ = new QuestIconRenderer.ㅤ࣯ࣩࣥ();
        private final QuestIconRenderer.ㅤ࣯ࣩࣥ ㅤࣺ࣬ࣾ = new QuestIconRenderer.ㅤ࣯ࣩࣥ();
        @Nullable
        private QuestIconRenderer.ㅤ࣮ࣤ࣪ ㅤ࣮࣭ࣺ;

        public boolean ㅤࣦࣵࣥ(GuiGraphics var1, QuestIcon var2, float var3, float var4, float var5, long var6, float var8, float var9) {
            if (!(var5 <= 0.0F) && !var2.ㅤࣦࣨࣻ()) {
                if (!(var2 = var2.ㅤࣦࣵࣥ(var6)).ㅤ࣯ࣴ࣪()) {
                    return false;
                }

                ItemStack var12;
                if ((var12 = var2.ㅤࣲࣦࣻ()).isEmpty()) {
                    return true;
                }

                PoseStack var10;
                (var10 = var1.pose()).pushPose();
                var10.translate(0.0F, 0.0F, var8);
                var10.last().pose().scale(1.0F, 1.0F, var9 * 0.8F / 175.0F);
                var10.translate(var3, var4, 0.0F);
                var10.scale(var5 / 16.0F, var5 / 16.0F, 1.0F);
                (QuestIconRenderer.ㅤࣦࣵࣥ(var12) ? this.ㅤࣦࣵࣥ : this.ㅤࣺ࣬ࣾ).ㅤࣦࣵࣥ(var12, var10.last());
                var10.popPose();
                return true;
            } else {
                return true;
            }
        }

        public int ㅤࣦࣵࣥ() {
            return this.ㅤࣦࣵࣥ.ㅤࣦࣨࣻ + this.ㅤࣺ࣬ࣾ.ㅤࣦࣨࣻ;
        }

        public void ㅤࣺ࣬ࣾ() {
            if (this.ㅤࣦࣵࣥ() != 0) {
                QuestIconRenderer.ㅤ࣮ࣤ࣪ var1 = this.ㅤ࣮࣭ࣺ;
                if (this.ㅤ࣮࣭ࣺ == null) {
                    Minecraft var2 = Minecraft.getInstance();
                    var1 = new QuestIconRenderer.ㅤ࣮ࣤ࣪(var2, var2.renderBuffers().bufferSource());
                    this.ㅤ࣮࣭ࣺ = var1;
                }

                if (this.ㅤࣦࣵࣥ.ㅤࣦࣨࣻ > 0) {
                    this.ㅤࣦࣵࣥ.ㅤࣦࣵࣥ(var1);
                    Lighting.setupForFlatItems();
                    var1.ㅤࣦࣵࣥ();
                    Lighting.setupFor3DItems();
                }

                if (this.ㅤࣺ࣬ࣾ.ㅤࣦࣨࣻ > 0) {
                    this.ㅤࣺ࣬ࣾ.ㅤࣦࣵࣥ(var1);
                    var1.ㅤࣦࣵࣥ();
                }
            }
        }
    }

    @OnlyIn(Dist.CLIENT)
    static final class ㅤ࣯ࣩࣥ {
        private ItemStack[] ㅤࣦࣵࣥ = new ItemStack[16];
        private Matrix4f[] ㅤࣺ࣬ࣾ = new Matrix4f[16];
        private Matrix3f[] ㅤ࣮࣭ࣺ = new Matrix3f[16];
        int ㅤࣦࣨࣻ;

        void ㅤࣦࣵࣥ(ItemStack var1, Pose var2) {
            if (this.ㅤࣦࣨࣻ == this.ㅤࣦࣵࣥ.length) {
                int var3 = this.ㅤࣦࣨࣻ << 1;
                this.ㅤࣦࣵࣥ = Arrays.copyOf(this.ㅤࣦࣵࣥ, var3);
                this.ㅤࣺ࣬ࣾ = Arrays.copyOf(this.ㅤࣺ࣬ࣾ, var3);
                this.ㅤ࣮࣭ࣺ = Arrays.copyOf(this.ㅤ࣮࣭ࣺ, var3);
            }

            if (this.ㅤࣺ࣬ࣾ[this.ㅤࣦࣨࣻ] == null) {
                this.ㅤࣺ࣬ࣾ[this.ㅤࣦࣨࣻ] = new Matrix4f();
                this.ㅤ࣮࣭ࣺ[this.ㅤࣦࣨࣻ] = new Matrix3f();
            }

            this.ㅤࣦࣵࣥ[this.ㅤࣦࣨࣻ] = var1;
            this.ㅤࣺ࣬ࣾ[this.ㅤࣦࣨࣻ].set(var2.pose());
            this.ㅤ࣮࣭ࣺ[this.ㅤࣦࣨࣻ].set(var2.normal());
            this.ㅤࣦࣨࣻ++;
        }

        void ㅤࣦࣵࣥ(QuestIconRenderer.ㅤ࣮ࣤ࣪ var1) {
            PoseStack var2 = var1.pose();

            for (int var3 = 0; var3 < this.ㅤࣦࣨࣻ; var3++) {
                var2.pushPose();
                var2.last().pose().set(this.ㅤࣺ࣬ࣾ[var3]);
                var2.last().normal().set(this.ㅤ࣮࣭ࣺ[var3]);
                var1.renderItem(this.ㅤࣦࣵࣥ[var3], 0, 0);
                var2.popPose();
                this.ㅤࣦࣵࣥ[var3] = null;
            }

            this.ㅤࣦࣨࣻ = 0;
        }
    }

    record ㅤࣩࣸࣻ(ImageRef sprite, int argb) {
        ㅤࣩࣸࣻ(ImageRef sprite, int argb) {
            this.sprite = sprite;
            this.argb = argb;
        }
    }
}
