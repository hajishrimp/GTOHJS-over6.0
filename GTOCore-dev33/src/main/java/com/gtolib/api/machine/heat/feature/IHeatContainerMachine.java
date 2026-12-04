package com.gtolib.api.machine.heat.feature;

import com.gregtechceu.gtceu.api.capability.GTCapability;
import com.gregtechceu.gtceu.api.machine.feature.IMachineFeature;
import com.gtolib.api.annotation.KeepName;
import com.gtolib.api.capability.IHeatContainer;
import net.minecraft.core.Direction;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@KeepName
public interface IHeatContainerMachine extends IMachineFeature {
    IHeatContainer getHeatContainer();

    default boolean testHeatCapability(@Nullable Direction var1) {
        return var1 == null ? true : this.getHeatContainer().heatIO(var1);
    }

    @Nullable
    default <T> Object getGTCapability(@NotNull Class<T> var1, @Nullable Direction var2) {
        if (var1 == IHeatContainer.class) {
            return this.testHeatCapability(var2) ? this.getHeatContainer() : GTCapability.EMPTY;
        } else {
            return null;
        }
    }
}
