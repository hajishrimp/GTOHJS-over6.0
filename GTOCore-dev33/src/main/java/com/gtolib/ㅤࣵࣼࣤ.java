package com.gtolib;

import appeng.api.crafting.IPatternDetails;
import appeng.api.networking.IGrid;
import appeng.api.networking.crafting.CalculationStrategy;
import appeng.api.networking.crafting.ICraftingPlan;
import appeng.api.networking.crafting.ICraftingService;
import appeng.api.networking.crafting.ICraftingSimulationRequester;
import appeng.api.stacks.AEKey;
import appeng.api.stacks.GenericStack;
import appeng.api.stacks.KeyCounter;
import appeng.crafting.CraftingPlan;
import appeng.crafting.pattern.AECraftingPattern;
import appeng.crafting.pattern.AEProcessingPattern;
import appeng.crafting.pattern.AESmithingTablePattern;
import appeng.crafting.pattern.AEStonecuttingPattern;
import com.gto.fastcollection.fastutil.O2IOpenCacheHashMap;
import com.gto.fastcollection.fastutil.O2OOpenCacheHashMap;
import com.gto.fastcollection.fastutil.OpenCacheHashSet;
import com.gtocore.config.GTOConfig;
import it.unimi.dsi.fastutil.objects.Object2LongMaps;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import it.unimi.dsi.fastutil.objects.ObjectListIterator;
import it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet;
import it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet;
import it.unimi.dsi.fastutil.objects.Reference2LongMap.Entry;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import java.util.PriorityQueue;
import java.util.Set;
import java.util.function.Supplier;
import net.minecraft.network.chat.Component;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class ㅤࣵࣼࣤ {
    private static final Logger ㅤࣦࣵࣥ = LoggerFactory.getLogger("GTO Core");

    private ㅤࣵࣼࣤ() {
    }

    public static ICraftingPlan ㅤࣦࣵࣥ(IGrid var0, KeyCounter var1, ICraftingSimulationRequester var2, AEKey var3, long var4, CalculationStrategy var6) {
        return ㅤࣦࣵࣥ(var0, var1, var2, var3, var4, var6, () -> GTOConfig.INSTANCE.devMode.aeLog ? ㅤࣽࣼࣧ.MAIN : ㅤࣽࣼࣧ.NONE);
    }

    public static ICraftingPlan ㅤࣦࣵࣥ(
        IGrid var0, KeyCounter var1, ICraftingSimulationRequester var2, AEKey var3, long var4, CalculationStrategy var6, Supplier<ㅤࣽࣼࣧ> var7
    ) {
        try {
            if (ㅤࣸࣽࣨ.ㅤࣦࣵࣥ()) {
                throw new RuntimeException();
            }

            ㅤࣸࣽࣨ var8;
            (var8 = new ㅤࣸࣽࣨ()).ㅤࣦࣵࣥ(Component.translatable("gtocore.crafting2.stage.request"));
            var8.ㅤࣦࣵࣥ(Component.translatable("gtocore.crafting2.stage.init_components"));
            Set var22 = var0.getCraftingService().getCraftingProviders().getEmittableKeys();
            var8.ㅤࣦࣵࣥ(Component.translatable("gtocore.crafting2.stage.init_plan"));
            ㅤࣣࣷࣥ var24 = ㅤࣦࣵࣥ(var3, var8);
            var8.ㅤࣺ࣬ࣾ();
            var8.ㅤࣦࣵࣥ(Component.translatable("gtocore.crafting2.stage.map_components"));
            ㅤࣦࣵࣥ(var24, var0.getCraftingService());
            var8.ㅤࣺ࣬ࣾ();
            var8.ㅤࣦࣵࣥ(Component.translatable("gtocore.crafting2.stage.extract_scc"));
            List var25 = ㅤࣺ࣬ࣾ(var24);
            var8.ㅤࣺ࣬ࣾ();
            var8.ㅤࣦࣵࣥ(Component.translatable("gtocore.crafting2.stage.scc_components"));
            ㅤࣦࣵࣥ(var24, var25);
            var8.ㅤࣺ࣬ࣾ();
            var8.ㅤࣦࣵࣥ(Component.translatable("gtocore.crafting2.stage.multi_path"));
            ㅤ࣮࣭ࣺ(var24);
            var8.ㅤࣺ࣬ࣾ();
            var8.ㅤࣦࣵࣥ(Component.translatable("gtocore.crafting2.stage.topo_sort"));
            ㅤࣦࣨࣻ(var24);
            var8.ㅤࣺ࣬ࣾ();
            var8.ㅤࣺ࣬ࣾ();
            var8.ㅤࣦࣵࣥ(Component.translatable("gtocore.crafting2.stage.strategy", new Object[]{var6.name()}));

            long var26 = switch (var6) {
                case REPORT_MISSING_ITEMS -> {
                    ㅤࣦࣵࣥ(var1, var24, var4, var0, var8, var3);
                    yield var24.ㅤ࣮ࣽࣨ.get();
                }
                case CRAFT_LESS -> ㅤࣺ࣬ࣾ(var1, var24, var4, var0, var8, var3);
                default -> throw new MatchException(null, null);
            };
            var8.ㅤࣺ࣬ࣾ();
            System.out.print(var8.ㅤࣦࣵࣥ((ㅤࣽࣼࣧ)var7.get()));
            ㅤࣦࣵࣥ(var24.usedItems());
            ㅤࣦࣵࣥ(var24.emittedItems());
            ㅤࣦࣵࣥ(var24.missingItems());
            var24.ㅤ࣮࣭ࣺ().object2LongEntrySet().removeIf(var0x -> var0x.getLongValue() <= 0L);

            for (AEKey var20 : var22) {
                long var14;
                if ((var14 = var24.missingItems().get(var20)) > 0L) {
                    var24.emittedItems().add(var20, var14);
                    var24.missingItems().remove(var20);
                }
            }

            CraftingPlan var19;
            (var19 = new CraftingPlan(
                    new GenericStack(var3, var26),
                    var24.bytes(),
                    var24.ㅤ࣯ࣴ࣪.get(),
                    false,
                    var24.usedItems(),
                    var24.emittedItems(),
                    var24.missingItems(),
                    var24.ㅤ࣮࣭ࣺ()
                ))
                .setGtocore$allocations(var24.ㅤࣥࣼࣷ);
            return var19;
        } catch (ㅤࣰ࣮ࣤ var16) {
            for (Component var23 : var16.ㅤࣦࣵࣥ) {
                ㅤࣱࣹ࣬.ㅤࣦࣵࣥ(var2.getActionSource(), var23);
                ㅤࣦࣵࣥ.error(var23.toString());
            }

            return new CraftingPlan(
                new GenericStack(var3, 1L), 1L, true, false, new KeyCounter(), new KeyCounter(), new KeyCounter(), Object2LongMaps.emptyMap()
            );
        } catch (Exception var17) {
            System.err.println(var17);
            StackTraceElement[] var9;
            int var10 = (var9 = var17.getStackTrace()).length;

            for (int var11 = 0; var11 < var10; var11++) {
                StackTraceElement var12 = var9[var11];
                System.err.println(var12);
            }

            var17.printStackTrace(System.err);
            throw var17;
        }
    }

    private static long ㅤࣺ࣬ࣾ(KeyCounter var0, ㅤࣣࣷࣥ var1, long var2, IGrid var4, ㅤࣸࣽࣨ var5, AEKey var6) {
        if (ㅤ࣮࣭ࣺ(var0, var1, var2, var4, var5, var6)) {
            return var2;
        }

        long var7 = var2;
        long var9 = 0L;
        long var11 = var2 - 1L;

        while (var9 < var11) {
            long var13;
            var7 = var13 = var9 + (var11 - var9 + 1L) / 2L;
            if (ㅤ࣮࣭ࣺ(var0, var1, var13, var4, var5, var6)) {
                var9 = var13;
            } else {
                var11 = var13 - 1L;
            }
        }

        long var15 = var9 > 0L ? var9 : var2;
        if (var7 != var15) {
            ㅤ࣮࣭ࣺ(var0, var1, var15, var4, var5, var6);
        }

        return var15;
    }

    private static boolean ㅤ࣮࣭ࣺ(KeyCounter var0, ㅤࣣࣷࣥ var1, long var2, IGrid var4, ㅤࣸࣽࣨ var5, AEKey var6) {
        ㅤࣦࣵࣥ(var0, var1, var2, var4, var5, var6);
        return !var1.ㅤ࣯ࣴ࣪.get();
    }

    private static void ㅤࣦࣵࣥ(KeyCounter var0) {
        Iterator var1 = var0.iterator();

        while (var1.hasNext()) {
            if (((Entry)var1.next()).getLongValue() <= 0L) {
                var1.remove();
            }
        }
    }

    public static void ㅤࣦࣵࣥ(KeyCounter var0, ㅤࣣࣷࣥ var1, long var2, IGrid var4) {
        var1.ㅤࣦࣵࣥ(var2);
        var1.ㅤࣦࣵࣥ(var0, var4);
        var1.ㅤࣦࣵࣥ();
        Iterator var5 = var1.ㅤࣺ࣬ࣾ().iterator();

        while (var5.hasNext()) {
            ㅤ࣮ࣻࣽ var6;
            if ((var6 = ((ㅤࣦࣣࣨ)var5.next()).ㅤࣦࣨࣻ()) != null) {
                var6.ㅤࣦࣵࣥ();
            }
        }
    }

    public static void ㅤࣦࣵࣥ(ㅤࣣࣷࣥ var0, long var1) {
        ㅤࣰࣵࣻ.ㅤࣺ࣬ࣾ(var0.ㅤࣩࣴࣻ, var0.finalOutput().what(), var1);
        Iterator var3 = var0.ㅤࣺ࣬ࣾ().iterator();

        while (var3.hasNext()) {
            ㅤࣦࣣࣨ var2;
            if ((var2 = (ㅤࣦࣣࣨ)var3.next()).ㅤࣺ࣬ࣾ == var0.ㅤࣲ࣯ࣣ && ㅤࣦࣵࣥ(var2)) {
                throw new ㅤࣰ࣮ࣤ(ㅤࣱࣹ࣬.ㅤࣺ࣬ࣾ(var2.ㅤࣺ࣬ࣾ));
            }
        }

        Iterator var4 = var0.ㅤ࣮࣭ࣺ.iterator();

        while (var4.hasNext()) {
            ㅤࣦࣣࣨ var6;
            ㅤࣦࣣࣨ var10000 = var6 = (ㅤࣦࣣࣨ)var4.next();
            var10000.ㅤࣦࣵࣥ(var10000.ㅤࣺ࣬ࣾ, ㅤࣰࣵࣻ.ㅤࣦࣵࣥ(var0.ㅤࣩࣴࣻ, var6.ㅤࣺ࣬ࣾ), var0, var0);
            var0.ㅤࣹࣳࣷ.incrementAndGet();
        }

        Iterator var5 = var0.ㅤ࣮࣭ࣺ.iterator();

        while (var5.hasNext()) {
            ㅤ࣮ࣻࣽ var7;
            if ((var7 = ((ㅤࣦࣣࣨ)var5.next()).ㅤࣦࣨࣻ()) != null) {
                var0.ㅤࣦࣨࣻ.addAll(var7.ㅤࣦࣨࣻ);
            }
        }
    }

    private static boolean ㅤࣦࣵࣥ(ㅤࣦࣣࣨ var0) {
        if (var0 instanceof ㅤ࣭࣭ࣵ) {
            ㅤ࣭࣭ࣵ var3;
            return (var3 = (ㅤ࣭࣭ࣵ)var0).ㅤࣲࣦࣻ.ㅤࣦࣵࣥ();
        } else if (var0 instanceof ㅤࣲ࣮࣬) {
            ㅤࣲ࣮࣬ var2;
            return (var2 = (ㅤࣲ࣮࣬)var0).ㅤࣲࣦࣻ.ㅤࣦࣵࣥ();
        } else {
            ㅤ࣯ࣾࣾ var1;
            return var0 instanceof ㅤ࣯ࣾࣾ ? (var1 = (ㅤ࣯ࣾࣾ)var0).ㅤࣲࣦࣻ.ㅤࣦࣵࣥ() : false;
        }
    }

    public static void ㅤࣦࣵࣥ(KeyCounter var0, ㅤࣣࣷࣥ var1, long var2, IGrid var4, ㅤࣸࣽࣨ var5, AEKey var6) {
        var5.ㅤࣦࣵࣥ(Component.translatable("gtocore.crafting2.stage.calculate", new Object[]{var6.getDisplayName(), var2}));
        var5.ㅤࣦࣵࣥ(Component.translatable("gtocore.crafting2.stage.init_data"));
        ㅤࣦࣵࣥ(var0, var1, var2, var4);
        var5.ㅤࣺ࣬ࣾ();
        var5.ㅤࣦࣵࣥ(Component.translatable("gtocore.crafting2.stage.main_request"));
        ㅤࣦࣵࣥ(var1, var2);
        var5.ㅤࣺ࣬ࣾ();
        var5.ㅤࣦࣵࣥ(Component.translatable("gtocore.crafting2.stage.sort_plan"));
        ㅤࣦࣵࣥ(var1);
        var5.ㅤࣺ࣬ࣾ();
        var5.ㅤࣺ࣬ࣾ();
    }

    public static void ㅤࣦࣵࣥ(ㅤࣣࣷࣥ var0) {
        ㅤࣰࣵࣻ.ㅤࣦࣵࣥ(var0.ㅤࣩࣴࣻ).reference2LongEntrySet().fastForEach(var1 -> {
            long var2;
            if ((var2 = var1.getLongValue()) > 0L) {
                long var4;
                if ((var4 = var0.ㅤࣦࣵࣥ((AEKey)var1.getKey(), var2, false)) > 0L) {
                    var0.ㅤ࣭ࣤࣳ.add((AEKey)var1.getKey(), var4);
                    var0.ㅤ࣯ࣴ࣪.set(true);
                }
            }
        });
    }

    public static ㅤࣣࣷࣥ ㅤࣦࣵࣥ(AEKey var0, ㅤࣸࣽࣨ var1) {
        return new ㅤࣣࣷࣥ(var0, var1);
    }

    public static void ㅤࣦࣵࣥ(ㅤࣣࣷࣥ var0, ICraftingService var1) {
        ArrayDeque var2 = new ArrayDeque();
        ReferenceOpenHashSet var3;
        (var3 = new ReferenceOpenHashSet()).add(var0.ㅤࣲ࣯ࣣ);
        var2.add(var0.ㅤࣲ࣯ࣣ);

        while (!var2.isEmpty()) {
            AEKey var4 = (AEKey)var2.poll();
            ReferenceOpenHashSet var5 = new ReferenceOpenHashSet();

            for (IPatternDetails var7 : var1.getCraftingFor(var4)) {
                var5.add(var7);
            }

            ObjectIterator var13 = var5.iterator();

            while (var13.hasNext()) {
                IPatternDetails var14 = (IPatternDetails)var13.next();
                Component var11 = var4.getDisplayName();
                var0.ㅤࣦࣵࣥ.ㅤࣦࣵࣥ(Component.translatable("gtocore.crafting2.stage.build_component", new Object[]{var11}), ㅤࣽࣼࣧ.DETAIL);

                ㅤࣦࣣࣨ var15;
                try {
                    var15 = ㅤࣦࣵࣥ(var4, var14, var0);
                } catch (Exception var10) {
                    String var8 = var10.getMessage() != null ? var10.getMessage() : var10.getClass().getSimpleName();
                    throw new ㅤࣱ࣯࣯(Component.translatable("gtocore.crafting2.error.build_component", new Object[]{var11, var8}), var14, null, var10);
                }

                if (var15 == null) {
                    throw new ㅤࣱ࣯࣯(Component.translatable("gtocore.crafting2.error.component_undefined", new Object[]{var11, String.valueOf(var14)}), var14);
                }

                ArrayList var9;
                if (!(var9 = (ArrayList)var0.ㅤࣺ࣬ࣾ.computeIfAbsent(var4, var0x -> new ArrayList())).contains(var15)) {
                    var9.add(var15);
                }

                for (AEKey var12 : var15.ㅤࣦࣵࣥ()) {
                    if (var3.add(var12)) {
                        var2.offer(var12);
                    }
                }

                var0.ㅤࣦࣵࣥ.ㅤࣺ࣬ࣾ();
            }
        }
    }

    private static ㅤࣦࣣࣨ ㅤࣦࣵࣥ(AEKey var0, IPatternDetails var1, ㅤࣣࣷࣥ var2) {
        if (!(var1 instanceof AEProcessingPattern) && !(var1 instanceof AEStonecuttingPattern) && !(var1 instanceof AESmithingTablePattern)) {
            if (var1 instanceof AECraftingPattern) {
                AECraftingPattern var3;
                if (ㅤ࣭࣭ࣵ.ㅤࣦࣵࣥ(var3 = (AECraftingPattern)var1)) {
                    return new ㅤ࣭࣭ࣵ(var0, var3, var2);
                }

                if (ㅤ࣯ࣾࣾ.ㅤࣦࣵࣥ(var3)) {
                    return new ㅤ࣯ࣾࣾ(var0, var3, var2);
                }
            }

            return null;
        } else {
            return ㅤࣲ࣮࣬.ㅤࣦࣵࣥ(var1) ? new ㅤࣲ࣮࣬(var0, var1, var2) : null;
        }
    }

    static List<ㅤࣦࣣࣨ> ㅤࣦࣵࣥ(ㅤࣣࣷࣥ var0, ㅤࣦࣣࣨ var1) {
        ArrayList var2 = new ArrayList();

        for (AEKey var3 : var1.ㅤࣦࣵࣥ()) {
            ArrayList var5;
            if ((var5 = (ArrayList)var0.ㅤࣺ࣬ࣾ.get(var3)) != null) {
                var2.addAll(var5);
            }
        }

        return var2;
    }

    public static List<List<ㅤࣦࣣࣨ>> ㅤࣺ࣬ࣾ(ㅤࣣࣷࣥ var0) {
        LinkedHashSet var1 = new LinkedHashSet();
        ObjectIterator var2 = var0.ㅤࣺ࣬ࣾ.values().iterator();

        while (var2.hasNext()) {
            ArrayList var3 = (ArrayList)var2.next();
            var1.addAll(var3);
        }

        ㅤࣵࣼࣤ.ㅤࣩࣸࣻ var6 = new ㅤࣵࣼࣤ.ㅤࣩࣸࣻ(var0);

        for (ㅤࣦࣣࣨ var4 : var1) {
            if (!var6.ㅤࣺ࣬ࣾ.containsKey(var4)) {
                var6.ㅤࣦࣵࣥ(var4);
            }
        }

        ArrayList var9 = new ArrayList(var6.ㅤࣱࣳࣥ.size());

        for (Set var7 : var6.ㅤࣱࣳࣥ) {
            var9.add(ㅤࣦࣵࣥ(var0, var7));
        }

        return var9;
    }

    private static List<ㅤࣦࣣࣨ> ㅤࣦࣵࣥ(ㅤࣣࣷࣥ var0, Set<ㅤࣦࣣࣨ> var1) {
        OpenCacheHashSet var2 = new OpenCacheHashSet();
        O2IOpenCacheHashMap var3;
        (var3 = new O2IOpenCacheHashMap()).defaultReturnValue(-1);
        ArrayList var4 = new ArrayList();

        for (ㅤࣦࣣࣨ var6 : var1) {
            List var7;
            if (!var2.contains(var6) && (var7 = ㅤࣦࣵࣥ(var0, var1, var6, var2, var3, var4)) != null) {
                return var7;
            }
        }

        throw new ㅤࣺ࣭ࣸ(Component.translatable("gtocore.crafting2.error.no_cycle_order"), var1);
    }

    private static List<ㅤࣦࣣࣨ> ㅤࣦࣵࣥ(ㅤࣣࣷࣥ var0, Set<ㅤࣦࣣࣨ> var1, ㅤࣦࣣࣨ var2, OpenCacheHashSet<ㅤࣦࣣࣨ> var3, O2IOpenCacheHashMap<ㅤࣦࣣࣨ> var4, ArrayList<ㅤࣦࣣࣨ> var5) {
        var3.add(var2);
        var4.put(var2, var5.size());
        var5.add(var2);

        for (ㅤࣦࣣࣨ var7 : ㅤࣦࣵࣥ(var0, var2)) {
            if (var1.contains(var7)) {
                int var8;
                if ((var8 = var4.getInt(var7)) != -1) {
                    return new ArrayList<>(var5.subList(var8, var5.size()));
                }

                List var9;
                if (!var3.contains(var7) && (var9 = ㅤࣦࣵࣥ(var0, var1, var7, var3, var4, var5)) != null) {
                    return var9;
                }
            }
        }

        var5.remove(var5.size() - 1);
        var4.removeInt(var2);
        return null;
    }

    public static void ㅤࣦࣵࣥ(ㅤࣣࣷࣥ var0, List<List<ㅤࣦࣣࣨ>> var1) {
        for (List var2 : var1) {
            LinkedHashSet var3 = new LinkedHashSet();

            for (ㅤࣦࣣࣨ var5 : var2) {
                var3.add(var5.ㅤࣺ࣬ࣾ);
            }

            for (AEKey var15 : var3) {
                ㅤࣦࣣࣨ var10 = null;
                Iterator var6 = var2.iterator();

                while (var6.hasNext()) {
                    ㅤࣦࣣࣨ var7;
                    if ((var7 = (ㅤࣦࣣࣨ)var6.next()).ㅤࣺ࣬ࣾ == var15) {
                        var10 = var7;
                        break;
                    }
                }

                if (var10 != null) {
                    List var16;
                    if (!ㅤࣱࣲ࣭.ㅤࣦࣵࣥ(var16 = ㅤࣼࣧ࣪.ㅤࣦࣵࣥ(var2, var10))) {
                        throw new ㅤࣱ࣯࣯(
                            Component.translatable("gtocore.crafting2.error.composite_undefined", new Object[]{var15.getDisplayName(), String.valueOf(var16)}),
                            null,
                            var16,
                            null
                        );
                    }

                    ㅤࣱࣲ࣭ var19 = new ㅤࣱࣲ࣭(var15, var16, var0);
                    ArrayList var11 = var0.ㅤࣦࣵࣥ(var15);
                    ArrayList var17;
                    (var17 = new ArrayList(var11.size() + 1)).add(var19);

                    for (ㅤࣦࣣࣨ var20 : var11) {
                        if (!var2.contains(var20)) {
                            var17.add(var20);
                        }
                    }

                    OpenCacheHashSet var13 = new OpenCacheHashSet();
                    ArrayList var21 = new ArrayList(var17.size());

                    for (ㅤࣦࣣࣨ var8 : var17) {
                        if (var13.add(var8)) {
                            var21.add(var8);
                        }
                    }

                    var0.ㅤࣺ࣬ࣾ.put(var15, var21);
                }
            }
        }
    }

    public static void ㅤ࣮࣭ࣺ(ㅤࣣࣷࣥ var0) {
        ObjectIterator var1 = var0.ㅤࣺ࣬ࣾ.reference2ObjectEntrySet().iterator();

        while (var1.hasNext()) {
            it.unimi.dsi.fastutil.objects.Reference2ObjectMap.Entry var2;
            ArrayList var3;
            if (ㅤ࣮ࣳࣽ.ㅤࣦࣵࣥ(var3 = (ArrayList)(var2 = (it.unimi.dsi.fastutil.objects.Reference2ObjectMap.Entry)var1.next()).getValue())) {
                ㅤ࣮ࣳࣽ var4 = new ㅤ࣮ࣳࣽ((AEKey)var2.getKey(), var3, var0);
                var3.clear();
                var3.add(var4);
            }
        }
    }

    public static void ㅤࣦࣨࣻ(ㅤࣣࣷࣥ var0) {
        ArrayList var1;
        if ((var1 = (ArrayList)var0.ㅤࣺ࣬ࣾ.get(var0.ㅤࣲ࣯ࣣ)) != null && !var1.isEmpty()) {
            ReferenceLinkedOpenHashSet var2 = new ReferenceLinkedOpenHashSet();
            ArrayDeque var3 = new ArrayDeque();

            for (ㅤࣦࣣࣨ var4 : var1) {
                if (var2.add(var4)) {
                    var3.addLast(var4);
                }
            }

            while (!var3.isEmpty()) {
                for (AEKey var5 : ㅤ࣮࣭ࣺ(var10 = (ㅤࣦࣣࣨ)var3.removeFirst())) {
                    for (ㅤࣦࣣࣨ var7 : ㅤࣦࣵࣥ(var0, var10, var5)) {
                        if (var2.add(var7)) {
                            var3.addLast(var7);
                        }
                    }
                }
            }

            O2OOpenCacheHashMap var11 = new O2OOpenCacheHashMap(var2.size() << 1);
            O2IOpenCacheHashMap var16;
            (var16 = new O2IOpenCacheHashMap(var2.size())).defaultReturnValue(0);
            ObjectListIterator var17 = var2.iterator();

            while (var17.hasNext()) {
                ㅤࣦࣣࣨ var20 = (ㅤࣦࣣࣨ)var17.next();
                var11.put(var20, new ArrayList());
                var16.put(var20, 0);
            }

            var17 = var2.iterator();

            while (var17.hasNext()) {
                ㅤࣦࣣࣨ var21;
                for (AEKey var12 : ㅤ࣮࣭ࣺ(var21 = (ㅤࣦࣣࣨ)var17.next())) {
                    for (ㅤࣦࣣࣨ var13 : ㅤࣦࣵࣥ(var0, var21, var12)) {
                        if (var2.contains(var13) && var13 != var21) {
                            ((ArrayList)var11.get(var21)).add(var13);
                            var16.addTo(var13, 1);
                        }
                    }
                }
            }

            PriorityQueue var19 = new PriorityQueue<>(ㅤࣵࣼࣤ::ㅤࣦࣵࣥ);
            var16.object2IntEntrySet().fastForEach(var1x -> {
                if (var1x.getIntValue() == 0) {
                    var19.add((ㅤࣦࣣࣨ)var1x.getKey());
                }
            });
            ArrayList var22 = new ArrayList(var2.size());

            while (!var19.isEmpty()) {
                ㅤࣦࣣࣨ var24 = (ㅤࣦࣣࣨ)var19.remove();
                var22.add(var24);

                for (ㅤࣦࣣࣨ var25 : (ArrayList)var11.get(var24)) {
                    var16.addTo(var25, -1);
                    if (var16.getInt(var25) == 0) {
                        var19.add(var25);
                    }
                }
            }

            if (var22.size() != var2.size()) {
                throw new ㅤࣺ࣭ࣸ(Component.translatable("gtocore.crafting2.error.topo_sort"), var22);
            }

            var0.ㅤ࣮࣭ࣺ = var22;
        }
    }

    private static int ㅤࣦࣵࣥ(ㅤࣦࣣࣨ var0, ㅤࣦࣣࣨ var1) {
        if (var0.ㅤࣺ࣬ࣾ != var1.ㅤࣺ࣬ࣾ) {
            return 0;
        } else {
            boolean var2 = var0 instanceof ㅤࣱࣲ࣭;
            boolean var3 = var1 instanceof ㅤࣱࣲ࣭;
            if (var2 && !var3) {
                return -1;
            } else {
                return !var2 && var3 ? 1 : 0;
            }
        }
    }

    private static Set<AEKey> ㅤࣺ࣬ࣾ(ㅤࣦࣣࣨ var0) {
        if (!(var0 instanceof ㅤࣱࣲ࣭ var3)) {
            return Collections.emptySet();
        } else {
            LinkedHashSet var1 = new LinkedHashSet();

            for (ㅤࣦࣣࣨ var2 : var3.ㅤࣦࣵࣥ) {
                var1.add(var2.ㅤࣺ࣬ࣾ);
            }

            return var1;
        }
    }

    private static Set<AEKey> ㅤ࣮࣭ࣺ(ㅤࣦࣣࣨ var0) {
        LinkedHashSet var1 = new LinkedHashSet<>(var0.ㅤࣦࣵࣥ());
        if (var0 instanceof ㅤࣱࣲ࣭) {
            Iterator var2 = ㅤࣺ࣬ࣾ(var0).iterator();

            while (var2.hasNext()) {
                AEKey var3;
                if (!Objects.equals(var3 = (AEKey)var2.next(), var0.ㅤࣺ࣬ࣾ)) {
                    var1.add(var3);
                }
            }
        }

        return var1;
    }

    private static List<ㅤࣦࣣࣨ> ㅤࣦࣵࣥ(ㅤࣣࣷࣥ var0, ㅤࣦࣣࣨ var1, AEKey var2) {
        ArrayList var3;
        if ((var3 = (ArrayList)var0.ㅤࣺ࣬ࣾ.get(var2)) == null) {
            return Collections.emptyList();
        }

        if (!ㅤࣺ࣬ࣾ(var1).contains(var2)) {
            return var3;
        }

        ArrayList var5 = new ArrayList(var3.size());
        Iterator var4 = var3.iterator();

        while (var4.hasNext()) {
            ㅤࣦࣣࣨ var6;
            if (!((var6 = (ㅤࣦࣣࣨ)var4.next()) instanceof ㅤࣱࣲ࣭)) {
                var5.add(var6);
            }
        }

        return var5;
    }

    static final class ㅤࣩࣸࣻ {
        final ㅤࣣࣷࣥ ㅤࣦࣵࣥ;
        final O2IOpenCacheHashMap<ㅤࣦࣣࣨ> ㅤࣺ࣬ࣾ = new O2IOpenCacheHashMap();
        final O2IOpenCacheHashMap<ㅤࣦࣣࣨ> ㅤ࣮࣭ࣺ = new O2IOpenCacheHashMap();
        final ArrayDeque<ㅤࣦࣣࣨ> ㅤࣦࣨࣻ = new ArrayDeque<>();
        final OpenCacheHashSet<ㅤࣦࣣࣨ> ㅤ࣯ࣴ࣪ = new OpenCacheHashSet();
        final ArrayList<Set<ㅤࣦࣣࣨ>> ㅤࣱࣳࣥ = new ArrayList<>();
        int ㅤࣥࣼࣷ;

        ㅤࣩࣸࣻ(ㅤࣣࣷࣥ var1) {
            this.ㅤࣦࣵࣥ = var1;
            this.ㅤࣺ࣬ࣾ.defaultReturnValue(-1);
            this.ㅤ࣮࣭ࣺ.defaultReturnValue(-1);
        }

        void ㅤࣦࣵࣥ(ㅤࣦࣣࣨ var1) {
            this.ㅤࣺ࣬ࣾ.put(var1, this.ㅤࣥࣼࣷ);
            this.ㅤ࣮࣭ࣺ.put(var1, this.ㅤࣥࣼࣷ);
            this.ㅤࣥࣼࣷ++;
            this.ㅤࣦࣨࣻ.addFirst(var1);
            this.ㅤ࣯ࣴ࣪.add(var1);

            for (ㅤࣦࣣࣨ var3 : ㅤࣵࣼࣤ.ㅤࣦࣵࣥ(this.ㅤࣦࣵࣥ, var1)) {
                if (!this.ㅤࣺ࣬ࣾ.containsKey(var3)) {
                    this.ㅤࣦࣵࣥ(var3);
                    this.ㅤ࣮࣭ࣺ.put(var1, Math.min(this.ㅤ࣮࣭ࣺ.getInt(var1), this.ㅤ࣮࣭ࣺ.getInt(var3)));
                } else if (this.ㅤ࣯ࣴ࣪.contains(var3)) {
                    this.ㅤ࣮࣭ࣺ.put(var1, Math.min(this.ㅤ࣮࣭ࣺ.getInt(var1), this.ㅤࣺ࣬ࣾ.getInt(var3)));
                }
            }

            if (this.ㅤ࣮࣭ࣺ.getInt(var1) == this.ㅤࣺ࣬ࣾ.getInt(var1)) {
                ReferenceLinkedOpenHashSet var4 = new ReferenceLinkedOpenHashSet();

                ㅤࣦࣣࣨ var5;
                do {
                    var5 = this.ㅤࣦࣨࣻ.removeFirst();
                    this.ㅤ࣯ࣴ࣪.remove(var5);
                    var4.add(var5);
                } while (var5 != var1);

                if (var4.size() > 1) {
                    this.ㅤࣱࣳࣥ.add(var4);
                }
            }
        }
    }
}
