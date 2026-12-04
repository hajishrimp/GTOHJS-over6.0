package com.gtolib;

import appeng.api.stacks.AEKey;
import appeng.api.stacks.GenericStack;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;

final class ㅤ࣯ࣶࣻ {
    private ㅤ࣯ࣶࣻ() {
    }

    static List<AEKey> ㅤࣦࣵࣥ(ㅤࣺࣤࣵ var0, AEKey var1) {
        ArrayList var2 = new ArrayList(var0.ㅤࣺ࣬ࣾ.size());
        Iterator var4 = var0.ㅤࣺ࣬ࣾ.iterator();

        while (var4.hasNext()) {
            GenericStack var3;
            if (!Objects.equals((var3 = (GenericStack)var4.next()).what(), var1)) {
                var2.add(var3.what());
            }
        }

        return var2;
    }

    static List<AEKey> ㅤࣦࣵࣥ(List<ㅤࣦࣣࣨ> var0) {
        LinkedHashSet var1 = new LinkedHashSet();

        for (ㅤࣦࣣࣨ var2 : var0) {
            var1.addAll(var2.ㅤࣦࣵࣥ());
        }

        return new ArrayList<>(var1);
    }

    static LinkedHashSet<AEKey> ㅤࣺ࣬ࣾ(List<ㅤࣦࣣࣨ> var0) {
        LinkedHashSet var1 = new LinkedHashSet();

        for (ㅤࣦࣣࣨ var2 : var0) {
            var1.add(var2.ㅤࣺ࣬ࣾ);
        }

        return var1;
    }
}
