package com.gtolib.api.item;

import com.gregtechceu.gtceu.api.transfer.key.StackInventory;
import java.util.function.IntSupplier;

public class MachineItemStackHandler extends StackInventory {
    private final IntSupplier ㅤࣦࣵࣥ;

    public MachineItemStackHandler(IntSupplier var1) {
        super(1);
        this.ㅤࣦࣵࣥ = var1;
    }

    public int getSlotLimit(int var1) {
        return this.ㅤࣦࣵࣥ.getAsInt();
    }
}
