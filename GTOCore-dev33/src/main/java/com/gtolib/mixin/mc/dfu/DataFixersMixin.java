package com.gtolib.mixin.mc.dfu;

import com.gtolib.ㅤ࣮ࣴࣨ;
import com.mojang.datafixers.DataFixer;
import com.mojang.datafixers.DSL.TypeReference;
import java.util.Set;
import net.minecraft.util.datafix.DataFixers;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = DataFixers.class, priority = 100)
public class DataFixersMixin {
    @Inject(method = "createFixerUpper", at = @At("HEAD"), cancellable = true)
    private static synchronized void createFixerUpper(Set<TypeReference> var0, CallbackInfoReturnable<DataFixer> var1) {
        var1.setReturnValue(ㅤ࣮ࣴࣨ.ㅤࣦࣵࣥ);
    }
}
