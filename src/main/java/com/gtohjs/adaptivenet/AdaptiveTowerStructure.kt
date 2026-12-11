package com.gtohjs.adaptivenet

import com.gregtechceu.gtceu.api.machine.multiblock.MultiblockControllerMachine
import com.gregtechceu.gtceu.api.pattern.Predicates
import com.gregtechceu.gtceu.api.pattern.TraceabilityPredicate
import com.gregtechceu.gtceu.api.registry.GTRegistries
import com.gto.datasynclib.datastream.DataComponentKey
import com.gtocore.api.pattern.GTOPredicates
import com.gtocore.common.data.GTOBlocks
import com.gtocore.common.data.machines.MultiBlockG
import com.gtohjs.block.GTOHJSBlocks
import net.minecraft.core.BlockPos
import net.minecraft.resources.ResourceLocation
import net.minecraft.world.level.block.Block
import java.util.function.BiFunction
import java.util.function.Supplier
import kotlin.concurrent.Volatile

/** Extends the native sized tower with an adaptive terminal and addon storage units. */
object AdaptiveTowerStructure {
    private val TERMINAL_ID = ResourceLocation.parse("gtocore:adaptive_net_energy_terminal")
    private val INFINITE_POSITIONS = DataComponentKey.create<MutableSet<BlockPos>>(
        "gtohjsInfiniteTowerUnits",
        DataComponentKey.collectionBuilder { positions -> HashSet(positions) }
    )

    @Volatile
    private var framesExtended = false

    @Volatile
    private var unitsExtended = false

    @JvmStatic
    fun withTerminal(frame: TraceabilityPredicate): TraceabilityPredicate {
        val terminal = Predicates.abilities(AdaptiveNetRegistration.TERMINAL)
            .setMaxGlobalLimited(1).setPreviewCount(1)
        return frame.or(terminal).also { framesExtended = true }
    }

    @JvmStatic
    fun withInfiniteUnit(units: TraceabilityPredicate): TraceabilityPredicate {
        val infinite = GTOPredicates.dataBlock(
            INFINITE_POSITIONS,
            Supplier { HashSet() },
            BiFunction { positions, state ->
                positions.add(state.getPos().immutable())
                positions
            },
            GTOHJSBlocks.INFINITE_WIRELESS_ENERGY_UNIT.get()
        ).setPreviewCount(1)
        return units.or(infinite).also { unitsExtended = true }
    }

    /** Used by both side and back measurements so a terminal counts as frame there too. */
    @JvmStatic
    fun isTowerFrame(block: Block): Boolean {
        return block === GTOBlocks.WIRELESS_ENERGY_TOWER_FRAME.get() ||
            block === GTRegistries.MACHINES.get(TERMINAL_ID)?.get()
    }

    @JvmStatic
    fun hasInfiniteUnit(tower: MultiblockControllerMachine): Boolean {
        return matchedInfinitePositions(tower).isNotEmpty()
    }

    internal fun infiniteUnitCount(tower: MultiblockControllerMachine): Int =
        matchedInfinitePositions(tower).size

    @JvmStatic
    fun infinitePositions(tower: MultiblockControllerMachine): Set<BlockPos> {
        return matchedInfinitePositions(tower).toSet()
    }

    private fun matchedInfinitePositions(tower: MultiblockControllerMachine): Set<BlockPos> =
        tower.getMultiblockState().getAssembly()?.get(INFINITE_POSITIONS) ?: emptySet()

    @JvmStatic
    fun validateLoaded() {
        check(MultiBlockG.WIRELESS_ENERGY_SUBSTATION.getStructure() != null &&
            framesExtended && unitsExtended) { "Adaptive dev33 wireless tower predicates were not installed" }
    }
}
