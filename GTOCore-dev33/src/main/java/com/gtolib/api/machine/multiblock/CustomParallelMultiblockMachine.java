package com.gtolib.api.machine.multiblock;

import com.gregtechceu.gtceu.api.blockentity.MetaMachineBlockEntity;
import com.gregtechceu.gtceu.api.gui.fancy.ConfiguratorPanel;
import com.gregtechceu.gtceu.api.gui.fancy.IFancyConfigurator;
import com.gto.datasynclib.annotations.SaveToDisk;
import com.gtolib.api.gui.ParallelConfigurator;
import com.gtolib.api.machine.feature.multiblock.IParallelMachine;
import com.gtolib.api.machine.trait.CustomParallelTrait;
import java.util.function.Function;
import java.util.function.ToLongFunction;
import org.jetbrains.annotations.NotNull;

public class CustomParallelMultiblockMachine extends ElectricMultiblockMachine implements IParallelMachine {
    @SaveToDisk
    protected final CustomParallelTrait customParallelTrait;

    public static Function<MetaMachineBlockEntity, CustomParallelMultiblockMachine> createParallel(ToLongFunction<CustomParallelMultiblockMachine> var0) {
        return var1 -> new CustomParallelMultiblockMachine(var1, var0);
    }

    protected CustomParallelMultiblockMachine(MetaMachineBlockEntity var1, @NotNull ToLongFunction<CustomParallelMultiblockMachine> var2) {
        super(var1);
        this.customParallelTrait = new CustomParallelTrait(this, var1x -> var2.applyAsLong((CustomParallelMultiblockMachine)var1x));
    }

    public void attachConfigurators(@NotNull ConfiguratorPanel var1) {
        super.attachConfigurators(var1);
        var1.attachConfigurators(new IFancyConfigurator[]{new ParallelConfigurator(this)});
    }

    @Override
    public long getMaxParallel() {
        return this.customParallelTrait.getMaxParallel();
    }

    @Override
    public long getMinParallel() {
        return this.customParallelTrait.getMinParallel();
    }

    @Override
    public long getParallel() {
        return this.customParallelTrait.getParallel();
    }

    @Override
    public void setParallel(long var1) {
        this.customParallelTrait.setParallel(var1);
    }
}
