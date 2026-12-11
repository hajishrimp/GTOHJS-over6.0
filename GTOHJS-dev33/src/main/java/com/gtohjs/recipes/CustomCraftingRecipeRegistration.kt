package com.gtohjs.recipes

import com.gregtechceu.gtceu.api.GTValues
import com.gregtechceu.gtceu.api.data.chemical.material.stack.MaterialEntry
import com.gregtechceu.gtceu.api.data.tag.TagPrefix
import com.gregtechceu.gtceu.common.data.GTBlocks
import com.gregtechceu.gtceu.common.data.GTItems
import com.gregtechceu.gtceu.common.data.GTMachines
import com.gregtechceu.gtceu.common.data.GTMaterials
import com.gregtechceu.gtceu.data.recipe.CustomTags
import com.gregtechceu.gtceu.data.recipe.VanillaRecipeHelper
import com.gregtechceu.gtceu.data.recipe.builder.ShapedRecipeBuilder
import com.gtocore.common.data.GTOItems
import com.gtocore.common.data.GTOMachines
import com.gtocore.common.data.GTOMaterials
import com.gtohjs.GTOHJS
import com.gtohjs.util.ModLog.error
import com.gtohjs.util.ModLog.info
import net.minecraft.resources.ResourceLocation
import net.minecraft.server.MinecraftServer
import net.minecraft.world.item.Item
import net.minecraft.world.item.Items
import net.minecraft.world.item.crafting.Recipe
import net.minecraft.world.item.crafting.RecipeType
import net.minecraftforge.registries.ForgeRegistries
import kotlin.concurrent.Volatile

/** Adds the workbench recipe produced by the recipe editor draft. */
object CustomCraftingRecipeRegistration {
    @JvmField
    val INTEGRAL_BRONZE_FRAMEWORK_RECIPE_ID: ResourceLocation = GTOHJS.id("integral_bronze_framework")
    @JvmField
    val ONE_STOP_RARE_EARTH_PLANT_RECIPE_ID: ResourceLocation = GTOHJS.id("one_stop_rare_earth_processing_plant")
    @JvmField
    val UNIVERSAL_STEAM_FACTORY_RECIPE_ID: ResourceLocation = GTOHJS.id("universal_steam_factory")
    @JvmField
    val BASIC_ORE_PROCESSING_PLANT_RECIPE_ID: ResourceLocation = GTOHJS.id("basic_ore_processing_plant")
    @JvmField
    val LARGE_STEAM_PETAL_APOTHECARY_RECIPE_ID: ResourceLocation = GTOHJS.id("large_steam_petal_apothecary")
    @JvmField
    val ADVANCED_ALCHEMY_CAULDRON_RECIPE_ID: ResourceLocation = GTOHJS.id("advanced_alchemy_cauldron")
    @JvmField
    val ADVANCED_GENERATOR_ARRAY_RECIPE_ID: ResourceLocation = GTOHJS.id("advanced_generator_array")
    @JvmField
    val STEAM_ARRAY_RECIPE_ID: ResourceLocation = GTOHJS.id("steam_array")
    @JvmField
    val ADVANCED_STEAM_ARRAY_RECIPE_ID: ResourceLocation = GTOHJS.id("advanced_steam_array")
    @JvmField
    val FLUIX_MANA_POOL_RECIPE_ID: ResourceLocation = GTOHJS.id("fluix_mana_pool")
    @JvmField
    val LV_MACHINE_HULL_RECIPE_ID: ResourceLocation = GTOHJS.id("lv_machine_hull")
    @JvmField
    val MV_MACHINE_HULL_RECIPE_ID: ResourceLocation = GTOHJS.id("mv_machine_hull")
    @JvmField
    val HYPERDIMENSIONAL_FORGE_RECIPE_ID: ResourceLocation = GTOHJS.id("hyperdimensional_forge")
    @JvmField
    val HYPERDIMENSIONAL_STEAM_FURNACE_RECIPE_ID: ResourceLocation = GTOHJS.id("hyperdimensional_steam_furnace")
    @JvmField
    val FRAGMENT_WORLD_COLLECTION_MACHINE_RECIPE_ID: ResourceLocation = GTOHJS.id("fragment_world_collection_machine")
    @JvmField
    val LARGE_FRAGMENT_WORLD_COLLECTION_MACHINE_RECIPE_ID: ResourceLocation =
        GTOHJS.id("large_fragment_world_collection_machine")
    @JvmField
    val ULV_FRAGMENT_WORLD_COLLECTION_MACHINE_RECIPE_ID: ResourceLocation =
        GTOHJS.id("ulv_fragment_world_collection_machine")
    @JvmField
    val ME_SUPER_PATTERN_BUFFER_RECIPE_ID: ResourceLocation = GTOHJS.id("me_super_pattern_buffer")
    @JvmField
    val ME_SUPER_PATTERN_BUFFER_PROXY_RECIPE_ID: ResourceLocation = GTOHJS.id("me_super_pattern_buffer_proxy")
    @JvmField
    val ME_SUPER_WILDCARD_PATTERN_BUFFER_RECIPE_ID: ResourceLocation = GTOHJS.id("me_super_wildcard_pattern_buffer")
    @JvmField
    val ELECTROMAGNETIC_THERMAL_CONTROL_HATCH_RECIPE_ID: ResourceLocation =
        GTOHJS.id("electromagnetic_thermal_control_hatch")
    @JvmField
    val ADVANCED_INFINITE_INTAKE_HATCH_RECIPE_ID: ResourceLocation = GTOHJS.id("advanced_infinite_intake_hatch")
    @JvmField
    val ULTIMATE_INFINITE_INTAKE_HATCH_RECIPE_ID: ResourceLocation = GTOHJS.id("ultimate_infinite_intake_hatch")
    @JvmField
    val VACUUM_COVER_RECIPE_ID: ResourceLocation = GTOHJS.id("vacuum_cover")
    private val ALL_RAW_RECIPE_IDS: List<ResourceLocation> = java.util.List.of<ResourceLocation>(
        INTEGRAL_BRONZE_FRAMEWORK_RECIPE_ID,
        ONE_STOP_RARE_EARTH_PLANT_RECIPE_ID,
        UNIVERSAL_STEAM_FACTORY_RECIPE_ID,
        BASIC_ORE_PROCESSING_PLANT_RECIPE_ID,
        LARGE_STEAM_PETAL_APOTHECARY_RECIPE_ID,
        ADVANCED_ALCHEMY_CAULDRON_RECIPE_ID,
        ADVANCED_GENERATOR_ARRAY_RECIPE_ID,
        STEAM_ARRAY_RECIPE_ID,
        ADVANCED_STEAM_ARRAY_RECIPE_ID,
        FLUIX_MANA_POOL_RECIPE_ID,
        LV_MACHINE_HULL_RECIPE_ID,
        MV_MACHINE_HULL_RECIPE_ID,
        HYPERDIMENSIONAL_FORGE_RECIPE_ID,
        HYPERDIMENSIONAL_STEAM_FURNACE_RECIPE_ID,
        FRAGMENT_WORLD_COLLECTION_MACHINE_RECIPE_ID,
        LARGE_FRAGMENT_WORLD_COLLECTION_MACHINE_RECIPE_ID,
        ULV_FRAGMENT_WORLD_COLLECTION_MACHINE_RECIPE_ID,
        ME_SUPER_PATTERN_BUFFER_RECIPE_ID,
        ME_SUPER_PATTERN_BUFFER_PROXY_RECIPE_ID,
        ME_SUPER_WILDCARD_PATTERN_BUFFER_RECIPE_ID,
        ELECTROMAGNETIC_THERMAL_CONTROL_HATCH_RECIPE_ID,
        ADVANCED_INFINITE_INTAKE_HATCH_RECIPE_ID,
        ULTIMATE_INFINITE_INTAKE_HATCH_RECIPE_ID,
        VACUUM_COVER_RECIPE_ID
    )
    private val ALL_RECIPE_IDS: List<ResourceLocation> = ALL_RAW_RECIPE_IDS.stream()
        .map(::resolveShapedRecipeId)
        .toList()

    @Volatile
    private var state = State.NOT_STARTED

    @Volatile
    private var integralBronzeFrameworkOutput: Item? = null

    @Volatile
    private var oneStopPlantOutput: Item? = null

    @Volatile
    private var universalSteamFactoryOutput: Item? = null

    @Volatile
    private var basicOreProcessingPlantOutput: Item? = null

    @Volatile
    private var largeSteamPetalApothecaryOutput: Item? = null

    @Volatile
    private var advancedAlchemyCauldronOutput: Item? = null

    @Volatile
    private var advancedGeneratorArrayOutput: Item? = null

    @Volatile
    private var steamArrayOutput: Item? = null

    @Volatile
    private var advancedSteamArrayOutput: Item? = null

    @Volatile
    private var fluixManaPoolOutput: Item? = null

    @Volatile
    private var lvMachineHullOutput: Item? = null

    @Volatile
    private var mvMachineHullOutput: Item? = null

    @Volatile
    private var hyperdimensionalForgeOutput: Item? = null

    @Volatile
    private var hyperdimensionalSteamFurnaceOutput: Item? = null

    @Volatile
    private var fragmentWorldCollectionMachineOutput: Item? = null

    @Volatile
    private var largeFragmentWorldCollectionMachineOutput: Item? = null

    @Volatile
    private var ulvFragmentWorldCollectionMachineOutput: Item? = null

    @Volatile
    private var meSuperPatternBufferOutput: Item? = null

    @Volatile
    private var meSuperPatternBufferProxyOutput: Item? = null

    @Volatile
    private var meSuperWildcardPatternBufferOutput: Item? = null

    @Volatile
    private var electromagneticThermalControlHatchOutput: Item? = null

    @Volatile
    private var advancedInfiniteIntakeHatchOutput: Item? = null

    @Volatile
    private var ultimateInfiniteIntakeHatchOutput: Item? = null

    @Volatile
    private var vacuumCoverOutput: Item? = null

    /** Called from GTO's common recipe loading window. */
    @Synchronized
    @JvmStatic
    fun register() {
        if (state == State.REGISTERED || state == State.REGISTERING) {
            info("Skipping duplicate custom crafting recipe registration; state={}", state)
            return
        }
        state = State.REGISTERING
        try {
            val integralBronzeFramework = requiredItem("gtohjs:integral_bronze_framework")
            val oneStopPlant = requiredItem("gtocore:one_stop_rare_earth_processing_plant")
            val universalSteamFactory = requiredItem("gtocore:universal_steam_factory")
            val basicOreProcessingPlant = requiredItem("gtocore:basic_ore_processing_plant")
            val largeSteamPetalApothecary = requiredItem("gtocore:large_steam_petal_apothecary")
            val advancedAlchemyCauldron = requiredItem("gtocore:advanced_alchemy_cauldron")
            val alchemyCauldron = requiredItem("gtocore:alchemy_cauldron")
            val advancedGeneratorArray = requiredItem("gtocore:advanced_generator_array")
            val generatorArray = requiredItem("gtocore:generator_array")
            val steamArray = requiredItem("gtocore:steam_array")
            val advancedSteamArray = requiredItem("gtocore:advanced_steam_array")
            val fluixManaPool = requiredItem("botania:fluix_mana_pool")
            val interfaceBlock = requiredItem("ae2:interface")
            val lvMachineHull = requiredItem("gtceu:lv_machine_hull")
            val mvMachineHull = requiredItem("gtceu:mv_machine_hull")
            val lvMachineCasing = requiredItem("gtceu:lv_machine_casing")
            val mvMachineCasing = requiredItem("gtceu:mv_machine_casing")
            val hyperdimensionalForge = requiredItem("gtocore:hyperdimensional_forge")
            val airlock = requiredItem("ad_astra:airlock")
            val leapForwardBlastFurnace = requiredItem("gtocore:leap_forward_one_blast_furnace")
            val hyperdimensionalSteamFurnace = requiredItem("gtocore:hyperdimensional_steam_furnace")
            val precisionSteamMechanism = requiredItem("gtocore:precision_steam_mechanism")
            val largeSteamFurnace = requiredItem("gtocore:large_steam_furnace")
            val fragmentWorldCollectionMachine =
                requiredItem("gtocore:ulv_fragment_world_collection_machine")
            val largeFragmentWorldCollectionMachine =
                requiredItem("gtocore:large_fragment_world_collection_machine")
            val maxFieldGenerator = requiredItem("gtocore:max_field_generator")
            val maxSensor = requiredItem("gtocore:max_sensor")
            val maxMachineHull = requiredItem("gtceu:max_machine_hull")
            val meSuperPatternBuffer = requiredItem("gtocore:me_super_pattern_buffer")
            val meSuperPatternBufferProxy = requiredItem("gtocore:me_super_pattern_buffer_proxy")
            val meSuperWildcardPatternBuffer = requiredItem("gtocore:me_super_wildcard_pattern_buffer")
            val meExtendPatternBufferUltra = requiredItem("gtocore:me_extend_pattern_buffer_ultra")
            val meWildcardPatternBuffer = requiredItem("gtocore:me_wildcard_pattern_buffer")
            val electromagneticThermalControlHatch =
                requiredItem("gtocore:electromagnetic_thermal_control_hatch")
            val advancedInfiniteIntakeHatch =
                requiredItem("gtocore:advanced_infinite_intake_hatch")
            val ultimateInfiniteIntakeHatch =
                requiredItem("gtocore:ultimate_infinite_intake_hatch")
            val vacuumCover = requiredItem("gtohjs:vacuum_cover")

            VanillaRecipeHelper.addShapedRecipe(
                INTEGRAL_BRONZE_FRAMEWORK_RECIPE_ID,
                integralBronzeFramework,
                "ABA",
                "CDC",
                "ABA",
                'A', MaterialEntry(TagPrefix.plate, GTMaterials.Bronze),
                'B', MaterialEntry(TagPrefix.rod, GTMaterials.Bronze),
                'C', MaterialEntry(TagPrefix.pipeNormalFluid, GTMaterials.Bronze),
                'D', MaterialEntry(TagPrefix.gear, GTMaterials.Bronze)
            )

            VanillaRecipeHelper.addShapedRecipe(
                ONE_STOP_RARE_EARTH_PLANT_RECIPE_ID,
                oneStopPlant,
                "ABA",
                "CDC",
                "EEE",
                'A', MaterialEntry(TagPrefix.rodLong, GTMaterials.Titanium),
                'B', GTItems.ELECTRIC_MOTOR_EV.get(),
                'C', MaterialEntry(TagPrefix.cableGtQuadruple, GTMaterials.Nichrome),
                'D', MaterialEntry(TagPrefix.rotor, GTMaterials.Titanium),
                'E', MaterialEntry(TagPrefix.plateDouble, GTMaterials.Titanium)
            )

            VanillaRecipeHelper.addShapedRecipe(
                UNIVERSAL_STEAM_FACTORY_RECIPE_ID,
                universalSteamFactory,
                "ABA",
                "CDC",
                "EEE",
                'A', MaterialEntry(TagPrefix.rodLong, GTMaterials.Bronze),
                'B', MaterialEntry(TagPrefix.plate, GTMaterials.Bronze),
                'C', MaterialEntry(TagPrefix.pipeLargeFluid, GTMaterials.Bronze),
                'D', MaterialEntry(TagPrefix.gear, GTMaterials.Bronze),
                'E', MaterialEntry(TagPrefix.plateDouble, GTMaterials.Bronze)
            )

            VanillaRecipeHelper.addShapedRecipe(
                LARGE_STEAM_PETAL_APOTHECARY_RECIPE_ID,
                largeSteamPetalApothecary,
                "PLP",
                "LAL",
                "PLP",
                'P', MaterialEntry(TagPrefix.plate, GTMaterials.Bronze),
                'L', requiredItem("botania:livingrock"),
                'A', requiredItem("botania:apothecary_default")
            )

            VanillaRecipeHelper.addShapedRecipe(
                BASIC_ORE_PROCESSING_PLANT_RECIPE_ID,
                basicOreProcessingPlant,
                "MPM",
                "GFG",
                "MPM",
                'M', GTMachines.STEAM_MACERATOR.left().asItem(),
                'P', MaterialEntry(TagPrefix.pipeLargeFluid, GTMaterials.Bronze),
                'G', MaterialEntry(TagPrefix.gear, GTMaterials.Bronze),
                'F', MaterialEntry(TagPrefix.frameGt, GTMaterials.Bronze)
            )

            VanillaRecipeHelper.addShapedRecipe(
                ADVANCED_ALCHEMY_CAULDRON_RECIPE_ID,
                advancedAlchemyCauldron,
                "AAA",
                "ABA",
                "ACA",
                'A', MaterialEntry(TagPrefix.plate, GTMaterials.Steel),
                'B', alchemyCauldron,
                'C', CustomTags.LV_CIRCUITS
            )

            VanillaRecipeHelper.addShapedRecipe(
                ADVANCED_GENERATOR_ARRAY_RECIPE_ID,
                advancedGeneratorArray,
                "ABA",
                "BCB",
                "ABA",
                'A', MaterialEntry(TagPrefix.plate, GTMaterials.Steel),
                'B', CustomTags.LV_CIRCUITS,
                'C', generatorArray
            )

            VanillaRecipeHelper.addShapedRecipe(
                STEAM_ARRAY_RECIPE_ID,
                steamArray,
                "ABA",
                "BCB",
                "ABA",
                'A', MaterialEntry(TagPrefix.plate, GTMaterials.Bronze),
                'B', MaterialEntry(TagPrefix.pipeNormalFluid, GTMaterials.Bronze),
                'C', integralBronzeFramework
            )

            VanillaRecipeHelper.addShapedRecipe(
                ADVANCED_STEAM_ARRAY_RECIPE_ID,
                advancedSteamArray,
                "ABA",
                "BCB",
                "ABA",
                'A', MaterialEntry(TagPrefix.plate, GTMaterials.Steel),
                'B', MaterialEntry(TagPrefix.pipeLargeFluid, GTMaterials.Steel),
                'C', steamArray
            )

            VanillaRecipeHelper.addShapedRecipe(
                FLUIX_MANA_POOL_RECIPE_ID,
                fluixManaPool,
                "   ",
                "ABA",
                "AAA",
                'A', MaterialEntry(TagPrefix.block, GTOMaterials.Fluix),
                'B', interfaceBlock
            )

            VanillaRecipeHelper.addShapedRecipe(
                LV_MACHINE_HULL_RECIPE_ID,
                lvMachineHull,
                "AAA",
                "BCB",
                "   ",
                'A', MaterialEntry(TagPrefix.plate, GTMaterials.Steel),
                'B', MaterialEntry(TagPrefix.cableGtSingle, GTMaterials.Tin),
                'C', lvMachineCasing
            )

            VanillaRecipeHelper.addShapedRecipe(
                MV_MACHINE_HULL_RECIPE_ID,
                mvMachineHull,
                "AAA",
                "BCB",
                "   ",
                'A', MaterialEntry(TagPrefix.plate, GTMaterials.Aluminium),
                'B', MaterialEntry(TagPrefix.cableGtSingle, GTMaterials.Copper),
                'C', mvMachineCasing
            )

            VanillaRecipeHelper.addShapedRecipe(
                HYPERDIMENSIONAL_FORGE_RECIPE_ID,
                hyperdimensionalForge,
                "ABA",
                "BCB",
                "DDD",
                'A', MaterialEntry(TagPrefix.foil, GTMaterials.Steel),
                'B', airlock,
                'C', leapForwardBlastFurnace,
                'D', MaterialEntry(TagPrefix.ingot, GTMaterials.Steel)
            )

            VanillaRecipeHelper.addShapedRecipe(
                HYPERDIMENSIONAL_STEAM_FURNACE_RECIPE_ID,
                hyperdimensionalSteamFurnace,
                "ABA",
                "CDC",
                "EBE",
                'A', MaterialEntry(TagPrefix.rodLong, GTMaterials.Bronze),
                'B', precisionSteamMechanism,
                'C', integralBronzeFramework,
                'D', largeSteamFurnace,
                'E', MaterialEntry(TagPrefix.pipeHugeFluid, GTMaterials.Bronze)
            )

            VanillaRecipeHelper.addShapedRecipe(
                FRAGMENT_WORLD_COLLECTION_MACHINE_RECIPE_ID,
                fragmentWorldCollectionMachine,
                "WNW",
                "PCP",
                "XNX",
                'W', maxFieldGenerator,
                'N', CustomTags.MAX_CIRCUITS,
                'P', maxSensor,
                'C', maxMachineHull,
                'X', MaterialEntry(TagPrefix.cableGtSingle, GTOMaterials.CosmicNeutronium)
            )

            VanillaRecipeHelper.addShapedRecipe(
                LARGE_FRAGMENT_WORLD_COLLECTION_MACHINE_RECIPE_ID,
                largeFragmentWorldCollectionMachine,
                "ABA",
                "CDC",
                "EBE",
                'A', CustomTags.IV_CIRCUITS,
                'B', GTItems.FIELD_GENERATOR_EV.get(),
                'C', MaterialEntry(TagPrefix.plateDouble, GTMaterials.Titanium),
                'D', fragmentWorldCollectionMachine,
                'E', GTBlocks.CASING_TUNGSTENSTEEL_GEARBOX.get()
            )

            VanillaRecipeHelper.addShapedRecipe(
                ULV_FRAGMENT_WORLD_COLLECTION_MACHINE_RECIPE_ID,
                fragmentWorldCollectionMachine,
                "AAA",
                "ABA",
                "AAA",
                'A', Items.OAK_LOG,
                'B', Items.DIRT
            )

            VanillaRecipeHelper.addShapedRecipe(
                ME_SUPER_PATTERN_BUFFER_RECIPE_ID,
                meSuperPatternBuffer,
                " A ",
                " B ",
                "   ",
                'A', GTOItems.CELL_COMPONENT_64M.get(),
                'B', meExtendPatternBufferUltra
            )

            VanillaRecipeHelper.addShapedRecipe(
                ME_SUPER_PATTERN_BUFFER_PROXY_RECIPE_ID,
                meSuperPatternBufferProxy,
                "A  ",
                "   ",
                "   ",
                'A', meSuperPatternBuffer
            )

            VanillaRecipeHelper.addShapedRecipe(
                ME_SUPER_WILDCARD_PATTERN_BUFFER_RECIPE_ID,
                meSuperWildcardPatternBuffer,
                "AB ",
                "   ",
                "   ",
                'A', meWildcardPatternBuffer,
                'B', meSuperPatternBuffer
            )

            VanillaRecipeHelper.addShapedRecipe(
                ELECTROMAGNETIC_THERMAL_CONTROL_HATCH_RECIPE_ID,
                electromagneticThermalControlHatch,
                "   ",
                " A ",
                "   ",
                'A', GTOMachines.HEATER.asItem()
            )

            VanillaRecipeHelper.addShapedRecipe(
                ADVANCED_INFINITE_INTAKE_HATCH_RECIPE_ID,
                advancedInfiniteIntakeHatch,
                "ABA",
                "CDC",
                "AEA",
                'A', MaterialEntry(TagPrefix.pipeHugeFluid, GTMaterials.Aluminium),
                'B', GTOMachines.INFINITE_INTAKE_HATCH.asItem(),
                'C', GTOItems.AIR_VENT.get(),
                'D', GTMachines.FLUID_IMPORT_HATCH[GTValues.MV].asItem(),
                'E', MaterialEntry(TagPrefix.rotor, GTMaterials.Steel)
            )

            VanillaRecipeHelper.addShapedRecipe(
                ULTIMATE_INFINITE_INTAKE_HATCH_RECIPE_ID,
                ultimateInfiniteIntakeHatch,
                "ABA",
                "CDC",
                "AEA",
                'A', MaterialEntry(TagPrefix.pipeHugeFluid, GTMaterials.TungstenSteel),
                'B', advancedInfiniteIntakeHatch,
                'C', GTOItems.AIR_VENT.get(),
                'D', GTMachines.FLUID_IMPORT_HATCH[GTValues.IV].asItem(),
                'E', MaterialEntry(TagPrefix.rotor, GTMaterials.TungstenSteel)
            )

            VanillaRecipeHelper.addShapedRecipe(
                VACUUM_COVER_RECIPE_ID,
                vacuumCover,
                "ABA",
                "BCB",
                "ABA",
                'A', MaterialEntry(TagPrefix.pipeLargeFluid, GTMaterials.Steel),
                'B', MaterialEntry(TagPrefix.plate, GTMaterials.Iron),
                'C', requiredItem("gtocore:hp_steam_vacuum_pump")
            )

            integralBronzeFrameworkOutput = integralBronzeFramework
            oneStopPlantOutput = oneStopPlant
            universalSteamFactoryOutput = universalSteamFactory
            basicOreProcessingPlantOutput = basicOreProcessingPlant
            largeSteamPetalApothecaryOutput = largeSteamPetalApothecary
            advancedAlchemyCauldronOutput = advancedAlchemyCauldron
            advancedGeneratorArrayOutput = advancedGeneratorArray
            steamArrayOutput = steamArray
            advancedSteamArrayOutput = advancedSteamArray
            fluixManaPoolOutput = fluixManaPool
            lvMachineHullOutput = lvMachineHull
            mvMachineHullOutput = mvMachineHull
            hyperdimensionalForgeOutput = hyperdimensionalForge
            hyperdimensionalSteamFurnaceOutput = hyperdimensionalSteamFurnace
            fragmentWorldCollectionMachineOutput = fragmentWorldCollectionMachine
            largeFragmentWorldCollectionMachineOutput = largeFragmentWorldCollectionMachine
            ulvFragmentWorldCollectionMachineOutput = fragmentWorldCollectionMachine
            meSuperPatternBufferOutput = meSuperPatternBuffer
            meSuperPatternBufferProxyOutput = meSuperPatternBufferProxy
            meSuperWildcardPatternBufferOutput = meSuperWildcardPatternBuffer
            electromagneticThermalControlHatchOutput = electromagneticThermalControlHatch
            advancedInfiniteIntakeHatchOutput = advancedInfiniteIntakeHatch
            ultimateInfiniteIntakeHatchOutput = ultimateInfiniteIntakeHatch
            vacuumCoverOutput = vacuumCover
            state = State.REGISTERED
            info(
                "Registered {} GTOHJS crafting recipes; rawIds={}, finalIds={}, outputs={}",
                ALL_RECIPE_IDS.size, ALL_RAW_RECIPE_IDS, ALL_RECIPE_IDS, expectedOutputs()
            )
        } catch (error: Exception) {
            state = State.FAILED
            clearOutputs()
            error("Custom crafting recipe registration failed", error)
        }
    }

    /** Raw IDs exposed to the shared method-mode recipe catalog before registration. */
    @JvmStatic
    fun rawRecipeIds(): List<ResourceLocation> {
        return ALL_RAW_RECIPE_IDS
    }

    private fun requiredItem(rawId: String): Item {
        val expectedId = ResourceLocation.tryParse(rawId)
        requireNotNull(expectedId) { "Invalid crafting item id: " + rawId }
        val item = ForgeRegistries.ITEMS.getValue(expectedId)
        val actualId = if (item == null) null else ForgeRegistries.ITEMS.getKey(item)
        check(!(item == null || item === Items.AIR || (expectedId != actualId))) { "Missing or mismatched crafting item: expected=" + expectedId + ", actual=" + actualId }
        return item
    }

    private fun resolveShapedRecipeId(rawId: ResourceLocation): ResourceLocation {
        return ShapedRecipeBuilder(rawId).getId()
    }

    private fun clearOutputs() {
        integralBronzeFrameworkOutput = null
        oneStopPlantOutput = null
        universalSteamFactoryOutput = null
        basicOreProcessingPlantOutput = null
        largeSteamPetalApothecaryOutput = null
        advancedAlchemyCauldronOutput = null
        advancedGeneratorArrayOutput = null
        steamArrayOutput = null
        advancedSteamArrayOutput = null
        fluixManaPoolOutput = null
        lvMachineHullOutput = null
        mvMachineHullOutput = null
        hyperdimensionalForgeOutput = null
        hyperdimensionalSteamFurnaceOutput = null
        fragmentWorldCollectionMachineOutput = null
        largeFragmentWorldCollectionMachineOutput = null
        ulvFragmentWorldCollectionMachineOutput = null
        meSuperPatternBufferOutput = null
        meSuperPatternBufferProxyOutput = null
        meSuperWildcardPatternBufferOutput = null
        electromagneticThermalControlHatchOutput = null
        advancedInfiniteIntakeHatchOutput = null
        ultimateInfiniteIntakeHatchOutput = null
        vacuumCoverOutput = null
    }

    /** Verifies registration state before the final RecipeManager is available. */
    @Synchronized
    @JvmStatic
    fun validateLoaded() {
        check(
            !(state != State.REGISTERED || integralBronzeFrameworkOutput == null || integralBronzeFrameworkOutput === Items.AIR || oneStopPlantOutput == null || oneStopPlantOutput === Items.AIR || universalSteamFactoryOutput == null || universalSteamFactoryOutput === Items.AIR || basicOreProcessingPlantOutput == null || basicOreProcessingPlantOutput === Items.AIR || largeSteamPetalApothecaryOutput == null || largeSteamPetalApothecaryOutput === Items.AIR || advancedAlchemyCauldronOutput == null || advancedAlchemyCauldronOutput === Items.AIR || advancedGeneratorArrayOutput == null || advancedGeneratorArrayOutput === Items.AIR || steamArrayOutput == null || steamArrayOutput === Items.AIR || advancedSteamArrayOutput == null || advancedSteamArrayOutput === Items.AIR || fluixManaPoolOutput == null || fluixManaPoolOutput === Items.AIR || lvMachineHullOutput == null || lvMachineHullOutput === Items.AIR || mvMachineHullOutput == null || mvMachineHullOutput === Items.AIR || hyperdimensionalForgeOutput == null || hyperdimensionalForgeOutput === Items.AIR || hyperdimensionalSteamFurnaceOutput == null || hyperdimensionalSteamFurnaceOutput === Items.AIR || fragmentWorldCollectionMachineOutput == null || fragmentWorldCollectionMachineOutput === Items.AIR || largeFragmentWorldCollectionMachineOutput == null || largeFragmentWorldCollectionMachineOutput === Items.AIR || ulvFragmentWorldCollectionMachineOutput == null || ulvFragmentWorldCollectionMachineOutput === Items.AIR || meSuperPatternBufferOutput == null || meSuperPatternBufferOutput === Items.AIR || meSuperPatternBufferProxyOutput == null || meSuperPatternBufferProxyOutput === Items.AIR || meSuperWildcardPatternBufferOutput == null || meSuperWildcardPatternBufferOutput === Items.AIR || electromagneticThermalControlHatchOutput == null || electromagneticThermalControlHatchOutput === Items.AIR || advancedInfiniteIntakeHatchOutput == null || advancedInfiniteIntakeHatchOutput === Items.AIR || ultimateInfiniteIntakeHatchOutput == null || ultimateInfiniteIntakeHatchOutput === Items.AIR || vacuumCoverOutput == null || vacuumCoverOutput === Items.AIR)
        ) { "Custom crafting recipes were not registered; state=" + state }
        info(
            "Validated crafting registration {}; rawIds={}, finalIds={}",
            state, ALL_RAW_RECIPE_IDS, ALL_RECIPE_IDS
        )
    }

    /** Verifies every final shaped-recipe ID after GTO's datapack cache is active. */
    @JvmStatic
    fun validateServerRecipes(server: MinecraftServer) {
        val expectedOutputs = expectedOutputs()
        val missing = ArrayList<ResourceLocation>()
        val invalid: MutableList<String?> = ArrayList<String?>()
        expectedOutputs.forEach { (id: ResourceLocation?, expectedOutput: Item?) ->
            val recipe: Recipe<*>? = server.getRecipeManager().byKey(id!!).orElse(null)
            if (recipe == null) {
                missing.add(id)
                return@forEach
            }
            val actualOutput = recipe.getResultItem(server.registryAccess()).getItem()
            if (recipe.getType() !== RecipeType.CRAFTING || actualOutput !== expectedOutput) {
                invalid.add(
                    id.toString() + "{type=" + recipe.getType() + ", output=" +
                            ForgeRegistries.ITEMS.getKey(actualOutput) + "}"
                )
            }
        }
        check(!(!missing.isEmpty() || !invalid.isEmpty())) { "Invalid final crafting recipes: missing=" + missing + ", invalid=" + invalid }
        info("Validated {} GTOHJS crafting recipes in final RecipeManager", expectedOutputs.size)
    }

    @Synchronized
    private fun expectedOutputs(): MutableMap<ResourceLocation?, Item?> {
        check(state == State.REGISTERED) { "Crafting outputs are unavailable; state=" + state }
        val outputs: MutableMap<ResourceLocation?, Item?> = LinkedHashMap<ResourceLocation?, Item?>()
        outputs.put(resolveShapedRecipeId(INTEGRAL_BRONZE_FRAMEWORK_RECIPE_ID), integralBronzeFrameworkOutput)
        outputs.put(resolveShapedRecipeId(ONE_STOP_RARE_EARTH_PLANT_RECIPE_ID), oneStopPlantOutput)
        outputs.put(resolveShapedRecipeId(UNIVERSAL_STEAM_FACTORY_RECIPE_ID), universalSteamFactoryOutput)
        outputs.put(resolveShapedRecipeId(BASIC_ORE_PROCESSING_PLANT_RECIPE_ID), basicOreProcessingPlantOutput)
        outputs.put(resolveShapedRecipeId(LARGE_STEAM_PETAL_APOTHECARY_RECIPE_ID), largeSteamPetalApothecaryOutput)
        outputs.put(resolveShapedRecipeId(ADVANCED_ALCHEMY_CAULDRON_RECIPE_ID), advancedAlchemyCauldronOutput)
        outputs.put(resolveShapedRecipeId(ADVANCED_GENERATOR_ARRAY_RECIPE_ID), advancedGeneratorArrayOutput)
        outputs.put(resolveShapedRecipeId(STEAM_ARRAY_RECIPE_ID), steamArrayOutput)
        outputs.put(resolveShapedRecipeId(ADVANCED_STEAM_ARRAY_RECIPE_ID), advancedSteamArrayOutput)
        outputs.put(resolveShapedRecipeId(FLUIX_MANA_POOL_RECIPE_ID), fluixManaPoolOutput)
        outputs.put(resolveShapedRecipeId(LV_MACHINE_HULL_RECIPE_ID), lvMachineHullOutput)
        outputs.put(resolveShapedRecipeId(MV_MACHINE_HULL_RECIPE_ID), mvMachineHullOutput)
        outputs.put(resolveShapedRecipeId(HYPERDIMENSIONAL_FORGE_RECIPE_ID), hyperdimensionalForgeOutput)
        outputs.put(
            resolveShapedRecipeId(HYPERDIMENSIONAL_STEAM_FURNACE_RECIPE_ID),
            hyperdimensionalSteamFurnaceOutput
        )
        outputs.put(
            resolveShapedRecipeId(FRAGMENT_WORLD_COLLECTION_MACHINE_RECIPE_ID),
            fragmentWorldCollectionMachineOutput
        )
        outputs.put(
            resolveShapedRecipeId(LARGE_FRAGMENT_WORLD_COLLECTION_MACHINE_RECIPE_ID),
            largeFragmentWorldCollectionMachineOutput
        )
        outputs.put(
            resolveShapedRecipeId(ULV_FRAGMENT_WORLD_COLLECTION_MACHINE_RECIPE_ID),
            ulvFragmentWorldCollectionMachineOutput
        )
        outputs.put(resolveShapedRecipeId(ME_SUPER_PATTERN_BUFFER_RECIPE_ID), meSuperPatternBufferOutput)
        outputs.put(
            resolveShapedRecipeId(ME_SUPER_PATTERN_BUFFER_PROXY_RECIPE_ID),
            meSuperPatternBufferProxyOutput
        )
        outputs.put(
            resolveShapedRecipeId(ME_SUPER_WILDCARD_PATTERN_BUFFER_RECIPE_ID),
            meSuperWildcardPatternBufferOutput
        )
        outputs.put(
            resolveShapedRecipeId(ELECTROMAGNETIC_THERMAL_CONTROL_HATCH_RECIPE_ID),
            electromagneticThermalControlHatchOutput
        )
        outputs.put(
            resolveShapedRecipeId(ADVANCED_INFINITE_INTAKE_HATCH_RECIPE_ID),
            advancedInfiniteIntakeHatchOutput
        )
        outputs.put(
            resolveShapedRecipeId(ULTIMATE_INFINITE_INTAKE_HATCH_RECIPE_ID),
            ultimateInfiniteIntakeHatchOutput
        )
        outputs.put(resolveShapedRecipeId(VACUUM_COVER_RECIPE_ID), vacuumCoverOutput)
        return outputs
    }

    @JvmStatic
    fun state(): State {
        return state
    }

    enum class State {
        NOT_STARTED,
        REGISTERING,
        REGISTERED,
        FAILED
    }
}
