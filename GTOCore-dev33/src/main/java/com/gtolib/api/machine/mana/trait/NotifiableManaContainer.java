package com.gtolib.api.machine.mana.trait;

import com.gregtechceu.gtceu.api.capability.IControllable;
import com.gregtechceu.gtceu.api.machine.MetaMachine;
import com.gregtechceu.gtceu.api.machine.trait.NotifiableRecipeHandlerTrait;
import com.gregtechceu.gtceu.api.recipe.handler.IO;
import com.gto.datasynclib.annotations.SaveToDisk;
import com.gtolib.api.capability.IIWirelessInteractor;
import com.gtolib.api.capability.IManaContainer;
import com.gtolib.api.machine.ManaDistributorMachine;
import com.suried.gtoutils.schedule.Task;
import lombok.Generated;
import org.jetbrains.annotations.Nullable;

public class NotifiableManaContainer extends NotifiableRecipeHandlerTrait implements IManaContainer {
    private final IIWirelessInteractor.NetCache<ManaDistributorMachine> ㅤࣦࣵࣥ = new IIWirelessInteractor.NetCache<>();
    @Nullable
    private Task ㅤࣺ࣬ࣾ;
    @SaveToDisk(defaultValue = "0")
    private long currentMana;
    private boolean ㅤ࣮࣭ࣺ;
    private final IO ㅤࣦࣨࣻ;
    private final long ㅤ࣯ࣴ࣪;
    private final long ㅤࣱࣳࣥ;

    public NotifiableManaContainer(MetaMachine var1, IO var2, long var3) {
        super(var1);
        this.ㅤࣦࣨࣻ = var2;
        this.ㅤ࣯ࣴ࣪ = var3;
        this.ㅤࣱࣳࣥ = var2 != IO.NONE ? var3 : 0L;
    }

    public NotifiableManaContainer(MetaMachine var1, IO var2, long var3, long var5) {
        super(var1);
        this.ㅤࣦࣨࣻ = var2;
        this.ㅤ࣯ࣴ࣪ = var3;
        this.ㅤࣱࣳࣥ = var5;
    }

    public void onMachineLoad() {
        super.onMachineLoad();
        this.ㅤࣺ࣬ࣾ = this.getMachine().subscribeServerTick(this.ㅤࣺ࣬ࣾ, this::ㅤࣺ࣬ࣾ, 20);
    }

    public void onMachineUnLoad() {
        super.onMachineUnLoad();
        this.removeNetMachineCache();
        if (this.ㅤࣺ࣬ࣾ != null) {
            this.ㅤࣺ࣬ࣾ.cancel();
            this.ㅤࣺ࣬ࣾ = null;
        }
    }

    void ㅤࣺ࣬ࣾ() {
        MetaMachine var2 = this.machine;
        IControllable var1;
        if (!(this.machine instanceof IControllable) || (var1 = (IControllable)var2).isWorkingEnabled()) {
            if ((var1 = this.getNetMachine()) != null) {
                long var7;
                if ((var7 = this.ㅤࣦࣵࣥ()) > 0L) {
                    long var4;
                    if ((var4 = var1.removeMana(var7, 20, false)) > 0L) {
                        this.currentMana += var4;
                        this.notifyListeners();
                    }
                }
            }
        }
    }

    protected long ㅤࣦࣵࣥ() {
        return this.ㅤ࣯ࣴ࣪ - this.currentMana;
    }

    @Override
    public boolean acceptDistributor() {
        return this.ㅤ࣮࣭ࣺ;
    }

    @Override
    public void setCurrentMana(long var1) {
        if (this.currentMana != var1) {
            this.currentMana = var1;
            this.notifyListeners();
        }
    }

    @Generated
    @Override
    public IIWirelessInteractor.NetCache<ManaDistributorMachine> getNetCache() {
        return this.ㅤࣦࣵࣥ;
    }

    @Generated
    @Override
    public long getCurrentMana() {
        return this.currentMana;
    }

    @Generated
    public void setAcceptDistributor(boolean var1) {
        this.ㅤ࣮࣭ࣺ = var1;
    }

    @Generated
    public IO getHandlerIO() {
        return this.ㅤࣦࣨࣻ;
    }

    @Generated
    @Override
    public long getMaxMana() {
        return this.ㅤ࣯ࣴ࣪;
    }

    @Generated
    @Override
    public long getMaxIORate() {
        return this.ㅤࣱࣳࣥ;
    }
}
