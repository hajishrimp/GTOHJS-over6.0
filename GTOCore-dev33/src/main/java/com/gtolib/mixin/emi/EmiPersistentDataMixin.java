package com.gtolib.mixin.emi;

import com.google.gson.JsonObject;
import com.gtolib.ㅤ࣯࣬ࣻ;
import com.llamalad7.mixinextras.sugar.Local;
import dev.emi.emi.runtime.EmiPersistentData;
import java.io.IOException;
import java.io.Reader;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(EmiPersistentData.class)
public class EmiPersistentDataMixin {
    @Inject(
        method = "save()V",
        at = @At(value = "INVOKE", target = "Ldev/emi/emi/runtime/EmiSidebars;save(Lcom/google/gson/JsonObject;)V"),
        remap = false,
        cancellable = true
    )
    private static void save(CallbackInfo var0, @Local(name = "json") JsonObject var1) throws IOException {
        ㅤ࣯࣬ࣻ.ㅤࣦࣵࣥ(var0, var1);
    }

    @Redirect(
        method = "load()V",
        at = @At(value = "INVOKE", target = "Ldev/emi/emi/runtime/EmiPersistentData;load(Ljava/io/Reader;Ljava/lang/String;)Lcom/google/gson/JsonObject;"),
        remap = false
    )
    private static JsonObject gtolib$loadPersist(Reader var0, String var1) throws IOException {
        return ㅤ࣯࣬ࣻ.ㅤࣦࣵࣥ(var0, var1);
    }
}
