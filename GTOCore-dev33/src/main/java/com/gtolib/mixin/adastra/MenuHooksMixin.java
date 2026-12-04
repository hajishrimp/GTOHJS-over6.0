package com.gtolib.mixin.adastra;

import com.gtolib.adastra.NoSpaceChallenge;
import earth.terrarium.botarium.common.menu.ExtraDataMenuProvider;
import earth.terrarium.botarium.common.menu.MenuHooks;
import net.minecraft.server.level.ServerPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(MenuHooks.class)
public final class MenuHooksMixin {
    @Inject(method = "openMenu", at = @At("HEAD"), remap = false, cancellable = true)
    private static void gtolib$blockStarMap(ServerPlayer var0, ExtraDataMenuProvider var1, CallbackInfo var2) {
        NoSpaceChallenge.ㅤࣦࣵࣥ(var0, var1, var2);
    }
}
