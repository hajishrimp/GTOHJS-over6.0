package com.gtolib;

import com.gto.fastcollection.fastutil.O2OOpenCacheHashMap;
import com.gtolib.api.quest.Quest;
import com.gtolib.api.quest.QuestBook;
import com.gtolib.api.quest.QuestObject;
import com.gtolib.api.quest.reward.Reward;
import com.gtolib.api.quest.task.Task;
import com.gtolib.api.rule.RulePreset;
import it.unimi.dsi.fastutil.ints.Int2IntOpenHashMap;
import it.unimi.dsi.fastutil.ints.Int2LongOpenHashMap;
import it.unimi.dsi.fastutil.ints.IntIterator;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import it.unimi.dsi.fastutil.objects.ObjectList;
import it.unimi.dsi.fastutil.objects.Object2ObjectMap.Entry;
import java.util.BitSet;
import java.util.UUID;
import net.minecraft.Util;
import org.jetbrains.annotations.Nullable;

public final class ㅤࣱࣤࣸ {
    private final UUID ㅤ࣭ࣩࣶ;
    boolean ㅤࣦࣵࣥ;
    boolean ㅤࣺ࣬ࣾ;
    final long[] ㅤ࣮࣭ࣺ;
    final long[] ㅤࣦࣨࣻ;
    final long[] ㅤ࣯ࣴ࣪;
    final Int2IntOpenHashMap ㅤࣱࣳࣥ = new Int2IntOpenHashMap();
    final Int2LongOpenHashMap ㅤࣥࣼࣷ = new Int2LongOpenHashMap();
    final BitSet ㅤࣹࣳࣷ;
    final O2OOpenCacheHashMap<UUID, BitSet> ㅤࣲ࣯ࣣ = new O2OOpenCacheHashMap();
    final O2OOpenCacheHashMap<UUID, ㅤࣲ࣭ࣵ> ㅤࣲࣦࣻ = new O2OOpenCacheHashMap();
    int ㅤ࣭ࣤࣳ;
    @Nullable
    private RulePreset ㅤࣹࣦ࣪;
    ㅤࣱࣱ࣬.ㅤࣩࣸࣻ ㅤࣰࣥࣳ;

    public ㅤࣱࣤࣸ(UUID var1) {
        this.ㅤ࣭ࣩࣶ = var1;
        this.ㅤ࣮࣭ࣺ = new long[QuestBook.ㅤࣹࣳࣷ().size()];
        this.ㅤࣦࣨࣻ = new long[QuestBook.ㅤ࣭ࣤࣳ()];
        this.ㅤ࣯ࣴ࣪ = new long[QuestBook.ㅤ࣭ࣤࣳ()];
        this.ㅤࣹࣳࣷ = new BitSet(QuestBook.ㅤࣲ࣯ࣣ().size());
    }

    public UUID ㅤࣦࣵࣥ() {
        return this.ㅤ࣭ࣩࣶ;
    }

    public boolean ㅤࣺ࣬ࣾ() {
        return this.ㅤࣦࣵࣥ;
    }

    public boolean ㅤ࣮࣭ࣺ() {
        return this.ㅤࣺ࣬ࣾ;
    }

    public long ㅤࣦࣵࣥ(Task var1) {
        return this.ㅤ࣮࣭ࣺ[var1.ㅤࣲࣵࣴ()];
    }

    public long ㅤࣦࣵࣥ(int var1) {
        return this.ㅤ࣮࣭ࣺ[var1];
    }

    public boolean ㅤࣦࣵࣥ(QuestObject var1) {
        return this.ㅤࣦࣨࣻ[var1.ㅤࣴ࣫ࣧ()] != 0L;
    }

    public boolean ㅤࣺ࣬ࣾ(QuestObject var1) {
        return this.ㅤ࣯ࣴ࣪[var1.ㅤࣴ࣫ࣧ()] != 0L;
    }

    public boolean ㅤࣺ࣬ࣾ(int var1) {
        return this.ㅤࣦࣨࣻ[var1] != 0L;
    }

    public boolean ㅤ࣮࣭ࣺ(int var1) {
        return this.ㅤ࣯ࣴ࣪[var1] != 0L;
    }

    public long ㅤ࣮࣭ࣺ(QuestObject var1) {
        return this.ㅤࣦࣨࣻ[var1.ㅤࣴ࣫ࣧ()];
    }

    public long ㅤࣦࣨࣻ(QuestObject var1) {
        return this.ㅤ࣯ࣴ࣪[var1.ㅤࣴ࣫ࣧ()];
    }

    public int ㅤࣦࣵࣥ(Quest var1) {
        return this.ㅤࣱࣳࣥ.get(var1.ㅤࣲࣵࣴ());
    }

    public long ㅤࣺ࣬ࣾ(Quest var1) {
        return this.ㅤࣥࣼࣷ.get(var1.ㅤࣲࣵࣴ());
    }

    public boolean ㅤࣦࣵࣥ(UUID var1, Reward var2) {
        BitSet var3;
        return var2.ㅤࣲ࣮ࣤ() ? this.ㅤࣹࣳࣷ.get(var2.ㅤࣲࣵࣴ()) : (var3 = (BitSet)this.ㅤࣲ࣯ࣣ.get(var1)) != null && var3.get(var2.ㅤࣲࣵࣴ());
    }

    public boolean ㅤࣦࣨࣻ(int var1) {
        return this.ㅤࣹࣳࣷ.get(var1);
    }

    public boolean ㅤࣦࣵࣥ(UUID var1, int var2) {
        BitSet var3;
        return (var3 = (BitSet)this.ㅤࣲ࣯ࣣ.get(var1)) != null && var3.get(var2);
    }

    public ㅤࣲ࣭ࣵ ㅤࣦࣵࣥ(UUID var1) {
        ㅤࣲ࣭ࣵ var2;
        return (var2 = (ㅤࣲ࣭ࣵ)this.ㅤࣲࣦࣻ.get(var1)) == null ? ㅤࣲ࣭ࣵ.ㅤࣦࣵࣥ : var2;
    }

    public BitSet ㅤࣦࣨࣻ() {
        return this.ㅤࣹࣳࣷ;
    }

    public O2OOpenCacheHashMap<UUID, BitSet> ㅤ࣯ࣴ࣪() {
        return this.ㅤࣲ࣯ࣣ;
    }

    public O2OOpenCacheHashMap<UUID, ㅤࣲ࣭ࣵ> ㅤࣱࣳࣥ() {
        return this.ㅤࣲࣦࣻ;
    }

    public Int2IntOpenHashMap ㅤࣥࣼࣷ() {
        return this.ㅤࣱࣳࣥ;
    }

    public Int2LongOpenHashMap ㅤࣹࣳࣷ() {
        return this.ㅤࣥࣼࣷ;
    }

    @Nullable
    public RulePreset ㅤࣲ࣯ࣣ() {
        return this.ㅤࣹࣦ࣪;
    }

    public void ㅤࣦࣵࣥ(@Nullable RulePreset var1) {
        if (this.ㅤࣹࣦ࣪ != var1) {
            this.ㅤࣹࣦ࣪ = var1;
            this.ㅤ࣭ࣤࣳ++;
        }
    }

    public int ㅤࣲࣦࣻ() {
        return this.ㅤ࣭ࣤࣳ;
    }

    public void ㅤࣦࣵࣥ(ㅤ࣮ࣣ࣪ var1) {
        int var2 = var1.ㅤࣺ࣬ࣾ();
        switch (var1.ㅤࣦࣵࣥ()) {
            case 0:
                this.ㅤ࣮࣭ࣺ[var2] = var1.ㅤ࣮࣭ࣺ();
                break;
            case 1:
                this.ㅤࣦࣨࣻ[var2] = var1.ㅤ࣮࣭ࣺ() == 0L ? 1L : var1.ㅤ࣮࣭ࣺ();
                break;
            case 2:
                this.ㅤ࣯ࣴ࣪[var2] = var1.ㅤ࣮࣭ࣺ() == 0L ? 1L : var1.ㅤ࣮࣭ࣺ();
                break;
            case 3:
                this.ㅤࣦࣨࣻ[var2] = 0L;
                break;
            case 4:
                this.ㅤ࣯ࣴ࣪[var2] = 0L;
                break;
            case 5:
                this.ㅤࣦࣵࣥ(var1.ㅤ࣯ࣴ࣪(), true).set(var2);
                break;
            case 6:
                BitSet var5;
                if ((var5 = this.ㅤࣦࣵࣥ(var1.ㅤ࣯ࣴ࣪(), false)) != null) {
                    var5.clear(var2);
                    if (var5 != this.ㅤࣹࣳࣷ && var5.isEmpty()) {
                        this.ㅤࣲ࣯ࣣ.remove(var1.ㅤ࣯ࣴ࣪());
                    }
                }
                break;
            case 7:
                if (var1.ㅤ࣮࣭ࣺ() <= 0L) {
                    this.ㅤࣱࣳࣥ.remove(var2);
                } else {
                    this.ㅤࣱࣳࣥ.put(var2, (int)var1.ㅤ࣮࣭ࣺ());
                }
                break;
            case 8:
                if (var1.ㅤ࣮࣭ࣺ() == 0L) {
                    this.ㅤࣥࣼࣷ.remove(var2);
                } else {
                    this.ㅤࣥࣼࣷ.put(var2, var1.ㅤ࣮࣭ࣺ());
                }
                break;
            case 9:
                this.ㅤࣦࣵࣥ = var1.ㅤࣦࣨࣻ();
                break;
            case 10:
                this.ㅤࣺ࣬ࣾ = var1.ㅤࣦࣨࣻ();
                break;
            case 11:
                ㅤࣲ࣭ࣵ var4 = this.ㅤࣺ࣬ࣾ(var1.ㅤ࣯ࣴ࣪());
                if (var1.ㅤࣦࣨࣻ()) {
                    var4.ㅤ࣮࣭ࣺ.add(var2);
                } else {
                    var4.ㅤ࣮࣭ࣺ.remove(var2);
                }

                if (var4.ㅤࣦࣨࣻ()) {
                    this.ㅤࣲࣦࣻ.remove(var1.ㅤ࣯ࣴ࣪());
                }
                break;
            case 12:
                ㅤࣲ࣭ࣵ var3;
                (var3 = this.ㅤࣺ࣬ࣾ(var1.ㅤ࣯ࣴ࣪())).ㅤࣺ࣬ࣾ = var1.ㅤࣦࣨࣻ();
                if (var3.ㅤࣦࣨࣻ()) {
                    this.ㅤࣲࣦࣻ.remove(var1.ㅤ࣯ࣴ࣪());
                }
                break;
            default:
                throw new IllegalArgumentException("Unknown quest op type " + var1.ㅤࣦࣵࣥ());
        }

        this.ㅤ࣭ࣤࣳ++;
    }

    private BitSet ㅤࣦࣵࣥ(UUID var1, boolean var2) {
        if (var1 != null && !Util.NIL_UUID.equals(var1)) {
            BitSet var3;
            if ((var3 = (BitSet)this.ㅤࣲ࣯ࣣ.get(var1)) == null && var2) {
                var3 = new BitSet();
                this.ㅤࣲ࣯ࣣ.put(var1, var3);
            }

            return var3;
        } else {
            return this.ㅤࣹࣳࣷ;
        }
    }

    private ㅤࣲ࣭ࣵ ㅤࣺ࣬ࣾ(UUID var1) {
        ㅤࣲ࣭ࣵ var2;
        if ((var2 = (ㅤࣲ࣭ࣵ)this.ㅤࣲࣦࣻ.get(var1)) == null) {
            var2 = new ㅤࣲ࣭ࣵ(var1);
            this.ㅤࣲࣦࣻ.put(var1, var2);
        }

        return var2;
    }

    public ObjectList<ㅤ࣮ࣣ࣪> ㅤ࣭ࣤࣳ() {
        ObjectArrayList var1 = new ObjectArrayList();

        for (int var2 = 0; var2 < this.ㅤ࣮࣭ࣺ.length; var2++) {
            if (this.ㅤ࣮࣭ࣺ[var2] != 0L) {
                var1.add(ㅤ࣮ࣣ࣪.ㅤࣦࣵࣥ(var2, this.ㅤ࣮࣭ࣺ[var2]));
            }
        }

        for (int var6 = 0; var6 < this.ㅤࣦࣨࣻ.length; var6++) {
            if (this.ㅤࣦࣨࣻ[var6] != 0L) {
                var1.add(ㅤ࣮ࣣ࣪.ㅤࣺ࣬ࣾ(var6, this.ㅤࣦࣨࣻ[var6]));
            }

            if (this.ㅤ࣯ࣴ࣪[var6] != 0L) {
                var1.add(ㅤ࣮ࣣ࣪.ㅤ࣮࣭ࣺ(var6, this.ㅤ࣯ࣴ࣪[var6]));
            }
        }

        for (int var7 = this.ㅤࣹࣳࣷ.nextSetBit(0); var7 >= 0; var7 = this.ㅤࣹࣳࣷ.nextSetBit(var7 + 1)) {
            var1.add(ㅤ࣮ࣣ࣪.ㅤࣦࣵࣥ(Util.NIL_UUID, var7));
        }

        ObjectIterator var8 = this.ㅤࣲ࣯ࣣ.object2ObjectEntrySet().fastIterator();

        BitSet var4;
        while (var8.hasNext()) {
            Entry var3;
            for (int var5 = (var4 = (BitSet)(var3 = (Entry)var8.next()).getValue()).nextSetBit(0); var5 >= 0; var5 = var4.nextSetBit(var5 + 1)) {
                var1.add(ㅤ࣮ࣣ࣪.ㅤࣦࣵࣥ((UUID)var3.getKey(), var5));
            }
        }

        var8 = this.ㅤࣲࣦࣻ.object2ObjectEntrySet().fastIterator();

        while (var8.hasNext()) {
            ㅤࣦࣵࣥ(var1, (ㅤࣲ࣭ࣵ)((Entry)var8.next()).getValue());
        }

        if (this.ㅤࣦࣵࣥ) {
            var1.add(ㅤ࣮ࣣ࣪.ㅤࣦࣵࣥ(true));
        }

        if (this.ㅤࣺ࣬ࣾ) {
            var1.add(ㅤ࣮ࣣ࣪.ㅤࣺ࣬ࣾ(true));
        }

        return var1;
    }

    public ObjectList<ㅤ࣮ࣣ࣪> ㅤࣦࣵࣥ(ㅤࣱࣤࣸ var1) {
        ObjectArrayList var2 = new ObjectArrayList();

        for (int var3 = 0; var3 < this.ㅤ࣮࣭ࣺ.length; var3++) {
            if (var1.ㅤ࣮࣭ࣺ[var3] > this.ㅤ࣮࣭ࣺ[var3]) {
                var2.add(ㅤ࣮ࣣ࣪.ㅤࣦࣵࣥ(var3, var1.ㅤ࣮࣭ࣺ[var3]));
            }
        }

        for (int var8 = 0; var8 < this.ㅤࣦࣨࣻ.length; var8++) {
            if (this.ㅤࣦࣨࣻ[var8] == 0L && var1.ㅤࣦࣨࣻ[var8] != 0L) {
                var2.add(ㅤ࣮ࣣ࣪.ㅤࣺ࣬ࣾ(var8, var1.ㅤࣦࣨࣻ[var8]));
            }

            if (this.ㅤ࣯ࣴ࣪[var8] == 0L && var1.ㅤ࣯ࣴ࣪[var8] != 0L) {
                var2.add(ㅤ࣮ࣣ࣪.ㅤ࣮࣭ࣺ(var8, var1.ㅤ࣯ࣴ࣪[var8]));
            }
        }

        for (int var9 = var1.ㅤࣹࣳࣷ.nextSetBit(0); var9 >= 0; var9 = var1.ㅤࣹࣳࣷ.nextSetBit(var9 + 1)) {
            if (!this.ㅤࣹࣳࣷ.get(var9)) {
                var2.add(ㅤ࣮ࣣ࣪.ㅤࣦࣵࣥ(Util.NIL_UUID, var9));
            }
        }

        ObjectIterator var10 = var1.ㅤࣲ࣯ࣣ.object2ObjectEntrySet().fastIterator();

        while (var10.hasNext()) {
            Entry var4 = (Entry)var10.next();
            BitSet var5 = (BitSet)this.ㅤࣲ࣯ࣣ.get(var4.getKey());

            BitSet var6;
            for (int var7 = (var6 = (BitSet)var4.getValue()).nextSetBit(0); var7 >= 0; var7 = var6.nextSetBit(var7 + 1)) {
                if (var5 == null || !var5.get(var7)) {
                    var2.add(ㅤ࣮ࣣ࣪.ㅤࣦࣵࣥ((UUID)var4.getKey(), var7));
                }
            }
        }

        var10 = var1.ㅤࣲࣦࣻ.object2ObjectEntrySet().fastIterator();

        while (var10.hasNext()) {
            Entry var12 = (Entry)var10.next();
            if (!this.ㅤࣲࣦࣻ.containsKey(var12.getKey())) {
                ㅤࣦࣵࣥ(var2, (ㅤࣲ࣭ࣵ)var12.getValue());
            }
        }

        return var2;
    }

    public ObjectList<ㅤ࣮ࣣ࣪> ㅤࣦࣵࣥ(ㅤࣱࣤࣸ var1, UUID var2) {
        ObjectArrayList var3 = new ObjectArrayList();
        BitSet var6;
        if ((var6 = (BitSet)var1.ㅤࣲ࣯ࣣ.get(var2)) == null) {
            return var3;
        }

        BitSet var4 = (BitSet)this.ㅤࣲ࣯ࣣ.get(var2);

        for (int var5 = var6.nextSetBit(0); var5 >= 0; var5 = var6.nextSetBit(var5 + 1)) {
            if (var4 == null || !var4.get(var5)) {
                var3.add(ㅤ࣮ࣣ࣪.ㅤࣦࣵࣥ(var2, var5));
            }
        }

        return var3;
    }

    private static void ㅤࣦࣵࣥ(ObjectArrayList<ㅤ࣮ࣣ࣪> var0, ㅤࣲ࣭ࣵ var1) {
        UUID var2 = var1.ㅤࣦࣵࣥ();
        IntIterator var3 = var1.ㅤ࣮࣭ࣺ.iterator();

        while (var3.hasNext()) {
            var0.add(ㅤ࣮ࣣ࣪.ㅤࣦࣵࣥ(var2, var3.nextInt(), true));
        }

        if (var1.ㅤࣺ࣬ࣾ) {
            var0.add(ㅤ࣮ࣣ࣪.ㅤࣦࣵࣥ(var2, true));
        }
    }
}
