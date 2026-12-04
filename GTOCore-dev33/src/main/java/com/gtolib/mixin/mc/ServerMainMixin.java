package com.gtolib.mixin.mc;

import com.gtolib.ㅤࣩࣽࣵ;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import joptsimple.OptionSet;
import net.minecraft.server.Main;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(Main.class)
public abstract class ServerMainMixin {
    @ModifyExpressionValue(
        method = "main",
        at = @At(value = "INVOKE", target = "Ljoptsimple/OptionParser;parse([Ljava/lang/String;)Ljoptsimple/OptionSet;", remap = false),
        remap = false
    )
    private static OptionSet gto$captureOptions(OptionSet var0) {
        ㅤࣩࣽࣵ.ㅤࣦࣵࣥ(var0);
        return var0;
    }
}
