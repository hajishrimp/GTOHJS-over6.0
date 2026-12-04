package com.gtolib.api.machine.multiblock;

import com.gregtechceu.gtceu.api.blockentity.MetaMachineBlockEntity;
import com.gregtechceu.gtceu.api.capability.IControllable;
import com.gregtechceu.gtceu.api.gui.fancy.ConfiguratorPanel;
import com.gregtechceu.gtceu.api.gui.fancy.IFancyConfigurator;
import com.gregtechceu.gtceu.api.gui.fancy.IFancyUIProvider;
import com.gregtechceu.gtceu.api.gui.fancy.TooltipsPanel;
import com.gregtechceu.gtceu.api.gui.fancy.IFancyConfiguratorButton.Toggle;
import com.gregtechceu.gtceu.api.machine.feature.IFancyUIMachine;
import com.gregtechceu.gtceu.api.machine.feature.multiblock.IDisplayUIMachine;
import com.gregtechceu.gtceu.api.machine.feature.multiblock.IMultiPart;
import com.gregtechceu.gtceu.api.machine.multiblock.MultiblockControllerMachine;
import com.gregtechceu.gtceu.uipro.UIElement;
import com.gregtechceu.gtceu.uipro.window.MachineWindow;
import com.gregtechceu.gtceu.uiwidgets.display.MachineDisplay;
import com.gregtechceu.gtceu.uiwidgets.icon.WidgetIcons;
import com.gto.datasynclib.annotations.SaveToDisk;
import com.gtolib.api.machine.feature.multiblock.IMultiblockTraitHolder;
import com.gtolib.api.machine.trait.MultiblockTrait;
import com.gtolib.utils.MachineUtils;
import com.lowdragmc.lowdraglib.gui.modular.ModularUI;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import lombok.Generated;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.HoverEvent;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.HoverEvent.Action;
import net.minecraft.world.entity.player.Player;

public class NoRecipeLogicMultiblockMachine
    extends MultiblockControllerMachine
    implements IControllable,
    IFancyUIMachine,
    IDisplayUIMachine,
    IMultiblockTraitHolder {
    private final List<MultiblockTrait> ㅤࣦࣵࣥ = new ArrayList<>();
    @SaveToDisk(defaultValue = "true")
    private boolean enabled = true;

    public NoRecipeLogicMultiblockMachine(MetaMachineBlockEntity var1) {
        super(var1);
    }

    public boolean hasCheckButton() {
        return true;
    }

    public void onStructureFormed() {
        super.onStructureFormed();
        IMultiPart[] var1;
        int var2 = (var1 = this.getParts()).length;

        for (int var3 = 0; var3 < var2; var3++) {
            IMultiPart var4 = var1[var3];
            this.ㅤࣦࣵࣥ.forEach(var1x -> var1x.ㅤࣦࣵࣥ(var4));
            this.ㅤࣦࣵࣥ(var4);
        }

        this.ㅤࣦࣵࣥ.forEach(MultiblockTrait::onStructureFormed);
    }

    public void onStructureInvalid() {
        super.onStructureInvalid();
        this.ㅤࣦࣵࣥ.forEach(MultiblockTrait::onStructureInvalid);
    }

    public void addDisplayText(List<Component> var1) {
        if (!this.isRemote()) {
            if (this.isFormed()) {
                this.customText(var1);
            } else {
                MutableComponent var2 = Component.translatable("gtceu.multiblock.invalid_structure").withStyle(ChatFormatting.RED);
                MutableComponent var3 = Component.translatable("gtceu.multiblock.invalid_structure.tooltip").withStyle(ChatFormatting.GRAY);
                var1.add(var2.withStyle(var1x -> var1x.withHoverEvent(new HoverEvent(Action.SHOW_TEXT, var3))));
            }

            super.addDisplayText(var1);
        }
    }

    public void attachConfigurators(ConfiguratorPanel var1) {
        var1.attachConfigurators(
            new IFancyConfigurator[]{
                new Toggle(WidgetIcons.POWER_OFF, WidgetIcons.POWER_ON, this::isWorkingEnabled, (var1x, var2) -> this.setWorkingEnabled(var2))
                    .setTooltipsSupplier(var0 -> List.of(Component.translatable(var0 ? "behaviour.soft_hammer.enabled" : "behaviour.soft_hammer.disabled")))
            }
        );
        MachineUtils.attachStructureCheckConfigurators(var1, this);
    }

    public UIElement ㅤࣺ࣬ࣾ() {
        return MachineDisplay.page(this);
    }

    public ModularUI createUI(Player var1) {
        return MachineWindow.createUI(this, this, var1);
    }

    public List<IFancyUIProvider> getSubTabs() {
        return Arrays.asList((IFancyUIProvider[])this.getParts(IFancyUIProvider.class));
    }

    public void attachTooltips(TooltipsPanel var1) {
        var1.attachRecipeLogics(this);
        IMultiPart[] var2;
        int var3 = (var2 = this.getParts()).length;

        for (int var4 = 0; var4 < var3; var4++) {
            IMultiPart var5;
            (var5 = var2[var4]).attachFancyTooltipsToController(this, var1);
        }
    }

    public void ㅤࣦࣵࣥ(IMultiPart var1) {
    }

    public boolean isWorkingEnabled() {
        return this.enabled;
    }

    public void setWorkingEnabled(boolean var1) {
        this.enabled = var1;
    }

    @Generated
    @Override
    public List<MultiblockTrait> getMultiblockTraits() {
        return this.ㅤࣦࣵࣥ;
    }

    @Generated
    public boolean ㅤ࣮࣭ࣺ() {
        return this.enabled;
    }
}
