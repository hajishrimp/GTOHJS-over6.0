package com.gtolib.api.item;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.item.ItemStack;

public final class MultiStepItemHelper {
    public static ItemStack toMultiStepItem(ItemStack var0, int var1, int var2) {
        CompoundTag var3;
        (var3 = var0.getOrCreateTag()).putInt("craft_step", var2);
        var3.putInt("current_craft_step", var1);
        return var0;
    }

    private static ItemStack ㅤࣺ࣬ࣾ(ItemStack var0, int var1, int var2) {
        CompoundTag var3;
        if ((var3 = var0.getTag()) != null && var2 != 0) {
            var3.putInt("current_craft_step", Math.min(var2, var1));
            return var0;
        } else {
            throw new IllegalArgumentException("ItemStack is not a MultiStepItem");
        }
    }

    public static ItemStack locateStep(ItemStack var0, int var1) {
        ItemStack var2;
        (var2 = var0.copy()).getTag().putInt("current_craft_step", var1);
        return var2;
    }

    public static ItemStack ㅤࣦࣵࣥ(ItemStack var0) {
        int var1 = ㅤࣺ࣬ࣾ(var0) + 1;
        int var2 = ㅤ࣮࣭ࣺ(var0);
        if (var1 < var2) {
            return ㅤࣺ࣬ࣾ(var0, var1, var2);
        }

        CompoundTag var3;
        if ((var3 = var0.getTag()) != null) {
            var3.remove("craft_step");
            var3.remove("current_craft_step");
            if (var3.isEmpty()) {
                var0.setTag(null);
            }
        }

        return var0;
    }

    public static int ㅤࣺ࣬ࣾ(ItemStack var0) {
        CompoundTag var1;
        return (var1 = var0.getTag()) == null ? 0 : var1.getInt("current_craft_step");
    }

    public static int ㅤ࣮࣭ࣺ(ItemStack var0) {
        CompoundTag var1;
        return (var1 = var0.getTag()) == null ? 0 : var1.getInt("craft_step");
    }
}
