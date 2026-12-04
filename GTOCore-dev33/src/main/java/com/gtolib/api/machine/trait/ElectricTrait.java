package com.gtolib.api.machine.trait;

import com.gregtechceu.gtceu.api.capability.IEnergyContainer;
import com.gregtechceu.gtceu.api.machine.MetaMachine;
import com.gregtechceu.gtceu.api.machine.feature.IBufferedEnergyMachine;
import com.gregtechceu.gtceu.api.machine.feature.IElectricMachine;
import com.gregtechceu.gtceu.api.machine.multiblock.WorkableElectricMultiblockMachine;
import com.gregtechceu.gtceu.api.misc.EnergyContainerList;
import com.gregtechceu.gtceu.api.recipe.handler.IO;
import com.gregtechceu.gtceu.api.recipe.handler.IRecipeHandlerHolder;
import com.gregtechceu.gtceu.api.tooltip.ElectricText;
import com.gregtechceu.gtceu.uiwidgets.machine.EnergyBufferView;
import com.gregtechceu.gtceu.uiwidgets.multiblock.MultiblockPage;
import com.gtolib.api.machine.feature.multiblock.IMultiblockTraitHolder;
import java.util.List;
import lombok.Generated;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.HoverEvent;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.HoverEvent.Action;
import org.jetbrains.annotations.NotNull;

public class ElectricTrait extends MultiblockTrait {
    @NotNull
    protected EnergyContainerList ㅤࣦࣵࣥ = EnergyContainerList.EMPTY;
    private static final Component ㅤࣺ࣬ࣾ = Component.translatable("gtceu.multiblock.max_energy_per_tick_hover");

    public ElectricTrait(IElectricMachine var1) {
        super((IMultiblockTraitHolder)var1);
    }

    @Override
    public void onStructureInvalid() {
        this.ㅤࣦࣵࣥ = EnergyContainerList.EMPTY;
    }

    @Override
    public void onStructureFormed() {
        IEnergyContainer[] var1;
        if ((var1 = (IEnergyContainer[])((IRecipeHandlerHolder)this.machine).getCapabilitiesFlat(IO.IN, IEnergyContainer.class)).length == 0) {
            var1 = (IEnergyContainer[])((IRecipeHandlerHolder)this.machine).getCapabilitiesFlat(IO.OUT, IEnergyContainer.class);
        }

        this.ㅤࣦࣵࣥ = new EnergyContainerList(var1);
    }

    @Override
    public void ㅤࣦࣵࣥ(@NotNull List<Component> var1) {
        super.ㅤࣦࣵࣥ(var1);
        if (!MultiblockPage.isScreenText()) {
            if (this.ㅤࣦࣵࣥ.getEnergyCapacity() > 0L) {
                long var2 = Math.max(this.ㅤࣦࣵࣥ.getInputVoltage(), this.ㅤࣦࣵࣥ.getOutputVoltage());
                MutableComponent var4 = Component.translatable("gtceu.multiblock.max_energy_per_tick", new Object[]{ElectricText.voltage(var2)})
                    .withStyle(ChatFormatting.GRAY);
                MutableComponent var3 = Component.translatable("gtceu.multiblock.max_energy_per_tick_hover").withStyle(ChatFormatting.GRAY);
                var1.add(var4.withStyle(var1x -> var1x.withHoverEvent(new HoverEvent(Action.SHOW_TEXT, var3))));
            }
        }
    }

    @Override
    public void ㅤࣦࣵࣥ(MultiblockPage var1) {
        MetaMachine var2 = this.machine;
        if (this.machine instanceof IBufferedEnergyMachine) {
            IBufferedEnergyMachine var3 = (IBufferedEnergyMachine)var2;
            EnergyBufferView.addTo(var1, var3);
        }

        var1.addLine(
                WorkableElectricMultiblockMachine.LANG_MAX_POWER,
                MultiblockPage.cached(() -> Math.max(this.ㅤࣦࣵࣥ.getInputVoltage(), this.ㅤࣦࣵࣥ.getOutputVoltage()), ElectricText::voltage)
            )
            .tooltips(new Component[]{ㅤࣺ࣬ࣾ});
    }

    @NotNull
    @Generated
    public EnergyContainerList getEnergyContainer() {
        return this.ㅤࣦࣵࣥ;
    }
}
