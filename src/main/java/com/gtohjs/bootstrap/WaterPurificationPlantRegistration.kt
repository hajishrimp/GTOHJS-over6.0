package com.gtohjs.bootstrap

import com.gregtechceu.gtceu.GTCEu
import com.gregtechceu.gtceu.api.gui.GuiTextures
import com.gregtechceu.gtceu.api.machine.MultiblockMachineDefinition
import com.gregtechceu.gtceu.api.machine.multiblock.PartAbility
import com.gregtechceu.gtceu.api.machine.multiblockpro.Structure
import com.gregtechceu.gtceu.api.machine.multiblockpro.Symbols
import com.gregtechceu.gtceu.api.pattern.Predicates
import com.gregtechceu.gtceu.api.recipe.handler.IO
import com.gregtechceu.gtceu.api.registry.GTRegistries
import com.gregtechceu.gtceu.common.data.GTBlocks
import com.gregtechceu.gtceu.common.data.GTRecipeTypes
import com.gregtechceu.gtceu.common.data.GTSoundEntries
import com.gtocore.api.machine.part.GTOPartAbility
import com.gtocore.common.data.GTOBlocks
import com.gtocore.utils.register.MachineRegisterUtils
import com.gtohjs.block.GTOHJSBlocks
import com.gtohjs.machine.HyperdimensionalPatternResources
import com.gtolib.api.machine.multiblock.CrossRecipeMultiblockMachine
import com.gtolib.api.recipe.RecipeType
import com.gtolib.utils.register.RecipeTypeRegisterUtils
import com.lowdragmc.lowdraglib.gui.texture.ProgressTexture.FillDirection.LEFT_TO_RIGHT
import net.minecraft.network.chat.Component
import net.minecraft.resources.ResourceLocation
import net.minecraft.world.level.block.Blocks

internal object WaterPurificationPlantRegistration {
    private const val PATTERN = "water_purification_plant"
    private const val MACHINE_PATH = "ev_water_purification_plant"
    private const val TYPE_PATH = "water_purification_shortcuts"
    val machineId: ResourceLocation = ResourceLocation.parse("gtocore:$MACHINE_PATH")
    private val machine = RegistrationSlot<MultiblockMachineDefinition>("Water Purification Plant")
    private val type = RegistrationSlot<RecipeType>("Water Purification Shortcuts")
    val recipeType: RecipeType get() = type.requireRegistered()

    fun registerType() = type.register {
        check(GTRegistries.RECIPE_TYPES.get(GTCEu.id(TYPE_PATH)) == null) {
            "Recipe type ID already occupied: $TYPE_PATH"
        }
        RecipeTypeRegisterUtils.register(TYPE_PATH, "净化水处理", GTRecipeTypes.MULTIBLOCK).apply {
            setEUIO(IO.IN)
            setMaxIOSize(10, 1, 3, 2)
            setProgressBar(GuiTextures.PROGRESS_BAR_BATH, LEFT_TO_RIGHT)
            setSound(GTSoundEntries.CHEMICAL)
        }
    }

    fun register() = machine.register {
        check(GTRegistries.MACHINES.get(machineId) == null) { "Machine ID already occupied: $machineId" }
        MachineRegisterUtils.multiblock(MACHINE_PATH, "一站式净化水处理厂", CrossRecipeMultiblockMachine::createHatchParallel)
                .apply {
                    langValue("All-in-One Water Treatment Plant")
                    nonYAxisRotation()
                    parallelizableTooltips()
                    recipeTypes(recipeType)
                    tips(Component.translatableWithFallback("gtohjs.machine.ev_water_purification_plant.service",
                            "需要一个维护仓，可安装一个并行仓和一个线程仓。"))
                    block(GTBlocks.CASING_STAINLESS_CLEAN)
                }
                .structure(::structure)
                .workableCasingRenderer(GTCEu.id("block/casings/solid/machine_casing_clean_stainless_steel"),
                        GTCEu.id("block/multiblock/fusion_reactor"))
                .register()
    }

    private fun structure(definition: MultiblockMachineDefinition): Structure {
        val service = Predicates.blocks(GTBlocks.CASING_STAINLESS_CLEAN.get())
                .or(Predicates.abilities(PartAbility.INPUT_ENERGY, PartAbility.INPUT_LASER)
                        .setMinGlobalLimited(1).setPreviewCount(1))
                .or(Predicates.abilities(PartAbility.IMPORT_FLUIDS).setMinGlobalLimited(1).setPreviewCount(1))
                .or(Predicates.abilities(PartAbility.EXPORT_FLUIDS).setMinGlobalLimited(1).setPreviewCount(1))
                .or(Predicates.abilities(PartAbility.IMPORT_ITEMS).setPreviewCount(1))
                .or(Predicates.abilities(PartAbility.EXPORT_ITEMS).setPreviewCount(1))
                .or(Predicates.abilities(PartAbility.PARALLEL_HATCH).setMaxGlobalLimited(1).setPreviewCount(1))
                .or(Predicates.abilities(GTOPartAbility.THREAD_HATCH).setMaxGlobalLimited(1).setPreviewCount(1))
                .or(Predicates.abilities(PartAbility.MAINTENANCE).setExactLimit(1).setPreviewCount(1))
        val symbols = Symbols.create()
                .where('~', Predicates.controller(definition))
                .where('H', service)
                .where('F', Predicates.blocks(GTOHJSBlocks.LIQUID_STERILIZING_FILTER_CASING.get()))
                .where('S', Predicates.blocks(GTOBlocks.STERILE_WATER_PLANT_CASING.get()))
                .where('G', Predicates.blocks(GTBlocks.CLEANROOM_GLASS.get()))
                .where('Q', Predicates.blocks(GTBlocks.CASING_STEEL_PIPE.get()))
                .where('R', Predicates.blocks(GTBlocks.FILTER_CASING.get()))
                .where('B', Predicates.blocks(HyperdimensionalPatternResources.block("gtceu:blue_large_metal_sheet")))
                .where('L', Predicates.blocks(HyperdimensionalPatternResources.block("gtceu:light_blue_large_metal_sheet")))
                .where('P', Predicates.blocks(HyperdimensionalPatternResources.block("gtceu:plascrete")))
                .where('T', Predicates.blocks(Blocks.LIGHT_BLUE_STAINED_GLASS))
        return Structure.root(HyperdimensionalPatternResources.piece(PATTERN)).symbols(symbols).build()
    }

    fun validateLoaded() {
        val definition = machine.requireRegistered()
        check(GTRegistries.RECIPE_TYPES.get(GTCEu.id(TYPE_PATH)) === recipeType &&
                GTRegistries.MACHINES.get(machineId) === definition &&
                definition.getRecipeTypes().single() === recipeType &&
                definition.getStructure() != null) {
            "Invalid Water Purification Plant registration"
        }
        check(HyperdimensionalPatternResources.countSymbol(PATTERN, '~') == 1 &&
                HyperdimensionalPatternResources.countSymbol(PATTERN, 'H') == 24 &&
                HyperdimensionalPatternResources.countSymbol(PATTERN, 'F') == 248) {
            "Water Purification Plant blueprint has changed"
        }
    }
}
