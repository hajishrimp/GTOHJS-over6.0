package com.gtolib.api.data;

import com.gtolib.ㅤࣺ࣭࣪;
import earth.terrarium.adastra.api.planets.Planet;
import it.unimi.dsi.fastutil.objects.ObjectListIterator;
import it.unimi.dsi.fastutil.objects.Reference2ReferenceOpenHashMap;
import java.util.Collections;
import java.util.Optional;
import java.util.Set;
import java.util.function.Consumer;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

public final class GTODimensions {
    public static final int ㅤࣦࣵࣥ = 100;
    public static final ResourceKey<Level> OVERWORLD = Dimension.OVERWORLD.ㅤࣹࣳࣷ();
    public static final ResourceKey<Level> THE_NETHER = Dimension.THE_NETHER.ㅤࣹࣳࣷ();
    public static final ResourceKey<Level> THE_END = Dimension.ㅤࣱࣾࣧ.ㅤࣹࣳࣷ();
    public static final ResourceKey<Level> ㅤ࣯ࣴ࣪ = Dimension.ㅤ࣮࣭ࣺ.ㅤࣹࣳࣷ();
    public static final ResourceKey<Level> ㅤࣱࣳࣥ = Dimension.ㅤࣦࣨࣻ.ㅤࣹࣳࣷ();
    public static final ResourceKey<Level> ㅤࣥࣼࣷ = Dimension.ㅤ࣯ࣴ࣪.ㅤࣹࣳࣷ();
    public static final ResourceKey<Level> ㅤࣹࣳࣷ = Dimension.ㅤࣱࣳࣥ.ㅤࣹࣳࣷ();
    public static final ResourceKey<Level> ㅤࣲ࣯ࣣ = Dimension.ㅤࣹࣦ࣪.ㅤࣹࣳࣷ();
    public static final ResourceKey<Level> ANCIENT_WORLD = Dimension.ㅤࣰࣶࣷ.ㅤࣹࣳࣷ();
    public static final ResourceKey<Level> ㅤ࣭ࣤࣳ = Dimension.ㅤ࣭ࣤࣳ.ㅤࣹࣳࣷ();
    public static final ResourceKey<Level> ㅤࣰࣥࣳ = Dimension.ㅤ࣭ࣩࣶ.ㅤࣹࣳࣷ();
    public static final ResourceKey<Level> ㅤ࣭ࣩࣶ = Dimension.ㅤࣹࣳࣷ.ㅤࣹࣳࣷ();
    public static final ResourceKey<Level> ㅤࣹࣦ࣪ = Dimension.ㅤࣲ࣯ࣣ.ㅤࣹࣳࣷ();
    public static final ResourceKey<Level> ㅤࣲࣶࣥ = Dimension.ㅤࣲࣦࣻ.ㅤࣹࣳࣷ();
    public static final ResourceKey<Level> ㅤࣩࣴࣻ = Dimension.ㅤࣥࣼࣷ.ㅤࣹࣳࣷ();
    public static final ResourceKey<Level> BARNARDA_C = Dimension.ㅤࣲࣶࣥ.ㅤࣹࣳࣷ();
    public static final ResourceKey<Level> OTHERSIDE = Dimension.OTHERSIDE.ㅤࣹࣳࣷ();
    public static final ResourceKey<Level> ㅤ࣫ࣼࣴ = Dimension.ㅤࣰࣥࣳ.ㅤࣹࣳࣷ();
    public static final ResourceKey<Level> SOLAR_SURFACE = Dimension.SOLAR_SURFACE.ㅤࣹࣳࣷ();
    public static final ResourceKey<Level> FLAT = Dimension.ㅤࣩ࣭ࣨ.ㅤࣹࣳࣷ();
    public static final ResourceKey<Level> VOID = Dimension.ㅤ࣬ࣾࣨ.ㅤࣹࣳࣷ();
    public static final ResourceKey<Level> ㅤ࣬ࣾࣨ = Dimension.ㅤࣲ࣮ࣤ.ㅤࣹࣳࣷ();
    public static final ResourceKey<Level> ALFHEIM = Dimension.ALFHEIM.ㅤࣹࣳࣷ();
    private static final Set<ResourceKey<Level>> ㅤࣶࣵࣤ = Set.of(VOID, FLAT);

    public static boolean isVoid(ResourceKey<Level> var0) {
        return var0 != null && ㅤࣶࣵࣤ.contains(var0);
    }

    public static boolean isVoid(Level var0) {
        return ((ㅤࣺ࣭࣪)var0).gtolib$isVoid();
    }

    public static boolean isOverworld(ResourceKey<Level> var0) {
        return OVERWORLD == var0 ? true : isVoid(var0);
    }

    public static boolean isPlanet(ResourceKey<Level> var0) {
        Dimension var1;
        return (var1 = Dimension.get(var0)) != null && var1.ㅤࣦࣨࣻ();
    }

    public static boolean ㅤࣦࣨࣻ(ResourceKey<Level> var0) {
        Dimension var1;
        return (var1 = Dimension.getIncludingOrbits(var0)) != null && var1.getOrbit() == var0 && var1.hasOrbitDimension();
    }

    public static ResourceKey<Level> getDimensionKey(ResourceLocation var0) {
        return ResourceKey.create(Registries.DIMENSION, var0);
    }

    public static String getTranslationKey(ResourceKey<Level> var0) {
        Dimension var1;
        return (var1 = Dimension.get(var0)) != null ? var1.ㅤ࣭ࣤࣳ() : var0.location().toString();
    }

    public static int getTier(ResourceKey<Level> var0) {
        Dimension var1;
        return (var1 = Dimension.get(var0)) == null ? 0 : var1.getTier();
    }

    public static int getPlanetDistances(ResourceKey<Level> var0) {
        Dimension var1;
        return (var1 = Dimension.getIncludingOrbits(var0)) == null ? 0 : var1.ㅤࣹࣦ࣪();
    }

    @Nullable
    public static Galaxy getGalaxy(ResourceKey<Level> var0) {
        Dimension var1;
        Galaxy var2;
        return (var1 = Dimension.getIncludingOrbits(var0)) != null && (var2 = var1.getGalaxy()) != Galaxy.NONE ? var2 : null;
    }

    public static Dimension getDimensionIncludingOrbits(ResourceKey<Level> var0) {
        return Dimension.getIncludingOrbits(var0);
    }

    public static void forEachPlanet(Consumer<Dimension> var0) {
        ObjectListIterator var1 = Dimension.all().iterator();

        while (var1.hasNext()) {
            Dimension var2;
            if ((var2 = (Dimension)var1.next()).ㅤࣦࣨࣻ()) {
                var0.accept(var2);
            }
        }
    }

    public static Reference2ReferenceOpenHashMap<ResourceKey<Level>, Planet> ㅤࣦࣵࣥ() {
        Reference2ReferenceOpenHashMap var0 = new Reference2ReferenceOpenHashMap();
        Optional var1 = Optional.of(Dimension.OVERWORLD.getOrbit());
        ObjectListIterator var2 = Dimension.all().iterator();

        while (var2.hasNext()) {
            Dimension var3;
            Dimension.ㅤ࣯ࣩࣥ var4;
            if ((var4 = (var3 = (Dimension)var2.next()).ㅤ࣫ࣼࣴ()) != null) {
                ResourceLocation var5 = var3.getGalaxy().ㅤࣱࣳࣥ();
                boolean var6;
                int var7 = (var6 = var3.ㅤࣦࣨࣻ()) ? var3.getTier() : 100;
                ResourceKey var8 = var3.ㅤࣹࣳࣷ();
                var0.put(
                    var8,
                    new Planet(
                        var8,
                        var4.oxygen(),
                        ㅤࣦࣵࣥ(var3.ㅤࣩࣴࣻ()),
                        var4.gravity(),
                        var4.solarPower(),
                        var5,
                        var6 ? Optional.of(var3.getOrbit()) : var1,
                        var7,
                        Collections.emptyList()
                    )
                );
                if (var3.hasOrbitDimension()) {
                    ResourceKey var9 = var3.getOrbit();
                    var0.put(
                        var9,
                        new Planet(var9, false, ㅤࣦࣵࣥ(var3.ㅤࣩ࣭ࣨ()), var3.ㅤࣰࣶࣷ(), var4.orbitSolarPower(), var5, Optional.empty(), var7, Collections.emptyList())
                    );
                }
            }
        }

        return var0;
    }

    private static short ㅤࣦࣵࣥ(double var0) {
        return (short)Math.round(var0 - 273.15);
    }
}
