package com.gtolib;

import java.util.ArrayList;
import java.util.List;

public class ㅤࣱ࣯࣮ {
    private final List<ㅤࣷࣥࣧ> ㅤࣦࣵࣥ = new ArrayList<>();
    private final List<ㅤࣷࣥࣧ> ㅤࣺ࣬ࣾ = new ArrayList<>();

    public final ㅤࣱ࣯࣮ ㅤࣦࣵࣥ(ㅤࣷࣥࣧ var1) {
        this.ㅤࣦࣵࣥ.add(var1);
        return this;
    }

    public final ㅤࣱ࣯࣮ ㅤࣺ࣬ࣾ(ㅤࣷࣥࣧ var1) {
        this.ㅤࣺ࣬ࣾ.add(var1);
        return this.ㅤࣦࣵࣥ(var1);
    }

    public final ㅤ࣯࣬ࣾ ㅤࣦࣵࣥ(ㅤ࣯࣬ࣾ var1) {
        for (ㅤࣷࣥࣧ var3 : this.ㅤࣦࣵࣥ) {
            if (!var1.ㅤ࣯ࣴ࣪ || this.ㅤࣺ࣬ࣾ.contains(var3)) {
                var3.ㅤࣦࣵࣥ(var1);
            }
        }

        return var1;
    }
}
