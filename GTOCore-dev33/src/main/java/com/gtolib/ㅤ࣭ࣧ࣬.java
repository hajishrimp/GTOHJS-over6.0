package com.gtolib;

import java.nio.file.Path;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import java.util.function.BiConsumer;
import java.util.function.Supplier;

public class ㅤ࣭ࣧ࣬ implements ㅤࣳࣽ࣫, ㅤࣺࣻࣤ {
    public Map<String, ㅤࣺࣻࣤ> ㅤࣦࣵࣥ;

    public void ㅤࣦࣵࣥ(Supplier<ㅤࣰࣾࣼ> var1) {
        Iterator var2 = this.ㅤࣦࣵࣥ.entrySet().iterator();

        while (var2.hasNext()) {
            Entry var3;
            Object var4;
            if ((var4 = (ㅤ࣭ࣧ࣬)(var3 = (Entry)var2.next()).getValue()) instanceof ㅤ࣭ࣧ࣬) {
                if ((var4 = var4).ㅤࣦࣵࣥ()) {
                    var3.setValue((ㅤࣺࣻࣤ)var1.get());
                } else {
                    var4.ㅤࣦࣵࣥ(var1);
                }
            }
        }
    }

    public boolean ㅤࣦࣵࣥ() {
        return this.ㅤࣦࣵࣥ == null || this.ㅤࣦࣵࣥ.isEmpty();
    }

    @Override
    public void clearCache() {
        if (!this.ㅤࣦࣵࣥ()) {
            Iterator var1 = this.ㅤࣦࣵࣥ.entrySet().iterator();

            while (var1.hasNext()) {
                Entry var2;
                ㅤࣺࣻࣤ var3;
                if ((var3 = (ㅤࣺࣻࣤ)(var2 = (Entry)var1.next()).getValue()) instanceof ㅤࣹࣨࣷ) {
                    var2.setValue(ㅤࣰࣾࣼ.ㅤࣺ࣬ࣾ);
                } else if (var3 instanceof ㅤࣳࣽ࣫) {
                    ㅤࣳࣽ࣫ var4;
                    (var4 = (ㅤࣳࣽ࣫)var3).clearCache();
                }
            }
        }
    }

    @Override
    public void ㅤࣦࣵࣥ(String var1, Path var2, String var3, BiConsumer var4) {
        this.ㅤࣦࣵࣥ.forEach((var4x, var5) -> var5.ㅤࣦࣵࣥ(var1, var2, var3 + "/" + var4x, var4));
    }
}
