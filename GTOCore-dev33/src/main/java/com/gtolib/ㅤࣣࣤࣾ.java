package com.gtolib;

import appeng.api.crafting.IPatternDetails;
import appeng.api.networking.crafting.ICraftingPlan;
import appeng.api.stacks.AEKey;
import appeng.api.stacks.GenericStack;
import appeng.api.stacks.KeyCounter;
import com.gto.fastcollection.fastutil.O2LOpenCacheHashMap;
import java.util.concurrent.atomic.AtomicLong;

public abstract sealed class ㅤࣣࣤࣾ implements ICraftingPlan permits ㅤࣣࣷࣥ, ㅤ࣮ࣻࣽ {
    public final AEKey ㅤࣲ࣯ࣣ;
    public O2LOpenCacheHashMap<IPatternDetails> ㅤࣲࣦࣻ;
    public KeyCounter ㅤ࣭ࣤࣳ;
    public KeyCounter ㅤࣰࣥࣳ;
    public KeyCounter ㅤ࣭ࣩࣶ;
    public KeyCounter ㅤࣹࣦ࣪;
    public KeyCounter ㅤࣲࣶࣥ;
    public KeyCounter ㅤࣩࣴࣻ;
    public AtomicLong ㅤ࣮ࣽࣨ;

    protected ㅤࣣࣤࣾ(AEKey var1) {
        this.ㅤࣲ࣯ࣣ = var1;
    }

    public void ㅤࣦࣵࣥ(long var1) {
        this.ㅤ࣮ࣽࣨ = new AtomicLong(var1);
    }

    public void ㅤࣦࣵࣥ() {
        this.ㅤࣲࣦࣻ = new O2LOpenCacheHashMap();
        this.ㅤ࣭ࣤࣳ = new KeyCounter();
        this.ㅤࣰࣥࣳ = new KeyCounter();
        this.ㅤ࣭ࣩࣶ = new KeyCounter();
        this.ㅤࣹࣦ࣪ = new KeyCounter();
        this.ㅤࣩࣴࣻ = new KeyCounter();
        this.ㅤࣲࣶࣥ = new KeyCounter();
    }

    public O2LOpenCacheHashMap<IPatternDetails> ㅤ࣮࣭ࣺ() {
        return this.ㅤࣲࣦࣻ;
    }

    public KeyCounter missingItems() {
        return this.ㅤ࣭ࣤࣳ;
    }

    public KeyCounter emittedItems() {
        return this.ㅤࣰࣥࣳ;
    }

    public KeyCounter usedItems() {
        return this.ㅤ࣭ࣩࣶ;
    }

    public KeyCounter ㅤࣦࣨࣻ() {
        return this.ㅤࣹࣦ࣪;
    }

    public GenericStack finalOutput() {
        return new GenericStack(this.ㅤࣲ࣯ࣣ, this.ㅤ࣮ࣽࣨ.get());
    }
}
