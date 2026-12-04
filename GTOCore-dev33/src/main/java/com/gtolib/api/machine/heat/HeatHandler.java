package com.gtolib.api.machine.heat;

import com.gregtechceu.gtceu.api.blockentity.GTBlockEntity;
import com.gregtechceu.gtceu.api.blockentity.MetaMachineBlockEntity;
import com.gregtechceu.gtceu.api.capability.GTCapabilityHelper;
import com.gregtechceu.gtceu.api.machine.MetaMachine;
import com.gregtechceu.gtceu.api.machine.feature.IExplosionMachine;
import com.gregtechceu.gtceu.api.machine.feature.multiblock.IMultiController;
import com.gregtechceu.gtceu.api.misc.TickTimeMonitor;
import com.gregtechceu.gtceu.utils.GTUtil;
import com.gto.datasynclib.FieldDataManager;
import com.gto.datasynclib.IFieldDataHolder;
import com.gto.datasynclib.LazyFieldDataManager;
import com.gto.datasynclib.annotations.SaveToDisk;
import com.gto.datasynclib.annotations.SyncToClient;
import com.gtocore.common.data.GTOTickTimeMonitors;
import com.gtolib.ㅤࣴࣴࣧ;
import com.gtolib.api.capability.IHeatContainer;
import com.gtolib.api.machine.heat.feature.IHeatContainerMachine;
import com.lowdragmc.lowdraglib.syncdata.ISubscription;
import com.suried.gtoutils.schedule.Schedulers;
import com.suried.gtoutils.schedule.Task;
import java.util.ArrayList;
import java.util.List;
import java.util.function.BooleanSupplier;
import java.util.function.Predicate;
import lombok.Generated;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

public class HeatHandler implements IFieldDataHolder, IHeatContainer {
    public static final BooleanSupplier ㅤࣦࣵࣥ = () -> true;
    private final LazyFieldDataManager ㅤ࣭ࣩࣶ = new LazyFieldDataManager(this);
    protected final GTBlockEntity ㅤࣺ࣬ࣾ;
    private TickTimeMonitor ㅤࣹࣦ࣪;
    public final long ㅤ࣮࣭ࣺ;
    public final double heatCapacity;
    public final double ㅤ࣯ࣴ࣪;
    public final double ㅤࣱࣳࣥ;
    private double ㅤࣲࣶࣥ = 1.0;
    public long maxHeat;
    @SyncToClient
    public double ambientTemperature;
    @SaveToDisk(defaultValue = "0")
    @SyncToClient(scheduleUpdate = true)
    public long currentHeat;
    public Predicate<Direction> ㅤࣹࣳࣷ = GTUtil.NEGATIVE;
    @SaveToDisk(defaultValue = "0")
    public double coolDownRemaining;
    @SaveToDisk(defaultValue = "false")
    private boolean heatInitialized;
    protected int ㅤࣲ࣯ࣣ;
    @Nullable
    protected Task ㅤࣲࣦࣻ;
    protected final List<Runnable> ㅤ࣭ࣤࣳ = new ArrayList<>();
    protected boolean ㅤࣰࣥࣳ = true;
    private boolean ㅤࣩࣴࣻ = true;

    public HeatHandler(GTBlockEntity var1, long var2, double var4, double var6, double var8) {
        this.ㅤࣺ࣬ࣾ = var1;
        this.ㅤ࣮࣭ࣺ = var2;
        this.heatCapacity = var4;
        this.ㅤ࣯ࣴ࣪ = var6;
        this.ㅤࣱࣳࣥ = var8;
        this.ambientTemperature = 293.15;
        this.currentHeat = 0L;
        this.maxHeat = (long)(var2 * var4);
    }

    public final void ㅤࣦࣵࣥ(double var1) {
        this.ㅤࣲࣶࣥ = Math.clamp(var1, 0.0, 1.0);
        this.coolDownRemaining = 0.0;
    }

    public void onLoad() {
        this.ㅤࣰࣥࣳ = true;
        Level var1;
        if ((var1 = this.ㅤࣺ࣬ࣾ.getLevel()) instanceof ServerLevel) {
            ServerLevel var2 = (ServerLevel)var1;
            this.ambientTemperature = ㅤࣴࣴࣧ.ㅤࣦࣵࣥ(var2, this.ㅤࣺ࣬ࣾ.getBlockPos());
            this.maxHeat = (long)(this.ㅤ࣮࣭ࣺ * this.heatCapacity);
            if (!this.heatInitialized) {
                if (this.currentHeat == 0L) {
                    this.currentHeat = Math.max(0L, Math.round(293.15 * this.getHeatCapacity()));
                }

                this.heatInitialized = true;
            }

            if (this.currentHeat > 0L) {
                this.ㅤ࣯ࣴ࣪();
            }
        }
    }

    public void onUnLoad() {
        this.ㅤࣥࣼࣷ();
        this.ㅤࣰࣥࣳ = true;
    }

    protected void ㅤ࣮࣭ࣺ() {
        if (this.ㅤࣩࣴࣻ) {
            GTBlockEntity var2 = this.ㅤࣺ࣬ࣾ;
            MetaMachineBlockEntity var1;
            MetaMachine var4;
            if (this.ㅤࣺ࣬ࣾ instanceof MetaMachineBlockEntity && (var4 = (var1 = (MetaMachineBlockEntity)var2).metaMachine) instanceof IExplosionMachine) {
                IExplosionMachine var3 = (IExplosionMachine)var4;
                Level var5;
                if ((var5 = this.ㅤࣺ࣬ࣾ.getLevel()) instanceof ServerLevel) {
                    ServerLevel var6;
                    Schedulers.of(var6 = (ServerLevel)var5).schedule(() -> var3.doExplosion(3.0F));
                }
            }
        }
    }

    protected void ㅤࣦࣨࣻ() {
        this.ㅤࣰࣥࣳ = true;
        if (!this.ㅤࣺ࣬ࣾ.remove) {
            this.ㅤ࣭ࣤࣳ.forEach(Runnable::run);
            this.ㅤࣺ࣬ࣾ.setChanged();
            if (this.currentHeat > 0L) {
                this.ㅤ࣯ࣴ࣪();
            }
        }
    }

    public final void ㅤ࣯ࣴ࣪() {
        if (this.ㅤࣹࣦ࣪ == null) {
            this.ㅤࣹࣦ࣪ = this.ㅤࣺ࣬ࣾ.monitorTick(GTOTickTimeMonitors.HEAT_CONDUCTION, this::ㅤࣲࣦࣻ);
        }

        this.ㅤࣲࣦࣻ = this.ㅤࣺ࣬ࣾ.subscribeServerTick(this.ㅤࣲࣦࣻ, this.ㅤࣹࣦ࣪, 20);
    }

    private void ㅤࣲࣦࣻ() {
        if (this.transferHeatToAdjacent(20) == 0.0 && !this.ㅤࣱࣳࣥ()) {
            this.ㅤࣥࣼࣷ();
        }
    }

    protected boolean ㅤࣱࣳࣥ() {
        return false;
    }

    public final void ㅤࣥࣼࣷ() {
        if (this.ㅤࣲࣦࣻ != null) {
            this.ㅤࣲࣦࣻ.cancel();
            this.ㅤࣲࣦࣻ = null;
        }
    }

    public final ISubscription addChangedListener(Runnable var1) {
        this.ㅤ࣭ࣤࣳ.add(var1);
        return () -> this.ㅤ࣭ࣤࣳ.remove(var1);
    }

    public final void ㅤࣹࣳࣷ() {
        Level var1;
        if (this.ㅤࣰࣥࣳ && !this.ㅤࣺ࣬ࣾ.remove && (var1 = this.ㅤࣺ࣬ࣾ.getLevel()) instanceof ServerLevel) {
            ServerLevel var2 = (ServerLevel)var1;
            this.ㅤࣰࣥࣳ = false;
            Schedulers.of(var2).schedule(this::ㅤࣦࣨࣻ);
        }
    }

    @Override
    public final boolean heatIO(Direction var1) {
        return this.ㅤࣹࣳࣷ.test(var1);
    }

    @Override
    public final void setCurrentHeat(long var1) {
        if (var1 < 0L) {
            var1 = 0L;
        }

        if (var1 != this.currentHeat) {
            this.currentHeat = var1;
            this.ㅤࣹࣳࣷ();
        }
    }

    public final FieldDataManager getFieldDataManager() {
        return this.ㅤ࣭ࣩࣶ.get();
    }

    @Override
    public final double getTemperature() {
        return this.currentHeat / this.getHeatCapacity();
    }

    @Override
    public final long addHeatUnrestricted(long var1, boolean var3) {
        if (var1 <= 0L) {
            return 0L;
        }

        long var4 = this.currentHeat;
        long var6;
        if ((var6 = this.maxHeat - var4) < var1) {
            if (!var3) {
                this.ㅤ࣮࣭ࣺ();
            }

            if (var6 <= 0L) {
                return 0L;
            }

            var1 = var6;
        }

        if (!var3) {
            this.setCurrentHeat(var4 + var1);
        }

        return var1;
    }

    @Override
    public final long removeHeatUnrestricted(long var1, boolean var3) {
        if (var1 <= 0L) {
            return 0L;
        }

        long var4 = this.currentHeat;
        if (this.currentHeat <= 0L) {
            return 0L;
        }

        long var6 = Math.min(var1, var4);
        if (!var3) {
            this.setCurrentHeat(var4 - var6);
        }

        return var6;
    }

    @Override
    public final long addHeat(long var1, int var3, boolean var4) {
        long var5 = (long)(this.getBaseTransferRate() * var3);
        long var7;
        if ((var7 = Math.min(var1, var5)) <= 0L) {
            return 0L;
        }

        long var9 = this.currentHeat;
        long var11;
        if ((var11 = this.maxHeat - var9) < var7) {
            if (!var4) {
                this.ㅤ࣮࣭ࣺ();
            }

            if (var11 <= 0L) {
                return 0L;
            }

            var7 = var11;
        }

        if (!var4) {
            this.setCurrentHeat(var9 + var7);
        }

        return var7;
    }

    @Override
    public final long removeHeat(long var1, int var3, boolean var4) {
        long var5 = this.currentHeat;
        if (this.currentHeat <= 0L) {
            return 0L;
        }

        long var7 = (long)(this.getBaseTransferRate() * var3);
        long var9;
        if ((var9 = Math.min(var5, Math.min(var1, var7))) <= 0L) {
            return 0L;
        }

        if (!var4) {
            this.setCurrentHeat(var5 - var9);
        }

        return var9;
    }

    @Override
    public double transferHeatToAdjacent(int var1) {
        long var2 = this.currentHeat;
        if (this.currentHeat <= 0L && this.ambientTemperature <= 0.0) {
            return 0.0;
        }

        double var6 = this.getTemperature() - this.ambientTemperature;
        double var8 = 0.0;
        if (var6 != 0.0) {
            if (this.coolDownRemaining > 0.0 != var6 > 0.0) {
                this.coolDownRemaining = 0.0;
            }

            double var12 = Math.abs(this.coolDownRemaining) + this.getCooldownRate() * this.ㅤࣲࣶࣥ * Math.sqrt(Math.abs(var6)) * var1;
            long var14;
            if ((var14 = (long)Math.ceil(Math.abs(var6) * this.getHeatCapacity() - 0.5)) <= 0L) {
                this.coolDownRemaining = 0.0;
                var8 = var12;
            } else if (var12 < 1.0) {
                this.coolDownRemaining = var6 > 0.0 ? var12 : -var12;
                var8 = var12;
            } else {
                this.coolDownRemaining = 0.0;
                long var10 = Math.min((long)var12, var14);
                if (var6 > 0.0) {
                    var10 = Math.min(var2, var10);
                    var2 -= var10;
                } else {
                    long var16;
                    if ((var16 = this.maxHeat - var2) < var10) {
                        this.ㅤ࣮࣭ࣺ();
                        var10 = Math.max(0L, var16);
                    }

                    var2 += var10;
                }

                var8 = var10;
            }
        } else {
            this.coolDownRemaining = 0.0;
        }

        double var4 = var2 / this.getHeatCapacity();
        int var19 = this.ㅤࣲ࣯ࣣ++;

        for (int var13 = 0; var13 < 6; var13++) {
            Direction var20 = GTUtil.DIRECTIONS[(var13 + var19) % 6];
            IHeatContainer var15;
            long var18;
            if (this.ㅤࣹࣳࣷ.test(var20)
                && (
                        var15 = (IHeatContainer)GTCapabilityHelper.getBlockEntityGTCapability(
                            IHeatContainer.class, this.ㅤࣺ࣬ࣾ.getNeighborBlockEntity(var20), var20.getOpposite()
                        )
                    )
                    != null
                && (var18 = var15.acceptHeatFromNetwork(this, var20.getOpposite(), var2, var4, this.getHeatCapacity(), this.getBaseTransferRate(), var1)) != 0L
                )
             {
                var8 += var18;
                if ((var2 -= var18) <= 0L) {
                    break;
                }

                var4 = var2 / this.getHeatCapacity();
            }
        }

        this.setCurrentHeat(var2);
        return var8;
    }

    protected final double ㅤࣦࣵࣥ(IMultiController var1, int var2) {
        if (!var1.isFormed()) {
            return 0.0;
        }

        double var3 = 0.0;
        IHeatContainerMachine[] var8;
        int var5 = (var8 = (IHeatContainerMachine[])var1.getParts(IHeatContainerMachine.class)).length;

        for (int var6 = 0; var6 < var5; var6++) {
            IHeatContainerMachine var7 = var8[var6];
            var3 += this.ㅤࣦࣵࣥ(var7.getHeatContainer(), var2);
        }

        return var3;
    }

    protected final long ㅤࣦࣵࣥ(IHeatContainer var1, int var2) {
        if (var1 == this) {
            return 0L;
        }

        double var3 = this.getTemperature();
        double var5 = var1.getTemperature();
        if (var3 == var5) {
            return 0L;
        }

        IHeatContainer var7;
        double var8;
        if (var3 > var5) {
            var7 = this;
            var8 = var3 - var5;
        } else {
            var7 = var1;
            var1 = this;
            var8 = var5 - var3;
        }

        double var10 = var7.getHeatCapacity();
        double var12 = var1.getHeatCapacity();
        if (!(var10 <= 0.0) && !(var12 <= 0.0)) {
            long var14;
            if ((
                    var14 = Math.min(
                        var7.getCurrentHeat(),
                        Math.min(ㅤࣦࣵࣥ(var10, var12, var8), (long)(Math.min(var7.getBaseTransferRate(), var1.getBaseTransferRate()) * var8 * var2))
                    )
                )
                <= 0L) {
                return 0L;
            }

            long var16;
            if ((var16 = var7.removeHeatUnrestricted(var14, false)) <= 0L) {
                return 0L;
            }

            long var18;
            if ((var18 = var1.addHeatUnrestricted(var16, false)) < var16) {
                var7.addHeatUnrestricted(var16 - var18, false);
            }

            return var18;
        } else {
            return 0L;
        }
    }

    @Override
    public long acceptHeatFromNetwork(Object var1, Direction var2, long var3, double var5, double var7, double var9, int var11) {
        double var12;
        if ((var12 = var5 - this.getTemperature()) <= 0.0) {
            return 0L;
        }

        if (!this.ㅤࣹࣳࣷ.test(var2)) {
            return 0L;
        }

        long var14;
        if ((var14 = Math.min(var3, Math.min(ㅤࣦࣵࣥ(this.getHeatCapacity(), var7, var12), (long)(Math.min(this.getBaseTransferRate(), var9) * var12 * var11))))
            <= 0L) {
            return 0L;
        }

        long var16 = this.currentHeat;
        long var18;
        if ((var18 = this.maxHeat - var16) < var14) {
            this.ㅤ࣮࣭ࣺ();
            if (var18 <= 0L) {
                return 0L;
            }

            var14 = var18;
        }

        this.setCurrentHeat(var16 + var14);
        return var14;
    }

    private static long ㅤࣦࣵࣥ(double var0, double var2, double var4) {
        return (long)(var4 * var0 * var2 / (var0 + var2));
    }

    @Override
    public final int getSignal() {
        return this.getMaxTemperature() <= 0L ? 0 : (int)Math.min(15.0, 15.0 * this.getTemperature() / this.getMaxTemperature());
    }

    @Override
    public Component getDisplayName() {
        return this.ㅤࣺ࣬ࣾ.getBlockState().getBlock().getName();
    }

    @Generated
    @Override
    public long getMaxTemperature() {
        return this.ㅤ࣮࣭ࣺ;
    }

    @Generated
    @Override
    public double getHeatCapacity() {
        return this.heatCapacity;
    }

    @Generated
    @Override
    public double getBaseTransferRate() {
        return this.ㅤ࣯ࣴ࣪;
    }

    @Generated
    @Override
    public double getCooldownRate() {
        return this.ㅤࣱࣳࣥ;
    }

    @Generated
    @Override
    public long getMaxHeat() {
        return this.maxHeat;
    }

    @Generated
    @Override
    public double getAmbientTemperature() {
        return this.ambientTemperature;
    }

    @Generated
    @Override
    public long getCurrentHeat() {
        return this.currentHeat;
    }

    @Generated
    public void setSideIOCondition(Predicate<Direction> var1) {
        this.ㅤࣹࣳࣷ = var1;
    }

    @Generated
    public boolean ㅤࣲ࣯ࣣ() {
        return this.ㅤࣩࣴࣻ;
    }

    @Generated
    public void setAllowExplosion(boolean var1) {
        this.ㅤࣩࣴࣻ = var1;
    }
}
