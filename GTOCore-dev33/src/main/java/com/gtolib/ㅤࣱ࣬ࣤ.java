package com.gtolib;

import com.gregtechceu.gtceu.api.GTValues;
import com.gto.datasynclib.datastream.codec.ByteBufCodecs;
import com.gto.datasynclib.datastream.codec.StreamCodec;
import com.gto.datasynclib.util.DiskByteBufCodecs;
import com.gto.datasynclib.util.VersionedFriendlyByteBuf;
import com.gtolib.api.wireless.energy.EnergyAccount;
import com.gtolib.api.wireless.energy.GridNode;
import com.gtolib.api.wireless.energy.Provider;
import com.gtolib.api.wireless.energy.ProviderRegistry;
import com.gtolib.api.wireless.energy.U126;
import com.gtolib.api.wireless.energy.WirelessGrid;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import it.unimi.dsi.fastutil.objects.ObjectListIterator;
import java.math.BigInteger;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import net.minecraft.core.BlockPos;
import net.minecraft.core.GlobalPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.ApiStatus.ScheduledForRemoval;

public final class ㅤࣱ࣬ࣤ {
    static final StreamCodec<FriendlyByteBuf, GlobalPos> ㅤࣦࣵࣥ = new StreamCodec<FriendlyByteBuf, GlobalPos>() {
        public void ㅤࣦࣵࣥ(FriendlyByteBuf var1, GlobalPos var2) {
            DiskByteBufCodecs.RESOURCE_LOCATION_CODEC.encode(var1, var2.dimension().location());
            var1.writeLong(var2.pos().asLong());
        }

        public GlobalPos ㅤࣦࣵࣥ(FriendlyByteBuf var1) {
            return GlobalPos.of(ㅤࣱ࣬ࣤ.ㅤࣦࣵࣥ((ResourceLocation)DiskByteBufCodecs.RESOURCE_LOCATION_CODEC.decode(var1)), BlockPos.of(var1.readLong()));
        }
    };
    private static final StreamCodec<FriendlyByteBuf, Provider.Unit> ㅤࣺ࣬ࣾ = new StreamCodec<FriendlyByteBuf, Provider.Unit>() {
        public void ㅤࣦࣵࣥ(FriendlyByteBuf var1, Provider.Unit var2) {
            var1.writeVarInt(var2.tier());
            var1.writeVarInt(var2.count());
            ByteBufCodecs.BIG_INTEGER.encode(var1, var2.capacity());
            var1.writeVarInt(var2.loss());
        }

        public Provider.Unit ㅤࣦࣵࣥ(FriendlyByteBuf var1) {
            int var2 = var1.readVarInt();
            int var3 = var1.readVarInt();
            BigInteger var4 = (BigInteger)ByteBufCodecs.BIG_INTEGER.decode(var1);
            return new Provider.Unit(var2, var3, var4, var1.readVarInt());
        }
    };
    static final StreamCodec<FriendlyByteBuf, List<Provider.Unit>> ㅤ࣮࣭ࣺ = ByteBufCodecs.collection(ObjectArrayList::new, ㅤࣺ࣬ࣾ);
    private static final StreamCodec<FriendlyByteBuf, Provider.ㅤ࣯ࣩࣥ> ㅤࣦࣨࣻ = new StreamCodec<FriendlyByteBuf, Provider.ㅤ࣯ࣩࣥ>() {
        public void ㅤࣦࣵࣥ(FriendlyByteBuf var1, Provider.ㅤ࣯ࣩࣥ var2) {
            ㅤࣱ࣬ࣤ.ㅤࣦࣵࣥ.encode(var1, var2.pos());
            var1.writeUUID(var2.owner());
            ㅤࣱ࣬ࣤ.ㅤ࣮࣭ࣺ.encode(var1, var2.units());
            var1.writeVarInt(var2.tier());
            var1.writeVarLong(var2.throughput());
        }

        public Provider.ㅤ࣯ࣩࣥ ㅤࣦࣵࣥ(FriendlyByteBuf var1) {
            GlobalPos var2 = (GlobalPos)ㅤࣱ࣬ࣤ.ㅤࣦࣵࣥ.decode(var1);
            UUID var3 = var1.readUUID();
            List var4 = (List)ㅤࣱ࣬ࣤ.ㅤ࣮࣭ࣺ.decode(var1);
            int var5 = var1.readVarInt();
            return new Provider.ㅤ࣯ࣩࣥ(var2, var3, var4, var5, var1.readVarLong());
        }
    };
    @Deprecated(since = "0.6.0", forRemoval = true)
    @ScheduledForRemoval(inVersion = "0.7.0")
    private static final StreamCodec<FriendlyByteBuf, Provider.ㅤ࣯ࣩࣥ> ㅤ࣯ࣴ࣪ = new StreamCodec<FriendlyByteBuf, Provider.ㅤ࣯ࣩࣥ>() {
        public void ㅤࣦࣵࣥ(FriendlyByteBuf var1, Provider.ㅤ࣯ࣩࣥ var2) {
            throw new UnsupportedOperationException();
        }

        public Provider.ㅤ࣯ࣩࣥ ㅤࣦࣵࣥ(FriendlyByteBuf var1) {
            GlobalPos var2 = (GlobalPos)ㅤࣱ࣬ࣤ.ㅤࣦࣵࣥ.decode(var1);
            UUID var3 = var1.readUUID();
            List var4 = (List)ㅤࣱ࣬ࣤ.ㅤ࣮࣭ࣺ.decode(var1);
            int var9 = ProviderRegistry.ㅤࣦࣵࣥ(var1.readVarInt());
            long var5 = 0L;

            for (Provider.Unit var8 : var4) {
                var5 += var8.count();
            }

            long var10 = var9 < 0 ? 0L : U126.ㅤࣱࣳࣥ(GTValues.V[var9] << 2, var5);
            return new Provider.ㅤ࣯ࣩࣥ(var2, var3, var4, var9, var10);
        }
    };
    private static final StreamCodec<FriendlyByteBuf, ㅤࣱ࣬ࣤ.ㅤࣺࣾࣴ> ㅤࣱࣳࣥ = new StreamCodec<FriendlyByteBuf, ㅤࣱ࣬ࣤ.ㅤࣺࣾࣴ>() {
        public void ㅤࣦࣵࣥ(FriendlyByteBuf var1, ㅤࣱ࣬ࣤ.ㅤࣺࣾࣴ var2) {
            ㅤࣱ࣬ࣤ.ㅤࣦࣵࣥ.encode(var1, var2.pos());
            var1.writeUUID(var2.owner());
            var1.writeVarInt(var2.tier());
            var1.writeVarInt(var2.amperage());
            DiskByteBufCodecs.RESOURCE_LOCATION_CODEC.encode(var1, var2.target());
        }

        public ㅤࣱ࣬ࣤ.ㅤࣺࣾࣴ ㅤࣦࣵࣥ(FriendlyByteBuf var1) {
            GlobalPos var2 = (GlobalPos)ㅤࣱ࣬ࣤ.ㅤࣦࣵࣥ.decode(var1);
            UUID var3 = var1.readUUID();
            int var4 = var1.readVarInt();
            int var5 = var1.readVarInt();
            ResourceLocation var6 = (ResourceLocation)DiskByteBufCodecs.RESOURCE_LOCATION_CODEC.decode(var1);
            return new ㅤࣱ࣬ࣤ.ㅤࣺࣾࣴ(var2, var3, var4, var5, var6);
        }
    };
    private static final StreamCodec<FriendlyByteBuf, ㅤࣱ࣬ࣤ.ㅤ࣯ࣩࣥ> ㅤࣥࣼࣷ = new StreamCodec<FriendlyByteBuf, ㅤࣱ࣬ࣤ.ㅤ࣯ࣩࣥ>() {
        public void ㅤࣦࣵࣥ(FriendlyByteBuf var1, ㅤࣱ࣬ࣤ.ㅤ࣯ࣩࣥ var2) {
            var1.writeVarInt(var2.tier());
            var1.writeLong(var2.hi());
            var1.writeLong(var2.lo());
        }

        public ㅤࣱ࣬ࣤ.ㅤ࣯ࣩࣥ ㅤࣦࣵࣥ(FriendlyByteBuf var1) {
            int var2 = var1.readVarInt();
            long var3 = var1.readLong();
            return new ㅤࣱ࣬ࣤ.ㅤ࣯ࣩࣥ(var2, var3, var1.readLong());
        }
    };
    static final StreamCodec<FriendlyByteBuf, List<ㅤࣱ࣬ࣤ.ㅤ࣯ࣩࣥ>> ㅤࣹࣳࣷ = ByteBufCodecs.collection(ObjectArrayList::new, ㅤࣥࣼࣷ);
    private static final StreamCodec<FriendlyByteBuf, ㅤࣱ࣬ࣤ.ㅤ࣮ࣤ࣪> ㅤࣲ࣯ࣣ = new StreamCodec<FriendlyByteBuf, ㅤࣱ࣬ࣤ.ㅤ࣮ࣤ࣪>() {
        public void ㅤࣦࣵࣥ(FriendlyByteBuf var1, ㅤࣱ࣬ࣤ.ㅤ࣮ࣤ࣪ var2) {
            DiskByteBufCodecs.RESOURCE_LOCATION_CODEC.encode(var1, var2.dimension());
            ㅤࣱ࣬ࣤ.ㅤࣹࣳࣷ.encode(var1, var2.banks());
        }

        public ㅤࣱ࣬ࣤ.ㅤ࣮ࣤ࣪ ㅤࣦࣵࣥ(FriendlyByteBuf var1) {
            ResourceLocation var2 = (ResourceLocation)DiskByteBufCodecs.RESOURCE_LOCATION_CODEC.decode(var1);
            return new ㅤࣱ࣬ࣤ.ㅤ࣮ࣤ࣪(var2, (List<ㅤࣱ࣬ࣤ.ㅤ࣯ࣩࣥ>)ㅤࣱ࣬ࣤ.ㅤࣹࣳࣷ.decode(var1));
        }
    };
    static final StreamCodec<FriendlyByteBuf, List<ㅤࣱ࣬ࣤ.ㅤ࣮ࣤ࣪>> ㅤࣲࣦࣻ = ByteBufCodecs.collection(ObjectArrayList::new, ㅤࣲ࣯ࣣ);
    static final StreamCodec<FriendlyByteBuf, List<Provider.ㅤ࣯ࣩࣥ>> ㅤ࣭ࣤࣳ = ByteBufCodecs.collection(ObjectArrayList::new, ㅤࣦࣨࣻ);
    static final StreamCodec<FriendlyByteBuf, List<ㅤࣱ࣬ࣤ.ㅤࣺࣾࣴ>> ㅤࣰࣥࣳ = ByteBufCodecs.collection(ObjectArrayList::new, ㅤࣱࣳࣥ);
    private static final StreamCodec<FriendlyByteBuf, ㅤࣱ࣬ࣤ.ㅤࣩࣸࣻ> ㅤ࣭ࣩࣶ = new StreamCodec<FriendlyByteBuf, ㅤࣱ࣬ࣤ.ㅤࣩࣸࣻ>() {
        public void ㅤࣦࣵࣥ(FriendlyByteBuf var1, ㅤࣱ࣬ࣤ.ㅤࣩࣸࣻ var2) {
            var1.writeUUID(var2.team());
            var1.writeLong(var2.pendingHi());
            var1.writeLong(var2.pendingLo());
            ㅤࣱ࣬ࣤ.ㅤࣲࣦࣻ.encode(var1, var2.nodes());
            ㅤࣱ࣬ࣤ.ㅤ࣭ࣤࣳ.encode(var1, var2.towers());
            ㅤࣱ࣬ࣤ.ㅤࣰࣥࣳ.encode(var1, var2.relays());
        }

        public ㅤࣱ࣬ࣤ.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(FriendlyByteBuf var1) {
            UUID var2 = var1.readUUID();
            long var3 = var1.readLong();
            long var5 = var1.readLong();
            List var7 = (List)ㅤࣱ࣬ࣤ.ㅤࣲࣦࣻ.decode(var1);
            List var8 = (List)ㅤࣱ࣬ࣤ.ㅤ࣭ࣤࣳ.decode(var1);
            List var9 = (List)ㅤࣱ࣬ࣤ.ㅤࣰࣥࣳ.decode(var1);
            return new ㅤࣱ࣬ࣤ.ㅤࣩࣸࣻ(var2, var3, var5, var7, var8, var9);
        }
    };
    private static final StreamCodec<FriendlyByteBuf, List<ㅤࣱ࣬ࣤ.ㅤࣩࣸࣻ>> ㅤࣹࣦ࣪ = ByteBufCodecs.collection(ObjectArrayList::new, ㅤ࣭ࣩࣶ);
    @Deprecated(since = "0.6.0", forRemoval = true)
    @ScheduledForRemoval(inVersion = "0.7.0")
    static final StreamCodec<FriendlyByteBuf, List<GlobalPos>> ㅤࣲࣶࣥ = ByteBufCodecs.collection(ObjectArrayList::new, ㅤࣦࣵࣥ);
    @Deprecated(since = "0.6.0", forRemoval = true)
    @ScheduledForRemoval(inVersion = "0.7.0")
    static final StreamCodec<FriendlyByteBuf, List<Provider.ㅤ࣯ࣩࣥ>> ㅤࣩࣴࣻ = ByteBufCodecs.collection(ObjectArrayList::new, ㅤ࣯ࣴ࣪);
    @Deprecated(since = "0.6.0", forRemoval = true)
    @ScheduledForRemoval(inVersion = "0.7.0")
    private static final StreamCodec<FriendlyByteBuf, ㅤࣱ࣬ࣤ.ㅤࣩࣸࣻ> ㅤ࣮ࣽࣨ = new StreamCodec<FriendlyByteBuf, ㅤࣱ࣬ࣤ.ㅤࣩࣸࣻ>() {
        public void ㅤࣦࣵࣥ(FriendlyByteBuf var1, ㅤࣱ࣬ࣤ.ㅤࣩࣸࣻ var2) {
            throw new UnsupportedOperationException();
        }

        public ㅤࣱ࣬ࣤ.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(FriendlyByteBuf var1) {
            UUID var2 = var1.readUUID();
            var1.readLong();
            ㅤࣱ࣬ࣤ.ㅤࣲࣶࣥ.decode(var1);
            long var3 = var1.readLong();
            long var5 = var1.readLong();
            List var7 = (List)ㅤࣱ࣬ࣤ.ㅤࣲࣦࣻ.decode(var1);
            List var8 = (List)ㅤࣱ࣬ࣤ.ㅤࣩࣴࣻ.decode(var1);
            List var9 = (List)ㅤࣱ࣬ࣤ.ㅤࣰࣥࣳ.decode(var1);
            return new ㅤࣱ࣬ࣤ.ㅤࣩࣸࣻ(var2, var3, var5, var7, var8, var9);
        }
    };
    @Deprecated(since = "0.6.0", forRemoval = true)
    @ScheduledForRemoval(inVersion = "0.7.0")
    private static final StreamCodec<FriendlyByteBuf, List<ㅤࣱ࣬ࣤ.ㅤࣩࣸࣻ>> ㅤࣹ࣪ࣵ = ByteBufCodecs.collection(ObjectArrayList::new, ㅤ࣮ࣽࣨ);
    @Deprecated(since = "0.6.0", forRemoval = true)
    @ScheduledForRemoval(inVersion = "0.7.0")
    private static final int ㅤ࣫ࣼࣴ = 1;
    @Deprecated(since = "0.6.0", forRemoval = true)
    @ScheduledForRemoval(inVersion = "0.7.0")
    private static final int ㅤࣱࣾࣧ = 3;
    @Deprecated(since = "0.6.0", forRemoval = true)
    @ScheduledForRemoval(inVersion = "0.7.0")
    private static final int ㅤࣰࣶࣷ = 4;
    @Deprecated(since = "0.6.0", forRemoval = true)
    @ScheduledForRemoval(inVersion = "0.7.0")
    private static final StreamCodec<FriendlyByteBuf, ㅤࣱ࣬ࣤ.ㅤࣩࣶࣤ> ㅤࣩ࣭ࣨ = new StreamCodec<FriendlyByteBuf, ㅤࣱ࣬ࣤ.ㅤࣩࣶࣤ>() {
        public void ㅤࣦࣵࣥ(FriendlyByteBuf var1, ㅤࣱ࣬ࣤ.ㅤࣩࣶࣤ var2) {
            throw new UnsupportedOperationException();
        }

        public ㅤࣱ࣬ࣤ.ㅤࣩࣶࣤ ㅤࣦࣵࣥ(FriendlyByteBuf var1) {
            ResourceLocation var2 = (ResourceLocation)DiskByteBufCodecs.RESOURCE_LOCATION_CODEC.decode(var1);
            long var3 = var1.readLong();
            return new ㅤࣱ࣬ࣤ.ㅤࣩࣶࣤ(var2, var3, var1.readLong());
        }
    };
    @Deprecated(since = "0.6.0", forRemoval = true)
    @ScheduledForRemoval(inVersion = "0.7.0")
    static final StreamCodec<FriendlyByteBuf, List<ㅤࣱ࣬ࣤ.ㅤࣩࣶࣤ>> ㅤ࣬ࣾࣨ = ByteBufCodecs.collection(ObjectArrayList::new, ㅤࣩ࣭ࣨ);
    @Deprecated(since = "0.6.0", forRemoval = true)
    @ScheduledForRemoval(inVersion = "0.7.0")
    private static final StreamCodec<FriendlyByteBuf, Provider.ㅤ࣯ࣩࣥ> ㅤࣲ࣮ࣤ = new StreamCodec<FriendlyByteBuf, Provider.ㅤ࣯ࣩࣥ>() {
        public void ㅤࣦࣵࣥ(FriendlyByteBuf var1, Provider.ㅤ࣯ࣩࣥ var2) {
            throw new UnsupportedOperationException();
        }

        public Provider.ㅤ࣯ࣩࣥ ㅤࣦࣵࣥ(FriendlyByteBuf var1) {
            GlobalPos var2 = (GlobalPos)ㅤࣱ࣬ࣤ.ㅤࣦࣵࣥ.decode(var1);
            UUID var3 = var1.readUUID();
            BigInteger var4 = (BigInteger)ByteBufCodecs.BIG_INTEGER.decode(var1);
            double var5 = var1.readDouble();
            int var9 = ProviderRegistry.ㅤࣦࣵࣥ(var1.readVarInt());
            int var10 = var4.signum() > 0 ? (int)Math.round(var5 / var4.doubleValue()) : 0;
            long var7 = var9 < 0 ? 0L : GTValues.V[var9] << 2;
            return new Provider.ㅤ࣯ࣩࣥ(var2, var3, Collections.singletonList(new Provider.Unit(-1, 1, var4, var10)), var9, var7);
        }
    };
    @Deprecated(since = "0.6.0", forRemoval = true)
    @ScheduledForRemoval(inVersion = "0.7.0")
    private static final StreamCodec<FriendlyByteBuf, List<Provider.ㅤ࣯ࣩࣥ>> ㅤࣶࣵࣤ;
    @Deprecated(since = "0.6.0", forRemoval = true)
    @ScheduledForRemoval(inVersion = "0.7.0")
    private static final StreamCodec<FriendlyByteBuf, List<ㅤࣱ࣬ࣤ.ㅤࣩࣸࣻ>> ㅤࣲࣦࣵ = ㅤࣦࣵࣥ(ㅤࣶࣵࣤ = ByteBufCodecs.collection(ObjectArrayList::new, ㅤࣲ࣮ࣤ));
    @Deprecated(since = "0.6.0", forRemoval = true)
    @ScheduledForRemoval(inVersion = "0.7.0")
    private static final StreamCodec<FriendlyByteBuf, List<ㅤࣱ࣬ࣤ.ㅤࣩࣸࣻ>> ㅤࣶࣾࣷ = ㅤࣦࣵࣥ(ㅤࣩࣴࣻ);

    @Deprecated(since = "0.6.0", forRemoval = true)
    @ScheduledForRemoval(inVersion = "0.7.0")
    private static StreamCodec<FriendlyByteBuf, List<ㅤࣱ࣬ࣤ.ㅤࣩࣸࣻ>> ㅤࣦࣵࣥ(final StreamCodec<FriendlyByteBuf, List<Provider.ㅤ࣯ࣩࣥ>> var0) {
        var0 = new StreamCodec<FriendlyByteBuf, ㅤࣱ࣬ࣤ.ㅤࣩࣸࣻ>() {
            public void ㅤࣦࣵࣥ(FriendlyByteBuf var1, ㅤࣱ࣬ࣤ.ㅤࣩࣸࣻ var2) {
                throw new UnsupportedOperationException();
            }

            public ㅤࣱ࣬ࣤ.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(FriendlyByteBuf var1) {
                UUID var2 = var1.readUUID();
                var1.readLong();
                ㅤࣱ࣬ࣤ.ㅤࣲࣶࣥ.decode(var1);
                long var3 = var1.readLong();
                long var5 = var1.readLong();
                List var7 = (List)ㅤࣱ࣬ࣤ.ㅤ࣬ࣾࣨ.decode(var1);
                List var8 = (List)var0.decode(var1);
                List var15 = (List)ㅤࣱ࣬ࣤ.ㅤࣰࣥࣳ.decode(var1);
                ObjectArrayList var9 = new ObjectArrayList(var7.size());
                Iterator var16 = var7.iterator();

                while (var16.hasNext()) {
                    ㅤࣱ࣬ࣤ.ㅤࣩࣶࣤ var10;
                    ResourceKey var11 = ㅤࣱ࣬ࣤ.ㅤࣦࣵࣥ((var10 = (ㅤࣱ࣬ࣤ.ㅤࣩࣶࣤ)var16.next()).dimension());
                    int var12 = 0;
                    Iterator var13 = var8.iterator();

                    while (var13.hasNext()) {
                        Provider.ㅤ࣯ࣩࣥ var14;
                        if ((var14 = (Provider.ㅤ࣯ࣩࣥ)var13.next()).pos().dimension() == var11) {
                            var12 = Math.max(var12, var14.tier());
                        }
                    }

                    var9.add(new ㅤࣱ࣬ࣤ.ㅤ࣮ࣤ࣪(var10.dimension(), Collections.singletonList(new ㅤࣱ࣬ࣤ.ㅤ࣯ࣩࣥ(var12, var10.hi(), var10.lo()))));
                }

                return new ㅤࣱ࣬ࣤ.ㅤࣩࣸࣻ(var2, var3, var5, var9, var8, var15);
            }
        };
        return ByteBufCodecs.collection(ObjectArrayList::new, var0);
    }

    private ㅤࣱ࣬ࣤ() {
    }

    public static void ㅤࣦࣵࣥ(WirelessGrid var0, FriendlyByteBuf var1) {
        ObjectArrayList var2 = new ObjectArrayList(var0.ㅤࣦࣨࣻ.size());
        ObjectIterator var4 = var0.ㅤࣦࣨࣻ.values().iterator();

        while (var4.hasNext()) {
            EnergyAccount var3;
            ㅤࣱ࣬ࣤ.ㅤࣩࣸࣻ var5;
            if (!(var3 = (EnergyAccount)var4.next()).ㅤࣦࣨࣻ && (var5 = ㅤࣦࣵࣥ(var3)) != null) {
                var2.add(var5);
            }
        }

        ㅤࣹࣦ࣪.encode(var1, var2);
    }

    private static ㅤࣱ࣬ࣤ.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(EnergyAccount var0) {
        ObjectArrayList var1 = new ObjectArrayList(var0.ㅤࣲࣶࣥ.size());
        ObjectListIterator var2 = var0.ㅤࣲࣶࣥ.iterator();

        while (var2.hasNext()) {
            GridNode var3;
            if (!(var3 = (GridNode)var2.next()).ㅤ࣭ࣤࣳ()) {
                ObjectArrayList var4 = new ObjectArrayList(Integer.bitCount(var3.ㅤࣹࣦ࣪));

                for (int var5 = var3.ㅤࣹࣦ࣪; var5 != 0; var5 &= var5 - 1) {
                    int var6 = Integer.numberOfTrailingZeros(var5);
                    var4.add(new ㅤࣱ࣬ࣤ.ㅤ࣯ࣩࣥ(var6, var3.ㅤࣲࣶࣥ[var6], var3.ㅤࣩࣴࣻ[var6]));
                }

                var1.add(new ㅤࣱ࣬ࣤ.ㅤ࣮ࣤ࣪(var3.ㅤࣱࣳࣥ.location(), var4));
            }
        }

        if (var1.isEmpty() && var0.ㅤࣱࣳࣥ == 0L && var0.ㅤࣥࣼࣷ == 0L && var0.ㅤ࣭ࣤࣳ.isEmpty() && var0.ㅤࣰࣥࣳ.isEmpty()) {
            return null;
        }

        ObjectArrayList var7 = new ObjectArrayList(var0.ㅤࣰࣥࣳ.size());
        ObjectIterator var8 = var0.ㅤࣰࣥࣳ.values().iterator();

        while (var8.hasNext()) {
            Provider.ㅤࣩࣸࣻ var9 = (Provider.ㅤࣩࣸࣻ)var8.next();
            var7.add(new ㅤࣱ࣬ࣤ.ㅤࣺࣾࣴ(var9.pos(), var9.owner(), var9.tier(), var9.amperage(), var9.target().location()));
        }

        return new ㅤࣱ࣬ࣤ.ㅤࣩࣸࣻ(var0.ㅤࣺ࣬ࣾ, var0.ㅤࣱࣳࣥ, var0.ㅤࣥࣼࣷ, var1, new ObjectArrayList(var0.ㅤ࣭ࣤࣳ.values()), var7);
    }

    static WirelessGrid ㅤࣦࣵࣥ(VersionedFriendlyByteBuf var0) {
        int var1;
        if ((var1 = var0.version()) != 2 && var1 != true) {
            GTOCore.LOGGER
                .error(
                    "[\u65e0\u7ebf\u7535\u7f51] {} \u7684\u6587\u4ef6\u7248\u672c {} \u4e0e\u5f53\u524d\u652f\u6301\u7684 {} \u4e0d\u7b26\uff1a\u672c\u6b21\u8fd0\u884c\u7535\u7f51\u4e0d\u53ef\u7528\uff0c\u4e0d\u8bfb\u53d6\u3001\u4e0d\u5199\u56de",
                    new Object[]{"gtocore_wireless_energy", var1, 2}
                );
            return new WirelessGrid(false);
        }

        WirelessGrid var2 = new WirelessGrid(true);

        for (ㅤࣱ࣬ࣤ.ㅤࣩࣸࣻ var4 : (List)(var1 == 1 ? ㅤࣹ࣪ࣵ : ㅤࣹࣦ࣪).decode(var0)) {
            ㅤࣦࣵࣥ(var2, var4);
        }

        return var2;
    }

    @Deprecated(since = "0.6.0", forRemoval = true)
    @ScheduledForRemoval(inVersion = "0.7.0")
    static WirelessGrid ㅤࣦࣵࣥ(FriendlyByteBuf var0) {
        if (var0.readableBytes() >= 8) {
            int var1 = var0.readInt();
            if (var0.readInt() == var0.readableBytes()) {
                int var2 = var0.readerIndex();

                for (StreamCodec var4 : var1 == 4 ? List.of(ㅤࣹ࣪ࣵ, ㅤࣶࣾࣷ) : (var1 == 3 ? Collections.singletonList(ㅤࣲࣦࣵ) : Collections.emptyList())) {
                    var0.readerIndex(var2);

                    try {
                        var9 = (List)var4.decode(var0);
                    } catch (RuntimeException var6) {
                        continue;
                    }

                    if (!var0.isReadable()) {
                        WirelessGrid var5 = new WirelessGrid(true);

                        for (ㅤࣱ࣬ࣤ.ㅤࣩࣸࣻ var8 : var9) {
                            ㅤࣦࣵࣥ(var5, var8);
                        }

                        GTOCore.LOGGER
                            .info(
                                "[\u65e0\u7ebf\u7535\u7f51] {} \u662f\u4e0d\u5e26\u6587\u4ef6\u5934\u7684\u65e7\u7248\u5b58\u6863\uff08\u7248\u672c {}\uff09\uff0c\u5df2\u8fc1\u79fb {} \u4e2a\u961f\u4f0d\uff0c\u4e0b\u6b21\u4fdd\u5b58\u5199\u4e3a\u7248\u672c {}",
                                new Object[]{"gtocore_wireless_energy", var1, var9.size(), 2}
                            );
                        return var5;
                    }
                }
            }
        }

        throw new IllegalStateException(
            "gtocore_wireless_energy \u4e0d\u5e26\u6587\u4ef6\u5934\u7248\u672c\u4e14\u4e0d\u662f\u53ef\u8bc6\u522b\u7684\u65e7\u7248\u5b58\u6863"
        );
    }

    private static void ㅤࣦࣵࣥ(EnergyAccount var0, ㅤࣱ࣬ࣤ.ㅤ࣮ࣤ࣪ var1) {
        GridNode var3 = var0.ㅤࣺ࣬ࣾ(ㅤࣦࣵࣥ(var1.dimension()));

        for (ㅤࣱ࣬ࣤ.ㅤ࣯ࣩࣥ var2 : var1.banks()) {
            var3.ㅤࣦࣨࣻ(Math.max(0, Math.min(14, var2.tier())), Math.max(0L, var2.hi()), var2.lo() & 9223372036854775807L);
        }
    }

    private static void ㅤࣦࣵࣥ(WirelessGrid var0, ㅤࣱ࣬ࣤ.ㅤࣩࣸࣻ var1) {
        EnergyAccount var2;
        (var2 = var0.ㅤࣦࣨࣻ(var1.team())).ㅤࣱࣳࣥ = Math.max(0L, var1.pendingHi());
        var2.ㅤࣥࣼࣷ = var1.pendingLo() & 9223372036854775807L;

        for (ㅤࣱ࣬ࣤ.ㅤ࣮ࣤ࣪ var4 : var1.nodes()) {
            ㅤࣦࣵࣥ(var2, var4);
        }

        for (Provider.ㅤ࣯ࣩࣥ var7 : var1.towers()) {
            var0.ㅤࣦࣵࣥ(var2, new Provider.ㅤ࣯ࣩࣥ(var7.pos(), var7.owner(), var7.units(), ProviderRegistry.ㅤࣦࣵࣥ(var7.tier()), Math.max(0L, var7.throughput())));
        }

        for (ㅤࣱ࣬ࣤ.ㅤࣺࣾࣴ var8 : var1.relays()) {
            var0.ㅤࣦࣵࣥ(var2, new Provider.ㅤࣩࣸࣻ(var8.pos(), var8.owner(), ProviderRegistry.ㅤࣺ࣬ࣾ(var8.tier()), 99999999, ㅤࣦࣵࣥ(var8.target())));
        }

        var2.ㅤࣲࣦࣻ();
    }

    static ResourceKey<Level> ㅤࣦࣵࣥ(ResourceLocation var0) {
        return ResourceKey.create(Registries.DIMENSION, var0);
    }

    record ㅤ࣮ࣤ࣪(ResourceLocation dimension, List<ㅤࣱ࣬ࣤ.ㅤ࣯ࣩࣥ> banks) {
        ㅤ࣮ࣤ࣪(ResourceLocation dimension, List<ㅤࣱ࣬ࣤ.ㅤ࣯ࣩࣥ> banks) {
            this.dimension = dimension;
            this.banks = banks;
        }
    }

    @Deprecated(since = "0.6.0", forRemoval = true)
    @ScheduledForRemoval(inVersion = "0.7.0")
    record ㅤࣩࣶࣤ(ResourceLocation dimension, long hi, long lo) {
        ㅤࣩࣶࣤ(ResourceLocation dimension, long hi, long lo) {
            this.dimension = dimension;
            this.hi = hi;
            this.lo = lo;
        }
    }

    record ㅤ࣯ࣩࣥ(int tier, long hi, long lo) {
        ㅤ࣯ࣩࣥ(int tier, long hi, long lo) {
            this.tier = tier;
            this.hi = hi;
            this.lo = lo;
        }
    }

    record ㅤࣩࣸࣻ(UUID team, long pendingHi, long pendingLo, List<ㅤࣱ࣬ࣤ.ㅤ࣮ࣤ࣪> nodes, List<Provider.ㅤ࣯ࣩࣥ> towers, List<ㅤࣱ࣬ࣤ.ㅤࣺࣾࣴ> relays) {
        ㅤࣩࣸࣻ(UUID team, long pendingHi, long pendingLo, List<ㅤࣱ࣬ࣤ.ㅤ࣮ࣤ࣪> nodes, List<Provider.ㅤ࣯ࣩࣥ> towers, List<ㅤࣱ࣬ࣤ.ㅤࣺࣾࣴ> relays) {
            this.team = team;
            this.pendingHi = pendingHi;
            this.pendingLo = pendingLo;
            this.nodes = nodes;
            this.towers = towers;
            this.relays = relays;
        }
    }

    record ㅤࣺࣾࣴ(GlobalPos pos, UUID owner, int tier, int amperage, ResourceLocation target) {
        ㅤࣺࣾࣴ(GlobalPos pos, UUID owner, int tier, int amperage, ResourceLocation target) {
            this.pos = pos;
            this.owner = owner;
            this.tier = tier;
            this.amperage = amperage;
            this.target = target;
        }
    }
}
