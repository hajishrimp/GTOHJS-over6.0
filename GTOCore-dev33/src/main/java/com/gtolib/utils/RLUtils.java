package com.gtolib.utils;

import com.gto.datasynclib.datastream.codec.StreamCodec;
import io.github.nutant.leanobject.LeanObject;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;

public final class RLUtils {
    public static final StreamCodec<FriendlyByteBuf, ResourceLocation> ㅤࣦࣵࣥ = new StreamCodec<FriendlyByteBuf, ResourceLocation>() {
        public void ㅤࣦࣵࣥ(FriendlyByteBuf var1, ResourceLocation var2) {
            var1.writeUtf(var2.getNamespace());
            var1.writeUtf(var2.getPath());
        }

        public ResourceLocation ㅤࣦࣵࣥ(FriendlyByteBuf var1) {
            return new ResourceLocation(var1.readUtf().intern(), (String)LeanObject.PATH_INTERNER.intern(var1.readUtf()), null);
        }
    };
    public static final ResourceLocation ㅤࣺ࣬ࣾ = new ResourceLocation("gtocore", "empty", null);

    private RLUtils() {
    }

    public static ResourceLocation fromNamespaceAndPath(String var0, String var1) {
        return new ResourceLocation(var0, var1, null);
    }

    public static ResourceLocation parse(String var0) {
        String var1 = "minecraft";
        String var2 = var0;
        int var3;
        if ((var3 = var0.indexOf(58)) >= 0) {
            var2 = var0.substring(var3 + 1);
            if (var3 > 0) {
                var1 = var0.substring(0, var3);
            }
        }

        return new ResourceLocation(var1, var2, null);
    }

    public static ResourceLocation ㅤࣺ࣬ࣾ(String var0) {
        return fromNamespaceAndPath("c", var0);
    }

    public static ResourceLocation mc(String var0) {
        return fromNamespaceAndPath("minecraft", var0);
    }

    public static ResourceLocation forge(String var0) {
        return fromNamespaceAndPath("forge", var0);
    }

    public static ResourceLocation sp(String var0) {
        return fromNamespaceAndPath("sophisticatedbackpacks", var0);
    }

    public static ResourceLocation fd(String var0) {
        return fromNamespaceAndPath("farmersdelight", var0);
    }

    public static ResourceLocation fr(String var0) {
        return fromNamespaceAndPath("farmersrespite", var0);
    }

    public static ResourceLocation ad(String var0) {
        return fromNamespaceAndPath("ad_astra", var0);
    }

    public static ResourceLocation bot(String var0) {
        return fromNamespaceAndPath("botania", var0);
    }

    public static ResourceLocation exbot(String var0) {
        return fromNamespaceAndPath("extrabotany", var0);
    }

    public static ResourceLocation ars(String var0) {
        return fromNamespaceAndPath("ars_nouveau", var0);
    }

    public static ResourceLocation ae(String var0) {
        return fromNamespaceAndPath("ae2", var0);
    }

    public static ResourceLocation ㅤ࣭ࣩࣶ(String var0) {
        return fromNamespaceAndPath("mythicbotany", var0);
    }

    public static ResourceLocation ㅤࣹࣦ࣪(String var0) {
        return fromNamespaceAndPath("functionalstorage", var0);
    }
}
