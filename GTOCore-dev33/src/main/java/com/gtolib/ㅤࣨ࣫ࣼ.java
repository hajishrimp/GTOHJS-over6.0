package com.gtolib;

import appeng.api.stacks.AEFluidKey;
import appeng.api.stacks.AEItemKey;
import appeng.api.stacks.AEKey;
import com.gregtechceu.gtceu.api.recipe.content.KeyIngredient;
import com.gregtechceu.gtceu.api.recipe.ingredient.FluidContainerIngredient;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraftforge.fluids.FluidStack;
import org.jetbrains.annotations.Nullable;

public final class ㅤࣨ࣫ࣼ {
    private static final AEKey[] ㅤࣦࣵࣥ = new AEKey[0];
    private final Ingredient ㅤࣺ࣬ࣾ;
    @Nullable
    private final FluidContainerIngredient ㅤ࣮࣭ࣺ;
    private final long ㅤࣦࣨࣻ;
    @Nullable
    private AEKey[] ㅤ࣯ࣴ࣪;
    @Nullable
    private AEKey[] ㅤࣱࣳࣥ;

    private ㅤࣨ࣫ࣼ(Ingredient var1, long var2) {
        if (var2 <= 0L) {
            throw new IllegalArgumentException("ingredient amount must be > 0");
        }

        this.ㅤࣺ࣬ࣾ = var1;
        FluidContainerIngredient var4;
        this.ㅤ࣮࣭ࣺ = var1 instanceof FluidContainerIngredient ? (var4 = (FluidContainerIngredient)var1) : null;
        this.ㅤࣦࣨࣻ = var2;
    }

    public static ㅤࣨ࣫ࣼ ㅤࣦࣵࣥ(Ingredient var0, long var1) {
        return new ㅤࣨ࣫ࣼ(var0, var1);
    }

    public long ㅤࣦࣵࣥ() {
        return this.ㅤࣦࣨࣻ;
    }

    public boolean ㅤࣺ࣬ࣾ() {
        return this.ㅤ࣮࣭ࣺ != null;
    }

    public long ㅤ࣮࣭ࣺ() {
        return this.ㅤ࣮࣭ࣺ == null ? 0L : this.ㅤ࣮࣭ࣺ.getAmount();
    }

    public AEKey[] ㅤࣦࣨࣻ() {
        AEKey[] var1 = this.ㅤ࣯ࣴ࣪;
        if (this.ㅤ࣯ࣴ࣪ != null) {
            return var1;
        }

        ItemStack[] var7;
        if ((var7 = this.ㅤࣺ࣬ࣾ.getItems()).length == 0) {
            return this.ㅤ࣯ࣴ࣪ = ㅤࣦࣵࣥ;
        }

        AEKey[] var2 = new AEKey[var7.length];
        int var3 = 0;
        int var4 = var7.length;

        for (int var5 = 0; var5 < var4; var5++) {
            ItemStack var6;
            AEItemKey var9;
            if ((var9 = AEItemKey.of(var6 = var7[var5])) != null) {
                var2[var3++] = var9;
            }
        }

        if (var3 == 0) {
            return this.ㅤ࣯ࣴ࣪ = ㅤࣦࣵࣥ;
        }

        if (var3 != var2.length) {
            var1 = new AEKey[var3];
            System.arraycopy(var2, 0, var1, 0, var3);
            var2 = var1;
        }

        return this.ㅤ࣯ࣴ࣪ = var2;
    }

    public AEKey[] ㅤ࣯ࣴ࣪() {
        AEKey[] var1 = this.ㅤࣱࣳࣥ;
        if (this.ㅤࣱࣳࣥ != null) {
            return var1;
        }

        if (this.ㅤ࣮࣭ࣺ == null) {
            return this.ㅤࣱࣳࣥ = ㅤࣦࣵࣥ;
        }

        KeyIngredient var7;
        if ((var7 = this.ㅤ࣮࣭ࣺ.getFluid()) == null) {
            return this.ㅤࣱࣳࣥ = ㅤࣦࣵࣥ;
        }

        long var3 = Math.max(1L, this.ㅤ࣮࣭ࣺ.getAmount());
        FluidStack[] var8;
        if ((var8 = var7.getFluids((int)Math.min(2147483647L, var3))).length == 0) {
            return this.ㅤࣱࣳࣥ = ㅤࣦࣵࣥ;
        }

        AEKey[] var2 = new AEKey[var8.length];
        int var10 = 0;
        int var4 = var8.length;

        for (int var5 = 0; var5 < var4; var5++) {
            FluidStack var6;
            if ((var6 = var8[var5]) != null && !var6.isEmpty()) {
                var2[var10++] = AEFluidKey.of(var6);
            }
        }

        if (var10 == 0) {
            return this.ㅤࣱࣳࣥ = ㅤࣦࣵࣥ;
        }

        if (var10 != var2.length) {
            var1 = new AEKey[var10];
            System.arraycopy(var2, 0, var1, 0, var10);
            var2 = var1;
        }

        return this.ㅤࣱࣳࣥ = var2;
    }

    public boolean ㅤࣱࣳࣥ() {
        return this.ㅤ࣯ࣴ࣪ != null;
    }

    public void ㅤࣥࣼࣷ() {
        this.ㅤ࣯ࣴ࣪ = null;
        this.ㅤࣱࣳࣥ = null;
    }

    public boolean ㅤࣦࣵࣥ(ItemStack var1) {
        return var1 != null && !var1.isEmpty() ? this.ㅤࣺ࣬ࣾ.test(var1) : false;
    }

    @Nullable
    public AEKey ㅤࣹࣳࣷ() {
        AEKey[] var1;
        return (var1 = this.ㅤࣦࣨࣻ()).length == 0 ? null : var1[0];
    }
}
