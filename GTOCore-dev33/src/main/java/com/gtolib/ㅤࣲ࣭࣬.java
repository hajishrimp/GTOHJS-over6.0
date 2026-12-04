package com.gtolib;

import com.gregtechceu.gtceu.api.blockentity.MetaMachineBlockEntity;
import com.gtolib.api.machine.storage.SuperStorageAccessMachine;
import net.minecraft.nbt.CompoundTag;

public final class ㅤࣲ࣭࣬ extends SuperStorageAccessMachine {
    final ㅤࣴࣨ࣪ ㅤࣦࣵࣥ = new ㅤࣴࣨ࣪(this);

    public ㅤࣲ࣭࣬(MetaMachineBlockEntity var1) {
        super(var1);
    }

    @Override
    public ㅤࣹࣥࣥ ㅤࣦࣵࣥ() {
        return this.ㅤࣦࣵࣥ.ㅤࣦࣨࣻ();
    }

    @Override
    public void onLoad() {
        super.onLoad();
        if (!this.isRemote()) {
            this.ㅤࣦࣵࣥ.ㅤࣦࣨࣻ();
        }
    }

    @Override
    public void onUnload() {
        this.ㅤࣦࣵࣥ.ㅤ࣮࣭ࣺ();
        super.onUnload();
    }

    public void saveCustomPersistedData(CompoundTag var1, boolean var2) {
        super.saveCustomPersistedData(var1, var2);
        this.ㅤࣦࣵࣥ.ㅤࣦࣵࣥ(var1, var2);
    }

    public void loadCustomPersistedData(CompoundTag var1) {
        super.loadCustomPersistedData(var1);
        this.ㅤࣦࣵࣥ.ㅤࣦࣵࣥ(var1);
    }
}
