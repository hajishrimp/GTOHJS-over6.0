package com.gtolib.mixin.apotheosis;

import dev.shadowsoffire.apotheosis.Apoth.Enchantments;
import dev.shadowsoffire.apotheosis.adventure.Adventure.Items;
import dev.shadowsoffire.apotheosis.spawn.enchantment.CapturingEnchant;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SpawnEggItem;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraftforge.common.ForgeSpawnEggItem;
import net.minecraftforge.event.entity.living.LivingDropsEvent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;

@Mixin(CapturingEnchant.class)
public class CapturingEnchantMixin {
    @Overwrite(remap = false)
    public void handleCapturing(LivingDropsEvent var1) {
        Entity var2;
        if ((var2 = var1.getSource().getEntity()) instanceof Player) {
            Player var5;
            int var6 = (var5 = (Player)var2).getMainHandItem().getEnchantmentLevel((Enchantment)Enchantments.CAPTURING.get());
            LivingEntity var3;
            if ((var3 = var1.getEntity()).getPersistentData().getBoolean("apoth.boss") && var3.level().random.nextFloat() < var6 / 80.0F) {
                Item var4 = (Item)Items.BOSS_SUMMONER.get();
                var1.getDrops().add(new ItemEntity(var3.level(), var3.getX(), var3.getY(), var3.getZ(), new ItemStack(var4, 1)));
            }

            if (var3.level().random.nextFloat() < var6 / 40.0F) {
                SpawnEggItem var8;
                if ((var8 = ForgeSpawnEggItem.fromEntityType(var3.getType())) == null) {
                    return;
                }

                ItemStack var7 = new ItemStack(var8);
                var1.getDrops().add(new ItemEntity(var3.level(), var3.getX(), var3.getY(), var3.getZ(), var7));
            }
        }
    }
}
