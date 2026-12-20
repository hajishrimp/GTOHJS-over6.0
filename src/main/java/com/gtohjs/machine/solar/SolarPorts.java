package com.gtohjs.machine.solar;

import appeng.api.stacks.AEFluidKey;
import com.gregtechceu.gtceu.api.capability.IEnergyContainer;
import com.gregtechceu.gtceu.api.machine.feature.multiblock.IMultiPart;
import com.gregtechceu.gtceu.api.machine.feature.multiblock.IWorkableMultiPart;
import com.gregtechceu.gtceu.api.machine.multiblock.PartAbility;
import com.gregtechceu.gtceu.api.recipe.handler.IO;
import com.gregtechceu.gtceu.api.recipe.handler.IRecipeHandler;
import com.gregtechceu.gtceu.api.recipe.handler.RecipeHandlerUnit;
import com.gregtechceu.gtceu.common.data.GTMaterials;
import com.gtohjs.machine.ManaConversionTransfer;
import com.gtohjs.machine.ManaConverterMachine;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.Fluids;

import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;

/** Aggregate the parts' native recipe handlers. This includes network-backed fluid hatches. */
final class SolarPorts implements SolarProduction.Ports {
    private final List<ManaConversionTransfer.Port> dynamos = new ArrayList<>();
    private final RecipeHandlerUnit water;
    private final RecipeHandlerUnit steam;
    private final Fluid steamFluid = GTMaterials.Steam.getFluid();

    SolarPorts(IMultiPart[] parts) {
        var inputs = new ArrayList<IRecipeHandler>();
        var outputs = new ArrayList<IRecipeHandler>();
        var seen = Collections.newSetFromMap(new IdentityHashMap<Object, Boolean>());
        for (var part : parts) {
            var machine = part.self();
            var block = machine.getBlockState().getBlock();
            if (PartAbility.OUTPUT_ENERGY.isApplicable(block) || PartAbility.OUTPUT_LASER.isApplicable(block)
                    || PartAbility.SUBSTATION_OUTPUT_ENERGY.isApplicable(block)) {
                for (var trait : machine.getTraits()) {
                    if (trait instanceof IEnergyContainer energy && seen.add(energy)) {
                        dynamos.add(ManaConverterMachine.energyPort(energy, machine, false));
                    }
                }
            }
            if (!(part instanceof IWorkableMultiPart workable)) continue;
            for (var unit : workable.getRecipeHandlers()) {
                if (unit == null || unit == RecipeHandlerUnit.NO_DATA) continue;
                for (var handler : unit.fluidHandlers) {
                    if (!seen.add(handler)) continue;
                    if (unit.handlerIO == IO.IN || unit.handlerIO == IO.BOTH) inputs.add(handler);
                    if (unit.handlerIO == IO.OUT || unit.handlerIO == IO.BOTH) outputs.add(handler);
                }
            }
        }
        water = inputs.isEmpty() ? RecipeHandlerUnit.NO_DATA : RecipeHandlerUnit.of(IO.IN, inputs);
        steam = outputs.isEmpty() ? RecipeHandlerUnit.NO_DATA : RecipeHandlerUnit.of(IO.OUT, outputs);
    }

    @Override
    public long insertEU(long amount) {
        long remaining = amount;
        for (var dynamo : dynamos) {
            long transfer = Math.min(dynamo.available(false), remaining);
            if (transfer > 0) remaining -= dynamo.change(transfer);
            if (remaining == 0) break;
        }
        return amount - remaining;
    }

    @Override
    public boolean hasSteamRoom() {
        return steam != RecipeHandlerUnit.NO_DATA && steam.simulateOutputFluid(steamFluid, 1);
    }

    @Override
    public long takeWater(long requested) {
        if (water == RecipeHandlerUnit.NO_DATA || !water.matchFluid(Fluids.WATER, 1)) return 0;
        // An undersized input hatch can still supply part of a tick.
        if (!water.matchFluid(Fluids.WATER, requested)) {
            long low = 1, high = requested - 1;
            while (low < high) {
                long mid = (low + high + 1) >>> 1;
                if (water.matchFluid(Fluids.WATER, mid)) low = mid;
                else high = mid - 1;
            }
            requested = low;
        }
        return water.inputFluid(Fluids.WATER, requested) ? requested : 0;
    }

    @Override
    public long insertSteam(long amount) {
        return steam.outputUpTo(AEFluidKey.of(steamFluid), amount);
    }
}
