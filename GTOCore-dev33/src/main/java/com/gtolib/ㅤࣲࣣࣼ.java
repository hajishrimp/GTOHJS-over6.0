package com.gtolib;

import com.gregtechceu.gtceu.api.capability.IControllable;
import com.gregtechceu.gtceu.api.capability.IEnergyContainer;
import com.gregtechceu.gtceu.api.machine.MetaMachine;
import com.gregtechceu.gtceu.api.machine.feature.ITieredMachine;
import com.gregtechceu.gtceu.api.machine.trait.NotifiableRecipeHandlerTrait;
import com.gregtechceu.gtceu.api.recipe.handler.IO;
import com.gto.datasynclib.annotations.SaveToDisk;
import com.gtolib.api.wireless.energy.EnergyPort;
import com.gtolib.api.wireless.energy.PortKind;
import lombok.Generated;
import net.minecraft.core.Direction;

public final class ㅤࣲࣣࣼ extends NotifiableRecipeHandlerTrait implements IEnergyContainer {
    @SaveToDisk(defaultValue = "0")
    private long energyStored;
    @SaveToDisk(defaultValue = "2")
    private int priority = 2;
    private final long ㅤࣦࣵࣥ;
    private final long ㅤࣺ࣬ࣾ;
    private final long ㅤ࣮࣭ࣺ;
    private final long ㅤࣦࣨࣻ;
    private final long ㅤ࣯ࣴ࣪;
    private final long ㅤࣱࣳࣥ;
    private final IO ㅤࣥࣼࣷ;
    private final int ㅤࣹࣳࣷ;
    private final EnergyPort ㅤࣲ࣯ࣣ;

    private ㅤࣲࣣࣼ(MetaMachine var1, long var2, long var4, long var6, long var8, long var10) {
        super(var1);
        this.ㅤࣦࣵࣥ = var2;
        this.ㅤࣺ࣬ࣾ = var2 >> 1;
        this.ㅤ࣮࣭ࣺ = var4;
        this.ㅤࣦࣨࣻ = var6;
        this.ㅤ࣯ࣴ࣪ = var8;
        this.ㅤࣱࣳࣥ = var10;
        this.ㅤࣥࣼࣷ = var4 > 0L ? IO.IN : IO.OUT;
        this.ㅤࣹࣳࣷ = EnergyPort.ㅤࣦࣵࣥ(var2, this.ㅤࣥࣼࣷ == IO.IN ? var4 * var6 : var8 * var10);
        this.ㅤࣲ࣯ࣣ = new EnergyPort(PortKind.HATCH, var1, ((ITieredMachine)var1).getTier());
        this.ㅤࣲ࣯ࣣ.ㅤࣦࣵࣥ(this::ㅤࣦࣵࣥ);
    }

    public static ㅤࣲࣣࣼ ㅤࣦࣵࣥ(MetaMachine var0, long var1, long var3, long var5) {
        return new ㅤࣲࣣࣼ(var0, var1, 0L, 0L, var3, var5);
    }

    public static ㅤࣲࣣࣼ ㅤࣺ࣬ࣾ(MetaMachine var0, long var1, long var3, long var5) {
        return new ㅤࣲࣣࣼ(var0, var1, var3, var5, 0L, 0L);
    }

    public void setPriority(int var1) {
        this.priority = this.ㅤࣲ࣯ࣣ.ㅤࣦࣵࣥ(var1);
    }

    public void onMachineLoad() {
        super.onMachineLoad();
        if (!this.machine.isRemote()) {
            this.ㅤࣲ࣯ࣣ.ㅤࣺ࣬ࣾ(this.priority);
        }
    }

    public void onMachineUnLoad() {
        super.onMachineUnLoad();
        if (!this.machine.isRemote()) {
            this.ㅤࣲ࣯ࣣ.release();
        }
    }

    public long changeEnergy(long var1) {
        if (var1 == 0L) {
            return 0L;
        }

        long var3 = var1 > 0L ? Math.min(var1, this.ㅤࣦࣵࣥ - this.energyStored) : Math.max(var1, -this.energyStored);
        this.energyStored += var3;
        if (this.ㅤࣥࣼࣷ == IO.IN ? this.energyStored < this.ㅤࣺ࣬ࣾ : this.energyStored > this.ㅤࣺ࣬ࣾ) {
            this.ㅤࣲ࣯ࣣ.ㅤࣱࣳࣥ();
        }

        return var3;
    }

    private int ㅤࣦࣵࣥ(EnergyPort var1) {
        if (!((IControllable)this.machine).isWorkingEnabled()) {
            return 20;
        }

        if (this.ㅤࣥࣼࣷ == IO.IN) {
            long var6;
            if ((var6 = this.ㅤࣦࣵࣥ - this.energyStored) <= 0L) {
                return 0;
            }

            long var4;
            if ((var4 = var1.ㅤࣺ࣬ࣾ(var6)) > 0L) {
                this.energyStored += var4;
                this.notifyListeners();
            }

            return this.ㅤࣹࣳࣷ;
        } else {
            if (this.energyStored <= 0L) {
                return 0;
            }

            long var2;
            if ((var2 = var1.ㅤ࣮࣭ࣺ(this.energyStored)) > 0L) {
                this.energyStored -= var2;
                this.notifyListeners();
            }

            return this.ㅤࣹࣳࣷ;
        }
    }

    public long acceptEnergyFromNetwork(Object var1, Direction var2, long var3, long var5) {
        return 0L;
    }

    public boolean inputsEnergy(Direction var1) {
        return false;
    }

    public long getEnergyStored() {
        return this.energyStored;
    }

    public long getEnergyCapacity() {
        return this.ㅤࣦࣵࣥ;
    }

    public long getInputVoltage() {
        return this.ㅤ࣮࣭ࣺ;
    }

    public long getInputAmperage() {
        return this.ㅤࣦࣨࣻ;
    }

    public long getOutputVoltage() {
        return this.ㅤ࣯ࣴ࣪;
    }

    public long getOutputAmperage() {
        return this.ㅤࣱࣳࣥ;
    }

    public IO getHandlerIO() {
        return this.ㅤࣥࣼࣷ;
    }

    @Generated
    public int getPriority() {
        return this.priority;
    }

    @Generated
    public EnergyPort ㅤࣦࣵࣥ() {
        return this.ㅤࣲ࣯ࣣ;
    }
}
