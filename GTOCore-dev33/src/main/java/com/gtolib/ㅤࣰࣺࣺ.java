package com.gtolib;

import appeng.menu.guisync.PacketWritable;
import net.minecraft.network.FriendlyByteBuf;

public record ㅤࣰࣺࣺ(ㅤࣵࣥࣵ map) implements PacketWritable {
    public ㅤࣰࣺࣺ(FriendlyByteBuf var1) {
        this(new ㅤࣵࣥࣵ(var1));
    }

    public ㅤࣰࣺࣺ(ㅤࣵࣥࣵ map) {
        this.map = map;
    }

    public void writeToPacket(FriendlyByteBuf var1) {
        this.map.writeToPacket(var1);
    }
}
