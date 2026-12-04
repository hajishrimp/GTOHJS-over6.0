package com.gtolib;

import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableMap.Builder;
import com.google.gson.JsonElement;
import com.google.gson.JsonParseException;
import com.gregtechceu.gtceu.common.data.GTRecipes;
import com.gregtechceu.gtceu.data.pack.GTDynamicDataPack;
import com.gto.fastcollection.fastutil.O2OOpenCacheHashMap;
import com.gtocore.common.data.GTORecipes;
import com.gtolib.mixin.RecipeHelperAccessor;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.GsonHelper;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeManager;
import net.minecraftforge.common.crafting.CraftingHelper;
import net.minecraftforge.common.crafting.conditions.ICondition.IContext;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

public final class ㅤࣰ࣮ࣦ {
    private ㅤࣰ࣮ࣦ() {
    }

    public static void ㅤࣦࣵࣥ(ㅤࣺࣺ࣭ var0, Map<ResourceLocation, JsonElement> var1, IContext var2, CallbackInfo var3) {
        var3.cancel();
        if (GTORecipes.cache) {
            var0.gtolib$setRecipes(GTORecipes.RECIPES_CACHE);
            var0.gtolib$setByName(GTORecipes.BYNAME_CACHE);
        } else {
            GTORecipes.cache = true;
            long var4 = System.currentTimeMillis();
            var0.gtolib$setHasErrors(false);
            O2OOpenCacheHashMap var11 = new O2OOpenCacheHashMap();
            O2OOpenCacheHashMap var6 = new O2OOpenCacheHashMap(16384);
            Iterator var10 = var1.entrySet().iterator();

            while (var10.hasNext()) {
                Entry var7;
                ResourceLocation var8;
                if (!(var8 = (ResourceLocation)(var7 = (Entry)var10.next()).getKey()).getPath().isEmpty() && var8.getPath().charAt(0) != '_') {
                    try {
                        Recipe var12;
                        Recipe var13;
                        if ((
                                !((JsonElement)var7.getValue()).isJsonObject()
                                    || CraftingHelper.processConditions(((JsonElement)var7.getValue()).getAsJsonObject(), "conditions", var2)
                            )
                            && (var12 = GTORecipes.fromJson(var8, GsonHelper.convertToJsonObject((JsonElement)var7.getValue(), "top element"), var2)) != null
                            && (var13 = GTORecipes.convert(var12)) != null) {
                            ((Map)var11.computeIfAbsent(var13.getType(), var0x -> new HashMap())).put(var8, var13);
                            var6.put(var8, var13);
                        }
                    } catch (IllegalArgumentException | JsonParseException var9) {
                    }
                }
            }

            GTRecipes.RECIPE_MAP.forEach((var2x, var3x) -> {
                ((Map)var11.computeIfAbsent(var3x.getType(), var0xx -> new HashMap())).put(var2x, var3x);
                var6.put(var2x, var3x);
            });
            var0.gtolib$setRecipes(var11);
            var0.gtolib$setByName(var6);
            RecipeHelperAccessor.addRecipes((RecipeManager)var0);
            var0.gtolib$setRecipes(ImmutableMap.copyOf(var0.gtolib$getRecipes()));
            var0.gtolib$setByName(ImmutableMap.copyOf(var0.gtolib$getByName()));
            GTORecipes.RECIPES_CACHE = var0.gtolib$getRecipes();
            GTORecipes.BYNAME_CACHE = var0.gtolib$getByName();
            GTOCore.LOGGER.info("Loaded {} recipes, took {}ms", GTORecipes.BYNAME_CACHE.size(), System.currentTimeMillis() - var4);
            GTDynamicDataPack.clearServer();
            RecipeHelperAccessor.getProviders().clear();
        }
    }

    public static void ㅤࣦࣵࣥ(ㅤࣺࣺ࣭ var0, Iterable<Recipe<?>> var1, CallbackInfo var2) {
        var2.cancel();
        if (GTORecipes.cache) {
            var0.gtolib$setRecipes(GTORecipes.RECIPES_CACHE);
            var0.gtolib$setByName(GTORecipes.BYNAME_CACHE);
        } else {
            ArrayList var4;
            (var4 = new ArrayList((Collection)var1)).addAll(GTRecipes.RECIPE_MAP.values());
            var0.gtolib$setHasErrors(false);
            O2OOpenCacheHashMap var5 = new O2OOpenCacheHashMap();
            Builder var3 = ImmutableMap.builder();
            var4.forEach(var2x -> {
                Map var4x = (Map)var5.computeIfAbsent(var2x.getType(), var0xx -> new HashMap());
                ResourceLocation var3x = var2x.getId();
                Recipe var5x = var4x.put(var3x, var2x);
                var3.put(var3x, var2x);
                if (var5x != null) {
                    throw new IllegalStateException("Duplicate recipe ignored with ID " + var3x);
                }
            });
            var0.gtolib$setRecipes(ImmutableMap.copyOf(var5));
            var0.gtolib$setByName(var3.build());
        }
    }
}
