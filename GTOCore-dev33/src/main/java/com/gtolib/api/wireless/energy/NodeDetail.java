package com.gtolib.api.wireless.energy;

import com.gregtechceu.gtceu.api.machine.MetaMachine;
import com.gtolib.ㅤࣧࣨࣧ;
import com.gtolib.ㅤࣦࣨࣤ;
import com.gtolib.ㅤࣰ࣪ࣻ;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import java.util.Iterator;
import java.util.List;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

public final class NodeDetail {
    private static final double[] ㅤࣦࣨࣻ = new double[4];
    public static final NodeDetail EMPTY = new NodeDetail(0);
    final int ㅤࣺ࣬ࣾ;
    int ㅤ࣮࣭ࣺ;
    private int ㅤ࣯ࣴ࣪;
    private int ㅤࣱࣳࣥ = -1;
    private int ㅤࣥࣼࣷ = -1;
    private int ㅤࣹࣳࣷ;
    private int ㅤࣲ࣯ࣣ;
    private double ㅤࣲࣦࣻ;
    private double ㅤ࣭ࣤࣳ;
    private double ㅤࣰࣥࣳ;
    private double ㅤ࣭ࣩࣶ;
    private double ㅤࣹࣦ࣪;
    private double ㅤࣲࣶࣥ;
    private double[] ㅤࣩࣴࣻ = ㅤࣦࣨࣻ;
    private double[] ㅤ࣮ࣽࣨ = ㅤࣦࣨࣻ;
    private double[] ㅤࣹ࣪ࣵ = ㅤࣦࣨࣻ;

    private NodeDetail(int var1) {
        this.ㅤࣺ࣬ࣾ = var1;
    }

    public static NodeDetail ㅤࣦࣵࣥ(EnergyAccount var0, ResourceKey<Level> var1) {
        return ㅤࣦࣵࣥ(var0, GridSampler.ㅤࣺ࣬ࣾ(var0), GridBody.of(var1));
    }

    static NodeDetail ㅤࣦࣵࣥ(EnergyAccount var0, @Nullable GridSampler var1, ResourceKey<Level> var2) {
        NodeDetail var3;
        (var3 = new NodeDetail(GridClock.tick())).ㅤࣺ࣬ࣾ(var0, var2);
        GridNode var4;
        if ((var4 = (GridNode)var0.ㅤࣹࣦ࣪.get(var2)) != null) {
            var3.ㅤࣦࣵࣥ(var4, var1);
        }

        var3.ㅤ࣮࣭ࣺ(var0, var2);
        return var3;
    }

    private void ㅤࣺ࣬ࣾ(EnergyAccount var1, ResourceKey<Level> var2) {
        ObjectIterator var3 = var1.ㅤ࣭ࣤࣳ.values().iterator();

        while (var3.hasNext()) {
            Provider.ㅤ࣯ࣩࣥ var4;
            if (GridBody.of((var4 = (Provider.ㅤ࣯ࣩࣥ)var3.next()).pos().dimension()) == var2) {
                this.ㅤ࣯ࣴ࣪++;
                this.ㅤࣱࣳࣥ = Math.max(this.ㅤࣱࣳࣥ, var4.tier());
                this.ㅤࣥࣼࣷ = Math.max(this.ㅤࣥࣼࣷ, var4.ㅤ࣮࣭ࣺ());
            }
        }

        var3 = var1.ㅤࣰࣥࣳ.values().iterator();

        while (var3.hasNext()) {
            if (GridBody.of(((Provider.ㅤࣩࣸࣻ)var3.next()).pos().dimension()) == var2) {
                this.ㅤࣹࣳࣷ++;
            }
        }
    }

    private void ㅤࣦࣵࣥ(GridNode var1, @Nullable GridSampler var2) {
        this.ㅤࣲࣦࣻ = var1.ㅤࣱࣳࣥ();
        this.ㅤ࣭ࣤࣳ = var1.ㅤࣥࣼࣷ();
        this.ㅤ࣭ࣩࣶ = var1.ㅤ࣭ࣤࣳ / 10.0;
        EnergyStats var3 = var1.ㅤࣹࣳࣷ();
        int var4 = GridClock.second();
        this.ㅤࣩࣴࣻ = ㅤࣧࣨࣧ.ㅤࣦࣵࣥ(var3, 0, var4);
        this.ㅤ࣮ࣽࣨ = ㅤࣧࣨࣧ.ㅤࣦࣵࣥ(var3, 1, var4);
        this.ㅤࣹ࣪ࣵ = ㅤࣧࣨࣧ.ㅤࣦࣵࣥ(var3, 2, var4);
        if (var2 != null) {
            int var7 = var2.ㅤࣹࣳࣷ();
            if (var1.ㅤࣼࣨࣽ == var7) {
                this.ㅤࣰࣥࣳ = var1.ㅤࣣࣸࣴ;
            }

            ㅤࣦࣨࣤ[] var6;
            int var8 = (var6 = var1.ㅤࣲ࣮ࣤ).length;

            for (int var9 = 0; var9 < var8; var9++) {
                ㅤࣦࣨࣤ var5;
                if ((var5 = var6[var9]).ㅤࣹࣦ࣪ == var7) {
                    this.ㅤࣲࣶࣥ = this.ㅤࣲࣶࣥ + var5.ㅤࣲࣶࣥ;
                }

                if ((var5 = var5.ㅤࣱࣳࣥ) != null && var5.ㅤࣹࣦ࣪ == var7) {
                    this.ㅤࣹࣦ࣪ = this.ㅤࣹࣦ࣪ + var5.ㅤࣲࣶࣥ;
                }
            }
        }
    }

    private void ㅤ࣮࣭ࣺ(EnergyAccount var1, ResourceKey<Level> var2) {
        MinecraftServer var3;
        if ((var3 = WirelessGrid.ㅤ࣮࣭ࣺ()) != null) {
            Iterator var8 = var3.getAllLevels().iterator();

            while (var8.hasNext()) {
                ServerLevel var4;
                if (GridBody.of((var4 = (ServerLevel)var8.next()).dimension()) == var2) {
                    List var9 = ㅤࣰ࣪ࣻ.ㅤࣦࣵࣥ(var4, var1);
                    int var5 = 0;

                    for (int var6 = var9.size(); var5 < var6; var5++) {
                        MetaMachine var7;
                        if ((var7 = ((EnergyPort)var9.get(var5)).ㅤࣦࣵࣥ()) != null && !var7.isRemoved()) {
                            this.ㅤࣲ࣯ࣣ++;
                        }
                    }
                }
            }
        }
    }

    public int ㅤࣦࣵࣥ() {
        return this.ㅤ࣯ࣴ࣪;
    }

    public int ㅤࣺ࣬ࣾ() {
        return this.ㅤࣱࣳࣥ;
    }

    public int ㅤ࣮࣭ࣺ() {
        return this.ㅤࣥࣼࣷ;
    }

    public int ㅤࣦࣨࣻ() {
        return this.ㅤࣹࣳࣷ;
    }

    public double ㅤ࣯ࣴ࣪() {
        return this.ㅤࣲࣦࣻ;
    }

    public double ㅤࣱࣳࣥ() {
        return this.ㅤ࣭ࣤࣳ;
    }

    public double ㅤࣥࣼࣷ() {
        return this.ㅤࣰࣥࣳ;
    }

    public double ㅤࣹࣳࣷ() {
        return this.ㅤ࣭ࣩࣶ;
    }

    public int ㅤࣲ࣯ࣣ() {
        return this.ㅤࣲ࣯ࣣ;
    }

    public double ㅤࣦࣵࣥ(int var1) {
        return this.ㅤࣩࣴࣻ[GridView.clampWindow(var1)];
    }

    public double ㅤࣺ࣬ࣾ(int var1) {
        return this.ㅤ࣮ࣽࣨ[GridView.clampWindow(var1)];
    }

    public double ㅤ࣮࣭ࣺ(int var1) {
        return this.ㅤࣹ࣪ࣵ[GridView.clampWindow(var1)];
    }

    public double ㅤࣲࣦࣻ() {
        return this.ㅤࣹࣦ࣪;
    }

    public double ㅤ࣭ࣤࣳ() {
        return this.ㅤࣲࣶࣥ;
    }
}
