package com.gtolib;

import appeng.api.stacks.AEFluidKey;
import appeng.api.stacks.AEItemKey;
import appeng.api.stacks.AEKey;
import com.gregtechceu.gtceu.api.capability.IControllable;
import com.gregtechceu.gtceu.api.capability.IWorkable;
import com.gregtechceu.gtceu.api.machine.MetaMachine;
import com.gregtechceu.gtceu.api.machine.feature.IRecipeLogicMachine;
import com.gregtechceu.gtceu.api.machine.feature.multiblock.IMultiController;
import com.gregtechceu.gtceu.api.machine.trait.RecipeLogic;
import com.gregtechceu.gtceu.api.recipe.GTRecipe;
import com.gregtechceu.gtceu.api.recipe.GTRecipeType;
import com.gregtechceu.gtceu.api.recipe.content.ContentList;
import com.gregtechceu.gtceu.api.recipe.content.ContentRoll;
import com.gregtechceu.gtceu.common.data.GTRecipeTypes;
import com.gregtechceu.gtceu.uipro.Level;
import com.gregtechceu.gtceu.uiwidgets.icon.IdleReasonInfo;
import com.gregtechceu.gtceu.uiwidgets.multiblock.MultiblockPage;
import com.gregtechceu.gtceu.uiwidgets.recipe.RecipeIOList;
import com.gregtechceu.gtceu.utils.FormattingUtil;
import com.gtocore.integration.jade.provider.RecipeLogicProvider;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Collections;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import org.jetbrains.annotations.Nullable;

public final class ㅤࣰࣶࣾ {
    static final Component ㅤࣦࣵࣥ = Component.translatable("gtocore.monitor.value.no_recipe").withStyle(ChatFormatting.GRAY);
    static final Component ㅤࣺ࣬ࣾ = Component.translatable("gtocore.monitor.value.no_recipe_logic").withStyle(ChatFormatting.GRAY);
    static final Component ㅤ࣮࣭ࣺ = Component.translatable("gtocore.monitor.value.running").withStyle(ChatFormatting.GREEN);
    static final Component ㅤࣦࣨࣻ = Component.translatable("gtocore.monitor.value.idle").withStyle(ChatFormatting.GRAY);
    static final Component ㅤ࣯ࣴ࣪ = Component.translatable("gtocore.monitor.value.paused").withStyle(ChatFormatting.RED);
    private static final Component ㅤࣱࣳࣥ = Component.translatable("gtocore.monitor.value.no_energy_use").withStyle(ChatFormatting.GRAY);

    private ㅤࣰࣶࣾ() {
    }

    @Nullable
    static RecipeLogic ㅤࣦࣵࣥ(MetaMachine var0) {
        IRecipeLogicMachine var1;
        return var0 instanceof IRecipeLogicMachine ? (var1 = (IRecipeLogicMachine)var0).getRecipeLogic() : null;
    }

    @Nullable
    private static GTRecipe ㅤ࣮࣭ࣺ(RecipeLogic var0) {
        return var0.isIdle() ? null : var0.getLastRecipe();
    }

    static Component ㅤࣦࣵࣥ(MetaMachine var0, @Nullable IControllable var1) {
        IMultiController var2;
        if (var0 instanceof IMultiController && !(var2 = (IMultiController)var0).isFormed()) {
            return MultiblockPage.STATE_UNFORMED.copy().withStyle(ChatFormatting.RED);
        }

        if (var1 != null && !var1.isWorkingEnabled()) {
            return ㅤ࣯ࣴ࣪;
        }

        RecipeLogic var6;
        if ((var6 = ㅤࣦࣵࣥ(var0)) == null) {
            IWorkable var4;
            return var0 instanceof IWorkable && (var4 = (IWorkable)var0).isActive() ? ㅤ࣮࣭ࣺ : ㅤࣦࣨࣻ;
        }

        if (var6.isWorking()) {
            return ㅤ࣮࣭ࣺ;
        }

        Component var3 = IdleReasonInfo.reasonOf(var6);
        int var5;
        return (var5 = var6.getStatus()) != 2 && IdleReasonInfo.isNone(var3) ? ㅤࣦࣨࣻ : IdleReasonInfo.headline(var5, var3);
    }

    @Nullable
    public static Component ㅤࣺ࣬ࣾ(MetaMachine var0, @Nullable IControllable var1) {
        IMultiController var2;
        if (var0 instanceof IMultiController && !(var2 = (IMultiController)var0).isFormed()) {
            return MultiblockPage.STATE_UNFORMED.copy().withStyle(ChatFormatting.RED);
        } else if (var1 != null && !var1.isWorkingEnabled()) {
            return null;
        } else {
            RecipeLogic var5;
            if ((var5 = ㅤࣦࣵࣥ(var0)) != null && !var5.isWorking()) {
                Component var3 = IdleReasonInfo.reasonOf(var5);
                int var4;
                return IdleReasonInfo.level(var4 = var5.getStatus(), var3) == Level.NORMAL ? null : IdleReasonInfo.headline(var4, var3);
            } else {
                return null;
            }
        }
    }

    static ㅤ࣬ࣷࣾ.ㅤࣩࣻࣤ ㅤࣦࣵࣥ(RecipeLogic var0) {
        GTRecipe var1 = ㅤ࣮࣭ࣺ(var0);
        int var2 = var0.getMaxProgress();
        if (var1 != null && var2 > 0) {
            float var3 = Math.min(1.0F, Math.max(0.0F, (float)var0.progress / var2));
            return new ㅤ࣬ࣷࣾ.ㅤࣩࣻࣤ(var3, Component.translatable("gtocore.monitor.value.recipe_progress", new Object[]{ㅤࣦࣵࣥ(var0.progress), ㅤࣦࣵࣥ(var2)}));
        } else {
            return new ㅤ࣬ࣷࣾ.ㅤࣩࣻࣤ(0.0F, ㅤࣦࣵࣥ);
        }
    }

    private static String ㅤࣦࣵࣥ(int var0) {
        return FormattingUtil.formatNumbers(var0 / 20.0);
    }

    static ㅤ࣬ࣷࣾ.ㅤ࣮ࣤ࣪ ㅤࣦࣵࣥ(IRecipeLogicMachine var0) {
        GTRecipeType var1;
        return (var1 = var0.getRecipeType()) != null && var1 != GTRecipeTypes.DUMMY_RECIPES
            ? new ㅤ࣬ࣷࣾ.ㅤ࣮ࣤ࣪(Component.translatable(var1.registryName.toLanguageKey()), null)
            : new ㅤ࣬ࣷࣾ.ㅤ࣮ࣤ࣪(ㅤࣦࣵࣥ, null);
    }

    static ㅤ࣬ࣷࣾ.ㅤ࣮ࣤ࣪ ㅤࣺ࣬ࣾ(RecipeLogic var0) {
        GTRecipe var5;
        if ((var5 = ㅤ࣮࣭ࣺ(var0)) == null) {
            return new ㅤ࣬ࣷࣾ.ㅤ࣮ࣤ࣪(ㅤࣦࣵࣥ, null);
        } else {
            long var1 = var5.getInputEUt();
            long var3 = var5.getOutputEUt();
            if (var1 > 0L) {
                return new ㅤ࣬ࣷࣾ.ㅤ࣮ࣤ࣪(ㅤࣩ࣯ࣴ.ㅤࣦࣵࣥ("gtocore.monitor.label.energy_use", RecipeLogicProvider.energyRate(var1)), null);
            } else {
                return var3 > 0L
                    ? new ㅤ࣬ࣷࣾ.ㅤ࣮ࣤ࣪(ㅤࣩ࣯ࣴ.ㅤࣦࣵࣥ("gtocore.monitor.label.energy_output", RecipeLogicProvider.energyRate(var3)), null)
                    : new ㅤ࣬ࣷࣾ.ㅤ࣮ࣤ࣪(ㅤࣱࣳࣥ, null);
            }
        }
    }

    static ㅤ࣬ࣷࣾ.ㅤ࣯࣬ࣾ ㅤࣦࣵࣥ(RecipeLogic var0, boolean var1) {
        GTRecipe var3;
        if ((var3 = ㅤ࣮࣭ࣺ(var0)) == null) {
            return new ㅤ࣬ࣷࣾ.ㅤ࣯࣬ࣾ(Collections.emptyList(), ㅤࣦࣵࣥ);
        }

        ArrayList var2;
        ㅤࣦࣵࣥ(var2 = new ArrayList(), var3, var1 ? var3.itemOutputs : var3.itemInputs, false);
        ㅤࣦࣵࣥ(var2, var3, var1 ? var3.fluidOutputs : var3.fluidInputs, true);
        return new ㅤ࣬ࣷࣾ.ㅤ࣯࣬ࣾ(var2, Component.translatable("gtceu.gui.recipe_io.none").withStyle(ChatFormatting.GRAY));
    }

    private static void ㅤࣦࣵࣥ(ArrayList<ㅤ࣬ࣷࣾ.ㅤࣣࣵࣼ> var0, GTRecipe var1, ContentList var2, boolean var3) {
        for (int var4 = 0; var4 < var2.size() && var0.size() < 24; var4++) {
            AEKey var5 = var2.ingredient(var4).displayKey();
            if (var3 ? var5 instanceof AEFluidKey : var5 instanceof AEItemKey) {
                long var6 = var2.effective(var4, var1.scale);
                int var8;
                if ((var8 = ContentRoll.boostedChance(var1, var2, var4)) <= 0) {
                    var0.add(new ㅤ࣬ࣷࣾ.ㅤࣣࣵࣼ(var5.getDisplayName(), RecipeIOList.NOT_CONSUMED, 0, (byte)1, var5));
                } else {
                    double var9 = var8 >= 10000 ? var6 : (double)var6 * var8 / 10000.0;
                    String var13;
                    String var14 = (var13 = var8 < 10000 ? "\u2248" : "")
                        + FormattingUtil.formatNumberReadable(var9, var3, FormattingUtil.DECIMAL_FORMAT_1F, var3 ? "B" : null);
                    double var11;
                    DecimalFormat var7 = (var11 = var1.duration <= 0 ? 0.0 : var9 * 20.0 / var1.duration) > 0.0 && var11 < 1.0
                        ? FormattingUtil.DECIMAL_FORMAT_2F
                        : FormattingUtil.DECIMAL_FORMAT_1F;
                    MutableComponent var15 = Component.translatable(
                            "gtceu.gui.recipe_io.per_second", new Object[]{FormattingUtil.formatNumberReadable(var11, var3, var7, var3 ? "B" : null)}
                        )
                        .withStyle(ChatFormatting.GRAY);
                    var0.add(new ㅤ࣬ࣷࣾ.ㅤࣣࣵࣼ(var5.getDisplayName(), Component.literal(var14 + "  ").append(var15), 0, (byte)0, var5));
                }
            }
        }
    }
}
