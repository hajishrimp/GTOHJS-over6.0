package com.gtolib.api.machine.feature;

import com.gregtechceu.gtceu.api.machine.feature.IOverclockMachine;

public interface IOverclockConfigMachine extends IOverclockMachine {
    default int getOverclockLimit() {
        throw new UnsupportedOperationException("Not implemented");
    }

    default void setOverclockLimit(int var1) {
        throw new UnsupportedOperationException("Not implemented");
    }
}
