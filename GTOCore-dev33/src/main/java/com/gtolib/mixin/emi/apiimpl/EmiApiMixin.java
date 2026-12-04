package com.gtolib.mixin.emi.apiimpl;

import com.gtolib.ㅤ࣯ࣴࣻ;
import dev.emi.emi.api.EmiApi;
import dev.emi.emi.api.recipe.EmiRecipe;
import dev.emi.emi.api.recipe.EmiRecipeCategory;
import dev.emi.emi.api.stack.EmiIngredient;
import dev.ftb.mods.ftblibrary.ui.ScreenWrapper;
import java.util.List;
import java.util.Map;
import net.minecraft.client.Minecraft;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(EmiApi.class)
public abstract class EmiApiMixin {
    @Inject(method = "setPages", at = @At("HEAD"), remap = false, cancellable = true)
    private static void gtolib$questPages(Map<EmiRecipeCategory, List<EmiRecipe>> var0, EmiIngredient var1, CallbackInfo var2) {
        if (Minecraft.getInstance().screen instanceof ScreenWrapper) {
            ㅤ࣯ࣴࣻ.ㅤࣦࣵࣥ(Minecraft.getInstance(), var0, var1, var2);
        }
    }

    @Overwrite(remap = false)
    public static void displayUses(EmiIngredient var0) {
        ㅤ࣯ࣴࣻ.ㅤࣦࣵࣥ(var0);
    }

    @ModifyVariable(method = "displayRecipes", at = @At("HEAD"), argsOnly = true, remap = false)
    private static EmiIngredient gtolib$tagPrefix(EmiIngredient var0) {
        return ㅤ࣯ࣴࣻ.ㅤࣺ࣬ࣾ(var0);
    }
}
