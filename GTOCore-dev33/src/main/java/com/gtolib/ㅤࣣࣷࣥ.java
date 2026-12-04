package com.gtolib;

import appeng.api.config.FuzzyMode;
import appeng.api.crafting.IPatternDetails;
import appeng.api.networking.IGrid;
import appeng.api.stacks.AEKey;
import appeng.api.stacks.AEKeyObjectMap;
import appeng.api.stacks.KeyCounter;
import it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap;
import it.unimi.dsi.fastutil.objects.Object2LongMap.Entry;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import net.minecraft.world.level.Level;

public final class ㅤࣣࣷࣥ extends ㅤࣣࣤࣾ {
    public final ㅤࣸࣽࣨ ㅤࣦࣵࣥ;
    public final AEKeyObjectMap<AEKey, ArrayList<ㅤࣦࣣࣨ>> ㅤࣺ࣬ࣾ = new AEKeyObjectMap();
    public ArrayList<ㅤࣦࣣࣨ> ㅤ࣮࣭ࣺ = new ArrayList<>();
    public KeyCounter ㅤࣦࣨࣻ;
    public AtomicBoolean ㅤ࣯ࣴ࣪;
    public Level ㅤࣱࣳࣥ;
    public AEKeyObjectMap<AEKey, Object2LongOpenHashMap<IPatternDetails>> ㅤࣥࣼࣷ;
    public AtomicLong ㅤࣹࣳࣷ;

    public ㅤࣣࣷࣥ(AEKey var1, ㅤࣸࣽࣨ var2) {
        super(var1);
        this.ㅤࣦࣵࣥ = var2;
    }

    public void ㅤࣦࣵࣥ(KeyCounter var1, IGrid var2) {
        this.ㅤࣦࣨࣻ = var1.copy();
        this.ㅤࣱࣳࣥ = Objects.requireNonNull(var2.getPivot().getLevel(), "getLevel(...)");
    }

    @Override
    public void ㅤࣦࣵࣥ() {
        super.ㅤࣦࣵࣥ();
        this.ㅤ࣯ࣴ࣪ = new AtomicBoolean(false);
        this.ㅤࣹࣳࣷ = new AtomicLong(0L);
        this.ㅤࣥࣼࣷ = new AEKeyObjectMap();
    }

    public ArrayList<ㅤࣦࣣࣨ> ㅤࣦࣵࣥ(AEKey var1) {
        return (ArrayList<ㅤࣦࣣࣨ>)this.ㅤࣺ࣬ࣾ.computeIfAbsent(var1, var0 -> new ArrayList());
    }

    public long ㅤࣦࣵࣥ(AEKey var1, long var2) {
        return this.ㅤࣦࣵࣥ(var1, var2, null, true, null);
    }

    public long ㅤࣦࣵࣥ(AEKey var1, long var2, boolean var4) {
        return this.ㅤࣦࣵࣥ(var1, var2, null, var4, null);
    }

    public long ㅤࣦࣵࣥ(AEKey var1, long var2, FuzzyMode var4, boolean var5, ㅤ࣮ࣻࣽ var6) {
        long var7 = var2;
        long var9;
        if ((var9 = Math.min(this.ㅤࣦࣨࣻ.get(var1), var7)) > 0L) {
            var7 -= var9;
            this.ㅤࣦࣨࣻ.remove(var1, var9);
            this.ㅤ࣭ࣩࣶ.add(var1, var9);
            if (var6 != null) {
                var6.ㅤ࣭ࣩࣶ.add(var1, var9);
            }
        }

        if (var4 != null && var7 > 0L) {
            for (Entry var3 : this.ㅤࣦࣨࣻ.findFuzzy(var1, var4)) {
                if (var7 <= 0L) {
                    break;
                }

                AEKey var14 = (AEKey)var3.getKey();
                long var11;
                if ((var11 = Math.min(var3.getLongValue(), var7)) > 0L) {
                    var7 -= var11;
                    this.ㅤࣦࣨࣻ.remove(var14, var11);
                    this.ㅤ࣭ࣩࣶ.add(var14, var11);
                    if (var6 != null) {
                        var6.ㅤ࣭ࣩࣶ.add(var14, var11);
                    }
                }
            }
        }

        if (var7 > 0L && var5) {
            if (this.ㅤࣺ࣬ࣾ(var1)) {
                ㅤࣰࣵࣻ.ㅤࣺ࣬ࣾ(this.ㅤࣩࣴࣻ, var1, var7);
            } else {
                this.ㅤ࣭ࣤࣳ.add(var1, var7);
                this.ㅤ࣯ࣴ࣪.set(true);
            }
        }

        return var7;
    }

    boolean ㅤࣺ࣬ࣾ(AEKey var1) {
        Iterator var2 = this.ㅤ࣮࣭ࣺ.iterator();

        while (var2.hasNext()) {
            if (((ㅤࣦࣣࣨ)var2.next()).ㅤࣺ࣬ࣾ == var1) {
                return true;
            }
        }

        return false;
    }

    public long bytes() {
        long var1 = 0L;
        Iterator var3 = this.ㅤࣺ࣬ࣾ().iterator();

        while (var3.hasNext()) {
            ㅤࣦࣣࣨ var4;
            if ((var4 = (ㅤࣦࣣࣨ)var3.next()).ㅤࣦࣨࣻ != null) {
                var1 += var4.ㅤࣦࣨࣻ.bytes();
            }
        }

        return var1;
    }

    public ArrayList<ㅤࣦࣣࣨ> ㅤࣺ࣬ࣾ() {
        ArrayDeque var1 = new ArrayDeque<>(this.ㅤ࣮࣭ࣺ);
        ArrayList var2 = new ArrayList();

        while (!var1.isEmpty()) {
            ㅤࣦࣣࣨ var3 = (ㅤࣦࣣࣨ)var1.removeFirst();
            var2.add(var3);
            if (var3 instanceof ㅤࣣࣷࣽ var4) {
                var1.addAll(var4.ㅤ࣮࣭ࣺ());
            }
        }

        return var2;
    }

    public boolean simulation() {
        Iterator var1 = this.ㅤ࣮࣭ࣺ.iterator();

        while (var1.hasNext()) {
            if (((ㅤࣦࣣࣨ)var1.next()).ㅤࣦࣨࣻ.simulation()) {
                return true;
            }
        }

        return this.ㅤ࣯ࣴ࣪.get();
    }

    public boolean multiplePaths() {
        Iterator var1 = this.ㅤ࣮࣭ࣺ.iterator();

        while (var1.hasNext()) {
            if (((ㅤࣦࣣࣨ)var1.next()).ㅤࣦࣨࣻ.multiplePaths()) {
                return true;
            }
        }

        return false;
    }
}
