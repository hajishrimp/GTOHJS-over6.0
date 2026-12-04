package com.gtolib.api.machine.trait;

import com.gto.datasynclib.annotations.SaveToDisk;
import com.gtolib.api.machine.feature.multiblock.IMultiblockTraitHolder;
import com.gtolib.api.machine.feature.multiblock.IParallelMachine;
import java.util.function.ToLongFunction;
import lombok.Generated;
import org.jetbrains.annotations.NotNull;

public class CustomParallelTrait extends MultiblockTrait {
    @SaveToDisk(defaultValue = "0")
    private long parallelNumber;
    private long ㅤࣦࣵࣥ;
    private boolean ㅤࣺ࣬ࣾ = true;
    private boolean ㅤ࣮࣭ࣺ;
    private boolean ㅤࣦࣨࣻ = true;
    private final ToLongFunction<IParallelMachine> ㅤ࣯ࣴ࣪;
    private final ToLongFunction<IParallelMachine> ㅤࣱࣳࣥ;

    public CustomParallelTrait(IParallelMachine var1, @NotNull ToLongFunction<IParallelMachine> var2, ToLongFunction<IParallelMachine> var3) {
        super((IMultiblockTraitHolder)var1);
        this.ㅤ࣯ࣴ࣪ = var2;
        this.ㅤࣱࣳࣥ = var3;
    }

    public CustomParallelTrait(IParallelMachine var1, @NotNull ToLongFunction<IParallelMachine> var2) {
        this(var1, var2, var0 -> 1L);
    }

    @Override
    public void onStructureFormed() {
        this.ㅤࣺ࣬ࣾ = true;
        this.ㅤ࣮࣭ࣺ = true;
    }

    @Override
    public void onStructureInvalid() {
        this.ㅤࣺ࣬ࣾ = true;
        this.ㅤ࣮࣭ࣺ = false;
    }

    public long getMaxParallel() {
        return Math.clamp(this.ㅤ࣯ࣴ࣪.applyAsLong((IParallelMachine)this.ㅤࣱࣳࣥ()), 1L, 9007199254740991L);
    }

    public long getMinParallel() {
        return Math.clamp(this.ㅤࣱࣳࣥ.applyAsLong((IParallelMachine)this.ㅤࣱࣳࣥ()), 1L, this.getMaxParallel());
    }

    public long ㅤࣲࣦࣻ() {
        return this.ㅤࣦࣨࣻ ? this.getMaxParallel() : this.getMinParallel();
    }

    public long getParallel() {
        if (this.ㅤࣺ࣬ࣾ) {
            this.ㅤ࣭ࣤࣳ();
        }

        return this.ㅤࣦࣵࣥ;
    }

    public void setParallel(long var1) {
        if (this.ㅤ࣮࣭ࣺ) {
            if (var1 == this.ㅤࣲࣦࣻ()) {
                this.parallelNumber = 0L;
            } else {
                this.parallelNumber = var1;
            }

            this.machine.onChanged();
            this.ㅤࣺ࣬ࣾ = true;
        } else {
            if (this.machine.isRemote()) {
                this.ㅤࣦࣵࣥ = var1;
            }
        }
    }

    protected void ㅤ࣭ࣤࣳ() {
        if (this.ㅤ࣮࣭ࣺ) {
            this.ㅤࣺ࣬ࣾ = false;
            if (this.parallelNumber == 0L) {
                this.ㅤࣦࣵࣥ = this.ㅤࣲࣦࣻ();
            } else {
                this.ㅤࣦࣵࣥ = Math.clamp(this.parallelNumber, this.getMinParallel(), this.getMaxParallel());
            }
        } else {
            if (!this.machine.isRemote()) {
                this.ㅤࣦࣵࣥ = 1L;
            }
        }
    }

    @Generated
    public void ㅤࣦࣵࣥ(boolean var1) {
        this.ㅤࣦࣨࣻ = var1;
    }
}
