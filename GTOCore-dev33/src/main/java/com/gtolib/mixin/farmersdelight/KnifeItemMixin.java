package com.gtolib.mixin.farmersdelight;

import com.gtolib.ㅤࣩࣾ࣫;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.common.extensions.IForgeItem;
import org.spongepowered.asm.mixin.Mixin;
import vectorwing.farmersdelight.common.item.KnifeItem;

@Mixin(KnifeItem.class)
public abstract class KnifeItemMixin implements ㅤࣩࣾ࣫, IForgeItem {
    public ItemStack getCraftingRemainingItem(ItemStack var1) {
        return this.ㅤࣦࣵࣥ(var1);
    }

    public boolean hasCraftingRemainingItem(ItemStack var1) {
        return true;
    }
}
