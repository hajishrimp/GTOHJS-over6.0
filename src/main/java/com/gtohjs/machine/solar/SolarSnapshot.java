package com.gtohjs.machine.solar;

import com.gtohjs.GTOHJS;
import net.minecraft.core.BlockPos;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.ChunkPos;
import net.minecraftforge.network.NetworkDirection;
import net.minecraftforge.network.NetworkRegistry;
import net.minecraftforge.network.PacketDistributor;
import net.minecraftforge.network.simple.SimpleChannel;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Consumer;

/** A complete chunk replacement, including an empty map on release. Sent only server to client. */
public record SolarSnapshot(ResourceLocation dimension, long chunk, boolean animate, Map<BlockPos, Integer> poses) {
    private static final String VERSION = "2";
    private static final SimpleChannel CHANNEL = NetworkRegistry.newSimpleChannel(
            GTOHJS.id("solar_panels"), () -> VERSION, VERSION::equals, VERSION::equals);
    private static volatile Consumer<SolarSnapshot> receiver = ignored -> {};

    static void register() {
        CHANNEL.messageBuilder(SolarSnapshot.class, 0, NetworkDirection.PLAY_TO_CLIENT)
                .encoder(SolarSnapshot::encode)
                .decoder(SolarSnapshot::decode)
                .consumerMainThread((snapshot, context) -> receiver.accept(snapshot))
                .add();
    }

    public static void receiveWith(Consumer<SolarSnapshot> handler) {
        receiver = handler;
    }

    void send(PacketDistributor.PacketTarget target) {
        CHANNEL.send(target, this);
    }

    private void encode(FriendlyByteBuf buffer) {
        buffer.writeResourceLocation(dimension);
        buffer.writeLong(chunk);
        buffer.writeBoolean(animate);
        buffer.writeVarInt(poses.size());
        poses.forEach((pos, pose) -> {
            buffer.writeBlockPos(pos);
            buffer.writeVarInt(pose);
        });
    }

    private static SolarSnapshot decode(FriendlyByteBuf buffer) {
        ResourceLocation dimension = buffer.readResourceLocation();
        long chunk = buffer.readLong();
        boolean animate = buffer.readBoolean();
        int count = buffer.readVarInt();
        if (count < 0 || count > 65536) throw new IllegalArgumentException("Invalid solar panel count");
        var poses = new HashMap<BlockPos, Integer>();
        for (int i = 0; i < count; i++) {
            BlockPos pos = buffer.readBlockPos();
            int index = buffer.readVarInt();
            if (ChunkPos.asLong(pos) != chunk || index < 0 || index >= SolarLayout.PANEL_COUNT ||
                    poses.put(pos, index) != null) {
                throw new IllegalArgumentException("Invalid solar panel position or pose");
            }
        }
        return new SolarSnapshot(dimension, chunk, animate, Map.copyOf(poses));
    }
}
