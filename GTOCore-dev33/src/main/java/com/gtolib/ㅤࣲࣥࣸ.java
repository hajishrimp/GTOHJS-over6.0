package com.gtolib;

import java.lang.reflect.Field;
import lombok.Generated;

public final class ㅤࣲࣥࣸ<T> {
    private final Field ㅤࣦࣵࣥ;
    private final Object ㅤࣺ࣬ࣾ;

    public static <T> ㅤࣲࣥࣸ<T> ㅤࣦࣵࣥ(Object var0, Class<?> var1, String var2) {
        return new ㅤࣲࣥࣸ<>(var0, var1, var2);
    }

    public static <T> ㅤࣲࣥࣸ<T> ㅤࣦࣵࣥ(Object var0, String var1) {
        return new ㅤࣲࣥࣸ<>(var0, var0.getClass(), var1);
    }

    public static <T> ㅤࣲࣥࣸ<T> ㅤࣦࣵࣥ(Class<?> var0, String var1) {
        return new ㅤࣲࣥࣸ<>(null, var0, var1);
    }

    private ㅤࣲࣥࣸ(Object var1, Class<?> var2, String var3) {
        this.ㅤࣺ࣬ࣾ = var1;

        try {
            (var1 = var2.getDeclaredField(var3)).setAccessible(true);
        } catch (NoSuchFieldException var4) {
            throw new RuntimeException(var4);
        }

        this.ㅤࣦࣵࣥ = var1;
    }

    public T ㅤࣦࣵࣥ() throws IllegalAccessException {
        return (T)this.ㅤࣦࣵࣥ.get(this.ㅤࣺ࣬ࣾ);
    }

    public void ㅤࣦࣵࣥ(T var1) throws IllegalAccessException {
        this.ㅤࣦࣵࣥ.set(this.ㅤࣺ࣬ࣾ, var1);
    }

    @Generated
    public Field ㅤࣺ࣬ࣾ() {
        return this.ㅤࣦࣵࣥ;
    }
}
