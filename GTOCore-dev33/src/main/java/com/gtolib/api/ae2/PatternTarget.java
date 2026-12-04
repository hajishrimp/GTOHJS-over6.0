package com.gtolib.api.ae2;

import appeng.api.config.Actionable;
import appeng.api.crafting.IPatternDetails;
import appeng.api.crafting.IPatternDetails.PatternInputSink;
import appeng.api.networking.security.IActionSource;
import appeng.api.stacks.AEKey;
import appeng.api.stacks.KeyCounter;
import appeng.api.storage.MEStorage;
import appeng.helpers.patternprovider.MEStorageTarget;
import com.gregtechceu.gtceu.core.IBlockEntity;
import com.gtolib.ㅤࣣ࣫ࣴ;
import net.minecraft.world.level.block.entity.BlockEntity;
import org.jetbrains.annotations.Nullable;

public final class PatternTarget implements PatternInputSink {
    private final MEStorageTarget ㅤࣦࣵࣥ;
    private final BlockEntity ㅤࣺ࣬ࣾ;
    @Nullable
    private ㅤࣣ࣫ࣴ ㅤ࣮࣭ࣺ;
    @Nullable
    private PatternTarget.Overflow ㅤࣦࣨࣻ;

    public PatternTarget(MEStorageTarget var1, BlockEntity var2) {
        this.ㅤࣦࣵࣥ = var1;
        this.ㅤࣺ࣬ࣾ = var2;
    }

    public static PatternTarget reuse(@Nullable PatternTarget var0, MEStorage var1, BlockEntity var2, IActionSource var3) {
        return var0 != null && var0.ㅤࣺ࣬ࣾ == var2 && var0.ㅤࣦࣵࣥ.storage() == var1 ? var0 : new PatternTarget(new MEStorageTarget(var1, var3), var2);
    }

    public boolean ㅤࣦࣵࣥ(MEStorageTarget var1, BlockEntity var2) {
        return this.ㅤࣦࣵࣥ == var1 && this.ㅤࣺ࣬ࣾ == var2;
    }

    public MEStorageTarget ㅤࣦࣵࣥ() {
        return this.ㅤࣦࣵࣥ;
    }

    public BlockEntity ㅤࣺ࣬ࣾ() {
        return this.ㅤࣺ࣬ࣾ;
    }

    public ㅤࣣ࣫ࣴ ㅤ࣮࣭ࣺ() {
        ㅤࣣ࣫ࣴ var1 = this.ㅤ࣮࣭ࣺ;
        if (this.ㅤ࣮࣭ࣺ == null) {
            this.ㅤ࣮࣭ࣺ = var1 = (ㅤࣣ࣫ࣴ)IBlockEntity.getOrCreateData(this.ㅤࣺ࣬ࣾ, ㅤࣣ࣫ࣴ.ㅤࣦࣵࣥ, ㅤࣣ࣫ࣴ::new);
        }

        return var1;
    }

    public void ㅤࣦࣵࣥ(IPatternDetails var1, KeyCounter[] var2, PatternTarget.Overflow var3) {
        this.ㅤࣦࣨࣻ = var3;
        var1.pushInputsToExternalInventory(var2, this);
        this.ㅤࣦࣨࣻ = null;
        this.ㅤ࣮࣭ࣺ().ㅤࣦࣵࣥ(var1);
    }

    public void pushInput(AEKey var1, long var2) {
        long var4;
        if ((var4 = this.ㅤࣦࣵࣥ.insert(var1, var2, Actionable.MODULATE)) < var2) {
            this.ㅤࣦࣨࣻ.ㅤࣦࣵࣥ(var1, var2 - var4);
        }
    }

    @FunctionalInterface
    public interface Overflow {
        void ㅤࣦࣵࣥ(AEKey var1, long var2);
    }
}
