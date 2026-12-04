package com.gtolib;

import com.gregtechceu.gtceu.api.recipe.handler.IRecipeHandlerHolder;
import com.gtocore.common.saved.DysonSphereSavaedData;

public final class ㅤ࣬࣬ࣤ {
    private ㅤ࣬࣬ࣤ() {
    }

    public static boolean ㅤࣦࣵࣥ(boolean var0, boolean var1, IRecipeHandlerHolder var2) {
        return var0 && (var1 || DysonSphereSavaedData.getDimensionLaunchData(var2.self().getLevel().dimension()) < 50000);
    }
}
