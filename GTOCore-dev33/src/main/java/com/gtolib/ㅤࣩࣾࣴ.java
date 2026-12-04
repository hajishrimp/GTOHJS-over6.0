package com.gtolib;

import com.gtolib.api.data.Dimension;
import com.gtolib.api.wireless.energy.EnergyAccount;
import com.gtolib.api.wireless.energy.EnergyPort;
import com.gtolib.api.wireless.energy.GridDemo;
import com.gtolib.api.wireless.energy.GridNode;
import com.gtolib.api.wireless.energy.PortKind;
import com.gtolib.api.wireless.energy.Provider;
import com.gtolib.api.wireless.energy.ProviderRegistry;
import com.gtolib.api.wireless.energy.U126;
import com.gtolib.api.wireless.energy.WirelessGrid;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import it.unimi.dsi.fastutil.objects.ObjectListIterator;
import it.unimi.dsi.fastutil.objects.Reference2DoubleOpenHashMap;
import it.unimi.dsi.fastutil.objects.Reference2DoubleMap.Entry;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Collections;
import java.util.List;
import net.minecraft.core.GlobalPos;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

public final class ㅤࣩࣾࣴ {
    private final WirelessGrid ㅤࣦࣵࣥ;
    private final EnergyAccount ㅤࣺ࣬ࣾ;
    private final ServerPlayer ㅤ࣮࣭ࣺ;
    private final Reference2DoubleOpenHashMap<ResourceKey<Level>> ㅤࣦࣨࣻ = new Reference2DoubleOpenHashMap();
    private final ObjectArrayList<ㅤࣩࣾࣴ.ㅤࣩࣸࣻ> ㅤ࣯ࣴ࣪ = new ObjectArrayList();
    private int ㅤࣱࣳࣥ;

    public ㅤࣩࣾࣴ(WirelessGrid var1, EnergyAccount var2, ServerPlayer var3) {
        this.ㅤࣦࣵࣥ = var1;
        this.ㅤࣺ࣬ࣾ = var2;
        this.ㅤ࣮࣭ࣺ = var3;
    }

    ㅤࣩࣾࣴ ㅤࣦࣵࣥ(Dimension var1, int var2, int var3, double var4) {
        ResourceKey var8;
        GlobalPos var6 = GridDemo.ㅤࣦࣵࣥ(var8 = var1.ㅤࣹࣳࣷ(), this.ㅤࣱࣳࣥ++);
        BigInteger var9 = BigInteger.TWO.pow(var2);
        int var7 = Math.max(5, (12 - var3) * 6);
        this.ㅤࣦࣵࣥ
            .ㅤࣦࣵࣥ(
                this.ㅤࣺ࣬ࣾ,
                new Provider.ㅤ࣯ࣩࣥ(
                    var6, this.ㅤ࣮࣭ࣺ.getUUID(), Collections.singletonList(new Provider.Unit(-1, 1, var9, var7)), ProviderRegistry.ㅤࣦࣵࣥ(var3), 1125899906842624L
                )
            );
        this.ㅤࣦࣨࣻ.put(var8, var4);
        return this;
    }

    ㅤࣩࣾࣴ ㅤࣦࣵࣥ(Dimension var1, Dimension var2, int var3) {
        return this.ㅤࣦࣵࣥ(var1, var2, var3, 1);
    }

    ㅤࣩࣾࣴ ㅤࣦࣵࣥ(Dimension var1, Dimension var2, int var3, int var4) {
        for (int var5 = 0; var5 < var4; var5++) {
            GlobalPos var6 = GridDemo.ㅤࣦࣵࣥ(var1.ㅤࣹࣳࣷ(), this.ㅤࣱࣳࣥ++);
            this.ㅤࣦࣵࣥ.ㅤࣦࣵࣥ(this.ㅤࣺ࣬ࣾ, new Provider.ㅤࣩࣸࣻ(var6, this.ㅤ࣮࣭ࣺ.getUUID(), ProviderRegistry.ㅤࣺ࣬ࣾ(var3), 99999999, var2.ㅤࣹࣳࣷ()));
        }

        return this;
    }

    ㅤࣩࣾࣴ ㅤࣦࣵࣥ(Dimension var1, long var2) {
        this.ㅤ࣯ࣴ࣪.add(new ㅤࣩࣾࣴ.ㅤࣩࣸࣻ(var1.ㅤࣹࣳࣷ(), var2, false));
        return this;
    }

    ㅤࣩࣾࣴ ㅤࣺ࣬ࣾ(Dimension var1, long var2) {
        this.ㅤ࣯ࣴ࣪.add(new ㅤࣩࣾࣴ.ㅤࣩࣸࣻ(var1.ㅤࣹࣳࣷ(), var2, true));
        return this;
    }

    public void ㅤࣦࣵࣥ(List<EnergyPort> var1) {
        this.ㅤࣺ࣬ࣾ.ㅤࣲࣦࣻ();
        ObjectIterator var2 = this.ㅤࣦࣨࣻ.reference2DoubleEntrySet().iterator();

        while (var2.hasNext()) {
            Entry var3 = (Entry)var2.next();
            this.ㅤࣦࣵࣥ((ResourceKey<Level>)var3.getKey(), var3.getDoubleValue());
        }

        ObjectListIterator var4 = this.ㅤ࣯ࣴ࣪.iterator();

        while (var4.hasNext()) {
            ㅤࣩࣾࣴ.ㅤࣩࣸࣻ var5 = (ㅤࣩࣾࣴ.ㅤࣩࣸࣻ)var4.next();
            EnergyPort var6;
            if ((var6 = this.ㅤࣦࣵࣥ(var5)) != null) {
                var1.add(var6);
            }
        }
    }

    private void ㅤࣦࣵࣥ(ResourceKey<Level> var1, double var2) {
        GridNode var4;
        if ((var4 = this.ㅤࣺ࣬ࣾ.ㅤࣦࣵࣥ(var1)).ㅤࣲࣦࣻ()) {
            BigInteger var5 = new BigDecimal(var4.ㅤ࣯ࣴ࣪()).multiply(BigDecimal.valueOf(Math.max(0.0, Math.min(1.0, var2)))).toBigInteger();
            var4.ㅤࣹ࣪ࣵ();
            var4.ㅤࣦࣵࣥ(U126.hi(var5), U126.lo(var5), null);
            this.ㅤࣺ࣬ࣾ.ㅤࣦࣵࣥ(var4);
        }
    }

    @Nullable
    private EnergyPort ㅤࣦࣵࣥ(ㅤࣩࣾࣴ.ㅤࣩࣸࣻ var1) {
        ServerLevel var2;
        if ((var2 = this.ㅤ࣮࣭ࣺ.server.getLevel(var1.dimension)) == null) {
            return null;
        }

        EnergyPort var5 = EnergyPort.forTeam(PortKind.HATCH, this.ㅤ࣮࣭ࣺ.getUUID(), var2);
        long var3 = var1.rate;
        if (var1.produce) {
            var5.ㅤࣦࣵࣥ(var2x -> {
                var2x.ㅤ࣮࣭ࣺ(var3);
                return 1;
            });
        } else {
            var5.ㅤࣦࣵࣥ(var2x -> {
                var2x.ㅤࣺ࣬ࣾ(var3);
                return 1;
            });
        }

        var5.ㅤࣱࣳࣥ();
        return var5;
    }

    record ㅤࣩࣸࣻ(ResourceKey<Level> dimension, long rate, boolean produce) {
        ㅤࣩࣸࣻ(ResourceKey<Level> dimension, long rate, boolean produce) {
            this.dimension = dimension;
            this.rate = rate;
            this.produce = produce;
        }
    }
}
