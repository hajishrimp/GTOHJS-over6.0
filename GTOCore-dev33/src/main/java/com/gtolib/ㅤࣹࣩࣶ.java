package com.gtolib;

import com.gregtechceu.gtceu.api.machine.MetaMachine;
import com.gtolib.api.capability.ISuperStorage;
import com.suried.gtoutils.schedule.Schedulers;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.Level;

public final class ㅤࣹࣩࣶ {
    private ㅤࣹࣩࣶ() {
    }

    public static void ㅤࣦࣵࣥ(ISuperStorage var0) {
        Level var1;
        ㅤࣴࣨ࣪ var2;
        if ((var1 = (var2 = var0.gtolib$getStorageLink()).getLevel()) instanceof ServerLevel) {
            ServerLevel var3;
            Schedulers.of(var3 = (ServerLevel)var1).schedule(() -> {
                if (!var2.ㅤࣦࣵࣥ.isRemoved()) {
                    var2.ㅤࣦࣨࣻ();
                }
            });
        }
    }

    public static void ㅤࣦࣵࣥ(Object var0) {
        ((ISuperStorage)var0).gtolib$getStorageLink().ㅤࣺ࣬ࣾ();
    }

    public static ㅤࣴࣨ࣪ ㅤࣺ࣬ࣾ(Object var0) {
        return new ㅤࣴࣨ࣪((MetaMachine)var0);
    }
}
