package com.gtolib.api.machine.feature;

import com.gregtechceu.gtceu.api.machine.MetaMachine;
import com.gregtechceu.gtceu.api.machine.feature.IMachineFeature;
import com.gregtechceu.gtceu.api.machine.feature.IRecipeLogicMachine;
import com.gregtechceu.gtceu.utils.GTUtil;
import net.minecraft.core.Direction;
import net.minecraft.core.Direction.Axis;

public interface IVacuumMachine extends IMachineFeature {
    int getVacuumTier();

    default void update() {
        if (this.getVacuumTier() > 0) {
            if (this.self().getLevel() == null) {
                return;
            }

            Direction[] var1 = GTUtil.DIRECTIONS;
            int var2 = GTUtil.DIRECTIONS.length;

            for (int var3 = 0; var3 < var2; var3++) {
                Direction var4;
                MetaMachine var5;
                if ((var4 = var1[var3]).getAxis() != Axis.Y && (var5 = this.self().getNeighborMachine(var4)) instanceof IRecipeLogicMachine) {
                    IRecipeLogicMachine var6;
                    (var6 = (IRecipeLogicMachine)var5).getRecipeLogic().updateTickSubscription();
                }
            }
        }
    }
}
