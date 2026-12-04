package com.gtolib.api.wireless.energy;

import com.gregtechceu.gtceu.api.machine.MetaMachine;
import com.gto.fastcollection.fastutil.O2OOpenCacheHashMap;
import com.gtolib.ㅤࣦࣸ࣬;
import com.gtolib.ㅤࣧࣨࣧ;
import com.gtolib.ㅤࣧ࣪ࣻ;
import com.gtolib.ㅤࣦࣨࣤ;
import com.gtolib.ㅤࣰ࣪ࣻ;
import com.gtolib.ㅤࣲࣺࣸ;
import com.gtolib.ㅤࣽࣴࣽ;
import com.suried.gtoutils.schedule.Signal;
import com.suried.gtoutils.schedule.WaitList;
import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import it.unimi.dsi.fastutil.objects.ObjectLists;
import it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet;
import java.math.BigInteger;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.function.Consumer;
import net.minecraft.core.GlobalPos;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

public final class EnergyAccount {
    public static final EnergyAccount ㅤࣦࣵࣥ = new EnergyAccount(new UUID(0L, 0L));
    public final UUID ㅤࣺ࣬ࣾ;
    int ㅤ࣮࣭ࣺ;
    public boolean ㅤࣦࣨࣻ;
    boolean ㅤ࣯ࣴ࣪;
    public long ㅤࣱࣳࣥ;
    public long ㅤࣥࣼࣷ;
    public int ㅤࣹࣳࣷ;
    public int ㅤࣲ࣯ࣣ;
    private int ㅤࣩ࣭ࣨ;
    private int ㅤ࣬ࣾࣨ = -2147483648;
    private EnergyAccount.ㅤࣩࣸࣻ ㅤࣲ࣮ࣤ = new EnergyAccount.ㅤࣩࣸࣻ(0.0, 0.0, 0, 0, 0);
    private final ReferenceOpenHashSet<MetaMachine> ㅤࣶࣵࣤ = new ReferenceOpenHashSet();
    private final ReferenceOpenHashSet<MetaMachine> ㅤࣲࣦࣵ = new ReferenceOpenHashSet();
    public final ㅤࣲࣺࣸ ㅤࣲࣦࣻ = new ㅤࣲࣺࣸ(this);
    public final O2OOpenCacheHashMap<GlobalPos, Provider.ㅤ࣯ࣩࣥ> ㅤ࣭ࣤࣳ = new O2OOpenCacheHashMap();
    public final O2OOpenCacheHashMap<GlobalPos, Provider.ㅤࣩࣸࣻ> ㅤࣰࣥࣳ = new O2OOpenCacheHashMap();
    public final O2OOpenCacheHashMap<GlobalPos, BigInteger> ㅤ࣭ࣩࣶ = new O2OOpenCacheHashMap();
    public final Reference2ObjectOpenHashMap<ResourceKey<Level>, GridNode> ㅤࣹࣦ࣪ = new Reference2ObjectOpenHashMap();
    public final ObjectArrayList<GridNode> ㅤࣲࣶࣥ = new ObjectArrayList();
    public final ObjectArrayList<GridNode> ㅤࣩࣴࣻ = new ObjectArrayList();
    public final ObjectArrayList<ㅤࣦࣨࣤ> ㅤ࣮ࣽࣨ = new ObjectArrayList();
    final WaitList<EnergyPort> ㅤࣹ࣪ࣵ = new WaitList();
    private final Consumer<EnergyPort> ㅤࣶࣾࣷ = this::ㅤࣦࣵࣥ;
    public final Object2ObjectOpenHashMap<ㅤࣦࣨࣤ.ㅤࣩࣸࣻ, ㅤࣦࣨࣤ> ㅤ࣫ࣼࣴ = new Object2ObjectOpenHashMap();
    @Nullable
    public ㅤࣦࣸ࣬.ㅤ࣯ࣩࣥ ㅤࣱࣾࣧ;
    @Nullable
    public ㅤࣧ࣪ࣻ ㅤࣰࣶࣷ;
    @Nullable
    private Signal ㅤ࣬ࣻࣤ;

    EnergyAccount(UUID var1) {
        this.ㅤࣺ࣬ࣾ = var1;
    }

    public boolean isNone() {
        return this == ㅤࣦࣵࣥ;
    }

    public Signal ㅤࣺ࣬ࣾ() {
        Signal var1 = this.ㅤ࣬ࣻࣤ;
        if (this.ㅤ࣬ࣻࣤ == null) {
            this.ㅤ࣬ࣻࣤ = var1 = new Signal();
        }

        return var1;
    }

    @Nullable
    public EnergyStats ㅤ࣮࣭ࣺ() {
        return this.ㅤࣲࣦࣻ.ㅤࣦࣵࣥ();
    }

    public EnergyAccount.ㅤࣩࣸࣻ ㅤࣦࣨࣻ() {
        int var1 = GridClock.tick();
        if (this.ㅤ࣬ࣾࣨ != -2147483648 && var1 >= this.ㅤ࣬ࣾࣨ && var1 - this.ㅤ࣬ࣾࣨ < 20) {
            return this.ㅤࣲ࣮ࣤ;
        }

        double var2 = 0.0;
        int var4 = 0;
        int var5 = 0;

        for (int var6 = this.ㅤࣲࣶࣥ.size(); var5 < var6; var5++) {
            GridNode var7 = (GridNode)this.ㅤࣲࣶࣥ.get(var5);
            var4 = Math.max(var4, var7.ㅤࣺ࣬ࣾ());

            for (int var8 = 0; var8 < 15; var8++) {
                var2 += var7.ㅤࣦࣵࣥ(var8);
            }
        }

        MinecraftServer var11;
        if ((var11 = WirelessGrid.ㅤ࣮࣭ࣺ()) != null) {
            Iterator var13 = var11.getAllLevels().iterator();

            while (var13.hasNext()) {
                List var17 = ㅤࣰ࣪ࣻ.ㅤࣦࣵࣥ((ServerLevel)var13.next(), this);
                int var9 = 0;

                for (int var12 = var17.size(); var9 < var12; var9++) {
                    MetaMachine var10;
                    EnergyPort var15;
                    if ((var10 = (var15 = (EnergyPort)var17.get(var9)).ㅤࣦࣵࣥ()) != null && !var10.isRemoved()) {
                        if (var15.ㅤࣹ࣪ࣵ()) {
                            this.ㅤࣶࣵࣤ.add(var10);
                        }

                        if (var15.ㅤࣩࣴࣻ() > 0.0) {
                            this.ㅤࣲࣦࣵ.add(var10);
                        }
                    }
                }
            }
        }

        EnergyStats var14 = this.ㅤ࣮࣭ࣺ();
        int var16 = GridClock.second();
        double var18 = var14 == null ? 0.0 : var14.ㅤࣦࣵࣥ(var16) - var14.ㅤࣺ࣬ࣾ(var16) - var14.ㅤ࣮࣭ࣺ(var16);
        this.ㅤࣲ࣮ࣤ = new EnergyAccount.ㅤࣩࣸࣻ(var18, var2, this.ㅤࣶࣵࣤ.size(), this.ㅤࣲࣦࣵ.size(), var4);
        this.ㅤࣶࣵࣤ.clear();
        this.ㅤࣲࣦࣵ.clear();
        this.ㅤ࣬ࣾࣨ = var1;
        return this.ㅤࣲ࣮ࣤ;
    }

    public List<GridNode> nodes() {
        return ObjectLists.unmodifiable(this.ㅤࣲࣶࣥ);
    }

    public GridNode ㅤࣦࣵࣥ(@Nullable ResourceKey<Level> var1) {
        GridNode var2;
        return (var2 = var1 == null ? null : (GridNode)this.ㅤࣹࣦ࣪.get(GridBody.of(var1))) == null ? GridNode.ㅤ࣯ࣴ࣪ : var2;
    }

    public GridNode ㅤࣺ࣬ࣾ(ResourceKey<Level> var1) {
        var1 = GridBody.of(var1);
        GridNode var2;
        if ((var2 = (GridNode)this.ㅤࣹࣦ࣪.get(var1)) == null) {
            var2 = new GridNode(var1);
            this.ㅤࣹࣦ࣪.put(var1, var2);
            this.ㅤࣲࣶࣥ.add(var2);
        }

        return var2;
    }

    public void ㅤࣱࣳࣥ() {
        int var1 = 0;

        for (int var2 = this.ㅤࣩࣴࣻ.size(); var1 < var2; var1++) {
            ㅤࣧࣨࣧ var3;
            if ((var3 = ((GridNode)this.ㅤࣩࣴࣻ.get(var1)).ㅤ࣮ࣩࣳ) != null) {
                var3.ㅤࣦࣵࣥ();
            }
        }

        this.ㅤࣩࣴࣻ.clear();
    }

    public int ㅤࣥࣼࣷ() {
        return ++this.ㅤࣩ࣭ࣨ;
    }

    public void ㅤࣦࣵࣥ(GridNode var1) {
        this.ㅤࣹࣳࣷ++;
        var1.ㅤ࣭ࣩࣶ();
    }

    public void ㅤࣺ࣬ࣾ(GridNode var1) {
        this.ㅤࣲ࣯ࣣ++;
        var1.ㅤ࣭ࣩࣶ();
    }

    public void ㅤ࣮࣭ࣺ(GridNode var1) {
        if (var1.ㅤ࣬ࣻࣤ) {
            var1.ㅤ࣬ࣻࣤ = false;
            this.ㅤࣺ࣬ࣾ(var1);
        }
    }

    void ㅤࣹࣳࣷ() {
        int var1 = 0;

        for (int var2 = this.ㅤࣲࣶࣥ.size(); var1 < var2; var1++) {
            ((GridNode)this.ㅤࣲࣶࣥ.get(var1)).ㅤࣰࣥࣳ();
        }

        if (!this.ㅤࣹ࣪ࣵ.isEmpty()) {
            this.ㅤࣹ࣪ࣵ.fire(this.ㅤࣶࣾࣷ);
        }
    }

    private void ㅤࣦࣵࣥ(EnergyPort var1) {
        if (var1.ㅤ࣮࣭ࣺ == this) {
            var1.ㅤࣲࣦࣻ();
        }
    }

    public void ㅤࣦࣵࣥ(long var1, long var3) {
        long var5 = this.ㅤࣥࣼࣷ + var3;
        this.ㅤࣱࣳࣥ = U126.ㅤࣥࣼࣷ(U126.ㅤࣥࣼࣷ(this.ㅤࣱࣳࣥ, Math.max(0L, var1)), var5 >>> 63);
        this.ㅤࣥࣼࣷ = var5 & 9223372036854775807L;
    }

    void ㅤࣦࣵࣥ(GridNode var1, long var2, long var4, int var6) {
        if (var2 > 0L || var4 > 0L) {
            if (var1.ㅤࣲࣦࣻ()) {
                int var7 = var1.ㅤࣹࣦ࣪;
                if (var2 > 0L) {
                    var1.ㅤࣦࣵࣥ(0L, var2, null);
                }

                if (var4 > 0L) {
                    var1.ㅤࣺ࣬ࣾ(var4, var6, false);
                }

                ㅤࣽࣴࣽ.ㅤࣦࣵࣥ(this, var1, var7);
            } else {
                this.ㅤࣦࣵࣥ(0L, U126.ㅤࣥࣼࣷ(Math.max(0L, var2), var4));
                this.ㅤࣲ࣯ࣣ();
            }
        }
    }

    public void ㅤࣲ࣯ࣣ() {
        if (!this.ㅤ࣯ࣴ࣪) {
            this.ㅤ࣯ࣴ࣪ = true;
            WirelessGrid.ㅤࣺ࣬ࣾ(this);
        }
    }

    public void ㅤࣲࣦࣻ() {
        this.ㅤࣦࣵࣥ(false);
    }

    void ㅤࣦࣵࣥ(boolean var1) {
        this.ㅤ࣯ࣴ࣪ = false;
        ㅤࣦࣸ࣬.ㅤࣦࣵࣥ(this, var1);
        this.ㅤࣹࣳࣷ++;
        this.ㅤࣲ࣯ࣣ++;
        this.ㅤ࣭ࣤࣳ();
    }

    public void ㅤ࣭ࣤࣳ() {
        this.ㅤ࣮࣭ࣺ++;
        this.ㅤࣹࣳࣷ();
        Signal var1 = this.ㅤ࣬ࣻࣤ;
        if (this.ㅤ࣬ࣻࣤ != null) {
            var1.emit();
        }
    }

    public BigInteger totalStorage() {
        long var1 = Math.max(0L, this.ㅤࣱࣳࣥ);
        long var3 = this.ㅤࣥࣼࣷ;
        int var5 = 0;

        for (int var6 = this.ㅤࣲࣶࣥ.size(); var5 < var6; var5++) {
            GridNode var7 = (GridNode)this.ㅤࣲࣶࣥ.get(var5);
            long var8 = var3 + var7.ㅤࣹࣳࣷ;
            var1 = U126.ㅤࣥࣼࣷ(U126.ㅤࣥࣼࣷ(var1, Math.max(0L, var7.ㅤࣥࣼࣷ)), var8 >>> 63);
            var3 = var8 & 9223372036854775807L;
        }

        return U126.ㅤࣦࣵࣥ(var1, var3);
    }

    public BigInteger ㅤࣦࣵࣥ(GlobalPos var1) {
        BigInteger var2;
        return (var2 = (BigInteger)this.ㅤ࣭ࣩࣶ.get(var1)) == null ? BigInteger.ZERO : var2;
    }

    long[] ㅤࣦࣵࣥ(Provider.ㅤ࣯ࣩࣥ var1) {
        long[] var2 = new long[15];
        ResourceKey var3 = GridBody.of(var1.pos().dimension());
        ObjectIterator var4 = this.ㅤ࣭ࣤࣳ.values().iterator();

        while (var4.hasNext()) {
            Provider.ㅤ࣯ࣩࣥ var5;
            if ((var5 = (Provider.ㅤ࣯ࣩࣥ)var4.next()).tier() == var1.tier() && GridBody.of(var5.pos().dimension()) == var3) {
                Iterator var8 = var5.units().iterator();

                while (var8.hasNext()) {
                    Provider.Unit var6;
                    if ((var6 = (Provider.Unit)var8.next()).tier() >= 0 && var6.tier() <= 14) {
                        var2[var6.tier()] += var6.count();
                    }
                }
            }
        }

        for (int var7 = 13; var7 >= 0; var7--) {
            var2[var7] += var2[var7 + 1];
        }

        return var2;
    }

    public BigInteger ㅤ࣭ࣩࣶ() {
        long var1 = 0L;
        long var3 = 0L;
        int var5 = 0;

        for (int var6 = this.ㅤࣲࣶࣥ.size(); var5 < var6; var5++) {
            GridNode var7 = (GridNode)this.ㅤࣲࣶࣥ.get(var5);
            long var8 = var3 + var7.ㅤࣲࣦࣻ;
            var1 = U126.ㅤࣥࣼࣷ(U126.ㅤࣥࣼࣷ(var1, var7.ㅤࣲ࣯ࣣ), var8 >>> 63);
            var3 = var8 & 9223372036854775807L;
        }

        return U126.ㅤࣦࣵࣥ(var1, var3);
    }

    public double totalStorageDouble() {
        double var1 = U126.ㅤ࣯ࣴ࣪(Math.max(0L, this.ㅤࣱࣳࣥ), this.ㅤࣥࣼࣷ);
        int var3 = 0;

        for (int var4 = this.ㅤࣲࣶࣥ.size(); var3 < var4; var3++) {
            var1 += ((GridNode)this.ㅤࣲࣶࣥ.get(var3)).ㅤࣱࣳࣥ();
        }

        return var1;
    }

    public double ㅤࣲࣶࣥ() {
        double var1 = 0.0;
        int var3 = 0;

        for (int var4 = this.ㅤࣲࣶࣥ.size(); var3 < var4; var3++) {
            var1 += ((GridNode)this.ㅤࣲࣶࣥ.get(var3)).ㅤࣥࣼࣷ();
        }

        return var1;
    }

    public int ㅤ࣮࣭ࣺ(@Nullable ResourceKey<Level> var1) {
        var1 = var1 == null ? null : GridBody.of(var1);
        int var2 = -1;
        ObjectIterator var3 = this.ㅤ࣭ࣤࣳ.values().iterator();

        while (var3.hasNext()) {
            Provider.ㅤ࣯ࣩࣥ var4 = (Provider.ㅤ࣯ࣩࣥ)var3.next();
            if (var1 == null || GridBody.of(var4.pos().dimension()) == var1) {
                var2 = Math.max(var2, var4.ㅤ࣮࣭ࣺ());
            }
        }

        return var2;
    }

    public double ㅤࣩࣴࣻ() {
        return this.ㅤ࣮ࣽࣨ() / 10.0;
    }

    public int ㅤ࣮ࣽࣨ() {
        double var1 = 0.0;
        double var3 = 0.0;
        int var5 = 0;

        for (int var6 = this.ㅤࣲࣶࣥ.size(); var5 < var6; var5++) {
            GridNode var7 = (GridNode)this.ㅤࣲࣶࣥ.get(var5);
            var1 += var7.ㅤࣰࣶࣷ();
            var3 += var7.ㅤࣥࣼࣷ();
        }

        return var3 > 0.0 ? (int)Math.round(var1 / var3) : 0;
    }

    public record ㅤࣩࣸࣻ(double netPower, double throughput, int activeConsumers, int activeGenerators, int outputTier) {
        public ㅤࣩࣸࣻ(double netPower, double throughput, int activeConsumers, int activeGenerators, int outputTier) {
            this.netPower = netPower;
            this.throughput = throughput;
            this.activeConsumers = activeConsumers;
            this.activeGenerators = activeGenerators;
            this.outputTier = outputTier;
        }
    }
}
