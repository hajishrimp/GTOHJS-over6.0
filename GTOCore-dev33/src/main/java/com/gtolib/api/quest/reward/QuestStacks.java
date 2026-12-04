package com.gtolib.api.quest.reward;

import appeng.api.config.Actionable;
import appeng.api.implementations.items.IAEItemPowerStorage;
import com.gregtechceu.gtceu.api.capability.GTCapabilityHelper;
import com.gregtechceu.gtceu.api.capability.item.IElectricItem;
import com.gregtechceu.gtceu.api.item.IDataComponentItem;
import com.gregtechceu.gtceu.api.item.capability.ElectricItem;
import com.gregtechceu.gtceu.api.item.tool.ToolData;
import com.gtolib.utils.FluidUtils;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import net.minecraft.core.NonNullList;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.TagParser;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.ContainerHelper;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.EnchantedBookItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.Potion;
import net.minecraft.world.item.alchemy.PotionUtils;
import net.minecraft.world.item.armortrim.TrimMaterial;
import net.minecraft.world.item.armortrim.TrimPattern;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentInstance;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraftforge.fluids.FluidStack;
import vazkii.botania.api.BotaniaForgeCapabilities;
import vazkii.botania.api.mana.ManaItem;

public final class QuestStacks {
    private static final int ㅤࣦࣵࣥ = 27;

    private QuestStacks() {
    }

    public static ItemStack enchanted(ItemStack var0, Enchantment var1, int var2) {
        ItemStack var3;
        (var3 = var0.copy()).enchant(var1, var2);
        return var3;
    }

    public static ItemStack enchanted(ItemStack var0, EnchantmentInstance... var1) {
        var0 = var0.copy();

        for (EnchantmentInstance var4 : var1) {
            var0.enchant(var4.enchantment, var4.level);
        }

        return var0;
    }

    public static ItemStack enchantedBook(Enchantment var0, int var1) {
        return EnchantedBookItem.createForEnchantment(new EnchantmentInstance(var0, var1));
    }

    public static ItemStack ㅤࣦࣵࣥ(EnchantmentInstance... var0) {
        ItemStack var1 = new ItemStack(Items.ENCHANTED_BOOK);

        for (EnchantmentInstance var4 : var0) {
            EnchantedBookItem.addEnchantment(var1, var4);
        }

        return var1;
    }

    public static ItemStack potion(Item var0, Potion var1) {
        return PotionUtils.setPotion(new ItemStack(var0), var1);
    }

    public static ItemStack shulkerOf(Item var0, ItemLike var1, int var2) {
        NonNullList var3 = NonNullList.withSize(27, ItemStack.EMPTY);
        ItemStack var5 = new ItemStack(var1);
        var2 = Math.min(var2, 27);

        for (int var4 = 0; var4 < var2; var4++) {
            var3.set(var4, var5.copyWithCount(var5.getMaxStackSize()));
        }

        ItemStack var7;
        BlockItem.setBlockEntityData(var7 = new ItemStack(var0), BlockEntityType.SHULKER_BOX, ContainerHelper.saveAllItems(new CompoundTag(), var3));
        return var7;
    }

    public static ItemStack filled(ItemLike var0, FluidStack var1) {
        return FluidUtils.ㅤࣦࣵࣥ(var0, var1);
    }

    public static ItemStack charged(ItemLike var0, long var1) {
        return ㅤࣦࣵࣥ(new ItemStack(var0), var1);
    }

    public static ItemStack ㅤࣦࣵࣥ(ItemStack var0, long var1) {
        IElectricItem var3;
        if ((var3 = GTCapabilityHelper.getElectricItem(var0 = var0.copy())) instanceof ElectricItem) {
            ElectricItem var5;
            (var5 = (ElectricItem)var3).setCharge(var1);
        }

        return var0;
    }

    public static ItemStack charged(ItemStack var0, long var1, long var3) {
        IElectricItem var5;
        if ((var5 = GTCapabilityHelper.getElectricItem(var0 = var0.copy())) instanceof ElectricItem) {
            ElectricItem var7;
            (var7 = (ElectricItem)var5).setMaxChargeOverride(var3);
            var7.setCharge(var1);
        }

        return var0;
    }

    public static ItemStack mana(ItemLike var0, int var1) {
        ManaItem var2;
        ItemStack var3;
        if ((var2 = (ManaItem)(var3 = new ItemStack(var0)).getCapability(BotaniaForgeCapabilities.MANA_ITEM).orElse(null)) != null) {
            var2.addMana(var1 - var2.getMana());
        }

        return var3;
    }

    public static ItemStack aeCharged(ItemLike var0, double var1) {
        Item var3;
        ItemStack var4;
        if ((var3 = (var4 = new ItemStack(var0)).getItem()) instanceof IAEItemPowerStorage) {
            IAEItemPowerStorage var5;
            (var5 = (IAEItemPowerStorage)var3).injectAEPower(var4, var1, Actionable.MODULATE);
        }

        return var4;
    }

    public static ItemStack damaged(ItemLike var0, int var1) {
        ItemStack var2;
        (var2 = new ItemStack(var0)).setDamageValue(var1);
        return var2;
    }

    public static ItemStack ㅤࣦࣵࣥ(ItemStack var0) {
        ItemStack var1;
        IDataComponentItem.set(var1 = var0.copy(), ToolData.UNBREAKABLE, Boolean.TRUE);
        return var1;
    }

    public static ItemStack ㅤࣦࣵࣥ(ItemStack var0, ResourceKey<TrimMaterial> var1, ResourceKey<TrimPattern> var2) {
        var0 = var0.copy();
        CompoundTag var3;
        (var3 = new CompoundTag()).putString("material", var1.location().toString());
        var3.putString("pattern", var2.location().toString());
        var0.getOrCreateTag().put("Trim", var3);
        return var0;
    }

    public static ItemStack withNbt(ItemStack var0, String var1) {
        var0 = var0.copy();

        try {
            var0.getOrCreateTag().merge(TagParser.parseTag(var1));
            return var0;
        } catch (CommandSyntaxException var2) {
            throw new IllegalArgumentException("Invalid quest reward NBT: " + var1, var2);
        }
    }
}
