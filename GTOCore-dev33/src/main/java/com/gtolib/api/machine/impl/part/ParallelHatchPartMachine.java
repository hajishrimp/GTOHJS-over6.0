package com.gtolib.api.machine.impl.part;

import com.gregtechceu.gtceu.api.blockentity.MetaMachineBlockEntity;
import com.gregtechceu.gtceu.api.capability.IParallelHatch;
import com.gtocore.config.GTORules;
import com.gtolib.api.machine.part.AmountConfigurationPartMachine;
import it.unimi.dsi.fastutil.ints.Int2LongFunction;

public final class ParallelHatchPartMachine extends AmountConfigurationPartMachine implements IParallelHatch {
    public static final Int2LongFunction ㅤࣦࣵࣥ = var0 -> 1L << (var0 - 3 + GTORules.PARALLEL_HATCH_BONUS.ㅤࣦࣵࣥ() << 1);

    public ParallelHatchPartMachine(MetaMachineBlockEntity var1, int var2) {
        super(var1, var2 < 0 ? 14 : var2, 1L, var2 < 0 ? 9007199254740991L : (Long)ㅤࣦࣵࣥ.apply(var2));
    }

    public long getCurrentParallel() {
        return this.ㅤ࣯ࣴ࣪();
    }
}
