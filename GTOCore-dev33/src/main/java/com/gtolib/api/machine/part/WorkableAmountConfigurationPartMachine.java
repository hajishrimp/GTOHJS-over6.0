package com.gtolib.api.machine.part;

import com.gregtechceu.gtceu.api.blockentity.MetaMachineBlockEntity;
import com.gregtechceu.gtceu.api.machine.feature.multiblock.IWorkableMultiPart;
import com.gregtechceu.gtceu.api.recipe.handler.RecipeHandlerUnit;
import lombok.Generated;
import org.jetbrains.annotations.Nullable;

public abstract class WorkableAmountConfigurationPartMachine extends AmountConfigurationPartMachine implements IWorkableMultiPart {
    @Nullable
    protected RecipeHandlerUnit ㅤ࣮࣭ࣺ;

    protected WorkableAmountConfigurationPartMachine(MetaMachineBlockEntity var1, int var2, long var3, long var5) {
        super(var1, var2, var3, var5);
    }

    @Nullable
    @Generated
    public RecipeHandlerUnit getRecipeHandlerUnit() {
        return this.ㅤ࣮࣭ࣺ;
    }

    @Generated
    public void setRecipeHandlerUnit(@Nullable RecipeHandlerUnit var1) {
        this.ㅤ࣮࣭ࣺ = var1;
    }
}
