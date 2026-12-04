package com.gtolib;

import com.gregtechceu.gtceu.api.capability.GTCapabilityHelper;
import com.gregtechceu.gtceu.api.capability.item.IElectricItem;
import com.gregtechceu.gtceu.api.item.armor.ArmorComponentItem;
import com.gregtechceu.gtceu.api.item.armor.ArmorLogicSuite;
import com.gregtechceu.gtceu.api.item.armor.IArmorLogic;
import com.gregtechceu.gtceu.common.item.armor.IJetpack;
import com.gregtechceu.gtceu.common.item.armor.JetpackChestHelper;
import com.gregtechceu.gtceu.common.item.armor.NanoMuscleSuite;
import com.gregtechceu.gtceu.common.item.armor.PowerlessJetpack;
import com.gregtechceu.gtceu.common.item.armor.QuarkTechSuite;
import com.gtolib.api.player.IEnhancedPlayer;
import java.util.ArrayList;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ArmorItem.Type;
import net.minecraftforge.common.capabilities.ForgeCapabilities;
import net.minecraftforge.fluids.capability.IFluidHandlerItem;

public final class ㅤࣦࣩࣸ {
    private static final Component ㅤࣦࣵࣥ = Component.translatable("gtocore.monitor.value.source_lost.no_powered_suit");
    private static final Component ㅤࣺ࣬ࣾ = Component.translatable("metaarmor.hud.status.enabled");
    private static final Component ㅤ࣮࣭ࣺ = Component.translatable("metaarmor.hud.status.disabled");

    private ㅤࣦࣩࣸ() {
    }

    public static boolean ㅤࣦࣵࣥ(ItemStack var0) {
        Item var1;
        ArmorComponentItem var2;
        return (var1 = var0.getItem()) instanceof ArmorComponentItem
            && (var2 = (ArmorComponentItem)var1).getType() == Type.CHESTPLATE
            && (var2.getArmorLogic() instanceof ArmorLogicSuite || var2.getArmorLogic() instanceof PowerlessJetpack);
    }

    static boolean ㅤࣦࣵࣥ(Player var0) {
        IEnhancedPlayer.of(var0).getPlayerData().ㅤࣱࣳࣥ.track();
        return ㅤࣦࣵࣥ(var0.getItemBySlot(EquipmentSlot.CHEST));
    }

    static ㅤ࣬ࣷࣾ ㅤࣺ࣬ࣾ(Player var0) {
        ItemStack var3;
        if (!ㅤࣦࣵࣥ(var3 = var0.getItemBySlot(EquipmentSlot.CHEST))) {
            return new ㅤ࣬ࣷࣾ.ㅤ࣮ࣤ࣪(ㅤࣦࣵࣥ, null);
        }

        IElectricItem var1 = GTCapabilityHelper.getElectricItem(var3);
        ArrayList var2 = new ArrayList(5);
        if (var1 != null) {
            var2.add(ㅤࣦࣵࣥ("metaarmor.hud.energy_lvl", var1.getCharge(), var1.getMaxCharge()));
        } else {
            IFluidHandlerItem var5;
            if ((var5 = (IFluidHandlerItem)var3.getCapability(ForgeCapabilities.FLUID_HANDLER_ITEM).orElse(null)) != null && var5.getTanks() > 0) {
                var2.add(ㅤࣦࣵࣥ("metaarmor.hud.fuel_lvl", var5.getFluidInTank(0).getAmount(), var5.getTankCapacity(0)));
            }
        }

        IArmorLogic var6;
        if ((var6 = ((ArmorComponentItem)var3.getItem()).getArmorLogic()) instanceof IJetpack) {
            CompoundTag var4 = var3.getTag();
            boolean var7 = var6 instanceof NanoMuscleSuite || var6 instanceof QuarkTechSuite;
            var2.add(
                ㅤࣦࣵࣥ(
                    Component.translatable(
                        "metaarmor.hud.engine_enabled",
                        new Object[]{ㅤࣦࣵࣥ(var7 ? JetpackChestHelper.isFlightEnabled(var4) : var4 != null && var4.getBoolean("enabled"))}
                    )
                )
            );
            var2.add(ㅤࣦࣵࣥ(Component.translatable("metaarmor.hud.hover_mode", new Object[]{ㅤࣦࣵࣥ(var4 != null && var4.getBoolean("hover"))})));
            var2.add(
                ㅤࣦࣵࣥ(
                    Component.translatable(
                        "metaarmor.hud.emergency_hover_mode",
                        new Object[]{ㅤࣦࣵࣥ(var7 ? JetpackChestHelper.isEmergencyHoverEnabled(var4) : var4 != null && var4.getBoolean("emergencyHover"))}
                    )
                )
            );
            if (var7) {
                var2.add(ㅤࣦࣵࣥ(Component.translatable("mataarmor.hud.supply_mode", new Object[]{ㅤࣦࣵࣥ(var4 != null && var4.getBoolean("canShare"))})));
            }
        }

        return new ㅤ࣬ࣷࣾ.ㅤ࣯࣬ࣾ(var2, ㅤࣦࣵࣥ);
    }

    private static Component ㅤࣦࣵࣥ(boolean var0) {
        return var0 ? ㅤࣺ࣬ࣾ : ㅤ࣮࣭ࣺ;
    }

    private static ㅤ࣬ࣷࣾ.ㅤࣣࣵࣼ ㅤࣦࣵࣥ(String var0, long var1, long var3) {
        double var5;
        MutableComponent var7 = Component.literal(
                Double.toString(Math.round((var5 = var3 > 0L ? Mth.clamp((double)var1 / var3, 0.0, 1.0) : 0.0) * 1000.0) / 10.0)
            )
            .append("%");
        return ㅤ࣬ࣷࣾ.ㅤࣣࣵࣼ.ㅤࣦࣵࣥ(Component.translatable(var0, new Object[]{var7}), (float)var5);
    }

    private static ㅤ࣬ࣷࣾ.ㅤࣣࣵࣼ ㅤࣦࣵࣥ(Component var0) {
        return new ㅤ࣬ࣷࣾ.ㅤࣣࣵࣼ(var0, Component.empty(), 0, (byte)0);
    }
}
