package com.gtolib.api.machine.multiblock;

import com.gregtechceu.gtceu.api.blockentity.MetaMachineBlockEntity;
import com.gregtechceu.gtceu.api.gui.fancy.ConfiguratorPanel;
import com.gregtechceu.gtceu.api.machine.feature.multiblock.IMultiPart;
import com.gregtechceu.gtceu.api.machine.feature.multiblock.IMultiblockFancyUIMachine;
import com.gregtechceu.gtceu.api.machine.multiblock.WorkableMultiblockMachine;
import com.gregtechceu.gtceu.api.recipe.GTRecipe;
import com.gregtechceu.gtceu.api.recipe.GTRecipeDefinition;
import com.gregtechceu.gtceu.api.recipe.handler.RecipeHandlerUnit;
import com.gregtechceu.gtceu.uipro.UIElement;
import com.gregtechceu.gtceu.uiwidgets.multiblock.MultiblockPage;
import com.gtolib.api.machine.feature.multiblock.IEnhancedMultiblockMachine;
import com.gtolib.api.machine.trait.MultiblockTrait;
import com.gtolib.utils.MachineUtils;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.ParametersAreNonnullByDefault;
import net.minecraft.MethodsReturnNonnullByDefault;
import net.minecraft.network.chat.Component;
import org.jetbrains.annotations.MustBeInvokedByOverriders;
import org.jetbrains.annotations.Nullable;

@ParametersAreNonnullByDefault
@MethodsReturnNonnullByDefault
public class NoEnergyMultiblockMachine extends WorkableMultiblockMachine implements IMultiblockFancyUIMachine, IEnhancedMultiblockMachine {
    private final List<MultiblockTrait> ㅤࣦࣵࣥ = new ArrayList<>();
    protected MultiblockTrait[] ㅤࣱࣳࣥ;

    public NoEnergyMultiblockMachine(MetaMachineBlockEntity var1) {
        super(var1, new Object[0]);
    }

    @MustBeInvokedByOverriders
    public void onLoad() {
        super.onLoad();
        this.ㅤࣱࣳࣥ = this.ㅤࣦࣵࣥ.toArray(new MultiblockTrait[0]);
    }

    public boolean hasCheckButton() {
        return true;
    }

    @Nullable
    @Override
    public GTRecipe fullModifyRecipe(RecipeHandlerUnit var1, GTRecipeDefinition var2) {
        GTRecipe var7;
        if ((var7 = this.getModifyRecipe(var1, var2)) == null) {
            return null;
        }

        MultiblockTrait[] var3 = this.ㅤࣱࣳࣥ;
        int var4 = this.ㅤࣱࣳࣥ.length;

        for (int var5 = 0; var5 < var4; var5++) {
            MultiblockTrait var6;
            if ((var7 = (var6 = var3[var5]).ㅤࣦࣵࣥ(var1, var7)) == null) {
                return null;
            }
        }

        return super.doModifyRecipe(var1, var7);
    }

    public void afterWorking() {
        MultiblockTrait[] var1 = this.ㅤࣱࣳࣥ;
        int var2 = this.ㅤࣱࣳࣥ.length;

        for (int var3 = 0; var3 < var2; var3++) {
            MultiblockTrait var4;
            (var4 = var1[var3]).ㅤࣰࣥࣳ();
        }

        super.afterWorking();
    }

    @MustBeInvokedByOverriders
    @Override
    public void onPartScan(IMultiPart var1) {
        MultiblockTrait[] var2 = this.ㅤࣱࣳࣥ;
        int var3 = this.ㅤࣱࣳࣥ.length;

        for (int var4 = 0; var4 < var3; var4++) {
            MultiblockTrait var5;
            (var5 = var2[var4]).ㅤࣦࣵࣥ(var1);
        }
    }

    @MustBeInvokedByOverriders
    public void onStructureFormed() {
        this.ㅤࣱࣳࣥ = this.ㅤࣦࣵࣥ.toArray(new MultiblockTrait[0]);
        super.onStructureFormed();
        MultiblockTrait[] var1 = this.ㅤࣱࣳࣥ;
        int var2 = this.ㅤࣱࣳࣥ.length;

        for (int var3 = 0; var3 < var2; var3++) {
            MultiblockTrait var4;
            (var4 = var1[var3]).onStructureFormed();
        }
    }

    @MustBeInvokedByOverriders
    public void onStructureInvalid() {
        super.onStructureInvalid();
        MultiblockTrait[] var1 = this.ㅤࣱࣳࣥ;
        int var2 = this.ㅤࣱࣳࣥ.length;

        for (int var3 = 0; var3 < var2; var3++) {
            MultiblockTrait var4;
            (var4 = var1[var3]).onStructureInvalid();
        }
    }

    public void addDisplayText(List<Component> var1) {
        MachineUtils.addMachineText(var1, this, this::customText);
        super.addDisplayText(var1);
    }

    @Override
    public void customText(List<Component> var1) {
        IEnhancedMultiblockMachine.super.customText(var1);
    }

    public void attachConfigurators(ConfiguratorPanel var1) {
        this.attachPowerConfigurator(var1);
        this.attachRecipeConfigurators(var1);
        MachineUtils.attachStructureCheckConfigurators(var1, this);
        this.attachCoverConfigurators(var1);
    }

    public UIElement ㅤࣦࣵࣥ() {
        MultiblockPage var1 = MultiblockPage.of(this);
        this.addScreenReadouts(var1);
        var1.addText(this::customText, this::handleDisplayClick);
        this.addControls(var1.getControls());
        return var1.build();
    }

    public void addScreenReadouts(MultiblockPage var1) {
        this.addTraitScreenReadouts(var1);
    }

    @Override
    public List<MultiblockTrait> getMultiblockTraits() {
        return this.ㅤࣦࣵࣥ;
    }
}
