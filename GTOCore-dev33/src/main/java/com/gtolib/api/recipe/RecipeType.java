package com.gtolib.api.recipe;

import appeng.api.stacks.AEFluidKey;
import appeng.api.stacks.AEItemKey;
import appeng.api.stacks.AEKey;
import com.gregtechceu.gtceu.GTCEu;
import com.gregtechceu.gtceu.api.gui.SteamTexture;
import com.gregtechceu.gtceu.api.recipe.GTRecipeBuilder;
import com.gregtechceu.gtceu.api.recipe.GTRecipeDefinition;
import com.gregtechceu.gtceu.api.recipe.GTRecipeType;
import com.gregtechceu.gtceu.api.recipe.RecipeDB;
import com.gregtechceu.gtceu.api.recipe.GTRecipeType.ICustomRecipeLogic;
import com.gregtechceu.gtceu.api.recipe.category.GTRecipeCategory;
import com.gregtechceu.gtceu.api.recipe.content.KeyIngredient;
import com.gregtechceu.gtceu.api.recipe.handler.IO;
import com.gregtechceu.gtceu.api.recipe.handler.RecipeHandlerUnit;
import com.gregtechceu.gtceu.api.recipe.info.EURecipeInfo;
import com.gregtechceu.gtceu.api.recipe.info.FluidRecipeInfo;
import com.gregtechceu.gtceu.api.recipe.info.ItemRecipeInfo;
import com.gregtechceu.gtceu.api.recipe.info.RecipeInfo;
import com.gregtechceu.gtceu.api.recipe.ui.GTRecipeTypeUI;
import com.gregtechceu.gtceu.api.recipe.ui.RecipeInfoBuilder;
import com.gregtechceu.gtceu.api.recipe.ui.RecipeSlotLayout;
import com.gregtechceu.gtceu.api.registry.GTRegistries;
import com.gregtechceu.gtceu.api.sound.SoundEntry;
import com.gregtechceu.gtceu.utils.FormattingUtil;
import com.gto.fastcollection.fastutil.OpenCacheHashSet;
import com.gto.recipesearch.IntLongMap;
import com.gtolib.ㅤ࣭ࣨࣷ;
import com.gtolib.api.item.IItem;
import com.gtolib.api.recipe.lookup.IngredientConverter;
import com.gtolib.api.recipe.lookup.MapIngredient;
import com.gtolib.utils.GTOUtils;
import com.gtolib.utils.RLUtils;
import com.lowdragmc.lowdraglib.gui.texture.IGuiTexture;
import com.lowdragmc.lowdraglib.gui.texture.ResourceTexture;
import com.lowdragmc.lowdraglib.gui.texture.ProgressTexture.FillDirection;
import it.unimi.dsi.fastutil.ints.IntOpenHashSet;
import it.unimi.dsi.fastutil.ints.IntSet;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Map;
import java.util.Set;
import java.util.function.BiConsumer;
import java.util.function.BiPredicate;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class RecipeType extends GTRecipeType {
    Map<ResourceLocation, Boolean> ㅤࣦࣵࣥ;
    public final IntSet itemsCanBeProduced = new IntOpenHashSet();
    public final IntSet fluidsCanBeProduced = new IntOpenHashSet();
    public boolean ㅤࣦࣨࣻ = false;
    public boolean ㅤ࣯ࣴ࣪ = false;
    private IngredientConverter<KeyIngredient> ㅤࣱࣳࣥ = MapIngredient.INGREDIENT_CONVERTER;
    private IngredientConverter<AEItemKey> ㅤࣥࣼࣷ = MapIngredient.ITEM_CONVERTER;
    private static boolean ㅤࣹࣳࣷ;

    public RecipeType(ResourceLocation var1, String var2, net.minecraft.world.item.crafting.RecipeType<?>... var3) {
        super(var1, var2, var3);
        this.ㅤࣺ࣬ࣾ(new RecipeBuilder(var1, this));
    }

    public void convertIngredient(KeyIngredient var1, long var2, IntLongMap var4) {
        MapIngredient.ㅤࣦࣵࣥ(this.ㅤࣱࣳࣥ, var1, var2, var4);
    }

    public void convertKey(AEKey var1, long var2, IntLongMap var4) {
        if (var1 instanceof AEItemKey var6) {
            this.ㅤࣥࣼࣷ.convert(var6, var2, var4);
        } else {
            if (var1 instanceof AEFluidKey) {
                AEFluidKey var5;
                MapIngredient.convertFluid(var5 = (AEFluidKey)var1, var2, var4);
            }
        }
    }

    public boolean search(RecipeHandlerUnit var1, IntLongMap var2, BiPredicate<RecipeHandlerUnit, GTRecipeDefinition> var3) {
        RecipeDB var4 = this.db;
        return this.db != null && MapIngredient.isReady() ? var4.search(var1, var2, var3) : false;
    }

    public boolean search(IntLongMap var1, Predicate<GTRecipeDefinition> var2) {
        RecipeDB var3 = this.db;
        return this.db != null && MapIngredient.isReady() ? var3.search(var1, var2) : false;
    }

    public static void ㅤࣦࣵࣥ() {
        if (!ㅤࣹࣳࣷ) {
            ㅤࣹࣳࣷ = true;
            GTOUtils.asyncExecute(
                () -> {
                    GTRegistries.RECIPE_TYPES.forEach(var0 -> var0.recipes.clear());
                    ㅤ࣭ࣨࣷ.ㅤࣦࣵࣥ().forEach(var0 -> {
                        GTRecipeType var1 = var0.recipeType;
                        if (var0.recipeType instanceof RecipeType) {
                            RecipeType var2;
                            (var2 = (RecipeType)var1).recipes.put(var0.id, var0);
                        }
                    });
                    GTRegistries.RECIPE_TYPES.forEach(var0 -> {
                        if (var0 instanceof RecipeType) {
                            if ((var0 = (RecipeType)var0).noSearch) {
                                var0.db = null;
                                return;
                            }

                            var0.initDB();
                        }
                    });
                    MapIngredient.ㅤࣦࣵࣥ
                        .reference2ObjectEntrySet()
                        .fastForEach(
                            var0 -> ((IItem)var0.getKey())
                                .gtolib$setMapItem(((Set)var0.getValue()).stream().mapToInt(var0x -> MapIngredient.ㅤࣺ࣬ࣾ.getInt(var0x)).toArray())
                        );
                    MapIngredient.ㅤࣺ࣬ࣾ = null;
                    MapIngredient.ㅤࣦࣵࣥ = null;
                    MapIngredient.ㅤࣺ࣬ࣾ();
                }
            );
        }
    }

    public RecipeBuilder ㅤࣦࣵࣥ(ResourceLocation var1) {
        RecipeBuilder var2 = this.ㅤ࣮࣭ࣺ().ㅤ࣮࣭ࣺ(var1);
        if (this.ㅤࣦࣵࣥ != null && this.ㅤࣦࣵࣥ.containsKey(var1)) {
            var2.ㅤࣦࣵࣥ = true;
            this.ㅤࣦࣵࣥ.put(var1, Boolean.TRUE);
        }

        return var2;
    }

    public RecipeBuilder ㅤࣦࣵࣥ(ResourceLocation var1, Object... var2) {
        if (var2.length > 0) {
            String var3 = Arrays.stream(var2)
                .map(Object::toString)
                .<String>map(FormattingUtil::toLowerCaseUnderscore)
                .reduce("", (var0, var1x) -> var0 + "_" + var1x);
            var1 = var1.withSuffix(var3);
        }

        return this.ㅤࣦࣵࣥ(var1);
    }

    public RecipeBuilder ㅤࣦࣵࣥ(String var1) {
        return this.ㅤࣦࣵࣥ(GTCEu.id(var1));
    }

    public RecipeBuilder ㅤࣦࣵࣥ(String var1, Object... var2) {
        return this.ㅤࣦࣵࣥ(GTCEu.id(var1), var2);
    }

    public RecipeBuilder ㅤࣦࣵࣥ(GTRecipeBuilder var1) {
        return this.ㅤ࣮࣭ࣺ().ㅤࣦࣵࣥ(var1);
    }

    public RecipeType ㅤࣦࣵࣥ(Consumer<GTRecipeBuilder> var1) {
        this.ㅤ࣮࣭ࣺ().ㅤࣦࣵࣥ(var1);
        return this;
    }

    public RecipeType ㅤࣦࣵࣥ(int var1, int var2, int var3, int var4) {
        return this.ㅤࣦࣵࣥ(IO.IN, ItemRecipeInfo.INSTANCE, var1)
            .ㅤࣦࣵࣥ(IO.IN, FluidRecipeInfo.INSTANCE, var3)
            .ㅤࣦࣵࣥ(IO.OUT, ItemRecipeInfo.INSTANCE, var2)
            .ㅤࣦࣵࣥ(IO.OUT, FluidRecipeInfo.INSTANCE, var4);
    }

    public RecipeType ㅤࣦࣵࣥ(IO var1) {
        if (var1.support(IO.IN)) {
            this.ㅤࣦࣵࣥ(IO.IN, EURecipeInfo.INSTANCE, 1);
        }

        if (var1.support(IO.OUT)) {
            this.ㅤࣦࣵࣥ(IO.OUT, EURecipeInfo.INSTANCE, 1);
        }

        return this.ㅤࣦࣵࣥ(3);
    }

    public RecipeType ㅤࣦࣵࣥ(IO var1, RecipeInfo var2, int var3) {
        if (var1 == IO.IN || var1 == IO.BOTH) {
            this.maxInputs.put(var2, var3);
        }

        if (var1 == IO.OUT || var1 == IO.BOTH) {
            this.maxOutputs.put(var2, var3);
        }

        return this;
    }

    public RecipeType ㅤࣦࣵࣥ(boolean var1, boolean var2, IGuiTexture var3) {
        return (RecipeType)super.setSlotOverlay(var1, var2, var3);
    }

    public RecipeType ㅤࣦࣵࣥ(boolean var1, boolean var2, boolean var3, IGuiTexture var4) {
        return (RecipeType)super.setSlotOverlay(var1, var2, var3, var4);
    }

    public RecipeType ㅤࣦࣵࣥ(ResourceTexture var1, FillDirection var2) {
        return (RecipeType)super.setProgressBar(var1, var2);
    }

    public RecipeType ㅤࣦࣵࣥ(SteamTexture var1, FillDirection var2) {
        return (RecipeType)super.setSteamProgressBar(var1, var2);
    }

    public RecipeType ㅤࣦࣵࣥ(BiConsumer<GTRecipeDefinition, RecipeInfoBuilder> var1) {
        return (RecipeType)super.setUiBuilder(var1);
    }

    public RecipeType ㅤࣦࣵࣥ(RecipeSlotLayout var1) {
        return (RecipeType)super.setSlotLayout(var1);
    }

    public RecipeType ㅤࣦࣵࣥ(int var1) {
        return (RecipeType)super.setMaxTooltips(var1);
    }

    public RecipeType ㅤࣦࣵࣥ(boolean var1) {
        return (RecipeType)super.setXEIVisible(var1);
    }

    public RecipeType ㅤࣺ࣬ࣾ(BiConsumer<GTRecipeDefinition, RecipeInfoBuilder> var1) {
        if (GTRegistries.RECIPE_TYPES.isFrozen()) {
            throw new IllegalStateException("[register] registry %s has been frozen".formatted(this.registryName));
        }

        this.dataInfos.add(var1);
        return this;
    }

    public RecipeType ㅤࣺ࣬ࣾ(boolean var1) {
        return (RecipeType)super.setPlaceholderEnergy(var1);
    }

    public RecipeType ㅤࣦࣵࣥ(Component var1, Function<GTRecipeDefinition, @Nullable Component> var2) {
        return (RecipeType)super.addDataRequirement(var1, var2);
    }

    public RecipeType ㅤࣺ࣬ࣾ(Component var1, Function<GTRecipeDefinition, @Nullable Component> var2) {
        return (RecipeType)super.addDataProperty(var1, var2);
    }

    public RecipeType ㅤࣦࣵࣥ(ICustomRecipeLogic var1) {
        if (GTRegistries.RECIPE_TYPES.isFrozen()) {
            throw new IllegalStateException("[register] registry %s has been frozen".formatted(this.registryName));
        } else {
            return (RecipeType)super.addCustomRecipeLogic(var1);
        }
    }

    public RecipeType ㅤࣺ࣬ࣾ(Consumer<GTRecipeBuilder> var1) {
        if (GTRegistries.RECIPE_TYPES.isFrozen()) {
            throw new IllegalStateException("[register] registry %s has been frozen".formatted(this.registryName));
        } else {
            return (RecipeType)super.prepareBuilder(var1);
        }
    }

    public RecipeType ㅤࣺ࣬ࣾ(GTRecipeBuilder var1) {
        if (GTRegistries.RECIPE_TYPES.isFrozen()) {
            throw new IllegalStateException("[register] registry %s has been frozen".formatted(this.registryName));
        } else {
            return (RecipeType)super.setRecipeBuilder(var1);
        }
    }

    public RecipeType ㅤࣦࣵࣥ(GTRecipeTypeUI var1) {
        return (RecipeType)super.setRecipeUI(var1);
    }

    public RecipeType ㅤࣦࣵࣥ(GTRecipeType var1) {
        return (RecipeType)super.setSmallRecipeMap(var1);
    }

    public RecipeType ㅤࣺ࣬ࣾ() {
        return (RecipeType)super.getSmallRecipeMap();
    }

    public RecipeType ㅤࣦࣵࣥ(@Nullable Supplier<ItemStack> var1) {
        return (RecipeType)super.setIconSupplier(var1);
    }

    public RecipeType ㅤࣦࣵࣥ(@Nullable SoundEntry var1) {
        this.sound = var1;
        return this;
    }

    @Nullable
    public Collection<GTRecipeDefinition> getDataStickEntry(@NotNull String var1) {
        Collection var2;
        GTRecipeDefinition var3;
        return (var2 = super.getDataStickEntry(var1)) == null && (var3 = (GTRecipeDefinition)this.recipes.get(RLUtils.parse(var1))) != null
            ? Collections.singleton(var3)
            : var2;
    }

    public RecipeType ㅤ࣮࣭ࣺ(boolean var1) {
        this.isScanner = var1;
        return this;
    }

    public RecipeType ㅤࣦࣨࣻ(boolean var1) {
        this.hasResearchSlot = var1;
        return this;
    }

    public RecipeType ㅤ࣯ࣴ࣪(boolean var1) {
        return (RecipeType)super.setOffsetVoltageText(var1);
    }

    public RecipeType ㅤࣺ࣬ࣾ(int var1) {
        return (RecipeType)super.setVoltageTextOffset(var1);
    }

    public Set<GTRecipeCategory> getCategories() {
        OpenCacheHashSet var1 = new OpenCacheHashSet(this.categoryMap.keySet());
        this.getProxyRecipes().forEach(var1x -> {
            if (var1x instanceof RecipeType var2) {
                var1.addAll(var2.getCategories());
            }
        });
        return var1;
    }

    public RecipeBuilder ㅤࣺ࣬ࣾ(String var1, Object... var2) {
        return this.ㅤࣦࣵࣥ(var1, var2);
    }

    public void ㅤࣺ࣬ࣾ(String var1) {
        this.ㅤࣦࣵࣥ.put(GTCEu.id(var1), Boolean.FALSE);
    }

    public RecipeType ㅤࣱࣳࣥ(boolean var1) {
        this.noSearch = var1;
        return this;
    }

    public RecipeType ㅤࣥࣼࣷ(boolean var1) {
        this.ㅤ࣯ࣴ࣪ = var1;
        return this;
    }

    public RecipeType ㅤࣦࣵࣥ(IngredientConverter<KeyIngredient> var1) {
        this.ㅤࣱࣳࣥ = var1;
        return this;
    }

    public RecipeType ㅤࣺ࣬ࣾ(IngredientConverter<AEItemKey> var1) {
        this.ㅤࣥࣼࣷ = var1;
        this.ㅤࣦࣨࣻ = var1 != MapIngredient.ITEM_CONVERTER;
        return this;
    }

    private RecipeBuilder ㅤ࣮࣭ࣺ() {
        return (RecipeBuilder)this.recipeBuilder;
    }
}
