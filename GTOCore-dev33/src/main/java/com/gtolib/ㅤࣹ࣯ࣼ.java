package com.gtolib;

import java.util.List;
import net.minecraft.core.GlobalPos;
import org.jetbrains.annotations.Nullable;

public final class ㅤࣹ࣯ࣼ {
    public static final int ㅤࣦࣵࣥ = 9;
    public static final int ㅤࣺ࣬ࣾ = 8;
    public static final int ㅤ࣮࣭ࣺ = 12;
    public static final int ㅤࣦࣨࣻ = 4;
    public static final int ㅤ࣯ࣴ࣪ = 6;
    public static final int ㅤࣱࣳࣥ = 2;
    public static final int ㅤࣥࣼࣷ = 2;
    public static final int ㅤࣹࣳࣷ = 4;
    public static final int ㅤࣲ࣯ࣣ = 3;
    private static final int ㅤࣲࣦࣻ = 2;

    private ㅤࣹ࣯ࣼ() {
    }

    public static int ㅤࣦࣵࣥ(int var0) {
        return Math.min(3, Math.max(0, (var0 - 8) / 2));
    }

    public static ㅤࣹ࣯ࣼ.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(int var0, int var1, int var2, int var3, boolean var4) {
        if (var4 && var3 >= 18) {
            var4 = var1 + 9 + 1;
            int var9;
            int var10 = Math.min((var9 = Math.min(12, var1 + var3 - var4) & -2) << 1, var2);
            return new ㅤࣹ࣯ࣼ.ㅤࣩࣸࣻ(var0, var4 + (var1 + var3 - var4 - var9) / 2, var10, var9);
        } else {
            int var5 = Math.min((var4 = Math.min(8, var3)) << 1, var2);
            int var6 = var1 + (var3 - var4) / 2;
            return var2 - var5 - 4 < 16 ? new ㅤࣹ࣯ࣼ.ㅤࣩࣸࣻ(var0 + (var2 - var5) / 2, var6, var5, var4) : new ㅤࣹ࣯ࣼ.ㅤࣩࣸࣻ(var0 + var2 - var5, var6, var5, var4);
        }
    }

    public static ㅤࣹ࣯ࣼ.ㅤ࣯ࣩࣥ ㅤࣦࣵࣥ(int var0, int var1, int var2, int var3) {
        if (var2 < 16) {
            return new ㅤࣹ࣯ࣼ.ㅤ࣯ࣩࣥ(var0 + var2, 1, false, true);
        }

        int var4 = var0 + 9 + 1;
        boolean var6;
        var3 = (var6 = var1 >= var3 << 2 && var0 + var2 - var4 >= 9) ? 9 : 6;
        var0 = var2 >= var3 + 21 ? var0 + var2 - var3 : var4 + (var0 + var2 - var4 - var3) / 2;
        return new ㅤࣹ࣯ࣼ.ㅤ࣯ࣩࣥ(var0, var3, var6, false);
    }

    public static ㅤࣹ࣯ࣼ.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(int var0, int var1, int var2, int var3, int var4, int var5) {
        ㅤࣹ࣯ࣼ.ㅤ࣯ࣩࣥ var6;
        return (var6 = ㅤࣦࣵࣥ(var1, var2, var3, var5)).compact()
            ? new ㅤࣹ࣯ࣼ.ㅤࣩࣸࣻ(var0, var1 + var3 - 1, var2, Math.max(1, Math.min(var1 + var3 + 2, var1 + var3 + var4) - (var1 + var3 - 1)))
            : new ㅤࣹ࣯ࣼ.ㅤࣩࣸࣻ(var0, var6.ky(), var2, var6.block());
    }

    @Nullable
    public static ㅤࣹ࣯ࣼ.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(ㅤࣺࣣࣻ.ㅤࣩࣸࣻ var0, @Nullable ㅤ࣬ࣷࣾ var1, int var2, int var3) {
        ㅤࣰࣻ࣪ var4 = ㅤࣰࣻ࣪.ㅤࣦࣵࣥ(var0.kind());
        ㅤࣰࣤࣻ.ㅤࣩࣸࣻ var7 = ㅤࣩࣼࣨ.ㅤࣦࣵࣥ(var0);
        if (var4 != null && var7 != null && var7.kind().ㅤࣦࣵࣥ()) {
            int var8 = ㅤࣦࣵࣥ(var3);
            byte var5 = 3;
            int var6 = var8;
            var2 -= 6;
            var3 -= 2 * var8;
            if (var2 <= 0 || var3 <= 0) {
                return null;
            } else if (var4 == ㅤࣰࣻ࣪.ㅤࣱࣳࣥ && var1 instanceof ㅤ࣬ࣷࣾ.ㅤࣩࣧࣷ) {
                return ㅤࣦࣵࣥ(var5, var6, var2, var3, true);
            } else {
                return var4 == ㅤࣰࣻ࣪.ㅤࣥࣼࣷ && var1 instanceof ㅤ࣬ࣷࣾ.ㅤࣩࣶࣤ var9 ? ㅤࣦࣵࣥ(var5, var6, var2, var3, var8, Math.max(1, var9.max())) : null;
            }
        } else {
            return null;
        }
    }

    public static boolean ㅤࣦࣵࣥ(ㅤࣺࣣࣻ.ㅤࣩࣸࣻ var0, @Nullable ㅤ࣬ࣷࣾ var1, int var2, int var3, float var4, float var5) {
        ㅤࣹ࣯ࣼ.ㅤࣩࣸࣻ var6;
        return (var6 = ㅤࣦࣵࣥ(var0, var1, var2, var3)) != null && var6.ㅤࣦࣵࣥ(var4, var5);
    }

    public static int ㅤࣦࣵࣥ(int var0, int var1) {
        return var1 >= 18 ? var0 + 9 + 1 : var0;
    }

    public static boolean ㅤࣦࣵࣥ(int var0, int var1, int var2) {
        return var0 + 8 <= var1 + var2;
    }

    public static int ㅤࣦࣵࣥ(@Nullable ㅤ࣬ࣷࣾ var0, int var1, int var2, float var3, float var4) {
        if (!(var0 instanceof ㅤ࣬ࣷࣾ.ㅤ࣯࣬ࣾ var7)) {
            return -1;
        } else {
            int var5 = ㅤࣦࣵࣥ(var2);
            var1 -= 6;
            var2 -= 2 * var5;
            int var6 = ㅤࣦࣵࣥ(var5, var2);
            if (var1 > 0 && var2 > 0 && !(var3 < 1.0F) && !(var3 >= var1 + 3 + 2) && !(var4 < var6 - 1)) {
                List var8 = var7.rows();
                if ((var1 = Math.max(0, (int)(var4 - var6)) / 9) >= var8.size() || !ㅤࣦࣵࣥ(var6 + var1 * 9, var5, var2)) {
                    return -1;
                }

                GlobalPos var12;
                if ((var12 = ((ㅤ࣬ࣷࣾ.ㅤࣣࣵࣼ)var8.get(var1)).target()) == null) {
                    return -1;
                }

                while (var1 > 0 && var12.equals(((ㅤ࣬ࣷࣾ.ㅤࣣࣵࣼ)var8.get(var1 - 1)).target())) {
                    var1--;
                }

                return var1;
            } else {
                return -1;
            }
        }
    }

    @Nullable
    public static ㅤࣹ࣯ࣼ.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(ㅤ࣬ࣷࣾ.ㅤ࣯࣬ࣾ var0, int var1, int var2, int var3) {
        List var8 = var0.rows();
        if (var3 >= 0 && var3 < var8.size()) {
            GlobalPos var4;
            if ((var4 = ((ㅤ࣬ࣷࣾ.ㅤࣣࣵࣼ)var8.get(var3)).target()) == null) {
                return null;
            }

            int var5 = ㅤࣦࣵࣥ(var2);
            int var6 = var1 - 6;
            var2 -= 2 * var5;
            var6 = ㅤࣦࣵࣥ(var5, var2);
            int var7 = var3;

            while (var7 + 1 < var8.size() && var4.equals(((ㅤ࣬ࣷࣾ.ㅤࣣࣵࣼ)var8.get(var7 + 1)).target()) && ㅤࣦࣵࣥ(var6 + (var7 + 1) * 9, var5, var2)) {
                var7++;
            }

            return new ㅤࣹ࣯ࣼ.ㅤࣩࣸࣻ(1, var6 + var3 * 9 - 1, var1 - 2, (var7 - var3 + 1) * 9 + 1);
        } else {
            return null;
        }
    }

    public record ㅤ࣯ࣩࣥ(int ky, int block, boolean ticks, boolean compact) {
        public ㅤ࣯ࣩࣥ(int ky, int block, boolean ticks, boolean compact) {
            this.ky = ky;
            this.block = block;
            this.ticks = ticks;
            this.compact = compact;
        }
    }

    public record ㅤࣩࣸࣻ(int x, int y, int w, int h) {
        public ㅤࣩࣸࣻ(int x, int y, int w, int h) {
            this.x = x;
            this.y = y;
            this.w = w;
            this.h = h;
        }

        public boolean ㅤࣦࣵࣥ(float var1, float var2) {
            return var1 >= this.x - 2 && var2 >= this.y - 2 && var1 < this.x + this.w + 2 && var2 < this.y + this.h + 2;
        }
    }
}
