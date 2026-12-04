package com.gtolib.api.machine.feature.multiblock;

import com.gregtechceu.gtceu.api.machine.feature.IMachineFeature;
import net.minecraft.network.chat.Component;
import org.jetbrains.annotations.Nullable;

public interface IParallelMachine extends IMachineFeature {
    long MAX_PARALLEL = 9007199254740991L;
    long MIN_PARALLEL = 1L;

    long getMaxParallel();

    long getMinParallel();

    default long getParallel() {
        return this.getMaxParallel();
    }

    default void setParallel(long var1) {
    }

    @Nullable
    default Component getParallelHint() {
        return null;
    }
}
