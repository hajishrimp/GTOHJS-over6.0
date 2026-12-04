package com.gtolib.api.recipe.extension;

import appeng.api.stacks.AEItemKey;
import com.gregtechceu.gtceu.api.machine.MetaMachine;
import com.gregtechceu.gtceu.api.machine.feature.IRecipeLogicMachine;
import com.gregtechceu.gtceu.api.recipe.GTRecipe;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;

public interface IPowerLossRefund {
    void ㅤࣦࣵࣥ(IRecipeLogicMachine var1, GTRecipe var2);

    static void giveBack(IRecipeLogicMachine var0, ItemStack var1) {
        if (!var1.isEmpty()) {
            AEItemKey var2;
            if ((var2 = AEItemKey.of(var1)) == null || !var0.output(var2, var1.getCount())) {
                MetaMachine var3;
                Block.popResource((var3 = var0.self()).getLevel(), var3.getPos(), var1);
            }
        }
    }
}
