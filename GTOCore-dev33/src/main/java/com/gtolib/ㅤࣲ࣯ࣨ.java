package com.gtolib;

import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;

public final class ㅤࣲ࣯ࣨ<K, V> extends ConcurrentHashMap<K, V> {
    private final Function<K, V> ㅤࣦࣵࣥ;

    public ㅤࣲ࣯ࣨ(Function<K, V> var1) {
        this.ㅤࣦࣵࣥ = var1;
    }

    public V ㅤࣦࣵࣥ(K var1) {
        return super.computeIfAbsent((K)var1, this.ㅤࣦࣵࣥ);
    }
}
