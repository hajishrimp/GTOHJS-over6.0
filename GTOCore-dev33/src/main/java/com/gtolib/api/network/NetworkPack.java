package com.gtolib.api.network;

import com.gregtechceu.gtceu.utils.GTUtil;
import com.gtolib.ㅤࣧࣴࣥ;
import com.gtolib.ㅤࣩࣩ࣬;
import com.gtolib.utils.GTOUtils;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;

public interface NetworkPack {
    static NetworkPack registerS2C(String var0, BiConsumer<Object[], FriendlyByteBuf> var1, BiConsumer<Player, FriendlyByteBuf> var2) {
        return ㅤࣧࣴࣥ.ㅤࣦࣵࣥ(var0.hashCode(), var1, var2);
    }

    static NetworkPack ㅤࣺ࣬ࣾ(String var0, BiConsumer<Object[], FriendlyByteBuf> var1, BiConsumer<ServerPlayer, FriendlyByteBuf> var2) {
        return ㅤࣩࣩ࣬.ㅤࣦࣵࣥ(var0.hashCode(), var1, var2);
    }

    static NetworkPack registerS2C(String var0, BiConsumer<Player, FriendlyByteBuf> var1) {
        return ㅤࣧࣴࣥ.ㅤࣦࣵࣥ(var0.hashCode(), GTOUtils.ㅤࣦࣵࣥ, var1);
    }

    static NetworkPack registerC2S(String var0, BiConsumer<ServerPlayer, FriendlyByteBuf> var1) {
        return ㅤࣩࣩ࣬.ㅤࣦࣵࣥ(var0.hashCode(), GTOUtils.ㅤࣦࣵࣥ, var1);
    }

    static NetworkPack ㅤࣦࣵࣥ(int var0, BiConsumer<Object[], FriendlyByteBuf> var1, BiConsumer<Player, FriendlyByteBuf> var2) {
        return ㅤࣧࣴࣥ.ㅤࣦࣵࣥ(var0, var1, var2);
    }

    static NetworkPack ㅤࣺ࣬ࣾ(int var0, BiConsumer<Object[], FriendlyByteBuf> var1, BiConsumer<ServerPlayer, FriendlyByteBuf> var2) {
        return ㅤࣩࣩ࣬.ㅤࣦࣵࣥ(var0, var1, var2);
    }

    static NetworkPack ㅤࣦࣵࣥ(int var0, BiConsumer<Player, FriendlyByteBuf> var1) {
        return ㅤࣧࣴࣥ.ㅤࣦࣵࣥ(var0, GTOUtils.ㅤࣦࣵࣥ, var1);
    }

    static NetworkPack ㅤࣺ࣬ࣾ(int var0, BiConsumer<ServerPlayer, FriendlyByteBuf> var1) {
        return ㅤࣩࣩ࣬.ㅤࣦࣵࣥ(var0, GTOUtils.ㅤࣦࣵࣥ, var1);
    }

    void send(Consumer<FriendlyByteBuf> var1, Object... var2);

    default void send(Object... var1) {
        this.send(GTUtil.NOOP_CONSUMER, var1);
    }
}
