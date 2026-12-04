package com.gtolib.api.machine.feature;

import com.gregtechceu.gtceu.api.machine.feature.IRecipeLogicMachine;
import com.gregtechceu.gtceu.api.machine.trait.RecipeLogic;
import com.gregtechceu.gtceu.api.recipe.GTRecipe;
import com.gregtechceu.gtceu.api.recipe.GTRecipeDefinition;
import com.gregtechceu.gtceu.api.recipe.GTRecipeType;
import com.gregtechceu.gtceu.api.recipe.RecipeHelper;
import com.gregtechceu.gtceu.api.recipe.extension.RecipeExtension;
import com.gregtechceu.gtceu.api.recipe.handler.RecipeHandlerUnit;
import com.gregtechceu.gtceu.api.recipe.modifier.RecipeModifier;
import com.gtocore.config.GTORules;
import com.gtolib.ㅤ࣭ࣨࣷ;
import com.gtolib.ㅤࣹࣹࣦ;
import com.gtolib.api.recipe.IdleReason;
import com.gtolib.api.recipe.RecipeBuilder;
import com.gtolib.api.recipe.extension.IPowerLossRefund;
import com.gtolib.monitor.sources.PowerLossLedger;
import java.util.Iterator;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.material.Fluid;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface IEnhancedRecipeLogicMachine extends IRecipeLogicMachine {
    @Nullable
    default GTRecipe getModifyRecipe(@NotNull RecipeHandlerUnit var1, @NotNull GTRecipeDefinition var2) {
        if (!GTRecipeType.available(var2.recipeType, this.getAvailableRecipeTypes())) {
            return null;
        }

        GTRecipe var3;
        if (var2.registered) {
            if ((var3 = ㅤ࣭ࣨࣷ.ㅤࣦࣵࣥ(var2)) == null) {
                return null;
            }
        } else {
            var3 = new GTRecipe(
                var2, var2.itemInputs, var2.itemOutputs, var2.fluidInputs, var2.fluidOutputs, var2.data.clone(), var2.eut, var2.tier, var2.duration
            );
        }

        RecipeModifier[] var7;
        int var4 = (var7 = var2.recipeModifiers).length;

        for (int var5 = 0; var5 < var4; var5++) {
            RecipeModifier var6;
            if ((var3 = (var6 = var7[var5]).applyModifier(this, var1, var3)) == null) {
                return null;
            }
        }

        GTRecipe var8 = var3;
        if (var1.color != -1) {
            var8.outputColor = var1.color;
        }

        RecipeHelper.trimRecipeOutputs(var8, this.getOutputLimits());
        return var8;
    }

    default RecipeLogic createRecipeLogic(Object... var1) {
        return new ㅤࣹࣹࣦ(this);
    }

    default GTRecipe fullModifyRecipe(RecipeHandlerUnit var1, GTRecipeDefinition var2) {
        GTRecipe var3;
        return (var3 = this.getModifyRecipe(var1, var2)) == null ? null : this.doModifyRecipe(var1, var3);
    }

    default RecipeBuilder getRecipeBuilder() {
        return RecipeBuilder.ofRaw();
    }

    default void regressRecipe(RecipeLogic var1) {
        if (!GTORules.POWER_LOSS_SHUTDOWN.ㅤࣦࣵࣥ()) {
            if (this.regressWhenWaiting() && var1.getProgress() > 1) {
                var1.setProgress(1);
            }
        } else {
            GTRecipe var2;
            if ((var2 = var1.getLastRecipe()) != null) {
                RecipeExtension[] var3 = var2.definition.recipeExtensions;
                int var4 = var2.definition.recipeExtensions.length;

                for (int var5 = 0; var5 < var4; var5++) {
                    RecipeExtension var6;
                    if ((var6 = var3[var5]) instanceof IPowerLossRefund) {
                        IPowerLossRefund var7;
                        (var7 = (IPowerLossRefund)var6).ㅤࣦࣵࣥ(this, var2);
                    }
                }
            }

            PowerLossLedger.report(this, var1);
            this.setWorkingEnabled(false);
            var1.resetRecipeLogic();
        }
    }

    default void setIdleReason(IdleReason var1) {
        var1.ㅤࣦࣵࣥ(this);
    }

    default void setIdleReason(IdleReason var1, Object... var2) {
        var1.ㅤࣦࣵࣥ(this, var2);
    }

    default boolean inputItem(@Nullable RecipeHandlerUnit var1, ItemLike var2, long var3) {
        Iterator var5 = this.getInputUnits().iterator();

        while (var5.hasNext()) {
            RecipeHandlerUnit var6;
            if ((var6 = (RecipeHandlerUnit)var5.next()) != var1 && var6.inputItem(var2, var3)) {
                return true;
            }
        }

        return var1 != null && var1.inputItem(var2, var3);
    }

    default boolean inputFluid(@Nullable RecipeHandlerUnit var1, Fluid var2, long var3) {
        Iterator var5 = this.getInputUnits().iterator();

        while (var5.hasNext()) {
            RecipeHandlerUnit var6;
            if ((var6 = (RecipeHandlerUnit)var5.next()) != var1 && var6.inputFluid(var2, var3)) {
                return true;
            }
        }

        return var1 != null && var1.inputFluid(var2, var3);
    }
}
