package com.gtolib.api.machine.feature;

import com.gregtechceu.gtceu.api.machine.feature.IRecipeLogicMachine;
import com.gregtechceu.gtceu.api.recipe.GTRecipe;
import com.gregtechceu.gtceu.api.recipe.handler.IRecipeHandlerHolder;
import com.gregtechceu.gtceu.api.recipe.handler.RecipeHandlerUnit;

public interface IPowerAmplifierMachine extends IRecipeLogicMachine {
    default double gtolib$getPowerAmplifier() {
        throw new UnsupportedOperationException("Not implemented");
    }

    default void gtolib$setPowerAmplifier(double var1) {
        throw new UnsupportedOperationException("Not implemented");
    }

    default double gtolib$getPowerAmplifierDurationMultiplier() {
        return 1.0 / this.gtolib$getPowerAmplifier();
    }

    default double gtolib$getPowerAmplifierEnergyMultiplier() {
        return this.gtolib$getPowerAmplifier();
    }

    default boolean gtolib$noPowerAmplifier() {
        throw new UnsupportedOperationException("Not implemented");
    }

    default void gtolib$setHasPowerAmplifier(boolean var1) {
        throw new UnsupportedOperationException("Not implemented");
    }

    static GTRecipe recipeModifier(IRecipeHandlerHolder var0, RecipeHandlerUnit var1, GTRecipe var2) {
        if (var0 instanceof IPowerAmplifierMachine) {
            IPowerAmplifierMachine var3;
            if ((var3 = (IPowerAmplifierMachine)var0).gtolib$noPowerAmplifier()) {
                return var2;
            }

            var2.euMultiplier(var3.gtolib$getPowerAmplifierEnergyMultiplier());
            var2.durationMultiplier(var3.gtolib$getPowerAmplifierDurationMultiplier());
        }

        return var2;
    }
}
