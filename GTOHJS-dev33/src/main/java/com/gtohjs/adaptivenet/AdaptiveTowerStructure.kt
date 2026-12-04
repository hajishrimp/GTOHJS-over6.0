package com.gtohjs.adaptivenet

import com.gregtechceu.gtceu.api.machine.MultiblockMachineDefinition
import com.gregtechceu.gtceu.api.pattern.*
import com.gregtechceu.gtceu.api.pattern.util.RelativeDirection
import com.gregtechceu.gtceu.common.data.GTBlocks
import com.gto.datasynclib.datasream.DataComponentKey
import com.gtocore.api.pattern.GTOPredicates
import com.gtocore.common.block.WirelessEnergyUnitBlock.BlockData
import com.gtocore.common.data.machines.MultiBlockG
import com.gtocore.common.machine.multiblock.storage.WirelessEnergySubstationMachine
import com.gtohjs.block.GTOHJSBlocks
import net.minecraft.core.BlockPos
import java.util.List
import java.util.Set
import java.util.function.BiFunction
import java.util.function.Function
import java.util.function.Supplier
import kotlin.concurrent.Volatile

/** The exact 0.5.6 tower geometry with one A-position terminal and D-position addon units. */
object AdaptiveTowerStructure {
    private val INFINITE_POSITIONS: DataComponentKey<MutableSet<BlockPos?>> =
        DataComponentKey.createNoCodec<MutableSet<BlockPos?>>("gtohjsInfiniteTowerUnits")

    @Volatile
    private var installed = false

    /** Called at the end of MultiBlockG's native machine registration window. */
    @Synchronized
    @JvmStatic
    fun install() {
        if (installed) return
        val tower = MultiBlockG.WIRELESS_ENERGY_SUBSTATION
        check(!(tower == null || tower.getPatternFactory() == null || tower.getPatternFactory().size != 1)) { "0.5.6 wireless tower pattern is unavailable" }
        tower.setPatternFactory(listOf(Function { definition -> pattern(definition) }))
        installed = true
    }

    private fun pattern(definition: MultiblockMachineDefinition): BlockPattern? {
        return FactoryBlockPattern.start(
            definition,
            RelativeDirection.RIGHT, RelativeDirection.FRONT, RelativeDirection.UP
        )
            .aisle("AAAAAAA", "AAAAAAA", "AAAAAAA", "AAAAAAA", "AAAAAAA", "AAAAAAA", "AAABAAA")
            .aisle("ACCCCCA", "CDDDDDC", "CDDDDDC", "CDDDDDC", "CDDDDDC", "CDDDDDC", "ACCCCCA")
            .setRepeatable(2, 30)
            .aisle("AAAAAAA", "AAAAAAA", "AAAAAAA", "AAAAAAA", "AAAAAAA", "AAAAAAA", "AAAAAAA")
            .where('A', Predicates.blocks(GTBlocks.CASING_STEEL_SOLID.get()).or(terminal()))
            .where('B', Predicates.controller(definition))
            .where('C', GTOPredicates.glass())
            .where('D', Predicates.air().or(GTOPredicates.wirelessEnergyUnit()).or(infiniteUnit()))
            .build()
    }

    private fun terminal(): TraceabilityPredicate? {
        return Predicates.abilities(AdaptiveNetRegistration.TERMINAL)
            .setMaxGlobalLimited(1).setPreviewCount(1)
    }

    private fun infiniteUnit(): TraceabilityPredicate? {
        return GTOPredicates.dataBlock<java.util.ArrayList<BlockData?>?>(
            GTOPredicates.DataKeys.WIRELESS_ENERGY_UNIT, Supplier { ArrayList() },
            BiFunction { data: java.util.ArrayList<BlockData?>?, state: MultiblockState? ->
                val pos = state!!.getPos().immutable()
                data!!.add(
                    BlockData(
                        GTOHJSBlocks.INFINITE_WIRELESS_ENERGY_UNIT.get(), pos
                    )
                )
                // OR composition retains SimplePredicate callbacks, not an outer test override.
                state.getMatchContext()
                    .getOrCreate<MutableSet<BlockPos?>>(INFINITE_POSITIONS, Supplier { HashSet() }).add(pos)
                data
            }, GTOHJSBlocks.INFINITE_WIRELESS_ENERGY_UNIT.get()
        ).setPreviewCount(1)
    }

    @JvmStatic
    fun hasInfiniteUnit(tower: WirelessEnergySubstationMachine): Boolean {
        return !infinitePositions(tower).isEmpty()
    }

    @JvmStatic
    fun infinitePositions(
        tower: WirelessEnergySubstationMachine
    ): MutableSet<BlockPos?> {
        val state: MultiblockState? = tower.getMultiblockState()
        val positions: MutableSet<BlockPos?>? = state?.getMatchContext()?.get(INFINITE_POSITIONS)
        return if (positions == null) mutableSetOf<BlockPos?>() else Set.copyOf<BlockPos?>(positions)
    }

    @JvmStatic
    fun validateLoaded() {
        check(!(!installed || MultiBlockG.WIRELESS_ENERGY_SUBSTATION.getPatternFactory()[0].get() == null)) { "Adaptive 0.5.6 wireless tower pattern was not installed" }
    }
}
