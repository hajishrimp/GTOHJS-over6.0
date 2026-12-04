package com.gtolib;

import com.mojang.blaze3d.vertex.VertexConsumer;
import it.unimi.dsi.fastutil.ints.IntArrayList;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.RenderType;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import org.joml.Matrix4f;

@OnlyIn(Dist.CLIENT)
public final class ㅤࣶࣤ࣫ {
    public static final ㅤࣶࣤ࣫.ㅤࣩࣸࣻ ㅤࣦࣵࣥ = new ㅤࣶࣤ࣫.ㅤࣩࣸࣻ(
        "..KKKKK..", ".KAAAAAK.", "KAAAWAAAK", "KAAAWAAAK", "KAAAWAAAK", "KAAAAAAAK", "KAAAWAAAK", ".KAAAAAK.", "..KKKKK.."
    );
    public static final ㅤࣶࣤ࣫.ㅤࣩࣸࣻ ㅤࣺ࣬ࣾ = new ㅤࣶࣤ࣫.ㅤࣩࣸࣻ("......KKK", ".....KAAK", ".KK.KAAK.", "KAAKAAK..", "KAAAAK...", ".KAAK....", "..KK.....");
    public static final ㅤࣶࣤ࣫.ㅤࣩࣸࣻ ㅤ࣮࣭ࣺ = new ㅤࣶࣤ࣫.ㅤࣩࣸࣻ("AAAAA..", "A...A..", "A.AAAAA", "A.A...A", "AAA...A", "..A...A", "..AAAAA");
    public static final ㅤࣶࣤ࣫.ㅤࣩࣸࣻ ㅤࣦࣨࣻ = new ㅤࣶࣤ࣫.ㅤࣩࣸࣻ(".AAAAA.", ".A...A.", ".A...A.", "A.....A", "AAAAAAA", "...A...", "...A...", "...A...");
    public static final int ㅤ࣯ࣴ࣪ = 8;
    public static final ㅤࣶࣤ࣫.ㅤࣩࣸࣻ ㅤࣱࣳࣥ = new ㅤࣶࣤ࣫.ㅤࣩࣸࣻ(".KKKKKK.", "KAAWWAAK", "KAAWWAAK", "KAAWWAAK", "KAAAAAAK", "KAAWWAAK", "KAAAAAAK", ".KKKKKK.");
    public static final ㅤࣶࣤ࣫.ㅤࣩࣸࣻ ㅤࣥࣼࣷ = new ㅤࣶࣤ࣫.ㅤࣩࣸࣻ(".KKK.", "KAWAK", "KAWAK", "KAWAK", "KAAAK", "KAWAK", ".KKK.");
    public static final ㅤࣶࣤ࣫.ㅤࣩࣸࣻ ㅤࣹࣳࣷ = new ㅤࣶࣤ࣫.ㅤࣩࣸࣻ("A....", "AA...", "AAA..", "AAAA.", "AAAAA", "AAAA.", "AAA..", "AA...", "A....");
    public static final ㅤࣶࣤ࣫.ㅤࣩࣸࣻ ㅤࣲ࣯ࣣ = new ㅤࣶࣤ࣫.ㅤࣩࣸࣻ("AAAAAAAAA", ".AAAAAAA.", "..AAAAA..", "...AAA...", "....A....");
    public static final int ㅤࣲࣦࣻ = 3;
    public static final int ㅤ࣭ࣤࣳ = 5;
    public static final ㅤࣶࣤ࣫.ㅤࣩࣸࣻ[] ㅤࣰࣥࣳ = new ㅤࣶࣤ࣫.ㅤࣩࣸࣻ[]{
        new ㅤࣶࣤ࣫.ㅤࣩࣸࣻ("AAA", "A.A", "A.A", "A.A", "AAA"),
        new ㅤࣶࣤ࣫.ㅤࣩࣸࣻ(".A.", "AA.", ".A.", ".A.", "AAA"),
        new ㅤࣶࣤ࣫.ㅤࣩࣸࣻ("AAA", "..A", "AAA", "A..", "AAA"),
        new ㅤࣶࣤ࣫.ㅤࣩࣸࣻ("AAA", "..A", "AAA", "..A", "AAA"),
        new ㅤࣶࣤ࣫.ㅤࣩࣸࣻ("A.A", "A.A", "AAA", "..A", "..A"),
        new ㅤࣶࣤ࣫.ㅤࣩࣸࣻ("AAA", "A..", "AAA", "..A", "AAA"),
        new ㅤࣶࣤ࣫.ㅤࣩࣸࣻ("AAA", "A..", "AAA", "A.A", "AAA"),
        new ㅤࣶࣤ࣫.ㅤࣩࣸࣻ("AAA", "..A", "..A", "..A", "..A"),
        new ㅤࣶࣤ࣫.ㅤࣩࣸࣻ("AAA", "A.A", "AAA", "A.A", "AAA"),
        new ㅤࣶࣤ࣫.ㅤࣩࣸࣻ("AAA", "A.A", "AAA", "..A", "AAA")
    };
    public static final ㅤࣶࣤ࣫.ㅤࣩࣸࣻ ㅤ࣭ࣩࣶ = new ㅤࣶࣤ࣫.ㅤࣩࣸࣻ("...", ".A.", "AAA", ".A.", "...");
    public static final ㅤࣶࣤ࣫.ㅤࣩࣸࣻ ㅤࣹࣦ࣪ = new ㅤࣶࣤ࣫.ㅤࣩࣸࣻ("...KK...", ".KKAAKK.", "KAAAAAAK", "KAAAAAAK", "KAAAAAAK", "KAAAAAAK", ".KKAAKK.", "...KK...");
    public static final ㅤࣶࣤ࣫.ㅤࣩࣸࣻ ㅤࣲࣶࣥ = new ㅤࣶࣤ࣫.ㅤࣩࣸࣻ("..KKKK..", ".KAAAAK.", "KAAAAAAK", "KAAAAAAK", "KAAAAAAK", "KAAAAAAK", ".KAAAAK.", "..KKKK..");
    public static final ㅤࣶࣤ࣫.ㅤࣩࣸࣻ ㅤࣩࣴࣻ = new ㅤࣶࣤ࣫.ㅤࣩࣸࣻ("........", ".KKKKKK.", ".KAAAAK.", ".KAAAAK.", ".KAAAAK.", ".KAAAAK.", ".KKKKKK.", "........");
    public static final ㅤࣶࣤ࣫.ㅤࣩࣸࣻ ㅤ࣮ࣽࣨ = new ㅤࣶࣤ࣫.ㅤࣩࣸࣻ("........", "..KKKK..", ".KAAAAK.", ".KAAAAK.", ".KAAAAK.", ".KAAAAK.", "..KKKK..", "........");

    private ㅤࣶࣤ࣫() {
    }

    public static void ㅤࣦࣵࣥ(GuiGraphics var0, ㅤࣶࣤ࣫.ㅤࣩࣸࣻ var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8) {
        if (var4 > 0) {
            ㅤࣦࣵࣥ(var0, var1, (float)var2, (float)var3, (float)var4, var5, var6, var7, var8);
        }
    }

    private static void ㅤࣦࣵࣥ(GuiGraphics var0, ㅤࣶࣤ࣫.ㅤࣩࣸࣻ var1, float var2, float var3, float var4, int var5, int var6, int var7, int var8) {
        VertexConsumer var9 = var0.bufferSource().getBuffer(RenderType.gui());
        Matrix4f var14 = var0.pose().last().pose();
        int[] var15 = var1.ㅤ࣮࣭ࣺ;

        for (byte var10 = 0; var10 < var15.length; var10 += 4) {
            int var10000 = switch (var15[var10 + 3]) {
                case 0 -> var7;
                case 1 -> var5;
                case 2 -> var6;
                default -> var8;
            };
            int var11 = var10000;
            if (var10000 >>> 24 != 0) {
                float var12 = var2 + var15[var10] * var4;
                float var13 = var3 + var15[var10 + 1] * var4;
                ㅤࣦࣵࣥ(var9, var14, var12, var13, var12 + var15[var10 + 2] * var4, var13 + var4, var11);
            }
        }
    }

    public static void ㅤࣦࣵࣥ(GuiGraphics var0, ㅤࣶࣤ࣫.ㅤࣩࣸࣻ var1, int var2, int var3, int var4, int var5) {
        ㅤࣦࣵࣥ(var0, var1, var2, var3, var4, var5, var5, var5, var5);
    }

    public static void ㅤࣦࣵࣥ(GuiGraphics var0, int var1, int var2, int var3, int var4, int var5) {
        if (var3 > var1 && var4 > var2 && var5 >>> 24 != 0) {
            ㅤࣦࣵࣥ(var0.bufferSource().getBuffer(RenderType.gui()), var0.pose().last().pose(), var1, var2, var3, var4, var5);
        }
    }

    static void ㅤࣦࣵࣥ(GuiGraphics var0, ㅤࣣࣴ࣬ var1, int var2, int var3, int var4, int var5, int var6) {
        if (var4 > var2 && var5 > var3 && var6 >>> 24 != 0) {
            ㅤࣦࣵࣥ(
                var0.bufferSource().getBuffer(RenderType.gui()),
                var0.pose().last().pose(),
                var1.ㅤࣥࣼࣷ(var2),
                var1.ㅤࣹࣳࣷ(var3),
                var1.ㅤࣥࣼࣷ(var4),
                var1.ㅤࣹࣳࣷ(var5),
                var6
            );
        }
    }

    static void ㅤࣦࣵࣥ(GuiGraphics var0, ㅤࣣࣴ࣬ var1, int var2, int var3, int var4, int var5, int var6, int var7) {
        if (var6 > 0 && var4 > var2 && var5 > var3 && var7 >>> 24 != 0) {
            ㅤࣦࣵࣥ(var0, var1, var2 - var6, var3 - var6, var4 + var6, var3, var7);
            ㅤࣦࣵࣥ(var0, var1, var2 - var6, var5, var4 + var6, var5 + var6, var7);
            ㅤࣦࣵࣥ(var0, var1, var2 - var6, var3, var2, var5, var7);
            ㅤࣦࣵࣥ(var0, var1, var4, var3, var4 + var6, var5, var7);
        }
    }

    public static void ㅤࣺ࣬ࣾ(GuiGraphics var0, int var1, int var2, int var3, int var4, int var5) {
        if (var3 > 0 && var4 > 0 && var5 >>> 24 != 0) {
            VertexConsumer var6 = var0.bufferSource().getBuffer(RenderType.gui());
            Matrix4f var7 = var0.pose().last().pose();
            var3 = var1 + var3;
            var4 = var2 + var4;
            ㅤࣦࣵࣥ(var6, var7, var1, var2, var3, var2 + 1, var5);
            ㅤࣦࣵࣥ(var6, var7, var1, var4 - 1, var3, var4, var5);
            ㅤࣦࣵࣥ(var6, var7, var1, var2 + 1, var1 + 1, var4 - 1, var5);
            ㅤࣦࣵࣥ(var6, var7, var3 - 1, var2 + 1, var3, var4 - 1, var5);
        }
    }

    private static void ㅤࣦࣵࣥ(VertexConsumer var0, Matrix4f var1, float var2, float var3, float var4, float var5, int var6) {
        int var7 = var6 >>> 24;
        int var8 = var6 >> 16 & 0xFF;
        int var9 = var6 >> 8 & 0xFF;
        var6 &= 255;
        var0.vertex(var1, var2, var3, 0.0F).color(var8, var9, var6, var7).endVertex();
        var0.vertex(var1, var2, var5, 0.0F).color(var8, var9, var6, var7).endVertex();
        var0.vertex(var1, var4, var5, 0.0F).color(var8, var9, var6, var7).endVertex();
        var0.vertex(var1, var4, var3, 0.0F).color(var8, var9, var6, var7).endVertex();
    }

    @OnlyIn(Dist.CLIENT)
    public static final class ㅤࣩࣸࣻ {
        private final int ㅤࣦࣵࣥ;
        private final int ㅤࣺ࣬ࣾ;
        final int[] ㅤ࣮࣭ࣺ;

        ㅤࣩࣸࣻ(String... var1) {
            this.ㅤࣺ࣬ࣾ = var1.length;
            int var2 = 0;
            IntArrayList var3 = new IntArrayList();

            for (int var4 = 0; var4 < var1.length; var4++) {
                String var5 = var1[var4];
                var2 = Math.max(var2, var5.length());
                int var6 = 0;

                while (var6 < var5.length()) {
                    int var7;
                    if ((var7 = ㅤࣦࣵࣥ(var5.charAt(var6))) < 0) {
                        var6++;
                    } else {
                        int var8 = var6;

                        while (var6 < var5.length() && ㅤࣦࣵࣥ(var5.charAt(var6)) == var7) {
                            var6++;
                        }

                        var3.add(var8);
                        var3.add(var4);
                        var3.add(var6 - var8);
                        var3.add(var7);
                    }
                }
            }

            this.ㅤࣦࣵࣥ = var2;
            this.ㅤ࣮࣭ࣺ = var3.toIntArray();
        }

        private static int ㅤࣦࣵࣥ(char var0) {
            switch (var0) {
                case 'A':
                    return 1;
                case 'K':
                    return 0;
                case 'L':
                    return 2;
                case 'W':
                    return 3;
                default:
                    return -1;
            }
        }

        public int ㅤࣦࣵࣥ() {
            return this.ㅤࣦࣵࣥ;
        }

        public int ㅤࣺ࣬ࣾ() {
            return this.ㅤࣺ࣬ࣾ;
        }
    }
}
