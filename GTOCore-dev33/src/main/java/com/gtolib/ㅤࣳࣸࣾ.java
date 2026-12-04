package com.gtolib;

import com.gtocore.common.data.GTODamageTypes;
import com.gtolib.drone.DroneServer;
import com.gtolib.drone.DroneSlot;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeMap;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.attributes.AttributeModifier.Operation;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

public final class ㅤࣳࣸࣾ {
    private ㅤࣳࣸࣾ() {
    }

    public static void ㅤࣦࣵࣥ(ServerPlayer var0, Entity var1, DroneServer.ㅤࣩࣸࣻ var2) {
        boolean var3 = var2.ㅤ࣯ࣴ࣪ == DroneSlot.OFF_HAND;
        ItemStack var4 = var0.getMainHandItem();
        float var5 = var0.getYRot();
        float var6 = var0.getXRot();
        if (var2.ㅤ࣯ࣴ࣪ == DroneSlot.CURIO) {
            DroneSlot.ㅤࣦࣵࣥ(var0, var2.ㅤࣺ࣬ࣾ);
        } else if (var3) {
            ㅤࣦࣵࣥ(var0);
        }

        var2.ㅤࣶࣾࣷ = true;
        var0.setYRot(var2.ㅤࣲࣦࣻ);
        var0.setXRot(var2.ㅤ࣭ࣤࣳ);

        try {
            var0.attack(var1);
        } finally {
            var2.ㅤࣶࣾࣷ = false;
            var0.setYRot(var5);
            var0.setXRot(var6);
            if (var2.ㅤ࣯ࣴ࣪ == DroneSlot.CURIO) {
                DroneSlot.ㅤࣦࣵࣥ(var0, var4);
            } else if (var3) {
                ㅤࣦࣵࣥ(var0);
            }
        }
    }

    private static void ㅤࣦࣵࣥ(ServerPlayer var0) {
        ItemStack var1 = var0.getMainHandItem();
        ItemStack var2 = var0.getOffhandItem();
        AttributeMap var3;
        (var3 = var0.getAttributes()).removeAttributeModifiers(var1.getAttributeModifiers(EquipmentSlot.MAINHAND));
        var3.removeAttributeModifiers(var2.getAttributeModifiers(EquipmentSlot.OFFHAND));
        var0.setItemInHand(InteractionHand.MAIN_HAND, var2);
        var0.setItemInHand(InteractionHand.OFF_HAND, var1);
        var3.addTransientAttributeModifiers(var2.getAttributeModifiers(EquipmentSlot.MAINHAND));
        var3.addTransientAttributeModifiers(var1.getAttributeModifiers(EquipmentSlot.OFFHAND));
    }

    public static double ㅤࣦࣵࣥ(Player var0, double var1) {
        DroneServer.ㅤࣩࣸࣻ var3;
        return (var3 = DroneServer.ㅤࣦࣵࣥ(var0)) != null && var3.ㅤࣶࣾࣷ ? ㅤࣦࣵࣥ(var0.getAttribute(Attributes.ATTACK_DAMAGE), var3.ㅤࣦࣨࣻ) : var1;
    }

    public static double ㅤࣦࣵࣥ(AttributeInstance var0, int var1) {
        double var2 = var0.getBaseValue() + ㅤࣱࣣ࣪.ㅤ࣮࣭ࣺ(var1) - 1.0;

        for (AttributeModifier var5 : var0.getModifiers(Operation.ADDITION)) {
            var2 += var5.getAmount();
        }

        double var9 = var2;

        for (AttributeModifier var6 : var0.getModifiers(Operation.MULTIPLY_BASE)) {
            var9 += var2 * var6.getAmount();
        }

        for (AttributeModifier var10 : var0.getModifiers(Operation.MULTIPLY_TOTAL)) {
            var9 *= 1.0 + var10.getAmount();
        }

        return Math.max(0.0, var9);
    }

    public static DamageSource ㅤࣦࣵࣥ(Player var0, DamageSource var1) {
        DroneServer.ㅤࣩࣸࣻ var2;
        return (var2 = DroneServer.ㅤࣦࣵࣥ(var0)) != null && var2.ㅤࣶࣾࣷ ? GTODamageTypes.getDroneDamageSource(var0) : var1;
    }
}
