package com.gtolib.api.wireless.energy;

import com.gto.fastcollection.fastutil.O2OOpenCacheHashMap;
import com.gtolib.GTOCore;
import com.gtolib.ㅤࣧ࣪ࣻ;
import com.gtolib.ㅤ࣭ࣺࣴ;
import com.gtolib.ㅤࣱ࣬ࣤ;
import com.gtolib.ㅤࣲࣺࣼ;
import com.gtolib.api.misc.FastSavedData;
import com.gtolib.api.scope.TeamSignal;
import com.gtolib.utils.FileUtils;
import com.hepdd.gtmthings.utils.TeamUtil;
import com.suried.gtoutils.schedule.Signal;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import java.io.File;
import java.util.UUID;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.function.Consumer;
import net.minecraft.Util;
import net.minecraft.core.GlobalPos;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.level.storage.DimensionDataStorage;
import org.jetbrains.annotations.Nullable;

public final class WirelessGrid extends FastSavedData {
    public static final String ㅤࣦࣵࣥ = "gtocore_wireless_energy";
    public static final int ㅤࣺ࣬ࣾ = 2;
    private static final int ㅤࣱࣳࣥ = 1200;
    private static final int ㅤࣥࣼࣷ = 65536;
    @Nullable
    private static WirelessGrid ㅤࣹࣳࣷ;
    @Nullable
    private static MinecraftServer ㅤࣲ࣯ࣣ;
    @Nullable
    private static volatile Thread ㅤࣲࣦࣻ;
    private static boolean ㅤ࣭ࣤࣳ;
    private static boolean ㅤࣰࣥࣳ;
    private static volatile boolean ㅤ࣭ࣩࣶ;
    private static final Signal ㅤࣹࣦ࣪ = new Signal();
    private static final ConcurrentLinkedQueue<EnergyPort> ㅤࣲࣶࣥ = new ConcurrentLinkedQueue<>();
    final boolean ㅤ࣮࣭ࣺ;
    public final O2OOpenCacheHashMap<UUID, EnergyAccount> ㅤࣦࣨࣻ = new O2OOpenCacheHashMap();
    final O2OOpenCacheHashMap<GlobalPos, EnergyAccount> ㅤ࣯ࣴ࣪ = new O2OOpenCacheHashMap();
    private final ObjectArrayList<EnergyAccount> ㅤࣩࣴࣻ = new ObjectArrayList();
    private final ObjectArrayList<EnergyAccount> ㅤ࣮ࣽࣨ = new ObjectArrayList();
    private final ObjectArrayList<ㅤࣧ࣪ࣻ> ㅤࣹ࣪ࣵ = new ObjectArrayList();
    private final GridScheduler ㅤ࣫ࣼࣴ = new GridScheduler();
    private final ㅤࣲࣺࣼ ㅤࣱࣾࣧ = new ㅤࣲࣺࣼ();

    public WirelessGrid(boolean var1) {
        this.ㅤ࣮࣭ࣺ = var1;
    }

    public static void ㅤࣦࣵࣥ(MinecraftServer var0, DimensionDataStorage var1) {
        if (ㅤࣹࣳࣷ == null || ㅤࣲ࣯ࣣ != var0) {
            ㅤࣲ࣯ࣣ = var0;
            GridClock.ㅤࣦࣵࣥ(var0.getTickCount());
            File var2;
            WirelessGrid var4;
            if ((var2 = var1.getDataFile("gtocore_wireless_energy")).exists()) {
                try {
                    var4 = FileUtils.ㅤࣦࣵࣥ(var2, ㅤࣱ࣬ࣤ::ㅤࣦࣵࣥ, ㅤࣱ࣬ࣤ::ㅤࣦࣵࣥ);
                } catch (RuntimeException var3) {
                    GTOCore.LOGGER
                        .error(
                            "[\u65e0\u7ebf\u7535\u7f51] {} \u5b58\u5728\u4f46\u65e0\u6cd5\u8bfb\u53d6\uff1a\u672c\u6b21\u8fd0\u884c\u7535\u7f51\u4e0d\u53ef\u7528\uff0c\u4e0d\u8fc1\u79fb\u3001\u4e0d\u5199\u56de",
                            "gtocore_wireless_energy",
                            var3
                        );
                    var4 = new WirelessGrid(false);
                }
            } else {
                var4 = ㅤ࣭ࣺࣴ.ㅤࣦࣵࣥ(var1);
            }

            var1.cache.put("gtocore_wireless_energy", var4);
            ㅤࣹࣳࣷ = var4;
            if (var0.isSameThread()) {
                ㅤࣲࣦࣻ = Thread.currentThread();
            }

            ㅤ࣭ࣩࣶ = true;
        }
    }

    public static void ㅤࣦࣵࣥ() {
        ㅤࣹࣳࣷ = null;
        ㅤࣲ࣯ࣣ = null;
        ㅤࣲࣦࣻ = null;

        EnergyPort var0;
        while ((var0 = ㅤࣲࣶࣥ.poll()) != null) {
            var0.ㅤࣲ࣯ࣣ();
        }

        GridSampler.ㅤࣺ࣬ࣾ();
        GridDemo.ㅤࣦࣵࣥ();
        ㅤ࣭ࣩࣶ = false;
        ㅤࣹࣦ࣪.emit();
    }

    @Nullable
    static WirelessGrid ㅤࣺ࣬ࣾ() {
        return ㅤࣹࣳࣷ;
    }

    @Nullable
    static MinecraftServer ㅤ࣮࣭ࣺ() {
        return ㅤࣲ࣯ࣣ;
    }

    @Nullable
    static GridScheduler ㅤࣦࣨࣻ() {
        WirelessGrid var0 = ㅤࣹࣳࣷ;
        return ㅤࣹࣳࣷ != null && var0.ㅤ࣮࣭ࣺ && ㅤ࣯ࣴ࣪() ? var0.ㅤ࣫ࣼࣴ : null;
    }

    static boolean ㅤ࣯ࣴ࣪() {
        if (!ㅤࣱࣳࣥ()) {
            return true;
        }

        if (!ㅤ࣭ࣤࣳ) {
            ㅤ࣭ࣤࣳ = true;
            GTOCore.LOGGER
                .warn(
                    "[\u65e0\u7ebf\u7535\u7f51] \u975e\u670d\u52a1\u7aef\u7ebf\u7a0b {} \u8bd5\u56fe\u8c03\u5ea6\u7aef\u70b9\uff0c\u5df2\u5ffd\u7565",
                    Thread.currentThread().getName(),
                    new Throwable()
                );
        }

        return false;
    }

    static boolean ㅤࣱࣳࣥ() {
        Thread var0 = ㅤࣲࣦࣻ;
        return ㅤࣲࣦࣻ != null ? var0 != Thread.currentThread() : ㅤࣲࣦࣻ();
    }

    private static boolean ㅤࣲࣦࣻ() {
        MinecraftServer var0 = ㅤࣲ࣯ࣣ;
        return ㅤࣲ࣯ࣣ != null && !var0.isSameThread();
    }

    static void ㅤࣦࣵࣥ(EnergyPort var0) {
        ㅤࣲࣶࣥ.offer(var0);
        if (!ㅤࣰࣥࣳ) {
            ㅤࣰࣥࣳ = true;
            GTOCore.LOGGER
                .warn(
                    "[\u65e0\u7ebf\u7535\u7f51] \u975e\u670d\u52a1\u7aef\u7ebf\u7a0b {} \u64cd\u4f5c\u7aef\u70b9\uff0c\u6539\u5230\u670d\u52a1\u7aef\u7ebf\u7a0b\u4e0b\u4e00 tick \u6267\u884c",
                    Thread.currentThread().getName(),
                    new Throwable()
                );
        }
    }

    private static void ㅤ࣭ࣤࣳ() {
        if (!ㅤࣲࣶࣥ.isEmpty()) {
            EnergyPort var0;
            for (int var1 = 65536; var1 > 0 && (var0 = ㅤࣲࣶࣥ.poll()) != null; var1--) {
                var0.ㅤࣹࣳࣷ();
            }
        }
    }

    static void ㅤࣥࣼࣷ() {
        if (ㅤࣱࣳࣥ()) {
            ㅤ࣭ࣩࣶ = true;
        } else {
            ㅤ࣭ࣩࣶ = false;
            ㅤࣹࣦ࣪.emit();
        }
    }

    private static void ㅤࣰࣥࣳ() {
        if (ㅤ࣭ࣩࣶ) {
            ㅤ࣭ࣩࣶ = false;
            ㅤࣹࣦ࣪.emit();
        }
    }

    public boolean isDirty() {
        return this.ㅤ࣮࣭ࣺ;
    }

    @Override
    public int version() {
        return 2;
    }

    @Override
    public void save(FriendlyByteBuf var1) {
        ㅤࣱ࣬ࣤ.ㅤࣦࣵࣥ(this, var1);
    }

    public static EnergyAccount accountOf(@Nullable UUID var0) {
        WirelessGrid var1 = ㅤࣹࣳࣷ;
        return ㅤࣹࣳࣷ != null && var1.ㅤ࣮࣭ࣺ && var0 != null ? var1.ㅤࣦࣨࣻ(TeamUtil.getTeamUUID(var0)) : EnergyAccount.ㅤࣦࣵࣥ;
    }

    public static Signal ㅤࣹࣳࣷ() {
        return ㅤࣹࣦ࣪;
    }

    public static EnergyAccount trackedAccount(@Nullable UUID var0) {
        ㅤࣹࣦ࣪.track();
        var0 = TeamSignal.teamOf(var0);
        WirelessGrid var1 = ㅤࣹࣳࣷ;
        if (ㅤࣹࣳࣷ != null && var1.ㅤ࣮࣭ࣺ && var0 != null) {
            EnergyAccount var3;
            return (var3 = (EnergyAccount)var1.ㅤࣦࣨࣻ.get(var0)) == null ? EnergyAccount.ㅤࣦࣵࣥ : var3;
        } else {
            return EnergyAccount.ㅤࣦࣵࣥ;
        }
    }

    public static EnergyAccount accountIfPresent(@Nullable UUID var0) {
        WirelessGrid var1 = ㅤࣹࣳࣷ;
        if (ㅤࣹࣳࣷ != null && var1.ㅤ࣮࣭ࣺ && var0 != null) {
            EnergyAccount var2;
            return (var2 = (EnergyAccount)var1.ㅤࣦࣨࣻ.get(TeamUtil.getTeamUUID(var0))) == null ? EnergyAccount.ㅤࣦࣵࣥ : var2;
        } else {
            return EnergyAccount.ㅤࣦࣵࣥ;
        }
    }

    public EnergyAccount ㅤࣦࣨࣻ(UUID var1) {
        EnergyAccount var2;
        if ((var2 = (EnergyAccount)this.ㅤࣦࣨࣻ.get(var1)) == null) {
            var2 = new EnergyAccount(var1);
            this.ㅤࣦࣨࣻ.put(var1, var2);
            ㅤ࣭ࣩࣶ = true;
        }

        return var2;
    }

    public static void ㅤࣦࣵࣥ(Consumer<EnergyAccount> var0) {
        WirelessGrid var1 = ㅤࣹࣳࣷ;
        if (ㅤࣹࣳࣷ != null && var1.ㅤ࣮࣭ࣺ) {
            var1.ㅤࣦࣨࣻ.values().forEach(var0);
        }
    }

    public void ㅤࣦࣵࣥ(EnergyAccount var1, Provider var2) {
        if (var2 instanceof Provider.ㅤ࣯ࣩࣥ var3) {
            var1.ㅤ࣭ࣤࣳ.put(var3.pos(), var3);
        } else if (var2 instanceof Provider.ㅤࣩࣸࣻ var4) {
            var1.ㅤࣰࣥࣳ.put(var4.pos(), var4);
        }

        this.ㅤ࣯ࣴ࣪.put(var2.pos(), var1);
    }

    @Nullable
    EnergyAccount ㅤࣦࣵࣥ(GlobalPos var1) {
        EnergyAccount var2;
        if ((var2 = (EnergyAccount)this.ㅤ࣯ࣴ࣪.remove(var1)) != null) {
            var2.ㅤ࣭ࣤࣳ.remove(var1);
            var2.ㅤࣰࣥࣳ.remove(var1);
        }

        return var2;
    }

    static void ㅤࣦࣵࣥ(EnergyPort var0, int var1) {
        WirelessGrid var2 = ㅤࣹࣳࣷ;
        if (ㅤࣹࣳࣷ != null && ㅤ࣯ࣴ࣪()) {
            var2.ㅤࣱࣾࣧ.ㅤࣦࣵࣥ(var0, var1);
        }
    }

    public static void ㅤࣦࣵࣥ(EnergyAccount var0) {
        WirelessGrid var1 = ㅤࣹࣳࣷ;
        if (ㅤࣹࣳࣷ != null) {
            var1.ㅤࣩࣴࣻ.add(var0);
        }
    }

    static void ㅤࣺ࣬ࣾ(EnergyAccount var0) {
        WirelessGrid var1 = ㅤࣹࣳࣷ;
        if (ㅤࣹࣳࣷ != null) {
            var1.ㅤ࣮ࣽࣨ.add(var0);
        } else {
            var0.ㅤࣲࣦࣻ();
        }
    }

    public static void ㅤࣦࣵࣥ(MinecraftServer var0) {
        boolean var1 = GridClock.ㅤࣦࣵࣥ(var0.getTickCount());
        Thread var2 = Thread.currentThread();
        if (ㅤࣲࣦࣻ != var2 && ㅤࣲ࣯ࣣ == var0) {
            ㅤࣲࣦࣻ = var2;
        }

        ㅤ࣭ࣤࣳ();
        WirelessGrid var3 = ㅤࣹࣳࣷ;
        if (ㅤࣹࣳࣷ != null && var3.ㅤ࣮࣭ࣺ) {
            var3.ㅤࣲ࣯ࣣ();
            var3.ㅤ࣭ࣩࣶ();
            if (var1) {
                var3.ㅤࣹࣦ࣪();
            }

            ㅤࣰࣥࣳ();
        } else {
            ㅤࣰࣥࣳ();
        }
    }

    public static void ㅤࣺ࣬ࣾ(MinecraftServer var0) {
        ㅤ࣭ࣤࣳ();
        ㅤࣰࣥࣳ();
        WirelessGrid var1 = ㅤࣹࣳࣷ;
        if (ㅤࣹࣳࣷ != null && var1.ㅤ࣮࣭ࣺ) {
            var1.ㅤࣲ࣯ࣣ();
            var1.ㅤࣱࣾࣧ.ㅤࣦࣵࣥ(GridClock.tick());
            var1.ㅤ࣫ࣼࣴ.ㅤ࣮࣭ࣺ(GridClock.tick());
            if (GridClock.tick() % 1200 == 0) {
                ProviderRegistry.ㅤࣦࣵࣥ(var1, var0);
            }
        }
    }

    void ㅤࣲ࣯ࣣ() {
        int var1 = 0;

        for (int var2 = this.ㅤ࣮ࣽࣨ.size(); var1 < var2; var1++) {
            EnergyAccount var3;
            if ((var3 = (EnergyAccount)this.ㅤ࣮ࣽࣨ.get(var1)).ㅤ࣯ࣴ࣪ && !var3.ㅤࣦࣨࣻ) {
                var3.ㅤࣦࣵࣥ(true);
            }
        }

        this.ㅤ࣮ࣽࣨ.clear();
    }

    public static void ㅤࣦࣵࣥ(ㅤࣧ࣪ࣻ var0) {
        WirelessGrid var1 = ㅤࣹࣳࣷ;
        if (ㅤࣹࣳࣷ == null) {
            var0.ㅤࣦࣵࣥ();
        } else {
            var0.ㅤࣦࣵࣥ(Util.backgroundExecutor());
            var1.ㅤࣹ࣪ࣵ.add(var0);
        }
    }

    private void ㅤ࣭ࣩࣶ() {
        for (int var1 = this.ㅤࣹ࣪ࣵ.size() - 1; var1 >= 0; var1--) {
            if (((ㅤࣧ࣪ࣻ)this.ㅤࣹ࣪ࣵ.get(var1)).ㅤࣺ࣬ࣾ()) {
                this.ㅤࣹ࣪ࣵ.remove(var1);
            }
        }
    }

    private void ㅤࣹࣦ࣪() {
        int var1 = 0;

        for (int var2 = this.ㅤࣩࣴࣻ.size(); var1 < var2; var1++) {
            EnergyAccount var3;
            if (!(var3 = (EnergyAccount)this.ㅤࣩࣴࣻ.get(var1)).ㅤࣦࣨࣻ) {
                var3.ㅤࣲࣦࣻ.ㅤࣺ࣬ࣾ();
            }
        }

        this.ㅤࣩࣴࣻ.clear();
    }
}
