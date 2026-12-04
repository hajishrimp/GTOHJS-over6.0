package com.gtolib.api.machine.multiblock;

import com.gregtechceu.gtceu.api.block.ICoilType;
import com.gregtechceu.gtceu.api.blockentity.MetaMachineBlockEntity;
import com.gregtechceu.gtceu.api.machine.feature.multiblock.ICoilMachine;
import com.gtolib.api.machine.trait.CoilTrait;
import java.util.function.Function;

public class CoilMultiblockMachine extends ElectricMultiblockMachine implements ICoilMachine {
    private final CoilTrait ㅤࣦࣵࣥ;

    public static Function<MetaMachineBlockEntity, CoilMultiblockMachine> createCoilMachine(boolean var0, boolean var1) {
        return var2 -> new CoilMultiblockMachine(var2, var0, var1);
    }

    protected CoilMultiblockMachine(MetaMachineBlockEntity var1, boolean var2, boolean var3) {
        super(var1);
        this.ㅤࣦࣵࣥ = new CoilTrait(this, var2, var3);
    }

    public int getTemperature() {
        return this.ㅤࣦࣵࣥ.getTemperature();
    }

    public ICoilType getCoilType() {
        return this.ㅤࣦࣵࣥ.getCoilType();
    }
}
