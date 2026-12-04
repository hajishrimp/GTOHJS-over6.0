package com.gtolib;

import com.google.gson.JsonObject;
import com.gtocore.config.GTOConfig;
import dev.emi.emi.runtime.EmiPersistentData;
import java.io.IOException;
import java.io.Reader;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

public final class ㅤ࣯࣬ࣻ {
    private ㅤ࣯࣬ࣻ() {
    }

    public static void ㅤࣦࣵࣥ(CallbackInfo var0, JsonObject var1) throws IOException {
        var0.cancel();
        if (!GTOConfig.INSTANCE.misc.emiGlobalFavorites && ㅤࣩࣸࣻ.ㅤ࣯ࣴ࣪ == null) {
            GTOCore.LOGGER.warn("Server ID unavailable, skipping EMI persistent data save");
        } else {
            EmiPersistentData.save(var1, GTOConfig.INSTANCE.misc.emiGlobalFavorites ? null : ㅤࣩࣸࣻ.ㅤ࣯ࣴ࣪.toString());
        }
    }

    public static JsonObject ㅤࣦࣵࣥ(Reader var0, String var1) throws IOException {
        if (!GTOConfig.INSTANCE.misc.emiGlobalFavorites && ㅤࣩࣸࣻ.ㅤ࣯ࣴ࣪ == null) {
            var0.close();
            GTOCore.LOGGER.warn("Server ID unavailable, loading empty EMI persistent data until login completes");
            return EmiPersistentData.emptyData();
        } else {
            return EmiPersistentData.load(var0, GTOConfig.INSTANCE.misc.emiGlobalFavorites ? null : ㅤࣩࣸࣻ.ㅤ࣯ࣴ࣪.toString());
        }
    }
}
