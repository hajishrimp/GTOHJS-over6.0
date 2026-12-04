package com.gtolib.mixin.mc;

import net.minecraft.Util;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;

@Mixin(value = Util.class, priority = 2147483647)
public class UtilMixin {
    @Overwrite
    public static long m_137550_() {
        return Util.timeSource.getAsLong() / 1000000L;
    }
}
