package com.gtolib;

import appeng.api.stacks.AEKey;
import org.jetbrains.annotations.Nullable;

public record ㅤࣷࣷࣧ(@Nullable AEKey key, int window, String galaxy) {
    public static final ㅤࣷࣷࣧ ㅤࣦࣵࣥ = new ㅤࣷࣷࣧ(null, 0, "");

    public ㅤࣷࣷࣧ(AEKey key, int window, String galaxy) {
        this.key = key;
        this.window = window;
        this.galaxy = galaxy;
    }

    public static ㅤࣷࣷࣧ ㅤࣦࣵࣥ(ㅤࣰࣤࣻ.ㅤࣩࣸࣻ var0, ㅤࣺࣣࣻ.ㅤ࣯ࣩࣥ var1) {
        return new ㅤࣷࣷࣧ(var0.needsKey() ? var1.key() : null, var0.windowed() ? var1.window() : 0, var0.galaxyScoped() ? var1.galaxy() : "");
    }
}
