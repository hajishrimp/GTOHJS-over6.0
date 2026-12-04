package com.gtolib.utils;

import com.gregtechceu.gtceu.utils.memoization.GTMemoizer;
import com.gtolib.GTOCore;
import com.gtolib.api.fluid.IFluid;
import java.util.function.Supplier;
import me.kall.duplicationless.ext.RegistryEntry;
import net.minecraft.nbt.TagParser;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.material.Fluid;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.registries.ForgeRegistries;
import org.jetbrains.annotations.NotNull;

public final class RegistriesUtils {
    public static boolean ㅤࣦࣵࣥ = false;
    public static final ResourceLocation ㅤࣺ࣬ࣾ = RLUtils.fromNamespaceAndPath("minecraft", "air");

    private RegistriesUtils() {
    }

    public static Item getItem(String var0) {
        return getItem(RLUtils.parse(var0));
    }

    public static Item getItem(String var0, String var1) {
        return getItem(RLUtils.fromNamespaceAndPath(var0, var1));
    }

    public static Item getItem(ResourceLocation var0) {
        Item var1;
        if ((var1 = (Item)ForgeRegistries.ITEMS.getValue(var0)) == Items.AIR && !var0.equals(ㅤࣺ࣬ࣾ)) {
            GTOCore.LOGGER.error("\u672a\u627e\u5230ID\u4e3a{}\u7684\u7269\u54c1", var0);
            return Items.BARRIER;
        } else {
            return var1;
        }
    }

    public static ItemStack getItemStack(String var0) {
        return getItemStack(var0, 1);
    }

    public static ItemStack getItemStack(String var0, int var1) {
        return new ItemStack(getItem(var0), var1);
    }

    public static ItemStack ㅤࣦࣵࣥ(String var0, int var1, String var2) {
        ItemStack var4 = getItemStack(var0, var1);

        try {
            var4.setTag(TagParser.parseTag(var2));
        } catch (Exception var3) {
        }

        return var4;
    }

    public static Supplier<? extends Block> getSupplierBlock(String var0) {
        return GTMemoizer.memoize(() -> getBlock(var0));
    }

    public static Block getBlock(String var0) {
        return (Block)ForgeRegistries.BLOCKS.getValue(RLUtils.parse(var0));
    }

    public static Fluid getFluid(String var0) {
        return getFluid(RLUtils.parse(var0));
    }

    public static Fluid getFluid(ResourceLocation var0) {
        return (Fluid)ForgeRegistries.FLUIDS.getValue(var0);
    }

    public static FluidStack getFluidStack(String var0, int var1) {
        return new FluidStack(getFluid(var0), var1);
    }

    public static String ㅤࣦࣵࣥ(Fluid var0) {
        return ((IFluid)var0).ㅤࣦࣵࣥ();
    }

    public static ResourceLocation getIdLocation(Fluid var0) {
        return ((IFluid)var0).gtolib$getIdLocation();
    }

    @NotNull
    public static ResourceLocation getIdLocation(@NotNull Block var0) {
        return ((RegistryEntry)var0).registry$getName();
    }

    @NotNull
    public static String getId(@NotNull Block var0) {
        return ((RegistryEntry)var0).registry$getName().toString();
    }

    @NotNull
    public static String getId(@NotNull ItemStack var0) {
        return ((RegistryEntry)var0.getItem()).registry$getName().toString();
    }

    @NotNull
    public static String ㅤࣦࣵࣥ(@NotNull Item var0) {
        return ((RegistryEntry)var0).registry$getName().toString();
    }

    @NotNull
    public static ResourceLocation getIdLocation(@NotNull Item var0) {
        return ((RegistryEntry)var0).registry$getName();
    }

    @NotNull
    public static ResourceLocation getIdLocation(@NotNull EntityType<?> var0) {
        return ((RegistryEntry)var0).registry$getName();
    }
}
