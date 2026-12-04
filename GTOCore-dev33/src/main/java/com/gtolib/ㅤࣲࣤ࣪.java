package com.gtolib;

import com.gregtechceu.gtceu.uipro.canvas.CanvasRect;
import com.gregtechceu.gtceu.uipro.canvas.ScreenPen;
import com.gtolib.api.quest.Quest;
import com.gtolib.api.quest.QuestChapter;
import com.gtolib.api.quest.QuestDependency;
import com.gtolib.api.quest.QuestImage;
import com.gtolib.api.quest.QuestLink;
import com.gtolib.api.quest.QuestObject;
import com.gtolib.quest.client.book.QuestBookStyle;
import it.unimi.dsi.fastutil.booleans.BooleanArrayList;
import it.unimi.dsi.fastutil.ints.IntArrayList;
import it.unimi.dsi.fastutil.ints.IntArrays;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import it.unimi.dsi.fastutil.objects.ObjectList;
import it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap;
import it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import org.jetbrains.annotations.Nullable;

@OnlyIn(Dist.CLIENT)
final class ㅤࣲࣤ࣪ {
    private static final int[] ㅤࣹࣦ࣪ = new int[0];
    private static final int ㅤࣲࣶࣥ = -2147483648;
    private final ㅤࣰࣲ࣫ ㅤࣩࣴࣻ;
    final QuestChapter ㅤࣦࣵࣥ;
    final boolean ㅤࣺ࣬ࣾ;
    final ObjectArrayList<ㅤ࣯ࣤࣸ> ㅤ࣮࣭ࣺ = new ObjectArrayList();
    private final Reference2ObjectOpenHashMap<Quest, IntArrayList> ㅤ࣮ࣽࣨ = new Reference2ObjectOpenHashMap();
    final int[] ㅤࣦࣨࣻ;
    final int[] ㅤ࣯ࣴ࣪;
    final boolean[] ㅤࣱࣳࣥ;
    final boolean[] ㅤࣥࣼࣷ;
    final boolean[] ㅤࣹࣳࣷ;
    final boolean[] ㅤࣲ࣯ࣣ;
    private final int[][] ㅤࣹ࣪ࣵ;
    private final boolean[] ㅤ࣫ࣼࣴ;
    private final int[] ㅤࣱࣾࣧ;
    final int[] ㅤࣲࣦࣻ;
    int ㅤ࣭ࣤࣳ;
    private final int[] ㅤࣰࣶࣷ;
    @Nullable
    private QuestBookStyle ㅤࣩ࣭ࣨ;
    private boolean ㅤ࣬ࣾࣨ = true;
    final boolean[] ㅤࣰࣥࣳ;
    final ㅤ࣬ࣤࣳ.ㅤࣩࣸࣻ[] ㅤ࣭ࣩࣶ;
    @Nullable
    private CanvasRect ㅤࣲ࣮ࣤ;
    @Nullable
    private CanvasRect ㅤࣶࣵࣤ;
    private final ㅤࣣࣴ࣬ ㅤࣲࣦࣵ = new ㅤࣣࣴ࣬();
    private int ㅤࣶࣾࣷ;
    private int @Nullable [][] ㅤ࣬ࣻࣤ;
    private float ㅤࣶࣻࣧ;
    @Nullable
    private ㅤࣱࣤࣸ ㅤࣳࣥࣸ;
    private int ㅤࣺ࣪ࣼ = -1;
    private long ㅤࣶࣹࣳ = -9223372036854775808L;

    ㅤࣲࣤ࣪(ㅤࣰࣲ࣫ var1, QuestChapter var2) {
        this.ㅤࣩࣴࣻ = var1;
        this.ㅤࣦࣵࣥ = var2;
        this.ㅤࣺ࣬ࣾ = var2.ㅤࣲࣶࣥ() != null;
        ㅤ࣭ࣶࣩ var27 = var1.ㅤࣹࣳࣷ();
        ObjectList var3 = var2.ㅤࣹࣳࣷ();

        for (int var4 = 0; var4 < var3.size(); var4++) {
            if (var27 == null || !var27.ㅤࣺ࣬ࣾ((Quest)var3.get(var4), null)) {
                this.ㅤࣦࣵࣥ((Quest)var3.get(var4), null, var27);
            }
        }

        ObjectList var29 = var2.ㅤ࣭ࣤࣳ();
        Reference2IntOpenHashMap var28 = new Reference2IntOpenHashMap();

        for (int var5 = 0; var5 < var29.size(); var5++) {
            QuestLink var6;
            if ((var6 = (QuestLink)var29.get(var5)).target() != null && (var27 == null || !var27.ㅤࣺ࣬ࣾ(var6.target(), var6))) {
                var28.put(var6, this.ㅤ࣮࣭ࣺ.size());
                this.ㅤࣦࣵࣥ(var6.target(), var6, var27);
            }
        }

        ObjectList var33 = var2.ㅤࣰࣥࣳ();
        int var34;
        IntArrayList[] var30 = new IntArrayList[var34 = this.ㅤ࣮࣭ࣺ.size()];
        IntArrayList[] var7 = new IntArrayList[var34];
        this.ㅤࣦࣵࣥ(var33, var30, var7);
        ObjectList var8 = var2.ㅤ࣭ࣩࣶ();
        int var9;
        int[][] var10 = new int[var9 = var33.isEmpty() ? 0 : 1 + var8.size()][];
        int[][] var11 = new int[var9][];
        int[][] var12 = new int[var9][];
        if (var9 > 0) {
            var10[0] = new int[var33.size()];

            for (int var13 = 0; var13 < var33.size(); var13++) {
                var10[0][var13] = this.ㅤ࣮࣭ࣺ((Quest)var33.get(var13));
            }

            var11[0] = ㅤࣦࣵࣥ(var10[0], var34);
            var12[0] = this.ㅤࣦࣵࣥ(var10[0], var11[0], null, var30, var7);
        }

        for (int var37 = 1; var37 < var9; var37++) {
            ObjectList var14 = (ObjectList)var8.get(var37 - 1);
            int var15 = this.ㅤ࣮࣭ࣺ((Quest)var14.get(0));
            int var16 = -1;

            for (int var17 = var37 - 1; var17 >= 0 && var16 < 0; var17--) {
                if (var15 >= 0 && var11[var17][var15] > 0) {
                    var16 = var17;
                }
            }

            if (var16 < 0) {
                var10[var37] = new int[0];
                var11[var37] = ㅤࣦࣵࣥ(var10[var37], var34);
                var12[var37] = new int[var34];
                Arrays.fill(var12[var37], -1);
            } else {
                int var42 = var11[var16][var15];
                var10[var37] = new int[var14.size()];
                var10[var37][0] = var10[var16][var42 - 1];

                for (int var18 = 1; var18 < var14.size(); var18++) {
                    var10[var37][var18] = this.ㅤ࣮࣭ࣺ((Quest)var14.get(var18));
                }

                var11[var37] = ㅤࣦࣵࣥ(var10[var37], var34);
                boolean[] var47 = new boolean[var34];

                for (int var19 = 0; var19 < var34; var19++) {
                    var47[var19] = var19 != var15 && ((ㅤ࣯ࣤࣸ)this.ㅤ࣮࣭ࣺ.get(var19)).ㅤࣰࣶࣷ == null && var11[var16][var19] < 0 && var12[var16][var19] == var42;
                }

                var12[var37] = this.ㅤࣦࣵࣥ(var10[var37], var11[var37], var47, var30, var7);
            }
        }

        IntArrayList var38 = new IntArrayList();
        IntArrayList var39 = new IntArrayList();
        BooleanArrayList var40 = new BooleanArrayList();
        BooleanArrayList var41 = new BooleanArrayList();

        for (int var43 = 0; var43 < var34; var43++) {
            ㅤ࣯ࣤࣸ var48;
            if ((var48 = (ㅤ࣯ࣤࣸ)this.ㅤ࣮࣭ࣺ.get(var43)).ㅤࣰࣶࣷ == null || var48.ㅤࣰࣶࣷ.target().chapter() != var2) {
                ObjectList var54 = var48.ㅤ࣫ࣼࣴ.ㅤࣶࣾࣷ();

                for (int var31 = 0; var31 < var54.size(); var31++) {
                    Object var20;
                    if ((var20 = var54.get(var31)) instanceof Quest) {
                        Quest var35 = (Quest)var20;
                        if (var27 == null || !var27.ㅤࣦࣵࣥ(var48.ㅤ࣫ࣼࣴ, var35, var48.ㅤࣰࣶࣷ == null ? var48.ㅤ࣫ࣼࣴ.ㅤࣦࣵࣥ(var31) : null)) {
                            int var58 = var35.chapter() != var2 && (var9 <= 0 || var35 != var33.get(0)) ? -1 : this.ㅤ࣮࣭ࣺ(var35);
                            boolean var21 = true;
                            boolean var22 = false;
                            boolean var23 = var48.ㅤ࣫ࣼࣴ.ㅤࣼࣨࣽ();

                            for (int var24 = 0; var24 < var9 && var21 && var58 >= 0 && !var23; var24++) {
                                int var25;
                                if ((var25 = var11[var24][var58]) >= 0) {
                                    int var26 = var11[var24][var43];
                                    if (var24 == 0) {
                                        var21 = var26 < 0 && var25 == var12[0][var43] - 1;
                                    } else if (var26 > 0) {
                                        var21 = var25 == var26 - 1;
                                        var22 |= var21 && var25 > 0;
                                    } else if (var26 < 0 && var12[var24][var43] >= 0) {
                                        var21 = var25 == var12[var24][var43] - 1;
                                    }

                                    if (var24 > 0 && var25 == var10[var24].length - 1 && this.ㅤ࣮࣭ࣺ((Quest)((ObjectList)var8.get(var24 - 1)).get(0)) == var43) {
                                        var22 = true;
                                    }
                                }
                            }

                            QuestLink var62;
                            int var63;
                            if (var21
                                && (
                                        var63 = (var62 = var48.ㅤࣰࣶࣷ == null ? var48.ㅤ࣫ࣼࣴ.ㅤࣦࣵࣥ(var31) : null) != null && var28.containsKey(var62)
                                            ? var28.getInt(var62)
                                            : this.ㅤ࣮࣭ࣺ(var35)
                                    )
                                    >= 0
                                && var63 != var43) {
                                var38.add(var43);
                                var39.add(var63);
                                var40.add(false);
                                var41.add(var22 || var23);
                            }
                        }
                    }
                }
            }
        }

        if (var27 != null) {
            for (int var44 = 0; var44 < var34; var44++) {
                ㅤ࣯ࣤࣸ var49;
                if ((var49 = (ㅤ࣯ࣤࣸ)this.ㅤ࣮࣭ࣺ.get(var44)).ㅤࣰࣶࣷ == null) {
                    List var55 = var27.ㅤࣦࣵࣥ(var49.ㅤ࣫ࣼࣴ);

                    for (int var32 = 0; var32 < var55.size(); var32++) {
                        int var10000;
                        label412: {
                            QuestDependency var36;
                            if ((var36 = (QuestDependency)var55.get(var32)) instanceof QuestLink) {
                                QuestLink var61 = (QuestLink)var36;
                                if (var28.containsKey(var61)) {
                                    var10000 = var28.getInt(var61);
                                    break label412;
                                }
                            }

                            QuestLink var60;
                            var10000 = this.ㅤ࣮࣭ࣺ(var36 instanceof QuestLink ? (var60 = (QuestLink)var36).target() : (Quest)var36);
                        }

                        int var59 = var10000;
                        if (var10000 >= 0 && var59 != var44) {
                            var38.add(var44);
                            var39.add(var59);
                            var40.add(false);
                            var41.add(false);
                        }
                    }
                }
            }
        }

        if (var9 > 0) {
            for (int var45 = 1; var45 < var33.size(); var45++) {
                if (var10[0][var45] >= 0 && var10[0][var45 - 1] >= 0) {
                    var38.add(var10[0][var45]);
                    var39.add(var10[0][var45 - 1]);
                    var40.add(true);
                    var41.add(false);
                }
            }
        }

        this.ㅤࣦࣨࣻ = var38.toIntArray();
        this.ㅤࣱࣳࣥ = var40.toBooleanArray();
        this.ㅤࣥࣼࣷ = var41.toBooleanArray();
        this.ㅤ࣯ࣴ࣪ = var39.toIntArray();
        this.ㅤࣹࣳࣷ = new boolean[this.ㅤࣦࣨࣻ.length];
        this.ㅤࣲ࣯ࣣ = new boolean[this.ㅤࣦࣨࣻ.length];
        IntArrayList[] var46 = new IntArrayList[var34];

        for (int var50 = 0; var50 < this.ㅤࣦࣨࣻ.length; var50++) {
            int var56 = this.ㅤ࣯ࣴ࣪[var50];
            if (((ㅤ࣯ࣤࣸ)this.ㅤ࣮࣭ࣺ.get(var56)).ㅤࣰࣶࣷ != null) {
                if (var46[var56] == null) {
                    var46[var56] = new IntArrayList();
                }

                var46[var56].add(this.ㅤࣦࣨࣻ[var50]);
            }
        }

        this.ㅤࣹ࣪ࣵ = new int[var34][];

        for (int var51 = 0; var51 < var34; var51++) {
            if (var46[var51] != null) {
                this.ㅤࣹ࣪ࣵ[var51] = var46[var51].toIntArray();
            }
        }

        this.ㅤ࣫ࣼࣴ = new boolean[var34];
        this.ㅤࣲࣦࣻ = this.ㅤ࣮࣭ࣺ.isEmpty() ? ㅤࣹࣦ࣪ : new int[this.ㅤ࣮࣭ࣺ.size()];
        this.ㅤࣰࣶࣷ = this.ㅤ࣮࣭ࣺ.isEmpty() ? ㅤࣹࣦ࣪ : new int[this.ㅤ࣮࣭ࣺ.size()];
        this.ㅤࣱࣾࣧ = this.ㅤ࣮࣭ࣺ.isEmpty() ? ㅤࣹࣦ࣪ : new int[this.ㅤ࣮࣭ࣺ.size()];
        int var52 = 0;

        while (var52 < this.ㅤࣱࣾࣧ.length) {
            this.ㅤࣱࣾࣧ[var52] = var52++;
        }

        IntArrays.mergeSort(this.ㅤࣱࣾࣧ, (var1x, var2x) -> Float.compare(((ㅤ࣯ࣤࣸ)this.ㅤ࣮࣭ࣺ.get(var2x)).ㅤࣲ࣮ࣤ, ((ㅤ࣯ࣤࣸ)this.ㅤ࣮࣭ࣺ.get(var1x)).ㅤࣲ࣮ࣤ));
        ObjectList var53 = var2.ㅤࣹࣦ࣪();
        this.ㅤ࣭ࣩࣶ = new ㅤ࣬ࣤࣳ.ㅤࣩࣸࣻ[var53.size()];

        for (int var57 = 0; var57 < this.ㅤ࣭ࣩࣶ.length; var57++) {
            this.ㅤ࣭ࣩࣶ[var57] = new ㅤ࣬ࣤࣳ.ㅤࣩࣸࣻ(this, (QuestImage)var53.get(var57));
        }

        this.ㅤࣰࣥࣳ = new boolean[this.ㅤ࣭ࣩࣶ.length];
    }

    private void ㅤࣦࣵࣥ(ObjectList<Quest> var1, IntArrayList[] var2, IntArrayList[] var3) {
        int var4 = this.ㅤ࣮࣭ࣺ.size();
        int var5 = var1.isEmpty() ? -1 : this.ㅤ࣮࣭ࣺ((Quest)var1.get(0));

        for (int var6 = 0; var6 < var4; var6++) {
            var2[var6] = new IntArrayList();
            var3[var6] = new IntArrayList();
        }

        for (int var10 = 0; var10 < var4; var10++) {
            if (((ㅤ࣯ࣤࣸ)this.ㅤ࣮࣭ࣺ.get(var10)).ㅤࣰࣶࣷ == null && !((ㅤ࣯ࣤࣸ)this.ㅤ࣮࣭ࣺ.get(var10)).ㅤ࣫ࣼࣴ.ㅤࣼࣨࣽ()) {
                ObjectList var7 = ((ㅤ࣯ࣤࣸ)this.ㅤ࣮࣭ࣺ.get(var10)).ㅤ࣫ࣼࣴ.ㅤࣶࣾࣷ();

                for (int var8 = 0; var8 < var7.size(); var8++) {
                    Object var9;
                    if ((var9 = (Quest)var7.get(var8)) instanceof Quest) {
                        if ((var9 = var9).chapter() == this.ㅤࣦࣵࣥ) {
                            int var12;
                            if ((var12 = this.ㅤ࣮࣭ࣺ(var9)) >= 0) {
                                var2[var10].add(var12);
                                var3[var12].add(var10);
                            }
                        } else if (var5 >= 0 && var9 == var1.get(0)) {
                            var2[var10].add(var5);
                        }
                    }
                }
            }
        }
    }

    private static int[] ㅤࣦࣵࣥ(int[] var0, int var1) {
        int[] var3;
        Arrays.fill(var3 = new int[var1], -1);

        for (int var2 = 0; var2 < var0.length; var2++) {
            if (var0[var2] >= 0) {
                var3[var0[var2]] = var2;
            }
        }

        return var3;
    }

    private int[] ㅤࣦࣵࣥ(int[] var1, int[] var2, boolean @Nullable [] var3, IntArrayList[] var4, IntArrayList[] var5) {
        int var6;
        int[] var7;
        Arrays.fill(var7 = new int[var6 = this.ㅤ࣮࣭ࣺ.size()], -2);
        int[] var8 = new int[var6];
        int[] var9 = new int[var6];

        for (int var10 = 0; var10 < var6; var10++) {
            var9[var10] = var10;
            int[] var10000;
            int var10001;
            int var10002;
            if (var2[var10] >= 0) {
                var10000 = var8;
                var10001 = var10;
                var10002 = var2[var10];
            } else if (((ㅤ࣯ࣤࣸ)this.ㅤ࣮࣭ࣺ.get(var10)).ㅤࣰࣶࣷ == null && (var3 == null || var3[var10])) {
                int var11 = this.ㅤࣦࣵࣥ(var10, var5, var2, var3, var7);
                var10000 = var8;
                var10001 = var10;
                var10002 = var11 < 2147483647 ? var11 : -2147483648;
            } else {
                var10000 = var8;
                var10001 = var10;
                var10002 = -1;
            }

            var10000[var10001] = var10002;
        }

        for (int var17 = 0; var17 < var6; var17++) {
            if (var8[var17] == -2147483648) {
                IntArrayList var19 = var4[var17];

                for (int var13 = 0; var13 < var19.size(); var13++) {
                    if (var8[var19.getInt(var13)] == -2147483648) {
                        var9[ㅤࣺ࣬ࣾ(var9, var17)] = ㅤࣺ࣬ࣾ(var9, var19.getInt(var13));
                    }
                }
            }
        }

        int[] var18;
        Arrays.fill(var18 = new int[var6], 1);

        for (int var20 = 0; var20 < var6; var20++) {
            if (var8[var20] == -2147483648) {
                IntArrayList var14 = var4[var20];

                for (int var15 = 0; var15 < var14.size(); var15++) {
                    int var16 = var14.getInt(var15);
                    if (var8[var16] != -2147483648 && var8[var16] >= 0) {
                        int var12 = ㅤࣺ࣬ࣾ(var9, var20);
                        var18[var12] = Math.max(var18[var12], var2[var16] >= 0 ? var2[var16] + 1 : var8[var16]);
                    }
                }
            }
        }

        for (int var21 = 0; var21 < var6; var21++) {
            if (var8[var21] == -2147483648) {
                var8[var21] = Math.min(var18[ㅤࣺ࣬ࣾ(var9, var21)], var1.length - 1);
            }
        }

        return var8;
    }

    private static int ㅤࣺ࣬ࣾ(int[] var0, int var1) {
        while (var0[var1] != var1) {
            var1 = var0[var1] = var0[var0[var1]];
        }

        return var1;
    }

    private int ㅤࣦࣵࣥ(int var1, IntArrayList[] var2, int[] var3, boolean @Nullable [] var4, int[] var5) {
        if (var5[var1] != -2) {
            return var5[var1];
        }

        var5[var1] = 2147483647;
        int var6 = 2147483647;
        IntArrayList var7 = var2[var1];

        for (int var8 = 0; var8 < var7.size(); var8++) {
            int var9 = var7.getInt(var8);
            if (var3[var9] >= 0) {
                var6 = Math.min(var6, var3[var9]);
            } else if (var4 == null || var4[var9]) {
                var6 = Math.min(var6, this.ㅤࣦࣵࣥ(var9, var2, var3, var4, var5));
            }
        }

        return var5[var1] = var6;
    }

    private int ㅤ࣮࣭ࣺ(Quest var1) {
        IntArrayList var4;
        if ((var4 = (IntArrayList)this.ㅤ࣮ࣽࣨ.get(var1)) == null) {
            return -1;
        }

        for (int var2 = 0; var2 < var4.size(); var2++) {
            ㅤ࣯ࣤࣸ var3;
            if ((var3 = (ㅤ࣯ࣤࣸ)this.ㅤ࣮࣭ࣺ.get(var4.getInt(var2))).ㅤࣰࣶࣷ == null || var3.ㅤࣰࣶࣷ.target().chapter() != this.ㅤࣦࣵࣥ) {
                return var3.ㅤࣹ࣪ࣵ;
            }
        }

        return -1;
    }

    private void ㅤࣦࣵࣥ(Quest var1, @Nullable QuestLink var2, @Nullable ㅤ࣭ࣶࣩ var3) {
        double[] var9;
        double var4 = (var9 = var3 == null ? null : var3.ㅤࣦࣵࣥ(var1, var2)) != null ? var9[0] : (var2 != null ? var2.ㅤ࣮࣭ࣺ() : var1.ㅤࣹ࣪ࣵ());
        double var6 = var9 != null ? var9[1] : (var2 != null ? var2.ㅤࣦࣨࣻ() : var1.ㅤ࣫ࣼࣴ());
        ㅤ࣯ࣤࣸ var8 = new ㅤ࣯ࣤࣸ(this, this.ㅤ࣮࣭ࣺ.size(), var1, var2, var4, var6);
        this.ㅤ࣮࣭ࣺ.add(var8);
        IntArrayList var10;
        if ((var10 = (IntArrayList)this.ㅤ࣮ࣽࣨ.get(var1)) == null) {
            var10 = new IntArrayList(1);
            this.ㅤ࣮ࣽࣨ.put(var1, var10);
        }

        var10.add(var8.ㅤࣹ࣪ࣵ);
    }

    ㅤࣰࣲ࣫ ㅤࣦࣵࣥ() {
        return this.ㅤࣩࣴࣻ;
    }

    ㅤࣣࣴ࣬ ㅤࣺ࣬ࣾ() {
        return this.ㅤࣲࣦࣵ;
    }

    @Nullable
    ㅤ࣯ࣤࣸ ㅤࣦࣵࣥ(Quest var1) {
        IntArrayList var4;
        if ((var4 = (IntArrayList)this.ㅤ࣮ࣽࣨ.get(var1)) == null) {
            return null;
        }

        for (int var2 = 0; var2 < var4.size(); var2++) {
            ㅤ࣯ࣤࣸ var3;
            if ((var3 = (ㅤ࣯ࣤࣸ)this.ㅤ࣮࣭ࣺ.get(var4.getInt(var2))).ㅤࣶࣾࣷ) {
                return var3;
            }
        }

        return var4.isEmpty() ? null : (ㅤ࣯ࣤࣸ)this.ㅤ࣮࣭ࣺ.get(var4.getInt(0));
    }

    boolean ㅤࣺ࣬ࣾ(Quest var1) {
        return this.ㅤ࣮ࣽࣨ.containsKey(var1);
    }

    @Nullable
    ㅤ࣯ࣤࣸ ㅤ࣮࣭ࣺ() {
        Quest var1;
        ㅤ࣯ࣤࣸ var3;
        if ((var1 = this.ㅤࣦࣵࣥ.ㅤ࣫ࣼࣴ()) != null && (var3 = this.ㅤࣦࣵࣥ(var1)) != null && var3.ㅤࣶࣾࣷ) {
            return var3;
        }

        for (int var4 = 0; var4 < this.ㅤ࣮࣭ࣺ.size(); var4++) {
            ㅤ࣯ࣤࣸ var2;
            if ((var2 = (ㅤ࣯ࣤࣸ)this.ㅤ࣮࣭ࣺ.get(var4)).ㅤࣶࣾࣷ && (var2.ㅤ࣬ࣻࣤ == 2 || var2.ㅤ࣬ࣻࣤ == 1)) {
                return var2;
            }
        }

        return null;
    }

    boolean ㅤࣦࣵࣥ(boolean var1) {
        ㅤࣱࣤࣸ var2 = this.ㅤࣩࣴࣻ.ㅤࣦࣵࣥ();
        long var3;
        long var5 = (var3 = this.ㅤࣩࣴࣻ.ㅤࣥࣼࣷ()) / 1000L;
        if (!var1 && var2 == this.ㅤࣳࣥࣸ && var2.ㅤࣲࣦࣻ() == this.ㅤࣺ࣪ࣼ && var5 == this.ㅤࣶࣹࣳ) {
            return false;
        }

        this.ㅤࣳࣥࣸ = var2;
        this.ㅤࣺ࣪ࣼ = var2.ㅤࣲࣦࣻ();
        this.ㅤࣶࣹࣳ = var5;
        UUID var12 = this.ㅤࣩࣴࣻ.ㅤࣺ࣬ࣾ();
        ㅤࣲ࣭ࣵ var13 = var2.ㅤࣦࣵࣥ(var12);
        boolean var6 = false;

        for (int var7 = 0; var7 < this.ㅤ࣮࣭ࣺ.size(); var7++) {
            this.ㅤ࣫ࣼࣴ[var7] = ㅤࣱࣱ࣬.ㅤࣦࣨࣻ(var2, ((ㅤ࣯ࣤࣸ)this.ㅤ࣮࣭ࣺ.get(var7)).ㅤ࣫ࣼࣴ);
        }

        for (int var14 = 0; var14 < this.ㅤࣹ࣪ࣵ.length; var14++) {
            int[] var8;
            if ((var8 = this.ㅤࣹ࣪ࣵ[var14]) != null && this.ㅤ࣫ࣼࣴ[var14]) {
                boolean var9 = false;

                for (int var10 = 0; var10 < var8.length && !var9; var10++) {
                    var9 = this.ㅤ࣫ࣼࣴ[var8[var10]];
                }

                this.ㅤ࣫ࣼࣴ[var14] = var9;
            }
        }

        for (int var15 = 0; var15 < this.ㅤ࣮࣭ࣺ.size(); var15++) {
            ㅤ࣯ࣤࣸ var17;
            Quest var21 = (var17 = (ㅤ࣯ࣤࣸ)this.ㅤ࣮࣭ࣺ.get(var15)).ㅤ࣫ࣼࣴ;
            boolean var25;
            if ((var25 = this.ㅤ࣫ࣼࣴ[var15]) != var17.ㅤࣶࣾࣷ) {
                var6 = true;
            }

            var17.ㅤࣶࣾࣷ = var25;
            boolean var11 = ㅤࣱࣱ࣬.ㅤࣺ࣬ࣾ(var2, var21);
            var25 = var2.ㅤࣺ࣬ࣾ((QuestObject)var21);
            var17.ㅤ࣬ࣻࣤ = ㅤࣺࣸࣳ.ㅤࣦࣵࣥ(var2, var21, var3);
            if (ㅤࣱࣱ࣬.ㅤࣦࣵࣥ(var2, var12, var21)) {
                var17.ㅤࣶࣻࣧ = 1;
            } else if (var13.ㅤࣦࣵࣥ(var21)) {
                var17.ㅤࣶࣻࣧ = 2;
            } else if (var25) {
                var17.ㅤࣶࣻࣧ = 3;
            } else if (var21.ㅤࣰࣹࣳ() && !var11 && ㅤࣱࣱ࣬.ㅤࣱࣳࣥ(var2, var21)) {
                var17.ㅤࣶࣻࣧ = 4;
            } else {
                var17.ㅤࣶࣻࣧ = 0;
            }

            var17.ㅤࣳࣥࣸ = ㅤࣱࣱ࣬.ㅤ࣮࣭ࣺ(var2, var21, var3);
        }

        int var16 = 0;
        int[] var18 = this.ㅤࣱࣾࣧ;
        int var22 = this.ㅤࣱࣾࣧ.length;

        for (int var27 = 0; var27 < var22; var27++) {
            int var29 = var18[var27];
            if (((ㅤ࣯ࣤࣸ)this.ㅤ࣮࣭ࣺ.get(var29)).ㅤࣶࣾࣷ) {
                this.ㅤࣲࣦࣻ[var16++] = var29;
            }
        }

        this.ㅤ࣭ࣤࣳ = var16;
        if (var6) {
            this.ㅤ࣬ࣾࣨ = true;
        }

        for (int var19 = 0; var19 < this.ㅤࣦࣨࣻ.length; var19++) {
            Quest var23 = ((ㅤ࣯ࣤࣸ)this.ㅤ࣮࣭ࣺ.get(this.ㅤࣦࣨࣻ[var19])).ㅤ࣫ࣼࣴ;
            this.ㅤࣹࣳࣷ[var19] = var2.ㅤࣺ࣬ࣾ((QuestObject)var23);
            this.ㅤࣲ࣯ࣣ[var19] = !ㅤࣱࣱ࣬.ㅤࣺ࣬ࣾ(var2, var23, var3) || var23.ㅤࣰࣹࣳ() && !ㅤࣱࣱ࣬.ㅤࣺ࣬ࣾ(var2, var23);
        }

        boolean var20 = false;

        for (int var24 = 0; var24 < this.ㅤ࣭ࣩࣶ.length; var24++) {
            boolean var28;
            if ((var28 = ㅤࣱࣱ࣬.ㅤࣦࣵࣥ(var2, this.ㅤ࣭ࣩࣶ[var24].ㅤࣺ࣬ࣾ)) != this.ㅤࣰࣥࣳ[var24]) {
                var20 = true;
            }

            this.ㅤࣰࣥࣳ[var24] = var28;
        }

        if (var6 || this.ㅤࣲ࣮ࣤ == null && var16 > 0) {
            this.ㅤࣲ࣮ࣤ = this.ㅤࣥࣼࣷ();
        }

        if (var20 || this.ㅤࣶࣵࣤ == null && this.ㅤ࣭ࣩࣶ.length > 0) {
            this.ㅤࣶࣵࣤ = this.ㅤࣹࣳࣷ();
        }

        return var6 || var20;
    }

    @Nullable
    private CanvasRect ㅤࣥࣼࣷ() {
        CanvasRect var1 = null;

        for (int var2 = 0; var2 < this.ㅤ࣭ࣤࣳ; var2++) {
            var1 = CanvasRect.union(var1, ((ㅤ࣯ࣤࣸ)this.ㅤ࣮࣭ࣺ.get(this.ㅤࣲࣦࣻ[var2])).ㅤࣲࣦࣵ);
        }

        return var1;
    }

    @Nullable
    private CanvasRect ㅤࣹࣳࣷ() {
        CanvasRect var1 = null;

        for (int var2 = 0; var2 < this.ㅤ࣭ࣩࣶ.length; var2++) {
            if (this.ㅤࣰࣥࣳ[var2]) {
                var1 = CanvasRect.union(var1, this.ㅤ࣭ࣩࣶ[var2].ㅤࣦࣵࣥ());
            }
        }

        return var1;
    }

    @Nullable
    CanvasRect ㅤࣦࣨࣻ() {
        return this.ㅤࣲ࣮ࣤ;
    }

    @Nullable
    CanvasRect ㅤ࣯ࣴ࣪() {
        return this.ㅤࣶࣵࣤ;
    }

    @Nullable
    CanvasRect ㅤࣱࣳࣥ() {
        return CanvasRect.union(this.ㅤࣲ࣮ࣤ, this.ㅤࣶࣵࣤ);
    }

    void ㅤࣦࣵࣥ(ScreenPen var1) {
        boolean var4 = this.ㅤࣲࣦࣵ.ㅤࣦࣵࣥ(var1);
        ㅤࣴࣻࣵ.ㅤࣦࣵࣥ(this.ㅤࣲࣦࣵ.ㅤ࣭ࣤࣳ);
        QuestBookStyle var2 = QuestBookStyle.ㅤࣦࣵࣥ();
        if (this.ㅤ࣬ࣾࣨ || this.ㅤࣩ࣭ࣨ != var2) {
            this.ㅤࣦࣵࣥ(var2);
            var4 = true;
        }

        if (var4) {
            int var5 = 0;

            for (int var6 = 0; var6 < this.ㅤ࣮࣭ࣺ.size(); var6++) {
                ㅤ࣯ࣤࣸ var3;
                (var3 = (ㅤ࣯ࣤࣸ)this.ㅤ࣮࣭ࣺ.get(var6)).ㅤࣦࣵࣥ(this.ㅤࣲࣦࣵ);
                var5 = Math.max(var5, var3.ㅤ࣮ࣩࣳ);
            }

            this.ㅤࣶࣾࣷ = var5;
        }
    }

    void ㅤࣦࣵࣥ(ㅤࣣࣴ࣬ var1) {
        float var9 = (float)((this.ㅤࣶࣾࣷ + 2) / var1.ㅤ࣭ࣤࣳ);
        if (this.ㅤ࣬ࣻࣤ == null || !(var9 <= this.ㅤࣶࣻࣧ)) {
            this.ㅤࣶࣻࣧ = var9 * 1.5F;
            int var10;
            int[][] var2 = new int[var10 = this.ㅤ࣮࣭ࣺ.size()][];
            IntArrayList var3 = new IntArrayList();

            for (int var4 = 0; var4 < var10; var4++) {
                ㅤ࣯ࣤࣸ var5 = (ㅤ࣯ࣤࣸ)this.ㅤ࣮࣭ࣺ.get(var4);
                var3.clear();

                for (int var6 = 0; var6 < var10; var6++) {
                    if (var6 != var4) {
                        ㅤ࣯ࣤࣸ var7 = (ㅤ࣯ࣤࣸ)this.ㅤ࣮࣭ࣺ.get(var6);
                        float var8 = var5.ㅤࣲ࣮ࣤ + var7.ㅤࣲ࣮ࣤ + this.ㅤࣶࣻࣧ;
                        if (Math.abs(var7.ㅤࣩ࣭ࣨ - var5.ㅤࣩ࣭ࣨ) < var8 && Math.abs(var7.ㅤ࣬ࣾࣨ - var5.ㅤ࣬ࣾࣨ) < var8) {
                            var3.add(var6);
                        }
                    }
                }

                var2[var4] = var3.isEmpty() ? ㅤࣹࣦ࣪ : var3.toIntArray();
            }

            this.ㅤ࣬ࣻࣤ = var2;
        }
    }

    int[] ㅤࣦࣵࣥ(int var1) {
        return this.ㅤ࣬ࣻࣤ == null ? ㅤࣹࣦ࣪ : this.ㅤ࣬ࣻࣤ[var1];
    }

    private void ㅤࣦࣵࣥ(QuestBookStyle var1) {
        this.ㅤ࣬ࣾࣨ = false;
        this.ㅤࣩ࣭ࣨ = var1;
        double var2 = 2.0 * Math.max(var1.ㅤ࣮ࣦࣸ(), (double)var1.ㅤ࣯ࣳࣵ() / var1.ㅤࣩ࣫ࣳ());
        double var4 = ㅤ࣯ࣤࣸ.ㅤࣩࣴࣻ + var2 * (var1.ㅤࣩࣧࣨ() + var1.ㅤࣣࣥࣷ() / 2.0);

        for (int var6 = 0; var6 < this.ㅤ࣭ࣤࣳ; var6++) {
            ㅤ࣯ࣤࣸ var7 = (ㅤ࣯ࣤࣸ)this.ㅤ࣮࣭ࣺ.get(this.ㅤࣲࣦࣻ[var6]);
            int var8 = 0;

            for (int var9 = 0; var9 < this.ㅤ࣭ࣤࣳ; var9++) {
                ㅤ࣯ࣤࣸ var10;
                if ((var10 = (ㅤ࣯ࣤࣸ)this.ㅤ࣮࣭ࣺ.get(this.ㅤࣲࣦࣻ[var9])) != var7) {
                    double var11 = var7.ㅤࣲ࣮ࣤ * var4 + var10.ㅤࣲ࣮ࣤ * ㅤ࣯ࣤࣸ.ㅤࣩࣴࣻ;
                    double var13 = var10.ㅤࣩ࣭ࣨ - var7.ㅤࣩ࣭ࣨ;
                    double var15 = var10.ㅤ࣬ࣾࣨ - var7.ㅤ࣬ࣾࣨ;
                    if (var13 * var13 + var15 * var15 < var11 * var11) {
                        this.ㅤࣰࣶࣷ[var8++] = this.ㅤࣲࣦࣻ[var9];
                    }
                }
            }

            var7.ㅤࣦࣵࣥ(this.ㅤ࣮࣭ࣺ, this.ㅤࣰࣶࣷ, var8, var2 * var7.ㅤࣲ࣮ࣤ, var1);
        }
    }
}
