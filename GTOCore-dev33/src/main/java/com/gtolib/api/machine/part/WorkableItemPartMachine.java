package com.gtolib.api.machine.part;

import com.gregtechceu.gtceu.api.blockentity.MetaMachineBlockEntity;
import com.gregtechceu.gtceu.api.machine.feature.multiblock.IWorkableMultiPart;
import com.gregtechceu.gtceu.api.recipe.handler.RecipeHandlerUnit;
import java.util.function.Predicate;
import lombok.Generated;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.Nullable;

public abstract class WorkableItemPartMachine extends ItemPartMachine implements IWorkableMultiPart {
    protected RecipeHandlerUnit ㅤࣦࣵࣥ;

    public WorkableItemPartMachine(MetaMachineBlockEntity var1, int var2, @Nullable Predicate<ItemStack> var3) {
        super(var1, var2, var3);
    }

    @Generated
    public RecipeHandlerUnit getRecipeHandlerUnit() {
        return this.ㅤࣦࣵࣥ;
    }

    @Generated
    public void setRecipeHandlerUnit(RecipeHandlerUnit var1) {
        this.ㅤࣦࣵࣥ = var1;
    }
}
