package com.gtolib.api.machine.feature;

import com.gregtechceu.gtceu.api.GTValues;
import com.gregtechceu.gtceu.api.capability.IControllable;
import com.gregtechceu.gtceu.api.machine.feature.IElectricMachine;
import com.gregtechceu.gtceu.api.machine.feature.ITieredMachine;
import com.gregtechceu.gtceu.api.machine.feature.multiblock.IMufflerMachine;
import com.gregtechceu.gtceu.api.machine.feature.multiblock.IWorkableMultiController;
import com.gregtechceu.gtceu.api.machine.multiblock.MultiblockControllerMachine;
import com.gregtechceu.gtceu.api.recipe.GTRecipe;
import com.gregtechceu.gtceu.api.recipe.handler.RecipeHandlerUnit;
import com.gregtechceu.gtceu.api.registry.registrate.MultiblockMachineBuilder.MufflerProductionGenerator;
import com.gtocore.common.data.GTOItems;
import com.gtocore.common.item.ItemMap;
import com.gtocore.config.GTOConfig;
import com.gtocore.config.GTORules;
import com.gtocore.data.IdleReason;
import net.minecraft.world.item.ItemStack;

public interface IGTOMufflerMachine extends IControllable, ITieredMachine, IMufflerMachine {
    int gtolib$getRecoveryChance();

    default boolean isMufflerPulseDisabled() {
        return GTOConfig.INSTANCE.gamePlay.disableMufflerPart && !GTORules.MUFFLER_TIER.ㅤ࣭ࣤࣳ() || this.gtolib$getRecoveryChance() >= 100;
    }

    default GTRecipe modifyRecipe(IWorkableMultiController var1, RecipeHandlerUnit var2, GTRecipe var3) {
        int var5 = this.getTier();
        IElectricMachine var4;
        if (GTORules.MUFFLER_TIER.ㅤ࣭ࣤࣳ() && var1 instanceof IElectricMachine && (var4 = (IElectricMachine)var1).getTier() < var5 - 1) {
            IdleReason.MUFFLER_NOT_SUPPORTED.ㅤࣦࣵࣥ(var1);
            return null;
        }

        if (this.isMufflerPulseDisabled()) {
            return var3;
        }

        ITieredMachine var6;
        if (GTORules.MUFFLER_TIER.ㅤ࣭ࣤࣳ() && var1 instanceof ITieredMachine && (var6 = (ITieredMachine)var1).getTier() > var5 + 1) {
            IdleReason.ㅤࣰࣥࣳ.ㅤࣦࣵࣥ(var1);
            return null;
        }

        if (!this.gtolib$checkAshFull() && this.isFrontFaceFree()) {
            return var3;
        }

        IdleReason.ㅤ࣭ࣤࣳ.ㅤࣦࣵࣥ(var1);
        return null;
    }

    default void onWorking(IWorkableMultiController var1) {
        super.onWorking(var1);
        if (!this.isMufflerPulseDisabled()) {
            if (this.self().getOffsetTimer() % 80 == 0) {
                this.gtolib$addMufflerEffect();
                if (!this.gtolib$checkAshFull()) {
                    this.gtolib$insertAsh(var1.self(), var1.getRecipeLogic().getLastRecipe());
                }
            }
        }
    }

    default void afterWorking(IWorkableMultiController var1) {
    }

    default boolean gtolib$checkAshFull() {
        return false;
    }

    default void gtolib$insertAsh(MultiblockControllerMachine var1, GTRecipe var2) {
        if (!GTORules.MUFFLER_TIER.ㅤࣲ࣯ࣣ()) {
            if (!GTOConfig.INSTANCE.gamePlay.disableMufflerPart || GTORules.MUFFLER_TIER.ㅤ࣭ࣤࣳ()) {
                int var3;
                if ((var3 = this.gtolib$getRecoveryChance()) < 100 && var3 < GTValues.RNG.nextInt(100)) {
                    if (GTORules.MUFFLER_TIER.ㅤ࣭ࣤࣳ() || GTValues.RNG.nextBoolean()) {
                        this.recoverItemsTable(ItemMap.ASH);
                    }
                } else if (this.isWorkingEnabled()) {
                    if (var2 != null && var2.getInputEUt() >= GTValues.V[8] && GTValues.RNG.nextFloat() < 1.0E-5F * var3) {
                        ItemStack var4 = GTOItems.NEUTRON_PILE.asStack();
                        if (var3 > 100000.0) {
                            var4.setCount((int)(var3 / 100000.0) + (var3 >= GTValues.RNG.nextInt(100000) ? 0 : 1));
                        }

                        this.recoverItemsTable(var4);
                    }

                    if (GTValues.RNG.nextBoolean()) {
                        MufflerProductionGenerator var6;
                        if ((var6 = var1.getDefinition().getRecoveryItems()) != null) {
                            ItemStack var5 = var6.getMuffledProduction(var1, var2).copy();
                            if (var3 > 100) {
                                var5.setCount(var3 / 100 + (var3 >= GTValues.RNG.nextInt(100) ? 0 : 1));
                            }

                            this.recoverItemsTable(var5);
                        }

                        return;
                    }
                }
            }
        }
    }

    default void gtolib$addMufflerEffect() {
    }
}
