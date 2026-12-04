package com.gtolib;

import appeng.api.stacks.AEFluidKey;
import appeng.api.stacks.AEItemKey;
import appeng.api.stacks.AEKey;
import appeng.api.stacks.AEKeyLongMap;
import appeng.api.stacks.AEKeySet;
import appeng.api.stacks.GenericStack;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import it.unimi.dsi.fastutil.objects.ObjectListIterator;
import org.jetbrains.annotations.Nullable;

public final class ㅤࣥ࣫ࣷ {
    public static final int ㅤࣦࣵࣥ = 8;
    public static final int ㅤࣺ࣬ࣾ = 4096;

    private ㅤࣥ࣫ࣷ() {
    }

    public static ㅤࣥ࣫ࣷ.ㅤ࣯ࣩࣥ ㅤࣦࣵࣥ(ㅤࣩࣷ࣫ var0, long var1, ㅤࣩ࣮࣬ var3, boolean var4, ㅤࣽࣧࣳ... var5) {
        return ㅤࣦࣵࣥ(var0, var1, var3, var4, 8, 4096, var5);
    }

    public static ㅤࣥ࣫ࣷ.ㅤ࣯ࣩࣥ ㅤࣦࣵࣥ(ㅤࣩࣷ࣫ var0, long var1, ㅤࣩ࣮࣬ var3, boolean var4, int var5, int var6, ㅤࣽࣧࣳ... var7) {
        if (var0 != null && var1 > 0L && var5 >= 0 && var6 > 0 && var7.length != 0) {
            var3 = new ㅤࣶࣻ࣪(var3, new AEKeyLongMap());
            ObjectArrayList var8 = new ObjectArrayList();
            AEKeySet var9 = new AEKeySet();
            ㅤࣥ࣫ࣷ.ㅤࣩࣸࣻ var10 = new ㅤࣥ࣫ࣷ.ㅤࣩࣸࣻ();
            return ㅤࣦࣵࣥ(var0, var1, var3, var4, var7, var5, var6, 0, var9, var8, var10)
                ? new ㅤࣥ࣫ࣷ.ㅤ࣯ࣩࣥ(var8, null, 0L)
                : ㅤࣥ࣫ࣷ.ㅤ࣯ࣩࣥ.ㅤࣦࣵࣥ(var10.ㅤࣦࣵࣥ, var10.ㅤࣺ࣬ࣾ);
        } else {
            return ㅤࣥ࣫ࣷ.ㅤ࣯ࣩࣥ.ㅤࣦࣵࣥ(null, 0L);
        }
    }

    private static boolean ㅤࣦࣵࣥ(
        ㅤࣩࣷ࣫ var0,
        long var1,
        ㅤࣶࣻ࣪ var3,
        boolean var4,
        ㅤࣽࣧࣳ[] var5,
        int var6,
        int var7,
        int var8,
        AEKeySet<AEKey> var9,
        ObjectArrayList<ㅤࣥ࣫ࣷ.ㅤࣩࣶࣤ> var10,
        ㅤࣥ࣫ࣷ.ㅤࣩࣸࣻ var11
    ) {
        AEKey var12 = var0.ㅤࣥࣼࣷ();
        if (!var9.add(var12)) {
            return false;
        }

        boolean var13 = true;
        ㅤࣨ࣫ࣼ[] var14 = var0.ㅤࣦࣨࣻ();
        int[] var15 = var0.ㅤ࣯ࣴ࣪();
        AEKey[] var16 = new AEKey[var14.length];

        for (int var17 = 0; var17 < var14.length && var13; var17++) {
            ㅤࣨ࣫ࣼ var18 = var14[var17];
            AEItemKey var19 = var0.ㅤࣦࣵࣥ(var17 < var15.length ? var15[var17] : -1);
            AEKey var20;
            if (ㅤࣩࣷ࣫.ㅤࣦࣵࣥ(var20 = ㅤࣺࣧࣼ.ㅤࣦࣵࣥ(var18, var19, var3, var4))) {
                var16[var17] = var20;
            } else {
                if (var20 == null) {
                    var20 = ㅤࣦࣵࣥ(var18, null, var3, var5);
                }

                var16[var17] = var20;
                long var23 = (var20 == null ? Math.max(1L, var18.ㅤࣦࣵࣥ()) : ㅤࣺࣧࣼ.ㅤࣦࣵࣥ(var18, var20)) * var1;
                if (var20 != null) {
                    var23 -= var3.ㅤࣦࣵࣥ(var20, var23);
                }

                while (var23 > 0L) {
                    if (var20 == null) {
                        var11.ㅤࣦࣵࣥ(var18.ㅤࣹࣳࣷ(), var23);
                        var13 = false;
                        break;
                    }

                    if (var8 >= var6 || var10.size() > var7) {
                        var11.ㅤࣦࣵࣥ(var20, var23);
                        var13 = false;
                        break;
                    }

                    ㅤࣩࣷ࣫ var33;
                    if ((var33 = ㅤࣦࣵࣥ(var20, var5)) == null) {
                        AEKey var25;
                        if ((var25 = ㅤࣦࣵࣥ(var18, var20, var3, var5)) == null) {
                            var11.ㅤࣦࣵࣥ(var20, var23);
                            var13 = false;
                            break;
                        }

                        var20 = var25;
                        var16[var17] = var25;
                        if ((var33 = ㅤࣦࣵࣥ(var20, var5)) == null) {
                            var11.ㅤࣦࣵࣥ(var20, var23);
                            var13 = false;
                            break;
                        }
                    }

                    long var36 = Math.max(1L, var33.ㅤ࣮࣭ࣺ(var20));
                    long var27 = (var23 + var36 - 1L) / var36;
                    if (!ㅤࣦࣵࣥ(var33, var27, var3, var4, var5, var6, var7, var8 + 1, var9, var10, var11)) {
                        var13 = false;
                        break;
                    }

                    long var29;
                    if ((var29 = var3.ㅤࣦࣵࣥ(var20, var23)) <= 0L) {
                        var11.ㅤࣦࣵࣥ(var20, var23);
                        var13 = false;
                        break;
                    }

                    var23 -= var29;
                }
            }
        }

        if (var13) {
            var10.add(new ㅤࣥ࣫ࣷ.ㅤࣩࣶࣤ(var0, var1, var16));
            GenericStack[] var31;
            int var32 = (var31 = var0.ㅤࣱࣳࣥ()).length;

            for (int var34 = 0; var34 < var32; var34++) {
                GenericStack var35 = var31[var34];
                var3.ㅤࣺ࣬ࣾ().addTo(var35.what(), var35.amount() * var1);
            }
        }

        var9.remove(var12);
        return var13;
    }

    @Nullable
    private static ㅤࣩࣷ࣫ ㅤࣦࣵࣥ(@Nullable AEKey var0, ㅤࣽࣧࣳ[] var1) {
        if (var0 != null && !(var0 instanceof AEFluidKey)) {
            int var2 = var1.length;

            for (int var3 = 0; var3 < var2; var3++) {
                ㅤࣽࣧࣳ var4;
                ㅤࣩࣷ࣫ var5;
                if ((var5 = (var4 = var1[var3]).ㅤࣦࣵࣥ(var0)) != null) {
                    return var5;
                }
            }

            return null;
        } else {
            return null;
        }
    }

    @Nullable
    private static AEKey ㅤࣦࣵࣥ(ㅤࣨ࣫ࣼ var0, @Nullable AEKey var1, ㅤࣶࣻ࣪ var2, ㅤࣽࣧࣳ[] var3) {
        AEKey[] var7;
        int var4 = (var7 = var0.ㅤࣦࣨࣻ()).length;

        for (int var5 = 0; var5 < var4; var5++) {
            AEKey var6;
            if ((var6 = var7[var5]) != var1 && var2.ㅤࣦࣵࣥ(var6) <= 0L && ㅤࣦࣵࣥ(var6, var3) != null) {
                return var6;
            }
        }

        return null;
    }

    public interface ㅤ࣮ࣤ࣪ {
        boolean craftOnce(ㅤࣩࣷ࣫ var1, AEKey[] var2);
    }

    public record ㅤࣩࣶࣤ(ㅤࣩࣷ࣫ pattern, long times, AEKey[] chosen) {
        public ㅤࣩࣶࣤ(ㅤࣩࣷ࣫ pattern, long times, AEKey[] chosen) {
            this.pattern = pattern;
            this.times = times;
            this.chosen = chosen;
        }
    }

    public static final class ㅤ࣯ࣩࣥ {
        @Nullable
        private final ObjectArrayList<ㅤࣥ࣫ࣷ.ㅤࣩࣶࣤ> ㅤࣦࣵࣥ;
        @Nullable
        private final AEKey ㅤࣺ࣬ࣾ;
        private final long ㅤ࣮࣭ࣺ;

        ㅤ࣯ࣩࣥ(@Nullable ObjectArrayList<ㅤࣥ࣫ࣷ.ㅤࣩࣶࣤ> var1, @Nullable AEKey var2, long var3) {
            this.ㅤࣦࣵࣥ = var1;
            this.ㅤࣺ࣬ࣾ = var2;
            this.ㅤ࣮࣭ࣺ = var3;
        }

        static ㅤࣥ࣫ࣷ.ㅤ࣯ࣩࣥ ㅤࣦࣵࣥ(@Nullable AEKey var0, long var1) {
            return new ㅤࣥ࣫ࣷ.ㅤ࣯ࣩࣥ(null, var0, var1);
        }

        public boolean ㅤࣦࣵࣥ() {
            return this.ㅤࣦࣵࣥ != null && !this.ㅤࣦࣵࣥ.isEmpty();
        }

        @Nullable
        public ObjectArrayList<ㅤࣥ࣫ࣷ.ㅤࣩࣶࣤ> ㅤࣺ࣬ࣾ() {
            return this.ㅤࣦࣵࣥ;
        }

        @Nullable
        public AEKey ㅤ࣮࣭ࣺ() {
            return this.ㅤࣺ࣬ࣾ;
        }

        public long ㅤࣦࣨࣻ() {
            return this.ㅤ࣮࣭ࣺ;
        }

        public boolean ㅤࣦࣵࣥ(ㅤࣥ࣫ࣷ.ㅤ࣮ࣤ࣪ var1) {
            if (!this.ㅤࣦࣵࣥ()) {
                return false;
            }

            ObjectListIterator var2 = this.ㅤࣦࣵࣥ.iterator();

            while (var2.hasNext()) {
                ㅤࣥ࣫ࣷ.ㅤࣩࣶࣤ var3;
                long var4 = (var3 = (ㅤࣥ࣫ࣷ.ㅤࣩࣶࣤ)var2.next()).times();

                for (long var6 = 0L; var6 < var4; var6++) {
                    if (!var1.craftOnce(var3.pattern(), var3.chosen())) {
                        return false;
                    }
                }
            }

            return true;
        }
    }

    static final class ㅤࣩࣸࣻ {
        AEKey ㅤࣦࣵࣥ;
        long ㅤࣺ࣬ࣾ = 1L;

        void ㅤࣦࣵࣥ(@Nullable AEKey var1, long var2) {
            if (this.ㅤࣦࣵࣥ == null) {
                this.ㅤࣦࣵࣥ = var1;
                this.ㅤࣺ࣬ࣾ = Math.max(1L, var2);
            }
        }
    }
}
