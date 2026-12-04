package com.gtolib;

import appeng.hooks.IUnique;
import com.gregtechceu.gtceu.uipro.data.UIBudget;
import com.gto.fastcollection.fastutil.O2OOpenCacheHashMap;
import com.gtolib.api.quest.QuestBook;
import com.gtolib.api.quest.task.ItemTask;
import com.gtolib.api.quest.task.Task;
import com.gtolib.quest.QuestMilestones;
import com.gtolib.quest.QuestServer;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.ints.IntArrayList;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import it.unimi.dsi.fastutil.objects.ObjectList;
import it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.objects.Reference2ObjectMap.Entry;
import java.util.Arrays;
import java.util.UUID;
import net.minecraft.core.Holder;
import net.minecraft.core.NonNullList;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerListener;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.Nullable;

public final class ㅤ࣫ࣻࣥ {
    private static final int[] ㅤࣦࣵࣥ = new int[0];
    private static final int ㅤࣺ࣬ࣾ = 36;
    private static final ObjectArrayList<ㅤ࣫ࣻࣥ.ㅤࣩࣸࣻ> ㅤ࣮࣭ࣺ = new ObjectArrayList();
    private static final O2OOpenCacheHashMap<UUID, ㅤ࣫ࣻࣥ.ㅤࣩࣸࣻ> ㅤࣦࣨࣻ = new O2OOpenCacheHashMap();
    private static final ObjectArrayList<ㅤ࣫ࣻࣥ.ㅤࣩࣸࣻ> ㅤ࣯ࣴ࣪ = new ObjectArrayList();
    private static Int2ObjectOpenHashMap<int[]> ㅤࣱࣳࣥ = new Int2ObjectOpenHashMap();
    private static boolean ㅤࣥࣼࣷ;
    private static boolean ㅤࣹࣳࣷ;
    private static int[] ㅤࣲ࣯ࣣ = ㅤࣦࣵࣥ;
    private static int[][] ㅤࣲࣦࣻ = new int[0][];
    private static int[] ㅤ࣭ࣤࣳ = ㅤࣦࣵࣥ;
    private static int[] ㅤࣰࣥࣳ = ㅤࣦࣵࣥ;
    private static int[] ㅤ࣭ࣩࣶ = ㅤࣦࣵࣥ;
    private static int ㅤࣹࣦ࣪;
    static long ㅤࣲࣶࣥ;

    private ㅤ࣫ࣻࣥ() {
    }

    public static void ㅤࣦࣵࣥ() {
        if (!ㅤࣹࣳࣷ) {
            ㅤ࣯ࣴ࣪();
        }

        if (!ㅤࣥࣼࣷ) {
            ㅤࣦࣨࣻ();
        }
    }

    public static void ㅤࣺ࣬ࣾ() {
        ㅤ࣮࣭ࣺ.clear();
        ㅤࣦࣨࣻ.clear();
        ㅤ࣯ࣴ࣪.clear();
        ㅤࣱࣳࣥ = new Int2ObjectOpenHashMap();
        ㅤࣥࣼࣷ = false;
    }

    public static void ㅤ࣮࣭ࣺ() {
        ㅤ࣯ࣴ࣪();
        ㅤࣦࣨࣻ();
        ㅤ࣯ࣴ࣪.clear();

        for (int var0 = 0; var0 < ㅤ࣮࣭ࣺ.size(); var0++) {
            ㅤ࣫ࣻࣥ.ㅤࣩࣸࣻ var1;
            ㅤ࣫ࣻࣥ.ㅤࣩࣸࣻ var10000 = var1 = (ㅤ࣫ࣻࣥ.ㅤࣩࣸࣻ)ㅤ࣮࣭ࣺ.get(var0);
            var10000.ㅤ࣮࣭ࣺ = QuestServer.ㅤࣺ࣬ࣾ(var10000.ㅤࣺ࣬ࣾ);
            var1.ㅤࣦࣨࣻ = -1L;
            ㅤࣦࣵࣥ(var1, ㅤࣲࣶࣥ);
        }
    }

    private static void ㅤ࣯ࣴ࣪() {
        ObjectList var0 = QuestBook.ㅤࣹࣳࣷ();
        Int2ObjectOpenHashMap var1 = new Int2ObjectOpenHashMap();
        IntArrayList var2 = new IntArrayList();
        IntArrayList var3 = new IntArrayList();

        for (int var4 = 0; var4 < var0.size(); var4++) {
            Task var5;
            int var6;
            if ((var6 = (var5 = (Task)var0.get(var4)).ㅤ࣭ࣩࣶ()) > 0) {
                IntArrayList var7;
                if ((var7 = (IntArrayList)var1.get(var6)) == null) {
                    var7 = new IntArrayList();
                    var1.put(var6, var7);
                }

                var7.add(var4);
            }

            if (var5 instanceof ㅤࣱ࣯ࣻ) {
                var2.add(var4);
            }

            if (var5 instanceof ㅤࣰࣶ࣫) {
                var3.add(var4);
            }
        }

        int[] var8;
        Arrays.sort(var8 = var1.keySet().toIntArray());
        int[][] var9 = new int[var8.length][];

        for (int var10 = 0; var10 < var8.length; var10++) {
            var9[var10] = ((IntArrayList)var1.get(var8[var10])).toIntArray();
        }

        ㅤࣲ࣯ࣣ = var8;
        ㅤࣲࣦࣻ = var9;
        ㅤ࣭ࣤࣳ = var2.toIntArray();
        ㅤࣰࣥࣳ = var3.toIntArray();
        ㅤ࣭ࣩࣶ = new int[var0.size()];
        ㅤࣹࣳࣷ = true;
    }

    public static void ㅤࣦࣨࣻ() {
        ObjectList var0 = QuestBook.ㅤࣹࣳࣷ();
        Reference2ObjectOpenHashMap var1 = new Reference2ObjectOpenHashMap();

        for (int var2 = 0; var2 < var0.size(); var2++) {
            ItemTask var3;
            Object var4;
            if ((var4 = var0.get(var2)) instanceof ItemTask && !(var3 = (ItemTask)var4).ㅤࣹࣦ࣪()) {
                if (var3.ㅤࣰࣶࣷ()) {
                    TagKey var10;
                    if ((var10 = var3.ㅤࣱࣾࣧ()) != null) {
                        for (Holder var11 : BuiltInRegistries.ITEM.getTagOrEmpty(var10)) {
                            ㅤࣦࣵࣥ(var1, (Item)var11.value(), var2);
                        }
                    }
                } else {
                    ObjectList var9 = var3.ㅤ࣫ࣼࣴ();

                    for (int var6 = 0; var6 < var9.size(); var6++) {
                        ㅤࣦࣵࣥ(var1, (Item)var9.get(var6), var2);
                    }
                }
            }
        }

        Int2ObjectOpenHashMap var5 = new Int2ObjectOpenHashMap(var1.size());
        ObjectIterator var8 = var1.reference2ObjectEntrySet().fastIterator();

        while (var8.hasNext()) {
            Entry var12 = (Entry)var8.next();
            var5.put(IUnique.getUid((Item)var12.getKey()), ((IntArrayList)var12.getValue()).toIntArray());
        }

        ㅤࣱࣳࣥ = var5;
        ㅤࣥࣼࣷ = true;
    }

    private static void ㅤࣦࣵࣥ(Reference2ObjectOpenHashMap<Item, IntArrayList> var0, Item var1, int var2) {
        IntArrayList var3;
        if ((var3 = (IntArrayList)var0.get(var1)) == null) {
            var3 = new IntArrayList(2);
            var0.put(var1, var3);
        }

        if (var3.isEmpty() || var3.getInt(var3.size() - 1) != var2) {
            var3.add(var2);
        }
    }

    @Nullable
    public static ㅤࣱࣤࣸ ㅤࣦࣵࣥ(ServerPlayer var0) {
        ㅤ࣫ࣻࣥ.ㅤࣩࣸࣻ var1;
        return (var1 = (ㅤ࣫ࣻࣥ.ㅤࣩࣸࣻ)ㅤࣦࣨࣻ.get(var0.getUUID())) == null ? null : var1.ㅤ࣮࣭ࣺ;
    }

    @Nullable
    public static ㅤ࣫ࣻࣥ.ㅤࣩࣸࣻ ㅤࣺ࣬ࣾ(ServerPlayer var0) {
        return (ㅤ࣫ࣻࣥ.ㅤࣩࣸࣻ)ㅤࣦࣨࣻ.get(var0.getUUID());
    }

    public static void ㅤࣦࣵࣥ(ServerPlayer var0, UUID var1, ㅤࣱࣤࣸ var2) {
        ㅤ࣫ࣻࣥ.ㅤࣩࣸࣻ var3;
        if ((var3 = (ㅤ࣫ࣻࣥ.ㅤࣩࣸࣻ)ㅤࣦࣨࣻ.get(var0.getUUID())) == null) {
            var3 = new ㅤ࣫ࣻࣥ.ㅤࣩࣸࣻ(var0, var1, var2);
            ㅤࣦࣨࣻ.put(var0.getUUID(), var3);
            ㅤ࣮࣭ࣺ.add(var3);
        } else {
            var3.ㅤࣦࣵࣥ = var0;
            var3.ㅤࣺ࣬ࣾ = var1;
            var3.ㅤ࣮࣭ࣺ = var2;
        }

        var0.inventoryMenu.addSlotListener(var3);
    }

    public static void ㅤ࣮࣭ࣺ(ServerPlayer var0) {
        ㅤ࣫ࣻࣥ.ㅤࣩࣸࣻ var1;
        if ((var1 = (ㅤ࣫ࣻࣥ.ㅤࣩࣸࣻ)ㅤࣦࣨࣻ.get(var0.getUUID())) != null) {
            var1.ㅤࣦࣵࣥ = var0;
            var0.inventoryMenu.addSlotListener(var1);
        }
    }

    public static void ㅤࣦࣨࣻ(ServerPlayer var0) {
        ㅤ࣫ࣻࣥ.ㅤࣩࣸࣻ var1;
        if ((var1 = (ㅤ࣫ࣻࣥ.ㅤࣩࣸࣻ)ㅤࣦࣨࣻ.remove(var0.getUUID())) != null) {
            var1.ㅤ࣯ࣴ࣪ = false;
            var1.ㅤࣦࣨࣻ = -1L;
            ㅤ࣮࣭ࣺ.remove(var1);
        }
    }

    public static void ㅤࣦࣵࣥ(UUID var0, UUID var1, ㅤࣱࣤࣸ var2) {
        ㅤ࣫ࣻࣥ.ㅤࣩࣸࣻ var3;
        if ((var3 = (ㅤ࣫ࣻࣥ.ㅤࣩࣸࣻ)ㅤࣦࣨࣻ.get(var0)) != null) {
            var3.ㅤࣺ࣬ࣾ = var1;
            var3.ㅤ࣮࣭ࣺ = var2;
        }
    }

    public static void ㅤࣦࣵࣥ(ServerPlayer var0, AbstractContainerMenu var1) {
        ㅤ࣫ࣻࣥ.ㅤࣩࣸࣻ var2;
        if ((var2 = (ㅤ࣫ࣻࣥ.ㅤࣩࣸࣻ)ㅤࣦࣨࣻ.get(var0.getUUID())) != null && var1 != var0.inventoryMenu) {
            var1.addSlotListener(var2);
        }
    }

    static void ㅤࣦࣵࣥ(ㅤ࣫ࣻࣥ.ㅤࣩࣸࣻ var0, long var1) {
        if (var0.ㅤ࣯ࣴ࣪) {
            if (var0.ㅤࣦࣨࣻ < 0L) {
                var0.ㅤࣦࣨࣻ = var1;
                ㅤ࣯ࣴ࣪.add(var0);
            } else {
                if (var1 < var0.ㅤࣦࣨࣻ) {
                    var0.ㅤࣦࣨࣻ = var1;
                }
            }
        }
    }

    static void ㅤࣦࣵࣥ(ㅤࣱࣤࣸ var0) {
        for (int var1 = 0; var1 < ㅤ࣮࣭ࣺ.size(); var1++) {
            ㅤ࣫ࣻࣥ.ㅤࣩࣸࣻ var2;
            if ((var2 = (ㅤ࣫ࣻࣥ.ㅤࣩࣸࣻ)ㅤ࣮࣭ࣺ.get(var1)).ㅤ࣮࣭ࣺ == var0) {
                ㅤࣦࣵࣥ(var2, ㅤࣲࣶࣥ);
            }
        }
    }

    public static void ㅤࣦࣵࣥ(long var0) {
        ㅤࣲࣶࣥ = var0;
        int[] var2 = ㅤࣲ࣯ࣣ;

        for (int var3 = 0; var3 < ㅤ࣮࣭ࣺ.size(); var3++) {
            ㅤ࣫ࣻࣥ.ㅤࣩࣸࣻ var4;
            ㅤࣱࣤࣸ var5;
            if (!(var5 = (var4 = (ㅤ࣫ࣻࣥ.ㅤࣩࣸࣻ)ㅤ࣮࣭ࣺ.get(var3)).ㅤ࣮࣭ࣺ).ㅤࣺ࣬ࣾ()) {
                ㅤࣦࣩࣻ.ㅤࣩࣸࣻ var6 = null;

                for (int var7 = 0; var7 < var2.length; var7++) {
                    if (var0 % var2[var7] == 0L) {
                        int[] var8 = ㅤࣲࣦࣻ[var7];

                        for (int var9 = 0; var9 < var8.length; var9++) {
                            Task var10 = (Task)QuestBook.ㅤࣹࣳࣷ().get(var8[var9]);
                            if (!var5.ㅤࣺ࣬ࣾ(var10)) {
                                if (var6 == null) {
                                    var6 = ㅤࣦࣩࣻ.ㅤࣦࣵࣥ(var4.ㅤࣦࣵࣥ, var5, (byte)1);
                                }

                                var10.ㅤࣺ࣬ࣾ(var6);
                            }
                        }
                    }
                }

                if (var6 != null) {
                    ㅤࣦࣩࣻ.ㅤࣦࣵࣥ(var6);
                }
            }
        }

        int var11 = 0;

        while (var11 < ㅤ࣯ࣴ࣪.size()) {
            ㅤ࣫ࣻࣥ.ㅤࣩࣸࣻ var12;
            if ((var12 = (ㅤ࣫ࣻࣥ.ㅤࣩࣸࣻ)ㅤ࣯ࣴ࣪.get(var11)).ㅤ࣯ࣴ࣪ && var12.ㅤࣦࣨࣻ > var0) {
                var11++;
            } else {
                int var13 = ㅤ࣯ࣴ࣪.size() - 1;
                ㅤ࣯ࣴ࣪.set(var11, (ㅤ࣫ࣻࣥ.ㅤࣩࣸࣻ)ㅤ࣯ࣴ࣪.get(var13));
                ㅤ࣯ࣴ࣪.remove(var13);
                if (var12.ㅤ࣯ࣴ࣪) {
                    var12.ㅤࣦࣨࣻ = -1L;
                    ㅤࣦࣵࣥ(var12);
                }
            }
        }
    }

    private static void ㅤࣦࣵࣥ(ㅤ࣫ࣻࣥ.ㅤࣩࣸࣻ var0) {
        ㅤࣱࣤࣸ var1 = var0.ㅤ࣮࣭ࣺ;
        if (!var0.ㅤ࣮࣭ࣺ.ㅤࣺ࣬ࣾ()) {
            QuestMilestones.ㅤࣦࣵࣥ(var0.ㅤࣦࣵࣥ, var0.ㅤࣺ࣬ࣾ, var0.ㅤࣦࣵࣥ.getInventory().items);
            Int2ObjectOpenHashMap var2 = ㅤࣱࣳࣥ;
            if (!ㅤࣱࣳࣥ.isEmpty()) {
                if (++ㅤࣹࣦ࣪ == 0) {
                    Arrays.fill(ㅤ࣭ࣩࣶ, 0);
                    ㅤࣹࣦ࣪ = 1;
                }

                int var3 = ㅤࣹࣦ࣪;
                ObjectList var4 = QuestBook.ㅤࣹࣳࣷ();
                NonNullList var5 = var0.ㅤࣦࣵࣥ.getInventory().items;
                ㅤࣦࣩࣻ.ㅤࣩࣸࣻ var6 = null;

                for (int var7 = 0; var7 < var5.size(); var7++) {
                    ItemStack var8;
                    int[] var11;
                    if (!(var8 = (ItemStack)var5.get(var7)).isEmpty() && (var11 = (int[])var2.get(IUnique.getUid(var8.getItem()))) != null) {
                        for (int var9 = 0; var9 < var11.length; var9++) {
                            int var10 = var11[var9];
                            if (ㅤ࣭ࣩࣶ[var10] != var3) {
                                ㅤ࣭ࣩࣶ[var10] = var3;
                                Task var12 = (Task)var4.get(var10);
                                if (!var1.ㅤࣺ࣬ࣾ(var12)) {
                                    if (var6 == null) {
                                        var6 = ㅤࣦࣩࣻ.ㅤࣦࣵࣥ(var0.ㅤࣦࣵࣥ, var1, (byte)1);
                                    }

                                    var12.ㅤࣺ࣬ࣾ(var6);
                                }
                            }
                        }
                    }
                }

                if (var6 != null) {
                    ㅤࣦࣩࣻ.ㅤࣦࣵࣥ(var6);
                }
            }
        }
    }

    public static void ㅤ࣯ࣴ࣪(ServerPlayer var0) {
        ㅤ࣫ࣻࣥ.ㅤࣩࣸࣻ var1;
        if ((var1 = (ㅤ࣫ࣻࣥ.ㅤࣩࣸࣻ)ㅤࣦࣨࣻ.get(var0.getUUID())) != null && !var1.ㅤ࣮࣭ࣺ.ㅤࣺ࣬ࣾ()) {
            ㅤࣦࣵࣥ(var1, ㅤࣰࣥࣳ);
        }
    }

    public static void ㅤࣦࣵࣥ(ServerPlayer var0, Entity var1) {
        ㅤ࣫ࣻࣥ.ㅤࣩࣸࣻ var2;
        if ((var2 = (ㅤ࣫ࣻࣥ.ㅤࣩࣸࣻ)ㅤࣦࣨࣻ.get(var0.getUUID())) != null && !var2.ㅤ࣮࣭ࣺ.ㅤࣺ࣬ࣾ() && ㅤ࣭ࣤࣳ.length != 0) {
            ㅤࣱࣤࣸ var7 = var2.ㅤ࣮࣭ࣺ;
            ObjectList var3 = QuestBook.ㅤࣹࣳࣷ();
            ㅤࣦࣩࣻ.ㅤࣩࣸࣻ var4 = null;

            for (int var5 = 0; var5 < ㅤ࣭ࣤࣳ.length; var5++) {
                ㅤࣱ࣯ࣻ var6;
                if ((var6 = (ㅤࣱ࣯ࣻ)var3.get(ㅤ࣭ࣤࣳ[var5])).ㅤ࣭ࣤࣳ() == var1.getType() && !var7.ㅤࣺ࣬ࣾ(var6)) {
                    if (var4 == null) {
                        var4 = ㅤࣦࣩࣻ.ㅤࣦࣵࣥ(var0, var7, (byte)1);
                    }

                    var6.ㅤࣦࣵࣥ(var4, var1);
                }
            }

            if (var4 != null) {
                ㅤࣦࣩࣻ.ㅤࣦࣵࣥ(var4);
            }
        }
    }

    private static void ㅤࣦࣵࣥ(ㅤ࣫ࣻࣥ.ㅤࣩࣸࣻ var0, int[] var1) {
        ㅤࣱࣤࣸ var2 = var0.ㅤ࣮࣭ࣺ;
        ObjectList var3 = QuestBook.ㅤࣹࣳࣷ();
        ㅤࣦࣩࣻ.ㅤࣩࣸࣻ var4 = null;

        for (int var5 = 0; var5 < var1.length; var5++) {
            Task var6 = (Task)var3.get(var1[var5]);
            if (!var2.ㅤࣺ࣬ࣾ(var6)) {
                if (var4 == null) {
                    var4 = ㅤࣦࣩࣻ.ㅤࣦࣵࣥ(var0.ㅤࣦࣵࣥ, var2, (byte)1);
                }

                var6.ㅤࣺ࣬ࣾ(var4);
            }
        }

        if (var4 != null) {
            ㅤࣦࣩࣻ.ㅤࣦࣵࣥ(var4);
        }
    }

    static final class ㅤࣩࣸࣻ implements ContainerListener {
        public ServerPlayer ㅤࣦࣵࣥ;
        UUID ㅤࣺ࣬ࣾ;
        public ㅤࣱࣤࣸ ㅤ࣮࣭ࣺ;
        long ㅤࣦࣨࣻ = -1L;
        boolean ㅤ࣯ࣴ࣪ = true;
        public final UIBudget ㅤࣱࣳࣥ = new UIBudget();

        ㅤࣩࣸࣻ(ServerPlayer var1, UUID var2, ㅤࣱࣤࣸ var3) {
            this.ㅤࣦࣵࣥ = var1;
            this.ㅤࣺ࣬ࣾ = var2;
            this.ㅤ࣮࣭ࣺ = var3;
        }

        public void slotChanged(AbstractContainerMenu var1, int var2, ItemStack var3) {
            if (!var3.isEmpty() && var2 >= 0 && var2 < var1.slots.size()) {
                Slot var4;
                if ((var4 = (Slot)var1.slots.get(var2)).container == this.ㅤࣦࣵࣥ.getInventory() && var4.getContainerSlot() < 36) {
                    ㅤ࣫ࣻࣥ.ㅤࣦࣵࣥ(this, ㅤ࣫ࣻࣥ.ㅤࣲࣶࣥ + QuestBook.ㅤࣦࣨࣻ().ㅤࣥࣼࣷ());
                }
            }
        }

        public void dataChanged(AbstractContainerMenu var1, int var2, int var3) {
        }
    }
}
