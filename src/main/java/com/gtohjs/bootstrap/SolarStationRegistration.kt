package com.gtohjs.bootstrap

import com.gregtechceu.gtceu.GTCEu
import com.gregtechceu.gtceu.api.machine.MultiblockMachineDefinition
import com.gregtechceu.gtceu.api.machine.multiblock.PartAbility
import com.gregtechceu.gtceu.api.machine.multiblockpro.Structure
import com.gregtechceu.gtceu.api.machine.multiblockpro.Symbols
import com.gregtechceu.gtceu.api.pattern.Predicates
import com.gregtechceu.gtceu.api.registry.GTRegistries
import com.gregtechceu.gtceu.common.data.GTBlocks
import com.gregtechceu.gtceu.common.data.GTMaterials
import com.gtocore.api.machine.part.GTOPartAbility
import com.gtocore.common.data.GTOBlocks
import com.gtocore.config.GTORules
import com.gtocore.utils.register.MachineRegisterUtils
import com.gtohjs.machine.HyperdimensionalPatternResources
import com.gtohjs.machine.solar.SolarLayout
import com.gtohjs.machine.solar.SolarLinks
import com.gtohjs.machine.solar.SolarPanelPredicate
import com.gtohjs.machine.solar.SolarStationMachine
import net.minecraft.network.chat.Component
import net.minecraft.resources.ResourceLocation

internal object SolarStationRegistration {
    val id = ResourceLocation.parse("gtocore:large_solar_power_station")
    const val PANEL = "ad_astra:solar_panel"
    private val machine = RegistrationSlot<MultiblockMachineDefinition>("Large Solar Power Station")

    fun register() = machine.register {
        check(GTRegistries.MACHINES.get(id) == null) { "Large Solar Power Station ID already occupied" }
        // GT removes third-party block entity tickers on formation. Keep Ad Astra's
        // sunlight calculation running while the mixin redirects its generation.
        val panelEntity = Class.forName("earth.terrarium.adastra.common.blockentities.machines.SolarPanelBlockEntity",
                false, javaClass.classLoader).asSubclass(SolarLinks.Panel::class.java)
        Structure.addWhitelistBlockEntity(panelEntity)
        MachineRegisterUtils.multiblock(SolarLayout.PATTERN, "大型太阳能发电站", ::SolarStationMachine)
                .block(GTBlocks.CASING_STEEL_SOLID)
                .langValue("Large Solar Power Station")
                .nonYAxisRotation()
                .tips(Component.translatable("gtohjs.machine.large_solar_power_station.focus"),
                        Component.translatable("gtohjs.machine.large_solar_power_station.ports"))
                .structure(::structure)
                .workableCasingRenderer(GTCEu.id("block/casings/solid/machine_casing_solid_steel"),
                        GTCEu.id("block/multiblock/fusion_reactor"))
                .register()
                .also { it.setRenderXEIPreview(true) }
    }

    private fun structure(definition: MultiblockMachineDefinition): Structure {
        val panel = HyperdimensionalPatternResources.block(PANEL)
        val ports = Predicates.blocks(GTBlocks.CASING_STEEL_SOLID.get())
                .or(Predicates.abilities(PartAbility.IMPORT_FLUIDS, PartAbility.DUAL_INPUT, PartAbility.IMPORT_FLUIDS_1X,
                        PartAbility.IMPORT_FLUIDS_4X, PartAbility.IMPORT_FLUIDS_9X,
                        GTOPartAbility.STEAM_IMPORT_FLUIDS).setPreviewCount(1))
                .or(Predicates.abilities(PartAbility.EXPORT_FLUIDS, PartAbility.DUAL_OUTPUT, PartAbility.EXPORT_FLUIDS_1X,
                        PartAbility.EXPORT_FLUIDS_4X, PartAbility.EXPORT_FLUIDS_9X,
                        GTOPartAbility.STEAM_EXPORT_FLUIDS, PartAbility.PUMP_FLUID_HATCH).setPreviewCount(1))
                .or(Predicates.abilities(PartAbility.IMPORT_ITEMS, PartAbility.EXPORT_ITEMS,
                        GTOPartAbility.ITEMS_INPUT_BUS, GTOPartAbility.ITEMS_OUTPUT_BUS,
                        PartAbility.STEAM_IMPORT_ITEMS, PartAbility.STEAM_EXPORT_ITEMS))
                .or(Predicates.abilities(PartAbility.OUTPUT_ENERGY, PartAbility.OUTPUT_LASER,
                        PartAbility.SUBSTATION_OUTPUT_ENERGY).setPreviewCount(1))
        val symbols = Symbols.create()
                .where('~', Predicates.controller(definition))
                .wherePart('H', ports)
                .where('B', Predicates.blocks(GTBlocks.CASING_STEEL_SOLID.get()))
                .where('F', Predicates.frames(GTMaterials.Steel))
                .where('P', Predicates.blocks(GTBlocks.CASING_STEEL_PIPE.get()))
                .where('R', Predicates.blocks(GTOBlocks.SOLAR_HEAT_COLLECTOR_PIPE_CASING.get()))
                .where('#', Predicates.air())
        SolarPanelPredicate.bind(symbols, panel)
        return Structure.root(HyperdimensionalPatternResources.piece(SolarLayout.PATTERN)).symbols(symbols).build()
    }

    @JvmStatic
    fun steamPerTube(): Int = GTORules.STEAM_SOLAR_RATE.`ㅤࣦࣵࣥ`()

    fun validateLoaded() {
        val definition = machine.requireRegistered()
        check(GTRegistries.MACHINES.get(id) === definition && definition.getStructure() != null &&
                definition.isRenderXEIPreview() && SolarLayout.PANELS.size == SolarLayout.PANEL_COUNT) {
            "Invalid Large Solar Power Station registration"
        }
    }
}
