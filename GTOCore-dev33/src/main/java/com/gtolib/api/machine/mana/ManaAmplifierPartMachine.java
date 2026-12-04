package com.gtolib.api.machine.mana;

import com.gregtechceu.gtceu.api.blockentity.MetaMachineBlockEntity;
import com.gregtechceu.gtceu.api.capability.IControllable;
import com.gregtechceu.gtceu.api.machine.feature.IOverclockMachine;
import com.gregtechceu.gtceu.api.machine.feature.multiblock.IWorkableMultiController;
import com.gregtechceu.gtceu.api.recipe.GTRecipe;
import com.gregtechceu.gtceu.api.recipe.handler.IO;
import com.gregtechceu.gtceu.api.recipe.handler.RecipeHandlerUnit;
import com.gto.datasynclib.annotations.SaveToDisk;
import com.gto.datasynclib.annotations.SyncToClient;
import com.gtolib.api.annotation.DataGeneratorScanned;
import com.gtolib.api.annotation.language.RegisterLanguage;
import com.gtolib.api.machine.mana.feature.IManaMachine;
import com.gtolib.api.machine.mana.trait.NotifiableManaContainer;
import com.gtolib.api.machine.part.WorkableAmountConfigurationPartMachine;
import lombok.Generated;
import net.minecraft.network.chat.Component;
import org.jetbrains.annotations.NotNull;

@DataGeneratorScanned
public class ManaAmplifierPartMachine extends WorkableAmountConfigurationPartMachine implements IControllable, IManaMachine {
    @RegisterLanguage(cn = "\u6700\u5927\u9b54\u529b", en = "Max Mana")
    public static final Component ㅤࣦࣵࣥ = Component.translatable("gtocore.machine.mana_amplifier_part.max_mana");
    @SaveToDisk
    protected final NotifiableManaContainer manaContainer;
    @SaveToDisk(defaultValue = "true")
    @SyncToClient
    protected boolean workingEnabled = true;

    public ManaAmplifierPartMachine(MetaMachineBlockEntity var1) {
        super(var1, 2, 1L, 9223372036854775807L);
        this.manaContainer = new ManaAmplifierPartMachine.ㅤࣩࣸࣻ(this);
        this.manaContainer.setAcceptDistributor(true);
    }

    @Override
    protected Component ㅤࣦࣵࣥ() {
        return ㅤࣦࣵࣥ;
    }

    public boolean hasModifyRecipeMethod() {
        return true;
    }

    public GTRecipe modifyRecipe(IWorkableMultiController var1, RecipeHandlerUnit var2, @NotNull GTRecipe var3) {
        if (this.workingEnabled && var1 instanceof IOverclockMachine) {
            IOverclockMachine var6;
            long var4 = (var6 = (IOverclockMachine)var1).getOverclockVoltage();
            if (this.manaContainer.removeMana(var4, 1, true) >= var4) {
                var3.perfect = true;
                this.manaContainer.removeMana(var4, 1, false);
                return var3;
            }
        }

        return null;
    }

    public boolean canReceiveManaFromBursts() {
        return true;
    }

    public boolean isWorkingEnabled() {
        return this.workingEnabled;
    }

    public void setWorkingEnabled(boolean var1) {
        this.workingEnabled = var1;
    }

    @Generated
    public NotifiableManaContainer ㅤࣺ࣬ࣾ() {
        return this.manaContainer;
    }

    protected static final class ㅤࣩࣸࣻ extends NotifiableManaContainer {
        ㅤࣩࣸࣻ(ManaAmplifierPartMachine var1) {
            super(var1, IO.IN, 9223372036854775807L);
        }

        @Override
        protected long ㅤࣦࣵࣥ() {
            return this.getMaxMana() - this.getCurrentMana();
        }

        @Override
        public long getMaxMana() {
            return ((ManaAmplifierPartMachine)this.machine).ㅤ࣯ࣴ࣪();
        }
    }
}
