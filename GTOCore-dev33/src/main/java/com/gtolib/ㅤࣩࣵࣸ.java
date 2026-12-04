package com.gtolib;

import com.gto.fastcollection.fastutil.OpenCacheHashSet;
import com.gtolib.api.network.NetworkPack;
import com.gtolib.api.scope.GTOScopes;
import com.suried.gtoutils.schedule.Cadence;
import com.suried.gtoutils.schedule.Cell;
import com.suried.gtoutils.schedule.Scope;
import com.suried.gtoutils.schedule.ScopeKey;
import com.suried.gtoutils.schedule.ScopeKind;
import com.suried.gtoutils.schedule.SharedPool;
import com.suried.gtoutils.schedule.Signal;
import com.suried.gtoutils.schedule.Scope.Trigger;
import com.suried.gtoutils.schedule.ScopeKind.Control;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectMaps;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectLinkedOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.longs.LongArrayList;
import it.unimi.dsi.fastutil.longs.Long2ObjectMap.Entry;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;

public final class ㅤࣩࣵࣸ {
    static final ScopeKey<ㅤࣩࣵࣸ> ㅤࣦࣵࣥ = ScopeKey.of("monitor_service");
    private static final Control<ㅤࣨ࣪ࣥ> ㅤࣦࣨࣻ;
    public static final ScopeKind<ㅤࣨ࣪ࣥ> ㅤࣺ࣬ࣾ = (ㅤࣦࣨࣻ = ScopeKind.byEquality("monitor_screen")).kind();
    private static final int ㅤ࣯ࣴ࣪ = 5;
    private static final int ㅤࣱࣳࣥ = 200;
    private static final int ㅤࣥࣼࣷ = 8;
    private static final int ㅤࣹࣳࣷ = 10;
    private static final int ㅤࣲ࣯ࣣ = 200;
    private static final int ㅤࣲࣦࣻ = 100;
    public static final NetworkPack ㅤ࣮࣭ࣺ = NetworkPack.registerS2C("gtocoreMonitorValues", ㅤࣩࣵࣸ::ㅤࣦࣵࣥ, (var0, var1) -> ㅤࣱࣶࣽ.ㅤࣦࣵࣥ(var1));
    final ServerLevel ㅤ࣭ࣤࣳ;
    private final Scope ㅤࣰࣥࣳ;
    private final SharedPool<ㅤ࣯ࣨࣳ.ㅤࣩࣸࣻ, ㅤ࣯ࣨࣳ<?>> ㅤ࣭ࣩࣶ;
    private final Signal ㅤࣹࣦ࣪ = new Signal();
    private final Signal ㅤࣲࣶࣥ = new Signal();
    private final Signal ㅤࣩࣴࣻ = new Signal();
    private final Trigger ㅤ࣮ࣽࣨ;
    private final Trigger ㅤࣹ࣪ࣵ;
    private final Long2ObjectLinkedOpenHashMap<ㅤࣨ࣪ࣥ> ㅤ࣫ࣼࣴ = new Long2ObjectLinkedOpenHashMap();
    final Long2ObjectOpenHashMap<ㅤࣩࣵࣸ.ㅤ࣮ࣤ࣪> ㅤࣱࣾࣧ = new Long2ObjectOpenHashMap();
    private final Long2ObjectOpenHashMap<ㅤࣩࣵࣸ.ㅤࣩࣶࣤ> ㅤࣰࣶࣷ = new Long2ObjectOpenHashMap();
    private final Long2ObjectOpenHashMap<ㅤࣩࣵࣸ.ㅤࣩࣶࣤ> ㅤࣩ࣭ࣨ = new Long2ObjectOpenHashMap();
    private final Long2ObjectOpenHashMap<ㅤࣩࣵࣸ.ㅤࣩࣸࣻ> ㅤ࣬ࣾࣨ = new Long2ObjectOpenHashMap();
    private final Map<UUID, ㅤࣩࣵࣸ.ㅤ࣯ࣩࣥ> ㅤࣲ࣮ࣤ = new HashMap<>();
    private int ㅤࣶࣵࣤ;

    public static ㅤࣩࣵࣸ ㅤࣦࣵࣥ(ServerLevel var0) {
        Scope var1;
        ㅤࣩࣵࣸ var2;
        if ((var2 = (ㅤࣩࣵࣸ)(var1 = GTOScopes.ㅤࣦࣵࣥ(var0)).lookup(ㅤࣦࣵࣥ)) != null) {
            return var2;
        }

        var2 = new ㅤࣩࣵࣸ(var1, var0);
        if (var1.isActive()) {
            var1.provide(ㅤࣦࣵࣥ, var2);
        }

        return var2;
    }

    @Nullable
    static ㅤࣩࣵࣸ ㅤࣺ࣬ࣾ(ServerLevel var0) {
        return (ㅤࣩࣵࣸ)GTOScopes.LEVEL.lookup(var0, ㅤࣦࣵࣥ);
    }

    public static void ㅤࣦࣵࣥ() {
        GTOScopes.LEVEL.install("monitor", (var0, var1) -> {
            ㅤࣩࣵࣸ var2 = new ㅤࣩࣵࣸ(var0, var1);
            var0.provide(ㅤࣦࣵࣥ, var2);
            var2.ㅤࣱࣳࣥ();
        });
        ㅤࣺ࣬ࣾ.install("monitor_cards", (var0, var1) -> {
            ㅤࣩࣵࣸ var2;
            if ((var2 = (ㅤࣩࣵࣸ)var0.lookup(ㅤࣦࣵࣥ)) != null) {
                var2.new ㅤ࣮ࣤ࣪(var0, var1);
            }
        });
    }

    private ㅤࣩࣵࣸ(Scope var1, ServerLevel var2) {
        this.ㅤ࣭ࣤࣳ = var2;
        this.ㅤࣰࣥࣳ = var1;
        this.ㅤ࣭ࣩࣶ = var1.pool("feeds", 200, ㅤ࣯ࣨࣳ::ㅤࣦࣵࣥ);
        this.ㅤ࣮ࣽࣨ = this.ㅤࣰࣥࣳ.trigger(10, this.ㅤࣹࣦ࣪::emit);
        this.ㅤࣹ࣪ࣵ = this.ㅤࣰࣥࣳ.trigger(10, this.ㅤࣲࣶࣥ::emit);
        this.ㅤࣰࣥࣳ.onDispose(this::ㅤࣥࣼࣷ);
    }

    private void ㅤࣱࣳࣥ() {
        this.ㅤࣰࣥࣳ.repeat(Cadence.every(100), this::ㅤࣲ࣯ࣣ);
        this.ㅤࣰࣥࣳ.each(this::ㅤࣹࣳࣷ, (var0, var1, var2) -> ㅤࣦࣨࣻ.bind(var2, var0));
    }

    private void ㅤࣥࣼࣷ() {
        this.ㅤࣱࣾࣧ.clear();
        this.ㅤ࣫ࣼࣴ.clear();
        this.ㅤࣲ࣮ࣤ.clear();
    }

    SharedPool<ㅤ࣯ࣨࣳ.ㅤࣩࣸࣻ, ㅤ࣯ࣨࣳ<?>> ㅤࣺ࣬ࣾ() {
        return this.ㅤ࣭ࣩࣶ;
    }

    Signal ㅤ࣮࣭ࣺ() {
        return this.ㅤࣲࣶࣥ;
    }

    public void ㅤࣦࣨࣻ() {
        this.ㅤࣶࣵࣤ++;
        this.ㅤ࣮ࣽࣨ.fire();
    }

    void ㅤ࣯ࣴ࣪() {
        this.ㅤࣹ࣪ࣵ.fire();
    }

    void ㅤࣦࣵࣥ(ㅤ࣭ࣧ࣫ var1) {
        this.ㅤࣦࣨࣻ(var1);
        this.ㅤࣦࣨࣻ();
    }

    void ㅤࣺ࣬ࣾ(ㅤ࣭ࣧ࣫ var1) {
        boolean var2 = false;
        Direction[] var3;
        int var4 = (var3 = Direction.values()).length;

        for (int var5 = 0; var5 < var4; var5++) {
            Direction var6 = var3[var5];
            var2 |= this.ㅤ࣫ࣼࣴ.remove(ㅤࣨ࣪ࣥ.ㅤࣦࣵࣥ(var1.getBlockPos(), var6)) != null;
        }

        if (var2) {
            this.ㅤࣩࣴࣻ.emit();
        }

        this.ㅤࣦࣨࣻ();
    }

    static void ㅤࣦࣵࣥ(ServerLevel var0, ㅤ࣭ࣧ࣫ var1) {
        ㅤࣩࣵࣸ var2;
        if ((var2 = ㅤࣺ࣬ࣾ(var0)) != null) {
            var2.ㅤࣺ࣬ࣾ(var1);
        }
    }

    void ㅤ࣮࣭ࣺ(ㅤ࣭ࣧ࣫ var1) {
        this.ㅤࣦࣨࣻ(var1);
        Direction[] var2;
        int var3 = (var2 = Direction.values()).length;

        for (int var4 = 0; var4 < var3; var4++) {
            Direction var5 = var2[var4];
            ㅤࣩࣵࣸ.ㅤ࣮ࣤ࣪ var6;
            if ((var6 = (ㅤࣩࣵࣸ.ㅤ࣮ࣤ࣪)this.ㅤࣱࣾࣧ.get(ㅤࣨ࣪ࣥ.ㅤࣦࣵࣥ(var1.getBlockPos(), var5))) != null) {
                var6.ㅤ࣮࣭ࣺ.emit();
            }
        }
    }

    private void ㅤࣦࣨࣻ(ㅤ࣭ࣧ࣫ var1) {
        boolean var2 = false;
        Direction[] var3;
        int var4 = (var3 = Direction.values()).length;

        for (int var5 = 0; var5 < var4; var5++) {
            Direction var6 = var3[var5];
            ㅤ࣯࣮ࣽ var7 = var1.ㅤࣦࣵࣥ(var6);
            long var8 = ㅤࣨ࣪ࣥ.ㅤࣦࣵࣥ(var1.getBlockPos(), var6);
            if (var7 == null || !var7.ㅤࣲࣦࣻ()) {
                var2 |= this.ㅤ࣫ࣼࣴ.remove(var8) != null;
            } else if (!this.ㅤ࣫ࣼࣴ.containsKey(var8)) {
                this.ㅤ࣫ࣼࣴ.put(var8, new ㅤࣨ࣪ࣥ(this.ㅤ࣭ࣤࣳ, var1.getBlockPos().immutable(), var6));
                var2 = true;
            }
        }

        if (var2) {
            this.ㅤࣩࣴࣻ.emit();
        }
    }

    private Long2ObjectLinkedOpenHashMap<ㅤࣨ࣪ࣥ> ㅤࣹࣳࣷ() {
        this.ㅤࣩࣴࣻ.track();
        return this.ㅤ࣫ࣼࣴ.clone();
    }

    public Map<UUID, ㅤࣹࣨࣸ.ㅤࣩࣸࣻ> ㅤࣦࣵࣥ(BlockPos var1, Direction var2, ㅤ࣯࣮ࣽ var3) {
        this.ㅤࣹࣦ࣪.track();
        long var4 = ㅤࣨ࣪ࣥ.ㅤࣦࣵࣥ(var1, var2);
        ㅤࣩࣵࣸ.ㅤࣩࣶࣤ var6;
        if ((var6 = (ㅤࣩࣵࣸ.ㅤࣩࣶࣤ)this.ㅤࣰࣶࣷ.get(var4)) != null && var6.version == this.ㅤࣶࣵࣤ) {
            return var6.panels;
        }

        ㅤࣰࣩࣧ var14 = ㅤࣰࣩࣧ.ㅤࣦࣵࣥ(var2, var3.ㅤࣹࣳࣷ);
        boolean var7 = true;
        ㅤࣩࣵࣸ.ㅤࣩࣶࣤ var8 = null;
        int var9 = 0;

        for (int var10 = Math.max(1, var3.ㅤ࣭ࣩࣶ); var9 < var10 && var7; var9++) {
            int var11 = 0;

            for (int var12 = Math.max(1, var3.ㅤࣹࣦ࣪); var11 < var12; var11++) {
                BlockPos var13 = var14.ㅤࣦࣵࣥ(var1, var9, var11);
                if (!this.ㅤࣦࣵࣥ(var13)) {
                    var7 = false;
                    break;
                }

                ㅤࣩࣵࣸ.ㅤࣩࣶࣤ var18 = (ㅤࣩࣵࣸ.ㅤࣩࣶࣤ)this.ㅤࣩ࣭ࣨ.get(var13.asLong());
                if (var8 == null && var18 != null && var18.version == this.ㅤࣶࣵࣤ) {
                    var8 = var18;
                }
            }
        }

        if (var7 && var8 != null) {
            this.ㅤࣰࣶࣷ.put(var4, var8);
            return var8.panels;
        }

        LongArrayList var15 = var7 ? new LongArrayList() : null;
        ㅤࣩࣵࣸ.ㅤࣩࣶࣤ var16 = new ㅤࣩࣵࣸ.ㅤࣩࣶࣤ(this.ㅤࣶࣵࣤ, ㅤࣹࣨࣸ.ㅤࣦࣵࣥ(this.ㅤ࣭ࣤࣳ, var1, var2, var3, var15));
        this.ㅤࣰࣶࣷ.put(var4, var16);
        if (var15 != null) {
            for (int var17 = 0; var17 < var15.size(); var17++) {
                this.ㅤࣩ࣭ࣨ.put(var15.getLong(var17), var16);
            }
        }

        return var16.panels;
    }

    private boolean ㅤࣦࣵࣥ(BlockPos var1) {
        BlockState var2;
        return !this.ㅤ࣭ࣤࣳ.isLoaded(var1)
            ? false
            : (var2 = this.ㅤ࣭ࣤࣳ.getBlockState(var1)).getBlock() instanceof ㅤ࣯ࣺࣴ && ㅤ࣯ࣺࣴ.ㅤࣦࣵࣥ((Integer)var2.getValue(ㅤ࣯ࣺࣴ.ㅤࣦࣵࣥ));
    }

    public ㅤࣩࣤ࣪ ㅤࣦࣵࣥ(BlockPos var1, Direction var2, ㅤ࣯࣮ࣽ var3, @Nullable UUID var4) {
        long var5 = ㅤࣨ࣪ࣥ.ㅤࣦࣵࣥ(var1, var2);
        ㅤࣩࣵࣸ.ㅤࣩࣸࣻ var7;
        if ((var7 = (ㅤࣩࣵࣸ.ㅤࣩࣸࣻ)this.ㅤ࣬ࣾࣨ.get(var5)) != null && var7.fresh && var7.version == this.ㅤࣶࣵࣤ && Objects.equals(var7.owner, var4)) {
            return var7.catalog;
        }

        ㅤࣩࣤ࣪ var8 = ㅤࣩࣤ࣪.ㅤࣦࣵࣥ(this.ㅤ࣭ࣤࣳ, var1, var2, var3, var4);
        ㅤࣩࣤ࣪ var9 = var7 != null && Objects.equals(var7.owner, var4) && var7.catalog.ㅤࣦࣵࣥ(var8) ? var7.catalog : var8;
        this.ㅤ࣬ࣾࣨ.put(var5, new ㅤࣩࣵࣸ.ㅤࣩࣸࣻ(this.ㅤࣶࣵࣤ, var4, var9, true));
        return var9;
    }

    private void ㅤࣲ࣯ࣣ() {
        long var1 = this.ㅤ࣭ࣤࣳ.getGameTime();
        this.ㅤࣲ࣮ࣤ.values().removeIf(var2 -> var1 - var2.tick > 8L);
        this.ㅤ࣬ࣾࣨ.values().removeIf(var0 -> !var0.fresh);
        ObjectIterator var3 = this.ㅤ࣬ࣾࣨ.long2ObjectEntrySet().iterator();

        while (var3.hasNext()) {
            Entry var10000 = (Entry)var3.next();
            var10000.setValue(((ㅤࣩࣵࣸ.ㅤࣩࣸࣻ)var10000.getValue()).ㅤࣦࣵࣥ());
        }

        this.ㅤࣰࣶࣷ.values().removeIf(var1x -> var1x.version != this.ㅤࣶࣵࣤ);
        this.ㅤࣩ࣭ࣨ.values().removeIf(var1x -> var1x.version != this.ㅤࣶࣵࣤ);
    }

    @Nullable
    ㅤ࣬ࣷࣾ ㅤࣦࣵࣥ(BlockPos var1, Direction var2, int var3) {
        ㅤࣩࣵࣸ.ㅤ࣮ࣤ࣪ var4;
        return (var4 = (ㅤࣩࣵࣸ.ㅤ࣮ࣤ࣪)this.ㅤࣱࣾࣧ.get(ㅤࣨ࣪ࣥ.ㅤࣦࣵࣥ(var1, var2))) == null ? null : var4.ㅤ࣯ࣴ࣪.ㅤࣺ࣬ࣾ(var3);
    }

    int ㅤࣦࣵࣥ(UUID var1, BlockPos var2, Direction var3) {
        ㅤࣩࣵࣸ.ㅤ࣯ࣩࣥ var4 = this.ㅤࣲ࣮ࣤ.get(var1);
        long var5 = this.ㅤ࣭ࣤࣳ.getGameTime();
        if (var4 != null && var4.screen == ㅤࣨ࣪ࣥ.ㅤࣦࣵࣥ(var2, var3) && var5 - var4.tick <= 8L) {
            this.ㅤࣲ࣮ࣤ.put(var1, new ㅤࣩࣵࣸ.ㅤ࣯ࣩࣥ(var4.screen, var4.card, var5));
            return var4.card;
        } else {
            return -1;
        }
    }

    boolean ㅤࣦࣵࣥ(UUID var1, ㅤࣩࣼࣸ.ㅤ࣯ࣩࣥ var2, ㅤ࣯࣮ࣽ var3) {
        ㅤࣺࣣࣻ var4 = var3.ㅤ࣮ࣽࣨ;
        ㅤࣺࣣࣻ.ㅤࣩࣸࣻ var5;
        if ((var5 = var3.ㅤ࣮ࣽࣨ == null ? null : var4.ㅤࣦࣵࣥ(var2.card().id())) != null && var5.equals(var2.card())) {
            long var6 = this.ㅤ࣭ࣤࣳ.getGameTime();
            long var8 = ㅤࣨ࣪ࣥ.ㅤࣦࣵࣥ(var2.anchor(), var2.side());
            ㅤࣩࣵࣸ.ㅤ࣯ࣩࣥ var10;
            boolean var16 = (var10 = this.ㅤࣲ࣮ࣤ.get(var1)) != null && var10.screen == var8 && var10.card == var5.id() && var6 - var10.tick <= 8L;
            this.ㅤࣲ࣮ࣤ.put(var1, new ㅤࣩࣵࣸ.ㅤ࣯ࣩࣥ(var8, var5.id(), var6));
            ㅤࣺࣴࣷ var14;
            if (!((var14 = ㅤࣲࣦࣾ.ㅤࣦࣵࣥ(this.ㅤ࣭ࣤࣳ, var2.anchor(), var2.side(), var3, var4.ㅤࣱࣳࣥ, var5.source(), var5.channel())) instanceof ㅤࣺࣴࣷ.ㅤ࣯ࣩࣥ)) {
                return false;
            }

            ㅤࣺࣴࣷ.ㅤ࣯ࣩࣥ var11 = (ㅤࣺࣴࣷ.ㅤ࣯ࣩࣥ)var14;
            ㅤ࣬ࣷࣾ.ㅤ࣯ࣩࣥ var15;
            if ((var15 = var11.channel().kind()).ㅤࣦࣵࣥ() && (!var16 || var15.ㅤࣺ࣬ࣾ())) {
                ㅤ࣯ࣨࣳ var12;
                if ((var12 = ㅤ࣮ࣻ࣪.ㅤࣦࣵࣥ(var11, var5.params())) != null && var12.ㅤࣦࣵࣥ(var2.contentU(), var2.contentV())) {
                    ㅤࣩࣵࣸ.ㅤ࣮ࣤ࣪ var13;
                    if ((var13 = (ㅤࣩࣵࣸ.ㅤ࣮ࣤ࣪)this.ㅤࣱࣾࣧ.get(var8)) != null) {
                        var13.ㅤ࣯ࣴ࣪.ㅤࣦࣵࣥ();
                    }

                    return true;
                } else {
                    return false;
                }
            } else {
                return false;
            }
        } else {
            return false;
        }
    }

    public static boolean ㅤࣦࣵࣥ(Level var0) {
        return var0 instanceof ServerLevel;
    }

    private static void ㅤࣦࣵࣥ(Object[] var0, FriendlyByteBuf var1) {
        var1.writeBlockPos((BlockPos)var0[1]);
        var1.writeByte(((Direction)var0[2]).get3DDataValue());
        Int2ObjectOpenHashMap var3 = (Int2ObjectOpenHashMap)var0[3];
        var1.writeVarInt(var3.size());
        ObjectIterator var4 = var3.int2ObjectEntrySet().iterator();

        while (var4.hasNext()) {
            it.unimi.dsi.fastutil.ints.Int2ObjectMap.Entry var2 = (it.unimi.dsi.fastutil.ints.Int2ObjectMap.Entry)var4.next();
            var1.writeVarInt(var2.getIntKey());
            ㅤ࣬ࣷࣾ.ㅤࣦࣵࣥ(var1, (ㅤ࣬ࣷࣾ)var2.getValue());
        }
    }

    final class ㅤ࣮ࣤ࣪ implements ㅤ࣮ࣻ࣪.ㅤࣩࣸࣻ {
        private final ㅤࣨ࣪ࣥ ㅤࣺ࣬ࣾ;
        final Signal ㅤ࣮࣭ࣺ = new Signal();
        private final Cell<Boolean> ㅤࣦࣨࣻ = Cell.of(Boolean.FALSE);
        final ㅤࣦ࣮ࣽ ㅤ࣯ࣴ࣪;
        private final OpenCacheHashSet<UUID> ㅤࣱࣳࣥ = new OpenCacheHashSet();
        private final ArrayList<ServerPlayer> ㅤࣥࣼࣷ = new ArrayList<>();
        private final ArrayList<ServerPlayer> ㅤࣹࣳࣷ = new ArrayList<>();
        private long ㅤࣲ࣯ࣣ = -9223372036854775808L;
        private boolean ㅤࣲࣦࣻ;
        private double ㅤ࣭ࣤࣳ;
        private double ㅤࣰࣥࣳ;
        private double ㅤ࣭ࣩࣶ;
        private double ㅤࣹࣦ࣪;

        ㅤ࣮ࣤ࣪(Scope var2, ㅤࣨ࣪ࣥ var3) {
            this.ㅤࣺ࣬ࣾ = var3;
            long var4 = var3.ㅤࣦࣵࣥ();
            ㅤࣩࣵࣸ.this.ㅤࣱࣾࣧ.put(var4, this);
            var2.onDispose(() -> ㅤࣩࣵࣸ.this.ㅤࣱࣾࣧ.remove(var4, this));
            this.ㅤ࣯ࣴ࣪ = new ㅤࣦ࣮ࣽ(var2, this::ㅤࣦࣵࣥ);
            this.ㅤ࣮࣭ࣺ();
            var2.listen(this.ㅤ࣮࣭ࣺ, this::ㅤ࣮࣭ࣺ);
            var2.when(() -> !this.ㅤࣱࣳࣥ().isEmpty(), var1x -> {
                var1x.repeat(Cadence.every(5), this::ㅤࣥࣼࣷ);
                var1x.onDispose(this::ㅤࣦࣨࣻ);
            });
            var2.each(this::ㅤࣱࣳࣥ, (var1x, var2x, var3x) -> ㅤ࣮ࣻ࣪.ㅤࣦࣵࣥ(var1x, this, var3x));
        }

        private void ㅤ࣮࣭ࣺ() {
            ㅤ࣯࣮ࣽ var1 = this.ㅤ࣯ࣴ࣪();
            this.ㅤࣲࣦࣻ = var1 != null;
            if (var1 != null) {
                BlockPos var2 = ㅤࣰࣩࣧ.ㅤࣦࣵࣥ(this.ㅤࣺ࣬ࣾ.side(), var1.ㅤࣹࣳࣷ).ㅤࣦࣵࣥ(this.ㅤࣺ࣬ࣾ.pos(), var1.ㅤ࣭ࣩࣶ - 1, var1.ㅤࣹࣦ࣪ - 1);
                this.ㅤ࣭ࣤࣳ = (this.ㅤࣺ࣬ࣾ.pos().getX() + var2.getX()) / 2.0 + 0.5;
                this.ㅤࣰࣥࣳ = (this.ㅤࣺ࣬ࣾ.pos().getY() + var2.getY()) / 2.0 + 0.5;
                this.ㅤ࣭ࣩࣶ = (this.ㅤࣺ࣬ࣾ.pos().getZ() + var2.getZ()) / 2.0 + 0.5;
                double var3 = Math.max(32, Math.max(var1.ㅤ࣭ࣩࣶ, var1.ㅤࣹࣦ࣪) * 6);
                this.ㅤࣹࣦ࣪ = var3 * var3;
            }
        }

        private void ㅤࣦࣨࣻ() {
            this.ㅤࣥࣼࣷ.clear();
            this.ㅤࣱࣳࣥ.clear();
            this.ㅤࣲ࣯ࣣ = -9223372036854775808L;
            this.ㅤࣦࣨࣻ.set(Boolean.FALSE);
        }

        @Nullable
        private ㅤ࣯࣮ࣽ ㅤ࣯ࣴ࣪() {
            BlockEntity var1;
            if (ㅤࣩࣵࣸ.this.ㅤ࣭ࣤࣳ.isLoaded(this.ㅤࣺ࣬ࣾ.pos()) && (var1 = ㅤࣩࣵࣸ.this.ㅤ࣭ࣤࣳ.getBlockEntity(this.ㅤࣺ࣬ࣾ.pos())) instanceof ㅤ࣭ࣧ࣫) {
                var1 = var1;
                ㅤ࣯࣮ࣽ var3;
                return (var3 = var1.ㅤࣦࣵࣥ(this.ㅤࣺ࣬ࣾ.side())) != null && var3.ㅤࣲࣦࣻ() ? var3 : null;
            } else {
                return null;
            }
        }

        private Int2ObjectMap<ㅤ࣮ࣻ࣪.ㅤ࣯ࣩࣥ> ㅤࣱࣳࣥ() {
            this.ㅤ࣮࣭ࣺ.track();
            ㅤ࣯࣮ࣽ var1;
            return (Int2ObjectMap<ㅤ࣮ࣻ࣪.ㅤ࣯ࣩࣥ>)((var1 = this.ㅤ࣯ࣴ࣪()) == null ? Int2ObjectMaps.emptyMap() : ㅤ࣮ࣻ࣪.ㅤࣦࣵࣥ(var1.ㅤ࣮ࣽࣨ.ㅤ࣭ࣤࣳ, var0 -> var0, null));
        }

        @Override
        public ㅤࣺࣴࣷ ㅤࣦࣵࣥ(ㅤ࣮ࣻ࣪.ㅤ࣯ࣩࣥ var1) {
            ㅤ࣯࣮ࣽ var2;
            return (var2 = this.ㅤ࣯ࣴ࣪()) == null
                ? ㅤࣺࣴࣷ.ㅤ࣮࣭ࣺ
                : ㅤࣲࣦࣾ.ㅤࣦࣵࣥ(ㅤࣩࣵࣸ.this.ㅤ࣭ࣤࣳ, this.ㅤࣺ࣬ࣾ.pos(), this.ㅤࣺ࣬ࣾ.side(), var2, var2.ㅤ࣮ࣽࣨ.ㅤࣱࣳࣥ, var1.source(), var1.channel());
        }

        @Override
        public ㅤࣦ࣮ࣽ ㅤࣦࣵࣥ() {
            return this.ㅤ࣯ࣴ࣪;
        }

        @Override
        public boolean ㅤࣺ࣬ࣾ() {
            return (Boolean)this.ㅤࣦࣨࣻ.get();
        }

        private void ㅤࣥࣼࣷ() {
            long var1 = ㅤࣩࣵࣸ.this.ㅤ࣭ࣤࣳ.getGameTime();
            List var3 = ㅤࣩࣵࣸ.this.ㅤ࣭ࣤࣳ.players();
            this.ㅤࣥࣼࣷ.clear();
            this.ㅤࣹࣳࣷ.clear();
            if (this.ㅤࣲࣦࣻ) {
                Iterator var5 = var3.iterator();

                while (var5.hasNext()) {
                    ServerPlayer var4;
                    if (!((var4 = (ServerPlayer)var5.next()).distanceToSqr(this.ㅤ࣭ࣤࣳ, this.ㅤࣰࣥࣳ, this.ㅤ࣭ࣩࣶ) > this.ㅤࣹࣦ࣪)) {
                        this.ㅤࣥࣼࣷ.add(var4);
                        if (!this.ㅤࣱࣳࣥ.contains(var4.getUUID())) {
                            this.ㅤࣹࣳࣷ.add(var4);
                        }
                    }
                }
            }

            this.ㅤࣱࣳࣥ.clear();

            for (ServerPlayer var8 : this.ㅤࣥࣼࣷ) {
                this.ㅤࣱࣳࣥ.add(var8.getUUID());
            }

            if (!this.ㅤࣥࣼࣷ.isEmpty()) {
                this.ㅤࣲ࣯ࣣ = var1;
            }

            this.ㅤࣦࣨࣻ.set(!this.ㅤࣥࣼࣷ.isEmpty() || this.ㅤࣲ࣯ࣣ != -9223372036854775808L && var1 - this.ㅤࣲ࣯ࣣ <= 200L);
            Int2ObjectOpenHashMap var7;
            if (!this.ㅤࣹࣳࣷ.isEmpty() && !(var7 = this.ㅤ࣯ࣴ࣪.ㅤࣺ࣬ࣾ()).isEmpty()) {
                ㅤࣩࣵࣸ.ㅤ࣮࣭ࣺ.send(this.ㅤࣹࣳࣷ, this.ㅤࣺ࣬ࣾ.pos(), this.ㅤࣺ࣬ࣾ.side(), var7);
            }
        }

        private void ㅤࣦࣵࣥ(Int2ObjectOpenHashMap<ㅤ࣬ࣷࣾ> var1) {
            if (!this.ㅤࣥࣼࣷ.isEmpty()) {
                ㅤࣩࣵࣸ.ㅤ࣮࣭ࣺ.send(this.ㅤࣥࣼࣷ, this.ㅤࣺ࣬ࣾ.pos(), this.ㅤࣺ࣬ࣾ.side(), var1);
            }
        }
    }

    record ㅤࣩࣶࣤ(int version, Map<UUID, ㅤࣹࣨࣸ.ㅤࣩࣸࣻ> panels) {
        ㅤࣩࣶࣤ(int version, Map<UUID, ㅤࣹࣨࣸ.ㅤࣩࣸࣻ> panels) {
            this.version = version;
            this.panels = panels;
        }
    }

    record ㅤ࣯ࣩࣥ(long screen, int card, long tick) {
        ㅤ࣯ࣩࣥ(long screen, int card, long tick) {
            this.screen = screen;
            this.card = card;
            this.tick = tick;
        }
    }

    record ㅤࣩࣸࣻ(int version, @Nullable UUID owner, ㅤࣩࣤ࣪ catalog, boolean fresh) {
        ㅤࣩࣸࣻ(int version, UUID owner, ㅤࣩࣤ࣪ catalog, boolean fresh) {
            this.version = version;
            this.owner = owner;
            this.catalog = catalog;
            this.fresh = fresh;
        }

        ㅤࣩࣵࣸ.ㅤࣩࣸࣻ ㅤࣦࣵࣥ() {
            return new ㅤࣩࣵࣸ.ㅤࣩࣸࣻ(this.version, this.owner, this.catalog, false);
        }
    }
}
