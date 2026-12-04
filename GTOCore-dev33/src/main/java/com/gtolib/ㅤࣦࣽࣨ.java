package com.gtolib;

import net.minecraft.network.FriendlyByteBuf;

public class ㅤࣦࣽࣨ extends ㅤࣹࣨࣷ {
    @Override
    public void ㅤࣦࣵࣥ(FriendlyByteBuf var1, boolean var2) {
        if (var2 && this.ㅤࣦࣵࣥ != null && (var2 = this.ㅤࣦࣵࣥ.length) > 0) {
            var1.writeVarInt(-var2);
            var1.writeBytes(this.ㅤࣦࣵࣥ);
        } else {
            var1.writeByte(0);
        }
    }
}
