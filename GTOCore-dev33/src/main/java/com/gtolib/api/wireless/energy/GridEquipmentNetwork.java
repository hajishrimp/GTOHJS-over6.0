package com.gtolib.api.wireless.energy;

import com.gregtechceu.gtceu.api.machine.MetaMachine;
import com.gtocore.common.wireless.energy.map.GridMapLang;
import com.gtocore.common.wireless.energy.map.GridMapUIFactory;
import com.gtocore.integration.Mods;
import com.gtolib.ㅤ࣯ࣣࣤ;
import com.gtolib.ㅤࣴ࣫࣬;
import com.gtolib.api.network.NetworkPack;
import com.gtolib.api.scope.GTOScopes;
import com.suried.gtoutils.schedule.ScopeKey;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.Level;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import org.jetbrains.annotations.Nullable;

public final class GridEquipmentNetwork {
    public static final int ㅤࣦࣵࣥ = 128;
    private static final int ㅤࣺ࣬ࣾ = 0;
    private static final int ㅤ࣮࣭ࣺ = 1;
    private static final int ㅤࣦࣨࣻ = 2;
    private static final int ㅤ࣯ࣴ࣪ = 3;
    private static final ScopeKey<GridEquipmentNetwork.ㅤ࣯ࣩࣥ> ㅤࣱࣳࣥ = ScopeKey.of("grid_equipment");
    private static final NetworkPack ㅤࣥࣼࣷ = NetworkPack.registerS2C(
        "gtocoreGridEquipmentOpen", (var0, var1) -> GridEquipmentNetwork.ㅤࣩࣸࣻ.ㅤࣦࣵࣥ((ResourceKey<Level>)GridView.ㅤࣦࣨࣻ.decode(var1))
    );
    private static final NetworkPack ㅤࣹࣳࣷ = NetworkPack.registerS2C("gtocoreGridEquipmentData", (var0, var1) -> GridEquipmentNetwork.ㅤࣩࣸࣻ.ㅤࣦࣵࣥ(var1));
    private static final NetworkPack ㅤࣲ࣯ࣣ = NetworkPack.registerC2S("gtocoreGridEquipmentRequest", (var0, var1) -> {
        short var2 = var1.readUnsignedByte();
        ResourceKey var3 = (ResourceKey)GridView.ㅤࣦࣨࣻ.decode(var1);
        long var4 = var2 == 1 ? var1.readLong() : 0L;
        var0.server.execute(() -> ㅤࣦࣵࣥ(var0, var2, var3, var4));
    });

    private GridEquipmentNetwork() {
    }

    public static void ㅤࣦࣵࣥ() {
        GTOScopes.PLAYER.install("grid_equipment", (var0, var1) -> var0.provide(ㅤࣱࣳࣥ, new GridEquipmentNetwork.ㅤ࣯ࣩࣥ()));
    }

    public static void open(ServerPlayer var0, ResourceKey<Level> var1) {
        ㅤࣥࣼࣷ.send(var1x -> GridView.ㅤࣦࣨࣻ.encode(var1x, var1), var0);
    }

    public static void ㅤࣦࣵࣥ(ResourceKey<Level> var0) {
        ㅤࣦࣵࣥ(0, var0, 0L);
    }

    public static void ㅤࣦࣵࣥ(ResourceKey<Level> var0, BlockPos var1) {
        ㅤࣦࣵࣥ(1, var0, var1.asLong());
    }

    public static void ㅤࣺ࣬ࣾ(ResourceKey<Level> var0) {
        ㅤࣦࣵࣥ(2, var0, 0L);
    }

    public static void ㅤ࣮࣭ࣺ(ResourceKey<Level> var0) {
        ㅤࣦࣵࣥ(3, var0, 0L);
    }

    private static void ㅤࣦࣵࣥ(int var0, ResourceKey<Level> var1, long var2) {
        ㅤࣲ࣯ࣣ.send(var4 -> {
            var4.writeByte(var0);
            GridView.ㅤࣦࣨࣻ.encode(var4, var1);
            if (var0 == 1) {
                var4.writeLong(var2);
            }
        });
    }

    private static void ㅤࣦࣵࣥ(ServerPlayer var0, int var1, ResourceKey<Level> var2, long var3) {
        GridEquipmentNetwork.ㅤ࣯ࣩࣥ var5;
        if ((var5 = (GridEquipmentNetwork.ㅤ࣯ࣩࣥ)GTOScopes.PLAYER.lookup(var0, ㅤࣱࣳࣥ)) != null && !var0.hasDisconnected()) {
            if (var1 == 3) {
                var5.ㅤ࣯ࣴ࣪.clear();
                var5.ㅤࣦࣨࣻ = EnergyAccount.ㅤࣦࣵࣥ;
                var5.ㅤ࣮࣭ࣺ = null;
            } else {
                long var6 = var0.serverLevel().getGameTime();
                if (var1 == 0) {
                    if (var5.ㅤࣦࣵࣥ == -9223372036854775808L || var6 < var5.ㅤࣦࣵࣥ || var6 - var5.ㅤࣦࣵࣥ >= 20L) {
                        var5.ㅤࣦࣵࣥ = var6;
                        ㅤࣦࣵࣥ(var0, var5, var2);
                    }
                } else if (var6 != var5.ㅤࣺ࣬ࣾ) {
                    var5.ㅤࣺ࣬ࣾ = var6;
                    if (var1 == 2) {
                        GridMapUIFactory.open(var0, GridView.dimRef(GridBody.of(var2)));
                    } else if (var1 == 1 && var0.hasPermissions(2) && var2 == var5.ㅤ࣮࣭ࣺ) {
                        EnergyAccount var8;
                        if ((var8 = WirelessGrid.accountIfPresent(var0.getUUID())) == var5.ㅤࣦࣨࣻ && !var8.isNone()) {
                            EnergyPort var12 = (EnergyPort)var5.ㅤ࣯ࣴ࣪.get(var3);
                            ServerLevel var11 = var0.server.getLevel(var2);
                            if (var12 != null && var11 != null && var12.account() == var8) {
                                MetaMachine var9;
                                if ((var9 = var12.ㅤࣦࣵࣥ()) != null
                                    && !var9.isRemoved()
                                    && var9.getLevel() == var11
                                    && var9.getPos().asLong() == var3
                                    && var11.hasChunkAt(var9.getPos())) {
                                    BlockPos var10 = var9.getPos();
                                    var0.closeContainer();
                                    var0.teleportTo(var11, var10.getX() + 0.5, var10.getY() + 1, var10.getZ() + 0.5, var0.getYRot(), var0.getXRot());
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    private static void ㅤࣦࣵࣥ(ServerPlayer var0, GridEquipmentNetwork.ㅤ࣯ࣩࣥ var1, ResourceKey<Level> var2) {
        ServerLevel var3 = var0.server.getLevel(var2);
        EnergyAccount var4 = WirelessGrid.accountIfPresent(var0.getUUID());
        var1.ㅤ࣮࣭ࣺ = var2;
        var1.ㅤࣦࣨࣻ = var4;
        var1.ㅤ࣯ࣴ࣪.clear();
        ObjectArrayList var8;
        int var9 = (var8 = var3 != null && !var4.isNone() ? ㅤ࣯ࣣࣤ.ㅤࣦࣵࣥ(var3, var4, var1.ㅤ࣯ࣴ࣪) : ㅤ࣯ࣣࣤ.ㅤࣦࣵࣥ).size();

        for (short var5 = 0; var5 < var9 || var5 == 0; var5 += 128) {
            short var6 = var5;
            int var7 = Math.min(128, var9 - var5);
            ㅤࣹࣳࣷ.send(var7x -> {
                GridView.ㅤࣦࣨࣻ.encode(var7x, var2);
                var7x.writeLong(var1.ㅤࣦࣵࣥ);
                var7x.writeVarInt(var9);
                var7x.writeVarInt(var6);
                var7x.writeVarInt(var7);
                var7x.writeBoolean(var0.hasPermissions(2));
                int var8x = var6;

                for (int var9x = var6 + var7; var8x < var9x; var8x++) {
                    ((ㅤ࣯ࣣࣤ.ㅤࣩࣸࣻ)var8.get(var8x)).ㅤࣦࣵࣥ(var7x);
                }
            }, var0);
        }
    }

    static final class ㅤ࣯ࣩࣥ {
        long ㅤࣦࣵࣥ = -9223372036854775808L;
        long ㅤࣺ࣬ࣾ = -9223372036854775808L;
        @Nullable
        ResourceKey<Level> ㅤ࣮࣭ࣺ;
        EnergyAccount ㅤࣦࣨࣻ = EnergyAccount.ㅤࣦࣵࣥ;
        final Long2ObjectOpenHashMap<EnergyPort> ㅤ࣯ࣴ࣪ = new Long2ObjectOpenHashMap();
    }

    @OnlyIn(Dist.CLIENT)
    static final class ㅤࣩࣸࣻ {
        private ㅤࣩࣸࣻ() {
        }

        static void ㅤࣦࣵࣥ(ResourceKey<Level> var0) {
            if (!Mods.XAERO_WORLDMAP.isLoaded() || !ㅤࣴ࣫࣬.ㅤࣦࣵࣥ(var0)) {
                LocalPlayer var1;
                if ((var1 = Minecraft.getInstance().player) != null) {
                    var1.displayClientMessage(GridMapLang.DEVICE_MAP_UNAVAILABLE, true);
                }
            }
        }

        static void ㅤࣦࣵࣥ(FriendlyByteBuf var0) {
            Screen var1;
            if ((var1 = Minecraft.getInstance().screen) instanceof ㅤࣴ࣫࣬) {
                ㅤࣴ࣫࣬ var2;
                (var2 = (ㅤࣴ࣫࣬)var1).ㅤࣦࣵࣥ(var0);
            }
        }
    }
}
