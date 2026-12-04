package com.gtolib;

import java.lang.reflect.Field;
import lombok.Generated;
import sun.misc.Unsafe;

public final class ㅤࣱࣣ࣬ {
    private static Unsafe ㅤࣦࣵࣥ;
    private static boolean ㅤࣺ࣬ࣾ;

    public static boolean ㅤࣦࣵࣥ(Class<?> var0, String var1, Object var2) {
        Unsafe var3;
        if ((var3 = ㅤࣦࣵࣥ()) == null) {
            return false;
        }

        try {
            Field var5 = var0.getDeclaredField(var1);
            var3.putObject(var3.staticFieldBase(var5), var3.staticFieldOffset(var5), var2);
            return true;
        } catch (Throwable var4) {
            return false;
        }
    }

    public static boolean ㅤࣦࣵࣥ(Object var0, Class<?> var1, String var2, Object var3) {
        Unsafe var4;
        if ((var4 = ㅤࣦࣵࣥ()) == null) {
            return false;
        }

        try {
            Field var6 = var1.getDeclaredField(var2);
            var4.putObject(var0, var4.objectFieldOffset(var6), var3);
            return true;
        } catch (Throwable var5) {
            return false;
        }
    }

    public static Object ㅤࣦࣵࣥ(Class<?> var0, String var1) {
        try {
            Field var3;
            (var3 = var0.getDeclaredField(var1)).setAccessible(true);
            return var3.get(null);
        } catch (Throwable var2) {
            return null;
        }
    }

    public static Unsafe ㅤࣦࣵࣥ() {
        if (ㅤࣦࣵࣥ == null && !ㅤࣺ࣬ࣾ) {
            try {
                Field var0;
                (var0 = Unsafe.class.getDeclaredField("theUnsafe")).setAccessible(true);
                ㅤࣦࣵࣥ = (Unsafe)var0.get(null);
            } catch (Throwable var1) {
                ㅤࣺ࣬ࣾ = true;
            }
        }

        return ㅤࣦࣵࣥ;
    }

    @Generated
    private ㅤࣱࣣ࣬() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }
}
