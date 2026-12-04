package com.gtolib.api.ae2.me2in1;

import appeng.client.gui.AESubScreen;
import appeng.client.gui.widgets.AECheckbox;
import appeng.client.gui.widgets.TabButton;
import appeng.core.localization.GuiText;
import appeng.menu.SlotSemantics;
import com.gtolib.api.annotation.KeepName;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.entity.ItemRenderer;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.world.item.ItemStack;

@KeepName
public class TerminalSettingsScreen<C extends Me2in1Menu> extends AESubScreen<C, Me2in1Screen<C>> {
    private final AECheckbox ㅤࣦࣵࣥ;
    private final AECheckbox ㅤࣺ࣬ࣾ;
    private final AECheckbox ㅤ࣮࣭ࣺ;
    private final AECheckbox ㅤࣦࣨࣻ;
    private final AECheckbox ㅤ࣯ࣴ࣪;
    private final AECheckbox ㅤࣱࣳࣥ;
    private final AECheckbox ㅤࣥࣼࣷ;
    private final AECheckbox ㅤࣹࣳࣷ;
    private final AECheckbox ㅤࣲ࣯ࣣ;

    public TerminalSettingsScreen(Me2in1Screen<C> var1) {
        super(var1, "/screens/terminals/terminal_settings.json");
        this.ㅤ࣮࣭ࣺ();
        MutableComponent var3 = Component.literal("EMI");
        boolean var2 = false;
        this.ㅤࣦࣵࣥ = this.widgets.addCheckbox("pinAutoCraftedItemsCheckbox", GuiText.TerminalSettingsPinAutoCraftedItems.text(), this::ㅤ࣯ࣴ࣪);
        this.ㅤࣺ࣬ࣾ = this.widgets.addCheckbox("notifyForFinishedCraftingJobsCheckbox", GuiText.TerminalSettingsNotifyForFinishedJobs.text(), this::ㅤ࣯ࣴ࣪);
        this.ㅤ࣮࣭ࣺ = this.widgets.addCheckbox("clearGridOnCloseCheckbox", GuiText.TerminalSettingsClearGridOnClose.text(), this::ㅤ࣯ࣴ࣪);
        this.ㅤࣦࣨࣻ = this.widgets.addCheckbox("useInternalSearchRadio", GuiText.SearchSettingsUseInternalSearch.text(), this::ㅤࣦࣵࣥ);
        this.ㅤࣦࣨࣻ.setRadio(true);
        this.ㅤ࣯ࣴ࣪ = this.widgets.addCheckbox("useExternalSearchRadio", GuiText.SearchSettingsUseExternalSearch.text(new Object[]{var3}), this::ㅤࣺ࣬ࣾ);
        this.ㅤ࣯ࣴ࣪.setRadio(true);
        this.ㅤ࣯ࣴ࣪.active = var2;
        this.ㅤࣱࣳࣥ = this.widgets.addCheckbox("rememberCheckbox", GuiText.SearchSettingsRememberSearch.text(), this::ㅤ࣯ࣴ࣪);
        this.ㅤࣥࣼࣷ = this.widgets.addCheckbox("autoFocusCheckbox", GuiText.SearchSettingsAutoFocus.text(), this::ㅤ࣯ࣴ࣪);
        this.ㅤࣹࣳࣷ = this.widgets.addCheckbox("syncWithExternalCheckbox", GuiText.SearchSettingsSyncWithExternal.text(new Object[]{var3}), this::ㅤ࣯ࣴ࣪);
        this.ㅤࣲ࣯ࣣ = this.widgets.addCheckbox("clearExternalCheckbox", GuiText.SearchSettingsClearExternal.text(new Object[]{var3}), this::ㅤ࣯ࣴ࣪);
        this.ㅤࣦࣨࣻ();
    }

    protected void init() {
        super.init();
        this.setSlotsHidden(SlotSemantics.TOOLBOX, true);
    }

    private void ㅤࣦࣵࣥ() {
        this.ㅤࣦࣨࣻ.setSelected(true);
        this.ㅤ࣯ࣴ࣪.setSelected(false);
        this.ㅤ࣯ࣴ࣪();
    }

    private void ㅤࣺ࣬ࣾ() {
        this.ㅤࣦࣨࣻ.setSelected(false);
        this.ㅤ࣯ࣴ࣪.setSelected(true);
        this.ㅤ࣯ࣴ࣪();
    }

    private void ㅤ࣮࣭ࣺ() {
        ItemStack var1;
        Component var2 = (var1 = ((Me2in1Menu)this.menu).ㅤࣹࣳࣷ().getMainMenuIcon()).getHoverName();
        ItemRenderer var3 = Minecraft.getInstance().getItemRenderer();
        TabButton var4 = new TabButton(var1, var2, var1x -> this.returnToParent());
        this.widgets.add("back", var4);
    }

    private void ㅤࣦࣨࣻ() {
        this.ㅤࣦࣵࣥ.setSelected(this.config.isPinAutoCraftedItems());
        this.ㅤࣺ࣬ࣾ.setSelected(this.config.isNotifyForFinishedCraftingJobs());
        this.ㅤ࣮࣭ࣺ.setSelected(this.config.isClearGridOnClose());
        this.ㅤࣦࣨࣻ.setSelected(!this.config.isUseExternalSearch());
        this.ㅤ࣯ࣴ࣪.setSelected(this.config.isUseExternalSearch());
        this.ㅤࣱࣳࣥ.setSelected(this.config.isRememberLastSearch());
        this.ㅤࣥࣼࣷ.setSelected(this.config.isAutoFocusSearch());
        this.ㅤࣹࣳࣷ.setSelected(this.config.isSyncWithExternalSearch());
        this.ㅤࣲ࣯ࣣ.setSelected(this.config.isClearExternalSearchOnOpen());
        this.ㅤࣱࣳࣥ.visible = this.ㅤࣦࣨࣻ.isSelected();
        this.ㅤࣥࣼࣷ.visible = this.ㅤࣦࣨࣻ.isSelected();
        this.ㅤࣹࣳࣷ.visible = this.ㅤࣦࣨࣻ.isSelected();
        this.ㅤࣲ࣯ࣣ.visible = this.ㅤ࣯ࣴ࣪.isSelected();
    }

    private void ㅤ࣯ࣴ࣪() {
        this.config.setUseExternalSearch(this.ㅤ࣯ࣴ࣪.isSelected());
        this.config.setRememberLastSearch(this.ㅤࣱࣳࣥ.isSelected());
        this.config.setAutoFocusSearch(this.ㅤࣥࣼࣷ.isSelected());
        this.config.setSyncWithExternalSearch(this.ㅤࣹࣳࣷ.isSelected());
        this.config.setClearExternalSearchOnOpen(this.ㅤࣲ࣯ࣣ.isSelected());
        this.config.setPinAutoCraftedItems(this.ㅤࣦࣵࣥ.isSelected());
        this.config.setNotifyForFinishedCraftingJobs(this.ㅤࣺ࣬ࣾ.isSelected());
        this.config.setClearGridOnClose(this.ㅤ࣮࣭ࣺ.isSelected());
        this.ㅤࣦࣨࣻ();
    }
}
