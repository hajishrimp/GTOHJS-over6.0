package com.gtolib.mixin.emi;

import com.gtocore.config.GTOConfig;
import com.gtocore.config.SparkRange;
import dev.emi.emi.search.EmiSearch;
import org.embeddedt.modernfix.spark.SparkLaunchProfiler;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(EmiSearch.class)
public class EmiReloadManagerMixin {
    @Inject(method = "bake", at = @At("RETURN"), remap = false)
    private static void gtolib$stopStartupProfiler(CallbackInfo var0) {
        if (!EmiSearch.searchBaked && (GTOConfig.INSTANCE.devMode.startSpark == SparkRange.WORLD || GTOConfig.INSTANCE.devMode.startSpark == SparkRange.ALL)) {
            Thread var1;
            (var1 = new Thread(() -> {
                try {
                    Thread.sleep(5000L);
                } catch (InterruptedException var1x) {
                    Thread.currentThread().interrupt();
                    return;
                }

                SparkLaunchProfiler.stop("all");
            }, "GTO Startup Profiler Stop")).setDaemon(true);
            var1.start();
        }
    }
}
