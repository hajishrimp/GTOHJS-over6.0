package com.gtolib;

import com.gto.fastcollection.fastutil.O2OOpenCacheHashMap;
import java.util.Map;
import java.util.function.Supplier;
import net.minecraft.nbt.Tag;

public final class ㅤࣰࣲࣺ {
    private static final Map<String, Supplier<ㅤ࣭࣫ࣥ>> ㅤࣦࣵࣥ;

    public static ㅤ࣭࣫ࣥ ㅤࣦࣵࣥ(String var0, Tag var1) {
        Supplier var2;
        if ((var2 = ㅤࣦࣵࣥ.get(var0)) == null) {
            throw new IllegalArgumentException("Unregistered trading strategy type: " + var0 + ", please check if it is registered in STRATEGY_REGISTRY");
        }

        try {
            return ((ㅤ࣭࣫ࣥ)var2.get()).ㅤࣦࣵࣥ(var1);
        } catch (Exception var3) {
            throw new IllegalArgumentException("Deserialization of strategy parameters failed, type: " + var0, var3);
        }
    }

    private ㅤࣰࣲࣺ() {
    }

    static {
        (ㅤࣦࣵࣥ = new O2OOpenCacheHashMap()).put("none", ㅤࣦࣷࣴ::new);
        ㅤࣦࣵࣥ.put("timing_compression", () -> new ㅤࣰࣥࣻ(0L));
        ㅤࣦࣵࣥ.put("scheduled_deletion", () -> new ㅤࣧࣼࣨ(0L));
        ㅤࣦࣵࣥ.put("loan_collection", () -> new ㅤࣵࣤ࣬(0L, "", 0L));
    }
}
