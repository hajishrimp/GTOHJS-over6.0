package com.gtohjs.mixin;

import com.gtolib.api.machine.feature.multiblock.ICrossRecipeElectricMachine;
import org.spongepowered.asm.mixin.Mixin;

/** Keeps the native parallel-times-thread execution budget within long range. */
@Mixin(targets = "com.gtolib.\u3164\u08f0\u08fd\u08fe", remap = false)
public abstract class CrossRecipeMultiblockMachineMixin implements ICrossRecipeElectricMachine {
    @Override
    public long getParallel() {
        return Math.min(ICrossRecipeElectricMachine.super.getParallel(),
                Long.MAX_VALUE / Math.max(1, getThread()));
    }
}
