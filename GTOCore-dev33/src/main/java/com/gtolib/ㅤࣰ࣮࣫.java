package com.gtolib;

import com.gtocore.config.GTOConfig;
import com.gtolib.utils.ServerUtils;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.level.storage.PrimaryLevelData;

public final class ㅤࣰ࣮࣫ {
    private ㅤࣰ࣮࣫() {
    }

    public static void ㅤࣦࣵࣥ(PrimaryLevelData var0, CompoundTag var1) {
        ㅤ࣮ࣶࣳ var2;
        if ((var2 = ((ㅤࣩ࣯ࣧ)var0.settings).gto$getRuleData()) != null) {
            var2.ㅤ࣮࣭ࣺ(var1);
        }

        CompoundTag var3 = ServerUtils.ㅤࣺ࣬ࣾ();
        var1.putBoolean("gto$SelfRestraint", var3.getBoolean("srm") || GTOConfig.INSTANCE.gamePlay.selfRestraint);
        var1.putBoolean("gto$Dev", var3.getBoolean("dev") || GTOConfig.INSTANCE.devMode.dev);
    }
}
