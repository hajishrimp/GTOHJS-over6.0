package com.gtolib.api.machine.trait;

import com.gregtechceu.gtceu.api.block.ICoilType;
import com.gregtechceu.gtceu.api.machine.feature.multiblock.ICoilMachine;
import com.gregtechceu.gtceu.api.pattern.Predicates.DataKey;
import com.gregtechceu.gtceu.api.recipe.GTRecipe;
import com.gregtechceu.gtceu.api.recipe.handler.RecipeHandlerUnit;
import com.gregtechceu.gtceu.common.block.CoilBlock.CoilType;
import com.gregtechceu.gtceu.common.data.GTRecipeDataKeys;
import com.gregtechceu.gtceu.uiwidgets.multiblock.MultiblockPage;
import com.gregtechceu.gtceu.utils.FormattingUtil;
import com.gtolib.api.machine.feature.multiblock.IMultiblockTraitHolder;
import com.gtolib.api.machine.multiblock.ElectricMultiblockMachine;
import com.gtolib.api.recipe.IdleReason;
import java.util.List;
import lombok.Generated;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import org.jetbrains.annotations.NotNull;

public class CoilTrait extends MultiblockTrait {
    private ICoilType ㅤࣦࣵࣥ = CoilType.CUPRONICKEL;
    private int ㅤࣺ࣬ࣾ;
    private final boolean ㅤ࣮࣭ࣺ;
    private final boolean ㅤࣦࣨࣻ;

    public CoilTrait(ICoilMachine var1, boolean var2, boolean var3) {
        super((IMultiblockTraitHolder)var1);
        this.ㅤ࣮࣭ࣺ = var2;
        this.ㅤࣦࣨࣻ = var3;
    }

    @Override
    public GTRecipe ㅤࣦࣵࣥ(@NotNull RecipeHandlerUnit var1, @NotNull GTRecipe var2) {
        if (this.ㅤࣦࣨࣻ && this.ㅤࣺ࣬ࣾ < var2.data.getInt(GTRecipeDataKeys.EBF_TEMP)) {
            IdleReason.INSUFFICIENT_TEMPERATURE.ㅤࣦࣵࣥ(this.machine);
            return null;
        } else {
            return var2;
        }
    }

    @Override
    public void ㅤࣦࣵࣥ(@NotNull List<Component> var1) {
        if (!MultiblockPage.isScreenText()) {
            var1.add(
                Component.translatable(
                    "gtceu.multiblock.blast_furnace.max_temperature",
                    new Object[]{Component.translatable(FormattingUtil.formatNumbers(this.ㅤࣺ࣬ࣾ) + "K").setStyle(Style.EMPTY.withColor(ChatFormatting.RED))}
                )
            );
        }
    }

    @Override
    public void ㅤࣦࣵࣥ(MultiblockPage var1) {
        var1.addReading("gtceu.multiblock.blast_furnace.max_temperature", MultiblockPage.numberText(() -> this.ㅤࣺ࣬ࣾ, "K"));
    }

    @Override
    public void onStructureFormed() {
        Object var1;
        if ((var1 = (ICoilType)this.ㅤ࣮࣭ࣺ().getAssembly().get(DataKey.COIL_TYPE)) instanceof ICoilType) {
            var1 = var1;
            this.ㅤࣦࣵࣥ = var1;
        }

        this.ㅤࣺ࣬ࣾ = this.ㅤࣦࣵࣥ.getCoilTemperature() + (this.ㅤ࣮࣭ࣺ ? 100 * Math.max(0, this.ㅤ࣮࣭ࣺ().getTier() - 2) : 0);
    }

    public ElectricMultiblockMachine ㅤ࣮࣭ࣺ() {
        return (ElectricMultiblockMachine)this.machine;
    }

    @Override
    public void onStructureInvalid() {
        this.ㅤࣦࣵࣥ = CoilType.CUPRONICKEL;
    }

    @Generated
    public ICoilType getCoilType() {
        return this.ㅤࣦࣵࣥ;
    }

    @Generated
    public int getTemperature() {
        return this.ㅤࣺ࣬ࣾ;
    }
}
