package com.gtohjs.bootstrap

import com.gtocore.common.data.translation.GTOMachineTooltips
import com.gtocore.utils.register.MachineRegisterUtils
import com.gtohjs.machine.MEInputAssemblyPartMachine
import com.gtohjs.machine.MEStockingInputAssemblyPartMachine
import com.gtohjs.util.ModLog
import com.gregtechceu.gtceu.GTCEu
import com.gregtechceu.gtceu.api.GTValues
import com.gregtechceu.gtceu.api.machine.MachineDefinition
import com.gregtechceu.gtceu.api.machine.multiblock.PartAbility
import com.gregtechceu.gtceu.api.registry.GTRegistries
import com.gregtechceu.gtceu.client.renderer.machine.OverlayTieredMachineRenderer
import net.minecraft.network.chat.Component
import net.minecraft.resources.ResourceLocation

object MEInputAssemblyRegistration {
    @JvmField
    val INPUT_ID: ResourceLocation =
            ResourceLocation.parse("gtocore:me_input_assembly")
    @JvmField
    val STOCKING_INPUT_ID: ResourceLocation =
            ResourceLocation.parse("gtocore:me_stocking_input_assembly")

    private val slot = RegistrationSlot<Definitions>("ME input assembly") { error ->
        ModLog.error("ME input assembly registration failed", error)
    }

    private data class Definitions(
        val inputDefinition: MachineDefinition,
        val stockingInputDefinition: MachineDefinition
    )

    /** Called immediately before GTAEMachines.<clinit> returns. */
    @JvmStatic
    fun register() {
        slot.register {
            val inputDefinition = findOrRegisterInputAssembly()
            val stockingInputDefinition = findOrRegisterStockingInputAssembly()
            validateRegistryIdentity(inputDefinition, INPUT_ID)
            validateRegistryIdentity(stockingInputDefinition, STOCKING_INPUT_ID)
            ModLog.info("Registered ME input assemblies: normal={}, stocking={}, renderer={}",
                    inputDefinition,
                    stockingInputDefinition,
                    GTCEu.id("block/machine/part/me_pattern_buffer"))
            Definitions(inputDefinition, stockingInputDefinition)
        }
    }

    private fun findOrRegisterInputAssembly(): MachineDefinition {
        val existing = GTRegistries.MACHINES.get(INPUT_ID)
        if (existing != null) {
            return existing
        }
        return MachineRegisterUtils.machine(
                        INPUT_ID.getPath(),
                        "ME输入总成",
                        ::MEInputAssemblyPartMachine)
                .langValue("ME Input Assembly")
                .tier(GTValues.EV)
                .allRotation()
                .abilities(PartAbility.IMPORT_ITEMS, PartAbility.IMPORT_FLUIDS, PartAbility.DUAL_INPUT)
                .renderer {
                    OverlayTieredMachineRenderer(
                        GTValues.EV,
                        GTCEu.id("block/machine/part/me_pattern_buffer"))
                }
                .tips(
                        Component.translatable("gtohjs.machine.me_input_assembly.tooltip.0"),
                        Component.translatable("gtohjs.machine.me_input_assembly.tooltip.1"),
                        Component.translatable("gtceu.machine.me.copy_paste.tooltip"),
                        Component.translatable("gtceu.part_sharing.enabled"))
                .tips(GTOMachineTooltips.AutoConnectMETooltips)
                .register()
    }

    private fun findOrRegisterStockingInputAssembly(): MachineDefinition {
        val existing = GTRegistries.MACHINES.get(STOCKING_INPUT_ID)
        if (existing != null) {
            return existing
        }
        return MachineRegisterUtils.machine(
                        STOCKING_INPUT_ID.getPath(),
                        "ME库存输入总成",
                        ::MEStockingInputAssemblyPartMachine)
                .langValue("ME Stocking Input Assembly")
                .tier(GTValues.LuV)
                .allRotation()
                .abilities(PartAbility.IMPORT_ITEMS, PartAbility.IMPORT_FLUIDS, PartAbility.DUAL_INPUT)
                .renderer {
                    OverlayTieredMachineRenderer(
                        GTValues.LuV,
                        GTCEu.id("block/machine/part/me_pattern_buffer"))
                }
                .tips(
                        Component.translatable("gtohjs.machine.me_stocking_input_assembly.tooltip.0"),
                        Component.translatable("gtohjs.machine.me_stocking_input_assembly.tooltip.1"),
                        Component.translatable("gtohjs.machine.me_stocking_input_assembly.tooltip.2"),
                        Component.translatable("gtceu.machine.me.copy_paste.tooltip"),
                        Component.translatable("gtceu.part_sharing.enabled"))
                .tips(GTOMachineTooltips.AutoConnectMETooltips)
                .register()
    }

    private fun validateRegistryIdentity(definition: MachineDefinition?, id: ResourceLocation) {
        if (definition == null || GTRegistries.MACHINES.get(id) !== definition) {
            throw IllegalStateException("Missing ME assembly registry entry: " + id)
        }
    }

    private fun validateAbilities(definition: MachineDefinition, id: ResourceLocation) {
        if (!PartAbility.IMPORT_ITEMS.getAllBlocks().contains(definition.get()) ||
                !PartAbility.IMPORT_FLUIDS.getAllBlocks().contains(definition.get()) ||
                !PartAbility.DUAL_INPUT.isApplicable(definition.get())) {
            throw IllegalStateException("ME assembly ability registration is incomplete: " + id)
        }
    }

    @JvmStatic
    fun validateLoaded() {
        val definitions = slot.requireRegistered()
        validateRegistryIdentity(definitions.inputDefinition, INPUT_ID)
        validateRegistryIdentity(definitions.stockingInputDefinition, STOCKING_INPUT_ID)
        validateAbilities(definitions.inputDefinition, INPUT_ID)
        validateAbilities(definitions.stockingInputDefinition, STOCKING_INPUT_ID)
        ModLog.info("Validated ME input assembly abilities after registry binding: normal={}, stocking={}",
                INPUT_ID, STOCKING_INPUT_ID)
    }

    @JvmStatic
    fun inputDefinition(): MachineDefinition? = slot.definition?.inputDefinition

    @JvmStatic
    fun stockingInputDefinition(): MachineDefinition? = slot.definition?.stockingInputDefinition
}
