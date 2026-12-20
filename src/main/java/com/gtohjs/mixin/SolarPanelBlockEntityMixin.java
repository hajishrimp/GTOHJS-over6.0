package com.gtohjs.mixin;

import com.gtohjs.machine.solar.SolarLinks;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import java.util.function.LongConsumer;

@Pseudo
@Mixin(targets = "earth.terrarium.adastra.common.blockentities.machines.SolarPanelBlockEntity", remap = false)
abstract class SolarPanelBlockEntityMixin implements SolarLinks.Panel {
    @Unique private LongConsumer gtohjs$receiver;

    @Override
    public void gtohjs$setReceiver(LongConsumer receiver) {
        gtohjs$receiver = receiver;
    }

    @Inject(method = "generateEnergy(J)V", at = @At("HEAD"), cancellable = true, require = 1)
    private void gtohjs$disableLocalGeneration(long power, CallbackInfo callback) {
        if (gtohjs$receiver != null) {
            gtohjs$receiver.accept(power);
            callback.cancel();
        }
    }
}
