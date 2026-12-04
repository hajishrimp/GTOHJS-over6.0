package com.gtolib.utils;

import com.gregtechceu.gtceu.api.GTValues;
import com.gregtechceu.gtceu.api.data.chemical.material.Material;
import com.gregtechceu.gtceu.api.data.tag.TagPrefix;
import com.gregtechceu.gtceu.api.recipe.GTRecipeType;
import com.gregtechceu.gtceu.common.data.GTRecipeTypes;
import com.gregtechceu.gtceu.utils.GTUtil;
import com.gto.fastcollection.fastutil.O2OOpenCacheHashMap;
import com.gto.fastcollection.fastutil.OpenCacheHashSet;
import com.gtocore.common.data.GTORecipeTypes;
import com.gtocore.config.GTORules;
import com.gtolib.ㅤࣺ࣭࣪;
import com.gtolib.api.data.GTODimensions;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.locks.Lock;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collector;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.GlobalPos;
import net.minecraft.core.NonNullList;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.tags.BiomeTags;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.fluids.FluidStack;
import org.apache.logging.log4j.Level;
import org.apache.logging.log4j.core.config.Configurator;

public final class GTOUtils {
    public static final BiConsumer ㅤࣦࣵࣥ = (var0, var1) -> {};
    public static final ExecutorService ASYNC_SINGLE_THREAD_EXECUTOR = Executors.newSingleThreadExecutor(var0 -> {
        Thread var1;
        (var1 = new Thread(var0)).setDaemon(true);
        var1.setPriority(1);
        return var1;
    });

    private GTOUtils() {
    }

    public static <T> Consumer<T> ㅤࣦࣵࣥ() {
        return GTUtil.NOOP_CONSUMER;
    }

    public static <T> T ㅤࣦࣵࣥ(Object var0) {
        return (T)var0;
    }

    @SafeVarargs
    public static <T> T[] array(T... var0) {
        return (T[])var0;
    }

    public static void ㅤࣦࣵࣥ(Lock var0, Runnable var1) {
        asyncExecute(() -> {
            var0.lock();

            try {
                var1.run();
                return;
            } catch (Throwable var4) {
                Configurator.setRootLevel(Level.DEBUG);
                var4.printStackTrace();
            } finally {
                var0.unlock();
            }
        });
    }

    public static void asyncExecute(Runnable var0) {
        ASYNC_SINGLE_THREAD_EXECUTOR.execute(var0);
    }

    public static void gc() {
        asyncExecute(System::gc);
    }

    public static int getGeneratorAmperage(int var0) {
        return var0 > 0 && var0 < 4 ? 2 : 1;
    }

    public static int getGeneratorEfficiency(GTRecipeType var0, int var1) {
        int var2 = 105 - 5 * var1;
        if (var0 == GTRecipeTypes.STEAM_TURBINE_FUELS) {
            var2 = 135 - var1 * 35;
        }

        if (var0 == GTORecipeTypes.NAQUADAH_REACTOR) {
            var2 = 100 + 50 * (var1 - 5);
        }

        if (var0 == GTORecipeTypes.THERMAL_GENERATOR_FUELS) {
            var2 = 100 - var1 * 25;
        }

        return var2 + GTORules.FUEL_EFFICIENCY_OFFSET.ㅤࣦࣵࣥ();
    }

    public static boolean isGeneration(TagPrefix var0, Material var1) {
        Predicate var2;
        return (var2 = var0.generationCondition()) == null ? true : var2.test(var1);
    }

    public static boolean ㅤࣦࣵࣥ(double var0) {
        return GTValues.RNG.nextDouble() < var0;
    }

    public static boolean ㅤࣦࣵࣥ(ServerPlayer var0) {
        Vec3 var1 = var0.position();
        if (!var0.level()
            .getEntitiesOfClass(
                Monster.class, new AABB(var1.x() - 8.0, var1.y() - 5.0, var1.z() - 8.0, var1.x() + 8.0, var1.y() + 5.0, var1.z() + 8.0), var0x -> true
            )
            .isEmpty()) {
            var0.displayClientMessage(Component.translatable("gtocore.not_safe"), true);
            return false;
        } else {
            return true;
        }
    }

    public static int adjacentBlock(Function<Direction, Block> var0, Block var1) {
        int var2 = 0;
        Direction[] var3 = GTUtil.DIRECTIONS;
        int var4 = GTUtil.DIRECTIONS.length;

        for (int var5 = 0; var5 < var4; var5++) {
            Direction var6 = var3[var5];
            if (var0.apply(var6) == var1) {
                var2++;
            }
        }

        return var2;
    }

    public static double ㅤࣦࣵࣥ(BlockPos var0, BlockPos var1) {
        long var2 = (long)var1.getX() - var0.getX();
        long var4 = (long)var1.getY() - var0.getY();
        long var6 = (long)var1.getZ() - var0.getZ();
        return Math.sqrt(var2 * var2 + var4 * var4 + var6 * var6);
    }

    public static int getVoltageMultiplier(Material var0) {
        int var1;
        if ((var1 = var0.getBlastTemperature()) > 8460) {
            return GTValues.VA[3];
        } else if (var1 > 2700) {
            return GTValues.VA[2];
        } else {
            return var1 > 0 ? GTValues.VA[1] : GTValues.VA[0];
        }
    }

    public static double getSunIntensity(long var0) {
        if ((var0 = var0 % 24000L) >= 1200L && var0 < 6000L) {
            return Math.pow((var0 - 1200L) / 4800.0, 2.0) * 100.0;
        } else {
            return var0 >= 6000L && var0 < 12000L ? Math.pow((12000L - var0) / 6000.0, 2.0) * 100.0 : 0.0;
        }
    }

    public static boolean canSeeSunClearly(net.minecraft.world.level.Level var0, BlockPos var1) {
        if (!var0.canSeeSky(var1.above())) {
            return false;
        } else if (GTODimensions.isVoid(var0)) {
            return true;
        } else {
            Biome var2 = (Biome)var0.getBiome(var1.above()).value();
            if (!var0.isRaining() || !var2.warmEnoughToRain(var1.above()) && !var2.coldEnoughToSnow(var1.above())) {
                return var0.getBiome(var1.above()).is(BiomeTags.IS_END) ? false : var0.isDay();
            } else {
                return false;
            }
        }
    }

    public static Map<String, Ingredient> ㅤࣦࣵࣥ(NonNullList<Ingredient> var0) {
        O2OOpenCacheHashMap var1 = new O2OOpenCacheHashMap();
        OpenCacheHashSet var2 = new OpenCacheHashSet();
        char var3 = 'A';
        Iterator var6 = var0.iterator();

        while (var6.hasNext()) {
            Ingredient var4;
            if ((var4 = (Ingredient)var6.next()) != Ingredient.EMPTY && !var2.contains(var4)) {
                String var5 = String.valueOf(var3++);
                var1.put(var5, var4);
                var2.add(var4);
            }
        }

        return var1;
    }

    public static String[] ㅤࣦࣵࣥ(NonNullList<Ingredient> var0, Map<String, Ingredient> var1, int var2, int var3) {
        String[] var4 = new String[var3];

        for (int var5 = 0; var5 < var3; var5++) {
            StringBuilder var6 = new StringBuilder();

            for (int var7 = 0; var7 < var2; var7++) {
                Ingredient var8;
                if ((var8 = (Ingredient)var0.get(var7 + var2 * var5)) == Ingredient.EMPTY) {
                    var6.append(" ");
                } else {
                    Iterator var9 = var1.entrySet().iterator();

                    while (var9.hasNext()) {
                        Entry var10;
                        if (((Ingredient)(var10 = (Entry)var9.next()).getValue()).equals(var8)) {
                            var6.append((String)var10.getKey());
                            break;
                        }
                    }
                }
            }

            var4[var5] = var6.toString();
        }

        return var4;
    }

    public static GlobalPos ㅤࣦࣵࣥ(String var0, long var1) {
        if (var0.isEmpty()) {
            return null;
        }

        if (var1 == 0L) {
            return null;
        }

        ResourceLocation var3;
        return (var3 = ResourceLocation.tryParse(var0)) == null ? null : GlobalPos.of(GTODimensions.getDimensionKey(var3), BlockPos.of(var1));
    }

    public static ItemStack loadItemStack(CompoundTag var0) {
        return GTUtil.loadItemStack(var0);
    }

    public static FluidStack loadFluidStack(CompoundTag var0) {
        return FluidStack.loadFluidStackFromNBT(var0);
    }

    public static void fastRemoveBlock(net.minecraft.world.level.Level var0, BlockPos var1, boolean var2, boolean var3) {
        ㅤࣺ࣭࣪.ㅤࣦࣵࣥ(var0, var1, var2, var3);
    }

    public static Collector<Component, MutableComponent, MutableComponent> ㅤࣦࣵࣥ(Component var0) {
        return Collector.of(
            Component::empty,
            (var1, var2) -> var1.append((Component)(var1.getString().isEmpty() ? var2 : Component.empty().append(var0).append(var2))),
            (var1, var2) -> var1.append(var2.getString().isEmpty() ? var2 : Component.empty().append(var0).append(var2))
        );
    }
}
