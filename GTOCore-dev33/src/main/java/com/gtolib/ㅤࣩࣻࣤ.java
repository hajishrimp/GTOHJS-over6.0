package com.gtolib;

import appeng.api.stacks.AEKey;
import appeng.api.stacks.AEKeyObjectMap;
import it.unimi.dsi.fastutil.objects.Reference2ObjectMap.Entry;
import java.util.Iterator;
import org.jetbrains.annotations.NotNull;

public class ㅤࣩࣻࣤ implements Iterable<Entry<AEKey, ㅤࣣࣵࣼ>> {
    private final AEKeyObjectMap<AEKey, ㅤࣣࣵࣼ> ㅤࣦࣵࣥ = new AEKeyObjectMap();

    public ㅤࣣࣵࣼ ㅤࣦࣵࣥ(AEKey var1) {
        return (ㅤࣣࣵࣼ)this.ㅤࣦࣵࣥ.computeIfAbsent(var1, var0 -> new ㅤࣣࣵࣼ());
    }

    public int ㅤࣦࣵࣥ() {
        return this.ㅤࣦࣵࣥ.size();
    }

    public ㅤࣣࣵࣼ ㅤࣺ࣬ࣾ(AEKey var1) {
        return (ㅤࣣࣵࣼ)this.ㅤࣦࣵࣥ.get(var1);
    }

    @NotNull
    @Override
    public Iterator<Entry<AEKey, ㅤࣣࣵࣼ>> iterator() {
        return this.ㅤࣦࣵࣥ.reference2ObjectEntrySet().fastIterator();
    }

    @Override
    public final boolean equals(Object var1) {
        return var1 instanceof ㅤࣩࣻࣤ var2 ? this.ㅤࣦࣵࣥ.equals(var2.ㅤࣦࣵࣥ) : false;
    }

    @Override
    public int hashCode() {
        return this.ㅤࣦࣵࣥ.hashCode();
    }
}
