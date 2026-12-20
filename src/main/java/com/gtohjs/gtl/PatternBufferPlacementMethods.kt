package com.gtohjs.gtl

import com.gregtechceu.gtceu.api.pattern.Predicates
import com.gregtechceu.gtceu.api.machine.multiblock.PartAbility
import com.gtocore.api.machine.part.GTOPartAbility
import com.gtocore.common.data.GTOMachines
import com.gregtechceu.gtceu.api.pattern.TraceabilityPredicate
import com.gregtechceu.gtceu.api.registry.GTRegistries
import net.minecraft.resources.ResourceLocation
import net.minecraft.world.level.block.Block
import java.util.stream.Stream

/** Shared service positions for the four controller-mode processing machines. */
object PatternBufferPlacementMethods {
    private val CATALYST_BUFFER =
            ResourceLocation.parse("gtocore:me_catalyst_pattern_buffer")

    /** Use one fresh predicate for both service symbols in each machine pattern. */
    @JvmStatic
    fun serviceFace(casing: Block): TraceabilityPredicate {
        return Predicates.blocks(casing)
                .or(Predicates.abilities(PartAbility.MAINTENANCE).setMaxGlobalLimited(1).setPreviewCount(1))
                .or(Predicates.blocks(GTOMachines.VACUUM_INTERFACE.get()))
                .or(Predicates.abilities(PartAbility.INPUT_ENERGY).setMaxGlobalLimited(2).setPreviewCount(1))
                .or(supportedInputs())
                .or(Predicates.abilities(PartAbility.EXPORT_ITEMS).setPreviewCount(1))
                .or(Predicates.abilities(PartAbility.EXPORT_FLUIDS).setPreviewCount(1))
                .or(Predicates.abilities(PartAbility.PARALLEL_HATCH).setMaxGlobalLimited(1).setPreviewCount(1))
                .or(Predicates.abilities(GTOPartAbility.THREAD_HATCH).setMaxGlobalLimited(1).setPreviewCount(1))
                .or(Predicates.abilities(GTOPartAbility.ACCELERATE_HATCH).setMaxGlobalLimited(1).setPreviewCount(1))
                .or(Predicates.abilities(GTOPartAbility.OVERCLOCK_HATCH).setMaxGlobalLimited(1).setPreviewCount(1))
    }

    /** Use the native ability registry, explicitly excluding the dual-input catalyst buffer. */
    @JvmStatic
    fun supportedInputs(): TraceabilityPredicate {
        val excluded = requiredBlock(CATALYST_BUFFER)
        val inputs = Stream.of(PartAbility.IMPORT_ITEMS, PartAbility.IMPORT_FLUIDS,
                        GTOPartAbility.DUAL_INPUT)
                .flatMap { ability -> ability.getAllBlocks().stream() }
                .filter { block -> block !== excluded }
                .distinct().toArray { arrayOfNulls<Block>(it) }
        return Predicates.blocks(*inputs).setPreviewCount(1)
    }

    private fun requiredBlock(id: ResourceLocation): Block {
        val definition = GTRegistries.MACHINES.get(id)
        if (definition == null) throw IllegalStateException("Input machine missing: " + id)
        return definition.get()
    }

    @JvmStatic
    fun verifyLoaded() {
        requiredBlock(CATALYST_BUFFER)
    }
}
