package com.gtolib;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.gto.datasynclib.datastream.codec.ByteBufCodecs;
import com.gtocore.common.data.GTOLoots;
import com.gtocore.common.data.GTORecipes;
import com.gtocore.data.recipe.RecipeFilter;
import com.gtolib.cache.CacheManager;
import com.gtolib.utils.FileUtils;
import com.gtolib.utils.GTOUtils;
import com.gtolib.utils.RLUtils;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.locks.ReentrantLock;
import java.util.function.Predicate;
import net.minecraft.resources.FileToIdConverter;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.util.GsonHelper;

public final class ㅤ࣭ࣹࣻ {
    private ㅤ࣭ࣹࣻ() {
    }

    public static void ㅤࣦࣵࣥ(ResourceManager var0, String var1, Gson var2, Map<ResourceLocation, JsonElement> var3) {
        File var5;
        ReentrantLock var6;
        (var6 = FileUtils.ㅤ࣮࣭ࣺ(var5 = CacheManager.getCacheFile("json/" + var1))).lock();

        Map var4;
        try {
            if (CacheManager.ㅤ࣯ࣴ࣪() && var5.exists()) {
                var4 = FileUtils.loadFromFile(var5, ByteBufCodecs.map(HashMap::new, RLUtils.ㅤࣦࣵࣥ, ㅤࣧ࣬ࣳ.ㅤࣦࣵࣥ));
            } else {
                Predicate var7;
                switch (var1) {
                    case "advancements":
                        return;
                    case "recipes":
                        if (GTORecipes.cache) {
                            return;
                        }

                        var7 = RecipeFilter.getJsonFilter();
                        break;
                    case "loot_tables":
                        if (GTOLoots.cache) {
                            return;
                        }

                        var7 = GTOLoots.getFilter();
                        break;
                    default:
                        var7 = null;
                }

                var4 = new HashMap();
                FileToIdConverter var12;
                (var12 = FileToIdConverter.json(var1)).listMatchingResources(var0).forEach((var4x, var5x) -> {
                    ResourceLocation var9 = var12.fileToId(var4x);
                    if (var7 == null || !var7.test(var9)) {
                        try (BufferedReader var10 = var5x.openAsReader()) {
                            JsonElement var11x = (JsonElement)GsonHelper.fromJson(var2, var10, JsonElement.class);
                            var4.put(var9, var11x);
                        } catch (IOException var8) {
                        }
                    }
                });
                if (CacheManager.ㅤ࣯ࣴ࣪()) {
                    GTOUtils.ㅤࣦࣵࣥ(var6, () -> FileUtils.saveToFile(var4, var5, ByteBufCodecs.map(HashMap::new, RLUtils.ㅤࣦࣵࣥ, ㅤࣧ࣬ࣳ.ㅤࣦࣵࣥ)));
                }
            }
        } finally {
            var6.unlock();
        }

        var3.putAll(var4);
    }
}
