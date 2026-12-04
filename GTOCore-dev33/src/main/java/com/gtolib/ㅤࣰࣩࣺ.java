package com.gtolib;

import java.util.HashMap;
import java.util.function.Supplier;
import net.minecraft.network.FriendlyByteBuf;

public interface ㅤࣰࣩࣺ extends ㅤࣺࣻࣤ {
    static ㅤࣰࣩࣺ ㅤࣦࣵࣥ(FriendlyByteBuf var0, Supplier<ㅤࣰࣾࣼ> var1) {
        try {
            int var2;
            if ((var2 = var0.readVarInt()) == 0) {
                return (ㅤࣰࣩࣺ)var1.get();
            }

            HashMap var3 = new HashMap(var2);

            for (int var4 = 0; var4 < var2; var4++) {
                String var5 = var0.readUtf();
                ㅤࣰࣩࣺ var6 = ㅤࣦࣵࣥ(var0, var1);
                var3.put(var6 instanceof ㅤ࣭ࣧ࣬ ? var5.intern() : var5, var6);
            }

            ㅤࣱࣴࣥ var8;
            (var8 = new ㅤࣱࣴࣥ()).ㅤࣦࣵࣥ = var3;
            return var8;
        } catch (RuntimeException var7) {
            return null;
        }
    }

    static ㅤࣰࣩࣺ ㅤࣦࣵࣥ(FriendlyByteBuf var0) {
        try {
            int var1;
            if ((var1 = var0.readVarInt()) <= 0) {
                ㅤࣦࣽࣨ var7 = new ㅤࣦࣽࣨ();
                if (var1 < 0) {
                    byte[] var9 = new byte[-var1];
                    var0.readBytes(var9);
                    var7.ㅤࣦࣵࣥ = var9;
                }

                return var7;
            } else {
                HashMap var2 = new HashMap(var1);

                for (int var3 = 0; var3 < var1; var3++) {
                    String var4 = var0.readUtf();
                    ㅤࣰࣩࣺ var5 = ㅤࣦࣵࣥ(var0);
                    var2.put(var5 instanceof ㅤ࣭ࣧ࣬ ? var4.intern() : var4, var5);
                }

                ㅤࣱࣴࣥ var8;
                (var8 = new ㅤࣱࣴࣥ()).ㅤࣦࣵࣥ = var2;
                return var8;
            }
        } catch (RuntimeException var6) {
            return null;
        }
    }

    void ㅤࣦࣵࣥ(FriendlyByteBuf var1, boolean var2);
}
