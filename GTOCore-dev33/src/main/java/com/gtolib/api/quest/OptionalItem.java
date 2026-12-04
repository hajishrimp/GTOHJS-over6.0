package com.gtolib.api.quest;

import net.minecraft.world.level.ItemLike;
import org.jetbrains.annotations.Nullable;

public interface OptionalItem extends ItemLike {
    boolean ㅤࣦࣵࣥ();

    static boolean ㅤࣦࣵࣥ(@Nullable ItemLike var0) {
        OptionalItem var1;
        return var0 instanceof OptionalItem && !(var1 = (OptionalItem)var0).ㅤࣦࣵࣥ();
    }
}
