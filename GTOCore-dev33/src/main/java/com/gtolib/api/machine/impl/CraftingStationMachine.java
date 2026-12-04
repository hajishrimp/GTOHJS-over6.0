package com.gtolib.api.machine.impl;

import appeng.api.stacks.AEItemKey;
import appeng.api.stacks.AEKey;
import appeng.api.stacks.AEKeyLongMap;
import appeng.api.stacks.GenericStack;
import appeng.api.stacks.KeyCounter;
import appeng.api.storage.MEStorage;
import com.gregtechceu.gtceu.api.blockentity.MetaMachineBlockEntity;
import com.gregtechceu.gtceu.api.gui.fancy.FancyMachineUIWidget;
import com.gregtechceu.gtceu.api.gui.fancy.IFancyUIProvider;
import com.gregtechceu.gtceu.api.gui.fancy.TabsWidget;
import com.gregtechceu.gtceu.api.machine.MetaMachine;
import com.gregtechceu.gtceu.api.machine.feature.IFancyUIMachine;
import com.gregtechceu.gtceu.api.machine.feature.IMachineLife;
import com.gregtechceu.gtceu.api.machine.trait.NotifiableInventory;
import com.gregtechceu.gtceu.api.recipe.handler.IO;
import com.gregtechceu.gtceu.api.transfer.key.MEStorageProvider;
import com.gregtechceu.gtceu.api.transfer.key.MEStorageProviderIndex;
import com.gregtechceu.gtceu.integration.ae2.utils.KeyStorage;
import com.gregtechceu.gtceu.uipro.UIElement;
import com.gregtechceu.gtceu.uipro.data.SyncValue;
import com.gregtechceu.gtceu.uipro.elements.Button;
import com.gregtechceu.gtceu.uipro.elements.ButtonGroup;
import com.gregtechceu.gtceu.uipro.elements.Form;
import com.gregtechceu.gtceu.uipro.elements.ItemCell;
import com.gregtechceu.gtceu.uipro.elements.ItemSlot;
import com.gregtechceu.gtceu.uipro.elements.Label;
import com.gregtechceu.gtceu.uipro.elements.NumberField;
import com.gregtechceu.gtceu.uipro.elements.ScrollerView;
import com.gregtechceu.gtceu.uipro.elements.StatusPanel;
import com.gregtechceu.gtceu.uipro.elements.Switch;
import com.gregtechceu.gtceu.uipro.elements.TextLine;
import com.gregtechceu.gtceu.uipro.elements.ScrollerView.ScrollDisplay;
import com.gregtechceu.gtceu.uipro.elements.ae.AEKeySlot;
import com.gregtechceu.gtceu.uipro.elements.ae.AEStackGrid;
import com.gregtechceu.gtceu.uipro.elements.ae.PhantomAEKeySlot;
import com.gregtechceu.gtceu.uipro.window.MachineWindow;
import com.gto.datasynclib.FieldDataManager;
import com.gto.datasynclib.annotations.RemoteCall;
import com.gto.datasynclib.annotations.SaveToDisk;
import com.gto.datasynclib.annotations.SyncToClient;
import com.gto.datasynclib.datastream.codec.ByteBufCodecs;
import com.gto.datasynclib.network.DataSyncNetwork;
import com.gtocore.common.data.GTOCodecs;
import com.gtolib.ㅤࣥ࣫ࣷ;
import com.gtolib.ㅤࣺࣧࣼ;
import com.gtolib.ㅤࣨ࣫ࣼ;
import com.gtolib.ㅤࣱࣶࣵ;
import com.gtolib.ㅤࣩࣷ࣫;
import com.gtolib.ㅤࣼࣼࣧ;
import com.gtolib.ㅤࣽࣧࣳ;
import com.gtolib.api.annotation.DataGeneratorScanned;
import com.gtolib.api.annotation.language.RegisterLanguage;
import com.lowdragmc.lowdraglib.gui.modular.ModularUI;
import com.lowdragmc.lowdraglib.gui.texture.IGuiTexture;
import com.lowdragmc.lowdraglib.gui.texture.ItemStackTexture;
import com.lowdragmc.lowdraglib.gui.widget.Widget;
import com.suried.gtoutils.schedule.Task;
import dev.vfyjxf.taffy.style.AlignContent;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import it.unimi.dsi.fastutil.objects.ObjectListIterator;
import it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.objects.Reference2LongMap.Entry;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.function.Supplier;
import lombok.Generated;
import net.minecraft.core.NonNullList;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.CraftingContainer;
import net.minecraft.world.inventory.TransientCraftingContainer;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.CraftingRecipe;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.item.crafting.ShapedRecipe;
import net.minecraft.world.item.crafting.ShapelessRecipe;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import org.jetbrains.annotations.Nullable;

@DataGeneratorScanned
public final class CraftingStationMachine extends MetaMachine implements IFancyUIMachine, IMachineLife {
    @RegisterLanguage(cn = "\u641c\u7d22\u534a\u5f84", en = "Search Range")
    private static final Component ㅤࣹࣳࣷ = Component.translatable("gtocore.machine.crafting_station.range");
    @RegisterLanguage(cn = "\u8fde\u63a5\u7684\u5bb9\u5668", en = "Linked Containers")
    static final Component ㅤࣲ࣯ࣣ = Component.translatable("gtocore.machine.crafting_station.containers");
    @RegisterLanguage(cn = "\u5408\u6210\u7ed3\u679c", en = "Result")
    private static final Component ㅤࣲࣦࣻ = Component.translatable("gtocore.machine.crafting_station.result");
    @RegisterLanguage(cn = "\u65e0\u5339\u914d\u914d\u65b9", en = "No Matching Recipe")
    private static final Component ㅤ࣭ࣤࣳ = Component.translatable("gtocore.machine.crafting_station.no_recipe");
    @RegisterLanguage(cn = "\u5408\u6210\u4e00\u6b21", en = "Craft Once")
    private static final Component ㅤࣰࣥࣳ = Component.translatable("gtocore.machine.crafting_station.craft_once");
    @RegisterLanguage(cn = "\u5168\u90e8\u5408\u6210", en = "Craft All")
    private static final Component ㅤ࣭ࣩࣶ = Component.translatable("gtocore.machine.crafting_station.craft_all");
    @RegisterLanguage(cn = "\u94fe\u5f0f\u5408\u6210", en = "Chain Crafting")
    private static final Component ㅤࣹࣦ࣪ = Component.translatable("gtocore.machine.crafting_station.craft_chain");
    @RegisterLanguage(cn = "\u6e05\u7a7a", en = "Clear")
    private static final Component ㅤࣲࣶࣥ = Component.translatable("gtocore.machine.crafting_station.clear");
    @RegisterLanguage(cn = "\u6536\u85cf", en = "Favorite")
    private static final Component ㅤࣩࣴࣻ = Component.translatable("gtocore.machine.crafting_station.favorite");
    @RegisterLanguage(cn = "\u5386\u53f2", en = "History")
    private static final Component ㅤ࣮ࣽࣨ = Component.translatable("gtocore.machine.crafting_station.history");
    @RegisterLanguage(cn = "\u6536\u85cf\u5939", en = "Favorites")
    private static final Component ㅤࣹ࣪ࣵ = Component.translatable("gtocore.machine.crafting_station.favorites");
    @RegisterLanguage(cn = "\u6e05\u7a7a\u5217\u8868", en = "Clear List")
    static final Component ㅤ࣫ࣼࣴ = Component.translatable("gtocore.machine.crafting_station.clear_list");
    @RegisterLanguage(cn = "\u53ef\u7528\u6750\u6599", en = "Available Materials")
    static final Component ㅤࣱࣾࣧ = Component.translatable("gtocore.machine.crafting_station.materials");
    @RegisterLanguage(cn = "\u5408\u6210\u6b21\u6570", en = "Craft Times")
    private static final Component ㅤࣰࣶࣷ = Component.translatable("gtocore.machine.crafting_station.amount");
    @RegisterLanguage(cn = "\u6279\u91cf\u5408\u6210", en = "Batch Craft")
    private static final Component ㅤࣩ࣭ࣨ = Component.translatable("gtocore.machine.crafting_station.batch");
    @RegisterLanguage(cn = "\u6d41\u4f53\u66ff\u6362", en = "Fluid Substitution")
    private static final Component ㅤ࣬ࣾࣨ = Component.translatable("gtocore.machine.crafting_station.fluid_substitution");
    @RegisterLanguage(
        cn = "\u5f00\u542f\u540e\uff0c\u914d\u65b9\u91cc\u7684\u6d41\u4f53\u5bb9\u5668\uff08\u6c34\u6876\u3001\u8d85\u7ea7\u7f38\u7b49\uff09\u76f4\u63a5\u6d88\u8017\u6d41\u4f53\uff0c\u4e0d\u518d\u6d88\u8017\u5bb9\u5668\u7269\u54c1",
        en = "When enabled, fluid containers in the recipe consume fluids directly instead of the container item"
    )
    private static final Component ㅤࣲ࣮ࣤ = Component.translatable("gtocore.machine.crafting_station.fluid_substitution.tooltip");
    @RegisterLanguage(cn = "\u94fe\u5f0f\u6765\u6e90", en = "Chain Source")
    private static final Component ㅤࣶࣵࣤ = Component.translatable("gtocore.machine.crafting_station.chain_source");
    @RegisterLanguage(cn = "\u6536\u85cf+\u5386\u53f2", en = "Favorites + History")
    private static final Component ㅤࣲࣦࣵ = Component.translatable("gtocore.machine.crafting_station.chain_source.both");
    @RegisterLanguage(cn = "\u4ec5\u6536\u85cf", en = "Favorites Only")
    private static final Component ㅤࣶࣾࣷ = Component.translatable("gtocore.machine.crafting_station.chain_source.favorites");
    @RegisterLanguage(cn = "\u4ec5\u5386\u53f2", en = "History Only")
    private static final Component ㅤ࣬ࣻࣤ = Component.translatable("gtocore.machine.crafting_station.chain_source.history");
    @RegisterLanguage(cn = "\u7f3a\u5931\u6750\u6599", en = "Missing")
    private static final Component ㅤࣶࣻࣧ = Component.translatable("gtocore.machine.crafting_station.missing");
    @RegisterLanguage(cn = "\u4ea7\u51fa\u7f13\u51b2", en = "Output Buffer")
    static final Component ㅤࣳࣥࣸ = Component.translatable("gtocore.machine.crafting_station.buffer");
    @RegisterLanguage(cn = "\u4e24\u8005", en = "Both")
    private static final Component ㅤࣺ࣪ࣼ = Component.translatable("gtocore.machine.crafting_station.chain_source.both_short");
    @RegisterLanguage(cn = "\u5de6\u952e\u8f7d\u5165\u6837\u677f\uff0c\u53f3\u952e\u5220\u9664", en = "Left click to load, right click to delete")
    static final Component ㅤࣶࣹࣳ = Component.translatable("gtocore.machine.crafting_station.cell.hint");
    public static final int ㅤࣦࣵࣥ = 9;
    public static final int ㅤࣺ࣬ࣾ = 1;
    public static final int ㅤ࣮࣭ࣺ = 16;
    public static final int ㅤࣦࣨࣻ = 36;
    private static final int ㅤ࣯࣫ࣼ = 20;
    private static final int ㅤࣣࣻ࣬ = 4096;
    private static final int ㅤࣩࣨࣴ = 1;
    private static final int ㅤ࣮࣮ࣷ = 4096;
    public static final int ㅤ࣯ࣴ࣪ = 0;
    public static final int ㅤࣱࣳࣥ = 1;
    public static final int ㅤࣥࣼࣷ = 2;
    private static final Component[] ㅤࣲࣹ࣬ = new Component[]{ㅤࣲࣦࣵ, ㅤࣶࣾࣷ, ㅤ࣬ࣻࣤ};
    private static final Component[] ㅤࣾࣼࣼ = new Component[]{ㅤࣺ࣪ࣼ, ㅤࣹ࣪ࣵ, ㅤ࣮ࣽࣨ};
    private static final int ㅤ࣮ࣩࣳ = 10;
    private static final int ㅤࣥࣨࣻ = 0;
    private static final int ㅤ࣯ࣸࣨ = 1;
    private static final int ㅤࣼࣨࣽ = 2;
    private static final int ㅤࣣࣸࣴ = 3;
    private static final int ㅤࣦࣻࣧ = 4;
    private static final int ㅤࣲ࣮࣭ = 5;
    @SaveToDisk
    private ㅤࣱࣶࣵ grid = new ㅤࣱࣶࣵ();
    @SaveToDisk
    private final NotifiableInventory<AEItemKey> buffer;
    @SaveToDisk
    private ㅤࣽࣧࣳ history = new ㅤࣽࣧࣳ();
    @SaveToDisk
    private ㅤࣽࣧࣳ favorites = new ㅤࣽࣧࣳ();
    private List<GenericStack> ㅤࣧࣼࣤ = Collections.emptyList();
    private List<GenericStack> ㅤࣰࣹࣳ = Collections.emptyList();
    @SyncToClient
    private KeyCounter clientContents = new KeyCounter();
    @SaveToDisk
    private int range = 2;
    @SaveToDisk
    private int craftAmount = 1;
    @SaveToDisk
    private int chainSource = 0;
    @SaveToDisk
    private boolean fluidSubstitution = true;
    private final ㅤࣼࣼࣧ ㅤࣲࣺ࣬ = new ㅤࣼࣼࣧ();
    final KeyStorage ㅤࣰࣱࣽ = new KeyStorage();
    private final ObjectArrayList<MEStorageProvider> ㅤ࣪ࣴ࣪ = new ObjectArrayList();
    private final ObjectArrayList<MEStorage> ㅤࣲࣵࣴ = new ObjectArrayList();
    private final Reference2ObjectOpenHashMap<ㅤࣩࣷ࣫, ㅤࣩࣷ࣫> ㅤࣰࣦࣸ = new Reference2ObjectOpenHashMap();
    @Nullable
    private Task ㅤࣣࣾࣤ;
    private int ㅤࣶࣶ࣫;
    @Nullable
    private ㅤࣩࣷ࣫ ㅤࣴ࣫ࣧ;
    private boolean ㅤ࣭ࣺࣧ = true;
    private boolean ㅤࣱࣲࣼ = true;
    private int ㅤࣲ࣭࣫ = 20;
    private int ㅤࣹࣴࣼ = -1;
    private boolean ㅤࣦ࣯࣫;
    @Nullable
    private Component ㅤ࣭ࣵࣥ;
    private boolean ㅤࣴࣽࣽ;

    public CraftingStationMachine(MetaMachineBlockEntity var1) {
        super(var1);
        this.buffer = NotifiableInventory.items(this, 36, IO.NONE, IO.BOTH);
        this.buffer.addChangedListener(() -> {
            if (!this.ㅤࣴࣽࣽ) {
                this.ㅤࣲࣺ࣬.ㅤࣺ࣬ࣾ();
            }

            this.ㅤࣱࣲࣼ = true;
        });
        this.ㅤࣲࣺ࣬.ㅤࣦࣵࣥ(this.ㅤࣲࣵࣴ, this.buffer.storage);
    }

    public void onLoad() {
        super.onLoad();
        this.ㅤࣦࣵࣥ(this.history);
        this.ㅤࣦࣵࣥ(this.favorites);
        this.ㅤ࣬ࣾࣨ();
        this.ㅤࣲ࣮ࣤ();
    }

    private void ㅤࣦࣵࣥ(ㅤࣽࣧࣳ var1) {
        ObjectArrayList var5 = var1.ㅤࣦࣨࣻ();
        int var2 = 0;

        for (int var3 = var5.size(); var2 < var3; var2++) {
            ㅤࣩࣷ࣫ var4;
            if ((var4 = (ㅤࣩࣷ࣫)var5.get(var2)).ㅤࣦࣵࣥ() == null && (var4 = this.ㅤࣦࣵࣥ(var4)) != null) {
                var5.set(var2, var4);
            }
        }
    }

    public void onUnload() {
        this.ㅤࣰࣥࣳ();
        this.ㅤ࣭ࣤࣳ();
        super.onUnload();
    }

    public void onMachineRemoved() {
        this.clearInventory(this.buffer.storage);
    }

    public ModularUI createUI(Player var1) {
        ModularUI var2;
        (var2 = MachineWindow.createUI(this, this, var1)).registerCloseListener(this::ㅤࣲࣦࣻ);
        if (!this.isRemote()) {
            this.ㅤࣶࣶ࣫++;
            this.ㅤࣣࣾࣤ = this.subscribeServerTick(this.ㅤࣣࣾࣤ, this::ㅤ࣭ࣩࣶ);
            this.ㅤࣲ࣭࣫ = 0;
            this.ㅤࣹࣦ࣪();
        }

        return var2;
    }

    private void ㅤࣲࣦࣻ() {
        if (this.isRemote()) {
            this.ㅤࣧࣼࣤ = Collections.emptyList();
            this.ㅤࣰࣹࣳ = Collections.emptyList();
        } else {
            if (this.ㅤࣶࣶ࣫ > 0) {
                this.ㅤࣶࣶ࣫--;
            }

            if (this.ㅤࣶࣶ࣫ <= 0) {
                this.ㅤࣰࣥࣳ();
                this.ㅤ࣭ࣤࣳ();
            }
        }
    }

    private void ㅤ࣭ࣤࣳ() {
        this.ㅤ࣪ࣴ࣪.clear();
        this.ㅤࣲࣵࣴ.clear();
        this.ㅤࣲࣺ࣬.ㅤࣦࣵࣥ(this.ㅤࣲࣵࣴ, this.buffer.storage);
        this.ㅤࣲࣺ࣬.ㅤࣺ࣬ࣾ();
        this.ㅤࣰࣱࣽ.storage.clear();
        this.clientContents = new KeyCounter();
        this.ㅤࣱࣲࣼ = true;
        this.ㅤࣹࣴࣼ = -1;
        this.ㅤࣦ࣯࣫ = false;
        this.ㅤࣴ࣫ࣧ = null;
        this.ㅤ࣭ࣺࣧ = true;
        this.ㅤ࣭ࣵࣥ = null;
        this.ㅤࣰࣦࣸ.clear();
        ObjectListIterator var1 = this.history.ㅤࣦࣨࣻ().iterator();

        while (var1.hasNext()) {
            ((ㅤࣩࣷ࣫)var1.next()).ㅤࣲࣦࣻ();
        }

        var1 = this.favorites.ㅤࣦࣨࣻ().iterator();

        while (var1.hasNext()) {
            ((ㅤࣩࣷ࣫)var1.next()).ㅤࣲࣦࣻ();
        }

        this.ㅤ࣬ࣾࣨ();
        this.ㅤࣲ࣮ࣤ();
    }

    private void ㅤࣰࣥࣳ() {
        if (this.ㅤࣣࣾࣤ != null) {
            this.ㅤࣣࣾࣤ.cancel();
            this.ㅤࣣࣾࣤ = null;
        }
    }

    private void ㅤ࣭ࣩࣶ() {
        if (--this.ㅤࣲ࣭࣫ <= 0) {
            this.ㅤࣲ࣭࣫ = 20;
            this.ㅤࣹࣦ࣪();
        } else {
            MEStorageProviderIndex var1;
            if ((var1 = MEStorageProviderIndex.getIfPresent(this.getLevel())) != null && var1.version() != this.ㅤࣹࣴࣼ) {
                this.ㅤࣹࣦ࣪();
            }
        }

        if (this.ㅤࣱࣲࣼ) {
            this.ㅤࣱࣲࣼ = false;
            this.ㅤࣩࣴࣻ();
        }
    }

    private void ㅤࣹࣦ࣪() {
        this.ㅤ࣪ࣴ࣪.clear();
        this.ㅤࣲࣵࣴ.clear();
        Level var1;
        MEStorageProviderIndex var3;
        if ((var1 = this.getLevel()) != null && (var3 = MEStorageProviderIndex.getIfPresent(var1)) != null) {
            this.ㅤࣹࣴࣼ = var3.version();
            var3.query(this.getPos().getX(), this.getPos().getY(), this.getPos().getZ(), this.range, this.ㅤ࣪ࣴ࣪);
            ObjectListIterator var4 = this.ㅤ࣪ࣴ࣪.iterator();

            while (var4.hasNext()) {
                MEStorage var2;
                if ((var2 = MEStorageProviderIndex.storageOf((MEStorageProvider)var4.next())) != null) {
                    this.ㅤࣲࣵࣴ.add(var2);
                }
            }
        }

        this.ㅤࣲࣺ࣬.ㅤࣦࣵࣥ(this.ㅤࣲࣵࣴ, this.buffer.storage);
        this.ㅤࣦ࣯࣫ = true;
        this.ㅤࣱࣲࣼ = true;
    }

    private void ㅤࣲࣶࣥ() {
        if (!this.ㅤࣦ࣯࣫) {
            this.ㅤࣹࣦ࣪();
        }
    }

    private void ㅤࣩࣴࣻ() {
        AEKeyLongMap var1 = this.ㅤࣰࣱࣽ.storage;
        this.ㅤࣰࣱࣽ.storage.clear();
        KeyCounter var2 = this.ㅤࣲࣺ࣬.ㅤࣦࣵࣥ();
        KeyCounter var3 = new KeyCounter();
        Iterator var7 = var2.iterator();

        while (var7.hasNext()) {
            Entry var4;
            long var5;
            if ((var5 = (var4 = (Entry)var7.next()).getLongValue()) > 0L) {
                var1.put((AEKey)var4.getKey(), var5);
                var3.add((AEKey)var4.getKey(), var5);
            }
        }

        this.clientContents = var3;
    }

    @Nullable
    public AEItemKey ㅤࣦࣵࣥ(int var1) {
        return this.grid.ㅤࣦࣵࣥ(var1);
    }

    private void ㅤࣦࣵࣥ(int var1, @Nullable AEKey var2) {
        if (!this.isRemote()) {
            AEItemKey var3;
            AEItemKey var4 = var2 instanceof AEItemKey ? (var3 = (AEItemKey)var2) : null;
            if (this.grid.ㅤࣦࣵࣥ(var1, var4)) {
                this.ㅤ࣭ࣺࣧ = true;
                this.ㅤ࣭ࣵࣥ = null;
            }
        }
    }

    private void ㅤ࣮ࣽࣨ() {
        if (this.grid.ㅤࣦࣵࣥ()) {
            this.ㅤ࣭ࣺࣧ = true;
        }

        this.ㅤ࣭ࣵࣥ = null;
    }

    @Nullable
    private ㅤࣩࣷ࣫ ㅤࣹ࣪ࣵ() {
        if (!this.ㅤ࣭ࣺࣧ) {
            return this.ㅤࣴ࣫ࣧ;
        }

        this.ㅤ࣭ࣺࣧ = false;
        this.ㅤࣴ࣫ࣧ = null;
        Level var1;
        if ((var1 = this.getLevel()) != null && !this.grid.ㅤࣺ࣬ࣾ()) {
            AEItemKey[] var2 = this.grid.ㅤࣦࣨࣻ();
            CraftingRecipe var3;
            if ((var3 = ㅤࣦࣵࣥ(var1, var2)) == null) {
                return null;
            }

            ItemStack var4;
            if ((var4 = var3.getResultItem(var1.registryAccess())).isEmpty()) {
                return null;
            }

            this.ㅤࣴ࣫ࣧ = ㅤࣩࣷ࣫.ㅤࣦࣵࣥ(var3, null, var2, var4);
            return this.ㅤࣴ࣫ࣧ;
        } else {
            return null;
        }
    }

    @Nullable
    private static CraftingRecipe ㅤࣦࣵࣥ(Level var0, AEItemKey[] var1) {
        CraftingContainer var2 = ㅤࣦࣵࣥ(var1);
        return (CraftingRecipe)var0.getRecipeManager().getRecipeFor(RecipeType.CRAFTING, var2, var0).orElse(null);
    }

    private static CraftingContainer ㅤࣦࣵࣥ(AEItemKey[] var0) {
        TransientCraftingContainer var1 = new TransientCraftingContainer(CraftingStationMachine.ㅤ࣯ࣩࣥ.ㅤࣦࣵࣥ, 3, 3);

        for (int var2 = 0; var2 < var0.length && var2 < 9; var2++) {
            if (var0[var2] != null) {
                var1.setItem(var2, var0[var2].getReadOnlyStack().copyWithCount(1));
            }
        }

        return var1;
    }

    @Nullable
    private ㅤࣩࣷ࣫ ㅤࣦࣵࣥ(ㅤࣩࣷ࣫ var1) {
        Level var2 = this.getLevel();
        AEItemKey[] var3 = var1.ㅤࣲ࣯ࣣ();
        if (var2 != null && var3 != null) {
            CraftingRecipe var4;
            if ((var4 = ㅤࣦࣵࣥ(var2, var3)) == null) {
                return null;
            }

            ItemStack var5;
            return (var5 = var4.getResultItem(var2.registryAccess())).isEmpty() ? null : ㅤࣩࣷ࣫.ㅤࣦࣵࣥ(var4, var1.ㅤࣺ࣬ࣾ(), var3, var5);
        } else {
            return null;
        }
    }

    @Nullable
    private ㅤࣩࣷ࣫ ㅤࣺ࣬ࣾ(ㅤࣩࣷ࣫ var1) {
        if (var1.ㅤࣦࣵࣥ() != null) {
            return var1;
        }

        ㅤࣩࣷ࣫ var2;
        if ((var2 = (ㅤࣩࣷ࣫)this.ㅤࣰࣦࣸ.get(var1)) != null) {
            return var2;
        }

        if ((var2 = this.ㅤࣦࣵࣥ(var1)) == null) {
            return null;
        }

        this.ㅤࣰࣦࣸ.put(var1, var2);
        return var2;
    }

    @Nullable
    private GenericStack ㅤ࣫ࣼࣴ() {
        ㅤࣩࣷ࣫ var1;
        return (var1 = this.ㅤࣹ࣪ࣵ()) == null ? null : var1.ㅤࣱࣳࣥ()[0];
    }

    private Component ㅤࣱࣾࣧ() {
        GenericStack var1;
        return (Component)((var1 = this.ㅤ࣫ࣼࣴ()) == null ? ㅤ࣭ࣤࣳ : var1.what().getDisplayName().copy().append(Component.literal(" x" + var1.amount())));
    }

    private Component ㅤࣰࣶࣷ() {
        Component var1 = this.ㅤ࣭ࣵࣥ;
        return (Component)(this.ㅤ࣭ࣵࣥ == null ? Component.empty() : var1);
    }

    private void ㅤ࣮࣭ࣺ(int var1) {
        if (!this.isRemote()) {
            switch (var1) {
                case 0:
                    this.ㅤࣺ࣬ࣾ(1);
                    return;
                case 1:
                    this.ㅤࣺ࣬ࣾ(-1);
                    return;
                case 2:
                    this.ㅤࣺ࣬ࣾ();
                    return;
                case 3:
                    this.ㅤ࣮ࣽࣨ();
                    return;
                case 4:
                    this.ㅤࣦࣵࣥ();
                default:
                    return;
                case 5:
                    this.ㅤࣺ࣬ࣾ(this.ㅤࣥࣼࣷ());
            }
        }
    }

    public void ㅤࣦࣵࣥ() {
        ㅤࣩࣷ࣫ var1;
        if ((var1 = this.ㅤࣹ࣪ࣵ()) != null) {
            this.favorites.ㅤࣦࣵࣥ(var1);
            this.ㅤࣲ࣮ࣤ();
        }
    }

    public int ㅤࣺ࣬ࣾ(int var1) {
        this.ㅤࣲࣶࣥ();
        ㅤࣩࣷ࣫ var2;
        if ((var2 = this.ㅤࣹ࣪ࣵ()) == null) {
            this.ㅤ࣭ࣵࣥ = ㅤ࣭ࣤࣳ;
            return 0;
        }

        long var3 = var1 < 0 ? 4096L : Math.max(1, var1);
        long var5 = 0L;
        this.ㅤࣴࣽࣽ = true;

        try {
            while (var5 < var3) {
                AEKey[] var9;
                if ((var9 = this.ㅤࣱࣳࣥ(var2)) == null || !this.ㅤࣦࣵࣥ(var2, var9)) {
                    this.ㅤࣦࣨࣻ(var2);
                    break;
                }

                var5++;
            }
        } finally {
            this.ㅤࣴࣽࣽ = false;
            this.ㅤࣲࣺ࣬.ㅤࣺ࣬ࣾ();
        }

        if (var5 > 0L) {
            this.ㅤ࣭ࣵࣥ = null;
            this.ㅤ࣮࣭ࣺ(var2);
        }

        return (int)var5;
    }

    public boolean ㅤࣺ࣬ࣾ() {
        this.ㅤࣲࣶࣥ();
        ㅤࣩࣷ࣫ var1;
        if ((var1 = this.ㅤࣹ࣪ࣵ()) == null) {
            this.ㅤ࣭ࣵࣥ = ㅤ࣭ࣤࣳ;
            return false;
        }

        long var2 = Math.max(1, this.craftAmount);
        ㅤࣥ࣫ࣷ.ㅤ࣯ࣩࣥ var6;
        if (!(var6 = ㅤࣥ࣫ࣷ.ㅤࣦࣵࣥ(var1, var2, this.ㅤࣲࣺ࣬, this.fluidSubstitution, this.ㅤࣩ࣭ࣨ())).ㅤࣦࣵࣥ()) {
            AEKey var7 = var6.ㅤ࣮࣭ࣺ();
            this.ㅤ࣭ࣵࣥ = var7 == null ? ㅤࣶࣻࣧ : ㅤࣦࣵࣥ(var7, var6.ㅤࣦࣨࣻ());
            return false;
        }

        this.ㅤࣴࣽࣽ = true;

        boolean var3;
        try {
            var3 = var6.ㅤࣦࣵࣥ(this::ㅤࣦࣵࣥ);
        } finally {
            this.ㅤࣴࣽࣽ = false;
            this.ㅤࣲࣺ࣬.ㅤࣺ࣬ࣾ();
        }

        if (!var3) {
            this.ㅤࣦࣨࣻ(var1);
            return false;
        } else {
            this.ㅤ࣭ࣵࣥ = null;
            this.ㅤ࣮࣭ࣺ(var1);
            return true;
        }
    }

    private ㅤࣽࣧࣳ[] ㅤࣩ࣭ࣨ() {
        switch (this.chainSource) {
            case 1:
                return new ㅤࣽࣧࣳ[]{this.favorites};
            case 2:
                return new ㅤࣽࣧࣳ[]{this.history};
            default:
                return new ㅤࣽࣧࣳ[]{this.favorites, this.history};
        }
    }

    private void ㅤ࣮࣭ࣺ(ㅤࣩࣷ࣫ var1) {
        this.history.ㅤࣦࣵࣥ(var1);
        this.ㅤ࣬ࣾࣨ();
        this.ㅤࣱࣲࣼ = true;
    }

    private void ㅤࣦࣨࣻ(ㅤࣩࣷ࣫ var1) {
        GenericStack var2 = this.ㅤ࣯ࣴ࣪(var1);
        this.ㅤ࣭ࣵࣥ = var2 == null ? ㅤࣶࣻࣧ : ㅤࣦࣵࣥ(var2.what(), var2.amount());
    }

    private static Component ㅤࣦࣵࣥ(AEKey var0, long var1) {
        return ㅤࣶࣻࣧ.copy().append(": ").append(var0.getDisplayName().copy()).append(" x" + var1);
    }

    @Nullable
    private GenericStack ㅤ࣯ࣴ࣪(ㅤࣩࣷ࣫ var1) {
        if ((var1 = this.ㅤࣺ࣬ࣾ(var1)) == null) {
            return null;
        }

        ㅤࣨ࣫ࣼ[] var2 = var1.ㅤࣦࣨࣻ();
        int[] var3 = var1.ㅤ࣯ࣴ࣪();

        for (int var4 = 0; var4 < var2.length; var4++) {
            ㅤࣨ࣫ࣼ var5 = var2[var4];
            AEItemKey var6 = var1.ㅤࣦࣵࣥ(var4 < var3.length ? var3[var4] : -1);
            AEKey var7;
            if ((var7 = ㅤࣺࣧࣼ.ㅤࣦࣵࣥ(var5, var6, this.ㅤࣲࣺ࣬, this.fluidSubstitution)) == null) {
                AEKey[] var13;
                if (this.fluidSubstitution && var5.ㅤࣺ࣬ࣾ() && ((Object[])(var13 = var5.ㅤ࣯ࣴ࣪())).length > 0) {
                    return new GenericStack(((Object[])var13)[0], Math.max(1L, var5.ㅤ࣮࣭ࣺ()));
                }

                if ((var13 = (AEKey)(var6 != null ? var6 : var5.ㅤࣹࣳࣷ())) == null) {
                    return null;
                }

                return new GenericStack(var13, Math.max(1L, var5.ㅤࣦࣵࣥ()));
            }

            long var8 = ㅤࣺࣧࣼ.ㅤࣦࣵࣥ(var5, var7);
            long var10;
            if ((var10 = this.ㅤࣲࣺ࣬.ㅤࣦࣵࣥ(var7)) < var8) {
                return new GenericStack(var7, var8 - var10);
            }
        }

        return null;
    }

    private void ㅤ࣬ࣾࣨ() {
        this.ㅤࣧࣼࣤ = ㅤࣺ࣬ࣾ(this.history);
    }

    private void ㅤࣲ࣮ࣤ() {
        this.ㅤࣰࣹࣳ = ㅤࣺ࣬ࣾ(this.favorites);
    }

    private static List<GenericStack> ㅤࣺ࣬ࣾ(ㅤࣽࣧࣳ var0) {
        ObjectArrayList var3 = var0.ㅤࣦࣨࣻ();
        ObjectArrayList var1 = new ObjectArrayList(var3.size());
        ObjectListIterator var4 = var3.iterator();

        while (var4.hasNext()) {
            ㅤࣩࣷ࣫ var2 = (ㅤࣩࣷ࣫)var4.next();
            var1.add(var2.ㅤࣱࣳࣥ()[0]);
        }

        return var1;
    }

    private AEKey @Nullable [] ㅤࣱࣳࣥ(ㅤࣩࣷ࣫ var1) {
        if ((var1 = this.ㅤࣺ࣬ࣾ(var1)) == null) {
            return null;
        }

        ㅤࣨ࣫ࣼ[] var2 = var1.ㅤࣦࣨࣻ();
        int[] var3 = var1.ㅤ࣯ࣴ࣪();
        AEKey[] var4 = new AEKey[var2.length];

        for (int var5 = 0; var5 < var2.length; var5++) {
            AEItemKey var6 = var1.ㅤࣦࣵࣥ(var5 < var3.length ? var3[var5] : -1);
            AEKey var8;
            if ((var8 = ㅤࣺࣧࣼ.ㅤࣦࣵࣥ(var2[var5], var6, this.ㅤࣲࣺ࣬, this.fluidSubstitution)) == null) {
                return null;
            }

            var4[var5] = var8;
        }

        return var4;
    }

    private boolean ㅤࣦࣵࣥ(ㅤࣩࣷ࣫ var1, AEKey[] var2) {
        Level var3;
        if ((var3 = this.getLevel()) == null) {
            return false;
        }

        if ((var1 = this.ㅤࣺ࣬ࣾ(var1)) == null) {
            return false;
        }

        CraftingRecipe var4;
        if ((var4 = var1.ㅤࣦࣵࣥ()) == null) {
            return false;
        }

        ㅤࣨ࣫ࣼ[] var5 = var1.ㅤࣦࣨࣻ();
        int[] var6 = var1.ㅤ࣯ࣴ࣪();
        if (var2.length != var5.length) {
            return false;
        }

        for (int var7 = 0; var7 < var5.length; var7++) {
            AEKey var9;
            if ((var9 = var2[var7]) == null) {
                return false;
            }

            long var10 = ㅤࣺࣧࣼ.ㅤࣦࣵࣥ(var5[var7], var9);
            if (this.ㅤࣲࣺ࣬.ㅤࣦࣵࣥ(var9, var10, true) < var10) {
                return false;
            }
        }

        for (int var15 = 0; var15 < var5.length; var15++) {
            long var19 = ㅤࣺࣧࣼ.ㅤࣦࣵࣥ(var5[var15], var2[var15]);
            if (this.ㅤࣲࣺ࣬.ㅤࣦࣵࣥ(var2[var15], var19, false) < var19) {
                return false;
            }
        }

        TransientCraftingContainer var16 = new TransientCraftingContainer(CraftingStationMachine.ㅤ࣯ࣩࣥ.ㅤࣦࣵࣥ, 3, 3);
        boolean[] var20 = new boolean[9];

        for (int var21 = 0; var21 < var5.length; var21++) {
            int var11;
            if ((var11 = var21 < var6.length ? var6[var21] : -1) >= 0) {
                AEKey var8;
                if ((var8 = var2[var21]) instanceof AEItemKey) {
                    AEItemKey var12 = (AEItemKey)var8;
                    var16.setItem(var11, var12.getReadOnlyStack().copyWithCount(1));
                } else {
                    AEItemKey var25;
                    if ((var25 = ㅤࣦࣵࣥ(var1, var5[var21], var11)) == null) {
                        return false;
                    }

                    var16.setItem(var11, var25.getReadOnlyStack().copyWithCount(1));
                    var20[var11] = true;
                }
            }
        }

        ItemStack var22;
        if ((var22 = var4.assemble(var16, var3.registryAccess())).isEmpty()) {
            GenericStack[] var23;
            int var17 = (var23 = var1.ㅤࣱࣳࣥ()).length;

            for (int var26 = 0; var26 < var17; var26++) {
                GenericStack var14 = var23[var26];
                this.ㅤࣺ࣬ࣾ(var14.what(), var14.amount());
            }
        } else {
            this.ㅤࣺ࣬ࣾ(AEItemKey.of(var22), var22.getCount());
        }

        NonNullList var24 = var4.getRemainingItems(var16);

        for (int var18 = 0; var18 < var24.size() && var18 < 9; var18++) {
            ItemStack var27;
            if (!var20[var18] && !(var27 = (ItemStack)var24.get(var18)).isEmpty()) {
                this.ㅤࣺ࣬ࣾ(AEItemKey.of(var27), var27.getCount());
            }
        }

        this.ㅤࣱࣲࣼ = true;
        return true;
    }

    @Nullable
    private static AEItemKey ㅤࣦࣵࣥ(ㅤࣩࣷ࣫ var0, ㅤࣨ࣫ࣼ var1, int var2) {
        AEItemKey var3;
        if ((var3 = var0.ㅤࣦࣵࣥ(var2)) != null && var1.ㅤࣦࣵࣥ(var3.getReadOnlyStack())) {
            return var3;
        }

        AEKey var4;
        AEItemKey var5;
        return (var4 = var1.ㅤࣹࣳࣷ()) instanceof AEItemKey ? (var5 = (AEItemKey)var4) : null;
    }

    private void ㅤࣺ࣬ࣾ(@Nullable AEKey var1, long var2) {
        if (var1 instanceof AEItemKey var8 && var2 > 0L) {
            long var4 = this.ㅤࣲࣺ࣬.ㅤࣺ࣬ࣾ(var8, var2, false);
            long var6;
            if ((var6 = var2 - var4) > 0L) {
                Block.popResource(this.getLevel(), this.getPos().above(), var8.toStack((int)Math.min(var6, 2147483647L)));
            }
        }
    }

    public void requestImport(ResourceLocation var1) {
        DataSyncNetwork.sendBlockEntityToServer(this.getHolder(), FieldDataManager.writeRemoteCall(this.getHolder(), this, "importRecipe", new Object[]{var1}));
    }

    @RemoteCall
    private void importRecipe(ResourceLocation var1) {
        this.ㅤࣺ࣬ࣾ(var1);
    }

    public boolean ㅤࣺ࣬ࣾ(ResourceLocation var1) {
        this.ㅤࣲࣶࣥ();
        Level var2;
        if ((var2 = this.getLevel()) == null) {
            return false;
        }

        Object var4;
        if ((var4 = var2.getRecipeManager().byKey(var1).orElse(null)) instanceof CraftingRecipe) {
            CraftingRecipe var3 = (CraftingRecipe)var4;
            ItemStack var7;
            if ((var7 = var3.getResultItem(var2.registryAccess())).isEmpty()) {
                return false;
            }

            AEItemKey[] var6;
            if ((var6 = this.ㅤࣦࣵࣥ(var2, var3)) == null) {
                return false;
            }

            this.grid.ㅤࣦࣵࣥ(var6);
            this.ㅤ࣭ࣺࣧ = true;
            this.ㅤ࣭ࣵࣥ = null;
            ㅤࣩࣷ࣫ var5 = ㅤࣩࣷ࣫.ㅤࣦࣵࣥ(var3, var1, var6, var7);
            this.history.ㅤࣦࣵࣥ(var5);
            this.ㅤ࣬ࣾࣨ();
            this.ㅤࣱࣲࣼ = true;
            return true;
        } else {
            return false;
        }
    }

    @Nullable
    private AEItemKey[] ㅤࣦࣵࣥ(Level var1, CraftingRecipe var2) {
        AEItemKey[] var3;
        return (var3 = this.ㅤࣦࣵࣥ(var2)) != null && var2.matches(ㅤࣦࣵࣥ(var3), var1) ? var3 : this.ㅤࣺ࣬ࣾ(var1, var2);
    }

    @Nullable
    private AEItemKey[] ㅤࣦࣵࣥ(CraftingRecipe var1) {
        NonNullList var2 = var1.getIngredients();
        AEItemKey[] var3 = new AEItemKey[9];
        ShapedRecipe var4;
        int var9 = var1 instanceof ShapedRecipe ? (var4 = (ShapedRecipe)var1).getWidth() : 0;
        int var10 = 0;
        int var5 = 0;
        if (var9 > 0) {
            int var6 = var2.size() / var9;
            var10 = Math.max(0, (3 - var9) / 2);
            var5 = Math.max(0, (3 - var6) / 2);
        }

        for (int var11 = 0; var11 < var2.size() && var11 < 9; var11++) {
            Ingredient var7;
            if (!(var7 = (Ingredient)var2.get(var11)).isEmpty()) {
                AEItemKey var12;
                if ((var12 = this.ㅤࣦࣵࣥ(var7)) == null) {
                    return null;
                }

                int var10000 = var9 > 0 ? (var5 + var11 / var9) * 3 + var10 + var11 % var9 : var11;
                int var8 = var9 > 0 ? (var5 + var11 / var9) * 3 + var10 + var11 % var9 : var11;
                if (var10000 < 0 || var8 >= 9) {
                    return null;
                }

                var3[var8] = var12;
            }
        }

        return var3;
    }

    @Nullable
    private AEItemKey[] ㅤࣺ࣬ࣾ(Level var1, CraftingRecipe var2) {
        NonNullList var3;
        int var4;
        if ((var4 = (var3 = var2.getIngredients()).size()) != 0 && var4 <= 9) {
            boolean var5;
            if (var5 = var2 instanceof ShapedRecipe) {
                ShapedRecipe var11;
                int var13 = (var11 = (ShapedRecipe)var2).getWidth();
                int var14 = var11.getHeight();
                if (var13 > 0 && var14 > 0 && (long)var13 * var14 == var4) {
                    for (int var15 = 0; var15 + var13 <= 3; var15++) {
                        for (int var16 = 0; var16 + var14 <= 3; var16++) {
                            AEItemKey[] var12;
                            if ((var12 = this.ㅤࣦࣵࣥ(var3, var4, var13, var15, var16)) != null && var2.matches(ㅤࣦࣵࣥ(var12), var1)) {
                                return var12;
                            }
                        }
                    }

                    return null;
                } else {
                    return null;
                }
            } else {
                if (!(var2 instanceof ShapelessRecipe)) {
                    return null;
                }

                for (int var10 = 1; var10 <= var4; var10++) {
                    int var6;
                    if ((var6 = (var4 + var10 - 1) / var10) <= 3) {
                        for (int var7 = 0; var7 + var10 <= 3; var7++) {
                            for (int var8 = 0; var8 + var6 <= 3; var8++) {
                                AEItemKey[] var9;
                                if ((var9 = this.ㅤࣦࣵࣥ(var3, var4, var10, var7, var8)) != null && var2.matches(ㅤࣦࣵࣥ(var9), var1)) {
                                    return var9;
                                }
                            }
                        }
                    }
                }

                return null;
            }
        } else {
            return null;
        }
    }

    private AEItemKey @Nullable [] ㅤࣦࣵࣥ(List<Ingredient> var1, int var2, int var3, int var4, int var5) {
        AEItemKey[] var6 = new AEItemKey[9];

        for (int var7 = 0; var7 < var2; var7++) {
            Ingredient var8;
            if (!(var8 = (Ingredient)var1.get(var7)).isEmpty()) {
                AEItemKey var10;
                if ((var10 = this.ㅤࣦࣵࣥ(var8)) == null) {
                    return null;
                }

                int var9;
                if ((var9 = (var5 + var7 / var3) * 3 + var4 + var7 % var3) < 0 || var9 >= 9) {
                    return null;
                }

                var6[var9] = var10;
            }
        }

        return var6;
    }

    @Nullable
    private AEItemKey ㅤࣦࣵࣥ(Ingredient var1) {
        Iterator var2 = this.ㅤࣲࣺ࣬.ㅤࣦࣵࣥ().iterator();

        while (var2.hasNext()) {
            Entry var3;
            Object var5;
            if ((var3 = (Entry)var2.next()).getLongValue() > 0L && (var5 = var3.getKey()) instanceof AEItemKey) {
                AEItemKey var4 = (AEItemKey)var5;
                if (var1.test(var4.getReadOnlyStack())) {
                    return var4;
                }
            }
        }

        ItemStack[] var7;
        int var8 = (var7 = var1.getItems()).length;

        for (int var9 = 0; var9 < var8; var9++) {
            AEItemKey var6;
            ItemStack var10;
            if ((var6 = AEItemKey.of(var10 = var7[var9])) != null) {
                return var6;
            }
        }

        return null;
    }

    public Widget createUIWidget() {
        UIElement var1;
        SyncValue var2 = (var1 = Form.page()).addSyncValue(SyncValue.ofComponent(this::ㅤࣱࣾࣧ, this.ㅤࣱࣾࣧ()));
        SyncValue var3 = var1.addSyncValue(SyncValue.ofComponent(this::ㅤࣰࣶࣷ, this.ㅤࣰࣶࣷ()));
        var1.addChild(Form.inlineNumberRow(ㅤࣹࣳࣷ, NumberField.ofInt(-1, this::ㅤࣱࣳࣥ, this::ㅤࣱࣳࣥ, 1, 16), new Component[0]));
        var1.addChild(Form.inlineNumberRow(ㅤࣰࣶࣷ, NumberField.ofInt(-1, this::ㅤࣥࣼࣷ, this::ㅤࣦࣨࣻ, 1, 4096), new Component[0]));
        var1.addChild(Form.controlRow(ㅤ࣬ࣾࣨ, Switch.of(this::ㅤࣲ࣯ࣣ, this::ㅤࣦࣵࣥ), new Component[]{ㅤࣲ࣮ࣤ}));
        var1.addChild(Form.controlRow(ㅤࣶࣵࣤ, this.ㅤࣶࣵࣤ(), new Component[0]));
        UIElement var4;
        (var4 = UIElement.centeredRow(54).layout(var0 -> var0.justifyContent(AlignContent.CENTER)))
            .addChildren(new Widget[]{this.ㅤࣶࣾࣷ(), Label.of(10, () -> Component.literal("\u2192")), this.ㅤ࣬ࣻࣤ()});
        var1.addChild(var4);
        var1.addChild(this.ㅤࣦࣵࣥ(ㅤࣰࣥࣳ, 0, ㅤࣩ࣭ࣨ, 5, ㅤ࣭ࣩࣶ, 1));
        var1.addChild(this.ㅤࣦࣵࣥ(ㅤࣹࣦ࣪, 2, ㅤࣲࣶࣥ, 3, ㅤࣩࣴࣻ, 4));
        StatusPanel var5;
        (var5 = new StatusPanel()).addLine(ㅤࣲࣦࣻ, var2::getValue);
        var5.addLine(ㅤࣶࣻࣧ, var3::getValue);
        var1.addChild(var5);
        return var1;
    }

    private Widget ㅤࣦࣵࣥ(Component var1, int var2, Component var3, int var4, Component var5, int var6) {
        UIElement var7;
        (var7 = UIElement.centeredRow(14).layout(var0 -> var0.justifyContent(AlignContent.CENTER)))
            .addChildren(new Widget[]{this.ㅤࣦࣵࣥ(var1, var2), this.ㅤࣦࣵࣥ(var3, var4), this.ㅤࣦࣵࣥ(var5, var6)});
        return var7;
    }

    private ButtonGroup ㅤࣶࣵࣤ() {
        return ButtonGroup.single(ㅤࣲࣹ࣬.length, var0 -> ㅤࣾࣼࣼ[var0], this::ㅤࣹࣳࣷ, this::ㅤ࣯ࣴ࣪).compact().optionTooltips(var0 -> List.of(ㅤࣲࣹ࣬[var0]));
    }

    Widget ㅤࣲࣦࣵ() {
        byte var1 = 4;
        UIElement var2 = UIElement.column(162).layout(var0 -> var0.gapAll(2.0F));

        for (int var3 = 0; var3 < var1; var3++) {
            UIElement var4 = UIElement.row(18);

            for (int var5 = 0; var5 < 9; var5++) {
                int var6 = var3 * 9 + var5;
                var4.addChild((Widget)(var6 < 36 ? ItemSlot.of(this.buffer.storage, var6, true, true) : UIElement.spacer(18, 18)));
            }

            var2.addChild(var4);
        }

        return var2;
    }

    private Widget ㅤࣶࣾࣷ() {
        UIElement var1 = UIElement.column(54);

        for (int var2 = 0; var2 < 3; var2++) {
            UIElement var3 = UIElement.row(18);

            for (int var4 = 0; var4 < 3; var4++) {
                int var5 = var2 * 3 + var4;
                var3.addChild(PhantomAEKeySlot.of(() -> this.ㅤࣦࣵࣥ(var5), var2x -> this.ㅤࣦࣵࣥ(var5, var2x), var0 -> true).xeiPhantom());
            }

            var1.addChild(var3);
        }

        return var1;
    }

    private Widget ㅤ࣬ࣻࣤ() {
        return AEKeySlot.display(() -> {
            GenericStack var1;
            return (var1 = this.ㅤ࣫ࣼࣴ()) == null ? null : var1.what();
        }, () -> {
            GenericStack var1;
            return (var1 = this.ㅤ࣫ࣼࣴ()) == null ? 0L : var1.amount();
        });
    }

    private Button ㅤࣦࣵࣥ(Component var1, int var2) {
        return Button.text(48, var1).setOnServerClick(() -> this.ㅤ࣮࣭ࣺ(var2)).disabled(() -> this.ㅤࣹ࣪ࣵ() == null, ㅤ࣭ࣤࣳ);
    }

    private void ㅤࣦࣵࣥ(boolean var1) {
        if (!this.isRemote() && this.fluidSubstitution != var1) {
            this.fluidSubstitution = var1;
            this.ㅤ࣭ࣵࣥ = null;
        }
    }

    private void ㅤࣦࣨࣻ(int var1) {
        var1 = Mth.clamp(var1, 1, 4096);
        if (!this.isRemote() && var1 != this.craftAmount) {
            this.craftAmount = var1;
        }
    }

    private void ㅤ࣯ࣴ࣪(int var1) {
        if (!this.isRemote() && var1 >= 0 && var1 < ㅤࣲࣹ࣬.length && var1 != this.chainSource) {
            this.chainSource = var1;
        }
    }

    private void ㅤࣱࣳࣥ(int var1) {
        var1 = Mth.clamp(var1, 1, 16);
        if (!this.isRemote() && var1 != this.range) {
            this.range = var1;
            this.ㅤࣲ࣭࣫ = 20;
            this.ㅤࣹࣦ࣪();
        }
    }

    public void attachSideTabs(TabsWidget var1) {
        super.attachSideTabs(var1);
        var1.attachSubTab(new CraftingStationMachine.ㅤࣩࣶࣤ());
        var1.attachSubTab(new CraftingStationMachine.ㅤࣩࣸࣻ());
        var1.attachSubTab(
            new CraftingStationMachine.ㅤ࣮ࣤ࣪("history", ㅤ࣮ࣽࣨ, new ItemStackTexture(new Item[]{Items.CLOCK}), () -> this.ㅤࣧࣼࣤ, () -> this.history, () -> {
                this.history.ㅤ࣮࣭ࣺ();
                this.ㅤ࣬ࣾࣨ();
            })
        );
        var1.attachSubTab(
            new CraftingStationMachine.ㅤ࣮ࣤ࣪(
                "favorites", ㅤࣹ࣪ࣵ, new ItemStackTexture(new Item[]{Items.NETHER_STAR}), () -> this.ㅤࣰࣹࣳ, () -> this.favorites, () -> {
                    this.favorites.ㅤ࣮࣭ࣺ();
                    this.ㅤࣲ࣮ࣤ();
                }
            )
        );
    }

    public boolean hasPlayerInventory() {
        return true;
    }

    void ㅤࣦࣵࣥ(Supplier<ㅤࣽࣧࣳ> var1, int var2) {
        ㅤࣽࣧࣳ var3 = (ㅤࣽࣧࣳ)var1.get();
        if (var2 < var3.ㅤࣦࣵࣥ()) {
            this.ㅤࣥࣼࣷ(var3.ㅤࣦࣵࣥ(var2));
        }
    }

    void ㅤࣺ࣬ࣾ(Supplier<ㅤࣽࣧࣳ> var1, int var2) {
        if (!this.isRemote()) {
            ㅤࣽࣧࣳ var3;
            ㅤࣩࣷ࣫ var4;
            if ((var4 = (var3 = (ㅤࣽࣧࣳ)var1.get()).ㅤࣺ࣬ࣾ(var2)) != null) {
                var4.ㅤࣲࣦࣻ();
                this.ㅤࣰࣦࣸ.remove(var4);
                if (var3 == this.history) {
                    this.ㅤ࣬ࣾࣨ();
                } else {
                    this.ㅤࣲ࣮ࣤ();
                }
            }
        }
    }

    private void ㅤࣥࣼࣷ(ㅤࣩࣷ࣫ var1) {
        AEItemKey[] var2;
        if ((var2 = var1.ㅤࣲ࣯ࣣ()) != null) {
            this.grid.ㅤࣦࣵࣥ(var2);
        } else {
            this.grid.ㅤࣦࣵࣥ();
            ㅤࣨ࣫ࣼ[] var7 = var1.ㅤࣦࣨࣻ();
            int[] var6 = var1.ㅤ࣯ࣴ࣪();

            for (int var3 = 0; var3 < var7.length && var3 < 9; var3++) {
                AEKey var4 = var7[var3].ㅤࣹࣳࣷ();
                int var5 = var3 < var6.length ? var6[var3] : var3;
                if (var4 instanceof AEItemKey var8 && var5 >= 0 && var5 < 9) {
                    this.grid.ㅤࣦࣵࣥ(var5, var8);
                }
            }
        }

        this.ㅤ࣭ࣺࣧ = true;
        this.ㅤ࣭ࣵࣥ = null;
    }

    public int ㅤ࣮࣭ࣺ() {
        return this.ㅤࣲࣵࣴ.size();
    }

    @Generated
    public NotifiableInventory<AEItemKey> ㅤࣦࣨࣻ() {
        return this.buffer;
    }

    @Generated
    public KeyCounter ㅤ࣯ࣴ࣪() {
        return this.clientContents;
    }

    @Generated
    public int ㅤࣱࣳࣥ() {
        return this.range;
    }

    @Generated
    public int ㅤࣥࣼࣷ() {
        return this.craftAmount;
    }

    @Generated
    public int ㅤࣹࣳࣷ() {
        return this.chainSource;
    }

    @Generated
    public boolean ㅤࣲ࣯ࣣ() {
        return this.fluidSubstitution;
    }

    final class ㅤ࣮ࣤ࣪ implements IFancyUIProvider {
        private final String ㅤࣺ࣬ࣾ;
        private final Component ㅤ࣮࣭ࣺ;
        private final IGuiTexture ㅤࣦࣨࣻ;
        private final Supplier<List<GenericStack>> ㅤ࣯ࣴ࣪;
        private final Supplier<ㅤࣽࣧࣳ> ㅤࣱࣳࣥ;
        private final Runnable ㅤࣥࣼࣷ;

        ㅤ࣮ࣤ࣪(String var2, Component var3, IGuiTexture var4, Supplier<List<GenericStack>> var5, Supplier<ㅤࣽࣧࣳ> var6, Runnable var7) {
            this.ㅤࣺ࣬ࣾ = var2;
            this.ㅤ࣮࣭ࣺ = var3;
            this.ㅤࣦࣨࣻ = var4;
            this.ㅤ࣯ࣴ࣪ = var5;
            this.ㅤࣱࣳࣥ = var6;
            this.ㅤࣥࣼࣷ = var7;
        }

        public Widget createMainPage(FancyMachineUIWidget var1) {
            if (var1 instanceof MachineWindow) {
                MachineWindow var4;
                (var4 = (MachineWindow)var1).setInventoryGutter(10);
            }

            UIElement var5;
            SyncValue var2 = (var5 = Form.page())
                .addSyncValue(
                    SyncValue.of(this.ㅤ࣯ࣴ࣪, ByteBufCodecs.list(ByteBufCodecs.optional(GTOCodecs.GENERIC_STACK_STREAM_CODEC)), Collections.emptyList())
                );
            var5.addChild(TextLine.constant(-1, this.ㅤ࣮࣭ࣺ));
            ScrollerView var3;
            (var3 = new ScrollerView("crafting_station." + this.ㅤࣺ࣬ࣾ, 172, 99).setAdaptiveHeight(99).setVerticalScrollDisplay(ScrollDisplay.ALWAYS))
                .addScrollViewChild(this.ㅤࣦࣵࣥ(var2));
            var5.addChild(var3);
            var5.addChild(Button.text(-1, CraftingStationMachine.ㅤ࣫ࣼࣴ).setOnServerClick(this.ㅤࣥࣼࣷ));
            return var5;
        }

        private Widget ㅤࣦࣵࣥ(SyncValue<List<GenericStack>> var1) {
            byte var2 = 8;
            UIElement var3 = UIElement.column(162).layout(var0 -> var0.gapAll(2.0F));

            for (int var4 = 0; var4 < var2; var4++) {
                UIElement var5 = UIElement.row(18);

                for (int var6 = 0; var6 < 9; var6++) {
                    int var7 = var4 * 9 + var6;
                    var5.addChild(this.ㅤࣦࣵࣥ(var1, var7));
                }

                var3.addChild(var5);
            }

            return var3;
        }

        private Widget ㅤࣦࣵࣥ(SyncValue<List<GenericStack>> var1, int var2) {
            ItemCell var3;
            (var3 = ItemCell.of(() -> {
                List var2x = (List)var1.getValue();
                if (var2 >= var2x.size()) {
                    return ItemStack.EMPTY;
                } else {
                    GenericStack var3x;
                    AEKey var4;
                    if ((var3x = (GenericStack)var2x.get(var2)) != null && (var4 = var3x.what()) instanceof AEItemKey) {
                        AEItemKey var5 = (AEItemKey)var4;
                        return var5.wrapForDisplayOrFilter();
                    } else {
                        return ItemStack.EMPTY;
                    }
                }
            })).setOnServerClick((var2x, var3x) -> {
                if (var3x.button == 1) {
                    CraftingStationMachine.this.ㅤࣺ࣬ࣾ(this.ㅤࣱࣳࣥ, var2);
                } else {
                    CraftingStationMachine.this.ㅤࣦࣵࣥ(this.ㅤࣱࣳࣥ, var2);
                }
            });
            var3.tooltips(new Component[]{CraftingStationMachine.ㅤࣶࣹࣳ});
            return var3;
        }

        public IGuiTexture getTabIcon() {
            return this.ㅤࣦࣨࣻ;
        }

        public Component getTitle() {
            return this.ㅤ࣮࣭ࣺ;
        }
    }

    final class ㅤࣩࣶࣤ implements IFancyUIProvider {
        public Widget createMainPage(FancyMachineUIWidget var1) {
            if (var1 instanceof MachineWindow) {
                MachineWindow var4;
                (var4 = (MachineWindow)var1).setInventoryGutter(10);
            }

            UIElement var5;
            SyncValue var2 = (var5 = Form.page()).addSyncValue(SyncValue.ofInt(CraftingStationMachine.this::ㅤ࣮࣭ࣺ, 0));
            var5.addChild(TextLine.constant(-1, CraftingStationMachine.ㅤࣱࣾࣧ));
            byte var3 = 86;
            ScrollerView var6;
            (var6 = new ScrollerView("crafting_station.materials", 172, var3).setAdaptiveHeight(var3).setVerticalScrollDisplay(ScrollDisplay.ALWAYS))
                .addScrollViewChild(new AEStackGrid(CraftingStationMachine.this.ㅤࣰࣱࣽ, false, 4));
            var5.addChild(var6);
            StatusPanel var7;
            (var7 = new StatusPanel()).addLine(CraftingStationMachine.ㅤࣲ࣯ࣣ, () -> Component.literal(String.valueOf(var2.getValue())));
            var5.addChild(var7);
            return var5;
        }

        public IGuiTexture getTabIcon() {
            return new ItemStackTexture(new Item[]{Items.CHEST});
        }

        public Component getTitle() {
            return CraftingStationMachine.ㅤࣱࣾࣧ;
        }
    }

    static final class ㅤ࣯ࣩࣥ extends AbstractContainerMenu {
        static final CraftingStationMachine.ㅤ࣯ࣩࣥ ㅤࣦࣵࣥ = new CraftingStationMachine.ㅤ࣯ࣩࣥ();

        private ㅤ࣯ࣩࣥ() {
            super(null, -1);
        }

        public ItemStack quickMoveStack(Player var1, int var2) {
            return ItemStack.EMPTY;
        }

        public boolean stillValid(Player var1) {
            return true;
        }
    }

    final class ㅤࣩࣸࣻ implements IFancyUIProvider {
        public Widget createMainPage(FancyMachineUIWidget var1) {
            UIElement var2;
            (var2 = Form.page()).addChild(TextLine.constant(-1, CraftingStationMachine.ㅤࣳࣥࣸ));
            var2.addChild(CraftingStationMachine.this.ㅤࣲࣦࣵ());
            return var2;
        }

        public IGuiTexture getTabIcon() {
            return new ItemStackTexture(new Item[]{Items.BARREL});
        }

        public Component getTitle() {
            return CraftingStationMachine.ㅤࣳࣥࣸ;
        }
    }
}
