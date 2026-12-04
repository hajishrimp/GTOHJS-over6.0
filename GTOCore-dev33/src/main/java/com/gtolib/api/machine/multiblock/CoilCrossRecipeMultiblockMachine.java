package com.gtolib.api.machine.multiblock;

import com.gregtechceu.gtceu.api.block.ICoilType;
import com.gregtechceu.gtceu.api.blockentity.MetaMachineBlockEntity;
import com.gregtechceu.gtceu.api.machine.feature.multiblock.ICoilMachine;
import com.gtolib.api.machine.trait.CoilTrait;
import com.gtolib.utils.MachineUtils;
import java.util.function.Function;
import java.util.function.ToLongFunction;
import javax.annotation.ParametersAreNonnullByDefault;
import net.minecraft.MethodsReturnNonnullByDefault;

@ParametersAreNonnullByDefault
@MethodsReturnNonnullByDefault
public class CoilCrossRecipeMultiblockMachine extends CrossRecipeMultiblockMachine implements ICoilMachine {
    private final CoilTrait ㅤࣦࣵࣥ;

    public static CrossRecipeMultiblockMachine ㅤࣦࣵࣥ(MetaMachineBlockEntity var0) {
        return ㅤࣦࣵࣥ(var0, false);
    }

    public static CrossRecipeMultiblockMachine ㅤࣺ࣬ࣾ(MetaMachineBlockEntity var0) {
        return ㅤࣦࣵࣥ(var0, true);
    }

    private static CrossRecipeMultiblockMachine ㅤࣦࣵࣥ(MetaMachineBlockEntity var0, boolean var1) {
        return new CoilCrossRecipeMultiblockMachine(var0, var1, false, false, false, CoilCrossRecipeMultiblockMachine::ㅤࣺ࣬ࣾ);
    }

    public static Function<MetaMachineBlockEntity, CrossRecipeMultiblockMachine> createHatchParallel(boolean var0) {
        return var1 -> new CoilCrossRecipeMultiblockMachine(var1, false, true, var0, true, MachineUtils::getHatchParallel);
    }

    public static Function<MetaMachineBlockEntity, CrossRecipeMultiblockMachine> ㅤࣦࣵࣥ() {
        return var0 -> new CoilCrossRecipeMultiblockMachine(var0, false, false, true, false, CoilCrossRecipeMultiblockMachine::ㅤࣺ࣬ࣾ);
    }

    public static Function<MetaMachineBlockEntity, CrossRecipeMultiblockMachine> createCheckedTemperatureParallel(boolean var0) {
        return var1 -> new CoilCrossRecipeMultiblockMachine(var1, false, false, var0, true, CoilCrossRecipeMultiblockMachine::ㅤࣺ࣬ࣾ);
    }

    protected CoilCrossRecipeMultiblockMachine(
        MetaMachineBlockEntity var1, boolean var2, boolean var3, boolean var4, boolean var5, ToLongFunction<CoilCrossRecipeMultiblockMachine> var6
    ) {
        super(var1, var2, var3, var1x -> var6.applyAsLong((CoilCrossRecipeMultiblockMachine)var1x));
        this.ㅤࣦࣵࣥ = new CoilTrait(this, var4, var5);
    }

    public int getTemperature() {
        return this.ㅤࣦࣵࣥ.getTemperature();
    }

    public ICoilType getCoilType() {
        return this.ㅤࣦࣵࣥ.getCoilType();
    }

    private long ㅤࣺ࣬ࣾ() {
        return this.isFormed() ? 1L << Math.min(60, (int)(this.getTemperature() / 900.0)) : 0L;
    }
}
