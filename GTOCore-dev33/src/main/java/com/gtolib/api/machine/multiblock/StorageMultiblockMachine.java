package com.gtolib.api.machine.multiblock;

import com.gregtechceu.gtceu.api.blockentity.MetaMachineBlockEntity;
import com.gregtechceu.gtceu.api.machine.trait.NotifiableStackInventory;
import com.gregtechceu.gtceu.uiwidgets.multiblock.ControlPanel;
import com.gto.datasynclib.annotations.SaveToDisk;
import com.gto.datasynclib.annotations.SyncToClient;
import com.gtolib.api.machine.feature.multiblock.IStorageMultiblock;
import java.util.function.Predicate;
import javax.annotation.Nullable;
import javax.annotation.ParametersAreNonnullByDefault;
import lombok.Generated;
import net.minecraft.MethodsReturnNonnullByDefault;
import net.minecraft.world.item.ItemStack;

@ParametersAreNonnullByDefault
@MethodsReturnNonnullByDefault
public class StorageMultiblockMachine extends ElectricMultiblockMachine implements IStorageMultiblock {
    @SyncToClient
    @SaveToDisk
    protected final NotifiableStackInventory machineStorage;
    private final int ㅤࣦࣵࣥ;

    public StorageMultiblockMachine(MetaMachineBlockEntity var1, int var2, @Nullable Predicate<ItemStack> var3) {
        super(var1);
        this.ㅤࣦࣵࣥ = var2;
        this.machineStorage = this.createMachineStorage(var3);
    }

    @Override
    public int getSlotLimit() {
        return this.ㅤࣦࣵࣥ;
    }

    public void addControls(ControlPanel var1) {
        this.addStorageSlot(var1);
        super.addControls(var1);
    }

    @Generated
    @Override
    public NotifiableStackInventory getMachineStorage() {
        return this.machineStorage;
    }
}
