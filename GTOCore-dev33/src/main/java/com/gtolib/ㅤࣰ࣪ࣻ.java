package com.gtolib;

import com.gtolib.api.wireless.energy.EnergyAccount;
import com.gtolib.api.wireless.energy.EnergyPort;
import com.suried.gtoutils.level.LevelStore;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap;
import java.util.Collections;
import java.util.List;
import net.minecraft.server.level.ServerLevel;

public final class ㅤࣰ࣪ࣻ {
    private static final LevelStore<ㅤࣰ࣪ࣻ> ㅤࣦࣵࣥ = LevelStore.create(ㅤࣰ࣪ࣻ::new);
    private final Reference2ObjectOpenHashMap<EnergyAccount, ObjectArrayList<EnergyPort>> ㅤࣺ࣬ࣾ = new Reference2ObjectOpenHashMap();

    public static ㅤࣰ࣪ࣻ ㅤࣦࣵࣥ(ServerLevel var0) {
        return (ㅤࣰ࣪ࣻ)ㅤࣦࣵࣥ.get(var0);
    }

    public static List<EnergyPort> ㅤࣦࣵࣥ(ServerLevel var0, EnergyAccount var1) {
        ㅤࣰ࣪ࣻ var2;
        if ((var2 = (ㅤࣰ࣪ࣻ)ㅤࣦࣵࣥ.getIfPresent(var0)) == null) {
            return Collections.emptyList();
        }

        ObjectArrayList var3;
        return (List<EnergyPort>)((var3 = (ObjectArrayList)var2.ㅤࣺ࣬ࣾ.get(var1)) == null ? Collections.emptyList() : var3);
    }

    public void ㅤࣦࣵࣥ(EnergyPort var1) {
        ObjectArrayList var2 = (ObjectArrayList)this.ㅤࣺ࣬ࣾ.computeIfAbsent(var1.ㅤ࣮࣭ࣺ, var0 -> new ObjectArrayList());
        var1.ㅤࣱࣳࣥ = var2.size();
        var1.ㅤࣥࣼࣷ = this;
        var2.add(var1);
    }

    public void ㅤࣺ࣬ࣾ(EnergyPort var1) {
        ObjectArrayList var2 = (ObjectArrayList)this.ㅤࣺ࣬ࣾ.get(var1.ㅤ࣮࣭ࣺ);
        int var3 = var1.ㅤࣱࣳࣥ;
        if (var2 != null && var3 >= 0 && var3 < var2.size() && var2.get(var3) == var1) {
            EnergyPort var4;
            if ((var4 = (EnergyPort)var2.remove(var2.size() - 1)) != var1) {
                var2.set(var3, var4);
                var4.ㅤࣱࣳࣥ = var3;
            }

            if (var2.isEmpty()) {
                this.ㅤࣺ࣬ࣾ.remove(var1.ㅤ࣮࣭ࣺ);
            }
        }

        var1.ㅤࣱࣳࣥ = -1;
        var1.ㅤࣥࣼࣷ = null;
    }
}
