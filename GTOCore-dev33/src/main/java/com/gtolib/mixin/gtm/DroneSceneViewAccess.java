package com.gtolib.mixin.gtm;

import com.gregtechceu.gtceu.uipro.view.scene.SceneCamera;
import com.gregtechceu.gtceu.uipro.view.scene.SceneView;
import net.minecraft.client.gui.GuiGraphics;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(value = SceneView.class, remap = false)
public interface DroneSceneViewAccess {
    @Accessor("camera")
    SceneCamera gtolib$camera();

    @Invoker("renderScene")
    void gtolib$renderScene(GuiGraphics var1, int var2, int var3, float var4, boolean var5);
}
