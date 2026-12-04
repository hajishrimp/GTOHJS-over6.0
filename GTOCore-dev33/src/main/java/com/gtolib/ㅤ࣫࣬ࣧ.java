package com.gtolib;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonParseException;
import com.google.gson.JsonPrimitive;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import com.gto.fastcollection.fastutil.O2OOpenCacheHashMap;
import java.io.File;
import java.lang.reflect.Type;
import java.nio.file.Files;
import java.util.Map;
import java.util.stream.Collectors;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.fml.loading.FMLPaths;

@OnlyIn(Dist.CLIENT)
public class ㅤ࣫࣬ࣧ {
    private static Map<ResourceLocation, String> ㅤࣺ࣬ࣾ;
    private static final Gson ㅤ࣮࣭ࣺ = new GsonBuilder().registerTypeAdapter(ResourceLocation.class, new ㅤ࣫࣬ࣧ.ㅤࣩࣸࣻ()).setPrettyPrinting().create();
    public static File ㅤࣦࣵࣥ = new File(FMLPaths.CONFIGDIR.get().toFile(), "me2in1category.json");

    public static void ㅤࣦࣵࣥ() {
        if (ㅤࣦࣵࣥ.exists()) {
            try {
                ㅤࣺ࣬ࣾ = ((Map)ㅤ࣮࣭ࣺ.fromJson(Files.newBufferedReader(ㅤࣦࣵࣥ.toPath()), Map.class))
                    .entrySet()
                    .stream()
                    .collect(
                        Collectors.toMap(
                            var0 -> ResourceLocation.tryParse(var0.getKey().toString()),
                            var0 -> var0.getValue().toString(),
                            (var0, var1x) -> var1x,
                            O2OOpenCacheHashMap::new
                        )
                    );
                return;
            } catch (Exception var2) {
                var2.printStackTrace();
            }
        }

        ㅤࣺ࣬ࣾ = new O2OOpenCacheHashMap();

        try {
            if (!ㅤࣦࣵࣥ.createNewFile()) {
                throw new Exception("Failed to create config file");
            }

            Files.writeString(ㅤࣦࣵࣥ.toPath(), ㅤ࣮࣭ࣺ.toJson(ㅤࣺ࣬ࣾ));
        } catch (Exception var1) {
            var1.printStackTrace();
        }
    }

    public static void ㅤࣺ࣬ࣾ() {
        try {
            Files.writeString(ㅤࣦࣵࣥ.toPath(), ㅤ࣮࣭ࣺ.toJson(ㅤࣺ࣬ࣾ));
        } catch (Exception var1) {
            var1.printStackTrace();
        }
    }

    public static Map<ResourceLocation, String> ㅤ࣮࣭ࣺ() {
        return ㅤࣺ࣬ࣾ;
    }

    public static void ㅤࣦࣵࣥ(ResourceLocation var0, String var1) {
        ㅤࣺ࣬ࣾ.put(var0, var1);
        ㅤࣺ࣬ࣾ();
    }

    public static void ㅤࣦࣵࣥ(ResourceLocation var0) {
        ㅤࣺ࣬ࣾ.remove(var0);
        ㅤࣺ࣬ࣾ();
    }

    static {
        ㅤࣦࣵࣥ();
    }

    static class ㅤࣩࣸࣻ implements JsonDeserializer<ResourceLocation>, JsonSerializer<ResourceLocation> {
        public JsonElement ㅤࣦࣵࣥ(ResourceLocation var1, Type var2, JsonSerializationContext var3) {
            return (JsonElement)(var1 == null ? JsonNull.INSTANCE : new JsonPrimitive(var1.toString()));
        }

        public ResourceLocation ㅤࣦࣵࣥ(JsonElement var1, Type var2, JsonDeserializationContext var3) throws JsonParseException {
            if (var1 != null && !var1.isJsonNull()) {
                String var4;
                ResourceLocation var5;
                if ((var5 = ResourceLocation.tryParse(var4 = var1.getAsString())) == null) {
                    throw new JsonParseException("Invalid ResourceLocation: " + var4);
                } else {
                    return var5;
                }
            } else {
                return null;
            }
        }
    }
}
