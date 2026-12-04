package com.gtolib.mixin.mc.client;

import com.gtolib.ㅤࣲࣩࣧ;
import com.gtolib.drone.client.DroneClient;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.core.BlockPos;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LevelRenderer.class)
public abstract class DroneLevelRendererMixin {
    @Inject(method = "setBlockDirty(Lnet/minecraft/core/BlockPos;Z)V", at = @At("HEAD"))
    private void gtolib$refreshInspection(BlockPos var1, boolean var2, CallbackInfo var3) {
        ㅤࣲࣩࣧ.ㅤࣦࣵࣥ(var1);
    }

    @Inject(method = "setBlocksDirty", at = @At("HEAD"))
    private void gtolib$refreshInspectionArea(int var1, int var2, int var3, int var4, int var5, int var6, CallbackInfo var7) {
        ㅤࣲࣩࣧ.ㅤࣦࣵࣥ(var1, var2, var3, var4, var5, var6);
    }

    @ModifyArg(
        method = "renderLevel",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/client/renderer/LevelRenderer;setupRender(Lnet/minecraft/client/Camera;Lnet/minecraft/client/renderer/culling/Frustum;ZZ)V"
        ),
        index = 3
    )
    private boolean gtolib$droneSpectatorCulling(boolean var1) {
        return DroneClient.ㅤࣺ࣬ࣾ() || var1;
    }
}
