package com.gtolib;

import appeng.api.stacks.AEItemKey;
import appeng.api.stacks.AEKey;
import appeng.api.stacks.AEKeyIntMap;
import appeng.api.stacks.GenericStack;
import appeng.core.sync.network.NetworkHandler;
import appeng.core.sync.packets.InventoryActionPacket;
import appeng.helpers.InventoryAction;
import appeng.integration.modules.emi.EmiFavoriteKeyCache;
import appeng.integration.modules.jeirei.EncodingHelper;
import appeng.menu.me.common.GridInventoryEntry;
import appeng.menu.me.common.MEStorageMenu;
import appeng.menu.slot.FakeSlot;
import appeng.util.CraftingRecipeUtil;
import com.google.common.collect.UnmodifiableIterator;
import com.google.common.math.LongMath;
import com.gregtechceu.gtceu.api.data.chemical.ChemicalHelper;
import com.gregtechceu.gtceu.api.data.chemical.material.Material;
import com.gregtechceu.gtceu.api.data.tag.TagPrefix;
import com.gregtechceu.gtceu.api.recipe.GTRecipeType;
import com.gtocore.common.data.GTORecipeTypes;
import com.gtocore.common.item.ItemMap;
import com.gtocore.integration.emi.EmiTagPreference;
import com.gtocore.integration.emi.GTEMIRecipe;
import com.gtolib.api.ae2.stacks.TagPrefixKey;
import com.gtolib.utils.AEChemicalHelper;
import dev.emi.emi.api.recipe.EmiRecipe;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet;
import it.unimi.dsi.fastutil.objects.Reference2IntMap.Entry;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.function.Predicate;
import net.minecraft.core.NonNullList;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class ㅤࣶࣾࣽ {
    private static final AEKeyIntMap<AEKey> ㅤࣺ࣬ࣾ = ㅤࣺ࣬ࣾ();
    static final Comparator<GridInventoryEntry> ㅤࣦࣵࣥ = Comparator.<GridInventoryEntry>comparingInt(var0 -> EmiFavoriteKeyCache.contains(var0.getWhat()) ? 1 : 0)
        .thenComparingInt(var0 -> ㅤࣺ࣬ࣾ.containsKey(var0.getWhat()) ? 1 : 0)
        .thenComparingInt(var0 -> var0.isCraftable() ? 1 : 0)
        .thenComparingInt(var0 -> ㅤࣦࣵࣥ(var0) ? 1 : 0)
        .thenComparingLong(GridInventoryEntry::getStoredAmount);
    private static final ReferenceOpenHashSet<RecipeType<?>> ㅤ࣮࣭ࣺ = new ReferenceOpenHashSet(
        new RecipeType[]{
            GTORecipeTypes.FURNACE_RECIPES,
            GTORecipeTypes.BENDER_RECIPES,
            GTORecipeTypes.MACERATOR_RECIPES,
            GTORecipeTypes.COMPRESSOR_RECIPES,
            GTORecipeTypes.CUTTER_RECIPES,
            GTORecipeTypes.EXTRUDER_RECIPES,
            GTORecipeTypes.FLUID_SOLIDFICATION_RECIPES,
            GTORecipeTypes.FORGE_HAMMER_RECIPES,
            GTORecipeTypes.LATHE_RECIPES,
            GTORecipeTypes.PACKER_RECIPES,
            GTORecipeTypes.LASER_WELDER_RECIPES,
            GTORecipeTypes.WIREMILL_RECIPES,
            GTORecipeTypes.BLAST_RECIPES,
            GTORecipeTypes.IMPLOSION_RECIPES,
            GTORecipeTypes.UNPACKER_RECIPES,
            GTORecipeTypes.CLUSTER_RECIPES,
            GTORecipeTypes.ROLLING_RECIPES,
            GTORecipeTypes.LAMINATOR_RECIPES,
            GTORecipeTypes.LOOM_RECIPES,
            GTORecipeTypes.ELECTRIC_IMPLOSION_COMPRESSOR_RECIPES,
            GTORecipeTypes.LIQUEFACTION_FURNACE_RECIPES,
            GTORecipeTypes.THREE_DIMENSIONAL_PRINTER_RECIPES,
            GTORecipeTypes.SINTERING_FURNACE_RECIPES,
            GTORecipeTypes.ISOSTATIC_PRESSING_RECIPES
        }
    );
    private static final ReferenceOpenHashSet<RecipeType<?>> ㅤࣦࣨࣻ = new ReferenceOpenHashSet(
        new RecipeType[]{GTORecipeTypes.ASSEMBLY_LINE_RECIPES, GTORecipeTypes.CIRCUIT_ASSEMBLY_LINE_RECIPES, GTORecipeTypes.AGGREGATION_DEVICE_RECIPES}
    );

    private static AEKeyIntMap<AEKey> ㅤࣺ࣬ࣾ() {
        AEKeyIntMap var0 = new AEKeyIntMap(ItemMap.UNIVERSAL_CIRCUITS.size());
        UnmodifiableIterator var1 = ItemMap.UNIVERSAL_CIRCUITS.iterator();

        while (var1.hasNext()) {
            Item var2 = (Item)var1.next();
            var0.put(AEItemKey.of(var2), 0);
        }

        return var0;
    }

    public static Comparator<GridInventoryEntry> ㅤࣦࣵࣥ() {
        return ㅤࣦࣵࣥ;
    }

    private static boolean ㅤࣦࣵࣥ(GridInventoryEntry var0) {
        AEKey var1;
        AEItemKey var2;
        return !((var1 = var0.getWhat()) instanceof AEItemKey) || !(var2 = (AEItemKey)var1).isDamaged();
    }

    public static void ㅤࣦࣵࣥ(ㅤࣵࣤ࣪ var0, List<List<GenericStack>> var1, List<GenericStack> var2, boolean var3) {
        var0.ㅤࣦࣵࣥ(ㅤࣦ࣮ࣾ.PROCESSING);
        AEKeyIntMap var4 = ㅤࣦࣵࣥ(var0, ㅤࣦࣵࣥ);
        ㅤࣦࣵࣥ(var1, var4, var0.ㅤ࣮ࣽࣨ(), var3, ㅤࣩࣸࣻ.ㅤࣱࣳࣥ);
        ㅤࣦࣵࣥ(var2, var0.ㅤࣹ࣪ࣵ(), var3, ㅤࣩࣸࣻ.ㅤࣱࣳࣥ, null);
    }

    public static void ㅤࣦࣵࣥ(ㅤࣵࣤ࣪ var0, List<List<GenericStack>> var1, List<GenericStack> var2) {
        var0.ㅤࣦࣵࣥ(ㅤࣦ࣮ࣾ.BATCH);
        AEKeyIntMap var3 = ㅤࣦࣵࣥ(var0, ㅤࣦࣵࣥ);
        ReferenceOpenHashSet var4 = new ReferenceOpenHashSet(var1.size());
        Iterator var5 = var1.iterator();

        while (var5.hasNext()) {
            Iterator var7 = ((List)var5.next()).iterator();

            while (var7.hasNext()) {
                Material var9;
                if ((var9 = AEChemicalHelper.getMaterial(((GenericStack)var7.next()).what())) != null) {
                    var4.add(var9);
                }
            }
        }

        ReferenceOpenHashSet var11 = new ReferenceOpenHashSet(var2.size());
        Iterator var6 = var2.iterator();

        while (var6.hasNext()) {
            Material var8;
            if ((var8 = AEChemicalHelper.getMaterial(((GenericStack)var6.next()).what())) != null) {
                var11.add(var8);
            }
        }

        var4.retainAll(var11);
        if (var4.isEmpty()) {
            ㅤࣦࣵࣥ(var0, var1, var2, false);
        } else {
            Material var12 = (Material)var4.iterator().next();
            ㅤࣦࣵࣥ(var1, var3, var0.ㅤ࣮ࣽࣨ(), var12);
            ㅤࣦࣵࣥ(var2, var0.ㅤࣹ࣪ࣵ(), false, null, var12);
            NetworkHandler.instance()
                .sendToServer(new InventoryActionPacket(InventoryAction.SET_FILTER, var0.ㅤ࣬ࣾࣨ()[0].index, ChemicalHelper.getIngotOrDust(var12, 3628800L)));
            ReferenceOpenHashSet var13 = new ReferenceOpenHashSet(var1.size() + var2.size());
            Iterator var14 = var1.iterator();

            while (var14.hasNext()) {
                Iterator var10 = ((List)var14.next()).iterator();

                while (var10.hasNext()) {
                    ㅤࣦࣵࣥ((GenericStack)var10.next(), var12, var13);
                }
            }

            var14 = var2.iterator();

            while (var14.hasNext()) {
                ㅤࣦࣵࣥ((GenericStack)var14.next(), var12, var13);
            }

            ㅤࣦࣵࣥ(var0, var12, var13);
        }
    }

    private static void ㅤࣦࣵࣥ(@NotNull ㅤࣵࣤ࣪ var0, @NotNull Material var1, @NotNull ReferenceOpenHashSet<TagPrefix> var2) {
        ObjectArrayList var3 = EmiFavoriteKeyCache.getKeys();
        ReferenceOpenHashSet var4;
        (var4 = new ReferenceOpenHashSet(9)).add(var1);
        int var9 = 0;

        label39:
        for (int var5 = var3.size() - 1; var5 >= 0 && var9 < 8; var5--) {
            Material var6;
            if ((var6 = AEChemicalHelper.getMaterial((AEKey)var3.get(var5))) != null && !var4.contains(var6)) {
                ObjectIterator var7 = var2.iterator();

                while (var7.hasNext()) {
                    if (ChemicalHelper.get((TagPrefix)var7.next(), var6) == ItemStack.EMPTY) {
                        continue label39;
                    }
                }

                var4.add(var6);
                NetworkHandler.instance()
                    .sendToServer(
                        new InventoryActionPacket(InventoryAction.SET_FILTER, var0.ㅤ࣬ࣾࣨ()[++var9].index, ChemicalHelper.getIngotOrDust(var6, 3628800L))
                    );
            }
        }

        for (int var10 = var9 + 1; var10 < var0.ㅤ࣬ࣾࣨ().length; var10++) {
            NetworkHandler.instance().sendToServer(new InventoryActionPacket(InventoryAction.SET_FILTER, var0.ㅤ࣬ࣾࣨ()[var10].index, ItemStack.EMPTY));
        }
    }

    private static void ㅤࣦࣵࣥ(GenericStack var0, Material var1, ReferenceOpenHashSet<TagPrefix> var2) {
        TagPrefix var3;
        if (AEChemicalHelper.getMaterial(var0.what()) == var1 && (var3 = AEChemicalHelper.ㅤࣦࣵࣥ(var0.what())) != null) {
            var2.add(var3);
        }
    }

    private static void ㅤࣦࣵࣥ(List<GenericStack> var0, FakeSlot[] var1, boolean var2, @Nullable String var3, @Nullable Material var4) {
        ObjectArrayList var5 = new ObjectArrayList(var0.size());

        for (GenericStack var6 : var0) {
            AEKey var7;
            var6 = (var7 = var4 == null ? var6.what() : ㅤࣦࣵࣥ(var6.what(), var4)) == var6.what() ? var6 : new GenericStack(var7, var6.amount());
            if (var2) {
                ㅤࣦࣵࣥ(var5, var6, var3);
            } else {
                ㅤࣦࣵࣥ(var5, var6);
            }
        }

        for (int var9 = 0; var9 < var1.length; var9++) {
            NetworkHandler.instance()
                .sendToServer(
                    new InventoryActionPacket(
                        InventoryAction.SET_FILTER,
                        var1[var9].index,
                        var9 < var5.size() ? GenericStack.wrapInItemStack((GenericStack)var5.get(var9)) : ItemStack.EMPTY
                    )
                );
        }
    }

    private static AEKey ㅤࣦࣵࣥ(AEKey var0, Material var1) {
        TagPrefixKey var2;
        return AEChemicalHelper.getMaterial(var0) == var1 && (var2 = AEChemicalHelper.getTagPrefixKey(var0)) != null ? var2 : var0;
    }

    private static void ㅤࣦࣵࣥ(List<List<GenericStack>> var0, AEKeyIntMap<AEKey> var1, FakeSlot[] var2, boolean var3, @Nullable String var4) {
        ObjectArrayList var5 = new ObjectArrayList(var0.size());
        Iterator var7 = var0.iterator();

        while (var7.hasNext()) {
            List var6;
            if (!(var6 = (List)var7.next()).isEmpty()) {
                if (var3) {
                    ㅤࣦࣵࣥ(var5, ㅤࣦࣵࣥ(var1, var6), var4);
                } else {
                    ㅤࣦࣵࣥ(var5, ㅤࣦࣵࣥ(var1, var6));
                }
            }
        }

        for (int var8 = 0; var8 < var2.length; var8++) {
            FakeSlot var10 = var2[var8];
            ItemStack var9 = var8 < var5.size() ? GenericStack.wrapInItemStack((GenericStack)var5.get(var8)) : ItemStack.EMPTY;
            NetworkHandler.instance().sendToServer(new InventoryActionPacket(InventoryAction.SET_FILTER, var10.index, var9));
        }
    }

    private static void ㅤࣦࣵࣥ(List<List<GenericStack>> var0, AEKeyIntMap<AEKey> var1, FakeSlot[] var2, Material var3) {
        ObjectArrayList var4 = new ObjectArrayList(var0.size());
        Iterator var13 = var0.iterator();

        while (var13.hasNext()) {
            List var5;
            if (!(var5 = (List)var13.next()).isEmpty()) {
                GenericStack var6;
                AEKey var7 = ㅤࣦࣵࣥ((var6 = (GenericStack)var5.getFirst()).what(), var3);
                int var8 = var1.getOrDefault(var7, -2147483648);

                for (int var9 = 1; var9 < var5.size(); var9++) {
                    GenericStack var10;
                    AEKey var11 = ㅤࣦࣵࣥ((var10 = (GenericStack)var5.get(var9)).what(), var3);
                    int var12;
                    if ((var12 = var1.getOrDefault(var11, -2147483648)) > var8) {
                        var6 = var10;
                        var7 = var11;
                        var8 = var12;
                    }
                }

                ㅤࣦࣵࣥ(var4, var7 == var6.what() ? var6 : new GenericStack(var7, var6.amount()));
            }
        }

        for (int var14 = 0; var14 < var2.length; var14++) {
            FakeSlot var15 = var2[var14];
            ItemStack var16 = var14 < var4.size() ? GenericStack.wrapInItemStack((GenericStack)var4.get(var14)) : ItemStack.EMPTY;
            NetworkHandler.instance().sendToServer(new InventoryActionPacket(InventoryAction.SET_FILTER, var15.index, var16));
        }
    }

    public static boolean ㅤࣦࣵࣥ(@Nullable EmiRecipe var0) {
        if (var0 instanceof GTEMIRecipe var1) {
            GTRecipeType var2 = var1.getRecipeType();
            return ㅤ࣮࣭ࣺ.contains(var2);
        } else {
            return false;
        }
    }

    public static boolean ㅤࣺ࣬ࣾ(@Nullable EmiRecipe var0) {
        if (var0 instanceof GTEMIRecipe var1) {
            GTRecipeType var2 = var1.getRecipeType();
            return ㅤࣦࣨࣻ.contains(var2);
        } else {
            return false;
        }
    }

    public static void ㅤࣦࣵࣥ(ㅤࣵࣤ࣪ var0, @Nullable Recipe<?> var1, List<List<GenericStack>> var2, Predicate<ItemStack> var3) {
        if (var1 != null && var1.getType().equals(RecipeType.STONECUTTING)) {
            var0.ㅤࣦࣵࣥ(ㅤࣦ࣮ࣾ.STONECUTTING);
            var0.ㅤࣦࣵࣥ(var1.getId());
        } else if (var1 != null && var1.getType().equals(RecipeType.SMITHING)) {
            var0.ㅤࣦࣵࣥ(ㅤࣦ࣮ࣾ.SMITHING_TABLE);
        } else {
            var0.ㅤࣦࣵࣥ(ㅤࣦ࣮ࣾ.CRAFTING);
        }

        AEKeyIntMap var4 = ㅤࣦࣵࣥ(var0, ㅤࣦࣵࣥ);
        NonNullList var5 = NonNullList.withSize(var0.ㅤࣲࣶࣥ().length, ItemStack.EMPTY);
        if (var1 != null) {
            NonNullList var13 = CraftingRecipeUtil.ensure3by3CraftingMatrix(var1);

            for (int var6 = 0; var6 < var13.size(); var6++) {
                Ingredient var7;
                if (!(var7 = EmiTagPreference.narrow((Ingredient)var13.get(var6))).isEmpty()) {
                    AEItemKey var8 = null;
                    int var17 = -2147483648;
                    ObjectIterator var9 = var4.reference2IntEntrySet().fastIterator();

                    while (var9.hasNext()) {
                        Entry var10;
                        AEItemKey var11;
                        Object var12;
                        if ((var12 = (var10 = (Entry)var9.next()).getKey()) instanceof AEItemKey
                            && (var11 = (AEItemKey)var12).matches(var7)
                            && (var8 == null || var10.getIntValue() > var17)) {
                            var8 = var11;
                            var17 = var10.getIntValue();
                        }
                    }

                    ItemStack var27;
                    if (var8 != null) {
                        var27 = var8.toStack();
                    } else {
                        ItemStack[] var28;
                        var27 = (var28 = var7.getItems())[0];
                        ItemStack[] var29 = var28;
                        int var30 = var28.length;

                        for (int var18 = 0; var18 < var30; var18++) {
                            ItemStack var22 = var29[var18];
                            if (var3.test(var22)) {
                                var27 = var22;
                                break;
                            }
                        }
                    }

                    var5.set(var6, var27);
                }
            }
        } else {
            for (int var14 = 0; var14 < var2.size(); var14++) {
                List var19;
                if (!(var19 = (List)var2.get(var14)).isEmpty()) {
                    AEKey var23;
                    if ((var23 = ㅤࣦࣵࣥ(var4, var19).what()) instanceof AEItemKey) {
                        AEItemKey var25 = (AEItemKey)var23;
                        var5.set(var14, var25.toStack());
                    } else {
                        var5.set(var14, GenericStack.wrapInItemStack(var23, 1L));
                    }
                }
            }
        }

        for (int var15 = 0; var15 < var5.size(); var15++) {
            ItemStack var20 = (ItemStack)var5.get(var15);
            NetworkHandler.instance().sendToServer(new InventoryActionPacket(InventoryAction.SET_FILTER, var0.ㅤࣲࣶࣥ()[var15].index, var20));
        }

        FakeSlot[] var16;
        int var21 = (var16 = var0.ㅤࣹ࣪ࣵ()).length;

        for (int var24 = 0; var24 < var21; var24++) {
            FakeSlot var26 = var16[var24];
            NetworkHandler.instance().sendToServer(new InventoryActionPacket(InventoryAction.SET_FILTER, var26.index, ItemStack.EMPTY));
        }
    }

    private static GenericStack ㅤࣦࣵࣥ(AEKeyIntMap<AEKey> var0, List<GenericStack> var1) {
        return EncodingHelper.findBestIngredient(var0, var1);
    }

    private static void ㅤࣦࣵࣥ(ObjectArrayList<GenericStack> var0, GenericStack var1, @Nullable String var2) {
        for (int var3 = 0; var3 < var0.size(); var3++) {
            GenericStack var4;
            if (Objects.equals((var4 = (GenericStack)var0.get(var3)).what(), var1.what())) {
                long var5 = var1.amount();
                Object var7;
                if ((var7 = var4.what()) instanceof AEItemKey) {
                    AEItemKey var8 = (AEItemKey)var7;
                    if (var2 != null && !var2.isEmpty() && !var2.equals("{}")) {
                        var7 = AEItemKey.of(var8.toStack().setHoverName(Component.literal(var2)));
                    }
                }

                var0.add(new GenericStack((AEKey)var7, var5));
                return;
            }
        }

        var0.add(var1);
    }

    private static void ㅤࣦࣵࣥ(ObjectArrayList<GenericStack> var0, GenericStack var1) {
        for (int var2 = 0; var2 < var0.size(); var2++) {
            GenericStack var3;
            if (Objects.equals((var3 = (GenericStack)var0.get(var2)).what(), var1.what())) {
                long var4 = LongMath.saturatedAdd(var3.amount(), var1.amount());
                var0.set(var2, new GenericStack(var1.what(), var4));
                long var6;
                if ((var6 = var1.amount() - (var4 - var3.amount())) > 0L) {
                    var0.add(new GenericStack(var1.what(), var6));
                }

                return;
            }
        }

        var0.add(var1);
    }

    public static AEKeyIntMap<AEKey> ㅤࣦࣵࣥ(MEStorageMenu var0, Comparator<GridInventoryEntry> var1) {
        ObjectArrayList var2;
        (var2 = new ObjectArrayList(var0.getClientRepo().getAllEntries())).sort(var1);
        AEKeyIntMap var5 = new AEKeyIntMap(var2.size());

        for (int var3 = 0; var3 < var2.size(); var3++) {
            var5.put(((GridInventoryEntry)var2.get(var3)).getWhat(), var3);
        }

        Iterator var6 = var0.getPlayerInventory().items.iterator();

        while (var6.hasNext()) {
            AEItemKey var4;
            if ((var4 = AEItemKey.of((ItemStack)var6.next())) != null) {
                var5.putIfAbsent(var4, -1);
            }
        }

        return var5;
    }
}
