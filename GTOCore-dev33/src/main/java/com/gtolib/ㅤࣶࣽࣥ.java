package com.gtolib;

import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.longs.LongArrayFIFOQueue;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import org.jetbrains.annotations.Nullable;

public final class ㅤࣶࣽࣥ {
    private static final int ㅤࣦࣵࣥ = 4096;

    private ㅤࣶࣽࣥ() {
    }

    private static boolean ㅤࣦࣵࣥ(ㅤࣶࣽࣥ.ㅤࣩࣸࣻ var0, ㅤ࣯࣮ࣽ var1, ㅤ࣯࣮ࣽ var2) {
        return var2.ㅤࣺ࣬ࣾ() && var1.ㅤࣹࣳࣷ == var2.ㅤࣹࣳࣷ && var1.ㅤࣥࣼࣷ == var2.ㅤࣥࣼࣷ && var0.ㅤࣦࣵࣥ(var1.ㅤࣲ࣯ࣣ, var2.ㅤࣲ࣯ࣣ);
    }

    private static boolean ㅤࣦࣵࣥ(int var0, int var1) {
        return var0 == 0 || var1 == 0 || var0 == var1;
    }

    private static boolean ㅤࣦࣵࣥ(ㅤࣶࣽࣥ.ㅤࣩࣸࣻ var0, ㅤ࣯࣮ࣽ var1, BlockPos var2, BlockPos var3, ㅤ࣯࣮ࣽ var4) {
        return ㅤࣦࣵࣥ(var0, var1, var4) && ㅤࣦࣵࣥ(var0.ㅤࣺ࣬ࣾ(var2), var0.ㅤࣺ࣬ࣾ(var3));
    }

    private static boolean ㅤࣦࣵࣥ(List<ㅤࣶࣽࣥ.ㅤ࣯ࣩࣥ> var0) {
        int var1 = 0;
        Iterator var3 = var0.iterator();

        while (var3.hasNext()) {
            ㅤࣶࣽࣥ.ㅤ࣯ࣩࣥ var2;
            if ((var2 = (ㅤࣶࣽࣥ.ㅤ࣯ࣩࣥ)var3.next()).cable != 0) {
                if (var1 == 0) {
                    var1 = var2.cable;
                } else if (var1 != var2.cable) {
                    return false;
                }
            }
        }

        return true;
    }

    @Nullable
    private static List<ㅤࣶࣽࣥ.ㅤ࣯ࣩࣥ> ㅤ࣮࣭ࣺ(ㅤࣶࣽࣥ.ㅤࣩࣸࣻ var0, BlockPos var1, Direction var2) {
        ㅤ࣯࣮ࣽ var3;
        if ((var3 = var0.ㅤࣦࣵࣥ(var1, var2)) != null && var3.ㅤࣺ࣬ࣾ()) {
            ㅤࣰࣩࣧ var4 = ㅤࣰࣩࣧ.ㅤࣦࣵࣥ(var2, var3.ㅤࣹࣳࣷ);
            Direction[] var5 = new Direction[]{var4.ㅤ࣮࣭ࣺ(), var4.ㅤࣦࣨࣻ(), var4.ㅤࣺ࣬ࣾ(), var4.ㅤࣦࣵࣥ()};
            ArrayList var6 = new ArrayList();
            LongOpenHashSet var7 = new LongOpenHashSet();
            LongArrayFIFOQueue var8 = new LongArrayFIFOQueue();
            var7.add(var1.asLong());
            var8.enqueue(var1.asLong());

            while (!var8.isEmpty()) {
                var1 = BlockPos.of(var8.dequeueLong());
                ㅤ࣯࣮ࣽ var9;
                if ((var9 = var0.ㅤࣦࣵࣥ(var1, var2)) != null) {
                    var6.add(new ㅤࣶࣽࣥ.ㅤ࣯ࣩࣥ(var1, var9, var4.ㅤࣦࣵࣥ(var1), var4.ㅤࣺ࣬ࣾ(var1), var0.ㅤࣺ࣬ࣾ(var1)));
                    if (var6.size() > 4096) {
                        return null;
                    }

                    Direction[] var15 = var5;
                    int var10 = var5.length;

                    for (int var11 = 0; var11 < var10; var11++) {
                        Direction var12 = var15[var11];
                        BlockPos var16 = var1.relative(var12);
                        if (var7.add(var16.asLong())) {
                            if (!var0.ㅤࣦࣵࣥ(var16)) {
                                return null;
                            }

                            ㅤ࣯࣮ࣽ var13;
                            if ((var13 = var0.ㅤࣦࣵࣥ(var16, var2)) != null && ㅤࣦࣵࣥ(var0, var3, var1, var16, var13)) {
                                var8.enqueue(var16.asLong());
                            }
                        }
                    }
                }
            }

            return var6;
        } else {
            return List.of();
        }
    }

    public static void ㅤࣦࣵࣥ(ㅤࣶࣽࣥ.ㅤࣩࣸࣻ var0, BlockPos var1, Direction var2) {
        List var9;
        if ((var9 = ㅤ࣮࣭ࣺ(var0, var1, var2)) != null && !var9.isEmpty()) {
            int var3 = 2147483647;
            int var4 = 2147483647;
            int var5 = -2147483648;
            int var6 = -2147483648;

            for (ㅤࣶࣽࣥ.ㅤ࣯ࣩࣥ var8 : var9) {
                var3 = Math.min(var3, var8.u);
                var4 = Math.min(var4, var8.v);
                var5 = Math.max(var5, var8.u);
                var6 = Math.max(var6, var8.v);
            }

            int var11 = var5 - var3 + 1;
            int var12 = var6 - var4 + 1;
            boolean var10;
            if ((var10 = ㅤࣦࣵࣥ(var9)) && var9.size() == var11 * var12 && var11 <= var0.ㅤࣦࣵࣥ() && var12 <= var0.ㅤࣦࣵࣥ()) {
                ㅤࣦࣵࣥ(var0, var9, var3, var4, var11, var12);
            } else {
                ㅤࣦࣵࣥ(var0, var9, var2, !var10);
            }
        }
    }

    private static void ㅤࣦࣵࣥ(ㅤࣶࣽࣥ.ㅤࣩࣸࣻ var0, List<ㅤࣶࣽࣥ.ㅤ࣯ࣩࣥ> var1, int var2, int var3, int var4, int var5) {
        ArrayList var6 = new ArrayList();
        ㅤࣶࣽࣥ.ㅤ࣯ࣩࣥ var7 = null;
        int var8 = 0;
        Iterator var9 = var1.iterator();

        while (var9.hasNext()) {
            ㅤࣶࣽࣥ.ㅤ࣯ࣩࣥ var10;
            if ((var10 = (ㅤࣶࣽࣥ.ㅤ࣯ࣩࣥ)var9.next()).part.ㅤ࣮ࣽࣨ != null) {
                var6.add(var10.part.ㅤ࣮ࣽࣨ);
            }

            if (var10.u == var2 && var10.v == var3) {
                var7 = var10;
            }

            var8 = Math.max(var8, var10.part.ㅤࣲࣶࣥ);
        }

        if (var7 != null) {
            if (var6.size() == 1
                && var7.part.ㅤ࣮ࣽࣨ != null
                && var7.part.ㅤࣲ࣯ࣣ()
                && var7.part.ㅤ࣭ࣩࣶ == var4
                && var7.part.ㅤࣹࣦ࣪ == var5
                && ((ㅤࣺࣣࣻ)var6.get(0)).ㅤࣲ࣯ࣣ == var2
                && ((ㅤࣺࣣࣻ)var6.get(0)).ㅤࣲࣦࣻ == var3) {
                boolean var15 = true;
                var9 = var1.iterator();

                while (var9.hasNext()) {
                    ㅤࣶࣽࣥ.ㅤ࣯ࣩࣥ var11;
                    if ((var11 = (ㅤࣶࣽࣥ.ㅤ࣯ࣩࣥ)var9.next()).part.ㅤ࣭ࣩࣶ != var4
                        || var11.part.ㅤࣹࣦ࣪ != var5
                        || var11.part.ㅤ࣭ࣤࣳ != var11.u - var2
                        || var11.part.ㅤࣰࣥࣳ != var11.v - var3) {
                        var15 = false;
                        break;
                    }
                }

                if (var15) {
                    return;
                }
            }

            ㅤࣺࣣࣻ var16 = ㅤࣦࣵࣥ(var6, var7.part.ㅤࣲ࣯ࣣ, var2, var3, var4 << 2, var5 << 2);
            var8++;
            var9 = var1.iterator();

            while (var9.hasNext()) {
                ㅤࣶࣽࣥ.ㅤ࣯ࣩࣥ var17;
                (var17 = (ㅤࣶࣽࣥ.ㅤ࣯ࣩࣥ)var9.next()).part.ㅤ࣮ࣽࣨ = var17 == var7 ? var16 : null;
                var17.part.ㅤ࣭ࣤࣳ = var17.u - var2;
                var17.part.ㅤࣰࣥࣳ = var17.v - var3;
                var17.part.ㅤ࣭ࣩࣶ = var4;
                var17.part.ㅤࣹࣦ࣪ = var5;
                var17.part.ㅤࣲࣶࣥ = var8;
                var0.ㅤ࣮࣭ࣺ(var17.pos);
            }
        }
    }

    static ㅤࣺࣣࣻ ㅤࣦࣵࣥ(List<ㅤࣺࣣࣻ> var0, @Nullable UUID var1, int var2, int var3, int var4, int var5) {
        ㅤࣺࣣࣻ var6 = new ㅤࣺࣣࣻ();
        if (var0.isEmpty()) {
            var6.ㅤࣱࣳࣥ = var1;
            var6.ㅤࣲ࣯ࣣ = var2;
            var6.ㅤࣲࣦࣻ = var3;
            return var6;
        }

        ArrayList var13;
        (var13 = new ArrayList(var0))
            .sort(
                Comparator.<ㅤࣺࣣࣻ>comparingInt(var2x -> var2x.ㅤࣲ࣯ࣣ == var2 && var2x.ㅤࣲࣦࣻ == var3 ? 0 : 1)
                    .thenComparingInt(var0x -> -var0x.ㅤࣦࣵࣥ())
                    .thenComparingInt(var0x -> var0x.ㅤࣲࣦࣻ)
                    .thenComparingInt(var0x -> var0x.ㅤࣲ࣯ࣣ)
            );
        ㅤࣺࣣࣻ var7 = (ㅤࣺࣣࣻ)var13.get(0);
        var6.ㅤࣱࣳࣥ = var7.ㅤࣱࣳࣥ != null ? var7.ㅤࣱࣳࣥ : var1;
        var6.ㅤࣲ࣯ࣣ = var2;
        var6.ㅤࣲࣦࣻ = var3;
        int var16 = 0;
        ArrayList var17 = new ArrayList();

        for (ㅤࣺࣣࣻ var8 : var13) {
            var16 = Math.max(var16, var8.ㅤࣥࣼࣷ);
            int var9 = var8.ㅤࣲ࣯ࣣ - var2 << 2;
            int var10 = var8.ㅤࣲࣦࣻ - var3 << 2;

            for (ㅤࣺࣣࣻ.ㅤࣩࣸࣻ var12 : var8.ㅤ࣭ࣤࣳ) {
                var17.add(var12.ㅤࣦࣵࣥ(var12.x() + var9, var12.y() + var10, var12.w(), var12.h()));
            }

            for (ㅤࣺࣣࣻ.ㅤࣩࣸࣻ var21 : var8.ㅤࣰࣥࣳ) {
                var17.add(var21.ㅤࣦࣵࣥ(var21.x() + var9, var21.y() + var10, var21.w(), var21.h()));
            }
        }

        for (ㅤࣺࣣࣻ.ㅤࣩࣸࣻ var18 : var17) {
            if (var6.ㅤࣦࣵࣥ() >= 64) {
                break;
            }

            ㅤࣺࣣࣻ.ㅤࣩࣸࣻ var19 = new ㅤࣺࣣࣻ.ㅤࣩࣸࣻ(
                var6.ㅤࣺ࣬ࣾ(), var18.kind(), var18.source(), var18.channel(), var18.x(), var18.y(), var18.w(), var18.h(), var18.params()
            );
            if (var6.ㅤࣦࣵࣥ(var18.x(), var18.y(), var18.w(), var18.h(), -1, var4, var5, var18.ㅤࣦࣵࣥ())) {
                var6.ㅤ࣭ࣤࣳ.add(var19);
            } else {
                var6.ㅤࣰࣥࣳ.add(var19);
            }
        }

        var6.ㅤࣥࣼࣷ = var16 + 1;
        return var6;
    }

    private static void ㅤࣦࣵࣥ(ㅤࣶࣽࣥ.ㅤࣩࣸࣻ var0, List<ㅤࣶࣽࣥ.ㅤ࣯ࣩࣥ> var1, Direction var2, boolean var3) {
        Long2ObjectOpenHashMap var4 = new Long2ObjectOpenHashMap();

        for (ㅤࣶࣽࣥ.ㅤ࣯ࣩࣥ var6 : var1) {
            var4.put(var6.pos.asLong(), var6);
        }

        LongOpenHashSet var14 = new LongOpenHashSet();
        Iterator var15 = var1.iterator();

        while (var15.hasNext()) {
            ㅤࣶࣽࣥ.ㅤ࣯ࣩࣥ var7;
            if ((var7 = (ㅤࣶࣽࣥ.ㅤ࣯ࣩࣥ)var15.next()).part.ㅤࣲ࣯ࣣ()) {
                ㅤࣰࣩࣧ var8 = ㅤࣰࣩࣧ.ㅤࣦࣵࣥ(var2, var7.part.ㅤࣹࣳࣷ);
                boolean var9 = true;
                ArrayList var10 = new ArrayList();

                for (int var11 = 0; var11 < var7.part.ㅤ࣭ࣩࣶ && var9; var11++) {
                    for (int var12 = 0; var12 < var7.part.ㅤࣹࣦ࣪ && var9; var12++) {
                        ㅤࣶࣽࣥ.ㅤ࣯ࣩࣥ var13;
                        if ((var13 = (ㅤࣶࣽࣥ.ㅤ࣯ࣩࣥ)var4.get(var8.ㅤࣦࣵࣥ(var7.pos, var11, var12).asLong())) != null
                            && var13.part.ㅤࣹࣳࣷ()
                            && var13.part.ㅤ࣭ࣤࣳ == var11
                            && var13.part.ㅤࣰࣥࣳ == var12
                            && var13.part.ㅤ࣭ࣩࣶ == var7.part.ㅤ࣭ࣩࣶ
                            && var13.part.ㅤࣹࣦ࣪ == var7.part.ㅤࣹࣦ࣪) {
                            var10.add(var13);
                        } else {
                            var9 = false;
                        }
                    }
                }

                if (var9 && ㅤࣦࣵࣥ(var10)) {
                    for (ㅤࣶࣽࣥ.ㅤ࣯ࣩࣥ var20 : var10) {
                        var14.add(var20.pos.asLong());
                    }
                }
            }
        }

        ArrayList var16 = new ArrayList();

        for (ㅤࣶࣽࣥ.ㅤ࣯ࣩࣥ var18 : var1) {
            if (!var14.contains(var18.pos.asLong())) {
                var16.add(var18);
            }
        }

        if (var3) {
            ㅤࣦࣵࣥ(var0, var16, var2);
        } else {
            ㅤࣦࣵࣥ(var0, var16);
        }
    }

    private static void ㅤࣦࣵࣥ(ㅤࣶࣽࣥ.ㅤࣩࣸࣻ var0, List<ㅤࣶࣽࣥ.ㅤ࣯ࣩࣥ> var1) {
        Iterator var3 = var1.iterator();

        while (var3.hasNext()) {
            ㅤࣶࣽࣥ.ㅤ࣯ࣩࣥ var2;
            if ((var2 = (ㅤࣶࣽࣥ.ㅤ࣯ࣩࣥ)var3.next()).part.ㅤࣹࣳࣷ()) {
                var2.part.ㅤ࣭ࣤࣳ();
                var2.part.ㅤࣲࣶࣥ++;
                var0.ㅤ࣮࣭ࣺ(var2.pos);
            }
        }
    }

    private static void ㅤࣦࣵࣥ(ㅤࣶࣽࣥ.ㅤࣩࣸࣻ var0, List<ㅤࣶࣽࣥ.ㅤ࣯ࣩࣥ> var1, Direction var2) {
        if (!var1.isEmpty()) {
            Long2ObjectOpenHashMap var3 = new Long2ObjectOpenHashMap();

            for (ㅤࣶࣽࣥ.ㅤ࣯ࣩࣥ var5 : var1) {
                var3.put(var5.pos.asLong(), var5);
            }

            ㅤࣰࣩࣧ var19 = ㅤࣰࣩࣧ.ㅤࣦࣵࣥ(var2, ((ㅤࣶࣽࣥ.ㅤ࣯ࣩࣥ)var1.get(0)).part.ㅤࣹࣳࣷ);
            Direction[] var21 = new Direction[]{var19.ㅤ࣮࣭ࣺ(), var19.ㅤࣦࣨࣻ(), var19.ㅤࣺ࣬ࣾ(), var19.ㅤࣦࣵࣥ()};
            LongOpenHashSet var18 = new LongOpenHashSet();
            LongArrayFIFOQueue var20 = new LongArrayFIFOQueue();

            for (ㅤࣶࣽࣥ.ㅤ࣯ࣩࣥ var6 : var1) {
                if (var18.add(var6.pos.asLong())) {
                    ArrayList var7 = new ArrayList();
                    var20.enqueue(var6.pos.asLong());
                    int var8 = 2147483647;
                    int var9 = 2147483647;
                    int var10 = -2147483648;
                    int var11 = -2147483648;

                    while (!var20.isEmpty()) {
                        ㅤࣶࣽࣥ.ㅤ࣯ࣩࣥ var12 = (ㅤࣶࣽࣥ.ㅤ࣯ࣩࣥ)var3.get(var20.dequeueLong());
                        var7.add(var12);
                        var8 = Math.min(var8, var12.u);
                        var9 = Math.min(var9, var12.v);
                        var10 = Math.max(var10, var12.u);
                        var11 = Math.max(var11, var12.v);
                        Direction[] var13 = var21;
                        int var14 = var21.length;

                        for (int var15 = 0; var15 < var14; var15++) {
                            Direction var16 = var13[var15];
                            ㅤࣶࣽࣥ.ㅤ࣯ࣩࣥ var24;
                            if ((var24 = (ㅤࣶࣽࣥ.ㅤ࣯ࣩࣥ)var3.get(var12.pos.relative(var16).asLong())) != null
                                && var24.cable == var6.cable
                                && var18.add(var24.pos.asLong())) {
                                var20.enqueue(var24.pos.asLong());
                            }
                        }
                    }

                    int var22 = var10 - var8 + 1;
                    int var23 = var11 - var9 + 1;
                    if (var7.size() == var22 * var23 && var22 <= var0.ㅤࣦࣵࣥ() && var23 <= var0.ㅤࣦࣵࣥ()) {
                        ㅤࣦࣵࣥ(var0, var7, var8, var9, var22, var23);
                    } else {
                        ㅤࣦࣵࣥ(var0, var7);
                    }
                }
            }
        }
    }

    public static void ㅤࣺ࣬ࣾ(ㅤࣶࣽࣥ.ㅤࣩࣸࣻ var0, BlockPos var1, Direction var2) {
        ㅤ࣯࣮ࣽ var3;
        if ((var3 = var0.ㅤࣦࣵࣥ(var1, var2)) != null && var3.ㅤࣺ࣬ࣾ()) {
            ㅤࣺࣣࣻ var4 = var3.ㅤ࣮ࣽࣨ;
            var3.ㅤ࣮ࣽࣨ = null;
            if (var4 != null) {
                ㅤࣰࣩࣧ var5 = ㅤࣰࣩࣧ.ㅤࣦࣵࣥ(var2, var3.ㅤࣹࣳࣷ);
                if (!var3.ㅤࣹࣳࣷ()) {
                    Direction[] var25;
                    int var26 = (var25 = new Direction[]{var5.ㅤ࣮࣭ࣺ(), var5.ㅤࣦࣨࣻ(), var5.ㅤࣺ࣬ࣾ(), var5.ㅤࣦࣵࣥ()}).length;

                    for (int var28 = 0; var28 < var26; var28++) {
                        Direction var30 = var25[var28];
                        BlockPos var32 = var1.relative(var30);
                        ㅤ࣯࣮ࣽ var34;
                        if ((var34 = var0.ㅤࣦࣵࣥ(var32, var2)) != null && var34.ㅤࣺ࣬ࣾ() && ㅤࣦࣵࣥ(var0, var3, var1, var32, var34)) {
                            if (var34.ㅤ࣮ࣽࣨ == null) {
                                var34.ㅤ࣮ࣽࣨ = var4;
                            } else {
                                int var21 = var34.ㅤࣲ࣯ࣣ() ? 4 : 0;
                                var34.ㅤ࣮ࣽࣨ = ㅤࣦࣵࣥ(
                                    List.of(var34.ㅤ࣮ࣽࣨ, var4), var34.ㅤ࣮ࣽࣨ.ㅤࣱࣳࣥ, var34.ㅤ࣮ࣽࣨ.ㅤࣲ࣯ࣣ, var34.ㅤ࣮ࣽࣨ.ㅤࣲࣦࣻ, var34.ㅤ࣭ࣩࣶ * var21, var34.ㅤࣹࣦ࣪ * var21
                                );
                            }

                            var0.ㅤ࣮࣭ࣺ(var32);
                            return;
                        }
                    }
                } else {
                    BlockPos var6 = var5.ㅤࣦࣵࣥ(var1, -var3.ㅤ࣭ࣤࣳ, -var3.ㅤࣰࣥࣳ);
                    Long2ObjectOpenHashMap var7 = new Long2ObjectOpenHashMap();

                    for (int var8 = 0; var8 < var3.ㅤ࣭ࣩࣶ; var8++) {
                        for (int var9 = 0; var9 < var3.ㅤࣹࣦ࣪; var9++) {
                            BlockPos var10;
                            ㅤ࣯࣮ࣽ var11;
                            if (!(var10 = var5.ㅤࣦࣵࣥ(var6, var8, var9)).equals(var1) && (var11 = var0.ㅤࣦࣵࣥ(var10, var2)) != null && var11.ㅤࣺ࣬ࣾ()) {
                                var7.put(var10.asLong(), var10);
                            }
                        }
                    }

                    if (!var7.isEmpty()) {
                        BlockPos var27 = null;
                        int var29 = -1;
                        LongOpenHashSet var31 = new LongOpenHashSet();
                        Direction[] var33 = new Direction[]{var5.ㅤ࣮࣭ࣺ(), var5.ㅤࣦࣨࣻ(), var5.ㅤࣺ࣬ࣾ(), var5.ㅤࣦࣵࣥ()};
                        ArrayList var18;
                        (var18 = new ArrayList(var7.values())).sort(Comparator.<BlockPos>comparingInt(var5::ㅤࣺ࣬ࣾ).thenComparingInt(var5::ㅤࣦࣵࣥ));

                        for (BlockPos var22 : var18) {
                            if (var31.add(var22.asLong())) {
                                int var24 = 0;
                                BlockPos var12 = var22;
                                LongArrayFIFOQueue var13;
                                (var13 = new LongArrayFIFOQueue()).enqueue(var22.asLong());

                                while (!var13.isEmpty()) {
                                    BlockPos var23 = BlockPos.of(var13.dequeueLong());
                                    var24++;
                                    if (var5.ㅤࣺ࣬ࣾ(var23) < var5.ㅤࣺ࣬ࣾ(var12) || var5.ㅤࣺ࣬ࣾ(var23) == var5.ㅤࣺ࣬ࣾ(var12) && var5.ㅤࣦࣵࣥ(var23) < var5.ㅤࣦࣵࣥ(var12)) {
                                        var12 = var23;
                                    }

                                    Direction[] var14 = var33;
                                    int var15 = var33.length;

                                    for (int var16 = 0; var16 < var15; var16++) {
                                        Direction var17 = var14[var16];
                                        BlockPos var35 = var23.relative(var17);
                                        if (var7.containsKey(var35.asLong()) && var31.add(var35.asLong())) {
                                            var13.enqueue(var35.asLong());
                                        }
                                    }
                                }

                                if (var24 > var29) {
                                    var29 = var24;
                                    var27 = var12;
                                }
                            }
                        }

                        ㅤ࣯࣮ࣽ var20;
                        if ((var20 = var27 == null ? null : var0.ㅤࣦࣵࣥ(var27, var2)) != null) {
                            var20.ㅤ࣮ࣽࣨ = var4;
                            var0.ㅤ࣮࣭ࣺ(var27);
                        }
                    }
                }
            }
        }
    }

    record ㅤ࣯ࣩࣥ(BlockPos pos, ㅤ࣯࣮ࣽ part, int u, int v, int cable) {
        ㅤ࣯ࣩࣥ(BlockPos pos, ㅤ࣯࣮ࣽ part, int u, int v, int cable) {
            this.pos = pos;
            this.part = part;
            this.u = u;
            this.v = v;
            this.cable = cable;
        }
    }

    public interface ㅤࣩࣸࣻ {
        @Nullable
        ㅤ࣯࣮ࣽ ㅤࣦࣵࣥ(BlockPos var1, Direction var2);

        boolean ㅤࣦࣵࣥ(BlockPos var1);

        int ㅤࣺ࣬ࣾ(BlockPos var1);

        boolean ㅤࣦࣵࣥ(@Nullable UUID var1, @Nullable UUID var2);

        void ㅤ࣮࣭ࣺ(BlockPos var1);

        int ㅤࣦࣵࣥ();
    }
}
