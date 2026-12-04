package com.gtolib.utils;

import appeng.api.stacks.AEKey;
import com.gregtechceu.gtceu.api.capability.IParallelHatch;
import com.gregtechceu.gtceu.api.gui.fancy.ConfiguratorPanel;
import com.gregtechceu.gtceu.api.gui.fancy.IFancyConfigurator;
import com.gregtechceu.gtceu.api.machine.MetaMachine;
import com.gregtechceu.gtceu.api.machine.MultiblockMachineDefinition.StructureInfo;
import com.gregtechceu.gtceu.api.machine.fancyconfigurator.ButtonConfigurator;
import com.gregtechceu.gtceu.api.machine.feature.IComputationContainerMachine;
import com.gregtechceu.gtceu.api.machine.feature.IElectricMachine;
import com.gregtechceu.gtceu.api.machine.feature.IRecipeLogicMachine;
import com.gregtechceu.gtceu.api.machine.feature.ITieredMachine;
import com.gregtechceu.gtceu.api.machine.feature.IDummyEnergyMachine.DummyContainer;
import com.gregtechceu.gtceu.api.machine.feature.multiblock.IMultiController;
import com.gregtechceu.gtceu.api.machine.feature.multiblock.IWorkableMultiController;
import com.gregtechceu.gtceu.api.machine.multiblock.MultiblockDisplayText;
import com.gregtechceu.gtceu.api.machine.multiblock.WorkableMultiblockMachine;
import com.gregtechceu.gtceu.api.machine.multiblock.MultiblockDisplayText.Builder;
import com.gregtechceu.gtceu.api.machine.multiblockpro.Assembly;
import com.gregtechceu.gtceu.api.pattern.MultiblockState;
import com.gregtechceu.gtceu.api.recipe.GTRecipe;
import com.gregtechceu.gtceu.api.recipe.GTRecipeType;
import com.gregtechceu.gtceu.api.recipe.content.ContentList;
import com.gregtechceu.gtceu.api.recipe.content.ContentRoll;
import com.gregtechceu.gtceu.api.recipe.content.KeyIngredient;
import com.gregtechceu.gtceu.api.recipe.handler.IRecipeHandlerHolder;
import com.gregtechceu.gtceu.common.data.GTRecipeTypes;
import com.gregtechceu.gtceu.utils.FormattingUtil;
import com.gto.datasynclib.util.holder.IntHolder;
import com.gtocore.api.gui.GTOGuiTextures;
import com.gtolib.api.annotation.DataGeneratorScanned;
import com.gtolib.api.annotation.language.RegisterLanguage;
import com.gtolib.api.machine.feature.multiblock.ICrossRecipeMachine;
import com.gtolib.api.machine.feature.multiblock.IParallelMachine;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.function.Consumer;
import javax.annotation.ParametersAreNonnullByDefault;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.Nullable;

@ParametersAreNonnullByDefault
@DataGeneratorScanned
public final class MachineUtils {
    @RegisterLanguage(cn = "\u6210\u578b\u7684\u6a21\u5757\u6570: %s / %s", en = "Formed modules: %s / %s")
    public static final String ㅤࣦࣵࣥ = "gtocore.machine.modules_amount";
    @RegisterLanguage(cn = "\u7ebf\u7a0b%s\uff1a", en = "Thread %s: ")
    public static final String ㅤࣺ࣬ࣾ = "gtocore.machine.text.thread";

    private MachineUtils() {
    }

    public static boolean ㅤࣦࣵࣥ(Direction var0) {
        return var0 == Direction.UP || var0 == Direction.DOWN;
    }

    public static BlockPos getOffsetPos(int var0, int var1, int var2, Direction var3, BlockPos var4) {
        int var5 = 0;
        int var6 = 0;
        switch (var3) {
            case NORTH:
                var6 = var0;
                var5 = var2;
                break;
            case SOUTH:
                var6 = -var0;
                var5 = -var2;
                break;
            case WEST:
                var5 = var0;
                var6 = var2;
                break;
            case EAST:
                var5 = -var0;
                var6 = -var2;
        }

        return var4.offset(var5, var1, var6);
    }

    public static BlockPos getOffsetPos(int var0, int var1, Direction var2, BlockPos var3) {
        int var4 = 0;
        int var5 = 0;
        switch (var2) {
            case NORTH:
                var5 = var0;
                break;
            case SOUTH:
                var5 = -var0;
                break;
            case WEST:
                var4 = var0;
                break;
            case EAST:
                var4 = -var0;
        }

        return var3.offset(var4, var1, var5);
    }

    public static BlockPos getOffsetPos(int var0, Direction var1, BlockPos var2) {
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        switch (var1) {
            case NORTH:
                var5 = var0;
                break;
            case SOUTH:
                var5 = -var0;
                break;
            case WEST:
                var3 = var0;
                break;
            case EAST:
                var3 = -var0;
                break;
            case UP:
                var4 = -var0;
                break;
            case DOWN:
                var4 = var0;
        }

        return var2.offset(var3, var4, var5);
    }

    public static void addMachineText(List<Component> var0, WorkableMultiblockMachine var1, Consumer<List<Component>> var2) {
        if (!var1.isRemote()) {
            Builder var3 = MultiblockDisplayText.builder(var0, var1.isFormed())
                .setWorkingStatus(var1.recipeLogic.isWorkingEnabled(), var1.recipeLogic.isActive());
            if (var1.isFormed()) {
                int var4 = 0;
                long var5;
                IParallelMachine var7;
                if (var1 instanceof IParallelMachine && (var7 = (IParallelMachine)var1).getParallel() > 0L) {
                    var5 = var7.getParallel();
                } else {
                    var5 = getHatchParallel(var1);
                }

                if (var1 instanceof IElectricMachine) {
                    IElectricMachine var12;
                    if (!((var12 = (IElectricMachine)var1).getEnergyContainer() instanceof DummyContainer)) {
                        var3.addEnergyUsageLine(var12.getEnergyContainer());
                    }

                    if (var12 instanceof ICrossRecipeMachine) {
                        ICrossRecipeMachine var8;
                        var4 = (var8 = (ICrossRecipeMachine)var12).getThread();
                    }
                }

                if (var1 instanceof ITieredMachine var13) {
                    var3.addEnergyTierLine(var13.getTier());
                }

                if (var1 instanceof IComputationContainerMachine var14) {
                    var3.addComputationUsageLine(var14.requestCWU(9223372036854775807L, true));
                }

                var3.addMachineModeLine(var1.getRecipeType(), var1.getAvailableRecipeTypes().length > 1);
                Assembly var15 = var1.getAssembly();
                StructureInfo var16;
                int var17;
                if ((var17 = (var16 = var1.getDefinition().getStructureInfo()) == null ? 0 : var16.optionalModules()) > 0) {
                    var3.addCustom(
                        var3x -> var0.add(
                            Component.translatable("gtocore.machine.modules_amount", new Object[]{var15.getOptionalFormed(), var17})
                                .withStyle(ChatFormatting.GRAY)
                        )
                    );
                }

                if (var4 > 1) {
                    MutableComponent var9 = Component.literal(String.valueOf(var4)).withStyle(ChatFormatting.DARK_AQUA);
                    MutableComponent var11 = Component.literal(FormattingUtil.formatNumbers(var5)).withStyle(ChatFormatting.DARK_PURPLE);
                    var3.addCustom(var1x -> var1x.add(Component.translatable("gtocore.machine.thread.0", new Object[]{var9}).withStyle(ChatFormatting.GRAY)));
                    var3.addCustom(var1x -> var1x.add(Component.translatable("gtocore.machine.thread.1", new Object[]{var11}).withStyle(ChatFormatting.GRAY)));
                    ICrossRecipeMachine var10;
                    if ((var10 = (ICrossRecipeMachine)var1).isIndependentThread()) {
                        var3.addCustom(
                            var0x -> var0x.add(
                                Component.translatable("gtocore.machine.independent_thread", new Object[]{Component.translatable("modernfix.option.enabled")})
                            )
                        );
                    }
                } else if (var5 > 1L) {
                    var3.addCustom(
                        var3x -> var0.add(
                            Component.translatable(
                                    "gtceu.multiblock.parallel",
                                    new Object[]{Component.literal(FormattingUtil.formatNumbers(var5)).withStyle(ChatFormatting.DARK_PURPLE)}
                                )
                                .withStyle(ChatFormatting.GRAY)
                        )
                    );
                }

                var3.addBatchModeLine(var1.isBatchEnabled(), Objects.requireNonNullElse(var1.recipeLogic.getLastRecipe(), GTRecipe.EMPTY).batchParallels);
                var3.addReasonLines(var1.recipeLogic);
                var3.addProgressLine(var1.recipeLogic.getProgress(), var1.recipeLogic.getMaxProgress(), var1.recipeLogic.getProgressPercent());
                var3.addCustom(var2);
                var3.addCustom(var1x -> var1.getDefinition().getAdditionalDisplay().accept(var1, var1x));
                var3.addCustom(
                    var2x -> {
                        if (var1.isFormed() && var1.isActive()) {
                            ICrossRecipeMachine var4x;
                            if (var1 instanceof ICrossRecipeMachine && !(var4x = (ICrossRecipeMachine)var1).getThreads().isEmpty()) {
                                IntHolder var3x = new IntHolder();
                                var4x.getThreads()
                                    .forEach(
                                        var3xx -> {
                                            var0.add(
                                                Component.translatable(
                                                    "gtocore.machine.text.thread", new Object[]{ICrossRecipeMachine.ㅤ࣯ࣩࣥ.ㅤࣦࣵࣥ(var3x, var3xx.ㅤ࣯ࣴ࣪())}
                                                )
                                            );
                                            var0.add(
                                                Component.translatable(
                                                    "gtceu.multiblock.progress",
                                                    new Object[]{
                                                        String.format(Locale.ROOT, "%.2f", var3xx.ㅤࣺ࣬ࣾ() / 20.0F),
                                                        String.format(Locale.ROOT, "%.2f", var3xx.ㅤࣦࣨࣻ() / 20.0F),
                                                        (int)(var3xx.ㅤࣦࣵࣥ() * 100.0)
                                                    }
                                                )
                                            );
                                            ㅤࣦࣵࣥ(var1, var3xx.ㅤ࣮࣭ࣺ(), var0);
                                            var3x.value++;
                                        }
                                    );
                                return;
                            }

                            ㅤࣦࣵࣥ(var1, var1.recipeLogic.getLastRecipe(), var0);
                        }
                    }
                );
            }
        }
    }

    public static void ㅤࣦࣵࣥ(IRecipeHandlerHolder var0, @Nullable GTRecipe var1, List<Component> var2) {
        if (var1 != null) {
            ContentList var3 = var1.itemInputs;
            ContentList var4 = var1.fluidInputs;
            if (!var3.isEmpty() || !var4.isEmpty()) {
                var2.add(Component.translatable("gtceu.io.import").append(":"));
                ㅤࣦࣵࣥ(var0, true, var2, var1, var3, var4);
            }

            var3 = var1.itemOutputs;
            var4 = var1.fluidOutputs;
            if (!var3.isEmpty() || !var4.isEmpty()) {
                var2.add(Component.translatable("gtceu.io.export").append(":"));
                ㅤࣦࣵࣥ(var0, false, var2, var1, var3, var4);
            }
        }
    }

    private static void ㅤࣦࣵࣥ(IRecipeHandlerHolder var0, boolean var1, List<Component> var2, GTRecipe var3, ContentList var4, ContentList var5) {
        double var6 = var3.duration / 20.0;

        for (int var8 = 0; var8 < var4.size(); var8++) {
            KeyIngredient var9 = var4.ingredient(var8);
            Component var10 = null;
            byte var11 = var9.kind();
            ItemStack[] var12;
            if (var1 && (var11 == 2 || var11 == 4) && (var12 = var9.getItems()).length > 1) {
                ItemStack[] var13 = var12;
                int var14 = var12.length;

                for (int var15 = 0; var15 < var14; var15++) {
                    ItemStack var16 = var13[var15];
                    if (var0.getItemAmount(true, new Item[]{var16.getItem()})[0] > 0L) {
                        var10 = var16.getHoverName();
                        break;
                    }
                }
            }

            if (var10 == null) {
                AEKey var23;
                if ((var23 = var9.displayKey()) == null) {
                    continue;
                }

                var10 = var23.getDisplayName();
            }

            int var24 = var4.chance(var8);
            long var25;
            double var27 = var25 = var3.inputAmount(var4, var8);
            if (var24 < 10000) {
                var25 = (var27 = var27 * ContentRoll.boostedChance(var3, var4, var8) / 10000.0) < 1.0 ? 1L : Math.round(var27);
            }

            if (var25 < var6) {
                String var18 = "gtceu.multiblock.output_line." + (var24 < 10000 ? "2" : "0");
                var2.add(Component.translatable(var18, new Object[]{var10, NumberUtils.formatLong(var25), NumberUtils.formatLong((long)(var6 / var27))}));
            } else {
                String var19 = "gtceu.multiblock.output_line." + (var24 < 10000 ? "3" : "1");
                var2.add(Component.translatable(var19, new Object[]{var10, NumberUtils.formatLong(var25), NumberUtils.formatLong((long)(var27 / var6))}));
            }
        }

        for (int var17 = 0; var17 < var5.size(); var17++) {
            AEKey var20;
            if ((var20 = var5.ingredient(var17).displayKey()) != null) {
                int var21 = var5.chance(var17);
                long var22;
                double var26 = var22 = var3.inputAmount(var5, var17);
                if (var21 < 10000) {
                    var22 = (var26 = var26 * ContentRoll.boostedChance(var3, var5, var17) / 10000.0) < 1.0 ? 1L : Math.round(var26);
                }

                if (var22 < var6) {
                    String var28 = "gtceu.multiblock.output_line." + (var21 < 10000 ? "2" : "0");
                    var2.add(
                        Component.translatable(
                            var28,
                            new Object[]{
                                var20.getDisplayName(), FluidUtils.getUnicodeMillibuckets(var22), FluidUtils.getUnicodeMillibuckets((long)(var6 / var26))
                            }
                        )
                    );
                } else {
                    String var29 = "gtceu.multiblock.output_line." + (var21 < 10000 ? "3" : "1");
                    var2.add(
                        Component.translatable(
                            var29,
                            new Object[]{
                                var20.getDisplayName(), FluidUtils.getUnicodeMillibuckets(var22), FluidUtils.getUnicodeMillibuckets((long)(var26 / var6))
                            }
                        )
                    );
                }
            }
        }
    }

    public static void ㅤࣦࣵࣥ(List<Component> var0, IRecipeLogicMachine var1) {
        GTRecipeType var2;
        if ((var2 = var1.getRecipeType()) != GTRecipeTypes.DUMMY_RECIPES) {
            var0.add(
                Component.translatable("gtceu.gui.machinemode", new Object[]{Component.translatable(var2.registryName.toLanguageKey())})
                    .withStyle(ChatFormatting.AQUA)
            );
        }
    }

    public static long getHatchParallel(MetaMachine var0) {
        IWorkableMultiController var1;
        IParallelHatch var2;
        return var0 instanceof IWorkableMultiController && (var1 = (IWorkableMultiController)var0).isFormed() && (var2 = var1.getParallelHatch()) != null
            ? Math.max(1L, var2.getCurrentParallel())
            : 1L;
    }

    public static void attachStructureCheckConfigurators(ConfiguratorPanel var0, IMultiController var1) {
        var0.attachConfigurators(
            new IFancyConfigurator[]{
                new ButtonConfigurator(GTOGuiTextures.STRUCTURE_CHECK_ON, var1x -> {
                        if (!var1x.isRemote) {
                            ㅤࣦࣵࣥ(var1);
                        }
                    })
                    .setTooltips(
                        List.of(Component.translatable("gtocore.machine.structure_check"), Component.translatable("gtocore.machine.structure_check.click"))
                    )
                    .setBusy(
                        () -> !var1.isFormed() && var1.getWaitingTime() <= 0,
                        List.of(Component.translatable("gtocore.machine.structure_check"), Component.translatable("gtocore.machine.structure_check.checking"))
                    )
            }
        );
    }

    public static void ㅤࣦࣵࣥ(IMultiController var0) {
        var0.setWaitingTime(0);
        if (var0.isFormed()) {
            MultiblockState var1 = var0.getMultiblockState();
            ReferenceOpenHashSet var2 = new ReferenceOpenHashSet(var0.getAssembly().getParts());
            LongOpenHashSet var3 = new LongOpenHashSet();
            var1.forEachStructurePos(var3::add);
            if (var0.checkPatternWithLock() && var2.equals(var0.getAssembly().getParts())) {
                LongOpenHashSet var4 = new LongOpenHashSet(var3.size());
                var1.forEachStructurePos(var4::add);
                if (var4.equals(var3)) {
                    return;
                }
            }

            var0.requestCheck();
        }
    }
}
