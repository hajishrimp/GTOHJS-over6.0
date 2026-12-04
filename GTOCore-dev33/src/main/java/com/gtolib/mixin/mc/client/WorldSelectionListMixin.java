package com.gtolib.mixin.mc.client;

import com.gtolib.ㅤࣲ࣭ࣶ;
import net.minecraft.client.gui.screens.worldselection.SelectWorldScreen;
import net.minecraft.client.gui.screens.worldselection.WorldSelectionList;
import net.minecraft.client.gui.screens.worldselection.WorldSelectionList.Entry;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = WorldSelectionList.class, priority = 0)
public class WorldSelectionListMixin {
    @Shadow
    @Final
    private SelectWorldScreen f_101654_;

    @Inject(method = "setSelected(Lnet/minecraft/client/gui/screens/worldselection/WorldSelectionList$Entry;)V", at = @At("TAIL"))
    public void setSelected(Entry var1, CallbackInfo var2) {
        ㅤࣲ࣭ࣶ.ㅤࣦࣵࣥ(this.f_101654_, var1);
    }
}
