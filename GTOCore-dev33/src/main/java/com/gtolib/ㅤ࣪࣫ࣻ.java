package com.gtolib;

import appeng.api.config.Actionable;
import appeng.api.config.FuzzyMode;
import appeng.api.identity.IdentityKey;
import appeng.api.networking.IGrid;
import appeng.api.networking.IManagedGridNode;
import appeng.api.networking.IStackWatcher;
import appeng.api.networking.security.IActionSource;
import appeng.api.networking.storage.IStorageService;
import appeng.api.stacks.AEFluidKey;
import appeng.api.stacks.AEItemKey;
import appeng.api.stacks.AEKey;
import appeng.api.stacks.AEKeyLongMap;
import appeng.api.stacks.AEKeyObjectMap;
import appeng.api.stacks.AEKeySet;
import appeng.api.stacks.KeyCounter;
import appeng.api.storage.MEStorage;
import appeng.hooks.IUnique;
import com.gtolib.api.quest.QuestBook;
import com.gtolib.api.quest.task.ItemTask;
import com.gtolib.api.quest.task.Task;
import com.gtolib.quest.QuestLedger;
import com.gtolib.quest.QuestServer;
import it.unimi.dsi.fastutil.ints.Int2LongOpenHashMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.ints.IntArrayList;
import it.unimi.dsi.fastutil.ints.IntIterator;
import it.unimi.dsi.fastutil.ints.IntOpenHashSet;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap.Entry;
import it.unimi.dsi.fastutil.longs.LongArrayList;
import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import it.unimi.dsi.fastutil.objects.ObjectList;
import it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;
import lombok.Generated;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.FluidUtil;
import org.jetbrains.annotations.Nullable;

public final class ㅤ࣪࣫ࣻ {
    public static final int ㅤࣦࣵࣥ = 1200;
    public static final int ㅤࣺ࣬ࣾ = 100;
    static final int ㅤ࣮࣭ࣺ = 20;
    private static final byte ㅤࣦࣨࣻ = 0;
    private static final byte ㅤ࣯ࣴ࣪ = 1;
    private static final byte ㅤࣱࣳࣥ = 2;
    private static final ObjectArrayList<ㅤ࣪࣫ࣻ.ㅤ࣯ࣩࣥ> ㅤࣥࣼࣷ = new ObjectArrayList();
    private static final ReferenceOpenHashSet<ㅤ࣪࣫ࣻ.ㅤ࣯ࣩࣥ> ㅤࣹࣳࣷ = new ReferenceOpenHashSet();
    private static final Reference2ObjectOpenHashMap<IGrid, ㅤ࣪࣫ࣻ.ㅤࣩࣸࣻ> ㅤࣲ࣯ࣣ = new Reference2ObjectOpenHashMap();
    private static final Object2ObjectOpenHashMap<UUID, ObjectArrayList<ㅤ࣪࣫ࣻ.ㅤࣩࣸࣻ>> ㅤࣲࣦࣻ = new Object2ObjectOpenHashMap();
    private static final IntArrayList ㅤ࣭ࣤࣳ = new IntArrayList();
    private static final AEKey[] ㅤࣰࣥࣳ = new AEKey[0];
    private static final int[] ㅤ࣭ࣩࣶ = new int[0];
    @Nullable
    static ㅤ࣪࣫ࣻ.ㅤ࣮ࣤ࣪[] ㅤࣹࣦ࣪;
    static Int2ObjectOpenHashMap<int[]> ㅤࣲࣶࣥ = new Int2ObjectOpenHashMap();
    static AEKeyObjectMap<AEKey, int[]> ㅤࣩࣴࣻ = new AEKeyObjectMap();
    static Int2ObjectOpenHashMap<int[]> ㅤ࣮ࣽࣨ = new Int2ObjectOpenHashMap();
    private static int[] ㅤࣹ࣪ࣵ = ㅤ࣭ࣩࣶ;
    private static int[] ㅤ࣫ࣼࣴ = new int[0];
    private static int ㅤࣱࣾࣧ;
    static long ㅤࣰࣶࣷ;

    private ㅤ࣪࣫ࣻ() {
    }

    static boolean ㅤࣦࣵࣥ(AEKey var0) {
        if (ㅤࣩࣴࣻ.containsKey(var0)) {
            return true;
        } else if (var0 instanceof AEItemKey var1) {
            int var2 = var1.uid;
            return ㅤࣲࣶࣥ.containsKey(var2) || ㅤ࣮ࣽࣨ.containsKey(var2);
        } else {
            return false;
        }
    }

    public static void ㅤࣦࣵࣥ(long var0) {
        ㅤࣰࣶࣷ = var0;
        if (QuestBook.isReady()) {
            if (!ㅤࣥࣼࣷ.isEmpty()) {
                for (int var2 = 0; var2 < ㅤࣥࣼࣷ.size(); var2++) {
                    ㅤ࣪࣫ࣻ.ㅤ࣯ࣩࣥ var3;
                    (var3 = (ㅤ࣪࣫ࣻ.ㅤ࣯ࣩࣥ)ㅤࣥࣼࣷ.get(var2)).ㅤࣹࣳࣷ = false;
                    ㅤࣺ࣬ࣾ(var3);
                }

                ㅤࣥࣼࣷ.clear();
            }

            if (!ㅤࣲ࣯ࣣ.isEmpty()) {
                ㅤ࣪࣫ࣻ.ㅤࣩࣸࣻ[] var6;
                int var7 = (var6 = (ㅤ࣪࣫ࣻ.ㅤࣩࣸࣻ[])ㅤࣲ࣯ࣣ.values().toArray(new ㅤ࣪࣫ࣻ.ㅤࣩࣸࣻ[0])).length;

                for (int var4 = 0; var4 < var7; var4++) {
                    ㅤ࣪࣫ࣻ.ㅤࣩࣸࣻ var5 = var6[var4];
                    if (var0 >= var5.ㅤ࣭ࣩࣶ) {
                        ㅤࣦࣵࣥ(var5);
                    } else if (var5.ㅤࣰࣥࣳ >= 0L && var0 >= var5.ㅤࣰࣥࣳ) {
                        ㅤࣺ࣬ࣾ(var5);
                    }

                    if (var5.ㅤࣩࣴࣻ) {
                        ㅤ࣮࣭ࣺ(var5);
                    }

                    if (var5.ㅤ࣮ࣽࣨ) {
                        ㅤࣦࣨࣻ(var5);
                    }
                }
            }
        }
    }

    public static void ㅤࣦࣵࣥ() {
        ㅤࣥࣼࣷ.clear();
        ㅤࣹࣳࣷ.clear();
        ㅤࣲ࣯ࣣ.clear();
        ㅤࣲࣦࣻ.clear();
        ㅤࣹࣦ࣪ = null;
        ㅤࣲࣶࣥ = new Int2ObjectOpenHashMap();
        ㅤࣩࣴࣻ = new AEKeyObjectMap();
        ㅤ࣮ࣽࣨ = new Int2ObjectOpenHashMap();
        ㅤࣹ࣪ࣵ = ㅤ࣭ࣩࣶ;
        ㅤ࣫ࣼࣴ = new int[0];
    }

    public static void ㅤࣺ࣬ࣾ() {
        ㅤ࣪࣫ࣻ.ㅤ࣯ࣩࣥ[] var0;
        ㅤ࣪࣫ࣻ.ㅤ࣯ࣩࣥ[] var1;
        int var2 = (var1 = var0 = (ㅤ࣪࣫ࣻ.ㅤ࣯ࣩࣥ[])ㅤࣹࣳࣷ.toArray(new ㅤ࣪࣫ࣻ.ㅤ࣯ࣩࣥ[0])).length;

        for (int var3 = 0; var3 < var2; var3++) {
            ㅤ࣪࣫ࣻ.ㅤ࣯ࣩࣥ var4;
            ㅤ࣮࣭ࣺ(var4 = var1[var3]);
        }

        ㅤࣹࣦ࣪ = null;
        var1 = var0;
        var2 = var0.length;

        for (int var7 = 0; var7 < var2; var7++) {
            ㅤ࣪࣫ࣻ.ㅤ࣯ࣩࣥ var8;
            ㅤࣦࣵࣥ(var8 = var1[var7]);
        }
    }

    public static void ㅤ࣮࣭ࣺ() {
        if (ㅤࣹࣦ࣪ != null) {
            ㅤࣹࣦ࣪ = null;
            ObjectIterator var0 = ㅤࣲ࣯ࣣ.values().iterator();

            while (var0.hasNext()) {
                ㅤ࣪࣫ࣻ.ㅤࣩࣸࣻ var1;
                (var1 = (ㅤ࣪࣫ࣻ.ㅤࣩࣸࣻ)var0.next()).ㅤࣲࣦࣻ = false;
                var1.ㅤࣰࣥࣳ = -1L;
                var1.ㅤࣹࣳࣷ.clear();
                var1.ㅤࣲ࣯ࣣ.clear();
                ObjectIterator var2 = var1.ㅤ࣮࣭ࣺ.values().iterator();

                while (var2.hasNext()) {
                    ((ㅤ࣪࣫ࣻ.ㅤࣩࣻࣤ)var2.next()).ㅤ࣮࣭ࣺ.clear();
                }

                var1.ㅤ࣭ࣩࣶ = ㅤࣰࣶࣷ;
            }
        }
    }

    static void ㅤࣦࣵࣥ(ㅤࣱࣤࣸ var0, Task var1) {
        ObjectArrayList var2;
        if ((var2 = (ObjectArrayList)ㅤࣲࣦࣻ.get(var0.ㅤࣦࣵࣥ())) != null) {
            int var6 = var1.ㅤࣲࣵࣴ();

            for (int var3 = 0; var3 < var2.size(); var3++) {
                ㅤ࣪࣫ࣻ.ㅤࣩࣸࣻ var4;
                ㅤ࣪࣫ࣻ.ㅤࣩࣻࣤ var5;
                if ((var5 = (ㅤ࣪࣫ࣻ.ㅤࣩࣻࣤ)(var4 = (ㅤ࣪࣫ࣻ.ㅤࣩࣸࣻ)var2.get(var3)).ㅤ࣮࣭ࣺ.get(var0.ㅤࣦࣵࣥ())) != null) {
                    if (var5.ㅤ࣮࣭ࣺ.remove(var6)) {
                        var4.ㅤࣱࣾࣧ++;
                    }

                    if (!var5.ㅤ࣮࣭ࣺ.isEmpty()) {
                        var4.ㅤࣩࣴࣻ = true;
                    }
                }
            }
        }
    }

    static void ㅤࣦࣵࣥ(ㅤࣱࣤࣸ var0) {
        ObjectArrayList var3;
        if ((var3 = (ObjectArrayList)ㅤࣲࣦࣻ.get(var0.ㅤࣦࣵࣥ())) != null) {
            for (int var1 = 0; var1 < var3.size(); var1++) {
                ㅤ࣪࣫ࣻ.ㅤࣩࣸࣻ var2;
                (var2 = (ㅤ࣪࣫ࣻ.ㅤࣩࣸࣻ)var3.get(var1)).ㅤ࣭ࣩࣶ = ㅤࣰࣶࣷ;
                var2.ㅤࣩࣴࣻ = true;
            }
        }
    }

    public static void ㅤࣦࣵࣥ(UUID var0) {
        ObjectIterator var1 = ㅤࣹࣳࣷ.iterator();

        while (var1.hasNext()) {
            ㅤ࣪࣫ࣻ.ㅤ࣯ࣩࣥ var2 = (ㅤ࣪࣫ࣻ.ㅤ࣯ࣩࣥ)var1.next();
            if (var0.equals(var2.ㅤࣦࣵࣥ.getOwnerUUID())) {
                ㅤࣦࣵࣥ(var2);
            }
        }
    }

    static void ㅤࣦࣵࣥ(ㅤ࣪࣫ࣻ.ㅤ࣯ࣩࣥ var0) {
        if (!var0.ㅤࣹࣳࣷ) {
            var0.ㅤࣹࣳࣷ = true;
            ㅤࣥࣼࣷ.add(var0);
        }
    }

    private static void ㅤࣺ࣬ࣾ(ㅤ࣪࣫ࣻ.ㅤ࣯ࣩࣥ var0) {
        ㅤ࣪࣫ࣻ.ㅤࣩࣶࣤ var1 = var0.ㅤࣦࣵࣥ;
        if (!var0.ㅤࣲ࣯ࣣ && !var1.ㅤࣦࣵࣥ()) {
            ㅤࣹࣳࣷ.add(var0);
            UUID var2;
            UUID var3 = (var2 = var1.getOwnerUUID()) == null ? null : ㅤࣲ࣯ࣣ.ㅤࣦࣵࣥ(var2);
            ㅤࣦࣵࣥ(var0, var2, var3);
            IManagedGridNode var5 = var1.getMainNode();
            IGrid var4 = null;
            ㅤ࣪࣫ࣻ.ㅤࣺࣾࣴ var7;
            if (var2 == null) {
                var7 = ㅤ࣪࣫ࣻ.ㅤࣺࣾࣴ.NO_OWNER;
            } else if (var5.getNode() == null || var5.getGrid() == null) {
                var7 = ㅤ࣪࣫ࣻ.ㅤࣺࣾࣴ.NO_GRID;
            } else if (!var5.isPowered()) {
                var7 = ㅤ࣪࣫ࣻ.ㅤࣺࣾࣴ.UNPOWERED;
            } else if (!var5.isActive()) {
                var7 = ㅤ࣪࣫ࣻ.ㅤࣺࣾࣴ.NO_CHANNEL;
            } else {
                var7 = ㅤ࣪࣫ࣻ.ㅤࣺࣾࣴ.CONNECTED;
                var4 = var5.getGrid();
            }

            ㅤ࣪࣫ࣻ.ㅤࣩࣸࣻ var6 = var0.ㅤࣦࣨࣻ;
            if (var0.ㅤࣦࣨࣻ != null && (var6.ㅤࣦࣵࣥ != var4 || !Objects.equals(var3, var0.ㅤ࣯ࣴ࣪) || var0.ㅤ࣮࣭ࣺ == null)) {
                ㅤ࣮࣭ࣺ(var0);
                var6 = null;
            }

            var0.ㅤ࣯ࣴ࣪ = var3;
            if (var4 != null && var3 != null && var0.ㅤ࣮࣭ࣺ != null) {
                if (var6 == null) {
                    ㅤࣦࣵࣥ(var0, var4, var3);
                } else if (var6.ㅤ࣭ࣤࣳ == var0) {
                    ㅤࣦࣵࣥ(var6, var0);
                }
            }

            if (var0.ㅤࣦࣨࣻ != null) {
                ㅤࣦࣵࣥ(var0.ㅤࣦࣨࣻ, var3);
            }

            var0.ㅤࣦࣵࣥ(var7);
        } else {
            ㅤ࣮࣭ࣺ(var0);
            ㅤࣹࣳࣷ.remove(var0);
        }
    }

    private static void ㅤࣦࣵࣥ(ㅤ࣪࣫ࣻ.ㅤࣩࣸࣻ var0, @Nullable UUID var1) {
        ㅤ࣪࣫ࣻ.ㅤࣩࣻࣤ var2;
        if ((var2 = var1 == null ? null : (ㅤ࣪࣫ࣻ.ㅤࣩࣻࣤ)var0.ㅤ࣮࣭ࣺ.get(var1)) != null) {
            ㅤ࣪࣫ࣻ.ㅤ࣯ࣩࣥ var3 = null;
            ㅤ࣪࣫ࣻ.ㅤ࣯ࣩࣥ var4 = null;

            for (int var5 = 0; var5 < var0.ㅤࣺ࣬ࣾ.size(); var5++) {
                ㅤ࣪࣫ࣻ.ㅤ࣯ࣩࣥ var6 = (ㅤ࣪࣫ࣻ.ㅤ࣯ࣩࣥ)var0.ㅤࣺ࣬ࣾ.get(var5);
                if (var1.equals(var6.ㅤ࣯ࣴ࣪)) {
                    if (var3 == null && var6.ㅤࣦࣵࣥ.ㅤࣺ࣬ࣾ()) {
                        var3 = var6;
                    }

                    if (var4 == null && var6.ㅤࣦࣵࣥ.ㅤ࣮࣭ࣺ()) {
                        var4 = var6;
                    }
                }
            }

            if (var3 != var2.ㅤ࣯ࣴ࣪ || var4 != var2.ㅤࣱࣳࣥ) {
                if (var3 == null != (var2.ㅤ࣯ࣴ࣪ == null) || var4 == null != (var2.ㅤࣱࣳࣥ == null)) {
                    var0.ㅤ࣮ࣽࣨ = true;
                }

                var2.ㅤ࣯ࣴ࣪ = var3;
                var2.ㅤࣱࣳࣥ = var4;
                var0.ㅤࣱࣾࣧ++;
            }
        }
    }

    @Nullable
    private static ㅤ࣪࣫ࣻ.ㅤ࣯ࣩࣥ ㅤࣦࣵࣥ(ㅤ࣪࣫ࣻ.ㅤࣩࣻࣤ var0, ㅤ࣪࣫ࣻ.ㅤ࣮ࣤ࣪ var1) {
        return var1.repeatable ? var0.ㅤࣱࣳࣥ : var0.ㅤ࣯ࣴ࣪;
    }

    private static void ㅤࣦࣵࣥ(ㅤ࣪࣫ࣻ.ㅤ࣯ࣩࣥ var0, @Nullable UUID var1, @Nullable UUID var2) {
        if (var1 != null && var2 != null) {
            Component var3 = ㅤࣲ࣯ࣣ.ㅤࣦࣵࣥ(var2, var1);
            boolean var4;
            if ((var4 = ㅤࣲ࣯ࣣ.ㅤࣦࣨࣻ(var2)) != var0.ㅤࣥࣼࣷ || !var3.equals(var0.ㅤࣱࣳࣥ)) {
                var0.ㅤࣱࣳࣥ = var3;
                var0.ㅤࣥࣼࣷ = var4;
                var0.ㅤࣹ࣪ࣵ();
            }
        }
    }

    private static void ㅤࣦࣵࣥ(ㅤ࣪࣫ࣻ.ㅤ࣯ࣩࣥ var0, IGrid var1, UUID var2) {
        ㅤ࣪࣫ࣻ.ㅤࣩࣸࣻ var3;
        if ((var3 = (ㅤ࣪࣫ࣻ.ㅤࣩࣸࣻ)ㅤࣲ࣯ࣣ.get(var1)) == null) {
            (var3 = new ㅤ࣪࣫ࣻ.ㅤࣩࣸࣻ(var1)).ㅤ࣭ࣩࣶ = ㅤࣰࣶࣷ;
            ㅤࣲ࣯ࣣ.put(var1, var3);
        }

        var3.ㅤࣺ࣬ࣾ.add(var0);
        var0.ㅤࣦࣨࣻ = var3;
        ㅤ࣪࣫ࣻ.ㅤࣩࣻࣤ var5;
        if ((var5 = (ㅤ࣪࣫ࣻ.ㅤࣩࣻࣤ)var3.ㅤ࣮࣭ࣺ.get(var2)) == null) {
            var5 = new ㅤ࣪࣫ࣻ.ㅤࣩࣻࣤ(var2, QuestServer.ㅤࣺ࣬ࣾ(var2));
            var3.ㅤ࣮࣭ࣺ.put(var2, var5);
            ObjectArrayList var4;
            if ((var4 = (ObjectArrayList)ㅤࣲࣦࣻ.get(var2)) == null) {
                var4 = new ObjectArrayList(1);
                ㅤࣲࣦࣻ.put(var2, var4);
            }

            var4.add(var3);
            var3.ㅤ࣭ࣩࣶ = ㅤࣰࣶࣷ;
        }

        var5.ㅤࣦࣨࣻ++;
        if (var3.ㅤ࣭ࣤࣳ == null) {
            ㅤࣦࣵࣥ(var3, var0);
        }

        var3.ㅤࣱࣾࣧ++;
        var0.ㅤࣹ࣪ࣵ();
    }

    private static void ㅤࣦࣵࣥ(ㅤ࣪࣫ࣻ.ㅤࣩࣸࣻ var0, ㅤ࣪࣫ࣻ.ㅤ࣯ࣩࣥ var1) {
        ㅤ࣪࣫ࣻ.ㅤ࣯ࣩࣥ var2 = var0.ㅤ࣭ࣤࣳ;
        if (var0.ㅤ࣭ࣤࣳ != null && var2 != var1 && var2.ㅤ࣮࣭ࣺ != null) {
            var2.ㅤ࣮࣭ࣺ.setWatchAll(false);
        }

        var0.ㅤ࣭ࣤࣳ = var1;
        if (var1.ㅤ࣮࣭ࣺ != null) {
            var1.ㅤ࣮࣭ࣺ.setWatchAll(true);
        }
    }

    private static void ㅤ࣮࣭ࣺ(ㅤ࣪࣫ࣻ.ㅤ࣯ࣩࣥ var0) {
        ㅤ࣪࣫ࣻ.ㅤࣩࣸࣻ var1 = var0.ㅤࣦࣨࣻ;
        if (var0.ㅤࣦࣨࣻ != null) {
            var0.ㅤࣦࣨࣻ = null;
            var1.ㅤࣺ࣬ࣾ.remove(var0);
            UUID var2 = var0.ㅤ࣯ࣴ࣪;
            ㅤ࣪࣫ࣻ.ㅤࣩࣻࣤ var3;
            if ((var3 = var0.ㅤ࣯ࣴ࣪ == null ? null : (ㅤ࣪࣫ࣻ.ㅤࣩࣻࣤ)var1.ㅤ࣮࣭ࣺ.get(var2)) != null && --var3.ㅤࣦࣨࣻ <= 0) {
                var1.ㅤ࣮࣭ࣺ.remove(var2);
                ObjectArrayList var5;
                if ((var5 = (ObjectArrayList)ㅤࣲࣦࣻ.get(var2)) != null) {
                    var5.remove(var1);
                    if (var5.isEmpty()) {
                        ㅤࣲࣦࣻ.remove(var2);
                    }
                }
            } else {
                ㅤࣦࣵࣥ(var1, var2);
            }

            if (var1.ㅤ࣭ࣤࣳ == var0) {
                if (var0.ㅤ࣮࣭ࣺ != null) {
                    var0.ㅤ࣮࣭ࣺ.setWatchAll(false);
                }

                var1.ㅤ࣭ࣤࣳ = null;

                for (int var6 = 0; var6 < var1.ㅤࣺ࣬ࣾ.size(); var6++) {
                    ㅤ࣪࣫ࣻ.ㅤ࣯ࣩࣥ var4;
                    if ((var4 = (ㅤ࣪࣫ࣻ.ㅤ࣯ࣩࣥ)var1.ㅤࣺ࣬ࣾ.get(var6)).ㅤ࣮࣭ࣺ != null) {
                        ㅤࣦࣵࣥ(var1, var4);
                        break;
                    }
                }
            }

            if (var1.ㅤࣺ࣬ࣾ.isEmpty()) {
                ㅤࣲ࣯ࣣ.remove(var1.ㅤࣦࣵࣥ);
                var1.ㅤࣲࣦࣻ = false;
            }

            var1.ㅤࣱࣾࣧ++;
            var0.ㅤࣹ࣪ࣵ();
        }
    }

    private static ㅤ࣪࣫ࣻ.ㅤ࣮ࣤ࣪[] ㅤࣦࣨࣻ() {
        ㅤ࣪࣫ࣻ.ㅤ࣮ࣤ࣪[] var0 = ㅤࣹࣦ࣪;
        if (ㅤࣹࣦ࣪ != null) {
            return var0;
        }

        ObjectList var1;
        var0 = new ㅤ࣪࣫ࣻ.ㅤ࣮ࣤ࣪[(var1 = QuestBook.ㅤࣹࣳࣷ()).size()];
        Int2ObjectOpenHashMap var2 = new Int2ObjectOpenHashMap();
        AEKeyObjectMap var3 = new AEKeyObjectMap();
        Int2ObjectOpenHashMap var4 = new Int2ObjectOpenHashMap();
        IntArrayList var5 = new IntArrayList();
        int var6 = 0;

        for (int var7 = 0; var7 < var1.size(); var7++) {
            Object var8;
            ㅤ࣪࣫ࣻ.ㅤ࣮ࣤ࣪ var16;
            if ((var8 = (ItemTask)var1.get(var7)) instanceof ItemTask && !(var8 = var8).ㅤ࣬ࣻࣤ().chapter().ㅤࣰࣶࣷ() && (var16 = ㅤࣦࣵࣥ(var8)) != null) {
                var0[var7] = var16;
                var6++;
                if (var16.consume) {
                    var5.add(var7);
                }

                Int2ObjectOpenHashMap var9;
                if ((var9 = var16.mode == 0 ? var2 : (var16.mode == 2 ? var4 : null)) != null) {
                    Item[] var10 = var16.items;
                    int var11 = var16.items.length;

                    for (int var12 = 0; var12 < var11; var12++) {
                        Item var13 = var10[var12];
                        ㅤࣦࣵࣥ(var9, IUnique.getUid(var13), var7);
                    }
                }

                AEKey[] var17 = var16.keys;
                int var19 = var16.keys.length;

                for (int var21 = 0; var21 < var19; var21++) {
                    AEKey var23 = var17[var21];
                    ㅤࣦࣵࣥ(var3, var23, var7);
                }

                AEFluidKey[] var18 = var16.fluids;
                var19 = var16.fluids.length;

                for (int var22 = 0; var22 < var19; var22++) {
                    AEFluidKey var24 = var18[var22];
                    ㅤࣦࣵࣥ(var3, var24, var7);
                }
            }
        }

        ㅤࣲࣶࣥ = ㅤࣦࣵࣥ(var2);
        ㅤࣩࣴࣻ = ㅤࣦࣵࣥ(var3);
        ㅤ࣮ࣽࣨ = ㅤࣦࣵࣥ(var4);
        ㅤࣹ࣪ࣵ = var5.toIntArray();
        ㅤ࣫ࣼࣴ = new int[var1.size()];
        ㅤࣱࣾࣧ = 0;
        ㅤࣹࣦ࣪ = var0;
        GTOCore.LOGGER
            .info(
                "[\u4efb\u52a1] AE \u68c0\u6d4b\u7d22\u5f15\uff1a{} \u4e2a\u7269\u54c1\u5b50\u4efb\u52a1\uff08\u5176\u4e2d\u6d88\u8017\u578b {} \u4e2a\uff09\uff0c{} \u79cd\u7269\u54c1\uff0c{} \u4e2a\u7cbe\u786e\u952e\uff0c{} \u79cd\u5f31 NBT \u7269\u54c1",
                new Object[]{var6, ㅤࣹ࣪ࣵ.length, ㅤࣲࣶࣥ.size(), ㅤࣩࣴࣻ.size(), ㅤ࣮ࣽࣨ.size()}
            );
        return var0;
    }

    private static Int2ObjectOpenHashMap<int[]> ㅤࣦࣵࣥ(Int2ObjectOpenHashMap<IntArrayList> var0) {
        Int2ObjectOpenHashMap var1 = new Int2ObjectOpenHashMap(var0.size());
        ObjectIterator var3 = var0.int2ObjectEntrySet().fastIterator();

        while (var3.hasNext()) {
            Entry var2 = (Entry)var3.next();
            var1.put(var2.getIntKey(), ((IntArrayList)var2.getValue()).toIntArray());
        }

        return var1;
    }

    private static <K extends AEKey> AEKeyObjectMap<K, int[]> ㅤࣦࣵࣥ(AEKeyObjectMap<K, IntArrayList> var0) {
        AEKeyObjectMap var1 = new AEKeyObjectMap(var0.size());
        ObjectIterator var3 = var0.reference2ObjectEntrySet().fastIterator();

        while (var3.hasNext()) {
            it.unimi.dsi.fastutil.objects.Reference2ObjectMap.Entry var2 = (it.unimi.dsi.fastutil.objects.Reference2ObjectMap.Entry)var3.next();
            var1.put((AEKey)var2.getKey(), ((IntArrayList)var2.getValue()).toIntArray());
        }

        return var1;
    }

    private static void ㅤࣦࣵࣥ(Int2ObjectOpenHashMap<IntArrayList> var0, int var1, int var2) {
        IntArrayList var3;
        if ((var3 = (IntArrayList)var0.computeIfAbsent(var1, var0x -> new IntArrayList(2))).isEmpty() || var3.getInt(var3.size() - 1) != var2) {
            var3.add(var2);
        }
    }

    private static <K> void ㅤࣦࣵࣥ(Map<K, IntArrayList> var0, K var1, int var2) {
        IntArrayList var3;
        if ((var3 = var0.computeIfAbsent(var1, var0x -> new IntArrayList(2))).isEmpty() || var3.getInt(var3.size() - 1) != var2) {
            var3.add(var2);
        }
    }

    @Nullable
    private static ㅤ࣪࣫ࣻ.ㅤ࣮ࣤ࣪ ㅤࣦࣵࣥ(ItemTask var0) {
        Object var1;
        int var10;
        if (var0.ㅤࣰࣶࣷ()) {
            TagKey var3;
            if ((var3 = var0.ㅤࣱࣾࣧ()) == null) {
                return null;
            }

            ObjectArrayList var4 = new ObjectArrayList();

            for (Holder var5 : BuiltInRegistries.ITEM.getTagOrEmpty(var3)) {
                var4.add((Item)var5.value());
            }

            var1 = var4;
            var10 = var4.size();
        } else {
            var1 = var0.ㅤ࣫ࣼࣴ();
            var10 = var0.ㅤ࣫ࣼࣴ().size();
        }

        if (var10 == 0) {
            return null;
        }

        int var12 = !var0.ㅤ࣬ࣾࣨ() ? 0 : (var0.ㅤࣲ࣮ࣤ() ? 2 : 1);
        ObjectArrayList var13 = new ObjectArrayList(var10);
        ObjectArrayList var11 = new ObjectArrayList(var12 == 1 ? var10 : 0);
        ObjectArrayList var14 = new ObjectArrayList(0);
        LongArrayList var6 = new LongArrayList(0);
        Iterator var9 = var1.iterator();

        while (var9.hasNext()) {
            Item var7;
            if ((var7 = (Item)var9.next()) != null && var7 != Items.AIR && !var13.contains(var7)) {
                var13.add(var7);
                if (var12 == 1) {
                    var11.add(AEItemKey.of(var7, var0.ㅤࣶࣵࣤ()));
                    if (var0.ㅤࣶࣵࣤ() != null) {
                        continue;
                    }
                }

                Optional var15;
                if ((var15 = FluidUtil.getFluidContained(new ItemStack(var7))).isPresent() && !((FluidStack)var15.get()).isEmpty()) {
                    FluidStack var16;
                    AEFluidKey var8 = AEFluidKey.of(var16 = (FluidStack)var15.get());
                    if (!var14.contains(var8)) {
                        var14.add(var8);
                        var6.add(var16.getAmount());
                    }
                }
            }
        }

        return var13.isEmpty()
            ? null
            : new ㅤ࣪࣫ࣻ.ㅤ࣮ࣤ࣪(
                var0,
                (byte)var12,
                var0.ㅤࣹࣦ࣪(),
                var0.ㅤࣹࣦ࣪() && var0.ㅤ࣬ࣻࣤ().ㅤࣶࣹࣳ(),
                (Item[])var13.toArray(new Item[0]),
                (AEKey[])var11.toArray(new AEKey[0]),
                (AEFluidKey[])var14.toArray(new AEFluidKey[0]),
                var6.toLongArray(),
                var0.count()
            );
    }

    private static int ㅤ࣯ࣴ࣪() {
        if (++ㅤࣱࣾࣧ == 0) {
            Arrays.fill(ㅤ࣫ࣼࣴ, 0);
            ㅤࣱࣾࣧ = 1;
        }

        return ㅤࣱࣾࣧ;
    }

    private static void ㅤࣦࣵࣥ(int[] var0, int var1) {
        if (var0 != null) {
            for (int var4 : var0) {
                if (ㅤ࣫ࣼࣴ[var4] != var1) {
                    ㅤ࣫ࣼࣴ[var4] = var1;
                    ㅤ࣭ࣤࣳ.add(var4);
                }
            }
        }
    }

    private static boolean ㅤࣦࣵࣥ(ㅤ࣪࣫ࣻ.ㅤࣩࣸࣻ var0, int[] var1, ㅤ࣪࣫ࣻ.ㅤ࣮ࣤ࣪[] var2) {
        ObjectIterator var9 = var0.ㅤ࣮࣭ࣺ.values().iterator();

        while (var9.hasNext()) {
            ㅤ࣪࣫ࣻ.ㅤࣩࣻࣤ var3;
            ㅤࣱࣤࣸ var4;
            if (!(var4 = (var3 = (ㅤ࣪࣫ࣻ.ㅤࣩࣻࣤ)var9.next()).ㅤࣺ࣬ࣾ).ㅤࣺ࣬ࣾ()) {
                int[] var5 = var1;
                int var6 = var1.length;

                for (int var7 = 0; var7 < var6; var7++) {
                    int var8 = var5[var7];
                    ㅤ࣪࣫ࣻ.ㅤ࣮ࣤ࣪ var10;
                    if ((var10 = var2[var8]) != null && (!var10.consume || ㅤࣦࣵࣥ(var3, var10) != null) && !var4.ㅤࣺ࣬ࣾ(var10.task)) {
                        return true;
                    }
                }
            }
        }

        return false;
    }

    private static void ㅤࣦࣵࣥ(ㅤ࣪࣫ࣻ.ㅤࣩࣸࣻ var0) {
        var0.ㅤ࣭ࣩࣶ = ㅤࣰࣶࣷ + 1200L;
        var0.ㅤࣰࣥࣳ = -1L;
        var0.ㅤࣹࣳࣷ.clear();
        var0.ㅤࣲ࣯ࣣ.clear();
        ㅤ࣪࣫ࣻ.ㅤ࣮ࣤ࣪[] var1 = ㅤࣦࣨࣻ();
        if (!var0.ㅤ࣮࣭ࣺ.isEmpty()) {
            KeyCounter var2 = var0.ㅤࣦࣵࣥ.getStorageService().getCachedInventory();
            var0.ㅤࣦࣨࣻ.clear();
            var0.ㅤ࣯ࣴ࣪.clear();
            var0.ㅤࣥࣼࣷ.clear();
            var0.ㅤࣱࣳࣥ.clear();
            Int2ObjectOpenHashMap var3 = ㅤࣲࣶࣥ;
            AEKeyObjectMap var4 = ㅤࣩࣴࣻ;
            Int2ObjectOpenHashMap var5 = ㅤ࣮ࣽࣨ;
            Iterator var18 = var2.iterator();

            while (var18.hasNext()) {
                it.unimi.dsi.fastutil.objects.Reference2LongMap.Entry var6;
                AEKey var7 = (AEKey)(var6 = (it.unimi.dsi.fastutil.objects.Reference2LongMap.Entry)var18.next()).getKey();
                long var9;
                if ((var9 = var6.getLongValue()) > 0L) {
                    if (ㅤࣦࣵࣥ(var7)) {
                        var0.ㅤࣱࣳࣥ.put(var7, var9);
                    }

                    if (var7 instanceof AEItemKey) {
                        AEItemKey var8;
                        int var11 = (var8 = (AEItemKey)var7).uid;
                        if (var3.containsKey(var11)) {
                            var0.ㅤࣦࣨࣻ.addTo(var11, var9);
                        }

                        int[] var12;
                        if ((var12 = (int[])var5.get(var11)) != null) {
                            ItemStack var13 = var8.toStack();
                            int[] var14 = var12;
                            int var15 = var12.length;

                            for (int var16 = 0; var16 < var15; var16++) {
                                int var17 = var14[var16];
                                if (var1[var17].task.ㅤࣦࣵࣥ(var13)) {
                                    var0.ㅤࣥࣼࣷ.addTo(var17, var9);
                                }
                            }
                        }
                    }

                    if (var4.containsKey(var7)) {
                        var0.ㅤ࣯ࣴ࣪.addTo(var7, var9);
                    }
                }
            }

            var0.ㅤࣲࣦࣻ = true;
            int var19 = ㅤ࣯ࣴ࣪();
            ㅤ࣭ࣤࣳ.clear();
            ObjectIterator var20 = var0.ㅤࣦࣨࣻ.int2LongEntrySet().fastIterator();

            while (var20.hasNext()) {
                it.unimi.dsi.fastutil.ints.Int2LongMap.Entry var25 = (it.unimi.dsi.fastutil.ints.Int2LongMap.Entry)var20.next();
                ㅤࣦࣵࣥ((int[])var3.get(var25.getIntKey()), var19);
                ㅤࣦࣵࣥ((int[])var5.get(var25.getIntKey()), var19);
            }

            var20 = var0.ㅤࣥࣼࣷ.int2LongEntrySet().fastIterator();

            while (var20.hasNext()) {
                int var26 = ((it.unimi.dsi.fastutil.ints.Int2LongMap.Entry)var20.next()).getIntKey();
                if (ㅤ࣫ࣼࣴ[var26] != var19) {
                    ㅤ࣫ࣼࣴ[var26] = var19;
                    ㅤ࣭ࣤࣳ.add(var26);
                }
            }

            var20 = var0.ㅤ࣯ࣴ࣪.reference2LongEntrySet().fastIterator();

            while (var20.hasNext()) {
                ㅤࣦࣵࣥ((int[])var4.get((IdentityKey)((it.unimi.dsi.fastutil.objects.Reference2LongMap.Entry)var20.next()).getKey()), var19);
            }

            var20 = var0.ㅤ࣮࣭ࣺ.values().iterator();

            while (var20.hasNext()) {
                IntIterator var29 = ((ㅤ࣪࣫ࣻ.ㅤࣩࣻࣤ)var20.next()).ㅤ࣮࣭ࣺ.iterator();

                while (var29.hasNext()) {
                    int var10 = var29.nextInt();
                    if (ㅤ࣫ࣼࣴ[var10] != var19) {
                        ㅤ࣫ࣼࣴ[var10] = var19;
                        ㅤ࣭ࣤࣳ.add(var10);
                    }
                }
            }

            int[] var24 = ㅤ࣭ࣤࣳ.toIntArray();
            int var27 = 0;
            ObjectIterator var30 = var3.int2ObjectEntrySet().fastIterator();

            while (var30.hasNext()) {
                if (ㅤࣦࣵࣥ(var0, (int[])((Entry)var30.next()).getValue(), var1)) {
                    var27++;
                }
            }

            var30 = var4.reference2ObjectEntrySet().fastIterator();

            while (var30.hasNext()) {
                if (ㅤࣦࣵࣥ(var0, (int[])((it.unimi.dsi.fastutil.objects.Reference2ObjectMap.Entry)var30.next()).getValue(), var1)) {
                    var27++;
                }
            }

            var0.ㅤ࣫ࣼࣴ = var27;

            for (int var32 = 0; var32 < var0.ㅤࣺ࣬ࣾ.size(); var32++) {
                ㅤ࣪࣫ࣻ.ㅤ࣯ࣩࣥ var34;
                ㅤ࣪࣫ࣻ.ㅤ࣯ࣩࣥ var10000 = var34 = (ㅤ࣪࣫ࣻ.ㅤ࣯ࣩࣥ)var0.ㅤࣺ࣬ࣾ.get(var32);
                ㅤࣦࣵࣥ(var10000, var10000.ㅤࣦࣵࣥ.getOwnerUUID(), var34.ㅤ࣯ࣴ࣪);
            }

            int var33 = 0;
            ㅤ࣪࣫ࣻ.ㅤࣩࣻࣤ[] var35;
            int var28 = (var35 = (ㅤ࣪࣫ࣻ.ㅤࣩࣻࣤ[])var0.ㅤ࣮࣭ࣺ.values().toArray(new ㅤ࣪࣫ࣻ.ㅤࣩࣻࣤ[0])).length;

            for (int var36 = 0; var36 < var28; var36++) {
                ㅤ࣪࣫ࣻ.ㅤࣩࣻࣤ var37;
                if (!(var37 = var35[var36]).ㅤࣺ࣬ࣾ.ㅤࣺ࣬ࣾ()) {
                    int[] var38 = var24;
                    int var39 = var24.length;

                    for (int var40 = 0; var40 < var39; var40++) {
                        int var41 = var38[var40];
                        ㅤ࣪࣫ࣻ.ㅤ࣮ࣤ࣪ var42;
                        if ((var42 = var1[var41]) != null && ㅤࣦࣵࣥ(var0, var37, var42)) {
                            var33++;
                        }
                    }
                }
            }

            var0.ㅤ࣮ࣽࣨ = false;
            var0.ㅤࣹࣦ࣪ = ㅤࣰࣶࣷ;
            var0.ㅤࣹ࣪ࣵ = var33;
            var0.ㅤࣰࣶࣷ = null;
            var0.ㅤࣱࣾࣧ++;
        }
    }

    private static void ㅤࣺ࣬ࣾ(ㅤ࣪࣫ࣻ.ㅤࣩࣸࣻ var0) {
        var0.ㅤࣰࣥࣳ = -1L;
        if (!var0.ㅤࣹࣳࣷ.isEmpty() || !var0.ㅤࣲ࣯ࣣ.isEmpty()) {
            ㅤ࣪࣫ࣻ.ㅤ࣮ࣤ࣪[] var1 = ㅤࣦࣨࣻ();
            int var2 = ㅤ࣯ࣴ࣪();
            ㅤ࣭ࣤࣳ.clear();
            IntIterator var3 = var0.ㅤࣹࣳࣷ.iterator();

            while (var3.hasNext()) {
                int var4 = var3.nextInt();
                ㅤࣦࣵࣥ((int[])ㅤࣲࣶࣥ.get(var4), var2);
                ㅤࣦࣵࣥ((int[])ㅤ࣮ࣽࣨ.get(var4), var2);
            }

            ObjectIterator var12 = var0.ㅤࣲ࣯ࣣ.iterator();

            while (var12.hasNext()) {
                AEKey var14 = (AEKey)var12.next();
                ㅤࣦࣵࣥ((int[])ㅤࣩࣴࣻ.get(var14), var2);
            }

            var0.ㅤࣹࣳࣷ.clear();
            var0.ㅤࣲ࣯ࣣ.clear();
            int[] var13 = ㅤ࣭ࣤࣳ.toIntArray();
            ㅤ࣪࣫ࣻ.ㅤࣩࣻࣤ[] var15;
            var2 = (var15 = (ㅤ࣪࣫ࣻ.ㅤࣩࣻࣤ[])var0.ㅤ࣮࣭ࣺ.values().toArray(new ㅤ࣪࣫ࣻ.ㅤࣩࣻࣤ[0])).length;

            for (int var5 = 0; var5 < var2; var5++) {
                ㅤ࣪࣫ࣻ.ㅤࣩࣻࣤ var6;
                if (!(var6 = var15[var5]).ㅤࣺ࣬ࣾ.ㅤࣺ࣬ࣾ()) {
                    int[] var7 = var13;
                    int var8 = var13.length;

                    for (int var9 = 0; var9 < var8; var9++) {
                        int var10 = var7[var9];
                        ㅤ࣪࣫ࣻ.ㅤ࣮ࣤ࣪ var16;
                        if ((var16 = var1[var10]) != null) {
                            ㅤࣦࣵࣥ(var0, var6, var16);
                        }
                    }
                }
            }
        }
    }

    private static void ㅤ࣮࣭ࣺ(ㅤ࣪࣫ࣻ.ㅤࣩࣸࣻ var0) {
        var0.ㅤࣩࣴࣻ = false;
        if (var0.ㅤࣲࣦࣻ) {
            ㅤ࣪࣫ࣻ.ㅤ࣮ࣤ࣪[] var1 = ㅤࣦࣨࣻ();
            ㅤ࣪࣫ࣻ.ㅤࣩࣻࣤ[] var2;
            int var3 = (var2 = (ㅤ࣪࣫ࣻ.ㅤࣩࣻࣤ[])var0.ㅤ࣮࣭ࣺ.values().toArray(new ㅤ࣪࣫ࣻ.ㅤࣩࣻࣤ[0])).length;

            for (int var4 = 0; var4 < var3; var4++) {
                ㅤ࣪࣫ࣻ.ㅤࣩࣻࣤ var5;
                if (!(var5 = var2[var4]).ㅤ࣮࣭ࣺ.isEmpty() && !var5.ㅤࣺ࣬ࣾ.ㅤࣺ࣬ࣾ()) {
                    long var6 = System.currentTimeMillis();
                    int[] var8;
                    int var9 = (var8 = var5.ㅤ࣮࣭ࣺ.toIntArray()).length;

                    for (int var10 = 0; var10 < var9; var10++) {
                        int var11 = var8[var10];
                        ㅤ࣪࣫ࣻ.ㅤ࣮ࣤ࣪ var12;
                        if ((var12 = var1[var11]) == null) {
                            var5.ㅤ࣮࣭ࣺ.remove(var11);
                        } else if (ㅤࣱࣱ࣬.ㅤࣦࣵࣥ(var5.ㅤࣺ࣬ࣾ, var12.task, var6)) {
                            ㅤࣦࣵࣥ(var0, var5, var12);
                        }
                    }
                }
            }
        }
    }

    private static void ㅤࣦࣨࣻ(ㅤ࣪࣫ࣻ.ㅤࣩࣸࣻ var0) {
        var0.ㅤ࣮ࣽࣨ = false;
        if (var0.ㅤࣲࣦࣻ && ㅤࣹ࣪ࣵ.length != 0) {
            ㅤ࣪࣫ࣻ.ㅤ࣮ࣤ࣪[] var1 = ㅤࣦࣨࣻ();
            ㅤ࣪࣫ࣻ.ㅤࣩࣻࣤ[] var2;
            int var3 = (var2 = (ㅤ࣪࣫ࣻ.ㅤࣩࣻࣤ[])var0.ㅤ࣮࣭ࣺ.values().toArray(new ㅤ࣪࣫ࣻ.ㅤࣩࣻࣤ[0])).length;

            for (int var4 = 0; var4 < var3; var4++) {
                ㅤ࣪࣫ࣻ.ㅤࣩࣻࣤ var5;
                if (!(var5 = var2[var4]).ㅤࣺ࣬ࣾ.ㅤࣺ࣬ࣾ()) {
                    int[] var6 = ㅤࣹ࣪ࣵ;
                    int var7 = ㅤࣹ࣪ࣵ.length;

                    for (int var8 = 0; var8 < var7; var8++) {
                        int var9 = var6[var8];
                        ㅤ࣪࣫ࣻ.ㅤ࣮ࣤ࣪ var10;
                        if ((var10 = var1[var9]) != null) {
                            ㅤࣦࣵࣥ(var0, var5, var10);
                        }
                    }
                }
            }
        }
    }

    private static boolean ㅤࣦࣵࣥ(ㅤ࣪࣫ࣻ.ㅤࣩࣸࣻ var0, ㅤ࣪࣫ࣻ.ㅤࣩࣻࣤ var1, ㅤ࣪࣫ࣻ.ㅤ࣮ࣤ࣪ var2) {
        ㅤࣱࣤࣸ var3 = var1.ㅤࣺ࣬ࣾ;
        ItemTask var4 = var2.task;
        int var5 = var2.task.ㅤࣲࣵࣴ();
        if (var3.ㅤࣺ࣬ࣾ(var4) || var2.consume && ㅤࣦࣵࣥ(var1, var2) == null) {
            if (var1.ㅤ࣮࣭ࣺ.remove(var5)) {
                var0.ㅤࣱࣾࣧ++;
            }

            return false;
        } else {
            long var6 = ㅤࣦࣵࣥ(var0, var2, var5);
            long var8 = var2.consume ? var2.count - var3.ㅤࣦࣵࣥ(var4) : var2.count;
            boolean var10 = ㅤࣱࣱ࣬.ㅤࣦࣵࣥ(var3, var4, System.currentTimeMillis());
            if (var6 >= var8) {
                if (!var10) {
                    if (var1.ㅤ࣮࣭ࣺ.add(var5)) {
                        var0.ㅤࣱࣾࣧ++;
                    }

                    return false;
                } else {
                    if (var1.ㅤ࣮࣭ࣺ.remove(var5)) {
                        var0.ㅤࣱࣾࣧ++;
                    }

                    if (var2.consume) {
                        ㅤࣦࣵࣥ(var0, var1, var2, var8);
                    } else {
                        ㅤࣦࣵࣥ(var0, var1, var4, var2.count);
                    }

                    return var3.ㅤࣺ࣬ࣾ(var4);
                }
            } else {
                if (var1.ㅤ࣮࣭ࣺ.remove(var5)) {
                    var0.ㅤࣱࣾࣧ++;
                }

                if (!var2.consume && var10 && var6 > var3.ㅤࣦࣵࣥ(var4)) {
                    ㅤࣦࣵࣥ(var0, var1, var4, var6);
                }

                return false;
            }
        }
    }

    private static void ㅤࣦࣵࣥ(ㅤ࣪࣫ࣻ.ㅤࣩࣸࣻ var0, ㅤ࣪࣫ࣻ.ㅤࣩࣻࣤ var1, ㅤ࣪࣫ࣻ.ㅤ࣮ࣤ࣪ var2, long var3) {
        IActionSource var5 = ㅤࣦࣵࣥ(var1, var2).ㅤࣺ࣬ࣾ;
        if (ㅤࣦࣵࣥ(var0, var5, var2, var3, Actionable.SIMULATE) >= var3) {
            long var6;
            if ((var6 = ㅤࣦࣵࣥ(var0, var5, var2, var3, Actionable.MODULATE)) > 0L) {
                ㅤࣦࣵࣥ(var0, var1, var2.task, ㅤࣦࣵࣥ(var1.ㅤࣺ࣬ࣾ.ㅤࣦࣵࣥ(var2.task), var6));
            }
        }
    }

    private static long ㅤࣦࣵࣥ(ㅤ࣪࣫ࣻ.ㅤࣩࣸࣻ var0, IActionSource var1, ㅤ࣪࣫ࣻ.ㅤ࣮ࣤ࣪ var2, long var3, Actionable var5) {
        IStorageService var6 = var0.ㅤࣦࣵࣥ.getStorageService();
        long var7 = 0L;
        if (var2.mode == 1) {
            AEKey[] var9 = var2.keys;
            int var10 = var2.keys.length;

            for (int var11 = 0; var11 < var10; var11++) {
                AEKey var12 = var9[var11];
                if ((var7 += ㅤࣦࣵࣥ(var0, var6, var1, var12, var3 - var7, 1L, var5)) >= var3) {
                    return var7;
                }
            }
        } else {
            KeyCounter var17 = var6.getCachedInventory();
            Item[] var19 = var2.items;
            int var20 = var2.items.length;

            for (int var21 = 0; var21 < var20; var21++) {
                Item var13 = var19[var21];
                if (var2.mode != 0 || var0.ㅤࣦࣨࣻ.get(IUnique.getUid(var13)) > 0L) {
                    AEKey[] var22;
                    int var14 = (var22 = var17.findFuzzyKey(AEItemKey.of(var13), FuzzyMode.IGNORE_ALL).toArray(ㅤࣰࣥࣳ)).length;

                    for (int var15 = 0; var15 < var14; var15++) {
                        AEKey var16 = var22[var15];
                        if ((var2.mode != 2 || var2.task.ㅤࣦࣵࣥ(((AEItemKey)var16).toStack()))
                            && (var7 += ㅤࣦࣵࣥ(var0, var6, var1, var16, var3 - var7, 1L, var5)) >= var3) {
                            return var7;
                        }
                    }
                }
            }
        }

        for (int var18 = 0; var18 < var2.fluids.length; var18++) {
            if ((var7 += ㅤࣦࣵࣥ(var0, var6, var1, var2.fluids[var18], var3 - var7, var2.perItem[var18], var5)) >= var3) {
                return var7;
            }
        }

        return var7;
    }

    private static long ㅤࣦࣵࣥ(ㅤ࣪࣫ࣻ.ㅤࣩࣸࣻ var0, IStorageService var1, IActionSource var2, AEKey var3, long var4, long var6, Actionable var8) {
        MEStorage var15 = var1.getInventory();
        long var9 = var4 > 9223372036854775807L / var6 ? 9223372036854775807L / var6 * var6 : var4 * var6;
        if (var8 == Actionable.SIMULATE || var6 > 1L) {
            long var11;
            if ((var11 = var15.extract(var3, var9, Actionable.SIMULATE, var2)) < var9) {
                var0.ㅤࣦࣵࣥ(var3, var11);
            }

            if (var8 == Actionable.SIMULATE) {
                return var11 / var6;
            }

            if ((var9 = var11 / var6 * var6) == 0L) {
                return 0L;
            }
        }

        long var13;
        long var16;
        if ((var13 = (var16 = var15.extract(var3, var9, Actionable.MODULATE, var2)) % var6) != 0L) {
            var16 -= var15.insert(var3, var13, Actionable.MODULATE, var2);
        }

        if (var16 > 0L) {
            var0.ㅤࣦࣵࣥ(var3, Math.max(0L, var0.ㅤࣱࣳࣥ.getLong(var3) - var16));
        }

        return var16 / var6;
    }

    private static long ㅤࣦࣵࣥ(ㅤ࣪࣫ࣻ.ㅤࣩࣸࣻ var0, ㅤ࣪࣫ࣻ.ㅤ࣮ࣤ࣪ var1, int var2) {
        long var3 = 0L;

        var3 = switch (var1.mode) {
            case 0 -> {
                Item[] var9 = var1.items;
                int var11 = var1.items.length;

                for (int var12 = 0; var12 < var11; var12++) {
                    Item var13 = var9[var12];
                    yield ㅤࣦࣵࣥ(var3, var0.ㅤࣦࣨࣻ.get(IUnique.getUid(var13)));
                }
            }
            case 2 -> var0.ㅤࣥࣼࣷ.get(var2);
            default -> {
                AEKey[] var8 = var1.keys;
                int var5 = var1.keys.length;

                for (int var6 = 0; var6 < var5; var6++) {
                    AEKey var7 = var8[var6];
                    yield ㅤࣦࣵࣥ(var3, var0.ㅤ࣯ࣴ࣪.getLong(var7));
                }
            }
        };

        for (int var10 = 0; var10 < var1.fluids.length; var10++) {
            var3 = ㅤࣦࣵࣥ(var3, var0.ㅤ࣯ࣴ࣪.getLong(var1.fluids[var10]) / var1.perItem[var10]);
        }

        return Math.max(0L, var3);
    }

    private static void ㅤࣦࣵࣥ(ㅤ࣪࣫ࣻ.ㅤࣩࣸࣻ var0, ㅤ࣪࣫ࣻ.ㅤࣩࣻࣤ var1, ItemTask var2, long var3) {
        UUID var8 = ㅤࣦࣵࣥ(var0, var1);
        MinecraftServer var5 = QuestServer.ㅤ࣮࣭ࣺ();
        ServerPlayer var10 = var8 != null && var5 != null ? var5.getPlayerList().getPlayer(var8) : null;
        ㅤࣦࣩࣻ.ㅤࣩࣸࣻ var9;
        (var9 = ㅤࣦࣩࣻ.ㅤࣦࣵࣥ(var8, var1.ㅤࣺ࣬ࣾ, (byte)1, QuestLedger.Source.AE_DETECTOR)).ㅤࣦࣵࣥ = var10;

        try {
            ㅤࣦࣩࣻ.ㅤࣦࣵࣥ(var9, var2, var3);
        } finally {
            ㅤࣦࣩࣻ.ㅤࣦࣵࣥ(var9);
        }
    }

    @Nullable
    private static UUID ㅤࣦࣵࣥ(ㅤ࣪࣫ࣻ.ㅤࣩࣸࣻ var0, ㅤ࣪࣫ࣻ.ㅤࣩࣻࣤ var1) {
        UUID var2 = var0.ㅤࣰࣶࣷ;
        if (var0.ㅤࣰࣶࣷ != null && var1.ㅤࣦࣵࣥ.equals(ㅤࣲ࣯ࣣ.ㅤࣦࣵࣥ(var2))) {
            return var2;
        }

        for (int var4 = 0; var4 < var0.ㅤࣺ࣬ࣾ.size(); var4++) {
            ㅤ࣪࣫ࣻ.ㅤ࣯ࣩࣥ var3 = (ㅤ࣪࣫ࣻ.ㅤ࣯ࣩࣥ)var0.ㅤࣺ࣬ࣾ.get(var4);
            if (var1.ㅤࣦࣵࣥ.equals(var3.ㅤ࣯ࣴ࣪)) {
                return var3.ㅤࣦࣵࣥ.getOwnerUUID();
            }
        }

        return null;
    }

    private static long ㅤࣦࣵࣥ(long var0, long var2) {
        long var4 = var0 + var2;
        if (((var0 ^ var4) & (var2 ^ var4)) < 0L) {
            return var0 < 0L ? -9223372036854775808L : 9223372036854775807L;
        } else {
            return var4;
        }
    }

    record ㅤ࣮ࣤ࣪(ItemTask task, byte mode, boolean consume, boolean repeatable, Item[] items, AEKey[] keys, AEFluidKey[] fluids, long[] perItem, long count) {
        ㅤ࣮ࣤ࣪(ItemTask task, byte mode, boolean consume, boolean repeatable, Item[] items, AEKey[] keys, AEFluidKey[] fluids, long[] perItem, long count) {
            this.task = task;
            this.mode = mode;
            this.consume = consume;
            this.repeatable = repeatable;
            this.items = items;
            this.keys = keys;
            this.fluids = fluids;
            this.perItem = perItem;
            this.count = count;
        }
    }

    public interface ㅤࣩࣶࣤ {
        IManagedGridNode getMainNode();

        @Nullable
        UUID getOwnerUUID();

        boolean ㅤࣦࣵࣥ();

        boolean ㅤࣺ࣬ࣾ();

        boolean ㅤ࣮࣭ࣺ();
    }

    static final class ㅤࣩࣻࣤ {
        final UUID ㅤࣦࣵࣥ;
        final ㅤࣱࣤࣸ ㅤࣺ࣬ࣾ;
        final IntOpenHashSet ㅤ࣮࣭ࣺ = new IntOpenHashSet();
        int ㅤࣦࣨࣻ;
        @Nullable
        ㅤ࣪࣫ࣻ.ㅤ࣯ࣩࣥ ㅤ࣯ࣴ࣪;
        @Nullable
        ㅤ࣪࣫ࣻ.ㅤ࣯ࣩࣥ ㅤࣱࣳࣥ;

        ㅤࣩࣻࣤ(UUID var1, ㅤࣱࣤࣸ var2) {
            this.ㅤࣦࣵࣥ = var1;
            this.ㅤࣺ࣬ࣾ = var2;
        }
    }

    public static final class ㅤ࣯ࣩࣥ {
        final ㅤ࣪࣫ࣻ.ㅤࣩࣶࣤ ㅤࣦࣵࣥ;
        final IActionSource ㅤࣺ࣬ࣾ;
        @Nullable
        IStackWatcher ㅤ࣮࣭ࣺ;
        @Nullable
        ㅤ࣪࣫ࣻ.ㅤࣩࣸࣻ ㅤࣦࣨࣻ;
        @Nullable
        UUID ㅤ࣯ࣴ࣪;
        Component ㅤࣱࣳࣥ = Component.empty();
        boolean ㅤࣥࣼࣷ;
        boolean ㅤࣹࣳࣷ;
        boolean ㅤࣲ࣯ࣣ;
        private ㅤ࣪࣫ࣻ.ㅤࣺࣾࣴ ㅤࣲࣦࣻ = ㅤ࣪࣫ࣻ.ㅤࣺࣾࣴ.NOT_READY;
        private int ㅤ࣭ࣤࣳ;

        public ㅤ࣯ࣩࣥ(ㅤ࣪࣫ࣻ.ㅤࣩࣶࣤ var1) {
            this.ㅤࣦࣵࣥ = var1;
            this.ㅤࣺ࣬ࣾ = IActionSource.ofMachine(() -> var1.getMainNode().getNode());
        }

        public void ㅤࣦࣵࣥ(IStackWatcher var1) {
            this.ㅤ࣮࣭ࣺ = var1;
            ㅤ࣪࣫ࣻ.ㅤࣦࣵࣥ(this);
        }

        public void ㅤࣦࣵࣥ(AEKey var1, long var2) {
            ㅤ࣪࣫ࣻ.ㅤࣩࣸࣻ var4 = this.ㅤࣦࣨࣻ;
            if (this.ㅤࣦࣨࣻ != null && var4.ㅤ࣭ࣤࣳ == this) {
                var4.ㅤࣦࣵࣥ(var1, var2);
            }
        }

        public void ㅤࣦࣵࣥ() {
            this.ㅤࣲ࣯ࣣ = false;
            ㅤ࣪࣫ࣻ.ㅤࣦࣵࣥ(this);
        }

        public void ㅤࣺ࣬ࣾ() {
            this.ㅤࣲ࣯ࣣ = true;
            ㅤ࣪࣫ࣻ.ㅤࣦࣵࣥ(this);
        }

        public boolean ㅤࣦࣵࣥ(ServerPlayer var1) {
            ㅤ࣪࣫ࣻ.ㅤࣩࣸࣻ var2 = this.ㅤࣦࣨࣻ;
            if (this.ㅤࣦࣨࣻ != null && ㅤ࣪࣫ࣻ.ㅤࣰࣶࣷ >= var2.ㅤࣲࣶࣥ) {
                var2.ㅤࣲࣶࣥ = ㅤ࣪࣫ࣻ.ㅤࣰࣶࣷ + 100L;
                var2.ㅤ࣭ࣩࣶ = ㅤ࣪࣫ࣻ.ㅤࣰࣶࣷ;
                var2.ㅤࣰࣶࣷ = var1.getUUID();
                return true;
            } else {
                return false;
            }
        }

        public boolean ㅤ࣮࣭ࣺ() {
            return this.ㅤࣦࣨࣻ != null;
        }

        public boolean ㅤࣦࣨࣻ() {
            ㅤ࣪࣫ࣻ.ㅤࣩࣻࣤ var1;
            return (var1 = this.ㅤ࣮ࣽࣨ()) != null && var1.ㅤ࣯ࣴ࣪ != null && var1.ㅤ࣯ࣴ࣪ != this;
        }

        public boolean ㅤ࣯ࣴ࣪() {
            ㅤ࣪࣫ࣻ.ㅤࣩࣻࣤ var1;
            return (var1 = this.ㅤ࣮ࣽࣨ()) != null && var1.ㅤࣱࣳࣥ != null && var1.ㅤࣱࣳࣥ != this;
        }

        @Nullable
        private ㅤ࣪࣫ࣻ.ㅤࣩࣻࣤ ㅤ࣮ࣽࣨ() {
            ㅤ࣪࣫ࣻ.ㅤࣩࣸࣻ var1 = this.ㅤࣦࣨࣻ;
            return this.ㅤࣦࣨࣻ != null && this.ㅤ࣯ࣴ࣪ != null ? (ㅤ࣪࣫ࣻ.ㅤࣩࣻࣤ)var1.ㅤ࣮࣭ࣺ.get(this.ㅤ࣯ࣴ࣪) : null;
        }

        public int ㅤࣱࣳࣥ() {
            ㅤ࣪࣫ࣻ.ㅤࣩࣸࣻ var1 = this.ㅤࣦࣨࣻ;
            return this.ㅤࣦࣨࣻ == null ? this.ㅤ࣭ࣤࣳ : this.ㅤ࣭ࣤࣳ * 31 + var1.ㅤࣱࣾࣧ;
        }

        public int ㅤࣥࣼࣷ() {
            ㅤ࣪࣫ࣻ.ㅤࣩࣸࣻ var1 = this.ㅤࣦࣨࣻ;
            return this.ㅤࣦࣨࣻ == null ? 0 : var1.ㅤ࣫ࣼࣴ;
        }

        public int ㅤࣹࣳࣷ() {
            ㅤ࣪࣫ࣻ.ㅤࣩࣸࣻ var1 = this.ㅤࣦࣨࣻ;
            if (this.ㅤࣦࣨࣻ != null && this.ㅤ࣯ࣴ࣪ != null) {
                ㅤ࣪࣫ࣻ.ㅤࣩࣻࣤ var2;
                return (var2 = (ㅤ࣪࣫ࣻ.ㅤࣩࣻࣤ)var1.ㅤ࣮࣭ࣺ.get(this.ㅤ࣯ࣴ࣪)) == null ? 0 : var2.ㅤ࣮࣭ࣺ.size();
            } else {
                return 0;
            }
        }

        public int ㅤࣲ࣯ࣣ() {
            ㅤ࣪࣫ࣻ.ㅤࣩࣸࣻ var1 = this.ㅤࣦࣨࣻ;
            return this.ㅤࣦࣨࣻ == null ? 0 : var1.ㅤࣺ࣬ࣾ.size();
        }

        public int ㅤࣲࣦࣻ() {
            ㅤ࣪࣫ࣻ.ㅤࣩࣸࣻ var1 = this.ㅤࣦࣨࣻ;
            return this.ㅤࣦࣨࣻ == null ? 0 : var1.ㅤ࣮࣭ࣺ.size();
        }

        public int ㅤ࣭ࣤࣳ() {
            ㅤ࣪࣫ࣻ.ㅤࣩࣸࣻ var1 = this.ㅤࣦࣨࣻ;
            return this.ㅤࣦࣨࣻ == null ? 0 : var1.ㅤࣹ࣪ࣵ;
        }

        public long ㅤࣰࣥࣳ() {
            ㅤ࣪࣫ࣻ.ㅤࣩࣸࣻ var1 = this.ㅤࣦࣨࣻ;
            return this.ㅤࣦࣨࣻ == null ? -1L : var1.ㅤࣹࣦ࣪;
        }

        public long ㅤ࣭ࣩࣶ() {
            ㅤ࣪࣫ࣻ.ㅤࣩࣸࣻ var1 = this.ㅤࣦࣨࣻ;
            return this.ㅤࣦࣨࣻ == null ? 9223372036854775807L : var1.ㅤࣲࣶࣥ;
        }

        void ㅤࣦࣵࣥ(ㅤ࣪࣫ࣻ.ㅤࣺࣾࣴ var1) {
            if (this.ㅤࣲࣦࣻ != var1) {
                this.ㅤࣲࣦࣻ = var1;
                this.ㅤࣹ࣪ࣵ();
            }
        }

        void ㅤࣹ࣪ࣵ() {
            this.ㅤ࣭ࣤࣳ++;
        }

        @Generated
        public Component ㅤࣹࣦ࣪() {
            return this.ㅤࣱࣳࣥ;
        }

        @Generated
        public boolean ㅤࣲࣶࣥ() {
            return this.ㅤࣥࣼࣷ;
        }

        @Generated
        public ㅤ࣪࣫ࣻ.ㅤࣺࣾࣴ ㅤࣩࣴࣻ() {
            return this.ㅤࣲࣦࣻ;
        }
    }

    static final class ㅤࣩࣸࣻ {
        final IGrid ㅤࣦࣵࣥ;
        final ObjectArrayList<ㅤ࣪࣫ࣻ.ㅤ࣯ࣩࣥ> ㅤࣺ࣬ࣾ = new ObjectArrayList();
        final Object2ObjectOpenHashMap<UUID, ㅤ࣪࣫ࣻ.ㅤࣩࣻࣤ> ㅤ࣮࣭ࣺ = new Object2ObjectOpenHashMap();
        final Int2LongOpenHashMap ㅤࣦࣨࣻ = new Int2LongOpenHashMap();
        final AEKeyLongMap<AEKey> ㅤ࣯ࣴ࣪ = new AEKeyLongMap();
        final AEKeyLongMap<AEKey> ㅤࣱࣳࣥ = new AEKeyLongMap();
        final Int2LongOpenHashMap ㅤࣥࣼࣷ = new Int2LongOpenHashMap();
        final IntOpenHashSet ㅤࣹࣳࣷ = new IntOpenHashSet();
        final AEKeySet<AEKey> ㅤࣲ࣯ࣣ = new AEKeySet();
        boolean ㅤࣲࣦࣻ;
        @Nullable
        ㅤ࣪࣫ࣻ.ㅤ࣯ࣩࣥ ㅤ࣭ࣤࣳ;
        long ㅤࣰࣥࣳ = -1L;
        long ㅤ࣭ࣩࣶ;
        long ㅤࣹࣦ࣪ = -1L;
        long ㅤࣲࣶࣥ;
        boolean ㅤࣩࣴࣻ;
        boolean ㅤ࣮ࣽࣨ;
        int ㅤࣹ࣪ࣵ;
        int ㅤ࣫ࣼࣴ;
        int ㅤࣱࣾࣧ;
        @Nullable
        UUID ㅤࣰࣶࣷ;

        ㅤࣩࣸࣻ(IGrid var1) {
            this.ㅤࣦࣵࣥ = var1;
        }

        void ㅤࣦࣵࣥ(AEKey var1, long var2) {
            if (this.ㅤࣲࣦࣻ && ㅤ࣪࣫ࣻ.ㅤࣦࣵࣥ(var1)) {
                long var4 = var2 > 0L ? this.ㅤࣱࣳࣥ.put(var1, var2) : this.ㅤࣱࣳࣥ.removeLong(var1);
                long var6;
                if ((var6 = var2 - var4) != 0L) {
                    if (var1 instanceof AEItemKey) {
                        AEItemKey var10;
                        int var3 = (var10 = (AEItemKey)var1).uid;
                        if (ㅤ࣪࣫ࣻ.ㅤࣲࣶࣥ.containsKey(var3)) {
                            this.ㅤࣦࣨࣻ.addTo(var3, var6);
                            this.ㅤࣹࣳࣷ.add(var3);
                        }

                        int[] var12;
                        if ((var12 = (int[])ㅤ࣪࣫ࣻ.ㅤ࣮ࣽࣨ.get(var3)) != null) {
                            ItemStack var11 = var10.toStack();

                            for (int var9 : var12) {
                                if (ㅤ࣪࣫ࣻ.ㅤࣹࣦ࣪[var9].task.ㅤࣦࣵࣥ(var11)) {
                                    this.ㅤࣥࣼࣷ.addTo(var9, var6);
                                }
                            }

                            this.ㅤࣹࣳࣷ.add(var3);
                        }
                    }

                    if (ㅤ࣪࣫ࣻ.ㅤࣩࣴࣻ.containsKey(var1)) {
                        this.ㅤ࣯ࣴ࣪.addTo(var1, var6);
                        this.ㅤࣲ࣯ࣣ.add(var1);
                    }

                    if (this.ㅤࣰࣥࣳ < 0L) {
                        this.ㅤࣰࣥࣳ = ㅤ࣪࣫ࣻ.ㅤࣰࣶࣷ + 20L;
                    }
                }
            }
        }
    }

    public enum ㅤࣺࣾࣴ {
        NO_OWNER,
        NOT_READY,
        NO_GRID,
        UNPOWERED,
        NO_CHANNEL,
        CONNECTED;
    }
}
