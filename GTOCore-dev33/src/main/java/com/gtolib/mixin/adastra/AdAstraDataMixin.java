package com.gtolib.mixin.adastra;

import com.google.gson.JsonElement;
import com.gtolib.api.data.GTODimensions;
import earth.terrarium.adastra.api.planets.Planet;
import earth.terrarium.adastra.common.planets.AdAstraData;
import java.util.Map;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.util.profiling.ProfilerFiller;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(AdAstraData.class)
public class AdAstraDataMixin {
    @Shadow(remap = false)
    @Final
    private static Map<ResourceKey<Level>, Planet> PLANETS;
    @Shadow(remap = false)
    @Final
    private static Map<ResourceKey<Level>, ResourceKey<Level>> DIMENSIONS_TO_PLANETS;

    @Overwrite(remap = false)
    protected void apply(Map<ResourceLocation, JsonElement> var1, ResourceManager var2, ProfilerFiller var3) {
        PLANETS.clear();
        DIMENSIONS_TO_PLANETS.clear();
        GTODimensions.ㅤࣦࣵࣥ().forEach((var0, var1x) -> {
            PLANETS.put(var0, var1x);
            DIMENSIONS_TO_PLANETS.put(var0, var0);
        });
    }
}
