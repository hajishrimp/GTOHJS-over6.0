package com.gtolib.api.machine;

import com.gregtechceu.gtceu.api.machine.MultiblockMachineDefinition;
import com.gtolib.ㅤࣲࣶ࣬;
import lombok.Generated;
import net.minecraft.resources.ResourceLocation;

public final class MultiblockDefinition extends MultiblockMachineDefinition implements ㅤࣲࣶ࣬ {
    public int ㅤࣦࣵࣥ = -1;
    public boolean ㅤࣺ࣬ࣾ;
    private boolean ㅤ࣮࣭ࣺ;

    private MultiblockDefinition(ResourceLocation var1) {
        super(var1);
    }

    public static MultiblockDefinition createDefinition(ResourceLocation var0) {
        return new MultiblockDefinition(var0);
    }

    @Override
    public boolean canWorkInSpaceIndependently() {
        return this.ㅤ࣮࣭ࣺ;
    }

    @Generated
    @Override
    public void ㅤࣦࣵࣥ(boolean var1) {
        this.ㅤ࣮࣭ࣺ = var1;
    }
}
