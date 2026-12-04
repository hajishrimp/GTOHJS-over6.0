package com.gtolib.api.machine.mana.feature;

import com.gregtechceu.gtceu.api.machine.feature.IOverclockMachine;
import com.gregtechceu.gtceu.api.recipe.GTRecipe;
import com.gregtechceu.gtceu.api.recipe.handler.RecipeHandlerUnit;
import com.gregtechceu.gtceu.api.recipe.modifier.ParallelLogic;
import com.gregtechceu.gtceu.api.recipe.modifier.RecipeModifier;
import com.gtolib.api.machine.feature.multiblock.ICrossRecipeMachine;
import com.gtolib.api.machine.trait.CrossRecipeTrait;
import com.gtolib.api.recipe.RecipeBuilder;
import com.gtolib.api.recipe.extension.MANATRecipeExtension;
import com.gtolib.api.wireless.energy.EnergyPort;
import org.jetbrains.annotations.MustBeInvokedByOverriders;
import org.jetbrains.annotations.NotNull;

public interface ICrossRecipeManaMachine extends ICrossRecipeMachine, IManaContainerMachine {
    @Override
    default EnergyPort getWirelessPort() {
        return null;
    }

    @Override
    default long getOverclockMaxUnit() {
        return this.getManaContainer().getMaxIORate();
    }

    @Override
    default long getRecipeUnit(GTRecipe var1) {
        return MANATRecipeExtension.getInputMANAt(var1);
    }

    @Override
    default void setRecipeUnit(long var1, RecipeBuilder var3) {
        var3.MANAt(var1);
    }

    @MustBeInvokedByOverriders
    @Override
    default GTRecipe getRealRecipe(RecipeHandlerUnit var1, @NotNull GTRecipe var2) {
        long var3;
        if ((var3 = ParallelLogic.getMaxContentParallelAmount(this, var1, var2, 9007199254740991L)) == 0L) {
            return null;
        }

        var2.contentParallel = var3;
        CrossRecipeTrait var5 = this.getCrossRecipeTrait();
        double var6 = this.getOverclockFactor();
        long var8 = this.getManaContainer().getMaxIORate();
        ICrossRecipeManaMachine var10 = this;
        IOverclockMachine var11;
        IOverclockMachine var23;
        int var25 = (var23 = this instanceof IOverclockMachine ? (var11 = (IOverclockMachine)var10) : null) == null ? 20 : var23.getOverclockLimit();
        int var24 = var23 == null ? 30 : var23.getOverclockCountLimit();
        if (var6 < 0.25) {
            overclocking(var2, var8, MANATRecipeExtension.getInputMANAt(var2), var2.duration, var6, var25, var24);
            if (var5.ㅤࣥࣼࣷ) {
                this.parallelSingle(var5, var2, var8);
            } else {
                this.parallel(var5, var2, var8);
            }
        } else {
            if (var5.ㅤࣥࣼࣷ) {
                this.parallelSingle(var5, var2, var8);
            } else {
                this.parallel(var5, var2, var8);
            }

            overclocking(var2, var8, MANATRecipeExtension.getInputMANAt(var2), var2.duration, var6, var25, var24);
        }

        long var12;
        if ((var12 = var3 / var5.ㅤࣦࣨࣻ) > 1L) {
            long var14 = 1L;
            long var16 = MANATRecipeExtension.getInputMANAt(var2);

            long var18;
            long var20;
            for (var22 = 0; (var18 = var16 << 2) <= var8 && var18 >= 0L && (var20 = var14 << 1) <= var12; var22++) {
                var14 = var20;
                var16 = var18;
            }

            MANATRecipeExtension.setMANAt(var2, var16);
            var2.ocLevel += var22;
            if (this.isBatchEnabled()) {
                return RecipeModifier.batchProcessing(this, var1, var2, var12, var14);
            }

            var2.modifier(var14, false);
            var2.batchParallels = var14;
        }

        return var2;
    }

    private static void overclocking(GTRecipe var0, long var1, long var3, double var5, double var7, int var9, int var10) {
        if (var5 > 1.0) {
            int var11;
            long var12;
            double var14;
            for (var11 = 0; var11 < var10 && (var12 = var3 << 2) <= var1 && var12 >= 0L && !((var14 = var5 * var7) < var9); var11++) {
                var5 = var14;
                var3 = var12;
            }

            var0.ocLevel = var11;
            var0.duration = (int)var5;
        } else {
            var0.duration = 1;
        }

        MANATRecipeExtension.setMANAt(var0, var3);
    }

    private void parallelSingle(CrossRecipeTrait var1, GTRecipe var2, long var3) {
        long var5;
        if ((var5 = Math.min(var2.contentParallel, this.getParallel())) > 1L) {
            long var7;
            if ((var7 = MANATRecipeExtension.getInputMANAt(var2)) > 0L) {
                if ((var5 = Math.min(var5, var3 / var7)) > 1L) {
                    var2.modifier(var5, true);
                }
            } else {
                var2.modifier(var5, false);
            }
        }

        var1.ㅤࣦࣨࣻ = var2.parallels;
    }

    private void parallel(CrossRecipeTrait var1, GTRecipe var2, long var3) {
        boolean var5 = var1.ㅤࣹࣳࣷ;
        long var6;
        if ((var6 = Math.min(var2.contentParallel, !var5 && !this.isRepeatedRecipes() ? var1.ㅤ࣮࣭ࣺ : var1.ㅤࣺ࣬ࣾ)) > 1L) {
            long var8;
            if ((var8 = MANATRecipeExtension.getInputMANAt(var2)) > 0L) {
                long var10 = var3 / var8;
                if (var5) {
                    if (var10 < var1.ㅤ࣮࣭ࣺ) {
                        var6 = Math.min(var6, var10 * var1.ㅤࣱࣳࣥ);
                    } else {
                        var10 = var1.ㅤ࣮࣭ࣺ;
                    }

                    if (var6 > var10) {
                        var1.ㅤ࣯ࣴ࣪ = (int)Math.ceil((double)var6 / var10);
                        MANATRecipeExtension.setMANAt(var2, var8 * var10);
                    } else {
                        var1.ㅤ࣯ࣴ࣪ = 1;
                        MANATRecipeExtension.setMANAt(var2, var8 * var6);
                    }
                } else {
                    var6 = Math.min(var6, var10);
                    MANATRecipeExtension.setMANAt(var2, var8 * var6);
                }

                if (var6 > 1L) {
                    var2.modifier(var6, false);
                }
            } else {
                var2.modifier(var6, false);
            }
        }

        var1.ㅤࣦࣨࣻ = var2.parallels;
    }
}
