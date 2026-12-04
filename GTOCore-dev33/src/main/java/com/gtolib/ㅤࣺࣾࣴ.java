package com.gtolib;

import com.gto.fastcollection.fastutil.O2OOpenCacheHashMap;
import com.gtolib.api.adastra.IAdDisplayTagName;
import com.gtolib.api.adastra.PlanetTravel;
import earth.terrarium.adastra.common.recipes.SpaceStationRecipe;
import earth.terrarium.adastra.common.recipes.base.IngredientHolder;
import earth.terrarium.adastra.common.registry.ModRecipeTypes;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

public final class ㅤࣺࣾࣴ {
    private ㅤࣺࣾࣴ() {
    }

    public static void ㅤࣦࣵࣥ(@Nullable PlanetTravel var0, int var1, CallbackInfoReturnable<Integer> var2) {
        if (var0 != null) {
            var2.setReturnValue(var0.tier());
        } else {
            if (var1 == 100) {
                var2.setReturnValue(10);
            }
        }
    }

    public static Map<ResourceKey<Level>, List<IAdDisplayTagName.ㅤࣩࣸࣻ>> ㅤࣦࣵࣥ(Level var0, Inventory var1) {
        List var9 = var0.getRecipeManager().getAllRecipesFor((RecipeType)ModRecipeTypes.SPACE_STATION_RECIPE.get());
        O2OOpenCacheHashMap var2 = new O2OOpenCacheHashMap(var9.size());
        Iterator var10 = var9.iterator();

        while (var10.hasNext()) {
            SpaceStationRecipe var3;
            for (IngredientHolder var5 : (var3 = (SpaceStationRecipe)var10.next()).ingredients()) {
                int var6 = 0;

                for (int var7 = 0; var7 < var1.getContainerSize(); var7++) {
                    ItemStack var8 = var1.getItem(var7);
                    if (var5.ingredient().test(var8)) {
                        var6 += var8.getCount();
                    }
                }

                var2.computeIfAbsent(var3.dimension(), var0x -> new ArrayList<>()).add(new IAdDisplayTagName.ㅤࣩࣸࣻ(var5.ingredient(), var5.count(), var6));
            }
        }

        return var2;
    }
}
