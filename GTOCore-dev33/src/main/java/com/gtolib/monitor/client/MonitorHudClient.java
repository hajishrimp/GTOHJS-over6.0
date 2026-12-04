package com.gtolib.monitor.client;

import com.gtolib.ㅤࣰࣤࣻ;
import com.gtolib.ㅤࣲࣦ࣫;
import com.gtolib.ㅤࣩ࣯ࣴ;
import com.gtolib.ㅤ࣭࣪ࣸ;
import com.gtolib.ㅤ࣬ࣷࣾ;
import com.gtolib.ㅤ࣭ࣦࣼ;
import com.gtolib.ㅤࣱࣶࣶ;
import com.gtolib.ㅤࣹ࣯ࣼ;
import com.gtolib.ㅤࣺࣣࣻ;
import com.gtolib.ㅤࣩࣼࣨ;
import com.gtolib.ㅤ࣮ࣼࣻ;
import com.gtolib.ㅤࣱࣶࣽ;
import com.gtolib.implant.client.ImplantClient;
import com.gtolib.monitor.HudBoard;
import com.gtolib.monitor.HudPanels;
import com.gtolib.monitor.MonitorHud;
import com.mojang.blaze3d.vertex.PoseStack;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.Rect2i;
import net.minecraft.core.GlobalPos;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import org.jetbrains.annotations.Nullable;

@OnlyIn(Dist.CLIENT)
public final class MonitorHudClient {
    private static final Component ㅤࣦࣵࣥ = Component.translatable("gtocore.monitor.hud.panel.placeholder");
    private static final Map<String, HudPanelClient> ㅤࣺ࣬ࣾ = new HashMap<>();
    private static final Rect2i ㅤ࣮࣭ࣺ = new Rect2i(0, 0, 0, 0);
    private static final int ㅤࣦࣨࣻ = 208;
    private static HudBoard ㅤ࣯ࣴ࣪ = new HudBoard();
    private static final Int2ObjectOpenHashMap<ㅤ࣬ࣷࣾ> ㅤࣱࣳࣥ = new Int2ObjectOpenHashMap();
    private static int ㅤࣥࣼࣷ = -1;

    public static void registerPanel(String var0, HudPanelClient var1) {
        ㅤࣺ࣬ࣾ.put(var0, var1);
    }

    @Nullable
    static HudPanelClient ㅤࣦࣵࣥ(HudBoard.Entry var0) {
        return HudPanels.isPanel(var0.card()) ? ㅤࣺ࣬ࣾ.get(var0.card().channel()) : null;
    }

    static boolean ㅤࣺ࣬ࣾ(HudBoard.Entry var0) {
        if (var0.interactionOnly() && !(Minecraft.getInstance().screen instanceof MonitorHudScreen)) {
            return false;
        }

        HudPanelClient var1;
        return !HudPanels.isPanel(var0.card()) ? true : (var1 = ㅤࣦࣵࣥ(var0)) != null && var1.ㅤࣦࣵࣥ() && ㅤࣦࣵࣥ(Minecraft.getInstance(), var0);
    }

    static boolean ㅤࣦࣵࣥ(Minecraft var0, HudBoard.Entry var1) {
        HudPanels.ㅤࣩࣸࣻ var2;
        return (var2 = HudPanels.ㅤࣺ࣬ࣾ(var1.card().channel())) != null && var0.player != null && var2.ㅤࣦࣵࣥ(var0.player);
    }

    static Rect2i ㅤࣦࣵࣥ(HudBoard.Entry var0, int var1, int var2, Rect2i var3) {
        var3.setPosition(var0.ㅤࣦࣵࣥ(var1), var0.ㅤࣺ࣬ࣾ(var2));
        var3.setWidth(var0.ㅤࣦࣵࣥ());
        var3.setHeight(var0.ㅤࣺ࣬ࣾ());
        return var3;
    }

    private MonitorHudClient() {
    }

    public static HudBoard board() {
        return ㅤ࣯ࣴ࣪;
    }

    @Nullable
    public static ㅤ࣬ࣷࣾ ㅤࣦࣵࣥ(int var0) {
        return (ㅤ࣬ࣷࣾ)ㅤࣱࣳࣥ.get(var0);
    }

    static void ㅤࣦࣵࣥ(FriendlyByteBuf var0) {
        HudBoard var1 = HudBoard.ㅤࣺ࣬ࣾ(var0);
        Minecraft.getInstance().execute(() -> {
            ㅤ࣯ࣴ࣪ = var1;
            ㅤࣱࣳࣥ.keySet().removeIf(var1x -> var1.ㅤࣦࣵࣥ(var1x) == null);
        });
    }

    static void ㅤࣺ࣬ࣾ(FriendlyByteBuf var0) {
        var0.readVarInt();
        int var1 = Math.min(var0.readVarInt(), 32);
        Int2ObjectOpenHashMap var2 = new Int2ObjectOpenHashMap(var1);

        for (int var3 = 0; var3 < var1; var3++) {
            var2.put(var0.readVarInt(), ㅤ࣬ࣷࣾ.ㅤࣺ࣬ࣾ(var0));
        }

        Minecraft.getInstance().execute(() -> {
            ㅤࣱࣳࣥ.putAll(var2);
            ImplantClient.ㅤࣦࣵࣥ(MonitorHudClient::ㅤࣦࣵࣥ);
        });
    }

    private static boolean ㅤࣦࣵࣥ(GlobalPos var0) {
        ObjectIterator var1 = ㅤࣱࣳࣥ.values().iterator();

        while (var1.hasNext()) {
            ㅤ࣬ࣷࣾ var2;
            if ((var2 = (ㅤ࣬ࣷࣾ)var1.next()) instanceof ㅤ࣬ࣷࣾ.ㅤ࣯࣬ࣾ) {
                for (ㅤ࣬ࣷࣾ.ㅤࣣࣵࣼ var3 : (var2 = var2).rows()) {
                    if (var0.equals(var3.target())) {
                        return true;
                    }
                }
            }
        }

        return false;
    }

    public static void ㅤࣺ࣬ࣾ() {
        ㅤ࣭࣪ࣸ.ㅤ࣮࣭ࣺ();
        ㅤ࣯ࣴ࣪ = new HudBoard();
        ㅤࣱࣳࣥ.clear();
        ㅤࣥࣼࣷ = -1;
    }

    public static boolean visible(Minecraft var0) {
        return var0.player != null && !ㅤ࣯ࣴ࣪.ㅤࣲࣦࣻ.isEmpty() && ㅤ࣭ࣦࣼ.ㅤࣥࣼࣷ().ㅤࣦࣵࣥ(var0.player);
    }

    public static void render(GuiGraphics var0, int var1, int var2, float var3) {
        Minecraft var4;
        if (!(var4 = Minecraft.getInstance()).options.hideGui && !var4.options.renderDebug && !ㅤ࣭࣪ࣸ.ㅤࣺ࣬ࣾ() && visible(var4)) {
            boolean var5 = var4.screen instanceof MonitorHudScreen;
            Iterator var6 = ㅤ࣯ࣴ࣪.ㅤࣲࣦࣻ.iterator();

            while (var6.hasNext()) {
                HudBoard.Entry var7;
                if ((var7 = (HudBoard.Entry)var6.next()).card().ㅤࣦࣵࣥ() && (!var7.interactionOnly() || var5)) {
                    ㅤࣦࣵࣥ(var0, var7, var7.ㅤࣦࣵࣥ(var1), var7.ㅤࣺ࣬ࣾ(var2), false);
                }
            }

            var6 = ㅤ࣯ࣴ࣪.ㅤࣲࣦࣻ.iterator();

            while (var6.hasNext()) {
                HudBoard.Entry var10;
                if (!(var10 = (HudBoard.Entry)var6.next()).card().ㅤࣦࣵࣥ() && (!var10.interactionOnly() || var5)) {
                    if (HudPanels.isPanel(var10.card())) {
                        HudPanelClient var8 = ㅤࣦࣵࣥ(var10);
                        if (!ㅤࣦࣵࣥ(var4, var10) || var8 instanceof ㅤ࣮ࣼࣻ) {
                            ㅤࣦࣵࣥ(var0, var10, var10.ㅤࣦࣵࣥ(var1), var10.ㅤࣺ࣬ࣾ(var2), false);
                        } else if (!var5 && var8 != null && var8.ㅤࣦࣵࣥ()) {
                            var8.ㅤࣦࣵࣥ(var0, ㅤࣦࣵࣥ(var10, var1, var2, ㅤ࣮࣭ࣺ), -1, -1, var3, false, var10.card().params().ㅤࣺ࣬ࣾ());
                        }
                    } else {
                        ㅤࣦࣵࣥ(var0, var10, var10.ㅤࣦࣵࣥ(var1), var10.ㅤࣺ࣬ࣾ(var2), var10.card().id() == ㅤࣥࣼࣷ);
                    }
                }
            }
        }
    }

    static void ㅤࣦࣵࣥ(GuiGraphics var0, int var1, int var2, int var3, int var4, float var5) {
        Minecraft var6;
        if (visible(var6 = Minecraft.getInstance())) {
            Iterator var7 = ㅤ࣯ࣴ࣪.ㅤࣲࣦࣻ.iterator();

            while (var7.hasNext()) {
                HudBoard.Entry var8;
                HudPanelClient var9;
                if ((var9 = ㅤࣦࣵࣥ(var8 = (HudBoard.Entry)var7.next())) != null && !(var9 instanceof ㅤ࣮ࣼࣻ) && var9.ㅤࣦࣵࣥ() && ㅤࣦࣵࣥ(var6, var8)) {
                    var9.ㅤࣦࣵࣥ(var0, ㅤࣦࣵࣥ(var8, var1, var2, ㅤ࣮࣭ࣺ), var3, var4, var5, true, var8.card().params().ㅤࣺ࣬ࣾ());
                }
            }
        }
    }

    public static boolean ㅤࣦࣵࣥ(GuiGraphics var0, HudBoard.Entry var1, int var2, int var3, int var4, int var5) {
        HudPanelClient var6;
        if ((var6 = ㅤࣦࣵࣥ(var1)) != null && ㅤࣦࣵࣥ(Minecraft.getInstance(), var1) && var6.ㅤࣦࣵࣥ()) {
            ㅤ࣮࣭ࣺ.setPosition(var2, var3);
            ㅤ࣮࣭ࣺ.setWidth(var4);
            ㅤ࣮࣭ࣺ.setHeight(var5);
            return var6.ㅤࣦࣵࣥ(var0, ㅤ࣮࣭ࣺ);
        } else {
            return false;
        }
    }

    public static void ㅤࣦࣵࣥ(GuiGraphics var0, HudBoard.Entry var1, int var2, int var3, boolean var4) {
        ㅤࣺࣣࣻ.ㅤࣩࣸࣻ var8 = var1.card();
        PoseStack var5;
        (var5 = var0.pose()).pushPose();
        var5.translate(var2, var3, 0.0F);
        var5.scale(0.5F, 0.5F, 1.0F);
        var2 = var8.w() * 40;
        var3 = var8.h() * 40;
        ㅤ࣬ࣷࣾ var6 = HudPanels.isPanel(var8) ? ㅤࣦࣵࣥ(var8) : (var8.source().ㅤࣺ࣬ࣾ() ? null : (ㅤ࣬ࣷࣾ)ㅤࣱࣳࣥ.get(var8.id()));
        int var7 = !var8.ㅤࣦࣵࣥ() && !var8.ㅤࣺ࣬ࣾ() ? var8.params().ㅤࣺ࣬ࣾ() : 208;
        ㅤࣲࣦ࣫.ㅤࣦࣵࣥ(var0, var8, var6, 6, 6, var2 - 12, var3 - 12, var4, false, var7);
        var5.popPose();
    }

    @Nullable
    public static ㅤ࣬ࣷࣾ ㅤࣦࣵࣥ(String var0) {
        Object var1;
        ㅤ࣮ࣼࣻ var2;
        return (var1 = ㅤࣺ࣬ࣾ.get(var0)) instanceof ㅤ࣮ࣼࣻ ? (var2 = (ㅤ࣮ࣼࣻ)var1).ㅤࣺ࣬ࣾ() : null;
    }

    private static ㅤ࣬ࣷࣾ ㅤࣦࣵࣥ(ㅤࣺࣣࣻ.ㅤࣩࣸࣻ var0) {
        HudPanels.ㅤࣩࣸࣻ var1 = HudPanels.ㅤࣺ࣬ࣾ(var0.channel());
        Minecraft var2 = Minecraft.getInstance();
        ㅤ࣮ࣼࣻ var3;
        Object var4;
        return var1 != null && var2.player != null && var1.ㅤࣦࣵࣥ(var2.player) && (var4 = ㅤࣺ࣬ࣾ.get(var0.channel())) instanceof ㅤ࣮ࣼࣻ
            ? (var3 = (ㅤ࣮ࣼࣻ)var4).ㅤࣺ࣬ࣾ()
            : ㅤࣺ࣬ࣾ(var0);
    }

    private static ㅤ࣬ࣷࣾ ㅤࣺ࣬ࣾ(ㅤࣺࣣࣻ.ㅤࣩࣸࣻ var0) {
        HudPanels.ㅤࣩࣸࣻ var2 = HudPanels.ㅤࣺ࣬ࣾ(var0.channel());
        Minecraft var1 = Minecraft.getInstance();
        if (var2 == null) {
            return new ㅤ࣬ࣷࣾ.ㅤ࣮ࣤ࣪(ㅤࣦࣵࣥ, null);
        } else {
            return var1.player != null && var2.ㅤࣦࣵࣥ(var1.player)
                ? new ㅤ࣬ࣷࣾ.ㅤ࣮ࣤ࣪(ㅤࣩ࣯ࣴ.ㅤࣦࣵࣥ(var2.ㅤࣦࣵࣥ(), ㅤࣦࣵࣥ), null)
                : new ㅤ࣬ࣷࣾ.ㅤ࣮ࣤ࣪(
                    Component.translatable(
                            "gtocore.monitor.value.source_lost",
                            new Object[]{
                                Component.translatable("gtocore.monitor.value.source_lost.implant", new Object[]{var2.implant().get().getDescription()})
                            }
                        )
                        .withStyle(ChatFormatting.RED),
                    null
                );
        }
    }

    @Nullable
    static HudBoard.Entry ㅤࣦࣵࣥ(double var0, double var2, int var4, int var5) {
        for (int var6 = ㅤ࣯ࣴ࣪.ㅤࣲࣦࣻ.size() - 1; var6 >= 0; var6--) {
            HudBoard.Entry var7;
            if (!(var7 = ㅤ࣯ࣴ࣪.ㅤࣲࣦࣻ.get(var6)).card().ㅤࣦࣵࣥ() && ㅤࣺ࣬ࣾ(var7)) {
                int var8 = var7.ㅤࣦࣵࣥ(var4);
                int var9 = var7.ㅤࣺ࣬ࣾ(var5);
                if (var0 >= var8 && var2 >= var9 && var0 < var8 + var7.ㅤࣦࣵࣥ() && var2 < var9 + var7.ㅤࣺ࣬ࣾ()) {
                    return var7;
                }
            }
        }

        return null;
    }

    static boolean ㅤࣦࣵࣥ(HudBoard.Entry var0, double var1, double var3, int var5, int var6) {
        ㅤࣺࣣࣻ.ㅤࣩࣸࣻ var7 = var0.card();
        byte var8 = 40;
        float var10 = (float)(((var1 - var0.ㅤࣦࣵࣥ(var5)) / 0.5 - 6.0) / 2.0);
        float var9 = (float)(((var3 - var0.ㅤࣺ࣬ࣾ(var6)) / 0.5 - 6.0) / 2.0);
        int var2 = (var7.w() * var8 - 12) / 2;
        int var11 = (var7.h() * var8 - 12) / 2;
        return ㅤࣹ࣯ࣼ.ㅤࣦࣵࣥ(var7, (ㅤ࣬ࣷࣾ)ㅤࣱࣳࣥ.get(var7.id()), var2, var11, var10, var9);
    }

    static int ㅤࣺ࣬ࣾ(HudBoard.Entry var0, double var1, double var3, int var5, int var6) {
        ㅤࣺࣣࣻ.ㅤࣩࣸࣻ var7;
        if (HudPanels.isPanel(var7 = var0.card())) {
            return -1;
        }

        byte var8 = 40;
        float var10 = (float)(((var1 - var0.ㅤࣦࣵࣥ(var5)) / 0.5 - 6.0) / 2.0);
        float var9 = (float)(((var3 - var0.ㅤࣺ࣬ࣾ(var6)) / 0.5 - 6.0) / 2.0);
        int var2 = (var7.w() * var8 - 12) / 2;
        int var11 = (var7.h() * var8 - 12) / 2;
        return ㅤࣹ࣯ࣼ.ㅤࣦࣵࣥ((ㅤ࣬ࣷࣾ)ㅤࣱࣳࣥ.get(var7.id()), var2, var11, var10, var9);
    }

    static boolean ㅤࣦࣵࣥ(HudBoard.Entry var0, int var1) {
        Object var2;
        if (var1 >= 0 && (var2 = (ㅤ࣬ࣷࣾ.ㅤ࣯࣬ࣾ)ㅤࣱࣳࣥ.get(var0.card().id())) instanceof ㅤ࣬ࣷࣾ.ㅤ࣯࣬ࣾ) {
            var2 = var2;
            if (var1 < var2.rows().size() && var2.rows().get(var1).target() != null && ImplantClient.ㅤࣦࣵࣥ(var2.rows().get(var1).target())) {
                return true;
            }
        }

        return false;
    }

    static void ㅤࣺ࣬ࣾ(HudBoard.Entry var0, int var1) {
        ㅤࣱࣶࣽ.ㅤࣦࣵࣥ((ㅤ࣬ࣷࣾ)ㅤࣱࣳࣥ.get(var0.card().id()), var1, true);
    }

    static void ㅤࣦࣵࣥ(GuiGraphics var0, HudBoard.Entry var1, int var2, int var3, int var4) {
        ㅤࣺࣣࣻ.ㅤࣩࣸࣻ var5 = var1.card();
        PoseStack var6;
        (var6 = var0.pose()).pushPose();
        var6.translate(var1.ㅤࣦࣵࣥ(var3), var1.ㅤࣺ࣬ࣾ(var4), 0.0F);
        var6.scale(0.5F, 0.5F, 1.0F);
        int var7 = var5.w() * 40;
        var3 = var5.h() * 40;
        ㅤࣲࣦ࣫.ㅤࣦࣵࣥ(var0, var5, (ㅤ࣬ࣷࣾ)ㅤࣱࣳࣥ.get(var5.id()), var2, 6, 6, var7 - 12, var3 - 12);
        var6.popPose();
    }

    static boolean ㅤ࣮࣭ࣺ(HudBoard.Entry var0) {
        ㅤࣰࣤࣻ.ㅤࣩࣸࣻ var1;
        return HudPanels.isPanel(var0.card()) ? ㅤࣺ࣬ࣾ(var0) : (var1 = ㅤࣩࣼࣨ.ㅤࣦࣵࣥ(var0.card())) != null && var1.kind().ㅤࣦࣵࣥ();
    }

    static boolean ㅤࣦࣨࣻ(HudBoard.Entry var0) {
        ㅤࣰࣤࣻ.ㅤࣩࣸࣻ var1;
        return (var1 = ㅤࣩࣼࣨ.ㅤࣦࣵࣥ(var0.card())) != null && var1.kind().ㅤࣺ࣬ࣾ();
    }

    static void ㅤࣦࣵࣥ(HudBoard.Entry var0, double var1, double var3, int var5, int var6, boolean var7) {
        ㅤࣺࣣࣻ.ㅤࣩࣸࣻ var8 = var0.card();
        byte var9 = 40;
        double var10 = (var1 - var0.ㅤࣦࣵࣥ(var5)) / 0.5;
        double var12 = (var3 - var0.ㅤࣺ࣬ࣾ(var6)) / 0.5;
        float var14 = ㅤࣱࣶࣶ.ㅤࣦࣵࣥ(var10, 6, var8.w() * var9 - 6);
        float var15 = ㅤࣱࣶࣶ.ㅤࣦࣵࣥ(var12, 6, var8.h() * var9 - 6);
        MonitorHud.ㅤ࣯ࣴ࣪.send(ㅤ࣯ࣴ࣪.ㅤࣹࣳࣷ, var8.id(), var14, var15, var7);
    }

    static void ㅤࣺ࣬ࣾ(int var0) {
        ㅤࣥࣼࣷ = var0;
    }
}
