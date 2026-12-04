package com.gtolib.api.machine.multiblock;

import com.gregtechceu.gtceu.api.blockentity.MetaMachineBlockEntity;
import com.gtocore.common.data.GTORecipeDataKeys;
import com.gtolib.api.machine.feature.multiblock.ITierCasingMachine;
import com.gtolib.api.machine.trait.TierCasingTrait;
import com.gtolib.api.recipe.TierDataKey;
import it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap;
import java.util.function.Function;
import java.util.function.ToLongFunction;
import org.jetbrains.annotations.NotNull;

public final class TierCasingCrossRecipeMultiblockMachine extends CrossRecipeMultiblockMachine implements ITierCasingMachine {
    private final TierCasingTrait ㅤࣦࣵࣥ;

    public static Function<MetaMachineBlockEntity, TierCasingCrossRecipeMultiblockMachine> ㅤࣦࣵࣥ(
        ToLongFunction<TierCasingCrossRecipeMultiblockMachine> var0, TierDataKey... var1
    ) {
        return var2 -> new TierCasingCrossRecipeMultiblockMachine(var2, var0, var1);
    }

    public static Function<MetaMachineBlockEntity, TierCasingCrossRecipeMultiblockMachine> createGasTieredParallel() {
        return ㅤࣦࣵࣥ(var0 -> 1L << 2 * var0.getCasingTier(GTORecipeDataKeys.GLASS_TIER), GTORecipeDataKeys.GLASS_TIER);
    }

    private TierCasingCrossRecipeMultiblockMachine(
        MetaMachineBlockEntity var1, @NotNull ToLongFunction<TierCasingCrossRecipeMultiblockMachine> var2, TierDataKey... var3
    ) {
        super(var1, false, false, var1x -> var2.applyAsLong((TierCasingCrossRecipeMultiblockMachine)var1x));
        this.ㅤࣦࣵࣥ = new TierCasingTrait(this, var3);
    }

    public Reference2IntOpenHashMap<TierDataKey> ㅤࣺ࣬ࣾ() {
        return this.ㅤࣦࣵࣥ.getCasingTiers();
    }
}
