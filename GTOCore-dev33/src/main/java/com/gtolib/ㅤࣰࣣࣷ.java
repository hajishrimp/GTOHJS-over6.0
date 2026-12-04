package com.gtolib;

import com.gtolib.api.wireless.energy.EnergyAccount;
import com.gtolib.api.wireless.energy.GridNode;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;

final class ㅤࣰࣣࣷ {
    static final ㅤࣰࣣࣷ ㅤࣦࣵࣥ = new ㅤࣰࣣࣷ();
    private static final int ㅤࣺ࣬ࣾ = 0;
    private static final int ㅤ࣮࣭ࣺ = 1;
    private static final int ㅤࣦࣨࣻ = 2;
    private static final int ㅤ࣯ࣴ࣪ = 3;
    private static final int ㅤࣱࣳࣥ = 256;
    private long ㅤࣥࣼࣷ;
    private long ㅤࣹࣳࣷ;
    private int ㅤࣲ࣯ࣣ;
    private boolean ㅤࣲࣦࣻ;
    private boolean ㅤ࣭ࣤࣳ;
    private int ㅤࣰࣥࣳ;
    private int ㅤ࣭ࣩࣶ;
    private int ㅤࣹࣦ࣪;
    private int ㅤࣲࣶࣥ;
    private int ㅤࣩࣴࣻ;
    private GridNode ㅤ࣮ࣽࣨ = GridNode.ㅤ࣯ࣴ࣪;
    private long ㅤࣹ࣪ࣵ;
    private long ㅤ࣫ࣼࣴ;
    private boolean ㅤࣱࣾࣧ;
    private final ObjectArrayList<ㅤࣦࣨࣤ> ㅤࣰࣶࣷ = new ObjectArrayList();
    private final ObjectArrayList<GridNode> ㅤࣩ࣭ࣨ = new ObjectArrayList();
    private final ObjectArrayList<GridNode> ㅤ࣬ࣾࣨ = new ObjectArrayList();

    private ㅤࣰࣣࣷ() {
    }

    long ㅤࣦࣵࣥ(GridNode var1, int var2, long var3, int var5) {
        return this.ㅤࣦࣵࣥ(0, true, true, var1, var2, var3, var5, -1, 0, 0);
    }

    long ㅤࣦࣵࣥ(GridNode var1, long var2, int var4, int var5, int var6, boolean var7) {
        return this.ㅤࣦࣵࣥ(1, false, var7, var1, 0, var2, var6, var5, var4, 0);
    }

    long ㅤࣦࣵࣥ(GridNode var1, int var2, long var3, int var5, int var6, int var7) {
        return this.ㅤࣦࣵࣥ(var5 > 0 ? 3 : 2, true, var5 > 0, var1, var2, var3, var7, var6, 0, var5);
    }

    long ㅤࣦࣵࣥ() {
        return this.ㅤ࣫ࣼࣴ;
    }

    boolean ㅤࣺ࣬ࣾ() {
        if (this.ㅤ࣫ࣼࣴ >= this.ㅤࣹ࣪ࣵ) {
            return false;
        }

        ㅤ࣯ࣤࣽ[] var1 = this.ㅤ࣮ࣽࣨ.ㅤ࣬ࣾࣨ;
        int var2 = this.ㅤ࣮ࣽࣨ.ㅤ࣬ࣾࣨ.length;

        for (int var3 = 0; var3 < var2; var3++) {
            ㅤ࣯ࣤࣽ var4;
            if ((var4 = var1[var3]).ㅤࣦࣨࣻ >= this.ㅤࣰࣥࣳ) {
                if (this.ㅤࣦࣵࣥ(var4.ㅤࣦࣵࣥ) > 0L) {
                    return true;
                }

                if (this.ㅤ࣭ࣤࣳ && (this.ㅤࣲࣦࣻ ? var4.ㅤࣦࣵࣥ.ㅤࣲࣦࣻ(this.ㅤࣰࣥࣳ) : var4.ㅤࣦࣵࣥ.ㅤࣹࣦ࣪())) {
                    return true;
                }
            }
        }

        return false;
    }

    int ㅤ࣮࣭ࣺ() {
        return this.ㅤࣩ࣭ࣨ.size();
    }

    GridNode ㅤࣦࣵࣥ(int var1) {
        return (GridNode)this.ㅤࣩ࣭ࣨ.get(var1);
    }

    int ㅤࣦࣨࣻ() {
        return this.ㅤࣰࣶࣷ.size();
    }

    ㅤࣦࣨࣤ ㅤࣺ࣬ࣾ(int var1) {
        return (ㅤࣦࣨࣤ)this.ㅤࣰࣶࣷ.get(var1);
    }

    void ㅤࣦࣵࣥ(EnergyAccount var1, int var2) {
        int var3 = 0;

        for (int var4 = this.ㅤࣰࣶࣷ.size(); var3 < var4; var3++) {
            ㅤࣦࣨࣤ var5;
            if ((var5 = (ㅤࣦࣨࣤ)this.ㅤࣰࣶࣷ.get(var3)).ㅤࣲ࣯ࣣ > 0L) {
                var5.ㅤࣦࣵࣥ(var5.ㅤࣲ࣯ࣣ, this.ㅤ࣭ࣩࣶ, var2);
            }
        }

        var3 = 0;

        for (int var7 = this.ㅤࣩ࣭ࣨ.size(); var3 < var7; var3++) {
            GridNode var8;
            if ((var8 = (GridNode)this.ㅤࣩ࣭ࣨ.get(var3)).ㅤࣩࣨࣴ > 0L) {
                ㅤࣽࣴࣽ.ㅤࣦࣵࣥ(var1, var8, this.ㅤࣰࣥࣳ, var8.ㅤࣩࣨࣴ);
            }
        }
    }

    void ㅤࣺ࣬ࣾ(EnergyAccount var1, int var2) {
        int var3 = 0;

        for (int var4 = this.ㅤࣰࣶࣷ.size(); var3 < var4; var3++) {
            ㅤࣦࣨࣤ var5;
            if ((var5 = (ㅤࣦࣨࣤ)this.ㅤࣰࣶࣷ.get(var3)).ㅤࣲ࣯ࣣ > 0L) {
                var5.ㅤࣦࣵࣥ(var5.ㅤࣲ࣯ࣣ, this.ㅤ࣭ࣩࣶ, var2);
            }
        }

        double var13 = 0.0;
        double var14 = 0.0;
        var2 = 0;

        for (int var7 = this.ㅤࣩ࣭ࣨ.size(); var2 < var7; var2++) {
            GridNode var8;
            long var9;
            if ((var9 = (var8 = (GridNode)this.ㅤࣩ࣭ࣨ.get(var2)).ㅤࣩࣨࣴ) > 0L) {
                var14 += ㅤࣽࣴࣽ.ㅤࣦࣵࣥ(var1, var8, var9, this.ㅤࣲࣶࣥ, this.ㅤ࣭ࣤࣳ);
                var13 += var9;
            }
        }

        if (var13 > 0.0) {
            var1.ㅤࣲࣦࣻ.ㅤࣦࣵࣥ(var13, var14);
            ㅤࣧࣨࣧ.ㅤࣦࣵࣥ(var1, this.ㅤ࣮ࣽࣨ, var13, var14);
        }

        if (this.ㅤ࣫ࣼࣴ < this.ㅤࣹ࣪ࣵ) {
            ㅤ࣯ࣤࣽ[] var12 = this.ㅤ࣮ࣽࣨ.ㅤ࣬ࣾࣨ;
            int var15 = this.ㅤ࣮ࣽࣨ.ㅤ࣬ࣾࣨ.length;

            for (int var16 = 0; var16 < var15; var16++) {
                ㅤ࣯ࣤࣽ var17;
                if ((var17 = var12[var16]).ㅤࣦࣨࣻ >= this.ㅤࣰࣥࣳ && this.ㅤࣦࣵࣥ(var17.ㅤࣦࣵࣥ) <= 0L) {
                    var17.ㅤࣦࣵࣥ.ㅤ࣬ࣻࣤ = true;
                }
            }
        }
    }

    private long ㅤࣦࣵࣥ(int var1, boolean var2, boolean var3, GridNode var4, int var5, long var6, int var8, int var9, int var10, int var11) {
        this.ㅤࣲ࣯ࣣ = var1;
        this.ㅤࣲࣦࣻ = var2;
        this.ㅤ࣭ࣤࣳ = var3;
        this.ㅤ࣮ࣽࣨ = var4;
        this.ㅤࣰࣥࣳ = var5;
        this.ㅤࣹ࣪ࣵ = var6;
        this.ㅤ࣭ࣩࣶ = var8;
        this.ㅤࣹࣦ࣪ = var9;
        this.ㅤࣲࣶࣥ = var10;
        this.ㅤࣩࣴࣻ = var11;
        this.ㅤࣥࣼࣷ++;
        this.ㅤ࣫ࣼࣴ = 0L;
        this.ㅤࣱࣾࣧ = false;
        this.ㅤࣰࣶࣷ.clear();
        this.ㅤࣩ࣭ࣨ.clear();
        if (var6 <= 0L) {
            return 0L;
        }

        this.ㅤ࣯ࣴ࣪();
        if (this.ㅤ࣫ࣼࣴ < var6 && this.ㅤࣱࣾࣧ) {
            this.ㅤࣱࣳࣥ();
        }

        return this.ㅤ࣫ࣼࣴ;
    }

    private void ㅤ࣯ࣴ࣪() {
        ㅤ࣯ࣤࣽ[] var1 = this.ㅤ࣮ࣽࣨ.ㅤ࣬ࣾࣨ;

        for (int var2 = 0; var2 < var1.length && this.ㅤ࣫ࣼࣴ < this.ㅤࣹ࣪ࣵ; var2++) {
            ㅤ࣯ࣤࣽ var3;
            if ((var3 = var1[var2]).ㅤࣦࣨࣻ >= this.ㅤࣰࣥࣳ) {
                GridNode var4 = var3.ㅤࣦࣵࣥ;
                long var5;
                if ((var5 = Math.min(this.ㅤࣹ࣪ࣵ - this.ㅤ࣫ࣼࣴ, this.ㅤࣦࣵࣥ(var4))) > 0L) {
                    ㅤࣦࣨࣤ[] var10 = this.ㅤࣲࣦࣻ ? var3.ㅤࣺ࣬ࣾ : var3.ㅤ࣮࣭ࣺ;
                    long var8 = var5;

                    for (int var7 = 0; var7 < var10.length && var8 > 0L; var7++) {
                        var8 = Math.min(var8, this.ㅤࣺ࣬ࣾ(var10[var7]));
                    }

                    if (var8 < var5) {
                        this.ㅤࣱࣾࣧ = true;
                    }

                    if (var8 > 0L) {
                        ㅤࣦࣨࣤ[] var13 = var10;
                        int var11 = var10.length;

                        for (int var12 = 0; var12 < var11; var12++) {
                            ㅤࣦࣨࣤ var6;
                            (var6 = var13[var12]).ㅤࣲ࣯ࣣ += var8;
                        }

                        var4.ㅤࣩࣨࣴ += var8;
                        this.ㅤ࣫ࣼࣴ += var8;
                    }
                }
            }
        }
    }

    private void ㅤࣱࣳࣥ() {
        for (int var1 = 0; var1 < 256 && this.ㅤ࣫ࣼࣴ < this.ㅤࣹ࣪ࣵ; var1++) {
            GridNode var2;
            if ((var2 = this.ㅤࣥࣼࣷ()) == null) {
                return;
            }

            long var3 = Math.min(this.ㅤࣹ࣪ࣵ - this.ㅤ࣫ࣼࣴ, this.ㅤࣦࣵࣥ(var2));
            GridNode var5 = var2;

            while (var5 != this.ㅤ࣮ࣽࣨ) {
                ㅤࣦࣨࣤ var6 = var5.ㅤࣲࣹ࣬;
                var3 = Math.min(var3, var5.ㅤࣾࣼࣼ ? var6.ㅤࣲ࣯ࣣ : this.ㅤࣺ࣬ࣾ(var6));
                var5 = this.ㅤࣦࣵࣥ(var6, var5.ㅤࣾࣼࣼ);
            }

            if (var3 <= 0L) {
                return;
            }

            var5 = var2;

            while (var5 != this.ㅤ࣮ࣽࣨ) {
                ㅤࣦࣨࣤ var8 = var5.ㅤࣲࣹ࣬;
                var5.ㅤࣲࣹ࣬.ㅤࣲ࣯ࣣ = var5.ㅤࣲࣹ࣬.ㅤࣲ࣯ࣣ + (var5.ㅤࣾࣼࣼ ? -var3 : var3);
                var5 = this.ㅤࣦࣵࣥ(var8, var5.ㅤࣾࣼࣼ);
            }

            var2.ㅤࣩࣨࣴ += var3;
            this.ㅤ࣫ࣼࣴ += var3;
        }
    }

    private GridNode ㅤࣥࣼࣷ() {
        long var1 = ++this.ㅤࣹࣳࣷ;
        this.ㅤ࣬ࣾࣨ.clear();
        this.ㅤ࣬ࣾࣨ.add(this.ㅤ࣮ࣽࣨ);
        this.ㅤ࣮ࣽࣨ.ㅤ࣮࣮ࣷ = var1;

        for (int var3 = 0; var3 < this.ㅤ࣬ࣾࣨ.size(); var3++) {
            ㅤࣦࣨࣤ[] var4;
            int var5 = (var4 = ((GridNode)this.ㅤ࣬ࣾࣨ.get(var3)).ㅤࣲ࣮ࣤ).length;

            for (int var6 = 0; var6 < var5; var6++) {
                ㅤࣦࣨࣤ var7;
                GridNode var8;
                if ((var8 = (var7 = var4[var6]).ㅤࣺ࣬ࣾ).ㅤ࣮࣮ࣷ != var1) {
                    ㅤࣦࣨࣤ var9 = this.ㅤࣲࣦࣻ ? var7.ㅤࣱࣳࣥ : var7;
                    var7 = this.ㅤࣲࣦࣻ ? var7 : var7.ㅤࣱࣳࣥ;
                    if (var9.ㅤ࣮࣭ࣺ >= this.ㅤࣰࣥࣳ && this.ㅤࣺ࣬ࣾ(var9) > 0L) {
                        var8.ㅤࣲࣹ࣬ = var9;
                        var8.ㅤࣾࣼࣼ = false;
                    } else {
                        if (this.ㅤࣦࣵࣥ(var7) <= 0L) {
                            continue;
                        }

                        var8.ㅤࣲࣹ࣬ = var7;
                        var8.ㅤࣾࣼࣼ = true;
                    }

                    var8.ㅤ࣮࣮ࣷ = var1;
                    if (this.ㅤࣦࣵࣥ(var8) > 0L) {
                        return var8;
                    }

                    this.ㅤ࣬ࣾࣨ.add(var8);
                }
            }
        }

        return null;
    }

    private GridNode ㅤࣦࣵࣥ(ㅤࣦࣨࣤ var1, boolean var2) {
        return this.ㅤࣲࣦࣻ != var2 ? var1.ㅤࣺ࣬ࣾ : var1.ㅤࣦࣵࣥ;
    }

    private long ㅤࣦࣵࣥ(ㅤࣦࣨࣤ var1) {
        return var1.ㅤࣥࣼࣷ == this.ㅤࣥࣼࣷ ? var1.ㅤࣲ࣯ࣣ : 0L;
    }

    private long ㅤࣺ࣬ࣾ(ㅤࣦࣨࣤ var1) {
        if (var1.ㅤࣥࣼࣷ != this.ㅤࣥࣼࣷ) {
            var1.ㅤࣥࣼࣷ = this.ㅤࣥࣼࣷ;
            var1.ㅤࣹࣳࣷ = this.ㅤ࣮࣭ࣺ(var1);
            var1.ㅤࣲ࣯ࣣ = 0L;
            this.ㅤࣰࣶࣷ.add(var1);
        }

        return var1.ㅤࣹࣳࣷ - var1.ㅤࣲ࣯ࣣ;
    }

    private long ㅤ࣮࣭ࣺ(ㅤࣦࣨࣤ var1) {
        long var2 = switch (this.ㅤࣲ࣯ࣣ) {
            case 0 -> var1.ㅤࣺ࣬ࣾ(this.ㅤ࣭ࣩࣶ);
            case 1 -> this.ㅤࣹࣦ࣪ < 0 ? var1.ㅤࣺ࣬ࣾ(this.ㅤ࣭ࣩࣶ) : var1.ㅤࣺ࣬ࣾ(this.ㅤ࣭ࣩࣶ) - var1.ㅤࣦࣵࣥ(this.ㅤࣹࣦ࣪, this.ㅤ࣭ࣩࣶ);
            case 2 -> var1.ㅤࣺ࣬ࣾ(this.ㅤ࣭ࣩࣶ) - var1.ㅤࣦࣵࣥ(this.ㅤࣹࣦ࣪, this.ㅤ࣭ࣩࣶ);
            default -> var1.ㅤࣦࣨࣻ(this.ㅤ࣭ࣩࣶ) - var1.ㅤࣦࣵࣥ(this.ㅤࣹࣦ࣪, this.ㅤ࣭ࣩࣶ);
        };
        return Math.max(0L, var2);
    }

    private long ㅤࣦࣵࣥ(GridNode var1) {
        if (var1 == this.ㅤ࣮ࣽࣨ) {
            return 0L;
        }

        if (var1.ㅤ࣯࣫ࣼ != this.ㅤࣥࣼࣷ) {
            var1.ㅤ࣯࣫ࣼ = this.ㅤࣥࣼࣷ;
            var1.ㅤࣣࣻ࣬ = this.ㅤࣺ࣬ࣾ(var1);
            var1.ㅤࣩࣨࣴ = 0L;
            this.ㅤࣩ࣭ࣨ.add(var1);
        }

        return var1.ㅤࣣࣻ࣬ - var1.ㅤࣩࣨࣴ;
    }

    private long ㅤࣺ࣬ࣾ(GridNode var1) {
        switch (this.ㅤࣲ࣯ࣣ) {
            case 1:
                if (var1.ㅤࣰࣥࣳ >= this.ㅤࣰࣥࣳ) {
                    return var1.ㅤࣦࣵࣥ(9223372036854775807L, this.ㅤࣲࣶࣥ, this.ㅤ࣭ࣤࣳ);
                }

                return 0L;
            case 2:
                return var1.ㅤࣲ࣯ࣣ(this.ㅤࣰࣥࣳ);
            case 3:
                return var1.ㅤࣦࣵࣥ(this.ㅤࣰࣥࣳ, this.ㅤࣩࣴࣻ);
            default:
                return var1.ㅤࣹࣳࣷ(this.ㅤࣰࣥࣳ);
        }
    }
}
