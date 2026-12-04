package com.gtolib.api.machine.feature;

import com.gregtechceu.gtceu.api.recipe.GTRecipe;
import com.gregtechceu.gtceu.api.recipe.handler.IRecipeHandlerHolder;
import com.gregtechceu.gtceu.api.recipe.handler.RecipeHandlerUnit;

public interface IUpgradeMachine {
    default void gtolib$setSpeed(double var1) {
        throw new UnsupportedOperationException("Not implemented");
    }

    default void gtolib$setEnergy(double var1) {
        throw new UnsupportedOperationException("Not implemented");
    }

    default double gtolib$getSpeed() {
        throw new UnsupportedOperationException("Not implemented");
    }

    default double gtolib$getEnergy() {
        throw new UnsupportedOperationException("Not implemented");
    }

    default boolean gtolib$canUpgraded() {
        throw new UnsupportedOperationException("Not implemented");
    }

    static GTRecipe recipeModifier(IRecipeHandlerHolder var0, RecipeHandlerUnit var1, GTRecipe var2) {
        if (var0 instanceof IUpgradeMachine) {
            double var3;
            IUpgradeMachine var7;
            if ((var3 = (var7 = (IUpgradeMachine)var0).gtolib$getEnergy()) < 1.0 && var2.eut > 0L) {
                var2.eut = Math.max(1L, (long)(var2.eut * var3));
            }

            double var5;
            if ((var5 = var7.gtolib$getSpeed()) < 1.0) {
                var2.durationMultiplier(var5);
            }
        }

        return var2;
    }
}
