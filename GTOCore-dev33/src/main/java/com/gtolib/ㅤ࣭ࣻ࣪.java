package com.gtolib;

import appeng.menu.guisync.PacketWritable;
import com.gto.fastcollection.fastutil.O2OOpenCacheHashMap;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.FriendlyByteBuf;
import org.jetbrains.annotations.Nullable;

public class ㅤ࣭ࣻ࣪ implements PacketWritable {
    private Map<String, ㅤ࣭ࣻ࣪.ㅤࣩࣸࣻ> ㅤࣦࣵࣥ;

    public ㅤ࣭ࣻ࣪() {
        this.ㅤࣦࣵࣥ = new O2OOpenCacheHashMap();
    }

    public ㅤ࣭ࣻ࣪(FriendlyByteBuf var1) {
        int var2 = var1.readVarInt();
        this.ㅤࣦࣵࣥ = new O2OOpenCacheHashMap(var2);

        for (int var3 = 0; var3 < var2; var3++) {
            String var4 = var1.readUtf();
            int var5 = var1.readVarInt();
            int var6 = var1.readVarInt();
            this.ㅤࣦࣵࣥ.put(var4, new ㅤ࣭ࣻ࣪.ㅤࣩࣸࣻ(var4, var5, var6));
        }
    }

    public void ㅤࣦࣵࣥ(CompoundTag var1, String var2) {
        if (!var1.contains(var2, 10)) {
            this.ㅤࣦࣵࣥ = new O2OOpenCacheHashMap();
        } else {
            var1 = var1.getCompound(var2);
            this.ㅤࣦࣵࣥ = new O2OOpenCacheHashMap();

            for (String var3 : var1.getAllKeys()) {
                CompoundTag var4 = var1.getCompound(var3);
                this.ㅤࣦࣵࣥ.put(var3, new ㅤ࣭ࣻ࣪.ㅤࣩࣸࣻ(var3, var4.getInt("rows"), var4.getInt("columns")));
            }
        }
    }

    public void ㅤࣺ࣬ࣾ(CompoundTag var1, String var2) {
        CompoundTag var3 = new CompoundTag();

        for (Entry var5 : this.ㅤࣦࣵࣥ.entrySet()) {
            CompoundTag var6;
            (var6 = new CompoundTag()).putInt("rows", ((ㅤ࣭ࣻ࣪.ㅤࣩࣸࣻ)var5.getValue()).ㅤࣺ࣬ࣾ);
            var6.putInt("columns", ((ㅤ࣭ࣻ࣪.ㅤࣩࣸࣻ)var5.getValue()).ㅤ࣮࣭ࣺ);
            var3.put((String)var5.getKey(), var6);
        }

        var1.put(var2, var3);
    }

    public void writeToPacket(FriendlyByteBuf var1) {
        var1.writeVarInt(this.ㅤࣦࣵࣥ.size());

        for (Entry var3 : this.ㅤࣦࣵࣥ.entrySet()) {
            var1.writeUtf((String)var3.getKey());
            var1.writeVarInt(((ㅤ࣭ࣻ࣪.ㅤࣩࣸࣻ)var3.getValue()).ㅤࣺ࣬ࣾ);
            var1.writeVarInt(((ㅤ࣭ࣻ࣪.ㅤࣩࣸࣻ)var3.getValue()).ㅤ࣮࣭ࣺ);
        }
    }

    public void ㅤࣦࣵࣥ(ㅤ࣭ࣻ࣪.ㅤࣩࣸࣻ var1) {
        this.ㅤࣦࣵࣥ.put(var1.ㅤࣦࣵࣥ, new ㅤ࣭ࣻ࣪.ㅤࣩࣸࣻ(var1.ㅤࣦࣵࣥ, var1.ㅤࣺ࣬ࣾ, var1.ㅤ࣮࣭ࣺ));
    }

    @Nullable
    public ㅤ࣭ࣻ࣪.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(String var1) {
        return var1 != null && this.ㅤࣦࣵࣥ.containsKey(var1) ? this.ㅤࣦࣵࣥ.get(var1) : null;
    }

    public ㅤࣽࣵ࣪ ㅤࣦࣵࣥ() {
        return new ㅤࣽࣵ࣪(this);
    }

    public static class ㅤࣩࣸࣻ {
        public String ㅤࣦࣵࣥ;
        public int ㅤࣺ࣬ࣾ;
        public int ㅤ࣮࣭ࣺ;

        public ㅤࣩࣸࣻ(String var1, int var2, int var3) {
            this.ㅤࣦࣵࣥ = var1;
            this.ㅤࣺ࣬ࣾ = var2;
            this.ㅤ࣮࣭ࣺ = var3;
        }

        public ㅤࣩࣸࣻ() {
            this("", 0, 0);
        }
    }
}
