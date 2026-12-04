package com.gtolib;

import com.gtolib.monitor.HudPanels;
import com.suried.gtoutils.schedule.Poll;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import it.unimi.dsi.fastutil.objects.ObjectOpenHashSet;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import org.jetbrains.annotations.Nullable;

public final class ㅤࣰࣶࣩ {
    static final int ㅤࣦࣵࣥ = 100;
    private static final int ㅤࣺ࣬ࣾ = 20;
    private static final String ㅤ࣮࣭ࣺ = "|";
    private static final Component ㅤࣦࣨࣻ = Component.keybind("key.gtocore.hud_layout").withStyle(ChatFormatting.AQUA);

    private ㅤࣰࣶࣩ() {
    }

    public static List<ㅤࣰࣶࣩ.ㅤࣩࣸࣻ> ㅤࣦࣵࣥ(ServerPlayer var0) {
        Poll.every(20);
        ArrayList var1 = new ArrayList();
        ㅤࣰࣤࣻ.ㅤ࣯ࣩࣥ var2 = ㅤࣰࣤࣻ.ㅤ࣯ࣩࣥ.ㅤࣦࣵࣥ(var0);
        var1.add(new ㅤࣰࣶࣩ.ㅤࣩࣸࣻ(ㅤࣩࣤ࣪.ㅤࣺ࣬ࣾ, ㅤࣰࣻ࣪.ㅤࣲࣦࣻ.ㅤ࣮࣭ࣺ()));
        var1.add(new ㅤࣰࣶࣩ.ㅤࣩࣸࣻ(ㅤࣩࣤ࣪.ㅤࣺ࣬ࣾ, ㅤࣰࣻ࣪.ㅤ࣭ࣤࣳ.ㅤ࣮࣭ࣺ()));
        Iterator var3 = ㅤࣩࣼࣨ.ㅤࣦࣵࣥ().iterator();

        while (var3.hasNext()) {
            ㅤࣰࣤࣻ var4;
            for (ㅤࣰࣤࣻ.ㅤࣩࣸࣻ var6 : (var4 = (ㅤࣰࣤࣻ)var3.next()).ㅤ࣯ࣴ࣪()) {
                if (var4.ㅤࣦࣵࣥ(var2, var6)) {
                    var1.add(new ㅤࣰࣶࣩ.ㅤࣩࣸࣻ(var4.ㅤࣦࣵࣥ(), var6.id()));
                }
            }
        }

        var3 = HudPanels.ㅤࣺ࣬ࣾ().iterator();

        while (var3.hasNext()) {
            HudPanels.ㅤࣩࣸࣻ var8;
            if ((var8 = (HudPanels.ㅤࣩࣸࣻ)var3.next()).ㅤࣦࣵࣥ(var0)) {
                var1.add(new ㅤࣰࣶࣩ.ㅤࣩࣸࣻ(HudPanels.ㅤࣦࣵࣥ, var8.id()));
            }
        }

        return var1;
    }

    public static boolean ㅤࣦࣵࣥ(ServerPlayer var0, ㅤࣩࣾࣷ var1) {
        return var0.server.getTickCount() - var1.ㅤ࣭ࣤࣳ >= 100L;
    }

    public static void ㅤࣦࣵࣥ(ServerPlayer var0, ㅤࣩࣾࣷ var1, List<ㅤࣰࣶࣩ.ㅤࣩࣸࣻ> var2) {
        ArrayList var3 = new ArrayList(var2.size());

        for (ㅤࣰࣶࣩ.ㅤࣩࣸࣻ var5 : var2) {
            var3.add(var5.ㅤࣦࣵࣥ());
        }

        ObjectOpenHashSet var16 = var1.ㅤࣲࣦࣻ == null ? new ObjectOpenHashSet() : new ObjectOpenHashSet(var1.ㅤࣲࣦࣻ);
        ObjectOpenHashSet var17 = new ObjectOpenHashSet(var3);
        ArrayList var6 = new ArrayList();
        ArrayList var7 = new ArrayList();
        ArrayList var8 = new ArrayList();

        for (ㅤࣰࣶࣩ.ㅤࣩࣸࣻ var9 : var2) {
            Component var10;
            if (!var16.contains(var9.ㅤࣦࣵࣥ()) && (var10 = ㅤ࣮࣭ࣺ(var9.ㅤࣦࣵࣥ())) != null) {
                (var1.ㅤࣦࣵࣥ.ㅤࣦࣵࣥ(ㅤࣺࣣࣻ.ㅤࣩࣶࣤ.ㅤࣦࣵࣥ(var9.source()), var9.channel()) ? var7 : var6).add(var10);
            }
        }

        ObjectIterator var12 = var16.iterator();

        while (var12.hasNext()) {
            String var18 = (String)var12.next();
            if (!var17.contains(var18)) {
                if (ㅤࣺ࣬ࣾ(var18)) {
                    var3.add(var18);
                } else {
                    Component var22;
                    if ((var22 = ㅤ࣮࣭ࣺ(var18)) != null) {
                        var8.add(var22);
                    }
                }
            }
        }

        var1.ㅤࣲࣦࣻ = var3;

        for (Component var19 : var6) {
            var0.sendSystemMessage(Component.translatable("gtocore.monitor.hud.offer.gained", new Object[]{ㅤࣦࣵࣥ(var19), ㅤࣦࣨࣻ}));
        }

        for (Component var20 : var7) {
            var0.sendSystemMessage(Component.translatable("gtocore.monitor.hud.offer.shown", new Object[]{ㅤࣦࣵࣥ(var20)}));
        }

        for (Component var21 : var8) {
            var0.sendSystemMessage(Component.translatable("gtocore.monitor.hud.offer.lost", new Object[]{ㅤࣦࣵࣥ(var21)}).withStyle(ChatFormatting.GRAY));
        }
    }

    @Nullable
    private static ResourceLocation ㅤࣦࣵࣥ(String var0) {
        int var1;
        return (var1 = var0.lastIndexOf("|")) <= 0 ? null : ResourceLocation.tryParse(var0.substring(0, var1));
    }

    private static boolean ㅤࣺ࣬ࣾ(String var0) {
        ResourceLocation var1;
        ㅤࣰࣤࣻ var2;
        return (var2 = (var1 = ㅤࣦࣵࣥ(var0)) == null ? null : ㅤࣩࣼࣨ.ㅤࣦࣵࣥ(var1)) != null && var2.ㅤࣱࣳࣥ();
    }

    @Nullable
    private static Component ㅤ࣮࣭ࣺ(String var0) {
        ResourceLocation var1;
        if ((var1 = ㅤࣦࣵࣥ(var0)) == null) {
            return null;
        }

        var0 = var0.substring(var0.lastIndexOf("|") + 1);
        if (HudPanels.ㅤࣦࣵࣥ.equals(var1)) {
            HudPanels.ㅤࣩࣸࣻ var5;
            return (var5 = HudPanels.ㅤࣺ࣬ࣾ(var0)) == null ? null : var5.ㅤࣦࣵࣥ();
        }

        if (ㅤࣩࣤ࣪.ㅤࣺ࣬ࣾ.equals(var1)) {
            return ㅤࣰࣻ࣪.ㅤ࣭ࣤࣳ.ㅤ࣮࣭ࣺ().equals(var0) ? ㅤࣰࣻ࣪.ㅤ࣭ࣤࣳ.ㅤࣦࣨࣻ() : ㅤࣰࣻ࣪.ㅤࣲࣦࣻ.ㅤࣦࣨࣻ();
        }

        ㅤࣰࣤࣻ.ㅤࣩࣸࣻ var3;
        ㅤࣰࣤࣻ var4;
        return (var3 = (var4 = ㅤࣩࣼࣨ.ㅤࣦࣵࣥ(var1)) == null ? null : var4.ㅤࣦࣵࣥ(var0)) == null ? null : var3.ㅤࣦࣵࣥ();
    }

    private static Component ㅤࣦࣵࣥ(Component var0) {
        return var0.copy().withStyle(ChatFormatting.YELLOW);
    }

    record ㅤࣩࣸࣻ(ResourceLocation source, String channel) {
        ㅤࣩࣸࣻ(ResourceLocation source, String channel) {
            this.source = source;
            this.channel = channel;
        }

        String ㅤࣦࣵࣥ() {
            return this.source + "|" + this.channel;
        }
    }
}
