package com.gtolib;

import com.gregtechceu.gtceu.api.GTValues;
import com.gtolib.api.wireless.energy.EnergyAccount;
import com.gtolib.api.wireless.energy.GridClock;
import com.gtolib.api.wireless.energy.GridNode;
import com.gtolib.api.wireless.energy.Provider;
import com.gtolib.api.wireless.energy.U126;
import com.gtolib.api.wireless.energy.WirelessGrid;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import it.unimi.dsi.fastutil.objects.ObjectListIterator;
import it.unimi.dsi.fastutil.objects.ObjectOpenHashSet;
import it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet;
import java.math.BigInteger;
import java.util.Iterator;

public final class ㅤࣦࣸ࣬ {
    private final EnergyAccount ㅤࣦࣵࣥ;
    private final ObjectArrayList<GridNode> ㅤࣺ࣬ࣾ;
    private ㅤࣦࣨࣤ[] ㅤ࣮࣭ࣺ;
    private ㅤࣦࣨࣤ[][] ㅤࣦࣨࣻ;

    private ㅤࣦࣸ࣬(EnergyAccount var1) {
        this.ㅤ࣮࣭ࣺ = GridNode.ㅤ࣮࣭ࣺ;
        this.ㅤࣦࣵࣥ = var1;
        this.ㅤࣺ࣬ࣾ = var1.ㅤࣲࣶࣥ;
    }

    public static void ㅤࣦࣵࣥ(EnergyAccount var0, boolean var1) {
        ㅤࣦࣸ࣬ var2;
        (var2 = new ㅤࣦࣸ࣬(var0)).ㅤࣺ࣬ࣾ();
        var2.ㅤ࣮࣭ࣺ();
        var2.ㅤࣦࣨࣻ();
        Reference2ObjectOpenHashMap var3 = var2.ㅤ࣯ࣴ࣪();
        var2.ㅤࣱࣳࣥ();
        var2.ㅤࣥࣼࣷ();
        var2.ㅤࣹࣳࣷ();
        ㅤࣦࣸ࣬.ㅤ࣯ࣩࣥ var4;
        if ((var4 = var2.ㅤࣦࣵࣥ(var3)).equals(var0.ㅤࣱࣾࣧ)) {
            var2.ㅤࣦࣵࣥ();
        } else {
            var2.ㅤࣺ࣬ࣾ(var3);
            ㅤࣧ࣪ࣻ var5 = new ㅤࣧ࣪ࣻ(var0, var2.ㅤࣺ࣬ࣾ, var2.ㅤ࣮࣭ࣺ, var2.ㅤࣦࣨࣻ);
            if (var1) {
                var0.ㅤࣰࣶࣷ = var5;
                WirelessGrid.ㅤࣦࣵࣥ(var5);
            } else {
                var0.ㅤࣰࣶࣷ = null;
                var5.ㅤࣦࣵࣥ();
            }

            var0.ㅤࣱࣾࣧ = var4;
        }
    }

    private ㅤࣦࣸ࣬.ㅤ࣯ࣩࣥ ㅤࣦࣵࣥ(Reference2ObjectOpenHashMap<GridNode, Reference2ObjectOpenHashMap<GridNode, long[]>> var1) {
        ObjectOpenHashSet var2 = new ObjectOpenHashSet();
        var1.forEach((var1x, var2x) -> var2x.forEach((var2xx, var3x) -> var2.add(new ㅤࣦࣸ࣬.ㅤࣩࣸࣻ(var1x, var2xx, var3x[0], var3x[1]))));
        ObjectOpenHashSet var5 = new ObjectOpenHashSet();
        ObjectListIterator var3 = this.ㅤࣺ࣬ࣾ.iterator();

        while (var3.hasNext()) {
            GridNode var4;
            if ((var4 = (GridNode)var3.next()).ㅤࣰࣥࣳ >= 0) {
                var5.add(new ㅤࣦࣸ࣬.ㅤࣩࣶࣤ(var4, var4.ㅤࣰࣥࣳ));
            }
        }

        return new ㅤࣦࣸ࣬.ㅤ࣯ࣩࣥ(var2, new ReferenceOpenHashSet(this.ㅤࣺ࣬ࣾ), var5);
    }

    private void ㅤࣦࣵࣥ() {
        ObjectListIterator var1 = this.ㅤࣺ࣬ࣾ.iterator();

        while (var1.hasNext()) {
            GridNode var2;
            int var3 = (var2 = (GridNode)var1.next()).ㅤࣰࣥࣳ;
            ㅤ࣯ࣤࣽ[] var4 = var2.ㅤ࣬ࣾࣨ;
            int var5 = var2.ㅤ࣬ࣾࣨ.length;

            for (int var6 = 0; var6 < var5; var6++) {
                ㅤ࣯ࣤࣽ var7;
                (var7 = var4[var6]).ㅤࣦࣵࣥ();
                var3 = Math.max(var3, var7.ㅤࣦࣨࣻ);
            }

            var2.ㅤࣩ࣭ࣨ = var3;
        }
    }

    private void ㅤࣺ࣬ࣾ() {
        int var1 = 0;

        for (int var2 = this.ㅤࣺ࣬ࣾ.size(); var1 < var2; var1++) {
            GridNode var3;
            (var3 = (GridNode)this.ㅤࣺ࣬ࣾ.get(var1)).ㅤ࣫ࣼࣴ();
            var3.ㅤࣶࣵࣤ = false;
        }
    }

    private void ㅤ࣮࣭ࣺ() {
        byte var1 = 16;
        Reference2ObjectOpenHashMap var2 = new Reference2ObjectOpenHashMap();
        ObjectIterator var3 = this.ㅤࣦࣵࣥ.ㅤ࣭ࣤࣳ.values().iterator();

        while (var3.hasNext()) {
            Provider.ㅤ࣯ࣩࣥ var4;
            int var5;
            if ((var5 = (var4 = (Provider.ㅤ࣯ࣩࣥ)var3.next()).tier()) >= 0) {
                long[] var6 = (long[])var2.computeIfAbsent(this.ㅤࣦࣵࣥ.ㅤࣺ࣬ࣾ(var4.pos().dimension()), var1x -> new long[var1 * 15]);
                Iterator var7 = var4.units().iterator();

                while (var7.hasNext()) {
                    Provider.Unit var8;
                    if ((var8 = (Provider.Unit)var7.next()).tier() >= 0 && var8.tier() <= 14) {
                        var6[var5 * var1 + var8.tier()] += var8.count();
                    }
                }
            }
        }

        var2.values().forEach(var1x -> {
            for (int var2x = 0; var2x < 15; var2x++) {
                for (int var3x = 13; var3x >= 0; var3x--) {
                    var1x[var2x * var1 + var3x] = var1x[var2x * var1 + var3x] + var1x[var2x * var1 + var3x + 1];
                }
            }
        });
        this.ㅤࣦࣵࣥ.ㅤ࣭ࣩࣶ.clear();
        Reference2ObjectOpenHashMap var16 = new Reference2ObjectOpenHashMap();
        ObjectIterator var17 = this.ㅤࣦࣵࣥ.ㅤ࣭ࣤࣳ.values().iterator();

        while (var17.hasNext()) {
            Provider.ㅤ࣯ࣩࣥ var19 = (Provider.ㅤ࣯ࣩࣥ)var17.next();
            GridNode var21 = this.ㅤࣦࣵࣥ.ㅤࣺ࣬ࣾ(var19.pos().dimension());
            int var22;
            long[] var23 = (var22 = var19.tier()) < 0 ? null : (long[])var2.get(var21);
            BigInteger var9 = BigInteger.ZERO;
            double var10 = 0.0;

            for (Provider.Unit var13 : var19.units()) {
                long var14 = var23 != null && var13.tier() >= 0 && var13.tier() <= 14 ? var23[var22 * var1 + var13.tier()] : 1L;
                BigInteger var25 = var13.capacity().multiply(BigInteger.valueOf(var13.count())).multiply(BigInteger.valueOf(var14));
                var9 = var9.add(var25);
                var10 += var25.doubleValue() * var13.loss();
            }

            this.ㅤࣦࣵࣥ.ㅤ࣭ࣩࣶ.put(var19.pos(), var9);
            if (var22 >= 0) {
                var21.ㅤࣺ࣬ࣾ(var22, var19.throughput());
                if (var9.signum() > 0) {
                    var21.ㅤ࣯ࣴ࣪(var22, U126.hi(var9), U126.lo(var9));
                    double[] var24;
                    double[] var10000 = var24 = (double[])var16.computeIfAbsent(var21, var0 -> new double[30]);
                    var10000[var22 << 1] = var10000[var22 << 1] + var10;
                    var24[var22 << 1 | 1] = var24[var22 << 1 | 1] + var9.doubleValue();
                }
            }
        }

        var16.forEach((var0, var1x) -> {
            for (int var2x = 0; var2x < 15; var2x++) {
                if (var1x[var2x << 1 | 1] > 0.0) {
                    var0.ㅤࣺ࣬ࣾ(var2x, (int)Math.min(1000L, Math.round(var1x[var2x << 1] / var1x[var2x << 1 | 1])));
                }
            }
        });
        int var18 = 0;

        for (int var20 = this.ㅤࣺ࣬ࣾ.size(); var18 < var20; var18++) {
            ((GridNode)this.ㅤࣺ࣬ࣾ.get(var18)).ㅤࣱࣾࣧ();
        }
    }

    private void ㅤࣦࣨࣻ() {
        int var1 = 0;

        for (int var2 = this.ㅤࣺ࣬ࣾ.size(); var1 < var2; var1++) {
            ((GridNode)this.ㅤࣺ࣬ࣾ.get(var1)).ㅤࣦࣵࣥ(this.ㅤࣦࣵࣥ);
        }
    }

    private Reference2ObjectOpenHashMap<GridNode, Reference2ObjectOpenHashMap<GridNode, long[]>> ㅤ࣯ࣴ࣪() {
        Reference2ObjectOpenHashMap var1 = new Reference2ObjectOpenHashMap();
        ObjectIterator var2 = this.ㅤࣦࣵࣥ.ㅤࣰࣥࣳ.values().iterator();

        while (var2.hasNext()) {
            Provider.ㅤࣩࣸࣻ var3;
            if ((var3 = (Provider.ㅤࣩࣸࣻ)var2.next()).ㅤ࣮࣭ࣺ()) {
                GridNode var4 = this.ㅤࣦࣵࣥ.ㅤࣺ࣬ࣾ(var3.pos().dimension());
                GridNode var5 = this.ㅤࣦࣵࣥ.ㅤࣺ࣬ࣾ(var3.target());
                var4.ㅤࣶࣵࣤ = true;
                var5.ㅤࣶࣵࣤ = true;
                if (var4.ㅤࣱࣳࣥ.location().compareTo(var5.ㅤࣱࣳࣥ.location()) > 0) {
                    GridNode var6 = var4;
                    var4 = var5;
                    var5 = var6;
                }

                long[] var7;
                (var7 = (long[])((Reference2ObjectOpenHashMap)var1.computeIfAbsent(var4, var0 -> new Reference2ObjectOpenHashMap()))
                    .computeIfAbsent(var5, var0 -> new long[]{-1L, 0L}))[0] = Math.max(var7[0], var3.tier());
                var7[1] = U126.ㅤࣥࣼࣷ(var7[1], U126.ㅤࣱࣳࣥ(GTValues.V[var3.tier()], var3.amperage()));
            }
        }

        return var1;
    }

    private void ㅤࣱࣳࣥ() {
        int var1 = 0;

        for (int var2 = this.ㅤࣺ࣬ࣾ.size(); var1 < var2; var1++) {
            GridNode var3;
            if (!(var3 = (GridNode)this.ㅤࣺ࣬ࣾ.get(var1)).ㅤࣲࣦࣻ() && !var3.ㅤ࣭ࣤࣳ()) {
                this.ㅤࣦࣵࣥ.ㅤࣦࣵࣥ(var3.ㅤࣥࣼࣷ, var3.ㅤࣹࣳࣷ);
                var3.ㅤࣹ࣪ࣵ();
            }
        }
    }

    private void ㅤࣥࣼࣷ() {
        for (int var1 = this.ㅤࣺ࣬ࣾ.size() - 1; var1 >= 0; var1--) {
            GridNode var2;
            if (!(var2 = (GridNode)this.ㅤࣺ࣬ࣾ.get(var1)).ㅤࣶࣵࣤ && !var2.ㅤࣲࣦࣻ() && var2.ㅤ࣭ࣤࣳ()) {
                this.ㅤࣺ࣬ࣾ.remove(var1);
                this.ㅤࣦࣵࣥ.ㅤࣹࣦ࣪.remove(var2.ㅤࣱࣳࣥ);
                var2.ㅤࣲ࣮ࣤ = GridNode.ㅤ࣮࣭ࣺ;
                var2.ㅤ࣬ࣾࣨ = GridNode.ㅤࣺ࣬ࣾ;
                var2.ㅤࣩ࣭ࣨ = -1;
            }
        }
    }

    private void ㅤࣹࣳࣷ() {
        if (this.ㅤࣦࣵࣥ.ㅤࣱࣳࣥ != 0L || this.ㅤࣦࣵࣥ.ㅤࣥࣼࣷ != 0L) {
            GridNode var1 = null;
            int var2 = 0;

            for (int var3 = this.ㅤࣺ࣬ࣾ.size(); var2 < var3; var2++) {
                GridNode var4;
                if ((var4 = (GridNode)this.ㅤࣺ࣬ࣾ.get(var2)).ㅤࣲࣦࣻ() && (var1 == null || var4.ㅤࣥࣼࣷ() > var1.ㅤࣥࣼࣷ())) {
                    var1 = var4;
                }
            }

            if (var1 != null) {
                long var6 = this.ㅤࣦࣵࣥ.ㅤࣱࣳࣥ;
                long var7 = this.ㅤࣦࣵࣥ.ㅤࣥࣼࣷ;
                this.ㅤࣦࣵࣥ.ㅤࣱࣳࣥ = 0L;
                this.ㅤࣦࣵࣥ.ㅤࣥࣼࣷ = 0L;
                var1.ㅤࣦࣵࣥ(var6, var7, this.ㅤࣦࣵࣥ);
            }
        }
    }

    private void ㅤࣺ࣬ࣾ(Reference2ObjectOpenHashMap<GridNode, Reference2ObjectOpenHashMap<GridNode, long[]>> var1) {
        Reference2ObjectOpenHashMap var2 = new Reference2ObjectOpenHashMap(this.ㅤࣺ࣬ࣾ.size());
        ObjectArrayList var3 = new ObjectArrayList();
        var1.forEach((var3x, var4x) -> var4x.forEach((var4xx, var5x) -> {
            ㅤࣦࣨࣤ var6x = this.ㅤࣦࣵࣥ(var3x, var4xx);
            ㅤࣦࣨࣤ var7x = this.ㅤࣦࣵࣥ(var4xx, var3x);
            var6x.ㅤࣦࣵࣥ((int)var5x[0], var5x[1]);
            var7x.ㅤࣦࣵࣥ((int)var5x[0], var5x[1]);
            var6x.ㅤࣱࣳࣥ = var7x;
            var7x.ㅤࣱࣳࣥ = var6x;
            ((ObjectArrayList)var2.computeIfAbsent(var3x, var0 -> new ObjectArrayList())).add(var6x);
            ((ObjectArrayList)var2.computeIfAbsent(var4xx, var0 -> new ObjectArrayList())).add(var7x);
            var3.add(var6x);
            var3.add(var7x);
        }));
        this.ㅤࣦࣵࣥ(var3);
        this.ㅤࣦࣵࣥ.ㅤ࣮ࣽࣨ.clear();
        this.ㅤࣦࣵࣥ.ㅤ࣮ࣽࣨ.addAll(var3);
        this.ㅤ࣮࣭ࣺ = (ㅤࣦࣨࣤ[])var3.toArray(GridNode.ㅤ࣮࣭ࣺ);
        ObjectArrayList[] var7 = new ObjectArrayList[this.ㅤࣺ࣬ࣾ.size()];
        int var9 = 0;

        for (int var4 = this.ㅤࣺ࣬ࣾ.size(); var9 < var4; var9++) {
            GridNode var5;
            (var5 = (GridNode)this.ㅤࣺ࣬ࣾ.get(var9)).ㅤࣲࣦࣵ = var9;
            ObjectArrayList var6 = (ObjectArrayList)var2.get(var5);
            var5.ㅤࣲ࣮ࣤ = var6 == null ? GridNode.ㅤ࣮࣭ࣺ : (ㅤࣦࣨࣤ[])var6.toArray(GridNode.ㅤ࣮࣭ࣺ);
            var7[var9] = new ObjectArrayList();
        }

        this.ㅤࣦࣨࣻ = new ㅤࣦࣨࣤ[this.ㅤࣺ࣬ࣾ.size()][];
        ㅤࣦࣨࣤ[] var10 = this.ㅤ࣮࣭ࣺ;
        int var13 = this.ㅤ࣮࣭ࣺ.length;

        for (int var15 = 0; var15 < var13; var15++) {
            ㅤࣦࣨࣤ var16 = var10[var15];
            ObjectArrayList var8;
            (var8 = var7[var16.ㅤࣺ࣬ࣾ.ㅤࣲࣦࣵ]).add(var16);
        }

        for (int var11 = 0; var11 < this.ㅤࣦࣨࣻ.length; var11++) {
            ObjectArrayList var14 = var7[var11];
            this.ㅤࣦࣨࣻ[var11] = (ㅤࣦࣨࣤ[])var14.toArray(GridNode.ㅤ࣮࣭ࣺ);
        }

        int var12 = 0;

        while (var12 < this.ㅤ࣮࣭ࣺ.length) {
            this.ㅤ࣮࣭ࣺ[var12].ㅤ࣯ࣴ࣪ = var12++;
        }
    }

    private ㅤࣦࣨࣤ ㅤࣦࣵࣥ(GridNode var1, GridNode var2) {
        ㅤࣦࣨࣤ[] var3 = var1.ㅤࣲ࣮ࣤ;
        int var4 = var1.ㅤࣲ࣮ࣤ.length;

        for (int var5 = 0; var5 < var4; var5++) {
            ㅤࣦࣨࣤ var6;
            if ((var6 = var3[var5]).ㅤࣺ࣬ࣾ == var2) {
                return var6;
            }
        }

        ㅤࣦࣨࣤ var7 = new ㅤࣦࣨࣤ(var1, var2);
        ㅤࣦࣨࣤ var8;
        if ((var8 = (ㅤࣦࣨࣤ)this.ㅤࣦࣵࣥ.ㅤ࣫ࣼࣴ.remove(new ㅤࣦࣨࣤ.ㅤࣩࣸࣻ(var1.ㅤࣱࣳࣥ, var2.ㅤࣱࣳࣥ))) != null) {
            var7.ㅤࣦࣵࣥ(var8, GridClock.tick());
        }

        return var7;
    }

    private void ㅤࣦࣵࣥ(ObjectArrayList<ㅤࣦࣨࣤ> var1) {
        int var2 = GridClock.tick();
        this.ㅤࣦࣵࣥ.ㅤ࣫ࣼࣴ.values().removeIf(var1x -> var1x.ㅤ࣮࣭ࣺ(var2));
        ReferenceOpenHashSet var5 = new ReferenceOpenHashSet(var1);
        ObjectListIterator var3 = this.ㅤࣦࣵࣥ.ㅤ࣮ࣽࣨ.iterator();

        while (var3.hasNext()) {
            ㅤࣦࣨࣤ var4 = (ㅤࣦࣨࣤ)var3.next();
            if (!var5.contains(var4)) {
                var4.ㅤࣦࣵࣥ(var4.ㅤ࣮࣭ࣺ, 0L);
                if (!var4.ㅤ࣮࣭ࣺ(var2)) {
                    this.ㅤࣦࣵࣥ.ㅤ࣫ࣼࣴ.put(new ㅤࣦࣨࣤ.ㅤࣩࣸࣻ(var4.ㅤࣦࣵࣥ.ㅤࣱࣳࣥ, var4.ㅤࣺ࣬ࣾ.ㅤࣱࣳࣥ), var4);
                }
            }
        }
    }

    record ㅤࣩࣶࣤ(GridNode node, int tier) {
        ㅤࣩࣶࣤ(GridNode node, int tier) {
            this.node = node;
            this.tier = tier;
        }
    }

    record ㅤ࣯ࣩࣥ(ObjectOpenHashSet<ㅤࣦࣸ࣬.ㅤࣩࣸࣻ> bundles, ReferenceOpenHashSet<GridNode> nodes, ObjectOpenHashSet<ㅤࣦࣸ࣬.ㅤࣩࣶࣤ> sources) {
        ㅤ࣯ࣩࣥ(ObjectOpenHashSet<ㅤࣦࣸ࣬.ㅤࣩࣸࣻ> bundles, ReferenceOpenHashSet<GridNode> nodes, ObjectOpenHashSet<ㅤࣦࣸ࣬.ㅤࣩࣶࣤ> sources) {
            this.bundles = bundles;
            this.nodes = nodes;
            this.sources = sources;
        }
    }

    record ㅤࣩࣸࣻ(GridNode a, GridNode b, long tier, long budget) {
        ㅤࣩࣸࣻ(GridNode a, GridNode b, long tier, long budget) {
            this.a = a;
            this.b = b;
            this.tier = tier;
            this.budget = budget;
        }
    }
}
