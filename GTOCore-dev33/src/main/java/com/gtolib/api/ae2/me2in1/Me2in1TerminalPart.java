package com.gtolib.api.ae2.me2in1;

import appeng.api.config.Settings;
import appeng.api.config.ShowPatternProviders;
import appeng.api.config.SortDir;
import appeng.api.config.SortOrder;
import appeng.api.config.TypeFilter;
import appeng.api.config.ViewItems;
import appeng.api.inventories.InternalInventory;
import appeng.api.networking.IGrid;
import appeng.api.parts.IPartItem;
import appeng.api.parts.IPartModel;
import appeng.api.storage.MEStorage;
import appeng.menu.ISubMenu;
import appeng.menu.MenuOpener;
import appeng.menu.locator.MenuLocators;
import appeng.parts.PartModel;
import appeng.util.ConfigManager;
import appeng.util.inv.AppEngInternalInventory;
import com.glodblock.github.extendedae.common.parts.PartExPatternAccessTerminal;
import com.gto.ae.api.config.ExtendedSettings;
import com.gto.ae.menu.ShowMolecularAssembler;
import com.gtolib.GTOCore;
import com.gtolib.ㅤࣰࣱࣵ;
import com.gtolib.ㅤࣶࣣࣳ;
import com.gtolib.ㅤࣲࣽࣼ;
import com.gtolib.api.ae2.GTOSettings;
import java.util.Arrays;
import java.util.List;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.Vec3;

public class Me2in1TerminalPart extends PartExPatternAccessTerminal implements ㅤࣲࣽࣼ {
    public static List<ResourceLocation> MODELS = Arrays.asList(GTOCore.id("part/me2in1_off"), GTOCore.id("part/me2in1_on"));
    public static final IPartModel ㅤࣺ࣬ࣾ = new PartModel(new ResourceLocation[]{MODEL_BASE, MODELS.get(0), MODEL_STATUS_OFF});
    public static final IPartModel ㅤ࣮࣭ࣺ = new PartModel(new ResourceLocation[]{MODEL_BASE, MODELS.get(1), MODEL_STATUS_ON});
    public static final IPartModel ㅤࣦࣨࣻ = new PartModel(new ResourceLocation[]{MODEL_BASE, MODELS.get(1), MODEL_STATUS_HAS_CHANNEL});
    private final ㅤࣰࣱࣵ ㅤ࣯ࣴ࣪ = new ㅤࣰࣱࣵ(this);
    private final AppEngInternalInventory ㅤࣱࣳࣥ = new AppEngInternalInventory(this, 5);
    private final ConfigManager ㅤࣥࣼࣷ = new ConfigManager(this::saveChanges);

    public Me2in1TerminalPart(IPartItem<?> var1) {
        super(var1);
        this.ㅤࣥࣼࣷ.registerSetting(Settings.SORT_BY, SortOrder.NAME);
        this.ㅤࣥࣼࣷ.registerSetting(Settings.VIEW_MODE, ViewItems.ALL);
        this.ㅤࣥࣼࣷ.registerSetting(Settings.TYPE_FILTER, TypeFilter.ALL);
        this.ㅤࣥࣼࣷ.registerSetting(Settings.SORT_DIRECTION, SortDir.ASCENDING);
        this.ㅤࣥࣼࣷ.registerSetting(Settings.TERMINAL_SHOW_PATTERN_PROVIDERS, ShowPatternProviders.VISIBLE);
        this.ㅤࣥࣼࣷ.registerSetting(ExtendedSettings.TERMINAL_SHOW_MOLECULAR_ASSEMBLERS, ShowMolecularAssembler.ALL);
        this.ㅤࣥࣼࣷ.registerSetting(GTOSettings.ㅤࣺ࣬ࣾ, ㅤࣶࣣࣳ.INVENTORY_OR_BUFFER);
    }

    @Override
    public ㅤࣰࣱࣵ ㅤࣺ࣬ࣾ() {
        return this.ㅤ࣯ࣴ࣪;
    }

    public MEStorage getInventory() {
        IGrid var1;
        return (var1 = this.getMainNode().getGrid()) != null ? var1.getStorageService().getInventory() : null;
    }

    public ConfigManager ㅤ࣮࣭ࣺ() {
        return this.ㅤࣥࣼࣷ;
    }

    public ItemStack getMainMenuIcon() {
        return this.getPartItem().asItem().getDefaultInstance();
    }

    public InternalInventory getViewCellStorage() {
        return this.ㅤࣱࣳࣥ;
    }

    public void saveChanges() {
        this.getHost().markForSave();
    }

    public void onChangeInventory(InternalInventory var1, int var2) {
        this.getHost().markForSave();
    }

    public void clearContent() {
        super.clearContent();
        this.ㅤࣱࣳࣥ.clear();
        this.ㅤ࣯ࣴ࣪.ㅤࣦࣨࣻ().clear();
    }

    public void readFromNBT(CompoundTag var1) {
        super.readFromNBT(var1);
        this.ㅤࣥࣼࣷ.readFromNBT(var1);
        this.ㅤࣱࣳࣥ.readFromNBT(var1, "viewCell");
        this.ㅤ࣯ࣴ࣪.ㅤࣦࣵࣥ(var1);
    }

    public void writeToNBT(CompoundTag var1) {
        super.writeToNBT(var1);
        this.ㅤࣥࣼࣷ.writeToNBT(var1);
        this.ㅤࣱࣳࣥ.writeToNBT(var1, "viewCell");
        this.ㅤ࣯ࣴ࣪.ㅤࣺ࣬ࣾ(var1);
    }

    public void addAdditionalDrops(List<ItemStack> var1, boolean var2) {
        super.addAdditionalDrops(var1, var2);

        for (ItemStack var3 : this.ㅤ࣯ࣴ࣪.ㅤࣦࣨࣻ()) {
            var1.add(var3);
        }
    }

    @Override
    public void ㅤࣦࣵࣥ() {
        this.getHost().markForSave();
    }

    public MenuType<?> ㅤࣦࣵࣥ(Player var1) {
        return Me2in1Menu.TYPE;
    }

    public boolean onPartActivate(Player var1, InteractionHand var2, Vec3 var3) {
        if (!var1.level().isClientSide) {
            MenuOpener.open(this.ㅤࣦࣵࣥ(var1), var1, MenuLocators.forPart(this));
        }

        return true;
    }

    public void returnToMainMenu(Player var1, ISubMenu var2) {
        MenuOpener.open(this.ㅤࣦࣵࣥ(var1), var1, var2.getLocator(), true);
    }

    public IPartModel getStaticModels() {
        return this.selectModel(ㅤࣺ࣬ࣾ, ㅤ࣮࣭ࣺ, ㅤࣦࣨࣻ);
    }
}
