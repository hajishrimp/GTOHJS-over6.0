package com.gtolib.api.recipe;

import appeng.api.stacks.AEItemKey;
import appeng.api.stacks.AEKey;
import appeng.hooks.IUnique;
import com.google.common.collect.ImmutableList;
import com.gregtechceu.gtceu.GTCEu;
import com.gregtechceu.gtceu.GTCEu.Mods;
import com.gregtechceu.gtceu.api.GTValues;
import com.gregtechceu.gtceu.api.data.chemical.ChemicalHelper;
import com.gregtechceu.gtceu.api.data.chemical.material.ItemMaterialData;
import com.gregtechceu.gtceu.api.data.chemical.material.Material;
import com.gregtechceu.gtceu.api.data.chemical.material.stack.ItemMaterialInfo;
import com.gregtechceu.gtceu.api.data.chemical.material.stack.MaterialEntry;
import com.gregtechceu.gtceu.api.data.chemical.material.stack.MaterialStack;
import com.gregtechceu.gtceu.api.data.tag.TagPrefix;
import com.gregtechceu.gtceu.api.fluids.store.FluidStorageKey;
import com.gregtechceu.gtceu.api.machine.MachineDefinition;
import com.gregtechceu.gtceu.api.recipe.GTRecipeBuilder;
import com.gregtechceu.gtceu.api.recipe.GTRecipeDefinition;
import com.gregtechceu.gtceu.api.recipe.GTRecipeType;
import com.gregtechceu.gtceu.api.recipe.RecipeCondition;
import com.gregtechceu.gtceu.api.recipe.category.GTRecipeCategory;
import com.gregtechceu.gtceu.api.recipe.content.Chance;
import com.gregtechceu.gtceu.api.recipe.content.ContentList;
import com.gregtechceu.gtceu.api.recipe.content.KeyIngredient;
import com.gregtechceu.gtceu.api.recipe.content.ContentList.Builder;
import com.gregtechceu.gtceu.api.recipe.extension.RecipeExtension;
import com.gregtechceu.gtceu.api.recipe.modifier.RecipeModifier;
import com.gregtechceu.gtceu.api.recipe.research.ScannerBuilder;
import com.gregtechceu.gtceu.api.recipe.research.StationBuilder;
import com.gregtechceu.gtceu.api.registry.GTRegistries;
import com.gregtechceu.gtceu.common.data.GTItems;
import com.gregtechceu.gtceu.common.data.GTRecipeDataKeys;
import com.gregtechceu.gtceu.common.data.GTRecipeTypes;
import com.gregtechceu.gtceu.common.recipe.condition.AdjacentBlockCondition;
import com.gregtechceu.gtceu.common.recipe.condition.AdjacentFluidCondition;
import com.gregtechceu.gtceu.common.recipe.condition.BiomeCondition;
import com.gregtechceu.gtceu.common.recipe.condition.CleanroomCondition;
import com.gregtechceu.gtceu.common.recipe.condition.DaytimeCondition;
import com.gregtechceu.gtceu.common.recipe.condition.DimensionCondition;
import com.gregtechceu.gtceu.common.recipe.condition.FTBQuestCondition;
import com.gregtechceu.gtceu.common.recipe.condition.PositionYCondition;
import com.gregtechceu.gtceu.common.recipe.condition.RainingCondition;
import com.gregtechceu.gtceu.common.recipe.condition.ResearchCondition;
import com.gregtechceu.gtceu.common.recipe.condition.ThunderCondition;
import com.gregtechceu.gtceu.utils.GTUtil;
import com.gregtechceu.gtceu.utils.ResearchManager;
import com.gto.datasynclib.datastream.DataComponentKey;
import com.gto.datasynclib.datastream.DataComponentMap;
import com.gto.fastcollection.fastutil.O2OOpenCacheHashMap;
import com.gtocore.api.data.tag.GTOTagPrefix;
import com.gtocore.api.electrochemistry.ElectrolyteType;
import com.gtocore.api.electrochemistry.HalfReaction;
import com.gtocore.api.electrochemistry.HalfReactionRecipeExtension;
import com.gtocore.api.electrochemistry.IonAmount;
import com.gtocore.api.research.ResearchPoints;
import com.gtocore.api.research.ResearchTag;
import com.gtocore.api.research.recipe.CatalysisResearchRecipeExtension;
import com.gtocore.api.research.recipe.EnergyResearchRecipeExtension;
import com.gtocore.api.research.recipe.ResearchPointsRecipeExtion;
import com.gtocore.api.research.techtree.TechNode;
import com.gtocore.common.data.GTOItems;
import com.gtocore.common.data.GTORecipeDataKeys;
import com.gtocore.common.recipe.condition.GravityCondition;
import com.gtocore.common.recipe.condition.HeatCondition;
import com.gtocore.common.recipe.condition.ResearchRecipeCondition;
import com.gtocore.common.recipe.condition.RestrictedMachineCondition;
import com.gtocore.common.recipe.condition.RunLimitCondition;
import com.gtocore.common.recipe.condition.VacuumCondition;
import com.gtocore.config.GTOConfig;
import com.gtocore.config.GTORules;
import com.gtolib.GTOCore;
import com.gtolib.ㅤࣰ࣬ࣵ;
import com.gtolib.ㅤ࣭ࣧࣥ;
import com.gtolib.ㅤ࣭ࣨࣷ;
import com.gtolib.ㅤࣹࣹࣦ;
import com.gtolib.api.GTOValues;
import com.gtolib.api.data.GTODimensions;
import com.gtolib.api.data.tag.ITagPrefix;
import com.gtolib.api.recipe.extension.CatalystRecipeExtension;
import com.gtolib.api.recipe.extension.MANARecipeExtension;
import com.gtolib.api.recipe.extension.MANATRecipeExtension;
import com.gtolib.utils.RLUtils;
import com.gtolib.utils.RegistriesUtils;
import com.gtolib.utils.TagUtils;
import dev.ftb.mods.ftbquests.quest.QuestObjectBase;
import it.unimi.dsi.fastutil.ints.IntOpenHashSet;
import it.unimi.dsi.fastutil.ints.IntSet;
import it.unimi.dsi.fastutil.objects.Object2BooleanOpenHashMap;
import it.unimi.dsi.fastutil.objects.Reference2LongOpenHashMap;
import it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Supplier;
import java.util.function.UnaryOperator;
import javax.annotation.ParametersAreNonnullByDefault;
import net.minecraft.MethodsReturnNonnullByDefault;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.Fluids;
import net.minecraftforge.fluids.FluidStack;
import org.jetbrains.annotations.Nullable;

@ParametersAreNonnullByDefault
@MethodsReturnNonnullByDefault
public final class RecipeBuilder extends GTRecipeBuilder {
    private static O2OOpenCacheHashMap<MaterialEntry, KeyIngredient> ㅤ࣯ࣴ࣪;
    boolean ㅤࣦࣵࣥ;
    private TechNode ㅤࣱࣳࣥ;
    IntSet ㅤࣺ࣬ࣾ;
    IntSet ㅤ࣮࣭ࣺ;
    Supplier<List<Component>> ㅤࣦࣨࣻ;

    RecipeBuilder(ResourceLocation var1, GTRecipeType var2) {
        super(var1, var2);
        this.ㅤࣺ࣬ࣾ = ㅤ࣯ࣴ࣪ == null ? null : new IntOpenHashSet();
        this.ㅤ࣮࣭ࣺ = ㅤ࣯ࣴ࣪ == null ? null : new IntOpenHashSet();
        this.ㅤࣦࣨࣻ = null;
    }

    private RecipeBuilder(ResourceLocation var1) {
        super(var1);
        this.ㅤࣺ࣬ࣾ = ㅤ࣯ࣴ࣪ == null ? null : new IntOpenHashSet();
        this.ㅤ࣮࣭ࣺ = ㅤ࣯ࣴ࣪ == null ? null : new IntOpenHashSet();
        this.ㅤࣦࣨࣻ = null;
    }

    @Nullable
    public static GTRecipeDefinition get(ResourceLocation var0) {
        return ㅤ࣭ࣨࣷ.ㅤࣦࣵࣥ(var0);
    }

    public static GTRecipeDefinition remove(ResourceLocation var0) {
        return ㅤ࣭ࣨࣷ.ㅤࣺ࣬ࣾ(var0);
    }

    public static Collection<GTRecipeDefinition> ㅤࣦࣵࣥ() {
        return ㅤ࣭ࣨࣷ.ㅤࣦࣵࣥ();
    }

    public static void initialization() {
        ㅤ࣯ࣴ࣪ = new O2OOpenCacheHashMap(1024, 0.25F);
        GTRegistries.RECIPE_TYPES.forEach(var0 -> ((RecipeType)var0).ㅤࣦࣵࣥ = new Object2BooleanOpenHashMap());
        if (GTCEu.isDev() && GTOConfig.INSTANCE.devMode.enableCustomRecipes) {
            ㅤ࣭ࣨࣷ.ㅤࣦࣵࣥ(true);
        }
    }

    public static void finish() {
        ㅤ࣯ࣴ࣪ = null;
        GTRegistries.RECIPE_TYPES.forEach(var0 -> {
            var0.recipes.clear();
            ((RecipeType)var0).ㅤࣦࣵࣥ.forEach((var0x, var1) -> {
                if (!var1) {
                    GTOCore.LOGGER.error("Recipe filter [{}] not in use", var0x);
                }
            });
            ((RecipeType)var0).ㅤࣦࣵࣥ = null;
        });
        ㅤ࣭ࣨࣷ.ㅤࣦࣵࣥ().forEach(var0 -> {
            GTRecipeType var1 = var0.recipeType;
            if (var0.recipeType instanceof RecipeType) {
                RecipeType var2;
                (var2 = (RecipeType)var1).recipes.put(var0.id, var0);
            }
        });
    }

    private static KeyIngredient ㅤࣦࣨࣻ(Item var0) {
        if (var0 == Items.AIR) {
            throw new IllegalArgumentException("Tried to set an empty input item");
        } else {
            return var0.canBeDepleted() ? KeyIngredient.exact(AEItemKey.of(var0)) : KeyIngredient.item(var0);
        }
    }

    private static KeyIngredient ㅤ࣮࣭ࣺ(MaterialEntry var0) {
        return ㅤ࣯ࣴ࣪ == null ? ㅤࣦࣨࣻ(var0) : (KeyIngredient)ㅤ࣯ࣴ࣪.computeIfAbsent(var0, RecipeBuilder::ㅤࣦࣨࣻ);
    }

    private static KeyIngredient ㅤࣦࣨࣻ(MaterialEntry var0) {
        Item var1;
        if ((var1 = ChemicalHelper.getItem(var0)) == Items.AIR) {
            throw new IllegalArgumentException(
                "Tried to set output item stack that doesn't exist, TagPrefix: {" + var0.tagPrefix() + "}, Material: {" + var0.material() + "}"
            );
        } else {
            return var1.canBeDepleted() ? KeyIngredient.exact(AEItemKey.of(var1)) : KeyIngredient.item(var1);
        }
    }

    public static RecipeBuilder ofRaw() {
        return (RecipeBuilder)RAW.copy();
    }

    public RecipeBuilder ㅤ࣯ࣴ࣪() {
        if (this.itemInputs != null) {
            this.itemInputs.clear();
        }

        if (this.itemOutputs != null) {
            this.itemOutputs.clear();
        }

        if (this.fluidInputs != null) {
            this.fluidInputs.clear();
        }

        if (this.fluidOutputs != null) {
            this.fluidOutputs.clear();
        }

        if (this.conditions != null) {
            this.conditions.clear();
        }

        if (this.recipeExtensions != null) {
            this.recipeExtensions.clear();
        }

        if (this.tickRecipeExtensions != null) {
            this.tickRecipeExtensions.clear();
        }

        if (this.data != null) {
            this.data.clear();
        }

        this.duration = 100;
        this.tier = 0;
        this.eut = 0L;
        return this;
    }

    public RecipeBuilder ㅤࣱࣳࣥ() {
        return this.ㅤ࣮࣭ࣺ(this.id);
    }

    public RecipeBuilder ㅤࣦࣵࣥ(String var1) {
        return this.ㅤ࣮࣭ࣺ(GTCEu.id(var1));
    }

    public RecipeBuilder ㅤ࣮࣭ࣺ(ResourceLocation var1) {
        RecipeBuilder var2;
        (var2 = new RecipeBuilder(var1)).recipeType = this.recipeType;
        var2.recipeCategory = this.recipeCategory;
        if (this.itemInputs != null) {
            var2.itemInputs = this.itemInputs.copy();
        }

        if (this.itemOutputs != null) {
            var2.itemOutputs = this.itemOutputs.copy();
        }

        if (this.fluidInputs != null) {
            var2.fluidInputs = this.fluidInputs.copy();
        }

        if (this.fluidOutputs != null) {
            var2.fluidOutputs = this.fluidOutputs.copy();
        }

        if (this.conditions != null) {
            var2.conditions = new ReferenceOpenHashSet(this.conditions);
        }

        if (this.recipeExtensions != null) {
            var2.recipeExtensions = new ReferenceOpenHashSet(this.recipeExtensions);
        }

        if (this.tickRecipeExtensions != null) {
            var2.tickRecipeExtensions = new ReferenceOpenHashSet(this.tickRecipeExtensions);
        }

        if (this.data != null) {
            var2.data = this.data.clone();
        }

        var2.duration = this.duration;
        var2.tier = this.tier;
        var2.eut = this.eut;
        var2.chance = this.chance;
        var2.onSave = this.onSave;
        return var2;
    }

    public RecipeBuilder ㅤࣦࣵࣥ(GTRecipeBuilder var1) {
        RecipeBuilder var2;
        (var2 = ((RecipeBuilder)var1).ㅤ࣮࣭ࣺ(((RecipeBuilder)var1).id)).onSave = null;
        return var2.ㅤࣦࣵࣥ(this.recipeType).ㅤࣦࣵࣥ(this.recipeCategory);
    }

    public RecipeBuilder ㅤࣦࣵࣥ(RecipeCondition var1) {
        if (this.conditions == null) {
            this.conditions = new ReferenceOpenHashSet();
        }

        this.conditions.add(var1);
        return this;
    }

    public RecipeBuilder ㅤࣦࣵࣥ(Collection<RecipeCondition> var1) {
        if (this.conditions == null) {
            this.conditions = new ReferenceOpenHashSet();
        }

        this.conditions.addAll(var1);
        return this;
    }

    public RecipeBuilder ㅤࣦࣵࣥ(RecipeExtension var1) {
        if (this.recipeExtensions == null) {
            this.recipeExtensions = new ReferenceOpenHashSet();
        }

        this.recipeExtensions.add(var1);
        return this;
    }

    public RecipeBuilder ㅤࣺ࣬ࣾ(RecipeExtension var1) {
        if (this.tickRecipeExtensions == null) {
            this.tickRecipeExtensions = new ReferenceOpenHashSet();
        }

        this.tickRecipeExtensions.add(var1);
        return this;
    }

    public RecipeBuilder EUt(long var1) {
        if (this.ㅤࣦࣵࣥ) {
            return this;
        }

        if (var1 == 0L) {
            throw new IllegalArgumentException("EUt can't be explicitly set to 0, id: {" + this.id + "}");
        }

        this.eut = var1;
        if (this.recipeType != GTRecipeTypes.DUMMY_RECIPES) {
            this.tier = GTUtil.getTierByVoltage(Math.abs(var1));
        }

        return this;
    }

    public RecipeBuilder ㅤࣦࣵࣥ(int var1) {
        return this.EUt(GTValues.VC[var1]);
    }

    public RecipeBuilder ㅤࣺ࣬ࣾ(long var1) {
        if (this.ㅤࣦࣵࣥ) {
            return this;
        }

        super.CWUt(var1);
        return this;
    }

    public RecipeBuilder ㅤࣺ࣬ࣾ(int var1) {
        this.ㅤ࣮࣭ࣺ(true);
        this.ㅤࣦࣨࣻ(true);
        this.ㅤࣹࣳࣷ(var1);
        return this;
    }

    // $VF: Could not properly define all variable types!
    // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
    public RecipeBuilder ㅤࣦࣵࣥ(Object var1) {
        if (this.ㅤࣦࣵࣥ) {
            return this;
        }

        Object var2 = var1;
        switch (var2) {
            case String var10:
                return this.ㅤ࣯ࣴ࣪(var10);
            case ItemLike var9:
                return this.ㅤࣦࣵࣥ(var9.asItem());
            case Supplier<?> supplier when supplier.get() instanceof ItemLike item:
                return this.ㅤࣦࣵࣥ(item.asItem());
            case ItemStack var11:
                return this.inputItems(var11);
            case Ingredient var7:
                return this.ㅤࣺ࣬ࣾ(var7);
            case KeyIngredient var6:
                return this.inputItems(var6, (long)1L);
            case MaterialEntry var5:
                return this.ㅤࣦࣵࣥ(var5);
            case TagKey var4:
                return this.ㅤࣦࣵࣥ(var4);
            default:
                throw new IllegalArgumentException(
                    "Input: "
                        + var1
                        + " is not one of: Item, Supplier<Item>, ItemStack, Ingredient, MaterialEntry, TagKey<Item>, MachineDefinition, id: "
                        + this.id
                );
        }
    }

    // $VF: Could not properly define all variable types!
    // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
    public RecipeBuilder ㅤࣦࣵࣥ(Object var1, int var2) {
        if (this.ㅤࣦࣵࣥ) {
            return this;
        }

        Object var3 = var1;
        switch (var3) {
            case String var11:
                return this.ㅤࣺ࣬ࣾ(var11, var2);
            case ItemLike var10:
                return this.ㅤࣦࣵࣥ(var10.asItem(), var2);
            case Supplier<?> supplier when supplier.get() instanceof ItemLike item:
                return this.ㅤࣦࣵࣥ(item.asItem(), var2);
            case ItemStack var12:
                return this.inputItems(var12.copyWithCount(var2));
            case Ingredient var8:
                return this.ㅤࣦࣵࣥ(var8, var2);
            case KeyIngredient var7:
                return this.inputItems(var7, (long) var2);
            case MaterialEntry var6:
                return this.ㅤࣦࣵࣥ(var6, var2);
            case TagKey var5:
                return this.ㅤࣦࣵࣥ(var5, var2);
            default:
                throw new IllegalArgumentException(
                    "Input: "
                        + var1
                        + " is not one of: Item, Supplier<Item>, ItemStack, Ingredient, MaterialEntry, TagKey<Item>, MachineDefinition, id: "
                        + this.id
                );
        }
    }

    public RecipeBuilder ㅤࣦࣵࣥ(Block var1, int var2) {
        return this.ㅤࣦࣵࣥ(var1.asItem(), var2);
    }

    public RecipeBuilder ㅤࣦࣵࣥ(Ingredient var1, int var2) {
        if (this.ㅤࣦࣵࣥ) {
            return this;
        } else if (var1.isEmpty()) {
            throw new IllegalArgumentException("Tried to set an empty input ingredient, id: {" + this.id + "}");
        } else {
            return this.inputItems(KeyIngredient.of(var1), (long) var2);
        }
    }

    public RecipeBuilder ㅤࣦࣵࣥ(Ingredient var1) {
        return this.ㅤࣦࣵࣥ(var1, 1);
    }

    public RecipeBuilder inputItems(KeyIngredient var1, long var2) {
        if (this.ㅤࣦࣵࣥ) {
            return this;
        }

        super.inputItems(var1, var2);
        return this;
    }

    public RecipeBuilder ㅤࣺ࣬ࣾ(Ingredient var1) {
        return this.ㅤࣦࣵࣥ(var1, 1);
    }

    public RecipeBuilder inputItems(ItemStack var1) {
        if (this.ㅤࣦࣵࣥ) {
            return this;
        }

        if (var1.isEmpty()) {
            throw new IllegalArgumentException("Input " + var1 + " is empty, id: " + this.id);
        }

        ItemMaterialInfo var2;
        if (this.chance == 10000 && this.itemMaterialInfo && (var2 = ItemMaterialData.getMaterialInfo(var1.getItem())) != null) {
            for (MaterialStack var3 : var2.getMaterials()) {
                if (this.tempItemMaterialStacks == null) {
                    this.tempItemMaterialStacks = new ArrayList();
                }

                this.tempItemMaterialStacks.add(new MaterialStack(var3.material(), var3.amount() * var1.getCount()));
            }
        }

        return this.inputItems(KeyIngredient.of(var1), (long) var1.getCount());
    }

    public RecipeBuilder ㅤࣦࣵࣥ(TagKey<Item> var1, int var2) {
        if (this.ㅤࣦࣵࣥ) {
            return this;
        } else if (var2 == 0) {
            throw new IllegalArgumentException("Input " + var1 + " is empty, id: " + this.id);
        } else {
            return this.inputItems(KeyIngredient.itemTag(var1), (long) var2);
        }
    }

    public RecipeBuilder ㅤࣦࣵࣥ(TagKey<Item> var1) {
        return this.ㅤࣦࣵࣥ(var1, 1);
    }

    public RecipeBuilder ㅤࣦࣵࣥ(Item var1, int var2) {
        if (this.ㅤࣦࣵࣥ) {
            return this;
        }

        ItemMaterialInfo var3;
        if (this.chance == 10000 && this.itemMaterialInfo && (var3 = ItemMaterialData.getMaterialInfo(var1)) != null) {
            for (MaterialStack var4 : var3.getMaterials()) {
                if (this.tempItemMaterialStacks == null) {
                    this.tempItemMaterialStacks = new ArrayList();
                }

                this.tempItemMaterialStacks.add(new MaterialStack(var4.material(), var4.amount() * var2));
            }
        }

        return this.inputItems(ㅤࣦࣨࣻ(var1), (long) var2);
    }

    public RecipeBuilder ㅤࣦࣵࣥ(Item var1) {
        return this.ㅤࣦࣵࣥ ? this : this.ㅤࣦࣵࣥ(var1, 1);
    }

    public RecipeBuilder ㅤࣦࣵࣥ(Supplier<? extends Item> var1) {
        return this.ㅤࣦࣵࣥ ? this : this.ㅤࣦࣵࣥ((Item)var1.get());
    }

    public RecipeBuilder inputItems(Supplier<? extends Item> var1, int var2) {
        return this.ㅤࣦࣵࣥ ? this : this.ㅤࣦࣵࣥ((Item)var1.get(), var2);
    }

    public RecipeBuilder ㅤࣦࣵࣥ(TagPrefix var1, Material var2) {
        return this.inputItems(var1, var2, 1);
    }

    public RecipeBuilder ㅤࣦࣵࣥ(MaterialEntry var1) {
        return this.ㅤࣦࣵࣥ(var1, 1);
    }

    public RecipeBuilder ㅤࣦࣵࣥ(MaterialEntry var1, int var2) {
        if (this.ㅤࣦࣵࣥ) {
            return this;
        }

        TagKey var3;
        if (((ITagPrefix)var1.tagPrefix()).ㅤࣦࣵࣥ() && (var3 = ChemicalHelper.getTag(var1.tagPrefix(), var1.material())) != null) {
            return this.ㅤࣦࣵࣥ(var3, var2);
        }

        if (this.chance == 10000 && this.itemMaterialInfo) {
            if (this.tempItemMaterialStacks == null) {
                this.tempItemMaterialStacks = new ArrayList();
            }

            this.tempItemMaterialStacks.add(new MaterialStack(var1.material(), var1.tagPrefix().materialAmount() * var2));
        }

        return this.inputItems(ㅤ࣮࣭ࣺ(var1), (long) var2);
    }

    public RecipeBuilder inputItems(TagPrefix var1, Material var2, int var3) {
        return this.ㅤࣦࣵࣥ ? this : this.ㅤࣦࣵࣥ(new MaterialEntry(var1, var2), var3);
    }

    public RecipeBuilder ㅤࣦࣵࣥ(MachineDefinition var1) {
        return this.ㅤࣦࣵࣥ(var1, 1);
    }

    public RecipeBuilder ㅤࣦࣵࣥ(MachineDefinition var1, int var2) {
        return this.inputItems(var1.asStack(var2));
    }

    // $VF: Could not properly define all variable types!
    // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
    public RecipeBuilder ㅤࣺ࣬ࣾ(Object var1) {
        if (this.ㅤࣦࣵࣥ) {
            return this;
        }

        Object var2 = var1;
        switch (var2) {
            case String var7:
                return this.ㅤࣱࣳࣥ(var7);
            case ItemLike var6:
                return this.ㅤࣺ࣬ࣾ(var6.asItem());
            case Supplier<?> supplier when supplier.get() instanceof ItemLike item:
                return this.ㅤࣺ࣬ࣾ(item.asItem());
            case ItemStack var8:
                return this.outputItems(var8);
            case MaterialEntry var4:
                return this.ㅤࣺ࣬ࣾ(var4);
            default:
                throw new IllegalArgumentException(
                    "Output: "
                        + var1
                        + " is not one of: Item, Supplier<Item>, ItemStack, Ingredient, MaterialEntry, TagKey<Item>, MachineDefinition, id: "
                        + this.id
                );
        }
    }

    // $VF: Could not properly define all variable types!
    // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
    public RecipeBuilder ㅤࣺ࣬ࣾ(Object var1, int var2) {
        if (this.ㅤࣦࣵࣥ) {
            return this;
        }

        Object var3 = var1;
        switch (var3) {
            case String var8:
                return this.outputItems(var8, var2);
            case ItemLike var7:
                return this.outputItems(var7.asItem(), var2);
            case Supplier<?> supplier when supplier.get() instanceof ItemLike item:
                return this.outputItems(item.asItem(), var2);
            case ItemStack var9:
                return this.outputItems(var9.copyWithCount(var2));
            case MaterialEntry var5:
                return this.ㅤࣺ࣬ࣾ(var5, var2);
            default:
                throw new IllegalArgumentException(
                    "Output: "
                        + var1
                        + " is not one of: Item, Supplier<Item>, ItemStack, Ingredient, MaterialEntry, TagKey<Item>, MachineDefinition, id: "
                        + this.id
                );
        }
    }

    public RecipeBuilder ㅤࣺ࣬ࣾ(Block var1, int var2) {
        return this.outputItems(var1.asItem(), var2);
    }

    public RecipeBuilder ㅤࣺ࣬ࣾ(Ingredient var1, int var2) {
        if (this.ㅤࣦࣵࣥ) {
            return this;
        } else {
            ItemStack[] var3;
            if ((var3 = var1.getItems()).length == 0) {
                throw new IllegalArgumentException("Tried to set an empty output ingredient, id: {" + this.id + "}");
            } else {
                return this.outputItems(var3[0].copyWithCount(var2));
            }
        }
    }

    public RecipeBuilder outputItems(KeyIngredient var1, long var2) {
        if (this.ㅤࣦࣵࣥ) {
            return this;
        }

        super.outputItems(var1, var2);
        return this;
    }

    public RecipeBuilder ㅤ࣮࣭ࣺ(Ingredient var1) {
        return this.ㅤࣺ࣬ࣾ(var1, 1);
    }

    public RecipeBuilder outputItems(ItemStack var1) {
        if (this.ㅤࣦࣵࣥ) {
            return this;
        }

        if (var1.isEmpty()) {
            throw new IllegalArgumentException("Output " + var1 + " is empty, id: " + this.id);
        }

        if (this.ㅤࣺ࣬ࣾ != null) {
            this.ㅤࣺ࣬ࣾ.add(((IUnique)var1.getItem()).ae2$getUid());
        }

        return this.outputItems(KeyIngredient.of(var1), (long) var1.getCount());
    }

    public RecipeBuilder ㅤࣦࣵࣥ(ItemStack... var1) {
        for (ItemStack var4 : var1) {
            this.outputItems(var4);
        }

        return this;
    }

    public RecipeBuilder outputItems(Item var1, int var2) {
        if (this.ㅤࣦࣵࣥ) {
            return this;
        }

        if (this.ㅤࣺ࣬ࣾ != null) {
            this.ㅤࣺ࣬ࣾ.add(((IUnique)var1).ae2$getUid());
        }

        return this.outputItems(ㅤࣦࣨࣻ(var1), (long) var2);
    }

    public RecipeBuilder ㅤࣺ࣬ࣾ(Item var1) {
        return this.ㅤࣦࣵࣥ ? this : this.outputItems(var1, 1);
    }

    public RecipeBuilder ㅤࣺ࣬ࣾ(Supplier<? extends ItemLike> var1) {
        return this.ㅤࣦࣵࣥ ? this : this.ㅤࣺ࣬ࣾ(((ItemLike)var1.get()).asItem());
    }

    public RecipeBuilder ㅤࣺ࣬ࣾ(Supplier<? extends ItemLike> var1, int var2) {
        return this.ㅤࣦࣵࣥ ? this : this.outputItems(((ItemLike)var1.get()).asItem(), var2);
    }

    public RecipeBuilder ㅤࣺ࣬ࣾ(TagPrefix var1, Material var2) {
        return this.outputItems(var1, var2, 1);
    }

    public RecipeBuilder outputItems(TagPrefix var1, Material var2, int var3) {
        return this.ㅤࣦࣵࣥ ? this : this.ㅤࣺ࣬ࣾ(new MaterialEntry(var1, var2), var3);
    }

    public RecipeBuilder ㅤࣺ࣬ࣾ(MaterialEntry var1) {
        return this.ㅤࣺ࣬ࣾ(var1, 1);
    }

    public RecipeBuilder ㅤࣺ࣬ࣾ(MaterialEntry var1, int var2) {
        if (this.ㅤࣦࣵࣥ) {
            return this;
        }

        KeyIngredient var3 = ㅤ࣮࣭ࣺ(var1);
        if (this.ㅤࣺ࣬ࣾ != null) {
            this.ㅤࣺ࣬ࣾ.add(var3.uid());
        }

        return this.outputItems(var3, (long) var2);
    }

    public RecipeBuilder ㅤࣺ࣬ࣾ(MachineDefinition var1) {
        return this.ㅤࣺ࣬ࣾ(var1, 1);
    }

    public RecipeBuilder ㅤࣺ࣬ࣾ(MachineDefinition var1, int var2) {
        return this.outputItems(var1.asStack(var2));
    }

    public RecipeBuilder ㅤ࣮࣭ࣺ(ItemStack var1) {
        if (this.ㅤࣦࣵࣥ) {
            return this;
        }

        int var2 = this.chance;
        this.chance = 0;
        this.inputItems(var1);
        this.chance = var2;
        return this;
    }

    public RecipeBuilder ㅤࣦࣨࣻ(Ingredient var1) {
        if (this.ㅤࣦࣵࣥ) {
            return this;
        }

        int var2 = this.chance;
        this.chance = 0;
        this.ㅤࣺ࣬ࣾ(var1);
        this.chance = var2;
        return this;
    }

    public RecipeBuilder ㅤ࣮࣭ࣺ(Item var1, int var2) {
        if (this.ㅤࣦࣵࣥ) {
            return this;
        }

        int var3 = this.chance;
        this.chance = 0;
        this.ㅤࣦࣵࣥ(var1, var2);
        this.chance = var3;
        return this;
    }

    public RecipeBuilder notConsumable(Item var1) {
        if (this.ㅤࣦࣵࣥ) {
            return this;
        }

        int var2 = this.chance;
        this.chance = 0;
        this.ㅤࣦࣵࣥ(var1);
        this.chance = var2;
        return this;
    }

    public RecipeBuilder ㅤ࣮࣭ࣺ(Supplier<? extends Item> var1) {
        if (this.ㅤࣦࣵࣥ) {
            return this;
        }

        int var2 = this.chance;
        this.chance = 0;
        this.ㅤࣦࣵࣥ(var1);
        this.chance = var2;
        return this;
    }

    public RecipeBuilder ㅤ࣮࣭ࣺ(TagPrefix var1, Material var2) {
        if (this.ㅤࣦࣵࣥ) {
            return this;
        }

        int var3 = this.chance;
        this.chance = 0;
        this.ㅤࣦࣵࣥ(var1, var2);
        this.chance = var3;
        return this;
    }

    public RecipeBuilder ㅤ࣮࣭ࣺ(TagPrefix var1, Material var2, int var3) {
        if (this.ㅤࣦࣵࣥ) {
            return this;
        }

        int var4 = this.chance;
        this.chance = 0;
        this.inputItems(var1, var2, var3);
        this.chance = var4;
        return this;
    }

    public RecipeBuilder ㅤࣦࣵࣥ(Material var1, long var2) {
        if (this.ㅤࣦࣵࣥ) {
            return this;
        }

        int var4 = this.chance;
        this.chance = 0;
        this.inputFluids(var1.getFluid(), var2);
        this.chance = var4;
        return this;
    }

    public RecipeBuilder ㅤࣦࣵࣥ(FluidStack var1) {
        if (this.ㅤࣦࣵࣥ) {
            return this;
        }

        int var2 = this.chance;
        this.chance = 0;
        this.ㅤࣺ࣬ࣾ(var1);
        this.chance = var2;
        return this;
    }

    public RecipeBuilder ㅤ࣮࣭ࣺ(KeyIngredient var1, long var2) {
        if (this.ㅤࣦࣵࣥ) {
            return this;
        }

        super.notConsumable(var1, var2);
        return this;
    }

    public RecipeBuilder ㅤ࣮࣭ࣺ(int var1) {
        if (this.ㅤࣦࣵࣥ) {
            return this;
        } else if (var1 >= 0 && var1 <= 32) {
            return this.ㅤ࣮࣭ࣺ(KeyIngredient.circuit(var1), 1L);
        } else {
            throw new IllegalArgumentException("Circuit configuration must be in the bounds 0 - 32");
        }
    }

    public RecipeBuilder ㅤࣦࣵࣥ(ItemLike var1, Chance var2) {
        return this.ㅤࣦࣵࣥ(var1.asItem(), 1, var2);
    }

    public RecipeBuilder ㅤࣦࣵࣥ(Item var1, Chance var2) {
        return this.ㅤࣦࣵࣥ(var1, 1, var2);
    }

    public RecipeBuilder ㅤࣦࣵࣥ(Item var1, int var2, Chance var3) {
        if (this.ㅤࣦࣵࣥ) {
            return this;
        } else if (0 < var3.base() && var3.base() <= 10000) {
            int var4 = this.chance;
            int var5 = this.chancePerOverclock;
            this.chance = var3.base();
            this.chancePerOverclock = var3.perOverclock();
            this.ㅤࣦࣵࣥ(var1, var2);
            this.chance = var4;
            this.chancePerOverclock = var5;
            return this;
        } else {
            GTOCore.LOGGER.error("Chance cannot be less or equal to 0 or more than {}. Actual: {}.", new Object[]{10000, var3.base(), new Throwable()});
            return this;
        }
    }

    public RecipeBuilder ㅤࣦࣵࣥ(Fluid var1, int var2, Chance var3) {
        if (this.ㅤࣦࣵࣥ) {
            return this;
        } else if (0 < var3.base() && var3.base() <= 10000) {
            int var4 = this.chance;
            int var5 = this.chancePerOverclock;
            this.chance = var3.base();
            this.chancePerOverclock = var3.perOverclock();
            this.inputFluids(var1, var2);
            this.chance = var4;
            this.chancePerOverclock = var5;
            return this;
        } else {
            GTOCore.LOGGER.error("Chance cannot be less or equal to 0 or more than {}. Actual: {}.", new Object[]{10000, var3.base(), new Throwable()});
            return this;
        }
    }

    public RecipeBuilder ㅤࣺ࣬ࣾ(ItemLike var1, Chance var2) {
        return this.ㅤࣺ࣬ࣾ(var1.asItem(), 1, var2);
    }

    public RecipeBuilder ㅤࣺ࣬ࣾ(Item var1, Chance var2) {
        return this.ㅤࣺ࣬ࣾ(var1, 1, var2);
    }

    public RecipeBuilder ㅤࣺ࣬ࣾ(Item var1, int var2, Chance var3) {
        if (this.ㅤࣦࣵࣥ) {
            return this;
        } else if (0 < var3.base() && var3.base() <= 10000) {
            int var4 = this.chance;
            int var5 = this.chancePerOverclock;
            this.chance = var3.base();
            this.chancePerOverclock = var3.perOverclock();
            this.outputItems(var1, var2);
            this.chance = var4;
            this.chancePerOverclock = var5;
            return this;
        } else {
            GTOCore.LOGGER.error("Chance cannot be less or equal to 0 or more than {}. Actual: {}.", new Object[]{10000, var3.base(), new Throwable()});
            return this;
        }
    }

    public RecipeBuilder ㅤࣺ࣬ࣾ(Fluid var1, int var2, Chance var3) {
        if (this.ㅤࣦࣵࣥ) {
            return this;
        } else if (0 < var3.base() && var3.base() <= 10000) {
            int var4 = this.chance;
            int var5 = this.chancePerOverclock;
            this.chance = var3.base();
            this.chancePerOverclock = var3.perOverclock();
            this.outputFluids(var1, var2);
            this.chance = var4;
            this.chancePerOverclock = var5;
            return this;
        } else {
            GTOCore.LOGGER.error("Chance cannot be less or equal to 0 or more than {}. Actual: {}.", new Object[]{10000, var3.base(), new Throwable()});
            return this;
        }
    }

    public RecipeBuilder ㅤࣦࣵࣥ(ItemStack var1, Chance var2) {
        if (this.ㅤࣦࣵࣥ) {
            return this;
        } else if (0 < var2.base() && var2.base() <= 10000) {
            int var3 = this.chance;
            int var4 = this.chancePerOverclock;
            this.chance = var2.base();
            this.chancePerOverclock = var2.perOverclock();
            this.inputItems(var1);
            this.chance = var3;
            this.chancePerOverclock = var4;
            return this;
        } else {
            GTOCore.LOGGER.error("Chance cannot be less or equal to 0 or more than {}. Actual: {}.", new Object[]{10000, var2.base(), new Throwable()});
            return this;
        }
    }

    public RecipeBuilder ㅤࣦࣵࣥ(FluidStack var1, Chance var2) {
        if (this.ㅤࣦࣵࣥ) {
            return this;
        } else if (0 < var2.base() && var2.base() <= 10000) {
            int var3 = this.chance;
            int var4 = this.chancePerOverclock;
            this.chance = var2.base();
            this.chancePerOverclock = var2.perOverclock();
            this.ㅤࣺ࣬ࣾ(var1);
            this.chance = var3;
            this.chancePerOverclock = var4;
            return this;
        } else {
            GTOCore.LOGGER.error("Chance cannot be less or equal to 0 or more than {}. Actual: {}.", new Object[]{10000, var2.base(), new Throwable()});
            return this;
        }
    }

    public RecipeBuilder ㅤࣺ࣬ࣾ(ItemStack var1, Chance var2) {
        if (this.ㅤࣦࣵࣥ) {
            return this;
        } else if (0 < var2.base() && var2.base() <= 10000) {
            int var3 = this.chance;
            int var4 = this.chancePerOverclock;
            this.chance = var2.base();
            this.chancePerOverclock = var2.perOverclock();
            this.outputItems(var1);
            this.chance = var3;
            this.chancePerOverclock = var4;
            return this;
        } else {
            GTOCore.LOGGER.error("Chance cannot be less or equal to 0 or more than {}. Actual: {}.", new Object[]{10000, var2.base(), new Throwable()});
            return this;
        }
    }

    public RecipeBuilder ㅤࣺ࣬ࣾ(FluidStack var1, Chance var2) {
        if (this.ㅤࣦࣵࣥ) {
            return this;
        } else if (0 < var2.base() && var2.base() <= 10000) {
            int var3 = this.chance;
            int var4 = this.chancePerOverclock;
            this.chance = var2.base();
            this.chancePerOverclock = var2.perOverclock();
            this.outputFluids(var1);
            this.chance = var3;
            this.chancePerOverclock = var4;
            return this;
        } else {
            GTOCore.LOGGER.error("Chance cannot be less or equal to 0 or more than {}. Actual: {}.", new Object[]{10000, var2.base(), new Throwable()});
            return this;
        }
    }

    public RecipeBuilder ㅤࣦࣵࣥ(TagPrefix var1, Material var2, Chance var3) {
        return this.ㅤࣦࣵࣥ ? this : this.ㅤࣺ࣬ࣾ(ChemicalHelper.get(var1, var2), var3);
    }

    public RecipeBuilder ㅤࣦࣵࣥ(TagPrefix var1, Material var2, int var3, Chance var4) {
        return this.ㅤࣦࣵࣥ ? this : this.ㅤࣺ࣬ࣾ(ChemicalHelper.get(var1, var2, var3), var4);
    }

    public RecipeBuilder inputFluids(Fluid var1, long var2) {
        if (this.ㅤࣦࣵࣥ) {
            return this;
        } else if (var1 == Fluids.EMPTY) {
            throw new IllegalArgumentException("Tried to set an empty input fluid, id: " + this.id);
        } else {
            return this.ㅤࣦࣨࣻ(KeyIngredient.fluid(var1), var2);
        }
    }

    public RecipeBuilder inputFluids(Material var1, int var2) {
        if (this.chance == 10000 && this.fluidMaterialInfo) {
            if (this.tempFluidStacks == null) {
                this.tempFluidStacks = new ArrayList();
            }

            this.tempFluidStacks.add(new MaterialStack(var1, var2 * 3628800L / 144L));
        }

        return this.inputFluids(var1.getFluid(), var2);
    }

    public RecipeBuilder ㅤࣦࣵࣥ(Material var1, FluidStorageKey var2, long var3) {
        return this.inputFluids(var1.getFluid(var2), var3);
    }

    public RecipeBuilder ㅤࣺ࣬ࣾ(FluidStack var1) {
        if (this.ㅤࣦࣵࣥ) {
            return this;
        } else if (var1.isEmpty()) {
            throw new IllegalArgumentException("Tried to set an empty input fluid, id: " + this.id);
        } else {
            return this.ㅤࣦࣨࣻ(KeyIngredient.of(var1), var1.getAmount());
        }
    }

    public RecipeBuilder ㅤࣦࣵࣥ(TagKey<Fluid> var1, long var2) {
        return this.ㅤࣦࣵࣥ ? this : this.ㅤࣦࣨࣻ(KeyIngredient.fluidTag(var1), var2);
    }

    public RecipeBuilder ㅤࣦࣨࣻ(KeyIngredient var1, long var2) {
        if (this.ㅤࣦࣵࣥ) {
            return this;
        }

        super.inputFluids(var1, var2);
        return this;
    }

    public RecipeBuilder ㅤࣺ࣬ࣾ(Material var1, int var2) {
        return this.outputFluids(var1.getFluid(), var2);
    }

    public RecipeBuilder ㅤࣦࣵࣥ(Material var1, FluidStorageKey var2, int var3) {
        return this.outputFluids(var1.getFluid(var2), var3);
    }

    public RecipeBuilder outputFluids(Fluid var1, long var2) {
        if (this.ㅤࣦࣵࣥ) {
            return this;
        }

        if (var1 == Fluids.EMPTY) {
            throw new IllegalArgumentException("Tried to set an empty input fluid, id: " + this.id);
        }

        if (this.ㅤ࣮࣭ࣺ != null) {
            this.ㅤ࣮࣭ࣺ.add(((IUnique)var1).ae2$getUid());
        }

        return this.outputFluids(KeyIngredient.fluid(var1), var2);
    }

    public RecipeBuilder outputFluids(FluidStack var1) {
        if (this.ㅤࣦࣵࣥ) {
            return this;
        }

        if (var1.isEmpty()) {
            throw new IllegalArgumentException("Tried to set an empty output fluid, id: " + this.id);
        }

        if (this.ㅤ࣮࣭ࣺ != null) {
            this.ㅤ࣮࣭ࣺ.add(((IUnique)var1.getFluid()).ae2$getUid());
        }

        return this.outputFluids(KeyIngredient.of(var1), var1.getAmount());
    }

    public RecipeBuilder ㅤࣦࣵࣥ(FluidStack... var1) {
        if (this.ㅤࣦࣵࣥ) {
            return this;
        }

        for (FluidStack var4 : var1) {
            this.outputFluids(var4);
        }

        return this;
    }

    public RecipeBuilder outputFluids(KeyIngredient var1, long var2) {
        if (this.ㅤࣦࣵࣥ) {
            return this;
        }

        super.outputFluids(var1, var2);
        return this;
    }

    public <T> RecipeBuilder ㅤࣦࣵࣥ(DataComponentKey<T> var1, T var2) {
        if (this.ㅤࣦࣵࣥ) {
            return this;
        }

        if (this.data == null) {
            this.data = new DataComponentMap();
        }

        this.data.put(var1, var2);
        return this;
    }

    public RecipeBuilder ㅤࣦࣨࣻ(int var1) {
        return this.ㅤࣦࣵࣥ ? this : this.ㅤࣦࣵࣥ(GTRecipeDataKeys.EBF_TEMP, Integer.valueOf(var1));
    }

    public RecipeBuilder ㅤ࣯ࣴ࣪(int var1) {
        return this.ㅤࣦࣵࣥ ? this : this.inputItems(new ItemStack(Blocks.TNT, var1));
    }

    public RecipeBuilder ㅤࣦࣨࣻ(ItemStack var1) {
        return this.ㅤࣦࣵࣥ ? this : this.inputItems(var1);
    }

    public RecipeBuilder ㅤࣱࣳࣥ(int var1) {
        return this.ㅤࣦࣵࣥ ? this : this.ㅤࣦࣵࣥ(GTRecipeDataKeys.SOLDER_MULTIPLIER, Integer.valueOf(var1));
    }

    public RecipeBuilder ㅤࣦࣵࣥ(boolean var1) {
        return this.ㅤࣦࣵࣥ ? this : this.ㅤࣦࣵࣥ(GTRecipeDataKeys.DISABLE_DISTILLERY, Boolean.valueOf(var1));
    }

    public RecipeBuilder ㅤ࣮࣭ࣺ(long var1) {
        return this.ㅤࣦࣵࣥ ? this : this.ㅤࣦࣵࣥ(GTRecipeDataKeys.EU_TO_START, Long.valueOf(var1));
    }

    public RecipeBuilder ㅤࣺ࣬ࣾ(boolean var1) {
        return this.ㅤࣦࣵࣥ ? this : this.ㅤࣦࣵࣥ(GTRecipeDataKeys.SCAN_FOR_RESEARCH, Boolean.valueOf(var1));
    }

    public RecipeBuilder ㅤ࣮࣭ࣺ(boolean var1) {
        return this.ㅤࣦࣵࣥ ? this : this.ㅤࣦࣵࣥ(GTRecipeDataKeys.DURATION_IS_TOTAL_CWU, Boolean.valueOf(var1));
    }

    public RecipeBuilder ㅤࣦࣨࣻ(boolean var1) {
        return this.ㅤࣦࣵࣥ ? this : this.ㅤࣦࣵࣥ(GTRecipeDataKeys.HIDE_DURATION, Boolean.valueOf(var1));
    }

    public RecipeBuilder ㅤࣥࣼࣷ(int var1) {
        return this.ㅤࣦࣵࣥ ? this : this.ㅤࣦࣵࣥ(CleanroomCondition.get(var1));
    }

    public RecipeBuilder ㅤࣦࣵࣥ(ResourceKey<Level> var1, boolean var2) {
        return this.ㅤࣦࣵࣥ ? this : this.ㅤࣦࣵࣥ(new DimensionCondition(var2, var1));
    }

    public RecipeBuilder ㅤࣦࣵࣥ(ResourceLocation var1, boolean var2) {
        return this.ㅤࣦࣵࣥ ? this : this.ㅤࣦࣵࣥ(GTODimensions.getDimensionKey(var1), false);
    }

    public RecipeBuilder ㅤࣦࣵࣥ(ResourceKey<Level> var1) {
        return this.ㅤࣦࣵࣥ ? this : this.ㅤࣦࣵࣥ(var1, false);
    }

    public RecipeBuilder ㅤࣦࣨࣻ(ResourceLocation var1) {
        return this.ㅤࣦࣵࣥ ? this : this.ㅤࣦࣵࣥ(var1, false);
    }

    public RecipeBuilder ㅤࣺ࣬ࣾ(ResourceLocation var1, boolean var2) {
        return this.ㅤࣺ࣬ࣾ(ResourceKey.create(Registries.BIOME, var1), var2);
    }

    public RecipeBuilder ㅤ࣯ࣴ࣪(ResourceLocation var1) {
        return this.ㅤࣺ࣬ࣾ(var1, false);
    }

    public RecipeBuilder ㅤࣺ࣬ࣾ(ResourceKey<Biome> var1, boolean var2) {
        return this.ㅤࣦࣵࣥ(new BiomeCondition(var2, var1));
    }

    public RecipeBuilder ㅤࣺ࣬ࣾ(ResourceKey<Biome> var1) {
        return this.ㅤࣺ࣬ࣾ(var1, false);
    }

    public RecipeBuilder ㅤࣦࣵࣥ(float var1, boolean var2) {
        return this.ㅤࣦࣵࣥ ? this : this.ㅤࣦࣵࣥ(new RainingCondition(var2, var1));
    }

    public RecipeBuilder ㅤࣦࣵࣥ(float var1) {
        return this.ㅤࣦࣵࣥ ? this : this.ㅤࣦࣵࣥ(var1, false);
    }

    public RecipeBuilder ㅤࣺ࣬ࣾ(float var1, boolean var2) {
        return this.ㅤࣦࣵࣥ ? this : this.ㅤࣦࣵࣥ(new ThunderCondition(var2, var1));
    }

    public RecipeBuilder ㅤࣺ࣬ࣾ(float var1) {
        return this.ㅤࣦࣵࣥ ? this : this.ㅤࣺ࣬ࣾ(var1, false);
    }

    public RecipeBuilder ㅤࣦࣵࣥ(int var1, int var2, boolean var3) {
        return this.ㅤࣦࣵࣥ ? this : this.ㅤࣦࣵࣥ(new PositionYCondition(var3, var1, var2));
    }

    public RecipeBuilder ㅤࣦࣵࣥ(int var1, int var2) {
        return this.ㅤࣦࣵࣥ ? this : this.ㅤࣦࣵࣥ(var1, var2, false);
    }

    public RecipeBuilder ㅤ࣯ࣴ࣪(boolean var1) {
        return this.ㅤࣦࣵࣥ ? this : this.ㅤࣦࣵࣥ(var1 ? DaytimeCondition.NIGHT : DaytimeCondition.DAY);
    }

    public RecipeBuilder ㅤࣥࣼࣷ() {
        return this.ㅤࣦࣵࣥ ? this : this.ㅤ࣯ࣴ࣪(false);
    }

    public RecipeBuilder ㅤࣦࣵࣥ(RecipeModifier var1) {
        return (RecipeBuilder)super.addModifier(var1);
    }

    public RecipeBuilder ㅤࣦࣵࣥ(Block var1, Block var2) {
        return this.ㅤࣦࣵࣥ(new AdjacentBlockCondition(false, var1, var2));
    }

    public RecipeBuilder ㅤࣦࣵࣥ(Block var1, Block var2, boolean var3) {
        return this.ㅤࣦࣵࣥ(new AdjacentBlockCondition(var3, var1, var2));
    }

    public RecipeBuilder ㅤࣦࣵࣥ(Fluid var1, Fluid var2) {
        return this.ㅤࣦࣵࣥ(new AdjacentFluidCondition(false, var1, var2));
    }

    public RecipeBuilder ㅤࣦࣵࣥ(Fluid var1, Fluid var2, boolean var3) {
        return this.ㅤࣦࣵࣥ(new AdjacentFluidCondition(var3, var1, var2));
    }

    public RecipeBuilder ㅤࣦࣵࣥ(String var1, boolean var2) {
        if (!Mods.isFTBQuestsLoaded()) {
            GTCEu.LOGGER.error("FTBQuests is not loaded!");
            return this;
        } else if (var1.isEmpty()) {
            GTCEu.LOGGER.error("Quest ID cannot be empty for recipe {}", this.id);
            return this;
        } else {
            long var3;
            if ((var3 = QuestObjectBase.parseCodeString(var1)) == 0L) {
                GTCEu.LOGGER.error("Quest {} not found for recipe {}", var1, this.id);
                return this;
            } else {
                return this.ㅤࣦࣵࣥ(new FTBQuestCondition(var2, var3));
            }
        }
    }

    public RecipeBuilder ㅤࣺ࣬ࣾ(String var1) {
        return this.ㅤࣦࣵࣥ(var1, false);
    }

    public RecipeBuilder ㅤࣦࣵࣥ(GTRecipeCategory var1) {
        this.recipeCategory = var1;
        return this;
    }

    public RecipeBuilder ㅤࣱࣳࣥ(ResourceLocation var1) {
        this.id = var1;
        return this;
    }

    public RecipeBuilder ㅤࣦࣵࣥ(GTRecipeType var1) {
        this.recipeType = var1;
        return this;
    }

    public RecipeBuilder ㅤࣹࣳࣷ(int var1) {
        this.duration = var1;
        return this;
    }

    public RecipeBuilder ㅤࣲ࣯ࣣ(int var1) {
        this.chance = var1;
        return this;
    }

    public RecipeBuilder ㅤࣲࣦࣻ(int var1) {
        this.chancePerOverclock = var1;
        return this;
    }

    public RecipeBuilder ㅤࣦࣵࣥ(@Nullable Consumer<GTRecipeBuilder> var1) {
        if (GTRegistries.RECIPE_TYPES.isFrozen()) {
            throw new IllegalStateException("[register] registry %s has been frozen".formatted(this.recipeType));
        }

        this.onSave = var1;
        return this;
    }

    public RecipeBuilder ㅤࣹࣳࣷ() {
        return (RecipeBuilder)super.addMaterialInfo(true, true);
    }

    public RecipeBuilder ㅤࣱࣳࣥ(boolean var1) {
        return (RecipeBuilder)super.addMaterialInfo(var1);
    }

    public RecipeBuilder ㅤࣦࣵࣥ(boolean var1, boolean var2) {
        return (RecipeBuilder)super.addMaterialInfo(var1, var2);
    }

    public RecipeBuilder researchStation(UnaryOperator<StationBuilder> var1) {
        return (RecipeBuilder)super.researchStation(var1);
    }

    public RecipeBuilder researchNode(TechNode var1) {
        this.ㅤࣱࣳࣥ = var1;
        this.ㅤࣦࣵࣥ(new ResearchRecipeCondition(var1, getTypeID(this.id, this.recipeType), this.recipeType));
        return this;
    }

    public RecipeBuilder scanner(UnaryOperator<ScannerBuilder> var1) {
        return (RecipeBuilder)super.scanner(var1);
    }

    public RecipeBuilder ㅤ࣯ࣴ࣪(ItemStack var1) {
        return this.scanner(var1x -> (ScannerBuilder)var1x.researchStack(var1));
    }

    public RecipeBuilder ㅤࣦࣵࣥ(ItemLike var1) {
        return this.scanner(var1x -> (ScannerBuilder)var1x.researchStack(var1));
    }

    public RecipeBuilder ㅤ࣮࣭ࣺ(Material var1, int var2) {
        if (this.ㅤࣦࣵࣥ) {
            return this;
        }

        KeyIngredient var3 = ㅤ࣮࣭ࣺ(new MaterialEntry(GTOTagPrefix.CATALYST, var1));
        return this.ㅤࣱࣳࣥ(var3, var2);
    }

    public RecipeBuilder ㅤࣦࣵࣥ(Material var1) {
        return this.ㅤ࣮࣭ࣺ(var1, 1);
    }

    public RecipeBuilder ㅤࣱࣳࣥ(KeyIngredient var1, long var2) {
        if (this.ㅤࣦࣵࣥ) {
            return this;
        }

        ContentList var4 = this.data == null ? ContentList.EMPTY : (ContentList)this.data.getOrDefaultData(CatalystRecipeExtension.ㅤࣦࣵࣥ, ContentList.EMPTY);
        Builder var5;
        (var5 = new Builder(var4.size() + 1)).addAll(var4);
        var5.add(var1, var2, this.chance, this.chancePerOverclock);
        this.ㅤࣦࣵࣥ(CatalystRecipeExtension.ㅤࣦࣵࣥ, var5.build());
        return this.ㅤࣦࣵࣥ(CatalystRecipeExtension.ㅤࣦࣵࣥ);
    }

    public GTRecipeDefinition build() {
        this.ㅤࣲ࣯ࣣ();
        return new GTRecipeDefinition(
            false,
            this.recipeType,
            this.recipeCategory,
            this.id.withPrefix(this.recipeType.registryName.getPath() + "/"),
            this.builtItemInputs(),
            this.builtItemOutputs(),
            this.builtFluidInputs(),
            this.builtFluidOutputs(),
            ImmutableList.copyOf(this.getModifiers()),
            ImmutableList.copyOf(this.getConditions()),
            ImmutableList.copyOf(this.getRecipeExtensions()),
            ImmutableList.copyOf(this.getTickRecipeExtensions()),
            this.getData(),
            this.chanceFunction,
            this.eut,
            this.tier,
            this.duration,
            this.priority
        );
    }

    public GTRecipeDefinition build(boolean var1) {
        return this.build();
    }

    private void ㅤࣲ࣯ࣣ() {
        if (this.data != null && this.data.containsKey(CatalystRecipeExtension.ㅤࣦࣵࣥ)) {
            this.ㅤࣦࣵࣥ(CatalysisResearchRecipeExtension.INSTANCE);
        }

        if (this.eut < 0L) {
            this.ㅤࣦࣵࣥ(EnergyResearchRecipeExtension.INSTANCE);
        }
    }

    public GTRecipeDefinition save() {
        if (!this.ㅤࣦࣵࣥ && ㅤ࣯ࣴ࣪ != null) {
            ResourceLocation var1 = getTypeID(this.id, this.recipeType);
            if (this.recipeType != GTRecipeTypes.RESEARCH_STATION_RECIPES && this.recipeType != GTRecipeTypes.MACERATOR_RECIPES && ㅤ࣭ࣨࣷ.ㅤࣦࣵࣥ(var1) != null) {
                throw new IllegalStateException("Recipe with id " + var1 + " already exists!");
            }

            if (!ㅤࣹࣹࣦ.ㅤࣲ࣮ࣤ()) {
                return GTRecipeTypes.DUMMY_RECIPES.defaultDefinition;
            }

            if (this.onSave != null) {
                this.onSave.accept(this);
            }

            RecipeType var2 = (RecipeType)this.recipeType;
            if (this.ㅤࣺ࣬ࣾ != null) {
                var2.itemsCanBeProduced.addAll(this.ㅤࣺ࣬ࣾ);
            }

            if (this.ㅤ࣮࣭ࣺ != null) {
                var2.fluidsCanBeProduced.addAll(this.ㅤ࣮࣭ࣺ);
            }

            this.ㅤࣺ࣬ࣾ = null;
            this.ㅤ࣮࣭ࣺ = null;
            if (this.itemMaterialInfo) {
                this.ㅤࣲࣦࣻ();
            }

            if (!var2.ㅤ࣯ࣴ࣪
                && !this.recipeType.isNoSearch()
                && !this.recipeType.isScanner()
                && this.eut >= 0L
                && (this.data == null || this.data.getLong(MANATRecipeExtension.INSTANCE) >= 0L)) {
                this.duration = Math.max(1, (int)(this.duration * GTORules.RECIPE_DURATION.ㅤࣦࣵࣥ()));
            }

            this.ㅤࣲ࣯ࣣ();
            GTRecipeDefinition var3 = new GTRecipeDefinition(
                true,
                this.recipeType,
                this.recipeCategory,
                var1,
                this.builtItemInputs(),
                this.builtItemOutputs(),
                this.builtFluidInputs(),
                this.builtFluidOutputs(),
                ImmutableList.copyOf(this.getModifiers()),
                ImmutableList.copyOf(this.getConditions()),
                ImmutableList.copyOf(this.getRecipeExtensions()),
                ImmutableList.copyOf(this.getTickRecipeExtensions()),
                this.getData(),
                this.chanceFunction,
                this.eut,
                this.tier,
                this.duration,
                this.priority
            );
            this.getConditions()
                .stream()
                .filter(ResearchCondition.class::isInstance)
                .findAny()
                .map(ResearchCondition.class::cast)
                .ifPresent(var2x -> this.recipeType.addDataStickEntry(var2x.researchId, var3));
            ㅤ࣭ࣨࣷ.ㅤࣺ࣬ࣾ(var3);
            if (this.ㅤࣱࣳࣥ != null) {
                this.ㅤࣱࣳࣥ.addRecipeToNode(var3);
            }

            return var3;
        } else {
            return GTRecipeTypes.DUMMY_RECIPES.defaultDefinition;
        }
    }

    public static ResourceLocation getTypeID(ResourceLocation var0, GTRecipeType var1) {
        return RLUtils.fromNamespaceAndPath(var0.getNamespace(), var1.registryName.getPath() + "/" + var0.getPath());
    }

    public RecipeBuilder ㅤࣦࣨࣻ(Material var1, int var2) {
        return this.ㅤࣦࣵࣥ(var1.getFluid(var2));
    }

    public RecipeBuilder ㅤࣺ࣬ࣾ(TagKey<Item> var1) {
        int var2 = this.chance;
        this.chance = 0;
        this.ㅤࣦࣵࣥ(var1);
        this.chance = var2;
        return this;
    }

    public RecipeBuilder ㅤ࣮࣭ࣺ(String var1) {
        return this.notConsumable(RegistriesUtils.getItem(var1));
    }

    public RecipeBuilder ㅤࣦࣵࣥ(String var1, int var2) {
        return this.ㅤ࣮࣭ࣺ(RegistriesUtils.getItemStack(var1, var2));
    }

    public RecipeBuilder ㅤࣥࣼࣷ(ResourceLocation var1) {
        return this.ㅤࣦࣵࣥ(TagUtils.createItemTag(var1));
    }

    public RecipeBuilder ㅤࣦࣨࣻ(String var1) {
        return this.ㅤࣦࣵࣥ(TagUtils.createItemTag(var1));
    }

    public RecipeBuilder ㅤ࣯ࣴ࣪(String var1) {
        return this.ㅤࣦࣵࣥ(RegistriesUtils.getItem(var1));
    }

    public RecipeBuilder ㅤࣺ࣬ࣾ(String var1, int var2) {
        return this.ㅤࣦࣵࣥ(RegistriesUtils.getItem(var1), var2);
    }

    public RecipeBuilder ㅤࣦࣵࣥ(String var1, Chance var2) {
        return this.ㅤࣦࣵࣥ(RegistriesUtils.getItemStack(var1), var2);
    }

    public RecipeBuilder ㅤࣱࣳࣥ(String var1) {
        return this.ㅤࣺ࣬ࣾ(RegistriesUtils.getItem(var1));
    }

    public RecipeBuilder outputItems(String var1, int var2) {
        return this.outputItems(RegistriesUtils.getItem(var1), var2);
    }

    public RecipeBuilder ㅤ࣭ࣤࣳ(int var1) {
        return this.ㅤࣦࣵࣥ(new VacuumCondition(var1));
    }

    public RecipeBuilder ㅤࣥࣼࣷ(boolean var1) {
        return this.ㅤࣦࣵࣥ(new GravityCondition(var1));
    }

    public RecipeBuilder ㅤࣰࣥࣳ(int var1) {
        return this.ㅤࣦࣵࣥ(new HeatCondition(var1));
    }

    public RecipeBuilder ㅤ࣭ࣩࣶ(int var1) {
        return this.ㅤࣦࣵࣥ(new HeatCondition(true, var1, false));
    }

    public RecipeBuilder ㅤࣦࣵࣥ(ElectrolyteType var1, boolean var2, IonAmount... var3) {
        return this.ㅤࣦࣵࣥ(HalfReaction.builder(var1).ions(var3).fuel(var2).build());
    }

    public RecipeBuilder ㅤࣦࣵࣥ(ElectrolyteType var1, IonAmount... var2) {
        return this.ㅤࣦࣵࣥ(var1, false, var2);
    }

    public RecipeBuilder ㅤࣦࣵࣥ(HalfReaction var1) {
        return this.ㅤࣦࣵࣥ(HalfReactionRecipeExtension.INSTANCE, var1).ㅤࣦࣵࣥ(HalfReactionRecipeExtension.INSTANCE);
    }

    public RecipeBuilder ㅤࣹࣦ࣪(int var1) {
        return this.EUt(GTOValues.ㅤࣲࣹ࣬[var1]);
    }

    public RecipeBuilder MANAt(long var1) {
        if (var1 == 0L) {
            return this;
        }

        this.ㅤࣦࣵࣥ(MANATRecipeExtension.INSTANCE, Long.valueOf(var1));
        this.ㅤࣺ࣬ࣾ(MANATRecipeExtension.INSTANCE);
        if (this.recipeType != GTRecipeTypes.DUMMY_RECIPES) {
            this.tier = GTUtil.getTierByVoltage(Math.abs(var1)) + 1;
        }

        return this;
    }

    public RecipeBuilder ㅤ࣯ࣴ࣪(long var1) {
        if (var1 == 0L) {
            return this;
        }

        this.ㅤࣦࣵࣥ(MANARecipeExtension.INSTANCE, Long.valueOf(var1));
        this.ㅤࣦࣵࣥ(MANARecipeExtension.INSTANCE);
        return this;
    }

    public RecipeBuilder ㅤࣦࣨࣻ(Supplier<List<Component>> var1) {
        this.ㅤࣦࣨࣻ = var1;
        return this;
    }

    public RecipeBuilder ㅤࣱࣳࣥ(long var1) {
        if (var1 == 0L) {
            return this;
        }

        this.ㅤࣦࣵࣥ(ㅤࣰ࣬ࣵ.ㅤࣦࣨࣻ, Long.valueOf(var1));
        this.ㅤࣺ࣬ࣾ(ㅤࣰ࣬ࣵ.ㅤࣦࣨࣻ);
        return this;
    }

    public RecipeBuilder ㅤࣥࣼࣷ(long var1) {
        if (var1 == 0L) {
            return this;
        }

        this.ㅤࣦࣵࣥ(ㅤ࣭ࣧࣥ.ㅤࣦࣵࣥ, Long.valueOf(var1));
        this.ㅤࣦࣵࣥ(ㅤ࣭ࣧࣥ.ㅤࣦࣵࣥ);
        return this;
    }

    public RecipeBuilder ㅤࣦࣵࣥ(ResearchTag var1, int var2) {
        if (this.data != null && this.data.containsKey(ResearchPointsRecipeExtion.INSTANCE)) {
            ((ResearchPoints)this.data.getData(ResearchPointsRecipeExtion.INSTANCE)).addTo(var1, var2);
        } else {
            this.ㅤࣦࣵࣥ(ResearchPointsRecipeExtion.INSTANCE, ResearchPoints.of(var1, var2));
        }

        this.ㅤࣦࣵࣥ(ResearchPointsRecipeExtion.INSTANCE);
        return this;
    }

    public RecipeBuilder ㅤࣲࣶࣥ(int var1) {
        return this.ㅤࣦࣵࣥ(GTORecipeDataKeys.TEMPERATURE, Integer.valueOf(var1));
    }

    public RecipeBuilder ㅤࣩࣴࣻ(int var1) {
        return this.ㅤࣦࣵࣥ(new RunLimitCondition(var1));
    }

    public RecipeBuilder ㅤࣹࣳࣷ(ResourceLocation var1) {
        return this.ㅤࣦࣵࣥ(new RestrictedMachineCondition(var1));
    }

    private void ㅤࣲࣦࣻ() {
        Builder var1 = this.getItemOutputs();
        Builder var2 = this.getItemInputs();
        if (var1.size() == 1 && (!var2.isEmpty() || this.tempFluidStacks != null && !this.tempFluidStacks.isEmpty())) {
            Item var10 = null;
            int var3 = 0;
            AEKey var5;
            if ((var5 = var1.ingredient(0).displayKey()) instanceof AEItemKey) {
                AEItemKey var4;
                var10 = (var4 = (AEItemKey)var5).getItem();
                var3 = (int)Math.min(2147483647L, var1.amount(0));
            }

            if (var10 == null || var10 == Items.AIR) {
                return;
            }

            Reference2LongOpenHashMap var11 = new Reference2LongOpenHashMap();
            if (this.itemMaterialInfo && this.tempItemMaterialStacks != null) {
                Iterator var12 = this.tempItemMaterialStacks.iterator();

                while (var12.hasNext()) {
                    MaterialStack var8;
                    long var6 = (var8 = (MaterialStack)var12.next()).amount() / var3;
                    var11.addTo(var8.material(), var6);
                }
            }

            if (this.fluidMaterialInfo && this.tempFluidStacks != null) {
                Iterator var13 = this.tempFluidStacks.iterator();

                while (var13.hasNext()) {
                    MaterialStack var9;
                    long var14 = (var9 = (MaterialStack)var13.next()).amount() / var3;
                    var11.addTo(var9.material(), var14);
                }
            }

            if (!var11.isEmpty()) {
                ItemMaterialData.registerMaterialInfo(var10, new ItemMaterialInfo(var11));
            }
        }
    }

    public RecipeBuilder ㅤ࣮ࣽࣨ(int var1) {
        this.priority = var1;
        return this;
    }

    public RecipeBuilder ㅤࣹ࣪ࣵ(int var1) {
        this.tier = var1;
        return this;
    }

    public RecipeBuilder ㅤࣺ࣬ࣾ(TagPrefix var1, Material var2, Chance var3) {
        return this.ㅤࣦࣵࣥ(ChemicalHelper.getItem(var1, var2), var3);
    }

    static {
        ResearchManager.DATA_ITEM_PROVIDER = var0 -> {
            if (var0 > 16384) {
                return (Item)GTOItems.MICROCOSM.get();
            } else if (var0 > 4096) {
                return (Item)GTOItems.OBSIDIAN_MATRIX.get();
            } else if (var0 > 1024) {
                return (Item)GTOItems.ATOMIC_ARCHIVES.get();
            } else if (var0 > 256) {
                return (Item)GTOItems.NEURAL_MATRIX.get();
            } else {
                return var0 > 32 ? (Item)GTItems.TOOL_DATA_MODULE.get() : (Item)GTItems.TOOL_DATA_ORB.get();
            }
        };
    }
}
