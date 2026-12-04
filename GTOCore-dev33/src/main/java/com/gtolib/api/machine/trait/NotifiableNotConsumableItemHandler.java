package com.gtolib.api.machine.trait;

import appeng.api.stacks.AEItemKey;
import com.gregtechceu.gtceu.api.machine.MetaMachine;
import com.gregtechceu.gtceu.api.machine.trait.NotifiableInventory;
import com.gregtechceu.gtceu.api.recipe.GTRecipeType;
import com.gregtechceu.gtceu.api.recipe.handler.IO;
import com.gregtechceu.gtceu.api.transfer.key.KeyInventory;
import com.gto.recipesearch.IntLongMap;
import net.minecraft.core.Direction;
import org.jetbrains.annotations.NotNull;

public class NotifiableNotConsumableItemHandler extends NotifiableInventory<AEItemKey> {
    protected NotifiableNotConsumableItemHandler(MetaMachine var1, KeyInventory<AEItemKey> var2, @NotNull IO var3) {
        super(var1, var2, IO.IN, var3);
    }

    public NotifiableNotConsumableItemHandler(MetaMachine var1, int var2, @NotNull IO var3) {
        this(var1, KeyInventory.items(var2), var3);
    }

    public void addToSearchMap(@NotNull IntLongMap var1, @NotNull GTRecipeType var2) {
        this.getSearchMap(var2).setTo(var1);
    }

    public boolean isNotConsumable() {
        return true;
    }

    public void exportToNearby(@NotNull Direction... var1) {
    }

    public void importFromNearby(@NotNull Direction... var1) {
    }
}
