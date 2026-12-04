package com.gtolib;

import appeng.api.stacks.AEKey;
import com.gto.fastcollection.fastutil.O2LOpenCacheHashMap;
import it.unimi.dsi.fastutil.longs.LongIterator;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import it.unimi.dsi.fastutil.objects.Object2LongMap.Entry;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import net.minecraft.network.chat.Component;

public final class ㅤ࣮ࣳࣽ extends ㅤࣦࣣࣨ implements ㅤࣣࣷࣽ {
    public final List<ㅤࣦࣣࣨ> ㅤࣦࣵࣥ;
    public final O2LOpenCacheHashMap<ㅤࣦࣣࣨ> ㅤࣲࣦࣻ = new O2LOpenCacheHashMap();
    public final O2LOpenCacheHashMap<ㅤࣦࣣࣨ> ㅤ࣭ࣤࣳ = new O2LOpenCacheHashMap();

    public ㅤ࣮ࣳࣽ(AEKey var1, List<ㅤࣦࣣࣨ> var2, ㅤࣣࣷࣥ var3) {
        super(var1, var3);
        this.ㅤࣦࣵࣥ = new ArrayList<>(var2);

        for (ㅤࣦࣣࣨ var5 : this.ㅤࣦࣵࣥ) {
            this.ㅤࣲࣦࣻ.put(var5, 1L);
            this.ㅤ࣭ࣤࣳ.put(var5, var5.ㅤ࣯ࣴ࣪());
        }

        this.ㅤࣱࣳࣥ = this.ㅤࣦࣵࣥ.size();
    }

    public static boolean ㅤࣦࣵࣥ(List<ㅤࣦࣣࣨ> var0) {
        return var0.size() >= 2;
    }

    @Override
    public void ㅤࣥࣼࣷ() {
        long var1 = this.ㅤࣦࣨࣻ.finalOutput().amount();
        long var3 = 0L;
        LongIterator var5 = this.ㅤࣲࣦࣻ.values().iterator();

        while (var5.hasNext()) {
            var3 += var5.nextLong();
        }

        if (var3 <= 0L) {
            this.ㅤࣦࣵࣥ.get(0).ㅤࣦࣵࣥ(this.ㅤࣺ࣬ࣾ, var1, this.ㅤ࣮࣭ࣺ, this.ㅤࣦࣨࣻ);
            this.ㅤࣥࣼࣷ = this.ㅤࣦࣵࣥ.size();
            this.ㅤ࣯ࣴ࣪ = true;
        } else {
            O2LOpenCacheHashMap var18 = new O2LOpenCacheHashMap();
            long var6 = var1;

            for (ㅤࣦࣣࣨ var9 : this.ㅤࣦࣵࣥ) {
                long var10 = this.ㅤࣲࣦࣻ.getLong(var9);
                long var12 = this.ㅤ࣭ࣤࣳ.getLong(var9);
                if (var10 > 0L && var12 > 0L) {
                    long var16 = (var1 * var10 / var3 + var12 - 1L) / var12 * var12;
                    var18.put(var9, var16);
                    var6 -= var16;
                }
            }

            if (var6 != 0L) {
                this.ㅤࣦࣵࣥ(var18, var6);
            }

            this.ㅤ࣮࣭ࣺ.ㅤࣦࣵࣥ.ㅤࣦࣵࣥ(Component.translatable("gtocore.crafting2.stage.multi_path_allocate"), ㅤࣽࣼࣧ.DETAIL);
            ObjectIterator var19 = var18.object2LongEntrySet().iterator();

            while (var19.hasNext()) {
                Entry var20;
                if ((var20 = (Entry)var19.next()).getLongValue() > 0L) {
                    ((ㅤࣦࣣࣨ)var20.getKey()).ㅤࣦࣵࣥ(this.ㅤࣺ࣬ࣾ, var20.getLongValue(), this.ㅤ࣮࣭ࣺ, this.ㅤࣦࣨࣻ);
                    this.ㅤࣥࣼࣷ++;
                }
            }

            this.ㅤ࣮࣭ࣺ.ㅤࣦࣵࣥ.ㅤࣺ࣬ࣾ();
            this.ㅤࣥࣼࣷ = this.ㅤࣦࣵࣥ.size();
            this.ㅤ࣯ࣴ࣪ = true;
        }
    }

    private void ㅤࣦࣵࣥ(O2LOpenCacheHashMap<ㅤࣦࣣࣨ> var1, long var2) {
        ㅤࣦࣣࣨ var4 = null;
        long var5 = -9223372036854775808L;

        for (ㅤࣦࣣࣨ var8 : this.ㅤࣦࣵࣥ) {
            long var9 = this.ㅤࣲࣦࣻ.getLong(var8);
            if (var4 == null || var9 > var5) {
                var4 = var8;
                var5 = var9;
            }
        }

        if (var4 != null) {
            long var13 = var1.getLong(var4);
            long var14 = this.ㅤ࣭ࣤࣳ.getLong(var4);
            if (var2 > 0L) {
                long var15 = (long)Math.ceil((double)(var2 + var14 - 1L) / var14);
                var1.put(var4, var13 + var15 * var14);
            } else {
                long var11 = -var2 / var14;
                var1.put(var4, Math.max(0L, var13 - var11 * var14));
            }
        }
    }

    @Override
    public List<AEKey> ㅤࣦࣵࣥ() {
        return ㅤ࣯ࣶࣻ.ㅤࣦࣵࣥ(this.ㅤࣦࣵࣥ);
    }

    @Override
    public Component ㅤࣺ࣬ࣾ() {
        return Component.translatable("gtocore.crafting2.component.multi_path");
    }

    @Override
    public List<ㅤࣦࣣࣨ> ㅤ࣮࣭ࣺ() {
        return this.ㅤࣦࣵࣥ;
    }

    @Override
    public boolean equals(Object var1) {
        if (this == var1) {
            return true;
        } else {
            return var1 instanceof ㅤ࣮ࣳࣽ var2 ? Objects.equals(this.ㅤࣺ࣬ࣾ, var2.ㅤࣺ࣬ࣾ) && ㅤ࣯ࣶࣻ.ㅤࣺ࣬ࣾ(this.ㅤࣦࣵࣥ).equals(ㅤ࣯ࣶࣻ.ㅤࣺ࣬ࣾ(var2.ㅤࣦࣵࣥ)) : false;
        }
    }

    @Override
    public int hashCode() {
        return 31 * this.ㅤࣺ࣬ࣾ.hashCode() + ㅤ࣯ࣶࣻ.ㅤࣺ࣬ࣾ(this.ㅤࣦࣵࣥ).hashCode();
    }

    @Override
    public String toString() {
        return "MultiPathSelectionComponent(" + this.ㅤࣺ࣬ࣾ + ", " + this.ㅤࣦࣵࣥ + ")";
    }
}
