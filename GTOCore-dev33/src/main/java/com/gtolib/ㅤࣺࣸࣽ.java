package com.gtolib;

import appeng.api.stacks.AEKey;

public abstract class ㅤࣺࣸࣽ {
    protected ㅤࣺࣸࣽ ㅤࣦࣵࣥ;

    ㅤࣺࣸࣽ ㅤࣦࣵࣥ(ㅤࣺࣸࣽ var1) {
        this.ㅤࣦࣵࣥ = var1;
        return this;
    }

    public void ㅤࣦࣵࣥ(ㅤ࣯࣬ࣾ var1, AEKey var2, long var3) {
        if (this.ㅤࣦࣵࣥ(var1, var2)) {
            this.ㅤࣺ࣬ࣾ(var1, var2, var3);
        } else if (this.ㅤࣦࣵࣥ != null) {
            this.ㅤࣦࣵࣥ.ㅤࣦࣵࣥ(var1, var2, var3);
        } else {
            if (var3 > 0L) {
                var1.ㅤࣲࣶࣥ.add(var2, var3);
                var1.ㅤࣩࣴࣻ.remove(var2, var3);
            }
        }
    }

    protected abstract boolean ㅤࣦࣵࣥ(ㅤ࣯࣬ࣾ var1, AEKey var2);

    protected abstract void ㅤࣺ࣬ࣾ(ㅤ࣯࣬ࣾ var1, AEKey var2, long var3);

    public static final class ㅤࣩࣸࣻ {
        public static ㅤࣺࣸࣽ ㅤࣦࣵࣥ(ㅤࣺࣸࣽ... var0) {
            for (int var1 = 0; var1 < var0.length - 1; var1++) {
                var0[var1].ㅤࣦࣵࣥ(var0[var1 + 1]);
            }

            return var0[0];
        }
    }
}
