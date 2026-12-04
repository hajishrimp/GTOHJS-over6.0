package com.gtolib.api.machine.impl.part;

import com.gregtechceu.gtceu.api.blockentity.MetaMachineBlockEntity;
import com.gregtechceu.gtceu.api.machine.multiblock.part.MultiblockPartMachine;
import com.gregtechceu.gtceu.uiwidgets.display.MachineDisplay;
import com.gto.datasynclib.annotations.SaveToDisk;
import com.gtocore.common.wireless.energy.PortPriorityUI;
import com.gtolib.api.wireless.energy.EnergyPort;
import com.gtolib.api.wireless.energy.EnergyPortTrait;
import com.gtolib.api.wireless.energy.PortKind;
import com.gtolib.api.wireless.energy.WirelessText;
import com.hepdd.gtmthings.api.capability.IBindable;
import com.lowdragmc.lowdraglib.gui.widget.Widget;
import java.util.List;
import java.util.UUID;
import lombok.Generated;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import org.jetbrains.annotations.Nullable;

public final class WirelessEnergyInterfacePartMachine extends MultiblockPartMachine implements IBindable {
    @SaveToDisk
    private final EnergyPortTrait portTrait = new EnergyPortTrait(this, PortKind.INTERFACE_HATCH, 0);
    private final EnergyPort ㅤࣦࣵࣥ = this.portTrait.port();

    public WirelessEnergyInterfacePartMachine(MetaMachineBlockEntity var1) {
        super(var1);
    }

    public Widget createUIWidget() {
        return MachineDisplay.page(this, this::ㅤࣦࣵࣥ, var1 -> PortPriorityUI.addTo(var1, this.portTrait::ㅤࣺ࣬ࣾ, this.portTrait::ㅤࣦࣵࣥ));
    }

    private void ㅤࣦࣵࣥ(List<Component> var1) {
        var1.add(WirelessText.node(this.ㅤࣦࣵࣥ.node()).copy().withStyle(ChatFormatting.GRAY));
    }

    @Nullable
    public UUID getUUID() {
        return this.getOwnerUUID();
    }

    public boolean preferTeamName() {
        return true;
    }

    @Generated
    public EnergyPort getPort() {
        return this.ㅤࣦࣵࣥ;
    }
}
