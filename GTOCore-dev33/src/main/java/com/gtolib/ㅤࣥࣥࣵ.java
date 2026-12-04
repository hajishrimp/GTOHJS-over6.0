package com.gtolib;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import lombok.Generated;

public final class ㅤࣥࣥࣵ {
    private final Method ㅤࣦࣵࣥ;
    private final Object ㅤࣺ࣬ࣾ;

    public static ㅤࣥࣥࣵ ㅤࣦࣵࣥ(Object var0, String var1, Class<?>... var2) {
        return new ㅤࣥࣥࣵ(var0, var0.getClass(), var1, var2);
    }

    public static ㅤࣥࣥࣵ ㅤࣦࣵࣥ(Class<?> var0, String var1, Class<?>... var2) {
        return new ㅤࣥࣥࣵ(null, var0, var1, var2);
    }

    private ㅤࣥࣥࣵ(Object var1, Class<?> var2, String var3, Class<?>... var4) {
        this.ㅤࣺ࣬ࣾ = var1;

        try {
            this.ㅤࣦࣵࣥ = var2.getDeclaredMethod(var3, var4);
            this.ㅤࣦࣵࣥ.setAccessible(true);
        } catch (NoSuchMethodException var5) {
            throw new RuntimeException(var5);
        }
    }

    public void ㅤࣦࣵࣥ(Object... var1) throws InvocationTargetException, IllegalAccessException {
        this.ㅤࣦࣵࣥ.invoke(this.ㅤࣺ࣬ࣾ, var1);
    }

    @Generated
    public Method ㅤࣦࣵࣥ() {
        return this.ㅤࣦࣵࣥ;
    }
}
