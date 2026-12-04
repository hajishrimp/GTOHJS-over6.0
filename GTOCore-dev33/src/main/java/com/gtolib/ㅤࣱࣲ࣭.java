package com.gtolib;

import appeng.api.stacks.AEKey;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import net.minecraft.network.chat.Component;

public final class ㅤࣱࣲ࣭ extends ㅤࣦࣣࣨ implements ㅤࣣࣷࣽ {
    public final List<ㅤࣦࣣࣨ> ㅤࣦࣵࣥ;

    public ㅤࣱࣲ࣭(AEKey var1, List<ㅤࣦࣣࣨ> var2, ㅤࣣࣷࣥ var3) {
        super(var1, var3);
        this.ㅤࣦࣵࣥ = var2;
    }

    public static boolean ㅤࣦࣵࣥ(List<ㅤࣦࣣࣨ> var0) {
        ArrayList var1 = new ArrayList(var0.size());

        for (ㅤࣦࣣࣨ var2 : var0) {
            var1.add(var2.ㅤࣺ࣬ࣾ);
        }

        throw new ㅤࣰ࣮ࣤ(ㅤࣱࣹ࣬.ㅤࣦࣵࣥ(var1));
    }

    @Override
    public List<AEKey> ㅤࣦࣵࣥ() {
        LinkedHashSet var1 = ㅤ࣯ࣶࣻ.ㅤࣺ࣬ࣾ(this.ㅤࣦࣵࣥ);
        LinkedHashSet var2 = new LinkedHashSet();
        Iterator var3 = this.ㅤࣦࣵࣥ.iterator();

        while (var3.hasNext()) {
            for (AEKey var5 : ((ㅤࣦࣣࣨ)var3.next()).ㅤࣦࣵࣥ()) {
                if (!var1.contains(var5)) {
                    var2.add(var5);
                }
            }
        }

        return new ArrayList<>(var2);
    }

    @Override
    public Component ㅤࣺ࣬ࣾ() {
        return Component.translatable("gtocore.crafting2.component.composite");
    }

    @Override
    public List<ㅤࣦࣣࣨ> ㅤ࣮࣭ࣺ() {
        return this.ㅤࣦࣵࣥ;
    }

    @Override
    public boolean equals(Object var1) {
        if (this == var1) {
            return true;
        } else {
            return var1 instanceof ㅤࣱࣲ࣭ var2 ? Objects.equals(this.ㅤࣺ࣬ࣾ, var2.ㅤࣺ࣬ࣾ) && ㅤ࣯ࣶࣻ.ㅤࣺ࣬ࣾ(this.ㅤࣦࣵࣥ).equals(ㅤ࣯ࣶࣻ.ㅤࣺ࣬ࣾ(var2.ㅤࣦࣵࣥ)) : false;
        }
    }

    @Override
    public int hashCode() {
        return 31 * this.ㅤࣺ࣬ࣾ.hashCode() + ㅤ࣯ࣶࣻ.ㅤࣺ࣬ࣾ(this.ㅤࣦࣵࣥ).hashCode();
    }

    @Override
    public String toString() {
        return "MultiCompositeComponent(" + this.ㅤࣺ࣬ࣾ + ", " + this.ㅤࣦࣵࣥ + ")";
    }
}
