package com.gtolib.api.misc;

import com.gto.datasynclib.util.ByteBufCodecExtends;
import com.gto.fastcollection.fastutil.OpenCacheHashSet;
import com.gtolib.ㅤࣩࣸࣻ;
import com.gtolib.ㅤࣦ࣭ࣻ;
import com.gtolib.api.data.GTODimensions;
import com.gtolib.api.network.NetworkPack;
import com.hepdd.gtmthings.utils.TeamUtil;
import earth.terrarium.adastra.api.planets.Planet;
import earth.terrarium.adastra.api.planets.PlanetApi;
import java.util.Collections;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.Level;

public final class PlanetManagement {
    private static final NetworkPack ㅤࣦࣵࣥ = NetworkPack.registerC2S(
        "planetC2S", (var0, var1) -> ㅤࣺ࣬ࣾ(var0, GTODimensions.getDimensionKey((ResourceLocation)ByteBufCodecExtends.RESOURCE_LOCATION_CODEC.decode(var1)))
    );
    private static final NetworkPack ㅤࣺ࣬ࣾ = NetworkPack.registerS2C(
        "planetS2C", (var0, var1) -> ㅤ࣮࣭ࣺ(GTODimensions.getDimensionKey((ResourceLocation)ByteBufCodecExtends.RESOURCE_LOCATION_CODEC.decode(var1)))
    );

    public static void checkPlanetIsUnlocked(ResourceKey<Level> var0) {
        if (!isClientUnlocked(var0)) {
            ㅤࣦࣵࣥ.send(var1 -> ByteBufCodecExtends.RESOURCE_LOCATION_CODEC.encode(var1, var0.location()));
        }
    }

    public static void ㅤࣦࣵࣥ(ServerPlayer var0, ResourceKey<Level> var1) {
        ㅤࣺ࣬ࣾ.send(var1x -> ByteBufCodecExtends.RESOURCE_LOCATION_CODEC.encode(var1x, var1.location()), var0);
    }

    public static boolean isClientUnlocked(ResourceKey<Level> var0) {
        if (var0 == null) {
            return false;
        } else {
            return var0 == GTODimensions.OVERWORLD ? true : ㅤࣩࣸࣻ.ㅤ࣮࣭ࣺ.contains(var0);
        }
    }

    public static void ㅤ࣮࣭ࣺ(ResourceKey<Level> var0) {
        if (var0 != null) {
            ㅤࣩࣸࣻ.ㅤ࣮࣭ࣺ.add(var0);
        }
    }

    public static void ㅤࣺ࣬ࣾ(ServerPlayer var0, ResourceKey<Level> var1) {
        if (var1 != GTODimensions.OVERWORLD) {
            if (isUnlocked(var0, var1)) {
                ㅤࣦࣵࣥ(var0, var1);
            }
        }
    }

    public static boolean isUnlocked(ServerPlayer var0, ResourceKey<Level> var1) {
        if (var1 == null) {
            return false;
        } else {
            return var1 == GTODimensions.OVERWORLD
                ? true
                : ㅤࣦ࣭ࣻ.ㅤࣺ࣬ࣾ.ㅤ࣮࣭ࣺ().getOrDefault(TeamUtil.getTeamUUID(var0.getUUID()), Collections.emptySet()).contains(var1);
        }
    }

    public static boolean isUnlocked(UUID var0, ResourceKey<Level> var1) {
        if (var1 == null) {
            return false;
        } else {
            return var1 == GTODimensions.OVERWORLD ? true : ㅤࣦ࣭ࣻ.ㅤࣺ࣬ࣾ.ㅤ࣮࣭ࣺ().getOrDefault(TeamUtil.getTeamUUID(var0), Collections.emptySet()).contains(var1);
        }
    }

    public static void unlock(UUID var0, ResourceKey<Level> var1) {
        if (var1 != null) {
            ㅤࣦ࣭ࣻ.ㅤࣺ࣬ࣾ.ㅤ࣮࣭ࣺ().computeIfAbsent(TeamUtil.getTeamUUID(var0), var0x -> new OpenCacheHashSet()).add(var1);
            ㅤࣦ࣭ࣻ.ㅤࣺ࣬ࣾ.setDirty();
        }
    }

    public static int requiredTier(Planet var0, ResourceKey<Level> var1) {
        return Math.max(var0.tier(), ㅤࣺ࣬ࣾ(var0, var1));
    }

    public static int ㅤࣺ࣬ࣾ(Planet var0, ResourceKey<Level> var1) {
        if (var0.tier() < 10) {
            if (var0.dimension() == GTODimensions.BARNARDA_C) {
                return 8;
            }

            Planet var2;
            if ((var2 = PlanetApi.API.getPlanet(var1)) == null) {
                return 7;
            }

            ResourceKey var3 = var0.dimension();
            Optional var6 = var2.orbit();
            Optional var4 = var0.orbit();
            if (var6.isPresent() && var6.get() == var3) {
                return 1;
            }

            if (var4.isPresent() && var4.get() == var1) {
                return 1;
            }

            if (!Objects.equals(GTODimensions.getGalaxy(var0.dimension()), GTODimensions.getGalaxy(var1))) {
                return 7;
            }

            int var7;
            if ((var7 = GTODimensions.getPlanetDistances(var3)) > 0) {
                int var5;
                if ((var5 = GTODimensions.getPlanetDistances(var1)) == 0) {
                    return 7;
                }

                return Math.max(1, Math.min(6, Math.abs(var7 - var5)));
            }
        }

        return var0.tier();
    }
}
