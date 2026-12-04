package com.gtolib.api.machine.trait;

import com.gregtechceu.gtceu.api.machine.MetaMachine;
import com.gtolib.api.annotation.KeepName;
import com.gtolib.api.capability.IIWirelessInteractor;
import com.gtolib.api.machine.impl.DrillingControlCenterMachine;
import com.gtolib.utils.GTOUtils;

public interface IFluidDrillLogic extends IIWirelessInteractor<DrillingControlCenterMachine> {
    @KeepName
    MetaMachine getMachine();

    @Override
    default Class<DrillingControlCenterMachine> getProviderClass() {
        return DrillingControlCenterMachine.class;
    }

    default boolean ㅤࣦࣵࣥ(DrillingControlCenterMachine var1) {
        return var1.getLevel() == null
            ? false
            : var1.isFormed() && var1.getRecipeLogic().isWorking() && this.testUUID(var1) && GTOUtils.ㅤࣦࣵࣥ(var1.getPos(), this.getMachine().getPos()) < 16.0;
    }

    default boolean ㅤࣺ࣬ࣾ(DrillingControlCenterMachine var1) {
        return var1.isFormed() && var1.getRecipeLogic().isWorking();
    }
}
