package com.gtolib.api.ae2;

import appeng.api.inventories.InternalInventory;
import appeng.api.storage.StorageCells;
import appeng.util.inv.filter.IAEItemFilter;
import net.minecraft.world.item.ItemStack;

public class CellInventoryFilter implements IAEItemFilter {
    private final Runnable ㅤࣦࣵࣥ;

    public CellInventoryFilter(Runnable var1) {
        this.ㅤࣦࣵࣥ = var1;
    }

    public boolean allowExtract(InternalInventory var1, int var2, int var3) {
        this.ㅤࣦࣵࣥ.run();
        return true;
    }

    public boolean allowInsert(InternalInventory var1, int var2, ItemStack var3) {
        return StorageCells.getHandler(var3) != null;
    }
}
