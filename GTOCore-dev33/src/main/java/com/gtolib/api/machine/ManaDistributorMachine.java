package com.gtolib.api.machine;

import com.gregtechceu.gtceu.api.blockentity.MetaMachineBlockEntity;
import com.gregtechceu.gtceu.api.machine.ConditionalSubscriptionHandler;
import com.gregtechceu.gtceu.api.machine.feature.IMachineLife;
import com.gregtechceu.gtceu.api.misc.TickTimeMonitor;
import com.gregtechceu.gtceu.uipro.UIElement;
import com.gregtechceu.gtceu.uiwidgets.multiblock.ControlPanel;
import com.gregtechceu.gtceu.utils.FormattingUtil;
import com.gto.datasynclib.annotations.SaveToDisk;
import com.gtocore.common.data.GTOTickTimeMonitors;
import com.gtolib.api.capability.IIWirelessInteractor;
import com.gtolib.api.machine.impl.DroneControlCenterMachine;
import com.gtolib.api.machine.mana.feature.IManaMultiblock;
import com.gtolib.api.machine.mana.feature.IWirelessManaContainerHolder;
import com.gtolib.api.machine.mana.trait.ManaTrait;
import com.gtolib.api.machine.multiblock.NoRecipeLogicMultiblockMachine;
import com.gtolib.api.misc.ManaContainerList;
import com.gtolib.api.scope.MachineScopeTrait;
import com.gtolib.api.wireless.TeamContainerCache;
import com.gtolib.api.wireless.WirelessManaContainer;
import com.gtolib.utils.ClientUtil;
import com.gtolib.utils.GTOUtils;
import com.gtolib.utils.MachineUtils;
import java.math.BigInteger;
import java.util.List;
import java.util.UUID;
import java.util.function.Function;
import lombok.Generated;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class ManaDistributorMachine extends NoRecipeLogicMultiblockMachine implements IMachineLife, IManaMultiblock, IWirelessManaContainerHolder {
    private static final Component ㅤࣦࣵࣥ = Component.translatable("gtocore.machine.wireless_mode");
    private TickTimeMonitor ㅤࣺ࣬ࣾ = this.holder.monitorTick(GTOTickTimeMonitors.MANA, this::ㅤࣦࣨࣻ);
    private int ㅤ࣮࣭ࣺ = 0;
    private BlockPos ㅤࣦࣨࣻ;
    @SaveToDisk(key = "manaTrait")
    private final ManaTrait manaTrait;
    private final int ㅤ࣯ࣴ࣪;
    private final int ㅤࣱࣳࣥ;
    @SaveToDisk(defaultValue = "false")
    private boolean wireless;
    private final TeamContainerCache<WirelessManaContainer> ㅤࣥࣼࣷ = new TeamContainerCache<>(WirelessManaContainer::getOrCreateContainer);
    private final ConditionalSubscriptionHandler ㅤࣹࣳࣷ;
    private final MachineScopeTrait<ManaDistributorMachine> ㅤࣲ࣯ࣣ = new MachineScopeTrait(
        this,
        (var1x, var2x) -> IIWirelessInteractor.provide(
            var1x, ManaDistributorMachine.class, this, () -> var2x.ㅤ࣯ࣴ࣪() && var2x.get(NoRecipeLogicMultiblockMachine::isWorkingEnabled)
        )
    );

    public static Function<MetaMachineBlockEntity, ManaDistributorMachine> create(int var0, int var1) {
        return var2 -> new ManaDistributorMachine(var2, var0, var1);
    }

    private ManaDistributorMachine(MetaMachineBlockEntity var1, int var2, int var3) {
        super(var1);
        this.ㅤ࣯ࣴ࣪ = var2;
        this.ㅤࣱࣳࣥ = var3;
        this.ㅤࣹࣳࣷ = new ConditionalSubscriptionHandler(this, this.ㅤࣺ࣬ࣾ, 20, () -> this.isFormed && this.wireless);
        this.manaTrait = new ManaTrait(this);
    }

    private void ㅤࣦࣨࣻ() {
        WirelessManaContainer var1;
        if ((var1 = this.getWirelessManaContainer()) != null) {
            var1.ㅤࣦࣵࣥ(var1.getStorage().add(BigInteger.valueOf(this.removeMana(this.getManaContainer().getCurrentMana(), 20, false))));
            this.ㅤࣹࣳࣷ.updateSubscription();
        } else {
            this.ㅤࣹࣳࣷ.unsubscribe();
        }
    }

    public boolean ㅤࣦࣵࣥ(BlockPos var1) {
        if (GTOUtils.ㅤࣦࣵࣥ(var1, this.ㅤࣦࣨࣻ) > this.ㅤࣱࣳࣥ) {
            return false;
        }

        if (this.ㅤ࣮࣭ࣺ >= this.ㅤ࣯ࣴ࣪) {
            return false;
        }

        this.ㅤ࣮࣭ࣺ++;
        return true;
    }

    public void ㅤࣦࣵࣥ() {
        if (this.ㅤ࣮࣭ࣺ > 0) {
            this.ㅤ࣮࣭ࣺ--;
        }
    }

    @Override
    public void customText(@NotNull List<Component> var1) {
        super.customText(var1);
        var1.add(Component.translatable("gtocore.machine.binding_amount", new Object[]{this.ㅤ࣮࣭ࣺ}));
        WirelessManaContainer var2;
        if (this.wireless && (var2 = this.getWirelessManaContainer()) != null) {
            var1.add(Component.translatable("block.gtceu.long_distance_item_pipeline_network_header"));
            var1.add(Component.translatable("gtocore.machine.mana_stored", new Object[]{FormattingUtil.formatNumbers(var2.getStorage())}));
        }
    }

    @Override
    public UIElement ㅤࣺ࣬ࣾ() {
        UIElement var1 = super.ㅤࣺ࣬ࣾ();
        ControlPanel var2;
        (var2 = ControlPanel.of(this))
            .addClientButton(
                DroneControlCenterMachine.ㅤࣺ࣬ࣾ,
                DroneControlCenterMachine.ㅤ࣯ࣴ࣪,
                () -> ClientUtil.highlighting(MachineUtils.getOffsetPos(2, 2, this.getFrontFacing(), this.getPos()), this.ㅤࣱࣳࣥ),
                new Component[]{DroneControlCenterMachine.ㅤ࣮࣭ࣺ}
            );
        if (this.ㅤࣱࣳࣥ == 128) {
            var2.addToggle(ㅤࣦࣵࣥ, () -> this.wireless, var1x -> {
                this.wireless = var1x;
                if (this.wireless) {
                    this.ㅤࣹࣳࣷ.updateSubscription();
                }
            }, new Component[0]);
        }

        return var1.addChild(var2.build());
    }

    @Override
    public void onStructureFormed() {
        super.onStructureFormed();
        if (!this.isRemote()) {
            this.ㅤࣦࣨࣻ = MachineUtils.getOffsetPos(2, 2, this.getFrontFacing(), this.getPos());
            if (this.ㅤࣱࣳࣥ == 128) {
                this.ㅤࣹࣳࣷ.initialize(this.getLevel());
            }
        }
    }

    @Override
    public void onStructureInvalid() {
        this.ㅤࣦࣨࣻ = null;
        super.onStructureInvalid();
    }

    public void onUnload() {
        super.onUnload();
        this.ㅤࣹࣳࣷ.unsubscribe();
    }

    @NotNull
    @Override
    public ManaContainerList getManaContainer() {
        return this.manaTrait.getManaContainers();
    }

    @Override
    public boolean isGeneratorMana() {
        return false;
    }

    @Override
    public void setWorkingEnabled(boolean var1) {
        super.setWorkingEnabled(var1);
        MachineScopeTrait.changed(this);
    }

    public void onMachinePlaced(@Nullable LivingEntity var1, ItemStack var2) {
        if (var1 != null) {
            this.setOwnerUUID(var1.getUUID());
        }
    }

    @javax.annotation.Nullable
    public UUID getUUID() {
        return this.getOwnerUUID();
    }

    @Generated
    @Override
    public TeamContainerCache<WirelessManaContainer> getWirelessManaContainerCache() {
        return this.ㅤࣥࣼࣷ;
    }
}
