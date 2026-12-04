package com.gtolib.api.machine.feature.multiblock;

import appeng.api.stacks.AEFluidKey;
import appeng.api.stacks.AEKey;
import com.gregtechceu.gtceu.api.recipe.GTRecipe;
import com.gregtechceu.gtceu.api.recipe.content.ContentList;
import java.util.Set;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.material.Fluid;
import org.jetbrains.annotations.Nullable;

public interface IFluidRendererMachine {
    Set<BlockPos> getFluidBlockOffsets();

    @Nullable
    Fluid getCachedFluid();

    @Nullable
    static Fluid getFluid(GTRecipe var0) {
        if (var0 != null) {
            ContentList var1 = var0.fluidInputs;
            int var2 = 0;

            for (int var3 = var1.size(); var2 < var3; var2++) {
                AEKey var4;
                if ((var4 = var1.ingredient(var2).displayKey()) instanceof AEFluidKey) {
                    AEFluidKey var5;
                    return (var5 = (AEFluidKey)var4).getFluid();
                }
            }

            ContentList var8 = var0.fluidOutputs;
            int var9 = 0;

            for (int var6 = var8.size(); var9 < var6; var9++) {
                AEKey var7;
                if ((var7 = var8.ingredient(var9).displayKey()) instanceof AEFluidKey) {
                    AEFluidKey var10;
                    return (var10 = (AEFluidKey)var7).getFluid();
                }
            }
        }

        return null;
    }
}
