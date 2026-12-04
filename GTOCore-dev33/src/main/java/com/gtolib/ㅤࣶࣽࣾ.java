package com.gtolib;

import com.gregtechceu.gtceu.api.blockentity.MetaMachineBlockEntity;
import com.gtocore.common.data.GTORecipeDataKeys;
import com.gtolib.api.machine.feature.multiblock.ITierCasingMachine;
import com.gtolib.api.machine.multiblock.CoilCrossRecipeMultiblockMachine;
import com.gtolib.api.machine.trait.TierCasingTrait;
import com.gtolib.api.recipe.TierDataKey;
import it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap;
import java.util.function.Function;
import java.util.function.ToLongFunction;

public class ㅤࣶࣽࣾ extends CoilCrossRecipeMultiblockMachine implements ITierCasingMachine {
    private final TierCasingTrait ㅤࣦࣵࣥ;

    public static Function<MetaMachineBlockEntity, ㅤࣶࣽࣾ> ㅤࣦࣵࣥ(ToLongFunction<ㅤࣶࣽࣾ> var0, boolean var1, TierDataKey... var2) {
        return ㅤࣦࣵࣥ(var0, true, var1, var2);
    }

    public static Function<MetaMachineBlockEntity, ㅤࣶࣽࣾ> ㅤࣦࣵࣥ(boolean var0, boolean var1) {
        return ㅤࣦࣵࣥ(var0x -> 1L << 2 * (var0x.getCasingTier(GTORecipeDataKeys.GLASS_TIER) - 1), var0, var1, GTORecipeDataKeys.GLASS_TIER);
    }

    public static Function<MetaMachineBlockEntity, ㅤࣶࣽࣾ> ㅤࣦࣵࣥ(ToLongFunction<ㅤࣶࣽࣾ> var0, boolean var1, boolean var2, TierDataKey... var3) {
        return var4 -> new ㅤࣶࣽࣾ(var4, false, false, var1, var2, var0, var3);
    }

    protected ㅤࣶࣽࣾ(MetaMachineBlockEntity var1, boolean var2, boolean var3, boolean var4, boolean var5, ToLongFunction<ㅤࣶࣽࣾ> var6, TierDataKey... var7) {
        super(var1, var2, var3, var4, var5, var1x -> var6.applyAsLong((ㅤࣶࣽࣾ)var1x));
        this.ㅤࣦࣵࣥ = new TierCasingTrait(this, var7);
    }

    public Reference2IntOpenHashMap<TierDataKey> ㅤࣺ࣬ࣾ() {
        return this.ㅤࣦࣵࣥ.getCasingTiers();
    }
}
