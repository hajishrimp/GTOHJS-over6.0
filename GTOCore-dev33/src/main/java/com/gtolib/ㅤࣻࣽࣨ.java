package com.gtolib;

import com.gtolib.api.network.NetworkPack;
import com.gtolib.drone.DroneServer;
import com.gtolib.drone.client.DroneClient;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.Vec3;

public final class ㅤࣻࣽࣨ {
    public static final NetworkPack ㅤࣦࣵࣥ = NetworkPack.registerS2C("gtocoreDroneState", (var0, var1) -> {
        if (var1.readBoolean()) {
            DroneClient.ㅤࣦࣵࣥ(var1.readVarInt(), var1.readLong(), var1.readLong(), ㅤࣲࣹࣳ.ㅤࣦࣵࣥ(var1, var0.level().dimension().location()), ㅤࣻࣻࣻ.ㅤࣺ࣬ࣾ(var1));
        } else {
            DroneClient.ㅤࣦࣵࣥ(false);
        }
    });
    public static final NetworkPack ㅤࣺ࣬ࣾ = NetworkPack.registerS2C("gtocoreDronePower", (var0, var1) -> DroneClient.ㅤࣦࣵࣥ(var1.readLong(), var1.readLong()));
    public static final NetworkPack ㅤ࣮࣭ࣺ = NetworkPack.registerS2C(
        "gtocoreDroneCamera",
        (var0, var1) -> DroneClient.ㅤࣦࣵࣥ(new Vec3(var1.readDouble(), var1.readDouble(), var1.readDouble()), var1.readFloat(), var1.readFloat())
    );
    public static final NetworkPack ㅤࣦࣨࣻ = NetworkPack.registerS2C("gtocoreDroneSnapshot", (var0, var1) -> DroneClient.ㅤࣲࣶࣥ().ㅤࣦࣵࣥ(var1));
    public static final NetworkPack ㅤ࣯ࣴ࣪ = NetworkPack.registerS2C("gtocoreDroneSearchFilter", (var0, var1) -> DroneClient.ㅤࣦࣵࣥ(ㅤࣻࣻࣻ.ㅤࣺ࣬ࣾ(var1)));
    public static final NetworkPack ㅤࣱࣳࣥ = NetworkPack.registerS2C("gtocoreDroneSearchResults", (var0, var1) -> DroneClient.ㅤࣦࣵࣥ(var1));
    static final NetworkPack ㅤࣥࣼࣷ = NetworkPack.registerS2C("gtocoreDroneInspection", (var0, var1) -> ㅤࣲࣩࣧ.ㅤࣦࣵࣥ(var1));
    private static final NetworkPack ㅤࣹࣳࣷ = NetworkPack.registerC2S("gtocoreDroneControl", DroneServer::ㅤࣦࣵࣥ);

    private ㅤࣻࣽࣨ() {
    }

    public static void ㅤࣦࣵࣥ() {
    }

    public static void ㅤࣺ࣬ࣾ() {
        ㅤࣹࣳࣷ.send(var0 -> var0.writeByte(0));
    }

    public static void ㅤ࣮࣭ࣺ() {
        ㅤࣹࣳࣷ.send(var0 -> var0.writeByte(9));
    }

    public static void ㅤࣦࣵࣥ(Vec3 var0, float var1, float var2) {
        ㅤࣹࣳࣷ.send(var3 -> {
            var3.writeByte(1);
            var3.writeDouble(var0.x);
            var3.writeDouble(var0.y);
            var3.writeDouble(var0.z);
            var3.writeFloat(var1);
            var3.writeFloat(var2);
        });
    }

    public static void ㅤࣦࣵࣥ(ㅤࣲࣹࣳ var0) {
        ㅤࣹࣳࣷ.send(var1 -> {
            var1.writeByte(2);
            var0.ㅤࣦࣵࣥ(var1);
        });
    }

    public static void ㅤࣦࣵࣥ(boolean var0, float var1, float var2) {
        ㅤࣹࣳࣷ.send(var3 -> {
            var3.writeByte(var0 ? 3 : 4);
            var3.writeFloat(var1);
            var3.writeFloat(var2);
        });
    }

    public static void ㅤࣦࣵࣥ(BlockPos var0) {
        ㅤࣹࣳࣷ.send(var1 -> {
            var1.writeByte(11);
            var1.writeBoolean(var0 != null);
            if (var0 != null) {
                var1.writeBlockPos(var0);
            }
        });
    }

    public static void ㅤࣦࣵࣥ(int var0) {
        ㅤࣹࣳࣷ.send(var1 -> {
            var1.writeByte(7);
            var1.writeVarInt(var0);
        });
    }

    public static void ㅤࣦࣨࣻ() {
        ㅤࣹࣳࣷ.send(var0 -> var0.writeByte(8));
    }

    public static void ㅤ࣯ࣴ࣪() {
        ㅤࣹࣳࣷ.send(var0 -> var0.writeByte(10));
    }

    public static void ㅤࣦࣵࣥ(boolean var0) {
        ㅤࣹࣳࣷ.send(var1 -> {
            var1.writeByte(12);
            var1.writeBoolean(var0);
        });
    }

    public static void ㅤࣦࣵࣥ(int var0, ㅤࣱࣣ࣪ var1) {
        ㅤࣹࣳࣷ.send(var2 -> {
            var2.writeByte(5);
            var2.writeVarInt(var0);
            var2.writeVarInt(var1.first().getX());
            var2.writeVarInt(var1.first().getY());
            var2.writeVarInt(var1.first().getZ());
            var2.writeVarInt(var1.second().getX());
            var2.writeVarInt(var1.second().getY());
            var2.writeVarInt(var1.second().getZ());
            var2.writeBoolean(var1.circle());
        });
    }

    public static void ㅤࣺ࣬ࣾ(int var0) {
        ㅤࣹࣳࣷ.send(var1 -> {
            var1.writeByte(6);
            var1.writeVarInt(var0);
        });
    }
}
