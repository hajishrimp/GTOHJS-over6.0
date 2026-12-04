package com.gtohjs.bootstrap

import com.gregtechceu.gtceu.GTCEu
import com.gregtechceu.gtceu.api.machine.MultiblockMachineDefinition
import com.gregtechceu.gtceu.api.machine.multiblock.PartAbility
import com.gregtechceu.gtceu.api.machine.multiblockpro.Piece
import com.gregtechceu.gtceu.api.machine.multiblockpro.Structure
import com.gregtechceu.gtceu.api.machine.multiblockpro.Symbols
import com.gregtechceu.gtceu.api.pattern.Predicates
import com.gregtechceu.gtceu.api.pattern.util.RelativeDirection.FRONT
import com.gregtechceu.gtceu.api.pattern.util.RelativeDirection.LEFT
import com.gregtechceu.gtceu.api.pattern.util.RelativeDirection.UP
import com.gregtechceu.gtceu.api.registry.GTRegistries
import com.gtocore.api.machine.part.GTOPartAbility
import com.gtocore.common.data.GTOBlocks
import com.gtocore.utils.register.MachineRegisterUtils
import com.gtohjs.machine.HyperdimensionalPatternResources
import com.gtohjs.machine.ManaConverterMachine
import com.gtohjs.util.ModLog
import net.minecraft.network.chat.Component
import net.minecraft.resources.ResourceLocation

/** Registers the user's unmodified 3 x 3 x 3 shell in the existing native window. */
object ManaConverterRegistration {
    @JvmField
    val ID: ResourceLocation = ResourceLocation.parse("gtocore:mana_converter")
    private var definition: MultiblockMachineDefinition? = null

    @JvmStatic
    @Synchronized
    fun register() {
        if (definition != null) return
        if (GTRegistries.MACHINES.get(ID) != null) {
            throw IllegalStateException("Mana converter registry ID is already occupied: " + ID)
        }
        definition = MachineRegisterUtils.multiblock(
                        "mana_converter", "魔力转换器", ::ManaConverterMachine)
                .block(GTOBlocks.MANASTEEL_CASING)
                .langValue("Mana Converter")
                .nonYAxisRotation()
                .tips(Component.translatable("gtohjs.mana_converter.tooltip.ratio"),
                        Component.translatable("gtohjs.mana_converter.tooltip.hatches"),
                        Component.translatable("gtohjs.mana_converter.tooltip.casing"))
                .structure { machine ->
                    val body = Piece.start(LEFT, UP, FRONT)
                        // Aisles run from the rear towards the north-facing controller;
                        // rows are bottom-to-top, matching the supplied Litematic.
                        .aisle("CCC", "GGG", "CCC")
                        .aisle("CCC", "G G", "CCC")
                        .aisle("CSC", "GGG", "CCC")
                        .build()
                    val symbols = Symbols.create()
                        .where('S', Predicates.controller(machine))
                        .wherePart('C', Predicates.blocks(GTOBlocks.MANASTEEL_CASING.get())
                                .setMinGlobalLimited(8)
                                .or(Predicates.abilities(PartAbility.INPUT_ENERGY).setPreviewCount(1))
                                .or(Predicates.abilities(PartAbility.OUTPUT_ENERGY).setPreviewCount(1))
                                .or(Predicates.abilities(GTOPartAbility.INPUT_MANA).setPreviewCount(1))
                                .or(Predicates.abilities(GTOPartAbility.OUTPUT_MANA).setPreviewCount(1)))
                        .where('G', Predicates.blocks(HyperdimensionalPatternResources.block("botania:mana_glass")))
                        .where(' ', Predicates.air())
                    Structure.root(body).symbols(symbols).build()
                }
                .workableCasingRenderer(ResourceLocation.parse("gtocore:block/casings/manasteel_casing"),
                        GTCEu.id("block/multiblock/gcym/large_chemical_bath"))
                .register()
                .also { it.setRenderXEIPreview(true) }
        ModLog.info("Registered {}; structure=3x3x3, casingMinimum=8, conversion=2EU:1Mana", ID)
    }

    @JvmStatic
    fun validateLoaded() {
        val definition = definition
        if (definition == null || GTRegistries.MACHINES.get(ID) !== definition ||
                !definition.hasStructure() || definition.getStructure() == null ||
                definition.getRenderer() == null ||
                !definition.isRenderXEIPreview()) {
            throw IllegalStateException("Mana converter registration/pattern/preview is incomplete")
        }
    }
}
