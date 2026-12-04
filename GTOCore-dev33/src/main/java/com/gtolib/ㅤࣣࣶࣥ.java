package com.gtolib;

import appeng.api.networking.IGrid;
import appeng.api.stacks.AEKey;
import appeng.api.stacks.GenericStack;
import com.google.common.base.Preconditions;
import com.gtocore.integration.ae.PatternContentAccessTerminalPart;
import java.util.Iterator;
import java.util.Objects;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;

public class ㅤࣣࣶࣥ {
    private static final String ㅤࣦࣵࣥ = "in";
    private static final String ㅤࣺ࣬ࣾ = "out";

    ㅤࣣࣶࣥ() {
    }

    public static GenericStack[] ㅤࣦࣵࣥ(CompoundTag var0, IGrid var1) {
        return ㅤࣦࣵࣥ(var0, "in", 81, var1);
    }

    public static GenericStack[] ㅤࣦࣵࣥ(CompoundTag var0) {
        return ㅤࣦࣵࣥ(var0, "out", 27, null);
    }

    public static GenericStack[] ㅤࣦࣵࣥ(CompoundTag var0, String var1, int var2, IGrid var3) {
        Objects.requireNonNull(var0, "Pattern must have a tag.");
        ListTag var8;
        Preconditions.checkArgument((var8 = var0.getList(var1, 10)).size() <= var2, "Cannot use more than " + var2 + " ingredients");
        GenericStack[] var9 = new GenericStack[var8.size()];

        for (int var4 = 0; var4 < var8.size(); var4++) {
            CompoundTag var5;
            if (!(var5 = var8.getCompound(var4)).isEmpty()) {
                GenericStack var6;
                if ((var6 = GenericStack.readTag(var5)) == null) {
                    throw new IllegalArgumentException("Pattern references missing stack: " + var5);
                }

                if (var1.equals("in") && var3 != null) {
                    Iterator var10 = var3.getMachines(PatternContentAccessTerminalPart.class).iterator();

                    while (var10.hasNext()) {
                        PatternContentAccessTerminalPart var7;
                        AEKey var11;
                        if ((var7 = (PatternContentAccessTerminalPart)var10.next()) != null && (var11 = var7.getReplacement(var6.what())) != var6.what()) {
                            var6 = new GenericStack(var11, var6.amount());
                            break;
                        }
                    }
                }

                var9[var4] = var6;
            }
        }

        return var9;
    }

    public static void ㅤࣦࣵࣥ(CompoundTag var0, GenericStack[] var1, GenericStack[] var2) {
        var0.put("in", ㅤࣦࣵࣥ(var1));
        var0.put("out", ㅤࣦࣵࣥ(var2));
    }

    private static ListTag ㅤࣦࣵࣥ(GenericStack[] var0) {
        ListTag var1 = new ListTag();
        boolean var2 = false;

        for (GenericStack var5 : var0) {
            var1.add(GenericStack.writeTag(var5));
            if (var5 != null && var5.amount() > 0L) {
                var2 = true;
            }
        }

        Preconditions.checkArgument(var2, "List passed to pattern must contain at least one stack.");
        return var1;
    }
}
