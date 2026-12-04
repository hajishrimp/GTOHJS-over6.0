package com.gtolib;

import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;

public record ㅤࣴࣧࣼ(String key, String cn, String en) {
    public ㅤࣴࣧࣼ(String key, String cn, String en) {
        this.key = key;
        this.cn = cn;
        this.en = en;
    }

    public MutableComponent ㅤࣦࣵࣥ(Object... var1) {
        return Component.translatable(this.key, var1);
    }

    public boolean ㅤࣦࣵࣥ() {
        return this.en.contains("%s");
    }
}
