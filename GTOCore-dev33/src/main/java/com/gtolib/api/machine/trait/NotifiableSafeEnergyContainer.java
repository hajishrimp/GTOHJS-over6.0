package com.gtolib.api.machine.trait;

import com.gregtechceu.gtceu.api.machine.MetaMachine;
import com.gregtechceu.gtceu.api.machine.trait.NotifiableEnergyContainer;
import net.minecraft.core.Direction;

public class NotifiableSafeEnergyContainer extends NotifiableEnergyContainer {
    public NotifiableSafeEnergyContainer(MetaMachine var1, long var2, long var4, long var6) {
        super(var1, var2, var4, var6, 0L, 0L);
    }

    public long acceptEnergyFromNetwork(Object var1, Direction var2, long var3, long var5) {
        if (var2 == null || this.inputsEnergy(var2)) {
            long var7 = this.getInputVoltage();
            long var9 = this.getEnergyStored();
            if ((var5 = Math.min(this.getEnergyCapacity() - var9, this.intake.limit(this.getOffsetTimer(), var7, this.getInputAmperage(), var5))) > 0L) {
                this.intake.consume(var7, var5);
                this.setEnergyStored(var9 + var5);
                return var5;
            }
        }

        return 0L;
    }
}
