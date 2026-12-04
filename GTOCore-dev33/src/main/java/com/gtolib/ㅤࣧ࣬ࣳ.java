package com.gtolib;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import com.gto.datasynclib.datastream.codec.StreamCodec;
import com.gto.datasynclib.util.ByteBufCodecExtends;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.VarHandle;
import lombok.Generated;
import net.minecraft.network.FriendlyByteBuf;

public final class ㅤࣧ࣬ࣳ {
    private static final VarHandle ㅤࣺ࣬ࣾ;
    public static final StreamCodec<FriendlyByteBuf, JsonElement> ㅤࣦࣵࣥ;

    public static Object ㅤࣦࣵࣥ(JsonPrimitive var0) {
        return (Object)ㅤࣺ࣬ࣾ.get((JsonPrimitive)var0);
    }

    @Generated
    private ㅤࣧ࣬ࣳ() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }

    static {
        try {
            ㅤࣺ࣬ࣾ = MethodHandles.privateLookupIn(JsonPrimitive.class, MethodHandles.lookup()).findVarHandle(JsonPrimitive.class, "value", Object.class);
        } catch (Exception var1) {
            throw new ExceptionInInitializerError(var1);
        }

        ㅤࣦࣵࣥ = ByteBufCodecExtends.JSON_CODEC;
    }
}
