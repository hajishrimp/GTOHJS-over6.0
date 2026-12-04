package com.gtolib.api.machine.feature.multiblock;

import com.gregtechceu.gtceu.api.item.MetaMachineItem;
import com.gregtechceu.gtceu.api.machine.MachineDefinition;
import com.gregtechceu.gtceu.api.machine.feature.multiblock.IMultiPart;
import com.gregtechceu.gtceu.api.machine.feature.multiblock.IWorkableMultiController;
import com.gregtechceu.gtceu.api.machine.feature.multiblock.IWorkableMultiPart;
import com.gregtechceu.gtceu.api.recipe.GTRecipeType;
import com.gtocore.common.data.GTORecipeTypes;
import com.gtolib.api.machine.multiblock.ElectricMultiblockMachine;
import net.minecraft.world.item.Item;

public interface IArrayMachine extends IWorkableMultiController {
    default ElectricMultiblockMachine multiblockMachine() {
        return (ElectricMultiblockMachine)this;
    }

    default MachineDefinition getMachineDefinition() {
        Item var1;
        if (this.getMachineDefinitionCache() == null && (var1 = this.getStorageItem()) instanceof MetaMachineItem) {
            MetaMachineItem var2 = (MetaMachineItem)var1;
            this.setMachineDefinitionCache(var2.getDefinition());
        }

        return this.getMachineDefinitionCache();
    }

    default GTRecipeType[] getAvailableRecipeTypes() {
        GTRecipeType[] var1;
        if ((var1 = this.getAvailableRecipeTypesCache()) == null) {
            MachineDefinition var6;
            var1 = (var6 = this.getMachineDefinition()) == null ? new GTRecipeType[]{GTORecipeTypes.DUMMY_RECIPES} : var6.getRecipeTypes();
            this.setAvailableRecipeTypesCache(var1);
            IWorkableMultiPart[] var2;
            int var3 = (var2 = (IWorkableMultiPart[])this.getParts(IWorkableMultiPart.class)).length;

            for (int var4 = 0; var4 < var3; var4++) {
                IWorkableMultiPart var5;
                (var5 = var2[var4]).setAvailableRecipeTypes(var1);
            }
        }

        return var1;
    }

    default void onStorageChanged() {
        this.setMachineDefinitionCache(null);
        this.setAvailableRecipeTypesCache(null);
        IMultiPart[] var1;
        int var2 = (var1 = this.getParts()).length;

        for (int var3 = 0; var3 < var2; var3++) {
            IMultiPart var4;
            (var4 = var1[var3]).removedFromController(this);
            var4.addedToController(this);
        }

        if (this.multiblockMachine().isFormed()) {
            this.multiblockMachine().getRecipeLogic().markLastRecipeDirty();
            this.multiblockMachine().getRecipeLogic().updateTickSubscription();
        }
    }

    Item getStorageItem();

    void setMachineDefinitionCache(MachineDefinition var1);

    MachineDefinition getMachineDefinitionCache();
}
