package com.gtolib.api.wireless;

import com.gtolib.api.network.NetworkPack;
import com.gtolib.api.scope.GTOScopes;
import com.suried.gtoutils.level.LevelStore;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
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

public final class ReceiverTransmitterHandler {
    private static final ReceiverTransmitterHandler.ConnectionType[] ㅤࣦࣵࣥ = ReceiverTransmitterHandler.ConnectionType.values();
    private static final ReceiverTransmitterHandler.Connection[] ㅤࣺ࣬ࣾ = new ReceiverTransmitterHandler.Connection[0];
    private static final LevelStore<ReceiverTransmitterHandler.ㅤ࣯ࣩࣥ[]> ㅤ࣮࣭ࣺ = LevelStore.create(ReceiverTransmitterHandler::ㅤ࣯ࣴ࣪);
    private static final Reference2ObjectOpenHashMap<ResourceKey<Level>, ReceiverTransmitterHandler.Connection[]> ㅤࣦࣨࣻ = new Reference2ObjectOpenHashMap();
    private static final NetworkPack ㅤ࣯ࣴ࣪ = NetworkPack.registerS2C("receiverTransmitterSync", (var0, var1) -> ㅤࣦࣵࣥ(var1));

    private ReceiverTransmitterHandler() {
    }

    public static void ㅤࣦࣵࣥ() {
    }

    public static void ㅤࣺ࣬ࣾ() {
        unloadClient();
    }

    public static void unloadClient() {
        ㅤࣦࣨࣻ.clear();
    }

    public static void ㅤࣦࣵࣥ(ResourceKey<Level> var0, boolean var1) {
        if (var1) {
            ㅤࣦࣨࣻ.remove(var0);
        }
    }

    public static void ㅤࣦࣨࣻ() {
        GTOScopes.PRESENCE.install("receiver_transmitter", (var0, var1) -> ㅤࣦࣵࣥ(var1));
    }

    public static void ㅤࣦࣵࣥ(ServerPlayer var0) {
        ㅤ࣯ࣴ࣪.send(var1 -> ㅤࣦࣵࣥ(var1, var0.level()), var0);
    }

    private static void ㅤࣦࣵࣥ(FriendlyByteBuf var0, Level var1) {
        var0.writeResourceKey(var1.dimension());
        ServerLevel var2;
        ReceiverTransmitterHandler.ㅤ࣯ࣩࣥ[] var7 = var1 instanceof ServerLevel ? ㅤࣺ࣬ࣾ(var2 = (ServerLevel)var1) : null;
        int var8 = 0;
        if (var7 != null) {
            ReceiverTransmitterHandler.ㅤ࣯ࣩࣥ[] var3 = var7;
            int var4 = var7.length;

            for (int var5 = 0; var5 < var4; var5++) {
                ReceiverTransmitterHandler.ㅤ࣯ࣩࣥ var6 = var3[var5];
                var8 += var6.ㅤࣦࣵࣥ();
            }
        }

        var0.writeVarInt(var8);
        if (var7 != null) {
            ReceiverTransmitterHandler.ㅤ࣯ࣩࣥ[] var9 = var7;
            int var10 = var7.length;

            for (int var11 = 0; var11 < var10; var11++) {
                ReceiverTransmitterHandler.ㅤ࣯ࣩࣥ var12;
                (var12 = var9[var11]).ㅤࣦࣵࣥ(var0);
            }
        }
    }

    public static void ㅤࣦࣵࣥ(FriendlyByteBuf var0) {
        ResourceKey var1 = var0.readResourceKey(Registries.DIMENSION);
        int var2;
        if ((var2 = var0.readVarInt()) == 0) {
            ㅤࣦࣨࣻ.put(var1, ㅤࣺ࣬ࣾ);
        } else {
            ReceiverTransmitterHandler.Connection[] var3 = new ReceiverTransmitterHandler.Connection[var2];

            for (int var4 = 0; var4 < var2; var4++) {
                byte var5 = var0.readByte();
                var3[var4] = new ReceiverTransmitterHandler.Connection(ㅤࣦࣵࣥ[var5], var0.readBlockPos().immutable(), var0.readBlockPos().immutable());
            }

            ㅤࣦࣨࣻ.put(var1, var3);
        }
    }

    public static ReceiverTransmitterHandler.Connection[] getClientConnections(ResourceKey<Level> var0) {
        ReceiverTransmitterHandler.Connection[] var1;
        return (var1 = (ReceiverTransmitterHandler.Connection[])ㅤࣦࣨࣻ.get(var0)) == null ? ㅤࣺ࣬ࣾ : var1;
    }

    public static void register(Level var0, ReceiverTransmitterHandler.ConnectionType var1, BlockPos var2, BlockPos var3) {
        if (var0 instanceof ServerLevel var5 && var2 != null && var3 != null) {
            ReceiverTransmitterHandler.ㅤ࣯ࣩࣥ[] var4 = ㅤࣦࣵࣥ(var5);
            ReceiverTransmitterHandler.Connection var6 = new ReceiverTransmitterHandler.Connection(var1, var2.immutable(), var3.immutable());
            if (var4[var1.ordinal()].ㅤࣦࣵࣥ(var6)) {
                ㅤ࣮࣭ࣺ(var5);
            }
        }
    }

    public static void unregister(Level var0, ReceiverTransmitterHandler.ConnectionType var1, BlockPos var2) {
        if (var0 instanceof ServerLevel var4) {
            ReceiverTransmitterHandler.ㅤ࣯ࣩࣥ[] var3;
            if ((var3 = ㅤࣺ࣬ࣾ(var4)) != null && var3[var1.ordinal()].ㅤࣺ࣬ࣾ(var2)) {
                ㅤ࣮࣭ࣺ(var4);
            }
        }
    }

    private static ReceiverTransmitterHandler.ㅤ࣯ࣩࣥ[] ㅤࣦࣵࣥ(ServerLevel var0) {
        return (ReceiverTransmitterHandler.ㅤ࣯ࣩࣥ[])ㅤ࣮࣭ࣺ.get(var0);
    }

    private static ReceiverTransmitterHandler.ㅤ࣯ࣩࣥ[] ㅤ࣯ࣴ࣪() {
        ReceiverTransmitterHandler.ㅤ࣯ࣩࣥ[] var0 = new ReceiverTransmitterHandler.ㅤ࣯ࣩࣥ[ㅤࣦࣵࣥ.length];

        for (int var1 = 0; var1 < var0.length; var1++) {
            var0[var1] = new ReceiverTransmitterHandler.ㅤ࣯ࣩࣥ();
        }

        return var0;
    }

    @Nullable
    private static ReceiverTransmitterHandler.ㅤ࣯ࣩࣥ[] ㅤࣺ࣬ࣾ(ServerLevel var0) {
        return (ReceiverTransmitterHandler.ㅤ࣯ࣩࣥ[])ㅤ࣮࣭ࣺ.getIfPresent(var0);
    }

    private static void ㅤ࣮࣭ࣺ(ServerLevel var0) {
        if (!var0.players().isEmpty()) {
            ㅤ࣯ࣴ࣪.send(var1 -> ㅤࣦࣵࣥ(var1, var0), var0.players());
        }
    }

    public record Connection(ReceiverTransmitterHandler.ConnectionType type, BlockPos transmitter, BlockPos receiver) {
        public Connection(ReceiverTransmitterHandler.ConnectionType type, BlockPos transmitter, BlockPos receiver) {
            this.type = type;
            this.transmitter = transmitter;
            this.receiver = receiver;
        }
    }

    public enum ConnectionType {
        COMPUTATION,
        DATA;
    }

    static final class ㅤ࣯ࣩࣥ {
        private final Long2ObjectOpenHashMap<ReceiverTransmitterHandler.Connection> ㅤࣦࣵࣥ = new Long2ObjectOpenHashMap();
        private final Long2ObjectOpenHashMap<ReceiverTransmitterHandler.Connection> ㅤࣺ࣬ࣾ = new Long2ObjectOpenHashMap();

        int ㅤࣦࣵࣥ() {
            return this.ㅤࣦࣵࣥ.size();
        }

        private ReceiverTransmitterHandler.Connection ㅤࣦࣵࣥ(BlockPos var1) {
            ReceiverTransmitterHandler.Connection var2;
            return (var2 = (ReceiverTransmitterHandler.Connection)this.ㅤࣦࣵࣥ.get(var1.asLong())) == null
                ? (ReceiverTransmitterHandler.Connection)this.ㅤࣺ࣬ࣾ.get(var1.asLong())
                : var2;
        }

        boolean ㅤࣦࣵࣥ(ReceiverTransmitterHandler.Connection var1) {
            ReceiverTransmitterHandler.Connection var2 = (ReceiverTransmitterHandler.Connection)this.ㅤࣦࣵࣥ.get(var1.transmitter().asLong());
            if (var1.equals(var2)) {
                return false;
            }

            var2 = this.ㅤࣦࣵࣥ(var1.transmitter());
            ReceiverTransmitterHandler.Connection var3 = this.ㅤࣦࣵࣥ(var1.receiver());
            if (var2 != null) {
                this.ㅤࣺ࣬ࣾ(var2);
            }

            if (var3 != null && var3 != var2) {
                this.ㅤࣺ࣬ࣾ(var3);
            }

            this.ㅤࣦࣵࣥ.put(var1.transmitter().asLong(), var1);
            this.ㅤࣺ࣬ࣾ.put(var1.receiver().asLong(), var1);
            return true;
        }

        boolean ㅤࣺ࣬ࣾ(BlockPos var1) {
            ReceiverTransmitterHandler.Connection var2;
            if ((var2 = this.ㅤࣦࣵࣥ(var1)) == null) {
                return false;
            }

            this.ㅤࣺ࣬ࣾ(var2);
            return true;
        }

        private void ㅤࣺ࣬ࣾ(ReceiverTransmitterHandler.Connection var1) {
            this.ㅤࣦࣵࣥ.remove(var1.transmitter().asLong());
            this.ㅤࣺ࣬ࣾ.remove(var1.receiver().asLong());
        }

        void ㅤࣦࣵࣥ(FriendlyByteBuf var1) {
            ObjectIterator var2 = this.ㅤࣦࣵࣥ.values().iterator();

            while (var2.hasNext()) {
                ReceiverTransmitterHandler.Connection var3 = (ReceiverTransmitterHandler.Connection)var2.next();
                var1.writeByte(var3.type().ordinal());
                var1.writeBlockPos(var3.transmitter());
                var1.writeBlockPos(var3.receiver());
            }
        }
    }
}
