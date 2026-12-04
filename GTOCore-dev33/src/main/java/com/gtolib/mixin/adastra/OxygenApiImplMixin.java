package com.gtolib.mixin.adastra;

import com.gtolib.ㅤࣺ࣭࣪;
import earth.terrarium.adastra.api.planets.Planet;
import earth.terrarium.adastra.common.systems.OxygenApiImpl;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;

@Mixin(OxygenApiImpl.class)
public class OxygenApiImplMixin {
    @Overwrite(remap = false)
    public boolean hasOxygen(Level var1) {
        Planet var2;
        return (var2 = ((ㅤࣺ࣭࣪)var1).gtolib$getPlanet()) != null ? var2.oxygen() : true;
    }
}
