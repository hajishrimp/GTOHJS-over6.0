package com.gtolib.api.machine.mana.feature;

import com.gtolib.api.capability.IManaContainer;
import org.jetbrains.annotations.NotNull;

public interface IManaContainerMachine {
    @NotNull
    IManaContainer getManaContainer();

    default boolean useMana(long var1, boolean var3) {
        if (var1 < 0L) {
            if (!var3) {
                this.getManaContainer().addMana(-var1, 1, false);
            }

            return true;
        } else {
            return this.getManaContainer().removeMana(var1, 1, var3) == var1;
        }
    }

    default boolean useManaUnrestricted(long var1, boolean var3) {
        if (var1 < 0L) {
            if (!var3) {
                this.getManaContainer().addManaUnrestricted(-var1, false);
            }

            return true;
        } else {
            return this.getManaContainer().removeManaUnrestricted(var1, var3) == var1;
        }
    }
}
