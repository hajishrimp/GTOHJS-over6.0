package com.gtolib.api.machine.multiblock;

import com.gregtechceu.gtceu.api.blockentity.MetaMachineBlockEntity;
import com.gtolib.api.machine.feature.multiblock.ITierCasingMachine;
import com.gtolib.api.machine.trait.TierCasingTrait;
import com.gtolib.api.recipe.TierDataKey;
import it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap;
import java.util.function.Function;
import java.util.function.ToLongFunction;

public class TierCasingParallelMultiblockMachine extends CustomParallelMultiblockMachine implements ITierCasingMachine {
    private final TierCasingTrait ㅤࣦࣵࣥ;

    public static Function<MetaMachineBlockEntity, TierCasingParallelMultiblockMachine> ㅤࣦࣵࣥ(
        ToLongFunction<TierCasingParallelMultiblockMachine> var0, TierDataKey... var1
    ) {
        return var2 -> new TierCasingParallelMultiblockMachine(var2, var0, var1);
    }

    protected TierCasingParallelMultiblockMachine(MetaMachineBlockEntity var1, ToLongFunction<TierCasingParallelMultiblockMachine> var2, TierDataKey... var3) {
        super(var1, var1x -> var2.applyAsLong((TierCasingParallelMultiblockMachine)var1x));
        this.ㅤࣦࣵࣥ = new TierCasingTrait(this, var3);
    }

    public Reference2IntOpenHashMap<TierDataKey> ㅤࣦࣵࣥ() {
        return this.ㅤࣦࣵࣥ.getCasingTiers();
    }
}
