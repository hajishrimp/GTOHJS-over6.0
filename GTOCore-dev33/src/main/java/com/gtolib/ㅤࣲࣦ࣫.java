package com.gtolib;

import appeng.api.client.AEKeyRendering;
import appeng.api.stacks.AEKey;
import com.gregtechceu.gtceu.uipro.render.UIDraw;
import com.gregtechceu.gtceu.uipro.render.UIText;
import com.gregtechceu.gtceu.uipro.styletemplate.UITheme;
import com.gregtechceu.gtceu.utils.FormattingUtil;
import com.gtolib.implant.client.ImplantClient;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.PoseStack;
import it.unimi.dsi.fastutil.ints.Int2IntOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.StringSplitter;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.Font.DisplayMode;
import net.minecraft.client.renderer.MultiBufferSource.BufferSource;
import net.minecraft.locale.Language;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.FormattedText;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.Style;
import net.minecraft.network.chat.TextColor;
import net.minecraft.util.FormattedCharSequence;
import net.minecraft.util.Mth;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import org.jetbrains.annotations.Nullable;
import org.joml.Matrix4f;

@OnlyIn(Dist.CLIENT)
public final class ㅤࣲࣦ࣫ {
    public static final int ㅤࣦࣵࣥ = 40;
    public static final int ㅤࣺ࣬ࣾ = 2;
    public static final int ㅤ࣮࣭ࣺ = 6;
    public static final int ㅤࣦࣨࣻ = -16053234;
    private static final int ㅤ࣯ࣴ࣪ = -15263460;
    private static final int ㅤࣱࣳࣥ = -14736858;
    private static final int ㅤࣥࣼࣷ = -1183758;
    private static final int ㅤࣹࣳࣷ = -7498852;
    private static final int ㅤࣲ࣯ࣣ = -10591381;
    private static final int ㅤࣲࣦࣻ = -14210513;
    private static final int ㅤ࣭ࣤࣳ = -14013134;
    private static final int ㅤࣰࣥࣳ = -10497922;
    private static final int ㅤ࣭ࣩࣶ = -870848;
    private static final int ㅤࣹࣦ࣪ = -889491;
    private static final int ㅤࣲࣶࣥ = 3;
    private static final int ㅤࣩࣴࣻ = 9;
    private static final int ㅤ࣮ࣽࣨ = 8;
    private static final int ㅤࣹ࣪ࣵ = 8;
    private static final int ㅤ࣫ࣼࣴ = 5;
    private static final int ㅤࣱࣾࣧ = 5;
    private static final int ㅤࣰࣶࣷ = 1;
    private static final int ㅤࣩ࣭ࣨ = 805306368;
    private static final int ㅤ࣬ࣾࣨ = 536870912;
    private static final int ㅤࣲ࣮ࣤ = 256;
    private static final int ㅤࣶࣵࣤ = 553648127;
    private static final int ㅤࣲࣦࣵ = 822083583;
    private static final Component ㅤࣶࣾࣷ = Component.translatable("gtocore.monitor.card.canvas");
    private static final Component ㅤ࣬ࣻࣤ = Component.translatable("gtocore.monitor.card.image");
    private static final Component ㅤࣶࣻࣧ = Component.translatable("gtocore.monitor.image.missing");
    private static final Component ㅤࣳࣥࣸ = Component.translatable("gtocore.monitor.image.broken");
    private static final Component[] ㅤࣺ࣪ࣼ = ㅤࣦࣵࣥ();
    private static final int ㅤࣶࣹࣳ = 2;
    private static final int ㅤ࣯࣫ࣼ = 12;
    private static final int ㅤࣣࣻ࣬ = 4;
    private static final int ㅤࣩࣨࣴ = 6;
    private static final int ㅤ࣮࣮ࣷ = 2;
    private static final int ㅤࣲࣹ࣬ = 2;
    private static final int ㅤࣾࣼࣼ = 4;
    private static final FormattedText ㅤ࣮ࣩࣳ = FormattedText.of("\u2026");
    private static final FormattedCharSequence ㅤࣥࣨࣻ = FormattedCharSequence.forward("\u2026", Style.EMPTY);
    private static final Reference2ObjectOpenHashMap<ㅤࣺࣣࣻ.ㅤ࣯ࣩࣥ, ㅤࣲࣦ࣫.ㅤࣩࣸࣻ> ㅤ࣯ࣸࣨ = new Reference2ObjectOpenHashMap();
    private static final Long2ObjectOpenHashMap<FormattedCharSequence> ㅤࣼࣨࣽ = new Long2ObjectOpenHashMap();
    private static final Reference2ObjectOpenHashMap<Component, FormattedCharSequence> ㅤࣣࣸࣴ = new Reference2ObjectOpenHashMap();
    private static final Matrix4f ㅤࣦࣻࣧ = new Matrix4f();
    private static final Component ㅤࣲ࣮࣭ = Component.translatable("gtocore.monitor.value.waiting").withStyle(ChatFormatting.GRAY);
    private static final Int2IntOpenHashMap ㅤࣧࣼࣤ = new Int2IntOpenHashMap();

    private ㅤࣲࣦ࣫() {
    }

    public static int ㅤࣦࣵࣥ(int var0) {
        return ㅤࣱࣶࣶ.ㅤࣦࣵࣥ(var0);
    }

    public static int ㅤࣦࣵࣥ(int var0, int var1) {
        return ㅤࣱࣶࣶ.ㅤࣦࣵࣥ(var0, var1);
    }

    public static void ㅤࣦࣵࣥ(GuiGraphics var0, ㅤࣺࣣࣻ.ㅤࣩࣸࣻ var1, @Nullable ㅤ࣬ࣷࣾ var2, int var3, int var4, int var5, int var6, boolean var7, boolean var8) {
        ㅤࣦࣵࣥ(var0, var1, var2, var3, var4, var5, var6, var7, var8, 255);
    }

    public static void ㅤࣦࣵࣥ(GuiGraphics var0, ㅤࣺࣣࣻ.ㅤࣩࣸࣻ var1, @Nullable ㅤ࣬ࣷࣾ var2, int var3, int var4, int var5, int var6, boolean var7, boolean var8, int var9) {
        if (var5 > 0 && var6 > 0) {
            PoseStack var10;
            (var10 = var0.pose()).pushPose();
            var10.scale(2.0F, 2.0F, 1.0F);
            var3 /= 2;
            var4 /= 2;
            var5 /= 2;
            var6 /= 2;
            if (var1.ㅤࣺ࣬ࣾ()) {
                ㅤࣦࣵࣥ(var0, var1.params(), var3, var4, var5, var6, var9, (boolean)var7);
                var0.flush();
                var10.popPose();
            } else if (var1.ㅤࣦࣵࣥ()) {
                String var19;
                if ((var19 = var1.params().pixels()).isEmpty()) {
                    var0.fill(var3, var4, var3 + var5, var4 + var6, 822083583);
                    if (var5 > 6 && var6 > 8) {
                        ㅤࣦࣵࣥ(var0, ㅤࣺ࣬ࣾ(ㅤࣶࣾࣷ, var5 - 6), var3 + 3, var4 + Math.max(0, (var6 - 8) / 2), -10591381);
                    }
                } else {
                    ㅤࣩࣼࣾ.ㅤࣦࣵࣥ(var0, var19, var3, var4, var5, var6, var1.params().ㅤ࣮࣭ࣺ() * var9 / 255);
                }

                if (var7) {
                    var0.fill(var3, var4, var3 + var5, var4 + var6, 553648127);
                }

                var0.flush();
                var10.popPose();
            } else {
                int var11 = (var7 ? -14736858 : -15263460) & 16777215 | var9 << 24;
                var0.fill(var3, var4, var3 + var5, var4 + var6, var11);
                var7 = Math.min(3, Math.max(0, (var6 - 8) / 2));
                var9 = var5 - 6;
                int var12 = var6 - (var7 << 1);
                if (var9 > 0 && var12 > 0) {
                    ㅤࣦࣵࣥ(var0, var1, var2, var3 + 3, var4 + var7, var9, var12, var7, var11);
                }

                if (var8) {
                    var0.flush();
                    UIDraw.disabledHatch(var0, var3, var4, var5, var6);
                }

                var0.flush();
                var10.popPose();
            }
        }
    }

    public static boolean ㅤࣦࣵࣥ(GuiGraphics var0, ㅤࣺࣣࣻ.ㅤࣩࣸࣻ var1, @Nullable ㅤ࣬ࣷࣾ var2, int var3, int var4, int var5, int var6, int var7) {
        boolean var8;
        ㅤࣹ࣯ࣼ.ㅤࣩࣸࣻ var9;
        if ((
                var9 = (var8 = var3 >= 0 && var2 instanceof ㅤ࣬ࣷࣾ.ㅤ࣯࣬ࣾ)
                    ? ㅤࣹ࣯ࣼ.ㅤࣦࣵࣥ((ㅤ࣬ࣷࣾ.ㅤ࣯࣬ࣾ)var2, var6 / 2, var7 / 2, var3)
                    : ㅤࣹ࣯ࣼ.ㅤࣦࣵࣥ(var1, var2, var6 / 2, var7 / 2)
            )
            == null) {
            return false;
        }

        PoseStack var10;
        (var10 = var0.pose()).pushPose();
        var10.scale(2.0F, 2.0F, 1.0F);
        var0.flush();
        if (var8) {
            ㅤࣦࣵࣥ(var0, var4 / 2 + var9.x(), var5 / 2 + var9.y(), var9.w(), var9.h());
        } else {
            UIDraw.selectionFrame(var0, var4 / 2 + var9.x() - 1, var5 / 2 + var9.y() - 1, var9.w() + 2, var9.h() + 2);
        }

        var0.flush();
        var10.popPose();
        return true;
    }

    private static void ㅤࣦࣵࣥ(GuiGraphics var0, int var1, int var2, int var3, int var4) {
        int var5 = UITheme.SELECTION_COLOR | 0xFF000000;
        var0.fill(var1 + 1, var2 + 1, var1 + var3 - 1, var2 + var4 - 1, UITheme.SELECTION_COLOR & 16777215 | 536870912);
        var0.fill(var1, var2, var1 + var3, var2 + 1, var5);
        var0.fill(var1, var2 + var4 - 1, var1 + var3, var2 + var4, var5);
        var0.fill(var1, var2 + 1, var1 + 1, var2 + var4 - 1, var5);
        var0.fill(var1 + var3 - 1, var2 + 1, var1 + var3, var2 + var4 - 1, var5);
    }

    private static void ㅤࣦࣵࣥ(GuiGraphics var0, ㅤࣺࣣࣻ.ㅤࣩࣸࣻ var1, @Nullable ㅤ࣬ࣷࣾ var2, int var3, int var4, int var5, int var6, int var7, int var8) {
        ㅤࣰࣻ࣪ var9;
        if ((var9 = ㅤࣰࣻ࣪.ㅤࣦࣵࣥ(var1.kind())) == ㅤࣰࣻ࣪.ㅤࣲࣦࣻ) {
            ㅤࣦࣵࣥ(var0, var1.params(), var3, var4, var5, var6);
        } else {
            ㅤࣰࣤࣻ var10;
            ㅤࣰࣤࣻ.ㅤࣩࣸࣻ var12 = (var10 = ㅤࣩࣼࣨ.ㅤࣦࣵࣥ(var1.source(), var1.channel())) == null ? null : var10.ㅤࣦࣵࣥ(var1.channel());
            int var24 = var10 == null ? -7498852 : var10.ㅤ࣮࣭ࣺ();
            Component var13 = var12 == null ? null : var12.ㅤࣦࣵࣥ();
            if (var2 == null) {
                ㅤࣦࣵࣥ(var0, var13, var24, ㅤࣲ࣮࣭, null, var3, var4, var5, var6);
            } else {
                switch (var2) {
                    case ㅤ࣬ࣷࣾ.ㅤ࣮ࣤ࣪ var23:
                        ㅤࣦࣵࣥ(var0, var13, var24, var23.text(), var23.icon(), var3, var4, var5, var6);
                        return;
                    case ㅤ࣬ࣷࣾ.ㅤࣩࣻࣤ var22:
                        if (var9 == ㅤࣰࣻ࣪.ㅤࣺ࣬ࣾ) {
                            ㅤࣦࣵࣥ(var0, var13, var24, var22, var3, var4, var5, var6);
                            return;
                        }

                        ㅤࣦࣵࣥ(var0, var13, var24, var22.label(), null, var3, var4, var5, var6);
                        return;
                    case ㅤ࣬ࣷࣾ.ㅤࣹࣽ࣬ var21:
                        ㅤࣦࣵࣥ(var0, var13, var24, var21, var3, var4, var5, var6);
                        return;
                    case ㅤ࣬ࣷࣾ.ㅤࣺࣸࣽ var20:
                        ㅤࣦࣵࣥ(var0, var13, var24, var20, var3, var4, var5, var6, var8);
                        return;
                    case ㅤ࣬ࣷࣾ.ㅤࣺࣾࣴ var14:
                        ㅤࣦࣵࣥ(var0, var14, var3, var4, var5, var6);
                        return;
                    case ㅤ࣬ࣷࣾ.ㅤࣩࣧࣷ var19:
                        if (var9 == ㅤࣰࣻ࣪.ㅤࣱࣳࣥ) {
                            ㅤࣦࣵࣥ(var0, var13, var24, var19, var3, var4, var5, var6, var8);
                            return;
                        }

                        ㅤࣦࣵࣥ(var0, var13, var24, var19.label(), null, var3, var4, var5, var6);
                        return;
                    case ㅤ࣬ࣷࣾ.ㅤ࣯࣬ࣾ var18:
                        ㅤࣦࣵࣥ(var0, var13, var24, var18, var3, var4, var5, var6);
                        return;
                    case ㅤ࣬ࣷࣾ.ㅤࣩࣸࣻ var17:
                        ㅤࣦࣵࣥ(var0, var13, var24, var17.label(), null, var3, var4, var5, var6);
                        return;
                    case ㅤ࣬ࣷࣾ.ㅤࣩࣶࣤ var16:
                        if (var9 == ㅤࣰࣻ࣪.ㅤࣥࣼࣷ) {
                            ㅤࣦࣵࣥ(var0, var13, var24, var16, var3, var4, var5, var6, var7, var8);
                            return;
                        }

                        ㅤࣦࣵࣥ(var0, var13, var24, var16.label(), null, var3, var4, var5, var6);
                        return;
                    default:
                        throw new MatchException(null, null);
                }
            }
        }
    }

    private static Component[] ㅤࣦࣵࣥ() {
        Component[] var0 = new Component[11];

        for (int var1 = 0; var1 < var0.length; var1++) {
            var0[var1] = Component.translatable("gtocore.monitor.image.loading", new Object[]{var1 * 10});
        }

        return var0;
    }

    private static void ㅤࣦࣵࣥ(GuiGraphics var0, ㅤࣺࣣࣻ.ㅤ࣯ࣩࣥ var1, int var2, int var3, int var4, int var5, int var6, boolean var7) {
        String var8 = var1.image();
        int var12 = var1.ㅤ࣮࣭ࣺ() * var6 / 255;
        ㅤࣦࣥࣼ.ㅤࣩࣶࣤ var13;
        if ((var13 = var8.isEmpty() ? null : ㅤࣦࣥࣼ.ㅤࣦࣵࣥ(var8)) != null
            && var13.state() == ㅤࣦࣥࣼ.ㅤ࣯ࣩࣥ.READY
            && var13.texture() != null
            && var13.width() > 0
            && var13.height() > 0) {
            float var15 = Math.min((float)var4 / var13.width(), (float)var5 / var13.height());
            int var9 = Math.max(1, Math.round(var13.width() * var15));
            int var16 = Math.max(1, Math.round(var13.height() * var15));
            int var10 = var2 + (var4 - var9) / 2;
            int var11 = var3 + (var5 - var16) / 2;
            var0.flush();
            RenderSystem.enableBlend();
            var0.setColor(1.0F, 1.0F, 1.0F, var12 / 255.0F);
            var0.blit(var13.texture(), var10, var11, var9, var16, 0.0F, 0.0F, var13.width(), var13.height(), var13.width(), var13.height());
            var0.setColor(1.0F, 1.0F, 1.0F, 1.0F);
        } else {
            var0.fill(var2, var3, var2 + var4, var3 + var5, 822083583);
            Component var14;
            if (var13 == null) {
                var14 = ㅤ࣬ࣻࣤ;
            } else if (var13.state() == ㅤࣦࣥࣼ.ㅤ࣯ࣩࣥ.MISSING) {
                var14 = ㅤࣶࣻࣧ;
            } else if (var13.state() == ㅤࣦࣥࣼ.ㅤ࣯ࣩࣥ.FAILED) {
                var14 = ㅤࣳࣥࣸ;
            } else {
                var14 = ㅤࣺ࣪ࣼ[Mth.clamp((int)(var13.progress() * 10.0F), 0, 10)];
            }

            if (var4 > 6 && var5 > 8) {
                ㅤࣦࣵࣥ(var0, ㅤࣺ࣬ࣾ(var14, var4 - 6), var2 + 3, var3 + Math.max(0, (var5 - 8) / 2), -10591381);
            }

            if (var13 != null && var13.state() == ㅤࣦࣥࣼ.ㅤ࣯ࣩࣥ.LOADING && var5 > 12 && var4 > 6) {
                ㅤࣦࣵࣥ(var0, var2 + 3, var3 + var5 - 3 - 2, var4 - 6, 2, var13.progress(), -13315148);
            }
        }

        if (var7) {
            var0.fill(var2, var3, var2 + var4, var3 + var5, 553648127);
        }
    }

    private static void ㅤࣦࣵࣥ(GuiGraphics var0, @Nullable Component var1, int var2, Component var3, @Nullable AEKey var4, int var5, int var6, int var7, int var8) {
        int var9 = var4 == null ? 0 : 10;
        if (var1 != null && var8 >= 18) {
            ㅤࣦࣵࣥ(var0, ㅤࣺ࣬ࣾ(var1, var7), var5, var6, var2);
            int var13 = var6 + 9 + 1;
            if (var4 != null) {
                ㅤࣦࣵࣥ(var0, var4, var5, var13);
            }

            ㅤࣦࣵࣥ(var0, var3, var5 + var9, var13, var7 - var9, (var6 + var8 - var13 + 1) / 9, -1183758);
        } else {
            int var10 = UIText.centerY(var6, var8);
            FormattedCharSequence var11;
            var8 = ㅤࣦࣵࣥ(var11 = var3.getVisualOrderText()) + var9;
            if (var1 != null && var8 + ㅤࣦࣵࣥ(var1) + 6 <= var7) {
                ㅤࣦࣵࣥ(var0, ㅤࣺ࣬ࣾ(var1, var7), var5, var10, var2);
                if (var4 != null) {
                    ㅤࣦࣵࣥ(var0, var4, var5 + var7 - var8, var10);
                }

                ㅤࣦࣵࣥ(var0, var11, var5 + var7 - var8 + var9, var10, -1183758);
            } else {
                if (var4 != null) {
                    ㅤࣦࣵࣥ(var0, var4, var5, var10);
                }

                ㅤࣦࣵࣥ(var0, ㅤࣺ࣬ࣾ(var3, var7 - var9), var5 + var9, var10, -1183758);
            }
        }
    }

    private static void ㅤࣦࣵࣥ(GuiGraphics var0, @Nullable Component var1, int var2, ㅤ࣬ࣷࣾ.ㅤࣩࣻࣤ var3, int var4, int var5, int var6, int var7) {
        float var8;
        MutableComponent var9 = Component.literal(Math.round((var8 = Mth.clamp(var3.ratio(), 0.0F, 1.0F)) * 100.0F) + "%");
        byte var10 = 4;
        if (var7 >= var10 + 18 + 2) {
            int var15 = ㅤࣦࣵࣥ(var9);
            if (var1 != null) {
                ㅤࣦࣵࣥ(var0, ㅤࣺ࣬ࣾ(var1, var6 - var15 - 6), var4, var5, var2);
            }

            ㅤࣦࣵࣥ(var0, var9.getVisualOrderText(), var4 + var6 - var15, var5, -1183758);
            int var14 = var5 + 9 + 1;
            ㅤࣦࣵࣥ(var0, var3.label(), var4, var14, var6, (var5 + var7 - var10 - 2 - var14 + 1) / 9, -7498852);
            ㅤࣦࣵࣥ(var0, var4, var5 + var7 - var10, var6, var10, var8, var2);
        } else {
            Component var11;
            int var13 = ㅤࣦࣵࣥ(var11 = var3.label());
            int var12 = Math.max(var5 - 1, var5 + (var7 - 8 - 3) / 2);
            if (var1 != null && var13 + ㅤࣦࣵࣥ(var1) + 6 <= var6) {
                ㅤࣦࣵࣥ(var0, ㅤࣺ࣬ࣾ(var1, var6), var4, var12, var2);
                ㅤࣦࣵࣥ(var0, var11.getVisualOrderText(), var4 + var6 - var13, var12, -1183758);
            } else {
                ㅤࣦࣵࣥ(var0, ㅤࣺ࣬ࣾ(var11, var6), var4, var12, -1183758);
            }

            ㅤࣦࣵࣥ(var0, var4, var5 + var7, var6, 1, var8, var2);
        }
    }

    private static void ㅤࣦࣵࣥ(GuiGraphics var0, int var1, int var2, int var3, int var4, float var5, int var6) {
        var0.fill(var1, var2, var1 + var3, var2 + var4, -14210513);
        if ((var3 = Math.round(var3 * Mth.clamp(var5, 0.0F, 1.0F))) > 0) {
            var0.fill(var1, var2, var1 + var3, var2 + var4, var6);
        }
    }

    private static void ㅤࣦࣵࣥ(GuiGraphics var0, int var1, int var2, int var3, int var4, boolean var5, int var6, int var7) {
        var0.fill(var1, var2, var1 + var3, var2 + var4, var5 ? ㅤࣦࣵࣥ(var6, var7, 0.35F) : -14210513);
        var4 = Math.max(1, var4 - 2);
        var1 = var5 ? var1 + var3 - 1 - var4 : var1 + 1;
        var0.fill(var1, var2 + 1, var1 + var4, var2 + 1 + var4, var5 ? var6 : -10591381);
    }

    private static void ㅤࣦࣵࣥ(GuiGraphics var0, @Nullable Component var1, int var2, ㅤ࣬ࣷࣾ.ㅤࣩࣧࣷ var3, int var4, int var5, int var6, int var7, int var8) {
        Component var9 = var3.label();
        ㅤࣹ࣯ࣼ.ㅤࣩࣸࣻ var10 = ㅤࣹ࣯ࣼ.ㅤࣦࣵࣥ(var4, var5, var6, var7, var1 != null);
        ㅤࣦࣵࣥ(var0, var10.x(), var10.y(), var10.w(), var10.h(), var3.on(), var2, var8);
        if (var1 != null && var7 >= 18) {
            ㅤࣦࣵࣥ(var0, ㅤࣺ࣬ࣾ(var1, var6), var4, var5, var2);
            int var12;
            if ((var12 = var10.x() + var10.w() + 4) < var4 + var6) {
                ㅤࣦࣵࣥ(var0, ㅤࣺ࣬ࣾ(var9, var4 + var6 - var12), var12, UIText.centerY(var10.y(), var10.h()), -1183758);
            }
        } else {
            int var11;
            if ((var11 = var6 - var10.w() - 4) >= 16) {
                var5 = UIText.centerY(var5, var7);
                if (var1 == null) {
                    ㅤࣦࣵࣥ(var0, ㅤࣺ࣬ࣾ(var9, var11), var4, var5, -1183758);
                } else {
                    var6 = ㅤࣦࣵࣥ(var9);
                    if (ㅤࣦࣵࣥ(var1) + 6 + var6 <= var11) {
                        ㅤࣦࣵࣥ(var0, var1.getVisualOrderText(), var4, var5, var2);
                        ㅤࣦࣵࣥ(var0, var9.getVisualOrderText(), var4 + var11 - var6, var5, -1183758);
                    } else {
                        ㅤࣦࣵࣥ(var0, ㅤࣺ࣬ࣾ(var1, var11), var4, var5, var2);
                    }
                }
            }
        }
    }

    private static void ㅤࣦࣵࣥ(GuiGraphics var0, @Nullable Component var1, int var2, ㅤ࣬ࣷࣾ.ㅤࣩࣶࣤ var3, int var4, int var5, int var6, int var7, int var8, int var9) {
        int var10 = Math.max(1, var3.max());
        int var11 = Mth.clamp(var3.value(), 0, var10);
        FormattedCharSequence var12;
        int var13 = ㅤࣦࣵࣥ(var12 = var3.reading() == null ? ㅤࣺ࣬ࣾ(var11, var10) : ㅤࣦࣵࣥ(var3.reading()));
        int var14 = var4 + Math.round((float)var6 * var11 / var10);
        ㅤࣹ࣯ࣼ.ㅤ࣯ࣩࣥ var15;
        if (!(var15 = ㅤࣹ࣯ࣼ.ㅤࣦࣵࣥ(var5, var6, var7, var10)).compact()) {
            if (var1 != null) {
                ㅤࣦࣵࣥ(var0, ㅤࣺ࣬ࣾ(var1, var6 - var13 - 6), var4, var5, var2);
            }

            ㅤࣦࣵࣥ(var0, var12, var4 + var6 - var13, var5, -1183758);
            int var24 = var5 + 9 + 1;
            int var25 = var15.ky();
            if (var7 >= 21 + var15.block()) {
                ㅤࣦࣵࣥ(var0, var3.label(), var4, var24, var6, (var25 - 2 - var24 + 1) / 9, -7498852);
            }

            int var19 = var25 + 2;
            var0.fill(var4, var19, var4 + var6, var19 + 2, -14210513);
            if (var14 > var4) {
                var0.fill(var4, var19, var14, var19 + 2, var2);
            }

            if (var15.ticks()) {
                int var20 = var25 + 6 + 1;
                var2 = ㅤࣦࣵࣥ(var2, var9, 0.6F);

                for (int var22 = 0; var22 <= var10; var22++) {
                    var5 = var4 + var22 * var6 / var10 - (var22 == var10 ? 1 : 0);
                    var0.fill(var5, var20, var5 + 1, var20 + 2, var22 <= var11 ? var2 : -10591381);
                }
            }

            var0.fill(var14 - 2, var25, var14 + 2, var25 + 6, -1183758);
        } else {
            int var16 = Math.max(var5 - 1, var5 + (var7 - 8 - 3) / 2);
            int var17 = var6 - var13 - 6;
            if (var1 != null && var17 >= 16) {
                ㅤࣦࣵࣥ(var0, ㅤࣺ࣬ࣾ(var1, var17), var4, var16, var2);
            }

            ㅤࣦࣵࣥ(var0, var12, var4 + var6 - var13, var16, -1183758);
            int var18 = var5 + var7;
            var0.fill(var4, var18, var4 + var6, var18 + 1, -14210513);
            if (var14 > var4) {
                var0.fill(var4, var18, var14, var18 + 1, var2);
            }

            var0.fill(var14 - 1, var18 - 1, var14 + 1, Math.min(var18 + 2, var5 + var7 + var8), -1183758);
        }
    }

    private static FormattedCharSequence ㅤࣦࣵࣥ(Component var0) {
        FormattedCharSequence var1;
        if ((var1 = (FormattedCharSequence)ㅤࣣࣸࣴ.get(var0)) == null) {
            if (ㅤࣣࣸࣴ.size() >= 256) {
                ㅤࣣࣸࣴ.clear();
            }

            var1 = var0.getVisualOrderText();
            ㅤࣣࣸࣴ.put(var0, var1);
        }

        return var1;
    }

    private static FormattedCharSequence ㅤࣺ࣬ࣾ(int var0, int var1) {
        long var2 = (long)var0 << 32 | var1;
        FormattedCharSequence var4;
        if ((var4 = (FormattedCharSequence)ㅤࣼࣨࣽ.get(var2)) == null) {
            if (ㅤࣼࣨࣽ.size() >= 256) {
                ㅤࣼࣨࣽ.clear();
            }

            var4 = Component.literal(var0 + " / " + var1).getVisualOrderText();
            ㅤࣼࣨࣽ.put(var2, var4);
        }

        return var4;
    }

    private static void ㅤࣦࣵࣥ(GuiGraphics var0, @Nullable Component var1, int var2, ㅤ࣬ࣷࣾ.ㅤࣹࣽ࣬ var3, int var4, int var5, int var6, int var7) {
        List var8;
        int var9;
        double[] var10 = new double[var9 = (var8 = var3.points()).size()];
        double var11 = 1.0 / 0.0;
        double var13 = -1.0 / 0.0;

        for (int var15 = 0; var15 < var9; var15++) {
            var10[var15] = ((BigInteger)var8.get(var15)).doubleValue() / var3.divisor();
            var11 = Math.min(var11, var10[var15]);
            var13 = Math.max(var13, var10[var15]);
        }

        String var40 = var3.unit().isEmpty() ? "" : " " + var3.unit();
        Object var36;
        int var41 = ㅤࣦࣵࣥ(var36 = (int)(var9 == 0 ? ㅤࣲ࣮࣭ : Component.literal(ㅤࣦࣵࣥ(var10[var9 - 1], var3.milli()) + var40)));
        int var16 = var4;
        if (var3.icon() != null) {
            ㅤࣦࣵࣥ(var0, var3.icon(), var4, var5);
            var16 += 10;
        }

        if (var1 != null) {
            ㅤࣦࣵࣥ(var0, ㅤࣺ࣬ࣾ(var1, var4 + var6 - var16 - var41 - 6), var16, var5, var2);
        }

        ㅤࣦࣵࣥ(var0, var36.getVisualOrderText(), var4 + var6 - var41, var5, -1183758);
        if (var9 >= 2) {
            if (var13 - var11 < 1.0E-9) {
                var13++;
                var11--;
            }

            boolean var35 = var7 >= 36 && var6 >= 100;
            var36 = var5 + 9 + 2;
            int var42 = var5 + var7 - (var35 ? 10 : 0);
            MutableComponent var43 = Component.literal(ㅤࣦࣵࣥ(var13, var3.milli()));
            MutableComponent var17 = Component.literal(ㅤࣦࣵࣥ(var11, var3.milli()));
            int var18 = var35 ? Math.max(ㅤࣦࣵࣥ(var43), ㅤࣦࣵࣥ(var17)) + 3 : 0;
            int var19 = var4 + var18;
            var18 = var6 - var18;
            int var20 = var42 - var36;
            if (var18 >= 8 && var20 >= 8) {
                var0.fill(var19, var36, var19 + var18, var36 + 1, -14013134);
                var0.fill(var19, var36 + var20 - 1, var19 + var18, var36 + var20, -14013134);
                int var21 = var19 + 1;
                var18 -= 2;
                int var22 = var36 + 1;
                var20 -= 2;
                double var26 = var13 - var11;
                int var23 = var22 + var20 - 1;
                if (var11 < 0.0 && var13 > 0.0) {
                    var23 = var22 + var20 - 1 - (int)Math.round(-var11 / var26 * (var20 - 1));
                    var0.fill(var21, var23, var21 + var18, var23 + 1, -14013134);
                }

                int var38 = 805306368 | var2 & 16777215;
                int var14 = -2147483648;

                for (int var28 = 0; var28 < var18; var28++) {
                    double var29;
                    int var24 = Math.min((int)(var29 = var18 == 1 ? 0.0 : (double)var28 * (var9 - 1) / (var18 - 1)), var9 - 1);
                    double var31 = var29 - var24;
                    double var33 = var24 + 1 < var9 ? var10[var24] * (1.0 - var31) + var10[var24 + 1] * var31 : var10[var24];
                    var24 = var22 + var20 - 1 - (int)Math.round((var33 - var11) / var26 * (var20 - 1));
                    int var25 = var21 + var28;
                    if (var24 + 1 < var23) {
                        var0.fill(var25, var24 + 1, var25 + 1, var23, var38);
                    } else if (var24 > var23 + 1) {
                        var0.fill(var25, var23 + 1, var25 + 1, var24, var38);
                    }

                    var14 = var14 == -2147483648 ? var24 : var14;
                    var0.fill(var25, Math.min(var14, var24), var25 + 1, Math.max(var14, var24) + 1, var2);
                    var14 = var24;
                }

                if (var35) {
                    ㅤࣦࣵࣥ(var0, var43.getVisualOrderText(), var19 - 3 - ㅤࣦࣵࣥ(var43), var36, -7498852);
                    ㅤࣦࣵࣥ(var0, var17.getVisualOrderText(), var19 - 3 - ㅤࣦࣵࣥ(var17), var42 - 8, -7498852);
                    int var30;
                    long var49;
                    String var48 = (var30 = (var49 = (long)(var9 - 1) * var3.intervalSeconds()) >= 7200L ? 3600 : (var49 >= 120L ? 60 : 1)) == 3600
                        ? "h"
                        : (var30 == 60 ? "m" : "s");
                    MutableComponent var50 = Component.literal("-" + FormattingUtil.DECIMAL_FORMAT_1F.format((double)var49 / var30) + var48);
                    MutableComponent var32 = Component.literal("0" + var48);
                    int var51 = var5 + var7 - 8;
                    ㅤࣦࣵࣥ(var0, var50.getVisualOrderText(), var19, var51, -7498852);
                    ㅤࣦࣵࣥ(var0, var32.getVisualOrderText(), var4 + var6 - ㅤࣦࣵࣥ(var32), var51, -7498852);
                }
            }
        }
    }

    private static String ㅤࣦࣵࣥ(double var0, boolean var2) {
        return FormattingUtil.formatNumberReadable2F(var2 ? var0 * 1000.0 : var0, var2);
    }

    private static void ㅤࣦࣵࣥ(GuiGraphics var0, @Nullable Component var1, int var2, ㅤ࣬ࣷࣾ.ㅤࣺࣸࣽ var3, int var4, int var5, int var6, int var7, int var8) {
        if (var1 != null) {
            ㅤࣦࣵࣥ(var0, ㅤࣺ࣬ࣾ(var1, var6), var4, var5, var2);
        }

        Component[] var15;
        int var9 = (var15 = var3.labels()).length;
        int var10 = var5 + 9 + 2;
        var5 = var5 + var7 - var10;
        if (var9 != 0 && var5 >= 10) {
            var7 = Math.max(1, (int)Math.ceil(Math.sqrt((double)var9 * var6 / var5)));
            int var11 = (var9 + var7 - 1) / var7;
            var7 = (var9 + var11 - 1) / var11;
            var6 /= var7;
            int var22;
            boolean var32 = (var22 = var5 / var11) >= 15 && var6 >= 20;
            int[] var12 = new int[var9];
            int[] var13 = new int[var9];

            for (int var14 = 0; var14 < var9; var14++) {
                var12[var14] = var4 + var14 % var7 * var6 + var6 / 2;
                var13[var14] = var10 + var14 / var7 * var22 + (var32 ? (var22 - 5 - 2 - 8) / 2 + 2 : var22 / 2);
            }

            int var33 = ㅤࣦࣵࣥ(var2, var8, 0.4F);
            int[] var17 = var3.edges();

            for (byte var18 = 0; var18 + 1 < var17.length; var18 += 2) {
                var5 = var17[var18];
                var7 = var17[var18 + 1];
                if (var5 >= 0 && var7 >= 0 && var5 < var9 && var7 < var9) {
                    var10 = (var12[var5] + var12[var7]) / 2;
                    var0.fill(Math.min(var12[var5], var10), var13[var5], Math.max(var12[var5], var10) + 1, var13[var5] + 1, var33);
                    var0.fill(var10, Math.min(var13[var5], var13[var7]), var10 + 1, Math.max(var13[var5], var13[var7]) + 1, var33);
                    var0.fill(Math.min(var10, var12[var7]), var13[var7], Math.max(var10, var12[var7]) + 1, var13[var7] + 1, var33);
                }
            }

            for (int var19 = 0; var19 < var9; var19++) {
                var0.fill(var12[var19] - 2, var13[var19] - 2, var12[var19] - 2 + 5, var13[var19] - 2 + 5, var2);
            }

            if (var32) {
                for (int var20 = 0; var20 < var9; var20++) {
                    FormattedCharSequence var24;
                    var7 = ㅤࣦࣵࣥ(var24 = ㅤࣺ࣬ࣾ(var15[var20], var6 - 4));
                    var10 = var12[var20] - var7 / 2;
                    var2 = var13[var20] + 2 + 2;
                    var0.fill(var10 - 1, var2 - 1, var10 + var7 + 1, var2 + 8, var8);
                    ㅤࣦࣵࣥ(var0, var24, var10, var2, -7498852);
                }
            }
        }
    }

    private static void ㅤࣦࣵࣥ(GuiGraphics var0, @Nullable Component var1, int var2, ㅤ࣬ࣷࣾ.ㅤ࣯࣬ࣾ var3, int var4, int var5, int var6, int var7) {
        int var8 = var5;
        if (var1 != null && (var8 = ㅤࣹ࣯ࣼ.ㅤࣦࣵࣥ(var5, var7)) > var5) {
            ㅤࣦࣵࣥ(var0, ㅤࣺ࣬ࣾ(var1, var6), var4, var5, var2);
        }

        if (var3.rows().isEmpty()) {
            if (ㅤࣹ࣯ࣼ.ㅤࣦࣵࣥ(var8, var5, var7)) {
                ㅤࣦࣵࣥ(var0, ㅤࣺ࣬ࣾ(var3.empty(), var6), var4, var8, -7498852);
            }
        } else {
            Iterator var15 = var3.rows().iterator();

            while (var15.hasNext()) {
                boolean var9;
                ㅤ࣬ࣷࣾ.ㅤࣣࣵࣼ var16;
                int var10 = (var9 = (var16 = (ㅤ࣬ࣷࣾ.ㅤࣣࣵࣼ)var15.next()).style() == 5) ? 14 : 9;
                if (var9) {
                    if (var8 + var10 > var5 + var7) {
                        return;
                    }
                } else if (!ㅤࣹ࣯ࣼ.ㅤࣦࣵࣥ(var8, var5, var7)) {
                    break;
                }

                if (var16.target() != null && ImplantClient.ㅤࣦࣵࣥ(var16.target())) {
                    var0.fill(var4 - 3 + 1, var8, var4 + var6 + 3 - 1, var8 + 9, UITheme.SELECTION_COLOR & 16777215 | 805306368);
                    var0.fill(var4 - 3 + 1, var8, var4 - 3 + 2, var8 + 9, UITheme.SELECTION_COLOR | 0xFF000000);
                }

                int var11 = var4;
                boolean var12 = var16.style() == 1 || var16.style() == 4;
                if (var16.icon() != null) {
                    ㅤࣦࣵࣥ(var0, var16.icon(), var4, var8);
                    var11 += 10;
                } else if (var16.swatch() != 0) {
                    int var13 = var8 + 1;
                    var0.fill(var4, var13, var4 + 5, var13 + 5, 0xFF000000 | var16.swatch());
                    var11 += 7;
                } else if (var16.style() == 4) {
                    var11 += 10;
                }
                int var17 = switch (var16.style()) {
                    case 1, 4 -> -7498852;
                    case 2 -> -10497922;
                    case 3 -> -889491;
                    default -> -1183758;
                };
                int var14;
                if ((var14 = var16.value().getString().isEmpty() ? 0 : ㅤࣦࣵࣥ(var16.value())) > 0) {
                    ㅤࣦࣵࣥ(var0, var16.value().getVisualOrderText(), var4 + var6 - var14, var8, var17);
                }

                ㅤࣦࣵࣥ(var0, ㅤࣺ࣬ࣾ(var16.label(), var6 - (var11 - var4) - (var14 > 0 ? var14 + 4 : 0)), var11, var8, var12 ? -7498852 : -1183758);
                if (var9) {
                    ㅤࣦࣵࣥ(var0, var4, var8 + 8 + 2, var6, 2, var16.ratio(), var2);
                }

                var8 += var10;
            }
        }
    }

    private static void ㅤࣦࣵࣥ(GuiGraphics var0, ㅤ࣬ࣷࣾ.ㅤࣺࣾࣴ var1, int var2, int var3, int var4, int var5) {
        Component[] var6;
        if ((var6 = var1.lines()).length != 0) {
            int var7 = var3 + 1;
            var0.fill(var2 + var4 - 5, var7, var2 + var4, var7 + 5, var1.progress() > 0.0F ? -10497922 : -10591381);
            ㅤࣦࣵࣥ(var0, ㅤࣺ࣬ࣾ(var6[0], var4 - 5 - 4), var2, var3, -1183758);
            var7 = var3 + 9 + 2;

            for (int var8 = 1; var8 < var6.length; var8++) {
                Component var9;
                if ((var9 = var6[var8]) != null && !var9.getString().isEmpty()) {
                    if (var8 == 2) {
                        if (var7 + 8 + 6 > var3 + var5) {
                            break;
                        }

                        ㅤࣦࣵࣥ(var0, ㅤࣺ࣬ࣾ(var9, var4), var2, var7, -1183758);
                        ㅤࣦࣵࣥ(var0, var2, var7 + 8 + 1, var4, 2, var1.progress(), -10497922);
                        var7 += 14;
                    } else {
                        if (var7 + 8 > var3 + var5) {
                            break;
                        }

                        ㅤࣦࣵࣥ(var0, ㅤࣺ࣬ࣾ(var9, var4), var2, var7, -7498852);
                        var7 += 9;
                    }
                }
            }
        }
    }

    private static void ㅤࣦࣵࣥ(GuiGraphics var0, ㅤࣺࣣࣻ.ㅤ࣯ࣩࣥ var1, int var2, int var3, int var4, int var5) {
        if (!var1.text().isEmpty()) {
            ㅤࣲࣦ࣫.ㅤࣩࣸࣻ var6;
            if ((var6 = (ㅤࣲࣦ࣫.ㅤࣩࣸࣻ)ㅤ࣯ࣸࣨ.get(var1)) == null || var6.w() != var4 || var6.h() != var5 || var6.generation() != UIText.generation()) {
                if (ㅤ࣯ࣸࣨ.size() >= 256) {
                    ㅤ࣯ࣸࣨ.clear();
                }

                FormattedText var7 = ㅤࣦࣵࣥ(var1.text());
                var6 = var1.vertical() ? ㅤࣺ࣬ࣾ(var1, var7, var4, var5) : ㅤࣦࣵࣥ(var1, var7, var4, var5);
                ㅤ࣯ࣸࣨ.put(var1, var6);
            }

            FormattedCharSequence[] var14;
            if ((var14 = var6.runs()).length != 0) {
                float[] var9 = var6.xs();
                float[] var12 = var6.ys();
                Matrix4f var10 = ㅤࣦࣻࣧ.set(var0.pose().last().pose()).translate(var2, var3, 0.0F).scale(var6.scale(), var6.scale(), 1.0F);
                Font var11 = ㅤࣺ࣬ࣾ();
                BufferSource var8 = var0.bufferSource();

                for (int var13 = 0; var13 < var14.length; var13++) {
                    var11.drawInBatch(var14[var13], var9[var13], var12[var13], -1183758, false, var10, var8, DisplayMode.NORMAL, 0, 15728880);
                }
            }
        }
    }

    private static FormattedText ㅤࣦࣵࣥ(String var0) {
        ArrayList var1 = new ArrayList();
        Style var2 = Style.EMPTY;
        int var3 = 0;
        int var4 = var0.length();

        for (int var5 = 0; var5 + 1 < var4; var5++) {
            ChatFormatting var6;
            if (var0.charAt(var5) == '&' && (var6 = ㅤࣺࣣࣻ.ㅤ࣯ࣩࣥ.ㅤࣦࣵࣥ(var0.charAt(var5 + 1))) != null) {
                if (var5 > var3) {
                    var1.add(FormattedText.of(var0.substring(var3, var5), var2));
                }

                var2 = var2.applyLegacyFormat(var6);
                var3 = var5 + 2;
                var5++;
            }
        }

        if (var3 < var4) {
            var1.add(FormattedText.of(var0.substring(var3), var2));
        }

        return FormattedText.composite(var1);
    }

    private static ㅤࣲࣦ࣫.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(ㅤࣺࣣࣻ.ㅤ࣯ࣩࣥ var0, FormattedText var1, int var2, int var3) {
        Font var4 = ㅤࣺ࣬ࣾ();
        float var5 = Math.max(1.0F, var0.fontSize() / 16.0F);

        while (var5 > 1.0F && 8.0F * var5 > var3) {
            var5 -= 0.5F;
        }

        float var6 = 9.0F * var5;
        int var7 = Math.max(1, (int)(var2 / var5));
        int var8;
        List var16;
        float var9 = (var8 = Math.min((var16 = var4.getSplitter().splitLines(var1, var7, Style.EMPTY)).size(), Math.max(1, (int)((var3 + var5) / var6))))
                * var6
            - var5;

        var9 = switch (var0.vAlign()) {
            case 0 -> 0.0F;
            case 2 -> var3 - var9;
            default -> Math.round((var3 - var9) / 2.0F);
        };
        FormattedCharSequence[] var10 = new FormattedCharSequence[var8];
        float[] var11 = new float[var8];
        float[] var12 = new float[var8];

        for (int var13 = 0; var13 < var8; var13++) {
            FormattedText var14 = (FormattedText)var16.get(var13);
            FormattedCharSequence var18 = var13 == var8 - 1 && var16.size() > var8
                ? ㅤࣺ࣬ࣾ(FormattedText.composite(new FormattedText[]{var14, ㅤ࣮ࣩࣳ}), var7)
                : Language.getInstance().getVisualOrder(var14);
            float var15 = var4.width(var18) * var5;

            var15 = switch (var0.hAlign()) {
                case 0 -> 0.0F;
                case 2 -> var2 - var15;
                default -> Math.round((var2 - var15) / 2.0F);
            };
            var10[var13] = var18;
            var11[var13] = var15 / var5;
            var12[var13] = (var9 + var13 * var6) / var5;
        }

        return new ㅤࣲࣦ࣫.ㅤࣩࣸࣻ(var2, var3, UIText.generation(), var5, var10, var11, var12);
    }

    private static ㅤࣲࣦ࣫.ㅤࣩࣸࣻ ㅤࣺ࣬ࣾ(ㅤࣺࣣࣻ.ㅤ࣯ࣩࣥ var0, FormattedText var1, int var2, int var3) {
        Font var4 = ㅤࣺ࣬ࣾ();
        ArrayList var5 = new ArrayList();
        var1.visit((var1x, var2x) -> {
            int var3x = 0;

            while (var3x < var2x.length()) {
                int var4x = var2x.codePointAt(var3x);
                var5.add(FormattedCharSequence.codepoint(var4x, var1x));
                var3x += Character.charCount(var4x);
            }

            return Optional.empty();
        }, Style.EMPTY);
        int var26;
        int[] var6 = new int[var26 = var5.size()];
        int var7 = 1;

        for (int var8 = 0; var8 < var26; var8++) {
            var6[var8] = var4.width((FormattedCharSequence)var5.get(var8));
            var7 = Math.max(var7, var6[var8]);
        }

        float var28 = Math.max(1.0F, var0.fontSize() / 16.0F);

        while (var28 > 1.0F && (8.0F * var28 > var3 || (var7 - 1) * var28 > var2)) {
            var28 -= 0.5F;
        }

        float var9 = 9.0F * var28;
        float var10 = (var7 + 1) * var28;
        int var11 = Math.max(1, (int)((var3 + var28) / var9));
        int var12 = Math.max(1, (int)((var2 + var28 * 2.0F) / var10));
        var12 = Math.min(var26, var11 * var12);
        boolean var27 = var26 > var12;
        int var13;
        float var14 = (var13 = (var12 + var11 - 1) / var11) * var10 - var28 * 2.0F;

        var14 = switch (var0.hAlign()) {
            case 0 -> 0.0F;
            case 2 -> var2 - var14;
            default -> Math.round((var2 - var14) / 2.0F);
        };
        FormattedCharSequence[] var15 = new FormattedCharSequence[var12];
        float[] var16 = new float[var12];
        float[] var17 = new float[var12];

        for (int var18 = 0; var18 < var13; var18++) {
            int var19 = var18 * var11;
            int var20;
            float var21 = (var20 = Math.min(var11, var12 - var19)) * var9 - var28;

            var21 = switch (var0.vAlign()) {
                case 0 -> 0.0F;
                case 2 -> var3 - var21;
                default -> Math.round((var3 - var21) / 2.0F);
            };
            float var22 = var14 + (var13 - 1 - var18) * var10;

            for (int var23 = 0; var23 < var20; var23++) {
                int var24 = var19 + var23;
                boolean var25 = var27 && var24 == var12 - 1;
                var15[var24] = var25 ? ㅤࣥࣨࣻ : (FormattedCharSequence)var5.get(var24);
                var16[var24] = var22 / var28 + (var7 - (var25 ? var4.width(ㅤࣥࣨࣻ) : var6[var24])) / 2;
                var17[var24] = (var21 + var23 * var9) / var28;
            }
        }

        return new ㅤࣲࣦ࣫.ㅤࣩࣸࣻ(var2, var3, UIText.generation(), var28, var15, var16, var17);
    }

    public static void ㅤࣦࣵࣥ(GuiGraphics var0, Component var1, int var2, int var3, int var4, int var5) {
        var0.pose().pushPose();
        var0.pose().scale(2.0F, 2.0F, 1.0F);
        FormattedCharSequence var6 = ㅤࣺ࣬ࣾ(var1, var4 / 2 - 6);
        ㅤࣦࣵࣥ(var0, var6, (var2 + (var4 - (ㅤࣦࣵࣥ(var6) << 1)) / 2) / 2, UIText.centerY(var3 / 2, var5 / 2), -7498852);
        var0.pose().popPose();
    }

    public static void ㅤࣦࣵࣥ(GuiGraphics var0, Component var1, int var2, int var3, int var4) {
        var0.pose().pushPose();
        var0.pose().scale(2.0F, 2.0F, 1.0F);
        ㅤࣦࣵࣥ(var0, var1.getVisualOrderText(), var2 / 2, var3 / 2, var4);
        var0.pose().popPose();
    }

    private static void ㅤࣦࣵࣥ(GuiGraphics var0, FormattedText var1, int var2, int var3, int var4, int var5, int var6) {
        if (var4 > 0 && var5 > 0) {
            List var9;
            var5 = Math.min((var9 = ㅤࣦࣵࣥ(var1, var4)).size(), var5);

            for (int var7 = 0; var7 < var5; var7++) {
                FormattedText var8 = (FormattedText)var9.get(var7);
                FormattedCharSequence var11 = var7 == var5 - 1 && var9.size() > var5
                    ? ㅤࣺ࣬ࣾ(FormattedText.composite(new FormattedText[]{var8, ㅤ࣮ࣩࣳ}), var4)
                    : Language.getInstance().getVisualOrder(var8);
                ㅤࣦࣵࣥ(var0, var11, var2, var3 + var7 * 9, var6);
            }
        }
    }

    private static List<FormattedText> ㅤࣦࣵࣥ(FormattedText var0, int var1) {
        StringSplitter var2 = ㅤࣺ࣬ࣾ().getSplitter();
        List var3;
        if ((var3 = var0 instanceof Component var4 && ㅤࣦࣵࣥ(var0) > var1 ? ㅤࣩ࣯ࣴ.ㅤࣺ࣬ࣾ(var4) : null) == null) {
            return var2.splitLines(var0, var1, Style.EMPTY);
        }

        ArrayList var9 = new ArrayList();
        Object var7 = null;

        for (Component var5 : var3) {
            if (var7 != null) {
                MutableComponent var6;
                if (ㅤࣦࣵࣥ(var6 = ㅤࣩ࣯ࣴ.ㅤࣦࣵࣥ(var7, var5)) <= var1) {
                    var7 = var6;
                    continue;
                }

                var9.add(var7);
                var7 = null;
            }

            if (ㅤࣦࣵࣥ(var5) <= var1) {
                var7 = var5;
            } else {
                var9.addAll(var2.splitLines(var5, var1, Style.EMPTY));
            }
        }

        if (var7 != null) {
            var9.add(var7);
        }

        return var9;
    }

    private static void ㅤࣦࣵࣥ(GuiGraphics var0, AEKey var1, int var2, int var3) {
        var0.flush();
        var0.pose().pushPose();
        var0.pose().translate(var2, var3, 0.0F);
        var0.pose().scale(0.5F, 0.5F, 1.0F);
        AEKeyRendering.drawInGui(Minecraft.getInstance(), var0, 0, 0, var1);
        var0.pose().popPose();
        var0.flush();
    }

    private static Font ㅤࣺ࣬ࣾ() {
        return UIText.font();
    }

    private static int ㅤࣦࣵࣥ(FormattedCharSequence var0) {
        return ㅤࣺ࣬ࣾ().width(var0);
    }

    private static int ㅤࣦࣵࣥ(FormattedText var0) {
        return ㅤࣺ࣬ࣾ().width(var0);
    }

    private static FormattedCharSequence ㅤࣺ࣬ࣾ(FormattedText var0, int var1) {
        Font var2 = ㅤࣺ࣬ࣾ();
        var1 = Math.max(0, var1);
        if (var2.width(var0) <= var1) {
            return Language.getInstance().getVisualOrder(var0);
        }

        var0 = var2.substrByWidth(var0, Math.max(0, var1 - var2.width(ㅤ࣮ࣩࣳ)));
        return Language.getInstance().getVisualOrder(FormattedText.composite(new FormattedText[]{var0, ㅤ࣮ࣩࣳ}));
    }

    private static void ㅤࣦࣵࣥ(GuiGraphics var0, FormattedCharSequence var1, int var2, int var3, int var4) {
        var0.drawString(ㅤࣺ࣬ࣾ(), ㅤࣺ࣬ࣾ(var1), var2, var3, var4, false);
    }

    private static FormattedCharSequence ㅤࣺ࣬ࣾ(FormattedCharSequence var0) {
        return var1 -> var0.accept((var1x, var2, var3) -> var1.accept(var1x, ㅤࣦࣵࣥ(var2), var3));
    }

    private static Style ㅤࣦࣵࣥ(Style var0) {
        TextColor var1;
        if ((var1 = var0.getColor()) == null) {
            return var0;
        }

        int var2;
        return (var2 = ㅤࣧࣼࣤ.getOrDefault(var1.getValue(), var1.getValue())) == var1.getValue() ? var0 : var0.withColor(var2);
    }

    private static int ㅤࣦࣵࣥ(int var0, int var1, float var2) {
        int var3 = Math.round((var0 >> 16 & 0xFF) * var2 + (var1 >> 16 & 0xFF) * (1.0F - var2));
        int var4 = Math.round((var0 >> 8 & 0xFF) * var2 + (var1 >> 8 & 0xFF) * (1.0F - var2));
        var0 = Math.round((var0 & 0xFF) * var2 + (var1 & 0xFF) * (1.0F - var2));
        return 0xFF000000 | var3 << 16 | var4 << 8 | var0;
    }

    static {
        ChatFormatting[] var0;
        int var1 = (var0 = ChatFormatting.values()).length;

        for (int var2 = 0; var2 < var1; var2++) {
            ChatFormatting var3;
            if ((var3 = var0[var2]).getColor() != null) {
                int var4 = switch (var3) {
                    case RED, DARK_RED -> -889491;
                    case GOLD, YELLOW -> -870848;
                    case GREEN, DARK_GREEN -> -10497922;
                    case GRAY -> -7498852;
                    case DARK_GRAY -> -10591381;
                    case AQUA, DARK_AQUA -> -13315148;
                    case LIGHT_PURPLE, DARK_PURPLE -> -5796870;
                    default -> -1183758;
                };
                ㅤࣧࣼࣤ.put(var3.getColor(), var4 & 16777215);
            }
        }
    }

    record ㅤࣩࣸࣻ(int w, int h, int generation, float scale, FormattedCharSequence[] runs, float[] xs, float[] ys) {
        ㅤࣩࣸࣻ(int w, int h, int generation, float scale, FormattedCharSequence[] runs, float[] xs, float[] ys) {
            this.w = w;
            this.h = h;
            this.generation = generation;
            this.scale = scale;
            this.runs = runs;
            this.xs = xs;
            this.ys = ys;
        }
    }
}
