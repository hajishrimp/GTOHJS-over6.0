package com.gtohjs.machine;

import com.gtocore.common.machine.multiblock.part.ae.MEPatternBufferPartMachine;
import com.gtocore.common.machine.multiblock.part.ae.PatternBufferType;
import com.gregtechceu.gtceu.api.blockentity.MetaMachineBlockEntity;
import com.gregtechceu.gtceu.api.recipe.GTRecipeType;

import org.jetbrains.annotations.Nullable;

/** Exposes GTOCore's automatic mode to Kotlin despite the native non-null default. */
public abstract class MEPatternBufferRecipeTypeAdapter extends MEPatternBufferPartMachine {
    protected MEPatternBufferRecipeTypeAdapter(MetaMachineBlockEntity holder, PatternBufferType type) {
        super(holder, type);
    }

    @Override
    public void setRecipeType(@Nullable GTRecipeType type) {
        super.setRecipeType(type);
    }
}
