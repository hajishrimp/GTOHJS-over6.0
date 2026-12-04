package com.gtolib;

import appeng.client.gui.me.patternaccess.PatternSlot;
import appeng.menu.guisync.PacketWritable;
import java.util.ArrayList;
import java.util.List;
import lombok.Generated;
import net.minecraft.network.FriendlyByteBuf;

public class ㅤ࣭࣬ࣨ implements PacketWritable {
    private List<Integer> ㅤࣦࣵࣥ;
    private List<Long> ㅤࣺ࣬ࣾ;

    public ㅤ࣭࣬ࣨ() {
        this.ㅤࣦࣵࣥ = new ArrayList<>();
        this.ㅤࣺ࣬ࣾ = new ArrayList<>();
    }

    public ㅤ࣭࣬ࣨ(FriendlyByteBuf var1) {
        int var2 = var1.readInt();
        this.ㅤࣦࣵࣥ = new ArrayList<>(var2);
        this.ㅤࣺ࣬ࣾ = new ArrayList<>(var2);

        for (int var3 = 0; var3 < var2; var3++) {
            this.ㅤࣦࣵࣥ.add(var1.readInt());
            this.ㅤࣺ࣬ࣾ.add(var1.readLong());
        }
    }

    public void ㅤࣦࣵࣥ(PatternSlot var1) {
        this.ㅤࣦࣵࣥ.add(var1.getSlotIndex());
        this.ㅤࣺ࣬ࣾ.add(var1.getMachineInv().getServerId());
    }

    public void ㅤࣦࣵࣥ(ㅤ࣭࣬ࣨ var1) {
        this.ㅤࣦࣵࣥ.addAll(var1.ㅤࣦࣵࣥ());
        this.ㅤࣺ࣬ࣾ.addAll(var1.ㅤࣺ࣬ࣾ());
    }

    public void writeToPacket(FriendlyByteBuf var1) {
        int var2 = this.ㅤࣦࣵࣥ.size();
        var1.writeInt(var2);

        for (int var3 = 0; var3 < var2; var3++) {
            var1.writeInt(this.ㅤࣦࣵࣥ.get(var3));
            var1.writeLong(this.ㅤࣺ࣬ࣾ.get(var3));
        }
    }

    @Generated
    public void ㅤࣦࣵࣥ(List<Integer> var1) {
        this.ㅤࣦࣵࣥ = var1;
    }

    @Generated
    public void ㅤࣺ࣬ࣾ(List<Long> var1) {
        this.ㅤࣺ࣬ࣾ = var1;
    }

    @Generated
    public List<Integer> ㅤࣦࣵࣥ() {
        return this.ㅤࣦࣵࣥ;
    }

    @Generated
    public List<Long> ㅤࣺ࣬ࣾ() {
        return this.ㅤࣺ࣬ࣾ;
    }
}
