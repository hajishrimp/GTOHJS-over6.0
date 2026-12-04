package com.gtolib;

import com.gto.fastcollection.fastutil.O2LOpenCacheHashMap;
import com.gto.fastcollection.fastutil.O2OOpenCacheHashMap;
import com.gto.fastcollection.fastutil.OpenCacheHashSet;
import it.unimi.dsi.fastutil.longs.Long2LongMap;
import it.unimi.dsi.fastutil.longs.Long2LongMaps;
import it.unimi.dsi.fastutil.longs.Long2LongOpenHashMap;
import it.unimi.dsi.fastutil.longs.LongIterator;
import it.unimi.dsi.fastutil.longs.Long2LongMap.Entry;
import it.unimi.dsi.fastutil.objects.Object2LongMap;
import it.unimi.dsi.fastutil.objects.Object2LongMaps;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import java.util.Collections;
import java.util.Set;
import java.util.UUID;
import lombok.Generated;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.StringTag;
import net.minecraft.nbt.Tag;
import net.minecraft.world.level.Level;

public class ㅤࣹࣾࣤ {
    private final ㅤࣹࣾࣤ.ㅤ࣯ࣩࣥ ㅤࣦࣵࣥ;
    private final UUID ㅤࣺ࣬ࣾ;
    private String ㅤ࣮࣭ࣺ;
    private final O2LOpenCacheHashMap<String> ㅤࣦࣨࣻ;
    private final O2OOpenCacheHashMap<String, ㅤࣹࣾࣤ.ㅤࣩࣸࣻ> ㅤ࣯ࣴ࣪;
    private final O2OOpenCacheHashMap<String, Set<String>> ㅤࣱࣳࣥ;

    private void ㅤࣥࣼࣷ() {
        if (this.ㅤࣦࣵࣥ != null) {
            this.ㅤࣦࣵࣥ.onWalletChanged(this);
        }
    }

    public ㅤࣹࣾࣤ(UUID var1, String var2, ㅤࣹࣾࣤ.ㅤ࣯ࣩࣥ var3) {
        if (var1 == null) {
            throw new IllegalArgumentException("Player UUID cannot be null");
        }

        if (var2 != null && !var2.isEmpty()) {
            this.ㅤࣺ࣬ࣾ = var1;
            this.ㅤ࣮࣭ࣺ = var2;
            this.ㅤࣦࣵࣥ = var3;
            this.ㅤࣦࣨࣻ = new O2LOpenCacheHashMap();
            this.ㅤࣦࣨࣻ.defaultReturnValue(0L);
            this.ㅤ࣯ࣴ࣪ = new O2OOpenCacheHashMap();
            this.ㅤࣱࣳࣥ = new O2OOpenCacheHashMap();
        } else {
            throw new IllegalArgumentException("Player names cannot be null or empty.");
        }
    }

    public ㅤࣹࣾࣤ(CompoundTag var1, ㅤࣹࣾࣤ.ㅤ࣯ࣩࣥ var2) {
        if (var1 == null) {
            throw new IllegalArgumentException("NBT tags cannot be null.");
        }

        this.ㅤࣺ࣬ࣾ = var1.getUUID("player_uuid");
        this.ㅤ࣮࣭ࣺ = var1.getString("player_name");
        this.ㅤࣦࣵࣥ = var2;
        this.ㅤࣦࣨࣻ = new O2LOpenCacheHashMap();
        ListTag var9 = var1.getList("currencies", 10);

        for (int var3 = 0; var3 < var9.size(); var3++) {
            CompoundTag var4;
            String var5 = (var4 = var9.getCompound(var3)).getString("type");
            long var6 = var4.getLong("amount");
            this.ㅤࣦࣨࣻ.put(var5, var6);
        }

        this.ㅤࣦࣨࣻ.defaultReturnValue(0L);
        this.ㅤ࣯ࣴ࣪ = new O2OOpenCacheHashMap();
        ListTag var11 = var1.getList("tx_keys", 10);

        for (int var13 = 0; var13 < var11.size(); var13++) {
            CompoundTag var15;
            String var17 = (var15 = var11.getCompound(var13)).getString("tx_key");
            ㅤࣹࣾࣤ.ㅤࣩࣸࣻ var7;
            if (!(var7 = ㅤࣹࣾࣤ.ㅤࣩࣸࣻ.ㅤࣦࣵࣥ(var15)).ㅤࣺ࣬ࣾ.isEmpty()) {
                this.ㅤ࣯ࣴ࣪.put(var17, var7);
            }
        }

        this.ㅤࣱࣳࣥ = new O2OOpenCacheHashMap();
        ListTag var14 = var1.getList("tag_table", 10);

        for (int var16 = 0; var16 < var14.size(); var16++) {
            CompoundTag var18;
            String var19 = (var18 = var14.getCompound(var16)).getString("tag_key");
            ListTag var8 = var18.getList("tag_values", 8);
            OpenCacheHashSet var10 = new OpenCacheHashSet();

            for (int var12 = 0; var12 < var8.size(); var12++) {
                var10.add(var8.getString(var12));
            }

            this.ㅤࣱࣳࣥ.put(var19, var10);
        }
    }

    public CompoundTag ㅤࣦࣵࣥ() {
        CompoundTag var1;
        (var1 = new CompoundTag()).putUUID("player_uuid", this.ㅤࣺ࣬ࣾ);
        var1.putString("player_name", this.ㅤ࣮࣭ࣺ);
        ListTag var2 = new ListTag();
        this.ㅤࣦࣨࣻ.object2LongEntrySet().fastForEach(var1x -> {
            CompoundTag var2x;
            (var2x = new CompoundTag()).putString("type", (String)var1x.getKey());
            var2x.putLong("amount", var1x.getLongValue());
            var2.add(var2x);
        });
        var1.put("currencies", var2);
        var2 = new ListTag();
        this.ㅤ࣯ࣴ࣪.forEach((var1x, var2x) -> {
            if (!var2x.ㅤࣺ࣬ࣾ.isEmpty()) {
                CompoundTag var3x;
                (var3x = var2x.ㅤࣦࣵࣥ()).putString("tx_key", var1x);
                var2.add(var3x);
            }
        });
        var1.put("tx_keys", var2);
        var2 = new ListTag();
        this.ㅤࣱࣳࣥ.forEach((var1x, var2x) -> {
            CompoundTag var3x;
            (var3x = new CompoundTag()).putString("tag_key", var1x);
            ListTag var4x = new ListTag();
            var2x.forEach(var1xx -> var4x.add(StringTag.valueOf(var1xx)));
            var3x.put("tag_values", var4x);
            var2.add(var3x);
        });
        var1.put("tag_table", var2);
        return var1;
    }

    public long ㅤࣦࣵࣥ(String var1, long var2) {
        if (var1 != null && !var1.isEmpty()) {
            long var4 = this.ㅤࣦࣨࣻ.getLong(var1) + var2;
            this.ㅤࣦࣨࣻ.put(var1, var4);
            this.ㅤࣥࣼࣷ();
            return var4;
        } else {
            throw new IllegalArgumentException("Currency type cannot be null/empty");
        }
    }

    public long ㅤࣦࣵࣥ(String var1) {
        return var1 == null ? 0L : this.ㅤࣦࣨࣻ.getLong(var1);
    }

    public void ㅤࣦࣵࣥ(O2LOpenCacheHashMap<String> var1) {
        if (var1 != null) {
            var1.object2LongEntrySet().forEach(var1x -> {
                String var2;
                if ((var2 = (String)var1x.getKey()) != null && !var2.isEmpty()) {
                    this.ㅤࣦࣨࣻ.put(var2, var1x.getLongValue());
                }
            });
            this.ㅤࣥࣼࣷ();
        }
    }

    public void ㅤࣦࣵࣥ(Level var1) {
        long var2 = ㅤࣦࣵࣥ(var1.getGameTime());
        boolean var6 = false;
        ObjectIterator var4 = this.ㅤ࣯ࣴ࣪.values().iterator();

        while (var4.hasNext()) {
            ㅤࣹࣾࣤ.ㅤࣩࣸࣻ var5;
            if ((var5 = (ㅤࣹࣾࣤ.ㅤࣩࣸࣻ)var4.next()).ㅤࣦࣵࣥ(var2, this)) {
                var6 = true;
            }

            if (var5.ㅤࣺ࣬ࣾ.isEmpty()) {
                var4.remove();
                var6 = true;
            }
        }

        if (var6) {
            this.ㅤࣥࣼࣷ();
        }
    }

    public static long ㅤࣦࣵࣥ(long var0) {
        return var0 / 1200L;
    }

    public long ㅤࣦࣵࣥ(String var1, ㅤ࣭࣫ࣥ var2, long var3, Level var5) {
        if (var1 == null || var1.isEmpty()) {
            throw new IllegalArgumentException("Transaction primary keys cannot be null or empty.");
        }

        if (var2 == null) {
            throw new IllegalArgumentException("Strategy instances cannot be null");
        }

        if (var5 == null) {
            throw new IllegalArgumentException("World instances cannot be null");
        }

        this.ㅤࣦࣵࣥ(var5);
        long var6 = ㅤࣦࣵࣥ(var5.getGameTime());
        ㅤࣹࣾࣤ.ㅤࣩࣸࣻ var10;
        long var8 = (var10 = (ㅤࣹࣾࣤ.ㅤࣩࣸࣻ)this.ㅤ࣯ࣴ࣪.computeIfAbsent(var1, var1x -> new ㅤࣹࣾࣤ.ㅤࣩࣸࣻ(var2))).ㅤࣺ࣬ࣾ.get(var6) + var3;
        var10.ㅤࣺ࣬ࣾ.put(var6, var8);
        this.ㅤࣥࣼࣷ();
        return var8;
    }

    public String ㅤࣺ࣬ࣾ(String var1) {
        if (var1 == null) {
            return null;
        }

        ㅤࣹࣾࣤ.ㅤࣩࣸࣻ var2;
        return (var2 = (ㅤࣹࣾࣤ.ㅤࣩࣸࣻ)this.ㅤ࣯ࣴ࣪.get(var1)) != null ? var2.ㅤࣦࣵࣥ.ㅤࣦࣵࣥ() : null;
    }

    public long ㅤࣦࣵࣥ(String var1, Object var2, Level var3) {
        if (var1 != null && var2 != null && var3 != null) {
            this.ㅤࣦࣵࣥ(var3);

            long var4;
            try {
                var4 = var2 instanceof String ? Long.parseLong((String)var2) : (Long)var2;
            } catch (ClassCastException | NumberFormatException var6) {
                return 0L;
            }

            ㅤࣹࣾࣤ.ㅤࣩࣸࣻ var7;
            return (var7 = (ㅤࣹࣾࣤ.ㅤࣩࣸࣻ)this.ㅤ࣯ࣴ࣪.get(var1)) != null ? var7.ㅤࣺ࣬ࣾ.get(var4) : 0L;
        } else {
            return 0L;
        }
    }

    public long ㅤࣦࣵࣥ(String var1, Level var2) {
        if (var1 != null && var2 != null) {
            this.ㅤࣦࣵࣥ(var2);
            ㅤࣹࣾࣤ.ㅤࣩࣸࣻ var7;
            if ((var7 = (ㅤࣹࣾࣤ.ㅤࣩࣸࣻ)this.ㅤ࣯ࣴ࣪.get(var1)) == null) {
                return 0L;
            }

            long var3 = 0L;
            LongIterator var8 = var7.ㅤࣺ࣬ࣾ.values().iterator();

            while (var8.hasNext()) {
                long var5 = (Long)var8.next();
                var3 += var5;
            }

            return var3;
        } else {
            return 0L;
        }
    }

    public Long2LongMap ㅤࣺ࣬ࣾ(String var1, Level var2) {
        if (var1 == null) {
            return Long2LongMaps.EMPTY_MAP;
        }

        if (var2 != null) {
            this.ㅤࣦࣵࣥ(var2);
        }

        ㅤࣹࣾࣤ.ㅤࣩࣸࣻ var3;
        return (Long2LongMap)((var3 = (ㅤࣹࣾࣤ.ㅤࣩࣸࣻ)this.ㅤ࣯ࣴ࣪.get(var1)) != null ? Long2LongMaps.unmodifiable(var3.ㅤࣺ࣬ࣾ) : Long2LongMaps.EMPTY_MAP);
    }

    public void ㅤ࣮࣭ࣺ(String var1) {
        if (var1 != null && !var1.isEmpty()) {
            this.ㅤ࣮࣭ࣺ = var1;
            this.ㅤࣥࣼࣷ();
        } else {
            throw new IllegalArgumentException("The new name cannot be null or empty.");
        }
    }

    public Object2LongMap<String> ㅤࣺ࣬ࣾ() {
        return Object2LongMaps.unmodifiable(this.ㅤࣦࣨࣻ);
    }

    public Set<String> ㅤ࣮࣭ࣺ() {
        return Collections.unmodifiableSet(this.ㅤ࣯ࣴ࣪.keySet());
    }

    public void ㅤࣦࣵࣥ(String var1, String var2) {
        ((Set)this.ㅤࣱࣳࣥ.computeIfAbsent(var1, var0 -> new OpenCacheHashSet())).add(var2);
        this.ㅤࣥࣼࣷ();
    }

    public void ㅤࣺ࣬ࣾ(String var1, String var2) {
        Set var3;
        if ((var3 = (Set)this.ㅤࣱࣳࣥ.get(var1)) != null) {
            var3.remove(var2);
            if (var3.isEmpty()) {
                this.ㅤࣱࣳࣥ.remove(var1);
            }

            this.ㅤࣥࣼࣷ();
        }
    }

    public boolean ㅤ࣮࣭ࣺ(String var1, String var2) {
        Set var3;
        return (var3 = (Set)this.ㅤࣱࣳࣥ.get(var1)) != null && var3.contains(var2);
    }

    public Set<String> ㅤࣦࣨࣻ() {
        return Collections.unmodifiableSet(this.ㅤࣱࣳࣥ.keySet());
    }

    public Set<String> ㅤࣦࣨࣻ(String var1) {
        return (Set<String>)this.ㅤࣱࣳࣥ.getOrDefault(var1, Collections.emptySet());
    }

    @Generated
    public UUID ㅤ࣯ࣴ࣪() {
        return this.ㅤࣺ࣬ࣾ;
    }

    @Generated
    public String ㅤࣱࣳࣥ() {
        return this.ㅤ࣮࣭ࣺ;
    }

    public interface ㅤ࣯ࣩࣥ {
        void onWalletChanged(ㅤࣹࣾࣤ var1);
    }

    static class ㅤࣩࣸࣻ {
        final ㅤ࣭࣫ࣥ ㅤࣦࣵࣥ;
        Long2LongOpenHashMap ㅤࣺ࣬ࣾ;

        ㅤࣩࣸࣻ(ㅤ࣭࣫ࣥ var1) {
            this.ㅤࣦࣵࣥ = var1;
            this.ㅤࣺ࣬ࣾ = new Long2LongOpenHashMap();
            this.ㅤࣺ࣬ࣾ.defaultReturnValue(0L);
        }

        ㅤࣩࣸࣻ(ㅤ࣭࣫ࣥ var1, Long2LongOpenHashMap var2) {
            this.ㅤࣦࣵࣥ = var1;
            this.ㅤࣺ࣬ࣾ = var2;
            this.ㅤࣺ࣬ࣾ.defaultReturnValue(0L);
        }

        CompoundTag ㅤࣦࣵࣥ() {
            CompoundTag var1;
            (var1 = new CompoundTag()).putString("tx_type", this.ㅤࣦࣵࣥ.ㅤࣦࣵࣥ());
            var1.put("strategy_params", this.ㅤࣦࣵࣥ.ㅤࣦࣨࣻ());
            ListTag var2 = new ListTag();
            this.ㅤࣺ࣬ࣾ.long2LongEntrySet().fastForEach(var1x -> {
                CompoundTag var2x;
                (var2x = new CompoundTag()).putString("tx_minute_key", String.valueOf(var1x.getLongKey()));
                var2x.putLong("tx_amount", var1x.getLongValue());
                var2.add(var2x);
            });
            var1.put("tx_minute_group", var2);
            return var1;
        }

        static ㅤࣹࣾࣤ.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(CompoundTag var0) {
            String var1 = var0.getString("tx_type");
            Tag var2 = var0.get("strategy_params");
            ㅤ࣭࣫ࣥ var10 = ㅤࣰࣲࣺ.ㅤࣦࣵࣥ(var1, var2);
            Long2LongOpenHashMap var11;
            (var11 = new Long2LongOpenHashMap()).defaultReturnValue(0L);
            ListTag var9 = var0.getList("tx_minute_group", 10);

            for (int var3 = 0; var3 < var9.size(); var3++) {
                CompoundTag var4;
                long var5 = Long.parseLong((var4 = var9.getCompound(var3)).getString("tx_minute_key"));
                long var7 = var4.getLong("tx_amount");
                var11.put(var5, var7);
            }

            return new ㅤࣹࣾࣤ.ㅤࣩࣸࣻ(var10, var11);
        }

        public boolean ㅤࣦࣵࣥ(long var1, ㅤࣹࣾࣤ var3) {
            boolean var4 = false;
            int var5 = this.ㅤࣺ࣬ࣾ.size();
            this.ㅤࣦࣵࣥ.ㅤࣦࣵࣥ(this.ㅤࣺ࣬ࣾ, var1);
            if (this.ㅤࣺ࣬ࣾ.size() != var5) {
                var4 = true;
            }

            if (!this.ㅤࣦࣵࣥ.ㅤ࣮࣭ࣺ()) {
                return var4;
            }

            ObjectIterator var8 = this.ㅤࣺ࣬ࣾ.long2LongEntrySet().fastIterator();

            while (var8.hasNext()) {
                long var6 = ((Entry)var8.next()).getLongKey();
                if (var1 - var6 > this.ㅤࣦࣵࣥ.ㅤࣺ࣬ࣾ()) {
                    this.ㅤࣦࣵࣥ.ㅤࣦࣵࣥ(var3);
                    var8.remove();
                    var4 = true;
                }
            }

            return var4;
        }
    }
}
