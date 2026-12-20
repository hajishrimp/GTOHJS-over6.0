package com.gtohjs.machine.solar;

import com.gregtechceu.gtceu.api.machine.multiblockpro.StructureBlocks;
import com.gregtechceu.gtceu.api.machine.multiblockpro.Symbols;
import com.gregtechceu.gtceu.api.pattern.TraceabilityPredicate;
import com.gregtechceu.gtceu.api.pattern.predicates.PredicateDirections;
import com.gregtechceu.gtceu.api.pattern.predicates.SimplePredicate;
import com.gregtechceu.gtceu.api.pattern.util.RelativeDirection;
import com.lowdragmc.lowdraglib.utils.BlockInfo;
import net.minecraft.world.level.block.Block;

/**
 * GT's layout reads the first PredicateDirections entry for both previews and terminal builds.
 * The stock predicate writes a six-way facing property. Ad Astra uses a horizontal one.
 */
public final class SolarPanelPredicate extends PredicateDirections {
    private SolarPanelPredicate(Block panel, RelativeDirection facing) {
        super(panel, facing);
    }

    public static void bind(Symbols symbols, Block panel) {
        SolarLayout.FACINGS.forEach((symbol, facing) ->
                symbols.where(symbol, new TraceabilityPredicate(new SolarPanelPredicate(panel, facing))));
    }

    @Override
    public SimplePredicate buildPredicate() {
        // Called by the superclass constructor. Only use its initialized block and directions.
        Block panel = block[0];
        var state = StructureBlocks.face(panel.defaultBlockState(), directions[0].equivalentGlobal);
        var preview = BlockInfo.fromBlockState(state);
        blockInfo = () -> preview;
        candidates = () -> block;
        // Manually placed panels still work in any initial facing, lit or powered state.
        predicate = match -> match.getBlockState().is(panel);
        return this;
    }
}
