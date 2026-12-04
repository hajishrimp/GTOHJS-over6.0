package com.gtolib.api.machine.mana.feature;

import com.gregtechceu.gtceu.api.machine.feature.IDummyEnergyMachine;
import com.gregtechceu.gtceu.api.machine.feature.IDummyEnergyMachine.DummyContainer;
import com.gtolib.api.capability.IManaContainer;

public interface IManaEnergyMachine extends IDummyEnergyMachine {
    final class ㅤࣩࣸࣻ extends DummyContainer {
        private final IManaContainer ㅤࣦࣵࣥ;

        public ㅤࣩࣸࣻ(long var1, IManaContainer var3) {
            super(var1);
            this.ㅤࣦࣵࣥ = var3;
        }

        public long changeEnergy(long var1) {
            return -this.ㅤࣦࣵࣥ.removeMana(-var1, 1, false);
        }

        public long getEnergyStored() {
            return this.ㅤࣦࣵࣥ.getCurrentMana();
        }
    }
}
