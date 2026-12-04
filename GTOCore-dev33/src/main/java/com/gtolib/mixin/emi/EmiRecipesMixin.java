package com.gtolib.mixin.emi;

import com.gtolib.ㅤࣣࣤࣷ;
import dev.emi.emi.api.recipe.EmiRecipe;
import dev.emi.emi.api.recipe.EmiRecipeCategory;
import dev.emi.emi.api.stack.EmiIngredient;
import dev.emi.emi.registry.EmiRecipes;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.function.Predicate;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(EmiRecipes.class)
public final class EmiRecipesMixin {
    @Shadow(remap = false)
    private static Reference2ObjectOpenHashMap<EmiRecipeCategory, ObjectArrayList<EmiIngredient>> workstations;
    @Shadow(remap = false)
    private static List<EmiRecipe> recipes;

    @Overwrite(remap = false)
    public static void bake() {
        List var0 = recipes;
        if (!EmiRecipes.invalidators.isEmpty()) {
            var0 = new ArrayList(recipes.size());

            label24:
            for (EmiRecipe var2 : recipes) {
                Iterator var3 = EmiRecipes.invalidators.iterator();

                while (var3.hasNext()) {
                    if (((Predicate)var3.next()).test(var2)) {
                        continue label24;
                    }
                }

                var0.add(var2);
            }
        }

        EmiRecipes.manager = new ㅤࣣࣤࣷ(EmiRecipes.categories, workstations, var0);
    }
}
