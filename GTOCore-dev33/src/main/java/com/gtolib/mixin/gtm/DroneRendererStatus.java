package com.gtolib.mixin.gtm;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(targets = "com.gregtechceu.gtceu.uiwidgets.structure.StructureRenderer", remap = false)
public interface DroneRendererStatus {
    @Invoker("isReady")
    boolean gtolib$droneReady();
}
