package com.gtolib.api.ae2;

import appeng.api.crafting.IPatternDetails;
import appeng.api.stacks.KeyCounter;
import org.jetbrains.annotations.Nullable;

public abstract class PushBatch {
    protected IPatternDetails ㅤࣦࣵࣥ;
    @Nullable
    protected KeyCounter[] ㅤࣺ࣬ࣾ;

    public final IPatternDetails ㅤࣦࣵࣥ() {
        return this.ㅤࣦࣵࣥ;
    }

    @Nullable
    public final KeyCounter[] ㅤࣺ࣬ࣾ() {
        return this.ㅤࣺ࣬ࣾ;
    }

    public abstract boolean ㅤ࣮࣭ࣺ();

    public static final class ㅤࣩࣸࣻ extends PushBatch {
        public ㅤࣩࣸࣻ(IPatternDetails var1, KeyCounter[] var2) {
            this.ㅤࣦࣵࣥ = var1;
            this.ㅤࣺ࣬ࣾ = var2;
        }

        @Override
        public boolean ㅤ࣮࣭ࣺ() {
            this.ㅤࣺ࣬ࣾ = null;
            return false;
        }
    }
}
