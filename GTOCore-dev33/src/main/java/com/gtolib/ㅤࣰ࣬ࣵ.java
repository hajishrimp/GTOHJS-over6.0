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
import com.gtolib.api.annotation.DataGeneratorScanned;
import com.gtolib.api.annotation.language.RegisterLanguage;
import com.gtolib.api.capability.IHeatContainer;
import com.gtolib.api.recipe.IdleReason;
import net.minecraft.network.chat.Component;
import net.minecraft.world.level.block.entity.BlockEntity;
import org.jetbrains.annotations.NotNull;

@DataGeneratorScanned
public final class \u3164\u08ec\u08f0\u08f5
extends RecipeExtension<Long> {
    @RegisterLanguage(cn="\u70ed\u91cf\u8f93\u5165\uff1a%s HU", en="Heat Input: %s HU")
    public static final String \u3164\u08f5\u08e5\u08e6 = "gtocore.machine.hu_input";
    @RegisterLanguage(cn="\u70ed\u91cf\u8f93\u51fa\uff1a%s HU", en="Heat Output: %s HU")
    public static final String \u3164\u08ec\u08fe\u08fa = "gtocore.machine.hu_output";
    @RegisterLanguage(cn="\u603b\u70ed\u91cf\uff1a%s HU", en="Total Heat: %s HU")
    public static final String \u3164\u08ee\u08ed\u08fa = "gtocore.machine.hu_stored";
    public static final \u3164\u08ec\u08f0\u08f5 \u3164\u08e6\u08e8\u08fb = new \u3164\u08ec\u08f0\u08f5();

    private \u3164\u08ec\u08f0\u08f5() {
        super("hut", DataSyncCodec.LONG_CODEC, false);
    }

    public static boolean \u3164\u08f5\u08e5\u08e6(IHeatContainer iHeatContainer, long l, boolean bl) {
        if (l < 0L) {
            if (!bl) {
                iHeatContainer.addHeat(-l, 1, false);
            }
            return true;
        }
        return iHeatContainer.removeHeat(l, 1, bl) == l;
    }

    public boolean handleTick(@NotNull IRecipeHandlerHolder iRecipeHandlerHolder, @NotNull GTRecipe object, boolean bl) {
        boolean bl2;
        long l = \u3164\u08ec\u08f0\u08f5.\u3164\u08f5\u08e5\u08e6(object);
        if (l == 0L) {
            return true;
        }
        object = IHeatContainer.getCapability((BlockEntity)iRecipeHandlerHolder.self().holder);
        if (object != null ? \u3164\u08ec\u08f0\u08f5.\u3164\u08f5\u08e5\u08e6((IHeatContainer)object, l, bl) : (bl2 = !bl && l < 0L)) {
            return true;
        }
        if (l > 0L) {
            iRecipeHandlerHolder.setIdleReason(IdleReason.INSUFFICIENT_TEMPERATURE::\u3164\u08ec\u08fe\u08fa);
        } else {
            iRecipeHandlerHolder.setIdleReason(IdleReason.\u3164\u08ed\u08e9\u08f6::\u3164\u08ec\u08fe\u08fa);
        }
        return false;
    }

    public void extractInput(GTRecipeDefinition gTRecipeDefinition, IntLongMap intLongMap) {
    }

    public long getParallel(IRecipeHandlerHolder iRecipeHandlerHolder, RecipeHandlerUnit object, GTRecipe gTRecipe, long l) {
        long l2 = \u3164\u08ec\u08f0\u08f5.\u3164\u08f5\u08e5\u08e6(gTRecipe);
        if (l2 <= 0L) {
            return l;
        }
        object = IHeatContainer.getCapability((BlockEntity)iRecipeHandlerHolder.self().holder);
        l = object != null ? Math.min(l, (long)object.getBaseTransferRate() / Math.abs(l2)) : 0L;
        if (l > 0L) {
            return l;
        }
        iRecipeHandlerHolder.setIdleReason(IdleReason.INSUFFICIENT_TEMPERATURE::\u3164\u08ec\u08fe\u08fa);
        return 0L;
    }

    public void setParallel(GTRecipe gTRecipe, long l) {
        long l2 = \u3164\u08ec\u08f0\u08f5.\u3164\u08f5\u08e5\u08e6(gTRecipe);
        if (l2 == 0L) {
            return;
        }
        \u3164\u08ec\u08f0\u08f5.\u3164\u08f5\u08e5\u08e6(gTRecipe, l2 * l);
    }

    public void appendInfo(GTRecipeDefinition gTRecipeDefinition, RecipeInfoBuilder recipeInfoBuilder) {
        long l = \u3164\u08ec\u08f0\u08f5.\u3164\u08f5\u08e5\u08e6(gTRecipeDefinition);
        recipeInfoBuilder.line((Component)Component.translatable((String)(l > 0L ? "gtocore.recipe.info.hu_in" : "gtocore.recipe.info.hu_out")), () -> Component.translatable((String)"gtocore.recipe.info.hu_per_tick", (Object[])new Object[]{FormattingUtil.formatNumbers((long)Math.abs(l))}));
        recipeInfoBuilder.line((Component)Component.translatable((String)"gtocore.recipe.info.hu_total"), () -> Component.translatable((String)"gtocore.recipe.info.hu", (Object[])new Object[]{FormattingUtil.formatNumbers((long)(Math.abs(l) * (long)gTRecipeDefinition.duration))}));
    }

    public static long \u3164\u08f5\u08e5\u08e6(GTRecipeDefinition gTRecipeDefinition) {
        return gTRecipeDefinition.data.getLong((DataComponentKey)\u3164\u08e6\u08e8\u08fb);
    }

    public static long \u3164\u08ec\u08fe\u08fa(GTRecipeDefinition gTRecipeDefinition) {
        long l = gTRecipeDefinition.data.getLong((DataComponentKey)\u3164\u08e6\u08e8\u08fb);
        if (l > 0L) {
            return l;
        }
        return 0L;
    }

    public static long \u3164\u08ee\u08ed\u08fa(GTRecipeDefinition gTRecipeDefinition) {
        long l = gTRecipeDefinition.data.getLong((DataComponentKey)\u3164\u08e6\u08e8\u08fb);
        if (l < 0L) {
            return -l;
        }
        return 0L;
    }

    public static long \u3164\u08f5\u08e5\u08e6(GTRecipe gTRecipe) {
        return gTRecipe.data.getLong((DataComponentKey)\u3164\u08e6\u08e8\u08fb);
    }

    public static long \u3164\u08ec\u08fe\u08fa(GTRecipe gTRecipe) {
        long l = gTRecipe.data.getLong((DataComponentKey)\u3164\u08e6\u08e8\u08fb);
        if (l > 0L) {
            return l;
        }
        return 0L;
    }

    public static long \u3164\u08ee\u08ed\u08fa(GTRecipe gTRecipe) {
        long l = gTRecipe.data.getLong((DataComponentKey)\u3164\u08e6\u08e8\u08fb);
        if (l < 0L) {
            return -l;
        }
        return 0L;
    }

    public static void \u3164\u08f5\u08e5\u08e6(GTRecipe gTRecipe, long l) {
        gTRecipe.mutableData().put((DataComponentKey)\u3164\u08e6\u08e8\u08fb, (Object)l);
    }
}

