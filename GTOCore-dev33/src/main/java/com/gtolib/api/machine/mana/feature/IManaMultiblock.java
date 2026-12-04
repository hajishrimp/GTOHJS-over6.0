package com.gtolib.api.machine.mana.feature;

import com.gtolib.api.misc.ManaContainerList;
import org.jetbrains.annotations.NotNull;

public interface IManaMultiblock extends IManaContainerMachine {
    @NotNull
    ManaContainerList getManaContainer();

    boolean isGeneratorMana();

    default long removeMana(long var1, int var3, boolean var4) {
        return this.getManaContainer().removeMana(var1, var3, var4);
    }
}
