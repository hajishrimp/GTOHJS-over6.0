package com.gtolib.api.machine;

import com.gregtechceu.gtceu.api.machine.MachineDefinition;
import com.gtolib.ㅤࣲࣶ࣬;
import lombok.Generated;
import net.minecraft.resources.ResourceLocation;

public final class BasicMachineDefinition extends MachineDefinition implements ㅤࣲࣶ࣬ {
    private boolean ㅤࣦࣵࣥ;

    private BasicMachineDefinition(ResourceLocation var1) {
        super(var1);
    }

    public static BasicMachineDefinition createDefinition(ResourceLocation var0) {
        return new BasicMachineDefinition(var0);
    }

    @Override
    public boolean canWorkInSpaceIndependently() {
        return this.ㅤࣦࣵࣥ;
    }

    @Generated
    @Override
    public void ㅤࣦࣵࣥ(boolean var1) {
        this.ㅤࣦࣵࣥ = var1;
    }
}
