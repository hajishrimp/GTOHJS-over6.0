package com.gtolib.drone;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.ai.attributes.AttributeMap;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.Nullable;
import top.theillusivec4.curios.api.CuriosApi;
import top.theillusivec4.curios.api.type.capability.ICuriosItemHandler;
import top.theillusivec4.curios.api.type.inventory.ICurioStacksHandler;
import top.theillusivec4.curios.api.type.inventory.IDynamicStackHandler;

public enum DroneSlot {
    MAIN_HAND(InteractionHand.MAIN_HAND),
    OFF_HAND(InteractionHand.OFF_HAND),
    CURIO(InteractionHand.MAIN_HAND);

    public static final String CURIOS_SLOT = "drone";
    final InteractionHand hand;

    DroneSlot(InteractionHand var3) {
        this.hand = var3;
    }

    public ItemStack ㅤࣦࣵࣥ(Player var1) {
        return this != CURIO ? var1.getItemInHand(this.hand) : ㅤࣦࣵࣥ(ㅤࣺ࣬ࣾ(var1));
    }

    @Nullable
    static ICurioStacksHandler ㅤࣺ࣬ࣾ(Player var0) {
        ICuriosItemHandler var1;
        return (var1 = (ICuriosItemHandler)CuriosApi.getCuriosInventory(var0).orElse(null)) == null ? null : (ICurioStacksHandler)var1.getCurios().get("drone");
    }

    static ItemStack ㅤࣦࣵࣥ(@Nullable ICurioStacksHandler var0) {
        if (var0 == null) {
            return ItemStack.EMPTY;
        }

        IDynamicStackHandler var1;
        return (var1 = var0.getStacks()).getSlots() == 0 ? ItemStack.EMPTY : var1.getStackInSlot(0);
    }

    public static void ㅤࣦࣵࣥ(ServerPlayer var0, ItemStack var1) {
        AttributeMap var2;
        (var2 = var0.getAttributes()).removeAttributeModifiers(var0.getMainHandItem().getAttributeModifiers(EquipmentSlot.MAINHAND));
        var0.setItemInHand(InteractionHand.MAIN_HAND, var1);
        var2.addTransientAttributeModifiers(var1.getAttributeModifiers(EquipmentSlot.MAINHAND));
    }
}
