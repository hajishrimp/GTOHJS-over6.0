package com.gtolib;

import com.gto.datasynclib.datastream.codec.ByteBufCodecs;
import com.gto.datasynclib.datastream.codec.StreamCodec;
import com.gto.datasynclib.util.ByteBufCodecExtends;
import com.gto.datasynclib.util.VersionedFriendlyByteBuf;
import com.gto.fastcollection.fastutil.O2OOpenCacheHashMap;
import com.gtolib.api.misc.FastSavedData;
import com.gtolib.api.quest.Quest;
import com.gtolib.api.quest.QuestBook;
import com.gtolib.api.quest.QuestObject;
import com.gtolib.api.quest.reward.Reward;
import com.gtolib.api.quest.task.Task;
import com.gtolib.quest.QuestLedger;
import com.gtolib.utils.FileUtils;
import it.unimi.dsi.fastutil.ints.IntIterator;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import it.unimi.dsi.fastutil.objects.ObjectList;
import it.unimi.dsi.fastutil.objects.ObjectListIterator;
import it.unimi.dsi.fastutil.objects.Object2ObjectMap.Entry;
import java.io.File;
import java.util.BitSet;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import net.minecraft.Util;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.storage.DimensionDataStorage;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.ApiStatus.ScheduledForRemoval;

public final class ㅤࣣࣾࣽ extends FastSavedData {
    public static final String ㅤࣦࣵࣥ = "gtocore_quests";
    private static final int ㅤࣱࣳࣥ = 2;
    private static final int ㅤࣥࣼࣷ = 1;
    private static final StreamCodec<FriendlyByteBuf, List<String>> ㅤࣹࣳࣷ = ByteBufCodecs.collection(ObjectArrayList::new, ByteBufCodecs.STRING_UTF8);
    private static final StreamCodec<FriendlyByteBuf, ㅤࣣࣾࣽ.ㅤ࣯ࣩࣥ> ㅤࣲ࣯ࣣ = StreamCodec.composite(
        ByteBufCodecs.STRING_UTF8, ㅤࣣࣾࣽ.ㅤ࣯ࣩࣥ::key, ByteBufCodecs.LONG, ㅤࣣࣾࣽ.ㅤ࣯ࣩࣥ::value, ㅤࣣࣾࣽ.ㅤ࣯ࣩࣥ::new
    );
    private static final StreamCodec<FriendlyByteBuf, List<ㅤࣣࣾࣽ.ㅤ࣯ࣩࣥ>> ㅤࣲࣦࣻ = ByteBufCodecs.collection(ObjectArrayList::new, ㅤࣲ࣯ࣣ);
    private static final StreamCodec<FriendlyByteBuf, ㅤࣣࣾࣽ.ㅤࣩࣻࣤ> ㅤ࣭ࣤࣳ = StreamCodec.composite(
        ByteBufCodecs.UUID, ㅤࣣࣾࣽ.ㅤࣩࣻࣤ::player, ㅤࣹࣳࣷ, ㅤࣣࣾࣽ.ㅤࣩࣻࣤ::rewards, ㅤࣣࣾࣽ.ㅤࣩࣻࣤ::new
    );
    private static final StreamCodec<FriendlyByteBuf, ㅤࣣࣾࣽ.ㅤࣣࣵࣼ> ㅤࣰࣥࣳ = StreamCodec.composite(
        ByteBufCodecs.UUID, ㅤࣣࣾࣽ.ㅤࣣࣵࣼ::player, ByteBufCodecs.BOOL, ㅤࣣࣾࣽ.ㅤࣣࣵࣼ::autoPin, ㅤࣹࣳࣷ, ㅤࣣࣾࣽ.ㅤࣣࣵࣼ::pinned, ㅤࣣࣾࣽ.ㅤࣣࣵࣼ::new
    );
    private static final StreamCodec<FriendlyByteBuf, ㅤࣣࣾࣽ.ㅤ࣯࣬ࣾ> ㅤ࣭ࣩࣶ = StreamCodec.composite(
        ByteBufCodecs.UUID,
        ㅤࣣࣾࣽ.ㅤ࣯࣬ࣾ::team,
        ByteBufCodecs.BOOL,
        ㅤࣣࣾࣽ.ㅤ࣯࣬ࣾ::locked,
        ByteBufCodecs.BOOL,
        ㅤࣣࣾࣽ.ㅤ࣯࣬ࣾ::rewardsBlocked,
        ㅤࣲࣦࣻ,
        ㅤࣣࣾࣽ.ㅤ࣯࣬ࣾ::progress,
        ㅤࣲࣦࣻ,
        ㅤࣣࣾࣽ.ㅤ࣯࣬ࣾ::started,
        ㅤࣲࣦࣻ,
        ㅤࣣࣾࣽ.ㅤ࣯࣬ࣾ::completed,
        ㅤࣲࣦࣻ,
        ㅤࣣࣾࣽ.ㅤ࣯࣬ࣾ::completionCounts,
        ㅤࣲࣦࣻ,
        ㅤࣣࣾࣽ.ㅤ࣯࣬ࣾ::cooldowns,
        ㅤࣹࣳࣷ,
        ㅤࣣࣾࣽ.ㅤ࣯࣬ࣾ::teamClaimed,
        ByteBufCodecs.collection(ObjectArrayList::new, ㅤ࣭ࣤࣳ),
        ㅤࣣࣾࣽ.ㅤ࣯࣬ࣾ::personalClaimed,
        ByteBufCodecs.collection(ObjectArrayList::new, ㅤࣰࣥࣳ),
        ㅤࣣࣾࣽ.ㅤ࣯࣬ࣾ::players,
        ㅤࣣࣾࣽ.ㅤ࣯࣬ࣾ::new
    );
    private static final StreamCodec<FriendlyByteBuf, ㅤࣣࣾࣽ.ㅤ࣮ࣤ࣪> ㅤࣹࣦ࣪ = StreamCodec.composite(
        ByteBufCodecExtends.COMPOUND_TAG_CODEC, ㅤࣣࣾࣽ.ㅤ࣮ࣤ࣪::stack, ByteBufCodecs.INT, ㅤࣣࣾࣽ.ㅤ࣮ࣤ࣪::count, ㅤࣣࣾࣽ.ㅤ࣮ࣤ࣪::new
    );
    private static final StreamCodec<FriendlyByteBuf, ㅤࣣࣾࣽ.ㅤࣺࣾࣴ> ㅤࣲࣶࣥ = StreamCodec.composite(
        ByteBufCodecs.UUID, ㅤࣣࣾࣽ.ㅤࣺࣾࣴ::player, ByteBufCodecs.collection(ObjectArrayList::new, ㅤࣹࣦ࣪), ㅤࣣࣾࣽ.ㅤࣺࣾࣴ::items, ㅤࣣࣾࣽ.ㅤࣺࣾࣴ::new
    );
    private static final StreamCodec<FriendlyByteBuf, ㅤࣣࣾࣽ.ㅤࣩࣶࣤ> ㅤࣩࣴࣻ;
    private static final StreamCodec<FriendlyByteBuf, ㅤࣣࣾࣽ.ㅤࣩࣸࣻ> ㅤ࣮ࣽࣨ = StreamCodec.composite(
        ㅤࣩࣴࣻ = StreamCodec.composite(
            ByteBufCodecs.collection(ObjectArrayList::new, ㅤ࣭ࣩࣶ),
            ㅤࣣࣾࣽ.ㅤࣩࣶࣤ::teams,
            ByteBufCodecs.collection(ObjectArrayList::new, ㅤࣲࣶࣥ),
            ㅤࣣࣾࣽ.ㅤࣩࣶࣤ::pending,
            ㅤࣣࣾࣽ.ㅤࣩࣶࣤ::new
        ),
        ㅤࣣࣾࣽ.ㅤࣩࣸࣻ::file,
        QuestLedger.ㅤࣩࣸࣻ.ㅤࣺ࣬ࣾ,
        ㅤࣣࣾࣽ.ㅤࣩࣸࣻ::anchor,
        ㅤࣣࣾࣽ.ㅤࣩࣸࣻ::new
    );
    public final boolean ㅤࣺ࣬ࣾ;
    public QuestLedger.ㅤࣩࣸࣻ ㅤ࣮࣭ࣺ = QuestLedger.ㅤࣩࣸࣻ.ㅤࣦࣵࣥ;
    public final O2OOpenCacheHashMap<UUID, ㅤࣱࣤࣸ> ㅤࣦࣨࣻ = new O2OOpenCacheHashMap();
    final O2OOpenCacheHashMap<UUID, ObjectArrayList<ItemStack>> ㅤ࣯ࣴ࣪ = new O2OOpenCacheHashMap();

    private ㅤࣣࣾࣽ(boolean var1) {
        this.ㅤࣺ࣬ࣾ = var1;
    }

    public static ㅤࣣࣾࣽ ㅤࣦࣵࣥ(DimensionDataStorage var0) {
        File var1;
        ㅤࣣࣾࣽ var3;
        if ((var1 = var0.getDataFile("gtocore_quests")).exists()) {
            try {
                var3 = FileUtils.ㅤࣦࣵࣥ(var1, ㅤࣣࣾࣽ::ㅤࣦࣵࣥ, ㅤࣣࣾࣽ::ㅤࣦࣵࣥ);
            } catch (RuntimeException var2) {
                GTOCore.LOGGER
                    .error(
                        "[\u4efb\u52a1] {} \u5b58\u5728\u4f46\u65e0\u6cd5\u8bfb\u53d6\uff1a\u672c\u6b21\u8fd0\u884c\u7684\u4efb\u52a1\u8fdb\u5ea6\u4e0d\u4f1a\u5199\u56de\u5b58\u6863",
                        "gtocore_quests",
                        var2
                    );
                var3 = new ㅤࣣࣾࣽ(false);
            }
        } else {
            var3 = new ㅤࣣࣾࣽ(true);
        }

        var0.cache.put("gtocore_quests", var3);
        return var3;
    }

    public ㅤࣱࣤࣸ ㅤࣦࣵࣥ(UUID var1) {
        ㅤࣱࣤࣸ var2;
        if ((var2 = (ㅤࣱࣤࣸ)this.ㅤࣦࣨࣻ.get(var1)) == null) {
            var2 = new ㅤࣱࣤࣸ(var1);
            this.ㅤࣦࣨࣻ.put(var1, var2);
        }

        return var2;
    }

    @Nullable
    public ㅤࣱࣤࣸ ㅤࣺ࣬ࣾ(UUID var1) {
        return (ㅤࣱࣤࣸ)this.ㅤࣦࣨࣻ.get(var1);
    }

    public void ㅤࣦࣵࣥ(UUID var1, ItemStack var2) {
        ObjectArrayList var3;
        if ((var3 = (ObjectArrayList)this.ㅤ࣯ࣴ࣪.get(var1)) == null) {
            var3 = new ObjectArrayList();
            this.ㅤ࣯ࣴ࣪.put(var1, var3);
        }

        var3.add(var2);
        this.setDirty();
    }

    @Nullable
    public ObjectArrayList<ItemStack> ㅤ࣮࣭ࣺ(UUID var1) {
        ObjectArrayList var2;
        if ((var2 = (ObjectArrayList)this.ㅤ࣯ࣴ࣪.remove(var1)) != null) {
            this.setDirty();
        }

        return var2;
    }

    public boolean isDirty() {
        return this.ㅤࣺ࣬ࣾ && super.isDirty();
    }

    @Override
    public void save(File var1) {
        if (this.isDirty()) {
            ㅤࣺ࣭ࣽ.ㅤ࣮࣭ࣺ();
        }

        super.save(var1);
    }

    @Override
    public int version() {
        return 2;
    }

    @Override
    public void save(FriendlyByteBuf var1) {
        ObjectArrayList var2 = new ObjectArrayList(this.ㅤࣦࣨࣻ.size());
        long var3 = System.currentTimeMillis();
        ObjectIterator var5 = this.ㅤࣦࣨࣻ.object2ObjectEntrySet().fastIterator();

        while (var5.hasNext()) {
            ㅤࣣࣾࣽ.ㅤ࣯࣬ࣾ var6;
            if ((var6 = ㅤࣦࣵࣥ((ㅤࣱࣤࣸ)((Entry)var5.next()).getValue(), var3)) != null) {
                var2.add(var6);
            }
        }

        ObjectArrayList var11 = new ObjectArrayList(this.ㅤ࣯ࣴ࣪.size());
        ObjectIterator var12 = this.ㅤ࣯ࣴ࣪.object2ObjectEntrySet().fastIterator();

        while (var12.hasNext()) {
            Entry var10;
            ObjectArrayList var4 = (ObjectArrayList)(var10 = (Entry)var12.next()).getValue();
            ObjectArrayList var7 = new ObjectArrayList(var4.size());

            for (int var8 = 0; var8 < var4.size(); var8++) {
                ItemStack var9;
                if (!(var9 = (ItemStack)var4.get(var8)).isEmpty()) {
                    var7.add(new ㅤࣣࣾࣽ.ㅤ࣮ࣤ࣪(var9.copyWithCount(1).serializeNBT(), var9.getCount()));
                }
            }

            if (!var7.isEmpty()) {
                var11.add(new ㅤࣣࣾࣽ.ㅤࣺࣾࣴ((UUID)var10.getKey(), var7));
            }
        }

        this.ㅤ࣮࣭ࣺ = QuestLedger.ㅤࣦࣨࣻ();
        ㅤ࣮ࣽࣨ.encode(var1, new ㅤࣣࣾࣽ.ㅤࣩࣸࣻ(new ㅤࣣࣾࣽ.ㅤࣩࣶࣤ(var2, var11), this.ㅤ࣮࣭ࣺ));
    }

    public int ㅤࣦࣵࣥ(Runnable var1) {
        ObjectArrayList var2 = new ObjectArrayList(this.ㅤࣦࣨࣻ.size());
        long var3 = System.currentTimeMillis();
        ObjectIterator var5 = this.ㅤࣦࣨࣻ.object2ObjectEntrySet().fastIterator();

        while (var5.hasNext()) {
            ㅤࣣࣾࣽ.ㅤ࣯࣬ࣾ var6;
            if ((var6 = ㅤࣦࣵࣥ((ㅤࣱࣤࣸ)((Entry)var5.next()).getValue(), var3)) != null) {
                var2.add(var6);
            }
        }

        var1.run();
        int[] var8 = new int[1];
        this.ㅤࣦࣨࣻ.clear();
        ObjectListIterator var9 = var2.iterator();

        while (var9.hasNext()) {
            ㅤࣣࣾࣽ.ㅤ࣯࣬ࣾ var7 = (ㅤࣣࣾࣽ.ㅤ࣯࣬ࣾ)var9.next();
            this.ㅤࣦࣨࣻ.put(var7.team(), ㅤࣦࣵࣥ(var7, var8));
        }

        return var8[0];
    }

    @Nullable
    private static ㅤࣣࣾࣽ.ㅤ࣯࣬ࣾ ㅤࣦࣵࣥ(ㅤࣱࣤࣸ var0, long var1) {
        ObjectList var3 = QuestBook.ㅤࣹࣳࣷ();
        ObjectArrayList var4 = new ObjectArrayList();

        for (int var5 = 0; var5 < var3.size(); var5++) {
            long var6;
            if ((var6 = var0.ㅤࣦࣵࣥ(var5)) != 0L) {
                var4.add(new ㅤࣣࣾࣽ.ㅤ࣯ࣩࣥ(((Task)var3.get(var5)).key(), var6));
            }
        }

        ObjectArrayList var19 = new ObjectArrayList();
        ObjectArrayList var20 = new ObjectArrayList();
        int var7 = 0;

        for (int var17 = QuestBook.ㅤ࣭ࣤࣳ(); var7 < var17; var7++) {
            if (var0.ㅤࣺ࣬ࣾ(var7) || var0.ㅤ࣮࣭ࣺ(var7)) {
                QuestObject var8 = QuestBook.ㅤࣦࣵࣥ(var7);
                if (var0.ㅤࣺ࣬ࣾ(var7)) {
                    var19.add(new ㅤࣣࣾࣽ.ㅤ࣯ࣩࣥ(var8.key(), var0.ㅤ࣮࣭ࣺ(var8)));
                }

                if (var0.ㅤ࣮࣭ࣺ(var7)) {
                    var20.add(new ㅤࣣࣾࣽ.ㅤ࣯ࣩࣥ(var8.key(), var0.ㅤࣦࣨࣻ(var8)));
                }
            }
        }

        ObjectList var21 = QuestBook.ㅤࣥࣼࣷ();
        ObjectArrayList var18 = new ObjectArrayList(var0.ㅤࣥࣼࣷ().size());
        ObjectIterator var22 = var0.ㅤࣥࣼࣷ().int2IntEntrySet().fastIterator();

        while (var22.hasNext()) {
            it.unimi.dsi.fastutil.ints.Int2IntMap.Entry var9;
            if ((var9 = (it.unimi.dsi.fastutil.ints.Int2IntMap.Entry)var22.next()).getIntValue() > 0) {
                var18.add(new ㅤࣣࣾࣽ.ㅤ࣯ࣩࣥ(((Quest)var21.get(var9.getIntKey())).key(), var9.getIntValue()));
            }
        }

        ObjectArrayList var23 = new ObjectArrayList(var0.ㅤࣹࣳࣷ().size());
        ObjectIterator var24 = var0.ㅤࣹࣳࣷ().int2LongEntrySet().fastIterator();

        while (var24.hasNext()) {
            it.unimi.dsi.fastutil.ints.Int2LongMap.Entry var10;
            if ((var10 = (it.unimi.dsi.fastutil.ints.Int2LongMap.Entry)var24.next()).getLongValue() > var1) {
                var23.add(new ㅤࣣࣾࣽ.ㅤ࣯ࣩࣥ(((Quest)var21.get(var10.getIntKey())).key(), var10.getLongValue()));
            }
        }

        List var25 = ㅤࣦࣵࣥ(var0.ㅤࣦࣨࣻ());
        ObjectArrayList var26 = new ObjectArrayList(var0.ㅤ࣯ࣴ࣪().size());
        ObjectIterator var14 = var0.ㅤ࣯ࣴ࣪().object2ObjectEntrySet().fastIterator();

        while (var14.hasNext()) {
            Entry var2;
            List var11;
            if (!(var11 = ㅤࣦࣵࣥ((BitSet)(var2 = (Entry)var14.next()).getValue())).isEmpty()) {
                var26.add(new ㅤࣣࣾࣽ.ㅤࣩࣻࣤ((UUID)var2.getKey(), var11));
            }
        }

        ObjectArrayList var15 = new ObjectArrayList(var0.ㅤࣱࣳࣥ().size());
        ObjectIterator var16 = var0.ㅤࣱࣳࣥ().object2ObjectEntrySet().fastIterator();

        while (var16.hasNext()) {
            ㅤࣲ࣭ࣵ var27;
            if (!(var27 = (ㅤࣲ࣭ࣵ)((Entry)var16.next()).getValue()).ㅤࣦࣨࣻ()) {
                ObjectArrayList var12 = new ObjectArrayList(var27.ㅤ࣮࣭ࣺ().size());
                IntIterator var13 = var27.ㅤ࣮࣭ࣺ().iterator();

                while (var13.hasNext()) {
                    var12.add(((Quest)var21.get(var13.nextInt())).key());
                }

                var15.add(new ㅤࣣࣾࣽ.ㅤࣣࣵࣼ(var27.ㅤࣦࣵࣥ(), var27.ㅤࣺ࣬ࣾ(), var12));
            }
        }

        return !var0.ㅤࣺ࣬ࣾ()
                && !var0.ㅤ࣮࣭ࣺ()
                && var4.isEmpty()
                && var19.isEmpty()
                && var20.isEmpty()
                && var18.isEmpty()
                && var23.isEmpty()
                && var25.isEmpty()
                && var26.isEmpty()
                && var15.isEmpty()
            ? null
            : new ㅤࣣࣾࣽ.ㅤ࣯࣬ࣾ(var0.ㅤࣦࣵࣥ(), var0.ㅤࣺ࣬ࣾ(), var0.ㅤ࣮࣭ࣺ(), var4, var19, var20, var18, var23, var25, var26, var15);
    }

    private static List<String> ㅤࣦࣵࣥ(BitSet var0) {
        if (var0.isEmpty()) {
            return Collections.emptyList();
        }

        ObjectList var1 = QuestBook.ㅤࣲ࣯ࣣ();
        ObjectArrayList var2 = new ObjectArrayList(var0.cardinality());

        for (int var3 = var0.nextSetBit(0); var3 >= 0 && var3 < var1.size(); var3 = var0.nextSetBit(var3 + 1)) {
            var2.add(((Reward)var1.get(var3)).ㅤࣱࣾࣧ());
        }

        return var2;
    }

    @Deprecated(since = "0.6.0", forRemoval = true)
    @ScheduledForRemoval(inVersion = "0.7.0")
    private static ㅤࣣࣾࣽ ㅤࣦࣵࣥ(FriendlyByteBuf var0) {
        int var1;
        if ((var1 = var0.readInt()) != 1) {
            GTOCore.LOGGER
                .error(
                    "[\u4efb\u52a1] {} \u7684\u7248\u672c {} \u4e0e\u5f53\u524d\u652f\u6301\u7684 {} \u4e0d\u7b26\uff1a\u672c\u6b21\u8fd0\u884c\u7684\u4efb\u52a1\u8fdb\u5ea6\u4e0d\u4f1a\u5199\u56de\u5b58\u6863",
                    new Object[]{"gtocore_quests", var1, 2}
                );
            return new ㅤࣣࣾࣽ(false);
        } else {
            var0.readInt();
            return ㅤࣦࣵࣥ((ㅤࣣࣾࣽ.ㅤࣩࣶࣤ)ㅤࣩࣴࣻ.decode(var0), QuestLedger.ㅤࣩࣸࣻ.ㅤࣦࣵࣥ);
        }
    }

    private static ㅤࣣࣾࣽ ㅤࣦࣵࣥ(VersionedFriendlyByteBuf var0) {
        if (var0.version() == 1) {
            return ㅤࣦࣵࣥ((ㅤࣣࣾࣽ.ㅤࣩࣶࣤ)ㅤࣩࣴࣻ.decode(var0), QuestLedger.ㅤࣩࣸࣻ.ㅤࣦࣵࣥ);
        } else if (var0.version() != 2) {
            GTOCore.LOGGER
                .error(
                    "[\u4efb\u52a1] {} \u7684\u7248\u672c {} \u4e0e\u5f53\u524d\u652f\u6301\u7684 {} \u4e0d\u7b26\uff1a\u672c\u6b21\u8fd0\u884c\u7684\u4efb\u52a1\u8fdb\u5ea6\u4e0d\u4f1a\u5199\u56de\u5b58\u6863",
                    new Object[]{"gtocore_quests", var0.version(), 2}
                );
            return new ㅤࣣࣾࣽ(false);
        } else {
            ㅤࣣࣾࣽ.ㅤࣩࣸࣻ var1;
            return ㅤࣦࣵࣥ((var1 = (ㅤࣣࣾࣽ.ㅤࣩࣸࣻ)ㅤ࣮ࣽࣨ.decode(var0)).file(), var1.anchor());
        }
    }

    private static ㅤࣣࣾࣽ ㅤࣦࣵࣥ(ㅤࣣࣾࣽ.ㅤࣩࣶࣤ var0, QuestLedger.ㅤࣩࣸࣻ var1) {
        ㅤࣣࣾࣽ var2;
        (var2 = new ㅤࣣࣾࣽ(true)).ㅤ࣮࣭ࣺ = var1;
        int[] var9 = new int[1];

        for (ㅤࣣࣾࣽ.ㅤ࣯࣬ࣾ var4 : var0.teams()) {
            var2.ㅤࣦࣨࣻ.put(var4.team(), ㅤࣦࣵࣥ(var4, var9));
        }

        for (ㅤࣣࣾࣽ.ㅤࣺࣾࣴ var11 : var0.pending()) {
            ObjectArrayList var8 = new ObjectArrayList(var11.items().size());
            Iterator var5 = var11.items().iterator();

            while (var5.hasNext()) {
                ㅤࣣࣾࣽ.ㅤ࣮ࣤ࣪ var6;
                ItemStack var7;
                if (!(var7 = ItemStack.of((var6 = (ㅤࣣࣾࣽ.ㅤ࣮ࣤ࣪)var5.next()).stack())).isEmpty() && var6.count() > 0) {
                    var7.setCount(var6.count());
                    var8.add(var7);
                } else {
                    var9[0]++;
                }
            }

            if (!var8.isEmpty()) {
                var2.ㅤ࣯ࣴ࣪.put(var11.player(), var8);
            }
        }

        if (var9[0] > 0) {
            GTOCore.LOGGER
                .warn(
                    "[\u4efb\u52a1] {} \u4e2d\u6709 {} \u6761\u8bb0\u5f55\u5f15\u7528\u4e86\u5df2\u4e0d\u5b58\u5728\u7684\u4efb\u52a1\u5bf9\u8c61\u6216\u7269\u54c1\uff0c\u5df2\u5ffd\u7565",
                    "gtocore_quests",
                    var9[0]
                );
        }

        return var2;
    }

    private static ㅤࣱࣤࣸ ㅤࣦࣵࣥ(ㅤࣣࣾࣽ.ㅤ࣯࣬ࣾ var0, int[] var1) {
        ㅤࣱࣤࣸ var2 = new ㅤࣱࣤࣸ(var0.team());
        if (var0.locked()) {
            var2.ㅤࣦࣵࣥ(ㅤ࣮ࣣ࣪.ㅤࣦࣵࣥ(true));
        }

        if (var0.rewardsBlocked()) {
            var2.ㅤࣦࣵࣥ(ㅤ࣮ࣣ࣪.ㅤࣺ࣬ࣾ(true));
        }

        Iterator var3 = var0.progress().iterator();

        while (var3.hasNext()) {
            ㅤࣣࣾࣽ.ㅤ࣯ࣩࣥ var4;
            QuestObject var6;
            if ((var6 = QuestBook.byKey((var4 = (ㅤࣣࣾࣽ.ㅤ࣯ࣩࣥ)var3.next()).key())) instanceof Task) {
                Task var5 = (Task)var6;
                if (var4.value() > 0L) {
                    var2.ㅤࣦࣵࣥ(ㅤ࣮ࣣ࣪.ㅤࣦࣵࣥ(var5, Math.min(var4.value(), var5.ㅤ࣮࣭ࣺ())));
                    continue;
                }
            }

            var1[0]++;
        }

        var3 = var0.started().iterator();

        while (var3.hasNext()) {
            ㅤࣣࣾࣽ.ㅤ࣯ࣩࣥ var15;
            QuestObject var21;
            if ((var21 = QuestBook.byKey((var15 = (ㅤࣣࣾࣽ.ㅤ࣯ࣩࣥ)var3.next()).key())) != null) {
                var2.ㅤࣦࣵࣥ(ㅤ࣮ࣣ࣪.ㅤࣦࣵࣥ(var21, var15.value()));
            } else {
                var1[0]++;
            }
        }

        var3 = var0.completed().iterator();

        while (var3.hasNext()) {
            ㅤࣣࣾࣽ.ㅤ࣯ࣩࣥ var16;
            QuestObject var22;
            if ((var22 = QuestBook.byKey((var16 = (ㅤࣣࣾࣽ.ㅤ࣯ࣩࣥ)var3.next()).key())) != null) {
                var2.ㅤࣦࣵࣥ(ㅤ࣮ࣣ࣪.ㅤࣺ࣬ࣾ(var22, var16.value()));
            } else {
                var1[0]++;
            }
        }

        var3 = var0.completionCounts().iterator();

        while (var3.hasNext()) {
            ㅤࣣࣾࣽ.ㅤ࣯ࣩࣥ var17;
            QuestObject var28;
            if ((var28 = QuestBook.byKey((var17 = (ㅤࣣࣾࣽ.ㅤ࣯ࣩࣥ)var3.next()).key())) instanceof Quest) {
                Quest var23 = (Quest)var28;
                if (var17.value() > 0L) {
                    var2.ㅤࣦࣵࣥ(ㅤ࣮ࣣ࣪.ㅤࣦࣵࣥ(var23, (int)Math.min(2147483647L, var17.value())));
                    continue;
                }
            }

            var1[0]++;
        }

        var3 = var0.cooldowns().iterator();

        while (var3.hasNext()) {
            ㅤࣣࣾࣽ.ㅤ࣯ࣩࣥ var18;
            QuestObject var29;
            if ((var29 = QuestBook.byKey((var18 = (ㅤࣣࣾࣽ.ㅤ࣯ࣩࣥ)var3.next()).key())) instanceof Quest) {
                Quest var24 = (Quest)var29;
                if (var18.value() != 0L) {
                    var2.ㅤࣦࣵࣥ(ㅤ࣮ࣣ࣪.ㅤࣦࣵࣥ(var24, var18.value()));
                    continue;
                }
            }

            var1[0]++;
        }

        var3 = var0.teamClaimed().iterator();

        while (var3.hasNext()) {
            Reward var25;
            if ((var25 = QuestBook.ㅤࣺ࣬ࣾ((String)var3.next())) != null) {
                var2.ㅤࣦࣵࣥ(ㅤ࣮ࣣ࣪.ㅤࣦࣵࣥ(Util.NIL_UUID, var25.ㅤࣲࣵࣴ()));
            } else {
                var1[0]++;
            }
        }

        for (ㅤࣣࣾࣽ.ㅤࣩࣻࣤ var19 : var0.personalClaimed()) {
            if (!Util.NIL_UUID.equals(var19.player())) {
                Iterator var26 = var19.rewards().iterator();

                while (var26.hasNext()) {
                    Reward var30;
                    if ((var30 = QuestBook.ㅤࣺ࣬ࣾ((String)var26.next())) != null) {
                        var2.ㅤࣦࣵࣥ(ㅤ࣮ࣣ࣪.ㅤࣦࣵࣥ(var19.player(), var30.ㅤࣲࣵࣴ()));
                    } else {
                        var1[0]++;
                    }
                }
            }
        }

        var3 = var0.players().iterator();

        while (var3.hasNext()) {
            ㅤࣣࣾࣽ.ㅤࣣࣵࣼ var20;
            if ((var20 = (ㅤࣣࣾࣽ.ㅤࣣࣵࣼ)var3.next()).autoPin()) {
                var2.ㅤࣦࣵࣥ(ㅤ࣮ࣣ࣪.ㅤࣦࣵࣥ(var20.player(), true));
            }

            Iterator var27 = var20.pinned().iterator();

            while (var27.hasNext()) {
                QuestObject var7;
                if ((var7 = QuestBook.byKey((String)var27.next())) instanceof Quest) {
                    Quest var31 = (Quest)var7;
                    var2.ㅤࣦࣵࣥ(ㅤ࣮ࣣ࣪.ㅤࣦࣵࣥ(var20.player(), var31, true));
                } else {
                    var1[0]++;
                }
            }
        }

        return var2;
    }

    record ㅤ࣮ࣤ࣪(CompoundTag stack, int count) {
        ㅤ࣮ࣤ࣪(CompoundTag stack, int count) {
            this.stack = stack;
            this.count = count;
        }
    }

    record ㅤࣩࣶࣤ(List<ㅤࣣࣾࣽ.ㅤ࣯࣬ࣾ> teams, List<ㅤࣣࣾࣽ.ㅤࣺࣾࣴ> pending) {
        ㅤࣩࣶࣤ(List<ㅤࣣࣾࣽ.ㅤ࣯࣬ࣾ> teams, List<ㅤࣣࣾࣽ.ㅤࣺࣾࣴ> pending) {
            this.teams = teams;
            this.pending = pending;
        }
    }

    record ㅤࣩࣻࣤ(UUID player, List<String> rewards) {
        ㅤࣩࣻࣤ(UUID player, List<String> rewards) {
            this.player = player;
            this.rewards = rewards;
        }
    }

    record ㅤ࣯࣬ࣾ(UUID team, boolean locked, boolean rewardsBlocked, List<ㅤࣣࣾࣽ.ㅤ࣯ࣩࣥ> progress, List<ㅤࣣࣾࣽ.ㅤ࣯ࣩࣥ> started, List<ㅤࣣࣾࣽ.ㅤ࣯ࣩࣥ> completed, List<ㅤࣣࣾࣽ.ㅤ࣯ࣩࣥ> completionCounts, List<ㅤࣣࣾࣽ.ㅤ࣯ࣩࣥ> cooldowns, List<String> teamClaimed, List<ㅤࣣࣾࣽ.ㅤࣩࣻࣤ> personalClaimed, List<ㅤࣣࣾࣽ.ㅤࣣࣵࣼ> players) {
        ㅤ࣯࣬ࣾ(UUID team, boolean locked, boolean rewardsBlocked, List<ㅤࣣࣾࣽ.ㅤ࣯ࣩࣥ> progress, List<ㅤࣣࣾࣽ.ㅤ࣯ࣩࣥ> started, List<ㅤࣣࣾࣽ.ㅤ࣯ࣩࣥ> completed, List<ㅤࣣࣾࣽ.ㅤ࣯ࣩࣥ> completionCounts, List<ㅤࣣࣾࣽ.ㅤ࣯ࣩࣥ> cooldowns, List<String> teamClaimed, List<ㅤࣣࣾࣽ.ㅤࣩࣻࣤ> personalClaimed, List<ㅤࣣࣾࣽ.ㅤࣣࣵࣼ> players) {
            this.team = team;
            this.locked = locked;
            this.rewardsBlocked = rewardsBlocked;
            this.progress = progress;
            this.started = started;
            this.completed = completed;
            this.completionCounts = completionCounts;
            this.cooldowns = cooldowns;
            this.teamClaimed = teamClaimed;
            this.personalClaimed = personalClaimed;
            this.players = players;
        }
    }

    record ㅤ࣯ࣩࣥ(String key, long value) {
        ㅤ࣯ࣩࣥ(String key, long value) {
            this.key = key;
            this.value = value;
        }
    }

    record ㅤࣣࣵࣼ(UUID player, boolean autoPin, List<String> pinned) {
        ㅤࣣࣵࣼ(UUID player, boolean autoPin, List<String> pinned) {
            this.player = player;
            this.autoPin = autoPin;
            this.pinned = pinned;
        }
    }

    record ㅤࣩࣸࣻ(ㅤࣣࣾࣽ.ㅤࣩࣶࣤ file, QuestLedger.ㅤࣩࣸࣻ anchor) {
        ㅤࣩࣸࣻ(ㅤࣣࣾࣽ.ㅤࣩࣶࣤ file, QuestLedger.ㅤࣩࣸࣻ anchor) {
            this.file = file;
            this.anchor = anchor;
        }
    }

    record ㅤࣺࣾࣴ(UUID player, List<ㅤࣣࣾࣽ.ㅤ࣮ࣤ࣪> items) {
        ㅤࣺࣾࣴ(UUID player, List<ㅤࣣࣾࣽ.ㅤ࣮ࣤ࣪> items) {
            this.player = player;
            this.items = items;
        }
    }
}
