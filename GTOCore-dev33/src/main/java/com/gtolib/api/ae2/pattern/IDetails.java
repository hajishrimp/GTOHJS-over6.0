package com.gtolib.api.ae2.pattern;

import appeng.api.crafting.IPatternDetails;
import appeng.api.stacks.KeyCounter;
import com.gregtechceu.gtceu.api.recipe.GTRecipeDefinition;

public interface IDetails extends IPatternDetails {
    default KeyCounter[] ㅤ࣮࣭ࣺ() {
        throw new UnsupportedOperationException();
    }

    default GTRecipeDefinition getRecipe() {
        return null;
    }
}
