package com.gtolib;

import com.gtolib.utils.TagUtils;
import java.util.ArrayList;
import java.util.Optional;
import net.minecraft.core.HolderSet.Named;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Ingredient.ItemValue;
import net.minecraft.world.item.crafting.Ingredient.TagValue;
import net.minecraft.world.item.crafting.Ingredient.Value;
import net.minecraft.world.level.block.Blocks;
import org.embeddedt.modernfix.forge.load.MinecraftServerReloadTracker;

public final class ㅤࣲࣤ࣬ {
    private ㅤࣲࣤ࣬() {
    }

    public static ItemStack[] ㅤࣦࣵࣥ(Ingredient var0, boolean var1) {
        if (var0.itemStacks == null) {
            var0.itemStacks = ㅤࣺ࣬ࣾ(var0, var1);
        }

        return var0.itemStacks;
    }

    private static ItemStack[] ㅤࣺ࣬ࣾ(Ingredient var0, boolean var1) {
        if (var0.values.length == 1) {
            Value var2;
            if ((var2 = var0.values[0]) instanceof ItemValue) {
                ItemValue var7 = (ItemValue)var2;
                return new ItemStack[]{var1 ? var7.item.copy() : var7.item};
            }

            if (var2 instanceof TagValue var13) {
                if (TagUtils.ㅤࣺ࣬ࣾ && var1) {
                    TagUtils.ㅤ࣮࣭ࣺ.add(() -> var0.itemStacks = null);
                }

                Optional var9;
                if (!(var9 = BuiltInRegistries.ITEM.getTag(var13.tag)).isPresent()) {
                    return new ItemStack[]{new ItemStack(Blocks.BARRIER).setHoverName(Component.literal("Empty Tag: " + var13.tag.location()))};
                }

                int var6;
                Named var14;
                ItemStack[] var10 = new ItemStack[var6 = (var14 = (Named)var9.get()).size()];

                for (int var12 = 0; var12 < var6; var12++) {
                    var10[var12] = new ItemStack(var14.get(var12));
                }

                return var10;
            }
        }

        ArrayList var11 = new ArrayList(2);
        Value[] var5;
        int var3 = (var5 = var0.values).length;

        for (int var8 = 0; var8 < var3; var8++) {
            Value var4 = var5[var8];
            var11.addAll(var4.getItems());
        }

        return var11.toArray(ItemStack[]::new);
    }

    public static boolean ㅤࣦࣵࣥ(Ingredient var0, ItemStack var1, boolean var2) {
        if (var1 == null) {
            return false;
        }

        Item var7 = var1.getItem();
        if (var0.isEmpty()) {
            return var7 == Items.AIR;
        }

        if (var2 && var0.values.length == 1) {
            Value var8;
            if ((var8 = var0.values[0]) instanceof TagValue) {
                TagValue var3 = (TagValue)var8;
                if (!MinecraftServerReloadTracker.isReloadActive()) {
                    return var7.builtInRegistryHolder().is(var3.tag);
                }
            } else if (var8 instanceof ItemValue var6) {
                if (var7 == var6.item.getItem()) {
                    return true;
                }

                return false;
            }
        }

        ItemStack[] var9;
        int var10 = (var9 = var0.getItems()).length;

        for (int var5 = 0; var5 < var10; var5++) {
            ItemStack var4;
            if ((var4 = var9[var5]).is(var7)) {
                return true;
            }
        }

        return false;
    }
}
