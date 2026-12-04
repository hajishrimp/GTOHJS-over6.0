package com.gtolib;

import appeng.api.stacks.AEItemKey;
import appeng.api.stacks.AEKey;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.Nullable;

final class ㅤ࣭࣫࣪ {
    private ㅤ࣭࣫࣪() {
    }

    static boolean ㅤࣦࣵࣥ(@Nullable AEKey var0) {
        ItemStack var2;
        return var0 instanceof AEItemKey var1 ? (var2 = var1.getReadOnlyStack()).isDamageableItem() || var2.hasCraftingRemainingItem() : false;
    }
}
