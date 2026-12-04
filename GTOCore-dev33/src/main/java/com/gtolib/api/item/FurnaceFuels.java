package com.gtolib.api.item;

import com.gregtechceu.gtceu.common.machine.steam.SteamSolidBoilerMachine;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import net.minecraft.core.Holder;
import net.minecraft.core.Holder.Reference;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.block.entity.AbstractFurnaceBlockEntity;
import net.minecraftforge.event.ForgeEventFactory;
import net.minecraftforge.registries.ForgeRegistries;
import org.jetbrains.annotations.Nullable;

public final class FurnaceFuels {
    private static boolean ㅤࣦࣵࣥ;
    @Nullable
    private static Thread ㅤࣺ࣬ࣾ;
    @Nullable
    private static List<FurnaceFuels.ㅤ࣯ࣩࣥ> ㅤ࣮࣭ࣺ;
    private static final List<TagKey<Item>> ㅤࣦࣨࣻ = new ArrayList<>();

    private FurnaceFuels() {
    }

    public static int ㅤࣦࣵࣥ(ItemStack var0, @Nullable RecipeType<?> var1, Map<Reference<Item>, Integer> var2) {
        if (var0.isEmpty()) {
            return 0;
        }

        if (ㅤࣦࣵࣥ && !var0.hasTag()) {
            IItem var3;
            FurnaceFuels.ㅤࣩࣸࣻ var4;
            int var5;
            if ((var5 = FurnaceFuels.ㅤࣩࣸࣻ.ㅤࣦࣵࣥ(var4 = (var3 = (IItem)var0.getItem()).gtolib$getBurnTimes(), var1)) == -2147483648) {
                var5 = ㅤࣺ࣬ࣾ(var0, var1, var2);
                var3.gtolib$setBurnTimes(FurnaceFuels.ㅤࣩࣸࣻ.ㅤࣦࣵࣥ(var4, var1, var5));
            }

            return var5;
        } else {
            return ㅤࣺ࣬ࣾ(var0, var1, var2);
        }
    }

    private static int ㅤࣺ࣬ࣾ(ItemStack var0, @Nullable RecipeType<?> var1, Map<Reference<Item>, Integer> var2) {
        int var3 = var0.getBurnTime(var1);
        return ForgeEventFactory.getItemBurnTime(var0, var3 == -1 ? var2.getOrDefault(ForgeRegistries.ITEMS.getDelegateOrThrow(var0.getItem()), 0) : var3, var1);
    }

    public static void ㅤࣦࣵࣥ() {
        ㅤࣦࣵࣥ = true;

        for (TagKey var1 : ㅤࣦࣨࣻ) {
            for (Holder var2 : BuiltInRegistries.ITEM.getTagOrEmpty(var1)) {
                SteamSolidBoilerMachine.FUEL_CACHE.add((Item)var2.value());
            }
        }
    }

    public static List<FurnaceFuels.ㅤ࣯ࣩࣥ> captureTagFuels() {
        ArrayList var0;
        ㅤ࣮࣭ࣺ = var0 = new ArrayList();
        ㅤࣺ࣬ࣾ = Thread.currentThread();
        AbstractFurnaceBlockEntity.getFuel();
        ㅤࣺ࣬ࣾ = null;
        ㅤ࣮࣭ࣺ = null;
        return var0;
    }

    public static void ㅤࣦࣵࣥ(TagKey<Item> var0, int var1) {
        List var2 = ㅤ࣮࣭ࣺ;
        if (ㅤ࣮࣭ࣺ != null && ㅤࣺ࣬ࣾ == Thread.currentThread()) {
            var2.add(new FurnaceFuels.ㅤ࣯ࣩࣥ(var0, var1));
        }
    }

    public static void ㅤࣦࣵࣥ(TagKey<Item> var0) {
        ㅤࣦࣨࣻ.add(var0);
    }

    public record ㅤ࣯ࣩࣥ(TagKey<Item> tag, int burnTime) {
        public ㅤ࣯ࣩࣥ(TagKey<Item> tag, int burnTime) {
            this.tag = tag;
            this.burnTime = burnTime;
        }
    }

    public static final class ㅤࣩࣸࣻ {
        static final int ㅤࣦࣵࣥ = -2147483648;
        private final RecipeType<?>[] ㅤࣺ࣬ࣾ;
        private final int[] ㅤ࣮࣭ࣺ;

        private ㅤࣩࣸࣻ(RecipeType<?>[] var1, int[] var2) {
            this.ㅤࣺ࣬ࣾ = var1;
            this.ㅤ࣮࣭ࣺ = var2;
        }

        static int ㅤࣦࣵࣥ(@Nullable FurnaceFuels.ㅤࣩࣸࣻ var0, @Nullable RecipeType<?> var1) {
            if (var0 == null) {
                return -2147483648;
            }

            RecipeType[] var2 = var0.ㅤࣺ࣬ࣾ;

            for (int var3 = 0; var3 < var2.length; var3++) {
                if (var2[var3] == var1) {
                    return var0.ㅤ࣮࣭ࣺ[var3];
                }
            }

            return -2147483648;
        }

        static FurnaceFuels.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(@Nullable FurnaceFuels.ㅤࣩࣸࣻ var0, @Nullable RecipeType<?> var1, int var2) {
            if (var0 == null) {
                return new FurnaceFuels.ㅤࣩࣸࣻ(new RecipeType[]{var1}, new int[]{var2});
            }

            int var3 = var0.ㅤࣺ࣬ࣾ.length;
            RecipeType[] var4 = Arrays.copyOf(var0.ㅤࣺ࣬ࣾ, var3 + 1);
            int[] var5 = Arrays.copyOf(var0.ㅤ࣮࣭ࣺ, var3 + 1);
            var4[var3] = var1;
            var5[var3] = var2;
            return new FurnaceFuels.ㅤࣩࣸࣻ(var4, var5);
        }
    }
}
