package com.gtolib;

import com.gtolib.api.wireless.energy.EnergyAccount;
import com.gtolib.api.wireless.energy.U126;
import com.gtolib.api.wireless.energy.WirelessGrid;
import com.hepdd.gtmthings.utils.TeamUtil;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import java.math.BigInteger;
import java.util.Iterator;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.Tag;
import net.minecraft.world.level.saveddata.SavedData;
import net.minecraft.world.level.storage.DimensionDataStorage;
import org.jetbrains.annotations.ApiStatus.ScheduledForRemoval;

@Deprecated(since = "0.6.0", forRemoval = true)
@ScheduledForRemoval(inVersion = "0.7.0")
public final class ㅤ࣭ࣺࣴ {
    private static final String ㅤࣦࣵࣥ = "wireless_energy_data";

    private ㅤ࣭ࣺࣴ() {
    }

    public static WirelessGrid ㅤࣦࣵࣥ(DimensionDataStorage var0) {
        WirelessGrid var1 = new WirelessGrid(true);
        ㅤ࣭ࣺࣴ.ㅤࣩࣸࣻ var5;
        if ((var5 = (ㅤ࣭ࣺࣴ.ㅤࣩࣸࣻ)var0.get(ㅤ࣭ࣺࣴ.ㅤࣩࣸࣻ::new, "wireless_energy_data")) != null) {
            int var2 = 0;
            Iterator var6 = var5.ㅤࣦࣵࣥ.getList("allEnergy", 10).iterator();

            while (var6.hasNext()) {
                CompoundTag var3;
                if ((var3 = (CompoundTag & Tag)var6.next()).hasUUID("u")) {
                    var2++;
                    EnergyAccount var4;
                    BigInteger var8 = U126.ㅤࣦࣵࣥ((var4 = var1.ㅤࣦࣨࣻ(TeamUtil.getTeamUUID(var3.getUUID("u")))).ㅤࣱࣳࣥ, var4.ㅤࣥࣼࣷ).add(ㅤࣦࣵࣥ(var3.getString("s")));
                    var4.ㅤࣱࣳࣥ = U126.hi(var8);
                    var4.ㅤࣥࣼࣷ = U126.lo(var8);
                }
            }

            ObjectIterator var7 = var1.ㅤࣦࣨࣻ.values().iterator();

            while (var7.hasNext()) {
                ((EnergyAccount)var7.next()).ㅤࣲࣦࣻ();
            }

            GTOCore.LOGGER
                .info(
                    "[\u65e0\u7ebf\u7535\u7f51] \u4ece {} \u8fc1\u79fb\u4e86 {} \u6761\u8bb0\u5f55\uff0c\u5408\u5e76\u4e3a {} \u4e2a\u961f\u4f0d\u8d26\u672c",
                    new Object[]{"wireless_energy_data", var2, var1.ㅤࣦࣨࣻ.size()}
                );
        }

        var1.setDirty();
        return var1;
    }

    private static BigInteger ㅤࣦࣵࣥ(String var0) {
        try {
            return var0.isEmpty() ? BigInteger.ZERO : new BigInteger(var0).max(BigInteger.ZERO);
        } catch (NumberFormatException var1) {
            return BigInteger.ZERO;
        }
    }

    static final class ㅤࣩࣸࣻ extends SavedData {
        final CompoundTag ㅤࣦࣵࣥ;

        private ㅤࣩࣸࣻ(CompoundTag var1) {
            this.ㅤࣦࣵࣥ = var1;
        }

        public CompoundTag save(CompoundTag var1) {
            return this.ㅤࣦࣵࣥ;
        }
    }
}
