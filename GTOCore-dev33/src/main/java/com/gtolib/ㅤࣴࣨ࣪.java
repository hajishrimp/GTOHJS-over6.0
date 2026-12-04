package com.gtolib;

import appeng.api.stacks.AEFluidKey;
import appeng.api.stacks.AEItemKey;
import appeng.api.stacks.AEKey;
import com.gregtechceu.gtceu.api.machine.MetaMachine;
import com.gregtechceu.gtceu.api.transfer.key.IKeyHandler;
import com.gregtechceu.gtceu.common.machine.storage.QuantumChestMachine;
import com.gregtechceu.gtceu.common.machine.storage.QuantumTankMachine;
import com.gtolib.api.capability.IIWirelessInteractor;
import com.gtolib.api.capability.ISuperStorage;
import com.gtolib.api.machine.storage.CompartmentStorageMachine;
import java.util.UUID;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

public final class ㅤࣴࣨ࣪ implements IIWirelessInteractor<ㅤࣹࣥࣥ> {
    public final MetaMachine ㅤࣦࣵࣥ;
    private BlockPos ㅤࣺ࣬ࣾ;
    private final IIWirelessInteractor.NetCache<ㅤࣹࣥࣥ> ㅤ࣮࣭ࣺ = new IIWirelessInteractor.NetCache<>();
    private ㅤࣴࣨ࣪.ㅤࣩࣸࣻ[] ㅤࣦࣨࣻ;

    public ㅤࣴࣨ࣪(MetaMachine var1) {
        this.ㅤࣦࣵࣥ = var1;
    }

    public boolean ㅤࣦࣵࣥ(ㅤࣹࣥࣥ var1) {
        return var1.getPos().equals(this.ㅤࣺ࣬ࣾ);
    }

    public boolean ㅤࣺ࣬ࣾ(ㅤࣹࣥࣥ var1) {
        if (this.ㅤࣦࣵࣥ(var1) && var1.ㅤࣦࣵࣥ(this.ㅤࣦࣵࣥ())) {
            return false;
        }

        ㅤࣹࣥࣥ var2;
        if ((var2 = this.ㅤࣦࣨࣻ()) != null) {
            var2.ㅤࣺ࣬ࣾ(this.ㅤࣦࣵࣥ());
        }

        this.ㅤࣺ࣬ࣾ = var1.getPos();
        this.ㅤ࣮࣭ࣺ.ㅤࣦࣵࣥ(var1);
        var1.ㅤࣦࣵࣥ(this);
        this.ㅤࣦࣵࣥ.onChanged();
        return true;
    }

    public void ㅤ࣮࣭ࣺ(ㅤࣹࣥࣥ var1) {
        if (this.ㅤࣦࣵࣥ(var1)) {
            var1.ㅤࣺ࣬ࣾ(this.ㅤࣦࣵࣥ());
            this.ㅤࣺ࣬ࣾ = null;
            this.ㅤ࣮࣭ࣺ.ㅤࣺ࣬ࣾ();
            this.ㅤࣦࣵࣥ.onChanged();
        }
    }

    public BlockPos ㅤࣦࣵࣥ() {
        return this.ㅤࣦࣵࣥ.getPos();
    }

    public void ㅤࣺ࣬ࣾ() {
        if (!this.ㅤࣦࣵࣥ.isRemote()) {
            ㅤࣹࣥࣥ var1;
            if ((var1 = this.ㅤࣦࣨࣻ()) != null) {
                var1.ㅤࣦࣨࣻ(this);
            }
        }
    }

    public void ㅤ࣮࣭ࣺ() {
        ㅤࣹࣥࣥ var1;
        if ((var1 = this.ㅤ࣮࣭ࣺ.ㅤࣦࣵࣥ()) != null) {
            Level var2;
            if ((var2 = this.getLevel()) != null
                && var2.hasChunkAt(this.ㅤࣦࣵࣥ())
                && var2.getBlockState(this.ㅤࣦࣵࣥ()).getBlock() != this.ㅤࣦࣵࣥ.getBlockState().getBlock()) {
                var1.ㅤࣺ࣬ࣾ(this.ㅤࣦࣵࣥ());
            } else {
                var1.ㅤ࣮࣭ࣺ(this);
            }
        }

        this.ㅤ࣮࣭ࣺ.ㅤࣺ࣬ࣾ();
    }

    public void ㅤࣦࣵࣥ(CompoundTag var1) {
        this.ㅤࣺ࣬ࣾ = var1.contains("superStorageController") ? BlockPos.of(var1.getLong("superStorageController")) : null;
        this.ㅤ࣮࣭ࣺ.ㅤࣺ࣬ࣾ();
    }

    public void ㅤࣦࣵࣥ(CompoundTag var1, boolean var2) {
        if (!var2 && this.ㅤࣺ࣬ࣾ != null) {
            var1.putLong("superStorageController", this.ㅤࣺ࣬ࣾ.asLong());
        }
    }

    @Nullable
    public ㅤࣹࣥࣥ ㅤࣦࣨࣻ() {
        ㅤࣹࣥࣥ var1;
        if ((var1 = this.ㅤ࣮࣭ࣺ.ㅤࣦࣵࣥ()) != null && !var1.isRemoved() && this.ㅤࣦࣨࣻ(var1)) {
            return var1;
        }

        this.ㅤ࣮࣭ࣺ.ㅤࣺ࣬ࣾ();
        Level var3 = this.getLevel();
        MetaMachine var2;
        if (this.ㅤࣺ࣬ࣾ != null
            && var3 != null
            && !var3.isClientSide
            && var3.hasChunkAt(this.ㅤࣺ࣬ࣾ)
            && (var2 = MetaMachine.getMachine(var3, this.ㅤࣺ࣬ࣾ)) instanceof ㅤࣹࣥࣥ) {
            var2 = var2;
            if (IIWirelessInteractor.getMachineNet(var3, this.getProviderClass()).contains(var2) && this.ㅤ࣯ࣴ࣪(var2)) {
                this.ㅤ࣮࣭ࣺ.ㅤࣦࣵࣥ(var2);
                var2.ㅤࣺ࣬ࣾ(this);
            }
        }

        return this.ㅤ࣮࣭ࣺ.ㅤࣦࣵࣥ();
    }

    public ㅤࣴࣨ࣪.ㅤࣩࣸࣻ[] ㅤ࣯ࣴ࣪() {
        if (this.ㅤࣦࣨࣻ == null) {
            this.ㅤࣦࣨࣻ = new ㅤࣴࣨ࣪.ㅤࣩࣸࣻ[this.ㅤࣦࣵࣥ instanceof ㅤࣲ࣭࣬ ? 0 : this.ㅤࣱࣳࣥ().size()];

            for (int var1 = 0; var1 < this.ㅤࣦࣨࣻ.length; var1++) {
                this.ㅤࣦࣨࣻ[var1] = new ㅤࣴࣨ࣪.ㅤࣩࣸࣻ(this, var1);
            }
        }

        return this.ㅤࣦࣨࣻ;
    }

    public AEKey ㅤࣦࣵࣥ(int var1) {
        MetaMachine var3 = this.ㅤࣦࣵࣥ;
        if (this.ㅤࣦࣵࣥ instanceof CompartmentStorageMachine) {
            CompartmentStorageMachine var7;
            AEKey var10;
            return (var10 = (var7 = (CompartmentStorageMachine)var3).ㅤࣦࣵࣥ().keyAt(var1)) == null ? var7.ㅤࣦࣵࣥ(var1) : var10;
        } else {
            var3 = this.ㅤࣦࣵࣥ;
            if (this.ㅤࣦࣵࣥ instanceof QuantumChestMachine) {
                AEItemKey var5;
                QuantumChestMachine var6;
                return (var5 = (AEItemKey)(var6 = (QuantumChestMachine)var3).getItemHandlerCap(null, false).keyAt(0)) != null
                    ? var5
                    : AEItemKey.of(var6.getLockedItem());
            } else {
                var3 = this.ㅤࣦࣵࣥ;
                if (this.ㅤࣦࣵࣥ instanceof QuantumTankMachine) {
                    QuantumTankMachine var2;
                    AEFluidKey var4;
                    return (var4 = (AEFluidKey)(var2 = (QuantumTankMachine)var3).getFluidHandlerCap(null, false).keyAt(0)) != null
                        ? var4
                        : AEFluidKey.of(var2.getLockedFluid());
                } else {
                    return null;
                }
            }
        }
    }

    public boolean ㅤࣺ࣬ࣾ(int var1) {
        MetaMachine var2 = this.ㅤࣦࣵࣥ;
        if (this.ㅤࣦࣵࣥ instanceof CompartmentStorageMachine) {
            CompartmentStorageMachine var7;
            return (var7 = (CompartmentStorageMachine)var2).ㅤࣺ࣬ࣾ(var1);
        } else {
            var2 = this.ㅤࣦࣵࣥ;
            if (this.ㅤࣦࣵࣥ instanceof QuantumChestMachine) {
                QuantumChestMachine var4;
                return (var4 = (QuantumChestMachine)var2).isVoiding();
            } else {
                var2 = this.ㅤࣦࣵࣥ;
                QuantumTankMachine var3;
                return this.ㅤࣦࣵࣥ instanceof QuantumTankMachine && (var3 = (QuantumTankMachine)var2).isVoiding();
            }
        }
    }

    public IKeyHandler<?> ㅤࣱࣳࣥ() {
        MetaMachine var1 = this.ㅤࣦࣵࣥ;
        if (this.ㅤࣦࣵࣥ instanceof CompartmentStorageMachine) {
            CompartmentStorageMachine var2;
            return (var2 = (CompartmentStorageMachine)var1).ㅤࣦࣵࣥ();
        } else {
            return this.ㅤࣦࣵࣥ instanceof QuantumChestMachine ? this.ㅤࣦࣵࣥ.getItemHandlerCap(null, false) : this.ㅤࣦࣵࣥ.getFluidHandlerCap(null, false);
        }
    }

    @Override
    public Level getLevel() {
        return this.ㅤࣦࣵࣥ.getLevel();
    }

    @Override
    public UUID getOwnerUUID() {
        return this.ㅤࣦࣵࣥ.getOwnerUUID();
    }

    @Override
    public IIWirelessInteractor.NetCache<ㅤࣹࣥࣥ> getNetCache() {
        return this.ㅤ࣮࣭ࣺ;
    }

    @Override
    public Class<ㅤࣹࣥࣥ> getProviderClass() {
        return ㅤࣹࣥࣥ.class;
    }

    public boolean ㅤࣦࣨࣻ(ㅤࣹࣥࣥ var1) {
        return var1.ㅤࣺ࣬ࣾ() && this.ㅤࣦࣵࣥ(var1) && var1.ㅤࣦࣵࣥ(this.ㅤࣦࣵࣥ());
    }

    public boolean ㅤ࣯ࣴ࣪(ㅤࣹࣥࣥ var1) {
        return this.ㅤࣦࣨࣻ(var1);
    }

    public static ㅤࣴࣨ࣪ ㅤࣦࣵࣥ(MetaMachine var0) {
        if (var0 instanceof ISuperStorage) {
            ISuperStorage var2;
            return (var2 = (ISuperStorage)var0).gtolib$getStorageLink();
        } else {
            ㅤࣲ࣭࣬ var1;
            return var0 instanceof ㅤࣲ࣭࣬ ? (var1 = (ㅤࣲ࣭࣬)var0).ㅤࣦࣵࣥ : null;
        }
    }

    static final class ㅤࣩࣸࣻ {
        final ㅤࣴࣨ࣪ ㅤࣦࣵࣥ;
        final int ㅤࣺ࣬ࣾ;
        AEKey ㅤ࣮࣭ࣺ;

        ㅤࣩࣸࣻ(ㅤࣴࣨ࣪ var1, int var2) {
            this.ㅤࣦࣵࣥ = var1;
            this.ㅤࣺ࣬ࣾ = var2;
            this.ㅤ࣮࣭ࣺ = var1.ㅤࣦࣵࣥ(var2);
        }
    }
}
