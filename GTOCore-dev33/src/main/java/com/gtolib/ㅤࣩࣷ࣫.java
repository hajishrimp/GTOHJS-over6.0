package com.gtolib;

import appeng.api.stacks.AEItemKey;
import appeng.api.stacks.AEKey;
import appeng.api.stacks.GenericStack;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import java.util.Arrays;
import net.minecraft.core.NonNullList;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.CraftingRecipe;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.ShapedRecipe;
import org.jetbrains.annotations.Nullable;

public final class ㅤࣩࣷ࣫ {
    public static final int ㅤࣦࣵࣥ = 9;
    private static final int ㅤࣺ࣬ࣾ = 3;
    @Nullable
    private final CraftingRecipe ㅤ࣮࣭ࣺ;
    @Nullable
    private final ResourceLocation ㅤࣦࣨࣻ;
    @Nullable
    private final AEItemKey[] ㅤ࣯ࣴ࣪;
    @Nullable
    private ㅤࣨ࣫ࣼ[] ㅤࣱࣳࣥ;
    private int @Nullable [] ㅤࣥࣼࣷ;
    private final GenericStack[] ㅤࣹࣳࣷ;

    private ㅤࣩࣷ࣫(
        @Nullable CraftingRecipe var1,
        @Nullable ResourceLocation var2,
        @Nullable AEItemKey[] var3,
        @Nullable ㅤࣨ࣫ࣼ[] var4,
        int @Nullable [] var5,
        GenericStack[] var6
    ) {
        if (var6.length == 0) {
            throw new IllegalArgumentException("recipe needs at least one output");
        }

        this.ㅤ࣮࣭ࣺ = var1;
        this.ㅤࣦࣨࣻ = var2;
        this.ㅤ࣯ࣴ࣪ = var3;
        this.ㅤࣱࣳࣥ = var4;
        this.ㅤࣥࣼࣷ = var5;
        this.ㅤࣹࣳࣷ = var6;
    }

    public static ㅤࣩࣷ࣫ ㅤࣦࣵࣥ(CraftingRecipe var0, AEItemKey[] var1, ItemStack var2) {
        return ㅤࣦࣵࣥ(var0, null, var1, var2);
    }

    public static ㅤࣩࣷ࣫ ㅤࣦࣵࣥ(CraftingRecipe var0, @Nullable ResourceLocation var1, AEItemKey[] var2, ItemStack var3) {
        if (var2.length != 9) {
            throw new IllegalArgumentException("grid must have 9 slots");
        } else {
            AEItemKey var4;
            if ((var4 = AEItemKey.of(var3)) == null) {
                throw new IllegalArgumentException("result has no item key: " + var3);
            } else {
                return new ㅤࣩࣷ࣫(var0, var1, (AEItemKey[])var2.clone(), null, null, new GenericStack[]{new GenericStack(var4, var3.getCount())});
            }
        }
    }

    public ㅤࣩࣷ࣫ ㅤࣦࣵࣥ(CraftingRecipe var1) {
        return new ㅤࣩࣷ࣫(var1, this.ㅤࣦࣨࣻ, this.ㅤ࣯ࣴ࣪, this.ㅤࣱࣳࣥ, this.ㅤࣥࣼࣷ, this.ㅤࣹࣳࣷ);
    }

    public static boolean ㅤࣦࣵࣥ(@Nullable AEKey var0) {
        return var0 instanceof AEItemKey var1 ? var1.getReadOnlyStack().hasCraftingRemainingItem() : false;
    }

    @Nullable
    public CraftingRecipe ㅤࣦࣵࣥ() {
        return this.ㅤ࣮࣭ࣺ;
    }

    @Nullable
    public ResourceLocation ㅤࣺ࣬ࣾ() {
        return this.ㅤࣦࣨࣻ;
    }

    @Nullable
    public AEItemKey ㅤࣦࣵࣥ(int var1) {
        return this.ㅤ࣯ࣴ࣪ != null && var1 >= 0 && var1 < 9 ? this.ㅤ࣯ࣴ࣪[var1] : null;
    }

    public boolean ㅤ࣮࣭ࣺ() {
        return this.ㅤ࣯ࣴ࣪ != null;
    }

    public ㅤࣨ࣫ࣼ[] ㅤࣦࣨࣻ() {
        ㅤࣨ࣫ࣼ[] var1 = this.ㅤࣱࣳࣥ;
        if (this.ㅤࣱࣳࣥ != null) {
            return var1;
        }

        CraftingRecipe var6 = this.ㅤ࣮࣭ࣺ;
        if (this.ㅤ࣮࣭ࣺ == null) {
            return this.ㅤࣱࣳࣥ = new ㅤࣨ࣫ࣼ[0];
        }

        NonNullList var7;
        int[] var2 = new int[(var7 = var6.getIngredients()).size()];
        ObjectArrayList var3 = new ObjectArrayList(var7.size());

        for (int var4 = 0; var4 < var7.size() && var4 < 9; var4++) {
            Ingredient var5;
            if (!(var5 = (Ingredient)var7.get(var4)).isEmpty()) {
                var2[var3.size()] = var4;
                var3.add(ㅤࣨ࣫ࣼ.ㅤࣦࣵࣥ(var5, 1L));
            }
        }

        ㅤࣨ࣫ࣼ[] var8 = (ㅤࣨ࣫ࣼ[])var3.toArray(new ㅤࣨ࣫ࣼ[0]);
        int[] var9 = Arrays.copyOf(var2, var8.length);
        this.ㅤࣥࣼࣷ = this.ㅤࣦࣵࣥ(var8, var9);
        return this.ㅤࣱࣳࣥ = var8;
    }

    private int[] ㅤࣦࣵࣥ(ㅤࣨ࣫ࣼ[] var1, int[] var2) {
        int var3;
        int[] var4 = new int[var3 = var1.length];
        AEItemKey[] var5 = this.ㅤ࣯ࣴ࣪;
        if (this.ㅤ࣯ࣴ࣪ == null) {
            for (int var13 = 0; var13 < var3; var13++) {
                var4[var13] = var2[var13];
            }

            return var4;
        } else {
            int var6 = 3;
            int var7 = 3;

            for (int var8 = 0; var8 < 9; var8++) {
                if (var5[var8] != null) {
                    var6 = Math.min(var6, var8 % 3);
                    var7 = Math.min(var7, var8 / 3);
                }
            }

            if (var6 == 3) {
                for (int var18 = 0; var18 < var3; var18++) {
                    var4[var18] = var2[var18];
                }

                return var4;
            } else {
                CraftingRecipe var9 = this.ㅤ࣮࣭ࣺ;
                ShapedRecipe var14;
                int var19;
                if (this.ㅤ࣮࣭ࣺ instanceof ShapedRecipe && (var19 = (var14 = (ShapedRecipe)var9).getWidth()) > 0) {
                    boolean var10 = true;

                    for (int var11 = 0; var11 < var3 && var10; var11++) {
                        int var15 = var2[var11];
                        int var16;
                        if ((var16 = (var7 + var15 / var19) * 3 + var6 + var15 % var19) < 0 || var16 >= 9) {
                            var10 = false;
                            break;
                        }

                        AEItemKey var12;
                        if ((var12 = var5[var16]) != null && var1[var11].ㅤࣦࣵࣥ(var12.getReadOnlyStack())) {
                            var4[var11] = var16;
                        } else {
                            var10 = false;
                        }
                    }

                    if (var10) {
                        return var4;
                    }
                }

                boolean[] var17 = new boolean[9];

                for (int var20 = 0; var20 < var3; var20++) {
                    var4[var20] = -1;

                    for (int var21 = 0; var21 < 9; var21++) {
                        AEItemKey var22;
                        if ((var22 = var5[var21]) != null && !var17[var21] && var1[var20].ㅤࣦࣵࣥ(var22.getReadOnlyStack())) {
                            var4[var20] = var21;
                            var17[var21] = true;
                            break;
                        }
                    }
                }

                return var4;
            }
        }
    }

    public int[] ㅤ࣯ࣴ࣪() {
        this.ㅤࣦࣨࣻ();
        int[] var1 = this.ㅤࣥࣼࣷ;
        return this.ㅤࣥࣼࣷ == null ? new int[0] : var1;
    }

    public int ㅤࣺ࣬ࣾ(int var1) {
        int[] var2 = this.ㅤ࣯ࣴ࣪();
        return var1 >= 0 && var1 < var2.length ? var2[var1] : -1;
    }

    public GenericStack[] ㅤࣱࣳࣥ() {
        return this.ㅤࣹࣳࣷ;
    }

    public AEKey ㅤࣥࣼࣷ() {
        return this.ㅤࣹࣳࣷ[0].what();
    }

    public long ㅤࣹࣳࣷ() {
        return this.ㅤࣹࣳࣷ[0].amount();
    }

    public boolean ㅤࣺ࣬ࣾ(AEKey var1) {
        GenericStack[] var2 = this.ㅤࣹࣳࣷ;
        int var3 = this.ㅤࣹࣳࣷ.length;

        for (int var4 = 0; var4 < var3; var4++) {
            GenericStack var5;
            if ((var5 = var2[var4]).what() == var1) {
                return true;
            }
        }

        return false;
    }

    public long ㅤ࣮࣭ࣺ(AEKey var1) {
        long var2 = 0L;
        GenericStack[] var4 = this.ㅤࣹࣳࣷ;
        int var5 = this.ㅤࣹࣳࣷ.length;

        for (int var6 = 0; var6 < var5; var6++) {
            GenericStack var7;
            if ((var7 = var4[var6]).what() == var1) {
                var2 += var7.amount();
            }
        }

        return var2;
    }

    public boolean ㅤࣦࣵࣥ(ㅤࣩࣷ࣫ var1) {
        if (var1 == null) {
            return false;
        }

        if (this.ㅤࣦࣨࣻ != null && var1.ㅤࣦࣨࣻ != null && this.ㅤࣦࣨࣻ.equals(var1.ㅤࣦࣨࣻ)) {
            return true;
        }

        if (this.ㅤ࣯ࣴ࣪ != null || var1.ㅤ࣯ࣴ࣪ != null) {
            if (this.ㅤ࣯ࣴ࣪ == null || var1.ㅤ࣯ࣴ࣪ == null) {
                return false;
            }

            for (int var2 = 0; var2 < 9; var2++) {
                if (this.ㅤ࣯ࣴ࣪[var2] != var1.ㅤ࣯ࣴ࣪[var2]) {
                    return false;
                }
            }
        }

        if (this.ㅤࣹࣳࣷ.length != var1.ㅤࣹࣳࣷ.length) {
            return false;
        }

        for (int var3 = 0; var3 < this.ㅤࣹࣳࣷ.length; var3++) {
            if (this.ㅤࣹࣳࣷ[var3].what() != var1.ㅤࣹࣳࣷ[var3].what() || this.ㅤࣹࣳࣷ[var3].amount() != var1.ㅤࣹࣳࣷ[var3].amount()) {
                return false;
            }
        }

        return true;
    }

    @Override
    public String toString() {
        return "RecipePattern{" + this.ㅤࣥࣼࣷ() + " x" + this.ㅤࣹࣳࣷ() + ", " + this.ㅤࣹࣳࣷ.length + " outputs}";
    }

    public static ㅤࣩࣷ࣫ ㅤࣦࣵࣥ(@Nullable ResourceLocation var0, @Nullable AEItemKey[] var1, GenericStack[] var2) {
        return new ㅤࣩࣷ࣫(null, var0, var1 == null ? null : (AEItemKey[])var1.clone(), null, null, (GenericStack[])var2.clone());
    }

    @Nullable
    public AEItemKey[] ㅤࣲ࣯ࣣ() {
        return this.ㅤ࣯ࣴ࣪ == null ? null : (AEItemKey[])this.ㅤ࣯ࣴ࣪.clone();
    }

    public void ㅤࣲࣦࣻ() {
        if (this.ㅤ࣮࣭ࣺ != null) {
            ㅤࣨ࣫ࣼ[] var1 = this.ㅤࣱࣳࣥ;
            if (this.ㅤࣱࣳࣥ != null) {
                int var2 = var1.length;

                for (int var3 = 0; var3 < var2; var3++) {
                    ㅤࣨ࣫ࣼ var4;
                    if ((var4 = var1[var3]) != null) {
                        var4.ㅤࣥࣼࣷ();
                    }
                }
            }

            this.ㅤࣱࣳࣥ = null;
            this.ㅤࣥࣼࣷ = null;
        }
    }
}
