package com.gtolib.mixin.emi.apiimpl;

import dev.emi.emi.api.EmiApi;
import dev.emi.emi.api.recipe.EmiRecipe;
import dev.emi.emi.api.recipe.EmiRecipeCategory;
import dev.emi.emi.api.stack.EmiIngredient;
import it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap;
import java.util.List;
import java.util.Map;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(EmiApi.class)
public interface EmiApiAccessor {
    @Invoker(value = "setPages", remap = false)
    static void invokeSetPages(Map<EmiRecipeCategory, List<EmiRecipe>> var0, EmiIngredient var1) {
        throw new AssertionError();
    }

    @Invoker(value = "mapRecipes", remap = false)
    static Reference2ObjectOpenHashMap<EmiRecipeCategory, List<EmiRecipe>> invokeMapRecipes(List<EmiRecipe> var0) {
        throw new AssertionError();
    }
}
