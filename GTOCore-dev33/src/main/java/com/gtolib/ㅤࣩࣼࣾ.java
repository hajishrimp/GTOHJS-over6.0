package com.gtolib;

import com.mojang.blaze3d.platform.NativeImage;
import com.mojang.blaze3d.systems.RenderSystem;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map.Entry;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import org.jetbrains.annotations.Nullable;

@OnlyIn(Dist.CLIENT)
final class ㅤࣩࣼࣾ {
    private static final int ㅤࣦࣵࣥ = 64;
    private static final LinkedHashMap<String, ㅤࣩࣼࣾ.ㅤࣩࣸࣻ> ㅤࣺ࣬ࣾ = new LinkedHashMap<>(16, 0.75F, true);

    private ㅤࣩࣼࣾ() {
    }

    static void ㅤࣦࣵࣥ(GuiGraphics var0, String var1, int var2, int var3, int var4, int var5, int var6) {
        ㅤࣩࣼࣾ.ㅤࣩࣸࣻ var7;
        if ((var7 = ㅤࣦࣵࣥ(var1)) != null && var6 > 0) {
            var0.flush();
            RenderSystem.enableBlend();
            var0.setColor(1.0F, 1.0F, 1.0F, var6 / 255.0F);
            var0.blit(var7.id(), var2, var3, var4, var5, 0.0F, 0.0F, var7.width(), var7.height(), var7.width(), var7.height());
            var0.setColor(1.0F, 1.0F, 1.0F, 1.0F);
        }
    }

    @Nullable
    private static ㅤࣩࣼࣾ.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(String var0) {
        ㅤࣩࣼࣾ.ㅤࣩࣸࣻ var1;
        if ((var1 = ㅤࣺ࣬ࣾ.get(var0)) != null) {
            return var1;
        }

        int var8 = ㅤࣲࣣ࣫.ㅤࣦࣵࣥ(var0);
        int var2 = ㅤࣲࣣ࣫.ㅤࣺ࣬ࣾ(var0);
        if (var8 > 0 && var2 > 0 && ㅤࣲࣣ࣫.ㅤ࣮࣭ࣺ(var0)) {
            char[] var3 = ㅤࣲࣣ࣫.ㅤࣦࣵࣥ(var0, var8, var2);
            NativeImage var4 = new NativeImage(var8, var2, true);

            for (int var5 = 0; var5 < var2; var5++) {
                for (int var6 = 0; var6 < var8; var6++) {
                    int var7 = ㅤࣲࣣ࣫.ㅤࣺ࣬ࣾ(var3[var5 * var8 + var6]);
                    var4.setPixelRGBA(var6, var5, var7 & -16711936 | (var7 & 0xFF) << 16 | var7 >> 16 & 0xFF);
                }
            }

            ResourceLocation var10 = Minecraft.getInstance().getTextureManager().register("gtocore_monitor_canvas", new DynamicTexture(var4));
            var1 = new ㅤࣩࣼࣾ.ㅤࣩࣸࣻ(var10, var8, var2);
            ㅤࣺ࣬ࣾ.put(var0, var1);
            if (ㅤࣺ࣬ࣾ.size() > 64) {
                Iterator var11;
                Entry var12 = (Entry)(var11 = ㅤࣺ࣬ࣾ.entrySet().iterator()).next();
                var11.remove();
                Minecraft.getInstance().getTextureManager().release(((ㅤࣩࣼࣾ.ㅤࣩࣸࣻ)var12.getValue()).id());
            }

            return var1;
        } else {
            return null;
        }
    }

    record ㅤࣩࣸࣻ(ResourceLocation id, int width, int height) {
        ㅤࣩࣸࣻ(ResourceLocation id, int width, int height) {
            this.id = id;
            this.width = width;
            this.height = height;
        }
    }
}
