package com.gtolib;

import com.gtolib.api.wireless.energy.GridNode;

public final class ㅤࣰࣣࣸ {
    private GridNode ㅤࣦࣵࣥ = GridNode.ㅤ࣯ࣴ࣪;
    private int ㅤࣺ࣬ࣾ;
    private long ㅤ࣮࣭ࣺ;
    private long ㅤࣦࣨࣻ;

    public long ㅤࣦࣵࣥ() {
        return this.ㅤ࣮࣭ࣺ;
    }

    public long ㅤࣺ࣬ࣾ() {
        return this.ㅤࣦࣨࣻ;
    }

    public void ㅤࣦࣵࣥ(GridNode var1, int var2, long var3, long var5) {
        if (this.ㅤࣦࣵࣥ != var1 || this.ㅤࣺ࣬ࣾ != var2) {
            if (this.ㅤࣦࣵࣥ != GridNode.ㅤ࣯ࣴ࣪ && (this.ㅤ࣮࣭ࣺ != 0L || this.ㅤࣦࣨࣻ != 0L)) {
                this.ㅤࣦࣵࣥ.ㅤࣦࣵࣥ(this.ㅤࣺ࣬ࣾ, -this.ㅤ࣮࣭ࣺ, -this.ㅤࣦࣨࣻ);
            }

            this.ㅤ࣮࣭ࣺ = 0L;
            this.ㅤࣦࣨࣻ = 0L;
            this.ㅤࣦࣵࣥ = var1;
            this.ㅤࣺ࣬ࣾ = var2;
        }

        if (var1 != GridNode.ㅤ࣯ࣴ࣪ && (var3 != this.ㅤ࣮࣭ࣺ || var5 != this.ㅤࣦࣨࣻ)) {
            var1.ㅤࣦࣵࣥ(var2, var3 - this.ㅤ࣮࣭ࣺ, var5 - this.ㅤࣦࣨࣻ);
            this.ㅤ࣮࣭ࣺ = var3;
            this.ㅤࣦࣨࣻ = var5;
        }
    }

    public void ㅤ࣮࣭ࣺ() {
        this.ㅤࣦࣵࣥ(this.ㅤࣦࣵࣥ, this.ㅤࣺ࣬ࣾ, 0L, 0L);
    }
}
