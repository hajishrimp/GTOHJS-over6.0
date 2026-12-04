package com.gtolib.mixin.gtm.storage;

import com.gregtechceu.gtceu.common.machine.storage.QuantumChestMachine;
import com.gregtechceu.gtceu.common.machine.storage.QuantumTankMachine;
import com.gtolib.ㅤࣴࣨ࣪;
import com.gtolib.ㅤࣹࣩࣶ;
import com.gtolib.api.capability.ISuperStorage;
import net.minecraft.nbt.CompoundTag;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.gen.Invoker;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = {QuantumChestMachine.class, QuantumTankMachine.class}, remap = false)
public abstract class QuantumStorageMixin implements ISuperStorage {
    @Unique
    private ㅤࣴࣨ࣪ gtolib$storageLink;

    @Override
    public ㅤࣴࣨ࣪ gtolib$getStorageLink() {
        if (this.gtolib$storageLink == null) {
            this.gtolib$storageLink = ㅤࣹࣩࣶ.ㅤࣺ࣬ࣾ(this);
        }

        return this.gtolib$storageLink;
    }

    @Invoker("setLocked")
    @Override
    public abstract void gtolib$setStorageLocked(boolean var1);

    @Inject(method = "onLoad", at = @At("TAIL"))
    private void gtolib$load(CallbackInfo var1) {
        ㅤࣹࣩࣶ.ㅤࣦࣵࣥ(this);
    }

    @Inject(method = "onUnload", at = @At("HEAD"))
    private void gtolib$unload(CallbackInfo var1) {
        this.gtolib$getStorageLink().ㅤ࣮࣭ࣺ();
    }

    @Inject(method = {"onItemChanged", "onFluidChanged", "applyLock"}, at = @At("TAIL"), require = 1)
    private void gtolib$changed(CallbackInfo var1) {
        ㅤࣹࣩࣶ.ㅤࣦࣵࣥ(this);
    }

    @Inject(method = "saveCustomPersistedData", at = @At("TAIL"))
    private void gtolib$save(CompoundTag var1, boolean var2, CallbackInfo var3) {
        this.gtolib$getStorageLink().ㅤࣦࣵࣥ(var1, var2);
    }

    @Inject(method = "loadCustomPersistedData", at = @At("TAIL"))
    private void gtolib$read(CompoundTag var1, CallbackInfo var2) {
        this.gtolib$getStorageLink().ㅤࣦࣵࣥ(var1);
    }
}
