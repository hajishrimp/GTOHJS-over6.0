package com.gtolib;

import appeng.api.stacks.AEFluidKey;
import appeng.api.stacks.AEItemKey;
import appeng.api.stacks.AEKey;
import com.gregtechceu.gtceu.api.GTValues;
import com.gregtechceu.gtceu.api.gui.fancy.FancyMachineUIWidget;
import com.gregtechceu.gtceu.api.gui.fancy.IFancyUIProvider;
import com.gregtechceu.gtceu.api.gui.fancy.TabsWidget;
import com.gregtechceu.gtceu.api.item.component.IItemUIFactory;
import com.gregtechceu.gtceu.api.machine.MetaMachine;
import com.gregtechceu.gtceu.api.machine.feature.IRecipeLogicMachine;
import com.gregtechceu.gtceu.api.recipe.GTRecipeDefinition;
import com.gregtechceu.gtceu.api.recipe.GTRecipeType;
import com.gregtechceu.gtceu.api.recipe.content.Circuits;
import com.gregtechceu.gtceu.api.recipe.content.ContentList;
import com.gregtechceu.gtceu.api.recipe.content.KeyIngredient;
import com.gregtechceu.gtceu.api.recipe.info.FluidRecipeInfo;
import com.gregtechceu.gtceu.api.recipe.info.ItemRecipeInfo;
import com.gregtechceu.gtceu.api.recipe.ui.GTRecipeTypeUI;
import com.gregtechceu.gtceu.api.registry.GTRegistries;
import com.gregtechceu.gtceu.api.transfer.forge.ForgeFluidAdapter;
import com.gregtechceu.gtceu.api.transfer.forge.MenuItemAdapter;
import com.gregtechceu.gtceu.api.transfer.key.KeyInventory;
import com.gregtechceu.gtceu.api.transfer.key.Keys;
import com.gregtechceu.gtceu.common.data.GTItems;
import com.gregtechceu.gtceu.common.data.GTMachines;
import com.gregtechceu.gtceu.common.data.GTRecipeTypes;
import com.gregtechceu.gtceu.common.data.machines.GTMachineUtils;
import com.gregtechceu.gtceu.common.item.IntCircuitBehaviour;
import com.gregtechceu.gtceu.data.recipe.CustomTags;
import com.gregtechceu.gtceu.uipro.UIElement;
import com.gregtechceu.gtceu.uipro.elements.Button;
import com.gregtechceu.gtceu.uipro.elements.Form;
import com.gregtechceu.gtceu.uipro.elements.NumberField;
import com.gregtechceu.gtceu.uipro.elements.PhantomFluidSlot;
import com.gregtechceu.gtceu.uipro.elements.PhantomItemSlot;
import com.gregtechceu.gtceu.uipro.elements.SlotGrid;
import com.gregtechceu.gtceu.uipro.elements.Switch;
import com.gregtechceu.gtceu.uipro.elements.TextField;
import com.gregtechceu.gtceu.uipro.window.MachineWindow;
import com.gregtechceu.gtceu.uipro.window.Popup;
import com.gregtechceu.gtceu.uipro.window.WindowAnchor;
import com.gto.fastcollection.fastutil.O2OOpenCacheHashMap;
import com.gto.fastcollection.fastutil.OpenCacheHashSet;
import com.gtocore.common.data.GTOItems;
import com.gtocore.common.data.GTORecipeTypes;
import com.gtocore.common.data.machines.GeneratorMultiblock;
import com.gtocore.common.data.machines.MultiBlockH;
import com.gtocore.common.item.ItemMap;
import com.gtolib.gtm.recipe.editor.RecipeEditorUIFactory;
import com.gtolib.utils.RegistriesUtils;
import com.gtolib.utils.StringConverter;
import com.gtolib.utils.StringIndex;
import com.lowdragmc.lowdraglib.gui.factory.HeldItemUIFactory.HeldItemHolder;
import com.lowdragmc.lowdraglib.gui.modular.ModularUI;
import com.lowdragmc.lowdraglib.gui.texture.GuiTextureGroup;
import com.lowdragmc.lowdraglib.gui.texture.IGuiTexture;
import com.lowdragmc.lowdraglib.gui.texture.ItemStackTexture;
import com.lowdragmc.lowdraglib.gui.widget.ProgressWidget;
import com.lowdragmc.lowdraglib.gui.widget.Widget;
import com.lowdragmc.lowdraglib.side.item.IItemTransfer;
import com.lowdragmc.lowdraglib.side.item.forge.ItemTransferHelperImpl;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.suried.gtoutils.level.LevelStore;
import dev.vfyjxf.taffy.style.AlignItems;
import it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Objects;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.TagParser;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.tags.TagKey;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ClickType;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Ingredient.ItemValue;
import net.minecraft.world.item.crafting.Ingredient.TagValue;
import net.minecraft.world.item.crafting.Ingredient.Value;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.CraftingTableBlock;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraftforge.fluids.FluidStack;
import org.jetbrains.annotations.Nullable;

public final class ㅤࣲ࣬ࣤ implements IFancyUIProvider, IItemUIFactory {
    public static final ㅤࣲ࣬ࣤ ㅤࣦࣵࣥ = new ㅤࣲ࣬ࣤ();
    private static final LevelStore<ㅤࣲ࣬ࣤ.ㅤ࣯ࣩࣥ> ㅤࣺ࣬ࣾ = LevelStore.create(ㅤࣲ࣬ࣤ.ㅤ࣯ࣩࣥ::new);
    private final ㅤࣱࣲ࣮ ㅤ࣮࣭ࣺ;
    private final RecipeEditorUIFactory.ㅤࣩࣸࣻ ㅤࣦࣨࣻ;
    private static final Component ㅤ࣯ࣴ࣪ = Component.literal("\u7535\u8def");
    private static final Component ㅤࣱࣳࣥ = Component.literal("\u65f6\u957f (tick)");
    private static final Component ㅤࣥࣼࣷ = Component.literal("\u9b54\u529b\u503c (MANA/t)");

    private ㅤࣲ࣬ࣤ() {
        this.ㅤ࣮࣭ࣺ = null;
        this.ㅤࣦࣨࣻ = null;
    }

    public ㅤࣲ࣬ࣤ(ㅤࣱࣲ࣮ var1, RecipeEditorUIFactory.ㅤࣩࣸࣻ var2) {
        this.ㅤ࣮࣭ࣺ = var1;
        this.ㅤࣦࣨࣻ = var2;
    }

    private static ㅤࣲ࣬ࣤ.ㅤ࣯ࣩࣥ ㅤࣦࣵࣥ(Level var0) {
        return (ㅤࣲ࣬ࣤ.ㅤ࣯ࣩࣥ)ㅤࣺ࣬ࣾ.get(var0);
    }

    public InteractionResult onItemUseFirst(ItemStack var1, UseOnContext var2) {
        if (!Objects.requireNonNull(var2.getPlayer()).isShiftKeyDown()) {
            MetaMachine var12;
            if ((var12 = MetaMachine.getMachine(var2.getLevel(), var2.getClickedPos())) instanceof IRecipeLogicMachine) {
                Player var18;
                if ((var18 = var2.getPlayer()) instanceof ServerPlayer) {
                    ServerPlayer var15 = (ServerPlayer)var18;
                    ㅤࣱࣲ࣮ var19 = (ㅤࣱࣲ࣮)ㅤࣦࣵࣥ(var2.getLevel())
                        .ㅤࣦࣵࣥ
                        .computeIfAbsent(
                            var12,
                            var1x -> new ㅤࣱࣲ࣮(
                                ㅤࣼࣤࣸ.ㅤࣦࣵࣥ(var12),
                                true,
                                var12.getDefinition() == MultiBlockH.ELECTROPLATING_BATH || var12.getDefinition() == GeneratorMultiblock.FUEL_CELL_GENERATOR
                            )
                        );
                    RecipeEditorUIFactory.ㅤࣦࣵࣥ(var15, var2.getHand(), var19);
                }
            } else {
                if (!(var2.getLevel().getBlockState(var2.getClickedPos()).getBlock() instanceof CraftingTableBlock)) {
                    return InteractionResult.PASS;
                }

                Player var20;
                if ((var20 = var2.getPlayer()) instanceof ServerPlayer) {
                    ServerPlayer var16 = (ServerPlayer)var20;
                    ㅤࣱࣲ࣮ var21 = (ㅤࣱࣲ࣮)ㅤࣦࣵࣥ(var2.getLevel())
                        .ㅤࣺ࣬ࣾ
                        .computeIfAbsent(
                            var2.getClickedPos(),
                            var1x -> new ㅤࣱࣲ࣮(
                                ㅤࣼࣤࣸ.ㅤࣦࣵࣥ(
                                    BlockEntityType.CHEST, var2.getClickedPos(), GTMachines.ASSEMBLER[1].defaultBlockState(), GTRecipeTypes.ASSEMBLER_RECIPES
                                ),
                                false,
                                false
                            )
                        );
                    RecipeEditorUIFactory.ㅤࣦࣵࣥ(var16, var2.getHand(), var21);
                }
            }

            return InteractionResult.CONSUME;
        } else {
            OpenCacheHashSet var11 = new OpenCacheHashSet();
            Iterator var3 = GTRegistries.RECIPE_TYPES.values().iterator();

            while (var3.hasNext()) {
                GTRecipeType var4;
                if (!(var4 = (GTRecipeType)var3.next()).isNoSearch()
                    && var4 != GTRecipeTypes.BREWING_RECIPES
                    && var4 != GTRecipeTypes.SCANNER_RECIPES
                    && var4 != GTORecipeTypes.LARGE_GAS_COLLECTOR_RECIPES
                    && var4 != GTORecipeTypes.SPACE_STATION_CONSTRUCTION_RECIPES) {
                    ArrayList var13 = new ArrayList(var4.recipes.values());
                    var4.getProxyRecipes().forEach(var1x -> {
                        if (var1x instanceof GTRecipeType var2x) {
                            var13.addAll(var2x.recipes.values());
                        }
                    });
                    O2OOpenCacheHashMap var17 = new O2OOpenCacheHashMap(var13.size());
                    Iterator var14 = var13.iterator();

                    while (var14.hasNext()) {
                        GTRecipeDefinition var5;
                        ResourceLocation var6 = (var5 = (GTRecipeDefinition)var14.next()).id;
                        OpenCacheHashSet var7 = new OpenCacheHashSet();
                        ContentList var8 = var5.itemInputs;

                        for (int var9 = 0; var9 < var8.size(); var9++) {
                            String var10;
                            if ((var10 = ㅤࣦࣵࣥ(var8.ingredient(var9))) == null) {
                                GTOCore.LOGGER.error("\u914d\u65b9 {} \u5b58\u5728\u7a7a\u7269\u54c1\u8f93\u5165", var6);
                            } else {
                                var7.add(var10);
                            }
                        }

                        ContentList var26 = var5.fluidInputs;

                        for (int var27 = 0; var27 < var26.size(); var27++) {
                            FluidStack[] var22;
                            if ((var22 = var26.ingredient(var27).getFluids(1)).length == 0) {
                                GTOCore.LOGGER.error("\u914d\u65b9 {} \u5b58\u5728\u7a7a\u6d41\u4f53\u8f93\u5165", var6);
                            } else {
                                FluidStack var23;
                                Object var25 = RegistriesUtils.ㅤࣦࣵࣥ((var23 = var22[0]).getFluid());
                                CompoundTag var24 = var23.getTag();
                                var7.add(var24 == null ? var25 : var25 + var24);
                            }
                        }

                        if (!var7.isEmpty()) {
                            var17.put(var6, var7);
                        }
                    }

                    var17.forEach((var2x, var3x) -> {
                        O2OOpenCacheHashMap var4x;
                        (var4x = var17.clone()).remove(var2x);
                        var4x.forEach((var3xx, var4xx) -> {
                            ㅤࣲ࣬ࣤ.ㅤࣩࣸࣻ var5x = new ㅤࣲ࣬ࣤ.ㅤࣩࣸࣻ(var2x, var3xx);
                            if (!var11.contains(var5x)) {
                                if (var3x.containsAll(var4xx)) {
                                    var11.add(var5x);
                                    GTOCore.LOGGER.error("\n{} \u4e0e {} \u51b2\u7a81\n{}\n{}", new Object[]{var2x, var3xx, var3x, var4xx});
                                }
                            }
                        });
                    });
                }
            }

            return InteractionResult.CONSUME;
        }
    }

    public InteractionResultHolder<ItemStack> use(Item var1, Level var2, Player var3, InteractionHand var4) {
        return InteractionResultHolder.success(var3.getItemInHand(var4));
    }

    @Nullable
    public ModularUI createUI(HeldItemHolder var1, Player var2) {
        return this.ㅤ࣮࣭ࣺ == null ? null : MachineWindow.createUI(this, var1, var2);
    }

    public Widget createMainPage(FancyMachineUIWidget var1) {
        ㅤࣱࣲ࣮ var2 = this.ㅤ࣮࣭ࣺ;
        ㅤࣼࣤࣸ var3 = this.ㅤ࣮࣭ࣺ.ㅤࣦࣵࣥ;
        MachineWindow var5;
        (var5 = (MachineWindow)var1).registerPopup("recipe_editor.slot", var2::ㅤࣦࣵࣥ);
        if (var2.ㅤࣺ࣬ࣾ) {
            var5.registerPopup("recipe_editor.voltage", var1x -> var1x == 0 ? ㅤࣦࣵࣥ(var2) : null);
            var5.registerPopup("recipe_editor.data", var1x -> var1x == 0 ? var2.ㅤࣦࣵࣥ() : null);
            var2.ㅤࣦࣵࣥ(var5);
            if (var2.ㅤ࣮࣭ࣺ) {
                var5.registerPopup("recipe_editor.half_reaction", var1x -> var1x == 0 ? var2.ㅤࣦࣨࣻ.ㅤࣦࣵࣥ() : null);
            }
        }

        UIElement var4 = Form.page();
        this.ㅤࣦࣨࣻ.ㅤࣦࣵࣥ(var4, var5);
        var4.addChildren(new Widget[]{this.ㅤࣦࣵࣥ(var2, var5), ㅤࣦࣵࣥ("ID", TextField.of(96, () -> var3.ㅤࣦࣵࣥ, var1x -> var3.ㅤࣦࣵࣥ = var1x))});
        if (var2.ㅤࣺ࣬ࣾ) {
            UIElement var6;
            (var6 = UIElement.section())
                .addChildren(
                    new Widget[]{
                        Form.inlineNumberRow(ㅤ࣯ࣴ࣪, NumberField.ofInt(-1, () -> var2.ㅤ࣭ࣤࣳ, var1x -> var2.ㅤ࣭ࣤࣳ = var1x, 0, 32), new Component[0]),
                        UIElement.column(-1)
                            .layout(var0 -> var0.gapAll(2.0F))
                            .addChildren(
                                new Widget[]{
                                    ㅤࣱࣲ࣮.ㅤࣦࣵࣥ(
                                        "\u7535\u538b (EU/t)",
                                        Button.text(48, Component.literal("\u9884\u8bbe\u7535\u538b"))
                                            .setOnClientClick(() -> var5.togglePopup("recipe_editor.voltage", 0))
                                    ),
                                    NumberField.ofLong(-1, () -> var2.ㅤࣲ࣯ࣣ, var1x -> var2.ㅤࣲ࣯ࣣ = var1x, -9223372036854775807L, 9223372036854775807L)
                                }
                            ),
                        Form.inlineNumberRow(ㅤࣱࣳࣥ, NumberField.ofInt(-1, () -> var2.ㅤࣲࣦࣻ, var1x -> var2.ㅤࣲࣦࣻ = var1x, 1, 2147483647), new Component[0]),
                        Form.inlineNumberRow(
                            ㅤࣥࣼࣷ,
                            NumberField.ofLong(-1, () -> var2.ㅤࣰࣥࣳ, var1x -> var2.ㅤࣰࣥࣳ = var1x, -9223372036854775808L, 9223372036854775807L),
                            new Component[0]
                        )
                    }
                );
            var4.addChild(var6);
            var4.addChildren(
                new Widget[]{
                    Button.text(-1, Component.literal("\u6761\u4ef6\u5217\u8868 / RecipeExtension"))
                        .setOnClientClick(() -> var5.togglePopup("recipe_editor.data", 0)),
                    Button.text(-1, Component.literal("RecipeCondition \u6761\u4ef6")).setOnClientClick(() -> var5.togglePopup("recipe_editor.conditions", 0))
                }
            );
            if (var2.ㅤ࣮࣭ࣺ) {
                var4.addChild(
                    Button.text(-1, Component.literal("\u7535\u5316\u5b66\u534a\u53cd\u5e94"))
                        .setOnClientClick(() -> var5.togglePopup("recipe_editor.half_reaction", 0))
                );
            }
        } else {
            var4.addChild(ㅤࣱࣲ࣮.ㅤࣦࣵࣥ("\u4e71\u5e8f\u5408\u6210", Switch.of(() -> var2.ㅤࣹࣦ࣪, var1x -> var2.ㅤࣹࣦ࣪ = var1x)));
        }

        var4.addChild(
            Button.text(-1, Component.literal(var2.ㅤࣺ࣬ࣾ ? "\u5bfc\u51fa\u4e8c\u8fdb\u5236\u914d\u65b9" : "\u5bfc\u51fa\u914d\u65b9\u4ee3\u7801"))
                .setOnServerClick(() -> this.ㅤࣺ࣬ࣾ(var2))
        );
        if (var2.ㅤࣺ࣬ࣾ) {
            var4.addChild(Button.text(-1, Component.literal("\u5bfc\u51fa\u914d\u65b9\u4ee3\u7801")).setOnServerClick(() -> this.ㅤ࣮࣭ࣺ(var2)));
        }

        return var4;
    }

    private static Popup ㅤࣦࣵࣥ(ㅤࣱࣲ࣮ var0) {
        return Popup.of(
            () -> var0x,
            var1 -> {
                for (int var2 = 0; var2 < GTValues.VA.length; var2++) {
                    int var3 = var2;
                    var1.addChild(
                        Button.text(-1, Component.literal(GTValues.VN[var3] + " : " + GTValues.VA[var3] + " EU/t"))
                            .setOnServerClick(() -> var0.ㅤࣲ࣯ࣣ = GTValues.VA[var3])
                    );
                }
            }
        );
    }

    private UIElement ㅤࣦࣵࣥ(ㅤࣱࣲ࣮ var1, MachineWindow var2) {
        ㅤࣼࣤࣸ var3 = var1.ㅤࣦࣵࣥ;
        UIElement var4 = this.ㅤࣦࣵࣥ(var1, var2, var3.ㅤࣹࣳࣷ, var3.ㅤࣲࣦࣻ, false);
        UIElement var5 = this.ㅤࣦࣵࣥ(var1, var2, var3.ㅤࣲ࣯ࣣ, var3.ㅤ࣭ࣤࣳ, true);
        int var6 = Math.max(var4.getLayoutStyle().getDeclaredWidth(), var5.getLayoutStyle().getDeclaredWidth());
        var4.layout(var1x -> var1x.width(var6));
        var5.layout(var1x -> var1x.width(var6));
        ProgressWidget var7;
        (var7 = new ProgressWidget(ProgressWidget.JEIProgress, 0, 0, 20, 20, var3.ㅤࣥࣼࣷ.getRecipeUI().getProgressBarTexture())).setClientSideWidget();
        return new UIElement()
            .layout(var0 -> var0.row().paddingAll(4.0F).gapAll(14.0F).alignCenter().alignSelf(AlignItems.CENTER))
            .addChildren(new Widget[]{var4, var7, var5});
    }

    private UIElement ㅤࣦࣵࣥ(final ㅤࣱࣲ࣮ var1, final MachineWindow var2, KeyInventory<AEItemKey> var3, KeyInventory<AEFluidKey> var4, boolean var5) {
        ㅤࣼࣤࣸ var6 = var1.ㅤࣦࣵࣥ;
        GTRecipeTypeUI var7 = var1.ㅤࣦࣵࣥ.ㅤࣥࣼࣷ.getRecipeUI();
        int var8 = var3.size();
        ArrayList var9 = new ArrayList(var8);
        IItemTransfer var14 = ItemTransferHelperImpl.toItemTransfer(new MenuItemAdapter(var3));

        for (int var10 = 0; var10 < var8; var10++) {
            final int var11 = (var5 ? var6.ㅤࣹࣳࣷ.size() : 0) + var10;
            PhantomItemSlot var12 = (new PhantomItemSlot(var14, var10) {
                public ItemStack slotClickPhantom(Slot var1x, int var2x, ClickType var3x, ItemStack var4x) {
                    if (var2x == 2 || !var4x.isEmpty()) {
                        var1.ㅤ࣯ࣴ࣪[var11].ㅤ࣮࣭ࣺ();
                    }

                    return super.slotClickPhantom(var1x, var2x, var3x, var4x);
                }

                public boolean mouseClicked(double var1x, double var3x, int var5x) {
                    if (var5x == 1 && this.isMouseOverElement(var1x, var3x) && !this.isDisabled()) {
                        var2.togglePopup("recipe_editor.slot", var11);
                        return true;
                    } else {
                        return super.mouseClicked(var1x, var3x, var5x);
                    }
                }
            }).xeiPhantom();
            if (var1.ㅤࣺ࣬ࣾ) {
                var12.setOverlay(new ㅤࣰࣼࣻ(var12, var1.ㅤ࣯ࣴ࣪[var11]));
            }

            var12.setSelected(() -> var2.isPopupOpen("recipe_editor.slot", var11));
            var12.setHoverTooltips(new Component[]{Component.literal("\u53f3\u952e\u7f16\u8f91\u6570\u91cf\u4e0e\u6982\u7387\uff1b\u4e2d\u952e\u6e05\u7a7a")});
            ㅤࣦࣵࣥ(var12, var7.getSlotOverlay(var5, ItemRecipeInfo.INSTANCE, var10 == var8 - 1));
            var9.add(var12);
        }

        int var19 = var4.size();
        ArrayList var20 = new ArrayList(var1.ㅤࣺ࣬ࣾ ? var19 : 0);
        if (var1.ㅤࣺ࣬ࣾ) {
            ForgeFluidAdapter var21 = new ForgeFluidAdapter(var4);

            for (int var15 = 0; var15 < var19; var15++) {
                var8 = var15;
                final int var13 = var6.ㅤࣹࣳࣷ.size() + var6.ㅤࣲ࣯ࣣ.size() + (var5 ? var6.ㅤࣲࣦࣻ.size() : 0) + var8;
                PhantomFluidSlot var18;
                (var18 = (new PhantomFluidSlot(var21, var8, () -> var21.getFluidInTank(var8), var4x -> {
                    var1.ㅤ࣯ࣴ࣪[var13].ㅤ࣮࣭ࣺ();
                    ㅤࣦࣵࣥ(var4, var8, var4x);
                }) {
                    public boolean mouseClicked(double var1, double var3, int var5) {
                        if (var5 == 1 && this.isMouseOverElement(var1, var3) && !this.isDisabled()) {
                            var2.togglePopup("recipe_editor.slot", var13);
                            return true;
                        } else {
                            return super.mouseClicked(var1, var3, var5);
                        }
                    }
                }).xeiPhantom()).setOverlay(new ㅤࣰࣼࣻ(var18, var1.ㅤ࣯ࣴ࣪[var13]));
                var18.setShowAmount(false);
                var18.setSelected(() -> var2.isPopupOpen("recipe_editor.slot", var13));
                var18.setHoverTooltips(new Component[]{Component.literal("\u6570\u91cf\u5355\u4f4d\uff1amB\uff1b\u53f3\u952e\u7f16\u8f91\u53c2\u6570")});
                ㅤࣦࣵࣥ(var18, var7.getSlotOverlay(var5, FluidRecipeInfo.INSTANCE, var15 == var19 - 1));
                var20.add(var18);
            }
        }

        int var22 = Math.min(3, Math.max(var9.size(), var20.size()));
        UIElement var16 = new UIElement().layout(var1x -> var1x.column().width(var22 * 18).alignCenter());
        if (!var9.isEmpty()) {
            var16.addChild(SlotGrid.of(3, var9));
        }

        if (!var20.isEmpty()) {
            var16.addChild(SlotGrid.of(3, var20));
        }

        return var16;
    }

    private static void ㅤࣦࣵࣥ(KeyInventory<AEFluidKey> var0, int var1, @Nullable FluidStack var2) {
        if (var1 >= 0 && var1 < var0.size()) {
            AEFluidKey var3;
            if ((var3 = var2 == null ? null : Keys.fluid(var2)) == null) {
                var0.set(var1, null, 0L);
            } else {
                var0.set(var1, var3, Math.min(var2.getAmount(), var0.slotLimit(var1)));
            }
        }
    }

    private static void ㅤࣦࣵࣥ(Widget var0, @Nullable IGuiTexture var1) {
        if (var1 != null) {
            var0.setBackground(new IGuiTexture[]{new GuiTextureGroup(new IGuiTexture[]{var0.getBackgroundTexture(), var1})});
        }
    }

    public static CompoundTag ㅤࣦࣵࣥ(String var0) {
        try {
            return TagParser.parseTag(var0);
        } catch (CommandSyntaxException var1) {
            throw new IllegalArgumentException("Invalid template NBT", var1);
        }
    }

    private static UIElement ㅤࣦࣵࣥ(String var0, TextField var1) {
        return ㅤࣱࣲ࣮.ㅤࣦࣵࣥ(var0, var1);
    }

    private void ㅤࣺ࣬ࣾ(ㅤࣱࣲ࣮ var1) {
        if (!var1.ㅤࣺ࣬ࣾ) {
            this.ㅤ࣮࣭ࣺ(var1);
        } else {
            String var2;
            if ((var2 = var1.ㅤࣺ࣬ࣾ()).isEmpty() && var1.ㅤࣲࣦࣻ > 0) {
                ㅤࣼࣤࣸ var7 = var1.ㅤࣦࣵࣥ;
                String var3 = var1.ㅤࣦࣵࣥ.ㅤࣦࣵࣥ;

                for (int var4 = 0; var3.isEmpty() && var4 < var7.ㅤࣲ࣯ࣣ.size(); var4++) {
                    AEItemKey var5;
                    if ((var5 = (AEItemKey)var7.ㅤࣲ࣯ࣣ.keyAt(var4)) != null) {
                        var3 = RegistriesUtils.getIdLocation(var5.getItem()).getPath();
                    }
                }

                for (int var8 = 0; var3.isEmpty() && var8 < var7.ㅤ࣭ࣤࣳ.size(); var8++) {
                    AEFluidKey var10;
                    if ((var10 = (AEFluidKey)var7.ㅤ࣭ࣤࣳ.keyAt(var8)) != null) {
                        var3 = RegistriesUtils.getIdLocation(var10.getFluid()).getPath();
                    }
                }

                if (var3.isEmpty()) {
                    GTOCore.LOGGER.error("\u8bf7\u8f93\u5165\u914d\u65b9 ID");
                } else {
                    try {
                        File var9 = ㅤ࣭ࣨࣷ.ㅤ࣮࣭ࣺ(var1.ㅤࣦࣵࣥ(var3));
                        GTOCore.LOGGER.info("Exported binary recipe to {}", var9.getAbsolutePath());
                    } catch (RuntimeException var6) {
                        GTOCore.LOGGER.error("Failed to export binary recipe {}", var3, var6);
                    }
                }
            } else {
                GTOCore.LOGGER.error(var2.isEmpty() ? "\u65e0\u65f6\u95f4" : var2);
            }
        }
    }

    private void ㅤ࣮࣭ࣺ(ㅤࣱࣲ࣮ var1) {
        ㅤࣼࣤࣸ var2 = var1.ㅤࣦࣵࣥ;
        StringBuilder var3 = new StringBuilder();
        if (var1.ㅤࣺ࣬ࣾ) {
            String var4;
            if (!(var4 = var1.ㅤࣺ࣬ࣾ()).isEmpty()) {
                GTOCore.LOGGER.error(var4);
                return;
            }

            String var5;
            if (StringIndex.ㅤࣦࣵࣥ.containsKey(var2.ㅤࣥࣼࣷ)) {
                var5 = StringIndex.ㅤࣦࣵࣥ.get(var2.ㅤࣥࣼࣷ);
            } else {
                var5 = var2.ㅤࣥࣼࣷ.registryName.getPath().toUpperCase() + "_RECIPES";
            }

            var4 = var2.ㅤࣦࣵࣥ;
            if (var2.ㅤࣦࣵࣥ.isEmpty()) {
                for (int var6 = 0; var6 < var2.ㅤࣲ࣯ࣣ.size() && var4.isEmpty(); var6++) {
                    AEItemKey var7;
                    if ((var7 = (AEItemKey)var2.ㅤࣲ࣯ࣣ.keyAt(var6)) != null) {
                        var4 = RegistriesUtils.getIdLocation(var7.getItem()).getPath();
                    }
                }

                for (int var18 = 0; var18 < var2.ㅤ࣭ࣤࣳ.size() && var4.isEmpty(); var18++) {
                    AEFluidKey var25;
                    if ((var25 = (AEFluidKey)var2.ㅤ࣭ࣤࣳ.keyAt(var18)) != null) {
                        var4 = RegistriesUtils.getIdLocation(var25.getFluid()).getPath();
                    }
                }
            }

            var1.ㅤࣦࣨࣻ.ㅤࣦࣵࣥ(var3, var5, var4);

            for (int var19 = 0; var19 < var2.ㅤࣹࣳࣷ.size(); var19++) {
                AEItemKey var26;
                if ((var26 = (AEItemKey)var2.ㅤࣹࣳࣷ.keyAt(var19)) != null) {
                    var1.ㅤ࣯ࣴ࣪[var19].ㅤࣦࣵࣥ(var3, ㅤࣦࣵࣥ(var26));
                }
            }

            for (int var20 = 0; var20 < var2.ㅤࣲ࣯ࣣ.size(); var20++) {
                AEItemKey var27;
                if ((var27 = (AEItemKey)var2.ㅤࣲ࣯ࣣ.keyAt(var20)) != null) {
                    var1.ㅤ࣯ࣴ࣪[var2.ㅤࣹࣳࣷ.size() + var20].ㅤࣦࣵࣥ(var3, KeyIngredient.of(var27.getReadOnlyStack()));
                }
            }

            for (int var21 = 0; var21 < var2.ㅤࣲࣦࣻ.size(); var21++) {
                AEFluidKey var28;
                if ((var28 = (AEFluidKey)var2.ㅤࣲࣦࣻ.keyAt(var21)) != null) {
                    var1.ㅤ࣯ࣴ࣪[var2.ㅤࣹࣳࣷ.size() + var2.ㅤࣲ࣯ࣣ.size() + var21].ㅤࣦࣵࣥ(var3, KeyIngredient.exact(var28));
                }
            }

            for (int var22 = 0; var22 < var2.ㅤ࣭ࣤࣳ.size(); var22++) {
                AEFluidKey var29;
                if ((var29 = (AEFluidKey)var2.ㅤ࣭ࣤࣳ.keyAt(var22)) != null) {
                    var1.ㅤ࣯ࣴ࣪[var2.ㅤࣹࣳࣷ.size() + var2.ㅤࣲ࣯ࣣ.size() + var2.ㅤࣲࣦࣻ.size() + var22].ㅤࣦࣵࣥ(var3, KeyIngredient.exact(var29));
                }
            }

            if (var1.ㅤ࣭ࣤࣳ > 0 || var1.ㅤ࣭ࣩࣶ) {
                var3.append(".circuitMeta(").append(var1.ㅤ࣭ࣤࣳ).append(")\n");
            }

            var3.append(".EUt(").append(var1.ㅤࣲ࣯ࣣ).append("L)\n");
            if (var1.ㅤࣲࣦࣻ == 0) {
                GTOCore.LOGGER.error("\u65e0\u65f6\u95f4");
                return;
            }

            var3.append(".duration(").append(var1.ㅤࣲࣦࣻ).append(")\n");
            if (var1.ㅤࣰࣥࣳ != 0L) {
                var3.append(".MANAt(").append(var1.ㅤࣰࣥࣳ).append("L)\n");
            }

            var1.ㅤࣦࣵࣥ(var3, var5, var4);
            var3.append(".save();\n");
        } else {
            String var10 = var2.ㅤࣦࣵࣥ;
            AEItemKey var14 = (AEItemKey)var2.ㅤࣲ࣯ࣣ.keyAt(0);
            if (var10.isEmpty()) {
                var10 = RegistriesUtils.getIdLocation(var14 == null ? Items.AIR : var14.getItem()).getPath();
            }

            var3.append(var1.ㅤࣹࣦ࣪ ? "\nVanillaRecipeHelper.addShapelessRecipe(" : "\nVanillaRecipeHelper.addShapedRecipe(");
            var3.append(var10.indexOf(58) >= 0 ? "new ResourceLocation(\"" : "GTOCore.id(\"").append(var10).append("\"), ");
            if (var14 != null && var14.hasTag() && var2.ㅤࣲ࣯ࣣ.amountAt(0) <= 2147483647L) {
                ItemStack var11 = var14.toStack((int)var2.ㅤࣲ࣯ࣣ.amountAt(0));
                var3.append("ItemStack.of(RecipeEditorBehavior.parseTemplateTag(").append(ㅤࣱࣲ࣮.ㅤࣺ࣬ࣾ(var11.save(new CompoundTag()).toString())).append("))");
            } else {
                var3.append(var14 == null ? null : StringConverter.fromItem(KeyIngredient.of(var14.getReadOnlyStack()), var2.ㅤࣲ࣯ࣣ.amountAt(0), 0));
            }

            if (var1.ㅤࣹࣦ࣪) {
                for (int var13 = 0; var13 < var2.ㅤࣹࣳࣷ.size(); var13++) {
                    AEItemKey var24;
                    if ((var24 = (AEItemKey)var2.ㅤࣹࣳࣷ.keyAt(var13)) != null && var24.getItem() != Items.AIR) {
                        var3.append(",\n").append(ㅤࣦࣵࣥ(var1.ㅤ࣯ࣴ࣪[var13], var24));
                    }
                }
            } else {
                var3.append(",\n\"");
                char var12 = 'A';
                LinkedHashMap var23 = new LinkedHashMap(9);
                int var30 = 0;

                for (int var8 = 0; var30 < var2.ㅤࣹࣳࣷ.size(); var8++) {
                    String var16;
                    if ((var16 = (var14 = (AEItemKey)var2.ㅤࣹࣳࣷ.keyAt(var30)) != null && var14.getItem() != Items.AIR ? ㅤࣦࣵࣥ(var1.ㅤ࣯ࣴ࣪[var30], var14) : null)
                            != null
                        && !var23.containsKey(var16)) {
                        var23.put(var16, var12++);
                    }

                    char var17 = var16 == null ? ' ' : (Character)var23.get(var16);
                    if (var8 > 2) {
                        var3.append("\",\n\"").append(var17);
                        var8 = 0;
                    } else {
                        var3.append(var17);
                    }

                    var30++;
                }

                var3.append("\",\n");
                var23.forEach((var1x, var2x) -> var3.append("'").append(var2x).append("', ").append(var1x).append(","));
                var3.deleteCharAt(var3.length() - 1);
            }

            var3.append(");");
        }

        GTOCore.LOGGER.info(var3.toString());
    }

    private static String ㅤࣦࣵࣥ(ㅤࣱࣲ࣮.ㅤࣩࣶࣤ var0, AEItemKey var1) {
        return var0.ㅤࣲ࣯ࣣ != null && var0.ㅤࣲࣦࣻ == var1
            ? "Ingredient.fromJson(com.google.gson.JsonParser.parseString(" + ㅤࣱࣲ࣮.ㅤࣺ࣬ࣾ(var0.ㅤࣲ࣯ࣣ.toJson().toString()) + "))"
            : StringConverter.fromItem(ㅤࣦࣵࣥ(var1), 1L, 2);
    }

    private static KeyIngredient ㅤࣦࣵࣥ(AEItemKey var0) {
        Item var1 = var0.getItem();
        if (ItemMap.UNIVERSAL_CIRCUITS.contains(var1)) {
            int[] var2 = GTMachineUtils.ALL_TIERS;
            int var3 = GTMachineUtils.ALL_TIERS.length;

            for (int var4 = 0; var4 < var3; var4++) {
                int var5 = var2[var4];
                if (GTOItems.UNIVERSAL_CIRCUIT[var5].is(var1)) {
                    return KeyIngredient.itemTag(CustomTags.CIRCUITS_ARRAY[var5]);
                }
            }
        }

        return KeyIngredient.of(var0.getReadOnlyStack());
    }

    static KeyIngredient ㅤࣦࣵࣥ(AEKey var0, boolean var1) {
        if (var0 instanceof AEItemKey var2) {
            return var1 ? KeyIngredient.of(var2.getReadOnlyStack()) : ㅤࣦࣵࣥ(var2);
        } else {
            return KeyIngredient.exact(var0);
        }
    }

    @Nullable
    private static String ㅤࣦࣵࣥ(KeyIngredient var0) {
        if (var0.kind() == 3) {
            return "c" + var0.circuitConfiguration();
        }

        TagKey var1;
        if ((var1 = var0.tagKey()) != null) {
            return var1.location().toString();
        }

        Ingredient var10;
        if ((var10 = var0.source()) != null) {
            Value[] var5 = var10.values;
            int var13 = var10.values.length;

            for (int var16 = 0; var16 < var13; var16++) {
                Value var17;
                if ((var17 = var5[var16]) instanceof ItemValue) {
                    ItemValue var7;
                    Iterator var8 = (var7 = (ItemValue)var17).getItems().iterator();

                    while (var8.hasNext()) {
                        ItemStack var14;
                        if (!(var14 = (ItemStack)var8.next()).isEmpty()) {
                            if (var14.is((Item)GTItems.PROGRAMMED_CIRCUIT.get())) {
                                return "c" + IntCircuitBehaviour.getCircuitConfiguration(var14);
                            }

                            Object var9 = RegistriesUtils.getId(var14);
                            CompoundTag var15;
                            if ((var15 = var14.getTag()) == null) {
                                return (String)var9;
                            }

                            return var9 + var15;
                        }
                    }

                    return null;
                }

                if (var17 instanceof TagValue) {
                    TagValue var6;
                    return (var6 = (TagValue)var17).tag.location().toString();
                }
            }

            return null;
        } else {
            AEKey var11;
            if ((var11 = var0.key()) instanceof AEItemKey) {
                AEItemKey var4 = (AEItemKey)var11;
                int var12;
                if ((var12 = Circuits.configOf(var4)) >= 0) {
                    return "c" + var12;
                }

                Object var2 = RegistriesUtils.ㅤࣦࣵࣥ(var4.item);
                CompoundTag var3;
                return (String)((var3 = var4.getTag()) == null ? var2 : var2 + var3);
            } else {
                return null;
            }
        }
    }

    public void attachSideTabs(TabsWidget var1) {
        var1.setMainTab(this);
    }

    public IGuiTexture getTabIcon() {
        return new ItemStackTexture(new Item[]{(Item)GTOItems.ULV_ROBOT_ARM.get()});
    }

    public Component getTitle() {
        return Component.translatable("item.gtocore.recipe_editor");
    }

    public WindowAnchor windowAnchor() {
        return WindowAnchor.CENTER;
    }

    static final class ㅤ࣯ࣩࣥ {
        final Reference2ObjectOpenHashMap<MetaMachine, ㅤࣱࣲ࣮> ㅤࣦࣵࣥ = new Reference2ObjectOpenHashMap();
        final O2OOpenCacheHashMap<BlockPos, ㅤࣱࣲ࣮> ㅤࣺ࣬ࣾ = new O2OOpenCacheHashMap();

        private ㅤ࣯ࣩࣥ() {
        }
    }

    record ㅤࣩࣸࣻ(Object a, Object b) {
        ㅤࣩࣸࣻ(Object a, Object b) {
            this.a = a;
            this.b = b;
        }

        @Override
        public boolean equals(Object var1) {
            if (var1 instanceof ㅤࣲ࣬ࣤ.ㅤࣩࣸࣻ) {
                ㅤࣲ࣬ࣤ.ㅤࣩࣸࣻ var6;
                ㅤࣲ࣬ࣤ.ㅤࣩࣸࣻ var10000 = var6 = (ㅤࣲ࣬ࣤ.ㅤࣩࣸࣻ)var1;

                try {
                    var8 = var10000.a();
                } catch (Throwable var5) {
                    throw new MatchException(var5.toString(), var5);
                }

                Object var2 = var8;
                var10000 = var6;

                try {
                    var10 = var10000.b();
                } catch (Throwable var4) {
                    throw new MatchException(var4.toString(), var4);
                }

                var1 = var10;
                return this.a.equals(var2) && this.b.equals(var1) ? true : this.a.equals(var1) && this.b.equals(var2);
            } else {
                return false;
            }
        }

        @Override
        public int hashCode() {
            return this.a.hashCode() + this.b.hashCode();
        }
    }
}
