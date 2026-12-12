package com.gtohjs.recipes

import com.gregtechceu.gtceu.api.GTCEuAPI
import com.gregtechceu.gtceu.api.block.ICoilType
import com.gregtechceu.gtceu.api.data.chemical.ChemicalHelper
import com.gregtechceu.gtceu.api.data.chemical.material.Material
import com.gregtechceu.gtceu.api.data.tag.TagPrefix
import com.gregtechceu.gtceu.api.recipe.GTRecipeDefinition
import com.gregtechceu.gtceu.common.data.GTRecipeDataKeys
import com.gregtechceu.gtceu.api.recipe.content.ContentList
import com.gregtechceu.gtceu.api.recipe.content.KeyIngredient
import com.gregtechceu.gtceu.common.data.GTMaterials
import com.gregtechceu.gtceu.utils.GTUtil
import com.gtocore.common.data.GTOMaterials
import com.gtocore.api.data.tag.GTOTagPrefix
import com.gtocore.common.data.GTORecipeDataKeys
import com.gtocore.common.data.GTORecipeTypes
import com.gtohjs.api.GTRecipeBatchSource
import com.gtohjs.api.RecipeSourceSupport
import com.gtohjs.gtl.GtlPortedRecipeTypeRegistration
import com.gtohjs.util.ModLog
import com.gtolib.api.recipe.RecipeBuilder
import com.gtolib.api.recipe.RecipeType
import net.minecraft.resources.ResourceLocation
import net.minecraft.world.item.ItemStack
import net.minecraftforge.fluids.FluidStack

/** Derives native module-3 recipes and adds exclusive shortcuts in the same save window. */
object ChemicalDistortRecipes : GTRecipeBatchSource {
    private const val EXPECTED_RECIPES = 21

    private data class ItemOutput(val stack: ItemStack, val chance: Int = ContentList.MAX_CHANCE, val boost: Int = 0)

    private data class ShortcutSpec(
        val path: String,
        val itemInputs: List<ItemStack>,
        val inputs: List<FluidStack>,
        val itemOutputs: List<ItemOutput>,
        val fluidOutputs: List<FluidStack>,
        val eut: Long,
        val duration: Int,
        val temperature: Int
    ) {
        constructor(
            path: String, input: ItemStack, inputs: List<FluidStack>,
            itemOutputs: List<ItemStack>, fluidOutputs: List<FluidStack>,
            eut: Long, duration: Int, temperature: Int
        ) : this(path, listOf(input), inputs, itemOutputs.map { ItemOutput(it) }, fluidOutputs, eut, duration, temperature)
    }

    private var sources: List<GTRecipeDefinition> = emptyList()
    private var shortcuts: List<ShortcutSpec> = emptyList()
    private val accepted = ArrayList<GTRecipeDefinition>()
    private var heatingCoils: List<ICoilType> = emptyList()

    override fun afterNativeRecipes(): Boolean = true

    override fun usesFinalDuration(index: Int): Boolean = index < sources.size

    override fun begin() {
        shortcuts = listOf(
                ShortcutSpec("brine_shortcut/bromine", dust(GTMaterials.Salt, 50),
                        listOf(GTMaterials.Water.getFluid(25000), GTMaterials.Chlorine.getFluid(3000),
                                GTMaterials.Steam.getFluid(6000)),
                        listOf(),
                        listOf(GTMaterials.Bromine.getFluid(4000),
                                GTOMaterials.HotAlkalineDebrominatedBrine.getFluid(2000),
                                GTOMaterials.AcidicBromineExhaust.getFluid(4000)), 480L, 600, 0),
                ShortcutSpec("brine_shortcut/iodine", dust(GTMaterials.Salt, 200),
                        listOf(GTMaterials.Water.getFluid(100000), GTMaterials.HydrochloricAcid.getFluid(2000),
                                GTMaterials.Oxygen.getFluid(1000)),
                        listOf(dust(GTMaterials.Iodine, 1)),
                        listOf(GTMaterials.Water.getFluid(1000),
                                GTOMaterials.HotAlkalineDebrominatedBrine.getFluid(4000)), 480L, 600, 0),
                ShortcutSpec("mineral_shortcut/uraninite", dust(GTMaterials.Uraninite, 30), listOf(),
                        listOf(dust(GTMaterials.Uranium235, 1), dust(GTMaterials.Uranium238, 9)),
                        listOf(GTMaterials.Oxygen.getFluid(20000)), 480L, 600, 0),
                // Native decomposition: 5 pitchblende -> 3 uraninite + 1 thorium + 1 lead.
                ShortcutSpec("mineral_shortcut/pitchblende", dust(GTMaterials.Pitchblende, 50), listOf(),
                        listOf(dust(GTMaterials.Uranium235, 1), dust(GTMaterials.Uranium238, 9),
                                dust(GTMaterials.Thorium, 10), dust(GTMaterials.Lead, 10)),
                        listOf(GTMaterials.Oxygen.getFluid(20000)), 480L, 800, 0),
                ShortcutSpec("mineral_shortcut/scheelite", dust(GTMaterials.Scheelite, 6), listOf(),
                        listOf(dust(GTMaterials.Tungsten, 1), dust(GTMaterials.Calcium, 1)),
                        listOf(GTMaterials.Oxygen.getFluid(4000)), 960L, 210, 0),
                ShortcutSpec("mineral_shortcut/tungstate", dust(GTMaterials.Tungstate, 7), listOf(),
                        listOf(dust(GTMaterials.Tungsten, 1), dust(GTMaterials.Lithium, 2)),
                        listOf(GTMaterials.Oxygen.getFluid(4000)), 960L, 210, 0),
                ShortcutSpec("mineral_shortcut/trinium_compound", dust(GTOMaterials.TriniumCompound, 14), listOf(),
                        listOf(dust(GTMaterials.Trinium, 3), dust(GTMaterials.Actinium, 3),
                                dust(GTMaterials.Selenium, 4), dust(GTMaterials.Astatine, 4)),
                        listOf(), 122880L, 560, 0),
                ShortcutSpec("mineral_shortcut/naquadah", dust(GTOMaterials.NaquadahOxideMixture, 15), listOf(),
                        listOf(dust(GTMaterials.Naquadah, 4)),
                        listOf(GTOMaterials.LowPurityNaquadahSolution.getFluid(3000)), 480L, 400, 1800)) + naquadahShortcuts()
        sources = RecipeBuilder.values().filter {
            it.recipeType === GTORecipeTypes.NANITES_INTEGRATED_PROCESSING_CENTER_RECIPES &&
                it.data.getInt(GTORecipeDataKeys.MODULE) == 3
        }.sortedBy { it.id.toString() }
        check(sources.size == EXPECTED_RECIPES) {
            "Expected $EXPECTED_RECIPES native polymer twisting recipes, found ${sources.size}"
        }

        // URUIUM is a special 273 K coil with a high ordinal, not a heating-tier step.
        heatingCoils = GTCEuAPI.HEATING_COILS.keys.filter { it.coilTemperature >= 1800 }.sortedBy { it.tier }
        check(heatingCoils.firstOrNull()?.tier == 0) { "Missing basic heating coil" }
        accepted.clear()
        for (source in sources) {
            check(source.eut >= 64 && source.eut % 64 == 0L && source.conditions.isEmpty()) {
                "Unexpected native recipe contract: ${source.id}"
            }
            check(source.itemInputs.ingredients().count(::isNanite) == 1 &&
                source.itemOutputs.ingredients().count(::isNanite) == 1) {
                "Unexpected native nanite IO: ${source.id}"
            }
            lowerCoilTemperature(source)
        }
    }

    private fun naquadahShortcuts(): List<ShortcutSpec> {
        // These two feedstocks come from neutron activation. Only downstream chemistry is combined.
        return listOf(
                ShortcutSpec("mineral_shortcut/enriched_naquadah_solution",
                        listOf(dust(GTOMaterials.GoldTrifluoride, 4)),
                        listOf(GTMaterials.ImpureEnrichedNaquadahSolution.getFluid(1000),
                                GTMaterials.Fluorine.getFluid(6000), GTMaterials.Xenon.getFluid(1000),
                                GTMaterials.FluoroantimonicAcid.getFluid(1000), GTMaterials.Hydrogen.getFluid(9000)),
                        listOf(), listOf(GTMaterials.EnrichedNaquadahSolution.getFluid(1000),
                                GTOMaterials.XenoauricFluoroantimonicAcid.getFluid(1000)), 30720L, 240, 5400),
                ShortcutSpec("mineral_shortcut/enriched_naquadah",
                        listOf(), listOf(GTMaterials.EnrichedNaquadahSolution.getFluid(1000),
                                GTMaterials.SulfuricAcid.getFluid(1000), GTMaterials.Hydrogen.getFluid(2000)),
                        listOf(ItemOutput(material(TagPrefix.ingotHot, GTMaterials.NaquadahEnriched, 1))),
                        listOf(GTMaterials.EnrichedNaquadahWaste.getFluid(2000),
                                GTMaterials.Fluorine.getFluid(500)), 7680L, 300, 5400),
                ShortcutSpec("mineral_shortcut/xenoauric_residue",
                        listOf(), listOf(GTOMaterials.XenoauricFluoroantimonicAcid.getFluid(1000)),
                        listOf(ItemOutput(dust(GTMaterials.Gold, 1)),
                                ItemOutput(dust(GTMaterials.AntimonyTrifluoride, 1))),
                        listOf(GTMaterials.Xenon.getFluid(1000), GTMaterials.Fluorine.getFluid(3000)),
                        480L, 360, 3600),
                ShortcutSpec("mineral_shortcut/enriched_naquadah_waste",
                        listOf(), listOf(GTMaterials.EnrichedNaquadahWaste.getFluid(2000)),
                        listOf(ItemOutput(dust(GTMaterials.BariumSulfide, 1), 5000)),
                        listOf(GTMaterials.SulfuricAcid.getFluid(500),
                                GTMaterials.EnrichedNaquadahSolution.getFluid(250),
                                GTMaterials.NaquadriaSolution.getFluid(100)), 1920L, 150, 4500),
                ShortcutSpec("mineral_shortcut/naquadria_solution",
                        listOf(), listOf(GTMaterials.ImpureNaquadriaSolution.getFluid(1000),
                                GTMaterials.Fluorine.getFluid(8000), GTMaterials.Radon.getFluid(1000)),
                        listOf(), listOf(GTOMaterials.RadonNaquadriaOctafluoride.getFluid(1000),
                                GTMaterials.NaquadriaSolution.getFluid(1000)), 7680L, 400, 4500),
                ShortcutSpec("mineral_shortcut/naquadria_sulfate",
                        listOf(), listOf(GTMaterials.NaquadriaSolution.getFluid(1000),
                                GTMaterials.SulfuricAcid.getFluid(2000)),
                        listOf(ItemOutput(material(TagPrefix.dustTiny, GTMaterials.NaquadriaSulfate, 2)),
                                ItemOutput(material(TagPrefix.dustTiny, GTMaterials.NaquadriaSulfate, 1), 6000, 100),
                                ItemOutput(material(TagPrefix.dustTiny, GTMaterials.NaquadriaSulfate, 1), 4000, 100)),
                        listOf(GTMaterials.NaquadriaWaste.getFluid(2000), GTMaterials.Fluorine.getFluid(500)),
                        1920L, 100, 4500),
                ShortcutSpec("mineral_shortcut/radon_naquadria_sulfate",
                        listOf(dust(GTMaterials.Caesium, 1), dust(GTMaterials.Sodium, 6)),
                        listOf(GTOMaterials.RadonNaquadriaOctafluoride.getFluid(1000),
                                GTMaterials.Xenon.getFluid(1000), GTMaterials.Oxygen.getFluid(1000),
                                GTMaterials.Fluorine.getFluid(3000), GTMaterials.NitrogenDioxide.getFluid(2000),
                                GTMaterials.SulfuricAcid.getFluid(2000)),
                        listOf(ItemOutput(dust(GTMaterials.NaquadriaSulfate, 6)),
                                ItemOutput(dust(GTMaterials.TriniumSulfide, 2)),
                                ItemOutput(dust(GTOMaterials.SodiumFluoride, 8)),
                                ItemOutput(dust(GTOMaterials.SodiumSulfate, 7)),
                                ItemOutput(dust(GTMaterials.Caesium, 1), 8000, 500)),
                        listOf(GTOMaterials.RadonTrioxide.getFluid(1000),
                                GTOMaterials.NitrosoniumOctafluoroxenate.getFluid(1000)), 7680L, 600, 5400),
                ShortcutSpec("mineral_shortcut/naquadria_waste",
                        listOf(), listOf(GTMaterials.NaquadriaWaste.getFluid(2000)),
                        listOf(ItemOutput(dust(GTMaterials.TriniumSulfide, 1), 8000, 500)),
                        listOf(GTMaterials.NaquadriaSolution.getFluid(250),
                                GTMaterials.EnrichedNaquadahSolution.getFluid(100)), 1920L, 200, 4500),
                ShortcutSpec("mineral_shortcut/naquadria",
                        listOf(dust(GTMaterials.NaquadriaSulfate, 6)),
                        listOf(GTMaterials.Hydrogen.getFluid(2000)),
                        listOf(ItemOutput(material(TagPrefix.ingotHot, GTMaterials.Naquadria, 1))),
                        listOf(GTMaterials.SulfuricAcid.getFluid(1000)), 122880L, 300, 7200),
                ShortcutSpec("mineral_shortcut/trinium_sulfide",
                        listOf(dust(GTMaterials.TriniumSulfide, 2), dust(GTMaterials.Zinc, 1)),
                        listOf(), listOf(ItemOutput(material(TagPrefix.ingotHot, GTMaterials.Trinium, 1)),
                                ItemOutput(dust(GTMaterials.ZincSulfide, 2))),
                        listOf(), 30720L, 375, 7200))
    }

    override fun recipeCount(): Int = sources.size + shortcuts.size

    override fun rawId(index: Int): ResourceLocation {
        if (index >= sources.size) {
            return ResourceLocation.parse("gtohjs:${shortcuts[index - sources.size].path}")
        }
        val original = sources[index].id
        return ResourceLocation.parse("gtohjs:polymer_twisting_module/${original.namespace}/${original.path}")
    }

    override fun recipeType(index: Int): RecipeType = GtlPortedRecipeTypeRegistration.chemicalDistort()

    override fun configure(builder: RecipeBuilder, index: Int) {
        if (index >= sources.size) {
            val spec = shortcuts[index - sources.size]
            spec.itemInputs.forEach { builder.inputItems(it) }
            spec.inputs.forEach { builder.inputFluids(it.copy()) }
            spec.itemOutputs.forEach { output ->
                builder.itemOutputs.add(KeyIngredient.of(output.stack), output.stack.count.toLong(), output.chance, output.boost)
            }
            spec.fluidOutputs.forEach { builder.outputFluids(it.copy()) }
            // Distillation's 2000 mB chlorine return is already reused in the bromine net input.
            builder.EUt(spec.eut).duration(spec.duration)
            if (spec.temperature > 0) builder.blastFurnaceTemp(spec.temperature)
            return
        }
        val source = sources[index]
        builder.itemInputs.addAll(withoutNanites(source.itemInputs))
        builder.itemOutputs.addAll(withoutNanites(source.itemOutputs))
        builder.fluidInputs.addAll(source.fluidInputs)
        builder.fluidOutputs.addAll(source.fluidOutputs)
        builder.addCondition(source.conditions.asList())
        source.recipeExtensions.forEach { builder.addExtension(it) }
        source.tickRecipeExtensions.forEach { builder.addTickExtension(it) }
        source.data.clone().fastForEach { key, value ->
            if (key !== GTORecipeDataKeys.MODULE) builder.addData(key, value)
        }
        builder.duration(source.duration).EUt(source.eut / 64).priority(source.priority)
            .tier((source.tier - 3).coerceAtLeast(0)).chanceFunction(source.chanceFunction)
        builder.blastFurnaceTemp(lowerCoilTemperature(source))
    }

    private fun lowerCoilTemperature(source: GTRecipeDefinition): Int {
        val required = source.data.getInt(GTRecipeDataKeys.EBF_TEMP)
        val original = heatingCoils.firstOrNull { it.coilTemperature >= required }
            ?: error("No coil satisfies $required K: ${source.id}")
        val targetTier = (original.tier - 3).coerceAtLeast(0)
        return heatingCoils.firstOrNull { it.tier == targetTier }?.coilTemperature
            ?: error("Missing heating coil tier $targetTier")
    }

    @JvmStatic
    fun isNanite(ingredient: KeyIngredient): Boolean {
        val alternatives = ingredient.items
        fun isNaniteItem(item: ItemStack): Boolean {
            val prefix = ChemicalHelper.getPrefix(item.item)
            return prefix === GTOTagPrefix.NANITES || prefix === GTOTagPrefix.CONTAMINABLE_NANITES
        }
        var any = false
        var all = alternatives.isNotEmpty()
        for (stack in alternatives) {
            val nanite = isNaniteItem(stack)
            any = any || nanite
            all = all && nanite
        }
        check(!any || all) { "Mixed nanite/non-nanite ingredient" }
        return all
    }

    fun withoutNanites(contents: ContentList): ContentList {
        val result = contents.toBuilder()
        for (index in contents.size() - 1 downTo 0) {
            if (isNanite(contents.ingredient(index))) result.remove(index)
        }
        return result.build()
    }

    override fun accept(recipe: GTRecipeDefinition, index: Int) {
        if (index >= sources.size) {
            check(accepted.size == index) { "Shortcut recipe registration order changed" }
            validateShortcut(recipe, index)
            accepted.add(recipe)
            ModLog.info("Registered Deep Chemical Distorter shortcut {}", recipe.id)
            return
        }
        val source = sources[index]
        check(accepted.size == index && recipe.eut == source.eut / 64 &&
            recipe.duration == source.duration && recipe.tier == (source.tier - 3).coerceAtLeast(0) &&
            recipe.priority == source.priority && recipe.chanceFunction === source.chanceFunction &&
            !recipe.data.containsKey(GTORecipeDataKeys.MODULE) &&
            recipe.data.getInt(GTRecipeDataKeys.EBF_TEMP) == lowerCoilTemperature(source) &&
            recipe.itemInputs.ingredients().none(::isNanite) && recipe.itemOutputs.ingredients().none(::isNanite)) {
            "Invalid transformed recipe: ${recipe.id}"
        }
        validateContents(withoutNanites(source.itemInputs), recipe.itemInputs)
        validateContents(withoutNanites(source.itemOutputs), recipe.itemOutputs)
        validateContents(source.fluidInputs, recipe.fluidInputs)
        validateContents(source.fluidOutputs, recipe.fluidOutputs)
        check(source.conditions.contentEquals(recipe.conditions) &&
            source.recipeExtensions.contentEquals(recipe.recipeExtensions) &&
            source.tickRecipeExtensions.contentEquals(recipe.tickRecipeExtensions)) {
            "Native conditions/extensions changed: ${source.id}"
        }
        accepted.add(recipe)
        ModLog.info("Deep Chemical Distorter copied {} -> {}; EUt {} -> {}, coil {}K -> {}K; nanite IO removed",
            source.id, recipe.id, source.eut, recipe.eut, source.data.getInt(GTRecipeDataKeys.EBF_TEMP),
            recipe.data.getInt(GTRecipeDataKeys.EBF_TEMP))
    }

    @JvmStatic
    fun validateContents(expected: ContentList, actual: ContentList) {
        check(expected.size() == actual.size()) { "Native content count changed" }
        for (index in 0 until expected.size()) {
            check(expected.amount(index) == actual.amount(index) && expected.chance(index) == actual.chance(index) &&
                expected.boost(index) == actual.boost(index) && expected.rollUnit(index) == actual.rollUnit(index) &&
                expected.ingredient(index) == actual.ingredient(index)) {
                "Native ingredient/chance/amount changed at $index"
            }
        }
    }

    private fun dust(material: Material, amount: Int): ItemStack = material(TagPrefix.dust, material, amount)

    private fun material(prefix: TagPrefix, material: Material, amount: Int): ItemStack {
        val stack = ChemicalHelper.get(prefix, material, amount)
        check(!stack.isEmpty) { "Missing shortcut ingredient: $prefix $material" }
        return stack
    }

    private fun validateShortcut(recipe: GTRecipeDefinition?, index: Int) {
        val spec = shortcuts[index - sources.size]
        val expectedId = RecipeBuilder.getTypeID(rawId(index), recipeType(index))
        check(recipe != null && recipe.registered && expectedId == recipe.id &&
            recipe.recipeType === recipeType(index) && recipe.eut == spec.eut &&
            RecipeSourceSupport.matchesNativeDuration(recipe, spec.duration) &&
            recipe.tier == GTUtil.getTierByVoltage(spec.eut).toInt() && recipe.priority == 0 && recipe.conditions.isEmpty() &&
            recipe.data.getInt(GTRecipeDataKeys.EBF_TEMP) == spec.temperature &&
            (if (spec.temperature == 0) recipe.data.isEmpty() else
                recipe.data.size == 1 && recipe.data.containsKey(GTRecipeDataKeys.EBF_TEMP)) &&
            recipe.recipeExtensions.isEmpty() && recipe.tickRecipeExtensions.isEmpty()) {
            "Invalid chemical shortcut: $expectedId"
        }
        val itemInputs = ContentList.Builder(spec.itemInputs.size)
        spec.itemInputs.forEach { itemInputs.add(KeyIngredient.of(it), it.count.toLong()) }
        val itemOutputs = ContentList.Builder(spec.itemOutputs.size)
        spec.itemOutputs.forEach { itemOutputs.add(KeyIngredient.of(it.stack), it.stack.count.toLong(), it.chance, it.boost) }
        validateContents(itemInputs.build(), recipe.itemInputs)
        validateContents(itemOutputs.build(), recipe.itemOutputs)
        validateContents(fluidContents(spec.inputs), recipe.fluidInputs)
        validateContents(fluidContents(spec.fluidOutputs), recipe.fluidOutputs)
    }

    private fun fluidContents(stacks: List<FluidStack>): ContentList {
        val contents = ContentList.Builder(stacks.size)
        for (stack in stacks) contents.add(KeyIngredient.of(stack), stack.amount.toLong())
        return contents.build()
    }

    override fun complete() {
        check(accepted.size == recipeCount()) { "Incomplete Deep Chemical Distorter family" }
        ModLog.info("Registered {} Deep Chemical Distorter recipes ({} polymer, {} shortcuts); native recipes preserved",
            accepted.size, sources.size, shortcuts.size)
    }

    override fun validateFinalized() {
        complete()
        check(recipeType(0).recipes.size == recipeCount()) { "Unexpected Deep Chemical Distorter final recipe count" }
        for (index in sources.size until recipeCount()) {
            validateShortcut(accepted[index], index)
        }
        for (source in sources) {
            check(RecipeBuilder.get(source.id) === source && source.recipeType.recipes[source.id] === source &&
                source.data.getInt(GTORecipeDataKeys.MODULE) == 3) {
                "Native polymer recipe was modified or removed: ${source.id}"
            }
        }
    }
}
