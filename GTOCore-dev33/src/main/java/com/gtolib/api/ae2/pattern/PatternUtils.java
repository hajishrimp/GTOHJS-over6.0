package com.gtolib.api.ae2.pattern;

import appeng.api.crafting.PatternDetailsHelper;
import appeng.api.stacks.AEItemKey;
import appeng.api.stacks.AEKey;
import appeng.api.stacks.AEKeyTypes;
import appeng.api.stacks.GenericStack;
import appeng.util.ConfigInventory;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.Nullable;

public class PatternUtils {
    public static void mulPatternEncodingArea(ConfigInventory var0, ConfigInventory var1, int var2) {
        GenericStack[] var3;
        if ((var3 = ㅤࣦࣵࣥ(var1, var2)) != null) {
            GenericStack[] var5;
            if ((var5 = ㅤࣦࣵࣥ(var0, var2)) != null) {
                for (int var4 = 0; var4 < var3.length; var4++) {
                    if (var3[var4] != null) {
                        var1.setStack(var4, var3[var4]);
                    }
                }

                for (int var6 = 0; var6 < var5.length; var6++) {
                    if (var5[var6] != null) {
                        var0.setStack(var6, var5[var6]);
                    }
                }
            }
        }
    }

    private static GenericStack[] ㅤࣦࣵࣥ(ConfigInventory var0, int var1) {
        boolean var2;
        if (!(var2 = var1 > 0)) {
            var1 = -var1;
        }

        GenericStack[] var3 = new GenericStack[var0.size()];

        for (int var4 = 0; var4 < var0.size(); var4++) {
            GenericStack var5;
            if ((var5 = var0.getStack(var4)) != null) {
                if (var2) {
                    if (var1 * var5.amount() > 2147483647L) {
                        return null;
                    }

                    var3[var4] = new GenericStack(var5.what(), var1 * var5.amount());
                } else {
                    if (var5.amount() % var1 != 0L) {
                        return null;
                    }

                    var3[var4] = new GenericStack(var5.what(), var5.amount() / var1);
                }
            }
        }

        return var3;
    }

    public static void ㅤࣦࣵࣥ(ConfigInventory var0) {
        GenericStack[] var1 = new GenericStack[var0.size()];

        for (int var2 = 0; var2 < var0.size(); var2++) {
            var1[var2] = null;
            if (var0.getStack(var2) != null) {
                for (int var3 = 1; var3 < var0.size(); var3++) {
                    GenericStack var4;
                    if ((var4 = var0.getStack((var2 + var3) % var0.size())) != null) {
                        var1[var2] = var4;
                        break;
                    }
                }
            }
        }

        for (int var5 = 0; var5 < var1.length; var5++) {
            var0.setStack(var5, var1[var5]);
        }
    }

    @Nullable
    public static ItemStack ㅤࣦࣵࣥ(AEItemKey var0, long var1, String var3) {
        if (var0 != null && var1 > 0L && var3 != null && !var3.isEmpty()) {
            ItemStack var5;
            if ((var5 = var0.toStack()).hasCustomHoverName()) {
                var5.resetHoverName();
            }

            AEItemKey var4 = AEItemKey.of(var5);
            var0 = AEItemKey.of(var5.copy().setHoverName(Component.literal(var3)));
            return PatternDetailsHelper.encodeProcessingPattern(
                new GenericStack[]{new GenericStack(var4, var1)}, new GenericStack[]{new GenericStack(var0, var1)}
            );
        } else {
            return null;
        }
    }

    @Nullable
    public static ItemStack ㅤࣦࣵࣥ(GenericStack var0) {
        AEKey var1 = var0.what();
        long var2 = var0.amount();
        if (var1.getType() == AEKeyTypes.ITEMS && var2 > 0L) {
            AEItemKey var4;
            if ((var4 = (AEItemKey)var1).toStack().hasCustomHoverName()) {
                String var6 = var4.toStack().getHoverName().getString();
                ItemStack var5;
                (var5 = var4.toStack()).resetHoverName();
                return ㅤࣦࣵࣥ(AEItemKey.of(var5), var2, var6);
            } else {
                return null;
            }
        } else {
            return null;
        }
    }
}
