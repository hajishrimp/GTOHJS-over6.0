package com.gtolib.mixin.gtm.recipe;

import com.gregtechceu.gtceu.api.recipe.RecipeCondition;
import com.gregtechceu.gtceu.api.recipe.handler.IRecipeHandlerHolder;
import com.gregtechceu.gtceu.common.recipe.condition.DaytimeCondition;
import com.gtolib.ㅤ࣬࣬ࣤ;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(value = DaytimeCondition.class, remap = false)
public abstract class DaytimeConditionMixin extends RecipeCondition {
    @ModifyReturnValue(method = "testCondition", at = @At("RETURN"))
    private boolean gtolib$checkDysonDaytime(boolean var1, IRecipeHandlerHolder var2) {
        return ㅤ࣬࣬ࣤ.ㅤࣦࣵࣥ(var1, this.isReverse, var2);
    }
}
