package com.gtolib;

import com.gregtechceu.gtceu.GTCEu;
import com.gtolib.api.network.NetworkPack;
import dev.architectury.networking.NetworkManager.PacketContext;
import dev.architectury.networking.simple.BaseC2SMessage;
import dev.architectury.networking.simple.MessageType;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import org.jetbrains.annotations.NotNull;

public final class ㅤࣩࣩ࣬ extends BaseC2SMessage {
    private static final NetworkPack ㅤࣦࣵࣥ = (var0, var1) -> {};
    private static final MessageType ㅤࣺ࣬ࣾ = GTOCore.ㅤ࣯ࣴ࣪.registerC2S("c", ㅤࣩࣩ࣬::new);
    private static final Int2ObjectOpenHashMap<BiConsumer<ServerPlayer, FriendlyByteBuf>> ㅤ࣮࣭ࣺ = new Int2ObjectOpenHashMap();
    private final int ㅤࣦࣨࣻ;
    private Consumer<FriendlyByteBuf> ㅤ࣯ࣴ࣪;
    private FriendlyByteBuf ㅤࣱࣳࣥ;

    public static synchronized NetworkPack ㅤࣦࣵࣥ(int var0, BiConsumer<Object[], FriendlyByteBuf> var1, BiConsumer<ServerPlayer, FriendlyByteBuf> var2) {
        if (ㅤ࣮࣭ࣺ.put(var0, var2) != null) {
            throw new IllegalArgumentException("Duplicate channel id: " + var0);
        } else {
            return GTCEu.isClientSide() ? (var2x, var3) -> new ㅤࣩࣩ࣬(var0, var3x -> {
                var1.accept(var3, var3x);
                var2x.accept(var3x);
            }).sendToServer() : ㅤࣦࣵࣥ;
        }
    }

    private ㅤࣩࣩ࣬(int var1, @NotNull Consumer<FriendlyByteBuf> var2) {
        this.ㅤࣦࣨࣻ = var1;
        this.ㅤ࣯ࣴ࣪ = var2;
    }

    private ㅤࣩࣩ࣬(FriendlyByteBuf var1) {
        this.ㅤࣦࣨࣻ = var1.readVarInt();
        this.ㅤࣱࣳࣥ = new FriendlyByteBuf(var1.copy());
    }

    public MessageType getType() {
        return ㅤࣺ࣬ࣾ;
    }

    public void write(FriendlyByteBuf var1) {
        var1.writeVarInt(this.ㅤࣦࣨࣻ);
        this.ㅤ࣯ࣴ࣪.accept(var1);
    }

    public void handle(PacketContext var1) {
        if (this.ㅤࣱࣳࣥ != null) {
            FriendlyByteBuf var2 = this.ㅤࣱࣳࣥ;
            this.ㅤࣱࣳࣥ = null;

            try {
                Player var5;
                if ((var5 = var1.getPlayer()) instanceof ServerPlayer) {
                    ServerPlayer var6 = (ServerPlayer)var5;
                    ((BiConsumer)ㅤ࣮࣭ࣺ.get(this.ㅤࣦࣨࣻ)).accept(var6, var2);
                }
            } finally {
                var2.release();
            }
        }
    }
}
