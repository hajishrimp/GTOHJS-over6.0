package com.gtolib.api.beam;

import com.gtolib.ㅤ࣭࣫ࣤ;
import com.gtolib.ㅤࣰ࣯ࣼ;
import com.gtolib.ㅤࣲࣣࣼ;
import com.gtolib.ㅤࣻࣳࣵ;
import com.gtolib.ㅤࣺࣽ࣪;
import com.gtolib.api.network.NetworkPack;
import com.gtolib.api.scope.GTOScopes;
import com.suried.gtoutils.level.LevelStore;
import com.suried.gtoutils.schedule.Cadence;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.ints.IntArrayList;
import it.unimi.dsi.fastutil.ints.IntIterator;
import it.unimi.dsi.fastutil.ints.IntLinkedOpenHashSet;
import it.unimi.dsi.fastutil.ints.IntOpenHashSet;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap.Entry;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.longs.LongIterator;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap;
import it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.level.ChunkEvent.Load;
import net.minecraftforge.event.level.ChunkEvent.Unload;
import net.minecraftforge.event.level.ChunkWatchEvent.UnWatch;
import net.minecraftforge.event.level.ChunkWatchEvent.Watch;
import org.jetbrains.annotations.Nullable;

public final class BeamManager {
    public static final int ㅤࣦࣵࣥ = 5;
    private static final byte ㅤࣺ࣬ࣾ = 0;
    private static final byte ㅤ࣮࣭ࣺ = 1;
    private static final int ㅤࣦࣨࣻ = 1048576;
    private static final LevelStore<BeamManager> ㅤ࣯ࣴ࣪ = LevelStore.createWithLevel(BeamManager::new);
    private static boolean ㅤࣱࣳࣥ;
    private static final NetworkPack ㅤࣥࣼࣷ = NetworkPack.registerS2C(
        "rayBeamManagerSync", (var0, var1) -> ((BeamManager.ㅤ࣯ࣩࣥ)var0[1]).ㅤࣦࣵࣥ(var1), BeamManager::ㅤࣦࣵࣥ
    );
    private final Level ㅤࣹࣳࣷ;
    private final Int2ObjectOpenHashMap<Beam> ㅤࣲ࣯ࣣ = new Int2ObjectOpenHashMap();
    private final Reference2IntOpenHashMap<Beam> ㅤࣲࣦࣻ = new Reference2IntOpenHashMap();
    private final Long2ObjectOpenHashMap<IntOpenHashSet> ㅤ࣭ࣤࣳ = new Long2ObjectOpenHashMap();
    private final Int2ObjectOpenHashMap<LongOpenHashSet> ㅤࣰࣥࣳ = new Int2ObjectOpenHashMap();
    private final Int2ObjectOpenHashMap<ReferenceOpenHashSet<ServerPlayer>> ㅤ࣭ࣩࣶ = new Int2ObjectOpenHashMap();
    private final IntOpenHashSet ㅤࣹࣦ࣪ = new IntOpenHashSet();
    private final IntLinkedOpenHashSet ㅤࣲࣶࣥ = new IntLinkedOpenHashSet();
    private final Int2ObjectOpenHashMap<Beam> ㅤࣩࣴࣻ = new Int2ObjectOpenHashMap();
    private final IntOpenHashSet ㅤ࣮ࣽࣨ = new IntOpenHashSet();
    private final LongOpenHashSet ㅤࣹ࣪ࣵ = new LongOpenHashSet();
    private final ㅤࣺࣽ࣪ ㅤ࣫ࣼࣴ;
    private final ㅤࣻࣳࣵ ㅤࣱࣾࣧ = new ㅤࣻࣳࣵ();
    private ㅤࣲࣣࣼ ㅤࣰࣶࣷ = new ㅤࣲࣣࣼ(new ObjectArrayList());
    private boolean ㅤࣩ࣭ࣨ;
    private boolean ㅤ࣬ࣾࣨ;
    private int ㅤࣲ࣮ࣤ = 1;
    private long ㅤࣶࣵࣤ;
    private long ㅤࣲࣦࣵ = -1L;

    private BeamManager(Level var1) {
        this.ㅤࣹࣳࣷ = var1;
        this.ㅤ࣫ࣼࣴ = new ㅤࣰ࣯ࣼ(var1, this.ㅤࣹ࣪ࣵ);
        this.ㅤࣲࣦࣻ.defaultReturnValue(-1);
    }

    public static void ㅤࣦࣵࣥ() {
        if (!ㅤࣱࣳࣥ) {
            ㅤࣱࣳࣥ = true;
            MinecraftForge.EVENT_BUS.addListener(BeamManager::ㅤࣦࣵࣥ);
            MinecraftForge.EVENT_BUS.addListener(BeamManager::ㅤࣦࣵࣥ);
            MinecraftForge.EVENT_BUS.addListener(BeamManager::ㅤࣦࣵࣥ);
            MinecraftForge.EVENT_BUS.addListener(BeamManager::ㅤࣦࣵࣥ);
        }
    }

    public static BeamManager get(Level var0) {
        return (BeamManager)ㅤ࣯ࣴ࣪.get(var0);
    }

    @Nullable
    public static BeamManager getIfPresent(Level var0) {
        return (BeamManager)ㅤ࣯ࣴ࣪.getIfPresent(var0);
    }

    public Level ㅤࣺ࣬ࣾ() {
        return this.ㅤࣹࣳࣷ;
    }

    public Collection<Beam> ㅤ࣮࣭ࣺ() {
        return this.ㅤࣲ࣯ࣣ.values();
    }

    @Nullable
    public Beam ㅤࣦࣵࣥ(int var1) {
        return (Beam)this.ㅤࣲ࣯ࣣ.get(var1);
    }

    public int ㅤࣦࣵࣥ(Beam var1) {
        int var2;
        if ((var2 = this.ㅤࣲࣦࣻ.getInt(var1)) >= 0) {
            return var2;
        }

        var2 = this.ㅤࣲ࣮ࣤ++;
        this.ㅤࣲ࣯ࣣ.put(var2, var1);
        this.ㅤࣲࣦࣻ.put(var1, var2);
        this.ㅤࣲࣶࣥ.add(var2);
        this.ㅤࣩ࣭ࣨ = true;
        return var2;
    }

    public void ㅤࣦࣵࣥ(int var1, Beam var2) {
        Beam var3;
        if ((var3 = (Beam)this.ㅤࣲ࣯ࣣ.get(var1)) == null) {
            throw new IllegalArgumentException("Unknown optical source");
        }

        boolean var4 = !var3.ㅤࣺ࣬ࣾ(var2);
        var3.ㅤࣦࣵࣥ(var2);
        if (var4) {
            this.ㅤࣦࣨࣻ(var1);
        } else {
            this.ㅤ࣮࣭ࣺ(var1);
        }
    }

    public void ㅤࣺ࣬ࣾ(int var1, Beam var2) {
        this.ㅤࣦࣵࣥ(var1, var2);
        this.ㅤࣦࣨࣻ(var1);
    }

    public boolean ㅤࣺ࣬ࣾ(int var1) {
        Beam var2;
        if ((var2 = (Beam)this.ㅤࣲ࣯ࣣ.remove(var1)) == null) {
            return false;
        }

        this.ㅤ࣮࣭ࣺ(var2);
        this.ㅤ࣯ࣴ࣪(var1);
        this.ㅤࣲࣦࣻ.removeInt(var2);
        this.ㅤࣹࣦ࣪.remove(var1);
        this.ㅤࣲࣶࣥ.remove(var1);
        this.ㅤࣩ࣭ࣨ = true;
        this.ㅤࣱࣳࣥ(var1);
        return true;
    }

    public boolean ㅤࣺ࣬ࣾ(Beam var1) {
        int var2;
        return (var2 = this.ㅤࣲࣦࣻ.getInt(var1)) >= 0 && this.ㅤࣺ࣬ࣾ(var2);
    }

    public void ㅤ࣮࣭ࣺ(int var1) {
        if (this.ㅤࣲ࣯ࣣ.containsKey(var1)) {
            this.ㅤࣹࣦ࣪.add(var1);
        }
    }

    public void ㅤࣦࣨࣻ(int var1) {
        Beam var2;
        if ((var2 = (Beam)this.ㅤࣲ࣯ࣣ.get(var1)) != null) {
            this.ㅤ࣮࣭ࣺ(var2);
            var2.ㅤ࣯ࣴ࣪();
            this.ㅤࣲࣶࣥ.add(var1);
        }
    }

    private void ㅤ࣮࣭ࣺ(Beam var1) {
        ObjectArrayList var5 = this.ㅤࣰࣶࣷ.ㅤࣺ࣬ࣾ(var1);

        for (int var2 = 0; var2 < var5.size(); var2++) {
            Beam var3 = (Beam)var5.get(var2);
            int var4;
            if ((var4 = this.ㅤࣲࣦࣻ.getInt(var3)) >= 0 && this.ㅤࣲ࣯ࣣ.containsKey(var4)) {
                this.ㅤࣦࣨࣻ(var4, var3);
            }
        }
    }

    public static void ㅤࣦࣵࣥ(Level var0, BlockPos var1) {
        BeamManager var2;
        if ((var2 = getIfPresent(var0)) != null && !var0.isClientSide()) {
            var2.ㅤࣦࣵࣥ(var1, false);
        }
    }

    public static void ㅤࣺ࣬ࣾ(Level var0, BlockPos var1) {
        BeamManager var2;
        if ((var2 = getIfPresent(var0)) != null && !var0.isClientSide()) {
            var2.ㅤࣦࣵࣥ(var1, true);
        }
    }

    public static void ㅤ࣮࣭ࣺ(Level var0, BlockPos var1) {
        ㅤࣺ࣬ࣾ(var0, var1);
    }

    private void ㅤࣦࣵࣥ(BlockPos var1, boolean var2) {
        IntOpenHashSet var3;
        if ((var3 = (IntOpenHashSet)this.ㅤ࣭ࣤࣳ.get(ChunkPos.asLong(var1))) != null) {
            long var4 = var1.asLong();
            IntIterator var7 = var3.iterator();

            while (var7.hasNext()) {
                int var8 = var7.nextInt();
                Beam var6;
                if ((var6 = (Beam)this.ㅤࣲ࣯ࣣ.get(var8)) != null && ㅤࣦࣵࣥ(var6, var4)) {
                    if (var2) {
                        this.ㅤࣦࣨࣻ(var8);
                    } else {
                        this.ㅤ࣮࣭ࣺ(var8);
                    }
                }
            }
        }
    }

    private static boolean ㅤࣦࣵࣥ(Beam var0, long var1) {
        BeamNode var3;
        if (BlockPos.asLong(Mth.floor((var3 = var0.ㅤࣦࣵࣥ()).ㅤࣦࣵࣥ), Mth.floor(var3.ㅤࣺ࣬ࣾ), Mth.floor(var3.ㅤ࣮࣭ࣺ)) == var1) {
            return true;
        }

        for (int var4 = 0; var4 < var0.ㅤࣺ࣬ࣾ().size(); var4++) {
            if (((ㅤ࣭࣫ࣤ)var0.ㅤࣺ࣬ࣾ().get(var4)).ㅤ࣯ࣴ࣪.contains(var1)) {
                return true;
            }
        }

        return false;
    }

    private void ㅤࣦࣵࣥ(long var1) {
        IntOpenHashSet var3;
        if ((var3 = (IntOpenHashSet)this.ㅤ࣭ࣤࣳ.get(var1)) != null) {
            IntIterator var4 = var3.iterator();

            while (var4.hasNext()) {
                this.ㅤࣦࣨࣻ(var4.nextInt());
            }
        }
    }

    private void ㅤ࣯ࣴ࣪() {
        if (this.ㅤࣹࣳࣷ.getGameTime() % 5L == 0L) {
            if (!this.ㅤࣲࣶࣥ.isEmpty()) {
                int[] var1 = this.ㅤࣲࣶࣥ.toIntArray();
                int var2 = 0;
                int[] var3 = var1;
                int var4 = var1.length;

                for (int var5 = 0; var5 < var4; var5++) {
                    int var6 = var3[var5];
                    if (var2 >= 65536) {
                        break;
                    }

                    this.ㅤࣲࣶࣥ.remove(var6);
                    Beam var7;
                    if ((var7 = (Beam)this.ㅤࣲ࣯ࣣ.get(var6)) != null) {
                        this.ㅤ࣯ࣴ࣪(var6);
                        var7.ㅤࣦࣵࣥ(this.ㅤ࣫ࣼࣴ);
                        var2 += var7.ㅤࣱࣳࣥ();
                        this.ㅤ࣮࣭ࣺ(var6, var7);
                        this.ㅤࣦࣨࣻ(var6, var7);
                    }
                }

                this.ㅤࣩ࣭ࣨ = true;
            }

            if (this.ㅤࣩ࣭ࣨ) {
                this.ㅤࣩ࣭ࣨ = false;
                int[] var8;
                Arrays.sort(var8 = this.ㅤࣲ࣯ࣣ.keySet().toIntArray());
                ObjectArrayList var11 = new ObjectArrayList(var8.length);
                int[] var14 = var8;
                int var16 = var8.length;

                for (int var18 = 0; var18 < var16; var18++) {
                    int var20 = var14[var18];
                    var11.add((Beam)this.ㅤࣲ࣯ࣣ.get(var20));
                }

                this.ㅤࣰࣶࣷ = new ㅤࣲࣣࣼ(var11);
                var14 = var8;
                var16 = var8.length;

                for (int var19 = 0; var19 < var16; var19++) {
                    int var21 = var14[var19];
                    this.ㅤࣦࣨࣻ(var21, (Beam)this.ㅤࣲ࣯ࣣ.get(var21));
                }
            }

            IntIterator var9 = this.ㅤࣹࣦ࣪.iterator();

            while (var9.hasNext()) {
                Beam var12;
                if ((var12 = (Beam)this.ㅤࣲ࣯ࣣ.get(var9.nextInt())) != null) {
                    this.ㅤࣰࣶࣷ.ㅤࣦࣵࣥ(var12);
                }
            }

            this.ㅤࣹࣦ࣪.clear();
            this.ㅤࣰࣶࣷ.ㅤࣦࣵࣥ(this.ㅤࣱࣾࣧ);
            this.ㅤࣱࣾࣧ.ㅤࣦࣵࣥ();
            this.ㅤࣰࣶࣷ.ㅤࣦࣵࣥ();
            ObjectArrayList var10 = this.ㅤࣰࣶࣷ.ㅤࣺ࣬ࣾ();

            for (int var13 = 0; var13 < var10.size(); var13++) {
                this.ㅤࣦࣨࣻ(this.ㅤࣲࣦࣻ.getInt(var10.get(var13)), (Beam)var10.get(var13));
            }
        }
    }

    private void ㅤ࣮࣭ࣺ(int var1, Beam var2) {
        LongOpenHashSet var3 = new LongOpenHashSet();
        BeamNode var4 = var2.ㅤࣦࣵࣥ();
        this.ㅤࣦࣵࣥ(var1, var3, ChunkPos.asLong(Mth.floor(var4.ㅤࣦࣵࣥ) >> 4, Mth.floor(var4.ㅤ࣮࣭ࣺ) >> 4));

        for (int var8 = 0; var8 < var2.ㅤࣺ࣬ࣾ().size(); var8++) {
            LongIterator var5 = ((ㅤ࣭࣫ࣤ)var2.ㅤࣺ࣬ࣾ().get(var8)).ㅤ࣯ࣴ࣪.iterator();

            while (var5.hasNext()) {
                long var6 = var5.nextLong();
                this.ㅤࣦࣵࣥ(var1, var3, ChunkPos.asLong(BlockPos.getX(var6) >> 4, BlockPos.getZ(var6) >> 4));
            }
        }

        this.ㅤࣰࣥࣳ.put(var1, var3);
    }

    private void ㅤࣦࣵࣥ(int var1, LongOpenHashSet var2, long var3) {
        if (var2.add(var3)) {
            ((IntOpenHashSet)this.ㅤ࣭ࣤࣳ.computeIfAbsent(var3, var0 -> new IntOpenHashSet())).add(var1);
        }
    }

    private void ㅤ࣯ࣴ࣪(int var1) {
        LongOpenHashSet var2;
        if ((var2 = (LongOpenHashSet)this.ㅤࣰࣥࣳ.remove(var1)) != null) {
            LongIterator var6 = var2.iterator();

            while (var6.hasNext()) {
                long var4 = var6.nextLong();
                IntOpenHashSet var3;
                if ((var3 = (IntOpenHashSet)this.ㅤ࣭ࣤࣳ.get(var4)) != null && var3.remove(var1) && var3.isEmpty()) {
                    this.ㅤ࣭ࣤࣳ.remove(var4);
                }
            }
        }
    }

    private void ㅤࣦࣨࣻ(int var1, Beam var2) {
        if (!this.ㅤࣹࣳࣷ.isClientSide()) {
            this.ㅤ࣮ࣽࣨ.remove(var1);
            this.ㅤࣩࣴࣻ.put(var1, var2);
            this.ㅤ࣬ࣾࣨ = true;
        }
    }

    private void ㅤࣱࣳࣥ(int var1) {
        if (!this.ㅤࣹࣳࣷ.isClientSide()) {
            this.ㅤࣩࣴࣻ.remove(var1);
            this.ㅤ࣮ࣽࣨ.add(var1);
            this.ㅤ࣬ࣾࣨ = true;
        }
    }

    private void ㅤࣱࣳࣥ() {
        if (this.ㅤ࣬ࣾࣨ) {
            Level var2 = this.ㅤࣹࣳࣷ;
            if (this.ㅤࣹࣳࣷ instanceof ServerLevel) {
                ServerLevel var1 = (ServerLevel)var2;
                this.ㅤ࣬ࣾࣨ = false;
                Reference2ObjectOpenHashMap var11 = new Reference2ObjectOpenHashMap();
                Reference2ObjectOpenHashMap var3 = new Reference2ObjectOpenHashMap();
                ObjectIterator var4 = this.ㅤࣩࣴࣻ.int2ObjectEntrySet().fastIterator();

                while (var4.hasNext()) {
                    Entry var5;
                    int var6 = (var5 = (Entry)var4.next()).getIntKey();
                    ReferenceOpenHashSet var7 = this.ㅤࣦࣵࣥ(var6, var1);
                    ReferenceOpenHashSet var8 = (ReferenceOpenHashSet)this.ㅤ࣭ࣩࣶ.computeIfAbsent(var6, var0 -> new ReferenceOpenHashSet());
                    ObjectIterator var9 = var7.iterator();

                    while (var9.hasNext()) {
                        ServerPlayer var10 = (ServerPlayer)var9.next();
                        var8.add(var10);
                        ((List)var11.computeIfAbsent(var10, var0 -> new ArrayList())).add(new BeamManager.ㅤࣩࣸࣻ(var6, (Beam)var5.getValue()));
                    }

                    var9 = var8.iterator();

                    while (var9.hasNext()) {
                        ServerPlayer var23 = (ServerPlayer)var9.next();
                        if (!var7.contains(var23)) {
                            var9.remove();
                            ((IntArrayList)var3.computeIfAbsent(var23, var0 -> new IntArrayList())).add(var6);
                        }
                    }
                }

                IntIterator var12 = this.ㅤ࣮ࣽࣨ.iterator();

                while (var12.hasNext()) {
                    int var14 = var12.nextInt();
                    ReferenceOpenHashSet var15;
                    if ((var15 = (ReferenceOpenHashSet)this.ㅤ࣭ࣩࣶ.remove(var14)) != null) {
                        ObjectIterator var17 = var15.iterator();

                        while (var17.hasNext()) {
                            ServerPlayer var19 = (ServerPlayer)var17.next();
                            ((IntArrayList)var3.computeIfAbsent(var19, var0 -> new IntArrayList())).add(var14);
                        }
                    }
                }

                if (!var11.isEmpty() || !var3.isEmpty()) {
                    long var13 = ++this.ㅤࣶࣵࣤ;
                    ReferenceOpenHashSet var16;
                    (var16 = new ReferenceOpenHashSet()).addAll(var11.keySet());
                    var16.addAll(var3.keySet());
                    ObjectIterator var18 = var16.iterator();

                    while (var18.hasNext()) {
                        ServerPlayer var20 = (ServerPlayer)var18.next();
                        List var22;
                        if ((var22 = (List)var11.get(var20)) == null) {
                            var22 = Collections.emptyList();
                        }

                        IntArrayList var24 = (IntArrayList)var3.get(var20);
                        ㅤࣥࣼࣷ.send(var20, new BeamManager.ㅤ࣯ࣩࣥ((byte)1, var13, var24 == null ? new int[0] : var24.toIntArray(), var22));
                    }
                }

                this.ㅤࣩࣴࣻ.clear();
                this.ㅤ࣮ࣽࣨ.clear();
                return;
            }
        }
    }

    private void ㅤࣦࣵࣥ(ServerPlayer var1) {
        List var2;
        for (BeamManager.ㅤࣩࣸࣻ var4 : var2 = this.ㅤࣥࣼࣷ()) {
            ((ReferenceOpenHashSet)this.ㅤ࣭ࣩࣶ.computeIfAbsent(var4.id(), var0 -> new ReferenceOpenHashSet())).add(var1);
        }

        ㅤࣥࣼࣷ.send(var1, new BeamManager.ㅤ࣯ࣩࣥ((byte)0, this.ㅤࣶࣵࣤ, new int[0], var2));
    }

    private ReferenceOpenHashSet<ServerPlayer> ㅤࣦࣵࣥ(int var1, ServerLevel var2) {
        ReferenceOpenHashSet var3 = new ReferenceOpenHashSet();
        LongOpenHashSet var4;
        if ((var4 = (LongOpenHashSet)this.ㅤࣰࣥࣳ.get(var1)) == null) {
            return var3;
        }

        LongIterator var5 = var4.iterator();

        while (var5.hasNext()) {
            var3.addAll(var2.getChunkSource().chunkMap.getPlayers(new ChunkPos(var5.nextLong()), false));
        }

        return var3;
    }

    private boolean ㅤࣦࣵࣥ(ServerPlayer var1, long var2, ServerLevel var4) {
        return var4.getChunkSource().chunkMap.getPlayers(new ChunkPos(var2), false).contains(var1);
    }

    private void ㅤࣦࣵࣥ(ServerPlayer var1, ChunkPos var2, boolean var3) {
        Level var5 = this.ㅤࣹࣳࣷ;
        if (this.ㅤࣹࣳࣷ instanceof ServerLevel) {
            ServerLevel var4 = (ServerLevel)var5;
            IntOpenHashSet var11;
            if ((var11 = (IntOpenHashSet)this.ㅤ࣭ࣤࣳ.get(var2.toLong())) != null) {
                ArrayList var10 = new ArrayList();
                IntArrayList var6 = new IntArrayList();
                IntIterator var12 = var11.iterator();

                while (var12.hasNext()) {
                    int var7 = var12.nextInt();
                    Beam var8;
                    if ((var8 = (Beam)this.ㅤࣲ࣯ࣣ.get(var7)) != null) {
                        ReferenceOpenHashSet var9 = (ReferenceOpenHashSet)this.ㅤ࣭ࣩࣶ.computeIfAbsent(var7, var0 -> new ReferenceOpenHashSet());
                        if (var3) {
                            if (var9.add(var1)) {
                                var10.add(new BeamManager.ㅤࣩࣸࣻ(var7, var8));
                            }
                        } else if (var9.contains(var1) && !this.ㅤࣦࣵࣥ(var1, var7, var4)) {
                            var9.remove(var1);
                            var6.add(var7);
                        }
                    }
                }

                if (!var10.isEmpty() || !var6.isEmpty()) {
                    ㅤࣥࣼࣷ.send(var1, new BeamManager.ㅤ࣯ࣩࣥ((byte)1, ++this.ㅤࣶࣵࣤ, var6.toIntArray(), var10));
                }
            }
        }
    }

    private boolean ㅤࣦࣵࣥ(ServerPlayer var1, int var2, ServerLevel var3) {
        LongOpenHashSet var4;
        if ((var4 = (LongOpenHashSet)this.ㅤࣰࣥࣳ.get(var2)) == null) {
            return false;
        }

        LongIterator var5 = var4.iterator();

        while (var5.hasNext()) {
            if (this.ㅤࣦࣵࣥ(var1, var5.nextLong(), var3)) {
                return true;
            }
        }

        return false;
    }

    private List<BeamManager.ㅤࣩࣸࣻ> ㅤࣥࣼࣷ() {
        ArrayList var1 = new ArrayList(this.ㅤࣲ࣯ࣣ.size());
        ObjectIterator var2 = this.ㅤࣲ࣯ࣣ.int2ObjectEntrySet().fastIterator();

        while (var2.hasNext()) {
            Entry var3 = (Entry)var2.next();
            var1.add(new BeamManager.ㅤࣩࣸࣻ(var3.getIntKey(), (Beam)var3.getValue()));
        }

        return var1;
    }

    private static void ㅤࣦࣵࣥ(Player var0, FriendlyByteBuf var1) {
        byte var2 = var1.readByte();
        long var3 = var1.readVarLong();
        int var5;
        if ((var5 = var1.readVarInt()) >= 0 && var5 <= 1048576) {
            int[] var6 = new int[var5];

            for (int var7 = 0; var7 < var5; var7++) {
                var6[var7] = var1.readVarInt();
            }

            int var14;
            if ((var14 = var1.readVarInt()) < 0 || var14 > 1048576) {
                throw new IllegalArgumentException("Invalid synchronized ray beam count: " + var14);
            }

            if (var0.level().isClientSide()) {
                BeamManager var9 = get(var0.level());
                if (var3 > var9.ㅤࣲࣦࣵ) {
                    if (var2 == 0) {
                        var9.ㅤࣹࣳࣷ();
                    } else if (var2 != 1) {
                        throw new IllegalArgumentException("Unknown ray beam sync operation: " + var2);
                    }

                    int[] var10 = var6;
                    var5 = var6.length;

                    for (int var13 = 0; var13 < var5; var13++) {
                        int var8 = var10[var13];
                        var9.ㅤࣲ࣯ࣣ.remove(var8);
                    }

                    for (int var11 = 0; var11 < var14; var11++) {
                        var9.ㅤࣲ࣯ࣣ.put(var1.readVarInt(), Beam.ㅤࣺ࣬ࣾ(var1));
                    }

                    var9.ㅤࣲࣦࣵ = var3;
                }
            }
        } else {
            throw new IllegalArgumentException("Invalid removed ray beam count: " + var5);
        }
    }

    private void ㅤࣹࣳࣷ() {
        this.ㅤࣲ࣯ࣣ.clear();
        this.ㅤࣲࣦࣻ.clear();
        this.ㅤ࣭ࣤࣳ.clear();
        this.ㅤࣰࣥࣳ.clear();
        this.ㅤ࣭ࣩࣶ.clear();
        this.ㅤࣹࣦ࣪.clear();
        this.ㅤࣲࣶࣥ.clear();
        this.ㅤࣩࣴࣻ.clear();
        this.ㅤ࣮ࣽࣨ.clear();
        this.ㅤ࣬ࣾࣨ = false;
    }

    public static void ㅤࣦࣨࣻ() {
        GTOScopes.LEVEL.install("beams", (var0, var1) -> var0.repeat(Cadence.every(1), () -> {
            BeamManager var1x;
            if ((var1x = getIfPresent(var1)) != null) {
                var1x.ㅤ࣯ࣴ࣪();
                var1x.ㅤࣱࣳࣥ();
            }
        }));
        GTOScopes.PRESENCE.install("beams", (var0, var1) -> {
            ServerLevel var2;
            get(var2 = var1.serverLevel()).ㅤࣦࣵࣥ(var1);
            var0.onDispose(() -> {
                BeamManager var2x;
                if ((var2x = getIfPresent(var2)) != null) {
                    var2x.ㅤࣺ࣬ࣾ(var1);
                }
            });
        });
    }

    private static void ㅤࣦࣵࣥ(Watch var0) {
        ServerPlayer var2;
        if ((var2 = var0.getPlayer()) instanceof ServerPlayer) {
            ServerPlayer var1 = var2;
            BeamManager var3;
            if ((var3 = getIfPresent(var0.getLevel())) != null) {
                var3.ㅤࣦࣵࣥ(var1, var0.getPos(), true);
            }
        }
    }

    private static void ㅤࣦࣵࣥ(UnWatch var0) {
        ServerPlayer var2;
        if ((var2 = var0.getPlayer()) instanceof ServerPlayer) {
            ServerPlayer var1 = var2;
            BeamManager var3;
            if ((var3 = getIfPresent(var0.getLevel())) != null) {
                var3.ㅤࣦࣵࣥ(var1, var0.getPos(), false);
            }
        }
    }

    private static void ㅤࣦࣵࣥ(Load var0) {
        LevelAccessor var1;
        ServerLevel var4;
        BeamManager var5;
        if ((var1 = var0.getLevel()) instanceof ServerLevel && (var5 = getIfPresent(var4 = (ServerLevel)var1)) != null) {
            long var2 = var0.getChunk().getPos().toLong();
            var5.ㅤࣹ࣪ࣵ.remove(var2);
            var5.ㅤࣦࣵࣥ(var2);
        }
    }

    private static void ㅤࣦࣵࣥ(Unload var0) {
        LevelAccessor var1;
        ServerLevel var4;
        BeamManager var5;
        if ((var1 = var0.getLevel()) instanceof ServerLevel && (var5 = getIfPresent(var4 = (ServerLevel)var1)) != null) {
            long var2 = var0.getChunk().getPos().toLong();
            var5.ㅤࣹ࣪ࣵ.add(var2);
            var5.ㅤࣦࣵࣥ(var2);
        }
    }

    private void ㅤࣺ࣬ࣾ(ServerPlayer var1) {
        ObjectIterator var2 = this.ㅤ࣭ࣩࣶ.values().iterator();

        while (var2.hasNext()) {
            ((ReferenceOpenHashSet)var2.next()).remove(var1);
        }
    }

    record ㅤ࣯ࣩࣥ(byte operation, long revision, int[] removedIds, List<BeamManager.ㅤࣩࣸࣻ> entries) {
        ㅤ࣯ࣩࣥ(byte operation, long revision, int[] removedIds, List<BeamManager.ㅤࣩࣸࣻ> entries) {
            this.operation = operation;
            this.revision = revision;
            this.removedIds = removedIds;
            this.entries = entries;
        }

        void ㅤࣦࣵࣥ(FriendlyByteBuf var1) {
            var1.writeByte(this.operation);
            var1.writeVarLong(this.revision);
            var1.writeVarInt(this.removedIds.length);
            int[] var2 = this.removedIds;
            int var3 = this.removedIds.length;

            for (int var4 = 0; var4 < var3; var4++) {
                int var5 = var2[var4];
                var1.writeVarInt(var5);
            }

            var1.writeVarInt(this.entries.size());

            for (BeamManager.ㅤࣩࣸࣻ var7 : this.entries) {
                var1.writeVarInt(var7.id());
                var7.beam().ㅤࣦࣵࣥ(var1);
            }
        }
    }

    record ㅤࣩࣸࣻ(int id, @Nullable Beam beam) {
        ㅤࣩࣸࣻ(int id, Beam beam) {
            this.id = id;
            this.beam = beam;
        }
    }
}
