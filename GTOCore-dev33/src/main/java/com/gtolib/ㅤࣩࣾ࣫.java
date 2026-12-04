package com.gtolib;

import com.gregtechceu.gtceu.api.item.tool.ToolHelper;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.common.ForgeHooks;

public interface ㅤࣩࣾ࣫ {
    default ItemStack ㅤࣦࣵࣥ(ItemStack var1) {
        var1 = var1.copy();
        Player var2 = ForgeHooks.getCraftingPlayer();
        ToolHelper.damageItemWhenCrafting(var1, var2);
        return var1.isEmpty() ? ItemStack.EMPTY : var1;
    }
}
