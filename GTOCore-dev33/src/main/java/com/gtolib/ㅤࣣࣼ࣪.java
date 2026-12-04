package com.gtolib;

import com.gtolib.utils.RegistriesUtils;
import javax.annotation.Nullable;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

public final class ㅤࣣࣼ࣪ {
    private ㅤࣣࣼ࣪() {
    }

    public static CompoundTag ㅤࣦࣵࣥ(ㅤࣰࣸࣥ var0, CompoundTag var1, Item var2, @Nullable CompoundTag var3, int var4) {
        var1.putString("id", RegistriesUtils.ㅤࣦࣵࣥ(var2));
        var1.putByte("Count", (byte)Math.min(64, var4));
        if (var3 != null) {
            var1.put("tag", var3.copy());
        }

        CompoundTag var5;
        if ((var5 = var0.gtolib$serializeCaps()) != null && !var5.isEmpty()) {
            var1.put("ForgeCaps", var5);
        }

        return var1;
    }

    public static boolean ㅤࣦࣵࣥ(ItemStack var0, ItemStack var1) {
        if (var0.getItem() == var1.getItem()) {
            CompoundTag var2 = var0.getTag();
            CompoundTag var3 = var1.getTag();
            return var2 != null && !var2.isEmpty() ? var2.equals(var3) : var3 == null || var3.isEmpty();
        } else {
            return false;
        }
    }
}
