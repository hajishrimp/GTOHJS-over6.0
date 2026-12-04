package com.gtolib.mixin.emi.stack;

import com.gtolib.ㅤࣣࣤࣷ;
import dev.emi.emi.registry.EmiStackList;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;

@Mixin(EmiStackList.class)
public final class EmiStackListMixin {
    @Overwrite(remap = false)
    public static void reload() {
        EmiStackList.stacks = ㅤࣣࣤࣷ.ㅤࣦࣵࣥ;
    }

    @Overwrite(remap = false)
    public static void bake() {
        EmiStackList.bake(ㅤࣣࣤࣷ.ㅤࣦࣵࣥ);
    }

    @Overwrite(remap = false)
    public static void bakeFiltered() {
        EmiStackList.filteredStacks = ㅤࣣࣤࣷ.ㅤࣦࣵࣥ;
    }
}
