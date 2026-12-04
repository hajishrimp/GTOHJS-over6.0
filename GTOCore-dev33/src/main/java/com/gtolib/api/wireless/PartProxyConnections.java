package com.gtolib.api.wireless;

import com.gtolib.api.network.NetworkPack;
import com.suried.gtoutils.level.LevelStore;
import it.unimi.dsi.fastutil.longs.Long2LongOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.longs.LongIterator;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import it.unimi.dsi.fastutil.longs.Long2ObjectMap.Entry;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

public final class PartProxyConnections {
    private static final PartProxyConnections.Connection[] ㅤ࣮࣭ࣺ = new PartProxyConnections.Connection[0];
    private final LevelStore<PartProxyConnections.ㅤ࣯ࣩࣥ> ㅤࣦࣨࣻ = LevelStore.create(PartProxyConnections.ㅤ࣯ࣩࣥ::new);
    private final Reference2ObjectOpenHashMap<ResourceKey<Level>, PartProxyConnections.Connection[]> ㅤ࣯ࣴ࣪ = new Reference2ObjectOpenHashMap();
    public static final PartProxyConnections PATTERN_BUFFERS = new PartProxyConnections("mePatternBufferConnectionSync");
    public static final PartProxyConnections MIRROR_HATCHES = new PartProxyConnections("mirrorHatchConnectionSync");
    private final NetworkPack ㅤࣱࣳࣥ;

    private PartProxyConnections(String var1) {
        this.ㅤࣱࣳࣥ = NetworkPack.registerS2C(var1, (var1x, var2) -> this.ㅤࣦࣵࣥ(var2));
    }

    public static void init() {
    }

    public static void unloadClient() {
        PATTERN_BUFFERS.ㅤ࣯ࣴ࣪.clear();
        MIRROR_HATCHES.ㅤ࣯ࣴ࣪.clear();
    }

    public void ㅤࣦࣵࣥ(ServerPlayer var1) {
        this.ㅤࣱࣳࣥ.send(var2 -> this.ㅤࣦࣵࣥ(var2, var1.level()), var1);
    }

    public void ㅤࣦࣵࣥ(Level var1, BlockPos var2, BlockPos var3) {
        if (var1 instanceof ServerLevel var4) {
            if (this.ㅤࣦࣵࣥ(var4).ㅤࣦࣵࣥ(var2.asLong(), var3.asLong())) {
                this.ㅤ࣮࣭ࣺ(var4);
            }
        }
    }

    public void ㅤࣦࣵࣥ(Level var1, BlockPos var2) {
        if (var1 instanceof ServerLevel var4) {
            PartProxyConnections.ㅤ࣯ࣩࣥ var3;
            if ((var3 = this.ㅤࣺ࣬ࣾ(var4)) != null && var3.ㅤࣦࣵࣥ(var2.asLong())) {
                this.ㅤ࣮࣭ࣺ(var4);
            }
        }
    }

    public void ㅤࣺ࣬ࣾ(Level var1, BlockPos var2) {
        if (var1 instanceof ServerLevel var4) {
            PartProxyConnections.ㅤ࣯ࣩࣥ var3;
            if ((var3 = this.ㅤࣺ࣬ࣾ(var4)) != null && var3.ㅤࣺ࣬ࣾ(var2.asLong())) {
                this.ㅤ࣮࣭ࣺ(var4);
            }
        }
    }

    public PartProxyConnections.Connection[] getClientConnections(ResourceKey<Level> var1) {
        PartProxyConnections.Connection[] var2;
        return (var2 = (PartProxyConnections.Connection[])this.ㅤ࣯ࣴ࣪.get(var1)) == null ? ㅤ࣮࣭ࣺ : var2;
    }

    private void ㅤࣦࣵࣥ(FriendlyByteBuf var1, Level var2) {
        var1.writeResourceKey(var2.dimension());
        PartProxyConnections.ㅤ࣯ࣩࣥ var4;
        if ((var4 = var2 instanceof ServerLevel var3 ? this.ㅤࣺ࣬ࣾ(var3) : null) == null) {
            var1.writeVarInt(0);
        } else {
            var4.ㅤࣦࣵࣥ(var1);
        }
    }

    private void ㅤࣦࣵࣥ(FriendlyByteBuf var1) {
        ResourceKey var2 = var1.readResourceKey(Registries.DIMENSION);
        int var3;
        if ((var3 = var1.readVarInt()) == 0) {
            this.ㅤ࣯ࣴ࣪.put(var2, ㅤ࣮࣭ࣺ);
        } else {
            PartProxyConnections.Connection[] var4 = new PartProxyConnections.Connection[var3];

            for (int var5 = 0; var5 < var3; var5++) {
                var4[var5] = new PartProxyConnections.Connection(BlockPos.of(var1.readLong()), BlockPos.of(var1.readLong()));
            }

            this.ㅤ࣯ࣴ࣪.put(var2, var4);
        }
    }

    private PartProxyConnections.ㅤ࣯ࣩࣥ ㅤࣦࣵࣥ(ServerLevel var1) {
        return (PartProxyConnections.ㅤ࣯ࣩࣥ)this.ㅤࣦࣨࣻ.get(var1);
    }

    @Nullable
    private PartProxyConnections.ㅤ࣯ࣩࣥ ㅤࣺ࣬ࣾ(ServerLevel var1) {
        return (PartProxyConnections.ㅤ࣯ࣩࣥ)this.ㅤࣦࣨࣻ.getIfPresent(var1);
    }

    private void ㅤ࣮࣭ࣺ(ServerLevel var1) {
        if (!var1.players().isEmpty()) {
            this.ㅤࣱࣳࣥ.send(var2 -> this.ㅤࣦࣵࣥ(var2, var1), var1.players());
        }
    }

    public record Connection(BlockPos targetPos, BlockPos proxyPos) {
        public Connection(BlockPos targetPos, BlockPos proxyPos) {
            this.targetPos = targetPos;
            this.proxyPos = proxyPos;
        }
    }

    static final class ㅤ࣯ࣩࣥ {
        private final Long2ObjectOpenHashMap<LongOpenHashSet> ㅤࣦࣵࣥ = new Long2ObjectOpenHashMap();
        private final Long2LongOpenHashMap ㅤࣺ࣬ࣾ = new Long2LongOpenHashMap();

        private ㅤ࣯ࣩࣥ() {
        }

        boolean ㅤࣦࣵࣥ(long var1, long var3) {
            if (this.ㅤࣺ࣬ࣾ.containsKey(var3)) {
                if (this.ㅤࣺ࣬ࣾ.get(var3) == var1) {
                    return false;
                }

                this.ㅤࣺ࣬ࣾ(var3);
            }

            LongOpenHashSet var5;
            if ((var5 = (LongOpenHashSet)this.ㅤࣦࣵࣥ.get(var1)) == null) {
                var5 = new LongOpenHashSet(1);
                this.ㅤࣦࣵࣥ.put(var1, var5);
            }

            var5.add(var3);
            this.ㅤࣺ࣬ࣾ.put(var3, var1);
            return true;
        }

        boolean ㅤࣦࣵࣥ(long var1) {
            LongOpenHashSet var3;
            if ((var3 = (LongOpenHashSet)this.ㅤࣦࣵࣥ.remove(var1)) == null) {
                return false;
            }

            LongIterator var4 = var3.iterator();

            while (var4.hasNext()) {
                this.ㅤࣺ࣬ࣾ.remove(var4.nextLong());
            }

            return true;
        }

        boolean ㅤࣺ࣬ࣾ(long var1) {
            if (!this.ㅤࣺ࣬ࣾ.containsKey(var1)) {
                return false;
            }

            long var3 = this.ㅤࣺ࣬ࣾ.remove(var1);
            LongOpenHashSet var5;
            (var5 = (LongOpenHashSet)this.ㅤࣦࣵࣥ.get(var3)).remove(var1);
            if (var5.isEmpty()) {
                this.ㅤࣦࣵࣥ.remove(var3);
            }

            return true;
        }

        void ㅤࣦࣵࣥ(FriendlyByteBuf var1) {
            var1.writeVarInt(this.ㅤࣺ࣬ࣾ.size());
            ObjectIterator var2 = this.ㅤࣦࣵࣥ.long2ObjectEntrySet().fastIterator();

            while (var2.hasNext()) {
                Entry var3;
                long var4 = (var3 = (Entry)var2.next()).getLongKey();
                LongIterator var6 = ((LongOpenHashSet)var3.getValue()).iterator();

                while (var6.hasNext()) {
                    var1.writeLong(var4);
                    var1.writeLong(var6.nextLong());
                }
            }
        }
    }
}
