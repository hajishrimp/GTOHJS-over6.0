package com.gtolib.api.ae2.me2in1;

import appeng.api.config.Settings;
import appeng.api.config.ShowPatternProviders;
import appeng.api.config.SortDir;
import appeng.api.config.SortOrder;
import appeng.api.config.TypeFilter;
import appeng.api.config.ViewItems;
import appeng.api.implementations.menuobjects.ItemMenuHost;
import appeng.api.networking.IGridNode;
import appeng.api.util.IConfigManager;
import appeng.client.gui.style.ScreenStyle;
import appeng.core.AEConfig;
import appeng.items.tools.powered.WirelessTerminalItem;
import appeng.menu.ISubMenu;
import appeng.menu.ToolboxMenu;
import appeng.menu.implementations.MenuTypeBuilder;
import appeng.menu.slot.RestrictedInputSlot;
import appeng.menu.slot.RestrictedInputSlot.PlacableItemType;
import appeng.util.ConfigManager;
import com.gto.ae.api.config.ExtendedSettings;
import com.gto.ae.client.gui.widgets.AESlotWidget;
import com.gto.ae.menu.ShowMolecularAssembler;
import com.gtocore.common.data.GTOItems;
import com.gtolib.ㅤࣰࣱࣵ;
import com.gtolib.ㅤࣶࣣࣳ;
import com.gtolib.ㅤࣲࣽࣼ;
import com.gtolib.api.ae2.GTOSettings;
import com.gtolib.api.annotation.KeepName;
import de.mari_023.ae2wtlib.AE2wtlibSlotSemantics;
import de.mari_023.ae2wtlib.terminal.IUniversalWirelessTerminalItem;
import de.mari_023.ae2wtlib.terminal.WTMenuHost;
import de.mari_023.ae2wtlib.wct.WCTMenuHost;
import de.mari_023.ae2wtlib.wut.CycleTerminalButton;
import de.mari_023.ae2wtlib.wut.IUniversalTerminalCapable;
import de.mari_023.ae2wtlib.wut.ItemWUT;
import java.util.List;
import java.util.function.BiConsumer;
import lombok.Generated;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item.Properties;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import yalter.mousetweaks.api.MouseTweaksDisableWheelTweak;

public class Wireless extends Me2in1Menu {
    public static final String ㅤ࣫ࣼࣴ = "me2in1_wireless";
    public static final MenuType<Wireless> TYPE = MenuTypeBuilder.create(Wireless::new, Wireless.ㅤࣩࣸࣻ.class).build("me2in1_wireless");
    private final Wireless.ㅤࣩࣸࣻ ㅤࣰࣶࣷ;
    private final ToolboxMenu ㅤࣩ࣭ࣨ;
    final RestrictedInputSlot ㅤ࣬ࣾࣨ;

    public Wireless(int var1, Inventory var2, Wireless.ㅤࣩࣸࣻ var3) {
        super(TYPE, var1, var2, var3, true);
        this.ㅤࣰࣶࣷ = var3;
        this.ㅤࣩ࣭ࣨ = new ToolboxMenu(this);
        this.addSlot(
            this.ㅤ࣬ࣾࣨ = new RestrictedInputSlot(PlacableItemType.QE_SINGULARITY, this.ㅤࣰࣶࣷ.getSubInventory(WCTMenuHost.INV_SINGULARITY), 0),
            AE2wtlibSlotSemantics.SINGULARITY
        );
    }

    public ToolboxMenu ㅤࣶࣵࣤ() {
        return this.ㅤࣩ࣭ࣨ;
    }

    @Override
    public IGridNode getNetworkNode() {
        return this.ㅤࣰࣶࣷ.getActionableNode();
    }

    boolean ㅤࣶࣾࣷ() {
        return this.ㅤࣰࣶࣷ.getItemStack().getItem() instanceof ItemWUT;
    }

    @Generated
    public RestrictedInputSlot ㅤࣲࣦࣵ() {
        return this.ㅤ࣬ࣾࣨ;
    }

    @MouseTweaksDisableWheelTweak
    @KeepName
    public static class Screen extends Me2in1Screen<Wireless> implements IUniversalTerminalCapable {
        public Screen(Wireless var1, Inventory var2, Component var3, ScreenStyle var4) {
            super(var1, var2, var3, var4);
            if (((Wireless)this.getMenu()).ㅤࣶࣾࣷ()) {
                this.addToLeftToolbar(new CycleTerminalButton(var1x -> this.cycleTerminal()));
            }

            this.widgets.add("quantumSlot", new AESlotWidget(var1.ㅤ࣬ࣾࣨ, this));
            var1.ㅤ࣬ࣾࣨ
                .setEmptyTooltip(
                    () -> List.of(
                        Component.translatable("gtocore.ae.appeng.me2in1.quantum_bridge"),
                        Component.translatable("gtocore.ae.appeng.me2in1.quantum_bridge.info")
                    )
                );
        }

        @Override
        public void updateBeforeRender() {
            super.updateBeforeRender();
        }
    }

    public static class ㅤ࣯ࣩࣥ extends WirelessTerminalItem implements IUniversalWirelessTerminalItem {
        public ㅤ࣯ࣩࣥ(Properties var1) {
            super(AEConfig.instance().getWirelessTerminalBattery(), var1.stacksTo(1));
        }

        @NotNull
        public MenuType<?> getMenuType(@NotNull ItemStack var1) {
            return Wireless.TYPE;
        }

        @NotNull
        public IConfigManager getConfigManager(ItemStack var1) {
            ConfigManager var2;
            (var2 = new ConfigManager((var1x, var2x) -> var1x.writeToNBT(var1.getOrCreateTag()))).registerSetting(Settings.SORT_BY, SortOrder.NAME);
            var2.registerSetting(Settings.VIEW_MODE, ViewItems.ALL);
            var2.registerSetting(Settings.TYPE_FILTER, TypeFilter.ALL);
            var2.registerSetting(Settings.SORT_DIRECTION, SortDir.ASCENDING);
            var2.registerSetting(Settings.TERMINAL_SHOW_PATTERN_PROVIDERS, ShowPatternProviders.VISIBLE);
            var2.registerSetting(ExtendedSettings.TERMINAL_SHOW_MOLECULAR_ASSEMBLERS, ShowMolecularAssembler.ALL);
            var2.registerSetting(GTOSettings.ㅤࣺ࣬ࣾ, ㅤࣶࣣࣳ.INVENTORY_OR_BUFFER);
            var2.readFromNBT(var1.getOrCreateTag().copy());
            return var2;
        }

        public MenuType<?> getMenuType() {
            return Wireless.TYPE;
        }

        @Nullable
        public ItemMenuHost getMenuHost(Player var1, int var2, ItemStack var3, @Nullable BlockPos var4) {
            return new Wireless.ㅤࣩࣸࣻ(var1, var2, var3, (var2x, var3x) -> this.openFromInventory(var2x, var2, true));
        }
    }

    public static class ㅤࣩࣸࣻ extends WTMenuHost implements ㅤࣲࣽࣼ {
        private final ㅤࣰࣱࣵ ㅤࣦࣵࣥ = new ㅤࣰࣱࣵ(this);

        public ㅤࣩࣸࣻ(Player var1, @Nullable Integer var2, ItemStack var3, BiConsumer<Player, ISubMenu> var4) {
            super(var1, var2, var3, var4);
            this.readFromNbt();
        }

        public ItemStack getMainMenuIcon() {
            return GTOItems.WIRELESS_ME2IN1.asStack();
        }

        protected void readFromNbt() {
            super.readFromNbt();
            this.ㅤࣦࣵࣥ.ㅤࣦࣵࣥ(this.getItemStack().getOrCreateTag());
        }

        public void saveChanges() {
            super.saveChanges();
            this.ㅤࣦࣵࣥ.ㅤࣺ࣬ࣾ(this.getItemStack().getOrCreateTag());
        }

        @Override
        public ㅤࣰࣱࣵ ㅤࣺ࣬ࣾ() {
            return this.ㅤࣦࣵࣥ;
        }

        @Override
        public Level getLevel() {
            return this.getPlayer().level();
        }

        @Override
        public void ㅤࣦࣵࣥ() {
            this.saveChanges();
        }
    }
}
