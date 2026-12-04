package com.gtolib.api.capability;

import com.gregtechceu.gtceu.api.GTValues;
import com.gregtechceu.gtceu.api.capability.GTCapabilityHelper;
import com.gregtechceu.gtceu.api.capability.IEnergyContainer;
import com.gregtechceu.gtceu.api.capability.item.IElectricItem;
import com.gregtechceu.gtceu.api.machine.feature.IElectricMachine;
import com.gregtechceu.gtceu.api.machine.feature.multiblock.IMultiPart;
import com.gtolib.api.machine.impl.WirelessChargerMachine;
import com.gtolib.utils.GTOUtils;
import com.gtolib.utils.MathUtil;
import com.hepdd.gtmthings.api.capability.IBindable;
import com.suried.gtoutils.schedule.Task;
import net.minecraft.core.BlockPos;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.energy.IEnergyStorage;

public interface IWirelessChargerInteraction extends IIWirelessInteractor<WirelessChargerMachine>, IBindable {
    BlockPos getPos();

    @Override
    default Class<WirelessChargerMachine> getProviderClass() {
        return WirelessChargerMachine.class;
    }

    default boolean firstTestMachine(WirelessChargerMachine var1) {
        if (var1.getLevel() == null) {
            return false;
        } else {
            return this.getUUID() == null ? false : this.testUUID(var1) && this.testMachine(var1);
        }
    }

    default boolean testMachine(WirelessChargerMachine var1) {
        return var1.ㅤࣦࣨࣻ() && var1.isFormed() && var1.isWorkingEnabled() && var1.ㅤࣺ࣬ࣾ() > 0 && GTOUtils.ㅤࣦࣵࣥ(var1.getPos(), this.getPos()) < var1.ㅤࣦࣵࣥ();
    }

    @Override
    default boolean cacheMiss() {
        return true;
    }

    default boolean display() {
        return false;
    }

    default void charge(Task var1) {
        if (var1 != null) {
            IWirelessChargerInteraction var3 = this;
            if (this instanceof IElectricMachine) {
                IElectricMachine var2 = (IElectricMachine)var3;
                WirelessChargerMachine var9;
                if ((var9 = this.getNetMachine()) != null && !var9.isOnlyProvideToPlayer) {
                    if (!var9.isProvideToMultiBlockHatch && this instanceof IMultiPart) {
                        return;
                    }

                    var1.setPeriod(20);
                    IEnergyContainer var8 = var2.getEnergyContainer();
                    long var4;
                    long var6;
                    if ((var4 = Math.min(GTValues.V[var2.getTier()] * 40L, var8.getEnergyCapacity() - var8.getEnergyStored())) > 0L
                        && (var6 = var9.ㅤࣦࣵࣥ(var4, var2.getTier())) > 0L) {
                        var9.ㅤࣦࣵࣥ(var6 - var8.addEnergy(var6));
                    }

                    return;
                }

                if (var1.period() < 200) {
                    var1.setPeriod(var1.period() + 1);
                }

                return;
            }
        }

        if (var1 != null) {
            var1.cancel();
        }
    }

    static void charge(WirelessChargerMachine var0, ItemStack var1) {
        if (var0 != null) {
            IElectricItem var2;
            if ((var2 = GTCapabilityHelper.getElectricItem(var1)) != null) {
                if (var2.chargeable() && var2.getCharge() < var2.getMaxCharge()) {
                    int var8 = var2.getTier();
                    long var5;
                    long var9;
                    if ((
                            var5 = (var9 = var2.charge(MathUtil.saturatedCast((double)GTValues.V[var8] * var0.ㅤࣺ࣬ࣾ()), var8, true, true)) > 0L
                                ? var0.ㅤࣦࣵࣥ(var9, var8)
                                : 0L
                        )
                        > 0L) {
                        var0.ㅤࣦࣵࣥ(var5 - var2.charge(var5, var8, true, false));
                    }
                }
            } else {
                IEnergyStorage var7;
                if ((var7 = GTCapabilityHelper.getForgeEnergyItem(var1)) != null && var7.canReceive() && var7.getEnergyStored() < var7.getMaxEnergyStored()) {
                    int var3;
                    long var4;
                    if ((var4 = (var3 = var7.receiveEnergy(2147483647, true)) > 0 ? var0.ㅤࣦࣵࣥ(var3, 0) : 0L) > 0L) {
                        var0.ㅤࣦࣵࣥ(var4 - var7.receiveEnergy((int)var4, false));
                    }
                }
            }
        }
    }
}
