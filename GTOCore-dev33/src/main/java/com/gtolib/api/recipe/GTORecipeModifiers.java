package com.gtolib.api.recipe;

import com.gregtechceu.gtceu.api.capability.IParallelHatch;
import com.gregtechceu.gtceu.api.machine.SimpleGeneratorMachine;
import com.gregtechceu.gtceu.api.machine.feature.IOverclockMachine;
import com.gregtechceu.gtceu.api.machine.feature.multiblock.ICoilMachine;
import com.gregtechceu.gtceu.api.machine.feature.multiblock.IWorkableMultiController;
import com.gregtechceu.gtceu.api.recipe.GTRecipe;
import com.gregtechceu.gtceu.api.recipe.content.ContentList;
import com.gregtechceu.gtceu.api.recipe.content.ContentList.Builder;
import com.gregtechceu.gtceu.api.recipe.handler.IRecipeHandlerHolder;
import com.gregtechceu.gtceu.api.recipe.handler.RecipeHandlerUnit;
import com.gregtechceu.gtceu.api.recipe.modifier.ParallelLogic;
import com.gregtechceu.gtceu.api.recipe.modifier.RecipeModifier;
import com.gregtechceu.gtceu.api.recipe.modifier.RecipeModifierList;
import com.gtocore.api.research.techtree.TechTreeSavedData;
import com.gtocore.data.techtree.MachinesNode;
import com.gtolib.api.annotation.DataGeneratorScanned;
import com.gtolib.api.annotation.language.RegisterLanguage;
import com.gtolib.api.machine.feature.IPowerAmplifierMachine;
import com.gtolib.api.machine.feature.IUpgradeMachine;
import com.gtolib.api.machine.feature.multiblock.IParallelMachine;
import com.gtolib.api.machine.mana.feature.IManaContainerMachine;
import com.gtolib.api.recipe.extension.MANATRecipeExtension;
import com.gtolib.utils.GTOUtils;
import java.util.UUID;
import lombok.Generated;
import net.minecraft.network.chat.Component;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@DataGeneratorScanned
public final class GTORecipeModifiers {
    public static RecipeModifier ㅤࣦࣵࣥ = IUpgradeMachine::recipeModifier;
    public static RecipeModifier ㅤࣺ࣬ࣾ = IPowerAmplifierMachine::recipeModifier;
    public static RecipeModifier ㅤ࣮࣭ࣺ = GTORecipeModifiers::parallel;
    public static RecipeModifier ㅤࣦࣨࣻ = GTORecipeModifiers::ㅤࣺ࣬ࣾ;
    public static RecipeModifier ㅤ࣯ࣴ࣪ = new RecipeModifierList(new RecipeModifier[]{ㅤ࣮࣭ࣺ, ㅤࣦࣨࣻ});
    public static RecipeModifier ㅤࣱࣳࣥ = new RecipeModifierList(new RecipeModifier[]{ㅤ࣮࣭ࣺ, RecipeModifier.OVERCLOCKING});
    public static RecipeModifier ㅤࣥࣼࣷ = new RecipeModifierList(new RecipeModifier[]{ㅤ࣮࣭ࣺ, RecipeModifier.PERFECT_OVERCLOCKING});
    public static RecipeModifier UPGRADE_OVERCLOCK = new RecipeModifierList(new RecipeModifier[]{ㅤࣦࣵࣥ, ㅤࣺ࣬ࣾ, RecipeModifier.OVERCLOCKING});
    public static RecipeModifier ㅤࣲ࣯ࣣ = new RecipeModifierList(new RecipeModifier[]{ㅤࣦࣵࣥ, ㅤࣺ࣬ࣾ, RecipeModifier.PERFECT_OVERCLOCKING});
    public static RecipeModifier UPGRADE_CRACKER_OVERCLOCK = new RecipeModifierList(new RecipeModifier[]{ㅤࣦࣵࣥ, ㅤࣺ࣬ࣾ, RecipeModifier.CRACKER_OVERCLOCK});
    public static RecipeModifier UPGRADE_PYROLYSE_OVEN_OVERCLOCK = new RecipeModifierList(
        new RecipeModifier[]{ㅤࣦࣵࣥ, ㅤࣺ࣬ࣾ, RecipeModifier.PYROLYSE_OVEN_OVERCLOCK}
    );
    public static RecipeModifier UPGRADE_EBF_OVERCLOCK = new RecipeModifierList(new RecipeModifier[]{ㅤࣦࣵࣥ, ㅤࣺ࣬ࣾ, RecipeModifier.EBF_OVERCLOCK});
    public static RecipeModifier UPGRADE_MULTI_SMELTER_OVERCLOCK = new RecipeModifierList(
        new RecipeModifier[]{ㅤࣦࣵࣥ, ㅤࣺ࣬ࣾ, RecipeModifier.MULTI_SMELTER_OVERCLOCK}
    );
    public static RecipeModifier UPGRADE_PARALLELIZABLE_OVERCLOCK = new RecipeModifierList(new RecipeModifier[]{ㅤࣦࣵࣥ, ㅤࣺ࣬ࣾ, ㅤ࣮࣭ࣺ, RecipeModifier.OVERCLOCKING});
    public static RecipeModifier ㅤࣲࣶࣥ = new RecipeModifierList(new RecipeModifier[]{ㅤࣦࣵࣥ, ㅤࣺ࣬ࣾ, ㅤ࣮࣭ࣺ, RecipeModifier.PERFECT_OVERCLOCKING});
    public static RecipeModifier ㅤࣩࣴࣻ = new RecipeModifierList(new RecipeModifier[]{ㅤࣦࣵࣥ, ㅤࣺ࣬ࣾ, ㅤ࣮࣭ࣺ, RecipeModifier.overclocking(0.5, 0.8, 0.6)});
    public static RecipeModifier ㅤ࣮ࣽࣨ = (var0, var1, var2) -> {
        if (var0 instanceof SimpleGeneratorMachine var3) {
            long var4;
            if ((var4 = var2.getOutputEUt()) > 0L) {
                if ((var2 = ParallelLogic.accurateParallel(var0, var1, var2, var3.getOverclockVoltage() / var4)) == null) {
                    return null;
                }

                var2.duration = var2.duration * GTOUtils.getGeneratorEfficiency(var2.definition.recipeType, var3.getTier()) / 100;
                return var2.duration <= 0 ? null : var2;
            } else {
                return var2;
            }
        } else {
            return null;
        }
    };
    @RegisterLanguage(
        key = "gtocore.recipe.modifier.magneto_resonance_boost",
        cn = "\u53ef\u901a\u8fc7\u78c1\u5171\u632f\u7535\u8def\u5347\u7ea7\u63d0\u5347\u4ea7\u91cf",
        en = "Can be boosted by Magneto Resonance Circuit Upgrade"
    )
    public static final RecipeModifier ㅤࣹ࣪ࣵ = new RecipeModifier() {
        public GTRecipe applyModifier(IRecipeHandlerHolder var1, @NotNull RecipeHandlerUnit var2, @NotNull GTRecipe var3) {
            UUID var4 = var1.self().getOwnerUUID();
            ContentList var5 = var3.itemOutputs;
            if (!var3.itemOutputs.isEmpty() && TechTreeSavedData.isUnlocked(var4, MachinesNode.MagnetoResonaticCircuitUpgrade)) {
                var3.itemOutputs = new Builder(1).add(var5.ingredient(0), var5.amount(0) + 1L, var5.chance(0), var5.boost(0)).build();
            }

            return var3;
        }

        public Component getTooltips() {
            return Component.translatable("gtocore.recipe.modifier.magneto_resonance_boost");
        }
    };

    public static RecipeModifier coilReductionOverclock(double var0) {
        return (var2, var3, var4) -> {
            if (var2 instanceof ICoilMachine var5) {
                GTRecipe var6;
                return (var6 = parallel(var2, var3, var4)) == null
                    ? null
                    : RecipeModifier.overclocking(var2, var3, var6, false, 1.0 - var5.getCoilTier() * 0.05, 1.0 - var5.getCoilTier() * 0.05, var0);
            } else {
                return null;
            }
        };
    }

    @Nullable
    public static GTRecipe parallel(IRecipeHandlerHolder var0, RecipeHandlerUnit var1, GTRecipe var2) {
        long var5;
        if (var0 instanceof IParallelMachine) {
            IParallelMachine var3;
            var5 = (var3 = (IParallelMachine)var0).getParallel();
        } else if (var0 instanceof IWorkableMultiController) {
            IWorkableMultiController var6;
            IParallelHatch var7;
            var5 = (var7 = (var6 = (IWorkableMultiController)var0).getParallelHatch()) == null ? 1L : var7.getCurrentParallel();
        } else {
            var5 = 1L;
        }

        return ParallelLogic.accurateParallel(var0, var1, var2, var5);
    }

    @Nullable
    public static GTRecipe externalEnergyOverclocking(
        IRecipeHandlerHolder var0, RecipeHandlerUnit var1, GTRecipe var2, long var3, long var5, boolean var7, double var8, double var10
    ) {
        IOverclockMachine var13;
        IOverclockMachine var12 = var0 instanceof IOverclockMachine ? (var13 = (IOverclockMachine)var0) : null;
        IWorkableMultiController var14;
        return RecipeModifier.overclocking(
            var0,
            var1,
            var2,
            var0 instanceof IWorkableMultiController && (var14 = (IWorkableMultiController)var0).isBatchEnabled(),
            var12 == null ? 5 : var12.getOverclockLimit(),
            var12 == null ? 30 : var12.getOverclockCountLimit(),
            var3,
            (long)(var5 * var8),
            false,
            var10,
            var7 ? 0.25 : 0.5
        );
    }

    @Nullable
    public static GTRecipe fuelDecayGeneratorOverclocking(IRecipeHandlerHolder var0, RecipeHandlerUnit var1, GTRecipe var2, int var3, int var4) {
        if (var0 instanceof IOverclockMachine var5) {
            long var6;
            if ((var6 = var2.getOutputEUt()) <= 0L) {
                return var2;
            }

            long var8 = 0L;
            long var10 = 1L;
            double var12;
            if ((var12 = var2.duration) > 0.0) {
                long var14 = var5.getOverclockVoltage();
                int var16 = var5.getOverclockLimit();
                int var27 = var5.getOverclockCountLimit();

                int var17;
                long var19;
                for (var17 = 0; var17 < var27 && (var19 = var6 << 2) <= var14 && var19 >= 0L; var17++) {
                    int var18 = var3 + var17 / var4;
                    double var21;
                    if ((var21 = var12 / var18) < var16) {
                        if (var8 == 0L && (var8 = ParallelLogic.getRemainingMaxParallelAmount(var0, var1, var2)) == 0L) {
                            return null;
                        }

                        long var23;
                        if ((var23 = var10 * var18) > var8) {
                            long var25;
                            if ((var25 = RecipeModifier.compensationTarget(var6, var14, var10, var8)) > var10) {
                                var6 = RecipeModifier.scaleCompensationCost(var6, var10, var25);
                                var10 = var25;
                            }
                            break;
                        }

                        var10 = var23;
                    } else {
                        var12 = var21;
                    }

                    var6 = var19;
                }

                var2.ocLevel = var17;
                var2.duration = Math.max(1, (int)var12);
            } else {
                var2.duration = 1;
            }

            var2.eut = -var6;
            if (var10 > 1L) {
                var2.modifier(var10, false);
                var2.batchParallels = var10;
            }

            return var2;
        } else {
            return var2;
        }
    }

    @Nullable
    public static GTRecipe ㅤࣺ࣬ࣾ(IRecipeHandlerHolder var0, RecipeHandlerUnit var1, @Nullable GTRecipe var2) {
        return var0 instanceof IManaContainerMachine var3 ? manaOverclocking(var0, var1, var2, var3.getManaContainer().getMaxIORate()) : var2;
    }

    private static long ㅤࣦࣵࣥ(long var0, long var2, long var4) {
        long var6 = var4 / var2;
        long var8 = var4 % var2;
        long var10 = var0 * var6;
        if (var8 != 0L) {
            var10 += var0 <= 9223372036854775807L / var8 ? Math.ceilDiv(var0 * var8, var2) : Math.ceilDiv(var0, var2) * var8;
        }

        return var10;
    }

    @Nullable
    public static GTRecipe manaOverclocking(IRecipeHandlerHolder var0, RecipeHandlerUnit var1, @Nullable GTRecipe var2, long var3) {
        if (var2 != null) {
            long var5 = 0L;
            long var7 = 1L;
            int var9 = var2.duration;
            if (var2.duration <= 0) {
                var2.duration = 1;
            } else {
                long var10 = MANATRecipeExtension.getMANAt(var2);
                IOverclockMachine var12;
                IOverclockMachine var13;
                int var22 = (var12 = var0 instanceof IOverclockMachine ? (var13 = (IOverclockMachine)var0) : null) == null ? 5 : var12.getOverclockLimit();
                int var21 = var12 == null ? 30 : var12.getOverclockCountLimit();

                int var14;
                long var16;
                for (var14 = 0; var14 < var21 && (var16 = var10 << 2) <= var3 && var16 >= 0L; var14++) {
                    int var15;
                    if ((var15 = var9 >> 2) < var22) {
                        if (var5 == 0L && (var5 = ParallelLogic.getRemainingMaxParallelAmount(var0, var1, var2)) == 0L) {
                            return null;
                        }

                        long var18;
                        if ((var18 = var7 << 1) > var5) {
                            if (var5 > var7) {
                                var10 = ㅤࣦࣵࣥ(var10, var7, var5);
                                var7 = var5;
                            }
                            break;
                        }

                        var7 = var18;
                    } else {
                        var9 = var15;
                    }

                    var10 = var16;
                }

                var2.ocLevel = var14 / 2;
                var2.duration = Math.max(1, var9);
                MANATRecipeExtension.setMANAt(var2, var10);
            }

            IWorkableMultiController var20;
            if (var0 instanceof IWorkableMultiController && (var20 = (IWorkableMultiController)var0).isBatchEnabled()) {
                return RecipeModifier.batchProcessing(var0, var1, var2, var5, var7);
            }

            if (var7 > 1L) {
                var2.modifier(var7, false);
                var2.batchParallels = var7;
            }
        }

        return var2;
    }

    @Generated
    private GTORecipeModifiers() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }
}
