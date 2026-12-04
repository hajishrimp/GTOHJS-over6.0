package com.gtolib.api.machine.feature.multiblock;

import com.gregtechceu.gtceu.api.machine.feature.IInteractedMachine;
import com.gregtechceu.gtceu.api.machine.feature.IOverclockMachine;
import com.gregtechceu.gtceu.api.recipe.GTRecipe;
import com.gregtechceu.gtceu.api.recipe.handler.RecipeHandlerUnit;
import com.gregtechceu.gtceu.api.recipe.modifier.ParallelLogic;
import com.gregtechceu.gtceu.api.recipe.modifier.RecipeModifier;
import com.gregtechceu.gtceu.api.tooltip.ElectricText;
import com.gtocore.common.data.GTOItems;
import com.gtocore.config.GTORules;
import com.gtolib.api.machine.feature.ICustomElectricMachine;
import com.gtolib.api.machine.feature.IPowerAmplifierMachine;
import com.gtolib.api.machine.trait.CrossRecipeTrait;
import com.gtolib.api.recipe.RecipeBuilder;
import com.gtolib.api.wireless.energy.EnergyPort;
import com.gtolib.api.wireless.energy.PortKind;
import com.gtolib.utils.MathUtil;
import java.math.BigInteger;
import java.util.Iterator;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import org.jetbrains.annotations.MustBeInvokedByOverriders;
import org.jetbrains.annotations.NotNull;

public interface ICrossRecipeElectricMachine extends IInteractedMachine, IOverclockMachine, ICustomElectricMachine, IPowerAmplifierMachine, ICrossRecipeMachine {
    @Override
    default EnergyPort getWirelessPort() {
        CrossRecipeTrait var1;
        return (var1 = this.getCrossRecipeTrait()).ㅤࣲࣦࣻ == null ? null : var1.ㅤࣲࣦࣻ.ㅤࣦࣵࣥ();
    }

    @Override
    default long getOverclockMaxUnit() {
        return this.getOverclockVoltage();
    }

    @Override
    default long getRecipeUnit(GTRecipe var1) {
        return var1.eut;
    }

    @Override
    default void setRecipeUnit(long var1, RecipeBuilder var3) {
        var3.EUt(var1 == 0L ? 1L : var1);
    }

    default InteractionResult onUse(BlockState var1, Level var2, BlockPos var3, Player var4, InteractionHand var5, BlockHitResult var6) {
        if (this.isActivated() && var4.getItemInHand(var5).is(GTOItems.TIME_TWISTER.asItem())) {
            long var7 = 0L;

            for (ICrossRecipeMachine.ㅤ࣯ࣩࣥ var10 : this.getThreads()) {
                var7 += (var10.ㅤࣦࣨࣻ - var10.ㅤࣺ࣬ࣾ) / 2;
            }

            BigInteger var12 = BigInteger.valueOf(MathUtil.saturatedCast(this.getTotalEu()))
                .multiply(BigInteger.valueOf(var7))
                .multiply(BigInteger.valueOf(GTORules.TIME_TWISTER_ENERGY.ㅤࣦࣵࣥ()));
            if (!var2.isClientSide() && EnergyPort.forPlayer(PortKind.TIME_TWISTER, var4).ㅤࣺ࣬ࣾ(var12, 0, 0).ㅤࣦࣵࣥ()) {
                Iterator var13 = this.getThreads().iterator();

                while (var13.hasNext()) {
                    ICrossRecipeMachine.ㅤ࣯ࣩࣥ var11;
                    ICrossRecipeMachine.ㅤ࣯ࣩࣥ var10000 = var11 = (ICrossRecipeMachine.ㅤ࣯ࣩࣥ)var13.next();
                    var10000.ㅤࣺ࣬ࣾ = var10000.ㅤࣺ࣬ࣾ + (var11.ㅤࣦࣨࣻ - var11.ㅤࣺ࣬ࣾ) / 2;
                }

                var4.displayClientMessage(
                    Component.translatable("gtocore.item.time_twister.consumed_eu", new Object[]{ElectricText.energyExact(var12), var7}), true
                );
                return InteractionResult.SUCCESS;
            }
        }

        return super.onUse(var1, var2, var3, var4, var5, var6);
    }

    @Override
    default boolean isActivated() {
        return !this.getThreads().isEmpty();
    }

    @Override
    default double getTotalEu() {
        double var1 = 0.0;

        for (ICrossRecipeMachine.ㅤ࣯ࣩࣥ var4 : this.getThreads()) {
            var1 += (double)var4.ㅤ࣯ࣴ࣪ * var4.ㅤ࣮࣭ࣺ.eut;
        }

        return var1;
    }

    @MustBeInvokedByOverriders
    @Override
    default GTRecipe getRealRecipe(RecipeHandlerUnit var1, @NotNull GTRecipe var2) {
        long var3;
        if ((var3 = ParallelLogic.getMaxContentParallelAmount(this, var1, var2, 9007199254740991L)) == 0L) {
            return null;
        }

        var2.contentParallel = var3;
        CrossRecipeTrait var5;
        (var5 = this.getCrossRecipeTrait()).ㅤ࣯ࣴ࣪ = 1;
        double var6 = this.getOverclockFactor();
        long var8 = this.getOverclockVoltage();
        double var10 = this.gtolib$getPowerAmplifierEnergyMultiplier();
        double var12 = this.gtolib$getPowerAmplifierDurationMultiplier();
        if (var6 < 0.25) {
            overclocking(var2, var8, (long)(var2.eut * var10), var2.duration * var12, var6, this.getOverclockLimit(), this.getOverclockCountLimit());
            if (var5.ㅤࣥࣼࣷ) {
                this.parallelSingle(var5, var2, var8);
            } else {
                this.parallel(var5, var2, var8);
            }
        } else {
            if (var5.ㅤࣥࣼࣷ) {
                this.parallelSingle(var5, var2, var8);
            } else {
                this.parallel(var5, var2, var8);
            }

            overclocking(var2, var8, (long)(var2.eut * var10), var2.duration * var12, var6, this.getOverclockLimit(), this.getOverclockCountLimit());
        }

        long var14;
        if ((var14 = var3 / var5.ㅤࣦࣨࣻ) > 1L) {
            long var16 = 1L;
            long var18 = var2.eut;

            long var20;
            long var22;
            for (var24 = 0; (var20 = var18 << 2) <= var8 && var20 >= 0L && (var22 = var16 << 1) <= var14; var24++) {
                var16 = var22;
                var18 = var20;
            }

            var2.eut = var18;
            var2.ocLevel += var24;
            if (this.isBatchEnabled()) {
                return RecipeModifier.batchProcessing(this, var1, var2, var14, var16);
            }

            var2.modifier(var16, false);
            var2.batchParallels = var16;
        }

        return var2;
    }

    private static void overclocking(GTRecipe var0, long var1, long var3, double var5, double var7, int var9, int var10) {
        if (var5 > 1.0) {
            int var11;
            long var12;
            double var14;
            for (var11 = 0; var11 < var10 && (var12 = var3 << 2) <= var1 && var12 >= 0L && !((var14 = var5 * var7) < var9); var11++) {
                var5 = var14;
                var3 = var12;
            }

            var0.ocLevel = var11;
            var0.duration = (int)var5;
        } else {
            var0.duration = 1;
        }

        var0.eut = var3;
    }

    private void parallelSingle(CrossRecipeTrait var1, GTRecipe var2, long var3) {
        long var5;
        if ((var5 = Math.min(var2.contentParallel, this.getParallel())) > 1L) {
            long var7 = var2.eut;
            if (var2.eut > 0L) {
                if ((var5 = Math.min(var5, var3 / var7)) > 1L) {
                    var2.modifier(var5, true);
                }
            } else {
                var2.modifier(var5, false);
            }
        }

        var1.ㅤࣦࣨࣻ = var2.parallels;
    }

    private void parallel(CrossRecipeTrait var1, GTRecipe var2, long var3) {
        boolean var5 = var1.ㅤࣹࣳࣷ;
        long var6;
        if ((var6 = Math.min(var2.contentParallel, !var5 && !this.isRepeatedRecipes() ? var1.ㅤ࣮࣭ࣺ : var1.ㅤࣺ࣬ࣾ)) > 1L) {
            long var8 = var2.eut;
            if (var2.eut > 0L) {
                long var10 = var3 / var8;
                if (var5) {
                    if (var10 < var1.ㅤ࣮࣭ࣺ) {
                        var6 = Math.min(var6, var10 * var1.ㅤࣱࣳࣥ);
                    } else {
                        var10 = var1.ㅤ࣮࣭ࣺ;
                    }

                    if (var6 > var10) {
                        var1.ㅤ࣯ࣴ࣪ = (int)Math.ceil((double)var6 / var10);
                        var2.eut = var8 * var10;
                    } else {
                        var1.ㅤ࣯ࣴ࣪ = 1;
                        var2.eut = var8 * var6;
                    }
                } else {
                    var6 = Math.min(var6, var10);
                    var2.eut = var8 * var6;
                }

                if (var6 > 1L) {
                    var2.modifier(var6, false);
                }
            } else {
                var2.modifier(var6, false);
            }
        }

        var1.ㅤࣦࣨࣻ = var2.parallels;
    }
}
