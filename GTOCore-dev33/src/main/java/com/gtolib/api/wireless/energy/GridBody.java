package com.gtolib.api.wireless.energy;

import com.gtolib.api.data.Dimension;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

public final class GridBody {
    private GridBody() {
    }

    public static ResourceKey<Level> of(ResourceKey<Level> var0) {
        Dimension var1;
        return (var1 = Dimension.getIncludingOrbits(var0)) == null ? var0 : var1.ㅤࣹࣳࣷ();
    }

    public static boolean ㅤࣦࣵࣥ(@Nullable ResourceKey<Level> var0, @Nullable ResourceKey<Level> var1) {
        return var0 != null && var1 != null ? of(var0) == of(var1) : var0 == var1;
    }
}
