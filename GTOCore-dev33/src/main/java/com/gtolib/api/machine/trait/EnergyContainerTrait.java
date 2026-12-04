package com.gtolib.api.machine.trait;

import com.gregtechceu.gtceu.api.capability.IEnergyContainer;
import com.gregtechceu.gtceu.api.machine.MetaMachine;
import com.gregtechceu.gtceu.api.machine.trait.MachineTrait;
import com.gto.datasynclib.annotations.SaveToDisk;
import lombok.Generated;
import net.minecraft.core.Direction;

public class EnergyContainerTrait extends MachineTrait implements IEnergyContainer {
    @SaveToDisk(defaultValue = "0")
    protected long energyStored;
    private long ㅤࣦࣵࣥ;

    public EnergyContainerTrait(MetaMachine var1, long var2) {
        super(var1);
        this.ㅤࣦࣵࣥ = var2;
    }

    public void resetBasicInfo(long var1) {
        this.ㅤࣦࣵࣥ = var1;
    }

    public long acceptEnergyFromNetwork(Object var1, Direction var2, long var3, long var5) {
        return 0L;
    }

    public boolean inputsEnergy(Direction var1) {
        return false;
    }

    public long changeEnergy(long var1) {
        long var3 = this.energyStored;
        long var5;
        if ((var5 = this.ㅤࣦࣵࣥ - var3 < var1 ? this.ㅤࣦࣵࣥ : var3 + var1) < 0L) {
            var5 = 0L;
        }

        this.energyStored = var5;
        return var5 - var3;
    }

    public long getInputAmperage() {
        return 0L;
    }

    public long getInputVoltage() {
        return 0L;
    }

    @Generated
    public long getEnergyStored() {
        return this.energyStored;
    }

    @Generated
    public long getEnergyCapacity() {
        return this.ㅤࣦࣵࣥ;
    }

    @Generated
    public void setEnergyStored(long var1) {
        this.energyStored = var1;
    }
}
