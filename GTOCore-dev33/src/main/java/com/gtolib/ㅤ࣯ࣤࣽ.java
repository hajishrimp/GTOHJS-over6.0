package com.gtolib;

import com.gtolib.api.wireless.energy.GridNode;

public final class ㅤ࣯ࣤࣽ {
    final GridNode ㅤࣦࣵࣥ;
    final ㅤࣦࣨࣤ[] ㅤࣺ࣬ࣾ;
    final ㅤࣦࣨࣤ[] ㅤ࣮࣭ࣺ;
    int ㅤࣦࣨࣻ;

    ㅤ࣯ࣤࣽ(GridNode var1, ㅤࣦࣨࣤ[] var2, ㅤࣦࣨࣤ[] var3) {
        this.ㅤࣦࣵࣥ = var1;
        this.ㅤࣺ࣬ࣾ = var2;
        this.ㅤ࣮࣭ࣺ = var3;
        this.ㅤࣦࣵࣥ();
    }

    void ㅤࣦࣵࣥ() {
        int var1 = this.ㅤࣦࣵࣥ.ㅤࣰࣥࣳ;
        ㅤࣦࣨࣤ[] var2 = this.ㅤࣺ࣬ࣾ;
        int var3 = this.ㅤࣺ࣬ࣾ.length;

        for (int var4 = 0; var4 < var3; var4++) {
            ㅤࣦࣨࣤ var5 = var2[var4];
            var1 = Math.min(var1, var5.ㅤ࣮࣭ࣺ);
        }

        this.ㅤࣦࣨࣻ = var1;
    }

    public GridNode ㅤࣺ࣬ࣾ() {
        return this.ㅤࣦࣵࣥ;
    }

    public int ㅤ࣮࣭ࣺ() {
        return this.ㅤࣦࣨࣻ;
    }
}
