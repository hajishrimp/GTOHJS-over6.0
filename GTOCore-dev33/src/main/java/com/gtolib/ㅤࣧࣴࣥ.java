package com.gtolib;

import com.gtolib.api.network.NetworkPack;
import dev.architectury.networking.NetworkManager.PacketContext;
import dev.architectury.networking.simple.BaseS2CMessage;
import dev.architectury.networking.simple.MessageType;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import org.jetbrains.annotations.NotNull;

public final class ㅤࣧࣴࣥ extends BaseS2CMessage {
    private static final MessageType ㅤࣦࣵࣥ = GTOCore.ㅤ࣯ࣴ࣪.registerS2C("s", ㅤࣧࣴࣥ::new);
    private static final Int2ObjectOpenHashMap<BiConsumer<Player, FriendlyByteBuf>> ㅤࣺ࣬ࣾ = new Int2ObjectOpenHashMap();
    private final int ㅤ࣮࣭ࣺ;
    private Consumer<FriendlyByteBuf> ㅤࣦࣨࣻ;
    private FriendlyByteBuf ㅤ࣯ࣴ࣪;

    public static synchronized NetworkPack ㅤࣦࣵࣥ(int var0, BiConsumer<Object[], FriendlyByteBuf> var1, BiConsumer<Player, FriendlyByteBuf> var2) {
        if (ㅤࣺ࣬ࣾ.put(var0, var2) != null) {
            throw new IllegalArgumentException("Duplicate channel id: " + var0);
        } else {
            return (var2x, var3) -> {
                ㅤࣧࣴࣥ var4 = new ㅤࣧࣴࣥ(var0, var3x -> {
                    var1.accept(var3, var3x);
                    var2x.accept(var3x);
                });
                switch (var3[0]) {
                    case MinecraftServer var8:
                        var4.sendToAll(var8);
                        return;
                    case ServerPlayer var7:
                        var4.sendTo(var7);
                        return;
                    case Iterable var6:
                        var4.sendTo(var6);
                        return;
                    default:
                        throw new IllegalArgumentException("Invalid type: " + var3[0].getClass().getName());
                }
            };
        }
    }

    private ㅤࣧࣴࣥ(int var1, @NotNull Consumer<FriendlyByteBuf> var2) {
        this.ㅤ࣮࣭ࣺ = var1;
        this.ㅤࣦࣨࣻ = var2;
    }

    private ㅤࣧࣴࣥ(FriendlyByteBuf var1) {
        this.ㅤ࣮࣭ࣺ = var1.readVarInt();
        this.ㅤ࣯ࣴ࣪ = new FriendlyByteBuf(var1.copy());
    }

    public MessageType getType() {
        return ㅤࣦࣵࣥ;
    }

    public void write(FriendlyByteBuf var1) {
        var1.writeVarInt(this.ㅤ࣮࣭ࣺ);
        this.ㅤࣦࣨࣻ.accept(var1);
    }

    public void handle(PacketContext var1) {
        if (this.ㅤ࣯ࣴ࣪ != null) {
            FriendlyByteBuf var2 = this.ㅤ࣯ࣴ࣪;
            this.ㅤ࣯ࣴ࣪ = null;

            try {
                ((BiConsumer)ㅤࣺ࣬ࣾ.get(this.ㅤ࣮࣭ࣺ)).accept(var1.getPlayer(), var2);
            } finally {
                var2.release();
            }
        }
    }
}
