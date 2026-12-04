package com.gtolib.api.recipe.extension;

import appeng.api.stacks.AEItemKey;
import appeng.api.stacks.AEKey;
import appeng.api.stacks.AEKeyType;
import com.gregtechceu.gtceu.api.data.chemical.ChemicalHelper;
import com.gregtechceu.gtceu.api.machine.MetaMachine;
import com.gregtechceu.gtceu.api.machine.trait.NotifiableStackInventory;
import com.gregtechceu.gtceu.api.recipe.GTRecipe;
import com.gregtechceu.gtceu.api.recipe.GTRecipeDefinition;
import com.gregtechceu.gtceu.api.recipe.GTRecipeType;
import com.gregtechceu.gtceu.api.recipe.content.ContentList;
import com.gregtechceu.gtceu.api.recipe.content.ContentRoll;
import com.gregtechceu.gtceu.api.recipe.content.KeyIngredient;
import com.gregtechceu.gtceu.api.recipe.extension.RecipeExtension;
import com.gregtechceu.gtceu.api.recipe.handler.IO;
import com.gregtechceu.gtceu.api.recipe.handler.IRecipeHandlerHolder;
import com.gregtechceu.gtceu.api.recipe.handler.RecipeHandlerUnit;
import com.gregtechceu.gtceu.api.recipe.info.ItemRecipeInfo;
import com.gregtechceu.gtceu.api.recipe.ui.RecipeInfoBuilder;
import com.gregtechceu.gtceu.api.transfer.key.KeyInventory;
import com.gregtechceu.gtceu.api.transfer.key.Keys;
import com.gregtechceu.gtceu.integration.xei.handlers.item.CycleItemEntryHandler;
import com.gregtechceu.gtceu.uipro.elements.ItemSlot;
import com.gto.datasynclib.DataSyncCodec;
import com.gto.datasynclib.datastream.codec.CombinedCodec;
import com.gto.datasynclib.datastream.codec.ValueOps;
import com.gto.recipesearch.IntLongMap;
import com.gtocore.api.data.tag.GTOTagPrefix;
import com.gtocore.common.data.GTOItems;
import com.gtolib.api.machine.trait.NotifiableNotConsumableItemHandler;
import com.lowdragmc.lowdraglib.jei.IngredientIO;
import java.util.Arrays;
import java.util.List;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

public final class CatalystRecipeExtension extends RecipeExtension<ContentList> {
    public static final CatalystRecipeExtension ㅤࣦࣵࣥ = new CatalystRecipeExtension();
    private static long[] ㅤࣺ࣬ࣾ = new long[64];
    private static int[] ㅤ࣮࣭ࣺ = new int[64];

    private CatalystRecipeExtension() {
        super("catalyst", ㅤࣦࣵࣥ(), false);
    }

    private static DataSyncCodec<ContentList> ㅤࣦࣵࣥ() {
        CombinedCodec var10000 = new CombinedCodec<ContentList>() {
            public void ㅤࣦࣵࣥ(FriendlyByteBuf var1, ContentList var2) {
                var2.toNetwork(var1);
            }

            public ContentList ㅤࣦࣵࣥ(FriendlyByteBuf var1) {
                return ContentList.fromNetwork(var1);
            }

            public Object ㅤࣦࣵࣥ(ValueOps var1, ContentList var2) {
                return var2.toData(var1);
            }

            public ContentList ㅤࣦࣵࣥ(ValueOps var1, Object var2) {
                ContentList var3;
                if ((var3 = ContentList.fromData(var2, var1)).size() * 5 != var1.getList(var2).size()) {
                    throw new IllegalArgumentException("Unknown catalyst ingredient");
                } else {
                    return var3;
                }
            }
        };
        return DataSyncCodec.of(var10000, var10000);
    }

    private static boolean ㅤࣦࣵࣥ(Item var0) {
        return ChemicalHelper.getPrefix(var0) == GTOTagPrefix.CATALYST;
    }

    public static boolean ㅤࣦࣵࣥ(KeyIngredient var0) {
        if (!var0.isItem()) {
            return false;
        }

        AEKey var1;
        AEItemKey var2;
        return (var1 = var0.key()) instanceof AEItemKey ? ㅤࣦࣵࣥ((var2 = (AEItemKey)var1).getItem()) : false;
    }

    private static boolean ㅤࣦࣵࣥ(KeyIngredient var0, ItemStack var1) {
        AEKey var2;
        AEItemKey var3;
        return (var2 = var0.key()) instanceof AEItemKey ? (var3 = (AEItemKey)var2).getItem() == var1.getItem() : false;
    }

    public static ContentList inputs(GTRecipeDefinition var0) {
        return (ContentList)var0.data.getOrDefaultData(ㅤࣦࣵࣥ, ContentList.EMPTY);
    }

    public static ContentList ㅤࣺ࣬ࣾ(GTRecipeDefinition var0) {
        return ContentList.concat(var0.itemInputs, inputs(var0));
    }

    public static NotifiableStackInventory ㅤࣦࣵࣥ(MetaMachine var0, int var1, boolean var2) {
        return new CatalystRecipeExtension.ㅤ࣯ࣩࣥ(var0, var1, var2);
    }

    public static NotifiableNotConsumableItemHandler ㅤࣦࣵࣥ(MetaMachine var0, int var1) {
        return new CatalystRecipeExtension.ㅤࣩࣶࣤ(var0, var1);
    }

    public void extractInput(GTRecipeDefinition var1, IntLongMap var2) {
        ContentList var3 = inputs(var1);

        for (int var4 = 0; var4 < var3.size(); var4++) {
            var1.recipeType.convertIngredient(var3.ingredient(var4), var3.amount(var4), var2);
        }
    }

    public boolean handleInput(IRecipeHandlerHolder var1, RecipeHandlerUnit var2, GTRecipe var3, boolean var4) {
        ContentList var7 = (ContentList)var3.data.getOrDefaultData(ㅤࣦࣵࣥ, ContentList.EMPTY);
        if (!ㅤࣦࣵࣥ(var2, var3, var7, 1L, !var4)) {
            return false;
        }

        if (!var4) {
            int var8 = 0;
            CatalystRecipeExtension.ㅤ࣯ࣩࣥ[] var9;
            var4 = (var9 = (CatalystRecipeExtension.ㅤ࣯ࣩࣥ[])var2.getCapabilities(CatalystRecipeExtension.ㅤ࣯ࣩࣥ.class)).length;

            for (int var5 = 0; var5 < var4; var5++) {
                CatalystRecipeExtension.ㅤ࣯ࣩࣥ var6 = var9[var5];
                System.arraycopy(ㅤ࣮࣭ࣺ, var8, var6.ㅤࣺ࣬ࣾ, 0, var6.storage.size);
                var6.ㅤ࣮࣭ࣺ = var3;
                var8 += var6.storage.size;
            }
        }

        return true;
    }

    public long getParallel(IRecipeHandlerHolder var1, RecipeHandlerUnit var2, GTRecipe var3, long var4) {
        ContentList var20 = (ContentList)var3.data.getOrDefaultData(ㅤࣦࣵࣥ, ContentList.EMPTY);

        for (int var7 = 0; var7 < var20.size(); var7++) {
            long var8;
            if ((var8 = var20.amount(var7)) > 0L) {
                KeyIngredient var10 = var20.ingredient(var7);
                long var11 = 0L;
                CatalystRecipeExtension.ㅤࣩࣸࣻ[] var6;
                int var13 = (var6 = (CatalystRecipeExtension.ㅤࣩࣸࣻ[])var2.getCapabilities(CatalystRecipeExtension.ㅤࣩࣸࣻ.class)).length;

                for (int var14 = 0; var14 < var13; var14++) {
                    CatalystRecipeExtension.ㅤࣩࣸࣻ var15;
                    if ((var15 = var6[var14]) instanceof CatalystRecipeExtension.ㅤࣩࣶࣤ) {
                        CatalystRecipeExtension.ㅤࣩࣶࣤ var23;
                        if ((var23 = (CatalystRecipeExtension.ㅤࣩࣶࣤ)var15).ㅤࣦࣵࣥ(var10)) {
                            var11 = 9223372036854775807L;
                            break;
                        }
                    } else if (var15 instanceof CatalystRecipeExtension.ㅤ࣯ࣩࣥ) {
                        ItemStack[] var16;
                        CatalystRecipeExtension.ㅤ࣯ࣩࣥ var24;
                        int var17 = (var16 = (var24 = (CatalystRecipeExtension.ㅤ࣯ࣩࣥ)var15).storage.stacks).length;

                        for (int var18 = 0; var18 < var17; var18++) {
                            ItemStack var19;
                            if (!(var19 = var16[var18]).isEmpty() && ㅤࣦࣵࣥ(var10, var19)) {
                                var11 = Keys.add(var11, ㅤࣦࣵࣥ(var19, var24.ㅤࣦࣵࣥ));
                            }
                        }
                    }
                }

                if (var11 < var8) {
                    return 0L;
                }

                if (var20.isConsumable(var7)) {
                    var4 = Math.min(var4, var11 / var8);
                }
            }
        }

        if (ㅤࣦࣵࣥ(var2, var3, var20, var4, false)) {
            return var4;
        }

        long var21 = 0L;
        long var9 = var4;

        while (var21 < var9) {
            long var22 = var21 + (var9 - var21 + 1L) / 2L;
            if (ㅤࣦࣵࣥ(var2, var3, var20, var22, false)) {
                var21 = var22;
            } else {
                var9 = var22 - 1L;
            }
        }

        return var21;
    }

    public void setParallel(GTRecipe var1, long var2) {
        ContentList var4 = (ContentList)var1.data.getOrDefaultData(ㅤࣦࣵࣥ, ContentList.EMPTY);
        var1.mutableData().put(ㅤࣦࣵࣥ, var4.scaled(var2));
    }

    public void appendInfo(GTRecipeDefinition var1, RecipeInfoBuilder var2) {
        ContentList var5 = inputs(var1);

        for (int var3 = 0; var3 < var5.size(); var3++) {
            int var4 = var3;
            var2.panelSlot(() -> {
                ItemSlot var2x;
                (var2x = ItemSlot.unbound()).setHandlerSlot(new CycleItemEntryHandler(List.of(ItemRecipeInfo.mapItem(var5, var4))), 0);
                var2x.setIngredientIO(IngredientIO.INPUT);
                var2x.setXEIChance(var5.chance(var4) / 10000.0F);
                return var2x;
            });
        }
    }

    static boolean ㅤࣺ࣬ࣾ(Item var0) {
        return ㅤࣦࣵࣥ(var0) || var0 == GTOItems.CATALYST_BASE.get();
    }

    static long ㅤࣦࣵࣥ(ItemStack var0, boolean var1) {
        if (var0.isEmpty()) {
            return 0L;
        }

        if (!var1) {
            return 9223372036854775807L;
        }

        long var10000 = Math.max(0, var0.getMaxDamage() - var0.getDamageValue());
        return var10000 * var10000;
    }

    private static boolean ㅤࣦࣵࣥ(RecipeHandlerUnit var0, GTRecipe var1, ContentList var2, long var3, boolean var5) {
        int var6 = 0;
        CatalystRecipeExtension.ㅤ࣯ࣩࣥ[] var7;
        int var8 = (var7 = (CatalystRecipeExtension.ㅤ࣯ࣩࣥ[])var0.getCapabilities(CatalystRecipeExtension.ㅤ࣯ࣩࣥ.class)).length;

        for (int var9 = 0; var9 < var8; var9++) {
            CatalystRecipeExtension.ㅤ࣯ࣩࣥ var10 = var7[var9];
            var6 += var10.storage.size;
        }

        if (var6 > ㅤࣺ࣬ࣾ.length) {
            ㅤ࣮࣭ࣺ = new int[(ㅤࣺ࣬ࣾ = new long[Math.max(var6, ㅤࣺ࣬ࣾ.length << 1)]).length];
        } else {
            Arrays.fill(ㅤࣺ࣬ࣾ, 0, var6, 0L);
            Arrays.fill(ㅤ࣮࣭ࣺ, 0, var6, 0);
        }

        int[] var25 = var2.planOrder();

        for (int var26 = 0; var26 < var2.size(); var26++) {
            int var27 = var25[var26];
            boolean var29 = var2.isConsumable(var27);
            long var11 = var2.effective(var27, var3);
            if (var5 && var29) {
                var6 = ContentRoll.boostedChance(var1, var2, var27);
                var11 = ContentRoll.roll(var11, var2.rollUnit(var27), var6, ContentRoll.RNG);
            }

            KeyIngredient var24 = var2.ingredient(var27);
            var27 = 0;
            CatalystRecipeExtension.ㅤࣩࣸࣻ[] var13;
            int var14 = (var13 = (CatalystRecipeExtension.ㅤࣩࣸࣻ[])var0.getCapabilities(CatalystRecipeExtension.ㅤࣩࣸࣻ.class)).length;

            for (int var15 = 0; var15 < var14; var15++) {
                CatalystRecipeExtension.ㅤࣩࣸࣻ var16;
                if ((var16 = var13[var15]) instanceof CatalystRecipeExtension.ㅤࣩࣶࣤ) {
                    var16 = var16;
                    if (var11 > 0L && var16.ㅤࣦࣵࣥ(var24)) {
                        var11 = 0L;
                    }
                } else if (var16 instanceof CatalystRecipeExtension.ㅤ࣯ࣩࣥ var30) {
                    for (int var17 = 0; var17 < var30.storage.size && var11 > 0L; var17++) {
                        ItemStack var18;
                        if (!(var18 = var30.storage.stacks[var17]).isEmpty() && ㅤࣦࣵࣥ(var24, var18)) {
                            long var19 = ㅤࣦࣵࣥ(var18, var30.ㅤࣦࣵࣥ);
                            if (var30.ㅤࣦࣵࣥ) {
                                var19 -= ㅤࣺ࣬ࣾ[var27 + var17];
                            }

                            long var21 = Math.clamp(var19, 0L, var11);
                            if (var30.ㅤࣦࣵࣥ) {
                                ㅤࣺ࣬ࣾ[var27 + var17] = ㅤࣺ࣬ࣾ[var27 + var17] + var21;
                                if (var29 && var21 > 0L) {
                                    ㅤ࣮࣭ࣺ[var27 + var17] = ㅤ࣮࣭ࣺ[var27 + var17] + (int)(Math.sqrt(var21) + 0.5);
                                }
                            }

                            var11 -= var21;
                        }
                    }

                    var27 += var30.storage.size;
                }
            }

            if (var11 > 0L) {
                return false;
            }
        }

        return true;
    }

    static final class ㅤࣩࣶࣤ extends NotifiableNotConsumableItemHandler implements CatalystRecipeExtension.ㅤࣩࣸࣻ {
        ㅤࣩࣶࣤ(MetaMachine var1, int var2) {
            super(var1, KeyInventory.items(var2).setUniqueKeys(true), IO.BOTH);
            this.setFilter(var0 -> {
                AEItemKey var1x;
                return var0 instanceof AEItemKey && CatalystRecipeExtension.ㅤࣺ࣬ࣾ((var1x = (AEItemKey)var0).getItem());
            });
        }

        boolean ㅤࣦࣵࣥ(KeyIngredient var1) {
            for (int var2 = 0; var2 < this.storage.size(); var2++) {
                if (this.storage.amountAt(var2) > 0L) {
                    AEKey var3;
                    AEItemKey var4;
                    if ((var3 = var1.key()) instanceof AEItemKey && (var4 = (AEItemKey)var3).hasTag()) {
                        if ((AEItemKey)this.storage.keyAt(var2) == var4) {
                            return true;
                        }

                        return false;
                    }

                    return false;
                }
            }

            return false;
        }

        public KeyInventory<?> storage(AEKeyType var1) {
            return null;
        }

        public boolean handlesItems() {
            return false;
        }

        public boolean isSearchable() {
            return true;
        }

        public void fillSearchMap(GTRecipeType var1, IntLongMap var2) {
            for (int var3 = 0; var3 < this.storage.size(); var3++) {
                if (this.storage.amountAt(var3) > 0L) {
                    var1.convertKey(this.storage.rawKeyAt(var3), 9223372036854775807L, var2);
                }
            }
        }
    }

    static final class ㅤ࣯ࣩࣥ extends NotifiableStackInventory implements CatalystRecipeExtension.ㅤࣩࣸࣻ {
        final boolean ㅤࣦࣵࣥ;
        final int[] ㅤࣺ࣬ࣾ;
        GTRecipe ㅤ࣮࣭ࣺ;

        ㅤ࣯ࣩࣥ(MetaMachine var1, int var2, boolean var3) {
            super(var1, var2, IO.IN, IO.BOTH);
            this.ㅤࣦࣵࣥ = var3;
            this.ㅤࣺ࣬ࣾ = new int[var2];
            this.storage.setFilter(var0 -> CatalystRecipeExtension.ㅤࣺ࣬ࣾ(var0.getItem()));
            if (!var3) {
                this.storage.isInputLimited = true;
            }
        }

        public boolean handlesItems() {
            return false;
        }

        public boolean isSearchable() {
            return true;
        }

        public void onRecipeCommitted(GTRecipe var1) {
            if (this.ㅤ࣮࣭ࣺ != var1) {
                this.ㅤ࣮࣭ࣺ = null;
            } else {
                this.ㅤ࣮࣭ࣺ = null;

                for (int var4 = 0; var4 < this.storage.size; var4++) {
                    int var2;
                    if ((var2 = this.ㅤࣺ࣬ࣾ[var4]) != 0) {
                        ItemStack var3;
                        if ((var2 = (var3 = this.storage.stacks[var4]).getDamageValue() + var2) >= var3.getMaxDamage()) {
                            this.storage.setStackInSlot(var4, GTOItems.CATALYST_BASE.asStack());
                        } else {
                            var3.setDamageValue(var2);
                            this.storage.onContentsChanged(var4);
                        }
                    }
                }
            }
        }

        public void fillSearchMap(GTRecipeType var1, IntLongMap var2) {
            ItemStack[] var3 = this.storage.stacks;
            int var4 = this.storage.stacks.length;

            for (int var5 = 0; var5 < var4; var5++) {
                ItemStack var6;
                long var7;
                if ((var7 = CatalystRecipeExtension.ㅤࣦࣵࣥ(var6 = var3[var5], this.ㅤࣦࣵࣥ)) > 0L) {
                    var1.convertKey(AEItemKey.of(var6), var7, var2);
                }
            }
        }
    }

    interface ㅤࣩࣸࣻ {
    }
}
