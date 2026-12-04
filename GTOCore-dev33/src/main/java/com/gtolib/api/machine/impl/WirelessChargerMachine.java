package com.gtolib.api.machine.impl;

import com.gregtechceu.gtceu.api.blockentity.MetaMachineBlockEntity;
import com.gregtechceu.gtceu.api.machine.feature.IRecipeLogicMachine;
import com.gregtechceu.gtceu.api.machine.multiblock.MultiblockDisplayText;
import com.gregtechceu.gtceu.api.misc.EnergyContainerList;
import com.gregtechceu.gtceu.common.data.GTItems;
import com.gregtechceu.gtceu.uiwidgets.multiblock.ControlPanel;
import com.gregtechceu.gtceu.uiwidgets.multiblock.MultiblockPage;
import com.gto.datasynclib.annotations.SaveToDisk;
import com.gtocore.common.wireless.energy.PortPriorityUI;
import com.gtocore.config.GTORules;
import com.gtolib.api.annotation.DataGeneratorScanned;
import com.gtolib.api.annotation.language.RegisterLanguage;
import com.gtolib.api.capability.IIWirelessInteractor;
import com.gtolib.api.machine.multiblock.StorageMultiblockMachine;
import com.gtolib.api.scope.MachineScopeTrait;
import com.gtolib.api.wireless.energy.EnergyPort;
import com.gtolib.api.wireless.energy.EnergyPortTrait;
import com.gtolib.api.wireless.energy.PortKind;
import com.hepdd.gtmthings.api.capability.IBindable;
import com.suried.gtoutils.schedule.Schedulers;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import lombok.Generated;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@DataGeneratorScanned
public final class WirelessChargerMachine extends StorageMultiblockMachine implements IBindable {
    @RegisterLanguage(cn = "\u529b\u573a\u53d1\u751f\u5668", en = "Field Generator")
    private static final Component ㅤࣱࣳࣥ = Component.translatable("gtocore.machine.wireless_charger.slot");
    @RegisterLanguage(cn = "\u53ea\u4e3a\u73a9\u5bb6\u63d0\u4f9b\u80fd\u91cf", en = "Only Provide Energy to Player")
    public static final Component ㅤࣦࣵࣥ = Component.translatable("gtocore.machine.only_provide_to_player");
    @RegisterLanguage(cn = "\u4e3a\u591a\u65b9\u5757\u7ed3\u6784\u7684\u4ed3\u5ba4\u63d0\u4f9b\u80fd\u91cf", en = "Provide Energy to Multiblock Hatch")
    public static final Component ㅤࣺ࣬ࣾ = Component.translatable("gtocore.machine.provide_to_multiblock_part");
    @RegisterLanguage(cn = "\u65e0\u7ebf\u7535\u7f51\u6a21\u5f0f", en = "Wireless Network Mode")
    public static final Component ㅤ࣮࣭ࣺ = Component.translatable("gtocore.machine.wireless_charger.wireless_network");
    @RegisterLanguage(
        cn = "\u5f00\u542f\u540e\u4ece\u6240\u6709\u8005\u7684\u65e0\u7ebf\u7535\u7f51\u53d6\u7535\uff0c\u5173\u95ed\u65f6\u4f7f\u7528\u673a\u5668\u81ea\u8eab\u7684\u80fd\u6e90\u4ed3",
        en = "When enabled, energy is drawn from the owner's wireless network instead of the machine's energy hatches"
    )
    public static final Component ㅤࣦࣨࣻ = Component.translatable("gtocore.machine.wireless_charger.wireless_network.tooltip");
    private static final Component ㅤࣥࣼࣷ = Component.translatable("gtceu.recipe.amperage");
    private static final Component ㅤࣹࣳࣷ = Component.translatable("gui.ae2.WirelessRange");
    private int ㅤࣲ࣯ࣣ;
    private int ㅤࣲࣦࣻ;
    private boolean ㅤ࣭ࣤࣳ;
    private boolean ㅤࣰࣥࣳ;
    @SaveToDisk
    private final EnergyPortTrait portTrait = new EnergyPortTrait(this, PortKind.CHARGER, 0, () -> this.isw);
    private final EnergyPort ㅤ࣭ࣩࣶ = this.portTrait.port();
    @SaveToDisk(defaultValue = "false")
    public boolean isOnlyProvideToPlayer = false;
    @SaveToDisk(defaultValue = "false")
    public boolean isProvideToMultiBlockHatch = false;
    @SaveToDisk(defaultValue = "false")
    private boolean isw;
    private final MachineScopeTrait<WirelessChargerMachine> ㅤࣹࣦ࣪ = new MachineScopeTrait(this, (var1x, var2) -> {
        IIWirelessInteractor.provide(var1x, WirelessChargerMachine.class, this, () -> var2.ㅤ࣯ࣴ࣪() && var2.<Boolean>get(IRecipeLogicMachine::isWorkingEnabled));
        var1x.watch(() -> var2.get(WirelessChargerMachine::ㅤࣱࣳࣥ), var1xx -> IIWirelessInteractor.touch(this, WirelessChargerMachine.class));
    });

    public WirelessChargerMachine(MetaMachineBlockEntity var1) {
        super(var1, GTORules.WIRELESS_CHARGER_AMOUNT.ㅤࣦࣵࣥ(), var0 -> WirelessChargerMachine.ㅤ࣯ࣩࣥ.ㅤࣦࣵࣥ.containsKey(var0.getItem()));
        this.setWorkingEnabled(false);
    }

    public boolean supportLockRecipe() {
        return false;
    }

    public boolean hasOverclockConfig() {
        return false;
    }

    public boolean hasBatchConfig() {
        return false;
    }

    public boolean isRecipeLogicAvailable() {
        return false;
    }

    @Override
    public void onMachineChanged() {
        this.ㅤࣰࣥࣳ = false;
        this.ㅤ࣭ࣤࣳ = false;
        this.ㅤࣲࣦࣻ = 0;
        this.ㅤࣲ࣯ࣣ = 0;
        ItemStack var1;
        if ((var1 = this.getStorageStack()).getCount() == GTORules.WIRELESS_CHARGER_AMOUNT.ㅤࣦࣵࣥ()) {
            Integer var2;
            if ((var2 = WirelessChargerMachine.ㅤ࣯ࣩࣥ.ㅤࣦࣵࣥ.get(var1.getItem())) != null) {
                this.getRecipeLogic().setStatus(1);
                if (var2 > 2) {
                    this.ㅤࣰࣥࣳ = true;
                }

                if (var2 > 3) {
                    this.ㅤ࣭ࣤࣳ = true;
                }

                this.ㅤࣲࣦࣻ = 10 * var2;
                this.ㅤࣲ࣯ࣣ = 8 * (2 << var2);
            } else if (this.getRecipeLogic().isWorking()) {
                this.getRecipeLogic().setStatus(0);
            }
        }

        MachineScopeTrait.changed(this);
    }

    private WirelessChargerMachine.ㅤࣩࣸࣻ ㅤࣱࣳࣥ() {
        return new WirelessChargerMachine.ㅤࣩࣸࣻ(this.ㅤࣲࣦࣻ, this.ㅤࣲ࣯ࣣ, this.ㅤࣰࣥࣳ, this.getOwnerUUID());
    }

    @Override
    public void addDisplayText(@NotNull List<Component> var1) {
        MultiblockDisplayText.builder(var1, this.isFormed())
            .setWorkingStatus(this.recipeLogic.isWorkingEnabled(), this.recipeLogic.isActive())
            .addEnergyUsageLine(this.getEnergyContainer());
        if (this.isFormed()) {
            int var2;
            if ((var2 = this.getStorageStack().getCount()) != GTORules.WIRELESS_CHARGER_AMOUNT.ㅤࣦࣵࣥ()) {
                var1.add(Component.translatable("gui.ae2.Missing", new Object[]{GTORules.WIRELESS_CHARGER_AMOUNT.ㅤࣦࣵࣥ() - var2}));
            }

            var1.add(Component.translatable("gtceu.recipe.amperage", new Object[]{this.ㅤࣲࣦࣻ / 20.0}));
            var1.add(Component.translatable("gui.ae2.WirelessRange", new Object[]{this.ㅤࣲ࣯ࣣ}));
        }
    }

    @Override
    public void customText(@NotNull List<Component> var1) {
        super.customText(var1);
        if (this.isFormed()) {
            int var2;
            if ((var2 = this.getStorageStack().getCount()) != GTORules.WIRELESS_CHARGER_AMOUNT.ㅤࣦࣵࣥ()) {
                var1.add(Component.translatable("gui.ae2.Missing", new Object[]{GTORules.WIRELESS_CHARGER_AMOUNT.ㅤࣦࣵࣥ() - var2}));
            }
        }
    }

    @Override
    public void addScreenReadouts(MultiblockPage var1) {
        super.addScreenReadouts(var1);
        var1.addLine(ㅤࣥࣼࣷ, MultiblockPage.decimalText(() -> this.ㅤࣲࣦࣻ / 20.0, "A"));
        var1.addLine(ㅤࣹࣳࣷ, MultiblockPage.numberText(() -> this.ㅤࣲ࣯ࣣ, ""));
    }

    @Override
    public void addControls(ControlPanel var1) {
        super.addControls(var1);
        var1.addToggle(ㅤ࣮࣭ࣺ, () -> this.isw, this::ㅤࣦࣵࣥ, new Component[]{ㅤࣦࣨࣻ});
        PortPriorityUI.addTo(var1, this.portTrait::ㅤࣺ࣬ࣾ, this.portTrait::ㅤࣦࣵࣥ).disabled(() -> !this.isw, PortPriorityUI.WIRELESS_ONLY);
        var1.addToggle(ㅤࣦࣵࣥ, () -> this.isOnlyProvideToPlayer, var1x -> this.isOnlyProvideToPlayer = var1x, new Component[0]);
        var1.addToggle(ㅤࣺ࣬ࣾ, () -> this.isProvideToMultiBlockHatch, var1x -> this.isProvideToMultiBlockHatch = var1x, new Component[0]);
    }

    @Override
    public void onStructureFormed() {
        super.onStructureFormed();
        this.onMachineChanged();
    }

    public void setWorkingEnabled(boolean var1) {
        Level var2;
        if (var1 && this.isFormed() && (var2 = this.getLevel()) instanceof ServerLevel) {
            ServerLevel var3;
            Schedulers.of(var3 = (ServerLevel)var2).schedule(this::onMachineChanged);
        }

        super.setWorkingEnabled(var1);
        MachineScopeTrait.changed(this);
    }

    @Nullable
    public UUID getUUID() {
        return this.getOwnerUUID();
    }

    public long ㅤࣦࣵࣥ(long var1, int var3) {
        if (var1 <= 0L) {
            return 0L;
        }

        if (this.isw) {
            return this.ㅤ࣭ࣩࣶ.ㅤࣦࣵࣥ(var1, var3);
        }

        EnergyContainerList var6 = this.getEnergyContainer();
        long var4;
        if ((var4 = Math.min(var1, var6.getEnergyStored())) > 0L) {
            var6.removeEnergy(var4);
        }

        return var4;
    }

    public void ㅤࣦࣵࣥ(long var1) {
        if (var1 > 0L) {
            if (this.isw) {
                this.ㅤ࣭ࣩࣶ.ㅤࣦࣵࣥ(var1);
            } else {
                this.getEnergyContainer().addEnergy(var1);
            }
        }
    }

    private void ㅤࣦࣵࣥ(boolean var1) {
        this.isw = var1;
        MachineScopeTrait.changed(this);
    }

    @Override
    public Component getStorageSlotLabel() {
        return ㅤࣱࣳࣥ;
    }

    @Override
    public ItemStack[] getStorageSlotGhosts() {
        return new ItemStack[]{
            GTItems.FIELD_GENERATOR_LV.asStack(),
            GTItems.FIELD_GENERATOR_MV.asStack(),
            GTItems.FIELD_GENERATOR_HV.asStack(),
            GTItems.FIELD_GENERATOR_EV.asStack(),
            GTItems.FIELD_GENERATOR_IV.asStack(),
            GTItems.FIELD_GENERATOR_LuV.asStack(),
            GTItems.FIELD_GENERATOR_ZPM.asStack(),
            GTItems.FIELD_GENERATOR_UV.asStack()
        };
    }

    @Generated
    public int ㅤࣦࣵࣥ() {
        return this.ㅤࣲ࣯ࣣ;
    }

    @Generated
    public int ㅤࣺ࣬ࣾ() {
        return this.ㅤࣲࣦࣻ;
    }

    @Generated
    public boolean ㅤ࣮࣭ࣺ() {
        return this.ㅤ࣭ࣤࣳ;
    }

    @Generated
    public boolean ㅤࣦࣨࣻ() {
        return this.ㅤࣰࣥࣳ;
    }

    static class ㅤ࣯ࣩࣥ {
        static final Map<Item, Integer> ㅤࣦࣵࣥ = Map.of(
            (Item)GTItems.FIELD_GENERATOR_LV.get(),
            1,
            (Item)GTItems.FIELD_GENERATOR_MV.get(),
            2,
            (Item)GTItems.FIELD_GENERATOR_HV.get(),
            3,
            (Item)GTItems.FIELD_GENERATOR_EV.get(),
            4,
            (Item)GTItems.FIELD_GENERATOR_IV.get(),
            5,
            (Item)GTItems.FIELD_GENERATOR_LuV.get(),
            6,
            (Item)GTItems.FIELD_GENERATOR_ZPM.get(),
            7,
            (Item)GTItems.FIELD_GENERATOR_UV.get(),
            8
        );

        private ㅤ࣯ࣩࣥ() {
        }
    }

    record ㅤࣩࣸࣻ(int rate, int range, boolean machine, @Nullable UUID owner) {
        ㅤࣩࣸࣻ(int rate, int range, boolean machine, UUID owner) {
            this.rate = rate;
            this.range = range;
            this.machine = machine;
            this.owner = owner;
        }
    }
}
