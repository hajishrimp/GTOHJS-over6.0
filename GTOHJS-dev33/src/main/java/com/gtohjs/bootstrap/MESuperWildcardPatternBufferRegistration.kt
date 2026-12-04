package com.gtohjs.bootstrap

import com.gtohjs.config.MEPatternBufferConfig
import com.gtohjs.machine.MESuperWildcardPatternBufferPartMachine
import com.gtohjs.util.ModLog
import com.gtocore.common.data.translation.GTOMachineTooltips
import com.gtocore.common.machine.multiblock.part.ae.PatternBufferType
import com.gtolib.api.registries.GTORegistration
import com.gregtechceu.gtceu.api.GTValues
import com.gregtechceu.gtceu.api.machine.MachineDefinition
import com.gregtechceu.gtceu.api.machine.multiblock.PartAbility
import com.gregtechceu.gtceu.api.registry.GTRegistries
import net.minecraft.resources.ResourceLocation
import java.util.function.IntSupplier

/** Registers the configurable multi-slot wildcard pattern provider. */
object MESuperWildcardPatternBufferRegistration {
    @JvmField
    val BUFFER_ID: ResourceLocation =
            ResourceLocation.parse("gtocore:me_super_wildcard_pattern_buffer")

    private val slot: RegistrationSlot<MachineDefinition> =
            RegistrationSlot("ME super wildcard pattern buffer")

    @JvmStatic
    fun register() {
        slot.register {
            val definition = findOrRegister()
            validateRegistryIdentity(definition)
            ModLog.info("Registered ME super wildcard pattern buffer: id={}, capacity={} ({}x{})",
                    BUFFER_ID, MEPatternBufferConfig.wildcardPatternCount(),
                    MEPatternBufferConfig.wildcardColumns(), MEPatternBufferConfig.wildcardRows())
            definition
        }
    }

    private fun findOrRegister(): MachineDefinition {
        val existing = GTRegistries.MACHINES.get(BUFFER_ID)
        if (existing != null) {
            return existing
        }
        val overlay = ResourceLocation.parse("gtocore:block/machine/part/me_pattern_buffer_red")
        return PatternBufferType.builder(GTORegistration.GTO, BUFFER_ID.path)
            .name("ME超级通配符样板总成", "ME Super Wildcard Pattern Buffer")
            .tier(GTValues.UHV)
            .slots(IntSupplier(MEPatternBufferConfig::wildcardPatternCount))
            .texture(overlay)
            .machine(::MESuperWildcardPatternBufferPartMachine)
            .tips(GTOMachineTooltips.MeWildcardPatternBufferTooltips)
            .noRecipeCacheButtons()
            .register()
            .also { MESuperPatternBufferRegistration.useAmprosiumRenderer(it, overlay) }
    }

    private fun validateRegistryIdentity(machine: MachineDefinition?) {
        if (machine == null || GTRegistries.MACHINES.get(BUFFER_ID) !== machine) {
            throw IllegalStateException("Missing ME super wildcard pattern buffer registry entry: " + BUFFER_ID)
        }
    }

    private fun validateAbilities(machine: MachineDefinition) {
        if (!PartAbility.IMPORT_ITEMS.getAllBlocks().contains(machine.get())
                || !PartAbility.IMPORT_FLUIDS.getAllBlocks().contains(machine.get())
                || !PartAbility.EXPORT_ITEMS.getAllBlocks().contains(machine.get())
                || !PartAbility.EXPORT_FLUIDS.getAllBlocks().contains(machine.get())
                || !PartAbility.DUAL_INPUT.isApplicable(machine.get())
                || !PartAbility.DUAL_OUTPUT.isApplicable(machine.get())) {
            throw IllegalStateException(
                    "ME super wildcard pattern ability registration is incomplete: " + BUFFER_ID)
        }
    }

    @JvmStatic
    fun validateLoaded() {
        val definition = slot.requireRegistered()
        MESuperPatternBufferRegistration.registerOutputAbilities(definition)
        validateRegistryIdentity(definition)
        validateAbilities(definition)
    }

    @JvmStatic
    fun definition(): MachineDefinition? = slot.definition
}
