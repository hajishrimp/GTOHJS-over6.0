package com.gtolib.api.machine.feature;

import com.gregtechceu.gtceu.api.machine.MachineDefinition;
import com.gregtechceu.gtceu.api.machine.MetaMachine;
import com.gregtechceu.gtceu.api.machine.feature.IRecipeLogicMachine;
import com.gregtechceu.gtceu.api.machine.feature.multiblock.IMultiController;
import com.gregtechceu.gtceu.api.pattern.MultiblockState;
import com.gregtechceu.gtceu.api.recipe.GTRecipeDefinition;
import com.gregtechceu.gtceu.api.recipe.RecipeCondition;
import com.gregtechceu.gtceu.api.recipe.handler.RecipeHandlerUnit;
import com.gtocore.common.recipe.condition.HeatCondition;
import com.gtocore.common.recipe.condition.SpaceWorkspaceCondition;
import com.gtocore.integration.ae.SolarStormHandler;
import com.gtolib.ㅤࣲࣶ࣬;
import com.gtolib.api.capability.IHeatContainer;
import com.gtolib.api.machine.heat.SolarHeatHandler;
import com.gtolib.api.machine.heat.feature.IHeatContainerMachine;
import earth.terrarium.adastra.api.planets.PlanetApi;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.core.Direction;
import org.jetbrains.annotations.Nullable;

public interface IWorkInSpaceMachine extends IRecipeLogicMachine, IHeatContainerMachine {
    @Nullable
    SolarHeatHandler getSolarHeatHandler();

    RecipeCondition[] getAdditionalRecipeConditions();

    default boolean isOnSolarSurface() {
        return SolarStormHandler.isSolarSurface(this.self().getLevel());
    }

    @Override
    default boolean testHeatCapability(@Nullable Direction var1) {
        if (this.isOnSolarSurface()) {
            return true;
        } else {
            return this.getHeatContainer() == null ? false : IHeatContainerMachine.super.testHeatCapability(var1);
        }
    }

    @Override
    default IHeatContainer getHeatContainer() {
        return this.isOnSolarSurface() ? this.getSolarHeatHandler() : null;
    }

    default void updateSolarDimensions() {
        if (this.isOnSolarSurface()) {
            SolarHeatHandler var1;
            if ((var1 = this.getSolarHeatHandler()) instanceof SolarHeatHandler.MultiblockSolarHeatHandler) {
                var1 = var1;
                MetaMachine var2;
                if ((var2 = this.self()) instanceof IMultiController) {
                    IMultiController var4;
                    MultiblockState var5 = (var4 = (IMultiController)var2).getMultiblockState();
                    var1.updateSolarDimensions(var5.getDepth(), var5.getWidth(), var5.getHeight());
                }
            }
        }
    }

    static List<RecipeCondition> getAdditionalRecipeConditionsForMachine(IWorkInSpaceMachine var0) {
        ArrayList var1 = new ArrayList();
        if (PlanetApi.API.isSpace(var0.self().getLevel())) {
            var1.add(new SpaceWorkspaceCondition(var0));
        }

        if (var0.getHeatContainer() instanceof SolarHeatHandler) {
            var1.add(HeatCondition.maximumMachineTemperature(800));
        }

        return var1;
    }

    @Nullable
    ISpaceWorkspaceMachine getWorkspaceProvider();

    void setWorkspaceProvider(@Nullable ISpaceWorkspaceMachine var1);

    default boolean canWorkInSpaceIndependently() {
        MachineDefinition var1;
        ㅤࣲࣶ࣬ var2;
        return (var1 = this.self().getDefinition()) instanceof ㅤࣲࣶ࣬ && (var2 = (ㅤࣲࣶ࣬)var1).canWorkInSpaceIndependently();
    }

    default boolean canWorkInSpace() {
        ISpaceWorkspaceMachine var1 = this.getWorkspaceProvider();
        return this.canWorkInSpaceIndependently() || var1 != null && var1.isWorkspaceReady();
    }

    default boolean checkConditions(RecipeHandlerUnit var1, GTRecipeDefinition var2) {
        RecipeCondition[] var3;
        int var4 = (var3 = this.getAdditionalRecipeConditions()).length;

        for (int var5 = 0; var5 < var4; var5++) {
            RecipeCondition var6;
            if (!(var6 = var3[var5]).check(this, var1, var2)) {
                this.setIdleReason(var6.getTooltips());
                return false;
            }
        }

        return super.checkConditions(var1, var2);
    }
}
