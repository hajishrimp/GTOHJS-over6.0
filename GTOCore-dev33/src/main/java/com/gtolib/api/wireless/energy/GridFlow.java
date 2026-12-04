package com.gtolib.api.wireless.energy;

import java.util.Arrays;
import java.util.List;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

public final class GridFlow {
    private GridFlow() {
    }

    public static GridFlow.Result ㅤࣦࣵࣥ(GridView.TopologyView var0, @Nullable ResourceKey<Level> var1, @Nullable ResourceKey<Level> var2) {
        return solve(var0, var1 == null ? -1 : var0.ㅤࣦࣵࣥ(GridBody.of(var1)), var2 == null ? -1 : var0.ㅤࣦࣵࣥ(GridBody.of(var2)));
    }

    public static GridFlow.Result solve(GridView.TopologyView var0, int var1, int var2) {
        List var3 = var0.lines();
        int var9 = var0.ㅤ࣮࣭ࣺ().size();
        int var4;
        long[] var5 = new long[var4 = var3.size()];
        if (var1 >= 0 && var2 >= 0 && var1 < var9 && var2 < var9 && var1 != var2) {
            GridFlow.ㅤࣩࣸࣻ var10 = new GridFlow.ㅤࣩࣸࣻ(var9, var4);

            for (int var7 = 0; var7 < var4; var7++) {
                var10.ㅤࣦࣵࣥ(var7, (GridView.LineInfo)var3.get(var7));
            }

            long var11 = var10.ㅤࣦࣵࣥ(var1, var2);

            for (int var6 = 0; var6 < var4; var6++) {
                var5[var6] = var11 == 0L ? 0L : ((GridView.LineInfo)var3.get(var6)).budget() - var10.ㅤࣹࣳࣷ[var6 << 1];
            }

            return new GridFlow.Result(var11, var10.ㅤࣺ࣬ࣾ(var1, var2), var5);
        } else {
            return new GridFlow.Result(0L, -1, var5);
        }
    }

    public record Result(long flow, int tier, long[] lineFlow) {
        public Result(long flow, int tier, long[] lineFlow) {
            this.flow = flow;
            this.tier = tier;
            this.lineFlow = lineFlow;
        }

        public int usedLines() {
            int var1 = 0;
            long[] var2 = this.lineFlow;
            int var3 = this.lineFlow.length;

            for (int var4 = 0; var4 < var3; var4++) {
                long var5;
                if ((var5 = var2[var4]) != 0L) {
                    var1++;
                }
            }

            return var1;
        }

        public boolean reachable() {
            return this.tier >= 0;
        }
    }

    static final class ㅤࣩࣸࣻ {
        final int ㅤࣦࣵࣥ;
        final int[] ㅤࣺ࣬ࣾ;
        final int[] ㅤ࣮࣭ࣺ;
        final int[] ㅤࣦࣨࣻ;
        final int[] ㅤ࣯ࣴ࣪;
        final int[] ㅤࣱࣳࣥ;
        final int[] ㅤࣥࣼࣷ;
        final long[] ㅤࣹࣳࣷ;

        ㅤࣩࣸࣻ(int var1, int var2) {
            this.ㅤࣦࣵࣥ = var1;
            this.ㅤࣺ࣬ࣾ = new int[var1];
            this.ㅤ࣮࣭ࣺ = new int[var2 << 1];
            this.ㅤࣦࣨࣻ = new int[var2 << 1];
            this.ㅤ࣯ࣴ࣪ = new int[var2];
            this.ㅤࣹࣳࣷ = new long[var2 << 1];
            this.ㅤࣱࣳࣥ = new int[var1];
            this.ㅤࣥࣼࣷ = new int[var1];
            Arrays.fill(this.ㅤࣺ࣬ࣾ, -1);
        }

        void ㅤࣦࣵࣥ(int var1, GridView.LineInfo var2) {
            long var3 = Math.max(0L, var2.budget());
            if (var2.a() >= 0 && var2.b() >= 0 && var2.a() < this.ㅤࣦࣵࣥ && var2.b() < this.ㅤࣦࣵࣥ && var2.a() != var2.b()) {
                this.ㅤ࣯ࣴ࣪[var1] = var3 > 0L ? var2.tier() : -1;
                this.ㅤࣦࣵࣥ(var1 << 1, var2.a(), var2.b(), var3);
                this.ㅤࣦࣵࣥ(var1 << 1 | 1, var2.b(), var2.a(), var3);
            } else {
                this.ㅤ࣯ࣴ࣪[var1] = -1;
                this.ㅤࣹࣳࣷ[var1 << 1] = var3;
            }
        }

        private void ㅤࣦࣵࣥ(int var1, int var2, int var3, long var4) {
            this.ㅤࣦࣨࣻ[var1] = var3;
            this.ㅤࣹࣳࣷ[var1] = var4;
            this.ㅤ࣮࣭ࣺ[var1] = this.ㅤࣺ࣬ࣾ[var2];
            this.ㅤࣺ࣬ࣾ[var2] = var1;
        }

        long ㅤࣦࣵࣥ(int var1, int var2) {
            long var3 = 0L;

            while (var3 < 9223372036854775807L && this.ㅤࣦࣵࣥ(var1, var2, 0, true)) {
                long var5 = 9223372036854775807L;

                for (int var7 = var2; var7 != var1; var7 = this.ㅤࣦࣨࣻ[this.ㅤࣱࣳࣥ[var7] ^ 1]) {
                    var5 = Math.min(var5, this.ㅤࣹࣳࣷ[this.ㅤࣱࣳࣥ[var7]]);
                }

                for (int var9 = var2; var9 != var1; var9 = this.ㅤࣦࣨࣻ[this.ㅤࣱࣳࣥ[var9] ^ 1]) {
                    int var8 = this.ㅤࣱࣳࣥ[var9];
                    this.ㅤࣹࣳࣷ[var8] = this.ㅤࣹࣳࣷ[var8] - var5;
                    this.ㅤࣹࣳࣷ[var8 ^ 1] = U126.ㅤࣥࣼࣷ(this.ㅤࣹࣳࣷ[var8 ^ 1], var5);
                }

                var3 = U126.ㅤࣥࣼࣷ(var3, var5);
            }

            return var3;
        }

        int ㅤࣺ࣬ࣾ(int var1, int var2) {
            for (int var3 = 14; var3 >= 0; var3--) {
                if (this.ㅤࣦࣵࣥ(var1, var2, var3, false)) {
                    return var3;
                }
            }

            return -1;
        }

        private boolean ㅤࣦࣵࣥ(int var1, int var2, int var3, boolean var4) {
            Arrays.fill(this.ㅤࣱࣳࣥ, -1);
            this.ㅤࣱࣳࣥ[var1] = -2;
            int var5 = 0;
            this.ㅤࣥࣼࣷ[var5++] = var1;

            for (int var8 = 0; var8 < var5 && this.ㅤࣱࣳࣥ[var2] == -1; var8++) {
                int var6 = this.ㅤࣥࣼࣷ[var8];

                for (int var10 = this.ㅤࣺ࣬ࣾ[var6]; var10 >= 0; var10 = this.ㅤ࣮࣭ࣺ[var10]) {
                    int var7 = this.ㅤࣦࣨࣻ[var10];
                    if (this.ㅤࣱࣳࣥ[var7] == -1 && (var4 ? this.ㅤࣹࣳࣷ[var10] > 0L : this.ㅤ࣯ࣴ࣪[var10 >> 1] >= var3)) {
                        this.ㅤࣱࣳࣥ[var7] = var10;
                        this.ㅤࣥࣼࣷ[var5++] = var7;
                    }
                }
            }

            return this.ㅤࣱࣳࣥ[var2] != -1;
        }
    }
}
