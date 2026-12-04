package com.gtolib.api.machine.multiblock;

import com.gregtechceu.gtceu.api.blockentity.MetaMachineBlockEntity;
import com.gregtechceu.gtceu.api.gui.fancy.ConfiguratorPanel;
import com.gregtechceu.gtceu.api.recipe.GTRecipe;
import com.gregtechceu.gtceu.api.recipe.handler.RecipeHandlerUnit;
import com.gto.datasynclib.annotations.SaveToDisk;
import com.gtolib.api.machine.feature.multiblock.ICrossRecipeElectricMachine;
import com.gtolib.api.machine.trait.CrossRecipeTrait;
import com.gtolib.utils.MachineUtils;
import java.util.function.Function;
import java.util.function.ToLongFunction;
import org.jetbrains.annotations.NotNull;

public class CrossRecipeMultiblockMachine extends ElectricMultiblockMachine implements ICrossRecipeElectricMachine {
    @SaveToDisk
    private final CrossRecipeTrait crossRecipeTrait;

    public static CrossRecipeMultiblockMachine ㅤ࣮࣭ࣺ(MetaMachineBlockEntity var0) {
        return new CrossRecipeMultiblockMachine(var0, false, true, MachineUtils::getHatchParallel);
    }

    public static Function<MetaMachineBlockEntity, CrossRecipeMultiblockMachine> ㅤࣦࣵࣥ(
        boolean var0, boolean var1, ToLongFunction<CrossRecipeMultiblockMachine> var2
    ) {
        return var3 -> new CrossRecipeMultiblockMachine(var3, var0, var1, var2);
    }

    protected CrossRecipeMultiblockMachine(MetaMachineBlockEntity var1, boolean var2, boolean var3, @NotNull ToLongFunction<CrossRecipeMultiblockMachine> var4) {
        super(var1);
        this.crossRecipeTrait = new CrossRecipeTrait(this, var2, var3, var1x -> var4.applyAsLong((CrossRecipeMultiblockMachine)var1x));
    }

    @Override
    public CrossRecipeTrait getCrossRecipeTrait() {
        return this.crossRecipeTrait;
    }

    public void attachConfigurators(@NotNull ConfiguratorPanel var1) {
        super.attachConfigurators(var1);
        this.crossRecipeTrait.attachConfigurators(var1);
    }

    @Override
    public GTRecipe getRealRecipe(@NotNull RecipeHandlerUnit var1, @NotNull GTRecipe var2) {
        return ICrossRecipeElectricMachine.super.getRealRecipe(var1, var2);
    }
}
