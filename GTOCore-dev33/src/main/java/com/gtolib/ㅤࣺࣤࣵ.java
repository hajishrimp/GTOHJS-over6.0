package com.gtolib;

import appeng.api.crafting.IPatternDetails;
import appeng.api.stacks.AEKey;
import appeng.api.stacks.AEKeyLongMap;
import appeng.api.stacks.GenericStack;
import appeng.crafting.pattern.AECraftingPattern;
import appeng.crafting.pattern.AEProcessingPattern;
import appeng.crafting.pattern.AESmithingTablePattern;
import appeng.crafting.pattern.AEStonecuttingPattern;
import java.util.Iterator;
import java.util.List;
import net.minecraft.network.chat.Component;

public final class ㅤࣺࣤࣵ {
    public final AEKey ㅤࣦࣵࣥ;
    public final List<GenericStack> ㅤࣺ࣬ࣾ;
    public final List<GenericStack> ㅤ࣮࣭ࣺ;
    public final long ㅤࣦࣨࣻ;
    public final long ㅤ࣯ࣴ࣪;
    public final long ㅤࣱࣳࣥ;

    public ㅤࣺࣤࣵ(GenericStack[] var1, GenericStack[] var2, AEKey var3) {
        this.ㅤࣦࣵࣥ = var3;
        this.ㅤࣺ࣬ࣾ = ㅤࣼࣧ࣪.ㅤࣦࣵࣥ(var1);
        this.ㅤ࣮࣭ࣺ = ㅤࣼࣧ࣪.ㅤࣦࣵࣥ(var2);
        this.ㅤࣦࣨࣻ = ㅤࣺ࣬ࣾ(this.ㅤࣺ࣬ࣾ, var3);
        this.ㅤ࣯ࣴ࣪ = ㅤࣺ࣬ࣾ(this.ㅤ࣮࣭ࣺ, var3);
        this.ㅤࣱࣳࣥ = this.ㅤ࣯ࣴ࣪ - this.ㅤࣦࣨࣻ;
        if (this.ㅤ࣯ࣴ࣪ <= 0L) {
            throw new IllegalArgumentException(Component.translatable("gtocore.crafting2.error.no_target_output", new Object[]{var3.toString()}).getString());
        }

        if (this.ㅤࣱࣳࣥ <= 0L) {
            throw new IllegalArgumentException(
                Component.translatable("gtocore.crafting2.error.no_net_output", new Object[]{var3.toString(), this.ㅤࣦࣨࣻ, this.ㅤ࣯ࣴ࣪}).getString()
            );
        }
    }

    public static ㅤࣺࣤࣵ ㅤࣦࣵࣥ(IPatternDetails var0, AEKey var1) {
        if (var0 instanceof AEProcessingPattern var6) {
            return new ㅤࣺࣤࣵ(var6.getSparseInputs(), var6.getSparseOutputs(), var1);
        } else if (var0 instanceof AECraftingPattern) {
            AECraftingPattern var5;
            GenericStack[] var7 = ㅤࣼࣧ࣪.ㅤࣦࣵࣥ(var5 = (AECraftingPattern)var0, true);
            return new ㅤࣺࣤࣵ(var7, new GenericStack[]{var5.getPrimaryOutput()}, var1);
        } else if (var0 instanceof AEStonecuttingPattern var4) {
            return new ㅤࣺࣤࣵ(new GenericStack[]{new GenericStack(var4.getInput(), 1L)}, var4.getOutputs(), var1);
        } else if (var0 instanceof AESmithingTablePattern var3) {
            GenericStack[] var2 = new GenericStack[]{
                new GenericStack(var3.getTemplate(), 1L), new GenericStack(var3.getBase(), 1L), new GenericStack(var3.getAddition(), 1L)
            };
            return new ㅤࣺࣤࣵ(var2, var3.getOutputs(), var1);
        } else {
            throw new IllegalArgumentException(
                Component.translatable("gtocore.crafting2.error.unsupported_pattern", new Object[]{String.valueOf(var0)}).getString()
            );
        }
    }

    public boolean ㅤࣦࣵࣥ() {
        return ㅤࣦࣵࣥ(this.ㅤࣺ࣬ࣾ, this.ㅤࣦࣵࣥ) != null && this.ㅤࣱࣳࣥ > 0L;
    }

    public ㅤࣷࣻࣧ ㅤࣦࣵࣥ(long var1, IPatternDetails var3) {
        return this.ㅤࣦࣵࣥ(var1, 1L, var3);
    }

    public ㅤࣷࣻࣧ ㅤࣦࣵࣥ(long var1, long var3, IPatternDetails var5) {
        long var6 = this.ㅤࣱࣳࣥ > 0L ? (long)Math.ceil((double)var1 / this.ㅤࣱࣳࣥ) : var1;
        long var8 = Math.min(var3, var6);
        AEKeyLongMap var20 = new AEKeyLongMap();
        AEKeyLongMap var4 = new AEKeyLongMap();
        Iterator var12 = this.ㅤࣺ࣬ࣾ.iterator();

        while (var12.hasNext()) {
            GenericStack var13;
            AEKey var10 = (var13 = (GenericStack)var12.next()).what();
            long var14 = var13.amount();
            GenericStack var11;
            long var16;
            if ((var11 = ㅤࣦࣵࣥ(this.ㅤ࣮࣭ࣺ, var10)) != null) {
                long var18;
                var16 = (var18 = var14 - var11.amount()) > 0L ? var14 * var8 + (var6 - var8) * var18 : var14 * var8;
            } else {
                var16 = var14 * var6;
            }

            if (var16 > 0L) {
                var20.put(var10, var16);
            }
        }

        var12 = this.ㅤ࣮࣭ࣺ.iterator();

        while (var12.hasNext()) {
            GenericStack var24;
            AEKey var21 = (var24 = (GenericStack)var12.next()).what();
            long var25 = Math.max(var24.amount() - ㅤࣺ࣬ࣾ(this.ㅤࣺ࣬ࣾ, var21), 0L);
            var4.put(var21, var25 * var6);
        }

        if (var4.containsKey(this.ㅤࣦࣵࣥ)) {
            long var23 = Math.max(Math.max(this.ㅤࣱࣳࣥ * var6, var4.getLong(this.ㅤࣦࣵࣥ)), var1);
            var4.put(this.ㅤࣦࣵࣥ, var23);
        }

        return new ㅤࣷࣻࣧ(var5, this.ㅤࣦࣵࣥ, var1, var1, var6, this.ㅤࣱࣳࣥ, this, var20, var4, var8);
    }

    public long ㅤࣦࣵࣥ(long var1, long var3, long var5) {
        if (this.ㅤࣱࣳࣥ <= 0L) {
            throw new IllegalArgumentException(Component.translatable("gtocore.crafting2.error.not_self_increase").getString());
        }

        long var7 = Math.max(var3, 0L);
        long var9 = Math.max(var1, 0L);
        long var11 = Math.max(var5, 1L);
        if (!this.ㅤࣦࣵࣥ()) {
            return var9;
        }

        long var13;
        if ((var13 = ㅤࣦࣵࣥ(var7, this.ㅤࣱࣳࣥ)) > var11) {
            return Math.max(var9 - this.ㅤࣦࣨࣻ * var11, 0L);
        }

        long var15 = var9 - var7;
        long var17 = var9 - this.ㅤࣦࣨࣻ * var13;
        return Math.max(0L, Math.max(var15, var17));
    }

    private static long ㅤࣦࣵࣥ(long var0, long var2) {
        if (var0 <= 0L) {
            return 0L;
        }

        long var4 = var0 / var2;
        return var0 % var2 == 0L ? var4 : var4 + 1L;
    }

    private static GenericStack ㅤࣦࣵࣥ(List<GenericStack> var0, AEKey var1) {
        Iterator var3 = var0.iterator();

        while (var3.hasNext()) {
            GenericStack var2;
            if ((var2 = (GenericStack)var3.next()).what() == var1) {
                return var2;
            }
        }

        return null;
    }

    private static long ㅤࣺ࣬ࣾ(List<GenericStack> var0, AEKey var1) {
        GenericStack var2;
        return (var2 = ㅤࣦࣵࣥ(var0, var1)) == null ? 0L : var2.amount();
    }
}
