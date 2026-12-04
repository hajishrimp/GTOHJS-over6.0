package com.gtolib.api.machine.feature;

import com.gregtechceu.gtceu.api.machine.feature.IMachineFeature;
import com.gtolib.api.capability.IIWirelessInteractor;
import com.gtolib.api.machine.feature.multiblock.IDroneControlCenterMachine;
import com.gtolib.api.misc.Drone;
import java.util.function.Predicate;
import org.jetbrains.annotations.Nullable;

public interface IDroneInteractionMachine extends IMachineFeature, IIWirelessInteractor<IDroneControlCenterMachine> {
    @Override
    default Class<IDroneControlCenterMachine> getProviderClass() {
        return IDroneControlCenterMachine.class;
    }

    default boolean firstTestMachine(IDroneControlCenterMachine var1) {
        return var1.self().getLevel() == null
            ? false
            : this.testUUID(var1) && this.testMachine(var1) && var1.hasDrone(this.self().getPos(), var0 -> var0.ㅤ࣮࣭ࣺ() > 0L);
    }

    default boolean testMachine(IDroneControlCenterMachine var1) {
        return var1.isActiveState();
    }

    @Nullable
    default Drone getFirstUsableDrone(Predicate<Drone> var1) {
        IDroneControlCenterMachine var2;
        return (var2 = this.getNetMachine()) != null ? var2.getFirstUsableDrone(this.self().getPos(), var1) : null;
    }
}
