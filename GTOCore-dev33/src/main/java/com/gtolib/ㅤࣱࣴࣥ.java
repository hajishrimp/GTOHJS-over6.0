package com.gtolib;

import java.util.Map.Entry;
import net.minecraft.network.FriendlyByteBuf;

public class ㅤࣱࣴࣥ extends ㅤ࣭ࣧ࣬ implements ㅤࣰࣩࣺ {
    public static int ㅤࣺ࣬ࣾ;

    @Override
    public void ㅤࣦࣵࣥ(FriendlyByteBuf var1, boolean var2) {
        var1.writeVarInt(this.ㅤࣦࣵࣥ.size());

        for (Entry var4 : this.ㅤࣦࣵࣥ.entrySet()) {
            var1.writeUtf((String)var4.getKey());
            ((ㅤࣰࣩࣺ)var4.getValue()).ㅤࣦࣵࣥ(var1, var2);
        }
    }

    static {
        new ㅤࣸࣽࣨ();
    }
}
