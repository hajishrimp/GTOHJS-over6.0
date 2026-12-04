package com.gtolib.mixin.gtm;

import com.gregtechceu.gtceu.uiwidgets.structure.StructureScene;
import com.gtolib.drone.client.DroneClient;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Coerce;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(value = StructureScene.class, remap = false)
public abstract class DroneStructureSceneMixin {
    @Redirect(method = "drawOverScene", at = @At(value = "INVOKE", target = "Lcom/gregtechceu/gtceu/uiwidgets/structure/StructureRenderer;isReady()Z"))
    private boolean gtolib$droneReady(@Coerce Object var1) {
        boolean var2 = ((DroneRendererStatus)var1).gtolib$droneReady();
        DroneClient.ㅤࣲࣶࣥ().ㅤࣦࣵࣥ(this, var2);
        return var2;
    }
}
