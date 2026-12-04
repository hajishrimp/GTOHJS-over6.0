package com.gtolib;

import com.bawnorton.mixinsquared.api.MixinCanceller;
import com.bawnorton.mixinsquared.canceller.MixinCancellerRegistrar;
import com.bawnorton.mixinsquared.ext.MixinSquaredExtension;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.SortedSet;
import java.util.function.Predicate;
import net.minecraftforge.fml.loading.FMLEnvironment;
import net.minecraftforge.fml.loading.FMLLoader;
import org.apache.logging.log4j.Level;
import org.apache.logging.log4j.core.config.Configurator;
import org.objectweb.asm.tree.ClassNode;
import org.spongepowered.asm.mixin.MixinEnvironment;
import org.spongepowered.asm.mixin.extensibility.IMixinConfigPlugin;
import org.spongepowered.asm.mixin.extensibility.IMixinInfo;
import org.spongepowered.asm.mixin.transformer.ClassInfo;
import org.spongepowered.asm.mixin.transformer.IMixinTransformer;
import org.spongepowered.asm.mixin.transformer.ext.Extensions;
import org.spongepowered.asm.mixin.transformer.ext.IExtension;
import org.spongepowered.asm.mixin.transformer.ext.IExtensionRegistry;
import org.spongepowered.asm.mixin.transformer.ext.ITargetClassContext;

final class ㅤ࣮ࣤ࣪ implements MixinSquaredExtension, Predicate<IMixinInfo>, IExtension {
    static final IExtension ㅤࣦࣵࣥ = new ㅤ࣮ࣤ࣪();
    static final Predicate<IExtension> ㅤࣺ࣬ࣾ;
    private static final Set<String> ㅤ࣮࣭ࣺ;
    private static final Class<?> ㅤࣦࣨࣻ;
    private static final Field ㅤ࣯ࣴ࣪;
    private static MethodHandle ㅤࣱࣳࣥ;
    private static Set<MixinCanceller> ㅤࣥࣼࣷ;

    private ㅤ࣮ࣤ࣪() {
    }

    public boolean checkActive(MixinEnvironment var1) {
        return true;
    }

    public void preApply(ITargetClassContext var1) {
        try {
            ((SortedSet)ㅤ࣯ࣴ࣪.get(var1)).removeIf(this);
        } catch (Throwable var2) {
            throw new RuntimeException(var2);
        }
    }

    public void postApply(ITargetClassContext var1) {
    }

    public void export(MixinEnvironment var1, String var2, boolean var3, ClassNode var4) {
    }

    public boolean ㅤࣦࣵࣥ(IMixinInfo var1) {
        IMixinConfigPlugin var2;
        Class var10;
        if ((var10 = (var2 = var1.getConfig().getPlugin()) == null ? null : var2.getClass()) != MixinConfigPlugin.class
            && var10 != com.gtocore.config.MixinConfigPlugin.class) {
            String var11 = var1.getClassName();
            boolean var3 = false;
            if (ㅤ࣮࣭ࣺ.contains(var11)) {
                var3 = true;
            } else {
                int var4;
                List var9;
                String[] var5 = new String[var4 = (var9 = var1.getTargetClasses()).size()];

                for (int var6 = 0; var6 < var4; var6++) {
                    String var7;
                    if ((var7 = ((String)var9.get(var6)).replaceAll("/", ".")).startsWith("com.greg")
                        || var7.startsWith("com.gto")
                        || var7.startsWith("com.hepdd")) {
                        return true;
                    }

                    var5[var6] = var7;
                }

                List var12 = Arrays.asList(var5);
                Iterator var13 = ㅤ࣮࣭ࣺ().iterator();

                while (var13.hasNext()) {
                    if (((MixinCanceller)var13.next()).shouldCancel(var12, var11)) {
                        var3 = true;
                        break;
                    }
                }
            }

            if (var3) {
                MixinConfigPlugin.LOGGER.warn("Cancelled mixin {}.", var11);
            }

            return var3;
        } else {
            if (ㅤࣱࣳࣥ == null) {
                try {
                    ㅤࣱࣳࣥ = MethodHandles.publicLookup()
                        .unreflectGetter(ㅤࣲࣥࣸ.ㅤࣦࣵࣥ(ClassInfo.class, "mixins").ㅤࣺ࣬ࣾ())
                        .asType(MethodType.methodType(Set.class, ClassInfo.class));
                    ㅤࣸࣽࣨ.ㅤࣦࣵࣥ(false);
                } catch (IllegalAccessException var8) {
                    return false;
                }
            }

            return false;
        }
    }

    private static Set<MixinCanceller> ㅤ࣮࣭ࣺ() {
        if (ㅤࣥࣼࣷ == null) {
            try {
                ㅤࣦࣵࣥ();
                ㅤࣥࣼࣷ = ㅤࣲࣥࣸ.<Set<MixinCanceller>>ㅤࣦࣵࣥ(MixinCancellerRegistrar.class, "cancellers").ㅤࣦࣵࣥ();
            } catch (Throwable var1) {
                throw new RuntimeException(var1);
            }
        }

        return ㅤࣥࣼࣷ;
    }

    static void ㅤࣦࣵࣥ() throws Throwable {
        IExtensionRegistry var0;
        ㅤࣲࣥࣸ.<Map>ㅤࣦࣵࣥ(var0 = ((IMixinTransformer)MixinEnvironment.getDefaultEnvironment().getActiveTransformer()).getExtensions(), "extensionMap")
            .ㅤࣦࣵࣥ()
            .entrySet()
            .removeIf(var0x -> ㅤࣺ࣬ࣾ.test((IExtension)var0x.getValue()));
        ㅤࣲࣥࣸ.<List<IExtension>>ㅤࣦࣵࣥ(var0, "extensions").ㅤࣦࣵࣥ().removeIf(ㅤࣺ࣬ࣾ);
        ㅤࣲࣥࣸ var2 = ㅤࣲࣥࣸ.ㅤࣦࣵࣥ(var0, "activeExtensions");
        ArrayList var1;
        (var1 = new ArrayList((Collection)var2.ㅤࣦࣵࣥ())).removeIf(ㅤࣺ࣬ࣾ);
        var2.ㅤࣦࣵࣥ(ImmutableList.copyOf(var1));
    }

    static void ㅤࣺ࣬ࣾ() throws Throwable {
        if (FMLLoader.isProduction()) {
            Configurator.setRootLevel(Level.ERROR);
        }

        ((Extensions)((IMixinTransformer)MixinEnvironment.getDefaultEnvironment().getActiveTransformer()).getExtensions()).add(ㅤࣦࣵࣥ);
    }

    static {
        Predicate var0 = var0x -> var0x == ㅤࣦࣵࣥ ? false : var0x instanceof MixinSquaredExtension;
        if (FMLEnvironment.dist.isClient()) {
            Class var1;
            try {
                var1 = Class.forName("org.embeddedt.embeddium_integrity.MixinTaintDetector", false, ㅤ࣮ࣤ࣪.class.getClassLoader());
            } catch (ClassNotFoundException var3) {
                var1 = null;
            }

            ㅤࣺ࣬ࣾ = var1 == null ? var0 : var0.or(var1::isInstance);
        } else {
            ㅤࣺ࣬ࣾ = var0;
        }

        ㅤ࣮࣭ࣺ = ImmutableSet.of(
            "dev.ftb.mods.ftblibrary.core.mixin.common.ResourceLocationMixin",
            "net.blay09.mods.balm.mixin.LootTableMixin",
            "appeng.mixins.chunkloading.ChunkMapMixin",
            "team.creative.littletiles.mixin.common.collision.BlockCollisionsMixin",
            "gripe._90.arseng.mixin.ScribesTileMixin",
            "io.github.lounode.extrabotany.mixin.client.HUDHandlerMixin",
            new String[]{"org.embeddedt.modernfix.common.mixin.perf.faster_ingredients.IngredientMixin"}
        );

        try {
            (ㅤ࣯ࣴ࣪ = (ㅤࣦࣨࣻ = Class.forName("org.spongepowered.asm.mixin.transformer.TargetClassContext")).getDeclaredField("mixins")).setAccessible(true);
        } catch (Throwable var2) {
            throw new RuntimeException(var2);
        }
    }
}
