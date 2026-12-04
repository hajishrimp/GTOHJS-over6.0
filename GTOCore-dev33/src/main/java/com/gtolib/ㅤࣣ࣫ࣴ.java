package com.gtolib;

import appeng.api.crafting.IPatternDetails;
import appeng.api.crafting.IPatternDetails.IInput;
import appeng.api.stacks.AEKey;
import appeng.api.stacks.AEKeySet;
import appeng.api.stacks.GenericStack;
import appeng.helpers.patternprovider.MEStorageTarget;
import com.gto.datasynclib.datastream.DataComponentKey;
import java.util.Collections;
import java.util.Set;
import org.jetbrains.annotations.Nullable;

public final class ㅤࣣ࣫ࣴ {
    public static final DataComponentKey<ㅤࣣ࣫ࣴ> ㅤࣦࣵࣥ = DataComponentKey.createNoCodec("gtolib_pattern_push_record");
    @Nullable
    private IPatternDetails ㅤࣺ࣬ࣾ;
    private Set<AEKey> ㅤ࣮࣭ࣺ = Collections.emptySet();

    public void ㅤࣦࣵࣥ(IPatternDetails var1) {
        if (!var1.equals(this.ㅤࣺ࣬ࣾ)) {
            AEKeySet var2 = new AEKeySet();
            IInput[] var3;
            int var4 = (var3 = var1.getInputs()).length;

            for (int var5 = 0; var5 < var4; var5++) {
                IInput var6;
                GenericStack[] var10;
                int var7 = (var10 = (var6 = var3[var5]).getPossibleInputs()).length;

                for (int var8 = 0; var8 < var7; var8++) {
                    GenericStack var9 = var10[var8];
                    var2.add(var9.what().dropSecondary());
                }
            }

            this.ㅤࣺ࣬ࣾ = var1;
            this.ㅤ࣮࣭ࣺ = var2;
        }
    }

    boolean ㅤࣦࣵࣥ(IPatternDetails var1, MEStorageTarget var2) {
        IPatternDetails var3 = this.ㅤࣺ࣬ࣾ;
        return this.ㅤࣺ࣬ࣾ != null && !var3.equals(var1) && var2.containsAny(this.ㅤ࣮࣭ࣺ);
    }
}
