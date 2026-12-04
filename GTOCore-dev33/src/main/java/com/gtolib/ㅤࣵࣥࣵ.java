package com.gtolib;

import appeng.menu.guisync.PacketWritable;
import com.gto.fastcollection.fastutil.O2OOpenCacheHashMap;
import java.awt.Point;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.FriendlyByteBuf;
import org.jetbrains.annotations.Nullable;

public class ㅤࣵࣥࣵ implements PacketWritable {
    public Map<String, Point> ㅤࣦࣵࣥ;

    public ㅤࣵࣥࣵ() {
        this.ㅤࣦࣵࣥ = new O2OOpenCacheHashMap();
    }

    public ㅤࣵࣥࣵ(Map<String, Point> var1) {
        this.ㅤࣦࣵࣥ = var1;
    }

    public ㅤࣵࣥࣵ(FriendlyByteBuf var1) {
        int var2 = var1.readVarInt();
        this.ㅤࣦࣵࣥ = new O2OOpenCacheHashMap(var2);

        for (int var3 = 0; var3 < var2; var3++) {
            String var4 = var1.readUtf();
            int var5 = var1.readVarInt();
            int var6 = var1.readVarInt();
            this.ㅤࣦࣵࣥ.put(var4, new Point(var5, var6));
        }
    }

    public void ㅤࣦࣵࣥ(CompoundTag var1, String var2) {
        if (!var1.contains(var2, 10)) {
            this.ㅤࣦࣵࣥ = new O2OOpenCacheHashMap();
        } else {
            var1 = var1.getCompound(var2);
            this.ㅤࣦࣵࣥ = new O2OOpenCacheHashMap();

            for (String var3 : var1.getAllKeys()) {
                CompoundTag var4;
                int var5 = (var4 = var1.getCompound(var3)).getInt("x");
                int var8 = var4.getInt("y");
                this.ㅤࣦࣵࣥ.put(var3, new Point(var5, var8));
            }
        }
    }

    public void ㅤࣺ࣬ࣾ(CompoundTag var1, String var2) {
        CompoundTag var3 = new CompoundTag();

        for (Entry var5 : this.ㅤࣦࣵࣥ.entrySet()) {
            CompoundTag var6;
            (var6 = new CompoundTag()).putInt("x", ((Point)var5.getValue()).x);
            var6.putInt("y", ((Point)var5.getValue()).y);
            var3.put((String)var5.getKey(), var6);
        }

        var1.put(var2, var3);
    }

    public void writeToPacket(FriendlyByteBuf var1) {
        var1.writeVarInt(this.ㅤࣦࣵࣥ.size());

        for (Entry var3 : this.ㅤࣦࣵࣥ.entrySet()) {
            var1.writeUtf((String)var3.getKey());
            var1.writeVarInt(((Point)var3.getValue()).x);
            var1.writeVarInt(((Point)var3.getValue()).y);
        }
    }

    public void ㅤࣦࣵࣥ(ㅤࣵࣥࣵ.ㅤࣩࣸࣻ var1) {
        this.ㅤࣦࣵࣥ.put(var1.ㅤࣦࣵࣥ, new Point(var1.ㅤࣺ࣬ࣾ, var1.ㅤ࣮࣭ࣺ));
    }

    @Nullable
    public Point ㅤࣦࣵࣥ(String var1) {
        return var1 != null && this.ㅤࣦࣵࣥ.containsKey(var1) ? this.ㅤࣦࣵࣥ.get(var1) : null;
    }

    public ㅤࣰࣺࣺ ㅤࣦࣵࣥ() {
        return new ㅤࣰࣺࣺ(this);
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
