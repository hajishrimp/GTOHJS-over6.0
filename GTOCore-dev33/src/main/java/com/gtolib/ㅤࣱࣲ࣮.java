package com.gtolib;

import appeng.api.stacks.AEItemKey;
import appeng.api.stacks.AEKey;
import com.gregtechceu.gtceu.api.recipe.GTRecipeDefinition;
import com.gregtechceu.gtceu.api.recipe.RecipeCondition;
import com.gregtechceu.gtceu.api.recipe.content.Chance;
import com.gregtechceu.gtceu.api.recipe.content.ContentList;
import com.gregtechceu.gtceu.api.recipe.content.KeyIngredient;
import com.gregtechceu.gtceu.api.transfer.key.KeyInventory;
import com.gregtechceu.gtceu.common.data.GTRecipeDataKeys;
import com.gregtechceu.gtceu.common.recipe.condition.CleanroomCondition;
import com.gregtechceu.gtceu.common.recipe.condition.DaytimeCondition;
import com.gregtechceu.gtceu.common.recipe.condition.FTBQuestCondition;
import com.gregtechceu.gtceu.common.recipe.condition.PositionYCondition;
import com.gregtechceu.gtceu.common.recipe.condition.RainingCondition;
import com.gregtechceu.gtceu.common.recipe.condition.ThunderCondition;
import com.gregtechceu.gtceu.common.recipe.condition.VentCondition;
import com.gregtechceu.gtceu.uipro.UIElement;
import com.gregtechceu.gtceu.uipro.elements.Button;
import com.gregtechceu.gtceu.uipro.elements.NumberField;
import com.gregtechceu.gtceu.uipro.elements.Switch;
import com.gregtechceu.gtceu.uipro.elements.TextField;
import com.gregtechceu.gtceu.uipro.elements.TextLine;
import com.gregtechceu.gtceu.uipro.styletemplate.UITheme;
import com.gregtechceu.gtceu.uipro.utils.NumberExpressions;
import com.gregtechceu.gtceu.uipro.window.MachineWindow;
import com.gregtechceu.gtceu.uipro.window.Popup;
import com.gto.datasynclib.datastream.DataComponentKey;
import com.gtocore.api.electrochemistry.HalfReaction;
import com.gtocore.api.electrochemistry.HalfReactionRecipeExtension;
import com.gtocore.api.research.techtree.TechNode;
import com.gtocore.api.research.techtree.TechTreeManager;
import com.gtocore.common.data.GTORecipeDataKeys;
import com.gtocore.common.recipe.condition.BeamCondition;
import com.gtocore.common.recipe.condition.GravityCondition;
import com.gtocore.common.recipe.condition.HeatCondition;
import com.gtocore.common.recipe.condition.ResearchRecipeCondition;
import com.gtocore.common.recipe.condition.RunLimitCondition;
import com.gtocore.common.recipe.condition.VacuumCondition;
import com.gtolib.api.recipe.RecipeBuilder;
import com.gtolib.api.recipe.extension.CatalystRecipeExtension;
import com.gtolib.api.recipe.extension.MANARecipeExtension;
import com.gtolib.api.recipe.extension.MANATRecipeExtension;
import com.gtolib.gtm.recipe.editor.RecipeEditorUIFactory;
import com.gtolib.utils.StringConverter;
import com.lowdragmc.lowdraglib.gui.widget.Widget;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.function.Consumer;
import java.util.function.Function;
import net.minecraft.core.NonNullList;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.CraftingRecipe;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.ShapedRecipe;
import net.minecraft.world.item.crafting.ShapelessRecipe;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

public final class ㅤࣱࣲ࣮ {
    private static final Component ㅤࣩࣴࣻ = Component.literal("\u8bf7\u9009\u62e9\u7814\u7a76\u8282\u70b9");
    private static final Component ㅤ࣮ࣽࣨ = Component.literal("\u6700\u5c0f Y \u4e0d\u80fd\u5927\u4e8e\u6700\u5927 Y");
    private static final Component ㅤࣹ࣪ࣵ = Component.literal("\u6700\u5c0f\u6ce2\u957f\u4e0d\u80fd\u5927\u4e8e\u6700\u5927\u6ce2\u957f");
    private static final Field ㅤ࣫ࣼࣴ = ㅤࣦࣵࣥ(RecipeCondition.class, "isReverse");
    private static final Field ㅤࣱࣾࣧ = ㅤࣦࣵࣥ(FTBQuestCondition.class, "parsedQuestId");
    private static final Field ㅤࣰࣶࣷ = ㅤࣦࣵࣥ(VacuumCondition.class, "tier");
    private static final Field ㅤࣩ࣭ࣨ = ㅤࣦࣵࣥ(HeatCondition.class, "temperature");
    private static final Field ㅤ࣬ࣾࣨ = ㅤࣦࣵࣥ(HeatCondition.class, "machineCheck");
    private static final Field ㅤࣲ࣮ࣤ = ㅤࣦࣵࣥ(RunLimitCondition.class, "count");
    private static final Field ㅤࣶࣵࣤ = ㅤࣦࣵࣥ(BeamCondition.class, "minIntensity");
    private static final Field ㅤࣲࣦࣵ = ㅤࣦࣵࣥ(BeamCondition.class, "minWavelength");
    private static final Field ㅤࣶࣾࣷ = ㅤࣦࣵࣥ(BeamCondition.class, "maxWavelength");
    private static final Field ㅤ࣬ࣻࣤ = ㅤࣦࣵࣥ(BeamCondition.class, "hasPolarization");
    private static final Field ㅤࣶࣻࣧ = ㅤࣦࣵࣥ(BeamCondition.class, "polarization");
    public final ㅤࣼࣤࣸ ㅤࣦࣵࣥ;
    public final boolean ㅤࣺ࣬ࣾ;
    public final boolean ㅤ࣮࣭ࣺ;
    final ㅤࣨࣧ࣪ ㅤࣦࣨࣻ = new ㅤࣨࣧ࣪();
    final ㅤࣱࣲ࣮.ㅤࣩࣶࣤ[] ㅤ࣯ࣴ࣪;
    final ArrayList<ㅤࣱࣲ࣮.ㅤ࣯ࣩࣥ> ㅤࣱࣳࣥ = new ArrayList<>(48);
    final ArrayList<ㅤࣱࣲ࣮.ㅤ࣯ࣩࣥ> ㅤࣥࣼࣷ = new ArrayList<>(8);
    final ArrayList<ㅤࣱࣲ࣮.ㅤ࣯ࣩࣥ> ㅤࣹࣳࣷ = new ArrayList<>(16);
    long ㅤࣲ࣯ࣣ = 30L;
    int ㅤࣲࣦࣻ = 200;
    int ㅤ࣭ࣤࣳ;
    long ㅤࣰࣥࣳ;
    boolean ㅤ࣭ࣩࣶ;
    boolean ㅤࣹࣦ࣪;
    @Nullable
    private CraftingRecipe ㅤࣳࣥࣸ;
    private boolean ㅤࣺ࣪ࣼ;
    public RecipeEditorUIFactory.ㅤ࣯ࣩࣥ ㅤࣲࣶࣥ = RecipeEditorUIFactory.ㅤ࣯ࣩࣥ.ㅤࣦࣵࣥ;

    public ㅤࣱࣲ࣮(ㅤࣼࣤࣸ var1, boolean var2, boolean var3) {
        this.ㅤࣦࣵࣥ = var1;
        this.ㅤࣺ࣬ࣾ = (boolean)var2;
        this.ㅤ࣮࣭ࣺ = var3;
        this.ㅤ࣯ࣴ࣪ = new ㅤࣱࣲ࣮.ㅤࣩࣶࣤ[var1.ㅤࣹࣳࣷ.size() + var1.ㅤࣲ࣯ࣣ.size() + var1.ㅤࣲࣦࣻ.size() + var1.ㅤ࣭ࣤࣳ.size()];
        var2 = this.ㅤࣦࣵࣥ(0, var1.ㅤࣹࣳࣷ, false, false);
        var2 = this.ㅤࣦࣵࣥ(var2, var1.ㅤࣲ࣯ࣣ, true, false);
        var2 = this.ㅤࣦࣵࣥ(var2, var1.ㅤࣲࣦࣻ, false, true);
        this.ㅤࣦࣵࣥ(var2, var1.ㅤ࣭ࣤࣳ, true, true);
        this.ㅤࣦࣨࣻ();
        this.ㅤ࣯ࣴ࣪();
        this.ㅤࣱࣳࣥ();
    }

    public boolean ㅤࣦࣵࣥ(GTRecipeDefinition var1) {
        if (this.ㅤࣺ࣬ࣾ && var1.registered && var1.recipeType == this.ㅤࣦࣵࣥ.ㅤࣥࣼࣷ) {
            HalfReaction var2;
            return !ㅤࣦࣵࣥ(CatalystRecipeExtension.ㅤࣺ࣬ࣾ(var1), this.ㅤࣦࣵࣥ.ㅤࣹࣳࣷ.size(), true)
                    || !ㅤࣦࣵࣥ(var1.itemOutputs, this.ㅤࣦࣵࣥ.ㅤࣲ࣯ࣣ.size(), false)
                    || !ㅤࣦࣵࣥ(var1.fluidInputs, this.ㅤࣦࣵࣥ.ㅤࣲࣦࣻ.size(), false)
                    || !ㅤࣦࣵࣥ(var1.fluidOutputs, this.ㅤࣦࣵࣥ.ㅤ࣭ࣤࣳ.size(), false)
                ? false
                : (var2 = (HalfReaction)var1.data.getData(HalfReactionRecipeExtension.INSTANCE)) == null
                    || var2.ions().size() + var2.requiredIons().size() <= 1024;
        } else {
            return false;
        }
    }

    public boolean ㅤࣦࣵࣥ(CraftingRecipe var1, Level var2) {
        if (this.ㅤࣳࣥࣸ != var1) {
            this.ㅤࣳࣥࣸ = var1;
            this.ㅤࣺ࣪ࣼ = this.ㅤ࣮࣭ࣺ(var1, var2);
        }

        return this.ㅤࣺ࣪ࣼ;
    }

    private boolean ㅤ࣮࣭ࣺ(CraftingRecipe var1, Level var2) {
        if (this.ㅤࣺ࣬ࣾ || this.ㅤࣦࣵࣥ.ㅤࣹࣳࣷ.size() < 9 || this.ㅤࣦࣵࣥ.ㅤࣲ࣯ࣣ.size() <= 0) {
            return false;
        }

        if (!(var1 instanceof ShapedRecipe) && !(var1 instanceof ShapelessRecipe)) {
            return false;
        }

        NonNullList var3;
        if (!(var3 = var1.getIngredients()).isEmpty() && var3.size() <= 9) {
            ShapedRecipe var4;
            if (!(var1 instanceof ShapedRecipe)
                || (var4 = (ShapedRecipe)var1).getWidth() > 0
                    && var4.getWidth() <= 3
                    && var4.getHeight() > 0
                    && var4.getHeight() <= 3
                    && var3.size() == var4.getWidth() * var4.getHeight()) {
                if (AEItemKey.of(var1.getResultItem(var2.registryAccess())) == null) {
                    return false;
                }

                Iterator var6 = var3.iterator();

                while (var6.hasNext()) {
                    Ingredient var5;
                    if (!(var5 = (Ingredient)var6.next()).isEmpty() && KeyIngredient.of(var5).displayKey() == null) {
                        return false;
                    }
                }

                return true;
            } else {
                return false;
            }
        } else {
            return false;
        }
    }

    public void ㅤࣺ࣬ࣾ(CraftingRecipe var1, Level var2) {
        ㅤࣱࣲ࣮.ㅤࣩࣶࣤ[] var3 = this.ㅤ࣯ࣴ࣪;
        int var4 = this.ㅤ࣯ࣴ࣪.length;

        for (int var5 = 0; var5 < var4; var5++) {
            ㅤࣱࣲ࣮.ㅤࣩࣶࣤ var6;
            (var6 = var3[var5]).ㅤࣺ࣬ࣾ();
        }

        this.ㅤࣹࣦ࣪ = var1 instanceof ShapelessRecipe;
        ShapedRecipe var9;
        int var8 = var1 instanceof ShapedRecipe ? (var9 = (ShapedRecipe)var1).getWidth() : 3;
        NonNullList var10 = var1.getIngredients();

        for (int var11 = 0; var11 < var10.size(); var11++) {
            Ingredient var13;
            if (!(var13 = (Ingredient)var10.get(var11)).isEmpty()) {
                int var7 = var11 / var8 * 3 + var11 % var8;
                ㅤࣱࣲ࣮.ㅤࣩࣶࣤ var14;
                (var14 = this.ㅤ࣯ࣴ࣪[var7]).ㅤࣲ࣯ࣣ = var13;
                var14.ㅤࣹࣳࣷ = KeyIngredient.of(var13);
                var14.ㅤࣲࣦࣻ = var14.ㅤࣹࣳࣷ.displayKey();
                var14.ㅤࣦࣵࣥ.set(var14.ㅤࣺ࣬ࣾ, var14.ㅤࣲࣦࣻ, 1L);
            }
        }

        ItemStack var12 = var1.getResultItem(var2.registryAccess());
        this.ㅤࣦࣵࣥ.ㅤࣲ࣯ࣣ.set(0, AEItemKey.of(var12), var12.getCount());
        this.ㅤࣦࣵࣥ.ㅤࣦࣵࣥ = var1.getId().toString();
    }

    private static boolean ㅤࣦࣵࣥ(ContentList var0, int var1, boolean var2) {
        int var3 = 0;
        boolean var4 = false;

        for (int var5 = 0; var5 < var0.size(); var5++) {
            if (var2 && !var4 && ㅤࣦࣵࣥ(var0, var5)) {
                var4 = true;
            } else if (++var3 > var1 || var0.ingredient(var5).displayKey() == null) {
                return false;
            }
        }

        return true;
    }

    private static boolean ㅤࣦࣵࣥ(ContentList var0, int var1) {
        return var0.ingredient(var1).kind() == 3 && var0.amount(var1) == 1L && var0.chance(var1) == 0 && var0.boost(var1) == 0;
    }

    public void ㅤࣺ࣬ࣾ(GTRecipeDefinition var1) {
        ㅤࣱࣲ࣮.ㅤࣩࣶࣤ[] var2 = this.ㅤ࣯ࣴ࣪;
        int var3 = this.ㅤ࣯ࣴ࣪.length;

        for (int var4 = 0; var4 < var3; var4++) {
            ㅤࣱࣲ࣮.ㅤࣩࣶࣤ var5;
            (var5 = var2[var4]).ㅤࣺ࣬ࣾ();
        }

        this.ㅤ࣭ࣤࣳ = 0;
        this.ㅤ࣭ࣩࣶ = false;
        int var6 = this.ㅤࣦࣵࣥ(CatalystRecipeExtension.ㅤࣺ࣬ࣾ(var1), 0, this.ㅤࣦࣵࣥ.ㅤࣹࣳࣷ.size(), true);
        int var7 = this.ㅤࣦࣵࣥ(var1.itemOutputs, var6, this.ㅤࣦࣵࣥ.ㅤࣲ࣯ࣣ.size(), false);
        int var8 = this.ㅤࣦࣵࣥ(var1.fluidInputs, var7, this.ㅤࣦࣵࣥ.ㅤࣲࣦࣻ.size(), false);
        this.ㅤࣦࣵࣥ(var1.fluidOutputs, var8, this.ㅤࣦࣵࣥ.ㅤ࣭ࣤࣳ.size(), false);
        String var10 = var1.id.getPath();
        String var12 = var1.recipeType.registryName.getPath() + "/";
        this.ㅤࣦࣵࣥ.ㅤࣦࣵࣥ = var10.startsWith(var12) ? var10.substring(var12.length()) : var10;
        this.ㅤࣲ࣯ࣣ = var1.eut;
        this.ㅤࣲࣦࣻ = var1.duration;
        this.ㅤࣰࣥࣳ = (Long)var1.data.getOrDefaultData(MANATRecipeExtension.INSTANCE, 0L);
        Iterator var14 = this.ㅤࣱࣳࣥ.iterator();

        while (var14.hasNext()) {
            ((ㅤࣱࣲ࣮.ㅤ࣯ࣩࣥ)var14.next()).ㅤࣦࣵࣥ(var1);
        }

        var14 = this.ㅤࣥࣼࣷ.iterator();

        while (var14.hasNext()) {
            ((ㅤࣱࣲ࣮.ㅤ࣯ࣩࣥ)var14.next()).ㅤࣦࣵࣥ(var1);
        }

        this.ㅤࣹࣳࣷ.clear();
        this.ㅤࣱࣳࣥ();
        RecipeCondition[] var16 = var1.conditions;
        int var9 = var1.conditions.length;

        for (int var11 = 0; var11 < var9; var11++) {
            RecipeCondition var13 = var16[var11];
            this.ㅤࣦࣵࣥ(var13);
        }

        this.ㅤࣦࣨࣻ.ㅤࣦࣵࣥ((HalfReaction)var1.data.getData(HalfReactionRecipeExtension.INSTANCE));
    }

    private int ㅤࣦࣵࣥ(ContentList var1, int var2, int var3, boolean var4) {
        int var5 = var2;

        for (int var6 = 0; var6 < var1.size(); var6++) {
            if (var4 && !this.ㅤ࣭ࣩࣶ && ㅤࣦࣵࣥ(var1, var6)) {
                this.ㅤ࣭ࣤࣳ = var1.ingredient(var6).circuitConfiguration();
                this.ㅤ࣭ࣩࣶ = true;
            } else {
                ㅤࣱࣲ࣮.ㅤࣩࣶࣤ var7 = this.ㅤ࣯ࣴ࣪[var5++];
                KeyIngredient var8 = var1.ingredient(var6);
                var7.ㅤࣹࣳࣷ = var8;
                var7.ㅤࣲࣦࣻ = var8.displayKey();
                var7.ㅤࣦࣵࣥ.set(var7.ㅤࣺ࣬ࣾ, var7.ㅤࣲࣦࣻ, var1.amount(var6));
                var7.ㅤ࣯ࣴ࣪ = var1.chance(var6);
                var7.ㅤࣦࣵࣥ(var1.boost(var6));
                var7.ㅤࣥࣼࣷ = !var7.ㅤ࣮࣭ࣺ && var7.ㅤ࣯ࣴ࣪ == 0 && var7.ㅤࣱࣳࣥ == 0;
            }
        }

        return var2 + var3;
    }

    private void ㅤࣦࣵࣥ(RecipeCondition var1) {
        boolean var2 = (Boolean)ㅤࣦࣵࣥ(ㅤ࣫ࣼࣴ, (RecipeCondition)var1);
        switch (var1) {
            case CleanroomCondition var12:
                this.ㅤࣦࣵࣥ(0, var12.minTier, var2);
                return;
            case RainingCondition var11:
                this.ㅤࣦࣵࣥ(1, var11.level, var2);
                return;
            case ThunderCondition var10:
                this.ㅤࣦࣵࣥ(2, var10.level, var2);
                return;
            case PositionYCondition var9:
                this.ㅤࣦࣵࣥ(3, var9.min, var9.max, var2);
                return;
            case DaytimeCondition var8:
                this.ㅤࣦࣵࣥ(4, var2);
                return;
            case VentCondition var7:
                this.ㅤࣦࣵࣥ(5);
                return;
            case FTBQuestCondition var17:
                this.ㅤࣦࣵࣥ(6, ㅤࣦࣵࣥ(ㅤࣱࣾࣧ, (RecipeCondition)var1), var2);
                return;
            case VacuumCondition var15:
                this.ㅤࣦࣵࣥ(7, ㅤࣦࣵࣥ(ㅤࣰࣶࣷ, (RecipeCondition)var1));
                return;
            case GravityCondition var6:
                this.ㅤࣦࣵࣥ(8, var6.zero);
                return;
            case HeatCondition var16:
                this.ㅤࣦࣵࣥ(ㅤࣦࣵࣥ(ㅤ࣬ࣾࣨ, (RecipeCondition)var1) ? 11 : (var2 ? 10 : 9), ㅤࣦࣵࣥ(ㅤࣩ࣭ࣨ, (RecipeCondition)var1));
                return;
            case RunLimitCondition var14:
                this.ㅤࣦࣵࣥ(12, ㅤࣦࣵࣥ(ㅤࣲ࣮ࣤ, (RecipeCondition)var1));
                return;
            case BeamCondition var13:
                this.ㅤࣦࣵࣥ(
                    13,
                    ㅤࣦࣵࣥ(ㅤࣶࣵࣤ, (RecipeCondition)var1),
                    ㅤࣦࣵࣥ(ㅤࣲࣦࣵ, (RecipeCondition)var1),
                    ㅤࣦࣵࣥ(ㅤࣶࣾࣷ, (RecipeCondition)var1),
                    ㅤࣦࣵࣥ(ㅤ࣬ࣻࣤ, (RecipeCondition)var1),
                    ㅤࣦࣵࣥ(ㅤࣶࣻࣧ, (RecipeCondition)var1)
                );
                return;
            case ResearchRecipeCondition var5:
                this.ㅤࣦࣵࣥ(14, var5.getTechNode().getManager().getId(), var5.getTechNode().name, var5.isRequiresNode());
            default:
        }
    }

    private void ㅤࣦࣵࣥ(int var1, Object... var2) {
        ㅤࣱࣲ࣮.ㅤ࣯ࣩࣥ var4;
        if ((var4 = this.ㅤࣹࣳࣷ.get(var1)).ㅤࣦࣨࣻ) {
            var4 = var4.ㅤࣦࣵࣥ();
            this.ㅤࣹࣳࣷ.add(var4);
        }

        var4.ㅤࣦࣨࣻ = true;

        for (int var3 = 0; var3 < var2.length; var3++) {
            var4.ㅤࣺ࣬ࣾ[var3].ㅤࣦࣵࣥ(var2[var3]);
        }
    }

    private static Field ㅤࣦࣵࣥ(Class<?> var0, String var1) {
        try {
            Field var3;
            (var3 = var0.getDeclaredField(var1)).setAccessible(true);
            return var3;
        } catch (ReflectiveOperationException var2) {
            throw new ExceptionInInitializerError(var2);
        }
    }

    private static Object ㅤࣦࣵࣥ(Field var0, RecipeCondition var1) {
        try {
            return var0.get(var1);
        } catch (IllegalAccessException var2) {
            throw new IllegalStateException("Cannot read recipe condition " + var0, var2);
        }
    }

    private int ㅤࣦࣵࣥ(int var1, KeyInventory<?> var2, boolean var3, boolean var4) {
        for (int var5 = 0; var5 < var2.size(); var5++) {
            this.ㅤ࣯ࣴ࣪[var1++] = new ㅤࣱࣲ࣮.ㅤࣩࣶࣤ(var2, var5, var3, var4);
        }

        return var1;
    }

    @Nullable
    Popup ㅤࣦࣵࣥ(int var1) {
        ㅤࣱࣲ࣮.ㅤࣩࣶࣤ var3;
        return var1 >= 0 && var1 < this.ㅤ࣯ࣴ࣪.length
            ? Popup.of(
                () -> var0,
                var2 -> {
                    NumberField var3x;
                    (var3x = NumberField.ofLong(-1, var3::ㅤࣦࣵࣥ, var3::ㅤࣦࣵࣥ, 1L, 9223372036854775807L)).disabled(() -> var3.ㅤࣦࣵࣥ.keyAt(var3.ㅤࣺ࣬ࣾ) == null, null);
                    var2.addChild(ㅤࣺ࣬ࣾ(var3.ㅤࣦࣨࣻ ? "\u6570\u91cf (mB)" : "\u6570\u91cf", var3x));
                    if (this.ㅤࣺ࣬ࣾ) {
                        var3x = NumberField.ofInt(-1, () -> var3.ㅤ࣯ࣴ࣪, var1xx -> var3.ㅤ࣯ࣴ࣪ = var1xx, 0, 10000);
                        NumberField var4 = NumberField.ofInt(-1, () -> var3.ㅤࣱࣳࣥ, var1xx -> var3.ㅤࣱࣳࣥ = var1xx, 0, 10000);
                        var3x.disabled(() -> var3.ㅤࣥࣼࣷ, null);
                        var4.disabled(() -> var3.ㅤࣥࣼࣷ, null);
                        var2.addChildren(
                            new Widget[]{
                                ㅤࣺ࣬ࣾ(var3.ㅤ࣮࣭ࣺ ? "\u4ea7\u51fa\u6982\u7387 (10000 = 100%)" : "\u6d88\u8017\u6982\u7387 (10000 = 100%)", var3x),
                                ㅤࣺ࣬ࣾ(
                                    var3.ㅤ࣮࣭ࣺ
                                        ? "\u6bcf\u6b21\u8d85\u9891\u63d0\u9ad8\u4ea7\u51fa\u6982\u7387 (100 = 1%)"
                                        : "\u6bcf\u6b21\u8d85\u9891\u964d\u4f4e\u6d88\u8017\u6982\u7387 (100 = 1%)",
                                    var4
                                )
                            }
                        );
                        if (!var3.ㅤ࣮࣭ࣺ) {
                            var2.addChild(ㅤࣦࣵࣥ("\u4e0d\u6d88\u8017", Switch.of(() -> var3.ㅤࣥࣼࣷ, var1xx -> {
                                var3.ㅤࣥࣼࣷ = var1xx;
                                if (!var1xx && var3.ㅤ࣯ࣴ࣪ == 0) {
                                    var3.ㅤ࣯ࣴ࣪ = 10000;
                                }
                            })));
                        }
                    }
                }
            )
            : null;
    }

    Popup ㅤࣦࣵࣥ() {
        return Popup.of(() -> var0, var1 -> {
            for (ㅤࣱࣲ࣮.ㅤ࣯ࣩࣥ var3 : this.ㅤࣥࣼࣷ) {
                var1.addChild(var3.ㅤࣺ࣬ࣾ());
            }

            for (ㅤࣱࣲ࣮.ㅤ࣯ࣩࣥ var5 : this.ㅤࣱࣳࣥ) {
                var1.addChild(var5.ㅤࣺ࣬ࣾ());
            }
        });
    }

    void ㅤࣦࣵࣥ(MachineWindow var1) {
        ㅤࣱࣲ࣮.ㅤ࣯ࣩࣥ[] var2 = new ㅤࣱࣲ࣮.ㅤ࣯ࣩࣥ[1];
        int var3 = var1.registerTransientPage(new ㅤࣱ࣯ࣼ(() -> var2[0] == null ? null : var2[0].ㅤ࣮࣭ࣺ(), var1x -> var2[0].ㅤࣦࣵࣥ(var1x)));
        var1.registerPopup("recipe_editor.conditions", var4 -> var4 == 0 ? this.ㅤࣦࣵࣥ(var3xx -> {
            var2[0] = var3xx;
            var1.openTransientPage(var3);
        }) : null);
    }

    private Popup ㅤࣦࣵࣥ(Consumer<ㅤࣱࣲ࣮.ㅤ࣯ࣩࣥ> var1) {
        return Popup.of(() -> var0, var2 -> {
            for (ㅤࣱࣲ࣮.ㅤ࣯ࣩࣥ var4 : this.ㅤࣹࣳࣷ) {
                var2.addChild(var4.ㅤࣦࣵࣥ(var4.ㅤࣦࣵࣥ.equals("\u7814\u7a76\u8282\u70b9") ? () -> var1.accept(var4) : null));
            }

            var2.addChild(TextLine.of(-1, this::ㅤ࣮࣭ࣺ));
        });
    }

    private Component ㅤ࣮࣭ࣺ() {
        switch (this.ㅤࣺ࣬ࣾ()) {
            case "\u8bf7\u9009\u62e9\u7814\u7a76\u8282\u70b9":
                return ㅤࣩࣴࣻ;
            case "\u6700\u5c0f Y \u4e0d\u80fd\u5927\u4e8e\u6700\u5927 Y":
                return ㅤ࣮ࣽࣨ;
            case "\u6700\u5c0f\u6ce2\u957f\u4e0d\u80fd\u5927\u4e8e\u6700\u5927\u6ce2\u957f":
                return ㅤࣹ࣪ࣵ;
            default:
                return Component.empty();
        }
    }

    String ㅤࣺ࣬ࣾ() {
        String var1;
        if (!(var1 = this.ㅤࣦࣨࣻ.ㅤࣺ࣬ࣾ()).isEmpty()) {
            return var1;
        }

        Iterator var4 = this.ㅤࣹࣳࣷ.iterator();

        while (var4.hasNext()) {
            ㅤࣱࣲ࣮.ㅤ࣯ࣩࣥ var2;
            if ((var2 = (ㅤࣱࣲ࣮.ㅤ࣯ࣩࣥ)var4.next()).ㅤࣦࣨࣻ) {
                TechTreeManager var3;
                if (var2.ㅤࣦࣵࣥ.equals("\u7814\u7a76\u8282\u70b9")
                    && ((var3 = TechTreeManager.getManager(var2.ㅤࣺ࣬ࣾ[0].ㅤࣹࣳࣷ)) == null || var3.getNode(var2.ㅤࣺ࣬ࣾ[1].ㅤࣹࣳࣷ) == null)) {
                    return "\u8bf7\u9009\u62e9\u7814\u7a76\u8282\u70b9";
                }

                if (var2.ㅤࣦࣵࣥ.equals("Y \u5750\u6807") && var2.ㅤࣺ࣬ࣾ[0].ㅤ࣯ࣴ࣪ > var2.ㅤࣺ࣬ࣾ[1].ㅤ࣯ࣴ࣪) {
                    return "\u6700\u5c0f Y \u4e0d\u80fd\u5927\u4e8e\u6700\u5927 Y";
                }

                if (var2.ㅤࣦࣵࣥ.equals("\u675f\u6d41") && var2.ㅤࣺ࣬ࣾ[1].ㅤ࣯ࣴ࣪ > var2.ㅤࣺ࣬ࣾ[2].ㅤ࣯ࣴ࣪) {
                    return "\u6700\u5c0f\u6ce2\u957f\u4e0d\u80fd\u5927\u4e8e\u6700\u5927\u6ce2\u957f";
                }
            }
        }

        return "";
    }

    void ㅤࣦࣵࣥ(StringBuilder var1, String var2, String var3) {
        Iterator var4 = this.ㅤࣱࣳࣥ.iterator();

        while (var4.hasNext()) {
            ((ㅤࣱࣲ࣮.ㅤ࣯ࣩࣥ)var4.next()).ㅤࣦࣵࣥ(var1);
        }

        var4 = this.ㅤࣥࣼࣷ.iterator();

        while (var4.hasNext()) {
            ((ㅤࣱࣲ࣮.ㅤ࣯ࣩࣥ)var4.next()).ㅤࣦࣵࣥ(var1);
        }

        var4 = this.ㅤࣹࣳࣷ.iterator();

        while (var4.hasNext()) {
            ㅤࣱࣲ࣮.ㅤ࣯ࣩࣥ var5;
            if ((var5 = (ㅤࣱࣲ࣮.ㅤ࣯ࣩࣥ)var4.next()).ㅤࣦࣨࣻ) {
                if (!var5.ㅤࣦࣵࣥ.equals("\u7814\u7a76\u8282\u70b9")) {
                    var5.ㅤࣦࣵࣥ(var1);
                } else {
                    String var6;
                    ㅤࣱࣲ࣮.ㅤ࣮ࣤ࣪[] var9;
                    if ((var6 = StringConverter.ㅤࣦࣵࣥ(TechTreeManager.getManager((var9 = var5.ㅤࣺ࣬ࣾ)[0].ㅤࣹࣳࣷ).getNode(var9[1].ㅤࣹࣳࣷ))) == null) {
                        var6 = "TechTreeManager.getManager(" + var9[0].ㅤ࣮࣭ࣺ() + ").getNode(" + var9[1].ㅤ࣮࣭ࣺ() + ")";
                    }

                    var1.append(".addCondition(new ResearchRecipeCondition(")
                        .append(var6)
                        .append(", RecipeBuilder.getTypeID(")
                        .append(var3.indexOf(58) >= 0 ? "new ResourceLocation(" : "GTOCore.id(")
                        .append(ㅤࣺ࣬ࣾ(var3))
                        .append("), ")
                        .append(var2)
                        .append("), ")
                        .append(var2)
                        .append(", ")
                        .append(var9[2].ㅤ࣮࣭ࣺ())
                        .append("))\n");
                }
            }
        }
    }

    GTRecipeDefinition ㅤࣦࣵࣥ(String var1) {
        ResourceLocation var9 = var1.indexOf(58) >= 0 ? new ResourceLocation(var1) : GTOCore.id(var1);
        RecipeBuilder var2 = (RecipeBuilder)this.ㅤࣦࣵࣥ.ㅤࣥࣼࣷ.recipeBuilder(var9);
        ㅤࣱࣲ࣮.ㅤࣩࣶࣤ[] var3 = this.ㅤ࣯ࣴ࣪;
        int var4 = this.ㅤ࣯ࣴ࣪.length;

        for (int var5 = 0; var5 < var4; var5++) {
            ㅤࣱࣲ࣮.ㅤࣩࣶࣤ var6;
            AEKey var7;
            if ((var7 = (var6 = var3[var5]).ㅤࣦࣵࣥ.keyAt(var6.ㅤࣺ࣬ࣾ)) != null) {
                KeyIngredient var21 = ㅤ࣯ࣣࣤ.ㅤࣦࣵࣥ(var6.ㅤࣦࣵࣥ(ㅤࣲ࣬ࣤ.ㅤࣦࣵࣥ(var7, var6.ㅤ࣮࣭ࣺ)));
                if (!var6.ㅤ࣮࣭ࣺ && CatalystRecipeExtension.ㅤࣦࣵࣥ(var21)) {
                    var2.ㅤࣲ࣯ࣣ(var6.ㅤࣥࣼࣷ ? 0 : var6.ㅤ࣯ࣴ࣪).ㅤࣲࣦࣻ(var6.ㅤࣦࣨࣻ()).ㅤࣱࣳࣥ(var21, var6.ㅤࣦࣵࣥ()).ㅤࣲ࣯ࣣ(10000).ㅤࣲࣦࣻ(0);
                } else {
                    (var6.ㅤࣦࣨࣻ ? (var6.ㅤ࣮࣭ࣺ ? var2.getFluidOutputs() : var2.getFluidInputs()) : (var6.ㅤ࣮࣭ࣺ ? var2.getItemOutputs() : var2.getItemInputs()))
                        .add(var21, var6.ㅤࣦࣵࣥ(), var6.ㅤࣥࣼࣷ && !var6.ㅤ࣮࣭ࣺ ? 0 : var6.ㅤ࣯ࣴ࣪, var6.ㅤࣦࣨࣻ());
                }
            }
        }

        if (this.ㅤ࣭ࣤࣳ > 0 || this.ㅤ࣭ࣩࣶ) {
            var2.ㅤ࣮࣭ࣺ(this.ㅤ࣭ࣤࣳ);
        }

        var2.EUt(this.ㅤࣲ࣯ࣣ).ㅤࣹࣳࣷ(this.ㅤࣲࣦࣻ);
        if (this.ㅤࣰࣥࣳ != 0L) {
            var2.MANAt(this.ㅤࣰࣥࣳ);
        }

        Iterator var11 = this.ㅤࣱࣳࣥ.iterator();

        while (var11.hasNext()) {
            ㅤࣱࣲ࣮.ㅤ࣯ࣩࣥ var14;
            if ((var14 = (ㅤࣱࣲ࣮.ㅤ࣯ࣩࣥ)var11.next()).ㅤࣦࣨࣻ) {
                var14.ㅤࣦࣵࣥ(var2);
            }
        }

        Iterator var12 = this.ㅤࣥࣼࣷ.iterator();

        while (var12.hasNext()) {
            ㅤࣱࣲ࣮.ㅤ࣯ࣩࣥ var15;
            if ((var15 = (ㅤࣱࣲ࣮.ㅤ࣯ࣩࣥ)var12.next()).ㅤࣦࣨࣻ) {
                ㅤࣱࣲ࣮.ㅤ࣮ࣤ࣪ var17 = var15.ㅤࣺ࣬ࣾ[0];
                switch (var15.ㅤࣦࣵࣥ) {
                    case "\u9ad8\u7089\u6e29\u5ea6 (K)":
                        var2.ㅤࣦࣨࣻ((int)var17.ㅤ࣯ࣴ࣪);
                        break;
                    case "\u70ed\u91cf HU":
                        var2.ㅤࣥࣼࣷ(var17.ㅤ࣯ࣴ࣪);
                        break;
                    case "\u70ed\u91cf HU/t":
                        var2.ㅤࣱࣳࣥ(var17.ㅤ࣯ࣴ࣪);
                        break;
                    case "\u603b\u9b54\u529b MANA":
                        var2.ㅤ࣯ࣴ࣪(var17.ㅤ࣯ࣴ࣪);
                        break;
                    case "\u8ba1\u7b97\u5de5\u4f5c\u5355\u4f4d CWU/t":
                        var2.ㅤࣺ࣬ࣾ(var17.ㅤ࣯ࣴ࣪);
                        break;
                    case "\u65f6\u957f\u4f5c\u4e3a\u603b CWU":
                        var2.ㅤ࣮࣭ࣺ(var17.ㅤࣥࣼࣷ);
                        break;
                    default:
                        throw new IllegalStateException("Unknown editor extension: " + var15.ㅤࣦࣵࣥ);
                }
            }
        }

        HalfReaction var13;
        if ((var13 = this.ㅤࣦࣨࣻ.ㅤ࣮࣭ࣺ()) != null) {
            var2.ㅤࣦࣵࣥ(var13);
        }

        ResourceLocation var16 = RecipeBuilder.getTypeID(var9, this.ㅤࣦࣵࣥ.ㅤࣥࣼࣷ);
        Iterator var18 = this.ㅤࣹࣳࣷ.iterator();

        while (var18.hasNext()) {
            ㅤࣱࣲ࣮.ㅤ࣯ࣩࣥ var20;
            if ((var20 = (ㅤࣱࣲ࣮.ㅤ࣯ࣩࣥ)var18.next()).ㅤࣦࣨࣻ) {
                ㅤࣱࣲ࣮.ㅤ࣮ࣤ࣪[] var23 = var20.ㅤࣺ࣬ࣾ;

                Object var24 = switch (var20.ㅤࣦࣵࣥ) {
                    case "\u6d01\u51c0\u5ba4" -> new CleanroomCondition(var23[1].ㅤࣥࣼࣷ, (int)var23[0].ㅤ࣯ࣴ࣪);
                    case "\u964d\u96e8" -> new RainingCondition(var23[1].ㅤࣥࣼࣷ, (float)var23[0].ㅤࣱࣳࣥ);
                    case "\u96f7\u66b4" -> new ThunderCondition(var23[1].ㅤࣥࣼࣷ, (float)var23[0].ㅤࣱࣳࣥ);
                    case "Y \u5750\u6807" -> new PositionYCondition(var23[2].ㅤࣥࣼࣷ, (int)var23[0].ㅤ࣯ࣴ࣪, (int)var23[1].ㅤ࣯ࣴ࣪);
                    case "\u663c\u591c" -> var23[0].ㅤࣥࣼࣷ ? DaytimeCondition.NIGHT : DaytimeCondition.DAY;
                    case "\u6392\u6c14\u7545\u901a" -> VentCondition.INSTANCE;
                    case "FTB \u4efb\u52a1" -> new FTBQuestCondition(var23[1].ㅤࣥࣼࣷ, var23[0].ㅤ࣯ࣴ࣪);
                    case "\u771f\u7a7a" -> new VacuumCondition((int)var23[0].ㅤ࣯ࣴ࣪);
                    case "\u91cd\u529b" -> new GravityCondition(var23[0].ㅤࣥࣼࣷ);
                    case "\u70ed\u91cf\u6e29\u5ea6" -> new HeatCondition((int)var23[0].ㅤ࣯ࣴ࣪);
                    case "\u70ed\u91cf\u6e29\u5ea6\u4e0a\u9650" -> HeatCondition.maximumTemperature((int)var23[0].ㅤ࣯ࣴ࣪);
                    case "\u673a\u5668\u6e29\u5ea6\u4e0a\u9650" -> HeatCondition.maximumMachineTemperature((int)var23[0].ㅤ࣯ࣴ࣪);
                    case "\u8fd0\u884c\u6b21\u6570\u9650\u5236" -> new RunLimitCondition((int)var23[0].ㅤ࣯ࣴ࣪);
                    case "\u675f\u6d41" -> var23[3].ㅤࣥࣼࣷ
                        ? new BeamCondition(var23[0].ㅤ࣯ࣴ࣪, (int)var23[1].ㅤ࣯ࣴ࣪, (int)var23[2].ㅤ࣯ࣴ࣪, var23[4].ㅤࣱࣳࣥ)
                        : new BeamCondition(var23[0].ㅤ࣯ࣴ࣪, (int)var23[1].ㅤ࣯ࣴ࣪, (int)var23[2].ㅤ࣯ࣴ࣪);
                    case "\u7814\u7a76\u8282\u70b9" -> new ResearchRecipeCondition(
                        TechTreeManager.getManager(var23[0].ㅤࣹࣳࣷ).getNode(var23[1].ㅤࣹࣳࣷ), var16, this.ㅤࣦࣵࣥ.ㅤࣥࣼࣷ, var23[2].ㅤࣥࣼࣷ
                    );
                    default -> throw new IllegalStateException("Unknown editor condition: " + var20.ㅤࣦࣵࣥ);
                };
                var2.ㅤࣦࣵࣥ((RecipeCondition)var24);
            }
        }

        return var2.build();
    }

    private void ㅤࣦࣵࣥ(String var1, ㅤࣱࣲ࣮.ㅤࣩࣸࣻ var2, DataComponentKey<?> var3) {
        this.ㅤࣱࣳࣥ
            .add(new ㅤࣱࣲ࣮.ㅤ࣯ࣩࣥ(var1, var1x -> ".addData(GTORecipeDataKeys." + var1 + ", " + var1x[0].ㅤ࣮࣭ࣺ() + ")", new ㅤࣱࣲ࣮.ㅤ࣮ࣤ࣪("\u503c", var2)).ㅤࣦࣵࣥ(var3));
    }

    private void ㅤࣦࣨࣻ() {
        this.ㅤࣦࣵࣥ("IS_CUSTOM", ㅤࣱࣲ࣮.ㅤࣩࣸࣻ.BOOLEAN, GTORecipeDataKeys.IS_CUSTOM);
        this.ㅤࣦࣵࣥ("SPECIAL", ㅤࣱࣲ࣮.ㅤࣩࣸࣻ.BOOLEAN, GTORecipeDataKeys.SPECIAL);
        this.ㅤࣦࣵࣥ("TIER", ㅤࣱࣲ࣮.ㅤࣩࣸࣻ.INT, GTORecipeDataKeys.TIER);
        this.ㅤࣦࣵࣥ("EU", ㅤࣱࣲ࣮.ㅤࣩࣸࣻ.LONG, GTORecipeDataKeys.EU);
        this.ㅤࣦࣵࣥ("WIRELESS_EU_HI", ㅤࣱࣲ࣮.ㅤࣩࣸࣻ.LONG, GTORecipeDataKeys.WIRELESS_EU_HI);
        this.ㅤࣦࣵࣥ("WIRELESS_EU_LO", ㅤࣱࣲ࣮.ㅤࣩࣸࣻ.LONG, GTORecipeDataKeys.WIRELESS_EU_LO);
        this.ㅤࣦࣵࣥ("WIRELESS_EUT", ㅤࣱࣲ࣮.ㅤࣩࣸࣻ.LONG, GTORecipeDataKeys.WIRELESS_EUT);
        this.ㅤࣦࣵࣥ("WIRELESS_SETTLE_TICKS", ㅤࣱࣲ࣮.ㅤࣩࣸࣻ.INT, GTORecipeDataKeys.WIRELESS_SETTLE_TICKS);
        this.ㅤࣦࣵࣥ("TEMPERATURE", ㅤࣱࣲ࣮.ㅤࣩࣸࣻ.INT, GTORecipeDataKeys.TEMPERATURE);
        this.ㅤࣦࣵࣥ("CONVERTED_ENERGY", ㅤࣱࣲ࣮.ㅤࣩࣸࣻ.LONG, GTORecipeDataKeys.CONVERTED_ENERGY);
        this.ㅤࣦࣵࣥ("EFFICIENCY", ㅤࣱࣲ࣮.ㅤࣩࣸࣻ.FLOAT, GTORecipeDataKeys.EFFICIENCY);
        this.ㅤࣦࣵࣥ("RADIOACTIVITY", ㅤࣱࣲ࣮.ㅤࣩࣸࣻ.INT, GTORecipeDataKeys.RADIOACTIVITY);
        this.ㅤࣦࣵࣥ("RADIOACTIVITY_END", ㅤࣱࣲ࣮.ㅤࣩࣸࣻ.INT, GTORecipeDataKeys.RADIOACTIVITY_END);
        this.ㅤࣦࣵࣥ("FILTER_CASING", ㅤࣱࣲ࣮.ㅤࣩࣸࣻ.INT, GTORecipeDataKeys.FILTER_CASING);
        this.ㅤࣦࣵࣥ("EV_MIN", ㅤࣱࣲ࣮.ㅤࣩࣸࣻ.INT, GTORecipeDataKeys.EV_MIN);
        this.ㅤࣦࣵࣥ("EV_MAX", ㅤࣱࣲ࣮.ㅤࣩࣸࣻ.INT, GTORecipeDataKeys.EV_MAX);
        this.ㅤࣦࣵࣥ("EVT", ㅤࣱࣲ࣮.ㅤࣩࣸࣻ.INT, GTORecipeDataKeys.EVT);
        this.ㅤࣦࣵࣥ("FR_HEAT", ㅤࣱࣲ࣮.ㅤࣩࣸࣻ.INT, GTORecipeDataKeys.FR_HEAT);
        this.ㅤࣦࣵࣥ("MODULE", ㅤࣱࣲ࣮.ㅤࣩࣸࣻ.INT, GTORecipeDataKeys.MODULE);
        this.ㅤࣦࣵࣥ("NANO_FORGE_TIER", ㅤࣱࣲ࣮.ㅤࣩࣸࣻ.INT, GTORecipeDataKeys.NANO_FORGE_TIER);
        this.ㅤࣦࣵࣥ("GRINDBALL", ㅤࣱࣲ࣮.ㅤࣩࣸࣻ.INT, GTORecipeDataKeys.GRINDBALL);
        this.ㅤࣦࣵࣥ("SPOOL", ㅤࣱࣲ࣮.ㅤࣩࣸࣻ.INT, GTORecipeDataKeys.SPOOL);
        this.ㅤࣦࣵࣥ("NEUTRON_FLUX", ㅤࣱࣲ࣮.ㅤࣩࣸࣻ.FLOAT, GTORecipeDataKeys.NEUTRON_FLUX);
        this.ㅤࣦࣵࣥ("NEUTRON_FLUX_CHANGE", ㅤࣱࣲ࣮.ㅤࣩࣸࣻ.FLOAT, GTORecipeDataKeys.NEUTRON_FLUX_CHANGE);
        this.ㅤࣦࣵࣥ("HEAT", ㅤࣱࣲ࣮.ㅤࣩࣸࣻ.FLOAT, GTORecipeDataKeys.HEAT);
        this.ㅤࣦࣵࣥ("PARAM1", ㅤࣱࣲ࣮.ㅤࣩࣸࣻ.INT, GTORecipeDataKeys.PARAM1);
        this.ㅤࣦࣵࣥ("PARAM2", ㅤࣱࣲ࣮.ㅤࣩࣸࣻ.INT, GTORecipeDataKeys.PARAM2);
        this.ㅤࣦࣵࣥ("PARAM3", ㅤࣱࣲ࣮.ㅤࣩࣸࣻ.INT, GTORecipeDataKeys.PARAM3);
        this.ㅤࣦࣵࣥ("DATA_TESTING_CAPACITY", ㅤࣱࣲ࣮.ㅤࣩࣸࣻ.INT, GTORecipeDataKeys.DATA_TESTING_CAPACITY);
        this.ㅤࣦࣵࣥ("RAY_INTENSITY", ㅤࣱࣲ࣮.ㅤࣩࣸࣻ.INT, GTORecipeDataKeys.RAY_INTENSITY);
        this.ㅤࣦࣵࣥ("RAY_WAVELENGTH", ㅤࣱࣲ࣮.ㅤࣩࣸࣻ.INT, GTORecipeDataKeys.RAY_WAVELENGTH);
        this.ㅤࣦࣵࣥ("RAY_POLARIZATION", ㅤࣱࣲ࣮.ㅤࣩࣸࣻ.DOUBLE, GTORecipeDataKeys.RAY_POLARIZATION);
        this.ㅤࣦࣵࣥ("HERMETIC_CASING_TIER", ㅤࣱࣲ࣮.ㅤࣩࣸࣻ.INT, GTORecipeDataKeys.HERMETIC_CASING_TIER);
        this.ㅤࣦࣵࣥ("STELLAR_CONTAINMENT_TIER", ㅤࣱࣲ࣮.ㅤࣩࣸࣻ.INT, GTORecipeDataKeys.STELLAR_CONTAINMENT_TIER);
        this.ㅤࣦࣵࣥ("POWER_MODULE_TIER", ㅤࣱࣲ࣮.ㅤࣩࣸࣻ.INT, GTORecipeDataKeys.POWER_MODULE_TIER);
        this.ㅤࣦࣵࣥ("COMPONENT_ASSEMBLY_CASING_TIER", ㅤࣱࣲ࣮.ㅤࣩࣸࣻ.INT, GTORecipeDataKeys.COMPONENT_ASSEMBLY_CASING_TIER);
        this.ㅤࣦࣵࣥ("GLASS_TIER", ㅤࣱࣲ࣮.ㅤࣩࣸࣻ.INT, GTORecipeDataKeys.GLASS_TIER);
        this.ㅤࣦࣵࣥ("MACHINE_CASING_TIER", ㅤࣱࣲ࣮.ㅤࣩࣸࣻ.INT, GTORecipeDataKeys.MACHINE_CASING_TIER);
        this.ㅤࣦࣵࣥ("GRAVITON_FLOW_TIER", ㅤࣱࣲ࣮.ㅤࣩࣸࣻ.INT, GTORecipeDataKeys.GRAVITON_FLOW_TIER);
        this.ㅤࣦࣵࣥ("INTEGRAL_FRAMEWORK_TIER", ㅤࣱࣲ࣮.ㅤࣩࣸࣻ.INT, GTORecipeDataKeys.INTEGRAL_FRAMEWORK_TIER);
        this.ㅤࣦࣵࣥ("COMPUTER_CASING_TIER", ㅤࣱࣲ࣮.ㅤࣩࣸࣻ.INT, GTORecipeDataKeys.COMPUTER_CASING_TIER);
        this.ㅤࣦࣵࣥ("COMPUTER_HEAT_TIER", ㅤࣱࣲ࣮.ㅤࣩࣸࣻ.INT, GTORecipeDataKeys.COMPUTER_HEAT_TIER);
        this.ㅤࣦࣵࣥ("ENERGY_CONTROL_MODULE_TIER", ㅤࣱࣲ࣮.ㅤࣩࣸࣻ.INT, GTORecipeDataKeys.ENERGY_CONTROL_MODULE_TIER);
        this.ㅤࣦࣵࣥ("MACHINING_CONTROL_MODULE_TIER", ㅤࣱࣲ࣮.ㅤࣩࣸࣻ.INT, GTORecipeDataKeys.MACHINING_CONTROL_MODULE_TIER);
    }

    private void ㅤ࣯ࣴ࣪() {
        this.ㅤࣥࣼࣷ
            .add(
                new ㅤࣱࣲ࣮.ㅤ࣯ࣩࣥ("\u9ad8\u7089\u6e29\u5ea6 (K)", var0 -> ".blastFurnaceTemp(" + var0[0].ㅤ࣮࣭ࣺ() + ")", ㅤࣦࣵࣥ("\u6e29\u5ea6", 0L, 2147483647L))
                    .ㅤࣦࣵࣥ(GTRecipeDataKeys.EBF_TEMP)
            );
        this.ㅤࣥࣼࣷ.add(new ㅤࣱࣲ࣮.ㅤ࣯ࣩࣥ("\u70ed\u91cf HU", var0 -> ".HU(" + var0[0].ㅤ࣮࣭ࣺ() + ")", new ㅤࣱࣲ࣮.ㅤ࣮ࣤ࣪("HU", ㅤࣱࣲ࣮.ㅤࣩࣸࣻ.LONG)).ㅤࣦࣵࣥ(ㅤ࣭ࣧࣥ.ㅤࣦࣵࣥ));
        this.ㅤࣥࣼࣷ.add(new ㅤࣱࣲ࣮.ㅤ࣯ࣩࣥ("\u70ed\u91cf HU/t", var0 -> ".HUt(" + var0[0].ㅤ࣮࣭ࣺ() + ")", new ㅤࣱࣲ࣮.ㅤ࣮ࣤ࣪("HU/t", ㅤࣱࣲ࣮.ㅤࣩࣸࣻ.LONG)).ㅤࣦࣵࣥ(ㅤࣰ࣬ࣵ.ㅤࣦࣨࣻ));
        this.ㅤࣥࣼࣷ
            .add(
                new ㅤࣱࣲ࣮.ㅤ࣯ࣩࣥ("\u603b\u9b54\u529b MANA", var0 -> ".MANA(" + var0[0].ㅤ࣮࣭ࣺ() + ")", new ㅤࣱࣲ࣮.ㅤ࣮ࣤ࣪("MANA", ㅤࣱࣲ࣮.ㅤࣩࣸࣻ.LONG))
                    .ㅤࣦࣵࣥ(MANARecipeExtension.INSTANCE)
            );
        this.ㅤࣥࣼࣷ
            .add(
                new ㅤࣱࣲ࣮.ㅤ࣯ࣩࣥ(
                        "\u8ba1\u7b97\u5de5\u4f5c\u5355\u4f4d CWU/t",
                        var0 -> ".CWUt(" + var0[0].ㅤ࣮࣭ࣺ() + ")",
                        new ㅤࣱࣲ࣮.ㅤ࣮ࣤ࣪("CWU/t", ㅤࣱࣲ࣮.ㅤࣩࣸࣻ.LONG, 1L, 9223372036854775807L)
                    )
                    .ㅤࣦࣵࣥ(GTRecipeDataKeys.CWUT)
            );
        this.ㅤࣥࣼࣷ
            .add(
                new ㅤࣱࣲ࣮.ㅤ࣯ࣩࣥ(
                        "\u65f6\u957f\u4f5c\u4e3a\u603b CWU",
                        var0 -> ".durationIsTotalCWU(" + var0[0].ㅤ࣮࣭ࣺ() + ")",
                        new ㅤࣱࣲ࣮.ㅤ࣮ࣤ࣪("\u542f\u7528", ㅤࣱࣲ࣮.ㅤࣩࣸࣻ.BOOLEAN)
                    )
                    .ㅤࣦࣵࣥ(GTRecipeDataKeys.DURATION_IS_TOTAL_CWU)
            );
    }

    private void ㅤࣱࣳࣥ() {
        this.ㅤࣹࣳࣷ
            .add(
                new ㅤࣱࣲ࣮.ㅤ࣯ࣩࣥ(
                    "\u6d01\u51c0\u5ba4",
                    var0 -> ".addCondition(new CleanroomCondition(" + var0[1].ㅤ࣮࣭ࣺ() + ", " + var0[0].ㅤ࣮࣭ࣺ() + "))",
                    ㅤࣦࣵࣥ("\u7b49\u7ea7", 0L, 2147483647L),
                    ㅤ࣮࣭ࣺ("\u53cd\u8f6c")
                )
            );
        this.ㅤࣹࣳࣷ
            .add(
                new ㅤࣱࣲ࣮.ㅤ࣯ࣩࣥ(
                    "\u964d\u96e8",
                    var0 -> ".rain(" + var0[0].ㅤ࣮࣭ࣺ() + ", " + var0[1].ㅤ࣮࣭ࣺ() + ")",
                    new ㅤࣱࣲ࣮.ㅤ࣮ࣤ࣪("\u5f3a\u5ea6 (0\u20131)", ㅤࣱࣲ࣮.ㅤࣩࣸࣻ.FLOAT, 0L, 1L),
                    ㅤ࣮࣭ࣺ("\u53cd\u8f6c")
                )
            );
        this.ㅤࣹࣳࣷ
            .add(
                new ㅤࣱࣲ࣮.ㅤ࣯ࣩࣥ(
                    "\u96f7\u66b4",
                    var0 -> ".thunder(" + var0[0].ㅤ࣮࣭ࣺ() + ", " + var0[1].ㅤ࣮࣭ࣺ() + ")",
                    new ㅤࣱࣲ࣮.ㅤ࣮ࣤ࣪("\u5f3a\u5ea6 (0\u20131)", ㅤࣱࣲ࣮.ㅤࣩࣸࣻ.FLOAT, 0L, 1L),
                    ㅤ࣮࣭ࣺ("\u53cd\u8f6c")
                )
            );
        this.ㅤࣹࣳࣷ
            .add(
                new ㅤࣱࣲ࣮.ㅤ࣯ࣩࣥ(
                    "Y \u5750\u6807",
                    var0 -> ".posY(" + var0[0].ㅤ࣮࣭ࣺ() + ", " + var0[1].ㅤ࣮࣭ࣺ() + ", " + var0[2].ㅤ࣮࣭ࣺ() + ")",
                    ㅤࣦࣵࣥ("\u6700\u5c0f Y", -2147483648L, 2147483647L),
                    ㅤࣦࣵࣥ("\u6700\u5927 Y", -2147483648L, 2147483647L),
                    ㅤ࣮࣭ࣺ("\u53cd\u8f6c")
                )
            );
        this.ㅤࣹࣳࣷ.add(new ㅤࣱࣲ࣮.ㅤ࣯ࣩࣥ("\u663c\u591c", var0 -> ".daytime(" + var0[0].ㅤ࣮࣭ࣺ() + ")", ㅤ࣮࣭ࣺ("\u591c\u665a")));
        this.ㅤࣹࣳࣷ.add(new ㅤࣱࣲ࣮.ㅤ࣯ࣩࣥ("\u6392\u6c14\u7545\u901a", var0 -> ".addCondition(VentCondition.INSTANCE)"));
        this.ㅤࣹࣳࣷ
            .add(
                new ㅤࣱࣲ࣮.ㅤ࣯ࣩࣥ(
                    "FTB \u4efb\u52a1",
                    var0 -> ".addCondition(new FTBQuestCondition(" + var0[1].ㅤ࣮࣭ࣺ() + ", " + var0[0].ㅤ࣮࣭ࣺ() + "))",
                    new ㅤࣱࣲ࣮.ㅤ࣮ࣤ࣪("\u4efb\u52a1 ID (\u5341\u8fdb\u5236)", ㅤࣱࣲ࣮.ㅤࣩࣸࣻ.LONG),
                    ㅤ࣮࣭ࣺ("\u53cd\u8f6c")
                )
            );
        this.ㅤࣹࣳࣷ.add(new ㅤࣱࣲ࣮.ㅤ࣯ࣩࣥ("\u771f\u7a7a", var0 -> ".vacuum(" + var0[0].ㅤ࣮࣭ࣺ() + ")", ㅤࣦࣵࣥ("\u7b49\u7ea7", 0L, 2147483647L)));
        this.ㅤࣹࣳࣷ.add(new ㅤࣱࣲ࣮.ㅤ࣯ࣩࣥ("\u91cd\u529b", var0 -> ".gravity(" + var0[0].ㅤ࣮࣭ࣺ() + ")", ㅤ࣮࣭ࣺ("\u96f6\u91cd\u529b")));
        this.ㅤࣹࣳࣷ
            .add(new ㅤࣱࣲ࣮.ㅤ࣯ࣩࣥ("\u70ed\u91cf\u6e29\u5ea6", var0 -> ".heat(" + var0[0].ㅤ࣮࣭ࣺ() + ")", ㅤࣦࣵࣥ("\u6700\u4f4e\u6e29\u5ea6 (K)", 0L, 2147483647L)));
        this.ㅤࣹࣳࣷ
            .add(
                new ㅤࣱࣲ࣮.ㅤ࣯ࣩࣥ(
                    "\u70ed\u91cf\u6e29\u5ea6\u4e0a\u9650",
                    var0 -> ".addCondition(HeatCondition.maximumTemperature(" + var0[0].ㅤ࣮࣭ࣺ() + "))",
                    ㅤࣦࣵࣥ("\u6700\u9ad8\u6e29\u5ea6 (K\uff0c\u4e0d\u542b\u8be5\u6e29\u5ea6)", 0L, 2147483647L)
                )
            );
        this.ㅤࣹࣳࣷ
            .add(
                new ㅤࣱࣲ࣮.ㅤ࣯ࣩࣥ(
                    "\u673a\u5668\u6e29\u5ea6\u4e0a\u9650",
                    var0 -> ".addCondition(HeatCondition.maximumMachineTemperature(" + var0[0].ㅤ࣮࣭ࣺ() + "))",
                    ㅤࣦࣵࣥ("\u6e29\u5ea6\u4e0a\u9650 (K)", 0L, 2147483647L)
                )
            );
        this.ㅤࣹࣳࣷ
            .add(new ㅤࣱࣲ࣮.ㅤ࣯ࣩࣥ("\u8fd0\u884c\u6b21\u6570\u9650\u5236", var0 -> ".runLimit(" + var0[0].ㅤ࣮࣭ࣺ() + ")", ㅤࣦࣵࣥ("\u6b21\u6570", 0L, 2147483647L)));
        this.ㅤࣹࣳࣷ
            .add(
                new ㅤࣱࣲ࣮.ㅤ࣯ࣩࣥ(
                    "\u675f\u6d41",
                    var0 -> ".addCondition(new BeamCondition("
                        + var0[0].ㅤ࣮࣭ࣺ()
                        + ", "
                        + var0[1].ㅤ࣮࣭ࣺ()
                        + ", "
                        + var0[2].ㅤ࣮࣭ࣺ()
                        + (var0[3].ㅤࣥࣼࣷ ? ", " + var0[4].ㅤ࣮࣭ࣺ() : "")
                        + "))",
                    new ㅤࣱࣲ࣮.ㅤ࣮ࣤ࣪("\u6700\u4f4e\u5f3a\u5ea6", ㅤࣱࣲ࣮.ㅤࣩࣸࣻ.LONG, 0L, 9223372036854775807L),
                    ㅤࣦࣵࣥ("\u6700\u5c0f\u6ce2\u957f", 0L, 2147483647L),
                    ㅤࣦࣵࣥ("\u6700\u5927\u6ce2\u957f", 0L, 2147483647L),
                    ㅤ࣮࣭ࣺ("\u9650\u5236\u504f\u632f"),
                    new ㅤࣱࣲ࣮.ㅤ࣮ࣤ࣪("\u504f\u632f\u89d2 (\u00b0)", ㅤࣱࣲ࣮.ㅤࣩࣸࣻ.DOUBLE)
                )
            );
        ㅤࣱࣲ࣮.ㅤ࣯ࣩࣥ var1 = new ㅤࣱࣲ࣮.ㅤ࣯ࣩࣥ(
            "\u7814\u7a76\u8282\u70b9",
            var0 -> "",
            new ㅤࣱࣲ࣮.ㅤ࣮ࣤ࣪("\u7814\u7a76\u6811 ID", ㅤࣱࣲ࣮.ㅤࣩࣸࣻ.TEXT),
            new ㅤࣱࣲ࣮.ㅤ࣮ࣤ࣪("\u8282\u70b9 ID", ㅤࣱࣲ࣮.ㅤࣩࣸࣻ.TEXT),
            ㅤ࣮࣭ࣺ("\u8981\u6c42\u8282\u70b9\u672c\u8eab\u89e3\u9501")
        );
        this.ㅤࣹࣳࣷ.add(var1);
    }

    private static ㅤࣱࣲ࣮.ㅤ࣮ࣤ࣪ ㅤࣦࣵࣥ(String var0, long var1, long var3) {
        return new ㅤࣱࣲ࣮.ㅤ࣮ࣤ࣪(var0, ㅤࣱࣲ࣮.ㅤࣩࣸࣻ.INT, var1, var3);
    }

    private static ㅤࣱࣲ࣮.ㅤ࣮ࣤ࣪ ㅤ࣮࣭ࣺ(String var0) {
        return new ㅤࣱࣲ࣮.ㅤ࣮ࣤ࣪(var0, ㅤࣱࣲ࣮.ㅤࣩࣸࣻ.BOOLEAN);
    }

    static UIElement ㅤࣦࣵࣥ(String var0, Widget var1) {
        TextLine var2;
        (var2 = TextLine.constant(0, Component.literal(var0)).bindClientColor(UITheme::panelText)).layout(var0x -> var0x.flex(1.0F));
        return UIElement.centeredRow(14).addChildren(new Widget[]{var2, var1});
    }

    static UIElement ㅤࣺ࣬ࣾ(String var0, Widget var1) {
        return UIElement.column(-1)
            .layout(var0x -> var0x.gapAll(2.0F))
            .addChildren(new Widget[]{TextLine.constant(-1, Component.literal(var0)).bindClientColor(UITheme::panelText), var1});
    }

    static String ㅤࣺ࣬ࣾ(String var0) {
        return "\"" + var0.replace("\\", "\\\\").replace("\"", "\\\"").replace("\n", "\\n").replace("\r", "\\r").replace("\t", "\\t") + "\"";
    }

    static final class ㅤ࣮ࣤ࣪ {
        final String ㅤࣦࣵࣥ;
        final ㅤࣱࣲ࣮.ㅤࣩࣸࣻ ㅤࣺ࣬ࣾ;
        final long ㅤ࣮࣭ࣺ;
        final long ㅤࣦࣨࣻ;
        long ㅤ࣯ࣴ࣪;
        double ㅤࣱࣳࣥ;
        boolean ㅤࣥࣼࣷ;
        String ㅤࣹࣳࣷ = "";

        ㅤ࣮ࣤ࣪(String var1, ㅤࣱࣲ࣮.ㅤࣩࣸࣻ var2) {
            this(var1, var2, var2 == ㅤࣱࣲ࣮.ㅤࣩࣸࣻ.INT ? -2147483648L : -9223372036854775808L, var2 == ㅤࣱࣲ࣮.ㅤࣩࣸࣻ.INT ? 2147483647L : 9223372036854775807L);
        }

        ㅤ࣮ࣤ࣪(String var1, ㅤࣱࣲ࣮.ㅤࣩࣸࣻ var2, long var3, long var5) {
            this.ㅤࣦࣵࣥ = var1;
            this.ㅤࣺ࣬ࣾ = var2;
            this.ㅤ࣮࣭ࣺ = var3;
            this.ㅤࣦࣨࣻ = var5;
            this.ㅤ࣯ࣴ࣪ = Math.max(0L, var3);
        }

        void ㅤࣦࣵࣥ(Object var1) {
            switch (this.ㅤࣺ࣬ࣾ) {
                case BOOLEAN:
                    this.ㅤࣥࣼࣷ = (Boolean)var1;
                    return;
                case INT:
                case LONG:
                    this.ㅤ࣯ࣴ࣪ = ((Number)var1).longValue();
                    return;
                case FLOAT:
                case DOUBLE:
                    this.ㅤࣱࣳࣥ = ((Number)var1).doubleValue();
                    return;
                case TEXT:
                    this.ㅤࣹࣳࣷ = (String)var1;
            }
        }

        void ㅤࣦࣵࣥ() {
            this.ㅤ࣯ࣴ࣪ = Math.max(0L, this.ㅤ࣮࣭ࣺ);
            this.ㅤࣱࣳࣥ = 0.0;
            this.ㅤࣥࣼࣷ = false;
            this.ㅤࣹࣳࣷ = "";
        }

        UIElement ㅤࣺ࣬ࣾ() {
            switch (this.ㅤࣺ࣬ࣾ) {
                case BOOLEAN:
                    return ㅤࣱࣲ࣮.ㅤࣦࣵࣥ(this.ㅤࣦࣵࣥ, Switch.of(() -> this.ㅤࣥࣼࣷ, var1 -> this.ㅤࣥࣼࣷ = var1));
                case INT:
                case LONG:
                    return ㅤࣱࣲ࣮.ㅤࣺ࣬ࣾ(this.ㅤࣦࣵࣥ, NumberField.ofLong(-1, () -> this.ㅤ࣯ࣴ࣪, var1 -> this.ㅤ࣯ࣴ࣪ = var1, this.ㅤ࣮࣭ࣺ, this.ㅤࣦࣨࣻ));
                case FLOAT:
                case DOUBLE:
                    return ㅤࣱࣲ࣮.ㅤࣺ࣬ࣾ(
                        this.ㅤࣦࣵࣥ,
                        TextField.of(-1, () -> this.ㅤࣺ࣬ࣾ == ㅤࣱࣲ࣮.ㅤࣩࣸࣻ.FLOAT ? Float.toString((float)this.ㅤࣱࣳࣥ) : Double.toString(this.ㅤࣱࣳࣥ), this::ㅤࣦࣵࣥ)
                            .commitOnSubmit(NumberExpressions::acceptsDraft)
                    );
                case TEXT:
                    return ㅤࣱࣲ࣮.ㅤࣺ࣬ࣾ(this.ㅤࣦࣵࣥ, TextField.of(-1, () -> this.ㅤࣹࣳࣷ, var1 -> this.ㅤࣹࣳࣷ = var1.trim()));
                default:
                    throw new MatchException(null, null);
            }
        }

        private void ㅤࣦࣵࣥ(String var1) {
            BigDecimal var4;
            if ((var4 = NumberExpressions.evaluate(var1)) != null) {
                double var2;
                if (Double.isFinite(var2 = this.ㅤࣺ࣬ࣾ == ㅤࣱࣲ࣮.ㅤࣩࣸࣻ.FLOAT ? var4.floatValue() : var4.doubleValue())
                    && (this.ㅤ࣮࣭ࣺ == -9223372036854775808L || var2 >= this.ㅤ࣮࣭ࣺ)
                    && (this.ㅤࣦࣨࣻ == 9223372036854775807L || var2 <= this.ㅤࣦࣨࣻ)) {
                    this.ㅤࣱࣳࣥ = var2;
                }
            }
        }

        String ㅤ࣮࣭ࣺ() {
            switch (this.ㅤࣺ࣬ࣾ) {
                case BOOLEAN:
                    return Boolean.toString(this.ㅤࣥࣼࣷ);
                case INT:
                    return Long.toString(this.ㅤ࣯ࣴ࣪);
                case LONG:
                    return this.ㅤ࣯ࣴ࣪ + "L";
                case FLOAT:
                    return Float.toString((float)this.ㅤࣱࣳࣥ) + "F";
                case DOUBLE:
                    return this.ㅤࣱࣳࣥ + "D";
                case TEXT:
                    return ㅤࣱࣲ࣮.ㅤࣺ࣬ࣾ(this.ㅤࣹࣳࣷ);
                default:
                    throw new MatchException(null, null);
            }
        }
    }

    static final class ㅤࣩࣶࣤ {
        final KeyInventory<?> ㅤࣦࣵࣥ;
        final int ㅤࣺ࣬ࣾ;
        final boolean ㅤ࣮࣭ࣺ;
        final boolean ㅤࣦࣨࣻ;
        int ㅤ࣯ࣴ࣪ = 10000;
        int ㅤࣱࣳࣥ;
        boolean ㅤࣥࣼࣷ;
        KeyIngredient ㅤࣹࣳࣷ;
        Ingredient ㅤࣲ࣯ࣣ;
        AEKey ㅤࣲࣦࣻ;

        ㅤࣩࣶࣤ(KeyInventory<?> var1, int var2, boolean var3, boolean var4) {
            this.ㅤࣦࣵࣥ = var1;
            this.ㅤࣺ࣬ࣾ = var2;
            this.ㅤ࣮࣭ࣺ = var3;
            this.ㅤࣦࣨࣻ = var4;
        }

        long ㅤࣦࣵࣥ() {
            return Math.max(1L, this.ㅤࣦࣵࣥ.amountAt(this.ㅤࣺ࣬ࣾ));
        }

        void ㅤࣦࣵࣥ(long var1) {
            AEKey var3;
            if ((var3 = this.ㅤࣦࣵࣥ.keyAt(this.ㅤࣺ࣬ࣾ)) != null) {
                this.ㅤࣦࣵࣥ.set(this.ㅤࣺ࣬ࣾ, var3, var1);
            }
        }

        void ㅤࣺ࣬ࣾ() {
            this.ㅤࣦࣵࣥ.set(this.ㅤࣺ࣬ࣾ, null, 0L);
            this.ㅤ࣯ࣴ࣪ = 10000;
            this.ㅤࣱࣳࣥ = 0;
            this.ㅤࣥࣼࣷ = false;
            this.ㅤࣹࣳࣷ = null;
            this.ㅤࣲ࣯ࣣ = null;
            this.ㅤࣲࣦࣻ = null;
        }

        void ㅤ࣮࣭ࣺ() {
            this.ㅤࣹࣳࣷ = null;
            this.ㅤࣲ࣯ࣣ = null;
            this.ㅤࣲࣦࣻ = null;
        }

        void ㅤࣦࣵࣥ(StringBuilder var1, KeyIngredient var2) {
            var2 = this.ㅤࣦࣵࣥ(var2);
            ㅤ࣯ࣣࣤ.ㅤࣦࣵࣥ(var1, var2, this.ㅤࣦࣵࣥ(), this.ㅤ࣮࣭ࣺ, this.ㅤࣥࣼࣷ && !this.ㅤ࣮࣭ࣺ ? 0 : this.ㅤ࣯ࣴ࣪, this.ㅤࣦࣨࣻ());
        }

        int ㅤࣦࣨࣻ() {
            if (this.ㅤࣥࣼࣷ && !this.ㅤ࣮࣭ࣺ) {
                return 0;
            }

            Chance var1 = Chance.of(this.ㅤ࣯ࣴ࣪);
            boolean var2;
            return ((var2 = this.ㅤ࣮࣭ࣺ == this.ㅤࣱࣳࣥ >= 0) ? var1.risePerOverclock(Math.abs(this.ㅤࣱࣳࣥ)) : var1.dropPerOverclock(Math.abs(this.ㅤࣱࣳࣥ)))
                .perOverclock();
        }

        void ㅤࣦࣵࣥ(int var1) {
            this.ㅤࣱࣳࣥ = this.ㅤ࣮࣭ࣺ ? var1 : -var1;
        }

        KeyIngredient ㅤࣦࣵࣥ(KeyIngredient var1) {
            return this.ㅤࣹࣳࣷ != null && this.ㅤࣦࣵࣥ.keyAt(this.ㅤࣺ࣬ࣾ) == this.ㅤࣲࣦࣻ ? this.ㅤࣹࣳࣷ : var1;
        }
    }

    static final class ㅤ࣯ࣩࣥ {
        final String ㅤࣦࣵࣥ;
        final ㅤࣱࣲ࣮.ㅤ࣮ࣤ࣪[] ㅤࣺ࣬ࣾ;
        final Function<ㅤࣱࣲ࣮.ㅤ࣮ࣤ࣪[], String> ㅤ࣮࣭ࣺ;
        boolean ㅤࣦࣨࣻ;
        DataComponentKey<?> ㅤ࣯ࣴ࣪;

        ㅤ࣯ࣩࣥ(String var1, Function<ㅤࣱࣲ࣮.ㅤ࣮ࣤ࣪[], String> var2, ㅤࣱࣲ࣮.ㅤ࣮ࣤ࣪... var3) {
            this.ㅤࣦࣵࣥ = var1;
            this.ㅤ࣮࣭ࣺ = var2;
            this.ㅤࣺ࣬ࣾ = var3;
        }

        ㅤࣱࣲ࣮.ㅤ࣯ࣩࣥ ㅤࣦࣵࣥ(DataComponentKey<?> var1) {
            this.ㅤ࣯ࣴ࣪ = var1;
            return this;
        }

        void ㅤࣦࣵࣥ(GTRecipeDefinition var1) {
            Object var2 = var1.data.getData(this.ㅤ࣯ࣴ࣪);
            this.ㅤࣦࣨࣻ = var2 != null;
            this.ㅤࣺ࣬ࣾ[0].ㅤࣦࣵࣥ();
            if (this.ㅤࣦࣨࣻ) {
                this.ㅤࣺ࣬ࣾ[0].ㅤࣦࣵࣥ(var2);
            }
        }

        ㅤࣱࣲ࣮.ㅤ࣯ࣩࣥ ㅤࣦࣵࣥ() {
            ㅤࣱࣲ࣮.ㅤ࣮ࣤ࣪[] var1 = new ㅤࣱࣲ࣮.ㅤ࣮ࣤ࣪[this.ㅤࣺ࣬ࣾ.length];

            for (int var2 = 0; var2 < this.ㅤࣺ࣬ࣾ.length; var2++) {
                ㅤࣱࣲ࣮.ㅤ࣮ࣤ࣪ var3 = this.ㅤࣺ࣬ࣾ[var2];
                var1[var2] = new ㅤࣱࣲ࣮.ㅤ࣮ࣤ࣪(var3.ㅤࣦࣵࣥ, var3.ㅤࣺ࣬ࣾ, var3.ㅤ࣮࣭ࣺ, var3.ㅤࣦࣨࣻ);
            }

            return new ㅤࣱࣲ࣮.ㅤ࣯ࣩࣥ(this.ㅤࣦࣵࣥ, this.ㅤ࣮࣭ࣺ, var1);
        }

        UIElement ㅤࣺ࣬ࣾ() {
            return this.ㅤࣦࣵࣥ((Runnable)null);
        }

        UIElement ㅤࣦࣵࣥ(@Nullable Runnable var1) {
            UIElement var2 = UIElement.section().addChild(ㅤࣱࣲ࣮.ㅤࣦࣵࣥ(this.ㅤࣦࣵࣥ, Switch.of(() -> this.ㅤࣦࣨࣻ, var1x -> this.ㅤࣦࣨࣻ = var1x)));
            UIElement var3;
            (var3 = UIElement.column(-1).layout(var0 -> var0.gapAll(2.0F))).disabled(() -> !this.ㅤࣦࣨࣻ, null);
            if (var1 == null) {
                ㅤࣱࣲ࣮.ㅤ࣮ࣤ࣪[] var7 = this.ㅤࣺ࣬ࣾ;
                int var4 = this.ㅤࣺ࣬ࣾ.length;

                for (int var5 = 0; var5 < var4; var5++) {
                    ㅤࣱࣲ࣮.ㅤ࣮ࣤ࣪ var6 = var7[var5];
                    var3.addChild(var6.ㅤࣺ࣬ࣾ());
                }
            } else {
                var3.addChildren(
                    new Widget[]{
                        UIElement.centeredRow(18)
                            .addChildren(
                                new Widget[]{new ㅤࣣࣼ࣬(this::ㅤ࣮࣭ࣺ, this::ㅤࣦࣵࣥ), Button.text(48, Component.literal("\u9009\u62e9")).setOnServerClick(var1)}
                            ),
                        this.ㅤࣺ࣬ࣾ[2].ㅤࣺ࣬ࣾ()
                    }
                );
            }

            if (this.ㅤࣺ࣬ࣾ.length > 0) {
                var2.addChild(var3);
            }

            return var2;
        }

        @Nullable
        TechNode ㅤ࣮࣭ࣺ() {
            TechTreeManager var1;
            return (var1 = TechTreeManager.getManager(this.ㅤࣺ࣬ࣾ[0].ㅤࣹࣳࣷ)) == null ? null : var1.getNode(this.ㅤࣺ࣬ࣾ[1].ㅤࣹࣳࣷ);
        }

        void ㅤࣦࣵࣥ(@Nullable TechNode var1) {
            this.ㅤࣺ࣬ࣾ[0].ㅤࣹࣳࣷ = var1 == null ? "" : var1.getManager().getId();
            this.ㅤࣺ࣬ࣾ[1].ㅤࣹࣳࣷ = var1 == null ? "" : var1.name;
        }

        void ㅤࣦࣵࣥ(StringBuilder var1) {
            if (this.ㅤࣦࣨࣻ) {
                var1.append(this.ㅤ࣮࣭ࣺ.apply(this.ㅤࣺ࣬ࣾ)).append('\n');
            }
        }

        void ㅤࣦࣵࣥ(RecipeBuilder var1) {
            ㅤࣱࣲ࣮.ㅤ࣮ࣤ࣪ var2;

            Serializable var3 = switch ((var2 = this.ㅤࣺ࣬ࣾ[0]).ㅤࣺ࣬ࣾ) {
                case BOOLEAN -> var2.ㅤࣥࣼࣷ;
                case INT -> (int)var2.ㅤ࣯ࣴ࣪;
                case LONG -> var2.ㅤ࣯ࣴ࣪;
                case FLOAT -> (float)var2.ㅤࣱࣳࣥ;
                case DOUBLE -> var2.ㅤࣱࣳࣥ;
                case TEXT -> var2.ㅤࣹࣳࣷ;
            };
            var1.ㅤࣦࣵࣥ((DataComponentKey<Serializable>)this.ㅤ࣯ࣴ࣪, var3);
        }
    }

    enum ㅤࣩࣸࣻ {
        BOOLEAN,
        INT,
        LONG,
        FLOAT,
        DOUBLE,
        TEXT;
    }
}
