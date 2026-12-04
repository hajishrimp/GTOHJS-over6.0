package com.gtolib.api.machine.trait;

import appeng.api.stacks.AEFluidKey;
import appeng.api.stacks.AEKey;
import appeng.api.stacks.AEKeyType;
import appeng.api.stacks.AEKeyTypes;
import appeng.api.storage.AEKeyFilter;
import com.gregtechceu.gtceu.api.machine.MetaMachine;
import com.gregtechceu.gtceu.api.machine.trait.NotifiableRecipeHandlerTrait;
import com.gregtechceu.gtceu.api.recipe.handler.IO;
import com.gregtechceu.gtceu.api.recipe.handler.PlanScratch;
import com.gregtechceu.gtceu.api.transfer.key.IKeyHandler;
import com.lowdragmc.lowdraglib.syncdata.ISubscription;
import lombok.Generated;
import org.jetbrains.annotations.Nullable;

public final class VoidOutputFluidHandler extends NotifiableRecipeHandlerTrait implements IKeyHandler<AEFluidKey> {
    @Nullable
    private AEKeyFilter ㅤࣦࣵࣥ;

    public VoidOutputFluidHandler(MetaMachine var1) {
        super(var1);
    }

    public IO getHandlerIO() {
        return IO.OUT;
    }

    public ISubscription addChangedListener(Runnable var1) {
        return () -> {};
    }

    private boolean ㅤࣦࣵࣥ(AEKey var1) {
        AEKeyFilter var2 = this.ㅤࣦࣵࣥ;
        return this.ㅤࣦࣵࣥ == null || var2.matches(var1);
    }

    public boolean handlesFluids() {
        return true;
    }

    public boolean isInfiniteCapacity(AEKeyType var1) {
        return this.ㅤࣦࣵࣥ == null;
    }

    public long reserveOutput(PlanScratch var1, int var2, AEKeyType var3, int var4, AEKey var5, long var6) {
        return this.ㅤࣦࣵࣥ(var5) ? var6 : 0L;
    }

    public long insertOutput(AEKeyType var1, AEKey var2, long var3) {
        return this.ㅤࣦࣵࣥ(var2) ? var3 : 0L;
    }

    public AEKeyType keyType() {
        return AEKeyTypes.FLUIDS;
    }

    public int size() {
        return 1;
    }

    @Nullable
    public AEFluidKey ㅤࣦࣵࣥ(int var1) {
        return null;
    }

    public long amountAt(int var1) {
        return 0L;
    }

    public long slotLimit(int var1) {
        return 9223372036854775807L;
    }

    public long ㅤࣦࣵࣥ(int var1, AEFluidKey var2, long var3, boolean var5) {
        return var3;
    }

    public long ㅤࣦࣵࣥ(AEFluidKey var1, long var2, boolean var4) {
        return var2;
    }

    public long ㅤࣺ࣬ࣾ(int var1, AEFluidKey var2, long var3, boolean var5) {
        return 0L;
    }

    public long ㅤࣺ࣬ࣾ(AEFluidKey var1, long var2, boolean var4) {
        return 0L;
    }

    public boolean isDirectKey() {
        return true;
    }

    @Generated
    public void ㅤࣦࣵࣥ(@Nullable AEKeyFilter var1) {
        this.ㅤࣦࣵࣥ = var1;
    }
}
