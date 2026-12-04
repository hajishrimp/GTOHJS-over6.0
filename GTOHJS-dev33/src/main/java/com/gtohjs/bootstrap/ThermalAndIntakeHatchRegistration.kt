package com.gtohjs.bootstrap

import com.gregtechceu.gtceu.api.GTValues
import com.gregtechceu.gtceu.api.machine.MachineDefinition
import com.gregtechceu.gtceu.api.machine.multiblock.PartAbility
import com.gregtechceu.gtceu.api.registry.GTRegistries
import com.gregtechceu.gtceu.client.renderer.machine.OverlayTieredMachineRenderer
import com.gtocore.utils.register.MachineRegisterUtils
import com.gtohjs.GTOHJS
import com.gtohjs.client.renderer.ElectromagneticThermalControlRenderer
import com.gtohjs.machine.AdvancedInfiniteIntakeHatchPartMachine
import com.gtohjs.machine.ElectromagneticThermalControlHatchPartMachine
import com.gtohjs.machine.ElectromagneticThermalControlMachine
import com.gtohjs.machine.UltimateInfiniteIntakeHatchPartMachine
import com.gtohjs.util.ModLog
import net.minecraft.ChatFormatting
import net.minecraft.network.chat.Component
import net.minecraft.resources.ResourceLocation

/** Registers the configurable heat hatch/machine forms and both infinite intake hatches. */
object ThermalAndIntakeHatchRegistration {
    @JvmField
    val THERMAL_ID: ResourceLocation =
            ResourceLocation.parse("gtocore:electromagnetic_thermal_control_hatch")
    @JvmField
    val THERMAL_MACHINE_ID: ResourceLocation =
            ResourceLocation.parse("gtocore:electromagnetic_thermal_control_machine")
    @JvmField
    val INTAKE_ID: ResourceLocation =
            ResourceLocation.parse("gtocore:advanced_infinite_intake_hatch")
    @JvmField
    val ULTIMATE_INTAKE_ID: ResourceLocation =
            ResourceLocation.parse("gtocore:ultimate_infinite_intake_hatch")
    private val THERMAL_OVERLAY =
            GTOHJS.id("block/machines/electromagnetic_thermal_control_hatch")
    private val INTAKE_OVERLAY =
            ResourceLocation.parse("gtocore:block/machine/part/intake_hatch")

    private val slot: RegistrationSlot<Definitions> =
            RegistrationSlot("Thermal/intake hatch")

    private data class Definitions(
        val thermalDefinition: MachineDefinition,
        val thermalMachineDefinition: MachineDefinition,
        val intakeDefinition: MachineDefinition,
        val ultimateIntakeDefinition: MachineDefinition
    )

    @JvmStatic
    fun register() {
        slot.register {
            val thermalDefinition = findOrRegisterThermal()
            val thermalMachineDefinition = findOrRegisterThermalMachine()
            val intakeDefinition = findOrRegisterIntake()
            val ultimateIntakeDefinition = findOrRegisterUltimateIntake()
            validateIdentity(thermalDefinition, THERMAL_ID)
            validateIdentity(thermalMachineDefinition, THERMAL_MACHINE_ID)
            validateIdentity(intakeDefinition, INTAKE_ID)
            validateIdentity(ultimateIntakeDefinition, ULTIMATE_INTAKE_ID)
            ModLog.info("Registered configurable heat/intake definitions: thermalPart={}, thermalMachine={}, " +
                            "advancedIntake={}, ultimateIntake={}",
                    THERMAL_ID, THERMAL_MACHINE_ID, INTAKE_ID, ULTIMATE_INTAKE_ID)
            Definitions(thermalDefinition, thermalMachineDefinition, intakeDefinition, ultimateIntakeDefinition)
        }
    }

    private fun findOrRegisterThermal(): MachineDefinition {
        val existing = GTRegistries.MACHINES.get(THERMAL_ID)
        if (existing != null) return existing
        return MachineRegisterUtils.machine(
                        THERMAL_ID.getPath(), "电磁热力控制仓",
                        ::ElectromagneticThermalControlHatchPartMachine)
                .langValue("Electromagnetic Thermal Control Hatch")
                .tier(GTValues.MV)
                .allRotation()
                .abilities(PartAbility.IMPORT_ITEMS, PartAbility.IMPORT_FLUIDS)
                .tips(
                        Component.translatable("gtohjs.machine.electromagnetic_thermal_control.form_1")
                                .withStyle(ChatFormatting.YELLOW),
                        Component.translatable("gtohjs.machine.electromagnetic_thermal_control_hatch.temperature"),
                        Component.translatable("gtohjs.machine.electromagnetic_thermal_control_hatch.temperature_range",
                                ElectromagneticThermalControlHatchPartMachine.MAX_TEMPERATURE))
                .renderer {
                    ElectromagneticThermalControlRenderer(
                        GTValues.MV,
                        THERMAL_OVERLAY)
                }
                .register()
    }

    private fun findOrRegisterThermalMachine(): MachineDefinition {
        val existing = GTRegistries.MACHINES.get(THERMAL_MACHINE_ID)
        if (existing != null) return existing
        return MachineRegisterUtils.machine(
                        THERMAL_MACHINE_ID.getPath(), "电磁热力控制仓",
                        ::ElectromagneticThermalControlMachine)
                .langValue("Electromagnetic Thermal Control Hatch")
                .tier(GTValues.MV)
                .allRotation()
                .tips(
                        Component.translatable("gtohjs.machine.electromagnetic_thermal_control_hatch.temperature"),
                        Component.translatable("gtohjs.machine.electromagnetic_thermal_control.form_2")
                                .withStyle(ChatFormatting.YELLOW),
                        Component.translatable("gtohjs.machine.electromagnetic_thermal_control.target_range",
                                ElectromagneticThermalControlMachine.MAX_TEMPERATURE))
                .renderer {
                    ElectromagneticThermalControlRenderer(
                        GTValues.MV,
                        THERMAL_OVERLAY)
                }
                .register()
    }

    private fun findOrRegisterIntake(): MachineDefinition {
        val existing = GTRegistries.MACHINES.get(INTAKE_ID)
        if (existing != null) return existing
        return MachineRegisterUtils.machine(
                        INTAKE_ID.getPath(), "高级无限进气仓",
                        ::AdvancedInfiniteIntakeHatchPartMachine)
                .langValue("Advanced Infinite Intake Hatch")
                .tier(GTValues.MV)
                .allRotation()
                .abilities(PartAbility.IMPORT_FLUIDS)
                .tips(
                        Component.translatable("gtohjs.machine.advanced_infinite_intake.capacity"),
                        Component.translatable("gtohjs.machine.advanced_infinite_intake.rate"),
                        Component.translatable("gtohjs.machine.advanced_infinite_intake.standalone_output")
                                .withStyle(ChatFormatting.AQUA))
                .renderer { OverlayTieredMachineRenderer(GTValues.MV, INTAKE_OVERLAY) }
                .register()
    }

    private fun findOrRegisterUltimateIntake(): MachineDefinition {
        val existing = GTRegistries.MACHINES.get(ULTIMATE_INTAKE_ID)
        if (existing != null) return existing
        return MachineRegisterUtils.machine(
                        ULTIMATE_INTAKE_ID.getPath(), "终极无限进气仓",
                        ::UltimateInfiniteIntakeHatchPartMachine)
                .langValue("Ultimate Infinite Intake Hatch")
                .tier(GTValues.IV)
                .allRotation()
                .abilities(PartAbility.IMPORT_FLUIDS)
                .tips(
                        Component.translatable("gtohjs.machine.ultimate_infinite_intake.capacity"),
                        Component.translatable("gtohjs.machine.ultimate_infinite_intake.full"),
                        Component.translatable("gtohjs.machine.ultimate_infinite_intake.standalone_output")
                                .withStyle(ChatFormatting.AQUA))
                .renderer { OverlayTieredMachineRenderer(GTValues.IV, INTAKE_OVERLAY) }
                .register()
    }

    private fun validateIdentity(definition: MachineDefinition?, id: ResourceLocation) {
        if (definition == null || GTRegistries.MACHINES.get(id) !== definition) {
            throw IllegalStateException("Missing hatch registry entry: " + id)
        }
    }

    @JvmStatic
    fun validateLoaded() {
        val definitions = slot.requireRegistered()
        validateIdentity(definitions.thermalDefinition, THERMAL_ID)
        validateIdentity(definitions.thermalMachineDefinition, THERMAL_MACHINE_ID)
        validateIdentity(definitions.intakeDefinition, INTAKE_ID)
        validateIdentity(definitions.ultimateIntakeDefinition, ULTIMATE_INTAKE_ID)
    }

    @JvmStatic
    fun thermalDefinition(): MachineDefinition? = slot.definition?.thermalDefinition
    @JvmStatic
    fun thermalMachineDefinition(): MachineDefinition? = slot.definition?.thermalMachineDefinition
    @JvmStatic
    fun intakeDefinition(): MachineDefinition? = slot.definition?.intakeDefinition
    @JvmStatic
    fun ultimateIntakeDefinition(): MachineDefinition? = slot.definition?.ultimateIntakeDefinition
}
