package com.gtolib.api.machine.multiblock;

import com.gregtechceu.gtceu.api.block.ICoilType;
import com.gregtechceu.gtceu.api.blockentity.MetaMachineBlockEntity;
import com.gregtechceu.gtceu.api.machine.feature.multiblock.ICoilMachine;
import com.gtolib.api.machine.trait.CoilTrait;
import java.util.function.Function;
import java.util.function.ToLongFunction;

public class CoilCustomParallelMultiblockMachine extends CustomParallelMultiblockMachine implements ICoilMachine {
    private final CoilTrait ㅤࣦࣵࣥ;

    public static Function<MetaMachineBlockEntity, CoilCustomParallelMultiblockMachine> ㅤࣦࣵࣥ(
        ToLongFunction<CoilCustomParallelMultiblockMachine> var0, boolean var1, boolean var2
    ) {
        return var3 -> new CoilCustomParallelMultiblockMachine(var3, var1, var2, var0);
    }

    protected CoilCustomParallelMultiblockMachine(
        MetaMachineBlockEntity var1, boolean var2, boolean var3, ToLongFunction<CoilCustomParallelMultiblockMachine> var4
    ) {
        super(var1, var1x -> var4.applyAsLong((CoilCustomParallelMultiblockMachine)var1x));
        this.ㅤࣦࣵࣥ = new CoilTrait(this, var2, var3);
    }

    public int getTemperature() {
        return this.ㅤࣦࣵࣥ.getTemperature();
    }

    public ICoilType getCoilType() {
        return this.ㅤࣦࣵࣥ.getCoilType();
    }
}
