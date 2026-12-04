package com.gtolib.utils;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.Fluids;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.FluidUtil;
import net.minecraftforge.fluids.capability.IFluidHandlerItem;
import net.minecraftforge.fluids.capability.IFluidHandler.FluidAction;
import net.minecraftforge.registries.ForgeRegistries;

public final class FluidUtils {
    private FluidUtils() {
    }

    public static String getUnicodeMillibuckets(long var0) {
        return var0 < 1000L ? NumberUtils.formatLong(var0) + " mB" : NumberUtils.formatLong(var0 / 1000L) + " B";
    }

    public static Fluid ㅤࣦࣵࣥ(String var0) {
        Fluid var1;
        return (var1 = (Fluid)ForgeRegistries.FLUIDS.getValue(RLUtils.parse(var0))) == null ? Fluids.EMPTY : var1;
    }

    public static ItemStack ㅤࣦࣵࣥ(ItemLike var0, FluidStack var1) {
        return ㅤࣦࣵࣥ(new ItemStack(var0), var1);
    }

    public static ItemStack ㅤࣦࣵࣥ(ItemStack var0, FluidStack var1) {
        IFluidHandlerItem var2;
        if ((var2 = (IFluidHandlerItem)FluidUtil.getFluidHandler(var0 = var0.copyWithCount(1)).orElse(null)) != null) {
            var2.fill(var1.copy(), FluidAction.EXECUTE);
            return var2.getContainer();
        } else {
            return var0;
        }
    }
}
