package com.gtolib;

import appeng.api.config.Actionable;
import appeng.api.crafting.IPatternDetails;
import appeng.api.crafting.PatternDetailsHelper;
import appeng.api.inventories.InternalInventory;
import appeng.api.stacks.AEItemKey;
import appeng.api.stacks.AEKey;
import appeng.api.stacks.GenericStack;
import appeng.client.gui.Icon;
import appeng.client.gui.me.common.Repo;
import appeng.core.definitions.AEItems;
import appeng.crafting.pattern.AECraftingPattern;
import appeng.helpers.IMenuCraftingPacket;
import appeng.helpers.InventoryAction;
import appeng.menu.SlotSemantics;
import appeng.menu.me.common.MEStorageMenu;
import appeng.menu.slot.FakeSlot;
import appeng.menu.slot.PatternTermSlot;
import appeng.menu.slot.RestrictedInputSlot;
import appeng.menu.slot.RestrictedInputSlot.PlacableItemType;
import appeng.util.ConfigInventory;
import appeng.util.ConfigMenuInventory;
import com.google.common.base.Preconditions;
import com.gregtechceu.gtceu.api.data.chemical.material.Material;
import com.gtocore.config.GTOConfig;
import com.gtolib.api.ae2.me2in1.Me2in1Menu;
import com.gtolib.api.ae2.pattern.PatternUtils;
import com.gtolib.api.recipe.RecipeBuilder;
import com.gtolib.utils.AEChemicalHelper;
import com.gtolib.utils.ClientUtil;
import com.gtolib.utils.RLUtils;
import com.mojang.datafixers.util.Pair;
import it.unimi.dsi.fastutil.ints.IntArraySet;
import it.unimi.dsi.fastutil.ints.IntIterator;
import it.unimi.dsi.fastutil.ints.IntOpenHashSet;
import it.unimi.dsi.fastutil.ints.IntSet;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Predicate;
import java.util.stream.Stream;
import lombok.Generated;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.inventory.TransientCraftingContainer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.CraftingRecipe;
import net.minecraft.world.item.crafting.RecipeManager;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.item.crafting.SmithingRecipe;
import net.minecraft.world.item.crafting.StonecutterRecipe;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Unique;

public class ㅤࣵࣤ࣪ extends MEStorageMenu implements IMenuCraftingPacket {
    private static final int ㅤࣥࣼࣷ = 3;
    private static final int ㅤࣹࣳࣷ = 3;
    private static final int ㅤࣲ࣯ࣣ = 9;
    private static final Component ㅤࣲࣦࣻ = Component.translatable("gtocore.pattern.recipeInfoButton.title.enabled");
    private static final Component ㅤ࣭ࣤࣳ = Component.translatable("gtocore.pattern.recipeInfoButton.title.disabled");
    private static final Component ㅤࣰࣥࣳ = Component.translatable("gtocore.pattern.recipeInfoButton.clickToEnable");
    private static final Component ㅤ࣭ࣩࣶ = Component.translatable("gtocore.pattern.recipeInfoButton.clickToDisable");
    private static final Component ㅤࣹࣦ࣪ = Component.translatable("gtocore.pattern.recipeInfoButton.clickToClear");
    private static final String ㅤࣲࣶࣥ = "setMode";
    private static final String ㅤࣩࣴࣻ = "encode";
    private static final String ㅤ࣮ࣽࣨ = "encodingToProvider";
    private static final String ㅤࣹ࣪ࣵ = "quickMoveToProvider";
    private static final String ㅤ࣫ࣼࣴ = "clear";
    private static final String ㅤࣱࣾࣧ = "modifyPatter";
    private static final String ㅤࣰࣶࣷ = "clearFilter";
    private static final String ㅤࣩ࣭ࣨ = "clearPattern";
    private static final String ㅤ࣬ࣾࣨ = "setSubstitution";
    private static final String ㅤࣲ࣮ࣤ = "setFluidSubstitution";
    private static final String ㅤࣶࣵࣤ = "setAutoRenaming";
    private static final String ㅤࣲࣦࣵ = "setAutoSearchProviders";
    private static final String ㅤࣶࣾࣷ = "setStonecuttingRecipeId";
    private static final String ㅤ࣬ࣻࣤ = "cycleProcessingOutput";
    private static final String ㅤࣶࣻࣧ = "cycleProcessingInput";
    private static final String ㅤࣳࣥࣸ = "quickRemovePattern";
    public static final String ㅤࣦࣵࣥ = "clearUsedVisibleSlot";
    public static final String ㅤࣺ࣬ࣾ = "clearSecOutput";
    public static final String ㅤ࣮࣭ࣺ = "addRecipe";
    public static final String ㅤࣦࣨࣻ = "addUUID";
    public static final String ㅤ࣯ࣴ࣪ = "clickRecipeInfo";
    private final ㅤࣰࣱࣵ ㅤࣺ࣪ࣼ;
    private final Me2in1Menu ㅤࣶࣹࣳ;
    private final FakeSlot[] ㅤ࣯࣫ࣼ = new FakeSlot[9];
    private final PatternTermSlot ㅤࣣࣻ࣬;
    private final FakeSlot[] ㅤࣩࣨࣴ = new FakeSlot[81];
    private final FakeSlot[] ㅤ࣮࣮ࣷ = new FakeSlot[27];
    private final FakeSlot ㅤࣲࣹ࣬;
    private final FakeSlot ㅤࣾࣼࣼ;
    private final FakeSlot ㅤ࣮ࣩࣳ;
    private final FakeSlot ㅤࣥࣨࣻ;
    private final FakeSlot[] ㅤ࣯ࣸࣨ;
    private final FakeSlot ㅤࣼࣨࣽ;
    private final RestrictedInputSlot[] ㅤࣣࣸࣴ;
    private final ConfigInventory ㅤࣦࣻࣧ;
    private final ConfigInventory ㅤࣲ࣮࣭;
    private final ㅤࣰࣺࣸ ㅤࣧࣼࣤ;
    private final ConfigInventory ㅤࣰࣹࣳ;
    private CraftingRecipe ㅤࣲࣺ࣬;
    private ㅤࣦ࣮ࣾ ㅤࣰࣱࣽ;
    private final List<StonecutterRecipe> ㅤ࣪ࣴ࣪ = new ArrayList<>();
    private final IntSet ㅤࣲࣵࣴ = new IntOpenHashSet();
    private String ㅤࣰࣦࣸ;
    private UUID ㅤࣣࣾࣤ;
    public IntSet ㅤࣱࣳࣥ = new IntArraySet();

    public ㅤࣵࣤ࣪(Me2in1Menu var1, int var2, Inventory var3, ㅤ࣯ࣹࣻ var4, boolean var5) {
        super(var1.getType(), var2, var3, var4, var5);
        this.ㅤࣶࣹࣳ = var1;
        this.ㅤࣺ࣪ࣼ = var4.ㅤࣺ࣬ࣾ();
        this.ㅤࣦࣻࣧ = this.ㅤࣺ࣪ࣼ.ㅤ࣯ࣴ࣪();
        this.ㅤࣲ࣮࣭ = this.ㅤࣺ࣪ࣼ.ㅤࣱࣳࣥ();
        this.ㅤࣧࣼࣤ = this.ㅤࣺ࣪ࣼ.ㅤࣥࣼࣷ();
        ConfigMenuInventory var9 = this.ㅤࣦࣻࣧ.createMenuWrapper();
        ConfigMenuInventory var10 = this.ㅤࣲ࣮࣭.createMenuWrapper();
        ConfigMenuInventory var6 = this.ㅤࣧࣼࣤ.createMenuWrapper();

        for (int var7 = 0; var7 < 9; var7++) {
            FakeSlot var8;
            (var8 = new FakeSlot(var9, var7)).setHideAmount(true);
            var1.addSlot(this.ㅤ࣯࣫ࣼ[var7] = var8, SlotSemantics.CRAFTING_GRID);
        }

        var1.addSlot(
            this.ㅤࣣࣻ࣬ = new PatternTermSlot(var3.player, this.getActionSource(), this.powerSource, var4.getInventory(), var9, this),
            SlotSemantics.CRAFTING_RESULT
        );
        this.ㅤࣣࣻ࣬.setIcon(null);

        for (int var11 = 0; var11 < this.ㅤࣩࣨࣴ.length; var11++) {
            var1.addSlot(this.ㅤࣩࣨࣴ[var11] = new FakeSlot(var9, var11), SlotSemantics.PROCESSING_INPUTS);
        }

        for (int var12 = 0; var12 < this.ㅤ࣮࣮ࣷ.length; var12++) {
            var1.addSlot(this.ㅤ࣮࣮ࣷ[var12] = new FakeSlot(var10, var12), SlotSemantics.PROCESSING_OUTPUTS);
        }

        this.ㅤ࣮࣮ࣷ[0].setIcon(Icon.BACKGROUND_PRIMARY_OUTPUT);

        for (int var13 = 0; var13 < this.ㅤ࣮࣮ࣷ.length; var13++) {
            var1.addSlot(this.ㅤ࣮࣮ࣷ[var13] = new FakeSlot(var10, var13), SlotSemantics.PROCESSING_OUTPUTS);
        }

        this.ㅤ࣯ࣸࣨ = new FakeSlot[this.ㅤࣧࣼࣤ.size()];

        for (int var14 = 0; var14 < this.ㅤࣧࣼࣤ.size(); var14++) {
            var1.addSlot(this.ㅤ࣯ࣸࣨ[var14] = new FakeSlot(var6, var14), ㅤࣶ࣭ࣤ.ㅤࣦࣵࣥ);
            this.ㅤ࣯ࣸࣨ[var14]
                .setEmptyTooltip(
                    () -> List.of(
                        Component.translatable("gtocore.ae.appeng.me2in1.material_slot"),
                        Component.translatable("gtocore.ae.appeng.me2in1.material_slot.1").withStyle(ChatFormatting.GRAY),
                        Component.translatable("gtocore.ae.appeng.me2in1.material_slot.2").withStyle(ChatFormatting.GRAY)
                    )
                );
            this.ㅤ࣯ࣸࣨ[var14].setHideAmount(true);
        }

        InternalInventory var15 = this.ㅤࣺ࣪ࣼ.ㅤࣦࣨࣻ();
        this.ㅤࣣࣸࣴ = new RestrictedInputSlot[var15.size()];

        for (int var16 = 0; var16 < var15.size(); var16++) {
            var1.addSlot(this.ㅤࣣࣸࣴ[var16] = new RestrictedInputSlot(PlacableItemType.ENCODED_PATTERN, this.ㅤࣺ࣪ࣼ.ㅤࣦࣨࣻ(), var16), SlotSemantics.ENCODED_PATTERN);
            this.ㅤࣣࣸࣴ[var16].setStackLimit(1);
        }

        var1.addSlot(this.ㅤࣲࣹ࣬ = new FakeSlot(var9, 0), SlotSemantics.STONECUTTING_INPUT);
        this.ㅤࣲࣹ࣬.setHideAmount(true);
        var1.addSlot(this.ㅤࣾࣼࣼ = new FakeSlot(var9, 0), SlotSemantics.SMITHING_TABLE_TEMPLATE);
        this.ㅤࣾࣼࣼ.setHideAmount(true);
        var1.addSlot(this.ㅤ࣮ࣩࣳ = new FakeSlot(var9, 1), SlotSemantics.SMITHING_TABLE_BASE);
        this.ㅤ࣮ࣩࣳ.setHideAmount(true);
        var1.addSlot(this.ㅤࣥࣨࣻ = new FakeSlot(var9, 2), SlotSemantics.SMITHING_TABLE_ADDITION);
        this.ㅤࣥࣨࣻ.setHideAmount(true);
        this.ㅤࣰࣹࣳ = ConfigInventory.configTypes(1, null);
        var1.addSlot(this.ㅤࣼࣨࣽ = new FakeSlot(this.ㅤࣰࣹࣳ.createMenuWrapper(), 0), SlotSemantics.CONFIG);
        this.ㅤࣼࣨࣽ.setHideAmount(true);
        var1.ㅤࣦࣵࣥ("encode", Boolean.class, this::ㅤࣺ࣬ࣾ);
        var1.ㅤࣦࣵࣥ("encodingToProvider", ㅤ࣭࣬ࣨ.class, this::ㅤࣦࣵࣥ);
        var1.ㅤࣦࣵࣥ("quickMoveToProvider", ㅤࣵࣤ࣪.ㅤࣩࣸࣻ.class, this::ㅤࣦࣵࣥ);
        var1.ㅤࣦࣵࣥ("setStonecuttingRecipeId", ResourceLocation.class, this.ㅤࣺ࣪ࣼ::ㅤࣦࣵࣥ);
        var1.ㅤࣦࣵࣥ("clear", this::ㅤࣱࣳࣥ);
        var1.ㅤࣦࣵࣥ("clearFilter", this::ㅤࣥࣼࣷ);
        var1.ㅤࣦࣵࣥ("clearPattern", this::ㅤ࣯ࣴ࣪);
        var1.ㅤࣦࣵࣥ("setMode", ㅤࣦ࣮ࣾ.class, this.ㅤࣺ࣪ࣼ::ㅤࣦࣵࣥ);
        var1.ㅤࣦࣵࣥ("setSubstitution", Boolean.class, this.ㅤࣺ࣪ࣼ::ㅤࣦࣵࣥ);
        var1.ㅤࣦࣵࣥ("setFluidSubstitution", Boolean.class, this.ㅤࣺ࣪ࣼ::ㅤࣺ࣬ࣾ);
        var1.ㅤࣦࣵࣥ("setAutoRenaming", Boolean.class, this.ㅤࣺ࣪ࣼ::ㅤ࣮࣭ࣺ);
        var1.ㅤࣦࣵࣥ("setAutoSearchProviders", Boolean.class, this.ㅤࣺ࣪ࣼ::ㅤࣦࣵࣥ);
        var1.ㅤࣦࣵࣥ("cycleProcessingInput", this::ㅤࣲࣦࣻ);
        var1.ㅤࣦࣵࣥ("cycleProcessingOutput", this::ㅤࣹࣳࣷ);
        var1.ㅤࣦࣵࣥ("modifyPatter", Integer.class, this::ㅤࣦࣵࣥ);
        var1.ㅤࣦࣵࣥ("quickRemovePattern", Boolean.class, this::ㅤࣦࣵࣥ);
        var1.ㅤࣦࣵࣥ("clearUsedVisibleSlot", this.ㅤࣲࣵࣴ::clear);
        var1.ㅤࣦࣵࣥ("clearSecOutput", this::ㅤ࣮࣭ࣺ);
        var1.ㅤࣦࣵࣥ("addRecipe", String.class, this::ㅤࣦࣵࣥ);
        var1.ㅤࣦࣵࣥ("addUUID", UUID.class, this::ㅤࣦࣵࣥ);
        var1.ㅤࣦࣵࣥ("clickRecipeInfo", this::ㅤࣦࣵࣥ);
        this.ㅤࣰࣹࣳ();
    }

    public void ㅤࣦࣵࣥ(String var1) {
        if (this.isClientSide()) {
            this.ㅤࣶࣹࣳ.ㅤࣦࣵࣥ("addRecipe", var1);
        } else {
            this.ㅤࣰࣦࣸ = var1;
        }
    }

    public void ㅤࣦࣵࣥ(UUID var1) {
        if (this.isClientSide()) {
            this.ㅤࣶࣹࣳ.ㅤࣦࣵࣥ("addUUID", var1);
        } else {
            this.ㅤࣣࣾࣤ = var1;
        }
    }

    public void ㅤࣦࣵࣥ() {
        if (this.isClientSide()) {
            this.ㅤࣶࣹࣳ.ㅤࣺ࣬ࣾ("clickRecipeInfo");
        } else if (this.ㅤࣶࣹࣳ.ㅤࣱࣾࣧ() && this.ㅤࣰࣦࣸ != null && !this.ㅤࣰࣦࣸ.isEmpty()) {
            this.ㅤࣰࣦࣸ = null;
        } else {
            this.ㅤࣰࣦࣸ = null;
            this.ㅤࣶࣹࣳ.ㅤ࣯ࣴ࣪(!this.ㅤࣶࣹࣳ.ㅤࣱࣾࣧ());
        }
    }

    public Component ㅤࣺ࣬ࣾ() {
        MutableComponent var1;
        (var1 = Component.empty()).append(this.ㅤࣶࣹࣳ.ㅤࣱࣾࣧ() ? ㅤࣲࣦࣻ : ㅤ࣭ࣤࣳ);
        var1.append("\n");
        if (!this.ㅤࣶࣹࣳ.ㅤࣱࣾࣧ()) {
            return var1.append(ㅤࣰࣥࣳ);
        } else if (this.ㅤࣰࣦࣸ != null && !this.ㅤࣰࣦࣸ.isEmpty()) {
            MutableComponent var2;
            (var2 = Component.empty()).append(Component.translatable("gtocore.pattern.recipe")).append("\n");
            String var3 = RLUtils.parse(this.ㅤࣰࣦࣸ.split("/")[0]).toLanguageKey();
            var2.append(Component.translatable("gtocore.pattern.type", new Object[]{Component.translatable(var3)})).append("\n");
            return var1.append(var2.append(ㅤࣹࣦ࣪));
        } else {
            return var1.append(ㅤ࣭ࣩࣶ);
        }
    }

    @Unique
    public void ㅤ࣮࣭ࣺ() {
        if (this.isClientSide()) {
            this.ㅤࣶࣹࣳ.ㅤࣺ࣬ࣾ("clearSecOutput");
        } else {
            for (int var1 = 1; var1 <= 8; var1++) {
                this.ㅤࣲ࣮࣭.setStack(var1, null);
            }
        }
    }

    public void ㅤࣦࣵࣥ(boolean var1) {
        if (this.isClientSide()) {
            this.ㅤࣶࣹࣳ.ㅤࣦࣵࣥ("quickRemovePattern", Boolean.valueOf(var1));
        } else if (this.ㅤࣰࣹࣳ.getStack(0) != null && this.ㅤࣶࣹࣳ.getNetworkNode() != null) {
            int var2;
            List var4;
            if ((
                    var2 = (var4 = ㅤࣣࣹࣩ.ㅤࣦࣵࣥ(this.ㅤࣶࣹࣳ.getNetworkNode().getGrid(), this.getPlayerInventory().player.level(), this.ㅤࣰࣹࣳ.getStack(0).what(), var1))
                        .size()
                )
                != 0) {
                AtomicInteger var3 = new AtomicInteger(0);
                this.ㅤࣦࣵࣥ(var2, var0 -> var0.isEmpty() || AEItems.BLANK_PATTERN.isSameAs(var0))
                    .forEach(
                        var3x -> {
                            ㅤࣣࣹࣩ.ㅤ࣯ࣩࣥ var4x;
                            ItemStack var5 = (var4x = (ㅤࣣࣹࣩ.ㅤ࣯ࣩࣥ)var4.get(var3.getAndIncrement()))
                                .container()
                                .getTerminalPatternInventory()
                                .getStackInSlot(var4x.slot());
                            this.ㅤࣣࣸࣴ[var3x].set(var5);
                            var4x.container().getTerminalPatternInventory().setItemDirect(var4x.slot(), ItemStack.EMPTY);
                        }
                    );
                this.ㅤࣶࣹࣳ.ㅤࣱࣳࣥ();
            }
        }
    }

    public void ㅤࣦࣵࣥ(ㅤࣵࣤ࣪.ㅤࣩࣸࣻ var1) {
        if (this.isClientSide()) {
            this.ㅤࣶࣹࣳ.ㅤࣦࣵࣥ("quickMoveToProvider", var1);
        } else {
            int var2;
            if ((var2 = var1.ㅤࣺ࣬ࣾ()) >= 0 && var2 < this.ㅤࣶࣹࣳ.slots.size()) {
                ItemStack var3;
                if (PatternDetailsHelper.isEncodedPattern(var3 = this.ㅤࣶࣹࣳ.getSlot(var2).getItem())) {
                    List var4;
                    ㅤ࣭࣬ࣨ var7;
                    if ((var4 = (var7 = var1.ㅤࣦࣵࣥ()).ㅤࣦࣵࣥ()).isEmpty()) {
                        return;
                    }

                    List var8 = var7.ㅤࣺ࣬ࣾ();
                    Preconditions.checkArgument(var4.size() == var8.size());

                    for (int var5 = 0; var5 < var4.size(); var5++) {
                        if (this.ㅤࣲࣵࣴ.add((Integer)var4.get(var5))) {
                            ItemStack var6 = this.getCarried();
                            this.setCarried(var3);
                            this.ㅤࣶࣹࣳ.ㅤࣦࣵࣥ((ServerPlayer)this.getPlayer(), InventoryAction.PICKUP_OR_SET_DOWN, (Integer)var4.get(var5), (Long)var8.get(var5));
                            this.setCarried(var6);
                            this.ㅤࣶࣹࣳ.getSlot(var2).set(ItemStack.EMPTY);
                            return;
                        }
                    }
                }
            } else {
                if (GTOConfig.INSTANCE.devMode.aeLog) {
                    GTOCore.LOGGER.warn("Invalid slot ID: {} while trying to quick move to pattern accessor", var2);
                }
            }
        }
    }

    private IntSet ㅤࣦࣵࣥ(int var1, Predicate<ItemStack> var2) {
        IntArraySet var3 = new IntArraySet();

        for (int var4 = 0; var4 < this.ㅤࣣࣸࣴ.length; var4++) {
            if (var2.test(this.ㅤࣣࣸࣴ[var4].getItem())) {
                var3.add(var4);
                if (var3.size() >= var1) {
                    break;
                }
            }
        }

        return var3;
    }

    public void ㅤࣺ࣬ࣾ(boolean var1) {
        if (this.isClientSide()) {
            this.ㅤࣦࣵࣥ(ClientUtil.getUUID());
            this.ㅤࣶࣹࣳ.ㅤࣦࣵࣥ("encode", Boolean.valueOf(var1));
        } else {
            this.ㅤࣺ࣪ࣼ.ㅤࣦࣨࣻ(true);
            ItemStack[] var2 = this.ㅤࣾࣼࣼ();
            if (var1) {
                this.ㅤࣦࣵࣥ(var2);
            } else {
                this.ㅤࣺ࣬ࣾ(var2);
            }

            this.ㅤࣺ࣪ࣼ.ㅤࣦࣨࣻ(false);
        }
    }

    public void ㅤࣦࣵࣥ(ㅤ࣭࣬ࣨ var1) {
        if (this.isClientSide()) {
            this.ㅤࣦࣵࣥ(ClientUtil.getUUID());
            this.ㅤࣶࣹࣳ.ㅤࣦࣵࣥ("encodingToProvider", var1);
        } else {
            this.ㅤࣺ࣪ࣼ.ㅤࣦࣨࣻ(true);
            ItemStack[] var2 = this.ㅤࣾࣼࣼ();
            List var3 = var1.ㅤࣦࣵࣥ();
            List var7 = var1.ㅤࣺ࣬ࣾ();
            Preconditions.checkArgument(var3.size() == var7.size());
            ItemStack var4 = this.getCarried();
            int var5;
            if (var2.length > var3.size()) {
                this.ㅤࣺ࣬ࣾ(Arrays.copyOfRange(var2, var3.size(), var2.length));
                var5 = var3.size();
            } else {
                var5 = var2.length;
            }

            for (int var6 = 0; var6 < var5; var6++) {
                if (!this.ㅤࣲࣹ࣬()) {
                    this.setCarried(var4);
                    return;
                }

                this.setCarried(var2[var6]);
                this.ㅤࣶࣹࣳ.ㅤࣦࣵࣥ((ServerPlayer)this.getPlayer(), InventoryAction.PICKUP_OR_SET_DOWN, (Integer)var3.get(var6), (Long)var7.get(var6));
            }

            this.setCarried(var4);
            this.ㅤࣺ࣪ࣼ.ㅤࣦࣨࣻ(false);
        }
    }

    public void ㅤࣦࣨࣻ() {
        ㅤ࣭࣬ࣨ var1 = this.ㅤࣶࣹࣳ.ㅤ࣯ࣴ࣪();
        this.ㅤࣦࣵࣥ(var1);
    }

    private void ㅤࣦࣵࣥ(ItemStack... var1) {
        for (ItemStack var4 : var1) {
            if (this.ㅤࣲࣹ࣬() && !this.getPlayerInventory().add(var4)) {
                this.getPlayer().drop(var4, false);
            }
        }
    }

    private void ㅤࣺ࣬ࣾ(ItemStack... var1) {
        IntIterator var2 = this.ㅤࣦࣵࣥ(var1.length, var0 -> var0.isEmpty() || AEItems.BLANK_PATTERN.isSameAs(var0)).iterator();
        int var3 = var1.length;

        for (int var4 = 0; var4 < var3; var4++) {
            ItemStack var5;
            if ((var5 = var1[var4]) != null) {
                int var6 = var2.hasNext() ? var2.nextInt() : 0;
                if (this.ㅤࣣࣸࣴ[var6].getItem().isEmpty() && !this.ㅤࣲࣹ࣬()) {
                    return;
                }

                this.ㅤࣣࣸࣴ[var6].set(var5);
            }
        }
    }

    private boolean ㅤࣲࣹ࣬() {
        return this.storage != null
            && this.storage.extract(AEItemKey.of(AEItems.BLANK_PATTERN.asItem()), 1L, Actionable.MODULATE, this.getActionSource()) == 1L;
    }

    @Nullable
    private ItemStack[] ㅤࣾࣼࣼ() {
        ArrayList var1 = new ArrayList();

        ItemStack var10000 = switch (this.ㅤࣶࣹࣳ.ㅤࣲࣦࣻ) {
            case CRAFTING -> this.ㅤ࣮ࣩࣳ();
            case PROCESSING -> this.ㅤࣥࣨࣻ();
            case SMITHING_TABLE -> this.ㅤ࣯ࣸࣨ();
            case STONECUTTING -> this.ㅤࣼࣨࣽ();
            case BATCH -> null;
        };
        ItemStack var2 = var10000;
        if (var10000 != null) {
            var1.add(var2);
        }

        ItemStack[] var4;
        if ((var4 = this.ㅤࣶࣹࣳ.ㅤࣲࣦࣻ == ㅤࣦ࣮ࣾ.BATCH ? this.ㅤࣣࣸࣴ() : null) != null && var4.length > 0) {
            var1.addAll(Arrays.asList(var4));
        }

        if (!this.ㅤࣶࣹࣳ.ㅤࣲࣦࣻ.certernRecipe && this.ㅤࣶࣹࣳ.ㅤࣹ࣪ࣵ()) {
            for (int var5 = 0; var5 < this.ㅤࣦࣻࣧ.size(); var5++) {
                ItemStack var3;
                if ((var3 = this.ㅤࣦࣻࣧ.getStack(var5) == null ? null : PatternUtils.ㅤࣦࣵࣥ(this.ㅤࣦࣻࣧ.getStack(var5))) != null) {
                    var1.add(var3);
                }
            }

            for (int var6 = 0; var6 < this.ㅤࣲ࣮࣭.size(); var6++) {
                ItemStack var7;
                if ((var7 = this.ㅤࣲ࣮࣭.getStack(var6) == null ? null : PatternUtils.ㅤࣦࣵࣥ(this.ㅤࣲ࣮࣭.getStack(var6))) != null) {
                    var1.add(var7);
                }
            }
        }

        return var1.isEmpty() ? null : var1.toArray(new ItemStack[0]);
    }

    @Nullable
    private ItemStack ㅤ࣮ࣩࣳ() {
        ItemStack[] var1 = new ItemStack[9];
        boolean var2 = false;

        for (int var3 = 0; var3 < var1.length; var3++) {
            var1[var3] = this.ㅤࣦࣵࣥ(var3);
            if (var1[var3] == null) {
                return null;
            }

            if (!var1[var3].isEmpty()) {
                var2 = true;
            }
        }

        if (!var2) {
            return null;
        }

        ItemStack var4;
        return !(var4 = this.ㅤࣲ࣮࣭()).isEmpty() && this.ㅤࣲࣺ࣬ != null
            ? PatternDetailsHelper.encodeCraftingPattern(this.ㅤࣲࣺ࣬, var1, var4, this.ㅤࣶࣹࣳ.ㅤࣲࣶࣥ(), this.ㅤࣶࣹࣳ.ㅤࣩࣴࣻ())
            : null;
    }

    @Nullable
    private ItemStack ㅤࣥࣨࣻ() {
        GenericStack[] var1 = new GenericStack[this.ㅤࣦࣻࣧ.size()];
        boolean var2 = false;

        for (int var3 = 0; var3 < this.ㅤࣦࣻࣧ.size(); var3++) {
            var1[var3] = this.ㅤࣦࣻࣧ.getStack(var3);
            if (var1[var3] != null) {
                var2 = true;
            }
        }

        if (!var2) {
            return null;
        }

        GenericStack[] var6 = new GenericStack[this.ㅤࣲ࣮࣭.size()];

        for (int var4 = 0; var4 < this.ㅤࣲ࣮࣭.size(); var4++) {
            var6[var4] = this.ㅤࣲ࣮࣭.getStack(var4);
        }

        if (var6[0] == null) {
            return null;
        }

        ItemStack var5 = PatternDetailsHelper.encodeProcessingPattern(var1, var6);
        if (this.ㅤࣶࣹࣳ.ㅤࣱࣾࣧ() && this.ㅤࣰࣦࣸ != null && !this.ㅤࣰࣦࣸ.isEmpty()) {
            var5.getOrCreateTag().putString("recipe", this.ㅤࣰࣦࣸ);
        }

        if (this.ㅤࣣࣾࣤ != null) {
            var5.getOrCreateTag().putUUID("uuid", this.ㅤࣣࣾࣤ);
        }

        return var5;
    }

    @Nullable
    private ItemStack ㅤ࣯ࣸࣨ() {
        AEKey var4;
        if ((var4 = this.ㅤࣦࣻࣧ.getKey(0)) instanceof AEItemKey) {
            AEItemKey var1 = (AEItemKey)var4;
            if ((var4 = this.ㅤࣦࣻࣧ.getKey(1)) instanceof AEItemKey) {
                AEItemKey var2 = (AEItemKey)var4;
                if ((var4 = this.ㅤࣦࣻࣧ.getKey(2)) instanceof AEItemKey) {
                    AEItemKey var3 = (AEItemKey)var4;
                    SimpleContainer var9;
                    (var9 = new SimpleContainer(3)).setItem(0, var1.toStack());
                    var9.setItem(1, var2.toStack());
                    var9.setItem(2, var3.toStack());
                    Level var5;
                    SmithingRecipe var6;
                    if ((var6 = (SmithingRecipe)(var5 = this.getPlayer().level()).getRecipeManager().getRecipeFor(RecipeType.SMITHING, var9, var5).orElse(null))
                        == null) {
                        return null;
                    }

                    AEItemKey var10;
                    if ((var10 = AEItemKey.of(var6.assemble(var9, var5.registryAccess()))) != null) {
                        return PatternDetailsHelper.encodeSmithingTablePattern(var6, var1, var2, var3, var10, this.ㅤࣺ࣪ࣼ.ㅤࣦࣵࣥ());
                    }

                    throw new IllegalStateException("Smithing recipe returned null output: " + var6.getId());
                }
            }
        }

        return null;
    }

    @Nullable
    private ItemStack ㅤࣼࣨࣽ() {
        if (this.ㅤࣶࣹࣳ.ㅤ࣭ࣩࣶ == null) {
            return null;
        }

        AEKey var2;
        if ((var2 = this.ㅤࣦࣻࣧ.getKey(0)) instanceof AEItemKey) {
            AEItemKey var1 = (AEItemKey)var2;
            SimpleContainer var4;
            (var4 = new SimpleContainer(1)).setItem(0, var1.toStack());
            Level var3;
            StonecutterRecipe var5;
            if ((
                    var5 = (var3 = this.getPlayer().level())
                        .getRecipeManager()
                        .getRecipeFor(RecipeType.STONECUTTING, var4, var3, this.ㅤࣶࣹࣳ.ㅤ࣭ࣩࣶ)
                        .<StonecutterRecipe>map(Pair::getSecond)
                        .orElse(null)
                )
                == null) {
                return null;
            } else {
                AEItemKey var6;
                if ((var6 = AEItemKey.of(var5.getResultItem(var3.registryAccess()))) != null) {
                    return PatternDetailsHelper.encodeStonecuttingPattern(var5, var1, var6, this.ㅤࣺ࣪ࣼ.ㅤࣦࣵࣥ());
                } else {
                    throw new IllegalStateException("Stonecutting recipe returned null output: " + var5.getId());
                }
            }
        } else {
            return null;
        }
    }

    private ItemStack[] ㅤࣣࣸࣴ() {
        if (!this.ㅤࣦࣻࣧ()) {
            return new ItemStack[0];
        }

        Set var1;
        if ((var1 = this.ㅤࣧࣼࣤ.ㅤࣦࣵࣥ()).isEmpty()) {
            return new ItemStack[]{this.ㅤࣥࣨࣻ()};
        }

        ArrayList var2 = new ArrayList();
        GenericStack[] var3 = new GenericStack[this.ㅤࣦࣻࣧ.size()];
        GenericStack[] var4 = new GenericStack[this.ㅤࣲ࣮࣭.size()];

        for (Material var5 : var1) {
            Material var6 = null;

            for (int var7 = 0; var7 < this.ㅤࣦࣻࣧ.size(); var7++) {
                var3[var7] = this.ㅤࣦࣻࣧ.getStack(var7) == null
                    ? null
                    : new GenericStack(AEChemicalHelper.ㅤࣦࣵࣥ(var5, this.ㅤࣦࣻࣧ.getKey(var7)), this.ㅤࣦࣻࣧ.getStack(var7).amount());
                if (var6 == null && var3[var7] != null) {
                    var6 = AEChemicalHelper.getMaterial(var3[var7].what());
                }
            }

            for (int var10 = 0; var10 < this.ㅤࣲ࣮࣭.size(); var10++) {
                var4[var10] = this.ㅤࣲ࣮࣭.getStack(var10) == null
                    ? null
                    : new GenericStack(AEChemicalHelper.ㅤࣦࣵࣥ(var5, this.ㅤࣲ࣮࣭.getKey(var10)), this.ㅤࣲ࣮࣭.getStack(var10).amount());
                if (var6 == null && var4[var10] != null) {
                    var6 = AEChemicalHelper.getMaterial(var4[var10].what());
                }
            }

            ItemStack var11 = PatternDetailsHelper.encodeProcessingPattern(var3, var4);
            String var9;
            if (this.ㅤࣶࣹࣳ.ㅤࣱࣾࣧ()
                && this.ㅤࣰࣦࣸ != null
                && !this.ㅤࣰࣦࣸ.isEmpty()
                && var6 != null
                && this.ㅤࣰࣦࣸ.contains(var6.getName())
                && RecipeBuilder.get(RLUtils.parse(var9 = this.ㅤࣰࣦࣸ.replaceAll(var6.getName(), var5.getName()))) != null) {
                var11.getOrCreateTag().putString("recipe", var9);
            }

            if (this.ㅤࣣࣾࣤ != null) {
                var11.getOrCreateTag().putUUID("uuid", this.ㅤࣣࣾࣤ);
            }

            var2.add(var11);
        }

        return var2.toArray(new ItemStack[0]);
    }

    private boolean ㅤࣦࣻࣧ() {
        boolean var1 = false;

        for (int var2 = 0; var2 < this.ㅤࣦࣻࣧ.size(); var2++) {
            if (this.ㅤࣦࣻࣧ.getStack(var2) != null) {
                var1 = true;
            }
        }

        return !var1 ? false : this.ㅤࣲ࣮࣭.getStack(0) != null;
    }

    public void ㅤ࣯ࣴ࣪() {
        if (this.isClientSide()) {
            this.ㅤࣶࣹࣳ.ㅤࣺ࣬ࣾ("clearPattern");
        } else {
            int var1 = 0;
            RestrictedInputSlot[] var2 = this.ㅤࣣࣸࣴ;
            int var3 = this.ㅤࣣࣸࣴ.length;

            for (int var4 = 0; var4 < var3; var4++) {
                RestrictedInputSlot var5;
                if (PatternDetailsHelper.isEncodedPattern((var5 = var2[var4]).getItem())) {
                    var1++;
                    var5.set(ItemStack.EMPTY);
                }
            }

            if (var1 != 0) {
                ItemStack var7 = AEItems.BLANK_PATTERN.stack(var1);
                if (this.storage != null) {
                    var7.shrink((int)this.storage.insert(AEItemKey.of(var7), var7.getCount(), Actionable.MODULATE, this.getActionSource()));
                }

                if (var7.getCount() > 0 && !this.getPlayerInventory().add(var7)) {
                    this.getPlayerInventory().player.drop(var7, false);
                }
            }
        }
    }

    public void ㅤࣱࣳࣥ() {
        if (this.isClientSide()) {
            this.ㅤࣶࣹࣳ.ㅤࣺ࣬ࣾ("clear");
        } else {
            this.ㅤࣦࣻࣧ.clear();
            this.ㅤࣲ࣮࣭.clear();
            this.broadcastChanges();
            this.ㅤࣲ࣮࣭();
        }
    }

    public void ㅤࣥࣼࣷ() {
        if (this.isClientSide()) {
            this.ㅤࣶࣹࣳ.ㅤࣺ࣬ࣾ("clearFilter");
        } else {
            this.ㅤࣧࣼࣤ.clear();
            this.broadcastChanges();
            this.ㅤࣲ࣮࣭();
        }
    }

    private ItemStack ㅤࣲ࣮࣭() {
        Level var1 = this.getPlayerInventory().player.level();
        TransientCraftingContainer var2 = new TransientCraftingContainer(this.ㅤࣶࣹࣳ, 3, 3);
        boolean var3 = false;

        for (int var4 = 0; var4 < var2.getContainerSize(); var4++) {
            ItemStack var5;
            if ((var5 = this.ㅤࣦࣵࣥ(var4)) != null) {
                var2.setItem(var4, var5);
            } else {
                var3 = true;
            }
        }

        if (this.ㅤࣲࣺ࣬ == null || !this.ㅤࣲࣺ࣬.matches(var2, var1)) {
            if (var3) {
                this.ㅤࣲࣺ࣬ = null;
            } else {
                this.ㅤࣲࣺ࣬ = (CraftingRecipe)var1.getRecipeManager().getRecipeFor(RecipeType.CRAFTING, var2, var1).orElse(null);
            }

            this.ㅤࣰࣱࣽ = this.ㅤࣶࣹࣳ.ㅤࣲࣦࣻ;
            this.ㅤࣧࣼࣤ();
        }

        ItemStack var6;
        if (this.ㅤࣲࣺ࣬ == null) {
            var6 = ItemStack.EMPTY;
        } else {
            var6 = this.ㅤࣲࣺ࣬.assemble(var2, var1.registryAccess());
        }

        this.ㅤࣣࣻ࣬.setDisplayedCraftingOutput(var6);
        return var6;
    }

    private void ㅤࣧࣼࣤ() {
        this.ㅤࣱࣳࣥ.clear();
        if (this.ㅤࣲࣺ࣬ != null) {
            ItemStack[] var1;
            IPatternDetails var3;
            if ((var1 = this.ㅤࣾࣼࣼ()) != null
                && var1.length > 0
                && (var3 = PatternDetailsHelper.decodePattern(var1[0], this.getPlayerInventory().player.level())) instanceof AECraftingPattern) {
                AECraftingPattern var4 = (AECraftingPattern)var3;

                for (int var2 = 0; var2 < var4.getSparseInputs().length; var2++) {
                    if (var4.getValidFluid(var2) != null) {
                        this.ㅤࣱࣳࣥ.add(var2);
                    }
                }
            }
        }
    }

    @Nullable
    private ItemStack ㅤࣦࣵࣥ(int var1) {
        AEKey var2;
        if ((var2 = this.ㅤࣦࣻࣧ.getKey(var1)) == null) {
            return ItemStack.EMPTY;
        }

        AEItemKey var3;
        return var2 instanceof AEItemKey ? (var3 = (AEItemKey)var2).toStack(1) : null;
    }

    public void ㅤࣦࣵࣥ(ㅤࣦ࣮ࣾ var1) {
        if (this.ㅤࣶࣹࣳ.ㅤࣲࣦࣻ != var1 && var1 == ㅤࣦ࣮ࣾ.STONECUTTING) {
            this.ㅤࣰࣹࣳ();
        }

        if (this.isClientSide()) {
            this.ㅤࣶࣹࣳ.ㅤࣦࣵࣥ("setMode", var1);
        } else {
            this.ㅤࣶࣹࣳ.ㅤࣲࣦࣻ = var1;
        }
    }

    public void ㅤ࣮࣭ࣺ(boolean var1) {
        if (this.isClientSide()) {
            this.ㅤࣶࣹࣳ.ㅤࣦࣵࣥ("setSubstitution", Boolean.valueOf(var1));
        } else {
            this.ㅤࣶࣹࣳ.ㅤ࣭ࣤࣳ = var1;
        }
    }

    public void ㅤࣦࣨࣻ(boolean var1) {
        if (this.isClientSide()) {
            this.ㅤࣶࣹࣳ.ㅤࣦࣵࣥ("setFluidSubstitution", var1);
        } else {
            this.ㅤࣶࣹࣳ.ㅤࣰࣥࣳ = var1;
        }
    }

    public void ㅤ࣯ࣴ࣪(boolean var1) {
        if (this.isClientSide()) {
            this.ㅤࣶࣹࣳ.ㅤࣦࣵࣥ("setAutoRenaming", var1);
        } else {
            this.ㅤࣶࣹࣳ.ㅤࣹࣦ࣪ = var1;
        }
    }

    public void ㅤࣱࣳࣥ(boolean var1) {
        if (this.isClientSide()) {
            this.ㅤࣶࣹࣳ.ㅤࣦࣵࣥ("setAutoSearchProviders", var1);
        } else {
            this.ㅤࣶࣹࣳ.ㅤࣲࣶࣥ = var1;
        }
    }

    public void ㅤࣦࣵࣥ(ResourceLocation var1) {
        if (this.isClientSide()) {
            this.ㅤࣶࣹࣳ.ㅤࣦࣵࣥ("setStonecuttingRecipeId", var1);
        } else {
            this.ㅤࣺ࣪ࣼ.ㅤࣦࣵࣥ(var1);
        }
    }

    private void ㅤࣰࣹࣳ() {
        this.ㅤ࣪ࣴ࣪.clear();
        AEKey var2;
        if ((var2 = this.ㅤࣦࣻࣧ.getKey(0)) instanceof AEItemKey) {
            AEItemKey var1 = (AEItemKey)var2;
            Level var5;
            RecipeManager var3 = (var5 = this.getPlayer().level()).getRecipeManager();
            SimpleContainer var4;
            (var4 = new SimpleContainer(1)).setItem(0, var1.toStack());
            this.ㅤ࣪ࣴ࣪.addAll(var3.getRecipesFor(RecipeType.STONECUTTING, var4, var5));
        }

        if (this.ㅤࣶࣹࣳ.ㅤ࣭ࣩࣶ != null && this.ㅤ࣪ࣴ࣪.stream().noneMatch(var1x -> var1x.getId().equals(this.ㅤࣶࣹࣳ.ㅤ࣭ࣩࣶ))) {
            this.ㅤࣶࣹࣳ.ㅤ࣭ࣩࣶ = null;
        }
    }

    public void ㅤࣹࣳࣷ() {
        if (this.isClientSide()) {
            this.ㅤࣶࣹࣳ.ㅤࣺ࣬ࣾ("cycleProcessingOutput");
        } else if (!this.ㅤࣶࣹࣳ.ㅤࣲࣦࣻ.certernRecipe) {
            PatternUtils.ㅤࣦࣵࣥ(this.ㅤࣲ࣮࣭);
        }
    }

    public boolean ㅤࣲ࣯ࣣ() {
        return !this.ㅤࣶࣹࣳ.ㅤࣲࣦࣻ.certernRecipe && Arrays.stream(this.ㅤ࣮࣮ࣷ).filter(var0 -> !var0.getItem().isEmpty()).count() > 1L;
    }

    public void ㅤࣲࣦࣻ() {
        if (this.isClientSide()) {
            this.ㅤࣶࣹࣳ.ㅤࣺ࣬ࣾ("cycleProcessingInput");
        } else if (!this.ㅤࣶࣹࣳ.ㅤࣲࣦࣻ.certernRecipe) {
            PatternUtils.ㅤࣦࣵࣥ(this.ㅤࣦࣻࣧ);
        }
    }

    public boolean ㅤ࣭ࣤࣳ() {
        return !this.ㅤࣶࣹࣳ.ㅤࣲࣦࣻ.certernRecipe && Arrays.stream(this.ㅤࣩࣨࣴ).filter(var0 -> !var0.getItem().isEmpty()).count() > 1L;
    }

    public void ㅤࣦࣵࣥ(Integer var1) {
        if (this.isClientSide()) {
            this.ㅤࣶࣹࣳ.ㅤࣦࣵࣥ("modifyPatter", var1);
        } else {
            PatternUtils.mulPatternEncodingArea(this.ㅤࣦࣻࣧ, this.ㅤࣲ࣮࣭, var1);
        }
    }

    public ItemStack transferStackToMenu(ItemStack var1) {
        return PatternDetailsHelper.isEncodedPattern(var1) ? this.ㅤࣦࣵࣥ(var1) : super.transferStackToMenu(var1);
    }

    public ItemStack ㅤࣦࣵࣥ(ItemStack var1) {
        if (var1.isEmpty()) {
            return ItemStack.EMPTY;
        }

        IntSet var2;
        if ((var2 = this.ㅤࣦࣵࣥ(1, ItemStack::isEmpty)).isEmpty()) {
            return var1;
        }

        RestrictedInputSlot var3;
        return (var3 = this.ㅤࣣࣸࣴ[var2.iterator().nextInt()]).mayPlace(var1) && (var1 = var3.safeInsert(var1)).isEmpty() ? ItemStack.EMPTY : var1;
    }

    public void setItem(int var1, int var2, @NotNull ItemStack var3) {
        super.setItem(var1, var2, var3);
        this.ㅤࣲ࣮࣭();
    }

    @NotNull
    public Slot getSlot(int var1) {
        return this.ㅤࣶࣹࣳ.getSlot(var1);
    }

    public void onSlotChange(Slot var1) {
        if (Stream.of(this.ㅤࣣࣸࣴ).anyMatch(var1x -> var1x == var1) && this.isServerSide()) {
            this.broadcastChanges();
        }

        if (this.isClientSide()) {
            this.ㅤࣲ࣮࣭();
        }

        if (var1 == this.ㅤࣲࣹ࣬) {
            this.ㅤࣰࣹࣳ();
        }
    }

    public void setCarried(@NotNull ItemStack var1) {
        this.ㅤࣶࣹࣳ.setCarried(var1);
    }

    @NotNull
    public ItemStack getCarried() {
        return this.ㅤࣶࣹࣳ.getCarried();
    }

    public void broadcastChanges() {
        super.broadcastChanges();
        if (this.isServerSide()) {
            if (this.ㅤࣶࣹࣳ.ㅤࣲࣦࣻ != this.ㅤࣺ࣪ࣼ.ㅤࣹࣳࣷ()) {
                this.ㅤࣦࣵࣥ(this.ㅤࣺ࣪ࣼ.ㅤࣹࣳࣷ());
            }

            this.ㅤࣶࣹࣳ.ㅤ࣭ࣤࣳ = this.ㅤࣺ࣪ࣼ.ㅤࣦࣵࣥ();
            this.ㅤࣶࣹࣳ.ㅤࣰࣥࣳ = this.ㅤࣺ࣪ࣼ.ㅤࣺ࣬ࣾ();
            this.ㅤࣶࣹࣳ.ㅤ࣭ࣩࣶ = this.ㅤࣺ࣪ࣼ.ㅤ࣮࣭ࣺ();
            this.ㅤࣶࣹࣳ.ㅤࣹࣦ࣪ = this.ㅤࣺ࣪ࣼ.ㅤࣲ࣯ࣣ();
            this.ㅤࣶࣹࣳ.ㅤࣲࣶࣥ = this.ㅤࣺ࣪ࣼ.ㅤࣲࣦࣻ();
            this.ㅤࣶࣹࣳ.ㅤ࣮ࣽࣨ = this.hasPower;
            this.ㅤࣶࣹࣳ.ㅤࣹ࣪ࣵ = this.activeCraftingJobs;
        }
    }

    public void onServerDataSync() {
        super.onServerDataSync();
        FakeSlot[] var1 = this.ㅤ࣯࣫ࣼ;
        int var2 = this.ㅤ࣯࣫ࣼ.length;

        for (int var3 = 0; var3 < var2; var3++) {
            FakeSlot var4;
            (var4 = var1[var3]).setActive(this.ㅤࣶࣹࣳ.ㅤࣲࣦࣻ == ㅤࣦ࣮ࣾ.CRAFTING);
        }

        this.ㅤࣣࣻ࣬.setActive(this.ㅤࣶࣹࣳ.ㅤࣲࣦࣻ == ㅤࣦ࣮ࣾ.CRAFTING);
        var1 = this.ㅤࣩࣨࣴ;
        var2 = this.ㅤࣩࣨࣴ.length;

        for (int var9 = 0; var9 < var2; var9++) {
            FakeSlot var11;
            (var11 = var1[var9]).setActive(this.ㅤࣶࣹࣳ.ㅤࣲࣦࣻ == ㅤࣦ࣮ࣾ.PROCESSING);
        }

        var1 = this.ㅤ࣮࣮ࣷ;
        var2 = this.ㅤ࣮࣮ࣷ.length;

        for (int var10 = 0; var10 < var2; var10++) {
            FakeSlot var12;
            (var12 = var1[var10]).setActive(this.ㅤࣶࣹࣳ.ㅤࣲࣦࣻ == ㅤࣦ࣮ࣾ.PROCESSING);
        }

        if (this.ㅤࣰࣱࣽ != this.ㅤࣶࣹࣳ.ㅤࣲࣦࣻ) {
            this.ㅤࣺ࣪ࣼ.ㅤࣦࣵࣥ(this.ㅤࣶࣹࣳ.ㅤࣲࣦࣻ);
            this.ㅤࣲ࣮࣭();
            this.ㅤࣰࣹࣳ();
        }
    }

    public InternalInventory getCraftingMatrix() {
        return this.ㅤࣦࣻࣧ.createMenuWrapper().getSubInventory(0, 9);
    }

    public boolean useRealItems() {
        return false;
    }

    @Contract("null -> false")
    public boolean ㅤࣦࣵࣥ(@Nullable Slot var1) {
        return this.ㅤࣺ࣬ࣾ(var1) && var1.hasItem();
    }

    @Contract("null -> false")
    public boolean ㅤࣺ࣬ࣾ(@Nullable Slot var1) {
        if (var1 != null && !this.ㅤࣶࣹࣳ.ㅤࣲࣦࣻ.certernRecipe) {
            FakeSlot[] var2 = this.ㅤ࣮࣮ࣷ;
            int var3 = this.ㅤ࣮࣮ࣷ.length;

            for (int var4 = 0; var4 < var3; var4++) {
                FakeSlot var5;
                if ((var5 = var2[var4]) == var1) {
                    return true;
                }
            }

            var2 = this.ㅤࣩࣨࣴ;
            var3 = this.ㅤࣩࣨࣴ.length;

            for (int var8 = 0; var8 < var3; var8++) {
                FakeSlot var9;
                if ((var9 = var2[var8]) == var1) {
                    return true;
                }
            }

            return false;
        } else {
            return false;
        }
    }

    public Repo ㅤࣰࣥࣳ() {
        return (Repo)this.getClientRepo();
    }

    @Generated
    public ㅤࣰࣱࣵ ㅤ࣭ࣩࣶ() {
        return this.ㅤࣺ࣪ࣼ;
    }

    @Generated
    public Me2in1Menu ㅤࣹࣦ࣪() {
        return this.ㅤࣶࣹࣳ;
    }

    @Generated
    public FakeSlot[] ㅤࣲࣶࣥ() {
        return this.ㅤ࣯࣫ࣼ;
    }

    @Generated
    public PatternTermSlot ㅤࣩࣴࣻ() {
        return this.ㅤࣣࣻ࣬;
    }

    @Generated
    public FakeSlot[] ㅤ࣮ࣽࣨ() {
        return this.ㅤࣩࣨࣴ;
    }

    @Generated
    public FakeSlot[] ㅤࣹ࣪ࣵ() {
        return this.ㅤ࣮࣮ࣷ;
    }

    @Generated
    public FakeSlot ㅤ࣫ࣼࣴ() {
        return this.ㅤࣲࣹ࣬;
    }

    @Generated
    public FakeSlot ㅤࣱࣾࣧ() {
        return this.ㅤࣾࣼࣼ;
    }

    @Generated
    public FakeSlot ㅤࣰࣶࣷ() {
        return this.ㅤ࣮ࣩࣳ;
    }

    @Generated
    public FakeSlot ㅤࣩ࣭ࣨ() {
        return this.ㅤࣥࣨࣻ;
    }

    @Generated
    public FakeSlot[] ㅤ࣬ࣾࣨ() {
        return this.ㅤ࣯ࣸࣨ;
    }

    @Generated
    public FakeSlot ㅤࣲ࣮ࣤ() {
        return this.ㅤࣼࣨࣽ;
    }

    @Generated
    public RestrictedInputSlot[] ㅤࣶࣵࣤ() {
        return this.ㅤࣣࣸࣴ;
    }

    @Generated
    public ConfigInventory ㅤࣲࣦࣵ() {
        return this.ㅤࣦࣻࣧ;
    }

    @Generated
    public ConfigInventory ㅤࣶࣾࣷ() {
        return this.ㅤࣲ࣮࣭;
    }

    @Generated
    public ㅤࣰࣺࣸ ㅤ࣬ࣻࣤ() {
        return this.ㅤࣧࣼࣤ;
    }

    @Generated
    public ConfigInventory ㅤࣶࣻࣧ() {
        return this.ㅤࣰࣹࣳ;
    }

    @Generated
    public CraftingRecipe ㅤࣳࣥࣸ() {
        return this.ㅤࣲࣺ࣬;
    }

    @Generated
    public ㅤࣦ࣮ࣾ ㅤࣺ࣪ࣼ() {
        return this.ㅤࣰࣱࣽ;
    }

    @Generated
    public List<StonecutterRecipe> ㅤࣶࣹࣳ() {
        return this.ㅤ࣪ࣴ࣪;
    }

    @Generated
    public IntSet ㅤ࣯࣫ࣼ() {
        return this.ㅤࣲࣵࣴ;
    }

    @Generated
    public String ㅤࣣࣻ࣬() {
        return this.ㅤࣰࣦࣸ;
    }

    @Generated
    public UUID ㅤࣩࣨࣴ() {
        return this.ㅤࣣࣾࣤ;
    }

    @Generated
    public IntSet ㅤ࣮࣮ࣷ() {
        return this.ㅤࣱࣳࣥ;
    }

    @Generated
    public void ㅤࣦࣵࣥ(CraftingRecipe var1) {
        this.ㅤࣲࣺ࣬ = var1;
    }

    @Generated
    public void ㅤࣺ࣬ࣾ(ㅤࣦ࣮ࣾ var1) {
        this.ㅤࣰࣱࣽ = var1;
    }

    @Generated
    public void ㅤࣺ࣬ࣾ(String var1) {
        this.ㅤࣰࣦࣸ = var1;
    }

    @Generated
    public void ㅤࣺ࣬ࣾ(UUID var1) {
        this.ㅤࣣࣾࣤ = var1;
    }

    @Generated
    public void ㅤࣦࣵࣥ(IntSet var1) {
        this.ㅤࣱࣳࣥ = var1;
    }

    public static class ㅤࣩࣸࣻ {
        private ㅤ࣭࣬ࣨ ㅤࣦࣵࣥ;
        private int ㅤࣺ࣬ࣾ;

        public ㅤࣩࣸࣻ(ㅤ࣭࣬ࣨ var1, int var2) {
            this.ㅤࣦࣵࣥ = var1;
            this.ㅤࣺ࣬ࣾ = var2;
        }

        @Generated
        public void ㅤࣦࣵࣥ(ㅤ࣭࣬ࣨ var1) {
            this.ㅤࣦࣵࣥ = var1;
        }

        @Generated
        public void ㅤࣦࣵࣥ(int var1) {
            this.ㅤࣺ࣬ࣾ = var1;
        }

        @Generated
        public ㅤ࣭࣬ࣨ ㅤࣦࣵࣥ() {
            return this.ㅤࣦࣵࣥ;
        }

        @Generated
        public int ㅤࣺ࣬ࣾ() {
            return this.ㅤࣺ࣬ࣾ;
        }
    }
}
