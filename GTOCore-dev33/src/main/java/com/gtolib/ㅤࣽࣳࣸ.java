package com.gtolib;

import appeng.api.crafting.IPatternDetails.IInput;
import appeng.api.stacks.AEItemKey;
import appeng.api.stacks.GenericStack;
import appeng.crafting.pattern.AECraftingPattern;
import com.gtolib.api.ae2.pattern.IParallelPatternDetails;
import net.minecraft.world.level.Level;

public final class ㅤࣽࣳࣸ extends AECraftingPattern implements IParallelPatternDetails {
    private long ㅤࣦࣵࣥ;
    private IParallelPatternDetails ㅤࣺ࣬ࣾ;
    private final ㅤ࣭ࣦࣻ[] ㅤ࣮࣭ࣺ;
    private final ㅤࣨࣻ࣫ ㅤࣦࣨࣻ;
    private final ㅤࣨࣻ࣫ ㅤ࣯ࣴ࣪;
    private final ㅤࣨࣻ࣫ ㅤࣱࣳࣥ;
    private final Level ㅤࣥࣼࣷ;

    public ㅤࣽࣳࣸ(AEItemKey var1, Level var2, long var3) {
        super(var1, var2);
        this.ㅤࣥࣼࣷ = var2;
        this.ㅤࣦࣵࣥ = var3;
        this.ㅤ࣮࣭ࣺ = ㅤ࣭ࣦࣻ.ㅤࣦࣵࣥ(super.getInputs(), var3);
        this.ㅤࣦࣨࣻ = ㅤࣨࣻ࣫.ㅤࣦࣵࣥ(super.getOutputs(), var3);
        this.ㅤ࣯ࣴ࣪ = ㅤࣨࣻ࣫.ㅤࣦࣵࣥ(super.getSparseInputs(), var3);
        this.ㅤࣱࣳࣥ = ㅤࣨࣻ࣫.ㅤࣦࣵࣥ(super.getSparseOutputs(), var3);
    }

    public IInput[] getInputs() {
        return this.ㅤ࣮࣭ࣺ;
    }

    public GenericStack[] getOutputs() {
        return this.ㅤࣦࣨࣻ.ㅤࣦࣵࣥ;
    }

    public GenericStack[] getSparseInputs() {
        return this.ㅤ࣯ࣴ࣪.ㅤࣦࣵࣥ;
    }

    public GenericStack[] getSparseOutputs() {
        return this.ㅤࣱࣳࣥ.ㅤࣦࣵࣥ;
    }

    @Override
    public void parallel(long var1) {
        this.ㅤࣦࣵࣥ = var1;
        ㅤ࣭ࣦࣻ.ㅤࣦࣵࣥ(this.ㅤ࣮࣭ࣺ, var1);
        this.ㅤࣦࣨࣻ.ㅤࣦࣵࣥ(var1);
    }

    @Override
    public IParallelPatternDetails ㅤࣦࣵࣥ(long var1, Level var3) {
        return new ㅤࣽࣳࣸ(this.getDefinition(), var3, var1);
    }

    @Override
    public IParallelPatternDetails getCopy() {
        return this.ㅤࣺ࣬ࣾ != null ? this.ㅤࣺ࣬ࣾ : (this.ㅤࣺ࣬ࣾ = this.ㅤࣦࣵࣥ(this.ㅤࣦࣵࣥ, this.ㅤࣥࣼࣷ));
    }

    @Override
    public long getParallel() {
        return this.ㅤࣦࣵࣥ;
    }
}
