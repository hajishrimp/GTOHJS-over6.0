package com.gtolib.api.machine.heat;

import com.gregtechceu.gtceu.api.blockentity.GTBlockEntity;
import com.gregtechceu.gtceu.api.blockentity.MetaMachineBlockEntity;
import com.gregtechceu.gtceu.api.machine.MetaMachine;
import com.gregtechceu.gtceu.api.machine.feature.multiblock.IMultiController;
import com.gto.datasynclib.annotations.SaveToDisk;
import com.gtolib.api.machine.feature.IWorkInSpaceMachine;
import lombok.Generated;
import net.minecraft.server.level.ServerLevel;
import org.jetbrains.annotations.NotNull;

public abstract sealed class SolarHeatHandler extends HeatHandler permits SolarHeatHandler.ㅤ࣯ࣩࣥ, SolarHeatHandler.MultiblockSolarHeatHandler {
    public static final long ㅤ࣭ࣩࣶ = 4000L;
    public static final double ㅤࣹࣦ࣪ = 0.5;
    public static final double ㅤࣲࣶࣥ = 1.2;
    public static final double ㅤࣩࣴࣻ = 0.01;

    public SolarHeatHandler(GTBlockEntity var1) {
        this(var1, 4000L, 0.5, 1.2, 0.01);
    }

    public SolarHeatHandler(GTBlockEntity var1, long var2, double var4, double var6, double var8) {
        super(var1, var2, var4, var6, var8);
    }

    @Override
    protected void ㅤࣦࣨࣻ() {
        super.ㅤࣦࣨࣻ();
        if (!this.ㅤࣺ࣬ࣾ.remove) {
            MetaMachine var1 = ((MetaMachineBlockEntity)this.ㅤࣺ࣬ࣾ).metaMachine;
            if (((MetaMachineBlockEntity)this.ㅤࣺ࣬ࣾ).metaMachine instanceof IWorkInSpaceMachine) {
                IWorkInSpaceMachine var2;
                (var2 = (IWorkInSpaceMachine)var1).getRecipeLogic().updateTickSubscription();
            }
        }
    }

    public static final class MultiblockSolarHeatHandler extends SolarHeatHandler {
        @SaveToDisk(defaultValue = "0.501")
        private double heatCapacity = 0.501;
        @SaveToDisk(defaultValue = "7.2")
        private double transferRate = 7.2;
        @NotNull
        private final IMultiController ㅤ࣮ࣽࣨ;

        public MultiblockSolarHeatHandler(GTBlockEntity var1) {
            super(var1);
            this.setAllowExplosion(false);
            this.ㅤ࣮ࣽࣨ = (IMultiController)((MetaMachineBlockEntity)var1).metaMachine;
        }

        @Override
        protected boolean ㅤࣱࣳࣥ() {
            return true;
        }

        @Override
        public double transferHeatToAdjacent(int var1) {
            return this.ㅤࣦࣵࣥ(this.ㅤ࣮ࣽࣨ, var1);
        }

        public void updateSolarDimensions(int var1, int var2, int var3) {
            double var4 = this.getTemperature();
            this.heatCapacity = 0.5 + 0.001 * var1 * var2 * var3;
            this.transferRate = 2.4 * ((double)var1 * var2 + (double)var1 * var3 + (double)var2 * var3);
            this.setCurrentHeat((long)(var4 * this.heatCapacity));
            this.ㅤࣺ࣬ࣾ.setChanged();
            if (this.ㅤ࣮ࣽࣨ.isFormed() && this.ㅤࣺ࣬ࣾ.getLevel() instanceof ServerLevel) {
                this.ㅤ࣯ࣴ࣪();
            }
        }

        @Override
        public double getCooldownRate() {
            return this.ㅤ࣮ࣽࣨ.isFormed() ? 0.01 : 0.0;
        }

        @Generated
        @Override
        public double getHeatCapacity() {
            return this.heatCapacity;
        }

        @Generated
        public double ㅤࣲࣦࣻ() {
            return this.transferRate;
        }
    }

    public static final class ㅤ࣯ࣩࣥ extends SolarHeatHandler {
        public ㅤ࣯ࣩࣥ(GTBlockEntity var1) {
            super(var1, 4000L, 0.5, 1.2, 0.01);
            this.setSideIOCondition(var0 -> true);
        }
    }
}
