package com.gtolib.monitor;

import com.gtolib.GTOCore;
import com.gtolib.ㅤࣰࣤࣻ;
import com.gtolib.ㅤࣩࣤ࣪;
import com.gtolib.ㅤ࣭ࣦࣼ;
import com.gtolib.ㅤࣰࣻ࣪;
import com.gtolib.ㅤࣺࣣࣻ;
import com.gtolib.ㅤࣩࣼࣨ;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import java.util.function.Supplier;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.Nullable;

public final class HudPanels {
    public static final ResourceLocation ㅤࣦࣵࣥ = GTOCore.id("hud_panel");
    private static final Map<String, HudPanels.ㅤࣩࣸࣻ> ㅤࣺ࣬ࣾ = new LinkedHashMap<>();
    private static final Set<String> ㅤ࣮࣭ࣺ = new HashSet<>();
    private static final Map<String, List<HudBoard.Entry>> ㅤࣦࣨࣻ = new LinkedHashMap<>();
    private static List<String> ㅤ࣯ࣴ࣪ = List.of();

    private HudPanels() {
    }

    public static HudPanels.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(HudPanels.ㅤࣩࣸࣻ var0) {
        ㅤࣺ࣬ࣾ.put(var0.id(), var0);
        ArrayList var1 = new ArrayList();

        for (HudPanels.ㅤࣩࣸࣻ var3 : ㅤࣺ࣬ࣾ.values()) {
            if (!var1.contains(var3.groupKey())) {
                var1.add(var3.groupKey());
            }
        }

        ㅤ࣯ࣴ࣪ = List.copyOf(var1);
        ㅤࣺࣣࣻ.ㅤࣩࣸࣻ var4 = new ㅤࣺࣣࣻ.ㅤࣩࣸࣻ(
            -1, ㅤࣰࣻ࣪.ㅤࣲ࣯ࣣ.id(), ㅤࣺࣣࣻ.ㅤࣩࣶࣤ.ㅤࣦࣵࣥ(ㅤࣦࣵࣥ), var0.id(), var0.x(), var0.y(), var0.defaultWidth(), var0.defaultHeight(), ㅤࣺࣣࣻ.ㅤ࣯ࣩࣥ.ㅤࣦࣵࣥ
        );
        ㅤࣦࣨࣻ.computeIfAbsent(var0.groupKey(), var0x -> new ArrayList<>()).add(new HudBoard.Entry(var4, var0.anchor()));
        return var0;
    }

    public static HudPanels.ㅤࣩࣸࣻ ㅤࣺ࣬ࣾ(HudPanels.ㅤࣩࣸࣻ var0) {
        ㅤࣺ࣬ࣾ.put(var0.id(), var0);
        ㅤ࣮࣭ࣺ.add(var0.id());
        return var0;
    }

    public static boolean ㅤࣦࣵࣥ(String var0) {
        return ㅤ࣮࣭ࣺ.contains(var0);
    }

    public static void ㅤࣦࣵࣥ(List<ㅤࣩࣤ࣪.ㅤ࣯ࣩࣥ> var0, Player var1) {
        for (HudPanels.ㅤࣩࣸࣻ var3 : ㅤࣺ࣬ࣾ.values()) {
            if (ㅤ࣮࣭ࣺ.contains(var3.id()) && var3.ㅤࣦࣵࣥ(var1)) {
                var0.add(new ㅤࣩࣤ࣪.ㅤ࣯ࣩࣥ(ㅤࣺࣣࣻ.ㅤࣩࣶࣤ.ㅤࣦࣵࣥ(ㅤࣦࣵࣥ), var3.id(), ㅤࣰࣻ࣪.ㅤࣲ࣯ࣣ.id(), var3.ㅤࣦࣵࣥ()));
            }
        }
    }

    public static void ㅤࣦࣵࣥ(String var0, List<HudBoard.Entry> var1) {
        ㅤࣦࣨࣻ.put(var0, new ArrayList<>(var1));
    }

    @Nullable
    public static HudPanels.ㅤࣩࣸࣻ ㅤࣺ࣬ࣾ(String var0) {
        return ㅤࣺ࣬ࣾ.get(var0);
    }

    public static boolean isPanel(ㅤࣺࣣࣻ.ㅤࣩࣸࣻ var0) {
        return ㅤࣦࣵࣥ.equals(var0.source().builtin());
    }

    public static List<String> ㅤࣦࣵࣥ() {
        return ㅤ࣯ࣴ࣪;
    }

    public static void ㅤࣺ࣬ࣾ(List<ㅤࣩࣤ࣪.ㅤࣩࣸࣻ> var0, Player var1) {
        for (String var3 : ㅤࣦࣵࣥ()) {
            ArrayList var4 = new ArrayList();
            Iterator var5 = ㅤࣺ࣬ࣾ.values().iterator();

            while (var5.hasNext()) {
                HudPanels.ㅤࣩࣸࣻ var6;
                if ((var6 = (HudPanels.ㅤࣩࣸࣻ)var5.next()).groupKey().equals(var3) && !ㅤ࣮࣭ࣺ.contains(var6.id()) && var6.ㅤࣦࣵࣥ(var1)) {
                    var4.add(new ㅤࣩࣤ࣪.ㅤ࣯ࣩࣥ(ㅤࣺࣣࣻ.ㅤࣩࣶࣤ.ㅤࣦࣵࣥ(ㅤࣦࣵࣥ), var6.id(), ㅤࣰࣻ࣪.ㅤࣲ࣯ࣣ.id(), var6.ㅤࣦࣵࣥ()));
                }
            }

            if (!var4.isEmpty()) {
                var0.add(new ㅤࣩࣤ࣪.ㅤࣩࣸࣻ(Component.translatable(var3), new ItemStack(ㅤ࣭ࣦࣼ.ㅤࣥࣼࣷ().ㅤ࣯ࣴ࣪()), true, var4));
            }
        }
    }

    public static Collection<HudPanels.ㅤࣩࣸࣻ> ㅤࣺ࣬ࣾ() {
        return ㅤࣺ࣬ࣾ.values();
    }

    static List<String> ㅤࣦࣵࣥ(ServerPlayer var0) {
        ㅤࣰࣤࣻ.ㅤ࣯ࣩࣥ var1 = ㅤࣰࣤࣻ.ㅤ࣯ࣩࣥ.ㅤࣦࣵࣥ(var0);
        ArrayList var2 = new ArrayList();

        for (Entry var4 : ㅤࣦࣨࣻ.entrySet()) {
            if (ㅤࣦࣵࣥ(var0, var1, (List<HudBoard.Entry>)var4.getValue())) {
                var2.add((String)var4.getKey());
            }
        }

        return var2;
    }

    private static boolean ㅤࣦࣵࣥ(ServerPlayer var0, ㅤࣰࣤࣻ.ㅤ࣯ࣩࣥ var1, List<HudBoard.Entry> var2) {
        Iterator var5 = var2.iterator();

        while (var5.hasNext()) {
            ㅤࣺࣣࣻ.ㅤࣩࣸࣻ var3;
            if (isPanel(var3 = ((HudBoard.Entry)var5.next()).card())) {
                HudPanels.ㅤࣩࣸࣻ var7;
                if ((var7 = ㅤࣺ࣬ࣾ.get(var3.channel())) == null || !var7.ㅤࣦࣵࣥ(var0)) {
                    return false;
                }
            } else {
                ㅤࣰࣤࣻ var4;
                ㅤࣰࣤࣻ.ㅤࣩࣸࣻ var6;
                if ((var6 = (var4 = var3.source().builtin() == null ? null : ㅤࣩࣼࣨ.ㅤࣦࣵࣥ(var3.source().builtin())) == null ? null : var4.ㅤࣦࣵࣥ(var3.channel()))
                        == null
                    || !var4.ㅤࣦࣵࣥ(var1, var6)) {
                    return false;
                }
            }
        }

        return true;
    }

    static boolean ㅤࣦࣵࣥ(ServerPlayer var0, HudBoard var1) {
        boolean var2 = false;
        ㅤࣰࣤࣻ.ㅤ࣯ࣩࣥ var3 = ㅤࣰࣤࣻ.ㅤ࣯ࣩࣥ.ㅤࣦࣵࣥ(var0);

        for (Entry var5 : ㅤࣦࣨࣻ.entrySet()) {
            if (!var1.ㅤ࣭ࣤࣳ.contains(var5.getKey()) && ㅤࣦࣵࣥ(var0, var3, (List<HudBoard.Entry>)var5.getValue())) {
                var1.ㅤ࣭ࣤࣳ.add((String)var5.getKey());
                var2 = true;

                for (HudBoard.Entry var6 : (List)var5.getValue()) {
                    if (var1.ㅤࣲࣦࣻ.size() >= 32) {
                        break;
                    }

                    ㅤࣺࣣࣻ.ㅤࣩࣸࣻ var7 = var6.card();
                    if (!var1.ㅤࣦࣵࣥ(var7.source(), var7.channel())) {
                        var1.ㅤࣲࣦࣻ
                            .add(
                                new HudBoard.Entry(
                                    new ㅤࣺࣣࣻ.ㅤࣩࣸࣻ(
                                        var1.ㅤࣦࣵࣥ(), var7.kind(), var7.source(), var7.channel(), var7.x(), var7.y(), var7.w(), var7.h(), var7.params()
                                    ),
                                    var6.anchor()
                                )
                            );
                    }
                }
            }
        }

        return var2;
    }

    public record ㅤࣩࣸࣻ(String id, String nameKey, String groupKey, int defaultWidth, int defaultHeight, int minWidth, int minHeight, int anchor, int x, int y, Supplier<? extends Item> implant) {
        public ㅤࣩࣸࣻ(String id, String nameKey, String groupKey, int defaultWidth, int defaultHeight, int minWidth, int minHeight, int anchor, int x, int y, Supplier<? extends Item> implant) {
            this.id = id;
            this.nameKey = nameKey;
            this.groupKey = groupKey;
            this.defaultWidth = defaultWidth;
            this.defaultHeight = defaultHeight;
            this.minWidth = minWidth;
            this.minHeight = minHeight;
            this.anchor = anchor;
            this.x = x;
            this.y = y;
            this.implant = implant;
        }

        public Component ㅤࣦࣵࣥ() {
            return Component.translatable(this.nameKey);
        }

        public boolean ㅤࣦࣵࣥ(Player var1) {
            return ㅤ࣭ࣦࣼ.ㅤࣥࣼࣷ().ㅤࣦࣵࣥ(var1, this.implant.get());
        }
    }
}
