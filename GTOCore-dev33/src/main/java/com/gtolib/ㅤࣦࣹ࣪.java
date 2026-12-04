package com.gtolib;

import com.gregtechceu.gtceu.uipro.canvas.CanvasItem;
import com.gregtechceu.gtceu.uipro.canvas.CanvasLayer;
import com.gregtechceu.gtceu.uipro.canvas.CanvasPainter;
import com.gregtechceu.gtceu.uipro.canvas.CanvasRect;
import com.gregtechceu.gtceu.uipro.canvas.ItemLayer;
import com.gregtechceu.gtceu.uipro.render.UIDraw;
import com.gregtechceu.gtceu.uipro.styletemplate.UITheme;
import com.gtolib.monitor.client.MonitorClient;
import com.mojang.blaze3d.vertex.PoseStack;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import java.util.Iterator;
import java.util.List;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.util.Mth;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import org.jetbrains.annotations.Nullable;

@OnlyIn(Dist.CLIENT)
public final class ㅤࣦࣹ࣪ {
    private static final int ㅤࣦࣵࣥ = 40;
    private static final float ㅤࣺ࣬ࣾ = 6.0F;
    private static final double ㅤ࣮࣭ࣺ = 3.0;
    private static final int ㅤࣦࣨࣻ = 24;
    static final Component ㅤ࣯ࣴ࣪ = Component.translatable("gtocore.monitor.editor.staging");
    private static ㅤࣦࣹ࣪.ㅤ࣯ࣩࣥ ㅤࣱࣳࣥ = ㅤࣦࣹ࣪.ㅤ࣯ࣩࣥ.NONE;
    @Nullable
    private static ㅤࣩࣤ࣪.ㅤ࣯ࣩࣥ ㅤࣥࣼࣷ;
    private static int ㅤࣹࣳࣷ = -1;
    private static float ㅤࣲ࣯ࣣ;
    private static float ㅤࣲࣦࣻ;
    private static double ㅤ࣭ࣤࣳ;
    private static double ㅤࣰࣥࣳ;
    private static boolean ㅤ࣭ࣩࣶ;
    private static int ㅤࣹࣦ࣪;
    private static int ㅤࣲࣶࣥ;
    private static int ㅤࣩࣴࣻ;
    private static int ㅤ࣮ࣽࣨ;
    private static int ㅤࣹ࣪ࣵ;
    private static int ㅤ࣫ࣼࣴ;
    private static boolean ㅤࣱࣾࣧ;

    private ㅤࣦࣹ࣪() {
    }

    static BlockPos ㅤࣦࣵࣥ(ㅤࣾࣨࣸ var0) {
        return var0.ㅤࣦࣨࣻ();
    }

    static Direction ㅤࣺ࣬ࣾ(ㅤࣾࣨࣸ var0) {
        return var0.ㅤ࣯ࣴ࣪();
    }

    public static void ㅤࣦࣵࣥ(ㅤࣰࣽࣧ var0) {
        ㅤࣾࣨࣸ var1;
        final ㅤࣺࣣࣻ var2 = (var1 = var0.ㅤࣺ࣬ࣾ()).ㅤࣦࣵࣥ();
        final int var3 = var1.ㅤࣺ࣬ࣾ();
        final int var4 = var1.ㅤ࣮࣭ࣺ();
        var0.addLayer(new CanvasLayer() {
            public CanvasRect bounds() {
                int var1x = var2 != null && !var2.ㅤࣰࣥࣳ.isEmpty() ? 240 : 0;
                return CanvasRect.of(0.0F, -24.0F, var3 * 40 + var1x, var4 * 40 + 24);
            }

            public void draw(CanvasPainter var1, @Nullable CanvasItem var2x) {
                int var5 = Math.min(255, UITheme.CANVAS_GRID_ACCENT >>> 24 << 1) << 24 | UITheme.CANVAS_GRID_ACCENT & 16777215;
                int var3x = var3 * 40;
                int var4x = var4 * 40;
                var1.fill(-1.0F, -1.0F, var3x + 1, 1.0F, var5);
                var1.fill(-1.0F, var4x - 1, var3x + 1, var4x + 1, var5);
                var1.fill(-1.0F, 1.0F, 1.0F, var4x - 1, var5);
                var1.fill(var3x - 1, 1.0F, var3x + 1, var4x - 1, var5);
                if (var2 != null && !var2.ㅤࣰࣥࣳ.isEmpty()) {
                    var1.flush();
                    ㅤࣲࣦ࣫.ㅤࣦࣵࣥ(var1.graphics(), ㅤࣦࣹ࣪.ㅤ࣯ࣴ࣪, var3 * 40 + 40, -24, UITheme.TEXT_SECONDARY);
                }
            }
        });
        ItemLayer var5 = new ItemLayer();
        if (var2 != null) {
            Iterator var6 = var2.ㅤ࣭ࣤࣳ.iterator();

            while (var6.hasNext()) {
                ㅤࣺࣣࣻ.ㅤࣩࣸࣻ var7;
                if ((var7 = (ㅤࣺࣣࣻ.ㅤࣩࣸࣻ)var6.next()).ㅤࣦࣵࣥ()) {
                    var5.add(new ㅤࣦࣹ࣪.ㅤࣩࣸࣻ(var0, var7, false, var7.x() * 40, var7.y() * 40));
                }
            }

            var6 = var2.ㅤ࣭ࣤࣳ.iterator();

            while (var6.hasNext()) {
                ㅤࣺࣣࣻ.ㅤࣩࣸࣻ var11;
                if (!(var11 = (ㅤࣺࣣࣻ.ㅤࣩࣸࣻ)var6.next()).ㅤࣦࣵࣥ()) {
                    var5.add(new ㅤࣦࣹ࣪.ㅤࣩࣸࣻ(var0, var11, false, var11.x() * 40, var11.y() * 40));
                }
            }

            int var10 = 0;

            for (ㅤࣺࣣࣻ.ㅤࣩࣸࣻ var8 : var2.ㅤࣰࣥࣳ) {
                var5.add(new ㅤࣦࣹ࣪.ㅤࣩࣸࣻ(var0, var8, true, var3 * 40 + 40, var10));
                var10 += var8.h() * 40 + 20;
            }
        }

        var0.addLayer(var5);
        var0.addLayer(CanvasLayer.of(var4x -> {
            if (ㅤࣱࣾࣧ) {
                ㅤࣺࣣࣻ var8x;
                boolean var9x = (var8x = var1.ㅤࣦࣵࣥ()) != null && var8x.ㅤࣦࣵࣥ(ㅤࣩࣴࣻ, ㅤ࣮ࣽࣨ, ㅤࣹ࣪ࣵ, ㅤ࣫ࣼࣴ, ㅤࣹࣳࣷ, var3, var4);
                var4x.flush();
                GuiGraphics var15 = var4x.graphics();
                float var14 = var0.scale();
                PoseStack var5x = var15.pose();
                int var6x = ㅤࣲࣦ࣫.ㅤࣦࣵࣥ(ㅤࣩࣴࣻ);
                int var7x = ㅤࣲࣦ࣫.ㅤࣦࣵࣥ(ㅤ࣮ࣽࣨ);
                var3 = ㅤࣲࣦ࣫.ㅤࣦࣵࣥ(ㅤࣩࣴࣻ + ㅤࣹ࣪ࣵ, var3);
                var4 = ㅤࣲࣦ࣫.ㅤࣦࣵࣥ(ㅤ࣮ࣽࣨ + ㅤ࣫ࣼࣴ, var4);
                var5x.pushPose();
                var5x.translate(var6x, var7x, 0.0F);
                var5x.scale(1.0F / var14, 1.0F / var14, 1.0F);
                var3 = Math.round((var3 - var6x) * var14);
                var4 = Math.round((var4 - var7x) * var14);
                if (var9x) {
                    UIDraw.selectionFrame(var15, 0, 0, var3, var4);
                } else {
                    UIDraw.selectionFrame(var15, 0, 0, var3, var4, UITheme.STATUS_OFFLINE);
                }

                var5x.popPose();
            }
        }));
    }

    private static int ㅤࣦࣵࣥ(float var0) {
        return Mth.floor(var0 / 40.0F);
    }

    public static boolean ㅤࣦࣵࣥ(ㅤࣰࣽࣧ var0, double var1, double var3, int var5) {
        ㅤࣾࣨࣸ var6 = var0.ㅤࣺ࣬ࣾ();
        if (var5 == 0 && var6.ㅤࣱࣳࣥ()) {
            ㅤࣺࣣࣻ var14;
            if ((var14 = var6.ㅤࣦࣵࣥ()) == null) {
                return false;
            }

            float var7 = var0.ㅤࣦࣵࣥ(var1);
            float var8 = var0.ㅤࣺ࣬ࣾ(var3);
            ㅤ࣭ࣤࣳ = var1;
            ㅤࣰࣥࣳ = var3;
            ㅤ࣭ࣩࣶ = false;
            ㅤࣱࣾࣧ = false;
            CanvasItem var2;
            if (!((var2 = var0.itemAt(var1, var3)) instanceof ㅤࣦࣹ࣪.ㅤࣩࣸࣻ)) {
                int var11 = ㅤࣦࣵࣥ(var7);
                int var13 = ㅤࣦࣵࣥ(var8);
                if (var11 >= 0 && var13 >= 0 && var11 < var6.ㅤࣺ࣬ࣾ() && var13 < var6.ㅤ࣮࣭ࣺ()) {
                    if (!var14.ㅤࣦࣵࣥ(var11, var13, 1, 1, -1, var6.ㅤࣺ࣬ࣾ(), var6.ㅤ࣮࣭ࣺ())) {
                        return false;
                    }

                    ㅤࣱࣳࣥ = ㅤࣦࣹ࣪.ㅤ࣯ࣩࣥ.AREA;
                    ㅤࣹࣳࣷ = -1;
                    ㅤࣹࣦ࣪ = var11;
                    ㅤࣲࣶࣥ = var13;
                    ㅤࣩࣴࣻ = var11;
                    ㅤ࣮ࣽࣨ = var13;
                    ㅤࣹ࣪ࣵ = 1;
                    ㅤ࣫ࣼࣴ = 1;
                    return true;
                } else {
                    return false;
                }
            } else {
                ㅤࣦࣹ࣪.ㅤࣩࣸࣻ var10;
                ㅤࣺࣣࣻ.ㅤࣩࣸࣻ var12;
                ㅤࣹࣳࣷ = (var12 = (var10 = (ㅤࣦࣹ࣪.ㅤࣩࣸࣻ)var2).card()).id();
                float var9 = 6.0F / var0.scale();
                if (!var10.parked()
                    && var7 >= var10.ㅤࣦࣵࣥ(var6) - var9
                    && var7 <= var10.ㅤࣦࣵࣥ(var6) + var9 / 2.0F
                    && var8 >= var10.ㅤࣺ࣬ࣾ(var6) - var9
                    && var8 <= var10.ㅤࣺ࣬ࣾ(var6) + var9 / 2.0F) {
                    ㅤࣱࣳࣥ = ㅤࣦࣹ࣪.ㅤ࣯ࣩࣥ.RESIZE;
                } else {
                    ㅤࣱࣳࣥ = ㅤࣦࣹ࣪.ㅤ࣯ࣩࣥ.MOVE;
                    ㅤࣲ࣯ࣣ = var10.parked() ? 20.0F : var7 - var10.px();
                    ㅤࣲࣦࣻ = var10.parked() ? 20.0F : var8 - var10.py();
                }

                ㅤࣩࣴࣻ = var12.x();
                ㅤ࣮ࣽࣨ = var12.y();
                ㅤࣹ࣪ࣵ = var12.w();
                ㅤ࣫ࣼࣴ = var12.h();
                return true;
            }
        } else {
            return false;
        }
    }

    public static boolean ㅤࣦࣵࣥ(ㅤࣰࣽࣧ var0, double var1, double var3) {
        if (ㅤࣱࣳࣥ == ㅤࣦࣹ࣪.ㅤ࣯ࣩࣥ.NONE) {
            return false;
        }

        if (!ㅤ࣭ࣩࣶ && Math.abs(var1 - ㅤ࣭ࣤࣳ) < 3.0 && Math.abs(var3 - ㅤࣰࣥࣳ) < 3.0) {
            return true;
        }

        ㅤ࣭ࣩࣶ = true;
        ㅤࣱࣾࣧ = true;
        ㅤࣾࣨࣸ var5 = var0.ㅤࣺ࣬ࣾ();
        float var9 = var0.ㅤࣦࣵࣥ(var1);
        float var7 = var0.ㅤࣺ࣬ࣾ(var3);
        int var2 = var5.ㅤࣺ࣬ࣾ();
        int var10 = var5.ㅤ࣮࣭ࣺ();
        switch (ㅤࣱࣳࣥ) {
            case MOVE:
                ㅤࣩࣴࣻ = Math.round((var9 - ㅤࣲ࣯ࣣ) / 40.0F);
                ㅤ࣮ࣽࣨ = Math.round((var7 - ㅤࣲࣦࣻ) / 40.0F);
                ㅤࣺࣣࣻ var13;
                if ((var13 = var5.ㅤࣦࣵࣥ()) != null && var13.ㅤࣦࣵࣥ(ㅤࣹࣳࣷ) == null) {
                    ㅤࣺࣣࣻ.ㅤࣩࣸࣻ var17 = null;
                    Iterator var19 = var13.ㅤࣰࣥࣳ.iterator();

                    while (var19.hasNext()) {
                        ㅤࣺࣣࣻ.ㅤࣩࣸࣻ var8;
                        if ((var8 = (ㅤࣺࣣࣻ.ㅤࣩࣸࣻ)var19.next()).id() == ㅤࣹࣳࣷ) {
                            var17 = var8;
                        }
                    }

                    ㅤࣰࣻ࣪ var20;
                    if ((var20 = var17 == null ? null : ㅤࣰࣻ࣪.ㅤࣦࣵࣥ(var17.kind())) != null) {
                        ㅤࣹ࣪ࣵ = Math.max(var20.minWidth(), Math.min(var17.w(), var2));
                        ㅤ࣫ࣼࣴ = Math.max(var20.minHeight(), Math.min(var17.h(), var10));
                        if (ㅤࣦࣵࣥ(ㅤࣩࣴࣻ, ㅤ࣮ࣽࣨ, var2, var10)) {
                            ㅤࣦࣵࣥ(var13, var20, var17, var2, var10);
                        }
                    }
                }
                break;
            case RESIZE:
                ㅤࣺࣣࣻ var12;
                ㅤࣺࣣࣻ.ㅤࣩࣸࣻ var16;
                ㅤࣰࣻ࣪ var18;
                ㅤࣹ࣪ࣵ = Math.max(
                    (var18 = (var16 = (var12 = var5.ㅤࣦࣵࣥ()) == null ? null : var12.ㅤࣦࣵࣥ(ㅤࣹࣳࣷ)) == null ? null : ㅤࣰࣻ࣪.ㅤࣦࣵࣥ(var16.kind())) == null
                        ? 1
                        : var18.minWidth(),
                    Math.round(var9 / 40.0F) - ㅤࣩࣴࣻ
                );
                ㅤ࣫ࣼࣴ = Math.max(var18 == null ? 1 : var18.minHeight(), Math.round(var7 / 40.0F) - ㅤ࣮ࣽࣨ);
                break;
            case AREA:
                int var11 = Mth.clamp(ㅤࣦࣵࣥ(var9), 0, var2 - 1);
                int var15 = Mth.clamp(ㅤࣦࣵࣥ(var7), 0, var10 - 1);
                ㅤࣩࣴࣻ = Math.min(ㅤࣹࣦ࣪, var11);
                ㅤ࣮ࣽࣨ = Math.min(ㅤࣲࣶࣥ, var15);
                ㅤࣹ࣪ࣵ = Math.abs(var11 - ㅤࣹࣦ࣪) + 1;
                ㅤ࣫ࣼࣴ = Math.abs(var15 - ㅤࣲࣶࣥ) + 1;
                break;
            case NEW:
                ㅤࣺࣣࣻ var4 = var5.ㅤࣦࣵࣥ();
                ㅤࣰࣻ࣪ var14 = ㅤࣥࣼࣷ == null ? null : ㅤࣰࣻ࣪.ㅤࣦࣵࣥ(ㅤࣥࣼࣷ.kind());
                if (var4 == null || var14 == null) {
                    ㅤࣱࣾࣧ = false;
                    return true;
                }

                ㅤࣩࣴࣻ = ㅤࣦࣵࣥ(var9);
                ㅤ࣮ࣽࣨ = ㅤࣦࣵࣥ(var7);
                int[] var6;
                ㅤࣹ࣪ࣵ = (var6 = ㅤࣦࣵࣥ(ㅤࣩࣴࣻ, ㅤ࣮ࣽࣨ, var2, var10) ? ㅤࣾࣨࣸ.ㅤࣦࣵࣥ(var4, var14, ㅤࣩࣴࣻ, ㅤ࣮ࣽࣨ, 1, 1, false, var2, var10) : null) == null
                    ? Math.min(var14.defaultWidth(), var2)
                    : var6[0];
                ㅤ࣫ࣼࣴ = var6 == null ? Math.min(var14.defaultHeight(), var10) : var6[1];
        }

        return true;
    }

    private static boolean ㅤࣦࣵࣥ(int var0, int var1, int var2, int var3) {
        return var0 >= 0 && var1 >= 0 && var0 < var2 && var1 < var3;
    }

    private static void ㅤࣦࣵࣥ(ㅤࣺࣣࣻ var0, ㅤࣰࣻ࣪ var1, ㅤࣺࣣࣻ.ㅤࣩࣸࣻ var2, int var3, int var4) {
        int var5 = 0;

        for (int var6 = Math.min(var2.w(), var3 - ㅤࣩࣴࣻ); var6 >= var1.minWidth(); var6--) {
            for (int var7 = Math.min(var2.h(), var4 - ㅤ࣮ࣽࣨ); var7 >= var1.minHeight(); var7--) {
                if (var6 * var7 > var5 && var0.ㅤࣦࣵࣥ(ㅤࣩࣴࣻ, ㅤ࣮ࣽࣨ, var6, var7, var2.id(), var3, var4)) {
                    var5 = var6 * var7;
                    ㅤࣹ࣪ࣵ = var6;
                    ㅤ࣫ࣼࣴ = var7;
                }
            }
        }
    }

    public static boolean ㅤࣦࣵࣥ(ㅤࣰࣽࣧ var0, double var1, double var3, int var5, boolean var6) {
        ㅤࣾࣨࣸ var7;
        ㅤࣺࣣࣻ var8 = (var7 = var0.ㅤࣺ࣬ࣾ()).ㅤࣦࣵࣥ();
        CanvasItem var2;
        if (var5 == 1 && var6 && (var2 = var0.itemAt(var1, var3)) instanceof ㅤࣦࣹ࣪.ㅤࣩࣸࣻ) {
            ㅤࣦࣹ࣪.ㅤࣩࣸࣻ var12 = (ㅤࣦࣹ࣪.ㅤࣩࣸࣻ)var2;
            var0.ㅤ࣯ࣴ࣪ = var12.card().id();
            var7.ㅤࣦࣵࣥ(var12.card().id());
            return true;
        }

        if (ㅤࣱࣳࣥ == ㅤࣦࣹ࣪.ㅤ࣯ࣩࣥ.NONE) {
            return false;
        }

        ㅤࣦࣹ࣪.ㅤ࣯ࣩࣥ var10 = ㅤࣱࣳࣥ;
        boolean var13 = ㅤࣱࣾࣧ;
        ㅤࣱࣳࣥ = ㅤࣦࣹ࣪.ㅤ࣯ࣩࣥ.NONE;
        ㅤࣱࣾࣧ = false;
        if (var8 == null) {
            return true;
        }

        if (var10 != ㅤࣦࣹ࣪.ㅤ࣯ࣩࣥ.NEW) {
            if (var10 == ㅤࣦࣹ࣪.ㅤ࣯ࣩࣥ.AREA) {
                if (!ㅤ࣭ࣩࣶ) {
                    if (var0.ㅤ࣯ࣴ࣪ != -1) {
                        var0.ㅤ࣯ࣴ࣪ = -1;
                        var7.ㅤࣹࣳࣷ();
                    } else {
                        var7.ㅤࣦࣵࣥ(ㅤࣩࣴࣻ, ㅤ࣮ࣽࣨ, 1, 1, false);
                    }
                } else {
                    var7.ㅤࣦࣵࣥ(ㅤࣩࣴࣻ, ㅤ࣮ࣽࣨ, ㅤࣹ࣪ࣵ, ㅤ࣫ࣼࣴ, true);
                }

                return true;
            } else {
                if (!ㅤ࣭ࣩࣶ) {
                    var0.ㅤ࣯ࣴ࣪ = ㅤࣹࣳࣷ;
                    var7.ㅤࣦࣵࣥ(ㅤࣹࣳࣷ);
                    return true;
                }

                if (var8.ㅤࣦࣵࣥ(ㅤࣩࣴࣻ, ㅤ࣮ࣽࣨ, ㅤࣹ࣪ࣵ, ㅤ࣫ࣼࣴ, ㅤࣹࣳࣷ, var7.ㅤࣺ࣬ࣾ(), var7.ㅤ࣮࣭ࣺ())) {
                    var7.ㅤࣦࣵࣥ(new ㅤࣲࣦࣣ.ㅤࣩࣸࣻ.ㅤ࣯ࣩࣥ(var8.ㅤࣥࣼࣷ, ㅤࣹࣳࣷ, ㅤࣩࣴࣻ, ㅤ࣮ࣽࣨ, ㅤࣹ࣪ࣵ, ㅤ࣫ࣼࣴ));
                    var0.ㅤ࣯ࣴ࣪ = ㅤࣹࣳࣷ;
                }

                return true;
            }
        } else {
            ㅤࣩࣤ࣪.ㅤ࣯ࣩࣥ var9 = ㅤࣥࣼࣷ;
            ㅤࣥࣼࣷ = null;
            ㅤࣰࣻ࣪ var11;
            if ((var11 = var9 == null ? null : ㅤࣰࣻ࣪.ㅤࣦࣵࣥ(var9.kind())) == null) {
                return true;
            }

            if (ㅤ࣭ࣩࣶ) {
                if (var13 && var8.ㅤࣦࣵࣥ(ㅤࣩࣴࣻ, ㅤ࣮ࣽࣨ, ㅤࣹ࣪ࣵ, ㅤ࣫ࣼࣴ, -1, var7.ㅤࣺ࣬ࣾ(), var7.ㅤ࣮࣭ࣺ(), ㅤࣰࣻ࣪.ㅤ࣭ࣤࣳ.id().equals(var9.kind()))) {
                    var7.ㅤࣦࣵࣥ(var9, ㅤࣩࣴࣻ, ㅤ࣮ࣽࣨ, ㅤࣹ࣪ࣵ, ㅤ࣫ࣼࣴ);
                }

                return true;
            } else {
                for (int var14 = 0; var14 < var7.ㅤ࣮࣭ࣺ(); var14++) {
                    for (int var15 = 0; var15 < var7.ㅤࣺ࣬ࣾ(); var15++) {
                        int[] var4;
                        if ((var4 = ㅤࣾࣨࣸ.ㅤࣦࣵࣥ(var8, var11, var15, var14, 1, 1, false, var7.ㅤࣺ࣬ࣾ(), var7.ㅤ࣮࣭ࣺ())) != null) {
                            var7.ㅤࣦࣵࣥ(var9, var15, var14, var4[0], var4[1]);
                            return true;
                        }
                    }
                }

                return true;
            }
        }
    }

    public static void ㅤࣦࣵࣥ(ㅤࣾࣨࣸ var0, ㅤࣩࣤ࣪.ㅤ࣯ࣩࣥ var1, double var2, double var4) {
        if (ㅤࣰࣻ࣪.ㅤࣦࣵࣥ(var1.kind()) != null && var0.ㅤࣦࣵࣥ() != null) {
            ㅤࣱࣳࣥ = ㅤࣦࣹ࣪.ㅤ࣯ࣩࣥ.NEW;
            ㅤࣥࣼࣷ = var1;
            ㅤࣹࣳࣷ = -1;
            ㅤ࣭ࣩࣶ = false;
            ㅤࣱࣾࣧ = false;
            ㅤ࣭ࣤࣳ = var2;
            ㅤࣰࣥࣳ = var4;
            var0.ㅤࣥࣼࣷ().ㅤࣺ࣬ࣾ(var2, var4);
        }
    }

    @Nullable
    public static ㅤ࣬ࣷࣾ ㅤࣦࣵࣥ(BlockPos var0, Direction var1, int var2) {
        return (ㅤ࣬ࣷࣾ)MonitorClient.ㅤࣺ࣬ࣾ.ㅤ࣮࣭ࣺ(var0, var1).get(var2);
    }

    @Nullable
    public static ㅤࣩࣤ࣪.ㅤ࣯ࣩࣥ ㅤࣦࣵࣥ() {
        return ㅤࣱࣳࣥ == ㅤࣦࣹ࣪.ㅤ࣯ࣩࣥ.NEW ? ㅤࣥࣼࣷ : null;
    }

    public static boolean ㅤࣦࣵࣥ(ㅤࣾࣨࣸ var0, int var1, int var2) {
        ㅤࣰࣽࣧ var3 = var0.ㅤࣥࣼࣷ();
        boolean var11 = (var2 & 2) != 0;
        ㅤࣺࣣࣻ var4 = var0.ㅤࣦࣵࣥ();
        if (var1 == 256) {
            if (ㅤࣱࣳࣥ != ㅤࣦࣹ࣪.ㅤ࣯ࣩࣥ.NONE) {
                ㅤࣱࣳࣥ = ㅤࣦࣹ࣪.ㅤ࣯ࣩࣥ.NONE;
                ㅤࣱࣾࣧ = false;
                return true;
            } else if (var0.ㅤࣲ࣯ࣣ()) {
                var0.ㅤࣹࣳࣷ();
                return true;
            } else if (var3.ㅤ࣯ࣴ࣪ != -1) {
                var3.ㅤ࣯ࣴ࣪ = -1;
                return true;
            } else {
                return false;
            }
        } else {
            if (var0.isTextInputFocused()) {
                return false;
            }

            if (var11 && var1 == 90) {
                if (Screen.hasShiftDown()) {
                    var0.ㅤ࣭ࣤࣳ();
                } else {
                    var0.ㅤࣲࣦࣻ();
                }

                return true;
            } else {
                if (var11 && var1 == 89) {
                    var0.ㅤ࣭ࣤࣳ();
                    return true;
                }

                if (var4 != null && var3.ㅤ࣯ࣴ࣪ != -1) {
                    ㅤࣺࣣࣻ.ㅤࣩࣸࣻ var12;
                    if ((var12 = var4.ㅤࣦࣵࣥ(var3.ㅤ࣯ࣴ࣪)) == null) {
                        return false;
                    }

                    if (var1 != 261 && var1 != 259) {
                        int var13 = var1 == 263 ? -1 : (var1 == 262 ? 1 : 0);
                        var1 = var1 == 265 ? -1 : (var1 == 264 ? 1 : 0);
                        if (var13 == 0 && var1 == 0) {
                            return false;
                        }

                        int var5 = var12.x();
                        int var6 = var12.y();
                        int var7 = var12.w();
                        int var8 = var12.h();
                        if (Screen.hasShiftDown()) {
                            var7 += var13;
                            var8 += var1;
                        } else {
                            var5 += var13;
                            var6 += var1;
                        }

                        ㅤࣰࣻ࣪ var10;
                        if ((var10 = ㅤࣰࣻ࣪.ㅤࣦࣵࣥ(var12.kind())) == null || var7 >= var10.minWidth() && var8 >= var10.minHeight()) {
                            if (var4.ㅤࣦࣵࣥ(var5, var6, var7, var8, var12.id(), var0.ㅤࣺ࣬ࣾ(), var0.ㅤ࣮࣭ࣺ())) {
                                var0.ㅤࣦࣵࣥ(new ㅤࣲࣦࣣ.ㅤࣩࣸࣻ.ㅤ࣯ࣩࣥ(var4.ㅤࣥࣼࣷ, var12.id(), var5, var6, var7, var8));
                            }

                            return true;
                        } else {
                            return true;
                        }
                    } else {
                        var0.ㅤࣦࣵࣥ(new ㅤࣲࣦࣣ.ㅤࣩࣸࣻ.ㅤࣩࣶࣤ(var4.ㅤࣥࣼࣷ, var12.id()));
                        var3.ㅤ࣯ࣴ࣪ = -1;
                        return true;
                    }
                } else {
                    return false;
                }
            }
        }
    }

    enum ㅤ࣯ࣩࣥ {
        NONE,
        MOVE,
        RESIZE,
        AREA,
        NEW;
    }

    record ㅤࣩࣸࣻ(ㅤࣰࣽࣧ canvas, ㅤࣺࣣࣻ.ㅤࣩࣸࣻ card, boolean parked, int px, int py) implements CanvasItem {
        ㅤࣩࣸࣻ(ㅤࣰࣽࣧ canvas, ㅤࣺࣣࣻ.ㅤࣩࣸࣻ card, boolean parked, int px, int py) {
            this.canvas = canvas;
            this.card = card;
            this.parked = parked;
            this.px = px;
            this.py = py;
        }

        public CanvasRect bounds() {
            ㅤࣾࣨࣸ var1 = this.canvas.ㅤࣺ࣬ࣾ();
            return CanvasRect.of(this.ㅤࣦࣵࣥ(), this.ㅤࣺ࣬ࣾ(), this.ㅤࣦࣵࣥ(var1) - this.ㅤࣦࣵࣥ(), this.ㅤࣺ࣬ࣾ(var1) - this.ㅤࣺ࣬ࣾ());
        }

        public void drawShape(CanvasPainter var1, boolean var2) {
        }

        public void drawContent(CanvasPainter var1, boolean var2) {
            ㅤࣾࣨࣸ var3 = this.canvas.ㅤࣺ࣬ࣾ();
            Int2ObjectOpenHashMap var4 = MonitorClient.ㅤࣺ࣬ࣾ.ㅤ࣮࣭ࣺ(ㅤࣦࣹ࣪.ㅤࣦࣵࣥ(var3), ㅤࣦࣹ࣪.ㅤࣺ࣬ࣾ(var3));
            var1.flush();
            GuiGraphics var8 = var1.graphics();
            int var5 = this.ㅤࣦࣵࣥ();
            int var6 = this.ㅤࣺ࣬ࣾ();
            int var7 = this.ㅤࣦࣵࣥ(var3);
            int var10 = this.ㅤࣺ࣬ࣾ(var3);
            ㅤࣲࣦ࣫.ㅤࣦࣵࣥ(var8, this.card, (ㅤ࣬ࣷࣾ)var4.get(this.card.id()), var5, var6, var7 - var5, var10 - var6, var2, this.parked);
            if (!this.parked && (var2 || this.canvas.ㅤ࣯ࣴ࣪ == this.card.id()) && this.canvas.ㅤࣺ࣬ࣾ().ㅤࣱࣳࣥ()) {
                float var9 = 1.0F / this.canvas.scale();
                var8.pose().pushPose();
                var8.pose().translate(var7, var10, 0.0F);
                var8.pose().scale(var9, var9, 1.0F);
                UIDraw.resizeGrip(var8, 0, 0, true, false);
                var8.pose().popPose();
            }
        }

        int ㅤࣦࣵࣥ() {
            return this.parked ? this.px + 6 : ㅤࣲࣦ࣫.ㅤࣦࣵࣥ(this.card.x());
        }

        int ㅤࣺ࣬ࣾ() {
            return this.parked ? this.py + 6 : ㅤࣲࣦ࣫.ㅤࣦࣵࣥ(this.card.y());
        }

        int ㅤࣦࣵࣥ(ㅤࣾࣨࣸ var1) {
            return this.parked ? this.px + this.card.w() * 40 - 6 : ㅤࣲࣦ࣫.ㅤࣦࣵࣥ(this.card.x() + this.card.w(), var1.ㅤࣺ࣬ࣾ());
        }

        int ㅤࣺ࣬ࣾ(ㅤࣾࣨࣸ var1) {
            return this.parked ? this.py + this.card.h() * 40 - 6 : ㅤࣲࣦ࣫.ㅤࣦࣵࣥ(this.card.y() + this.card.h(), var1.ㅤ࣮࣭ࣺ());
        }

        public boolean isSelected() {
            return this.canvas.ㅤ࣯ࣴ࣪ == this.card.id();
        }

        public List<Component> tooltip() {
            ㅤࣰࣻ࣪ var1;
            return (var1 = ㅤࣰࣻ࣪.ㅤࣦࣵࣥ(this.card.kind())) == null ? List.of() : List.of(var1.ㅤࣦࣨࣻ());
        }
    }
}
