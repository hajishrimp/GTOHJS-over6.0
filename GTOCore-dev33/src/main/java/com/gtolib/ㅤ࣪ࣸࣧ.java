package com.gtolib;

import appeng.api.crafting.IPatternDetails;
import appeng.api.crafting.PatternDetailsHelper;
import appeng.api.stacks.AEItemKey;
import appeng.api.stacks.AEKeyTypes;
import appeng.api.stacks.GenericStack;
import appeng.crafting.pattern.AEProcessingPattern;
import appeng.crafting.pattern.EncodedPatternItem;
import java.util.Arrays;
import java.util.List;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

public final class ㅤ࣪ࣸࣧ {
    ㅤ࣪ࣸࣧ() {
    }

    public static ItemStack ㅤࣦࣵࣥ(int var0, boolean var1, AEProcessingPattern var2, long var3, long var5) {
        GenericStack[] var7 = var2.getSparseInputs();
        GenericStack[] var8 = var2.getOutputs();
        if (ㅤࣦࣵࣥ(var7, var0, var1, var3, var5) && ㅤࣦࣵࣥ(var8, var0, var1, 10000000L, 1000000L)) {
            GenericStack[] var9 = new GenericStack[var7.length];
            GenericStack[] var4 = new GenericStack[var8.length];
            ㅤࣦࣵࣥ(var7, var9, var0, var1);
            ㅤࣦࣵࣥ(var8, var4, var0, var1);
            return PatternDetailsHelper.encodeProcessingPattern(var9, var4);
        } else {
            GTOCore.LOGGER.info("\u5185\u90e8\u9519\u8bef\uff1a\u65e0\u6cd5\u6574\u9664 \u6216 \u4e58\u6570\u8fc7\u5927");
            return null;
        }
    }

    public static AEProcessingPattern ㅤࣦࣵࣥ(ItemStack var0, ServerPlayer var1) {
        Item var2;
        if ((var2 = var0.getItem()) instanceof EncodedPatternItem) {
            IPatternDetails var3;
            EncodedPatternItem var4;
            if ((var3 = (var4 = (EncodedPatternItem)var2).decode(var0, var1.level(), false)) instanceof AEProcessingPattern) {
                AEProcessingPattern var5;
                return var5 = (AEProcessingPattern)var3;
            }

            GTOCore.LOGGER
                .info("Ae2BaseProcessingPattern requires a EncodedPatternItem \u610f\u5916\u4e4b\u5185\u7684\u8f93\u5165\uff1a\u975e\u5904\u7406\u6837\u677f");
        } else {
            GTOCore.LOGGER.info("Ae2BaseProcessingPattern requires a EncodedPatternItem \u610f\u5916\u4e4b\u5185\u7684\u8f93\u5165\uff1a\u975eAE\u6837\u677f");
        }

        return null;
    }

    public static GenericStack[] ㅤࣦࣵࣥ(GenericStack[] var0, List<Item> var1) {
        return Arrays.stream(var0).filter(var1x -> !ㅤࣦࣵࣥ(var1x, var1)).toArray(GenericStack[]::new);
    }

    private static boolean ㅤࣦࣵࣥ(GenericStack var0, List<Item> var1) {
        for (Item var2 : var1) {
            if (var0.what().equals(AEItemKey.of(var2))) {
                return true;
            }
        }

        return false;
    }

    private static boolean ㅤࣦࣵࣥ(GenericStack[] var0, int var1, boolean var2, long var3, long var5) {
        if (var2) {
            var2 = var0.length;

            for (int var7 = 0; var7 < var2; var7++) {
                GenericStack var8;
                if ((var8 = var0[var7]) != null && var8.amount() % var1 != 0L) {
                    return false;
                }
            }
        } else {
            var2 = var0.length;

            for (int var13 = 0; var13 < var2; var13++) {
                GenericStack var14;
                if ((var14 = var0[var13]) != null) {
                    if (var14.what().getType().equals(AEKeyTypes.FLUIDS)) {
                        long var9 = var5 * var14.what().getAmountPerUnit();
                        if (var14.amount() * var1 > var9) {
                            return false;
                        }
                    }

                    if (var14.what().getType().equals(AEKeyTypes.ITEMS)) {
                        long var15 = var3 * var14.what().getAmountPerUnit();
                        if (var14.amount() * var1 > var15) {
                            return false;
                        }
                    }
                }
            }
        }

        return true;
    }

    private static void ㅤࣦࣵࣥ(GenericStack[] var0, GenericStack[] var1, int var2, boolean var3) {
        for (int var4 = 0; var4 < var0.length; var4++) {
            if (var0[var4] != null) {
                long var5 = var3 ? var0[var4].amount() / var2 : var0[var4].amount() * var2;
                var1[var4] = new GenericStack(var0[var4].what(), var5);
            }
        }
    }
}
