package com.gtolib.api.emi.stack;

import appeng.api.stacks.AEKey;
import appeng.api.stacks.GenericStack;
import com.gtolib.api.ae2.stacks.TagPrefixKey;
import com.gtolib.api.ae2.stacks.TagPrefixKeyType;
import dev.emi.emi.api.stack.EmiStack;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

public class EmiTagPrefixUtils {
    @OnlyIn(Dist.CLIENT)
    public static EmiStack toEmiStack(TagPrefixKey var0, long var1) {
        EmiTagprefixStack var3;
        (var3 = var0.ㅤ࣮࣭ࣺ() ? new EmiTagprefixStack(var0.ㅤࣺ࣬ࣾ()) : new EmiTagprefixStack(var0.ㅤࣦࣵࣥ())).setAmount(var1);
        return var3;
    }

    @OnlyIn(Dist.CLIENT)
    public static GenericStack toGenericStack(EmiTagprefixStack var0) {
        long var1 = var0.getAmount();
        AEKey var3 = var0.ㅤࣦࣨࣻ() ? TagPrefixKeyType.ㅤ࣮࣭ࣺ.ㅤࣦࣵࣥ(var0.ㅤ࣮࣭ࣺ()) : TagPrefixKeyType.ㅤࣺ࣬ࣾ.ㅤࣦࣵࣥ(var0.ㅤࣺ࣬ࣾ());
        return new GenericStack(var3, var1);
    }
}
