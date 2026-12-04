package com.gtolib;

import com.glodblock.github.extendedae.common.items.InfinityCell;
import com.gregtechceu.gtceu.GTCEu;
import com.gregtechceu.gtceu.api.data.tag.TagPrefix;
import com.gregtechceu.gtceu.api.fluids.store.FluidStorageKey;
import com.gregtechceu.gtceu.api.item.LampBlockItem;
import com.gregtechceu.gtceu.api.recipe.GTRecipeDefinition;
import com.gregtechceu.gtceu.common.item.GTTurbineItemCoated;
import com.gregtechceu.gtceu.integration.emi.recipe.GTRecipeEMICategory;
import com.gtocore.common.data.GTORecipes;
import com.gtocore.config.GTOConfig;
import com.gtocore.data.Data;
import com.gtocore.data.recipe.ae2.GTOInfCells;
import com.gtocore.integration.emi.GTEMIRecipe;
import com.gtolib.api.GTOApi;
import com.gtolib.api.emi.stack.EmiTagprefixStack;
import com.gtolib.utils.RegistriesUtils;
import dev.emi.emi.EmiPort;
import dev.emi.emi.api.recipe.EmiRecipe;
import dev.emi.emi.api.recipe.EmiRecipeCategory;
import dev.emi.emi.api.stack.EmiIngredient;
import dev.emi.emi.api.stack.EmiStack;
import dev.emi.emi.registry.EmiRecipeIndex;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.EnchantedBookItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.PotionItem;
import net.minecraft.world.item.alchemy.Potion;
import net.minecraft.world.item.alchemy.PotionUtils;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentInstance;
import net.minecraft.world.level.material.FlowingFluid;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.Fluids;
import org.jetbrains.annotations.Nullable;

public final class ㅤࣣࣤࣷ extends EmiRecipeIndex {
    @Nullable
    private static LinkedHashMap<String, ObjectArrayList<EmiStack>> ㅤࣺ࣬ࣾ = new LinkedHashMap<>();
    @Nullable
    private static LinkedHashMap<String, ObjectArrayList<EmiStack>> ㅤ࣮࣭ࣺ = new LinkedHashMap<>();
    public static final ObjectArrayList<EmiStack> ㅤࣦࣵࣥ = new ObjectArrayList();
    private static final Comparator<EmiRecipe> ㅤࣦࣨࣻ = (var0, var1) -> {
        GTEMIRecipe var2;
        GTEMIRecipe var3;
        return Integer.compare(
            var1 instanceof GTEMIRecipe ? (var2 = (GTEMIRecipe)var1).displayPriority.getAsInt() : 0,
            var0 instanceof GTEMIRecipe ? (var3 = (GTEMIRecipe)var0).displayPriority.getAsInt() : 0
        );
    };

    public static void ㅤࣦࣵࣥ() {
        if (ㅤࣺ࣬ࣾ != null) {
            ReferenceOpenHashSet var0 = new ReferenceOpenHashSet();
            GTOApi.EMI_HIDE_ITEM_EVENT.call(var0);
            Iterator var1 = EmiPort.getItemRegistry().iterator();

            while (var1.hasNext()) {
                Item var2;
                if ((var2 = (Item)var1.next()) != Items.AIR) {
                    Object var3 = var2;
                    switch (var3) {
                        case LampBlockItem var13:
                            for (int var25 = 0; var25 < 8; var25++) {
                                ㅤࣺ࣬ࣾ.computeIfAbsent("gtceu", var0x -> new ObjectArrayList()).add(EmiStack.of(var13.getBlock().getStackFromIndex(var25)));
                            }
                            break;
                        case EnchantedBookItem var23:
                            for (Enchantment var24 : BuiltInRegistries.ENCHANTMENT) {
                                ㅤࣺ࣬ࣾ.computeIfAbsent("minecraft", var0x -> new ObjectArrayList())
                                    .add(EmiStack.of(EnchantedBookItem.createForEnchantment(new EnchantmentInstance(var24, var24.getMaxLevel()))));
                            }
                            break;
                        case PotionItem var11:
                            for (Potion var31 : BuiltInRegistries.POTION) {
                                ㅤࣺ࣬ࣾ.computeIfAbsent("minecraft", var0x -> new ObjectArrayList())
                                    .add(EmiStack.of(PotionUtils.setPotion(new ItemStack(var11), var31)));
                            }
                            break;
                        case InfinityCell var20:
                            if (GTOInfCells.AddedInfCells == null) {
                                break;
                            }

                            for (ItemStack var21 : GTOInfCells.AddedInfCells) {
                                ㅤࣺ࣬ࣾ.computeIfAbsent("gtceu", var0x -> new ObjectArrayList()).add(EmiStack.of(var21));
                            }

                            GTOInfCells.AddedInfCells = null;
                            break;
                        case GTTurbineItemCoated var32:
                            GTTurbineItemCoated var29 = (GTTurbineItemCoated)var3;
                            break;
                        default:
                            if (!var0.contains(var2)) {
                                EmiStack var19 = EmiStack.of(var2);
                                ㅤࣺ࣬ࣾ.computeIfAbsent(RegistriesUtils.getIdLocation(var2).getNamespace(), var0x -> new ObjectArrayList()).add(var19);
                            }
                    }
                }
            }

            var1 = EmiPort.getFluidRegistry().iterator();

            while (var1.hasNext()) {
                Fluid var14;
                Fluid var10000 = var14 = (Fluid)var1.next();
                FlowingFluid var26;
                if (var10000.isSource(var10000.defaultFluidState())
                    || var14 instanceof FlowingFluid && (var26 = (FlowingFluid)var14).getSource() == Fluids.EMPTY) {
                    ㅤ࣮࣭ࣺ.computeIfAbsent(RegistriesUtils.getIdLocation(var14).getNamespace(), var0x -> new ObjectArrayList()).add(EmiStack.of(var14));
                }
            }

            for (ObjectArrayList var15 : ㅤࣺ࣬ࣾ.values()) {
                ㅤࣦࣵࣥ.addAll(var15);
            }

            for (ObjectArrayList var16 : ㅤ࣮࣭ࣺ.values()) {
                ㅤࣦࣵࣥ.addAll(var16);
            }

            for (TagPrefix var17 : TagPrefix.values()) {
                if (!EmiTagprefixStack.ㅤࣦࣵࣥ.contains(var17)) {
                    EmiTagprefixStack var27 = new EmiTagprefixStack(var17);
                    ㅤࣦࣵࣥ.add(var27);
                }
            }

            for (FluidStorageKey var18 : FluidStorageKey.allKeys()) {
                EmiTagprefixStack var28 = new EmiTagprefixStack(var18);
                ㅤࣦࣵࣥ.add(var28);
            }

            ObjectArrayList var10 = new ObjectArrayList();
            GTOApi.EMI_ADD_STACK_EVENT.call(var10);
            ㅤࣦࣵࣥ.addAll(var10);
            ㅤࣺ࣬ࣾ = null;
            ㅤ࣮࣭ࣺ = null;
        }
    }

    public ㅤࣣࣤࣷ(List<EmiRecipeCategory> var1, Reference2ObjectOpenHashMap<EmiRecipeCategory, ObjectArrayList<EmiIngredient>> var2, List<EmiRecipe> var3) {
        super(var1, var2, ㅤࣦࣵࣥ(var3));
    }

    private static List<EmiRecipe> ㅤࣦࣵࣥ(List<EmiRecipe> var0) {
        if (Data.getThrowable() != null) {
            throw new RuntimeException("An error occurred during GTOCore data loading.", Data.getThrowable());
        }

        var0.addAll(GTORecipes.EMI_RECIPES);
        if (GTCEu.isDev() && GTOConfig.INSTANCE.devMode.enableCustomRecipes) {
            for (GTRecipeDefinition var2 : ㅤ࣭ࣨࣷ.ㅤࣦࣵࣥ(false)) {
                var0.add(new GTEMIRecipe(var2, (EmiRecipeCategory)GTRecipeEMICategory.CATEGORIES.apply(var2.recipeType.getCategory())));
            }
        }

        return var0;
    }

    protected void sortRecipes(EmiRecipeCategory var1, List<EmiRecipe> var2) {
        if (var1 instanceof GTRecipeEMICategory) {
            var2.sort(ㅤࣦࣨࣻ);
        }
    }
}
