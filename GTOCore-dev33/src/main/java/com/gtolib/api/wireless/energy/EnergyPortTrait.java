package com.gtolib.api.wireless.energy;

import com.gregtechceu.gtceu.api.machine.MetaMachine;
import com.gregtechceu.gtceu.api.machine.trait.MachineTrait;
import com.gto.datasynclib.annotations.SaveToDisk;
import com.gtolib.api.scope.MachineScopeTrait;
import com.suried.gtoutils.schedule.Scope;
import java.util.function.BooleanSupplier;
import org.jetbrains.annotations.Nullable;

public final class EnergyPortTrait extends MachineTrait {
    private final EnergyPort ㅤࣦࣵࣥ;
    @SaveToDisk(defaultValue = "2")
    private int priority = 2;
    @Nullable
    private final BooleanSupplier ㅤࣺ࣬ࣾ;

    public EnergyPortTrait(MetaMachine var1, PortKind var2, int var3) {
        this(var1, var2, var3, null);
    }

    public EnergyPortTrait(MetaMachine var1, PortKind var2, int var3, @Nullable BooleanSupplier var4) {
        super(var1);
        this.ㅤࣦࣵࣥ = new EnergyPort(var2, var1, var3);
        this.ㅤࣺ࣬ࣾ = var4;
        new MachineScopeTrait<>(var1, this::ㅤࣦࣵࣥ);
    }

    private void ㅤࣦࣵࣥ(Scope var1, MachineScopeTrait<MetaMachine> var2) {
        BooleanSupplier var3 = this.ㅤࣺ࣬ࣾ;
        if (this.ㅤࣺ࣬ࣾ == null) {
            var1.effect(this::ㅤ࣮࣭ࣺ, this.ㅤࣦࣵࣥ::release);
        } else {
            var1.effectWhile(() -> var2.get(var1xx -> var3.getAsBoolean()), this::ㅤ࣮࣭ࣺ, this.ㅤࣦࣵࣥ::release);
        }

        var1.watch(var2::owner, var1x -> this.ㅤࣦࣵࣥ.ㅤࣱࣳࣥ());
    }

    private void ㅤ࣮࣭ࣺ() {
        this.ㅤࣦࣵࣥ.ㅤࣺ࣬ࣾ(this.priority);
    }

    public void onMachineUnLoad() {
        if (!this.machine.isRemote()) {
            this.ㅤࣦࣵࣥ.release();
        }
    }

    public EnergyPort port() {
        return this.ㅤࣦࣵࣥ;
    }

    public int ㅤࣺ࣬ࣾ() {
        return this.priority;
    }

    public void ㅤࣦࣵࣥ(int var1) {
        this.priority = this.ㅤࣦࣵࣥ.ㅤࣦࣵࣥ(var1);
    }
}
