package com.gtolib.patch;

import com.google.common.util.concurrent.AtomicDouble;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.google.gson.internal.LazilyParsedNumber;
import com.gtolib.ㅤࣧ࣬ࣳ;
import com.mojang.serialization.DynamicOps;
import com.mojang.serialization.JsonOps;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public final class FastJsonOps extends JsonOps {
    public static final FastJsonOps INSTANCE = new FastJsonOps(false);
    public static final FastJsonOps ㅤࣺ࣬ࣾ = new FastJsonOps(true);

    public FastJsonOps(boolean var1) {
        super(var1);
    }

    public <U> U convertTo(DynamicOps<U> var1, JsonElement var2) {
        JsonPrimitive var5 = var2;
        switch (var5) {
            case JsonNull var24:
                return (U)var1.empty();
            case JsonObject var23:
                return (U)this.convertMap(var1, var23);
            case JsonArray var22:
                return (U)this.convertList(var1, var22);
            case JsonPrimitive var26:
                return (U)(switch (ㅤࣧ࣬ࣳ.ㅤࣦࣵࣥ(var5 = var5)) {
                    case Boolean var21 -> (Object)var1.createBoolean(var21);
                    case String var20 -> (Object)var1.createString(var20);
                    case Byte var19 -> (Object)var1.createByte(var19);
                    case Short var18 -> (Object)var1.createShort(var18);
                    case Integer var17 -> (Object)var1.createInt(var17);
                    case Long var16 -> (Object)var1.createLong(var16);
                    case Float var15 -> (Object)var1.createFloat(var15);
                    case Double var14 -> (Object)var1.createDouble(var14);
                    case AtomicInteger var13 -> (Object)var1.createInt(var13.get());
                    case AtomicLong var12 -> (Object)var1.createLong(var12.get());
                    case AtomicDouble var11 -> (Object)var1.createDouble(var11.get());
                    case LazilyParsedNumber var10 -> (Object)ㅤࣦࣵࣥ(var1, var10);
                    case BigInteger var9 -> (Object)ㅤࣦࣵࣥ(var1, var9);
                    case BigDecimal var8 -> (Object)ㅤࣦࣵࣥ(var1, var8);
                    case Number var7 -> (Object)ㅤࣦࣵࣥ(var1, new BigDecimal(var7.toString()));
                    default -> throw new IllegalStateException("Unsupported JsonPrimitive value type: " + var5);
                });
            default:
                return null;
        }
    }

    private static <U> U ㅤࣦࣵࣥ(DynamicOps<U> var0, LazilyParsedNumber var1) {
        try {
            long var2;
            if ((byte)(var2 = Long.parseLong(var1.toString())) == var2) {
                return (U)var0.createByte((byte)var2);
            } else if ((short)var2 == var2) {
                return (U)var0.createShort((short)var2);
            } else {
                return (U)((int)var2 == var2 ? var0.createInt((int)var2) : var0.createLong(var2));
            }
        } catch (NumberFormatException var5) {
            double var3;
            return (U)((float)(var3 = var1.doubleValue()) == var3 ? var0.createFloat((float)var3) : var0.createDouble(var3));
        }
    }

    private static <U> U ㅤࣦࣵࣥ(DynamicOps<U> var0, BigInteger var1) {
        try {
            long var2;
            if ((byte)(var2 = var1.longValueExact()) == var2) {
                return (U)var0.createByte((byte)var2);
            } else if ((short)var2 == var2) {
                return (U)var0.createShort((short)var2);
            } else {
                return (U)((int)var2 == var2 ? var0.createInt((int)var2) : var0.createLong(var2));
            }
        } catch (ArithmeticException var5) {
            double var3;
            return (U)((float)(var3 = var1.doubleValue()) == var3 ? var0.createFloat((float)var3) : var0.createDouble(var3));
        }
    }

    private static <U> U ㅤࣦࣵࣥ(DynamicOps<U> var0, BigDecimal var1) {
        try {
            long var2;
            if ((byte)(var2 = var1.longValueExact()) == var2) {
                return (U)var0.createByte((byte)var2);
            } else if ((short)var2 == var2) {
                return (U)var0.createShort((short)var2);
            } else {
                return (U)((int)var2 == var2 ? var0.createInt((int)var2) : var0.createLong(var2));
            }
        } catch (ArithmeticException var5) {
            double var3;
            return (U)((float)(var3 = var1.doubleValue()) == var3 ? var0.createFloat((float)var3) : var0.createDouble(var3));
        }
    }
}
