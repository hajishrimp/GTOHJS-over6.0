package com.gtolib.monitor.client;

import com.gregtechceu.gtceu.uipro.canvas.CanvasItem;
import com.gregtechceu.gtceu.uipro.canvas.CanvasLayer;
import com.gregtechceu.gtceu.uipro.canvas.CanvasPainter;
import com.gregtechceu.gtceu.uipro.canvas.CanvasRect;
import com.gregtechceu.gtceu.uipro.canvas.ItemLayer;
import com.gregtechceu.gtceu.uipro.render.UIDraw;
import com.gregtechceu.gtceu.uipro.styletemplate.UITheme;
import com.gtolib.ㅤࣩࣤ࣪;
import com.gtolib.ㅤ࣭࣪ࣸ;
import com.gtolib.ㅤ࣯࣮ࣷ;
import com.gtolib.ㅤࣰࣻ࣪;
import com.gtolib.ㅤࣺࣣࣻ;
import com.gtolib.ㅤࣺࣹࣼ;
import com.gtolib.monitor.HudBoard;
import com.gtolib.monitor.HudPanels;
import com.gtolib.monitor.MonitorHud;
import com.mojang.blaze3d.vertex.PoseStack;
import java.util.Iterator;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.renderer.Rect2i;
import net.minecraft.network.chat.Component;
import net.minecraft.util.Mth;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import org.jetbrains.annotations.Nullable;

@OnlyIn(Dist.CLIENT)
public final class MonitorHudEditorClient {
    private static final int ㅤࣺ࣬ࣾ = 20;
    static final int ㅤ࣮࣭ࣺ = Math.round(3.0F);
    private static final float ㅤࣦࣨࣻ = 6.0F;
    private static final double ㅤ࣯ࣴ࣪ = 3.0;
    private static final int ㅤࣱࣳࣥ = 6;
    public static final int ㅤࣦࣵࣥ = 10;
    private static final int ㅤࣥࣼࣷ = 182;
    private static final int ㅤࣹࣳࣷ = 39;
    static MonitorHudEditorClient.ㅤ࣯ࣩࣥ ㅤࣲ࣯ࣣ = MonitorHudEditorClient.ㅤ࣯ࣩࣥ.NONE;
    @Nullable
    private static ㅤࣩࣤ࣪.ㅤ࣯ࣩࣥ ㅤࣲࣦࣻ;
    static int ㅤ࣭ࣤࣳ = -1;
    private static float ㅤࣰࣥࣳ;
    private static float ㅤ࣭ࣩࣶ;
    private static double ㅤࣹࣦ࣪;
    private static double ㅤࣲࣶࣥ;
    private static boolean ㅤࣩࣴࣻ;
    public static int ㅤ࣮ࣽࣨ;
    public static int ㅤࣹ࣪ࣵ;
    public static int ㅤ࣫ࣼࣴ;
    public static int ㅤࣱࣾࣧ;
    public static boolean ㅤࣰࣶࣷ;
    private static int ㅤࣩ࣭ࣨ;
    private static int ㅤ࣬ࣾࣨ;
    private static int ㅤࣲ࣮ࣤ;
    private static int ㅤࣶࣵࣤ;
    private static int ㅤࣲࣦࣵ;
    private static int ㅤࣶࣾࣷ;
    private static boolean ㅤ࣬ࣻࣤ;

    private MonitorHudEditorClient() {
    }

    public static int ㅤࣦࣵࣥ() {
        return Minecraft.getInstance().getWindow().getGuiScaledWidth();
    }

    public static int ㅤࣺ࣬ࣾ() {
        return Minecraft.getInstance().getWindow().getGuiScaledHeight();
    }

    public static void ㅤࣦࣵࣥ(ㅤࣺࣹࣼ var0) {
        if (var0.ㅤࣦࣨࣻ()) {
            ㅤ࣭࣪ࣸ.ㅤࣦࣵࣥ(var0.getGui().getModularUIGui());
        } else {
            ㅤ࣭࣪ࣸ.ㅤ࣮࣭ࣺ();
        }
    }

    public static int ㅤ࣮࣭ࣺ() {
        return MonitorHudClient.board().ㅤࣹࣳࣷ;
    }

    public static boolean previewBounds(int var0, Rect2i var1) {
        if (ㅤࣰࣶࣷ && ㅤ࣭ࣤࣳ == var0 && (ㅤࣲ࣯ࣣ == MonitorHudEditorClient.ㅤ࣯ࣩࣥ.MOVE || ㅤࣲ࣯ࣣ == MonitorHudEditorClient.ㅤ࣯ࣩࣥ.RESIZE)) {
            var1.setPosition(ㅤ࣮ࣽࣨ, ㅤࣹ࣪ࣵ);
            var1.setWidth(ㅤ࣫ࣼࣴ * 20);
            var1.setHeight(ㅤࣱࣾࣧ * 20);
            return true;
        } else {
            return false;
        }
    }

    public static void ㅤࣺ࣬ࣾ(ㅤࣺࣹࣼ var0) {
        var0.fit(CanvasRect.of(0.0F, 0.0F, ㅤࣦࣵࣥ(), ㅤࣺ࣬ࣾ()), 6.0F, 2.0F, false);
    }

    public static boolean ㅤࣦࣵࣥ(ㅤࣺࣹࣼ var0, int var1, int var2, int var3) {
        return var1 != ㅤ࣮࣭ࣺ() || var2 != ㅤࣦࣵࣥ() || var3 != ㅤࣺ࣬ࣾ();
    }

    public static void ㅤ࣮࣭ࣺ(final ㅤࣺࣹࣼ var0) {
        HudBoard var1 = MonitorHudClient.board();
        final int var2 = ㅤࣦࣵࣥ();
        final int var3 = ㅤࣺ࣬ࣾ();
        var0.addLayer(
            new CanvasLayer() {
                public CanvasRect bounds() {
                    return CanvasRect.of(0.0F, 0.0F, var2, var3);
                }

                public void draw(CanvasPainter var1, @Nullable CanvasItem var2x) {
                    int var4 = Math.min(255, UITheme.CANVAS_GRID_ACCENT >>> 24 << 1) << 24 | UITheme.CANVAS_GRID_ACCENT & 16777215;
                    var1.fill(-1.0F, -1.0F, var2 + 1, 1.0F, var4);
                    var1.fill(-1.0F, var3 - 1, var2 + 1, var3 + 1, var4);
                    var1.fill(-1.0F, 1.0F, 1.0F, var3 - 1, var4);
                    var1.fill(var2 - 1, 1.0F, var2 + 1, var3 - 1, var4);
                    if (!var0.ㅤ࣮࣭ࣺ()) {
                        int var5 = (var2 - 182) / 2;
                        var1.fill(var5, var3 - 39, var5 + 182, var3 - 1, UITheme.SEGMENT_HOVER);
                    }

                    if (MonitorHudEditorClient.ㅤࣰࣶࣷ) {
                        int var6;
                        int var3x = (
                                var6 = HudBoard.ㅤࣦࣵࣥ(
                                    MonitorHudEditorClient.ㅤ࣮ࣽࣨ,
                                    MonitorHudEditorClient.ㅤࣹ࣪ࣵ,
                                    MonitorHudEditorClient.ㅤ࣫ࣼࣴ * 20,
                                    MonitorHudEditorClient.ㅤࣱࣾࣧ * 20,
                                    var2,
                                    var3
                                )
                            )
                            % 3;
                        int var7 = var6 / 3;
                        var1.fill(var2 * var3x / 3, var3 * var7 / 3, var2 * (var3x + 1) / 3, var3 * (var7 + 1) / 3, UITheme.SEGMENT_HOVER);
                    }
                }
            }
        );
        ItemLayer var4 = new ItemLayer();
        Iterator var5 = var1.ㅤࣲࣦࣻ.iterator();

        while (var5.hasNext()) {
            HudBoard.Entry var6;
            if ((var6 = (HudBoard.Entry)var5.next()).card().ㅤࣦࣵࣥ()) {
                var4.add(new MonitorHudEditorClient.ㅤࣩࣸࣻ(var0, var6, var6.ㅤࣦࣵࣥ(var2), var6.ㅤࣺ࣬ࣾ(var3)));
            }
        }

        var5 = var1.ㅤࣲࣦࣻ.iterator();

        while (var5.hasNext()) {
            HudBoard.Entry var8;
            if (!(var8 = (HudBoard.Entry)var5.next()).card().ㅤࣦࣵࣥ()) {
                var4.add(new MonitorHudEditorClient.ㅤࣩࣸࣻ(var0, var8, var8.ㅤࣦࣵࣥ(var2), var8.ㅤࣺ࣬ࣾ(var3)));
            }
        }

        var0.addLayer(var4);
        var0.addLayer(CanvasLayer.of(var1x -> {
            if (ㅤࣰࣶࣷ) {
                var1x.flush();
                GuiGraphics var4x = var1x.graphics();
                float var3x = var0.scale();
                PoseStack var2x;
                (var2x = var4x.pose()).pushPose();
                var2x.translate(ㅤ࣮ࣽࣨ + ㅤ࣮࣭ࣺ, ㅤࣹ࣪ࣵ + ㅤ࣮࣭ࣺ, 0.0F);
                var2x.scale(1.0F / var3x, 1.0F / var3x, 1.0F);
                UIDraw.selectionFrame(var4x, 0, 0, Math.round((ㅤ࣫ࣼࣴ * 20 - 2 * ㅤ࣮࣭ࣺ) * var3x), Math.round((ㅤࣱࣾࣧ * 20 - 2 * ㅤ࣮࣭ࣺ) * var3x));
                var2x.popPose();
            }
        }));
    }

    private static int ㅤࣦࣵࣥ(ㅤࣰࣻ࣪ var0, String var1) {
        HudPanels.ㅤࣩࣸࣻ var2;
        return (var2 = var0 == ㅤࣰࣻ࣪.ㅤࣲ࣯ࣣ ? HudPanels.ㅤࣺ࣬ࣾ(var1) : null) != null
            ? var2.defaultWidth()
            : Math.max(var0.minWidth(), (var0.defaultWidth() + 1) / 2);
    }

    private static int ㅤࣺ࣬ࣾ(ㅤࣰࣻ࣪ var0, String var1) {
        HudPanels.ㅤࣩࣸࣻ var2;
        return (var2 = var0 == ㅤࣰࣻ࣪.ㅤࣲ࣯ࣣ ? HudPanels.ㅤࣺ࣬ࣾ(var1) : null) != null
            ? var2.defaultHeight()
            : Math.max(var0.minHeight(), (var0.defaultHeight() + 1) / 2);
    }

    private static int ㅤ࣮࣭ࣺ(ㅤࣰࣻ࣪ var0, String var1) {
        HudPanels.ㅤࣩࣸࣻ var2;
        return (var2 = var0 == ㅤࣰࣻ࣪.ㅤࣲ࣯ࣣ ? HudPanels.ㅤࣺ࣬ࣾ(var1) : null) != null ? var2.minWidth() : var0.minWidth();
    }

    private static int ㅤࣦࣨࣻ(ㅤࣰࣻ࣪ var0, String var1) {
        HudPanels.ㅤࣩࣸࣻ var2;
        return (var2 = var0 == ㅤࣰࣻ࣪.ㅤࣲ࣯ࣣ ? HudPanels.ㅤࣺ࣬ࣾ(var1) : null) != null ? var2.minHeight() : var0.minHeight();
    }

    private static int ㅤࣦࣵࣥ(float var0) {
        return Math.round(var0 / 10.0F) * 10;
    }

    public static boolean ㅤࣦࣵࣥ(ㅤࣺࣹࣼ var0, double var1, double var3, int var5) {
        ㅤ࣯࣮ࣷ var6 = var0.ㅤࣺ࣬ࣾ();
        if (var5 == 0 && var6.ㅤࣱࣳࣥ()) {
            ㅤࣹࣦ࣪ = var1;
            ㅤࣲࣶࣥ = var3;
            ㅤࣩࣴࣻ = false;
            ㅤࣰࣶࣷ = false;
            float var13 = var0.ㅤࣦࣵࣥ(var1);
            float var14 = var0.ㅤࣺ࣬ࣾ(var3);
            CanvasItem var2;
            if (!((var2 = var0.itemAt(var1, var3)) instanceof MonitorHudEditorClient.ㅤࣩࣸࣻ)) {
                int var9 = ㅤࣦࣵࣥ();
                int var11 = ㅤࣺ࣬ࣾ();
                if (!(var13 < 0.0F) && !(var14 < 0.0F) && !(var13 >= var9) && !(var14 >= var11)) {
                    ㅤࣲ࣯ࣣ = MonitorHudEditorClient.ㅤ࣯ࣩࣥ.AREA;
                    ㅤ࣭ࣤࣳ = -1;
                    ㅤࣩ࣭ࣨ = Mth.clamp((int)Math.floor(var13 / 10.0F) * 10, 0, var9);
                    ㅤ࣬ࣾࣨ = Mth.clamp((int)Math.floor(var14 / 10.0F) * 10, 0, var11);
                    ㅤ࣮ࣽࣨ = ㅤࣩ࣭ࣨ;
                    ㅤࣹ࣪ࣵ = ㅤ࣬ࣾࣨ;
                    ㅤ࣫ࣼࣴ = 1;
                    ㅤࣱࣾࣧ = 1;
                    return true;
                } else {
                    return false;
                }
            } else {
                MonitorHudEditorClient.ㅤࣩࣸࣻ var8;
                ㅤࣺࣣࣻ.ㅤࣩࣸࣻ var10;
                ㅤ࣭ࣤࣳ = (var10 = (var8 = (MonitorHudEditorClient.ㅤࣩࣸࣻ)var2).entry().card()).id();
                int var12 = var8.x() + var8.entry().ㅤࣦࣵࣥ() - ㅤ࣮࣭ࣺ;
                int var4 = var8.y() + var8.entry().ㅤࣺ࣬ࣾ() - ㅤ࣮࣭ࣺ;
                float var7 = 6.0F / var0.scale();
                ㅤࣲ࣯ࣣ = var13 >= var12 - var7 && var13 <= var12 + var7 / 2.0F && var14 >= var4 - var7 && var14 <= var4 + var7 / 2.0F
                    ? MonitorHudEditorClient.ㅤ࣯ࣩࣥ.RESIZE
                    : MonitorHudEditorClient.ㅤ࣯ࣩࣥ.MOVE;
                ㅤࣰࣥࣳ = var13 - var8.x();
                ㅤ࣭ࣩࣶ = var14 - var8.y();
                ㅤ࣮ࣽࣨ = var8.x();
                ㅤࣹ࣪ࣵ = var8.y();
                ㅤ࣫ࣼࣴ = var10.w();
                ㅤࣱࣾࣧ = var10.h();
                return true;
            }
        } else {
            return false;
        }
    }

    public static boolean ㅤࣦࣵࣥ(ㅤࣺࣹࣼ var0, double var1, double var3) {
        if (ㅤࣲ࣯ࣣ == MonitorHudEditorClient.ㅤ࣯ࣩࣥ.NONE) {
            return false;
        }

        if (!ㅤࣩࣴࣻ && Math.abs(var1 - ㅤࣹࣦ࣪) < 3.0 && Math.abs(var3 - ㅤࣲࣶࣥ) < 3.0) {
            return true;
        }

        ㅤࣩࣴࣻ = true;
        ㅤࣰࣶࣷ = true;
        float var8 = var0.ㅤࣦࣵࣥ(var1);
        float var7 = var0.ㅤࣺ࣬ࣾ(var3);
        int var2 = ㅤࣦࣵࣥ();
        int var9 = ㅤࣺ࣬ࣾ();
        switch (ㅤࣲ࣯ࣣ) {
            case MOVE:
                ㅤ࣮ࣽࣨ = ㅤࣦࣵࣥ(Math.round(var8 - ㅤࣰࣥࣳ), ㅤ࣫ࣼࣴ * 20, var2, true);
                ㅤࣹ࣪ࣵ = ㅤࣦࣵࣥ(Math.round(var7 - ㅤ࣭ࣩࣶ), ㅤࣱࣾࣧ * 20, var9, false);
                break;
            case RESIZE:
                HudBoard.Entry var11;
                ㅤࣰࣻ࣪ var14;
                if ((var14 = (var11 = MonitorHudClient.board().ㅤࣦࣵࣥ(ㅤ࣭ࣤࣳ)) == null ? null : ㅤࣰࣻ࣪.ㅤࣦࣵࣥ(var11.card().kind())) == null) {
                    return true;
                }

                String var12 = var11.card().channel();
                int var6 = ㅤ࣮࣭ࣺ(var14, var12);
                int var13 = ㅤࣦࣨࣻ(var14, var12);
                ㅤ࣫ࣼࣴ = Mth.clamp(Math.round((var8 - ㅤ࣮ࣽࣨ) / 20.0F), var6, Math.min(24, Math.max(var6, (var2 - ㅤ࣮ࣽࣨ) / 20)));
                ㅤࣱࣾࣧ = Mth.clamp(Math.round((var7 - ㅤࣹ࣪ࣵ) / 20.0F), var13, Math.min(24, Math.max(var13, (var9 - ㅤࣹ࣪ࣵ) / 20)));
                break;
            case AREA:
                int var10 = Mth.clamp(ㅤࣦࣵࣥ(var8), 0, var2);
                int var5 = Mth.clamp(ㅤࣦࣵࣥ(var7), 0, var9);
                ㅤ࣮ࣽࣨ = Math.min(ㅤࣩ࣭ࣨ, var10);
                ㅤࣹ࣪ࣵ = Math.min(ㅤ࣬ࣾࣨ, var5);
                ㅤ࣫ࣼࣴ = Math.max(1, Math.round(Math.abs(var10 - ㅤࣩ࣭ࣨ) / 20.0F));
                ㅤࣱࣾࣧ = Math.max(1, Math.round(Math.abs(var5 - ㅤ࣬ࣾࣨ) / 20.0F));
                break;
            case NEW:
                ㅤࣰࣻ࣪ var4;
                if ((var4 = ㅤࣲࣦࣻ == null ? null : ㅤࣰࣻ࣪.ㅤࣦࣵࣥ(ㅤࣲࣦࣻ.kind())) == null) {
                    ㅤࣰࣶࣷ = false;
                    return true;
                }

                ㅤ࣫ࣼࣴ = ㅤࣦࣵࣥ(var4, ㅤࣲࣦࣻ.channel());
                ㅤࣱࣾࣧ = ㅤࣺ࣬ࣾ(var4, ㅤࣲࣦࣻ.channel());
                ㅤ࣮ࣽࣨ = ㅤࣦࣵࣥ(Math.round(var8 - ㅤ࣫ࣼࣴ * 20 / 2.0F), ㅤ࣫ࣼࣴ * 20, var2, true);
                ㅤࣹ࣪ࣵ = ㅤࣦࣵࣥ(Math.round(var7 - ㅤࣱࣾࣧ * 20 / 2.0F), ㅤࣱࣾࣧ * 20, var9, false);
                ㅤࣰࣶࣷ = var8 >= 0.0F && var7 >= 0.0F && var8 < var2 && var7 < var9;
        }

        return true;
    }

    private static int ㅤࣦࣵࣥ(int var0, int var1, int var2, boolean var3) {
        int var4 = Math.round(var0 / 10.0F) * 10;
        int var5 = 7;
        int[] var6;
        int var7 = (var6 = new int[]{0, var2 - var1}).length;

        for (int var8 = 0; var8 < var7; var8++) {
            int var9 = var6[var8];
            int var10;
            if ((var10 = Math.abs(var0 - var9)) < var5) {
                var4 = var9;
                var5 = var10;
            }
        }

        int var14 = ㅤࣦࣵࣥ();
        var7 = ㅤࣺ࣬ࣾ();
        Iterator var16 = MonitorHudClient.board().ㅤࣲࣦࣻ.iterator();

        while (var16.hasNext()) {
            HudBoard.Entry var17;
            if ((var17 = (HudBoard.Entry)var16.next()).card().id() != ㅤ࣭ࣤࣳ) {
                int var20;
                int var18 = (var20 = var3 ? var17.ㅤࣦࣵࣥ(var14) : var17.ㅤࣺ࣬ࣾ(var7)) + (var3 ? var17.ㅤࣦࣵࣥ() : var17.ㅤࣺ࣬ࣾ());
                int[] var19;
                var20 = (var19 = new int[]{var20, var18, var20 - var1, var18 - var1}).length;

                for (int var11 = 0; var11 < var20; var11++) {
                    int var12 = var19[var11];
                    int var13;
                    if ((var13 = Math.abs(var0 - var12)) < var5) {
                        var4 = var12;
                        var5 = var13;
                    }
                }
            }
        }

        return Mth.clamp(var4, 0, Math.max(0, var2 - var1));
    }

    public static boolean ㅤࣦࣵࣥ(ㅤࣺࣹࣼ var0, double var1, double var3, int var5, boolean var6) {
        ㅤ࣯࣮ࣷ var7 = var0.ㅤࣺ࣬ࣾ();
        HudBoard var8 = MonitorHudClient.board();
        CanvasItem var9;
        if (var5 == 1 && var6 && (var9 = var0.itemAt(var1, var3)) instanceof MonitorHudEditorClient.ㅤࣩࣸࣻ) {
            MonitorHudEditorClient.ㅤࣩࣸࣻ var15 = (MonitorHudEditorClient.ㅤࣩࣸࣻ)var9;
            var0.ㅤ࣯ࣴ࣪ = var15.entry().card().id();
            var7.ㅤࣦࣵࣥ(var0.ㅤ࣯ࣴ࣪);
            return true;
        }

        if (ㅤࣲ࣯ࣣ == MonitorHudEditorClient.ㅤ࣯ࣩࣥ.NONE) {
            if (var5 == 0 && var6 && var0.itemAt(var1, var3) == null && var0.ㅤ࣯ࣴ࣪ != -1) {
                var0.ㅤ࣯ࣴ࣪ = -1;
                var7.ㅤࣥࣼࣷ();
            }

            return false;
        } else {
            MonitorHudEditorClient.ㅤ࣯ࣩࣥ var11 = ㅤࣲ࣯ࣣ;
            boolean var17 = ㅤࣰࣶࣷ;
            ㅤࣲ࣯ࣣ = MonitorHudEditorClient.ㅤ࣯ࣩࣥ.NONE;
            ㅤࣰࣶࣷ = false;
            int var2 = ㅤࣦࣵࣥ();
            int var16 = ㅤࣺ࣬ࣾ();
            if (var11 == MonitorHudEditorClient.ㅤ࣯ࣩࣥ.NEW) {
                ㅤࣩࣤ࣪.ㅤ࣯ࣩࣥ var10 = ㅤࣲࣦࣻ;
                ㅤࣲࣦࣻ = null;
                ㅤࣰࣻ࣪ var12;
                if ((var12 = var10 == null ? null : ㅤࣰࣻ࣪.ㅤࣦࣵࣥ(var10.kind())) == null) {
                    return true;
                }

                if (!ㅤࣩࣴࣻ) {
                    ㅤ࣫ࣼࣴ = ㅤࣦࣵࣥ(var12, var10.channel());
                    ㅤࣱࣾࣧ = ㅤࣺ࣬ࣾ(var12, var10.channel());
                    int[] var13;
                    ㅤ࣮ࣽࣨ = (var13 = ㅤࣦࣵࣥ(ㅤ࣫ࣼࣴ * 20, ㅤࣱࣾࣧ * 20, var2, var16))[0];
                    ㅤࣹ࣪ࣵ = var13[1];
                } else if (!var17) {
                    return true;
                }

                int var14 = HudBoard.ㅤࣦࣵࣥ(ㅤ࣮ࣽࣨ, ㅤࣹ࣪ࣵ, ㅤ࣫ࣼࣴ * 20, ㅤࣱࣾࣧ * 20, var2, var16);
                var7.ㅤࣦࣵࣥ(
                    new MonitorHud.ㅤࣩࣸࣻ(
                        var8.ㅤࣹࣳࣷ,
                        var14,
                        HudBoard.ㅤࣦࣵࣥ(var14, ㅤ࣮ࣽࣨ, ㅤ࣫ࣼࣴ * 20, var2),
                        HudBoard.ㅤࣺ࣬ࣾ(var14, ㅤࣹ࣪ࣵ, ㅤࣱࣾࣧ * 20, var16),
                        ㅤ࣫ࣼࣴ,
                        ㅤࣱࣾࣧ,
                        var10.source(),
                        var10.channel(),
                        var10.kind()
                    )
                );
                return true;
            } else if (var11 == MonitorHudEditorClient.ㅤ࣯ࣩࣥ.AREA) {
                if (!ㅤࣩࣴࣻ && var0.ㅤ࣯ࣴ࣪ != -1) {
                    var0.ㅤ࣯ࣴ࣪ = -1;
                    var7.ㅤࣥࣼࣷ();
                    return true;
                } else {
                    ㅤࣲ࣮ࣤ = ㅤ࣮ࣽࣨ;
                    ㅤࣶࣵࣤ = ㅤࣹ࣪ࣵ;
                    ㅤࣲࣦࣵ = ㅤ࣫ࣼࣴ;
                    ㅤࣶࣾࣷ = ㅤࣱࣾࣧ;
                    ㅤ࣬ࣻࣤ = ㅤࣩࣴࣻ;
                    var7.ㅤ࣮࣭ࣺ();
                    return true;
                }
            } else if (!ㅤࣩࣴࣻ) {
                var0.ㅤ࣯ࣴ࣪ = ㅤ࣭ࣤࣳ;
                var7.ㅤࣦࣵࣥ(ㅤ࣭ࣤࣳ);
                return true;
            } else {
                ㅤࣦࣵࣥ(var7, var8, ㅤ࣭ࣤࣳ, ㅤ࣮ࣽࣨ, ㅤࣹ࣪ࣵ, ㅤ࣫ࣼࣴ, ㅤࣱࣾࣧ, var2, var16);
                var0.ㅤ࣯ࣴ࣪ = ㅤ࣭ࣤࣳ;
                return true;
            }
        }
    }

    public static void ㅤࣦࣵࣥ(ㅤ࣯࣮ࣷ var0, ㅤࣩࣤ࣪.ㅤ࣯ࣩࣥ var1, ㅤࣰࣻ࣪ var2) {
        int var3 = ㅤࣦࣵࣥ();
        int var4 = ㅤࣺ࣬ࣾ();
        int var5 = ㅤ࣬ࣻࣤ ? Math.max(ㅤࣲࣦࣵ, ㅤ࣮࣭ࣺ(var2, var1.channel())) : ㅤࣦࣵࣥ(var2, var1.channel());
        int var9 = ㅤ࣬ࣻࣤ ? Math.max(ㅤࣶࣾࣷ, ㅤࣦࣨࣻ(var2, var1.channel())) : ㅤࣺ࣬ࣾ(var2, var1.channel());
        var5 = Math.min(var5, 24);
        int var10 = Math.min(var9, 24);
        int var6 = Mth.clamp(ㅤࣲ࣮ࣤ, 0, Math.max(0, var3 - var5 * 20));
        int var7 = Mth.clamp(ㅤࣶࣵࣤ, 0, Math.max(0, var4 - var10 * 20));
        int var8 = HudBoard.ㅤࣦࣵࣥ(var6, var7, var5 * 20, var10 * 20, var3, var4);
        var0.ㅤࣦࣵࣥ(
            new MonitorHud.ㅤࣩࣸࣻ(
                MonitorHudClient.board().ㅤࣹࣳࣷ,
                var8,
                HudBoard.ㅤࣦࣵࣥ(var8, var6, var5 * 20, var3),
                HudBoard.ㅤࣺ࣬ࣾ(var8, var7, var10 * 20, var4),
                var5,
                var10,
                var1.source(),
                var1.channel(),
                var1.kind()
            )
        );
    }

    private static int[] ㅤࣦࣵࣥ(int var0, int var1, int var2, int var3) {
        List var4 = MonitorHudClient.board().ㅤࣲࣦࣻ;

        for (byte var5 = 0; var5 + var1 <= var3; var5 += 10) {
            for (byte var6 = 0; var6 + var0 <= var2; var6 += 10) {
                boolean var7 = true;
                Iterator var8 = var4.iterator();

                while (var8.hasNext()) {
                    HudBoard.Entry var9;
                    int var10 = (var9 = (HudBoard.Entry)var8.next()).ㅤࣦࣵࣥ(var2);
                    int var11 = var9.ㅤࣺ࣬ࣾ(var3);
                    if (var6 < var10 + var9.ㅤࣦࣵࣥ() && var10 < var6 + var0 && var5 < var11 + var9.ㅤࣺ࣬ࣾ() && var11 < var5 + var1) {
                        var7 = false;
                        break;
                    }
                }

                if (var7) {
                    return new int[]{var6, var5};
                }
            }
        }

        return new int[]{Math.max(0, (var2 - var0) / 2), Math.max(0, (var3 - var1) / 2)};
    }

    private static void ㅤࣦࣵࣥ(ㅤ࣯࣮ࣷ var0, HudBoard var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8) {
        int var9 = HudBoard.ㅤࣦࣵࣥ(var3, var4, var5 * 20, var6 * 20, var7, var8);
        var0.ㅤࣦࣵࣥ(
            new MonitorHud.ㅤ࣮ࣤ࣪(var1.ㅤࣹࣳࣷ, var2, var9, HudBoard.ㅤࣦࣵࣥ(var9, var3, var5 * 20, var7), HudBoard.ㅤࣺ࣬ࣾ(var9, var4, var6 * 20, var8), var5, var6)
        );
    }

    public static void ㅤࣦࣵࣥ(ㅤ࣯࣮ࣷ var0, ㅤࣩࣤ࣪.ㅤ࣯ࣩࣥ var1, double var2, double var4) {
        if (ㅤࣰࣻ࣪.ㅤࣦࣵࣥ(var1.kind()) != null) {
            ㅤࣲ࣯ࣣ = MonitorHudEditorClient.ㅤ࣯ࣩࣥ.NEW;
            ㅤࣲࣦࣻ = var1;
            ㅤ࣭ࣤࣳ = -1;
            ㅤࣩࣴࣻ = false;
            ㅤࣰࣶࣷ = false;
            ㅤࣹࣦ࣪ = var2;
            ㅤࣲࣶࣥ = var4;
            var0.ㅤࣺ࣬ࣾ().ㅤࣺ࣬ࣾ(var2, var4);
        }
    }

    @Nullable
    public static ㅤࣩࣤ࣪.ㅤ࣯ࣩࣥ ㅤࣦࣨࣻ() {
        return ㅤࣲ࣯ࣣ == MonitorHudEditorClient.ㅤ࣯ࣩࣥ.NEW ? ㅤࣲࣦࣻ : null;
    }

    public static boolean ㅤࣦࣵࣥ(ㅤ࣯࣮ࣷ var0, int var1, int var2) {
        ㅤࣺࣹࣼ var3 = var0.ㅤࣺ࣬ࣾ();
        if (var1 == 256) {
            if (ㅤࣲ࣯ࣣ != MonitorHudEditorClient.ㅤ࣯ࣩࣥ.NONE) {
                ㅤࣲ࣯ࣣ = MonitorHudEditorClient.ㅤ࣯ࣩࣥ.NONE;
                ㅤࣰࣶࣷ = false;
                return true;
            } else if (var0.ㅤࣹࣳࣷ()) {
                var0.ㅤࣥࣼࣷ();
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

            boolean var13;
            if ((var13 = (var2 & 2) != 0) && var1 == 90) {
                if (Screen.hasShiftDown()) {
                    var0.ㅤ࣯ࣴ࣪();
                } else {
                    var0.ㅤࣦࣨࣻ();
                }

                return true;
            } else {
                if (var13 && var1 == 89) {
                    var0.ㅤ࣯ࣴ࣪();
                    return true;
                }

                if (var3.ㅤ࣯ࣴ࣪ == -1) {
                    return false;
                }

                HudBoard.Entry var4;
                HudBoard var14;
                if ((var4 = (var14 = MonitorHudClient.board()).ㅤࣦࣵࣥ(var3.ㅤ࣯ࣴ࣪)) == null) {
                    return false;
                }

                if (var1 != 261 && var1 != 259) {
                    int var15 = var1 == 263 ? -1 : (var1 == 262 ? 1 : 0);
                    var1 = var1 == 265 ? -1 : (var1 == 264 ? 1 : 0);
                    if (var15 == 0 && var1 == 0) {
                        return false;
                    }

                    int var5 = ㅤࣦࣵࣥ();
                    int var6 = ㅤࣺ࣬ࣾ();
                    ㅤࣺࣣࣻ.ㅤࣩࣸࣻ var7 = var4.card();
                    int var8 = var4.ㅤࣦࣵࣥ(var5);
                    int var16 = var4.ㅤࣺ࣬ࣾ(var6);
                    int var9 = var7.w();
                    int var10 = var7.h();
                    if (Screen.hasShiftDown()) {
                        var9 += var15;
                        var10 += var1;
                    } else {
                        var8 = Mth.clamp(Math.round((var8 + var15 * 10) / 10.0F) * 10, 0, Math.max(0, var5 - var9 * 20));
                        var16 = Mth.clamp(Math.round((var16 + var1 * 10) / 10.0F) * 10, 0, Math.max(0, var6 - var10 * 20));
                    }

                    ㅤࣰࣻ࣪ var12;
                    if ((var12 = ㅤࣰࣻ࣪.ㅤࣦࣵࣥ(var7.kind())) != null
                        && var9 >= ㅤ࣮࣭ࣺ(var12, var7.channel())
                        && var10 >= ㅤࣦࣨࣻ(var12, var7.channel())
                        && var9 <= 24
                        && var10 <= 24) {
                        ㅤࣦࣵࣥ(var0, var14, var7.id(), var8, var16, var9, var10, var5, var6);
                        return true;
                    } else {
                        return true;
                    }
                } else {
                    var0.ㅤࣦࣵࣥ(new MonitorHud.ㅤࣺࣾࣴ(var14.ㅤࣹࣳࣷ, var4.card().id()));
                    var3.ㅤ࣯ࣴ࣪ = -1;
                    return true;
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

    record ㅤࣩࣸࣻ(ㅤࣺࣹࣼ canvas, HudBoard.Entry entry, int x, int y) implements CanvasItem {
        ㅤࣩࣸࣻ(ㅤࣺࣹࣼ canvas, HudBoard.Entry entry, int x, int y) {
            this.canvas = canvas;
            this.entry = entry;
            this.x = x;
            this.y = y;
        }

        public CanvasRect bounds() {
            return CanvasRect.of(
                this.x + MonitorHudEditorClient.ㅤ࣮࣭ࣺ,
                this.y + MonitorHudEditorClient.ㅤ࣮࣭ࣺ,
                this.entry.ㅤࣦࣵࣥ() - 2 * MonitorHudEditorClient.ㅤ࣮࣭ࣺ,
                this.entry.ㅤࣺ࣬ࣾ() - 2 * MonitorHudEditorClient.ㅤ࣮࣭ࣺ
            );
        }

        public void drawShape(CanvasPainter var1, boolean var2) {
        }

        public void drawContent(CanvasPainter var1, boolean var2) {
            var1.flush();
            GuiGraphics var7 = var1.graphics();
            boolean var3;
            int var4 = (
                    var3 = MonitorHudEditorClient.ㅤࣰࣶࣷ
                        && MonitorHudEditorClient.ㅤ࣭ࣤࣳ == this.entry.card().id()
                        && (
                            MonitorHudEditorClient.ㅤࣲ࣯ࣣ == MonitorHudEditorClient.ㅤ࣯ࣩࣥ.MOVE
                                || MonitorHudEditorClient.ㅤࣲ࣯ࣣ == MonitorHudEditorClient.ㅤ࣯ࣩࣥ.RESIZE
                        )
                )
                ? MonitorHudEditorClient.ㅤ࣮ࣽࣨ
                : this.x;
            int var5 = var3 ? MonitorHudEditorClient.ㅤࣹ࣪ࣵ : this.y;
            int var6 = var3 ? MonitorHudEditorClient.ㅤ࣫ࣼࣴ * 20 : this.entry.ㅤࣦࣵࣥ();
            var3 = var3 ? MonitorHudEditorClient.ㅤࣱࣾࣧ * 20 : this.entry.ㅤࣺ࣬ࣾ();
            if (!MonitorHudClient.ㅤࣦࣵࣥ(var7, this.entry, var4, var5, var6, var3)) {
                MonitorHudClient.ㅤࣦࣵࣥ(var7, this.entry, this.x, this.y, var2);
            }

            if ((var2 || this.canvas.ㅤ࣯ࣴ࣪ == this.entry.card().id()) && this.canvas.ㅤࣺ࣬ࣾ().ㅤࣱࣳࣥ()) {
                float var8 = 1.0F / this.canvas.scale();
                var7.pose().pushPose();
                var7.pose().translate(var4 + var6 - MonitorHudEditorClient.ㅤ࣮࣭ࣺ, var5 + var3 - MonitorHudEditorClient.ㅤ࣮࣭ࣺ, 0.0F);
                var7.pose().scale(var8, var8, 1.0F);
                UIDraw.resizeGrip(var7, 0, 0, true, false);
                var7.pose().popPose();
            }
        }

        public boolean isSelected() {
            return this.canvas.ㅤ࣯ࣴ࣪ == this.entry.card().id();
        }

        public List<Component> tooltip() {
            ㅤࣰࣻ࣪ var1;
            return (var1 = ㅤࣰࣻ࣪.ㅤࣦࣵࣥ(this.entry.card().kind())) == null ? List.of() : List.of(var1.ㅤࣦࣨࣻ());
        }
    }
}
