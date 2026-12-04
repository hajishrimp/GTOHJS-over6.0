package com.gtolib.api.machine.feature.multiblock;

import com.gregtechceu.gtceu.api.machine.feature.multiblock.IMultiPart;
import com.gregtechceu.gtceu.api.machine.feature.multiblock.IWorkableMultiController;
import com.gregtechceu.gtceu.api.recipe.handler.RecipeHandlerUnit;
import com.gtolib.api.machine.feature.IEnhancedRecipeLogicMachine;
import com.suried.gtoutils.schedule.Schedulers;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.Level;

public interface IEnhancedMultiblockMachine extends IWorkableMultiController, IEnhancedRecipeLogicMachine, IMultiblockTraitHolder {
    default void onContentChanges(RecipeHandlerUnit var1) {
    }

    default void onPartScan(IMultiPart var1) {
    }

    default void addHandlerList(RecipeHandlerUnit var1) {
        IEnhancedRecipeLogicMachine.super.addHandlerList(var1);
        if (var1.itemHandlers.length > 0 || var1.fluidHandlers.length > 0) {
            this.addSubscription(var1.subscribe(() -> this.onContentChanges(var1)));
            Level var2;
            if ((var2 = this.self().getLevel()) instanceof ServerLevel) {
                ServerLevel var3;
                Schedulers.of(var3 = (ServerLevel)var2).schedule(() -> this.onContentChanges(var1));
            }
        }
    }
}
