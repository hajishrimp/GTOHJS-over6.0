package com.gtolib.mixin.mc;

import com.gtolib.ㅤࣣ࣯ࣵ;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.client.gui.layouts.GridLayout.RowHelper;
import net.minecraft.client.gui.screens.worldselection.CreateWorldScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(targets = "net.minecraft.client.gui.screens.worldselection.CreateWorldScreen$GameTab", priority = 0)
public class GameTabMixin {
    @Inject(method = "<init>", at = @At("RETURN"))
    private void init(CreateWorldScreen var1, CallbackInfo var2, @Local(name = "gridlayout$rowhelper") RowHelper var3) {
        ㅤࣣ࣯ࣵ.ㅤࣦࣵࣥ(var1, var3);
    }
}
