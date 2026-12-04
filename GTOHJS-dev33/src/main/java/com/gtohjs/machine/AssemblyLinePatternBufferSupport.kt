package com.gtohjs.machine

import com.gregtechceu.gtceu.api.block.MetaMachineBlock
import com.gregtechceu.gtceu.api.machine.MultiblockMachineDefinition
import com.gregtechceu.gtceu.api.registry.GTRegistries
import com.gregtechceu.gtceu.common.data.GTBlocks
import com.gtocore.common.data.GTOBlocks
import com.gtohjs.util.ModLog.info
import net.minecraft.resources.ResourceLocation
import net.minecraft.world.level.block.Block

/** Adds ME pattern buffers at selected casing positions on native assembly lines. */
object AssemblyLinePatternBufferSupport {
    private val BUFFERS: List<ResourceLocation?> = java.util.List.of<ResourceLocation?>(
        ResourceLocation.parse("gtceu:me_pattern_buffer"),
        ResourceLocation.parse("gtceu:me_pattern_buffer_proxy"),
        ResourceLocation.parse("gtocore:me_extend_pattern_buffer"),
        ResourceLocation.parse("gtocore:me_extend_pattern_buffer_ultra"),
        ResourceLocation.parse("gtocore:me_wildcard_pattern_buffer"),
        ResourceLocation.parse("gtocore:me_catalyst_pattern_buffer"),
        ResourceLocation.parse("gtocore:me_super_pattern_buffer"),
        ResourceLocation.parse("gtocore:me_super_pattern_buffer_proxy"),
        ResourceLocation.parse("gtocore:me_super_wildcard_pattern_buffer")
    )
    private var installed = false

    @Synchronized
    @JvmStatic
    fun install() {
        if (installed) return
        val buffers = BUFFERS.stream().map<MetaMachineBlock?> { id: ResourceLocation? ->
            val definition = GTRegistries.MACHINES.get(id)
            checkNotNull(definition) { "ME pattern buffer missing: " + id }
            definition.get()
        }.toArray { arrayOfNulls<Block>(it) }
        val steelCasing = GTBlocks.CASING_STEEL_SOLID.get()
        extend("gtceu:assembly_line", steelCasing, buffers)
        extend("gtocore:advanced_assembly_line", steelCasing, buffers)
        extend("gtocore:circuit_assembly_line", GTOBlocks.PIKYONIUM_MACHINE_CASING.get(), buffers)
        installed = true
    }

    private fun extend(machineId: String, casing: Block?, buffers: Array<Block?>) {
        val id = ResourceLocation.parse(machineId)
        val definition = GTRegistries.MACHINES.get(id) as? MultiblockMachineDefinition
            ?: throw IllegalStateException("Native assembly line missing: $id")
        val changed = NativePatternBlockSupport.extend(definition, casing, *buffers)
        check(changed != 0) { "No native casing predicates found: " + id }
        info("Extended {} casing predicates in {} with {} ME pattern buffers", changed, id, buffers.size)
    }
}
