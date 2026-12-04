package com.gtolib;

import com.gtolib.api.wireless.energy.EnergyAccount;
import com.gtolib.api.wireless.energy.GridNode;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import java.util.Arrays;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import org.jetbrains.annotations.Nullable;

public final class ㅤࣧ࣪ࣻ {
    private final EnergyAccount ㅤࣦࣵࣥ;
    private final GridNode[] ㅤࣺ࣬ࣾ;
    private final ㅤࣦࣨࣤ[] ㅤ࣮࣭ࣺ;
    private final int[] ㅤࣦࣨࣻ;
    private final ㅤࣧࣽࣼ.ㅤ࣯ࣩࣥ ㅤ࣯ࣴ࣪;
    @Nullable
    private CompletableFuture<ㅤࣧࣽࣼ.ㅤࣩࣸࣻ> ㅤࣱࣳࣥ;

    ㅤࣧ࣪ࣻ(EnergyAccount var1, ObjectArrayList<GridNode> var2, ㅤࣦࣨࣤ[] var3, ㅤࣦࣨࣤ[][] var4) {
        this.ㅤࣦࣵࣥ = var1;
        this.ㅤࣺ࣬ࣾ = (GridNode[])var2.toArray(new GridNode[0]);
        this.ㅤ࣮࣭ࣺ = var3;
        int var12 = this.ㅤࣺ࣬ࣾ.length;
        int var14 = var3.length;
        int[] var5 = new int[var12];
        int[][] var6 = new int[var12][];
        int[][] var7 = new int[var12][];

        for (int var8 = 0; var8 < var12; var8++) {
            var5[var8] = this.ㅤࣺ࣬ࣾ[var8].ㅤࣰࣥࣳ;
            var6[var8] = ㅤࣦࣵࣥ(this.ㅤࣺ࣬ࣾ[var8].ㅤࣲ࣮ࣤ);
            var7[var8] = ㅤࣦࣵࣥ(var4[var8]);
        }

        int[] var16 = new int[var14];
        int[] var13 = new int[var14];
        int[] var15 = new int[var14];
        long[] var9 = new long[var14];
        this.ㅤࣦࣨࣻ = new int[var14];

        for (int var10 = 0; var10 < var14; var10++) {
            ㅤࣦࣨࣤ var11 = var3[var10];
            var16[var10] = var11.ㅤࣦࣵࣥ.ㅤࣲࣦࣵ;
            var13[var10] = var11.ㅤࣺ࣬ࣾ.ㅤࣲࣦࣵ;
            var15[var10] = var11.ㅤ࣮࣭ࣺ;
            var9[var10] = var11.ㅤࣦࣨࣻ;
            this.ㅤࣦࣨࣻ[var10] = ㅤࣦࣵࣥ(var11).ㅤ࣯ࣴ࣪;
        }

        this.ㅤ࣯ࣴ࣪ = new ㅤࣧࣽࣼ.ㅤ࣯ࣩࣥ(var5, var16, var13, var15, var9, var6, var7);
    }

    public void ㅤࣦࣵࣥ() {
        this.ㅤࣦࣵࣥ(ㅤࣧࣽࣼ.ㅤࣦࣵࣥ(this.ㅤ࣯ࣴ࣪));
    }

    public void ㅤࣦࣵࣥ(Executor var1) {
        ㅤࣧࣽࣼ.ㅤ࣯ࣩࣥ var2 = this.ㅤ࣯ࣴ࣪;
        this.ㅤࣱࣳࣥ = CompletableFuture.supplyAsync(() -> ㅤࣧࣽࣼ.ㅤࣦࣵࣥ(var2), var1);
    }

    public boolean ㅤࣺ࣬ࣾ() {
        CompletableFuture var1 = this.ㅤࣱࣳࣥ;
        if (this.ㅤࣱࣳࣥ != null && var1.isDone()) {
            if (this.ㅤࣦࣵࣥ.ㅤࣰࣶࣷ == this && !this.ㅤࣦࣵࣥ.ㅤࣦࣨࣻ) {
                try {
                    this.ㅤࣦࣵࣥ((ㅤࣧࣽࣼ.ㅤࣩࣸࣻ)var1.join());
                } catch (RuntimeException var2) {
                    GTOCore.LOGGER
                        .error(
                            "[\u65e0\u7ebf\u7535\u7f51] \u540e\u53f0\u8def\u7531\u6c42\u89e3\u5931\u8d25\uff0c\u6539\u4e3a\u4e3b\u7ebf\u7a0b\u6c42\u89e3", var2
                        );
                    this.ㅤࣦࣵࣥ();
                }

                this.ㅤࣦࣵࣥ.ㅤࣰࣶࣷ = null;
                this.ㅤࣦࣵࣥ.ㅤ࣭ࣤࣳ();
            }

            return true;
        } else {
            return false;
        }
    }

    private void ㅤࣦࣵࣥ(ㅤࣧࣽࣼ.ㅤࣩࣸࣻ var1) {
        for (int var2 = 0; var2 < this.ㅤࣺ࣬ࣾ.length; var2++) {
            int[] var3 = var1.sources()[var2];
            int[][] var4 = var1.paths()[var2];
            ㅤ࣯ࣤࣽ[] var5 = var3.length == 0 ? GridNode.ㅤࣺ࣬ࣾ : new ㅤ࣯ࣤࣽ[var3.length];

            for (int var6 = 0; var6 < var3.length; var6++) {
                int[] var7;
                ㅤࣦࣨࣤ[] var8 = new ㅤࣦࣨࣤ[(var7 = var4[var6]).length];
                ㅤࣦࣨࣤ[] var9 = new ㅤࣦࣨࣤ[var7.length];

                for (int var10 = 0; var10 < var7.length; var10++) {
                    int var11 = var7[var7.length - 1 - var10];
                    var8[var10] = this.ㅤ࣮࣭ࣺ[var11];
                    var9[var10] = this.ㅤ࣮࣭ࣺ[this.ㅤࣦࣨࣻ[var11]];
                }

                var5[var6] = new ㅤ࣯ࣤࣽ(this.ㅤࣺ࣬ࣾ[var3[var6]], var8, var9);
            }

            this.ㅤࣺ࣬ࣾ[var2].ㅤ࣬ࣾࣨ = var5;
            this.ㅤࣺ࣬ࣾ[var2].ㅤࣩ࣭ࣨ = var1.reach()[var2];
        }

        this.ㅤࣺ࣬ࣾ(var1);
    }

    private void ㅤࣺ࣬ࣾ(ㅤࣧࣽࣼ.ㅤࣩࣸࣻ var1) {
        ObjectArrayList[] var2 = new ObjectArrayList[this.ㅤࣺ࣬ࣾ.length];
        int[] var3;
        Arrays.fill(var3 = new int[this.ㅤࣺ࣬ࣾ.length], -1);

        for (int var4 = 0; var4 < this.ㅤࣺ࣬ࣾ.length; var4++) {
            int[] var5;
            int var6 = (var5 = var1.sources()[var4]).length;

            for (int var7 = 0; var7 < var6; var7++) {
                int var8 = var5[var7];
                if (var3[var8] != var4) {
                    var3[var8] = var4;
                    if (var2[var8] == null) {
                        var2[var8] = new ObjectArrayList();
                    }

                    var2[var8].add(this.ㅤࣺ࣬ࣾ[var4]);
                }
            }
        }

        for (int var9 = 0; var9 < this.ㅤࣺ࣬ࣾ.length; var9++) {
            ObjectArrayList var10 = var2[var9];
            this.ㅤࣺ࣬ࣾ[var9].ㅤࣶࣻࣧ = var10 == null ? GridNode.ㅤࣦࣨࣻ : (GridNode[])var10.toArray(GridNode.ㅤࣦࣨࣻ);
        }
    }

    private static int[] ㅤࣦࣵࣥ(ㅤࣦࣨࣤ[] var0) {
        int[] var1 = new int[var0.length];

        for (int var2 = 0; var2 < var0.length; var2++) {
            var1[var2] = var0[var2].ㅤ࣯ࣴ࣪;
        }

        return var1;
    }

    private static ㅤࣦࣨࣤ ㅤࣦࣵࣥ(ㅤࣦࣨࣤ var0) {
        ㅤࣦࣨࣤ[] var1 = var0.ㅤࣺ࣬ࣾ.ㅤࣲ࣮ࣤ;
        int var2 = var0.ㅤࣺ࣬ࣾ.ㅤࣲ࣮ࣤ.length;

        for (int var3 = 0; var3 < var2; var3++) {
            ㅤࣦࣨࣤ var4;
            if ((var4 = var1[var3]).ㅤࣺ࣬ࣾ == var0.ㅤࣦࣵࣥ) {
                return var4;
            }
        }

        throw new IllegalStateException("missing reverse arc");
    }
}
