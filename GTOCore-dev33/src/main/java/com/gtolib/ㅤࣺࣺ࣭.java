package com.gtolib;

import java.util.Map;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeType;

public interface ㅤࣺࣺ࣭ {
    Map<RecipeType<?>, Map<ResourceLocation, Recipe<?>>> gtolib$getRecipes();

    void gtolib$setRecipes(Map<RecipeType<?>, Map<ResourceLocation, Recipe<?>>> var1);

    Map<ResourceLocation, Recipe<?>> gtolib$getByName();

    void gtolib$setByName(Map<ResourceLocation, Recipe<?>> var1);

    void gtolib$setHasErrors(boolean var1);
}
