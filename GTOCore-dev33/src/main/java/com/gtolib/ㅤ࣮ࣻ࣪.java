package com.gtolib;

import com.gto.fastcollection.fastutil.O2OOpenCacheHashMap;
import com.gtolib.api.wireless.WirelessManaContainer;
import java.math.BigInteger;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.world.level.saveddata.SavedData;
import org.jetbrains.annotations.NotNull;

public final class ㅤ࣮ࣻ࣪ extends SavedData {
    public static ㅤ࣮ࣻ࣪ ㅤࣦࣵࣥ = new ㅤ࣮ࣻ࣪();
    public final Map<UUID, WirelessManaContainer> ㅤࣺ࣬ࣾ = new O2OOpenCacheHashMap();

    public ㅤ࣮ࣻ࣪(CompoundTag var1) {
        ListTag var4 = var1.getList("all", 10);

        for (int var2 = 0; var2 < var4.size(); var2++) {
            WirelessManaContainer var3 = ㅤࣦࣵࣥ(var4.getCompound(var2));
            this.ㅤࣺ࣬ࣾ.put(var3.ㅤ࣮࣭ࣺ(), var3);
        }
    }

    @NotNull
    public CompoundTag save(@NotNull CompoundTag var1) {
        ListTag var2 = new ListTag();
        Iterator var3 = this.ㅤࣺ࣬ࣾ.values().iterator();

        while (var3.hasNext()) {
            CompoundTag var4;
            if (!(var4 = ㅤࣦࣵࣥ((WirelessManaContainer)var3.next())).isEmpty()) {
                var2.add(var4);
            }
        }

        var1.put("all", var2);
        return var1;
    }

    private static WirelessManaContainer ㅤࣦࣵࣥ(CompoundTag var0) {
        String var1 = var0.getString("mana");
        return new WirelessManaContainer(var0.getUUID("uuid"), new BigInteger(var1.isEmpty() ? "0" : var1));
    }

    private static CompoundTag ㅤࣦࣵࣥ(WirelessManaContainer var0) {
        CompoundTag var1 = new CompoundTag();
        BigInteger var2;
        if (!Objects.equals(var2 = var0.getStorage(), BigInteger.ZERO)) {
            var1.putString("mana", var2.toString());
        }

        if (!var1.isEmpty()) {
            var1.putUUID("uuid", var0.ㅤ࣮࣭ࣺ());
        }

        return var1;
    }

    public ㅤ࣮ࣻ࣪() {
    }
}
