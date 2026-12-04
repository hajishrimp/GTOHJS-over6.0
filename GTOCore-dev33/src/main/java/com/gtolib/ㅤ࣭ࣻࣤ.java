package com.gtolib;

import com.gtolib.quest.client.book.QuestBookStyle;
import com.mojang.blaze3d.platform.NativeImage;
import com.mojang.blaze3d.platform.NativeImage.Format;
import com.mojang.blaze3d.systems.RenderSystem;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import org.jetbrains.annotations.Nullable;
import org.joml.Matrix4f;

@OnlyIn(Dist.CLIENT)
public final class ㅤ࣭ࣻࣤ {
    static final int ㅤࣦࣵࣥ = 0;
    static final int ㅤࣺ࣬ࣾ = 1;
    static final int ㅤ࣮࣭ࣺ = 2;
    static final int ㅤࣦࣨࣻ = 3;
    private static final int ㅤ࣯ࣴ࣪ = 4;
    private static final int ㅤࣱࣳࣥ = 0;
    private static final int ㅤࣥࣼࣷ = 1;
    private static final int ㅤࣹࣳࣷ = 2;
    private static final int ㅤࣲ࣯ࣣ = 3;
    private static final int ㅤࣲࣦࣻ = 12;
    private static final int ㅤ࣭ࣤࣳ = 128;
    private static final int ㅤࣰࣥࣳ = 32;
    private static final double ㅤ࣭ࣩࣶ = Math.cos(Math.toRadians(35.0));
    private static final double ㅤࣹࣦ࣪ = Math.sin(Math.toRadians(35.0));
    private static final Int2ObjectOpenHashMap<ㅤ࣭ࣻࣤ.ㅤࣩࣸࣻ> ㅤࣲࣶࣥ = new Int2ObjectOpenHashMap();
    private static final ObjectArrayList<ㅤ࣭ࣻࣤ.ㅤࣩࣸࣻ> ㅤࣩࣴࣻ = new ObjectArrayList();
    static int ㅤ࣮ࣽࣨ;

    private ㅤ࣭ࣻࣤ() {
    }

    static void ㅤࣦࣵࣥ(ㅤࣴࣻࣵ.ㅤࣩࣸࣻ var0, Matrix4f var1, ㅤࣣࣴ࣬ var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9) {
        if (var6 > 0) {
            ㅤ࣭ࣻࣤ.ㅤࣩࣸࣻ var10;
            ResourceLocation var11;
            if ((var11 = (var10 = ㅤࣦࣵࣥ(var6)).ㅤ࣯ࣴ࣪) != null) {
                double var12 = (double)var6 / var10.ㅤࣦࣵࣥ;
                double var14 = var4 - var10.ㅤࣺ࣬ࣾ * var12;
                double var16 = var5 - var10.ㅤࣺ࣬ࣾ * var12;
                double var18 = var10.ㅤ࣮࣭ࣺ * var12;
                float var21 = var2.ㅤࣥࣼࣷ(var14);
                float var22 = var2.ㅤࣹࣳࣷ(var16);
                float var23 = var2.ㅤࣥࣼࣷ(var14 + var18);
                float var20 = var2.ㅤࣹࣳࣷ(var16 + var18);
                int var24 = var3 * 3;
                if (var3 == 1) {
                    ㅤࣦࣵࣥ(var0, var1, var11, var21, var22, var23, var20, var24 + 2, var8);
                }

                ㅤࣦࣵࣥ(var0, var1, var11, var21, var22, var23, var20, var24, var9);
                ㅤࣦࣵࣥ(var0, var1, var11, var21, var22, var23, var20, var24 + 1, var7);
                if (var3 != 1) {
                    ㅤࣦࣵࣥ(var0, var1, var11, var21, var22, var23, var20, var24 + 2, var8);
                }
            }
        }
    }

    private static void ㅤࣦࣵࣥ(ㅤࣴࣻࣵ.ㅤࣩࣸࣻ var0, Matrix4f var1, ResourceLocation var2, float var3, float var4, float var5, float var6, int var7, int var8) {
        if (var8 >>> 24 != 0) {
            var0.ㅤࣦࣵࣥ(var2, var1, var3, var4, var5, var6, var7 / 12.0F, (var7 + 1) / 12.0F, var8, var8);
        }
    }

    public static void ㅤࣦࣵࣥ() {
        RenderSystem.assertOnRenderThreadOrInit();
        int var0 = 0;

        for (int var1 = ㅤࣩࣴࣻ.size(); var0 < var1; var0++) {
            ((ㅤ࣭ࣻࣤ.ㅤࣩࣸࣻ)ㅤࣩࣴࣻ.get(var0)).ㅤࣦࣵࣥ();
        }

        ㅤࣩࣴࣻ.clear();
        ㅤࣲࣶࣥ.clear();
    }

    private static ㅤ࣭ࣻࣤ.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(int var0) {
        var0 = Math.min(128, var0);
        int var1 = ㅤࣴࣻࣵ.ㅤࣺ࣬ࣾ();
        ㅤ࣭ࣻࣤ.ㅤࣩࣸࣻ var2;
        if ((var2 = (ㅤ࣭ࣻࣤ.ㅤࣩࣸࣻ)ㅤࣲࣶࣥ.get(var0)) == null) {
            ㅤ࣭ࣻࣤ.ㅤࣩࣸࣻ var3;
            if (ㅤࣴࣻࣵ.ㅤ࣮࣭ࣺ() && (var3 = ㅤࣺ࣬ࣾ(var0)) != null) {
                var3.ㅤࣦࣨࣻ = var1;
                return var3;
            }

            long var6 = System.nanoTime();
            var2 = new ㅤ࣭ࣻࣤ.ㅤࣩࣸࣻ(var0);
            ㅤࣴࣻࣵ.ㅤࣦࣵࣥ(System.nanoTime() - var6);
            var2.ㅤࣦࣨࣻ = var1;
            ㅤࣲࣶࣥ.put(var0, var2);
            ㅤࣩࣴࣻ.add(var2);
            if (ㅤࣩࣴࣻ.size() > 32) {
                ㅤ࣮࣭ࣺ(var1);
            }
        }

        var2.ㅤࣦࣨࣻ = var1;
        return var2;
    }

    @Nullable
    private static ㅤ࣭ࣻࣤ.ㅤࣩࣸࣻ ㅤࣺ࣬ࣾ(int var0) {
        ㅤ࣭ࣻࣤ.ㅤࣩࣸࣻ var1 = null;
        double var2 = 1.7976931348623157E308;
        int var4 = 0;

        for (int var5 = ㅤࣩࣴࣻ.size(); var4 < var5; var4++) {
            ㅤ࣭ࣻࣤ.ㅤࣩࣸࣻ var6;
            double var7;
            if ((var7 = (var6 = (ㅤ࣭ࣻࣤ.ㅤࣩࣸࣻ)ㅤࣩࣴࣻ.get(var4)).ㅤࣦࣵࣥ > var0 ? (double)var6.ㅤࣦࣵࣥ / var0 : (double)var0 / var6.ㅤࣦࣵࣥ) < var2) {
                var2 = var7;
                var1 = var6;
            }
        }

        return var1;
    }

    private static void ㅤ࣮࣭ࣺ(int var0) {
        while (ㅤࣩࣴࣻ.size() > 32) {
            int var1 = -1;
            int var2 = 0;

            for (int var3 = ㅤࣩࣴࣻ.size(); var2 < var3; var2++) {
                ㅤ࣭ࣻࣤ.ㅤࣩࣸࣻ var4;
                if ((var4 = (ㅤ࣭ࣻࣤ.ㅤࣩࣸࣻ)ㅤࣩࣴࣻ.get(var2)).ㅤࣦࣨࣻ != var0 && (var1 < 0 || var4.ㅤࣦࣨࣻ < ((ㅤ࣭ࣻࣤ.ㅤࣩࣸࣻ)ㅤࣩࣴࣻ.get(var1)).ㅤࣦࣨࣻ)) {
                    var1 = var2;
                }
            }

            if (var1 < 0) {
                return;
            }

            ㅤ࣭ࣻࣤ.ㅤࣩࣸࣻ var5 = (ㅤ࣭ࣻࣤ.ㅤࣩࣸࣻ)ㅤࣩࣴࣻ.remove(var1);
            ㅤࣲࣶࣥ.remove(var5.ㅤࣦࣵࣥ);
            var5.ㅤࣦࣵࣥ();
        }
    }

    static double ㅤࣦࣵࣥ(int var0, boolean var1, double var2, double var4, double var6) {
        switch (var0) {
            case 0:
                return ㅤࣦࣵࣥ(var1, var2, var4, var6);
            case 1:
                if (var1) {
                    return ㅤࣦࣵࣥ(var2, var4, var6 * 0.5, var6 * 0.5, var6 * 0.5);
                }

                return ㅤࣦࣵࣥ(var2, var4, var6);
            case 2:
                double var8 = var6 * 0.5;
                double var10 = var2 - var8;
                double var12 = var4 - var8;
                return ㅤࣺ࣬ࣾ(var1, var8 + var10 * ㅤ࣭ࣩࣶ + var12 * ㅤࣹࣦ࣪, var8 - var10 * ㅤࣹࣦ࣪ + var12 * ㅤ࣭ࣩࣶ, var6);
            default:
                return ㅤ࣮࣭ࣺ(var1, var2, var4, var6);
        }
    }

    private static double ㅤࣦࣵࣥ(boolean var0, double var1, double var3, double var5) {
        double var7 = var5 * 0.5;
        if (!var0) {
            return ㅤࣦࣵࣥ(var1, var3, var7, var7, var7);
        }

        int var9;
        var9 = Math.max((var9 = (var0 = (int)Math.round(var5)) & 1) + 2, 2 * (int)Math.round((var5 * 0.15 - var9) / 2.0) + var9);
        int var10 = Math.max(1, (int)Math.round(var5 * 0.08));
        int var17 = Math.max(2 * var9 + var10 + 1, (int)Math.round(var5 * 0.6));
        if ((var0 - var17 & 1) != 0) {
            var17++;
        }

        var0 = (var0 - var17) / 2;
        int var6 = var17 - var9 - var10;
        double var11 = var9 / 2.0;
        double var13 = var9 >= 4 ? var9 * 0.45 : 0.0;
        return Math.min(ㅤࣺ࣬ࣾ(var1, var3, var7, var0 + var6 / 2.0, var11, var6 / 2.0, var13), ㅤࣺ࣬ࣾ(var1, var3, var7, var0 + var17 - var11, var11, var11, var13));
    }

    private static double ㅤࣦࣵࣥ(double var0, double var2, double var4) {
        double var6 = Math.max(1.0, var4 * 0.115);
        return Math.min(
            ㅤࣦࣵࣥ(var0, var2, var4 * 0.13, var4 * 0.53, var4 * 0.39, var4 * 0.79, var6),
            ㅤࣦࣵࣥ(var0, var2, var4 * 0.39, var4 * 0.79, var4 * 0.87, var4 * 0.22, var6)
        );
    }

    private static double ㅤࣺ࣬ࣾ(boolean var0, double var1, double var3, double var5) {
        double var7 = ㅤࣦࣵࣥ(var1, var3, var5 * 0.5, var5 * 0.3, var5 * 0.25);
        double var9 = ㅤࣦࣵࣥ(var1, var3, var5 * 0.24, var5 * 0.58, var5 * 0.76, var5 * 0.58, Math.max(0.8, var5 * 0.07));
        double var11 = Math.min(var7, Math.min(var9, ㅤࣺ࣬ࣾ(var1, var3, var5 * 0.5, var5 * 0.46, var5 * 0.1, var5 * 0.12, 0.0)));
        return !var0 ? var11 : Math.max(ㅤࣦࣵࣥ(var1, var3, var5 * 0.5, var5 * 0.62, var5 * 0.5, var5 * 0.97, Math.max(0.6, var5 * 0.045)), -var11);
    }

    private static double ㅤ࣮࣭ࣺ(boolean var0, double var1, double var3, double var5) {
        double var7 = var5 * 0.5;
        if (var0) {
            return Math.min(
                ㅤࣦࣵࣥ(var1, var3, var7, var5 * 0.68, Math.max(0.7, var5 * 0.075)),
                ㅤࣦࣵࣥ(var1, var3, var7, var5 * 0.68, var7, var5 * 0.84, Math.max(0.45, var5 * 0.035))
            );
        }

        double var9 = Math.max(0.8, var5 * 0.08);
        double var11 = var5 * 0.22;
        double var13 = var5 * 0.36;
        double var15 = var5 * 0.55;
        double var17 = var3 <= var13
            ? Math.abs(ㅤࣦࣵࣥ(var1 - var7, var3 - var13) - var11) - var9
            : Math.min(ㅤࣦࣵࣥ(var1 - var7 + var11, var3 - var13), ㅤࣦࣵࣥ(var1 - var7 - var11, var3 - var13)) - var9;
        double var19 = Math.min(
            ㅤࣦࣵࣥ(var1, var3, var7 - var11, var13, var7 - var11, var15, var9), ㅤࣦࣵࣥ(var1, var3, var7 + var11, var13, var7 + var11, var15, var9)
        );
        return Math.min(Math.min(var17, var19), ㅤࣺ࣬ࣾ(var1, var3, var7, var5 * 0.73, var5 * 0.4, var5 * 0.25, var5 * 0.1));
    }

    private static double ㅤࣦࣵࣥ(double var0, double var2, double var4, double var6, double var8) {
        return ㅤࣦࣵࣥ(var0 - var4, var2 - var6) - var8;
    }

    private static double ㅤࣦࣵࣥ(double var0, double var2, double var4, double var6, double var8, double var10, double var12) {
        double var14 = var0 - var4;
        double var16 = var2 - var6;
        double var18 = var8 - var4;
        double var20 = var10 - var6;
        double var22 = Math.max(0.0, Math.min(1.0, (var14 * var18 + var16 * var20) / (var18 * var18 + var20 * var20)));
        return ㅤࣦࣵࣥ(var14 - var18 * var22, var16 - var20 * var22) - var12;
    }

    private static double ㅤࣺ࣬ࣾ(double var0, double var2, double var4, double var6, double var8, double var10, double var12) {
        double var14 = Math.abs(var0 - var4) - var8 + var12;
        double var16 = Math.abs(var2 - var6) - var10 + var12;
        return ㅤࣦࣵࣥ(Math.max(var14, 0.0), Math.max(var16, 0.0)) + Math.min(Math.max(var14, var16), 0.0) - var12;
    }

    private static double ㅤࣦࣵࣥ(double var0, double var2) {
        return Math.sqrt(var0 * var0 + var2 * var2);
    }

    static int ㅤࣦࣵࣥ(double var0) {
        return (int)Math.round(Math.max(0.0, Math.min(1.0, 0.5 - var0)) * 255.0);
    }

    @OnlyIn(Dist.CLIENT)
    static final class ㅤࣩࣸࣻ {
        final int ㅤࣦࣵࣥ;
        final int ㅤࣺ࣬ࣾ;
        final int ㅤ࣮࣭ࣺ;
        int ㅤࣦࣨࣻ;
        @Nullable
        ResourceLocation ㅤ࣯ࣴ࣪;

        ㅤࣩࣸࣻ(int var1) {
            this.ㅤࣦࣵࣥ = var1;
            double var2 = QuestBookStyle.ㅤࣦࣵࣥ().ㅤࣰࣹࣤ();
            this.ㅤࣺ࣬ࣾ = (int)Math.ceil(var2 + 1.0);
            this.ㅤ࣮࣭ࣺ = var1 + 2 * this.ㅤࣺ࣬ࣾ;
            NativeImage var4 = new NativeImage(Format.RGBA, this.ㅤ࣮࣭ࣺ * 12, this.ㅤ࣮࣭ࣺ, false);

            for (int var5 = 0; var5 < 4; var5++) {
                int var6 = var5 * 3 * this.ㅤ࣮࣭ࣺ;

                for (int var7 = 0; var7 < this.ㅤ࣮࣭ࣺ; var7++) {
                    double var8 = var7 + 0.5 - this.ㅤࣺ࣬ࣾ;

                    for (int var10 = 0; var10 < this.ㅤ࣮࣭ࣺ; var10++) {
                        double var11 = var10 + 0.5 - this.ㅤࣺ࣬ࣾ;
                        double var13 = ㅤ࣭ࣻࣤ.ㅤࣦࣵࣥ(var5, false, var11, var8, var1);
                        double var15 = ㅤ࣭ࣻࣤ.ㅤࣦࣵࣥ(var5, true, var11, var8, var1);
                        double var17 = var5 == 1 ? var13 : Math.min(var13, var15);
                        var4.setPixelRGBA(var6 + 0 * this.ㅤ࣮࣭ࣺ + var10, var7, ㅤ࣭ࣻࣤ.ㅤࣦࣵࣥ(var17 - var2) << 24 | 16777215);
                        var4.setPixelRGBA(var6 + 1 * this.ㅤ࣮࣭ࣺ + var10, var7, ㅤ࣭ࣻࣤ.ㅤࣦࣵࣥ(var13) << 24 | 16777215);
                        var4.setPixelRGBA(var6 + 2 * this.ㅤ࣮࣭ࣺ + var10, var7, ㅤ࣭ࣻࣤ.ㅤࣦࣵࣥ(var15) << 24 | 16777215);
                    }
                }
            }

            DynamicTexture var19 = new DynamicTexture(var4);
            ResourceLocation var20 = GTOCore.id("questbook/badge_" + var1 + "_" + ㅤ࣭ࣻࣤ.ㅤ࣮ࣽࣨ++);
            Minecraft.getInstance().getTextureManager().register(var20, var19);
            var19.setFilter(true, false);
            this.ㅤ࣯ࣴ࣪ = var20;
        }

        void ㅤࣦࣵࣥ() {
            if (this.ㅤ࣯ࣴ࣪ != null) {
                Minecraft.getInstance().getTextureManager().release(this.ㅤ࣯ࣴ࣪);
            }

            this.ㅤ࣯ࣴ࣪ = null;
        }
    }
}
