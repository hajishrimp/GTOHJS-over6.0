package com.gtolib;

import appeng.api.crafting.IPatternDetails;
import appeng.api.stacks.AEKey;
import appeng.api.stacks.AEKeyLongMap;
import it.unimi.dsi.fastutil.objects.Reference2LongOpenHashMap;
import java.util.ArrayList;
import lombok.Generated;

public class ㅤࣣࣵࣼ {
    private final ArrayList<IPatternDetails> ㅤࣦࣵࣥ = new ArrayList<>();
    private final AEKeyLongMap ㅤࣺ࣬ࣾ = new AEKeyLongMap();

    public void ㅤࣦࣵࣥ(IPatternDetails var1) {
        this.ㅤࣦࣵࣥ.add(var1);
    }

    public void ㅤࣦࣵࣥ(AEKey var1, long var2) {
        this.ㅤࣺ࣬ࣾ.addTo(var1, var2);
    }

    @Override
    public final boolean equals(Object var1) {
        return var1 instanceof ㅤࣣࣵࣼ var2 ? this.ㅤࣦࣵࣥ.equals(var2.ㅤࣦࣵࣥ) && this.ㅤࣺ࣬ࣾ.equals(var2.ㅤࣺ࣬ࣾ) : false;
    }

    @Override
    public int hashCode() {
        return this.ㅤࣦࣵࣥ.hashCode() * 31 + this.ㅤࣺ࣬ࣾ.hashCode();
    }

    public Reference2LongOpenHashMap<AEKey> ㅤࣦࣵࣥ() {
        return this.ㅤࣺ࣬ࣾ;
    }

    @Generated
    public ArrayList<IPatternDetails> ㅤࣺ࣬ࣾ() {
        return this.ㅤࣦࣵࣥ;
    }
}
