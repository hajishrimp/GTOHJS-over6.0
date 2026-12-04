package com.gtolib.api.ae2.me2in1;

import appeng.api.stacks.AEItemKey;
import appeng.api.stacks.AEKey;
import appeng.api.stacks.GenericStack;
import appeng.client.gui.Icon;
import appeng.client.gui.widgets.IconButton;
import appeng.core.AELog;
import appeng.core.localization.ItemModText;
import appeng.integration.modules.emi.AbstractRecipeHandler;
import appeng.integration.modules.emi.EmiStackHelper;
import appeng.integration.modules.emi.AbstractRecipeHandler.Result;
import appeng.integration.modules.emi.AbstractRecipeHandler.Result.EncodeWithCraftables;
import appeng.integration.modules.jeirei.TransferHelper;
import appeng.menu.AEBaseMenu;
import appeng.menu.me.common.IClientRepo;
import com.gregtechceu.gtceu.api.machine.MultiblockMachineDefinition;
import com.gregtechceu.gtceu.api.machine.multiblockpro.Structure;
import com.gregtechceu.gtceu.integration.emi.recipe.Ae2PatternTerminalHandler;
import com.gregtechceu.gtceu.uiwidgets.structure.StructurePreviewScreen;
import com.gregtechceu.gtceu.uiwidgets.structure.StructurePreviewScreen.Action;
import com.gtocore.config.GTOConfig;
import com.gtocore.integration.emi.GTEMIRecipe;
import com.gtocore.integration.emi.GTEmiEncodingHelper;
import com.gtocore.integration.emi.multipage.MultiblockInfoEmiRecipe;
import com.gtolib.ㅤ࣫࣬ࣧ;
import com.gtolib.ㅤࣵࣤ࣪;
import com.gtolib.ㅤࣶࣾࣽ;
import com.gtolib.api.ae2.IPatterEncodingTermMenu;
import com.gtolib.api.recipe.RecipeBuilder;
import com.gtolib.emi.PatternTerminalEmiInventory;
import com.gtolib.utils.AEChemicalHelper;
import com.gtolib.utils.ClientUtil;
import com.mojang.blaze3d.vertex.PoseStack;
import dev.emi.emi.api.recipe.EmiPlayerInventory;
import dev.emi.emi.api.recipe.EmiRecipe;
import dev.emi.emi.api.recipe.handler.EmiCraftContext;
import dev.emi.emi.api.stack.EmiIngredient;
import dev.emi.emi.api.stack.EmiStack;
import dev.emi.emi.api.widget.Bounds;
import dev.emi.emi.api.widget.SlotWidget;
import dev.emi.emi.api.widget.Widget;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.function.Consumer;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button.OnPress;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.crafting.Recipe;
import org.jetbrains.annotations.Nullable;

public class ME2in1Helper {
    public static void ㅤࣦࣵࣥ(Slot var0, int var1, int var2) {
        var0.x = var1;
        var0.y = var2;
    }

    private static <MENU extends Me2in1Menu> ME2in1Helper.ㅤࣩࣸࣻ<MENU> ㅤࣦࣵࣥ(Class<MENU> var0) {
        return new ME2in1Helper.ㅤࣩࣸࣻ<>(var0);
    }

    public static AbstractRecipeHandler<Me2in1Menu> createEMI2in1() {
        return ㅤࣦࣵࣥ(Me2in1Menu.class);
    }

    public static AbstractRecipeHandler<Wireless> createEMIWireless() {
        return ㅤࣦࣵࣥ(Wireless.class);
    }

    public static IconButton ㅤࣦࣵࣥ(final Icon var0, OnPress var1) {
        return new IconButton(var1) {
            public Icon getIcon() {
                return var0;
            }
        };
    }

    public static boolean openStructureEncoder(
        AbstractContainerMenu var0,
        @Nullable IClientRepo var1,
        int var2,
        MultiblockMachineDefinition var3,
        Screen var4,
        Consumer<List<List<GenericStack>>> var5
    ) {
        Structure var6;
        if ((var6 = var3.displayStructure()) == null) {
            return false;
        }

        IPatterEncodingTermMenu var7 = (IPatterEncodingTermMenu)var0;
        StructurePreviewScreen.open(
            var3,
            var6,
            var1x -> () -> Minecraft.getInstance().setScreen(var4),
            new Action[]{Ae2PatternTerminalHandler.encodeAction(var0, var1, var2, var3, var4, var2x -> {
                var7.gtolib$addUUID(ClientUtil.getUUID());
                var7.gtolib$addRecipe("");
                var5.accept(var2x);
            })}
        );
        return true;
    }

    static final class ㅤࣩࣸࣻ<T extends Me2in1Menu> extends AbstractRecipeHandler<T> {
        ㅤࣩࣸࣻ(Class<T> var1) {
            super(var1);
        }

        public EmiPlayerInventory getInventory(AbstractContainerScreen<T> var1) {
            Me2in1Menu var10000 = (Me2in1Menu)var1.getMenu();
            return PatternTerminalEmiInventory.of(var10000, var10000.getClientRepo());
        }

        public Result ㅤࣦࣵࣥ(T var1, @Nullable Recipe<?> var2, EmiRecipe var3, boolean var4) {
            ResourceLocation var5 = var2 != null ? var2.getId() : null;
            ㅤࣵࣤ࣪ var6 = var1.getEncoding();
            boolean var7;
            if ((var7 = this.isCraftingRecipe(var2, var3)) && !this.fitsIn3x3Grid(var2, var3)) {
                return Result.createFailed(ItemModText.RECIPE_TOO_LARGE.text());
            }

            boolean var8 = ㅤࣶࣾࣽ.ㅤࣦࣵࣥ(var3);
            if (var4) {
                if (var3 instanceof MultiblockInfoEmiRecipe var11
                    && ME2in1Helper.openStructureEncoder(
                        var1,
                        var6.getClientRepo(),
                        var6.ㅤ࣮ࣽࣨ().length,
                        var11.definition,
                        Minecraft.getInstance().screen,
                        var2x -> ㅤࣶࣾࣽ.ㅤࣦࣵࣥ(var6, var2x, EmiStackHelper.ofOutputs(var3), false)
                    )) {
                    return Result.createSuccessful();
                } else {
                    var1.gtolib$addUUID(ClientUtil.getUUID());
                    if (var7 && var5 != null) {
                        ㅤࣶࣾࣽ.ㅤࣦࣵࣥ(var6, var2, this.ㅤࣦࣵࣥ(var3), var0 -> true);
                    } else {
                        GTEMIRecipe var12;
                        if (var3 instanceof GTEMIRecipe && RecipeBuilder.get((var12 = (GTEMIRecipe)var3).getEncodingRecipe().id) != null) {
                            var1.gtolib$addRecipe(var12.getEncodingRecipe().id.toString());
                            if (GTOConfig.INSTANCE.devMode.aeLog) {
                                AELog.info("EMI: Recipe recorded: " + var12.getEncodingRecipe().id, new Object[0]);
                            }
                        } else {
                            if (GTOConfig.INSTANCE.devMode.aeLog) {
                                AELog.warn("EMI: Recipe not found in GT recipe map: " + var3.getId(), new Object[0]);
                            }

                            var1.gtolib$addRecipe("");
                        }

                        if (var8 && Screen.hasAltDown()) {
                            ㅤࣶࣾࣽ.ㅤࣦࣵࣥ(var6, GTEmiEncodingHelper.ofInputs(var3), EmiStackHelper.ofOutputs(var3));
                        } else {
                            ㅤࣶࣾࣽ.ㅤࣦࣵࣥ(var6, GTEmiEncodingHelper.ofInputs(var3), EmiStackHelper.ofOutputs(var3), ㅤࣶࣾࣽ.ㅤࣺ࣬ࣾ(var3));
                        }
                    }

                    String var13;
                    if (ㅤ࣫࣬ࣧ.ㅤ࣮࣭ࣺ().containsKey(var3.getCategory().getId())) {
                        var13 = ㅤ࣫࣬ࣧ.ㅤ࣮࣭ࣺ().get(var3.getCategory().getId());
                    } else if (var7 && var5 != null) {
                        var13 = Component.translatable("gtocore.ae.appeng.me2in1.vanilla_craft_station").getString();
                    } else {
                        var13 = var3.getCategory().getName().getString();
                    }

                    if (var1.ㅤࣲࣦࣻ() != null && var1.ㅤࣲࣶࣥ) {
                        var1.ㅤࣲࣦࣻ().ㅤࣦࣵࣥ().setValue(var13);
                    }

                    return Result.createSuccessful();
                }
            } else {
                IClientRepo var10;
                Set var9 = (var10 = var6.getClientRepo()) != null ? var10.getCraftableKeys() : Collections.emptySet();
                return (Result)(var8 ? new ME2in1Helper.ㅤࣩࣸࣻ.ㅤࣩࣸࣻ(var9) : new EncodeWithCraftables(var9));
            }
        }

        private List<List<GenericStack>> ㅤࣦࣵࣥ(EmiRecipe var1) {
            ArrayList var2 = new ArrayList(9);

            for (int var3 = 0; var3 < 9; var3++) {
                ArrayList var4 = new ArrayList();
                if (var3 < var1.getInputs().size()) {
                    Iterator var5 = ((EmiIngredient)var1.getInputs().get(var3)).getEmiStacks().iterator();

                    while (var5.hasNext()) {
                        GenericStack var6;
                        if ((var6 = EmiStackHelper.toGenericStack((EmiStack)var5.next())) != null && var6.what() instanceof AEItemKey) {
                            var4.add(var6);
                        }
                    }
                }

                var2.add(var4);
            }

            return var2;
        }

        public boolean canCraft(EmiRecipe var1, EmiCraftContext<T> var2) {
            return true;
        }

        static class ㅤࣩࣸࣻ extends Result {
            private final Set<AEKey> ㅤࣦࣵࣥ;

            public ㅤࣩࣸࣻ(Set<AEKey> var1) {
                this.ㅤࣦࣵࣥ = var1;
            }

            public boolean canCraft() {
                return true;
            }

            public List<Component> getTooltip(EmiRecipe var1, EmiCraftContext<?> var2) {
                List var4 = var1.getInputs().stream().anyMatch(var1x -> ㅤࣦࣵࣥ(this.ㅤࣦࣵࣥ, var1x)) ? TransferHelper.createEncodingTooltip(true) : new ArrayList();
                boolean var3 = var1.getInputs().stream().anyMatch(var0 -> var0.getEmiStacks().stream().anyMatch(ME2in1Helper.ㅤࣩࣸࣻ.ㅤࣩࣸࣻ::ㅤࣦࣵࣥ));
                if (!var1.getCatalysts().isEmpty()) {
                    var4.add(Component.translatable("gtocore.ae.appeng.me2in1.emi.catalyst").withStyle(ChatFormatting.AQUA));
                    var4.add(Component.translatable("gtocore.ae.appeng.me2in1.emi.catalyst.fill").withStyle(ChatFormatting.GREEN));
                    var4.add(Component.translatable("gtocore.ae.appeng.me2in1.emi.catalyst.virtual").withStyle(ChatFormatting.DARK_GREEN));
                }

                if (var3) {
                    var4.add(Component.translatable("gtocore.ae.appeng.me2in1.emi.gt_batch_encode").withStyle(ChatFormatting.YELLOW));
                    var4.add(Component.translatable("gtocore.ae.appeng.me2in1.emi.gt_batch_encode.1").withStyle(ChatFormatting.GRAY));
                }

                return var4.isEmpty() ? null : var4;
            }

            public void render(EmiRecipe var1, EmiCraftContext<? extends AEBaseMenu> var2, List<Widget> var3, GuiGraphics var4) {
                Iterator var5 = var3.iterator();

                while (var5.hasNext()) {
                    Widget var6;
                    SlotWidget var7;
                    if ((var6 = (Widget)var5.next()) instanceof SlotWidget
                        && AbstractRecipeHandler.isInputSlot(var7 = (SlotWidget)var6)
                        && ㅤࣦࣵࣥ(this.ㅤࣦࣵࣥ, var7.getStack())) {
                        ㅤࣦࣵࣥ(var4, var7, 1073742079);
                    }

                    SlotWidget var8;
                    if (var6 instanceof SlotWidget && (var8 = (SlotWidget)var6).getStack().getEmiStacks().stream().anyMatch(ME2in1Helper.ㅤࣩࣸࣻ.ㅤࣩࣸࣻ::ㅤࣦࣵࣥ)) {
                        ㅤࣦࣵࣥ(var4, var8, 1728052992);
                    }
                }
            }

            private static boolean ㅤࣦࣵࣥ(Set<AEKey> var0, EmiIngredient var1) {
                return var1.getEmiStacks().stream().anyMatch(var1x -> {
                    GenericStack var2;
                    return (var2 = EmiStackHelper.toGenericStack(var1x)) != null && var0.contains(var2.what());
                });
            }

            private static void ㅤࣦࣵࣥ(GuiGraphics var0, SlotWidget var1, int var2) {
                PoseStack var3;
                (var3 = var0.pose()).pushPose();
                var3.translate(0.0F, 0.0F, 400.0F);
                Bounds var4 = AbstractRecipeHandler.getInnerBounds(var1);
                var0.fill(var4.x(), var4.y(), var4.right(), var4.bottom(), var2);
                var3.popPose();
            }

            private static boolean ㅤࣦࣵࣥ(EmiStack var0) {
                return EmiStackHelper.toGenericStack(var0) != null && AEChemicalHelper.getMaterial(EmiStackHelper.toGenericStack(var0).what()) != null;
            }
        }
    }
}
