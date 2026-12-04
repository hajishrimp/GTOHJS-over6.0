package com.gtolib.api.ae2.me2in1;

import appeng.api.behaviors.EmptyingAction;
import appeng.api.config.ActionItems;
import appeng.api.config.Settings;
import appeng.api.config.SortDir;
import appeng.api.config.SortOrder;
import appeng.api.config.TypeFilter;
import appeng.api.config.ViewItems;
import appeng.api.crafting.PatternDetailsHelper;
import appeng.api.implementations.blockentities.PatternContainerGroup;
import appeng.api.stacks.GenericStack;
import appeng.api.storage.AEKeyFilter;
import appeng.client.gui.AEBaseScreen;
import appeng.client.gui.AESubScreen;
import appeng.client.gui.ICompositeWidget;
import appeng.client.gui.Icon;
import appeng.client.gui.me.common.PendingCraftingJobs;
import appeng.client.gui.me.common.PinnedKeys;
import appeng.client.gui.me.common.Repo;
import appeng.client.gui.me.common.RepoSlot;
import appeng.client.gui.me.common.StackSizeRenderer;
import appeng.client.gui.me.common.PinnedKeys.PinInfo;
import appeng.client.gui.me.common.PinnedKeys.PinReason;
import appeng.client.gui.me.patternaccess.PatternContainerRecord;
import appeng.client.gui.me.patternaccess.PatternSlot;
import appeng.client.gui.style.PaletteColor;
import appeng.client.gui.style.ScreenStyle;
import appeng.client.gui.style.Text;
import appeng.client.gui.widgets.AETextField;
import appeng.client.gui.widgets.ActionButton;
import appeng.client.gui.widgets.IconButton;
import appeng.client.gui.widgets.Scrollbar;
import appeng.client.gui.widgets.ServerSettingToggleButton;
import appeng.client.gui.widgets.SettingToggleButton;
import appeng.client.gui.widgets.TabButton;
import appeng.client.gui.widgets.ToggleButton;
import appeng.client.gui.widgets.TabButton.Style;
import appeng.client.guidebook.document.LytRect;
import appeng.client.guidebook.render.SimpleRenderContext;
import appeng.core.AEConfig;
import appeng.core.localization.GuiText;
import appeng.core.sync.network.NetworkHandler;
import appeng.core.sync.packets.InventoryActionPacket;
import appeng.core.sync.packets.SwitchGuisPacket;
import appeng.helpers.InventoryAction;
import appeng.integration.abstraction.ItemListMod;
import appeng.items.storage.ViewCellItem;
import appeng.menu.SlotSemantic;
import appeng.menu.SlotSemantics;
import appeng.menu.me.common.GridInventoryEntry;
import appeng.menu.me.crafting.CraftingStatusMenu;
import appeng.menu.slot.AppEngSlot;
import appeng.util.inv.AppEngInternalInventory;
import com.glodblock.github.extendedae.client.button.HighlightButton;
import com.glodblock.github.extendedae.client.gui.GuiExPatternTerminal;
import com.glodblock.github.extendedae.client.gui.GuiExPatternTerminal.PatternProviderInfo;
import com.glodblock.github.extendedae.util.FCUtil;
import com.glodblock.github.extendedae.util.MessageUtil;
import com.google.common.collect.HashMultimap;
import com.google.common.collect.ImmutableSet;
import com.gto.ae.client.gui.IconsExtended;
import com.gto.ae.core.localization.ExtendedLangs;
import com.gto.ae.hooks.gui.menu.IRepoSlot;
import com.gto.datasynclib.util.holder.ObjHolder;
import com.gto.fastcollection.fastutil.O2OOpenCacheHashMap;
import com.gto.fastcollection.fastutil.OpenCacheHashSet;
import com.gtocore.integration.jech.PinYinUtils;
import com.gtolib.ㅤ࣪ࣳࣷ;
import com.gtolib.ㅤ࣭ࣴࣧ;
import com.gtolib.ㅤ࣮ࣦ࣬;
import com.gtolib.ㅤࣲ࣫ࣥ;
import com.gtolib.ㅤࣶࣣࣳ;
import com.gtolib.ㅤࣲࣴ࣫;
import com.gtolib.ㅤ࣯ࣵࣷ;
import com.gtolib.ㅤࣹࣻࣾ;
import com.gtolib.api.ae2.GTOSettings;
import com.gtolib.api.annotation.KeepName;
import com.mojang.blaze3d.vertex.PoseStack;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.ints.IntArrayList;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap;
import it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.Map.Entry;
import java.util.function.Consumer;
import lombok.Generated;
import net.minecraft.Util;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.client.renderer.Rect2i;
import net.minecraft.core.BlockPos;
import net.minecraft.core.NonNullList;
import net.minecraft.locale.Language;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.FormattedText;
import net.minecraft.util.FormattedCharSequence;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.ClickType;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import yalter.mousetweaks.api.MouseTweaksDisableWheelTweak;

@MouseTweaksDisableWheelTweak
@KeepName
public class Me2in1Screen<MENU extends Me2in1Menu> extends GuiExPatternTerminal<MENU> implements ㅤࣹࣻࣾ {
    private static final String ㅤ࣮࣭ࣺ = "entriesShown";
    private static final int ㅤࣦࣨࣻ = -9999;
    private static final int ㅤ࣯ࣴ࣪ = -2147483648;
    private final ㅤ࣭ࣴࣧ ㅤࣱࣳࣥ;
    private final ServerSettingToggleButton<ㅤࣶࣣࣳ> ㅤࣥࣼࣷ;
    private final SettingToggleButton<ViewItems> ㅤࣹࣳࣷ;
    private final SettingToggleButton<TypeFilter> ㅤࣲ࣯ࣣ;
    private final SettingToggleButton<SortOrder> ㅤࣲࣦࣻ;
    private final SettingToggleButton<SortDir> ㅤ࣭ࣤࣳ;
    private final ToggleButton ㅤࣰࣥࣳ;
    private final AETextField ㅤ࣭ࣩࣶ;
    private final AETextField ㅤࣹࣦ࣪;
    private static String ㅤࣲࣶࣥ = "";
    private RepoSlot[] ㅤࣩࣴࣻ = new RepoSlot[16];
    private final ㅤ࣪ࣳࣷ ㅤ࣮ࣽࣨ;
    private final ㅤࣲ࣫ࣥ ㅤࣹ࣪ࣵ;
    private final ㅤ࣮ࣦ࣬ ㅤ࣫ࣼࣴ;
    public final TabButton ㅤࣦࣵࣥ;
    private final Map<String, AbstractWidget> ㅤࣱࣾࣧ = new O2OOpenCacheHashMap();
    private ImmutableSet<ItemStack> ㅤࣰࣶࣷ = ImmutableSet.of();
    public final Repo ㅤࣺ࣬ࣾ;
    private final ArrayList<PatternContainerGroup> ㅤࣩ࣭ࣨ = new ArrayList<>();
    private final ArrayList<Me2in1Screen.ㅤ࣯ࣩࣥ> ㅤ࣬ࣾࣨ = new ArrayList<>();
    private PatternContainerGroup ㅤࣲ࣮ࣤ;
    private long ㅤࣶࣵࣤ;
    private final ToggleButton ㅤࣲࣦࣵ;
    private final ArrayList<ㅤ࣯ࣵࣷ> ㅤࣶࣾࣷ = new ArrayList<>(6);
    private final Reference2IntOpenHashMap<ㅤ࣯ࣵࣷ> ㅤ࣬ࣻࣤ = new Reference2IntOpenHashMap(8);
    private final ArrayList<Rect2i> ㅤࣶࣻࣧ = new ArrayList<>();
    private final IntArrayList ㅤࣳࣥࣸ = new IntArrayList();
    private final Consumer<Rect2i> ㅤࣺ࣪ࣼ = this::ㅤࣦࣵࣥ;
    private int ㅤࣶࣹࣳ;
    private final Reference2ObjectOpenHashMap<Slot, ㅤ࣯ࣵࣷ> ㅤ࣯࣫ࣼ = new Reference2ObjectOpenHashMap();
    private final ArrayList<AppEngSlot> ㅤࣣࣻ࣬ = new ArrayList<>();
    private final ArrayList<Slot> ㅤࣩࣨࣴ = new ArrayList<>();
    private final IntArrayList ㅤ࣮࣮ࣷ = new IntArrayList();
    private final ArrayList<AbstractWidget> ㅤࣲࣹ࣬ = new ArrayList<>();
    private final Consumer<AbstractWidget> ㅤࣾࣼࣼ = this::ㅤࣦࣵࣥ;
    private int ㅤ࣮ࣩࣳ;
    private int ㅤࣥࣨࣻ = -2147483648;
    private int ㅤ࣯ࣸࣨ;
    private final ArrayList<String> ㅤࣼࣨࣽ = new ArrayList<>();
    private static final ArrayList<String> ㅤࣣࣸࣴ = new ArrayList<>();
    private static final long ㅤࣦࣻࣧ = 1000L;
    private final long ㅤࣲ࣮࣭ = Util.getMillis();
    private boolean ㅤࣧࣼࣤ = false;
    private static final int ㅤࣰࣹࣳ = 22;
    private static final int ㅤࣲࣺ࣬ = 6;
    private static final int ㅤࣰࣱࣽ = 51;
    private static final int ㅤ࣪ࣴ࣪ = 2;
    private static final int ㅤࣲࣵࣴ = 155;
    private static final int ㅤࣰࣦࣸ = 500;
    private static final int ㅤࣣࣾࣤ = 30;
    private static final int ㅤࣶࣶ࣫ = 18;
    private static final int ㅤࣴ࣫ࣧ = 18;

    public Me2in1Screen(final MENU var1, Inventory var2, Component var3, ScreenStyle var4) {
        super(var1, var2, var3, var4);
        this.searchInField.setTooltipMessage(Collections.singletonList(Component.translatable("gtocore.ae.appeng.me2in1.search_in")));
        this.searchOutField.setTooltipMessage(Collections.singletonList(Component.translatable("gtocore.ae.appeng.me2in1.search_out")));
        var1.getEncoding().setGui((var1x, var2x) -> var1.getEncoding().ㅤࣰࣥࣳ().updateView());
        Scrollbar var5;
        (var5 = new Scrollbar(Scrollbar.SMALL)).setCaptureMouseWheel(false);
        this.ㅤ࣮ࣽࣨ = new ㅤ࣪ࣳࣷ(this, var5, this::ㅤࣺ࣬ࣾ, this.ㅤࣩࣴࣻ);
        this.widgets.add("mepanel", this.ㅤ࣮ࣽࣨ);
        this.ㅤࣹ࣪ࣵ = new ㅤࣲ࣫ࣥ(this);
        this.widgets.add("exPatternTerminalPanel", this.ㅤࣹ࣪ࣵ);
        this.ㅤ࣫ࣼࣴ = new ㅤ࣮ࣦ࣬(this);
        this.widgets.add("playerInvPanel", this.ㅤ࣫ࣼࣴ);
        this.ㅤࣺ࣬ࣾ = new Repo(var5, var1);
        var1.getEncoding().setClientRepo(this.ㅤࣺ࣬ࣾ);
        this.ㅤࣺ࣬ࣾ.setUpdateViewListener(this.ㅤ࣮ࣽࣨ::ㅤࣩࣴࣻ);
        this.ㅤࣺ࣬ࣾ.setRowSize(this.ㅤ࣮ࣽࣨ.ㅤ࣮ࣩࣳ());
        this.ㅤࣺ࣬ࣾ.setShowManualPinnedRow(this.config.isShowManualPinnedRow());
        this.ㅤ࣭ࣩࣶ = this.ㅤ࣮ࣽࣨ.ㅤࣹ࣪ࣵ();
        this.ㅤࣹࣦ࣪ = this.ㅤࣹ࣪ࣵ.ㅤࣦࣵࣥ(this.widgets.addTextField("search_provider"));
        this.ㅤࣹࣦ࣪.setResponder(var1x -> {
            this.ㅤࣺ࣬ࣾ();
            ㅤࣲࣶࣥ = var1x;
        });
        this.ㅤࣹࣦ࣪.setPlaceholder(GuiText.SearchPlaceholder.text());
        this.ㅤࣹࣦ࣪.setTooltipMessage(Collections.singletonList(Component.translatable("gtocore.ae.appeng.me2in1.search_provider")));
        if ((((Me2in1Menu)this.getMenu()).isReturnedFromSubScreen() || AEConfig.instance().isRememberLastSearch()) && ㅤ࣪ࣳࣷ.ㅤࣺ࣬ࣾ != null && !ㅤ࣪ࣳࣷ.ㅤࣺ࣬ࣾ.isEmpty()
            )
         {
            this.ㅤ࣭ࣩࣶ.setValue(ㅤ࣪ࣳࣷ.ㅤࣺ࣬ࣾ);
            this.ㅤ࣭ࣩࣶ.selectAll();
            this.ㅤࣺ࣬ࣾ(ㅤ࣪ࣳࣷ.ㅤࣺ࣬ࣾ);
        }

        this.ㅤࣱࣳࣥ = new ㅤ࣭ࣴࣧ(this);
        this.widgets.add("encodingModule", this.ㅤࣱࣳࣥ);
        this.ㅤࣥࣼࣷ = (ServerSettingToggleButton<ㅤࣶࣣࣳ>)this.addToLeftToolbar(new ServerSettingToggleButton(GTOSettings.ㅤࣺ࣬ࣾ, ㅤࣶࣣࣳ.INVENTORY_OR_BUFFER));
        this.ㅤࣲࣦࣻ = this.ㅤ࣮ࣽࣨ.ㅤࣦࣵࣥ(new ServerSettingToggleButton(Settings.SORT_BY, var1.getSortBy()));
        this.ㅤࣹࣳࣷ = this.ㅤ࣮ࣽࣨ.ㅤࣦࣵࣥ(new ServerSettingToggleButton(Settings.VIEW_MODE, var1.getSortDisplay()));
        this.ㅤࣲ࣯ࣣ = this.ㅤ࣮ࣽࣨ.ㅤࣦࣵࣥ(new ServerSettingToggleButton(Settings.TYPE_FILTER, var1.getTypeFilter()));
        this.ㅤ࣭ࣤࣳ = this.ㅤ࣮ࣽࣨ.ㅤࣦࣵࣥ(new ServerSettingToggleButton(Settings.SORT_DIRECTION, var1.getSortDir()));
        this.ㅤࣰࣥࣳ = this.ㅤ࣮ࣽࣨ.ㅤࣦࣵࣥ(new ToggleButton(IconsExtended.MANUAL_PIN, IconsExtended.MANUAL_PIN_OFF, this::ㅤࣦࣵࣥ));
        this.ㅤࣰࣥࣳ.setTooltipOn(List.of(ExtendedLangs.TerminalManualPinnedRow.text(), ExtendedLangs.TerminalManualPinnedRowShown.text()));
        this.ㅤࣰࣥࣳ.setTooltipOff(List.of(ExtendedLangs.TerminalManualPinnedRow.text(), ExtendedLangs.TerminalManualPinnedRowHidden.text()));
        this.ㅤ࣮ࣽࣨ.ㅤࣦࣵࣥ(new ActionButton(ActionItems.TERMINAL_SETTINGS, () -> this.switchToScreen(new TerminalSettingsScreen<MENU>(this))));
        this.ㅤ࣮ࣽࣨ
            .ㅤࣦࣵࣥ(
                new ToggleButton(
                    Icon.OVERLAY_ON,
                    Icon.OVERLAY_OFF,
                    Component.translatable("gtocore.ae.appeng.me2in1.collapse_or_expand_toolbar"),
                    Component.translatable("gtocore.ae.appeng.me2in1.collapse_or_expand_toolbar.desc"),
                    var0 -> ㅤ࣪ࣳࣷ.ㅤࣦࣵࣥ(!ㅤ࣪ࣳࣷ.ㅤࣰࣶࣷ())
                )
            );
        var1.ㅤࣦࣵࣥ(() -> {
            this.ㅤ࣫ࣼࣴ();
            this.ㅤࣧࣼࣤ = true;
            var1.ㅤࣦࣵࣥ((Runnable)null);
        });
        this.ㅤࣦࣵࣥ = this.ㅤࣹ࣪ࣵ.ㅤࣦࣵࣥ(new TabButton(Icon.CRAFT_HAMMER, GuiText.CraftingStatus.text(), var1x -> this.ㅤࣹ࣪ࣵ()));
        this.ㅤࣦࣵࣥ.setStyle(Style.CORNER);
        this.ㅤ࣮ࣽࣨ().put("craftingStatus", this.ㅤࣦࣵࣥ);
        this.ㅤࣲࣦࣵ = (ToggleButton)this.addToLeftToolbar(new ToggleButton(Icon.SEARCH_AUTO_FOCUS, Icon.SEARCH_DEFAULT, var1.getEncoding()::ㅤࣱࣳࣥ) {
            public boolean mouseClicked(double var1x, double var3x, int var5x) {
                if (var5x == 2 && this.isMouseOver(var1x, var3x)) {
                    var1.ㅤࣦࣨࣻ();
                    return true;
                } else {
                    return super.mouseClicked(var1x, var3x, var5x);
                }
            }
        });
        this.ㅤࣲࣦࣵ
            .setTooltipOn(
                List.of(
                    Component.translatable("gtocore.ae.appeng.me2in1.auto_search"),
                    Component.translatable("gtocore.ae.appeng.me2in1.auto_search.on"),
                    Component.translatable("gtocore.ae.appeng.me2in1.auto_search.config")
                )
            );
        this.ㅤࣲࣦࣵ
            .setTooltipOff(
                List.of(
                    Component.translatable("gtocore.ae.appeng.me2in1.auto_search"),
                    Component.translatable("gtocore.ae.appeng.me2in1.auto_search.off"),
                    Component.translatable("gtocore.ae.appeng.me2in1.auto_search.config")
                )
            );
        this.addToLeftToolbar(
            new IconButton(var1x -> this.ㅤࣱࣾࣧ()) {
                protected Icon getIcon() {
                    return Icon.SCHEDULING_DEFAULT;
                }

                public List<Component> getTooltipMessage() {
                    return List.of(
                        Component.translatable("gtocore.ae.appeng.me2in1.reset_panel_position"),
                        Component.translatable("gtocore.ae.appeng.me2in1.reset_panel_position.1")
                    );
                }
            }
        );
        if ((var1.isReturnedFromSubScreen() || this.config.isRememberLastSearch()) && !ㅤࣲࣶࣥ.isBlank()) {
            this.ㅤࣹࣦ࣪.setValue(ㅤࣲࣶࣥ);
        }

        this.ㅤ࣯࣫ࣼ();
        var1.ㅤࣦࣵࣥ(this);
    }

    private void ㅤࣦࣵࣥ(boolean var1) {
        this.config.setShowManualPinnedRow(var1);
        this.ㅤࣺ࣬ࣾ.setShowManualPinnedRow(var1);
        this.ㅤࣺ࣬ࣾ.rebuildView();
        this.ㅤ࣮ࣽࣨ.ㅤࣩࣴࣻ();
    }

    private void ㅤࣹ࣪ࣵ() {
        NetworkHandler.instance().sendToServer(SwitchGuisPacket.openSubMenu(CraftingStatusMenu.TYPE));
    }

    public void onClose() {
        super.onClose();
        this.ㅤࣱࣳࣥ.ㅤࣺ࣬ࣾ();
    }

    @NotNull
    public List<Component> getTooltipFromContainerItem(@NotNull ItemStack var1) {
        ArrayList var2;
        (var2 = new ArrayList(super.getTooltipFromContainerItem(var1))).addAll(this.ㅤࣱࣳࣥ.ㅤࣦࣵࣥ(var1));
        return var2;
    }

    protected final boolean ㅤ࣭ࣩࣶ() {
        return this.ㅤࣹࣳࣷ != null && this.ㅤࣹࣳࣷ.getCurrentValue() == ViewItems.CRAFTABLE;
    }

    public void renderSlot(GuiGraphics var1, Slot var2) {
        if (var2 instanceof IRepoSlot) {
            IRepoSlot var4;
            (var4 = (IRepoSlot)var2).renderSlot(var1, this.ㅤࣺ࣬ࣾ, this.config.isUseLargeFonts(), this.ㅤ࣭ࣩࣶ());
        } else {
            super.renderSlot(var1, var2);
            if (this.ㅤࣦࣵࣥ(var2)) {
                PoseStack var3;
                (var3 = var1.pose()).pushPose();
                var3.translate(0.0F, 0.0F, 100.0F);
                StackSizeRenderer.renderSizeLabel(var1, this.font, var2.x - 11, var2.y - 11, "+", false);
                var3.popPose();
            }
        }
    }

    protected void renderTooltip(@NotNull GuiGraphics var1, int var2, int var3) {
        Slot var4 = this.hoveredSlot;
        if (this.hoveredSlot instanceof IRepoSlot) {
            IRepoSlot var5;
            (var5 = (IRepoSlot)var4)
                .renderTooltip(((Me2in1Menu)this.menu).getEncoding(), var1, var2, var3, this::drawTooltip, (var2x, var3x, var4x, var5x) -> {
                    if (var5.getEntry() != null) {
                        this.renderKeyTooltipThroughItemAPI(var2x, var5.getEntry().getWhat(), var3x, var4x, var5x);
                    }
                }, this.ㅤ࣭ࣩࣶ());
        } else if (!this.ㅤࣦࣵࣥ(var1, var2, var3)) {
            if (this.hoveredSlot != null) {
                super.renderTooltip(var1, var2, var3);
            }
        }
    }

    public boolean ㅤࣦࣵࣥ(Slot var1) {
        SlotSemantic var2;
        if ((var2 = ((Me2in1Menu)this.getMenu()).getSlotSemantic(var1)) != SlotSemantics.CRAFTING_GRID
            && var2 != SlotSemantics.PROCESSING_INPUTS
            && var2 != SlotSemantics.SMITHING_TABLE_ADDITION
            && var2 != SlotSemantics.SMITHING_TABLE_BASE
            && var2 != SlotSemantics.SMITHING_TABLE_TEMPLATE
            && var2 != SlotSemantics.STONECUTTING_INPUT) {
            return false;
        }

        GenericStack var3;
        return (var3 = GenericStack.fromItemStack(var1.getItem())) == null ? false : this.ㅤࣺ࣬ࣾ.isCraftable(var3.what());
    }

    protected EmptyingAction getEmptyingAction(Slot var1, ItemStack var2) {
        return Optional.ofNullable(this.ㅤࣱࣳࣥ.ㅤࣦࣵࣥ(var1, var2)).orElse(super.getEmptyingAction(var1, var2));
    }

    public void ㅤࣦࣵࣥ(String var1, AbstractWidget var2, Map<String, AbstractWidget> var3) {
        if (var2.isFocused()) {
            var2.setFocused(false);
        }

        var2.setX(var2.getX() + this.leftPos);
        var2.setY(var2.getY() + this.topPos);
        var3.put(var1, var2);
        this.widgets.getWidgets().put(var1, var2);
        if (var2 instanceof ICompositeWidget var4) {
            this.widgets.getCompositeWidgets().put(var1, var4);
        }

        this.addRenderableWidget(var2);
    }

    public void ㅤࣦࣵࣥ(String var1) {
        AbstractWidget var2 = (AbstractWidget)this.widgets.getWidgets().remove(var1);
        this.widgets.getCompositeWidgets().remove(var1);
        if (var2 != null) {
            this.removeWidget(var2);
        }
    }

    private void ㅤ࣫ࣼࣴ() {
        ((Me2in1Menu)this.menu).ㅤ࣮࣭ࣺ(this.ㅤ࣮ࣽࣨ);
        this.ㅤࣦࣵࣥ(this.ㅤ࣮ࣽࣨ.ㅤࣾࣼࣼ(), this.ㅤ࣮ࣽࣨ.ㅤ࣮ࣩࣳ());
        ((Me2in1Menu)this.menu).ㅤ࣮࣭ࣺ(this.ㅤࣹ࣪ࣵ);
        ((Me2in1Menu)this.menu).ㅤ࣮࣭ࣺ(this.ㅤ࣫ࣼࣴ);
        this.ㅤࣱࣳࣥ.ㅤ࣮࣭ࣺ();
    }

    private void ㅤࣱࣾࣧ() {
        this.ㅤ࣮ࣽࣨ.ㅤࣩ࣭ࣨ();
        this.ㅤ࣮ࣽࣨ.ㅤ࣬ࣾࣨ();
        this.ㅤࣹ࣪ࣵ.ㅤࣩ࣭ࣨ();
        this.ㅤࣹ࣪ࣵ.ㅤ࣬ࣾࣨ();
        this.ㅤ࣫ࣼࣴ.ㅤࣩ࣭ࣨ();
        this.ㅤ࣫ࣼࣴ.ㅤ࣬ࣾࣨ();
        this.ㅤࣱࣳࣥ.ㅤࣦࣨࣻ();
    }

    public void ㅤࣦࣵࣥ(int var1, int var2) {
        boolean var3 = this.ㅤ࣮ࣽࣨ.ㅤࣺ࣬ࣾ(var1, var2);
        this.ㅤࣺ࣬ࣾ.setRowSize(this.ㅤ࣮ࣽࣨ.ㅤ࣮ࣩࣳ());
        boolean var4;
        if (var4 = this.ㅤࣩࣴࣻ.length != this.ㅤ࣮ࣽࣨ.ㅤ࣮ࣽࣨ()) {
            this.ㅤࣰࣶࣷ();
        } else {
            this.ㅤ࣮ࣽࣨ.ㅤࣦࣵࣥ(this.ㅤࣩࣴࣻ);
        }

        if (var3 || var4) {
            this.ㅤࣺ࣬ࣾ.rebuildView();
        }

        this.ㅤ࣮ࣽࣨ.ㅤࣩࣴࣻ();
    }

    private void ㅤࣰࣶࣷ() {
        NonNullList var1;
        (var1 = ((Me2in1Menu)this.menu).slots).removeIf(var0 -> var0 instanceof RepoSlot);
        this.ㅤࣩࣴࣻ = new RepoSlot[this.ㅤ࣮ࣽࣨ.ㅤ࣮ࣽࣨ()];

        for (int var2 = 0; var2 < this.ㅤࣩࣴࣻ.length; var2++) {
            RepoSlot var3 = new RepoSlot(this.ㅤࣺ࣬ࣾ, var2, 0, 0);
            var1.add(var3);
            this.ㅤࣩࣴࣻ[var2] = var3;
        }

        this.ㅤ࣮ࣽࣨ.ㅤࣦࣵࣥ(this.ㅤࣩࣴࣻ);
        if (this.hoveredSlot instanceof RepoSlot) {
            this.hoveredSlot = null;
        }
    }

    public void init() {
        this.ㅤࣩ࣭ࣨ();
        this.ㅤࣰࣶࣷ();
        super.init();
        this.ㅤ࣮ࣽࣨ.ㅤࣩࣴࣻ();
        this.ㅤ࣬ࣾࣨ();
    }

    private void ㅤࣩ࣭ࣨ() {
        for (String var2 : new ArrayList<>(this.ㅤࣱࣾࣧ.keySet())) {
            this.ㅤࣦࣵࣥ(var2);
        }
    }

    private void ㅤ࣬ࣾࣨ() {
        this.ㅤࣱࣾࣧ.forEach((var1, var2) -> this.ㅤࣦࣵࣥ(var1, var2, this.widgets.getWidgets()));
    }

    private void ㅤࣲ࣮ࣤ() {
        this.ㅤࣥࣼࣷ.set(((Me2in1Menu)this.menu).ㅤ࣭ࣤࣳ());
        this.ㅤࣲࣦࣻ.set(((Me2in1Menu)this.menu).getSortBy());
        this.ㅤࣹࣳࣷ.set(((Me2in1Menu)this.menu).getSortDisplay());
        this.ㅤࣲ࣯ࣣ.set(((Me2in1Menu)this.menu).getTypeFilter());
        this.ㅤ࣭ࣤࣳ.set(((Me2in1Menu)this.menu).getSortDir());
        this.ㅤࣲࣦࣵ.setState(((Me2in1Menu)this.menu).ㅤࣲࣶࣥ);
    }

    public void updateBeforeRender() {
        this.ㅤ࣬ࣻࣤ();
        super.updateBeforeRender();
        this.scrollbar.setVisible(false);
        this.ㅤࣲ࣮ࣤ();
        this.ㅤࣺ࣬ࣾ.setPaused(hasShiftDown());
        this.ㅤࣰࣥࣳ.setState(this.ㅤࣺ࣬ࣾ.isShowManualPinnedRow());
        this.ㅤࣣࣻ࣬();
        this.setTextHidden("player_inventory_title", true);
    }

    private void ㅤࣺ࣬ࣾ(String var1) {
        this.ㅤࣺ࣬ࣾ.setSearchString(var1);
        this.ㅤࣺ࣬ࣾ.updateView();
        this.ㅤ࣮ࣽࣨ.ㅤࣩࣴࣻ();
    }

    private void ㅤࣦࣵࣥ(RepoSlot var1) {
        GridInventoryEntry var2;
        if ((var2 = var1.getEntry()) != null && var2.getWhat() != null) {
            PinReason var3;
            if ((var3 = this.ㅤࣺ࣬ࣾ.getPinnedRowReason(var1.getRepoViewIndex())) == PinReason.MANUAL) {
                PinnedKeys.unpin(var2.getWhat());
            } else {
                if (var3 != null) {
                    return;
                }

                PinnedKeys.pinKey(var2.getWhat(), PinReason.MANUAL);
            }

            this.ㅤࣺ࣬ࣾ.rebuildView();
            this.ㅤ࣮ࣽࣨ.ㅤࣩࣴࣻ();
        }
    }

    public boolean mouseClicked(double var1, double var3, int var5) {
        if (!this.ㅤࣶࣵࣤ()) {
            return true;
        }

        if (this.ㅤࣦࣵࣥ(var1, var3)) {
            this.ㅤ࣬ࣻࣤ();
            this.ㅤࣶࣾࣷ();
        }

        this.ㅤࣺ࣬ࣾ((int)var1 - this.leftPos, (int)var3 - this.topPos);

        try {
            return this.ㅤࣦࣵࣥ(var1, var3, var5);
        } finally {
            this.ㅤࣺ࣪ࣼ();
        }
    }

    private boolean ㅤࣦࣵࣥ(double var1, double var3, int var5) {
        if (this.ㅤ࣭ࣩࣶ.isMouseOver(var1, var3) && var5 == 1) {
            this.ㅤ࣭ࣩࣶ.setValue("");
            this.ㅤࣺ࣬ࣾ("");
        }

        if (this.ㅤࣹࣦ࣪.isMouseOver(var1, var3) && var5 == 1) {
            this.ㅤࣹࣦ࣪.setValue("");
            this.ㅤࣺ࣬ࣾ();
            ㅤࣲࣶࣥ = "";
        }

        Slot var6;
        if (hasAltDown() && (var6 = this.findSlot(var1, var3)) instanceof RepoSlot) {
            RepoSlot var10 = (RepoSlot)var6;
            this.ㅤࣦࣵࣥ(var10);
            return true;
        }

        if (Minecraft.getInstance().options.keyPickItem.matchesMouse(var5)) {
            var6 = this.findSlot(var1, var3);
            if (((Me2in1Menu)this.getMenu()).getEncoding().ㅤࣦࣵࣥ(var6)) {
                GenericStack var7 = GenericStack.fromItemStack(var6.getItem());
                IRepoSlot var8;
                if (var6 instanceof IRepoSlot && (var8 = (IRepoSlot)var6).isCraftable()) {
                    var8.handleGridInventoryEntryMouseClick(((Me2in1Menu)this.menu).getEncoding(), var5, ClickType.CLONE, this.ㅤࣦࣵࣥ(var8.getEntry()));
                    return true;
                }

                if (var7 != null) {
                    SetProcessingPatternAmountScreen var11 = new SetProcessingPatternAmountScreen<>(
                        this,
                        var7,
                        var1x -> NetworkHandler.instance()
                            .sendToServer(new InventoryActionPacket(InventoryAction.SET_FILTER, var6.index, GenericStack.wrapInItemStack(var1x)))
                    );
                    this.switchToScreen(var11);
                    return true;
                }
            }
        }

        return super.mouseClicked(var1, var3, var5);
    }

    private boolean ㅤࣦࣵࣥ(Slot var1, int var2, int var3, ClickType var4) {
        return !(var1 instanceof PatternSlot)
            && var4 == ClickType.QUICK_MOVE
            && PatternDetailsHelper.isEncodedPattern(var1.getItem())
            && ((Me2in1Menu)this.menu).ㅤ࣭ࣤࣳ() == ㅤࣶࣣࣳ.CURRENTLY_VISIBLE_ACCESSOR
            && var3 == 0;
    }

    private boolean ㅤࣦࣵࣥ(@Nullable GridInventoryEntry var1) {
        if (this.ㅤ࣭ࣩࣶ()) {
            return true;
        } else {
            return var1 != null ? var1.getStoredAmount() == 0L && var1.isCraftable() : false;
        }
    }

    public boolean mouseScrolled(double var1, double var3, double var5) {
        Slot var7;
        if (var5 != 0.0 && hasShiftDown() && (var7 = this.findSlot(var1, var3)) instanceof IRepoSlot) {
            IRepoSlot var8;
            (var8 = (IRepoSlot)var7).mouseScrolled(((Me2in1Menu)this.menu).getEncoding(), var5);
            return true;
        } else {
            return super.mouseScrolled(var1, var3, var5);
        }
    }

    protected void slotClicked(Slot var1, int var2, int var3, ClickType var4) {
        if (var1 != null) {
            if (var1 instanceof IRepoSlot) {
                IRepoSlot var7;
                (var7 = (IRepoSlot)var1).handleGridInventoryEntryMouseClick(((Me2in1Menu)this.menu).getEncoding(), var3, var4, this.ㅤࣦࣵࣥ(var7.getEntry()));
            } else if (((Me2in1Menu)this.menu).getSlotSemantic(var1) != SlotSemantics.PLAYER_INVENTORY
                || !((Me2in1Menu)this.menu).isPlayerInventorySlotLocked(var2)) {
                if (this.ㅤࣦࣵࣥ(var1, var2, var3, var4)) {
                    ((Me2in1Menu)this.menu).ㅤࣦࣵࣥ(var2);
                } else if (var1 instanceof PatternSlot var5) {
                    InventoryAction var8 = null;
                    switch (var4) {
                        case PICKUP:
                            var8 = var3 == 1 ? InventoryAction.SPLIT_OR_PLACE_SINGLE : InventoryAction.PICKUP_OR_SET_DOWN;
                            break;
                        case QUICK_MOVE:
                            var8 = var3 == 1 ? InventoryAction.PICKUP_SINGLE : InventoryAction.SHIFT_CLICK;
                            break;
                        case CLONE:
                            if (this.getPlayer().getAbilities().instabuild) {
                                var8 = InventoryAction.CREATIVE_DUPLICATE;
                            }
                        case THROW:
                    }

                    if (var8 != null) {
                        InventoryActionPacket var6 = new InventoryActionPacket(var8, -var5.getSlotIndex(), var5.getMachineInv().getServerId());
                        NetworkHandler.instance().sendToServer(var6);
                    }
                } else {
                    super.slotClicked(var1, var2, var3, var4);
                }
            }
        }
    }

    public void containerTick() {
        this.ㅤࣺ࣬ࣾ.setPower(((Me2in1Menu)this.menu).ㅤ࣮ࣽࣨ);
        super.containerTick();
        ImmutableSet var1 = ImmutableSet.copyOf(((Me2in1Menu)this.menu).getViewCells());
        if (!this.ㅤࣰࣶࣷ.equals(var1)) {
            this.ㅤࣰࣶࣷ = var1;
            this.ㅤࣺ࣬ࣾ.setPartitionList(ViewCellItem.createFilter(AEKeyFilter.none(), var1));
        }
    }

    public void drawBG(GuiGraphics var1, int var2, int var3, int var4, int var5, float var6) {
        if (this.ㅤ࣭ࣩࣶ != null) {
            this.ㅤ࣭ࣩࣶ.render(var1, var4, var5, var6);
        }

        this.ㅤࣲࣦࣵ();
        this.ㅤࣶࣾࣷ();
        this.ㅤࣶࣻࣧ();
    }

    public void render(GuiGraphics var1, int var2, int var3, float var4) {
        if (!this.ㅤࣶࣵࣤ()) {
            this.renderBackground(var1);
        } else {
            try {
                super.render(var1, var2, var3, var4);
            } finally {
                this.ㅤࣺ࣪ࣼ();
            }
        }
    }

    private boolean ㅤࣶࣵࣤ() {
        return this.ㅤࣧࣼࣤ || Util.getMillis() - this.ㅤࣲ࣮࣭ >= 1000L;
    }

    private void ㅤࣲࣦࣵ() {
        this.ㅤࣶࣻࣧ.clear();
        this.ㅤࣳࣥࣸ.clear();
        int var1 = 0;

        for (int var2 = this.ㅤࣶࣾࣷ.size(); var1 < var2; var1++) {
            this.ㅤࣶࣹࣳ = var1;
            this.ㅤࣶࣾࣷ.get(var1).ㅤࣦࣵࣥ(this.ㅤࣺ࣪ࣼ);
        }
    }

    private void ㅤࣦࣵࣥ(Rect2i var1) {
        this.ㅤࣶࣻࣧ.add(var1);
        this.ㅤࣳࣥࣸ.add(this.ㅤࣶࣹࣳ);
    }

    public void ㅤࣦࣵࣥ(ㅤ࣯ࣵࣷ var1, Slot var2) {
        this.ㅤ࣯࣫ࣼ.put(var2, var1);
    }

    private void ㅤࣶࣾࣷ() {
        NonNullList var1 = ((Me2in1Menu)this.menu).slots;
        int var2 = 0;

        for (int var3 = var1.size(); var2 < var3; var2++) {
            Slot var4;
            int var5;
            if ((var4 = (Slot)var1.get(var2)).isActive() && (var5 = this.ㅤࣺ࣬ࣾ(var4)) >= 0 && this.ㅤࣦࣵࣥ(var5, var4.x, var4.y, 16, 16)) {
                if (var4 instanceof AppEngSlot) {
                    AppEngSlot var6;
                    (var6 = (AppEngSlot)var4).setActive(false);
                    this.ㅤࣣࣻ࣬.add(var6);
                } else {
                    this.ㅤࣩࣨࣴ.add(var4);
                    this.ㅤ࣮࣮ࣷ.add(var4.x);
                    this.ㅤ࣮࣮ࣷ.add(var4.y);
                    ME2in1Helper.ㅤࣦࣵࣥ(var4, -9999, -9999);
                }
            }
        }
    }

    private int ㅤࣺ࣬ࣾ(Slot var1) {
        ㅤ࣯ࣵࣷ var2;
        if ((var2 = (ㅤ࣯ࣵࣷ)this.ㅤ࣯࣫ࣼ.get(var1)) != null) {
            return this.ㅤ࣬ࣻࣤ.getInt(var2);
        }

        int var4 = 0;

        for (int var3 = this.ㅤࣶࣾࣷ.size(); var4 < var3; var4++) {
            if (this.ㅤࣶࣾࣷ.get(var4).ㅤࣦࣵࣥ(var1)) {
                return var4;
            }
        }

        return -1;
    }

    private void ㅤ࣬ࣻࣤ() {
        int var1 = 0;

        for (int var2 = this.ㅤࣣࣻ࣬.size(); var1 < var2; var1++) {
            this.ㅤࣣࣻ࣬.get(var1).setActive(true);
        }

        this.ㅤࣣࣻ࣬.clear();
        var1 = 0;

        for (int var4 = this.ㅤࣩࣨࣴ.size(); var1 < var4; var1++) {
            ME2in1Helper.ㅤࣦࣵࣥ(this.ㅤࣩࣨࣴ.get(var1), this.ㅤ࣮࣮ࣷ.getInt(var1 << 1), this.ㅤ࣮࣮ࣷ.getInt((var1 << 1) + 1));
        }

        this.ㅤࣩࣨࣴ.clear();
        this.ㅤ࣮࣮ࣷ.clear();
    }

    private void ㅤࣶࣻࣧ() {
        this.ㅤࣥࣨࣻ = -2147483648;
        this.ㅤࣳࣥࣸ();
    }

    private void ㅤࣺ࣬ࣾ(int var1, int var2) {
        this.ㅤࣥࣨࣻ = var1;
        this.ㅤ࣯ࣸࣨ = var2;
        this.ㅤࣳࣥࣸ();
    }

    private void ㅤࣳࣥࣸ() {
        int var1 = 0;

        for (int var2 = this.ㅤࣶࣾࣷ.size(); var1 < var2; var1++) {
            this.ㅤ࣮ࣩࣳ = var1;
            this.ㅤࣶࣾࣷ.get(var1).ㅤࣺ࣬ࣾ(this.ㅤࣾࣼࣼ);
        }
    }

    private void ㅤࣦࣵࣥ(AbstractWidget var1) {
        if (var1.visible) {
            int var2 = var1.getX() - this.leftPos;
            int var3 = var1.getY() - this.topPos;
            int var4 = var1.getWidth();
            int var5 = var1.getHeight();
            if (this.ㅤࣥࣨࣻ != -2147483648) {
                if (this.ㅤࣥࣨࣻ < var2
                    || this.ㅤࣥࣨࣻ >= var2 + var4
                    || this.ㅤ࣯ࣸࣨ < var3
                    || this.ㅤ࣯ࣸࣨ >= var3 + var5
                    || !this.ㅤࣦࣵࣥ(this.ㅤ࣮ࣩࣳ, this.ㅤࣥࣨࣻ, this.ㅤ࣯ࣸࣨ, 1, 1)) {
                    return;
                }
            } else if (!this.ㅤࣦࣵࣥ(this.ㅤ࣮ࣩࣳ, var2, var3, var4, var5)) {
                return;
            }

            var1.visible = false;
            this.ㅤࣲࣹ࣬.add(var1);
        }
    }

    private void ㅤࣺ࣪ࣼ() {
        int var1 = 0;

        for (int var2 = this.ㅤࣲࣹ࣬.size(); var1 < var2; var1++) {
            this.ㅤࣲࣹ࣬.get(var1).visible = true;
        }

        this.ㅤࣲࣹ࣬.clear();
    }

    public void ㅤࣦࣵࣥ(ㅤ࣯ࣵࣷ var1) {
        this.ㅤࣶࣾࣷ.add(var1);
        this.ㅤࣶࣹࣳ();
    }

    private void ㅤࣶࣹࣳ() {
        this.ㅤ࣬ࣻࣤ.clear();
        int var1 = 0;

        for (int var2 = this.ㅤࣶࣾࣷ.size(); var1 < var2; var1++) {
            this.ㅤ࣬ࣻࣤ.put(this.ㅤࣶࣾࣷ.get(var1), var1);
        }
    }

    private void ㅤ࣯࣫ࣼ() {
        for (String var2 : ㅤࣣࣸࣴ) {
            int var3 = 0;

            for (int var4 = this.ㅤࣶࣾࣷ.size(); var3 < var4; var3++) {
                ㅤ࣯ࣵࣷ var5;
                if ((var5 = this.ㅤࣶࣾࣷ.get(var3)).ㅤࣩࣨࣴ().equals(var2)) {
                    this.ㅤࣺ࣬ࣾ(var5);
                    break;
                }
            }
        }

        int var6 = 0;

        for (int var7 = this.ㅤࣶࣾࣷ.size(); var6 < var7; var6++) {
            this.ㅤ࣮࣭ࣺ(this.ㅤࣶࣾࣷ.get(var6));
        }
    }

    private void ㅤࣺ࣬ࣾ(ㅤ࣯ࣵࣷ var1) {
        this.ㅤࣶࣾࣷ.remove(var1);
        this.ㅤࣶࣾࣷ.add(var1);
        this.ㅤࣶࣹࣳ();
    }

    private void ㅤ࣮࣭ࣺ(ㅤ࣯ࣵࣷ var1) {
        Map var2 = this.widgets.getCompositeWidgets();
        String var3 = null;
        this.ㅤࣼࣨࣽ.clear();
        Iterator var4 = var2.entrySet().iterator();

        while (var4.hasNext()) {
            Entry var5;
            ICompositeWidget var6;
            if ((var6 = (ICompositeWidget)(var5 = (Entry)var4.next()).getValue()) == var1) {
                var3 = (String)var5.getKey();
            } else if (var6 instanceof ㅤࣲࣴ࣫ && (var6 = var6).ㅤࣺ࣬ࣾ() == var1) {
                this.ㅤࣼࣨࣽ.add((String)var5.getKey());
            }
        }

        if (var3 != null) {
            var2.put(var3, (ICompositeWidget)var2.remove(var3));
        }

        int var7 = 0;

        for (int var8 = this.ㅤࣼࣨࣽ.size(); var7 < var8; var7++) {
            String var10 = this.ㅤࣼࣨࣽ.get(var7);
            var2.put(var10, (ICompositeWidget)var2.remove(var10));
        }

        this.ㅤࣼࣨࣽ.clear();
    }

    private boolean ㅤࣦࣵࣥ(double var1, double var3) {
        int var7 = (int)var1 - this.leftPos;
        int var2 = (int)var3 - this.topPos;
        this.ㅤࣲࣦࣵ();
        int var8 = -1;
        int var4 = 0;

        for (int var5 = this.ㅤࣶࣻࣧ.size(); var4 < var5; var4++) {
            Rect2i var6 = this.ㅤࣶࣻࣧ.get(var4);
            if (var7 >= var6.getX() && var7 < var6.getX() + var6.getWidth() && var2 >= var6.getY() && var2 < var6.getY() + var6.getHeight()) {
                var8 = Math.max(var8, this.ㅤࣳࣥࣸ.getInt(var4));
            }
        }

        if (var8 >= 0 && var8 != this.ㅤࣶࣾࣷ.size() - 1) {
            ㅤ࣯ࣵࣷ var9 = this.ㅤࣶࣾࣷ.get(var8);
            this.ㅤࣺ࣬ࣾ(var9);
            this.ㅤ࣮࣭ࣺ(var9);
            ㅤࣣࣸࣴ.clear();
            int var10 = 0;

            for (int var11 = this.ㅤࣶࣾࣷ.size(); var10 < var11; var10++) {
                ㅤࣣࣸࣴ.add(this.ㅤࣶࣾࣷ.get(var10).ㅤࣩࣨࣴ());
            }

            this.ㅤࣲࣦࣵ();
            return true;
        } else {
            return false;
        }
    }

    private boolean ㅤࣦࣵࣥ(int var1, int var2, int var3, int var4, int var5) {
        int var6 = 0;

        for (int var7 = this.ㅤࣶࣻࣧ.size(); var6 < var7; var6++) {
            if (this.ㅤࣳࣥࣸ.getInt(var6) > var1) {
                Rect2i var8 = this.ㅤࣶࣻࣧ.get(var6);
                if (var2 < var8.getX() + var8.getWidth() && var2 + var4 > var8.getX() && var3 < var8.getY() + var8.getHeight() && var3 + var5 > var8.getY()) {
                    return true;
                }
            }
        }

        return false;
    }

    public boolean ㅤࣦࣵࣥ(ㅤ࣯ࣵࣷ var1, int var2, int var3, int var4, int var5) {
        int var6;
        return (var6 = this.ㅤ࣬ࣻࣤ.getInt(var1)) >= 0 && this.ㅤࣦࣵࣥ(var6, var2, var3, var4, var5);
    }

    public boolean ㅤࣦࣵࣥ(GuiGraphics var1, ㅤ࣯ࣵࣷ var2, int var3, int var4, int var5, int var6) {
        return this.ㅤࣦࣵࣥ(var1, var2, var3, var4, var5, var6, null);
    }

    public boolean ㅤࣦࣵࣥ(GuiGraphics var1, ㅤ࣯ࣵࣷ var2, int var3, int var4, int var5, int var6, @Nullable Rect2i var7) {
        int var22 = this.ㅤ࣬ࣻࣤ.getInt(var2);
        int var8 = var3;
        int var9 = var4;
        var3 += var5;
        var4 += var6;
        if (var22 >= 0) {
            var5 = 0;

            for (int var26 = this.ㅤࣶࣻࣧ.size(); var5 < var26 && var8 < var3 && var9 < var4; var5++) {
                if (this.ㅤࣳࣥࣸ.getInt(var5) > var22) {
                    Rect2i var10;
                    int var11 = (var10 = this.ㅤࣶࣻࣧ.get(var5)).getX();
                    int var12 = var10.getY();
                    int var13 = var11 + var10.getWidth();
                    int var27 = var12 + var10.getHeight();
                    if (var11 < var3 && var13 > var8 && var12 < var4 && var27 > var9) {
                        long var18 = 0L;
                        int var14 = var8;
                        int var15 = var9;
                        int var16 = var8;
                        int var17 = var9;
                        long var20;
                        if (var11 > var8 && (var20 = ㅤࣦࣵࣥ(var8, var9, var11, var4, var7)) > var18) {
                            var18 = var20;
                            var14 = var8;
                            var15 = var9;
                            var16 = var11;
                            var17 = var4;
                        }

                        if (var13 < var3 && (var20 = ㅤࣦࣵࣥ(var13, var9, var3, var4, var7)) > var18) {
                            var18 = var20;
                            var14 = var13;
                            var15 = var9;
                            var16 = var3;
                            var17 = var4;
                        }

                        if (var12 > var9 && (var20 = ㅤࣦࣵࣥ(var8, var9, var3, var12, var7)) > var18) {
                            var18 = var20;
                            var14 = var8;
                            var15 = var9;
                            var16 = var3;
                            var17 = var12;
                        }

                        if (var27 < var4 && (var20 = ㅤࣦࣵࣥ(var8, var27, var3, var4, var7)) > var18) {
                            var18 = var20;
                            var14 = var8;
                            var15 = var27;
                            var16 = var3;
                            var17 = var4;
                        }

                        if (var18 == 0L) {
                            return false;
                        }

                        var8 = var14;
                        var9 = var15;
                        var3 = var16;
                        var4 = var17;
                    }
                }
            }
        }

        if (var8 < var3 && var9 < var4) {
            var1.enableScissor(var8 + this.leftPos, var9 + this.topPos, var3 + this.leftPos, var4 + this.topPos);
            return true;
        } else {
            return false;
        }
    }

    private static long ㅤࣦࣵࣥ(int var0, int var1, int var2, int var3, @Nullable Rect2i var4) {
        if (var4 != null && var4.getWidth() > 0 && var4.getHeight() > 0) {
            var0 = Math.max(var0, var4.getX());
            var1 = Math.max(var1, var4.getY());
            var2 = Math.min(var2, var4.getX() + var4.getWidth());
            var3 = Math.min(var3, var4.getY() + var4.getHeight());
            return var0 < var2 && var1 < var3 ? (long)(var2 - var0) * (var3 - var1) : 0L;
        } else {
            return (long)(var2 - var0) * (var3 - var1);
        }
    }

    public void drawFG(GuiGraphics var1, int var2, int var3, int var4, int var5) {
        if (((Me2in1Menu)this.menu).getEncoding().activeCraftingJobs != -1 && !this.ㅤࣹ࣪ࣵ.ㅤࣥࣨࣻ()) {
            var2 = this.ㅤࣦࣵࣥ.getX() + (this.ㅤࣦࣵࣥ.getWidth() - 16) / 2;
            var3 = this.ㅤࣦࣵࣥ.getY() + (this.ㅤࣦࣵࣥ.getHeight() - 16) / 2;
            StackSizeRenderer.renderSizeLabel(
                var1, this.font, var2 - this.leftPos, var3 - this.topPos, String.valueOf(((Me2in1Menu)this.menu).getEncoding().activeCraftingJobs)
            );
        }

        if (this.ㅤࣺ࣬ࣾ.hasPinnedRow()) {
            this.ㅤࣦࣵࣥ(var1);
        }

        this.getOrCreateTextOverride("dialog_title").setHidden(true);
    }

    public Component ㅤࣹࣦ࣪() {
        Component var1;
        return (var1 = this.getOrCreateTextOverride("dialog_title").getContent()) != null ? var1 : ((Text)this.style.getText().get("dialog_title")).getText();
    }

    private void ㅤࣦࣵࣥ(GuiGraphics var1) {
        Iterator var2 = ((Me2in1Menu)this.menu).slots.iterator();

        while (var2.hasNext()) {
            Slot var3;
            if ((var3 = (Slot)var2.next()) instanceof IRepoSlot) {
                IRepoSlot var4 = (IRepoSlot)var3;
                if (var3.isActive()) {
                    var4.renderDecoration(var1);
                }
            }
        }
    }

    public void storeState() {
        ㅤ࣪ࣳࣷ.ㅤࣺ࣬ࣾ = this.ㅤ࣭ࣩࣶ.getValue();
    }

    public boolean keyPressed(int var1, int var2, int var3) {
        if (this.ㅤ࣭ࣩࣶ.isFocused() && var1 == 257) {
            this.ㅤ࣭ࣩࣶ.setFocused(false);
            this.setFocused(null);
            return true;
        } else {
            return super.keyPressed(var1, var2, var3);
        }
    }

    public boolean charTyped(char var1, int var2) {
        return var1 == ' ' && this.ㅤ࣭ࣩࣶ.getValue().isEmpty() ? true : super.charTyped(var1, var2);
    }

    private void ㅤࣣࣻ࣬() {
        if (this.ㅤ࣮ࣽࣨ.ㅤࣥࣨࣻ()) {
            this.ㅤ࣭ࣩࣶ.setVisible(false);
            this.setTextHidden("entriesShown", true);
        } else if (this.config.isUseExternalSearch()) {
            String var4 = ItemListMod.getSearchText();
            if (!Objects.equals(this.ㅤࣺ࣬ࣾ.getSearchString(), var4)) {
                this.ㅤࣺ࣬ࣾ(var4);
            }

            int var5 = this.ㅤࣺ࣬ࣾ.getAllEntries().size() + this.ㅤࣺ࣬ࣾ.getSyntheticPinnedEntryCount();
            int var2 = this.ㅤࣺ࣬ࣾ.size();
            if (var5 != var2) {
                this.setTextHidden("entriesShown", false);
                this.setTextContent("entriesShown", GuiText.ShowingOf.text(new Object[]{var2, var5}));
            } else {
                this.setTextHidden("entriesShown", true);
            }
        } else {
            this.ㅤ࣭ࣩࣶ.setVisible(true);
            this.setTextHidden("entriesShown", true);
            this.ㅤ࣭ࣩࣶ
                .setTooltipMessage(
                    List.of(
                        GuiText.SearchTooltip.text(),
                        GuiText.SearchTooltipModId.text(),
                        GuiText.SearchTooltipTag.text(),
                        GuiText.SearchTooltipToolTips.text(),
                        GuiText.SearchTooltipItemId.text()
                    )
                );
            if (this.config.isSyncWithExternalSearch()) {
                if (this.ㅤ࣭ࣩࣶ.isFocused()) {
                    String var3;
                    if (!Objects.equals(var3 = this.ㅤ࣭ࣩࣶ.getValue(), ItemListMod.getSearchText())) {
                        ItemListMod.setSearchText(var3);
                    }

                    return;
                }

                String var1;
                if (ItemListMod.hasSearchFocus() && !Objects.equals(var1 = ItemListMod.getSearchText(), this.ㅤ࣭ࣩࣶ.getValue())) {
                    this.ㅤ࣭ࣩࣶ.setValue(var1);
                }
            }
        }
    }

    protected <P extends AEBaseScreen<MENU>> void onReturnFromSubScreen(AESubScreen<MENU, P> var1) {
        super.onReturnFromSubScreen(var1);
        if (!this.config.isUseExternalSearch()) {
            this.ㅤࣺ࣬ࣾ(this.ㅤ࣭ࣩࣶ.getValue());
        }
    }

    public void removed() {
        this.ㅤ࣮ࣽࣨ.ㅤࣺ࣪ࣼ();
        this.ㅤࣹ࣪ࣵ.ㅤࣺ࣪ࣼ();
        super.removed();
        this.storeState();
        Iterator var1 = this.ㅤࣺ࣬ࣾ.getPinnedEntries(PinReason.CRAFTING).iterator();

        while (var1.hasNext()) {
            GridInventoryEntry var2;
            PinInfo var3;
            if ((var3 = PinnedKeys.getPinInfo((var2 = (GridInventoryEntry)var1.next()).getWhat())) != null
                && var3.reason == PinReason.CRAFTING
                && !PendingCraftingJobs.hasPendingJob(var2.getWhat())) {
                var3.canPrune = true;
            }
        }
    }

    protected boolean focusSearchOnInit() {
        return false;
    }

    protected int getTerminalImageHeight(int var1) {
        var1 = (this.height - 51 - 97 - 54 + 50) / 18;
        return 148 + var1 * 18;
    }

    protected void refreshList() {
        if (this.ㅤࣹࣦ࣪ == null) {
            super.refreshList();
        } else {
            this.ㅤࣺ࣬ࣾ();
        }
    }

    @Override
    public void ㅤ࣮࣭ࣺ() {
        this.resetScrollbar();
    }

    @Override
    public HashMultimap<PatternContainerGroup, PatternContainerRecord> ㅤࣦࣨࣻ() {
        return this.byGroup;
    }

    @Override
    public Long2ObjectOpenHashMap<PatternContainerRecord> ㅤ࣯ࣴ࣪() {
        return this.byId;
    }

    @Override
    public Int2ObjectOpenHashMap<HighlightButton> ㅤࣱࣳࣥ() {
        return this.highlightBtns;
    }

    @Override
    public AETextField ㅤࣥࣼࣷ() {
        return this.searchOutField;
    }

    @Override
    public AETextField ㅤࣹࣳࣷ() {
        return this.searchInField;
    }

    @Override
    public Set<ItemStack> ㅤࣲ࣯ࣣ() {
        return this.matchedStack;
    }

    @Override
    public Set<PatternContainerRecord> ㅤࣲࣦࣻ() {
        return this.matchedProvider;
    }

    @Override
    public Map<String, Set<Object>> ㅤ࣭ࣤࣳ() {
        return this.cachedSearches;
    }

    @Override
    public Long2ObjectOpenHashMap<PatternProviderInfo> ㅤࣰࣥࣳ() {
        return this.infoMap;
    }

    @Override
    public boolean ㅤࣦࣵࣥ(ItemStack var1, List<String> var2, boolean var3) {
        return this.itemStackMatchesSearchTerm(var1, var2, var3);
    }

    @Override
    public AETextField ㅤࣦࣵࣥ() {
        return this.ㅤࣹࣦ࣪;
    }

    @Override
    public void ㅤࣺ࣬ࣾ() {
        if (this.ㅤࣦࣵࣥ() != null) {
            this.ㅤࣦࣨࣻ().clear();
            this.ㅤࣱࣳࣥ().forEach((var1x, var2x) -> this.removeWidget(var2x));
            this.ㅤࣱࣳࣥ().clear();
            this.ㅤࣲ࣯ࣣ().clear();
            this.ㅤࣲࣦࣻ().clear();
            String var1 = this.ㅤࣥࣼࣷ().getValue().toLowerCase().trim();
            String var2 = this.ㅤࣹࣳࣷ().getValue().toLowerCase().trim();
            List var3 = FCUtil.tokenize(var1);
            List var4 = FCUtil.tokenize(var2);
            String var5 = this.ㅤࣦࣵࣥ().getValue().toLowerCase();
            Set var6;
            boolean var7 = (var6 = this.ㅤ࣮࣭ࣺ("out:" + var1 + "in:" + var2 + "pat:" + var5)).isEmpty();
            ObjectIterator var8 = this.ㅤ࣯ࣴ࣪().values().iterator();

            while (var8.hasNext()) {
                PatternContainerRecord var9 = (PatternContainerRecord)var8.next();
                if (var7 || var6.contains(var9)) {
                    boolean var10;
                    boolean var11 = (var10 = var1.isEmpty() && var2.isEmpty()) && var5.isEmpty();
                    boolean var12 = PinYinUtils.match(var9.getSearchName(), var5);
                    if (!var10 && var12) {
                        for (ItemStack var15 : var9.getInventory()) {
                            boolean var13;
                            if (!var1.isEmpty()) {
                                var13 = this.ㅤࣦࣵࣥ(var15, var3, true);
                            } else {
                                var13 = true;
                            }

                            if (!var2.isEmpty() && var13) {
                                var13 = this.ㅤࣦࣵࣥ(var15, var4, false);
                            }

                            if (var13) {
                                var11 = true;
                            }
                        }
                    }

                    if (var11 || var12 && var10) {
                        this.ㅤࣦࣨࣻ().put(var9.getGroup(), var9);
                        var6.add(var9);
                        if (var12) {
                            this.ㅤࣲࣦࣻ().add(var9);
                        }
                    } else {
                        var6.remove(var9);
                    }
                }
            }

            this.ㅤࣩ࣭ࣨ.clear();
            this.ㅤࣩ࣭ࣨ.addAll(this.ㅤࣦࣨࣻ().keySet());
            this.ㅤ࣬ࣾࣨ.clear();
            this.ㅤ࣬ࣾࣨ.ensureCapacity(this.ㅤ࣮࣮ࣷ());

            label79:
            for (PatternContainerGroup var18 : this.ㅤࣩ࣭ࣨ) {
                this.ㅤ࣬ࣾࣨ.add(new Me2in1Screen.ㅤࣩࣸࣻ(var18));
                ArrayList var19;
                Collections.sort(var19 = new ArrayList(this.ㅤࣦࣨࣻ().get(var18)));
                Iterator var20 = var19.iterator();

                while (true) {
                    PatternContainerRecord var21;
                    AppEngInternalInventory var22;
                    while (true) {
                        if (!var20.hasNext()) {
                            continue label79;
                        }

                        if ((var22 = (var21 = (PatternContainerRecord)var20.next()).getInventory()).size() <= 0) {
                            break;
                        }

                        PatternProviderInfo var23;
                        if ((var23 = (PatternProviderInfo)this.ㅤࣰࣥࣳ().get(var21.getServerId())) != null) {
                            HighlightButton var25;
                            (var25 = new HighlightButton()).setMultiplier(this.ㅤࣦࣵࣥ(var23.pos()));
                            var25.setTarget(var23.pos(), var23.face(), var23.world());
                            var25.setSuccessJob(
                                () -> {
                                    if (this.getPlayer() != null && var23.pos() != null && var23.world() != null) {
                                        Component var2x = MessageUtil.createEnhancedHighlightMessage(
                                            this.getPlayer(), var23.pos(), var23.world(), "chat.ex_pattern_access_terminal.pos"
                                        );
                                        this.getPlayer().displayClientMessage(var2x, false);
                                    }
                                }
                            );
                            var25.setTooltip(Tooltip.create(Component.translatable("gui.expatternprovider.ex_pattern_access_terminal.tooltip.03")));
                            var25.setVisibility(false);
                            this.ㅤࣱࣳࣥ().put(this.ㅤࣲࣶࣥ(), (HighlightButton)this.addRenderableWidget(var25));
                            break;
                        }
                    }

                    for (int var24 = 0; var24 < var22.size(); var24 += this.ㅤࣹ࣪ࣵ.ㅤ࣮ࣩࣳ()) {
                        int var26 = Math.min(var22.size() - var24, this.ㅤࣹ࣪ࣵ.ㅤ࣮ࣩࣳ());
                        Me2in1Screen.ㅤࣩࣶࣤ var16 = new Me2in1Screen.ㅤࣩࣶࣤ(var21, var24, var26);
                        this.ㅤ࣬ࣾࣨ.add(var16);
                    }
                }
            }

            this.ㅤࣹ࣪ࣵ.ㅤࣩࣴࣻ();
        }
    }

    public void ㅤࣦࣵࣥ(GuiGraphics var1, int var2, int var3, int var4, int var5) {
        this.ㅤࣩࣨࣴ();
        int var6 = this.style.getColor(PaletteColor.DEFAULT_TEXT_COLOR).toARGB();
        int var7 = var2 - this.leftPos;
        int var8 = var3 - this.topPos;
        int var9 = this.ㅤࣹ࣪ࣵ.ㅤ࣮ࣽࣨ().getCurrentScroll();
        boolean var10 = false;

        for (int var11 = 0; var11 < this.ㅤࣹ࣪ࣵ.ㅤࣾࣼࣼ(); var11++) {
            if (var9 + var11 < this.ㅤࣲࣶࣥ()) {
                Me2in1Screen.ㅤ࣯ࣩࣥ var12 = this.ㅤࣦࣵࣥ(var9 + var11);
                if (this.ㅤࣱࣳࣥ().containsKey(var9 + var11)) {
                    HighlightButton var13;
                    (var13 = (HighlightButton)this.ㅤࣱࣳࣥ().get(var9 + var11)).setPosition(var2 + 22 - 18, var3 + (var11 + 1) * 18 + 34);
                    var13.setVisibility(!this.ㅤࣦࣵࣥ(this.ㅤࣹ࣪ࣵ, var13.getX() - this.leftPos, var13.getY() - this.topPos, var13.getWidth(), var13.getHeight()));
                }

                if (var12 instanceof Me2in1Screen.ㅤࣩࣶࣤ) {
                    Me2in1Screen.ㅤࣩࣶࣤ var29;
                    Me2in1Screen.ㅤࣩࣶࣤ var36 = var29 = (Me2in1Screen.ㅤࣩࣶࣤ)var12;

                    try {
                        var37 = var36.container();
                    } catch (Throwable var21) {
                        throw new MatchException(var21.toString(), var21);
                    }

                    PatternContainerRecord var27 = var37;
                    var36 = var29;

                    try {
                        var39 = var36.offset();
                    } catch (Throwable var20) {
                        throw new MatchException(var20.toString(), var20);
                    }

                    int var31 = var39;
                    var36 = var29;

                    try {
                        var41 = var36.slots();
                    } catch (Throwable var19) {
                        throw new MatchException(var19.toString(), var19);
                    }

                    int var30 = var41;

                    for (int var33 = 0; var33 < var30; var33++) {
                        PatternSlot var34 = new PatternSlot(var27, var31 + var33, var7 + var33 * 18 + 22, var8 + (var11 + 1) * 18 + 34);
                        ((Me2in1Menu)this.menu).slots.add(var34);
                        if (!this.ㅤࣦࣵࣥ(this.ㅤࣹ࣪ࣵ, var34.x, var34.y, 16, 16) && (!this.ㅤࣹࣳࣷ().getValue().isEmpty() || !this.ㅤࣥࣼࣷ().getValue().isEmpty())) {
                            if (this.ㅤࣲ࣯ࣣ().contains(var34.getItem())) {
                                this.fillRect(var1, new Rect2i(var34.x, var34.y, 16, 16), -1979646208);
                            } else if (!this.ㅤࣲࣦࣻ().contains(var27)) {
                                this.fillRect(var1, new Rect2i(var34.x, var34.y, 16, 16), 1778384896);
                            }
                        }
                    }
                } else if (var12 instanceof Me2in1Screen.ㅤࣩࣸࣻ) {
                    Me2in1Screen.ㅤࣩࣸࣻ var23;
                    Me2in1Screen.ㅤࣩࣸࣻ var10000 = var23 = (Me2in1Screen.ㅤࣩࣸࣻ)var12;

                    try {
                        var35 = var10000.group();
                    } catch (Throwable var22) {
                        throw new MatchException(var22.toString(), var22);
                    }

                    PatternContainerGroup var24 = var35;
                    if (this.ㅤࣦࣵࣥ(var1, this.ㅤࣹ࣪ࣵ, var7 + 22, var8 + 6 + 51 + var11 * 18 - 1, 18 * this.ㅤࣹ࣪ࣵ.ㅤ࣮ࣩࣳ(), 18)) {
                        if (var24.icon() != null) {
                            new SimpleRenderContext(LytRect.empty(), var1)
                                .renderItem(var24.icon().toStack(), var7 + 22 + 2, var8 + 6 + 51 + var11 * 18, 8.0F, 8.0F);
                        }

                        int var15;
                        Object var16;
                        if ((var15 = this.ㅤࣦࣨࣻ().get(var24).size()) > 1) {
                            var16 = Component.empty().append(var24.name()).append(Component.literal(" (" + var15 + ")"));
                        } else {
                            var16 = var24.name();
                        }

                        int var28 = var7 + 22 + 2 + 10;
                        int var14 = var8 + 6 + 51 + var11 * 18;
                        short var32 = 145;
                        int var17 = this.font.width((FormattedText)var16);
                        boolean var18 = this.ㅤ࣮࣭ࣺ(var4, var5) == var9 + var11;
                        if (var17 > var32 && var18) {
                            var10 = true;
                            if (!var24.equals(this.ㅤࣲ࣮ࣤ)) {
                                this.ㅤࣲ࣮ࣤ = var24;
                                this.ㅤࣶࣵࣤ = Util.getMillis();
                            }

                            int var26 = this.ㅤࣺ࣬ࣾ(var17 - var32);
                            var1.enableScissor(var2 + 22 + 2 + 10, var3 + 6 + 51 + var11 * 18, var2 + 22 + 2 + 10 + var32, var3 + 6 + 51 + var11 * 18 + 9);
                            var1.drawString(this.font, Language.getInstance().getVisualOrder((FormattedText)var16), var28 - var26, var14, var6, false);
                            var1.disableScissor();
                        } else {
                            FormattedCharSequence var25 = Language.getInstance().getVisualOrder(this.font.substrByWidth((FormattedText)var16, var32));
                            var1.drawString(this.font, var25, var28, var14, var6, false);
                        }

                        var1.disableScissor();
                    }
                }
            }
        }

        if (!var10) {
            this.ㅤࣲ࣮ࣤ = null;
        }
    }

    private int ㅤࣺ࣬ࣾ(int var1) {
        long var2 = Math.max(1L, var1 * 1000L / 30L);
        long var4 = 1000L + (var2 << 1);
        long var6;
        if ((var6 = (Util.getMillis() - this.ㅤࣶࣵࣤ) % var4) < 500L) {
            return 0;
        }

        if ((var6 = var6 - 500L) < var2) {
            return (int)(var1 * var6 / var2);
        }

        if ((var6 = var6 - var2) < 500L) {
            return var1;
        }

        var6 -= 500L;
        return var1 - (int)(var1 * var6 / var2);
    }

    private Set<Object> ㅤ࣮࣭ࣺ(String var1) {
        Set var2;
        if ((var2 = this.ㅤ࣭ࣤࣳ().computeIfAbsent(var1, var0 -> new OpenCacheHashSet())).isEmpty() && var1.length() > 1) {
            var2.addAll(this.ㅤ࣮࣭ࣺ(var1.substring(0, var1.length() - 1)));
        }

        return var2;
    }

    private void ㅤࣩࣨࣴ() {
        ArrayList var1 = new ArrayList();
        ArrayList var2 = new ArrayList();
        int[] var3 = new int[]{0};
        ObjHolder var4 = new ObjHolder();
        Runnable var5 = () -> {
            if (!var2.isEmpty()) {
                int var5x = var3[0];

                while (var3[0] > 0) {
                    var1.add(new Me2in1Screen.ㅤࣩࣶࣤ((PatternContainerRecord)var4.value, var5x - var3[0], Math.min(var3[0], this.ㅤࣹ࣪ࣵ.ㅤ࣮ࣩࣳ())));
                    var3[0] -= this.ㅤࣹ࣪ࣵ.ㅤ࣮ࣩࣳ();
                }

                var2.clear();
                var3[0] = 0;
            }
        };
        Iterator var6 = this.ㅤ࣬ࣾࣨ.iterator();

        while (var6.hasNext()) {
            Me2in1Screen.ㅤ࣯ࣩࣥ var7;
            if ((var7 = (Me2in1Screen.ㅤ࣯ࣩࣥ)var6.next()) instanceof Me2in1Screen.ㅤࣩࣸࣻ) {
                var5.run();
                var1.add(var7);
            } else if (var7 instanceof Me2in1Screen.ㅤࣩࣶࣤ var8) {
                if (var4.value != var8.container()) {
                    var5.run();
                }

                var2.add(var8);
                var3[0] += var8.slots();
                var4.value = var8.container();
            }
        }

        var5.run();
        this.ㅤ࣬ࣾࣨ.clear();
        this.ㅤ࣬ࣾࣨ.addAll(var1);
        this.ㅤࣹ࣪ࣵ.ㅤࣩࣴࣻ();
    }

    private boolean ㅤࣦࣵࣥ(@NotNull GuiGraphics var1, int var2, int var3) {
        if (this.ㅤࣹ࣪ࣵ.ㅤࣥࣨࣻ()) {
            return false;
        }

        int var4;
        Me2in1Screen.ㅤ࣯ࣩࣥ var6;
        if (this.hoveredSlot == null && (var4 = this.ㅤ࣮࣭ࣺ(var2, var3)) != -1 && (var6 = this.ㅤࣦࣵࣥ(var4)) instanceof Me2in1Screen.ㅤࣩࣸࣻ) {
            Me2in1Screen.ㅤࣩࣸࣻ var7;
            Me2in1Screen.ㅤࣩࣸࣻ var10000 = var7 = (Me2in1Screen.ㅤࣩࣸࣻ)var6;

            try {
                var9 = var10000.group();
            } catch (Throwable var5) {
                throw new MatchException(var5.toString(), var5);
            }

            PatternContainerGroup var8 = var9;
            if (!var9.tooltip().isEmpty()) {
                var1.renderTooltip(this.font, var8.tooltip(), Optional.empty(), var2, var3);
                return true;
            }
        }

        return false;
    }

    private int ㅤ࣮࣭ࣺ(int var1, int var2) {
        var1 = var1 - this.ㅤࣹ࣪ࣵ.ㅤ࣮࣮ࣷ() - 22;
        var2 = var2 - this.ㅤࣹ࣪ࣵ.ㅤࣲࣹ࣬() - 51;
        if (var1 >= 0 && var2 >= 0) {
            if (var1 >= 18 * this.ㅤࣹ࣪ࣵ.ㅤ࣮ࣩࣳ() || var2 >= this.ㅤࣹ࣪ࣵ.ㅤࣾࣼࣼ() * 18) {
                return -1;
            } else {
                return (var1 = this.ㅤࣹ࣪ࣵ.ㅤ࣮ࣽࣨ().getCurrentScroll() + var2 / 18) >= 0 && var1 < this.ㅤࣲࣶࣥ() ? var1 : -1;
            }
        } else {
            return -1;
        }
    }

    private double ㅤࣦࣵࣥ(BlockPos var1) {
        if (var1 == null) {
            return 0.0;
        }

        BlockPos var2 = this.getPlayer().getOnPos();
        return var1.distSqr(var2);
    }

    private int ㅤ࣮࣮ࣷ() {
        return this.ㅤࣩ࣭ࣨ.size() + this.ㅤ࣯ࣴ࣪().size() + this.ㅤ࣬ࣾࣨ.size();
    }

    public int ㅤࣲࣶࣥ() {
        return this.ㅤ࣬ࣾࣨ.size();
    }

    public Me2in1Screen.ㅤ࣯ࣩࣥ ㅤࣦࣵࣥ(int var1) {
        return this.ㅤ࣬ࣾࣨ.get(var1);
    }

    @Generated
    public AETextField ㅤࣩࣴࣻ() {
        return this.ㅤࣹࣦ࣪;
    }

    @Generated
    public Map<String, AbstractWidget> ㅤ࣮ࣽࣨ() {
        return this.ㅤࣱࣾࣧ;
    }

    public record ㅤࣩࣶࣤ(PatternContainerRecord container, int offset, int slots) implements Me2in1Screen.ㅤ࣯ࣩࣥ {
        public ㅤࣩࣶࣤ(PatternContainerRecord container, int offset, int slots) {
            this.container = container;
            this.offset = offset;
            this.slots = slots;
        }
    }

    public sealed interface ㅤ࣯ࣩࣥ permits Me2in1Screen.ㅤࣩࣸࣻ, Me2in1Screen.ㅤࣩࣶࣤ {
    }

    public record ㅤࣩࣸࣻ(PatternContainerGroup group) implements Me2in1Screen.ㅤ࣯ࣩࣥ {
        public ㅤࣩࣸࣻ(PatternContainerGroup group) {
            this.group = group;
        }
    }
}
