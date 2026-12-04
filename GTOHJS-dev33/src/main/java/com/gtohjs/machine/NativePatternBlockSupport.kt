package com.gtohjs.machine

import com.gregtechceu.gtceu.api.machine.MultiblockMachineDefinition
import com.gregtechceu.gtceu.api.pattern.ControllerPredicate
import com.gregtechceu.gtceu.api.pattern.MultiblockState
import com.gregtechceu.gtceu.api.pattern.predicates.PredicateBlocks
import com.gregtechceu.gtceu.api.pattern.predicates.SimplePredicate
import net.minecraft.world.level.block.Block
import java.util.*
import java.util.function.Predicate
import java.util.function.Supplier

/** Extends memoized native block predicates without replacing their identity or limits. */
object NativePatternBlockSupport {
    @JvmStatic
    fun extend(definition: MultiblockMachineDefinition, nativeBlock: Block?, vararg alternatives: Block?): Int {
        val structure = definition.getStructure() ?: return 0
        val visited = Collections.newSetFromMap<SimplePredicate?>(IdentityHashMap<SimplePredicate?, Boolean?>())
        var changed = 0
        for (predicate in structure.predicates()) {
            if (predicate is ControllerPredicate) continue
            predicate.forEachSimple { simple ->
                changed += extendPredicate(simple, nativeBlock, alternatives, visited)
            }
        }
        return changed
    }

    private fun extendPredicate(
        simple: SimplePredicate?, nativeBlock: Block?,
        alternatives: Array<out Block?>, visited: MutableSet<SimplePredicate?>
    ): Int {
        if (!visited.add(simple) || simple !is PredicateBlocks) return 0
        val candidates = candidates(simple)
        if (candidates == null) return 0
        val accepted = LinkedHashSet<Block?>(Arrays.asList<Block?>(*candidates))
        if (!accepted.contains(nativeBlock)) return 0
        val added = LinkedHashSet<Block?>(Arrays.asList<Block?>(*alternatives))
        added.removeAll(accepted)
        if (added.isEmpty()) return 0
        accepted.addAll(added)
        val extended = accepted.toTypedArray()
        simple.predicate = simple.predicate.or(Predicate { state: MultiblockState? ->
            added.contains(
                state!!.getBlockState().getBlock()
            )
        })
        simple.candidates = Supplier { extended }
        return 1
    }

    @JvmStatic
    fun candidates(simple: SimplePredicate?): Array<Block?>? {
        return if (simple != null && simple.candidates != null) simple.candidates!!.get() else null
    }
}
