package com.gtolib.api.wireless.energy;

import com.gtolib.GTOCore;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import it.unimi.dsi.fastutil.objects.ObjectListIterator;
import java.util.UUID;
import org.jetbrains.annotations.Nullable;

public final class TeamMerge {
    private TeamMerge() {
    }

    public static void onTeamJoined(UUID var0, UUID var1, UUID var2) {
        WirelessGrid var3;
        if ((var3 = WirelessGrid.ㅤࣺ࣬ࣾ()) != null && var3.ㅤ࣮࣭ࣺ) {
            EnergyAccount var5 = (EnergyAccount)var3.ㅤࣦࣨࣻ.get(var1);
            EnergyAccount var4 = var3.ㅤࣦࣨࣻ(var2);
            if (var5 != null) {
                ㅤࣦࣵࣥ(var3, var5, var4);
                GTOCore.LOGGER
                    .info(
                        "[\u65e0\u7ebf\u7535\u7f51] \u73a9\u5bb6 {} \u52a0\u5165\u961f\u4f0d {}\uff0c\u4e2a\u4eba\u7535\u7f51\u5e76\u5165\u961f\u4f0d\u7535\u7f51",
                        var0,
                        var2
                    );
            }

            var4.ㅤ࣭ࣤࣳ();
        }
    }

    public static void onTeamLeft(UUID var0, UUID var1, UUID var2, boolean var3) {
        WirelessGrid var4;
        if ((var4 = WirelessGrid.ㅤࣺ࣬ࣾ()) != null && var4.ㅤ࣮࣭ࣺ) {
            EnergyAccount var5 = (EnergyAccount)var4.ㅤࣦࣨࣻ.get(var1);
            EnergyAccount var6 = var4.ㅤࣦࣨࣻ(var2);
            if (var5 != null) {
                if (var3) {
                    ㅤࣦࣵࣥ(var4, var5, var6);
                    GTOCore.LOGGER
                        .info("[\u65e0\u7ebf\u7535\u7f51] \u961f\u4f0d {} \u89e3\u6563\uff0c\u4f59\u989d\u8f6c\u5165\u539f\u961f\u957f {}", var1, var0);
                } else {
                    ㅤࣦࣵࣥ(var4, var0, var5, var6);
                    var5.ㅤ࣭ࣤࣳ();
                }
            }

            var6.ㅤ࣭ࣤࣳ();
        }
    }

    public static void onTeamChanged(@Nullable UUID var0, UUID var1) {
        WirelessGrid var2;
        if ((var2 = WirelessGrid.ㅤࣺ࣬ࣾ()) != null && var2.ㅤ࣮࣭ࣺ) {
            EnergyAccount var3;
            if (var0 != null && (var3 = (EnergyAccount)var2.ㅤࣦࣨࣻ.get(var0)) != null) {
                var3.ㅤ࣭ࣤࣳ();
            }

            EnergyAccount var4;
            if ((var4 = (EnergyAccount)var2.ㅤࣦࣨࣻ.get(var1)) != null) {
                var4.ㅤ࣭ࣤࣳ();
            }
        }
    }

    private static void ㅤࣦࣵࣥ(WirelessGrid var0, UUID var1, EnergyAccount var2, EnergyAccount var3) {
        if (var2 != var3) {
            ObjectArrayList var4 = new ObjectArrayList();
            ObjectIterator var5 = var2.ㅤ࣭ࣤࣳ.values().iterator();

            while (var5.hasNext()) {
                Provider.ㅤ࣯ࣩࣥ var6;
                if ((var6 = (Provider.ㅤ࣯ࣩࣥ)var5.next()).owner().equals(var1)) {
                    var4.add(var6);
                }
            }

            var5 = var2.ㅤࣰࣥࣳ.values().iterator();

            while (var5.hasNext()) {
                Provider.ㅤࣩࣸࣻ var9;
                if ((var9 = (Provider.ㅤࣩࣸࣻ)var5.next()).owner().equals(var1)) {
                    var4.add(var9);
                }
            }

            ObjectListIterator var8 = var4.iterator();

            while (var8.hasNext()) {
                Provider var10 = (Provider)var8.next();
                var0.ㅤࣦࣵࣥ(var10.pos());
                var0.ㅤࣦࣵࣥ(var3, var10);
            }

            if (!var4.isEmpty()) {
                var2.ㅤࣲ࣯ࣣ();
                var3.ㅤࣲ࣯ࣣ();
            }
        }
    }

    private static void ㅤࣦࣵࣥ(WirelessGrid var0, EnergyAccount var1, EnergyAccount var2) {
        if (var1 != var2) {
            var2.ㅤࣦࣵࣥ(var1.ㅤࣱࣳࣥ, var1.ㅤࣥࣼࣷ);
            var1.ㅤࣱࣳࣥ = 0L;
            var1.ㅤࣥࣼࣷ = 0L;
            ObjectListIterator var3 = var1.ㅤࣲࣶࣥ.iterator();

            while (var3.hasNext()) {
                GridNode var4;
                if (!(var4 = (GridNode)var3.next()).ㅤ࣭ࣤࣳ()) {
                    var4.ㅤࣦࣵࣥ(var2.ㅤࣺ࣬ࣾ(var4.ㅤࣱࣳࣥ));
                }
            }

            ObjectArrayList var5;
            (var5 = new ObjectArrayList(var1.ㅤ࣭ࣤࣳ.values())).addAll(var1.ㅤࣰࣥࣳ.values());
            ObjectListIterator var7 = var5.iterator();

            while (var7.hasNext()) {
                Provider var6 = (Provider)var7.next();
                var0.ㅤࣦࣵࣥ(var6.pos());
                var0.ㅤࣦࣵࣥ(var2, var6);
            }

            var1.ㅤࣦࣨࣻ = true;
            var0.ㅤࣦࣨࣻ.remove(var1.ㅤࣺ࣬ࣾ, var1);
            var1.ㅤ࣭ࣤࣳ();
            var2.ㅤࣲ࣯ࣣ();
            WirelessGrid.ㅤࣥࣼࣷ();
        }
    }
}
