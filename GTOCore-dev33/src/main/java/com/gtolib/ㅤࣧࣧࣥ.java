package com.gtolib;

import com.gtolib.api.wireless.energy.GridNode;
import com.gtolib.api.wireless.energy.U126;
import java.util.Arrays;

final class ㅤࣧࣧࣥ {
    int ㅤࣦࣵࣥ;
    int ㅤࣺ࣬ࣾ;
    int ㅤ࣮࣭ࣺ;
    int ㅤࣦࣨࣻ;
    boolean ㅤ࣯ࣴ࣪;
    long ㅤࣱࣳࣥ;
    long ㅤࣥࣼࣷ;
    double ㅤࣹࣳࣷ;
    double ㅤࣲ࣯ࣣ;
    int ㅤࣲࣦࣻ;
    GridNode ㅤ࣭ࣤࣳ = GridNode.ㅤ࣯ࣴ࣪;
    GridNode[] ㅤࣰࣥࣳ = new GridNode[4];
    int[] ㅤ࣭ࣩࣶ = new int[4];
    long[] ㅤࣹࣦ࣪ = new long[4];
    long[] ㅤࣲࣶࣥ = new long[4];
    ㅤࣦࣨࣤ[] ㅤࣩࣴࣻ = new ㅤࣦࣨࣤ[4];
    long[] ㅤ࣮ࣽࣨ = new long[4];

    void ㅤࣦࣵࣥ() {
        Arrays.fill(this.ㅤࣰࣥࣳ, 0, this.ㅤࣦࣵࣥ, null);
        Arrays.fill(this.ㅤࣩࣴࣻ, 0, this.ㅤࣺ࣬ࣾ, null);
        this.ㅤࣦࣵࣥ = 0;
        this.ㅤࣺ࣬ࣾ = 0;
        this.ㅤࣹࣳࣷ = 0.0;
        this.ㅤ࣭ࣤࣳ = GridNode.ㅤ࣯ࣴ࣪;
    }

    long ㅤࣦࣵࣥ(int var1) {
        return this.ㅤࣦࣨࣻ > 0 ? U126.ㅤࣦࣵࣥ(this.ㅤࣹࣦ࣪[var1], this.ㅤࣲࣶࣥ[var1], this.ㅤࣦࣨࣻ) : 0L;
    }

    void ㅤࣦࣵࣥ(long var1, long var3) {
        long var5 = this.ㅤࣥࣼࣷ - var3;
        this.ㅤࣱࣳࣥ = this.ㅤࣱࣳࣥ - var1 + (var5 >> 63);
        this.ㅤࣥࣼࣷ = var5 & 9223372036854775807L;
    }

    void ㅤࣦࣵࣥ(GridNode var1, int var2, long var3, long var5) {
        if (this.ㅤࣦࣵࣥ == this.ㅤࣰࣥࣳ.length) {
            int var7 = this.ㅤࣦࣵࣥ << 1;
            this.ㅤࣰࣥࣳ = Arrays.copyOf(this.ㅤࣰࣥࣳ, var7);
            this.ㅤ࣭ࣩࣶ = Arrays.copyOf(this.ㅤ࣭ࣩࣶ, var7);
            this.ㅤࣹࣦ࣪ = Arrays.copyOf(this.ㅤࣹࣦ࣪, var7);
            this.ㅤࣲࣶࣥ = Arrays.copyOf(this.ㅤࣲࣶࣥ, var7);
        }

        this.ㅤࣰࣥࣳ[this.ㅤࣦࣵࣥ] = var1;
        this.ㅤ࣭ࣩࣶ[this.ㅤࣦࣵࣥ] = var2;
        this.ㅤࣹࣦ࣪[this.ㅤࣦࣵࣥ] = var3;
        this.ㅤࣲࣶࣥ[this.ㅤࣦࣵࣥ] = var5;
        this.ㅤࣹࣳࣷ = this.ㅤࣹࣳࣷ + U126.ㅤ࣯ࣴ࣪(var3, var5);
        this.ㅤࣦࣵࣥ++;
    }

    void ㅤࣦࣵࣥ(ㅤࣦࣨࣤ var1, long var2) {
        if (this.ㅤࣺ࣬ࣾ == this.ㅤࣩࣴࣻ.length) {
            int var4 = this.ㅤࣺ࣬ࣾ << 1;
            this.ㅤࣩࣴࣻ = Arrays.copyOf(this.ㅤࣩࣴࣻ, var4);
            this.ㅤ࣮ࣽࣨ = Arrays.copyOf(this.ㅤ࣮ࣽࣨ, var4);
        }

        this.ㅤࣩࣴࣻ[this.ㅤࣺ࣬ࣾ] = var1;
        this.ㅤ࣮ࣽࣨ[this.ㅤࣺ࣬ࣾ] = var2;
        this.ㅤࣺ࣬ࣾ++;
    }
}
