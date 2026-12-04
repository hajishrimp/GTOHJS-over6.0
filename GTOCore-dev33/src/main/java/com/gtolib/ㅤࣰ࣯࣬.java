package com.gtolib;

import com.gtolib.api.wireless.energy.EnergyAccount;
import com.gtolib.api.wireless.energy.GridClock;
import com.gtolib.api.wireless.energy.GridNode;
import org.jetbrains.annotations.Nullable;

public final class ㅤࣰ࣯࣬ {
    public boolean ㅤࣦࣵࣥ;
    public boolean ㅤࣺ࣬ࣾ;
    public boolean ㅤ࣮࣭ࣺ;
    public boolean ㅤࣦࣨࣻ;
    private boolean ㅤࣥࣼࣷ;
    private boolean ㅤࣹࣳࣷ;
    private int ㅤࣲ࣯ࣣ = -2147483648;
    @Nullable
    public GridNode ㅤ࣯ࣴ࣪;
    public int ㅤࣱࣳࣥ;

    public void ㅤࣦࣵࣥ() {
        this.ㅤࣦࣵࣥ = this.ㅤࣺ࣬ࣾ = this.ㅤ࣮࣭ࣺ = this.ㅤࣦࣨࣻ = false;
    }

    public void ㅤࣦࣵࣥ(long var1, long var3, boolean var5) {
        this.ㅤࣦࣵࣥ |= var1 > 0L;
        this.ㅤࣺ࣬ࣾ |= var1 == 0L && var3 > 0L && !var5;
    }

    public boolean ㅤࣦࣵࣥ(int var1) {
        return var1 > 0 && this.ㅤࣺ࣬ࣾ && !this.ㅤࣦࣵࣥ;
    }

    public void ㅤࣦࣵࣥ(int var1, int var2) {
        boolean var3 = var1 > 0 && !this.ㅤࣦࣵࣥ && !this.ㅤࣺ࣬ࣾ;
        this.ㅤࣥࣼࣷ = var3 && this.ㅤ࣮࣭ࣺ && !this.ㅤࣦࣨࣻ;
        this.ㅤࣹࣳࣷ = var3 && this.ㅤࣦࣨࣻ && !this.ㅤ࣮࣭ࣺ;
        this.ㅤࣲ࣯ࣣ = var2;
    }

    public boolean ㅤࣦࣵࣥ(EnergyAccount var1, GridNode var2, int var3, boolean var4) {
        if (var3 != this.ㅤࣲ࣯ࣣ) {
            return false;
        } else {
            int var5 = GridClock.tick();
            if (this.ㅤࣥࣼࣷ) {
                return !var4 && var2.ㅤࣺ࣪ࣼ.ㅤࣦࣵࣥ && var2.ㅤࣺ࣪ࣼ.ㅤࣦࣵࣥ(var5, var1.ㅤࣹࣳࣷ, var3);
            } else {
                return this.ㅤࣹࣳࣷ ? var2.ㅤࣶࣹࣳ.ㅤࣦࣵࣥ && var2.ㅤࣶࣹࣳ.ㅤࣦࣵࣥ(var5, var1.ㅤࣲ࣯ࣣ, var3) : false;
            }
        }
    }
}
