package com.gtolib.api.wireless.energy;

import com.gregtechceu.gtceu.uipro.data.UICodecs;
import com.gto.datasynclib.datastream.codec.ByteBufCodecs;
import com.gto.datasynclib.datastream.codec.StreamCodec;
import com.gto.datasynclib.util.ByteBufCodecExtends;
import com.gtolib.api.data.Dimension;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import it.unimi.dsi.fastutil.objects.ObjectListIterator;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

public final class GridView {
    public static final int ㅤࣦࣵࣥ = 128;
    public static final int ㅤࣺ࣬ࣾ = 256;
    public static final int ㅤ࣮࣭ࣺ = 4;
    private static final Dimension[] ㅤࣲ࣯ࣣ = ㅤࣦࣵࣥ();
    public static final StreamCodec<FriendlyByteBuf, ResourceKey<Level>> ㅤࣦࣨࣻ = StreamCodec.of((var0, var1) -> {
        int var2 = dimRef(var1);
        var0.writeVarInt(var2);
        if (var2 == 0) {
            ByteBufCodecExtends.RESOURCE_LOCATION_CODEC.encode(var0, var1.location());
        }
    }, var0 -> {
        int var1;
        if ((var1 = var0.readVarInt()) != 0) {
            ResourceKey var2;
            return (var2 = dimension(var1)) != null ? var2 : Level.OVERWORLD;
        } else {
            return ResourceKey.create(Registries.DIMENSION, (ResourceLocation)ByteBufCodecExtends.RESOURCE_LOCATION_CODEC.decode(var0));
        }
    });
    private static final StreamCodec<FriendlyByteBuf, Integer> ㅤࣲࣦࣻ = StreamCodec.convert(ByteBufCodecs.BYTE, Integer::byteValue, Byte::intValue);
    private static final StreamCodec<FriendlyByteBuf, Integer> ㅤ࣭ࣤࣳ = StreamCodec.convert(
        ByteBufCodecs.SHORT, var0 -> (short)Math.min(32767, var0), var0 -> Math.max(0, var0)
    );
    public static final StreamCodec<FriendlyByteBuf, GridView.NodeInfo> ㅤ࣯ࣴ࣪ = StreamCodec.composite(
        ㅤࣦࣨࣻ,
        GridView.NodeInfo::dimension,
        ㅤࣲࣦࣻ,
        GridView.NodeInfo::tier,
        ㅤࣲࣦࣻ,
        GridView.NodeInfo::reachTier,
        ByteBufCodecs.FLOAT,
        GridView.NodeInfo::capacity,
        ㅤ࣭ࣤࣳ,
        GridView.NodeInfo::towers,
        ㅤࣲࣦࣻ,
        GridView.NodeInfo::topTowerTier,
        ㅤࣲࣦࣻ,
        GridView.NodeInfo::unitTier,
        ㅤ࣭ࣤࣳ,
        GridView.NodeInfo::relays,
        (var0, var1, var2, var3, var4, var5, var6, var7) -> new GridView.NodeInfo(
            var0,
            ProviderRegistry.ㅤࣦࣵࣥ(var1),
            ProviderRegistry.ㅤࣦࣵࣥ(var2),
            Math.max(0.0F, var3),
            var4,
            ProviderRegistry.ㅤࣦࣵࣥ(var5),
            ProviderRegistry.ㅤࣦࣵࣥ(var6),
            var7
        )
    );
    public static final StreamCodec<FriendlyByteBuf, GridView.LineInfo> ㅤࣱࣳࣥ = StreamCodec.composite(
        ㅤ࣭ࣤࣳ,
        GridView.LineInfo::a,
        ㅤ࣭ࣤࣳ,
        GridView.LineInfo::b,
        ㅤࣲࣦࣻ,
        GridView.LineInfo::tier,
        ByteBufCodecs.LONG,
        GridView.LineInfo::budget,
        (var0, var1, var2, var3) -> new GridView.LineInfo(var0, var1, ProviderRegistry.ㅤࣺ࣬ࣾ(var2), Math.max(0L, var3))
    );
    public static final StreamCodec<FriendlyByteBuf, GridView.TopologyView> ㅤࣥࣼࣷ = StreamCodec.composite(
        ByteBufCodecs.VAR_INT,
        GridView.TopologyView::ㅤࣦࣵࣥ,
        ByteBufCodecs.BOOL,
        GridView.TopologyView::ㅤࣺ࣬ࣾ,
        UICodecs.list(ㅤ࣯ࣴ࣪, 128),
        GridView.TopologyView::ㅤ࣮࣭ࣺ,
        UICodecs.list(ㅤࣱࣳࣥ, 256),
        GridView.TopologyView::lines,
        GridView.TopologyView::ㅤࣦࣵࣥ
    );
    public static final StreamCodec<FriendlyByteBuf, GridView.LiveView> ㅤࣹࣳࣷ = StreamCodec.composite(
        ByteBufCodecs.VAR_INT,
        GridView.LiveView::ㅤࣦࣵࣥ,
        ByteBufCodecs.VAR_INT,
        GridView.LiveView::topologyRevision,
        UICodecs.floats(128),
        GridView.LiveView::ㅤࣦࣨࣻ,
        UICodecs.floats(128),
        GridView.LiveView::ㅤ࣯ࣴ࣪,
        UICodecs.floats(256),
        GridView.LiveView::ㅤࣱࣳࣥ,
        UICodecs.floats(256),
        GridView.LiveView::ㅤࣥࣼࣷ,
        ByteBufCodecs.FLOAT,
        GridView.LiveView::ㅤ࣮࣭ࣺ,
        GridView.LiveView::new
    );

    private GridView() {
    }

    public static int clampWindow(int var0) {
        return Math.max(0, Math.min(3, var0));
    }

    public static int dimRef(@Nullable ResourceKey<Level> var0) {
        if (var0 == null) {
            return 0;
        }

        Dimension var1;
        return (var1 = Dimension.get(var0)) == null ? 0 : var1.ㅤࣥࣼࣷ() + 1;
    }

    @Nullable
    public static ResourceKey<Level> dimension(int var0) {
        return --var0 >= 0 && var0 < ㅤࣲ࣯ࣣ.length && ㅤࣲ࣯ࣣ[var0] != null ? ㅤࣲ࣯ࣣ[var0].ㅤࣹࣳࣷ() : null;
    }

    private static Dimension[] ㅤࣦࣵࣥ() {
        int var0 = -1;
        ObjectListIterator var1 = Dimension.all().iterator();

        while (var1.hasNext()) {
            Dimension var2 = (Dimension)var1.next();
            var0 = Math.max(var0, var2.ㅤࣥࣼࣷ());
        }

        Dimension[] var4 = new Dimension[var0 + 1];
        ObjectListIterator var5 = Dimension.all().iterator();

        while (var5.hasNext()) {
            Dimension var3 = (Dimension)var5.next();
            var4[var3.ㅤࣥࣼࣷ()] = var3;
        }

        return var4;
    }

    public record LineInfo(int a, int b, int tier, long budget) {
        public LineInfo(int a, int b, int tier, long budget) {
            this.a = a;
            this.b = b;
            this.tier = tier;
            this.budget = budget;
        }
    }

    public static final class LiveView {
        private static final float[] ㅤࣺ࣬ࣾ = new float[0];
        public static final GridView.LiveView ㅤࣦࣵࣥ = new GridView.LiveView(0, 0, ㅤࣺ࣬ࣾ, ㅤࣺ࣬ࣾ, ㅤࣺ࣬ࣾ, ㅤࣺ࣬ࣾ, 0.0F);
        private final int ㅤ࣮࣭ࣺ;
        private final int ㅤࣦࣨࣻ;
        private final float[] ㅤ࣯ࣴ࣪;
        private final float[] ㅤࣱࣳࣥ;
        private final float[] ㅤࣥࣼࣷ;
        private final float[] ㅤࣹࣳࣷ;
        private final float ㅤࣲ࣯ࣣ;

        public LiveView(int var1, int var2, float[] var3, float[] var4, float[] var5, float[] var6, float var7) {
            this.ㅤ࣮࣭ࣺ = var1;
            this.ㅤࣦࣨࣻ = var2;
            this.ㅤ࣯ࣴ࣪ = var3;
            this.ㅤࣱࣳࣥ = var4;
            this.ㅤࣥࣼࣷ = var5;
            this.ㅤࣹࣳࣷ = var6;
            this.ㅤࣲ࣯ࣣ = var7;
        }

        public int ㅤࣦࣵࣥ() {
            return this.ㅤ࣮࣭ࣺ;
        }

        public int topologyRevision() {
            return this.ㅤࣦࣨࣻ;
        }

        public float ㅤࣦࣵࣥ(int var1) {
            return var1 >= 0 && var1 < this.ㅤ࣯ࣴ࣪.length ? this.ㅤ࣯ࣴ࣪[var1] : 0.0F;
        }

        public float ㅤࣺ࣬ࣾ(int var1) {
            return var1 >= 0 && var1 < this.ㅤࣱࣳࣥ.length ? this.ㅤࣱࣳࣥ[var1] : 0.0F;
        }

        public float ㅤ࣮࣭ࣺ(int var1) {
            return var1 >= 0 && var1 < this.ㅤࣥࣼࣷ.length ? this.ㅤࣥࣼࣷ[var1] : 0.0F;
        }

        public float ㅤࣦࣨࣻ(int var1) {
            return var1 >= 0 && var1 < this.ㅤࣹࣳࣷ.length ? this.ㅤࣹࣳࣷ[var1] : 0.0F;
        }

        public float ㅤ࣮࣭ࣺ() {
            return this.ㅤࣲ࣯ࣣ;
        }

        float[] ㅤࣦࣨࣻ() {
            return this.ㅤ࣯ࣴ࣪;
        }

        float[] ㅤ࣯ࣴ࣪() {
            return this.ㅤࣱࣳࣥ;
        }

        float[] ㅤࣱࣳࣥ() {
            return this.ㅤࣥࣼࣷ;
        }

        float[] ㅤࣥࣼࣷ() {
            return this.ㅤࣹࣳࣷ;
        }
    }

    public record NodeInfo(ResourceKey<Level> dimension, int tier, int reachTier, float capacity, int towers, int topTowerTier, int unitTier, int relays) {
        public NodeInfo(ResourceKey<Level> dimension, int tier, int reachTier, float capacity, int towers, int topTowerTier, int unitTier, int relays) {
            this.dimension = dimension;
            this.tier = tier;
            this.reachTier = reachTier;
            this.capacity = capacity;
            this.towers = towers;
            this.topTowerTier = topTowerTier;
            this.unitTier = unitTier;
            this.relays = relays;
        }
    }

    public record Summary(int revision, double stored, double capacity, double storageDelta, int nodes, int lines, int activeLines, boolean truncated, double[] input, double[] output, double[] loss) {
        public static final GridView.Summary EMPTY = new GridView.Summary(0, 0.0, 0.0, 0.0, 0, 0, 0, false, new double[4], new double[4], new double[4]);

        public Summary(int revision, double stored, double capacity, double storageDelta, int nodes, int lines, int activeLines, boolean truncated, double[] input, double[] output, double[] loss) {
            this.revision = revision;
            this.stored = stored;
            this.capacity = capacity;
            this.storageDelta = storageDelta;
            this.nodes = nodes;
            this.lines = lines;
            this.activeLines = activeLines;
            this.truncated = truncated;
            this.input = input;
            this.output = output;
            this.loss = loss;
        }

        public boolean ㅤࣦࣵࣥ() {
            return this.nodes == 0;
        }

        public double ㅤࣦࣵࣥ(int var1) {
            return this.input[GridView.clampWindow(var1)];
        }

        public double ㅤࣺ࣬ࣾ(int var1) {
            return this.output[GridView.clampWindow(var1)];
        }

        public double ㅤ࣮࣭ࣺ(int var1) {
            return this.loss[GridView.clampWindow(var1)];
        }

        public double ㅤࣦࣨࣻ(int var1) {
            var1 = GridView.clampWindow(var1);
            return this.input[var1] - this.output[var1] - this.loss[var1];
        }
    }

    public static final class TopologyView {
        public static final GridView.TopologyView ㅤࣦࣵࣥ = new GridView.TopologyView(0, false, Collections.emptyList(), Collections.emptyList());
        private final int ㅤࣺ࣬ࣾ;
        private final boolean ㅤ࣮࣭ࣺ;
        private final List<GridView.NodeInfo> ㅤࣦࣨࣻ;
        private final List<GridView.LineInfo> ㅤ࣯ࣴ࣪;

        public TopologyView(int var1, boolean var2, List<GridView.NodeInfo> var3, List<GridView.LineInfo> var4) {
            this.ㅤࣺ࣬ࣾ = var1;
            this.ㅤ࣮࣭ࣺ = var2;
            this.ㅤࣦࣨࣻ = var3;
            this.ㅤ࣯ࣴ࣪ = var4;
        }

        public int ㅤࣦࣵࣥ() {
            return this.ㅤࣺ࣬ࣾ;
        }

        public boolean ㅤࣺ࣬ࣾ() {
            return this.ㅤ࣮࣭ࣺ;
        }

        public List<GridView.NodeInfo> ㅤ࣮࣭ࣺ() {
            return this.ㅤࣦࣨࣻ;
        }

        public List<GridView.LineInfo> lines() {
            return this.ㅤ࣯ࣴ࣪;
        }

        public int ㅤࣦࣵࣥ(@Nullable ResourceKey<Level> var1) {
            if (var1 == null) {
                return -1;
            }

            for (int var2 = 0; var2 < this.ㅤࣦࣨࣻ.size(); var2++) {
                if (this.ㅤࣦࣨࣻ.get(var2).dimension() == var1) {
                    return var2;
                }
            }

            return -1;
        }

        private static GridView.TopologyView ㅤࣦࣵࣥ(int var0, boolean var1, List<GridView.NodeInfo> var2, List<GridView.LineInfo> var3) {
            ObjectArrayList var4 = new ObjectArrayList(var3.size());
            Iterator var6 = var3.iterator();

            while (var6.hasNext()) {
                GridView.LineInfo var5;
                if ((var5 = (GridView.LineInfo)var6.next()).a() >= 0
                    && var5.b() >= 0
                    && var5.a() < var2.size()
                    && var5.b() < var2.size()
                    && var5.a() != var5.b()) {
                    var4.add(var5);
                }
            }

            return new GridView.TopologyView(var0, var1, var2, var4);
        }
    }
}
