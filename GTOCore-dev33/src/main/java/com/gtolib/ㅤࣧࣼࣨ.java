package com.gtolib;

import net.minecraft.nbt.LongTag;
import net.minecraft.nbt.Tag;

public class ㅤࣧࣼࣨ implements ㅤ࣭࣫ࣥ {
    private final long ㅤࣦࣵࣥ;

    public ㅤࣧࣼࣨ(long var1) {
        this.ㅤࣦࣵࣥ = var1;
    }

    @Override
    public String ㅤࣦࣵࣥ() {
        return "scheduled_deletion";
    }

    @Override
    public long ㅤࣺ࣬ࣾ() {
        return this.ㅤࣦࣵࣥ;
    }

    @Override
    public Tag ㅤࣦࣨࣻ() {
        return LongTag.valueOf(this.ㅤࣦࣵࣥ);
    }

    @Override
    public ㅤ࣭࣫ࣥ ㅤࣦࣵࣥ(Tag var1) {
        return new ㅤࣧࣼࣨ(((LongTag)var1).getAsLong());
    }
}
