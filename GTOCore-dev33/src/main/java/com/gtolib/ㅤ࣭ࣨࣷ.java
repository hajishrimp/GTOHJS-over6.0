package com.gtolib;

import com.gregtechceu.gtceu.api.recipe.GTRecipe;
import com.gregtechceu.gtceu.api.recipe.GTRecipeDefinition;
import com.gto.datasynclib.datastream.DataComponentMap;
import com.gto.datasynclib.datastream.codec.StreamCodec;
import com.gto.fastcollection.fastutil.O2OOpenCacheHashMap;
import com.gtolib.utils.FileUtils;
import io.netty.buffer.Unpooled;
import it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;

public final class ㅤ࣭ࣨࣷ {
    public static final String ㅤࣦࣵࣥ = ".gtrb";
    public static final StreamCodec<FriendlyByteBuf, List<GTRecipeDefinition>> ㅤࣺ࣬ࣾ = ㅤ࣯ࣧࣼ.ㅤࣦࣵࣥ;
    private static final O2OOpenCacheHashMap<ResourceLocation, GTRecipeDefinition> ㅤࣦࣨࣻ = GTRecipeDefinition.RECIPES;
    private static final DataComponentMap ㅤ࣯ࣴ࣪ = new DataComponentMap(4096);
    public static int ㅤ࣮࣭ࣺ = 0;

    private ㅤ࣭ࣨࣷ() {
    }

    public static GTRecipe ㅤࣦࣵࣥ(GTRecipeDefinition var0) {
        GTRecipeDefinition var1;
        return (var1 = (GTRecipeDefinition)ㅤ࣯ࣴ࣪.getData(var0)) == null ? null : GTRecipe.runtime(var0, var1);
    }

    public static GTRecipeDefinition ㅤࣦࣵࣥ(ResourceLocation var0) {
        return (GTRecipeDefinition)ㅤࣦࣨࣻ.get(var0);
    }

    public static GTRecipeDefinition ㅤࣺ࣬ࣾ(ResourceLocation var0) {
        GTRecipeDefinition var1;
        if ((var1 = (GTRecipeDefinition)ㅤࣦࣨࣻ.remove(var0)) != null) {
            ㅤ࣯ࣴ࣪.remove(var1);
        }

        return var1;
    }

    public static Collection<GTRecipeDefinition> ㅤࣦࣵࣥ() {
        return ㅤࣦࣨࣻ.values();
    }

    public static boolean ㅤࣺ࣬ࣾ(GTRecipeDefinition var0) {
        GTRecipeDefinition var1 = new GTRecipeDefinition(
            var0.registered,
            var0.recipeType,
            var0.recipeCategory,
            var0.id,
            var0.itemInputs,
            var0.itemOutputs,
            var0.fluidInputs,
            var0.fluidOutputs,
            Arrays.asList(var0.recipeModifiers),
            Arrays.asList(var0.conditions),
            Arrays.asList(var0.recipeExtensions),
            Arrays.asList(var0.tickRecipeExtensions),
            var0.data,
            var0.chanceFunction,
            var0.eut,
            var0.tier,
            var0.duration,
            var0.priority
        );
        GTRecipeDefinition var2;
        if ((var2 = (GTRecipeDefinition)ㅤࣦࣨࣻ.put(var0.id, var0)) != null) {
            ㅤ࣯ࣴ࣪.remove(var2);
        }

        ㅤ࣯ࣴ࣪.put(var0, var1);
        return var2 == null;
    }

    public static void ㅤࣦࣵࣥ(File var0, Collection<GTRecipeDefinition> var1) {
        ArrayList var2;
        (var2 = new ArrayList(var1.size())).addAll(var1);
        var2.sort(Comparator.comparing(var0x -> var0x.id));
        FileUtils.saveToFile(var2, var0, ㅤࣺ࣬ࣾ);
    }

    public static File ㅤ࣮࣭ࣺ(GTRecipeDefinition var0) {
        String var1 = var0.id.getNamespace() + "~" + var0.id.getPath().replace("/", "~") + ".gtrb";
        File var2;
        ㅤࣦࣵࣥ(var2 = new File(GTOCore.ㅤࣺ࣬ࣾ("recipe"), var1), Collections.singletonList(var0));
        return var2;
    }

    public static Set<GTRecipeDefinition> ㅤࣦࣵࣥ(boolean var0) {
        return ㅤࣦࣵࣥ(GTOCore.ㅤࣺ࣬ࣾ("recipe"), var0);
    }

    static Set<GTRecipeDefinition> ㅤࣦࣵࣥ(File var0, boolean var1) {
        long var2 = System.currentTimeMillis();
        File[] var16;
        if ((var16 = var0.listFiles(var0x -> var0x.isFile() && var0x.getName().toLowerCase(Locale.ROOT).endsWith(".gtrb"))) != null && var16.length != 0) {
            Arrays.sort(var16, Comparator.comparing(File::getName));
            O2OOpenCacheHashMap var4 = new O2OOpenCacheHashMap(var16.length);
            int var5 = 1;

            for (File var8 : var16) {
                byte[] var9;
                List var10;
                try {
                    var9 = Files.readAllBytes(var8.toPath());
                    FriendlyByteBuf var11 = new FriendlyByteBuf(Unpooled.wrappedBuffer(var9));

                    try {
                        var10 = (List)ㅤࣺ࣬ࣾ.decode(var11);
                    } finally {
                        var11.release();
                    }
                } catch (IOException | RuntimeException var15) {
                    throw new IllegalStateException("Failed to load binary recipes from " + var8, var15);
                }

                for (GTRecipeDefinition var18 : var10) {
                    if (var4.putIfAbsent(var18.id, var18) != null || var1 && ㅤࣦࣨࣻ.containsKey(var18.id)) {
                        throw new IllegalStateException("Duplicate recipe id " + var18.id + " in " + var8);
                    }
                }

                var5 = var5 * 31 + Arrays.hashCode(var9);
            }

            ReferenceOpenHashSet var17 = new ReferenceOpenHashSet(var4.size());
            var4.values().forEach(var17::add);
            if (var1) {
                var17.forEach(ㅤ࣭ࣨࣷ::ㅤࣺ࣬ࣾ);
                ㅤ࣮࣭ࣺ = var5;
            }

            GTOCore.LOGGER.info("Loaded {} binary recipes in {}ms.", var17.size(), System.currentTimeMillis() - var2);
            return var17;
        } else {
            if (var1) {
                ㅤ࣮࣭ࣺ = 1;
            }

            return Collections.emptySet();
        }
    }
}
