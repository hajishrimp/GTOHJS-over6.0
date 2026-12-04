package com.gtolib;

import com.gtolib.quest.client.book.QuestBookStyle;
import com.mojang.blaze3d.platform.NativeImage;
import com.mojang.blaze3d.platform.NativeImage.Format;
import com.mojang.blaze3d.systems.RenderSystem;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

@OnlyIn(Dist.CLIENT)
public final class ㅤࣶࣾࣾ {
    private static final int ㅤࣦࣵࣥ = 32;
    private static final int ㅤࣺ࣬ࣾ = 1;
    private static final int ㅤ࣮࣭ࣺ = 2;
    private static final int ㅤࣦࣨࣻ = 3;
    private static final Int2ObjectOpenHashMap<ㅤࣶࣾࣾ.ㅤ࣯ࣩࣥ> ㅤ࣯ࣴ࣪ = new Int2ObjectOpenHashMap();
    private static int ㅤࣱࣳࣥ;

    private ㅤࣶࣾࣾ() {
    }

    static ㅤࣶࣾࣾ.ㅤ࣯ࣩࣥ ㅤࣦࣵࣥ(int var0, int var1, boolean var2) {
        var0 = ㅤࣺ࣬ࣾ(var0);
        var1 = var2 ? Math.max(4, ㅤࣺ࣬ࣾ(var1)) : 1;
        int var3 = var0 | var1 << 8 | (var2 ? 2 : 1) << 16;
        ㅤࣶࣾࣾ.ㅤ࣯ࣩࣥ var4;
        return (var4 = (ㅤࣶࣾࣾ.ㅤ࣯ࣩࣥ)ㅤ࣯ࣴ࣪.get(var3)) != null
            ? var4
            : ㅤࣦࣵࣥ(var3, var2 ? ㅤࣦࣵࣥ(var0, var1) : ㅤࣦࣵࣥ(var0, (float)QuestBookStyle.ㅤࣦࣵࣥ().ㅤࣹࣺ࣬()), "line_" + var0 + "_" + var1);
    }

    static ㅤࣶࣾࣾ.ㅤ࣯ࣩࣥ ㅤࣦࣵࣥ(int var0) {
        int var3;
        int var1 = (var3 = ㅤࣺ࣬ࣾ(var0)) | 256 | 196608;
        ㅤࣶࣾࣾ.ㅤ࣯ࣩࣥ var2;
        return (var2 = (ㅤࣶࣾࣾ.ㅤ࣯ࣩࣥ)ㅤ࣯ࣴ࣪.get(var1)) != null ? var2 : ㅤࣦࣵࣥ(var1, ㅤࣦࣵࣥ(var3, 1.0F), "solid_" + var3);
    }

    public static void ㅤࣦࣵࣥ() {
        RenderSystem.assertOnRenderThreadOrInit();
        TextureManager var0 = Minecraft.getInstance().getTextureManager();
        ObjectIterator var1 = ㅤ࣯ࣴ࣪.values().iterator();

        while (var1.hasNext()) {
            ㅤࣶࣾࣾ.ㅤ࣯ࣩࣥ var2 = (ㅤࣶࣾࣾ.ㅤ࣯ࣩࣥ)var1.next();
            var0.release(var2.location);
        }

        ㅤ࣯ࣴ࣪.clear();
    }

    private static ㅤࣶࣾࣾ.ㅤ࣯ࣩࣥ ㅤࣦࣵࣥ(int var0, ㅤࣶࣾࣾ.ㅤࣩࣸࣻ var1, String var2) {
        if (ㅤ࣯ࣴ࣪.size() >= 32) {
            ㅤࣦࣵࣥ();
        }

        DynamicTexture var3 = new DynamicTexture(var1.image);
        ResourceLocation var5 = GTOCore.id("questbook/" + var2 + "_" + ㅤࣱࣳࣥ++);
        Minecraft.getInstance().getTextureManager().register(var5, var3);
        var3.setFilter(true, false);
        ㅤࣶࣾࣾ.ㅤ࣯ࣩࣥ var4 = new ㅤࣶࣾࣾ.ㅤ࣯ࣩࣥ(var5, var3, var1.span, var1.extent);
        ㅤ࣯ࣴ࣪.put(var0, var4);
        return var4;
    }

    private static ㅤࣶࣾࣾ.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(int var0, float var1) {
        int var2 = ㅤࣺ࣬ࣾ(var0, 1);
        NativeImage var3 = new NativeImage(Format.RGBA, 1, var2, false);

        for (int var4 = 0; var4 < var2; var4++) {
            var3.setPixelRGBA(0, var4, ㅤࣦࣵࣥ(var1, ㅤࣦࣵࣥ(var0 / 2.0F - ㅤࣦࣵࣥ(var4, var0, 1))));
        }

        return new ㅤࣶࣾࣾ.ㅤࣩࣸࣻ(var3, 1, ㅤ࣮࣭ࣺ(var0, 1));
    }

    private static ㅤࣶࣾࣾ.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(int var0, int var1) {
        QuestBookStyle var2;
        int var3 = ㅤࣦࣵࣥ(var2 = QuestBookStyle.ㅤࣦࣵࣥ());
        float var4 = (float)var2.ㅤࣵ࣫ࣷ();
        float var5 = (float)var2.ㅤࣲ࣭࣮();
        float var16 = (float)Math.max(var2.ㅤࣣࣹ࣬(), var2.ㅤ࣯ࣶ࣮() * var0);
        float var6 = (float)Math.sqrt(1.0F + var5 * var5);
        float var7 = 0.5F * var1 + 0.5F * var5 * var0 / 2.0F;
        int var8 = ㅤࣺ࣬ࣾ(var0, var3);
        int var9 = var1 * var3;
        NativeImage var10 = new NativeImage(Format.RGBA, var9, var8, false);

        for (int var11 = 0; var11 < var8; var11++) {
            float var12 = ㅤࣦࣵࣥ(var11, var0, var3);
            float var13 = ㅤࣦࣵࣥ(var0 / 2.0F - var12);
            var12 = var7 - var5 * Math.min(var12, var0 / 2.0F);

            for (int var14 = 0; var14 < var9; var14++) {
                float var15;
                var15 = (var15 = (var14 + 0.5F) / var3 - var12) - var1 * Math.round(var15 / var1);
                var15 = ㅤࣦࣵࣥ(var16 / 2.0F - Math.abs(var15) / var6);
                var10.setPixelRGBA(var14, var11, ㅤࣦࣵࣥ(var4, var13 * var15));
            }
        }

        return new ㅤࣶࣾࣾ.ㅤࣩࣸࣻ(var10, var1, ㅤ࣮࣭ࣺ(var0, var3));
    }

    private static int ㅤࣦࣵࣥ(QuestBookStyle var0) {
        return Math.max(1, var0.ㅤࣤࣽࣤ());
    }

    private static int ㅤࣺ࣬ࣾ(int var0, int var1) {
        return var1 * (var0 + 1) + 1;
    }

    private static float ㅤ࣮࣭ࣺ(int var0, int var1) {
        return var0 + 1 + 1.0F / var1;
    }

    private static float ㅤࣦࣵࣥ(int var0, int var1, int var2) {
        return Math.abs(0.5F + (float)var0 / var2 - (var1 + 2) / 2.0F);
    }

    private static float ㅤࣦࣵࣥ(float var0) {
        float var1;
        return (var1 = var0 + 0.5F) < 0.0F ? 0.0F : Math.min(1.0F, var1);
    }

    private static int ㅤࣦࣵࣥ(float var0, float var1) {
        int var2 = Math.round(Math.max(0.0F, Math.min(1.0F, var0)) * 255.0F);
        return Math.round(var1 * 255.0F) << 24 | var2 << 16 | var2 << 8 | var2;
    }

    private static int ㅤࣺ࣬ࣾ(int var0) {
        return Math.max(1, Math.min(255, var0));
    }

    @OnlyIn(Dist.CLIENT)
    record ㅤ࣯ࣩࣥ(ResourceLocation location, DynamicTexture texture, int span, float extent) {
        ㅤ࣯ࣩࣥ(ResourceLocation location, DynamicTexture texture, int span, float extent) {
            this.location = location;
            this.texture = texture;
            this.span = span;
            this.extent = extent;
        }

        void ㅤࣦࣵࣥ() {
            this.texture.setFilter(true, false);
            RenderSystem.setShaderTexture(0, this.location);
        }
    }

    record ㅤࣩࣸࣻ(NativeImage image, int span, float extent) {
        ㅤࣩࣸࣻ(NativeImage image, int span, float extent) {
            this.image = image;
            this.span = span;
            this.extent = extent;
        }
    }
}
