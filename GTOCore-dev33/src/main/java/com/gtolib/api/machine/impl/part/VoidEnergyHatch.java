package com.gtolib.api.machine.impl.part;

import com.gregtechceu.gtceu.api.GTValues;
import com.gregtechceu.gtceu.api.blockentity.MetaMachineBlockEntity;
import com.gregtechceu.gtceu.api.capability.IEnergyContainer;
import com.gregtechceu.gtceu.api.machine.MetaMachine;
import com.gregtechceu.gtceu.api.machine.feature.IFancyUIMachine;
import com.gregtechceu.gtceu.api.machine.feature.multiblock.IMultiController;
import com.gregtechceu.gtceu.api.machine.multiblock.part.WorkableTieredIOPartMachine;
import com.gregtechceu.gtceu.api.machine.trait.NotifiableRecipeHandlerTrait;
import com.gregtechceu.gtceu.api.recipe.handler.IO;
import com.gregtechceu.gtceu.uipro.elements.Form;
import com.gregtechceu.gtceu.uipro.elements.Stepper;
import com.gregtechceu.gtceu.uipro.elements.Switch;
import com.gto.datasynclib.annotations.SaveToDisk;
import com.lowdragmc.lowdraglib.gui.widget.Widget;
import lombok.Generated;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;

public class VoidEnergyHatch extends WorkableTieredIOPartMachine implements IFancyUIMachine {
    private final VoidEnergyHatch.ㅤࣩࣸࣻ ㅤࣦࣵࣥ;
    @SaveToDisk(defaultValue = "0")
    private int simTier = 0;
    @SaveToDisk(defaultValue = "false")
    private boolean simLaser = false;

    public VoidEnergyHatch(MetaMachineBlockEntity var1) {
        super(var1, 14, IO.OUT);
        this.ㅤࣦࣵࣥ = new VoidEnergyHatch.ㅤࣩࣸࣻ(this);
    }

    public Widget createUIWidget() {
        return Form.page()
            .addChildren(
                new Widget[]{
                    Form.controlRow(
                        Component.translatable("gtceu.creative.energy.voltage"),
                        Stepper.of(50, this::getSimTier, this::ㅤࣦࣵࣥ, 0, GTValues.VNF.length - 1).setFormatter(var0 -> GTValues.VNF[var0]),
                        new Component[0]
                    ),
                    Form.controlRow(Component.translatable("gtceu.part_ability.output_laser"), Switch.of(this::isSimLaser, this::ㅤࣦࣵࣥ), new Component[0])
                }
            );
    }

    private void ㅤࣦࣵࣥ(int var1) {
        this.simTier = var1;
        this.getControllers().forEach(IMultiController::requestCheck);
    }

    private void ㅤࣦࣵࣥ(boolean var1) {
        this.simLaser = var1;
        this.getControllers().forEach(IMultiController::requestCheck);
    }

    @Generated
    public VoidEnergyHatch.ㅤࣩࣸࣻ ㅤࣦࣵࣥ() {
        return this.ㅤࣦࣵࣥ;
    }

    @Generated
    public int getSimTier() {
        return this.simTier;
    }

    @Generated
    public boolean isSimLaser() {
        return this.simLaser;
    }

    static final class ㅤࣩࣸࣻ extends NotifiableRecipeHandlerTrait implements IEnergyContainer {
        public ㅤࣩࣸࣻ(MetaMachine var1) {
            super(var1);
        }

        public long acceptEnergyFromNetwork(Object var1, Direction var2, long var3, long var5) {
            return 0L;
        }

        public boolean inputsEnergy(Direction var1) {
            return false;
        }

        public long changeEnergy(long var1) {
            return var1;
        }

        public long getEnergyStored() {
            return 325L;
        }

        public long getEnergyCapacity() {
            return 9223372036854775807L;
        }

        public long getInputAmperage() {
            return 0L;
        }

        public long getInputVoltage() {
            return 0L;
        }

        public long getOutputAmperage() {
            return 16777216L;
        }

        public long getOutputVoltage() {
            return GTValues.V[14];
        }

        public IO getHandlerIO() {
            return IO.OUT;
        }
    }
}
