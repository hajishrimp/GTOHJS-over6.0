package com.gtolib;

import org.jetbrains.annotations.Nullable;

public interface ㅤࣲࣳࣾ {
    ㅤࣩࣤ࣪ ㅤࣰࣥࣳ();

    boolean ㅤࣱࣳࣥ();

    @Nullable
    default ㅤ࣬ࣷࣾ ㅤࣦࣵࣥ(ㅤࣩࣤ࣪.ㅤ࣯ࣩࣥ var1) {
        return null;
    }

    default void ㅤࣦࣵࣥ(ㅤࣩࣤ࣪.ㅤ࣯ࣩࣥ var1, double var2, double var4) {
    }

    @Nullable
    default ㅤࣩࣤ࣪.ㅤ࣯ࣩࣥ ㅤ࣭ࣩࣶ() {
        return null;
    }
}
