package com.gtolib.api.machine.trait;

import com.gregtechceu.gtceu.api.machine.feature.multiblock.IMultiPart;
import com.gregtechceu.gtceu.api.machine.multiblock.MultiblockControllerMachine;
import com.gregtechceu.gtceu.api.machine.trait.MachineTrait;
import com.gregtechceu.gtceu.api.recipe.GTRecipe;
import com.gregtechceu.gtceu.api.recipe.handler.RecipeHandlerUnit;
import com.gregtechceu.gtceu.uiwidgets.multiblock.MultiblockPage;
import com.gtolib.api.machine.feature.multiblock.IMultiblockTraitHolder;
import java.util.List;
import net.minecraft.network.chat.Component;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public abstract class MultiblockTrait extends MachineTrait {
    protected MultiblockTrait(IMultiblockTraitHolder var1) {
        super(var1.self());
        var1.getMultiblockTraits().add(this);
    }

    @Nullable
    public GTRecipe ㅤࣦࣵࣥ(@NotNull RecipeHandlerUnit var1, @NotNull GTRecipe var2) {
        return var2;
    }

    public void ㅤࣰࣥࣳ() {
    }

    public void ㅤࣦࣵࣥ(@NotNull List<Component> var1) {
    }

    public void ㅤࣦࣵࣥ(MultiblockPage var1) {
    }

    public void ㅤࣦࣵࣥ(IMultiPart var1) {
    }

    public void onStructureFormed() {
    }

    public void onStructureInvalid() {
    }

    public MultiblockControllerMachine ㅤࣱࣳࣥ() {
        return (MultiblockControllerMachine)this.machine;
    }
}
