package com.gtolib;

import com.gtolib.api.network.NetworkPack;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.function.Consumer;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.phys.Vec3;

public final class ㅤࣾࣽ࣬ {
    public static final byte ㅤࣦࣵࣥ = 0;
    public static final byte ㅤࣺ࣬ࣾ = 1;
    public static final byte ㅤ࣮࣭ࣺ = 2;
    public static final byte ㅤࣦࣨࣻ = 3;
    public static final byte ㅤ࣯ࣴ࣪ = 4;
    public static final byte ㅤࣱࣳࣥ = 5;
    public static final byte ㅤࣥࣼࣷ = 0;
    public static final byte ㅤࣹࣳࣷ = 1;
    public static final byte ㅤࣲ࣯ࣣ = 2;
    public static final int ㅤࣲࣦࣻ = 64;
    private static ㅤࣾࣽ࣬.ㅤࣩࣸࣻ ㅤࣰࣥࣳ = var0 -> {};
    private static final NetworkPack ㅤ࣭ࣩࣶ = NetworkPack.registerS2C("gtocoreImplantSync", (var0, var1) -> ㅤࣰࣥࣳ.receive(var1));
    public static final NetworkPack ㅤ࣭ࣤࣳ = NetworkPack.registerC2S("gtocoreImplantAct", ㅤࣦ࣬ࣳ::ㅤࣦࣵࣥ);

    private ㅤࣾࣽ࣬() {
    }

    public static void ㅤࣦࣵࣥ() {
    }

    public static void ㅤࣦࣵࣥ(ㅤࣾࣽ࣬.ㅤࣩࣸࣻ var0) {
        ㅤࣰࣥࣳ = var0;
    }

    public static void ㅤࣦࣵࣥ(ServerPlayer var0, Consumer<FriendlyByteBuf> var1) {
        ㅤ࣭ࣩࣶ.send(var1, var0);
    }

    public static void ㅤࣦࣵࣥ(ServerLevel var0, Vec3 var1, Consumer<FriendlyByteBuf> var2) {
        ArrayList var3 = null;
        Iterator var5 = var0.players().iterator();

        while (var5.hasNext()) {
            ServerPlayer var4;
            if (!((var4 = (ServerPlayer)var5.next()).distanceToSqr(var1) > 4096.0)) {
                if (var3 == null) {
                    var3 = new ArrayList(4);
                }

                var3.add(var4);
            }
        }

        if (var3 != null) {
            ㅤ࣭ࣩࣶ.send(var2, var3);
        }
    }

    public static void ㅤࣦࣵࣥ(FriendlyByteBuf var0, Vec3 var1) {
        var0.writeDouble(var1.x);
        var0.writeDouble(var1.y);
        var0.writeDouble(var1.z);
    }

    public static Vec3 ㅤࣦࣵࣥ(FriendlyByteBuf var0) {
        return new Vec3(var0.readDouble(), var0.readDouble(), var0.readDouble());
    }

    public interface ㅤࣩࣸࣻ {
        void receive(FriendlyByteBuf var1);
    }
}
