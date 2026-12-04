package com.gtolib;

import com.gregtechceu.gtceu.api.item.MetaMachineItem;
import com.gregtechceu.gtceu.api.machine.MachineDefinition;
import com.gregtechceu.gtceu.utils.GTUtil;
import com.gtocore.integration.emi.GTEMIRecipe;
import com.gtolib.api.emi.stack.EmiTagprefixStack;
import com.gtolib.api.machine.MultiblockDefinition;
import com.gtolib.mixin.emi.apiimpl.EmiApiAccessor;
import dev.emi.emi.api.EmiApi;
import dev.emi.emi.api.recipe.EmiRecipe;
import dev.emi.emi.api.recipe.EmiRecipeCategory;
import dev.emi.emi.api.stack.EmiIngredient;
import dev.emi.emi.api.stack.EmiStack;
import dev.emi.emi.runtime.EmiFavorite;
import dev.emi.emi.runtime.EmiSidebars;
import dev.emi.emi.screen.RecipeScreen;
import dev.ftb.mods.ftblibrary.ui.ScreenWrapper;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet;
import java.util.List;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

public final class ㅤ࣯ࣴࣻ {
    private ㅤ࣯ࣴࣻ() {
    }

    public static void ㅤࣦࣵࣥ(Minecraft var0, Map<EmiRecipeCategory, List<EmiRecipe>> var1, EmiIngredient var2, CallbackInfo var3) {
        Reference2ObjectOpenHashMap var4 = new Reference2ObjectOpenHashMap(var1.size());
        var1.forEach((var1x, var2x) -> {
            if (!var2x.isEmpty()) {
                var4.put(var1x, var2x);
            }
        });
        Reference2ObjectOpenHashMap var5 = var4;
        if (!var4.isEmpty()) {
            EmiSidebars.lookup(var2);
            if (var0.screen instanceof ScreenWrapper) {
                RecipeScreen var6 = new RecipeScreen(new InventoryScreen(var0.player), var5);
                var0.setScreen(var6);
                var3.cancel();
            }
        }
    }

    public static void ㅤࣦࣵࣥ(EmiIngredient var0) {
        if (!var0.isEmpty()) {
            int var1;
            ReferenceOpenHashSet var2;
            Object var4;
            MetaMachineItem var7;
            if (var0 instanceof EmiStack var3
                && !GTUtil.isShiftDown()
                && (var4 = var3.getKey()) instanceof MetaMachineItem
                && (var7 = (MetaMachineItem)var4).getDefinition().getRecipeTypes() != null
                && var7.getDefinition().getRecipeTypes().length > 0) {
                MachineDefinition var13 = var7.getDefinition();
                var2 = new ReferenceOpenHashSet(var13.getRecipeTypes());
                if (var13 instanceof MultiblockDefinition) {
                    MultiblockDefinition var8;
                    var1 = (var8 = (MultiblockDefinition)var13).ㅤࣦࣵࣥ;
                } else {
                    var1 = var13.getTier();
                }
            } else {
                var1 = -1;
                var2 = null;
            }

            EmiStack var9;
            EmiTagprefixStack var10;
            if ((var9 = (EmiStack)var0.getEmiStacks().getFirst()) instanceof EmiTagprefixStack && (var9 = (var10 = (EmiTagprefixStack)var9).ㅤࣦࣵࣥ()) == null) {
                return;
            }

            List var11 = EmiApi.getUses((EmiIngredient)(var0.getEmiStacks().getFirst() instanceof EmiTagprefixStack ? var9 : var0));
            ObjectArrayList var14 = new ObjectArrayList(var11.size());

            for (EmiRecipe var5 : var11) {
                GTEMIRecipe var6;
                if (var1 < 0 || !(var5 instanceof GTEMIRecipe) || (var6 = (GTEMIRecipe)var5).getTier() <= var1 || !var2.contains(var6.getRecipeType())) {
                    var14.add(var5);
                }
            }

            EmiApiAccessor.invokeSetPages(EmiApiAccessor.invokeMapRecipes(var14), var0);
        }
    }

    public static EmiIngredient ㅤࣺ࣬ࣾ(EmiIngredient var0) {
        if (var0 instanceof EmiFavorite) {
            EmiFavorite var1;
            var0 = (var1 = (EmiFavorite)var0).getStack();
        }

        if (var0 instanceof EmiTagprefixStack) {
            EmiTagprefixStack var2;
            EmiStack var3;
            return (var3 = (var2 = (EmiTagprefixStack)var0).ㅤࣦࣵࣥ()) == null ? EmiStack.EMPTY : var3;
        } else {
            return var0;
        }
    }
}
