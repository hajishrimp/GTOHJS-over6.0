package com.gtolib.api.machine.impl;

import com.gregtechceu.gtceu.api.blockentity.MetaMachineBlockEntity;
import com.gregtechceu.gtceu.api.recipe.GTRecipeDefinition;
import com.gregtechceu.gtceu.api.recipe.handler.ICustomRecipeLogicHolder;
import com.gregtechceu.gtceu.api.recipe.handler.RecipeHandlerUnit;
import com.gregtechceu.gtceu.uiwidgets.multiblock.ControlPanel;
import com.gtolib.api.capability.IIWirelessInteractor;
import com.gtolib.api.machine.multiblock.ElectricMultiblockMachine;
import com.gtolib.api.scope.MachineScopeTrait;
import com.gtolib.utils.ClientUtil;
import net.minecraft.network.chat.Component;

public final class DrillingControlCenterMachine extends ElectricMultiblockMachine implements ICustomRecipeLogicHolder {
    private static final Component ㅤࣦࣵࣥ = Component.translatable("gtocore.digital_miner.show_range");
    private final MachineScopeTrait<DrillingControlCenterMachine> ㅤࣺ࣬ࣾ = new MachineScopeTrait(
        this, (var1x, var2) -> IIWirelessInteractor.provide(var1x, DrillingControlCenterMachine.class, this, var2::ㅤ࣯ࣴ࣪)
    );

    public DrillingControlCenterMachine(MetaMachineBlockEntity var1) {
        super(var1);
    }

    public double ㅤࣦࣵࣥ() {
        return Math.pow(1.5, this.getTier() - 5);
    }

    public boolean hasOverclockConfig() {
        return false;
    }

    public boolean hasBatchConfig() {
        return false;
    }

    public void addControls(ControlPanel var1) {
        super.addControls(var1);
        var1.addClientButton(
            DroneControlCenterMachine.ㅤࣺ࣬ࣾ, ㅤࣦࣵࣥ, () -> ClientUtil.highlighting(this.getPos(), 16), new Component[]{DroneControlCenterMachine.ㅤ࣮࣭ࣺ}
        );
    }

    public GTRecipeDefinition createCustomRecipe(RecipeHandlerUnit var1) {
        return this.getTier() < 5 ? null : this.getRecipeBuilder().ㅤࣹࣳࣷ(20).EUt(this.getOverclockVoltage()).build();
    }
}
