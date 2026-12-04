package com.gtolib.api.machine.trait;

import appeng.api.stacks.AEItemKey;
import appeng.api.stacks.AEKeyType;
import appeng.api.stacks.KeyVisitor;
import com.gregtechceu.gtceu.api.data.chemical.ChemicalHelper;
import com.gregtechceu.gtceu.api.data.chemical.material.Material;
import com.gregtechceu.gtceu.api.data.chemical.material.stack.MaterialStack;
import com.gregtechceu.gtceu.api.machine.MetaMachine;
import com.gregtechceu.gtceu.api.machine.trait.NotifiableStackInventory;
import com.gregtechceu.gtceu.api.recipe.GTRecipeType;
import com.gregtechceu.gtceu.api.recipe.content.KeyIngredient;
import com.gregtechceu.gtceu.api.recipe.handler.IO;
import com.gregtechceu.gtceu.api.recipe.handler.PlanScratch;
import com.gto.recipesearch.IntLongMap;
import com.gtocore.api.data.tag.GTOTagPrefix;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class NotifiableConnectingRodHandler extends NotifiableStackInventory {
    @Nullable
    private Material ㅤࣦࣵࣥ;
    private boolean ㅤࣺ࣬ࣾ;
    private final ItemStack[] ㅤ࣮࣭ࣺ = new ItemStack[1];

    public NotifiableConnectingRodHandler(MetaMachine var1) {
        super(var1, 1, IO.IN, IO.BOTH);
        this.storage.setFilter(var0 -> ChemicalHelper.getPrefix(var0.getItem()) == GTOTagPrefix.CONNECTING_ROD);
    }

    @Nullable
    public Material getRodMaterial() {
        if (!this.ㅤࣺ࣬ࣾ) {
            this.ㅤࣺ࣬ࣾ();
        }

        return this.ㅤࣦࣵࣥ;
    }

    public void onContentsChanged() {
        this.ㅤࣺ࣬ࣾ();
        super.onContentsChanged();
    }

    private void ㅤࣺ࣬ࣾ() {
        MaterialStack var1 = this.storage.stacks[0] != null ? ChemicalHelper.getMaterialStack(this.storage.stacks[0].getItem()) : MaterialStack.EMPTY;
        this.ㅤࣦࣵࣥ = var1.isEmpty() ? null : var1.material();
        this.ㅤࣺ࣬ࣾ = true;
    }

    private static boolean ㅤࣦࣵࣥ(ItemStack var0) {
        return !var0.isEmpty() && var0.getDamageValue() <= var0.getMaxDamage() - 1;
    }

    public boolean isNotConsumable() {
        return false;
    }

    public void addToSearchMap(@NotNull IntLongMap var1, @NotNull GTRecipeType var2) {
        this.getSearchMap(var2).setTo(var1);
    }

    public long available(AEKeyType var1, KeyIngredient var2) {
        ItemStack[] var6 = this.storage.stacks;
        int var3 = this.storage.stacks.length;

        for (int var4 = 0; var4 < var3; var4++) {
            ItemStack var5;
            if (ㅤࣦࣵࣥ(var5 = var6[var4]) && KeyIngredient.acceptsStack(var2, var5)) {
                return 9223372036854775807L;
            }
        }

        return 0L;
    }

    public long reserveInput(PlanScratch var1, int var2, AEKeyType var3, int var4, KeyIngredient var5, long var6, boolean var8) {
        ItemStack[] var9 = this.storage.stacks;
        int var10 = 0;

        for (int var11 = this.storage.size; var10 < var11; var10++) {
            ItemStack var12;
            if (ㅤࣦࣵࣥ(var12 = var9[var10]) && KeyIngredient.acceptsStack(var5, var12)) {
                var1.logCustom(var2, var10, var4, var6, var3, var8, false);
                return var6;
            }
        }

        return 0L;
    }

    public boolean commitInput(PlanScratch var1, int var2, AEKeyType var3) {
        ItemStack[] var8 = this.storage.stacks;
        int var4 = var1.logSize();

        for (int var5 = 0; var5 < var4; var5++) {
            if (var1.logMember(var5) == var2 && !var1.logIsFluid(var5) && var1.logConsumes(var5) && !ㅤࣦࣵࣥ(var8[var1.logToken(var5)])) {
                return false;
            }
        }

        this.ㅤ࣮࣭ࣺ[0] = null;

        for (int var9 = 0; var9 < var4; var9++) {
            if (var1.logMember(var9) == var2 && !var1.logIsFluid(var9) && var1.logConsumes(var9)) {
                int var6 = var1.logToken(var9);
                ItemStack var7 = var8[var6];
                if (this.ㅤ࣮࣭ࣺ[var6] == null) {
                    this.ㅤ࣮࣭ࣺ[var6] = var7.copy();
                }

                var7.setDamageValue(var7.getDamageValue() + 1);
            }
        }

        int var10 = 0;

        for (int var11 = this.storage.size; var10 < var11; var10++) {
            if (this.ㅤ࣮࣭ࣺ[var10] != null) {
                if (var8[var10].getDamageValue() > var8[var10].getMaxDamage() - 1) {
                    this.storage.setStackInSlot(var10, ItemStack.EMPTY);
                } else {
                    this.storage.onContentsChanged(var10);
                }
            }
        }

        return true;
    }

    public void rollbackInput(PlanScratch var1, int var2, AEKeyType var3) {
        int var4 = 0;

        for (int var5 = this.storage.size; var4 < var5; var4++) {
            if (this.ㅤ࣮࣭ࣺ[var4] != null) {
                this.storage.setStackInSlot(var4, this.ㅤ࣮࣭ࣺ[var4]);
                this.ㅤ࣮࣭ࣺ[var4] = null;
            }
        }
    }

    public boolean forEachKey(AEKeyType var1, KeyVisitor var2) {
        ItemStack[] var6 = this.storage.stacks;
        int var3 = this.storage.stacks.length;

        for (int var4 = 0; var4 < var3; var4++) {
            ItemStack var5;
            if (!(var5 = var6[var4]).isEmpty() && var2.visit(AEItemKey.of(var5), 9223372036854775807L)) {
                return true;
            }
        }

        return false;
    }
}
