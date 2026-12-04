package com.gtolib.api.machine.multiblock;

import com.gregtechceu.gtceu.api.blockentity.MetaMachineBlockEntity;
import com.gtolib.api.machine.feature.multiblock.ITierCasingMachine;
import com.gtolib.api.machine.trait.TierCasingTrait;
import com.gtolib.api.recipe.TierDataKey;
import it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap;
import java.util.function.Function;
import javax.annotation.ParametersAreNonnullByDefault;
import net.minecraft.MethodsReturnNonnullByDefault;

@ParametersAreNonnullByDefault
@MethodsReturnNonnullByDefault
public class TierCasingMultiblockMachine extends ElectricMultiblockMachine implements ITierCasingMachine {
    private final TierCasingTrait ㅤࣦࣵࣥ;

    public static Function<MetaMachineBlockEntity, TierCasingMultiblockMachine> ㅤࣦࣵࣥ(TierDataKey... var0) {
        return var1 -> new TierCasingMultiblockMachine(var1, var0);
    }

    protected TierCasingMultiblockMachine(MetaMachineBlockEntity var1, TierDataKey... var2) {
        super(var1);
        this.ㅤࣦࣵࣥ = new TierCasingTrait(this, var2);
    }

    public Reference2IntOpenHashMap<TierDataKey> ㅤࣺ࣬ࣾ() {
        return this.ㅤࣦࣵࣥ.getCasingTiers();
    }
}
