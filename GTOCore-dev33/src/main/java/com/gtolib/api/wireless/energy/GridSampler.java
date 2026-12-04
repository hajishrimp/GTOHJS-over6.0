package com.gtolib.api.wireless.energy;

import com.gtolib.ㅤࣧࣨࣧ;
import com.gtolib.ㅤࣦࣨࣤ;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import it.unimi.dsi.fastutil.objects.ObjectListIterator;
import it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap;
import it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap;
import java.util.Arrays;
import java.util.List;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

public final class GridSampler {
    public static final int ㅤࣦࣵࣥ = 20;
    private static final double ㅤࣺ࣬ࣾ = 0.5;
    private static final int ㅤ࣮࣭ࣺ = 60;
    private static final float[] ㅤࣦࣨࣻ = new float[0];
    private static final Reference2ObjectOpenHashMap<EnergyAccount, GridSampler> ㅤ࣯ࣴ࣪ = new Reference2ObjectOpenHashMap();
    private static int ㅤࣱࣳࣥ;
    private final EnergyAccount ㅤࣥࣼࣷ;
    private final Reference2ObjectOpenHashMap<ResourceKey<Level>, NodeDetail> ㅤࣹࣳࣷ = new Reference2ObjectOpenHashMap();
    private int ㅤࣲ࣯ࣣ;
    private int ㅤࣲࣦࣻ = -2147483648;
    private int ㅤ࣭ࣤࣳ = -1;
    private int ㅤࣰࣥࣳ = -1;
    private int ㅤ࣭ࣩࣶ = -1;
    private int ㅤࣹࣦ࣪;
    private GridNode[] ㅤࣲࣶࣥ = GridNode.ㅤࣦࣨࣻ;
    private ㅤࣦࣨࣤ[] ㅤࣩࣴࣻ = GridNode.ㅤ࣮࣭ࣺ;
    private ㅤࣦࣨࣤ[] ㅤ࣮ࣽࣨ = GridNode.ㅤ࣮࣭ࣺ;
    private float[] ㅤࣹ࣪ࣵ = ㅤࣦࣨࣻ;
    private float[] ㅤ࣫ࣼࣴ = ㅤࣦࣨࣻ;
    private float[] ㅤࣱࣾࣧ = ㅤࣦࣨࣻ;
    private float[] ㅤࣰࣶࣷ = ㅤࣦࣨࣻ;
    private float ㅤࣩ࣭ࣨ;
    private int ㅤ࣬ࣾࣨ;
    private double ㅤࣲ࣮ࣤ;
    private double ㅤࣶࣵࣤ;
    private GridView.TopologyView ㅤࣲࣦࣵ = GridView.TopologyView.ㅤࣦࣵࣥ;
    private GridView.LiveView ㅤࣶࣾࣷ = GridView.LiveView.ㅤࣦࣵࣥ;
    private GridView.Summary ㅤ࣬ࣻࣤ = GridView.Summary.EMPTY;

    private GridSampler(EnergyAccount var1) {
        this.ㅤࣥࣼࣷ = var1;
    }

    public static GridSampler acquire(EnergyAccount var0) {
        GridSampler var1;
        if ((var1 = (GridSampler)ㅤ࣯ࣴ࣪.get(var0)) == null) {
            var1 = new GridSampler(var0);
            ㅤ࣯ࣴ࣪.put(var0, var1);
        }

        var1.ㅤࣲ࣯ࣣ++;
        return var1;
    }

    public void ㅤࣦࣵࣥ() {
        if (this.ㅤࣲ࣯ࣣ > 0) {
            if (--this.ㅤࣲ࣯ࣣ == 0) {
                ㅤ࣯ࣴ࣪.remove(this.ㅤࣥࣼࣷ, this);
            }
        }
    }

    @Nullable
    static GridSampler ㅤࣺ࣬ࣾ(EnergyAccount var0) {
        return (GridSampler)ㅤ࣯ࣴ࣪.get(var0);
    }

    static void ㅤࣺ࣬ࣾ() {
        ㅤ࣯ࣴ࣪.clear();
    }

    public void sample(long var1) {
        this.ㅤ࣮࣭ࣺ();
    }

    public void ㅤ࣮࣭ࣺ() {
        int var1 = GridClock.tick();
        boolean var2;
        if ((var2 = this.ㅤࣲࣦࣻ == -2147483648 || var1 < this.ㅤࣲࣦࣻ) || var1 - this.ㅤࣲࣦࣻ >= 20) {
            int var3 = var2 ? 20 : var1 - this.ㅤࣲࣦࣻ;
            if (this.ㅤࣲ࣯ࣣ()) {
                this.ㅤ࣭ࣤࣳ();
            }

            this.ㅤࣦࣵࣥ(var1, var3, var2);
            this.ㅤࣺ࣬ࣾ(var1, var3, var2);
            this.ㅤࣰࣥࣳ();
            this.ㅤࣦࣵࣥ(var3, var2);
            this.ㅤࣲࣦࣻ = var1;
            this.ㅤࣦࣵࣥ(var1);
        }
    }

    public EnergyAccount ㅤࣦࣨࣻ() {
        return this.ㅤࣥࣼࣷ;
    }

    public GridView.TopologyView topology() {
        return this.ㅤࣲࣦࣵ;
    }

    public GridView.LiveView live() {
        return this.ㅤࣶࣾࣷ;
    }

    public GridView.Summary summary() {
        return this.ㅤ࣬ࣻࣤ;
    }

    public NodeDetail detail(ResourceKey<Level> var1) {
        var1 = GridBody.of(var1);
        int var2 = GridClock.tick();
        NodeDetail var3;
        if ((var3 = (NodeDetail)this.ㅤࣹࣳࣷ.get(var1)) != null && var2 >= var3.ㅤࣺ࣬ࣾ && var2 - var3.ㅤࣺ࣬ࣾ < 20) {
            var3.ㅤ࣮࣭ࣺ = var2;
            return var3;
        } else {
            (var3 = NodeDetail.ㅤࣦࣵࣥ(this.ㅤࣥࣼࣷ, this, var1)).ㅤ࣮࣭ࣺ = var2;
            this.ㅤࣹࣳࣷ.put(var1, var3);
            return var3;
        }
    }

    int ㅤࣹࣳࣷ() {
        return this.ㅤࣲࣦࣻ;
    }

    private void ㅤࣦࣵࣥ(int var1) {
        if (!this.ㅤࣹࣳࣷ.isEmpty()) {
            ObjectIterator var2 = this.ㅤࣹࣳࣷ.values().iterator();

            while (var2.hasNext()) {
                int var3;
                if ((var3 = var1 - ((NodeDetail)var2.next()).ㅤ࣮࣭ࣺ) < 0 || var3 > 60) {
                    var2.remove();
                }
            }
        }
    }

    private boolean ㅤࣲ࣯ࣣ() {
        return this.ㅤࣥࣼࣷ.ㅤ࣮࣭ࣺ != this.ㅤ࣭ࣤࣳ || this.ㅤࣥࣼࣷ.ㅤࣲࣶࣥ.size() != this.ㅤࣰࣥࣳ || this.ㅤࣥࣼࣷ.ㅤ࣮ࣽࣨ.size() != this.ㅤ࣭ࣩࣶ || this.ㅤࣲࣦࣻ() != this.ㅤࣹࣦ࣪;
    }

    private int ㅤࣲࣦࣻ() {
        int var1 = 1;
        ObjectArrayList var2 = this.ㅤࣥࣼࣷ.ㅤࣲࣶࣥ;
        int var3 = 0;

        for (int var4 = var2.size(); var3 < var4; var3++) {
            GridNode var5 = (GridNode)var2.get(var3);
            var1 = var1 * 31 + (var5.ㅤࣩ࣭ࣨ << 8 | var5.ㅤࣰࣥࣳ & 0xFF);
        }

        return var1;
    }

    private void ㅤ࣭ࣤࣳ() {
        ObjectArrayList var1 = this.ㅤࣥࣼࣷ.ㅤࣲࣶࣥ;
        int var2 = Math.min(this.ㅤࣥࣼࣷ.ㅤࣲࣶࣥ.size(), 128);
        boolean var3 = var1.size() > var2;
        this.ㅤࣲࣶࣥ = new GridNode[var2];
        Reference2IntOpenHashMap var4;
        (var4 = new Reference2IntOpenHashMap(var2)).defaultReturnValue(-1);

        for (int var5 = 0; var5 < var2; var5++) {
            this.ㅤࣲࣶࣥ[var5] = (GridNode)var1.get(var5);
            var4.put(this.ㅤࣲࣶࣥ[var5], var5);
        }

        var3 |= this.ㅤࣦࣵࣥ(var4);
        ObjectArrayList var11 = new ObjectArrayList(this.ㅤࣩࣴࣻ.length);
        ㅤࣦࣨࣤ[] var6 = this.ㅤࣩࣴࣻ;
        int var7 = this.ㅤࣩࣴࣻ.length;

        for (int var8 = 0; var8 < var7; var8++) {
            ㅤࣦࣨࣤ var9 = var6[var8];
            var11.add(new GridView.LineInfo(var4.getInt(var9.ㅤࣦࣵࣥ), var4.getInt(var9.ㅤࣺ࣬ࣾ), var9.ㅤ࣮࣭ࣺ, var9.ㅤࣦࣨࣻ));
        }

        this.ㅤࣲࣦࣵ = new GridView.TopologyView(++ㅤࣱࣳࣥ, var3, this.ㅤࣺ࣬ࣾ(var4), var11);
        this.ㅤࣹ࣪ࣵ = new float[var2];
        this.ㅤ࣫ࣼࣴ = new float[var2];
        this.ㅤࣱࣾࣧ = new float[this.ㅤࣩࣴࣻ.length];
        this.ㅤࣰࣶࣷ = new float[this.ㅤࣩࣴࣻ.length];
        this.ㅤ࣭ࣤࣳ = this.ㅤࣥࣼࣷ.ㅤ࣮࣭ࣺ;
        this.ㅤࣰࣥࣳ = var1.size();
        this.ㅤ࣭ࣩࣶ = this.ㅤࣥࣼࣷ.ㅤ࣮ࣽࣨ.size();
        this.ㅤࣹࣦ࣪ = this.ㅤࣲࣦࣻ();
    }

    private boolean ㅤࣦࣵࣥ(Reference2IntOpenHashMap<GridNode> var1) {
        ObjectArrayList var2 = new ObjectArrayList();
        boolean var3 = false;
        ObjectListIterator var4 = this.ㅤࣥࣼࣷ.ㅤ࣮ࣽࣨ.iterator();

        while (var4.hasNext()) {
            ㅤࣦࣨࣤ var5;
            if ((var5 = (ㅤࣦࣨࣤ)var4.next()).ㅤࣱࣳࣥ != null) {
                int var6 = var1.getInt(var5.ㅤࣦࣵࣥ);
                int var7 = var1.getInt(var5.ㅤࣺ࣬ࣾ);
                if (var6 >= 0 && var7 >= 0 && var6 <= var7) {
                    if (var2.size() >= 256) {
                        var3 = true;
                    } else {
                        var2.add(var5);
                    }
                } else {
                    var3 |= var6 < 0 || var7 < 0;
                }
            }
        }

        this.ㅤࣩࣴࣻ = (ㅤࣦࣨࣤ[])var2.toArray(GridNode.ㅤ࣮࣭ࣺ);
        this.ㅤ࣮ࣽࣨ = new ㅤࣦࣨࣤ[this.ㅤࣩࣴࣻ.length];

        for (int var8 = 0; var8 < this.ㅤࣩࣴࣻ.length; var8++) {
            this.ㅤ࣮ࣽࣨ[var8] = this.ㅤࣩࣴࣻ[var8].ㅤࣱࣳࣥ;
        }

        return var3;
    }

    private List<GridView.NodeInfo> ㅤࣺ࣬ࣾ(Reference2IntOpenHashMap<GridNode> var1) {
        int var2;
        int[] var3 = new int[var2 = this.ㅤࣲࣶࣥ.length];
        int[] var4 = new int[var2];
        int[] var5 = new int[var2];
        int[] var6 = new int[var2];
        Arrays.fill(var4, -1);
        Arrays.fill(var5, -1);
        ObjectIterator var7 = this.ㅤࣥࣼࣷ.ㅤ࣭ࣤࣳ.values().iterator();

        while (var7.hasNext()) {
            Provider.ㅤ࣯ࣩࣥ var8 = (Provider.ㅤ࣯ࣩࣥ)var7.next();
            int var9;
            if ((var9 = this.ㅤࣦࣵࣥ(var1, var8.pos().dimension())) >= 0) {
                var3[var9]++;
                var4[var9] = Math.max(var4[var9], var8.tier());
                var5[var9] = Math.max(var5[var9], var8.ㅤ࣮࣭ࣺ());
            }
        }

        var7 = this.ㅤࣥࣼࣷ.ㅤࣰࣥࣳ.values().iterator();

        while (var7.hasNext()) {
            Provider.ㅤࣩࣸࣻ var12 = (Provider.ㅤࣩࣸࣻ)var7.next();
            int var14;
            if ((var14 = this.ㅤࣦࣵࣥ(var1, var12.pos().dimension())) >= 0) {
                var6[var14]++;
            }
        }

        ObjectArrayList var11 = new ObjectArrayList(var2);

        for (int var13 = 0; var13 < var2; var13++) {
            GridNode var15 = this.ㅤࣲࣶࣥ[var13];
            var11.add(new GridView.NodeInfo(var15.ㅤࣱࣳࣥ, var15.ㅤࣰࣥࣳ, var15.ㅤࣩ࣭ࣨ, (float)var15.ㅤࣥࣼࣷ(), var3[var13], var4[var13], var5[var13], var6[var13]));
        }

        return var11;
    }

    private int ㅤࣦࣵࣥ(Reference2IntOpenHashMap<GridNode> var1, ResourceKey<Level> var2) {
        GridNode var3;
        return (var3 = (GridNode)this.ㅤࣥࣼࣷ.ㅤࣹࣦ࣪.get(GridBody.of(var2))) == null ? -1 : var1.getInt(var3);
    }

    private void ㅤࣦࣵࣥ(int var1, int var2, boolean var3) {
        float var4 = 0.0F;
        int var5 = 0;

        for (int var6 = 0; var6 < this.ㅤࣩࣴࣻ.length; var6++) {
            float var7 = this.ㅤࣦࣵࣥ(this.ㅤࣩࣴࣻ[var6], var1, var2, var3);
            float var8 = this.ㅤࣦࣵࣥ(this.ㅤ࣮ࣽࣨ[var6], var1, var2, var3);
            this.ㅤࣱࣾࣧ[var6] = var7;
            this.ㅤࣰࣶࣷ[var6] = var8;
            if ((var7 = Math.max(var7, var8)) > 0.0F) {
                var5++;
            }

            var4 = Math.max(var4, var7);
        }

        this.ㅤࣩ࣭ࣨ = var4;
        this.ㅤ࣬ࣾࣨ = var5;
    }

    private float ㅤࣦࣵࣥ(ㅤࣦࣨࣤ var1, int var2, int var3, boolean var4) {
        double var5 = var1.ㅤࣦࣵࣥ(var2);
        if (!var4 && var1.ㅤࣹࣦ࣪ == this.ㅤࣲࣦࣻ) {
            var5 += U126.ㅤࣺ࣬ࣾ(var1.ㅤࣲࣦࣻ, var1.ㅤ࣭ࣤࣳ, var1.ㅤࣰࣥࣳ, var1.ㅤ࣭ࣩࣶ) / var3;
        }

        double var7 = var4 ? var5 : var5 * 0.5 + 0.5 * var1.ㅤࣲࣶࣥ;
        float var9 = (var4 ? var5 : var5 * 0.5 + 0.5 * var1.ㅤࣲࣶࣥ) < 1.0 ? 0.0F : (float)var7;
        var1.ㅤࣰࣥࣳ = var1.ㅤࣲࣦࣻ;
        var1.ㅤ࣭ࣩࣶ = var1.ㅤ࣭ࣤࣳ;
        var1.ㅤࣹࣦ࣪ = var2;
        var1.ㅤࣲࣶࣥ = var9;
        return var9;
    }

    private void ㅤࣺ࣬ࣾ(int var1, int var2, boolean var3) {
        for (int var4 = 0; var4 < this.ㅤࣲࣶࣥ.length; var4++) {
            GridNode var5 = this.ㅤࣲࣶࣥ[var4];
            long var6 = Math.max(0L, var5.ㅤࣥࣼࣷ);
            long var8 = var5.ㅤࣥࣼࣷ < 0L ? 0L : var5.ㅤࣹࣳࣷ;
            double var10 = 0.0;
            if (!var3 && var5.ㅤࣼࣨࣽ == this.ㅤࣲࣦࣻ) {
                var10 = U126.ㅤ࣮࣭ࣺ(var6, var8, var5.ㅤࣥࣨࣻ, var5.ㅤ࣯ࣸࣨ) / var2 * 0.5 + 0.5 * var5.ㅤࣣࣸࣴ;
            }

            float var12 = Math.abs(var10) < 1.0 ? 0.0F : (float)var10;
            var5.ㅤࣥࣨࣻ = var6;
            var5.ㅤ࣯ࣸࣨ = var8;
            var5.ㅤࣼࣨࣽ = var1;
            var5.ㅤࣣࣸࣴ = var12;
            this.ㅤࣹ࣪ࣵ[var4] = (float)U126.ㅤ࣯ࣴ࣪(var6, var8);
            this.ㅤ࣫ࣼࣴ[var4] = var12;
        }
    }

    private void ㅤࣰࣥࣳ() {
        GridView.LiveView var1 = this.ㅤࣶࣾࣷ;
        if (this.ㅤࣶࣾࣷ.topologyRevision() != this.ㅤࣲࣦࣵ.ㅤࣦࣵࣥ()
            || var1.ㅤ࣮࣭ࣺ() != this.ㅤࣩ࣭ࣨ
            || !Arrays.equals(this.ㅤࣹ࣪ࣵ, var1.ㅤࣦࣨࣻ())
            || !Arrays.equals(this.ㅤ࣫ࣼࣴ, var1.ㅤ࣯ࣴ࣪())
            || !Arrays.equals(this.ㅤࣱࣾࣧ, var1.ㅤࣱࣳࣥ())
            || !Arrays.equals(this.ㅤࣰࣶࣷ, var1.ㅤࣥࣼࣷ())) {
            this.ㅤࣶࣾࣷ = new GridView.LiveView(
                ++ㅤࣱࣳࣥ,
                this.ㅤࣲࣦࣵ.ㅤࣦࣵࣥ(),
                (float[])this.ㅤࣹ࣪ࣵ.clone(),
                (float[])this.ㅤ࣫ࣼࣴ.clone(),
                (float[])this.ㅤࣱࣾࣧ.clone(),
                (float[])this.ㅤࣰࣶࣷ.clone(),
                this.ㅤࣩ࣭ࣨ
            );
        }
    }

    private void ㅤࣦࣵࣥ(int var1, boolean var2) {
        double var3 = this.ㅤࣥࣼࣷ.totalStorageDouble();
        double var5 = this.ㅤࣥࣼࣷ.ㅤࣲࣶࣥ();
        double var7 = var2 ? 0.0 : 0.5 * ((var3 - this.ㅤࣲ࣮ࣤ) / var1) + 0.5 * this.ㅤࣶࣵࣤ;
        this.ㅤࣶࣵࣤ = Math.abs(var7) < 1.0 ? 0.0 : var7;
        this.ㅤࣲ࣮ࣤ = var3;
        EnergyStats var10 = this.ㅤࣥࣼࣷ.ㅤ࣮࣭ࣺ();
        var2 = GridClock.second();
        double[] var14 = ㅤࣧࣨࣧ.ㅤࣦࣵࣥ(var10, 0, var2);
        double[] var8 = ㅤࣧࣨࣧ.ㅤࣦࣵࣥ(var10, 1, var2);
        double[] var11 = ㅤࣧࣨࣧ.ㅤࣦࣵࣥ(var10, 2, var2);
        var2 = this.ㅤࣥࣼࣷ.ㅤ࣮ࣽࣨ.size() >> 1;
        GridView.Summary var9 = this.ㅤ࣬ࣻࣤ;
        if (this.ㅤ࣬ࣻࣤ == GridView.Summary.EMPTY
            || var9.stored() != var3
            || var9.capacity() != var5
            || var9.storageDelta() != this.ㅤࣶࣵࣤ
            || var9.nodes() != this.ㅤࣥࣼࣷ.ㅤࣲࣶࣥ.size()
            || var9.lines() != var2
            || var9.activeLines() != this.ㅤ࣬ࣾࣨ
            || var9.truncated() != this.ㅤࣲࣦࣵ.ㅤࣺ࣬ࣾ()
            || !Arrays.equals(var9.input(), var14)
            || !Arrays.equals(var9.output(), var8)
            || !Arrays.equals(var9.loss(), var11)) {
            this.ㅤ࣬ࣻࣤ = new GridView.Summary(++ㅤࣱࣳࣥ, var3, var5, this.ㅤࣶࣵࣤ, this.ㅤࣥࣼࣷ.ㅤࣲࣶࣥ.size(), var2, this.ㅤ࣬ࣾࣨ, this.ㅤࣲࣦࣵ.ㅤࣺ࣬ࣾ(), var14, var8, var11);
        }
    }
}
