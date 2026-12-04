package com.gtolib;

import com.gregtechceu.gtceu.api.recipe.GTRecipeDefinition;
import com.gregtechceu.gtceu.api.recipe.RecipeHelper;
import com.gregtechceu.gtceu.api.recipe.content.ContentList;
import com.gregtechceu.gtceu.api.recipe.content.KeyIngredient;
import java.util.ArrayList;
import java.util.List;

public final class ㅤࣱࣻࣾ extends RecipeHelper {
    public static List<KeyIngredient> ㅤࣦࣵࣥ(GTRecipeDefinition var0) {
        return ㅤࣦࣵࣥ(var0.itemInputs);
    }

    public static List<KeyIngredient> ㅤࣺ࣬ࣾ(GTRecipeDefinition var0) {
        return ㅤࣦࣵࣥ(var0.fluidInputs);
    }

    private static List<KeyIngredient> ㅤࣦࣵࣥ(ContentList var0) {
        ArrayList var1 = new ArrayList(var0.size());

        for (int var2 = 0; var2 < var0.size(); var2++) {
            if (var0.chance(var2) > 0) {
                var1.add(var0.ingredient(var2));
            }
        }

        return var1;
    }
}
