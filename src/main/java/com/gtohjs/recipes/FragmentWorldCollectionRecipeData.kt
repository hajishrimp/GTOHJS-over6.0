package com.gtohjs.recipes

import com.gregtechceu.gtceu.api.data.chemical.material.Material
import com.gregtechceu.gtceu.api.data.tag.TagPrefix
import com.gregtechceu.gtceu.api.recipe.content.Chance
import com.gregtechceu.gtceu.common.data.GTBlocks
import com.gregtechceu.gtceu.common.data.GTMaterials
import com.gtocore.common.data.GTOItems
import com.gtocore.common.data.GTOMaterials
import com.gtohjs.GTOHJS
import com.gtohjs.item.GTOHJSItems
import com.gtolib.api.recipe.RecipeBuilder
import net.minecraft.resources.ResourceKey
import net.minecraft.resources.ResourceLocation
import net.minecraft.world.item.ItemStack
import net.minecraft.world.item.Items
import net.minecraft.world.level.Level
import net.minecraft.world.level.material.Fluids
import net.minecraftforge.fluids.FluidStack
import net.minecraftforge.registries.ForgeRegistries


/** Exact GTL fragment-world recipe data translated to GTO registry objects. */
internal object FragmentWorldCollectionRecipeData {
    const val WORLD_RECIPE_COUNT = 15
    const val ORE_RECIPE_COUNT = 101
    const val FLUID_RECIPE_COUNT = 130
    const val SPECIAL_RECIPE_COUNT = 7
    const val DAMASCUS_RECIPE_COUNT = 1
    const val TOTAL_RECIPE_COUNT = WORLD_RECIPE_COUNT + ORE_RECIPE_COUNT +
            FLUID_RECIPE_COUNT + SPECIAL_RECIPE_COUNT + DAMASCUS_RECIPE_COUNT

    private val DIMENSION_COUNTS = arrayOf(
            intArrayOf(22, 6), intArrayOf(12, 2), intArrayOf(6, 0), intArrayOf(8, 0),
            intArrayOf(4, 2), intArrayOf(3, 1), intArrayOf(3, 1), intArrayOf(2, 1),
            intArrayOf(4, 4), intArrayOf(4, 1), intArrayOf(5, 1), intArrayOf(5, 1),
            intArrayOf(3, 2), intArrayOf(4, 3), intArrayOf(9, 0), intArrayOf(7, 1)
    )

    private val DIMENSION_LAYOUT = arrayOf(
            intArrayOf(0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21,
                    0, 1, 2, 3, 4, 5),
            intArrayOf(22, 7, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 6, 7),
            intArrayOf(33, 14, 34, 35, 36, 37),
            intArrayOf(39, 38, 24, 23, 27, 32, 40, 26),
            intArrayOf(41, 35, 22, 42, 8, 9),
            intArrayOf(36, 34, 43, 10),
            intArrayOf(44, 32, 45, 11),
            intArrayOf(46, 10, 12),
            intArrayOf(27, 26, 22, 47, 13, 14, 15, 16),
            intArrayOf(48, 33, 44, 32, 17),
            intArrayOf(39, 38, 35, 32, 49, 18),
            intArrayOf(41, 33, 40, 10, 42, 19),
            intArrayOf(36, 44, 43, 20, 21),
            intArrayOf(23, 49, 45, 42, 22, 23, 24),
            intArrayOf(23, 32, 26, 48, 22, 36, 34, 46, 47),
            intArrayOf(41, 39, 27, 33, 34, 32, 43, 25)
    )

    private val ORE_TEMPLATES = arrayOf(
            arrayOf(GTMaterials.Goethite, GTMaterials.YellowLimonite, GTMaterials.Hematite, GTMaterials.Malachite),
            arrayOf(GTMaterials.Soapstone, GTMaterials.Talc, GTMaterials.GlauconiteSand, GTMaterials.Pentlandite),
            arrayOf(GTMaterials.Grossular, GTMaterials.Spessartine, GTMaterials.Pyrolusite, GTMaterials.Tantalite),
            arrayOf(GTMaterials.Chalcopyrite, GTMaterials.Zeolite, GTMaterials.Cassiterite, GTMaterials.Realgar),
            arrayOf(GTMaterials.Chalcopyrite, GTMaterials.Iron, GTMaterials.Pyrite, GTMaterials.Copper),
            arrayOf(GTMaterials.Galena, GTMaterials.Silver, GTMaterials.Lead, GTMaterials.Lead),
            arrayOf(GTMaterials.Tin, GTMaterials.Tin, GTMaterials.Cassiterite, GTMaterials.Cassiterite),
            arrayOf(GTMaterials.Redstone, GTMaterials.Ruby, GTMaterials.Cinnabar, GTMaterials.Cinnabar),
            arrayOf(GTMaterials.Apatite, GTMaterials.Apatite, GTMaterials.TricalciumPhosphate,
                    GTMaterials.TricalciumPhosphate),
            arrayOf(GTMaterials.Graphite, GTMaterials.Diamond, GTMaterials.Coal, GTMaterials.Coal),
            arrayOf(GTMaterials.Garnierite, GTMaterials.Nickel, GTMaterials.Cobaltite, GTMaterials.Pentlandite),
            arrayOf(GTMaterials.Bentonite, GTMaterials.Magnetite, GTMaterials.Olivine, GTMaterials.GlauconiteSand),
            arrayOf(GTMaterials.Almandine, GTMaterials.Pyrope, GTMaterials.Sapphire, GTMaterials.GreenSapphire),
            arrayOf(GTMaterials.Coal, GTMaterials.Coal, GTMaterials.Coal, GTMaterials.Coal),
            arrayOf(GTMaterials.Magnetite, GTMaterials.VanadiumMagnetite, GTMaterials.Gold, GTMaterials.Gold),
            arrayOf(GTMaterials.Lazurite, GTMaterials.Sodalite, GTMaterials.Lapis, GTMaterials.Calcite),
            arrayOf(GTMaterials.Kyanite, GTMaterials.Mica, GTMaterials.Pollucite, GTMaterials.Pollucite),
            arrayOf(GTMaterials.GarnetRed, GTMaterials.GarnetYellow, GTMaterials.Amethyst, GTMaterials.Opal),
            arrayOf(GTMaterials.BasalticMineralSand, GTMaterials.GraniticMineralSand, GTMaterials.FullersEarth,
                    GTMaterials.Gypsum),
            arrayOf(GTMaterials.RockSalt, GTMaterials.Salt, GTMaterials.Lepidolite, GTMaterials.Spodumene),
            arrayOf(GTMaterials.CassiteriteSand, GTMaterials.GarnetSand, GTMaterials.Asbestos, GTMaterials.Diatomite),
            arrayOf(GTMaterials.Oilsands, GTMaterials.Oilsands, GTMaterials.Oilsands, GTMaterials.Oilsands),
            arrayOf(GTMaterials.Bastnasite, GTMaterials.Bastnasite, GTMaterials.Monazite, GTMaterials.Neodymium),
            arrayOf(GTMaterials.Saltpeter, GTMaterials.Diatomite, GTMaterials.Electrotine, GTMaterials.Alunite),
            arrayOf(GTMaterials.Beryllium, GTMaterials.Beryllium, GTMaterials.Emerald, GTMaterials.Emerald),
            arrayOf(GTMaterials.Grossular, GTMaterials.Pyrolusite, GTMaterials.Tantalite, GTMaterials.Tantalite),
            arrayOf(GTMaterials.Wulfenite, GTMaterials.Molybdenite, GTMaterials.Molybdenum, GTMaterials.Powellite),
            arrayOf(GTMaterials.Quartzite, GTMaterials.CertusQuartz, GTMaterials.Barite, GTMaterials.Barite),
            arrayOf(GTMaterials.Tetrahedrite, GTMaterials.Tetrahedrite, GTMaterials.Copper, GTMaterials.Stibnite),
            arrayOf(GTMaterials.Goethite, GTMaterials.YellowLimonite, GTMaterials.Hematite, GTMaterials.Gold),
            arrayOf(GTMaterials.BlueTopaz, GTMaterials.Topaz, GTMaterials.Chalcocite, GTMaterials.Bornite),
            arrayOf(GTMaterials.NetherQuartz, GTMaterials.NetherQuartz, GTMaterials.Quartzite, GTMaterials.Quartzite),
            arrayOf(GTMaterials.Sulfur, GTMaterials.Pyrite, GTMaterials.Sphalerite, GTMaterials.Sphalerite),
            arrayOf(GTMaterials.Naquadah, GTMaterials.Naquadah, GTMaterials.Plutonium239, GTMaterials.Plutonium239),
            arrayOf(GTMaterials.Scheelite, GTMaterials.Tungstate, GTMaterials.Lithium, GTMaterials.Lithium),
            arrayOf(GTMaterials.Bauxite, GTMaterials.Ilmenite, GTMaterials.Aluminium, GTMaterials.Aluminium),
            arrayOf(GTMaterials.Bornite, GTMaterials.Cooperite, GTMaterials.Platinum, GTMaterials.Palladium),
            arrayOf(GTMaterials.Pitchblende, GTMaterials.Pitchblende, GTMaterials.Uraninite, GTMaterials.Uraninite),
            arrayOf(GTMaterials.NetherQuartz, GTMaterials.Barite, GTMaterials.Quartzite, GTMaterials.Quartzite),
            arrayOf(GTMaterials.BlueTopaz, GTMaterials.BlueTopaz, GTMaterials.Topaz, GTMaterials.Topaz),
            arrayOf(GTMaterials.Copper, GTMaterials.Copper, GTMaterials.Stibnite, GTMaterials.Stibnite),
            arrayOf(GTMaterials.Uraninite, GTMaterials.Thorium, GTMaterials.Plutonium239, GTMaterials.Plutonium239),
            arrayOf(GTMaterials.Uraninite, GTMaterials.Pitchblende, GTMaterials.Thorium, GTMaterials.Thorium),
            arrayOf(GTMaterials.Apatite, GTMaterials.TricalciumPhosphate, GTMaterials.Pyrochlore, GTMaterials.Pyrochlore),
            arrayOf(GTMaterials.Bentonite, GTMaterials.Magnetite, GTMaterials.Olivine, GTMaterials.GlauconiteSand),
            arrayOf(GTMaterials.Magnesite, GTMaterials.Magnesite, GTOMaterials.Desh, GTOMaterials.Desh),
            arrayOf(GTMaterials.Cobalt, GTMaterials.Cobalt, GTOMaterials.Calorite, GTMaterials.Magnesite),
            arrayOf(GTMaterials.Gold, GTMaterials.Gold, GTOMaterials.Ostrum, GTOMaterials.Ostrum),
            arrayOf(GTMaterials.Trona, GTMaterials.Trona, GTMaterials.Cooperite, GTOMaterials.Celestine),
            arrayOf(GTOMaterials.Zircon, GTMaterials.Grossular, GTMaterials.Pyrolusite, GTMaterials.Tantalite)
    )

    private val ORE_AMOUNTS_AND_SPEED = arrayOf(
            intArrayOf(64, 24, 24, 16, 800), intArrayOf(48, 32, 32, 16, 100), intArrayOf(48, 32, 32, 16, 150),
            intArrayOf(64, 24, 24, 16, 500), intArrayOf(64, 24, 24, 16, 800), intArrayOf(64, 48, 8, 8, 100),
            intArrayOf(64, 16, 32, 16, 800), intArrayOf(64, 48, 8, 8, 120), intArrayOf(64, 16, 32, 16, 100),
            intArrayOf(64, 48, 8, 8, 100), intArrayOf(48, 32, 32, 16, 100), intArrayOf(48, 32, 32, 16, 50),
            intArrayOf(48, 32, 32, 16, 150), intArrayOf(32, 32, 32, 32, 200), intArrayOf(64, 48, 8, 8, 120),
            intArrayOf(48, 32, 32, 16, 300), intArrayOf(64, 48, 8, 8, 50), intArrayOf(48, 32, 32, 16, 300),
            intArrayOf(48, 32, 32, 16, 160), intArrayOf(48, 32, 32, 16, 100), intArrayOf(48, 32, 32, 16, 320),
            intArrayOf(64, 48, 8, 8, 120), intArrayOf(36, 36, 28, 28, 100), intArrayOf(36, 36, 36, 20, 300),
            intArrayOf(38, 38, 26, 26, 250), intArrayOf(64, 48, 8, 8, 150), intArrayOf(64, 32, 16, 16, 50),
            intArrayOf(64, 48, 8, 8, 100), intArrayOf(36, 36, 36, 20, 800), intArrayOf(48, 32, 32, 16, 300),
            intArrayOf(48, 32, 32, 16, 175), intArrayOf(48, 48, 16, 16, 160), intArrayOf(64, 48, 8, 8, 500),
            intArrayOf(48, 48, 16, 16, 100), intArrayOf(64, 48, 8, 8, 140), intArrayOf(48, 48, 16, 16, 120),
            intArrayOf(48, 32, 32, 16, 60), intArrayOf(64, 16, 32, 16, 75), intArrayOf(52, 38, 22, 16, 120),
            intArrayOf(32, 32, 32, 32, 100), intArrayOf(32, 32, 32, 32, 100), intArrayOf(64, 48, 8, 8, 400),
            intArrayOf(64, 48, 8, 8, 400), intArrayOf(54, 54, 8, 8, 100), intArrayOf(26, 26, 50, 26, 75),
            intArrayOf(42, 22, 42, 22, 60), intArrayOf(32, 32, 32, 32, 120), intArrayOf(42, 22, 42, 22, 100),
            intArrayOf(32, 32, 32, 32, 200), intArrayOf(48, 32, 24, 24, 100)
    )

    private val FLUID_TEMPLATES = arrayOf(
            GTMaterials.SaltWater, GTMaterials.OilHeavy, GTMaterials.RawOil,
            GTMaterials.Oil, GTMaterials.OilLight, GTMaterials.NaturalGas,
            GTMaterials.Lava, GTMaterials.NaturalGas, GTMaterials.Helium3,
            GTMaterials.Helium, GTMaterials.Radon, GTMaterials.SulfuricAcid,
            GTMaterials.Deuterium, GTMaterials.Neon, GTMaterials.Krypton,
            GTMaterials.Radon, GTMaterials.Xenon, GTMaterials.CoalGas,
            GTMaterials.HydrochloricAcid, GTMaterials.NitricAcid, GTMaterials.Chlorine,
            GTMaterials.Fluorine, GTMaterials.Benzene, GTMaterials.Methane,
            GTMaterials.CharcoalByproducts, GTOMaterials.UnknowWater
    )

    private val FLUID_AMOUNTS = intArrayOf(
            1000, 2000, 3000, 3000, 3000, 1750, 2500, 3000,
            1800, 3000, 800, 2500, 3000, 2500, 2500, 2500,
            2500, 3000, 3500, 3000, 4200, 3200, 1600, 2500, 2600, 600
    )

    private val DRILL_HEADS = arrayOf(
            "gtceu:steel_drill_head",
            "gtocore:titanium_ti64_drill_head",
            "gtceu:naquadah_alloy_drill_head",
            "gtceu:neutronium_drill_head",
            "gtocore:machine_casing_grinding_head"
    )
    private val DRILL_MULTIPLIERS = intArrayOf(1, 16, 128, 1024)
    private val PLANS = buildPlans()

    @JvmStatic
    fun size(): Int = PLANS.size

    @JvmStatic
    fun rawId(index: Int): ResourceLocation = GTOHJS.id(plan(index).rawPath)

    @JvmStatic
    fun expectedDuration(index: Int): Int = plan(index).duration

    @JvmStatic
    fun kind(index: Int): Kind = plan(index).kind

    @JvmStatic
    fun configure(builder: RecipeBuilder?, index: Int) {
        requireNotNull(builder) { "Fragment-world recipe builder is null" }
        val plan = plan(index)
        when (plan.kind) {
            Kind.WORLD -> configureWorld(builder, plan.variant)
            Kind.ORE -> configureOre(builder, plan.dimension, plan.variant)
            Kind.FLUID -> configureFluid(builder, plan.dimension, plan.variant, plan.drill)
            Kind.SPECIAL -> configureSpecial(builder, plan.variant)
            Kind.DAMASCUS -> configureDamascus(builder)
        }
    }

    private fun buildPlans(): List<Plan> = buildList(TOTAL_RECIPE_COUNT) {
        for (number in 1..WORLD_RECIPE_COUNT) {
            add(Plan("make_world_fragments_$number", Kind.WORLD, -1, number, -1, 200))
        }

        var ores = 0
        for (dimension in DIMENSION_COUNTS.indices) {
            for (local in 0 until DIMENSION_COUNTS[dimension][0]) {
                val template = DIMENSION_LAYOUT[dimension][local]
                val duration = 24000 / ORE_AMOUNTS_AND_SPEED[template][4]
                add(Plan("sky_block_digging_${dimension + 1}_${local + 1}", Kind.ORE, dimension, local, -1, duration))
                ores++
            }
        }

        var fluids = 0
        for (dimension in DIMENSION_COUNTS.indices) {
            val firstFluid = DIMENSION_COUNTS[dimension][0]
            val end = firstFluid + DIMENSION_COUNTS[dimension][1]
            for (mapPosition in firstFluid until end) {
                for (drill in 0 until 5) {
                    add(Plan("sky_block_digging_${dimension + 1}_${mapPosition + 1}_${drill + 1}",
                        Kind.FLUID, dimension, mapPosition, drill, 200))
                    fluids++
                }
            }
        }

        for (number in 1..SPECIAL_RECIPE_COUNT) {
            add(Plan("sky_block_digging_special_$number", Kind.SPECIAL, -1, number, -1, 200))
        }
        add(Plan("make_damascus_steel_dust", Kind.DAMASCUS, -1, -1, -1, 200))

        check(ores == ORE_RECIPE_COUNT && fluids == FLUID_RECIPE_COUNT && size == TOTAL_RECIPE_COUNT) {
            "Unexpected GTL fragment-world plan counts: ores=$ores, fluids=$fluids, total=$size"
        }
    }

    private fun configureWorld(builder: RecipeBuilder, number: Int) {
        when (number) {
            1 -> {
                builder.inputItems(fragment(0, 1))
                builder.notConsumable(stack("gtocore:reactor_core", 1))
                builder.inputItems(TagPrefix.block, GTMaterials.Steel, 4)
                builder.outputItems(fragment(3, 1))
                builder.dimension(Level.OVERWORLD)
            }
            2 -> configureRocketWorld(builder, 4, "ad_astra:tier_1_rocket",
                    GTMaterials.RocketFuel, 32)
            3 -> configureRocketWorld(builder, 5, "ad_astra:tier_2_rocket",
                    GTOMaterials.RocketFuelRp1, 32)
            4 -> configureRocketWorld(builder, 6, "ad_astra:tier_3_rocket",
                    GTOMaterials.DenseHydrazineFuelMixture, 32)
            5 -> configureRocketWorld(builder, 7, "ad_astra:tier_3_rocket",
                    GTOMaterials.DenseHydrazineFuelMixture, 31)
            6 -> {
                builder.inputItems(fragment(6, 1))
                builder.notConsumable(dimensionData(Level.NETHER, 1))
                builder.outputItems(fragment(1, 1))
                builder.circuitMeta(32)
            }
            7 -> configureRocketWorld(builder, 8, "ad_astra:tier_4_rocket",
                    GTOMaterials.RocketFuelCn3h7o3, 32)
            8 -> configureRocketWorld(builder, 9, "ad_astra_rocketed:tier_5_rocket",
                    GTOMaterials.RocketFuelH8n4c2o4, 32)
            9 -> configureRocketWorld(builder, 10, "ad_astra_rocketed:tier_5_rocket",
                    GTOMaterials.RocketFuelH8n4c2o4, 31)
            10 -> configureRocketWorld(builder, 11, "ad_astra_rocketed:tier_6_rocket",
                    "ad_astra:cryo_fuel", 32)
            11 -> configureRocketWorld(builder, 12, "ad_astra_rocketed:tier_6_rocket",
                    "ad_astra:cryo_fuel", 31)
            12 -> configureRocketWorld(builder, 13, "ad_astra_rocketed:tier_6_rocket",
                    "ad_astra:cryo_fuel", 30)
            13 -> {
                builder.inputItems(fragment(11, 1))
                builder.notConsumable(dimensionData(Level.END, 16))
                builder.outputItems(fragment(2, 1))
                builder.circuitMeta(32)
            }
            14 -> configureRocketWorld(builder, 14, "ad_astra_rocketed:tier_7_rocket",
                    GTOMaterials.StellarEnergyRocketFuel, 32)
            15 -> {
                builder.inputItems(fragment(0, 1))
                builder.notConsumable(stack("gtocore:space_elevator", 1))
                builder.outputItems(fragment(15, 1))
                builder.circuitMeta(32)
            }
            else -> throw IllegalArgumentException("Unknown fragment-world conversion " + number)
        }
        finish(builder, 200)
    }

    private fun configureRocketWorld(
        builder: RecipeBuilder,
        outputFragment: Int,
        rocketId: String,
        fuel: Material,
        circuit: Int
    ) {
        builder.inputItems(fragment(0, 1))
        builder.notConsumable(stack(rocketId, 1))
        builder.inputFluids(fuel, 16000)
        builder.outputItems(fragment(outputFragment, 1))
        builder.circuitMeta(circuit)
    }

    private fun configureRocketWorld(
        builder: RecipeBuilder,
        outputFragment: Int,
        rocketId: String,
        fuelId: String,
        circuit: Int
    ) {
        builder.inputItems(fragment(0, 1))
        builder.notConsumable(stack(rocketId, 1))
        builder.inputFluids(fluidStack(fuelId, 16000))
        builder.outputItems(fragment(outputFragment, 1))
        builder.circuitMeta(circuit)
    }

    private fun configureOre(builder: RecipeBuilder, dimension: Int, local: Int) {
        val template = DIMENSION_LAYOUT[dimension][local]
        builder.notConsumable(fragment(dimension, 1))
        builder.chancedOutput(fragment(dimension, 1), Chance.of(50))
        for (output in 0 until 4) {
            builder.outputItems(TagPrefix.rawOre, ORE_TEMPLATES[template][output],
                    ORE_AMOUNTS_AND_SPEED[template][output])
        }
        addDimensionRockOutputs(builder, dimension)
        builder.circuitMeta(if (dimension == 0) local + 2 else local + 1)
        finish(builder, 24000 / ORE_AMOUNTS_AND_SPEED[template][4])
    }

    private fun addDimensionRockOutputs(builder: RecipeBuilder, dimension: Int) {
        when (dimension) {
            0 -> {
                builder.outputItems(stack("minecraft:stone", 32))
                builder.outputItems(TagPrefix.dust, GTMaterials.Stone, 32)
                builder.outputItems(stack("minecraft:deepslate", 32))
                builder.outputItems(TagPrefix.dust, GTMaterials.Deepslate, 32)
            }
            1 -> {
                builder.outputItems(stack("minecraft:netherrack", 32))
                builder.outputItems(TagPrefix.dust, GTMaterials.Netherrack, 32)
                builder.outputItems(stack("minecraft:basalt", 32))
                builder.outputItems(TagPrefix.dust, GTMaterials.Basalt, 32)
            }
            2 -> {
                builder.outputItems(stack("minecraft:end_stone", 64))
                builder.outputItems(TagPrefix.dust, GTMaterials.Endstone, 64)
            }
            3 -> {
                builder.outputItems(stack("minecraft:diorite", 64))
                builder.outputItems(TagPrefix.dust, GTMaterials.Diorite, 64)
            }
            4 -> builder.outputItems(stack("ad_astra:moon_stone", 64))
            5 -> builder.outputItems(stack("ad_astra:mars_stone", 64))
            6 -> builder.outputItems(stack("ad_astra:venus_stone", 64))
            7 -> builder.outputItems(stack("ad_astra:mercury_stone", 64))
            8 -> builder.outputItems(stack("gtocore:ceres_stone", 64))
            9 -> builder.outputItems(stack("gtocore:io_stone", 64))
            10 -> builder.outputItems(stack("gtocore:ganymede_stone", 64))
            11 -> builder.outputItems(stack("gtocore:pluto_stone", 64))
            12 -> builder.outputItems(stack("gtocore:enceladus_stone", 64))
            13 -> builder.outputItems(stack("gtocore:titan_stone", 64))
            14 -> builder.outputItems(stack("ad_astra:glacio_stone", 64))
            15 -> builder.outputItems(stack("minecraft:stone", 64))
            else -> throw IllegalArgumentException("Unknown fragment dimension " + dimension)
        }
    }

    private fun configureFluid(builder: RecipeBuilder, dimension: Int, mapPosition: Int, drill: Int) {
        val fluidIndex = DIMENSION_LAYOUT[dimension][mapPosition]
        val amount = if (drill == 4) Int.MAX_VALUE else
                Math.multiplyExact(FLUID_AMOUNTS[fluidIndex], DRILL_MULTIPLIERS[drill])
        builder.notConsumable(fragment(dimension, 1))
        builder.chancedInput(drill(drill), Chance.of(100 - drill * 10))
        builder.chancedOutput(fragment(dimension, 1), Chance.of(50))
        builder.outputFluids(FLUID_TEMPLATES[fluidIndex].getFluid(amount))
        builder.circuitMeta(if (dimension == 0) mapPosition + 2 else mapPosition + 1)
        finish(builder, 200)
    }

    private fun configureSpecial(builder: RecipeBuilder, number: Int) {
        when (number) {
            1 -> {
                specialBase(builder, 0, 0)
                chanceItem(builder, "minecraft:dirt", 16, 6000)
                chanceItem(builder, "minecraft:gravel", 16, 4000)
                chanceItem(builder, "minecraft:sand", 16, 3000)
                chanceItem(builder, "minecraft:clay_ball", 64, 2000)
                chanceItem(builder, "minecraft:oak_sapling", 8, 2000)
                chanceItem(builder, "minecraft:birch_sapling", 8, 2000)
                chanceItem(builder, "minecraft:spruce_sapling", 8, 2000)
                chanceItem(builder, "minecraft:jungle_sapling", 8, 2000)
                chanceItem(builder, "minecraft:cherry_sapling", 8, 2000)
                chanceItem(builder, "minecraft:mangrove_propagule", 8, 2000)
                builder.chancedOutput(GTMaterials.Lava.getFluid(1000), Chance.of(500))
            }
            2 -> {
                specialBase(builder, 0, 1)
                chanceItem(builder, "minecraft:sugar_cane", 8, 2000)
                builder.chancedOutput(ItemStack(GTBlocks.RUBBER_SAPLING.get(), 4), Chance.of(1000))
                chanceItem(builder, "minecraft:leather", 4, 500)
                chanceItem(builder, "minecraft:string", 8, 500)
                chanceItem(builder, "minecraft:honeycomb", 1, 2000)
                chanceItem(builder, "minecraft:kelp", 1, 2000)
                chanceItem(builder, "minecraft:sculk_shrieker", 2, 100)
                chanceItem(builder, "minecraft:sculk_sensor", 2, 100)
                chanceItem(builder, "minecraft:soul_sand", 4, 5)
                chanceItem(builder, "minecraft:totem_of_undying", 1, 10)
                builder.chancedOutput(GTMaterials.RawOil.getFluid(1000), Chance.of(2000))
            }
            3 -> {
                specialBase(builder, 3, 0)
                chanceItem(builder, "minecraft:dirt", 16, 6000)
                chanceItem(builder, "minecraft:diorite", 16, 6000)
                chanceItem(builder, "minecraft:andesite", 16, 6000)
                chanceItem(builder, "minecraft:granite", 16, 6000)
                builder.chancedOutput(ItemStack(GTBlocks.RED_GRANITE.get(), 16), Chance.of(6000))
                builder.chancedOutput(ItemStack(GTBlocks.MARBLE.get(), 16), Chance.of(6000))
                chanceItem(builder, "minecraft:suspicious_sand", 16, 6000)
                chanceItem(builder, "minecraft:suspicious_gravel", 16, 6000)
                chanceItem(builder, "ae2:mysterious_cube", 1, 100)
                chanceItem(builder, "ae2:sky_stone_block", 16, 500)
            }
            4 -> {
                specialBase(builder, 1, 0)
                chanceItem(builder, "minecraft:soul_sand", 16, 6000)
                chanceItem(builder, "minecraft:soul_soil", 16, 3000)
                chanceItem(builder, "minecraft:ancient_debris", 4, 500)
                chanceItem(builder, "minecraft:nether_wart", 12, 200)
                chanceItem(builder, "minecraft:crimson_fungus", 8, 2000)
                chanceItem(builder, "minecraft:warped_fungus", 8, 2000)
                chanceItem(builder, "minecraft:blaze_rod", 8, 500)
                builder.chancedOutput(GTMaterials.Lava.getFluid(8000), Chance.of(5000))
            }
            5 -> {
                specialBase(builder, 2, 0)
                chanceItem(builder, "minecraft:dragon_egg", 1, 5)
                chanceItem(builder, "minecraft:dragon_head", 1, 5)
                chanceItem(builder, "minecraft:dragon_breath", 1, 500)
                chanceItem(builder, "minecraft:shulker_shell", 8, 2000)
                chanceItem(builder, "minecraft:chorus_fruit", 16, 4000)
                chanceItem(builder, "minecraft:chorus_flower", 1, 500)
            }
            6 -> {
                specialBase(builder, 14, 0)
                chanceItem(builder, "gtocore:glacio_spirit", 1, 500)
                chanceItem(builder, "ad_astra:ice_shard", 1, 9500)
            }
            7 -> {
                specialBase(builder, 15, 0)
                chanceItem(builder, "gtocore:barnarda_c_log", 1, 500)
                chanceItem(builder, "gtocore:barnarda_c_leaves", 1, 9500)
                builder.chancedOutput(GTOMaterials.BarnardaAir.getFluid(16000), Chance.of(2000))
            }
            else -> throw IllegalArgumentException("Unknown fragment-world special recipe " + number)
        }
        finish(builder, 200)
    }

    private fun specialBase(builder: RecipeBuilder, fragment: Int, circuit: Int) {
        builder.notConsumable(fragment(fragment, 1))
        builder.chancedOutput(fragment(fragment, 1), Chance.of(50))
        builder.circuitMeta(circuit)
    }

    private fun configureDamascus(builder: RecipeBuilder) {
        builder.notConsumable(fragment(3, 1))
        builder.inputItems(TagPrefix.dust, GTMaterials.Steel, 1)
        builder.inputFluids(GTMaterials.Lubricant, 100)
        builder.outputItems(TagPrefix.dust, GTMaterials.DamascusSteel, 1)
        builder.circuitMeta(9)
        finish(builder, 200)
    }

    private fun chanceItem(builder: RecipeBuilder, id: String, amount: Int, chance: Int) {
        builder.chancedOutput(stack(id, amount), Chance.of(chance))
    }

    private fun finish(builder: RecipeBuilder, duration: Int) {
        builder.EUt(8L)
        builder.duration(duration)
    }

    private fun fragment(index: Int, amount: Int): ItemStack {
        if (index < 0 || index >= GTOHJSItems.WORLD_FRAGMENTS.size) {
            throw IllegalArgumentException("Unknown world-fragment index " + index)
        }
        return ItemStack(GTOHJSItems.WORLD_FRAGMENTS[index].get(), amount)
    }

    private fun dimensionData(dimension: ResourceKey<Level>, amount: Int): ItemStack {
        val stack = GTOItems.DIMENSION_DATA.get().getDimensionData(dimension)
        stack.count = amount
        return stack
    }

    private fun drill(index: Int): ItemStack {
        if (index < 0 || index >= DRILL_HEADS.size) {
            throw IllegalArgumentException("Unknown fragment-world drill index " + index)
        }
        return stack(DRILL_HEADS[index], 1)
    }

    private fun stack(rawId: String, amount: Int): ItemStack {
        val id = ResourceLocation.parse(rawId)
        val item = ForgeRegistries.ITEMS.getValue(id)
        if (item == null || (item === Items.AIR && id != ForgeRegistries.ITEMS.getKey(Items.AIR))) {
            throw IllegalStateException("Missing fragment-world recipe item " + id)
        }
        return ItemStack(item, amount)
    }

    private fun fluidStack(rawId: String, amount: Int): FluidStack {
        val id = ResourceLocation.parse(rawId)
        val fluid = ForgeRegistries.FLUIDS.getValue(id)
        if (fluid == null || fluid === Fluids.EMPTY) {
            throw IllegalStateException("Missing fragment-world recipe fluid " + id)
        }
        return FluidStack(fluid, amount)
    }

    private fun plan(index: Int): Plan {
        if (index < 0 || index >= PLANS.size) {
            throw IllegalArgumentException("Unknown fragment-world recipe index " + index)
        }
        return PLANS[index]
    }

    enum class Kind {
        WORLD,
        ORE,
        FLUID,
        SPECIAL,
        DAMASCUS
    }

    private data class Plan(
        val rawPath: String,
        val kind: Kind,
        val dimension: Int,
        val variant: Int,
        val drill: Int,
        val duration: Int
    )
}
