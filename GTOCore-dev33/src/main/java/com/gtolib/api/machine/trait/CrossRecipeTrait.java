package com.gtolib.api.machine.trait;

import com.gregtechceu.gtceu.api.gui.fancy.ConfiguratorPanel;
import com.gregtechceu.gtceu.api.gui.fancy.IFancyConfigurator;
import com.gregtechceu.gtceu.api.machine.feature.IOverclockMachine;
import com.gregtechceu.gtceu.api.machine.feature.multiblock.IMultiPart;
import com.gregtechceu.gtceu.api.recipe.GTRecipe;
import com.gregtechceu.gtceu.api.recipe.GTRecipeDefinition;
import com.gregtechceu.gtceu.api.recipe.content.ContentList.Builder;
import com.gregtechceu.gtceu.api.recipe.handler.RecipeHandlerUnit;
import com.gto.datasynclib.util.holder.ObjHolder;
import com.gtolib.ㅤࣰ࣭࣫;
import com.gtolib.ㅤ࣯ࣥࣷ;
import com.gtolib.ㅤࣲࣣࣼ;
import com.gtolib.api.gui.ParallelConfigurator;
import com.gtolib.api.machine.feature.multiblock.ICrossRecipeMachine;
import com.gtolib.api.machine.feature.multiblock.IParallelMachine;
import com.gtolib.api.machine.impl.part.WirelessEnergyHatchPartMachine;
import com.gtolib.api.recipe.RecipeBuilder;
import com.gtolib.utils.MathUtil;
import it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet;
import java.util.function.ToLongFunction;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class CrossRecipeTrait extends CustomParallelTrait {
    public final ReferenceOpenHashSet<GTRecipeDefinition> lastRecipes = new ReferenceOpenHashSet();
    public long ㅤࣺ࣬ࣾ;
    public long ㅤ࣮࣭ࣺ;
    public long ㅤࣦࣨࣻ;
    public int ㅤ࣯ࣴ࣪ = 1;
    public int ㅤࣱࣳࣥ = 1;
    public boolean ㅤࣥࣼࣷ = true;
    public boolean ㅤࣹࣳࣷ = true;
    public boolean duplicateCheck = true;
    public ㅤࣲࣣࣼ ㅤࣲࣦࣻ;
    public ㅤ࣯ࣥࣷ ㅤ࣭ࣤࣳ;
    public ㅤࣰ࣭࣫ ㅤࣰࣥࣳ;
    private final Builder ㅤ࣭ࣩࣶ = new Builder();
    private final Builder ㅤࣹࣦ࣪ = new Builder();
    private int ㅤࣲࣶࣥ = -1;
    private final boolean ㅤࣩࣴࣻ;
    private final boolean ㅤ࣮ࣽࣨ;
    private final ICrossRecipeMachine ㅤࣹ࣪ࣵ;

    public CrossRecipeTrait(ICrossRecipeMachine var1, boolean var2, boolean var3, @NotNull ToLongFunction<IParallelMachine> var4) {
        super(var1, var4);
        this.ㅤࣩࣴࣻ = var2;
        this.ㅤ࣮ࣽࣨ = var3;
        this.ㅤࣹ࣪ࣵ = var1;
    }

    @Override
    public void ㅤࣦࣵࣥ(@NotNull IMultiPart var1) {
        super.ㅤࣦࣵࣥ((IMultiPart)var1);
        switch (var1) {
            case ㅤࣰ࣭࣫ var6:
                this.ㅤࣰࣥࣳ = var6;
                return;
            case ㅤ࣯ࣥࣷ var5:
                this.ㅤ࣭ࣤࣳ = var5;
                return;
            case WirelessEnergyHatchPartMachine var4:
                this.ㅤࣲࣦࣻ = var4.ㅤࣺ࣬ࣾ();
            default:
        }
    }

    @Override
    public void onStructureInvalid() {
        super.onStructureInvalid();
        this.ㅤࣲࣦࣻ = null;
        this.ㅤࣰࣥࣳ = null;
        this.ㅤ࣭ࣤࣳ = null;
    }

    @Override
    public long getParallel() {
        return this.ㅤ࣮ࣽࣨ ? this.getMaxParallel() : super.getParallel();
    }

    public void attachConfigurators(@NotNull ConfiguratorPanel var1) {
        if (!this.ㅤ࣮ࣽࣨ) {
            var1.attachConfigurators(new IFancyConfigurator[]{new ParallelConfigurator(this.ㅤࣹ࣪ࣵ)});
        }
    }

    public int ㅤࣦࣨࣻ() {
        if (this.ㅤࣩࣴࣻ) {
            return 128;
        } else {
            return this.ㅤࣰࣥࣳ == null ? 1 : this.ㅤࣰࣥࣳ.ㅤࣺ࣬ࣾ();
        }
    }

    public double ㅤ࣯ࣴ࣪() {
        return this.ㅤ࣭ࣤࣳ == null ? 0.55 : this.ㅤ࣭ࣤࣳ.ㅤࣺ࣬ࣾ();
    }

    public GTRecipe ㅤࣥࣼࣷ() {
        this.ㅤࣲࣶࣥ = -1;
        this.ㅤࣹࣳࣷ = false;
        this.duplicateCheck = true;
        this.lastRecipes.clear();
        double var1 = 0.0;
        int var3 = this.ㅤࣹ࣪ࣵ.getThread();
        this.ㅤ࣮࣭ࣺ = this.ㅤࣹ࣪ࣵ.getParallel();
        this.ㅤࣺ࣬ࣾ = this.ㅤ࣮࣭ࣺ * var3;
        this.ㅤ࣭ࣩࣶ.clear();
        this.ㅤࣹࣦ࣪.clear();
        double var4 = 0.0;

        GTRecipe var6;
        while (this.ㅤࣺ࣬ࣾ > 0L && var3 > 0 && (var6 = this.ㅤࣦࣵࣥ((CrossRecipeTrait.ㅤࣩࣸࣻ)null)) != null) {
            var3--;
            this.ㅤࣺ࣬ࣾ = this.ㅤࣺ࣬ࣾ - this.ㅤࣦࣨࣻ;
            var1 += var6.parallels;
            var4 += (double)var6.duration * this.ㅤࣹ࣪ࣵ.getRecipeUnit(var6);
            var6.bake();
            this.ㅤ࣭ࣩࣶ.addAll(var6.itemOutputs);
            this.ㅤࣹࣦ࣪.addAll(var6.fluidOutputs);
        }

        var6 = null;
        if (!this.lastRecipes.isEmpty()) {
            RecipeBuilder var11 = this.ㅤࣹ࣪ࣵ.getRecipeBuilder();
            ICrossRecipeMachine var8 = this.ㅤࣹ࣪ࣵ;
            IOverclockMachine var7;
            int var13 = this.ㅤࣹ࣪ࣵ instanceof IOverclockMachine ? (var7 = (IOverclockMachine)var8).getOverclockLimit() : 20;
            long var14 = this.ㅤࣹ࣪ࣵ.getOverclockMaxUnit();
            double var9 = var4 / var14;
            this.ㅤࣹ࣪ࣵ.setRecipeUnit(var9 >= var13 ? var14 : (long)(var14 * var9 / var13 + 0.5), var11);
            var11.ㅤࣹࣳࣷ((int)Math.max(var9 + 0.5, var13));
            (var6 = var11.buildRawRecipe()).outputColor = this.ㅤࣲࣶࣥ;
            var6.parallels = MathUtil.saturatedCast(var1);
            var6.itemOutputs = this.ㅤ࣭ࣩࣶ.build();
            var6.fluidOutputs = this.ㅤࣹࣦ࣪.build();
        }

        this.ㅤ࣭ࣩࣶ.clear();
        this.ㅤࣹࣦ࣪.clear();
        return var6;
    }

    public GTRecipe ㅤࣦࣵࣥ(@Nullable CrossRecipeTrait.ㅤࣩࣸࣻ var1) {
        ObjHolder var2 = new ObjHolder();
        this.ㅤࣹ࣪ࣵ.findRecipe(this.ㅤࣹ࣪ࣵ.getRecipeType(), (var3, var4) -> {
            if (!this.ㅤࣦࣵࣥ(var3, var4)) {
                return false;
            }

            this.ㅤࣦࣨࣻ = 0L;
            GTRecipe var5;
            if ((var5 = this.ㅤࣹ࣪ࣵ.fullModifyRecipe(var3, var4)) != null && this.ㅤࣹ࣪ࣵ.matchRecipeInput(var3, var5) && (var1 == null || var1.ㅤࣦࣵࣥ(var5))) {
                if (var1 != null && !var1.ㅤࣦࣵࣥ()) {
                    return false;
                }

                if (!this.ㅤࣹ࣪ࣵ.handleRecipeInput(var3, var5)) {
                    if (var1 != null) {
                        var1.ㅤࣺ࣬ࣾ();
                    }

                    return false;
                } else {
                    this.ㅤࣹ࣪ࣵ.beforeWorking(var3, var5);
                    if (this.duplicateCheck) {
                        this.lastRecipes.add(var4);
                    }

                    if (var5.outputColor != -1) {
                        this.ㅤࣲࣶࣥ = var5.outputColor;
                    }

                    var2.value = var5;
                    return true;
                }
            } else {
                return false;
            }
        }, null);
        return (GTRecipe)var2.value;
    }

    private boolean ㅤࣦࣵࣥ(RecipeHandlerUnit var1, GTRecipeDefinition var2) {
        return (!this.duplicateCheck || !this.lastRecipes.contains(var2)) && var2.tier <= this.ㅤࣹ࣪ࣵ.getRecipeTier() && this.ㅤࣹ࣪ࣵ.checkConditions(var1, var2);
    }

    public interface ㅤࣩࣸࣻ {
        boolean ㅤࣦࣵࣥ(GTRecipe var1);

        boolean ㅤࣦࣵࣥ();

        void ㅤࣺ࣬ࣾ();
    }
}
