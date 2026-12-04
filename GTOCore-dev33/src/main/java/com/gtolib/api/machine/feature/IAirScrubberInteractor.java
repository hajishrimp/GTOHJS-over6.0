package com.gtolib.api.machine.feature;

import com.gregtechceu.gtceu.api.machine.MetaMachine;
import com.gregtechceu.gtceu.common.machine.electric.AirScrubberMachine;
import com.gtolib.api.capability.IIWirelessInteractor;
import com.gtolib.utils.GTOUtils;
import it.unimi.dsi.fastutil.objects.ObjectIterator;

public interface IAirScrubberInteractor {
    AirScrubberMachine getAirScrubberMachineCache();

    void setAirScrubberMachineCache(AirScrubberMachine var1);

    default AirScrubberMachine getAirScrubberMachine() {
        if (this.getAirScrubberMachineCache() == null) {
            IAirScrubberInteractor var2 = this;
            MetaMachine var1;
            if (this instanceof MetaMachine && (var1 = (MetaMachine)var2).getLevel() != null) {
                ObjectIterator var5 = IIWirelessInteractor.getMachineNet(var1.getLevel(), AirScrubberMachine.class).iterator();

                while (var5.hasNext()) {
                    AirScrubberMachine var3;
                    if ((var3 = (AirScrubberMachine)var5.next()).getRecipeLogic().isWorking()
                        && var3.getLevel() != null
                        && GTOUtils.ㅤࣦࣵࣥ(var3.getPos(), var1.getPos()) < 1 << var3.getTier() << 3) {
                        this.setAirScrubberMachineCache(var3);
                        return var3;
                    }
                }
            }
        }

        AirScrubberMachine var4;
        if ((var4 = this.getAirScrubberMachineCache()) != null && var4.getRecipeLogic().isWorking()) {
            return var4;
        }

        this.setAirScrubberMachineCache(null);
        return null;
    }
}
