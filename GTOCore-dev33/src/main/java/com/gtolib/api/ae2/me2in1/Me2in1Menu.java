package com.gtolib.api.ae2.me2in1;

import appeng.api.behaviors.ContainerItemStrategies;
import appeng.api.behaviors.EmptyingAction;
import appeng.api.config.Setting;
import appeng.api.config.Settings;
import appeng.api.config.SortDir;
import appeng.api.config.SortOrder;
import appeng.api.config.TypeFilter;
import appeng.api.config.ViewItems;
import appeng.api.implementations.blockentities.IViewCellStorage;
import appeng.api.inventories.InternalInventory;
import appeng.api.networking.IGridNode;
import appeng.api.stacks.AEKey;
import appeng.api.stacks.GenericStack;
import appeng.api.util.IConfigManager;
import appeng.client.gui.me.patternaccess.PatternSlot;
import appeng.helpers.InventoryAction;
import appeng.helpers.externalstorage.GenericStackInv;
import appeng.helpers.externalstorage.GenericStackInv.Mode;
import appeng.menu.MenuOpener;
import appeng.menu.SlotSemantic;
import appeng.menu.SlotSemantics;
import appeng.menu.ToolboxMenu;
import appeng.menu.guisync.GuiSync;
import appeng.menu.implementations.MenuTypeBuilder;
import appeng.menu.locator.MenuLocator;
import appeng.menu.me.common.IClientRepo;
import appeng.menu.slot.AppEngSlot;
import appeng.menu.slot.CraftingTermSlot;
import appeng.menu.slot.FakeSlot;
import appeng.menu.slot.RestrictedInputSlot;
import appeng.menu.slot.RestrictedInputSlot.PlacableItemType;
import appeng.util.ConfigMenuInventory;
import appeng.util.inv.InternalInventoryHost;
import com.glodblock.github.extendedae.container.ContainerExPatternTerminal;
import com.gtocore.integration.Mods;
import com.gtolib.ㅤࣦ࣮ࣾ;
import com.gtolib.ㅤ࣭࣬ࣨ;
import com.gtolib.ㅤ࣯ࣹࣻ;
import com.gtolib.ㅤࣰࣺࣺ;
import com.gtolib.ㅤࣶࣣࣳ;
import com.gtolib.ㅤࣵࣤ࣪;
import com.gtolib.ㅤࣵࣥࣵ;
import com.gtolib.ㅤ࣯ࣵࣷ;
import com.gtolib.ㅤࣰࣹࣩ;
import com.gtolib.ㅤ࣭ࣻ࣪;
import com.gtolib.ㅤࣹࣻࣾ;
import com.gtolib.ㅤࣽࣵ࣪;
import com.gtolib.api.ae2.GTOSettings;
import com.gtolib.api.ae2.me2in1.emi.CategoryMappingSubMenu;
import io.github.lapis256.ae2_toggleable_view_cell.ToggleableViewCellItem;
import java.awt.Point;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.function.Consumer;
import lombok.Generated;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class Me2in1Menu extends ContainerExPatternTerminal implements ㅤࣰࣹࣩ {
    private static final String ㅤ࣫ࣼࣴ = "recordPanelPos";
    private static final String ㅤࣱࣾࣧ = "recordPanelSize";
    public static final String ㅤࣦࣵࣥ = "openCategoryMappingSubMenu";
    public static final MenuType<Me2in1Menu> TYPE = MenuTypeBuilder.create(Me2in1Menu::new, ㅤ࣯ࣹࣻ.class).build("me2in1");
    private final ㅤࣵࣤ࣪ ㅤࣰࣶࣷ;
    private final ㅤ࣯ࣹࣻ ㅤࣩ࣭ࣨ;
    private final List<RestrictedInputSlot> ㅤ࣬ࣾࣨ;
    private ㅤࣹࣻࣾ ㅤࣲ࣮ࣤ;
    @GuiSync(79)
    public ㅤࣶࣣࣳ ㅤ࣮࣭ࣺ = ㅤࣶࣣࣳ.INVENTORY_OR_BUFFER;
    @GuiSync(78)
    public SortOrder ㅤࣦࣨࣻ = SortOrder.NAME;
    @GuiSync(77)
    public SortDir ㅤ࣯ࣴ࣪ = SortDir.ASCENDING;
    @GuiSync(76)
    public ViewItems ㅤࣱࣳࣥ = ViewItems.ALL;
    @GuiSync(75)
    public TypeFilter ㅤࣥࣼࣷ = TypeFilter.ALL;
    @GuiSync(74)
    public ㅤࣰࣺࣺ ㅤࣹࣳࣷ;
    @GuiSync(101)
    public ㅤࣽࣵ࣪ ㅤࣲ࣯ࣣ;
    @GuiSync(87)
    public ㅤࣦ࣮ࣾ ㅤࣲࣦࣻ = ㅤࣦ࣮ࣾ.CRAFTING;
    @GuiSync(86)
    public boolean ㅤ࣭ࣤࣳ = false;
    @GuiSync(85)
    public boolean ㅤࣰࣥࣳ = true;
    @GuiSync(84)
    @Nullable
    public ResourceLocation ㅤ࣭ࣩࣶ;
    @GuiSync(83)
    public boolean ㅤࣹࣦ࣪ = false;
    @GuiSync(82)
    public boolean ㅤࣲࣶࣥ = false;
    @GuiSync(947)
    public boolean ㅤࣩࣴࣻ = true;
    @GuiSync(98)
    public boolean ㅤ࣮ࣽࣨ = false;
    @GuiSync(100)
    public int ㅤࣹ࣪ࣵ = -1;
    private Runnable ㅤࣶࣵࣤ;
    private final ToolboxMenu ㅤࣲࣦࣵ;

    public Me2in1Menu(int var1, Inventory var2, ㅤ࣯ࣹࣻ var3) {
        this(TYPE, var1, var2, var3, true);
    }

    public Me2in1Menu(MenuType<?> var1, int var2, Inventory var3, ㅤ࣯ࣹࣻ var4, boolean var5) {
        super(var1, var2, var3, var4, var5);
        this.ㅤࣰࣶࣷ = new ㅤࣵࣤ࣪(this, var2, var3, var4, false);
        this.ㅤࣩ࣭ࣨ = var4;
        this.ㅤࣲࣦࣵ = new ToolboxMenu(this);
        InternalInventory var6 = ((IViewCellStorage)var4).getViewCellStorage();
        this.ㅤ࣬ࣾࣨ = new ArrayList<>(var6.size());

        for (int var7 = 0; var7 < var6.size(); var7++) {
            RestrictedInputSlot var8 = new RestrictedInputSlot(PlacableItemType.VIEW_CELL, var6, var7);
            this.addSlot(var8, SlotSemantics.VIEW_CELL);
            this.ㅤ࣬ࣾࣨ.add(var8);
        }

        this.registerClientAction("recordPanelPos", ㅤࣵࣥࣵ.ㅤࣩࣸࣻ.class, this::ㅤࣦࣵࣥ);
        this.registerClientAction("recordPanelSize", ㅤ࣭ࣻ࣪.ㅤࣩࣸࣻ.class, this::ㅤࣦࣵࣥ);
        this.registerClientAction("openCategoryMappingSubMenu", this::ㅤࣦࣨࣻ);
    }

    public void setLocator(MenuLocator var1) {
        super.setLocator(var1);
        this.ㅤࣰࣶࣷ.setLocator(var1);
    }

    public Slot addSlot(Slot var1, SlotSemantic var2) {
        return super.addSlot(var1, var2);
    }

    public void setItem(int var1, int var2, @NotNull ItemStack var3) {
        super.setItem(var1, var2, var3);
        this.ㅤࣰࣶࣷ.setItem(var1, var2, var3);
    }

    public void ㅤࣦࣵࣥ(ㅤࣵࣥࣵ.ㅤࣩࣸࣻ var1) {
        if (this.isClientSide()) {
            this.sendClientAction("recordPanelPos", var1);
        }

        this.ㅤࣩ࣭ࣨ.ㅤࣺ࣬ࣾ().ㅤࣦࣵࣥ(var1);
        this.broadcastChanges();
    }

    public void ㅤࣦࣵࣥ(ㅤ࣯ࣵࣷ var1) {
        this.ㅤࣦࣵࣥ(new ㅤࣵࣥࣵ.ㅤࣩࣸࣻ(var1.ㅤࣩࣨࣴ(), var1.ㅤ࣮࣮ࣷ(), var1.ㅤࣲࣹ࣬()));
    }

    public void ㅤࣦࣵࣥ(ㅤ࣭ࣻ࣪.ㅤࣩࣸࣻ var1) {
        if (this.isClientSide()) {
            this.sendClientAction("recordPanelSize", var1);
        }

        this.ㅤࣩ࣭ࣨ.ㅤࣺ࣬ࣾ().ㅤࣦࣵࣥ(var1);
        this.ㅤࣲ࣯ࣣ = this.ㅤࣩ࣭ࣨ.ㅤࣺ࣬ࣾ().ㅤࣰࣥࣳ().ㅤࣦࣵࣥ();
        this.broadcastChanges();
    }

    public void ㅤࣺ࣬ࣾ(ㅤ࣯ࣵࣷ var1) {
        this.ㅤࣦࣵࣥ(new ㅤ࣭ࣻ࣪.ㅤࣩࣸࣻ(var1.ㅤࣩࣨࣴ(), var1.ㅤࣾࣼࣼ(), var1.ㅤ࣮ࣩࣳ()));
    }

    public void ㅤ࣮࣭ࣺ(ㅤ࣯ࣵࣷ var1) {
        Point var2;
        if ((var2 = this.ㅤࣹࣳࣷ.map().ㅤࣦࣵࣥ(var1.ㅤࣩࣨࣴ())) != null) {
            var1.setPosition(new appeng.client.Point(var2.x, var2.y));
        }

        ㅤ࣭ࣻ࣪.ㅤࣩࣸࣻ var3;
        if (this.ㅤࣲ࣯ࣣ != null && (var3 = this.ㅤࣲ࣯ࣣ.map().ㅤࣦࣵࣥ(var1.ㅤࣩࣨࣴ())) != null) {
            var1.ㅤࣺ࣬ࣾ(var3.ㅤࣺ࣬ࣾ, var3.ㅤ࣮࣭ࣺ);
        }
    }

    public void ㅤࣦࣨࣻ() {
        if (this.isClientSide()) {
            this.sendClientAction("openCategoryMappingSubMenu");
        } else {
            MenuOpener.open(CategoryMappingSubMenu.TYPE, this.getPlayer(), this.getLocator());
        }
    }

    public void broadcastChanges() {
        if (!this.isClientSide()) {
            this.ㅤࣲࣦࣵ.tick();
            this.ㅤ࣮࣭ࣺ = (ㅤࣶࣣࣳ)this.ㅤࣩ࣭ࣨ.getConfigManager().getSetting(GTOSettings.ㅤࣺ࣬ࣾ);
            this.ㅤࣦࣨࣻ = (SortOrder)this.ㅤࣩ࣭ࣨ.getConfigManager().getSetting(Settings.SORT_BY);
            this.ㅤ࣯ࣴ࣪ = (SortDir)this.ㅤࣩ࣭ࣨ.getConfigManager().getSetting(Settings.SORT_DIRECTION);
            this.ㅤࣱࣳࣥ = (ViewItems)this.ㅤࣩ࣭ࣨ.getConfigManager().getSetting(Settings.VIEW_MODE);
            this.ㅤࣥࣼࣷ = (TypeFilter)this.ㅤࣩ࣭ࣨ.getConfigManager().getSetting(Settings.TYPE_FILTER);
            this.ㅤࣹࣳࣷ = this.ㅤࣩ࣭ࣨ.ㅤࣺ࣬ࣾ().ㅤ࣭ࣤࣳ().ㅤࣦࣵࣥ();
            this.ㅤࣲ࣯ࣣ = this.ㅤࣩ࣭ࣨ.ㅤࣺ࣬ࣾ().ㅤࣰࣥࣳ().ㅤࣦࣵࣥ();
            super.broadcastChanges();
            this.ㅤࣰࣶࣷ.broadcastChanges();
        }
    }

    public ㅤ࣭࣬ࣨ ㅤ࣯ࣴ࣪() {
        return this.slots
            .stream()
            .filter(PatternSlot.class::isInstance)
            .map(PatternSlot.class::cast)
            .filter(var0 -> !var0.hasItem() && var0.isActive())
            .collect(ㅤ࣭࣬ࣨ::new, ㅤ࣭࣬ࣨ::ㅤࣦࣵࣥ, ㅤ࣭࣬ࣨ::ㅤࣦࣵࣥ);
    }

    public void onServerDataSync() {
        super.onServerDataSync();
        this.ㅤࣰࣶࣷ.onServerDataSync();
        Iterator var1 = this.getConfigManager().getSettings().iterator();

        while (var1.hasNext()) {
            ((Setting)var1.next()).copy(this.getEncoding().getConfigManager(), this.getConfigManager());
        }

        this.ㅤࣰࣶࣷ.onSettingChanged(this.getConfigManager(), GTOSettings.ㅤࣺ࣬ࣾ);
        this.ㅤࣺ࣬ࣾ("clearUsedVisibleSlot");
        this.ㅤࣰࣶࣷ.hasPower = this.ㅤ࣮ࣽࣨ;
        this.ㅤࣰࣶࣷ.activeCraftingJobs = this.ㅤࣹ࣪ࣵ;
        if (this.ㅤࣶࣵࣤ != null) {
            this.ㅤࣶࣵࣤ.run();
        }
    }

    public void onSlotChange(Slot var1) {
        super.onSlotChange(var1);
        this.ㅤࣰࣶࣷ.onSlotChange(var1);
        if (this.isServerSide() && this.ㅤ࣬ࣾࣨ.contains(var1)) {
            ((InternalInventoryHost)this.ㅤࣩ࣭ࣨ).saveChanges();
        }
    }

    protected ItemStack transferStackToMenu(ItemStack var1) {
        return this.ㅤࣰࣶࣷ.transferStackToMenu(var1);
    }

    public void ㅤࣦࣵࣥ(String var1, Runnable var2) {
        this.registerClientAction(var1, var2);
    }

    public <T> void ㅤࣦࣵࣥ(String var1, Class<T> var2, Consumer<T> var3) {
        this.registerClientAction(var1, var2, var3);
    }

    public void ㅤࣺ࣬ࣾ(String var1) {
        this.sendClientAction(var1, (Void)null);
    }

    public <T> void ㅤࣦࣵࣥ(String var1, T var2) {
        this.sendClientAction(var1, var2);
    }

    @Nullable
    public IGridNode getNetworkNode() {
        return this.ㅤࣹࣳࣷ().getActionableNode();
    }

    public InternalInventory getCraftingMatrix() {
        return this.getEncoding().getCraftingMatrix();
    }

    public boolean useRealItems() {
        return false;
    }

    public List<ItemStack> getViewCells() {
        ArrayList var1 = new ArrayList(this.ㅤ࣬ࣾࣨ.size());
        Iterator var2 = this.ㅤ࣬ࣾࣨ.iterator();

        while (var2.hasNext()) {
            ItemStack var3 = ((RestrictedInputSlot)var2.next()).getItem();
            if (!Mods.AE2_TOGGLEABLE_VIEW_CELL.isLoaded() || ToggleableViewCellItem.isEnabled(var3)) {
                var1.add(var3);
            }
        }

        return var1;
    }

    public void handleInteraction(long var1, InventoryAction var3) {
        this.getEncoding().handleInteraction(var1, var3);
    }

    public void ㅤࣦࣵࣥ(ServerPlayer var1, InventoryAction var2, int var3, long var4) {
        super.doAction(var1, var2, var3, var4);
    }

    public void doAction(ServerPlayer var1, InventoryAction var2, int var3, long var4) {
        if (var3 < this.slots.size()) {
            if (var3 < 0) {
                super.doAction(var1, var2, -var3, var4);
            } else {
                Slot var6;
                if ((var6 = this.getSlot(var3)) instanceof CraftingTermSlot) {
                    CraftingTermSlot var7 = (CraftingTermSlot)var6;
                    switch (var2) {
                        case CRAFT_SHIFT:
                        case CRAFT_ALL:
                        case CRAFT_ITEM:
                        case CRAFT_STACK:
                            var7.doClick(var2, var1);
                    }
                }

                if (var6 instanceof FakeSlot var14) {
                    this.ㅤࣦࣵࣥ(var14, var2);
                } else {
                    InternalInventory var8;
                    AppEngSlot var10;
                    ConfigMenuInventory var15;
                    if (var6 instanceof AppEngSlot
                        && (var8 = (var10 = (AppEngSlot)var6).getInventory()) instanceof ConfigMenuInventory
                        && (var15 = (ConfigMenuInventory)var8).getDelegate().getMode() == Mode.STORAGE) {
                        GenericStackInv var16 = var15.getDelegate();
                        int var11 = var10.getSlotIndex();
                        if (var2 == InventoryAction.FILL_ITEM) {
                            AEKey var9 = var16.getKey(var11);
                            this.handleFillingHeldItem((var3x, var5) -> var16.extract(var11, var9, var3x, var5), var9);
                        } else if (var2 == InventoryAction.EMPTY_ITEM) {
                            this.handleEmptyHeldItem((var2x, var3x, var5) -> var16.insert(var11, var2x, var3x, var5));
                        }
                    }

                    if (var2 == InventoryAction.MOVE_REGION) {
                        SlotSemantic var12;
                        if ((var12 = this.getSlotSemantic(var6)) != null) {
                            for (Slot var13 : List.copyOf(this.getSlots(var12))) {
                                this.quickMoveStack(var1, var13.index);
                            }
                        } else {
                            this.quickMoveStack(var1, var6.index);
                        }
                    }

                    super.doAction(var1, var2, var3, var4);
                }
            }
        }
    }

    private void ㅤࣦࣵࣥ(FakeSlot var1, InventoryAction var2) {
        ItemStack var3 = this.getCarried();
        switch (var2) {
            case PICKUP_OR_SET_DOWN:
                var1.increase(var3);
                return;
            case PLACE_SINGLE:
                if (!var3.isEmpty()) {
                    ItemStack var6;
                    (var6 = var3.copy()).setCount(1);
                    var1.increase(var6);
                    return;
                }
                break;
            case SPLIT_OR_PLACE_SINGLE:
                if (!var1.getItem().isEmpty()) {
                    var1.decrease(var3);
                    return;
                }

                if (!var3.isEmpty()) {
                    ItemStack var5;
                    (var5 = var3.copy()).setCount(1);
                    var1.set(var5);
                    return;
                }
                break;
            case EMPTY_ITEM:
                EmptyingAction var4;
                if ((var4 = ContainerItemStrategies.getEmptyingAction(var3)) != null) {
                    var1.set(GenericStack.wrapInItemStack(var4.what(), var4.maxAmount()));
                }
        }
    }

    @NotNull
    public ItemStack quickMoveStack(Player var1, int var2) {
        return super.quickMoveStack(var1, var2);
    }

    public void ㅤࣦࣵࣥ(int var1) {
        ㅤ࣭࣬ࣨ var2 = this.ㅤ࣯ࣴ࣪();
        this.ㅤࣰࣶࣷ.ㅤࣦࣵࣥ(new ㅤࣵࣤ࣪.ㅤࣩࣸࣻ(var2, var1));
    }

    @Override
    public void gtolib$modifyPatter(Integer var1) {
        this.getEncoding().ㅤࣦࣵࣥ(var1);
    }

    @Override
    public void gtolib$clearSecOutput() {
        this.getEncoding().ㅤ࣮࣭ࣺ();
    }

    @Override
    public void gtolib$addRecipe(String var1) {
        this.getEncoding().ㅤࣦࣵࣥ(var1);
    }

    @Override
    public void gtolib$addUUID(UUID var1) {
        this.getEncoding().ㅤࣦࣵࣥ(var1);
    }

    public IConfigManager getConfigManager() {
        return this.ㅤࣩ࣭ࣨ.getConfigManager();
    }

    @Nullable
    public IClientRepo getClientRepo() {
        return this.getEncoding().getClientRepo();
    }

    public void ㅤࣱࣳࣥ() {
        this.updatePatterns = true;
    }

    @Generated
    public ㅤࣵࣤ࣪ getEncoding() {
        return this.ㅤࣰࣶࣷ;
    }

    @Generated
    public ㅤ࣯ࣹࣻ ㅤࣹࣳࣷ() {
        return this.ㅤࣩ࣭ࣨ;
    }

    @Generated
    public List<RestrictedInputSlot> ㅤࣲ࣯ࣣ() {
        return this.ㅤ࣬ࣾࣨ;
    }

    @Generated
    public ㅤࣹࣻࣾ ㅤࣲࣦࣻ() {
        return this.ㅤࣲ࣮ࣤ;
    }

    @Generated
    public ㅤࣶࣣࣳ ㅤ࣭ࣤࣳ() {
        return this.ㅤ࣮࣭ࣺ;
    }

    @Generated
    public SortOrder getSortBy() {
        return this.ㅤࣦࣨࣻ;
    }

    @Generated
    public SortDir getSortDir() {
        return this.ㅤ࣯ࣴ࣪;
    }

    @Generated
    public ViewItems getSortDisplay() {
        return this.ㅤࣱࣳࣥ;
    }

    @Generated
    public TypeFilter getTypeFilter() {
        return this.ㅤࣥࣼࣷ;
    }

    @Generated
    public ㅤࣰࣺࣺ ㅤࣰࣥࣳ() {
        return this.ㅤࣹࣳࣷ;
    }

    @Generated
    public ㅤࣽࣵ࣪ ㅤ࣭ࣩࣶ() {
        return this.ㅤࣲ࣯ࣣ;
    }

    @Generated
    public ㅤࣦ࣮ࣾ ㅤࣹࣦ࣪() {
        return this.ㅤࣲࣦࣻ;
    }

    @Generated
    public boolean ㅤࣲࣶࣥ() {
        return this.ㅤ࣭ࣤࣳ;
    }

    @Generated
    public boolean ㅤࣩࣴࣻ() {
        return this.ㅤࣰࣥࣳ;
    }

    @Nullable
    @Generated
    public ResourceLocation ㅤ࣮ࣽࣨ() {
        return this.ㅤ࣭ࣩࣶ;
    }

    @Generated
    public boolean ㅤࣹ࣪ࣵ() {
        return this.ㅤࣹࣦ࣪;
    }

    @Generated
    public boolean ㅤ࣫ࣼࣴ() {
        return this.ㅤࣲࣶࣥ;
    }

    @Generated
    public boolean ㅤࣱࣾࣧ() {
        return this.ㅤࣩࣴࣻ;
    }

    @Generated
    public boolean ㅤࣰࣶࣷ() {
        return this.ㅤ࣮ࣽࣨ;
    }

    @Generated
    public int ㅤࣩ࣭ࣨ() {
        return this.ㅤࣹ࣪ࣵ;
    }

    @Generated
    public Runnable ㅤ࣬ࣾࣨ() {
        return this.ㅤࣶࣵࣤ;
    }

    @Generated
    public ToolboxMenu ㅤࣲ࣮ࣤ() {
        return this.ㅤࣲࣦࣵ;
    }

    @Generated
    public void ㅤࣦࣵࣥ(ㅤࣹࣻࣾ var1) {
        this.ㅤࣲ࣮ࣤ = var1;
    }

    @Generated
    public void ㅤࣦࣵࣥ(ㅤࣶࣣࣳ var1) {
        this.ㅤ࣮࣭ࣺ = var1;
    }

    @Generated
    public void ㅤࣦࣵࣥ(SortOrder var1) {
        this.ㅤࣦࣨࣻ = var1;
    }

    @Generated
    public void ㅤࣦࣵࣥ(SortDir var1) {
        this.ㅤ࣯ࣴ࣪ = var1;
    }

    @Generated
    public void ㅤࣦࣵࣥ(ViewItems var1) {
        this.ㅤࣱࣳࣥ = var1;
    }

    @Generated
    public void ㅤࣦࣵࣥ(TypeFilter var1) {
        this.ㅤࣥࣼࣷ = var1;
    }

    @Generated
    public void ㅤࣦࣵࣥ(ㅤࣰࣺࣺ var1) {
        this.ㅤࣹࣳࣷ = var1;
    }

    @Generated
    public void ㅤࣦࣵࣥ(ㅤࣽࣵ࣪ var1) {
        this.ㅤࣲ࣯ࣣ = var1;
    }

    @Generated
    public void ㅤࣦࣵࣥ(ㅤࣦ࣮ࣾ var1) {
        this.ㅤࣲࣦࣻ = var1;
    }

    @Generated
    public void ㅤࣦࣵࣥ(boolean var1) {
        this.ㅤ࣭ࣤࣳ = var1;
    }

    @Generated
    public void ㅤࣺ࣬ࣾ(boolean var1) {
        this.ㅤࣰࣥࣳ = var1;
    }

    @Generated
    public void ㅤࣦࣵࣥ(@Nullable ResourceLocation var1) {
        this.ㅤ࣭ࣩࣶ = var1;
    }

    @Generated
    public void ㅤ࣮࣭ࣺ(boolean var1) {
        this.ㅤࣹࣦ࣪ = var1;
    }

    @Generated
    public void ㅤࣦࣨࣻ(boolean var1) {
        this.ㅤࣲࣶࣥ = var1;
    }

    @Generated
    public void ㅤ࣯ࣴ࣪(boolean var1) {
        this.ㅤࣩࣴࣻ = var1;
    }

    @Generated
    public void ㅤࣱࣳࣥ(boolean var1) {
        this.ㅤ࣮ࣽࣨ = var1;
    }

    @Generated
    public void ㅤࣺ࣬ࣾ(int var1) {
        this.ㅤࣹ࣪ࣵ = var1;
    }

    @Generated
    public void ㅤࣦࣵࣥ(Runnable var1) {
        this.ㅤࣶࣵࣤ = var1;
    }
}
