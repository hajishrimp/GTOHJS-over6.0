package com.gtolib.api.machine.heat;

import com.gregtechceu.gtceu.api.blockentity.GTBlockEntity;
import com.gregtechceu.gtceu.api.machine.feature.multiblock.IMultiController;

public class MultiblockHeatHandler extends HeatHandler {
    private final IMultiController ㅤ࣭ࣩࣶ;

    public MultiblockHeatHandler(GTBlockEntity var1, IMultiController var2, long var3, double var5, double var7, double var9) {
        super(var1, var3, var5, var7, var9);
        this.ㅤ࣭ࣩࣶ = var2;
    }

    @Override
    public double transferHeatToAdjacent(int var1) {
        return this.ㅤࣦࣵࣥ(this.ㅤ࣭ࣩࣶ, var1);
    }

    @Override
    protected boolean ㅤࣱࣳࣥ() {
        return true;
    }
}
