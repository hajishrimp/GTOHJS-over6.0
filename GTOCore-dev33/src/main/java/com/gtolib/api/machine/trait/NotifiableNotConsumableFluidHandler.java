package com.gtolib.api.machine.trait;

import appeng.api.stacks.AEFluidKey;
import com.gregtechceu.gtceu.api.machine.MetaMachine;
import com.gregtechceu.gtceu.api.machine.trait.NotifiableInventory;
import com.gregtechceu.gtceu.api.recipe.GTRecipeType;
import com.gregtechceu.gtceu.api.recipe.handler.IO;
import com.gregtechceu.gtceu.api.transfer.key.KeyInventory;
import com.gto.recipesearch.IntLongMap;
import org.jetbrains.annotations.NotNull;

public final class NotifiableNotConsumableFluidHandler extends NotifiableInventory<AEFluidKey> {
    public NotifiableNotConsumableFluidHandler(MetaMachine var1, int var2, long var3) {
        super(var1, KeyInventory.fluids(var2, var3), IO.IN, IO.NONE);
        if (var2 > 1) {
            this.storage.setUniqueKeys(true);
        }
    }

    public void addToSearchMap(@NotNull IntLongMap var1, @NotNull GTRecipeType var2) {
        this.getSearchMap(var2).setTo(var1);
    }

    public boolean isNotConsumable() {
        return true;
    }
}
