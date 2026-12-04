/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.gregtechceu.gtceu.api.recipe.GTRecipe
 *  com.gregtechceu.gtceu.api.recipe.GTRecipeDefinition
 *  com.gregtechceu.gtceu.api.recipe.extension.RecipeExtension
 *  com.gregtechceu.gtceu.api.recipe.handler.ActionResult
 *  com.gregtechceu.gtceu.api.recipe.handler.IRecipeHandlerHolder
 *  com.gregtechceu.gtceu.api.recipe.handler.RecipeHandlerUnit
 *  com.gregtechceu.gtceu.api.recipe.ui.RecipeInfoBuilder
 *  com.gregtechceu.gtceu.utils.FormattingUtil
 *  com.gto.datasynclib.DataSyncCodec
 *  com.gto.datasynclib.datastream.DataComponentKey
 *  com.gto.recipesearch.IntLongMap
 *  net.minecraft.network.chat.Component
 *  org.jetbrains.annotations.NotNull
 */
package com.gtolib.api.recipe.extension;

import com.gregtechceu.gtceu.api.recipe.GTRecipe;
import com.gregtechceu.gtceu.api.recipe.GTRecipeDefinition;
import com.gregtechceu.gtceu.api.recipe.extension.RecipeExtension;
import com.gregtechceu.gtceu.api.recipe.handler.ActionResult;
import com.gregtechceu.gtceu.api.recipe.handler.IRecipeHandlerHolder;
import com.gregtechceu.gtceu.api.recipe.handler.RecipeHandlerUnit;
import com.gregtechceu.gtceu.api.recipe.ui.RecipeInfoBuilder;
import com.gregtechceu.gtceu.utils.FormattingUtil;
import com.gto.datasynclib.DataSyncCodec;
import com.gto.datasynclib.datastream.DataComponentKey;
import com.gto.recipesearch.IntLongMap;
import com.gtolib.api.machine.mana.feature.IManaContainerMachine;
import com.gtolib.api.recipe.IdleReason;
import net.minecraft.network.chat.Component;
import org.jetbrains.annotations.NotNull;

public final class MANARecipeExtension
extends RecipeExtension<Long> {
    public static final MANARecipeExtension INSTANCE = new MANARecipeExtension();

    private MANARecipeExtension() {
        super("mana", DataSyncCodec.LONG_CODEC, false);
    }

    public boolean handleInput(@NotNull IRecipeHandlerHolder iRecipeHandlerHolder, @NotNull RecipeHandlerUnit object, @NotNull GTRecipe gTRecipe, boolean bl) {
        boolean bl2;
        long l = MANARecipeExtension.\u3164\u08f5\u08e5\u08e6(gTRecipe);
        if (l <= 0L) {
            return true;
        }
        if (iRecipeHandlerHolder instanceof IManaContainerMachine) {
            object = (IManaContainerMachine)iRecipeHandlerHolder;
            bl2 = object.useManaUnrestricted(l, bl);
        } else {
            bl2 = false;
        }
        if (bl2) {
            return true;
        }
        iRecipeHandlerHolder.setIdleReason(IdleReason.\u3164\u08f4\u08ea\u08ef::\u3164\u08ec\u08fe\u08fa);
        return false;
    }

    public boolean handleOutput(@NotNull IRecipeHandlerHolder iRecipeHandlerHolder, @NotNull GTRecipe object, boolean bl) {
        boolean bl2;
        long l = MANARecipeExtension.\u3164\u08f5\u08e5\u08e6(object);
        if (l >= 0L) {
            return true;
        }
        if (iRecipeHandlerHolder instanceof IManaContainerMachine) {
            object = (IManaContainerMachine)iRecipeHandlerHolder;
            bl2 = object.useManaUnrestricted(l, bl);
        } else {
            bl2 = false;
        }
        if (bl2) {
            return true;
        }
        iRecipeHandlerHolder.setIdleReason(ActionResult.FAIL_INSUFFICIENT_OUT);
        return false;
    }

    public void extractInput(GTRecipeDefinition gTRecipeDefinition, IntLongMap intLongMap) {
    }

    public long getParallel(IRecipeHandlerHolder iRecipeHandlerHolder, RecipeHandlerUnit object, GTRecipe gTRecipe, long l) {
        long l2 = MANARecipeExtension.\u3164\u08f5\u08e5\u08e6(gTRecipe);
        if (l2 == 0L) {
            return l;
        }
        if (iRecipeHandlerHolder instanceof IManaContainerMachine) {
            object = (IManaContainerMachine)iRecipeHandlerHolder;
            object = object.getManaContainer();
            if (l2 > 0L) {
                l = Math.min(l, object.getCurrentMana() / l2);
            } else {
                l2 = -l2;
                l = Math.min(l, (object.getMaxMana() - object.getCurrentMana()) / l2);
            }
        } else {
            l = 0L;
        }
        if (l > 0L) {
            return l;
        }
        if (l2 > 0L) {
            iRecipeHandlerHolder.setIdleReason(IdleReason.\u3164\u08f4\u08ea\u08ef::\u3164\u08ec\u08fe\u08fa);
        } else {
            iRecipeHandlerHolder.setIdleReason(ActionResult.FAIL_INSUFFICIENT_OUT);
        }
        return 0L;
    }

    public void setParallel(GTRecipe gTRecipe, long l) {
        long l2 = MANARecipeExtension.\u3164\u08f5\u08e5\u08e6(gTRecipe);
        if (l2 == 0L) {
            return;
        }
        MANARecipeExtension.\u3164\u08f5\u08e5\u08e6(gTRecipe, l2 * l);
    }

    public void appendInfo(GTRecipeDefinition gTRecipeDefinition, RecipeInfoBuilder recipeInfoBuilder) {
        long l = MANARecipeExtension.\u3164\u08f5\u08e5\u08e6(gTRecipeDefinition);
        recipeInfoBuilder.line((Component)Component.translatable((String)(l > 0L ? "gtocore.recipe.info.mana_usage" : "gtocore.recipe.info.mana_generation")), () -> Component.translatable((String)"gtocore.recipe.info.mana", (Object[])new Object[]{FormattingUtil.formatNumbers((long)Math.abs(l))}));
    }

    public static long \u3164\u08f5\u08e5\u08e6(GTRecipeDefinition gTRecipeDefinition) {
        return gTRecipeDefinition.data.getLong((DataComponentKey)INSTANCE);
    }

    public static long \u3164\u08ec\u08fe\u08fa(GTRecipeDefinition gTRecipeDefinition) {
        long l = gTRecipeDefinition.data.getLong((DataComponentKey)INSTANCE);
        if (l > 0L) {
            return l;
        }
        return 0L;
    }

    public static long \u3164\u08ee\u08ed\u08fa(GTRecipeDefinition gTRecipeDefinition) {
        long l = gTRecipeDefinition.data.getLong((DataComponentKey)INSTANCE);
        if (l < 0L) {
            return -l;
        }
        return 0L;
    }

    public static long \u3164\u08f5\u08e5\u08e6(GTRecipe gTRecipe) {
        return gTRecipe.data.getLong((DataComponentKey)INSTANCE);
    }

    public static long \u3164\u08ec\u08fe\u08fa(GTRecipe gTRecipe) {
        long l = gTRecipe.data.getLong((DataComponentKey)INSTANCE);
        if (l > 0L) {
            return l;
        }
        return 0L;
    }

    public static long \u3164\u08ee\u08ed\u08fa(GTRecipe gTRecipe) {
        long l = gTRecipe.data.getLong((DataComponentKey)INSTANCE);
        if (l < 0L) {
            return -l;
        }
        return 0L;
    }

    public static void \u3164\u08f5\u08e5\u08e6(GTRecipe gTRecipe, long l) {
        gTRecipe.mutableData().put((DataComponentKey)INSTANCE, (Object)l);
    }
}

