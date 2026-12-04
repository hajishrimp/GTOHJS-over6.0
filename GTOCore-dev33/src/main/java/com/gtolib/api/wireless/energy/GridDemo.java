package com.gtolib.api.wireless.energy;

import com.gtolib.ㅤࣤࣳࣾ;
import com.gtolib.ㅤࣩࣾࣴ;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import it.unimi.dsi.fastutil.objects.ObjectListIterator;
import it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet;
import net.minecraft.core.BlockPos;
import net.minecraft.core.GlobalPos;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

public final class GridDemo {
    static final int ㅤࣦࣵࣥ = 29000000;
    static final int ㅤࣺ࣬ࣾ = -2000;
    static final int ㅤ࣮࣭ࣺ = 29000000;
    static final long ㅤࣦࣨࣻ = 1125899906842624L;
    private static final Reference2ObjectOpenHashMap<EnergyAccount, GridDemo.ㅤࣩࣶࣤ> ㅤ࣯ࣴ࣪ = new Reference2ObjectOpenHashMap();

    private GridDemo() {
    }

    @Nullable
    public static GridDemo.ㅤࣩࣸࣻ start(ServerPlayer var0, GridDemo.Scenario var1) {
        WirelessGrid var2;
        if ((var2 = WirelessGrid.ㅤࣺ࣬ࣾ()) != null && var2.ㅤ࣮࣭ࣺ) {
            EnergyAccount var3;
            if ((var3 = WirelessGrid.accountOf(var0.getUUID())).isNone()) {
                return null;
            }

            ㅤࣦࣵࣥ(var2, var3);
            int var4 = 0;
            if (var1 != GridDemo.Scenario.EMPTY) {
                GridDemo.ㅤࣩࣶࣤ var6 = ㅤࣦࣵࣥ(var3);
                ㅤࣩࣾࣴ var5 = new ㅤࣩࣾࣴ(var2, var3, var0);
                ㅤࣤࣳࣾ.ㅤࣦࣵࣥ(var1, var5);
                var5.ㅤࣦࣵࣥ(var6.ㅤࣦࣵࣥ);
                ㅤ࣯ࣴ࣪.put(var3, var6);
                var4 = var6.ㅤࣦࣵࣥ.size();
            }

            return new GridDemo.ㅤࣩࣸࣻ(var3.ㅤࣲࣶࣥ.size(), var3.ㅤ࣮ࣽࣨ.size() >> 1, var4);
        } else {
            return null;
        }
    }

    @Nullable
    public static GridDemo.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(ServerPlayer var0) {
        return start(var0, GridDemo.Scenario.EMPTY);
    }

    static void ㅤࣦࣵࣥ() {
        ㅤ࣯ࣴ࣪.clear();
    }

    public static GlobalPos ㅤࣦࣵࣥ(ResourceKey<Level> var0, int var1) {
        return GlobalPos.of(var0, new BlockPos(var1 + 29000000, -2000, 29000000));
    }

    static boolean ㅤࣦࣵࣥ(GlobalPos var0) {
        return var0.pos().getY() == -2000 && var0.pos().getX() >= 29000000 && var0.pos().getZ() == 29000000;
    }

    private static GridDemo.ㅤࣩࣶࣤ ㅤࣦࣵࣥ(EnergyAccount var0) {
        GridDemo.ㅤࣩࣶࣤ var1 = new GridDemo.ㅤࣩࣶࣤ();
        ObjectListIterator var2 = var0.ㅤࣲࣶࣥ.iterator();

        while (var2.hasNext()) {
            GridNode var3 = (GridNode)var2.next();
            var1.ㅤࣺ࣬ࣾ.put(var3.ㅤࣱࣳࣥ, var3.ㅤ࣮ࣽࣨ());
        }

        var1.ㅤ࣮࣭ࣺ = var0.ㅤࣱࣳࣥ;
        var1.ㅤࣦࣨࣻ = var0.ㅤࣥࣼࣷ;
        return var1;
    }

    private static void ㅤࣦࣵࣥ(WirelessGrid var0, EnergyAccount var1) {
        GridDemo.ㅤࣩࣶࣤ var2;
        if ((var2 = (GridDemo.ㅤࣩࣶࣤ)ㅤ࣯ࣴ࣪.remove(var1)) != null) {
            ObjectListIterator var3 = var2.ㅤࣦࣵࣥ.iterator();

            while (var3.hasNext()) {
                ((EnergyPort)var3.next()).release();
            }
        }

        boolean var5 = ㅤࣺ࣬ࣾ(var0, var1);
        if (var2 != null || var5) {
            if (var2 != null) {
                ㅤࣦࣵࣥ(var1, var2);
            } else {
                ㅤࣺ࣬ࣾ(var1);
            }

            var1.ㅤࣲࣦࣻ();
            ㅤ࣮࣭ࣺ(var1);
        }
    }

    private static boolean ㅤࣺ࣬ࣾ(WirelessGrid var0, EnergyAccount var1) {
        ObjectArrayList var2 = new ObjectArrayList();
        ObjectIterator var3 = var1.ㅤ࣭ࣤࣳ.keySet().iterator();

        while (var3.hasNext()) {
            GlobalPos var4;
            if (ㅤࣦࣵࣥ(var4 = (GlobalPos)var3.next())) {
                var2.add(var4);
            }
        }

        var3 = var1.ㅤࣰࣥࣳ.keySet().iterator();

        while (var3.hasNext()) {
            GlobalPos var7;
            if (ㅤࣦࣵࣥ(var7 = (GlobalPos)var3.next())) {
                var2.add(var7);
            }
        }

        ObjectListIterator var6 = var2.iterator();

        while (var6.hasNext()) {
            GlobalPos var8 = (GlobalPos)var6.next();
            var0.ㅤࣦࣵࣥ(var8);
        }

        return !var2.isEmpty();
    }

    private static void ㅤࣦࣵࣥ(EnergyAccount var0, GridDemo.ㅤࣩࣶࣤ var1) {
        ObjectListIterator var2 = var0.ㅤࣲࣶࣥ.iterator();

        while (var2.hasNext()) {
            GridNode var3 = (GridNode)var2.next();
            long[] var4;
            if ((var4 = (long[])var1.ㅤࣺ࣬ࣾ.get(var3.ㅤࣱࣳࣥ)) == null) {
                var3.ㅤࣹ࣪ࣵ();
            } else {
                var3.ㅤࣦࣵࣥ(var4);
            }
        }

        var0.ㅤࣱࣳࣥ = var1.ㅤ࣮࣭ࣺ;
        var0.ㅤࣥࣼࣷ = var1.ㅤࣦࣨࣻ;
    }

    private static void ㅤࣺ࣬ࣾ(EnergyAccount var0) {
        ReferenceOpenHashSet var1 = new ReferenceOpenHashSet();
        ObjectIterator var2 = var0.ㅤ࣭ࣤࣳ.values().iterator();

        while (var2.hasNext()) {
            Provider.ㅤ࣯ࣩࣥ var3 = (Provider.ㅤ࣯ࣩࣥ)var2.next();
            var1.add(GridBody.of(var3.pos().dimension()));
        }

        ObjectListIterator var4 = var0.ㅤࣲࣶࣥ.iterator();

        while (var4.hasNext()) {
            GridNode var5 = (GridNode)var4.next();
            if (!var1.contains(var5.ㅤࣱࣳࣥ)) {
                var5.ㅤࣹ࣪ࣵ();
            }
        }
    }

    private static void ㅤ࣮࣭ࣺ(EnergyAccount var0) {
        ObjectListIterator var2 = var0.ㅤࣲࣶࣥ.iterator();

        while (var2.hasNext()) {
            ((GridNode)var2.next()).ㅤࣩࣴࣻ();
        }
    }

    public enum Scenario {
        SOLAR("solar"),
        REALMS("realms"),
        SATURATED("saturated"),
        LARGE("large"),
        EMPTY("empty");

        private final String id;

        Scenario(String var3) {
            this.id = var3;
        }

        public String ㅤࣦࣵࣥ() {
            return this.id;
        }

        @Nullable
        public static GridDemo.Scenario ㅤࣦࣵࣥ(String var0) {
            GridDemo.Scenario[] var1;
            int var2 = (var1 = values()).length;

            for (int var3 = 0; var3 < var2; var3++) {
                GridDemo.Scenario var4;
                if ((var4 = var1[var3]).id.equals(var0)) {
                    return var4;
                }
            }

            return null;
        }
    }

    static final class ㅤࣩࣶࣤ {
        final ObjectArrayList<EnergyPort> ㅤࣦࣵࣥ = new ObjectArrayList();
        final Reference2ObjectOpenHashMap<ResourceKey<Level>, long[]> ㅤࣺ࣬ࣾ = new Reference2ObjectOpenHashMap();
        long ㅤ࣮࣭ࣺ;
        long ㅤࣦࣨࣻ;
    }

    public record ㅤࣩࣸࣻ(int nodes, int lines, int ports) {
        public ㅤࣩࣸࣻ(int nodes, int lines, int ports) {
            this.nodes = nodes;
            this.lines = lines;
            this.ports = ports;
        }
    }
}
