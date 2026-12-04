package com.gtolib.api.wireless.energy;

import com.gregtechceu.gtceu.api.machine.MetaMachine;
import com.hepdd.gtmthings.utils.TeamUtil;
import it.unimi.dsi.fastutil.objects.Object2ObjectMaps;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import it.unimi.dsi.fastutil.objects.ObjectListIterator;
import java.math.BigInteger;
import java.util.List;
import java.util.UUID;
import net.minecraft.core.GlobalPos;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

public final class ProviderRegistry {
    private ProviderRegistry() {
    }

    public static int ㅤࣦࣵࣥ(int var0) {
        return Math.max(-1, Math.min(14, var0));
    }

    public static int ㅤࣺ࣬ࣾ(int var0) {
        return Math.max(0, Math.min(14, var0));
    }

    public static void registerTower(MetaMachine var0, List<Provider.Unit> var1, int var2, long var3) {
        ㅤࣦࣵࣥ(var0, (var4, var5, var6) -> new Provider.ㅤ࣯ࣩࣥ(var4, var5, List.copyOf(var1), ㅤࣦࣵࣥ(var2), Math.max(0L, var3)));
    }

    public static BigInteger towerCapacity(MetaMachine var0) {
        Level var1;
        if ((var1 = var0.getLevel()) instanceof ServerLevel) {
            ServerLevel var2 = (ServerLevel)var1;
            return WirelessGrid.accountIfPresent(var0.getOwnerUUID()).ㅤࣦࣵࣥ(GlobalPos.of(var2.dimension(), var0.getPos()));
        } else {
            return BigInteger.ZERO;
        }
    }

    @Nullable
    public static ProviderRegistry.TowerCharge towerCharge(MetaMachine var0) {
        WirelessGrid var1;
        Level var2;
        if ((var1 = WirelessGrid.ㅤࣺ࣬ࣾ()) != null && var1.ㅤ࣮࣭ࣺ && (var2 = var0.getLevel()) instanceof ServerLevel) {
            ServerLevel var8 = (ServerLevel)var2;
            GlobalPos var9 = GlobalPos.of(var8.dimension(), var0.getPos());
            EnergyAccount var6;
            Provider.ㅤ࣯ࣩࣥ var7;
            if ((var7 = (var6 = (EnergyAccount)var1.ㅤ࣯ࣴ࣪.get(var9)) == null ? null : (Provider.ㅤ࣯ࣩࣥ)var6.ㅤ࣭ࣤࣳ.get(var9)) == null || var7.tier() < 0) {
                return null;
            } else {
                GridNode var3;
                if ((var3 = (GridNode)var6.ㅤࣹࣦ࣪.get(GridBody.of(var9.dimension()))) == null) {
                    return null;
                } else {
                    int var4 = var7.tier();
                    BigInteger var5 = U126.ㅤࣦࣵࣥ(Math.max(0L, var3.ㅤࣲࣶࣥ[var4]), var3.ㅤࣩࣴࣻ[var4]);
                    BigInteger var12 = U126.ㅤࣦࣵࣥ(var3.ㅤ࣮ࣽࣨ[var4], var3.ㅤࣹ࣪ࣵ[var4]);
                    BigInteger var10 = var6.ㅤࣦࣵࣥ(var9);
                    if (var5.signum() > 0 && var12.signum() > 0 && var10.signum() > 0) {
                        BigInteger var11 = var10.compareTo(var12) >= 0 ? var5 : var5.multiply(var10).divide(var12);
                        return new ProviderRegistry.TowerCharge(var11, var6.ㅤࣦࣵࣥ(var7));
                    } else {
                        return new ProviderRegistry.TowerCharge(BigInteger.ZERO, var6.ㅤࣦࣵࣥ(var7));
                    }
                }
            }
        } else {
            return null;
        }
    }

    public static void releaseTower(MetaMachine var0, BigInteger var1) {
        WirelessGrid var2;
        Level var3;
        if ((var2 = WirelessGrid.ㅤࣺ࣬ࣾ()) != null && (var3 = var0.getLevel()) instanceof ServerLevel) {
            ServerLevel var7 = (ServerLevel)var3;
            GlobalPos var8 = GlobalPos.of(var7.dimension(), var0.getPos());
            Provider.ㅤ࣯ࣩࣥ var4;
            EnergyAccount var6;
            if ((var4 = (var6 = (EnergyAccount)var2.ㅤ࣯ࣴ࣪.get(var8)) == null ? null : (Provider.ㅤ࣯ࣩࣥ)var6.ㅤ࣭ࣤࣳ.get(var8)) != null && var4.tier() >= 0) {
                GridNode var5;
                if ((var5 = (GridNode)var6.ㅤࣹࣦ࣪.get(GridBody.of(var8.dimension()))) != null) {
                    var5.ㅤࣦࣵࣥ(var4.tier(), var1, var6.ㅤࣦࣵࣥ(var8));
                }

                var6.ㅤ࣭ࣩࣶ.remove(var8);
            }

            ㅤࣦࣵࣥ(var2, var8);
        }
    }

    public static boolean chargeTower(MetaMachine var0, BigInteger var1) {
        if (var1.signum() <= 0) {
            return true;
        }

        WirelessGrid var2;
        Level var3;
        if ((var2 = WirelessGrid.ㅤࣺ࣬ࣾ()) != null && var2.ㅤ࣮࣭ࣺ && (var3 = var0.getLevel()) instanceof ServerLevel) {
            ServerLevel var6 = (ServerLevel)var3;
            GlobalPos var7 = GlobalPos.of(var6.dimension(), var0.getPos());
            EnergyAccount var4;
            Provider.ㅤ࣯ࣩࣥ var5;
            if ((var5 = (var4 = (EnergyAccount)var2.ㅤ࣯ࣴ࣪.get(var7)) == null ? null : (Provider.ㅤ࣯ࣩࣥ)var4.ㅤ࣭ࣤࣳ.get(var7)) != null && var5.tier() >= 0) {
                var4.ㅤࣺ࣬ࣾ(var7.dimension()).ㅤࣦࣨࣻ(var5.tier(), U126.hi(var1), U126.lo(var1));
                var4.ㅤࣲ࣯ࣣ();
                return true;
            } else {
                return false;
            }
        } else {
            return false;
        }
    }

    public static void registerRelay(MetaMachine var0, int var1, @Nullable ResourceKey<Level> var2) {
        ㅤࣦࣵࣥ(var0, (var2x, var3, var4) -> new Provider.ㅤࣩࣸࣻ(var2x, var3, ㅤࣺ࣬ࣾ(var1), 99999999, var2 == null ? var4.dimension() : var2));
    }

    private static void ㅤࣦࣵࣥ(MetaMachine var0, ProviderRegistry.ㅤࣩࣸࣻ var1) {
        WirelessGrid var2 = WirelessGrid.ㅤࣺ࣬ࣾ();
        UUID var3 = var0.getOwnerUUID();
        Level var5;
        if (var2 != null && var2.ㅤ࣮࣭ࣺ && var3 != null && (var5 = var0.getLevel()) instanceof ServerLevel) {
            ServerLevel var4 = (ServerLevel)var5;
            GlobalPos var9 = GlobalPos.of(var4.dimension(), var0.getPos());
            EnergyAccount var6 = var2.ㅤࣦࣨࣻ(TeamUtil.getTeamUUID(var3));
            Provider var7;
            if (!(var7 = var1.create(var9, var3, var4)).equals(var6.ㅤ࣭ࣤࣳ.get(var9)) && !var7.equals(var6.ㅤࣰࣥࣳ.get(var9))) {
                EnergyAccount var8;
                if ((var8 = var2.ㅤࣦࣵࣥ(var9)) != null && var8 != var6) {
                    var8.ㅤࣲ࣯ࣣ();
                }

                var2.ㅤࣦࣵࣥ(var6, var7);
                var6.ㅤࣲ࣯ࣣ();
            }
        }
    }

    public static void unregister(MetaMachine var0) {
        WirelessGrid var1;
        Level var2;
        if ((var1 = WirelessGrid.ㅤࣺ࣬ࣾ()) != null && (var2 = var0.getLevel()) instanceof ServerLevel) {
            ServerLevel var3 = (ServerLevel)var2;
            ㅤࣦࣵࣥ(var1, GlobalPos.of(var3.dimension(), var0.getPos()));
        }
    }

    static void ㅤࣦࣵࣥ(WirelessGrid var0, GlobalPos var1) {
        EnergyAccount var2;
        if ((var2 = var0.ㅤࣦࣵࣥ(var1)) != null) {
            var2.ㅤࣲ࣯ࣣ();
        }
    }

    static void ㅤࣦࣵࣥ(WirelessGrid var0, MinecraftServer var1) {
        ObjectArrayList var2 = new ObjectArrayList();
        Object2ObjectMaps.fastForEach(var0.ㅤ࣯ࣴ࣪, var2x -> {
            GlobalPos var6 = (GlobalPos)var2x.getKey();
            ServerLevel var3x;
            if ((var3x = var1.getLevel(var6.dimension())) != null && var3x.isLoaded(var6.pos())) {
                MetaMachine var4x;
                IWirelessGridProvider var5;
                if (!((var4x = MetaMachine.getMachine(var3x, var6.pos())) instanceof IWirelessGridProvider) || !(var5 = (IWirelessGridProvider)var4x).ㅤࣦࣵࣥ()) {
                    var2.add(var6);
                }
            }
        });
        ObjectListIterator var3 = var2.iterator();

        while (var3.hasNext()) {
            GlobalPos var4 = (GlobalPos)var3.next();
            ㅤࣦࣵࣥ(var0, var4);
        }
    }

    public record TowerCharge(BigInteger energy, long[] scales) {
        public TowerCharge(BigInteger energy, long[] scales) {
            this.energy = energy;
            this.scales = scales;
        }

        public long ㅤࣦࣵࣥ(int var1) {
            return var1 >= 0 && var1 < this.scales.length ? Math.max(1L, this.scales[var1]) : 1L;
        }
    }

    interface ㅤࣩࣸࣻ {
        Provider create(GlobalPos var1, UUID var2, ServerLevel var3);
    }
}
