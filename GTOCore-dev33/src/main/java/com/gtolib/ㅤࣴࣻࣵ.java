package com.gtolib;

import com.gtolib.quest.client.book.QuestBookStyle;
import com.mojang.blaze3d.platform.NativeImage;
import com.mojang.blaze3d.platform.NativeImage.Format;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.BufferUploader;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.Tesselator;
import com.mojang.blaze3d.vertex.VertexFormat.Mode;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import it.unimi.dsi.fastutil.objects.ObjectList;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import org.jetbrains.annotations.Nullable;
import org.joml.Matrix4f;

@OnlyIn(Dist.CLIENT)
public final class ㅤࣴࣻࣵ {
    public static final int ㅤࣦࣵࣥ = 0;
    public static final int ㅤࣺ࣬ࣾ = 1;
    public static final int ㅤ࣮࣭ࣺ = 2;
    public static final int ㅤࣦࣨࣻ = 3;
    public static final int ㅤ࣯ࣴ࣪ = 4;
    public static final int ㅤࣱࣳࣥ = 5;
    public static final int ㅤࣥࣼࣷ = 6;
    public static final int ㅤࣹࣳࣷ = 7;
    public static final int ㅤࣲ࣯ࣣ = 8;
    private static final int ㅤࣲࣶࣥ = 9;
    public static final int ㅤࣲࣦࣻ = 0;
    public static final int ㅤ࣭ࣤࣳ = 1;
    public static final int ㅤࣰࣥࣳ = 2;
    public static final int ㅤ࣭ࣩࣶ = 3;
    private static final int ㅤࣩࣴࣻ = 4;
    static final int ㅤࣹࣦ࣪ = 4;
    private static final int ㅤ࣮ࣽࣨ = 0;
    private static final int ㅤࣹ࣪ࣵ = 1;
    private static final int ㅤ࣫ࣼࣴ = 384;
    private static final int ㅤࣱࣾࣧ = 160;
    private static final long ㅤࣰࣶࣷ = 8000000L;
    private static final int ㅤࣩ࣭ࣨ = 3;
    private static final long ㅤ࣬ࣾࣨ = 4000000L;
    private static final int ㅤࣲ࣮ࣤ = 3;
    private static int ㅤࣶࣵࣤ = -1;
    private static int ㅤࣲࣦࣵ;
    private static double ㅤࣶࣾࣷ = -1.0;
    private static final int ㅤ࣬ࣻࣤ = 1200000;
    private static final float ㅤࣶࣻࣧ = 1.0E20F;
    private static final int ㅤࣳࣥࣸ = 64;
    private static final int ㅤࣺ࣪ࣼ = 20;
    private static final Long2ObjectOpenHashMap<ㅤࣴࣻࣵ.ㅤ࣯ࣩࣥ> ㅤࣶࣹࣳ = new Long2ObjectOpenHashMap();
    private static final ObjectArrayList<ㅤࣴࣻࣵ.ㅤ࣯ࣩࣥ> ㅤ࣯࣫ࣼ = new ObjectArrayList();
    private static final ObjectArrayList<ㅤࣴࣻࣵ.ㅤ࣯ࣩࣥ> ㅤࣣࣻ࣬ = new ObjectArrayList();
    static long ㅤࣩࣨࣴ;
    private static int ㅤ࣮࣮ࣷ;
    static int ㅤࣲࣹ࣬;
    private static int ㅤࣾࣼࣼ;
    private static long ㅤ࣮ࣩࣳ;
    private static boolean[] ㅤࣥࣨࣻ = new boolean[0];
    private static float[] ㅤ࣯ࣸࣨ = new float[0];
    private static float[] ㅤࣼࣨࣽ = new float[0];
    private static float[] ㅤࣣࣸࣴ = new float[0];
    private static float[] ㅤࣦࣻࣧ = new float[0];
    private static float[] ㅤࣲ࣮࣭ = new float[0];
    private static float[] ㅤࣧࣼࣤ = new float[0];
    private static int[] ㅤࣰࣹࣳ = new int[0];
    private static final float[] ㅤࣲࣺ࣬ = ㅤࣹࣳࣷ();

    private ㅤࣴࣻࣵ() {
    }

    public static void ㅤࣦࣵࣥ() {
        ㅤ࣮࣮ࣷ++;
        ㅤࣾࣼࣼ = 0;
        ㅤ࣮ࣩࣳ = 0L;
    }

    public static ㅤࣴࣻࣵ.ㅤ࣯ࣩࣥ ㅤࣦࣵࣥ(ㅤࣽ࣬ࣨ var0, int var1) {
        return ㅤࣦࣵࣥ(var0, var1, var1, 0.0);
    }

    public static ㅤࣴࣻࣵ.ㅤ࣯ࣩࣥ ㅤࣦࣵࣥ(ㅤࣽ࣬ࣨ var0, int var1, int var2, double var3) {
        return ㅤࣦࣵࣥ(0, var0, var1, var2, var3);
    }

    public static ㅤࣴࣻࣵ.ㅤ࣯ࣩࣥ ㅤࣦࣵࣥ(int var0, int var1, double var2) {
        return ㅤࣦࣵࣥ(1, ㅤࣽ࣬ࣨ.ㅤࣺ࣬ࣾ, var0, var1, var2);
    }

    private static ㅤࣴࣻࣵ.ㅤ࣯ࣩࣥ ㅤࣦࣵࣥ(int var0, ㅤࣽ࣬ࣨ var1, int var2, int var3, double var4) {
        var2 = Math.max(1, var2);
        var3 = Math.max(1, var3);
        int var6;
        if ((var6 = Math.max(var2, var3)) > 384) {
            double var7 = 384.0 / var6;
            var2 = Math.max(1, (int)Math.round(var2 * var7));
            var3 = Math.max(1, (int)Math.round(var3 * var7));
        }

        int var15 = (int)Math.floorMod(Math.round(var4 * 10.0), 3600L);
        long var8 = (long)var0 << 56 | (long)var1.ㅤ࣮࣭ࣺ() << 40 | (long)var15 << 24 | (long)var2 << 12 | var3;
        ㅤࣴࣻࣵ.ㅤ࣯ࣩࣥ var14;
        if ((var14 = (ㅤࣴࣻࣵ.ㅤ࣯ࣩࣥ)ㅤࣶࣹࣳ.get(var8)) == null) {
            ㅤࣴࣻࣵ.ㅤ࣯ࣩࣥ var10;
            if (ㅤ࣮࣭ࣺ() && (var10 = ㅤࣦࣵࣥ(var0, var1, var15, var2, var3)) != null) {
                var10.ㅤࣺ࣬ࣾ = ㅤ࣮࣮ࣷ;
                return var10;
            }

            long var16 = System.nanoTime();
            var14 = new ㅤࣴࣻࣵ.ㅤ࣯ࣩࣥ(var8, var0, var1, var2, var3, var15);
            ㅤࣦࣵࣥ(System.nanoTime() - var16);
            var14.ㅤࣺ࣬ࣾ = ㅤ࣮࣮ࣷ;
            ㅤࣶࣹࣳ.put(var8, var14);
            ㅤ࣯࣫ࣼ.add(var14);
            if ((ㅤࣩࣨࣴ = ㅤࣩࣨࣴ + var14.ㅤ࣭ࣩࣶ) > 8000000L || ㅤࣶࣹࣳ.size() > 160) {
                ㅤࣥࣼࣷ();
            }
        }

        var14.ㅤࣺ࣬ࣾ = ㅤ࣮࣮ࣷ;
        return var14;
    }

    static int ㅤࣺ࣬ࣾ() {
        return ㅤ࣮࣮ࣷ;
    }

    static boolean ㅤ࣮࣭ࣺ() {
        return ㅤࣾࣼࣼ >= 3 || ㅤ࣮ࣩࣳ >= 4000000L || ㅤ࣮࣮ࣷ - ㅤࣲࣦࣵ < 3;
    }

    static void ㅤࣦࣵࣥ(double var0) {
        if (ㅤࣶࣵࣤ != ㅤ࣮࣮ࣷ) {
            ㅤࣶࣵࣤ = ㅤ࣮࣮ࣷ;
            if (var0 != ㅤࣶࣾࣷ) {
                ㅤࣶࣾࣷ = var0;
                ㅤࣲࣦࣵ = ㅤ࣮࣮ࣷ;
            }
        }
    }

    static void ㅤࣦࣵࣥ(long var0) {
        ㅤࣾࣼࣼ++;
        ㅤ࣮ࣩࣳ += var0;
    }

    @Nullable
    private static ㅤࣴࣻࣵ.ㅤ࣯ࣩࣥ ㅤࣦࣵࣥ(int var0, ㅤࣽ࣬ࣨ var1, int var2, int var3, int var4) {
        ㅤࣴࣻࣵ.ㅤ࣯ࣩࣥ var5 = null;
        double var6 = 1.7976931348623157E308;
        int var8 = 0;

        for (int var9 = ㅤ࣯࣫ࣼ.size(); var8 < var9; var8++) {
            ㅤࣴࣻࣵ.ㅤ࣯ࣩࣥ var10;
            double var11;
            if ((var10 = (ㅤࣴࣻࣵ.ㅤ࣯ࣩࣥ)ㅤ࣯࣫ࣼ.get(var8)).ㅤࣦࣨࣻ == var0
                && var10.ㅤ࣯ࣴ࣪ == var1
                && var10.ㅤࣹࣳࣷ == var2
                && Math.abs((long)var10.ㅤࣱࣳࣥ * var4 - (long)var10.ㅤࣥࣼࣷ * var3) <= Math.max(var3, var4)
                && (var11 = var10.ㅤࣱࣳࣥ > var3 ? (double)var10.ㅤࣱࣳࣥ / var3 : (double)var3 / var10.ㅤࣱࣳࣥ) < var6) {
                var6 = var11;
                var5 = var10;
            }
        }

        return var5;
    }

    public static void ㅤࣦࣨࣻ() {
        RenderSystem.assertOnRenderThreadOrInit();
        int var0 = 0;

        for (int var1 = ㅤ࣯࣫ࣼ.size(); var0 < var1; var0++) {
            ((ㅤࣴࣻࣵ.ㅤ࣯ࣩࣥ)ㅤ࣯࣫ࣼ.get(var0)).ㅤࣹࣳࣷ();
        }

        ㅤ࣯࣫ࣼ.clear();
        ㅤࣶࣹࣳ.clear();
        ㅤࣩࣨࣴ = 0L;
    }

    private static void ㅤࣥࣼࣷ() {
        ㅤࣣࣻ࣬.clear();
        int var0 = 0;

        for (int var1 = ㅤ࣯࣫ࣼ.size(); var0 < var1; var0++) {
            ㅤࣴࣻࣵ.ㅤ࣯ࣩࣥ var2;
            if ((var2 = (ㅤࣴࣻࣵ.ㅤ࣯ࣩࣥ)ㅤ࣯࣫ࣼ.get(var0)).ㅤࣺ࣬ࣾ != ㅤ࣮࣮ࣷ) {
                ㅤࣣࣻ࣬.add(var2);
            }
        }

        ㅤࣣࣻ࣬.unstableSort((var0x, var1x) -> Integer.compare(var0x.ㅤࣺ࣬ࣾ, var1x.ㅤࣺ࣬ࣾ));

        for (int var3 = 0; var3 < ㅤࣣࣻ࣬.size() && (ㅤࣩࣨࣴ > 8000000L || ㅤࣶࣹࣳ.size() > 160); var3++) {
            ㅤࣴࣻࣵ.ㅤ࣯ࣩࣥ var4;
            (var4 = (ㅤࣴࣻࣵ.ㅤ࣯ࣩࣥ)ㅤࣣࣻ࣬.get(var3)).ㅤࣹࣳࣷ();
            ㅤࣶࣹࣳ.remove(var4.ㅤ࣮࣭ࣺ);
            ㅤ࣯࣫ࣼ.remove(var4);
        }

        ㅤࣣࣻ࣬.clear();
    }

    static double ㅤࣺ࣬ࣾ(double var0) {
        QuestBookStyle var2;
        return ㅤࣦࣵࣥ((var2 = QuestBookStyle.ㅤࣦࣵࣥ()).ㅤࣻࣵࣷ() * var0, var2.ㅤࣧࣥࣷ(), var2.ㅤࣦ࣭ࣸ());
    }

    static double ㅤ࣮࣭ࣺ(double var0) {
        QuestBookStyle var2;
        return ㅤࣦࣵࣥ((var2 = QuestBookStyle.ㅤࣦࣵࣥ()).ㅤࣦ࣯࣫() * var0, var2.ㅤ࣭ࣵࣥ(), var2.ㅤࣴࣽࣽ());
    }

    static double ㅤࣦࣨࣻ(double var0) {
        QuestBookStyle var2;
        return ㅤࣦࣵࣥ((var2 = QuestBookStyle.ㅤࣦࣵࣥ()).ㅤࣹࣸࣾ() * var0, var2.ㅤ࣭࣫࣫(), var2.ㅤࣹࣷ࣪());
    }

    static int ㅤ࣯ࣴ࣪(double var0) {
        QuestBookStyle var2;
        return (int)ㅤࣦࣵࣥ(Math.round((var2 = QuestBookStyle.ㅤࣦࣵࣥ()).ㅤࣲࣦࣨ() * var0), var2.ㅤࣺࣦࣦ(), var2.ㅤ࣬ࣨࣥ());
    }

    static double ㅤࣱࣳࣥ(double var0) {
        QuestBookStyle var2;
        return ㅤࣦࣵࣥ((var2 = QuestBookStyle.ㅤࣦࣵࣥ()).ㅤ࣮ࣸࣥ() * var0, var2.ㅤ࣮ࣦࣦ(), var2.ㅤࣽࣾࣴ());
    }

    static double ㅤ࣯ࣴ࣪() {
        return QuestBookStyle.ㅤࣦࣵࣥ().ㅤ࣯ࣻࣽ();
    }

    static double ㅤࣥࣼࣷ(double var0) {
        QuestBookStyle var2;
        return ㅤࣦࣵࣥ((var2 = QuestBookStyle.ㅤࣦࣵࣥ()).ㅤࣩࣹࣴ() * var0, var2.ㅤࣰ࣮ࣷ(), var2.ㅤ࣮ࣶࣹ());
    }

    static double ㅤࣹࣳࣷ(double var0) {
        QuestBookStyle var2;
        return ㅤࣦࣵࣥ((var2 = QuestBookStyle.ㅤࣦࣵࣥ()).ㅤ࣫ࣻࣥ() * var0, var2.ㅤࣹࣸࣸ(), var2.ㅤࣩࣷࣤ());
    }

    static int ㅤࣱࣳࣥ() {
        QuestBookStyle var0;
        return (int)Math.ceil((var0 = QuestBookStyle.ㅤࣦࣵࣥ()).ㅤࣩࣩࣦ() + var0.ㅤࣲ࣯ࣻ() + 1.5);
    }

    static float ㅤࣺ࣬ࣾ(ㅤࣽ࣬ࣨ var0, int var1) {
        return ㅤࣲࣺ࣬[(var0.ㅤ࣮࣭ࣺ() << 2) + var1];
    }

    static int ㅤࣦࣵࣥ(int var0) {
        return (var0 & 1) == 0 ? 1 : -1;
    }

    static int ㅤࣺ࣬ࣾ(int var0) {
        return (var0 & 2) == 0 ? -1 : 1;
    }

    private static float[] ㅤࣹࣳࣷ() {
        ObjectList var0;
        float[] var1 = new float[(var0 = ㅤࣽ࣬ࣨ.ㅤࣦࣵࣥ()).size() << 2];

        for (int var2 = 0; var2 < var0.size(); var2++) {
            for (int var3 = 0; var3 < 4; var3++) {
                var1[(var2 << 2) + var3] = ㅤࣦࣵࣥ((ㅤࣽ࣬ࣨ)var0.get(var2), ㅤࣦࣵࣥ(var3), ㅤࣺ࣬ࣾ(var3));
            }
        }

        return var1;
    }

    private static float ㅤࣦࣵࣥ(ㅤࣽ࣬ࣨ var0, double var1, double var3) {
        double var5 = Math.hypot(var1, var3);
        double var7 = var1 / var5;
        double var9 = var3 / var5;
        double var11 = 1.0 / Math.max(Math.abs(var7), Math.abs(var9));
        if (!var0.ㅤ࣯ࣴ࣪()) {
            return (float)var11;
        }

        double var13 = 0.0;

        for (int var15 = 1; var15 <= 64; var15++) {
            double var16 = var11 * var15 / 64.0;
            if (var0.ㅤࣦࣵࣥ(var16 * var7, var16 * var9)) {
                var13 = var16;
            }
        }

        if (var13 >= var11) {
            return (float)var11;
        }

        double var22 = var13;
        double var17 = Math.min(var11, var13 + var11 / 64.0);

        for (int var21 = 0; var21 < 20; var21++) {
            double var19 = (var22 + var17) * 0.5;
            if (var0.ㅤࣦࣵࣥ(var19 * var7, var19 * var9)) {
                var22 = var19;
            } else {
                var17 = var19;
            }
        }

        return (float)var22;
    }

    static double ㅤࣲ࣯ࣣ(double var0) {
        QuestBookStyle var2;
        return ㅤࣦࣵࣥ((var2 = QuestBookStyle.ㅤࣦࣵࣥ()).ㅤࣩࣾࣸ() * var0, var2.ㅤࣴࣳࣧ(), var2.ㅤࣺࣹࣵ());
    }

    static double ㅤࣲࣦࣻ(double var0) {
        QuestBookStyle var2;
        return ㅤࣦࣵࣥ(Math.round((var2 = QuestBookStyle.ㅤࣦࣵࣥ()).ㅤࣦࣥ࣬() * var0), var2.ㅤࣣࣵࣤ(), var2.ㅤࣶ࣮࣫());
    }

    static double ㅤ࣭ࣤࣳ(double var0) {
        QuestBookStyle var2;
        return ㅤࣦࣵࣥ((var2 = QuestBookStyle.ㅤࣦࣵࣥ()).ㅤࣻࣳࣨ() * var0, var2.ㅤࣦ࣮ࣸ(), var2.ㅤࣺࣾ࣬());
    }

    static double ㅤࣰࣥࣳ(double var0) {
        QuestBookStyle var2;
        return ㅤࣦࣵࣥ((var2 = QuestBookStyle.ㅤࣦࣵࣥ()).ㅤ࣮ࣣࣾ() * var0, var2.ㅤ࣭ࣼ࣫(), var2.ㅤ࣭ࣴࣻ());
    }

    static int ㅤ࣭ࣩࣶ(double var0) {
        double var2 = ㅤࣲࣦࣻ(var0) + ㅤ࣭ࣤࣳ(var0) + ㅤ࣯ࣴ࣪();
        double var4 = ㅤࣱࣳࣥ(var0) + ㅤ࣯ࣴ࣪(var0);
        return (int)Math.ceil(Math.max(ㅤࣲ࣯ࣣ(var0), Math.max(var2, var4)) + 1.5);
    }

    private static double ㅤࣦࣵࣥ(double var0, double var2, double var4) {
        return Math.max(var2, Math.min(var4, var0));
    }

    static float ㅤࣦࣵࣥ(float var0) {
        return Math.max(0.0F, Math.min(1.0F, var0));
    }

    static float[] ㅤࣦࣵࣥ(ㅤࣽ࣬ࣨ var0, int var1, int var2, int var3, int var4, int var5) {
        int var6 = (long)var4 * var5 << 4 <= 1200000L ? 4 : ((long)var4 * var5 << 2 <= 1200000L ? 2 : 1);
        int var7 = var4 * var6;
        int var8 = var5 * var6;
        int var9 = var7 * var8;
        if (ㅤࣥࣨࣻ.length < var9) {
            ㅤࣥࣨࣻ = new boolean[var9];
            ㅤ࣯ࣸࣨ = new float[var9];
            ㅤࣼࣨࣽ = new float[var9];
        }

        var9 = Math.max(var7, var8);
        if (ㅤࣦࣻࣧ.length < var9) {
            ㅤࣦࣻࣧ = new float[var9];
            ㅤࣲ࣮࣭ = new float[var9];
            ㅤࣰࣹࣳ = new int[var9];
            ㅤࣧࣼࣤ = new float[var9 + 1];
        }

        if (ㅤࣣࣸࣴ.length < var4 * var5) {
            ㅤࣣࣸࣴ = new float[var4 * var5];
        }

        double var10;
        double var12 = Math.cos(var10 = Math.toRadians(var3 / 10.0));
        double var14 = Math.sin(var10);
        double var16 = var1 / 2.0;
        double var18 = var2 / 2.0;
        double var20 = var4 / 2.0;
        double var22 = var5 / 2.0;
        boolean var32 = var0.ㅤ࣯ࣴ࣪();

        for (int var33 = 0; var33 < var8; var33++) {
            double var24 = (var33 + 0.5) / var6 - var22;

            for (int var36 = 0; var36 < var7; var36++) {
                double var26 = (var36 + 0.5) / var6 - var20;
                double var28 = var3 == 0 ? var26 : var26 * var12 + var24 * var14;
                double var30 = var3 == 0 ? var24 : -var26 * var14 + var24 * var12;
                ㅤࣥࣨࣻ[var33 * var7 + var36] = Math.abs(var28) <= var16 && Math.abs(var30) <= var18 && (!var32 || var0.ㅤࣦࣵࣥ(var28 / var16, var30 / var18));
            }
        }

        ㅤࣦࣵࣥ(var7, var8, var6, true);
        ㅤࣦࣵࣥ(var7, var8, var6, false);
        var2 = var6 == 1 ? 0 : var6 / 2 - 1;
        int var38 = var6 == 1 ? 0 : var6 / 2;

        for (int var25 = 0; var25 < var5; var25++) {
            var9 = (var25 * var6 + var2) * var7;
            int var39 = (var25 * var6 + var38) * var7;

            for (int var27 = 0; var27 < var4; var27++) {
                int var40 = var27 * var6 + var2;
                int var29 = var27 * var6 + var38;
                ㅤࣣࣸࣴ[var25 * var4 + var27] = (ㅤࣼࣨࣽ[var9 + var40] + ㅤࣼࣨࣽ[var9 + var29] + ㅤࣼࣨࣽ[var39 + var40] + ㅤࣼࣨࣽ[var39 + var29]) * 0.25F;
            }
        }

        return ㅤࣣࣸࣴ;
    }

    private static void ㅤࣦࣵࣥ(int var0, int var1, int var2, boolean var3) {
        for (int var4 = 0; var4 < var1; var4++) {
            int var5 = var4 * var0;

            for (int var6 = 0; var6 < var0; var6++) {
                ㅤࣦࣻࣧ[var6] = ㅤࣥࣨࣻ[var5 + var6] == var3 ? 0.0F : 1.0E20F;
            }

            ㅤ࣮࣭ࣺ(var0);
            System.arraycopy(ㅤࣲ࣮࣭, 0, ㅤ࣯ࣸࣨ, var5, var0);
        }

        float var9 = 1.0F / var2;

        for (int var10 = 0; var10 < var0; var10++) {
            for (int var11 = 0; var11 < var1; var11++) {
                ㅤࣦࣻࣧ[var11] = ㅤ࣯ࣸࣨ[var11 * var0 + var10];
            }

            ㅤ࣮࣭ࣺ(var1);

            for (int var12 = 0; var12 < var1; var12++) {
                var2 = var12 * var0 + var10;
                if (ㅤࣥࣨࣻ[var2] != var3) {
                    float var7 = ((float)Math.sqrt(ㅤࣲ࣮࣭[var12]) - 0.5F) * var9;
                    ㅤࣼࣨࣽ[var2] = var3 ? var7 : -var7;
                }
            }
        }
    }

    private static void ㅤ࣮࣭ࣺ(int var0) {
        int var1 = 0;
        ㅤࣰࣹࣳ[0] = 0;
        ㅤࣧࣼࣤ[0] = -1.0F / 0.0F;
        ㅤࣧࣼࣤ[1] = 1.0F / 0.0F;

        for (int var2 = 1; var2 < var0; var2++) {
            float var3 = ㅤࣦࣵࣥ(var2, ㅤࣰࣹࣳ[var1]);

            while (var3 <= ㅤࣧࣼࣤ[var1]) {
                var3 = ㅤࣦࣵࣥ(var2, ㅤࣰࣹࣳ[--var1]);
            }

            ㅤࣰࣹࣳ[++var1] = var2;
            ㅤࣧࣼࣤ[var1] = var3;
            ㅤࣧࣼࣤ[var1 + 1] = 1.0F / 0.0F;
        }

        var1 = 0;

        for (int var6 = 0; var6 < var0; var6++) {
            while (ㅤࣧࣼࣤ[var1 + 1] < var6) {
                var1++;
            }

            int var7 = ㅤࣰࣹࣳ[var1];
            float var4 = var6 - var7;
            ㅤࣲ࣮࣭[var6] = var4 * var4 + ㅤࣦࣻࣧ[var7];
        }
    }

    private static float ㅤࣦࣵࣥ(int var0, int var1) {
        return (ㅤࣦࣻࣧ[var0] + (float)var0 * var0 - (ㅤࣦࣻࣧ[var1] + (float)var1 * var1)) / (2.0F * var0 - 2.0F * var1);
    }

    static int ㅤࣺ࣬ࣾ(int var0, int var1, double var2) {
        int var4 = ㅤ࣮࣭ࣺ(var0 >>> 24, var1 >>> 24, var2);
        int var5 = ㅤ࣮࣭ࣺ(var0 >> 16 & 0xFF, var1 >> 16 & 0xFF, var2);
        int var6 = ㅤ࣮࣭ࣺ(var0 >> 8 & 0xFF, var1 >> 8 & 0xFF, var2);
        var0 = ㅤ࣮࣭ࣺ(var0 & 0xFF, var1 & 0xFF, var2);
        return var4 << 24 | var5 << 16 | var6 << 8 | var0;
    }

    private static int ㅤ࣮࣭ࣺ(int var0, int var1, double var2) {
        return Math.max(0, Math.min(255, (int)Math.round(var0 + (var1 - var0) * var2)));
    }

    @OnlyIn(Dist.CLIENT)
    public static final class ㅤ࣯ࣩࣥ {
        final long ㅤ࣮࣭ࣺ;
        final int ㅤࣦࣨࣻ;
        final ㅤࣽ࣬ࣨ ㅤ࣯ࣴ࣪;
        final int ㅤࣱࣳࣥ;
        final int ㅤࣥࣼࣷ;
        final int ㅤࣹࣳࣷ;
        private final int ㅤࣲ࣯ࣣ;
        final int ㅤࣲࣦࣻ;
        final int ㅤ࣭ࣤࣳ;
        final int ㅤࣰࣥࣳ;
        final long ㅤ࣭ࣩࣶ;
        final int ㅤࣦࣵࣥ;
        int ㅤࣺ࣬ࣾ;
        @Nullable
        private DynamicTexture ㅤࣹࣦ࣪;
        @Nullable
        ResourceLocation ㅤࣲࣶࣥ;

        ㅤ࣯ࣩࣥ(long var1, int var3, ㅤࣽ࣬ࣨ var4, int var5, int var6, int var7) {
            this.ㅤ࣮࣭ࣺ = var1;
            this.ㅤࣦࣨࣻ = var3;
            this.ㅤ࣯ࣴ࣪ = var4;
            this.ㅤࣱࣳࣥ = var5;
            this.ㅤࣥࣼࣷ = var6;
            this.ㅤࣹࣳࣷ = var7;
            this.ㅤࣦࣵࣥ = ㅤࣴࣻࣵ.ㅤࣲࣹ࣬++;
            if (var7 == 0) {
                this.ㅤࣲ࣯ࣣ = var5;
                this.ㅤࣲࣦࣻ = var6;
            } else {
                double var8;
                double var10 = Math.abs(Math.cos(var8 = Math.toRadians(var7 / 10.0)));
                double var12 = Math.abs(Math.sin(var8));
                this.ㅤࣲ࣯ࣣ = Math.max(1, (int)Math.ceil(var5 * var10 + var6 * var12 - 1.0E-6));
                this.ㅤࣲࣦࣻ = Math.max(1, (int)Math.ceil(var5 * var12 + var6 * var10 - 1.0E-6));
            }

            double var16 = Math.min(var5, var6);
            boolean var17 = var3 == 1;
            this.ㅤࣰࣥࣳ = var17 ? 4 : 9;
            this.ㅤ࣭ࣤࣳ = var17 ? ㅤࣴࣻࣵ.ㅤࣱࣳࣥ() : ㅤࣴࣻࣵ.ㅤ࣭ࣩࣶ(var16);
            int var11 = this.ㅤࣱࣳࣥ();
            int var18 = this.ㅤࣥࣼࣷ();
            this.ㅤ࣭ࣩࣶ = (long)var11 * this.ㅤࣰࣥࣳ * var18;
            float[] var13 = ㅤࣴࣻࣵ.ㅤࣦࣵࣥ(var4, var5, var6, var7, var11, var18);
            NativeImage var14 = new NativeImage(Format.RGBA, var11 * this.ㅤࣰࣥࣳ, var18, false);
            if (var17) {
                ㅤࣺ࣬ࣾ(var14, var13, var11, var18, var16);
            } else {
                ㅤࣦࣵࣥ(var14, var13, var11, var18, var16);
            }

            DynamicTexture var15 = new DynamicTexture(var14);
            ResourceLocation var2 = GTOCore.id("questbook/shape_" + var3 + "_" + var4.ㅤࣺ࣬ࣾ() + "_" + var5 + "x" + var6 + "_" + var7 + "_" + this.ㅤࣦࣵࣥ);
            Minecraft.getInstance().getTextureManager().register(var2, var15);
            var15.setFilter(true, false);
            this.ㅤࣹࣦ࣪ = var15;
            this.ㅤࣲࣶࣥ = var2;
        }

        private static void ㅤࣦࣵࣥ(NativeImage var0, float[] var1, int var2, int var3, double var4) {
            float var6 = (float)ㅤࣴࣻࣵ.ㅤࣺ࣬ࣾ(var4);
            float var7 = (float)ㅤࣴࣻࣵ.ㅤ࣮࣭ࣺ(var4);
            float var8 = (float)ㅤࣴࣻࣵ.ㅤࣲ࣯ࣣ(var4);
            float var9 = (float)ㅤࣴࣻࣵ.ㅤࣱࣳࣥ(var4);
            float var10 = var6 + (float)ㅤࣴࣻࣵ.ㅤࣦࣨࣻ(var4);
            float var11 = (float)ㅤࣴࣻࣵ.ㅤࣰࣥࣳ(var4);
            float var12;
            float var18;
            float var5 = (var18 = (var12 = (float)ㅤࣴࣻࣵ.ㅤࣲࣦࣻ(var4)) + (float)ㅤࣴࣻࣵ.ㅤ࣭ࣤࣳ(var4)) + (float)ㅤࣴࣻࣵ.ㅤ࣯ࣴ࣪();

            for (int var13 = 0; var13 < var3; var13++) {
                for (int var14 = 0; var14 < var2; var14++) {
                    float var15 = var1[var13 * var2 + var14];
                    float var16 = ㅤࣴࣻࣵ.ㅤࣦࣵࣥ(0.5F - var15);
                    float var17 = ㅤࣴࣻࣵ.ㅤࣦࣵࣥ(var15 + 0.5F);
                    ㅤࣦࣵࣥ(var0, 0, var2, var14, var13, var16);
                    ㅤࣦࣵࣥ(var0, 1, var2, var14, var13, var16 * ㅤࣴࣻࣵ.ㅤࣦࣵࣥ(var15 + var6 + 0.5F));
                    ㅤࣦࣵࣥ(var0, 2, var2, var14, var13, var16 * ㅤࣴࣻࣵ.ㅤࣦࣵࣥ(var15 + var7 + 0.5F));
                    ㅤࣦࣵࣥ(var0, 3, var2, var14, var13, var17 * ㅤࣴࣻࣵ.ㅤࣦࣵࣥ(var8 - var15 + 0.5F));
                    ㅤࣦࣵࣥ(var0, 4, var2, var14, var13, var15 <= 0.0F ? 1.0F : (var9 > 0.0F ? 1.0F - ㅤࣦࣵࣥ(var15 / var9) : 0.0F));
                    ㅤࣦࣵࣥ(var0, 5, var2, var14, var13, var16 * ㅤࣴࣻࣵ.ㅤࣦࣵࣥ(var15 + var10 + 0.5F));
                    ㅤࣦࣵࣥ(var0, 6, var2, var14, var13, ㅤࣴࣻࣵ.ㅤࣦࣵࣥ(var15 - var12 + 0.5F) * ㅤࣴࣻࣵ.ㅤࣦࣵࣥ(var18 - var15 + 0.5F));
                    ㅤࣦࣵࣥ(var0, 7, var2, var14, var13, var17 * ㅤࣴࣻࣵ.ㅤࣦࣵࣥ(var5 - var15 + 0.5F));
                    ㅤࣦࣵࣥ(var0, 8, var2, var14, var13, var16 * ㅤࣴࣻࣵ.ㅤࣦࣵࣥ(var15 + var11 + 0.5F));
                }
            }
        }

        private static void ㅤࣺ࣬ࣾ(NativeImage var0, float[] var1, int var2, int var3, double var4) {
            QuestBookStyle var6 = QuestBookStyle.ㅤࣦࣵࣥ();
            float var7 = (float)ㅤࣴࣻࣵ.ㅤࣥࣼࣷ(var4);
            float var8 = (float)var6.ㅤࣩࣩࣦ();
            float var14 = (float)var6.ㅤࣲ࣯ࣻ();
            float var13 = var7 + (float)ㅤࣴࣻࣵ.ㅤࣹࣳࣷ(var4);

            for (int var5 = 0; var5 < var3; var5++) {
                for (int var9 = 0; var9 < var2; var9++) {
                    float var10 = var1[var5 * var2 + var9];
                    float var11 = ㅤࣴࣻࣵ.ㅤࣦࣵࣥ(0.5F - var10);
                    float var12 = ㅤࣴࣻࣵ.ㅤࣦࣵࣥ(var10 + 0.5F);
                    ㅤࣦࣵࣥ(var0, 0, var2, var9, var5, var11 * ㅤࣴࣻࣵ.ㅤࣦࣵࣥ(var10 + var7 + 0.5F));
                    ㅤࣦࣵࣥ(var0, 3, var2, var9, var5, ㅤࣴࣻࣵ.ㅤࣦࣵࣥ(-var10 - var7 + 0.5F) * ㅤࣴࣻࣵ.ㅤࣦࣵࣥ(var10 + var13 + 0.5F));
                    ㅤࣦࣵࣥ(var0, 1, var2, var9, var5, var12 * ㅤࣴࣻࣵ.ㅤࣦࣵࣥ(var8 - var10 + 0.5F));
                    ㅤࣦࣵࣥ(var0, 2, var2, var9, var5, var14 > 0.0F ? var12 * (1.0F - ㅤࣦࣵࣥ((var10 - var8) / var14)) : 0.0F);
                }
            }
        }

        private static float ㅤࣦࣵࣥ(float var0) {
            float var1;
            float var10000 = var1 = ㅤࣴࣻࣵ.ㅤࣦࣵࣥ(var0);
            return var10000 * var10000 * (3.0F - var1 * 2.0F);
        }

        private static void ㅤࣦࣵࣥ(NativeImage var0, int var1, int var2, int var3, int var4, float var5) {
            var0.setPixelRGBA(var1 * var2 + var3, var4, Math.round(ㅤࣴࣻࣵ.ㅤࣦࣵࣥ(var5) * 255.0F) << 24 | 16777215);
        }

        public int ㅤࣦࣵࣥ() {
            return this.ㅤࣱࣳࣥ;
        }

        public int ㅤࣺ࣬ࣾ() {
            return this.ㅤࣥࣼࣷ;
        }

        public int ㅤ࣮࣭ࣺ() {
            return this.ㅤࣲ࣯ࣣ;
        }

        public int ㅤࣦࣨࣻ() {
            return this.ㅤࣲࣦࣻ;
        }

        public int ㅤ࣯ࣴ࣪() {
            return this.ㅤ࣭ࣤࣳ;
        }

        public int ㅤࣱࣳࣥ() {
            return this.ㅤࣲ࣯ࣣ + 2 * this.ㅤ࣭ࣤࣳ;
        }

        public int ㅤࣥࣼࣷ() {
            return this.ㅤࣲࣦࣻ + 2 * this.ㅤ࣭ࣤࣳ;
        }

        public double ㅤࣦࣵࣥ(int var1) {
            return (double)var1 / this.ㅤࣱࣳࣥ;
        }

        void ㅤࣹࣳࣷ() {
            if (this.ㅤࣲࣶࣥ != null) {
                Minecraft.getInstance().getTextureManager().release(this.ㅤࣲࣶࣥ);
                ㅤࣴࣻࣵ.ㅤࣩࣨࣴ = ㅤࣴࣻࣵ.ㅤࣩࣨࣴ - this.ㅤ࣭ࣩࣶ;
            }

            this.ㅤࣲࣶࣥ = null;
            this.ㅤࣹࣦ࣪ = null;
        }
    }

    @OnlyIn(Dist.CLIENT)
    public static final class ㅤࣩࣸࣻ {
        @Nullable
        private ResourceLocation ㅤࣦࣵࣥ;
        @Nullable
        private BufferBuilder ㅤࣺ࣬ࣾ;

        public void ㅤࣦࣵࣥ(Matrix4f var1, ㅤࣣࣴ࣬ var2, ㅤࣴࣻࣵ.ㅤ࣯ࣩࣥ var3, int var4, double var5, double var7, int var9, int var10) {
            this.ㅤࣦࣵࣥ(var1, var2, var3, var4, var5, var7, var9, var10, var10);
        }

        public void ㅤࣦࣵࣥ(Matrix4f var1, ㅤࣣࣴ࣬ var2, ㅤࣴࣻࣵ.ㅤ࣯ࣩࣥ var3, int var4, double var5, double var7, int var9, int var10, int var11) {
            ResourceLocation var12 = var3.ㅤࣲࣶࣥ;
            if ((var10 | var11) >>> 24 != 0 && var9 > 0 && var12 != null) {
                double var13 = var3.ㅤࣦࣵࣥ(var9);
                double var15 = var3.ㅤࣱࣳࣥ() * var13 / 2.0;
                double var17 = var3.ㅤࣥࣼࣷ() * var13 / 2.0;
                float var24 = var2.ㅤࣥࣼࣷ(var5 - var15);
                float var22 = var2.ㅤࣥࣼࣷ(var5 + var15);
                float var6 = var2.ㅤࣹࣳࣷ(var7 - var17);
                float var21 = var2.ㅤࣹࣳࣷ(var7 + var17);
                int var23 = var10;
                int var8 = var11;
                if (var23 != var8) {
                    double var19 = (double)var3.ㅤ࣭ࣤࣳ / var3.ㅤࣲࣦࣻ;
                    var23 = ㅤࣴࣻࣵ.ㅤࣺ࣬ࣾ(var10, var11, -var19);
                    var8 = ㅤࣴࣻࣵ.ㅤࣺ࣬ࣾ(var10, var11, var19 + 1.0);
                }

                this.ㅤࣦࣵࣥ(var12, var1, var24, var6, var22, var21, (float)var4 / var3.ㅤࣰࣥࣳ, (float)(var4 + 1) / var3.ㅤࣰࣥࣳ, var23, var8);
            }
        }

        void ㅤࣦࣵࣥ(ResourceLocation var1, Matrix4f var2, float var3, float var4, float var5, float var6, float var7, float var8, int var9, int var10) {
            if (var1 != this.ㅤࣦࣵࣥ || this.ㅤࣺ࣬ࣾ == null) {
                this.ㅤࣦࣵࣥ();
                this.ㅤࣦࣵࣥ = var1;
                this.ㅤࣺ࣬ࣾ = Tesselator.getInstance().getBuilder();
                this.ㅤࣺ࣬ࣾ.begin(Mode.QUADS, DefaultVertexFormat.POSITION_COLOR_TEX);
            }

            BufferBuilder var11 = this.ㅤࣺ࣬ࣾ;
            this.ㅤࣺ࣬ࣾ.vertex(var2, var3, var4, 0.0F).color(var9 >> 16 & 0xFF, var9 >> 8 & 0xFF, var9 & 0xFF, var9 >>> 24).uv(var7, 0.0F).endVertex();
            var11.vertex(var2, var3, var6, 0.0F).color(var10 >> 16 & 0xFF, var10 >> 8 & 0xFF, var10 & 0xFF, var10 >>> 24).uv(var7, 1.0F).endVertex();
            var11.vertex(var2, var5, var6, 0.0F).color(var10 >> 16 & 0xFF, var10 >> 8 & 0xFF, var10 & 0xFF, var10 >>> 24).uv(var8, 1.0F).endVertex();
            var11.vertex(var2, var5, var4, 0.0F).color(var9 >> 16 & 0xFF, var9 >> 8 & 0xFF, var9 & 0xFF, var9 >>> 24).uv(var8, 0.0F).endVertex();
        }

        public void ㅤࣦࣵࣥ() {
            ResourceLocation var1 = this.ㅤࣦࣵࣥ;
            BufferBuilder var2 = this.ㅤࣺ࣬ࣾ;
            this.ㅤࣦࣵࣥ = null;
            this.ㅤࣺ࣬ࣾ = null;
            if (var1 != null && var2 != null) {
                RenderSystem.setShaderTexture(0, var1);
                RenderSystem.setShader(GameRenderer::getPositionColorTexShader);
                RenderSystem.enableBlend();
                RenderSystem.defaultBlendFunc();
                RenderSystem.disableDepthTest();
                BufferUploader.drawWithShader(var2.end());
                RenderSystem.enableDepthTest();
                RenderSystem.disableBlend();
            }
        }
    }
}
