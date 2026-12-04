package com.gtolib.gtm.recipe.editor;

import com.lowdragmc.lowdraglib.gui.modular.ModularUIContainer;
import dev.emi.emi.api.recipe.EmiRecipe;
import dev.emi.emi.api.recipe.handler.EmiCraftContext;
import java.util.function.Predicate;

@FunctionalInterface
public interface CraftAction {
    boolean ㅤࣦࣵࣥ(EmiRecipe var1, EmiCraftContext<ModularUIContainer> var2, boolean var3);

    static void registerCanCraftOverride(CraftAction var0) {
        GTEmiRecipeHandler.ㅤࣦࣵࣥ.add(var0);
    }

    static void registerSupportsRecipe(Predicate<EmiRecipe> var0) {
        GTEmiRecipeHandler.ㅤࣺ࣬ࣾ.add(var0);
    }

    static void startReloadRegistration() {
        GTEmiRecipeHandler.ㅤࣦࣵࣥ.clear();
        GTEmiRecipeHandler.ㅤࣺ࣬ࣾ.clear();
    }
}
