package com.gtolib;

import appeng.api.crafting.IPatternDetails.IInput;
import appeng.api.crafting.IPatternDetails.PatternInputSink;
import appeng.api.stacks.AEItemKey;
import appeng.api.stacks.GenericStack;
import appeng.api.stacks.KeyCounter;
import appeng.crafting.pattern.AEProcessingPattern;
import com.gtolib.api.ae2.pattern.IParallelPatternDetails;
import java.util.function.ObjLongConsumer;
import net.minecraft.world.level.Level;

public final class ㅤ࣯ࣺࣷ extends AEProcessingPattern implements IParallelPatternDetails {
    private long ㅤࣦࣵࣥ;
    private IParallelPatternDetails ㅤࣺ࣬ࣾ;
    private final ㅤ࣭ࣦࣻ[] ㅤ࣮࣭ࣺ;
    private final ㅤࣨࣻ࣫ ㅤࣦࣨࣻ;
    private final ㅤࣨࣻ࣫ ㅤ࣯ࣴ࣪;
    private final ㅤࣨࣻ࣫ ㅤࣱࣳࣥ;

    public ㅤ࣯ࣺࣷ(AEItemKey var1, long var2) {
        super(var1);
        this.ㅤࣦࣵࣥ = var2;
        this.ㅤ࣮࣭ࣺ = ㅤ࣭ࣦࣻ.ㅤࣦࣵࣥ(super.getInputs(), var2);
        this.ㅤࣦࣨࣻ = ㅤࣨࣻ࣫.ㅤࣦࣵࣥ(super.getOutputs(), var2);
        this.ㅤ࣯ࣴ࣪ = ㅤࣨࣻ࣫.ㅤࣦࣵࣥ(super.getSparseInputs(), var2);
        this.ㅤࣱࣳࣥ = ㅤࣨࣻ࣫.ㅤࣦࣵࣥ(super.getSparseOutputs(), var2);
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
        return new ㅤ࣯ࣺࣷ(this.getDefinition(), var1);
    }

    @Override
    public IParallelPatternDetails getCopy() {
        return this.ㅤࣺ࣬ࣾ != null ? this.ㅤࣺ࣬ࣾ : (this.ㅤࣺ࣬ࣾ = this.ㅤࣦࣵࣥ(this.ㅤࣦࣵࣥ, null));
    }

    @Override
    public long getParallel() {
        return this.ㅤࣦࣵࣥ;
    }

    public void pushInputsToExternalInventory(KeyCounter[] var1, PatternInputSink var2) {
        ObjLongConsumer var3;
        ObjLongConsumer var7 = var2 instanceof ObjLongConsumer ? (var3 = (ObjLongConsumer)var2) : var2::pushInput;
        KeyCounter[] var8 = var1;
        int var6 = var1.length;

        for (int var4 = 0; var4 < var6; var4++) {
            KeyCounter var5;
            (var5 = var8[var4]).fastForEach(var7);
        }
    }
}
