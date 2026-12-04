/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.gregtechceu.gtceu.api.recipe.GTRecipe
 *  com.gregtechceu.gtceu.api.recipe.GTRecipeDefinition
 *  com.gregtechceu.gtceu.api.recipe.extension.RecipeExtension
 *  com.gregtechceu.gtceu.api.recipe.handler.IRecipeHandlerHolder
 *  com.gregtechceu.gtceu.api.recipe.handler.RecipeHandlerUnit
 *  com.gregtechceu.gtceu.api.recipe.ui.RecipeInfoBuilder
 *  com.gregtechceu.gtceu.utils.FormattingUtil
 *  com.gto.datasynclib.DataSyncCodec
 *  com.gto.datasynclib.datastream.DataComponentKey
 *  com.gto.recipesearch.IntLongMap
 *  net.minecraft.network.chat.Component
 *  net.minecraft.world.level.block.entity.BlockEntity
 *  org.jetbrains.annotations.NotNull
 */
package com.gtolib;

import com.gregtechceu.gtceu.api.recipe.GTRecipe;
import com.gregtechceu.gtceu.api.recipe.GTRecipeDefinition;
import com.gregtechceu.gtceu.api.recipe.extension.RecipeExtension;
import com.gregtechceu.gtceu.api.recipe.handler.IRecipeHandlerHolder;
import com.gregtechceu.gtceu.api.recipe.handler.RecipeHandlerUnit;
import com.gregtechceu.gtceu.api.recipe.ui.RecipeInfoBuilder;
import com.gregtechceu.gtceu.utils.FormattingUtil;
import com.gto.datasynclib.DataSyncCodec;
import com.gto.datasynclib.datastream.DataComponentKey;
import com.gto.recipesearch.IntLongMap;
import com.gtolib.api.capability.IHeatContainer;
import com.gtolib.api.recipe.IdleReason;
import net.minecraft.network.chat.Component;
import net.minecraft.world.level.block.entity.BlockEntity;
import org.jetbrains.annotations.NotNull;

public final class \u3164\u08ed\u08e7\u08e5
extends RecipeExtension<Long> {
    public static final \u3164\u08ed\u08e7\u08e5 \u3164\u08f5\u08e5\u08e6 = new \u3164\u08ed\u08e7\u08e5();

    private \u3164\u08ed\u08e7\u08e5() {
        super("hu", DataSyncCodec.LONG_CODEC, false);
    }

    public static boolean \u3164\u08f5\u08e5\u08e6(IHeatContainer iHeatContainer, long l, boolean bl) {
        if (l < 0L) {
            if (!bl) {
                iHeatContainer.addHeatUnrestricted(-l, false);
            }
            return true;
        }
        return iHeatContainer.removeHeatUnrestricted(l, bl) == l;
    }

    public boolean handleInput(@NotNull IRecipeHandlerHolder iRecipeHandlerHolder, @NotNull RecipeHandlerUnit object, @NotNull GTRecipe gTRecipe, boolean bl) {
        long l = \u3164\u08ed\u08e7\u08e5.\u3164\u08f5\u08e5\u08e6(gTRecipe);
        if (l <= 0L) {
            return true;
        }
        object = IHeatContainer.getCapability((BlockEntity)iRecipeHandlerHolder.self().holder);
        boolean bl2 = object != null ? \u3164\u08ed\u08e7\u08e5.\u3164\u08f5\u08e5\u08e6((IHeatContainer)object, l, bl) : false;
        if (bl2) {
            return true;
        }
        iRecipeHandlerHolder.setIdleReason(IdleReason.INSUFFICIENT_TEMPERATURE::\u3164\u08ec\u08fe\u08fa);
        return false;
    }

    public boolean handleOutput(@NotNull IRecipeHandlerHolder iRecipeHandlerHolder, @NotNull GTRecipe object, boolean bl) {
        boolean bl2;
        long l = \u3164\u08ed\u08e7\u08e5.\u3164\u08f5\u08e5\u08e6(object);
        if (l >= 0L) {
            return true;
        }
        object = IHeatContainer.getCapability((BlockEntity)iRecipeHandlerHolder.self().holder);
        if (object != null ? \u3164\u08ed\u08e7\u08e5.\u3164\u08f5\u08e5\u08e6((IHeatContainer)object, l, bl) : (bl2 = !bl)) {
            return true;
        }
        iRecipeHandlerHolder.setIdleReason(IdleReason.\u3164\u08ed\u08e9\u08f6::\u3164\u08ec\u08fe\u08fa);
        return false;
    }

    public void extractInput(GTRecipeDefinition gTRecipeDefinition, IntLongMap intLongMap) {
    }

    public long getParallel(IRecipeHandlerHolder iRecipeHandlerHolder, RecipeHandlerUnit object, GTRecipe gTRecipe, long l) {
        long l2 = \u3164\u08ed\u08e7\u08e5.\u3164\u08f5\u08e5\u08e6(gTRecipe);
        if (l2 <= 0L) {
            return l;
        }
        object = IHeatContainer.getCapability((BlockEntity)iRecipeHandlerHolder.self().holder);
        l = object != null ? Math.min(l, object.getCurrentHeat() / l2) : 0L;
        if (l > 0L) {
            return l;
        }
        iRecipeHandlerHolder.setIdleReason(IdleReason.INSUFFICIENT_TEMPERATURE::\u3164\u08ec\u08fe\u08fa);
        return 0L;
    }

    public void setParallel(GTRecipe gTRecipe, long l) {
        long l2 = \u3164\u08ed\u08e7\u08e5.\u3164\u08f5\u08e5\u08e6(gTRecipe);
        if (l2 == 0L) {
            return;
        }
        \u3164\u08ed\u08e7\u08e5.\u3164\u08f5\u08e5\u08e6(gTRecipe, l2 * l);
    }

    public void appendInfo(GTRecipeDefinition gTRecipeDefinition, RecipeInfoBuilder recipeInfoBuilder) {
        long l = \u3164\u08ed\u08e7\u08e5.\u3164\u08f5\u08e5\u08e6(gTRecipeDefinition);
        recipeInfoBuilder.line((Component)Component.translatable((String)(l > 0L ? "gtocore.recipe.info.hu_in" : "gtocore.recipe.info.hu_out")), () -> Component.translatable((String)"gtocore.recipe.info.hu", (Object[])new Object[]{FormattingUtil.formatNumbers((long)Math.abs(l))}));
    }

    public static long \u3164\u08f5\u08e5\u08e6(GTRecipeDefinition gTRecipeDefinition) {
        return gTRecipeDefinition.data.getLong((DataComponentKey)\u3164\u08f5\u08e5\u08e6);
    }

    public static long \u3164\u08ec\u08fe\u08fa(GTRecipeDefinition gTRecipeDefinition) {
        long l = gTRecipeDefinition.data.getLong((DataComponentKey)\u3164\u08f5\u08e5\u08e6);
        if (l > 0L) {
            return l;
        }
        return 0L;
    }

    public static long \u3164\u08ee\u08ed\u08fa(GTRecipeDefinition gTRecipeDefinition) {
        long l = gTRecipeDefinition.data.getLong((DataComponentKey)\u3164\u08f5\u08e5\u08e6);
        if (l < 0L) {
            return -l;
        }
        return 0L;
    }

    public static long \u3164\u08f5\u08e5\u08e6(GTRecipe gTRecipe) {
        return gTRecipe.data.getLong((DataComponentKey)\u3164\u08f5\u08e5\u08e6);
    }

    public static long \u3164\u08ec\u08fe\u08fa(GTRecipe gTRecipe) {
        long l = gTRecipe.data.getLong((DataComponentKey)\u3164\u08f5\u08e5\u08e6);
        if (l > 0L) {
            return l;
        }
        return 0L;
    }

    public static long \u3164\u08ee\u08ed\u08fa(GTRecipe gTRecipe) {
        long l = gTRecipe.data.getLong((DataComponentKey)\u3164\u08f5\u08e5\u08e6);
        if (l < 0L) {
            return -l;
        }
        return 0L;
    }

    public static void \u3164\u08f5\u08e5\u08e6(GTRecipe gTRecipe, long l) {
        gTRecipe.mutableData().put((DataComponentKey)\u3164\u08f5\u08e5\u08e6, (Object)l);
    }
}

