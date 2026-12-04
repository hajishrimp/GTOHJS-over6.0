package com.gtolib.api.client;

import com.google.gson.JsonArray;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.gtolib.ㅤࣸ࣪ࣸ;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.util.GsonHelper;
import net.minecraftforge.client.model.geometry.IGeometryLoader;

public final class YLayeredModelLoader implements IGeometryLoader<ㅤࣸ࣪ࣸ> {
    public static final YLayeredModelLoader INSTANCE = new YLayeredModelLoader();

    private YLayeredModelLoader() {
    }

    public ㅤࣸ࣪ࣸ ㅤࣦࣵࣥ(JsonObject var1, JsonDeserializationContext var2) throws JsonParseException {
        JsonArray var12;
        if ((var12 = GsonHelper.getAsJsonArray(GsonHelper.getAsJsonObject(var1, "y_layered"), "layers")).isEmpty()) {
            throw new JsonParseException("gtocore:y_layered requires at least one dynamic layer");
        }

        ArrayList var13 = new ArrayList(var12.size());

        for (int var3 = 0; var3 < var12.size(); var3++) {
            JsonObject var4;
            String var5 = GsonHelper.getAsString(var4 = GsonHelper.convertToJsonObject(var12.get(var3), "y_layered.layers[" + var3 + "]"), "source");
            String var6 = GsonHelper.getAsString(var4, "texture", ㅤࣦࣵࣥ(var5));
            Integer var7 = var4.has("tint_index") ? GsonHelper.getAsInt(var4, "tint_index") : null;
            int var8 = GsonHelper.getAsInt(var4, "columns", 1);
            int var9 = GsonHelper.getAsInt(var4, "rows", 1);
            boolean var10 = GsonHelper.getAsBoolean(var4, "wrap", true);
            boolean var11 = GsonHelper.getAsBoolean(var4, "replace", true);
            float var14 = GsonHelper.getAsFloat(var4, "depth_offset", var11 ? 0.0F : 0.001F * (var3 + 1));
            if (var8 <= 0 || var9 <= 0) {
                throw new JsonParseException("gtocore:y_layered layer grid must be at least 1x1");
            }

            var13.add(new ㅤࣸ࣪ࣸ.ㅤࣩࣸࣻ(var5, var6, var7, var8, var9, var10, var11, var14));
        }

        return new ㅤࣸ࣪ࣸ(List.copyOf(var13));
    }

    private static String ㅤࣦࣵࣥ(String var0) {
        return !var0.startsWith("#") && !var0.contains(":") && !var0.contains("/") ? "#" + var0 : var0;
    }
}
