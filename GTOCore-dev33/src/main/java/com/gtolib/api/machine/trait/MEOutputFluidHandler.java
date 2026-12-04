package com.gtolib.api.machine.trait;

import appeng.api.config.Actionable;
import appeng.api.networking.IGrid;
import appeng.api.networking.security.IActionSource;
import appeng.api.stacks.AEFluidKey;
import appeng.api.stacks.AEKey;
import appeng.api.stacks.AEKeyType;
import appeng.api.stacks.AEKeyTypes;
import appeng.api.storage.MEStorage;
import com.gregtechceu.gtceu.api.machine.MetaMachine;
import com.gregtechceu.gtceu.api.machine.trait.NotifiableRecipeHandlerTrait;
import com.gregtechceu.gtceu.api.misc.TickTimeMonitor;
import com.gregtechceu.gtceu.api.recipe.handler.IO;
import com.gregtechceu.gtceu.api.recipe.handler.PlanScratch;
import com.gregtechceu.gtceu.api.transfer.key.IKeyHandler;
import com.gregtechceu.gtceu.integration.ae2.utils.KeyStorage;
import com.gto.ae.helpers.facility_management.WorkingStatus;
import com.gtocore.common.data.GTOTickTimeMonitors;
import com.gtocore.common.machine.multiblock.part.ae.StatusTrackedMEPartMachine;
import com.gtocore.config.GTOConfig;
import com.lowdragmc.lowdraglib.syncdata.ISubscription;
import com.suried.gtoutils.schedule.Schedulers;
import com.suried.gtoutils.schedule.Task;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

public final class MEOutputFluidHandler extends NotifiableRecipeHandlerTrait implements IKeyHandler<AEFluidKey> {
    private Task ㅤࣦࣵࣥ;
    public final StatusTrackedMEPartMachine ㅤࣺ࣬ࣾ;
    private final KeyStorage ㅤ࣮࣭ࣺ;
    private TickTimeMonitor ㅤࣦࣨࣻ;

    public MEOutputFluidHandler(MetaMachine var1, KeyStorage var2) {
        super(var1);
        this.ㅤࣺ࣬ࣾ = (StatusTrackedMEPartMachine)var1;
        this.ㅤ࣮࣭ࣺ = var2;
    }

    private TickTimeMonitor ㅤࣺ࣬ࣾ() {
        if (this.ㅤࣦࣨࣻ == null) {
            this.ㅤࣦࣨࣻ = this.getMachine().holder.monitorTick(GTOTickTimeMonitors.ME_OUTPUT_FLUID, this::ㅤ࣮࣭ࣺ);
        }

        return this.ㅤࣦࣨࣻ;
    }

    public void updateAutoOutputSubscription() {
        if (this.ㅤࣺ࣬ࣾ.isWorkingEnabled() && this.ㅤࣺ࣬ࣾ.isOnline()) {
            this.ㅤࣦࣵࣥ = this.getMachine().subscribeServerTick(this.ㅤࣦࣵࣥ, this.ㅤࣺ࣬ࣾ(), GTOConfig.INSTANCE.gamePlay.meOutputTransferInterval);
        } else {
            if (this.ㅤࣦࣵࣥ != null) {
                this.ㅤࣺ࣬ࣾ.setStatus(WorkingStatus.IDLE);
                this.ㅤࣦࣵࣥ.cancel();
                this.ㅤࣦࣵࣥ = null;
            }
        }
    }

    public IO getHandlerIO() {
        return IO.OUT;
    }

    public ISubscription addChangedListener(Runnable var1) {
        return () -> {};
    }

    public void onMachineLoad() {
        super.onMachineLoad();
        Level var1;
        if ((var1 = this.ㅤࣺ࣬ࣾ.getLevel()) instanceof ServerLevel) {
            ServerLevel var2;
            Schedulers.of(var2 = (ServerLevel)var1).schedule(this::updateAutoOutputSubscription);
        }
    }

    public void onMachineUnLoad() {
        super.onMachineUnLoad();
        if (this.ㅤࣦࣵࣥ != null) {
            this.ㅤࣦࣵࣥ.cancel();
            this.ㅤࣦࣵࣥ = null;
        }
    }

    private void ㅤ࣮࣭ࣺ() {
        this.ㅤࣦࣵࣥ.setPeriod(GTOConfig.INSTANCE.gamePlay.meOutputTransferInterval);
        final IGrid var1;
        if (this.ㅤࣺ࣬ࣾ.isWorkingEnabled() && !this.ㅤ࣮࣭ࣺ.isEmpty() && this.ㅤࣺ࣬ࣾ.updateMEStatus() && (var1 = this.ㅤࣺ࣬ࣾ.getMainNode().getGrid()) != null) {
            this.ㅤ࣮࣭ࣺ.insertInventory(new MEStorage() {
                public Component getDescription() {
                    return null;
                }

                public boolean supportsKeyType(AEKeyType<?> var1x) {
                    return AEKeyTypes.FLUIDS == var1x;
                }

                public int operationTime() {
                    return 1;
                }

                public long insert(AEKey var1x, long var2, Actionable var4, IActionSource var5) {
                    long var6 = var1.getStorageService().getInventory().insert(var1x, var2, var4, var5);
                    MEOutputFluidHandler.this.ㅤࣺ࣬ࣾ.getThroughputCounter().add(var1x, var6);
                    return var6;
                }
            }, this.ㅤࣺ࣬ࣾ.getActionSource());
        }

        this.ㅤࣺ࣬ࣾ.setStatus(this.ㅤࣺ࣬ࣾ.getThroughputCounter().map.isEmpty() ? WorkingStatus.IDLE : WorkingStatus.WORKING);
        this.ㅤࣺ࣬ࣾ.getThroughputCounter().tickRefresh();
    }

    public boolean handlesFluids() {
        return true;
    }

    public boolean isInfiniteCapacity(AEKeyType var1) {
        return true;
    }

    public long reserveOutput(PlanScratch var1, int var2, AEKeyType var3, int var4, AEKey var5, long var6) {
        return var6;
    }

    public long insertOutput(AEKeyType var1, AEKey var2, long var3) {
        this.ㅤ࣮࣭ࣺ.storage.insert(var2, var3);
        return var3;
    }

    public AEKeyType keyType() {
        return AEKeyTypes.FLUIDS;
    }

    public int size() {
        return 1;
    }

    @Nullable
    public AEFluidKey ㅤࣦࣵࣥ(int var1) {
        return null;
    }

    public long amountAt(int var1) {
        return 0L;
    }

    public long slotLimit(int var1) {
        return 9223372036854775807L;
    }

    public long ㅤࣦࣵࣥ(int var1, AEFluidKey var2, long var3, boolean var5) {
        return this.ㅤࣦࣵࣥ(var2, var3, var5);
    }

    public long ㅤࣦࣵࣥ(AEFluidKey var1, long var2, boolean var4) {
        if (!var4) {
            this.ㅤ࣮࣭ࣺ.storage.insert(var1, var2);
            this.ㅤࣺ࣬ࣾ.onChanged();
        }

        return var2;
    }

    public long ㅤࣺ࣬ࣾ(int var1, AEFluidKey var2, long var3, boolean var5) {
        return 0L;
    }

    public long ㅤࣺ࣬ࣾ(AEFluidKey var1, long var2, boolean var4) {
        return 0L;
    }

    public boolean isDirectKey() {
        return true;
    }
}
