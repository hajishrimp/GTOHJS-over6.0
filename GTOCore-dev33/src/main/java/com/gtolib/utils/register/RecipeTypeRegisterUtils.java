package com.gtolib.utils.register;

import com.gregtechceu.gtceu.GTCEu;
import com.gregtechceu.gtceu.api.block.ICoilType;
import com.gregtechceu.gtceu.api.recipe.GTRecipeDefinition;
import com.gregtechceu.gtceu.api.recipe.ui.RecipeInfoBuilder;
import com.gregtechceu.gtceu.api.registry.GTRegistries;
import com.gregtechceu.gtceu.common.data.GTRecipeDataKeys;
import com.gregtechceu.gtceu.uiwidgets.recipe.RecipeDisplaySlots;
import com.gregtechceu.gtceu.utils.FormattingUtil;
import com.gto.fastcollection.fastutil.O2OOpenCacheHashMap;
import com.gtolib.api.lang.CNEN;
import com.gtolib.api.recipe.RecipeType;
import java.util.Map;
import java.util.function.BiConsumer;
import net.minecraft.network.chat.Component;

public final class RecipeTypeRegisterUtils {
    public static final String ㅤࣦࣵࣥ = "magic";
    public static final Map<String, CNEN> LANG = GTCEu.isDataGen() ? new O2OOpenCacheHashMap() : null;
    private static final Component ㅤࣱࣳࣥ = Component.translatable("gtceu.recipe.info.temperature");
    private static final Component ㅤࣥࣼࣷ = Component.translatable("gtceu.recipe.info.coil");
    public static final BiConsumer<GTRecipeDefinition, RecipeInfoBuilder> ㅤ࣮࣭ࣺ = (var0, var1) -> var1.requirement(
        ㅤࣱࣳࣥ, () -> Component.translatable("gtceu.recipe.info.kelvin", new Object[]{FormattingUtil.formatNumbers(var0.data.getInt(GTRecipeDataKeys.EBF_TEMP))})
    );
    public static final BiConsumer<GTRecipeDefinition, RecipeInfoBuilder> ㅤࣦࣨࣻ = (var0, var1) -> {
        ICoilType var2;
        int var3;
        if ((var2 = ICoilType.getMinRequiredType(var3 = var0.data.getInt(GTRecipeDataKeys.EBF_TEMP))) != null && var2.getMaterial() != null) {
            var1.requirement(
                ㅤࣥࣼࣷ, () -> var3 > 21600 && var3 <= 32000 ? Component.translatable("gtocore.recipe.coil.uruium") : var2.getMaterial().getLocalizedName()
            );
        }
    };
    public static final BiConsumer<GTRecipeDefinition, RecipeInfoBuilder> ㅤ࣯ࣴ࣪ = RecipeDisplaySlots::coilInfo;

    private RecipeTypeRegisterUtils() {
    }

    public static RecipeType ㅤࣦࣵࣥ(String var0, String var1, String var2, String var3) {
        if (LANG != null) {
            LANG.put(var0, new CNEN(var2, var1));
        }

        return register(var0, var3);
    }

    public static RecipeType ㅤࣦࣵࣥ(String var0, String var1, String var2) {
        if (LANG != null) {
            LANG.put(var0, new CNEN(var1, FormattingUtil.toEnglishName(var0)));
        }

        return register(var0, var2);
    }

    public static RecipeType register(String var0, String var1, net.minecraft.world.item.crafting.RecipeType<?>... var2) {
        RecipeType var3 = new RecipeType(GTCEu.id(var0), var1, var2);
        GTRegistries.RECIPE_TYPES.register(var3.registryName, var3);
        return var3;
    }
}
