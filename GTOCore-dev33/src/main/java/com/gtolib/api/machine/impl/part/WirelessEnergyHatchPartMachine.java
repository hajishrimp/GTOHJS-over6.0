package com.gtolib.api.machine.impl.part;

import com.gregtechceu.gtceu.api.GTValues;
import com.gregtechceu.gtceu.api.blockentity.MetaMachineBlockEntity;
import com.gregtechceu.gtceu.api.machine.feature.IInteractedMachine;
import com.gregtechceu.gtceu.api.machine.multiblock.part.WorkableTieredIOPartMachine;
import com.gregtechceu.gtceu.api.recipe.handler.IO;
import com.gregtechceu.gtceu.common.data.GTItems;
import com.gregtechceu.gtceu.uiwidgets.display.MachineDisplay;
import com.gregtechceu.gtceu.utils.FormattingUtil;
import com.gto.datasynclib.annotations.SaveToDisk;
import com.gtocore.common.wireless.energy.PortPriorityUI;
import com.gtolib.ㅤࣲࣣࣼ;
import com.gtolib.api.wireless.energy.EnergyPort;
import com.gtolib.api.wireless.energy.GridBinding;
import com.gtolib.api.wireless.energy.IEnergyPortHolder;
import com.gtolib.api.wireless.energy.WirelessText;
import com.hepdd.gtmthings.api.capability.IBindable;
import com.lowdragmc.lowdraglib.gui.widget.Widget;
import java.util.List;
import java.util.UUID;
import lombok.Generated;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import org.jetbrains.annotations.Nullable;

public final class WirelessEnergyHatchPartMachine extends WorkableTieredIOPartMachine implements IInteractedMachine, IEnergyPortHolder, IBindable {
    @SaveToDisk
    private final ㅤࣲࣣࣼ energyContainer;
    private final int ㅤࣦࣵࣥ;

    public WirelessEnergyHatchPartMachine(MetaMachineBlockEntity var1, int var2, IO var3, int var4) {
        super(var1, var2, var3);
        this.ㅤࣦࣵࣥ = var4;
        this.energyContainer = this.ㅤ࣮࣭ࣺ();
    }

    private ㅤࣲࣣࣼ ㅤ࣮࣭ࣺ() {
        ㅤࣲࣣࣼ var1;
        if (this.io == IO.OUT) {
            var1 = ㅤࣲࣣࣼ.ㅤࣦࣵࣥ(this, getHatchEnergyCapacity(this.tier, this.ㅤࣦࣵࣥ), GTValues.V[this.tier], this.ㅤࣦࣵࣥ);
        } else {
            var1 = ㅤࣲࣣࣼ.ㅤࣺ࣬ࣾ(this, getHatchEnergyCapacity(this.tier, this.ㅤࣦࣵࣥ), GTValues.V[this.tier], this.ㅤࣦࣵࣥ);
        }

        return var1;
    }

    public Widget createUIWidget() {
        return MachineDisplay.page(this, this::ㅤࣦࣵࣥ, var1 -> PortPriorityUI.addTo(var1, this.energyContainer::getPriority, this.energyContainer::setPriority));
    }

    private void ㅤࣦࣵࣥ(List<Component> var1) {
        var1.add(
            Component.translatable(
                "gtceu.jade.energy_stored",
                new Object[]{
                    FormattingUtil.formatNumbers(this.energyContainer.getEnergyStored()),
                    FormattingUtil.formatNumbers(this.energyContainer.getEnergyCapacity())
                }
            )
        );
        var1.add(WirelessText.node(this.energyContainer.ㅤࣦࣵࣥ().node()).copy().withStyle(ChatFormatting.GRAY));
    }

    @Override
    public EnergyPort getEnergyPort() {
        return this.energyContainer.ㅤࣦࣵࣥ();
    }

    public int tintColor(int var1) {
        return var1 == 2 ? GTValues.VC[this.getTier()] : super.tintColor(var1);
    }

    public InteractionResult onUse(BlockState var1, Level var2, BlockPos var3, Player var4, InteractionHand var5, BlockHitResult var6) {
        if (var4.getItemInHand(var5).is(GTItems.TOOL_DATA_STICK.asItem())) {
            if (this.isRemote()) {
                return InteractionResult.SUCCESS;
            } else {
                return GridBinding.setOwner(this, var4, true) ? InteractionResult.SUCCESS : InteractionResult.FAIL;
            }
        } else {
            return InteractionResult.PASS;
        }
    }

    public boolean onLeftClick(Player var1, Level var2, InteractionHand var3, BlockPos var4, Direction var5) {
        if (var1.getItemInHand(var3).is(GTItems.TOOL_DATA_STICK.asItem())) {
            if (this.isRemote()) {
                return true;
            }

            GridBinding.setOwner(this, var1, false);
            return true;
        } else {
            return false;
        }
    }

    @Nullable
    public UUID getUUID() {
        return this.getOwnerUUID();
    }

    public boolean preferTeamName() {
        return true;
    }

    public static long getHatchEnergyCapacity(int var0, int var1) {
        return (GTValues.V[var0] << 6) * var1;
    }

    @Generated
    public ㅤࣲࣣࣼ ㅤࣺ࣬ࣾ() {
        return this.energyContainer;
    }
}
