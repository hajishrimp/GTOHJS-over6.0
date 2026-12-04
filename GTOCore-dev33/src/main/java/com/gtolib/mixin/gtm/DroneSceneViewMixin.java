package com.gtolib.mixin.gtm;

import com.gregtechceu.gtceu.uipro.view.scene.SceneView;
import com.gtolib.ㅤࣰ࣮ࣸ;
import com.gtolib.drone.client.DroneClient;
import org.joml.Matrix4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(value = SceneView.class, remap = false)
public abstract class DroneSceneViewMixin {
    @Redirect(method = "renderScene", at = @At(value = "INVOKE", target = "Lcom/mojang/blaze3d/systems/RenderSystem;viewport(IIII)V", ordinal = 0))
    private void gtolib$droneExportViewport(int var1, int var2, int var3, int var4) {
        DroneClient.ㅤࣲࣶࣥ().ㅤࣦࣵࣥ(this, var1, var2, var3, var4);
    }

    @Redirect(method = "renderScene", at = @At(value = "INVOKE", target = "Lorg/joml/Matrix4f;setPerspective(FFFF)Lorg/joml/Matrix4f;"))
    private Matrix4f gtolib$droneProjection(Matrix4f var1, float var2, float var3, float var4, float var5) {
        ㅤࣰ࣮ࣸ var6;
        if ((var6 = DroneClient.ㅤࣲࣶࣥ()).ㅤࣦࣵࣥ(this)) {
            var5 = var6.ㅤࣦࣵࣥ(((SceneView)this).getEye());
            var4 = var6.ㅤࣦࣵࣥ(var5);
        }

        return var1.setPerspective(var2, var3, var4, var5);
    }
}
