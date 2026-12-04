package com.gtolib;

import java.util.List;
import net.minecraft.network.chat.Component;

public class ㅤࣰ࣮ࣤ extends RuntimeException {
    public final List<Component> ㅤࣦࣵࣥ;

    public ㅤࣰ࣮ࣤ(List<Component> var1) {
        super(ㅤࣦࣵࣥ(var1));
        this.ㅤࣦࣵࣥ = var1;
    }

    private static String ㅤࣦࣵࣥ(List<Component> var0) {
        StringBuilder var1 = new StringBuilder();

        for (int var2 = 0; var2 < var0.size(); var2++) {
            if (var2 > 0) {
                var1.append(" | ");
            }

            var1.append(((Component)var0.get(var2)).getString());
        }

        return var1.toString();
    }
}
