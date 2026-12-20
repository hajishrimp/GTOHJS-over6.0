package com.gtohjs.recipes

import appeng.api.stacks.AEItemKey
import appeng.api.stacks.AEKeyType
import appeng.api.stacks.AEKeyTypes
import com.gregtechceu.gtceu.api.data.chemical.ChemicalHelper
import com.gregtechceu.gtceu.api.data.chemical.material.Material
import com.gregtechceu.gtceu.api.data.tag.TagPrefix
import com.gregtechceu.gtceu.api.recipe.GTRecipeDefinition
import com.gregtechceu.gtceu.api.recipe.content.ContentList
import com.gregtechceu.gtceu.api.recipe.content.KeyIngredient
import com.gregtechceu.gtceu.api.recipe.handler.IO
import com.gregtechceu.gtceu.api.recipe.handler.IRecipeHandler
import com.gregtechceu.gtceu.api.recipe.handler.RecipeHandlerUnit
import com.gregtechceu.gtceu.api.transfer.key.KeyInventory
import com.gregtechceu.gtceu.api.transfer.key.Keys
import com.gregtechceu.gtceu.common.data.GTBlocks
import com.gregtechceu.gtceu.common.data.GTItems
import com.gregtechceu.gtceu.common.data.GTMaterials
import com.gregtechceu.gtceu.data.recipe.CustomTags
import com.hepdd.gtmthings.data.CustomItems
import com.gtocore.common.data.GTORecipeTypes
import com.gtocore.common.data.GTOMaterials
import com.gtocore.common.data.GTOItems
import com.gtohjs.GTOHJS
import com.gtohjs.api.GTRecipeBatchSource
import com.gtohjs.api.RecipeSourceSupport
import com.gtohjs.bootstrap.SolarStationRegistration
import com.gtohjs.bootstrap.WaterPurificationPlantRegistration
import com.gtohjs.util.ModLog
import com.gtolib.api.recipe.RecipeBuilder
import com.gtolib.api.recipe.RecipeType
import net.minecraft.resources.ResourceLocation
import net.minecraft.tags.TagKey
import net.minecraft.world.item.Item
import net.minecraft.world.item.ItemStack
import net.minecraft.world.level.ItemLike
import net.minecraftforge.fluids.FluidStack
import net.minecraftforge.registries.ForgeRegistries

/** Approved acquisition parameters; the existing CoreMod alone saves the builders. */
object AcquisitionRecipes : GTRecipeBatchSource {
    private const val EXPECTED_RECIPES = 19

    private data class ItemInput(val ingredient: KeyIngredient, val amount: Long)

    private data class Spec(
        val output: String, val type: RecipeType, val eut: Long, val ticks: Int,
        val items: List<ItemInput>, val fluids: List<FluidStack>, val outputCount: Int = 1
    ) {
        fun rawId(): ResourceLocation = GTOHJS.id("acquisition/${ResourceLocation.parse(output).path}")
    }

    private var specs: List<Spec> = emptyList()
    private val accepted = ArrayList<GTRecipeDefinition>()

    override fun begin() {
        accepted.clear()
        specs = createSpecs()
        check(specs.size == EXPECTED_RECIPES) { "Unexpected acquisition GT recipe count" }
        for (spec in specs) {
            requireStack(spec.output, spec.outputCount)
            val isAssemblyLine = spec.type === GTORecipeTypes.ASSEMBLY_LINE_RECIPES
            val itemLimit = if (isAssemblyLine) 16 else 9
            val fluidLimit = if (isAssemblyLine) 4 else 1
            check(spec.items.size <= itemLimit && spec.fluids.size <= fluidLimit) {
                "Acquisition recipe exceeds native IO limits: ${spec.rawId()}"
            }
        }
    }

    override fun recipeCount(): Int = specs.size
    override fun rawId(index: Int): ResourceLocation = specs[index].rawId()
    override fun recipeType(index: Int): RecipeType = specs[index].type

    override fun configure(builder: RecipeBuilder, index: Int) {
        val spec = specs[index]
        spec.items.forEach { builder.inputItems(it.ingredient, it.amount) }
        spec.fluids.forEach { builder.inputFluids(it.copy()) }
        builder.outputItems(requireStack(spec.output, spec.outputCount)).EUt(spec.eut).duration(spec.ticks)
    }

    override fun accept(definition: GTRecipeDefinition, index: Int) {
        check(accepted.size == index) { "Acquisition registration order changed" }
        validateDefinition(specs[index], definition)
        accepted.add(definition)
    }

    override fun complete() {
        check(accepted.size == EXPECTED_RECIPES) { "Acquisition GT recipes are incomplete" }
        ModLog.info("Registered {} approved acquisition GT recipes", accepted.size)
    }

    override fun validateFinalized() {
        complete()
        for ((index, spec) in specs.withIndex()) {
            val recipe = accepted[index]
            validateDefinition(spec, recipe)
            val id = RecipeBuilder.getTypeID(spec.rawId(), spec.type)
            check(RecipeBuilder.get(id) === recipe && spec.type.recipes[id] === recipe) {
                "Acquisition recipe missing from final table: $id"
            }
        }
    }

    private fun validateDefinition(spec: Spec, recipe: GTRecipeDefinition?) {
        val expected = RecipeBuilder.getTypeID(spec.rawId(), spec.type)
        check(recipe != null && recipe.registered && expected == recipe.id &&
            recipe.recipeType === spec.type && recipe.eut == spec.eut &&
            RecipeSourceSupport.matchesNativeDuration(recipe, spec.ticks) &&
            recipe.priority == 0 && recipe.conditions.isEmpty() && recipe.recipeExtensions.isEmpty() &&
            recipe.tickRecipeExtensions.isEmpty() && recipe.data.isEmpty()) {
            "Invalid acquisition recipe: $expected"
        }
        val items = ContentList.Builder(spec.items.size)
        spec.items.forEach { items.add(it.ingredient, it.amount) }
        val fluids = ContentList.Builder(spec.fluids.size)
        spec.fluids.forEach { fluids.add(KeyIngredient.of(it), it.amount.toLong()) }
        val output = ContentList.Builder(1)
            .add(KeyIngredient.of(requireStack(spec.output, spec.outputCount)), spec.outputCount.toLong()).build()
        ChemicalDistortRecipes.validateContents(items.build(), recipe.itemInputs)
        ChemicalDistortRecipes.validateContents(output, recipe.itemOutputs)
        ChemicalDistortRecipes.validateContents(fluids.build(), recipe.fluidInputs)
        check(recipe.fluidOutputs.isEmpty()) { "Unexpected acquisition fluid output" }
    }

    @JvmStatic
    fun requireStack(id: String, count: Int): ItemStack {
        val stack = RecipeSourceSupport.itemStack(id, count, "")
        check(!stack.isEmpty && ResourceLocation.parse(id) == ForgeRegistries.ITEMS.getKey(stack.item)) {
            "Missing acquisition item: $id"
        }
        return stack
    }

    private fun item(id: String, count: Int): ItemInput = ItemInput(KeyIngredient.of(requireStack(id, count)), count.toLong())

    private fun part(item: ItemLike, count: Int): ItemInput {
        val stack = ItemStack(item, count)
        check(!stack.isEmpty) { "Missing native acquisition component" }
        return ItemInput(KeyIngredient.of(stack), count.toLong())
    }

    private fun material(prefix: TagPrefix, material: Material, count: Int): ItemInput {
        val stack = ChemicalHelper.get(prefix, material, count)
        check(!stack.isEmpty) { "Missing acquisition material form: $prefix/$material" }
        return ItemInput(KeyIngredient.of(stack), count.toLong())
    }

    private fun circuit(tag: TagKey<Item>, count: Int): ItemInput = ItemInput(KeyIngredient.itemTag(tag), count.toLong())

    /**
     * Run after server tags load using native IO simulation. Ignore conditions when
     * looking for potential competitors.
     */
    @JvmStatic
    fun validateServerConflicts() {
        check(accepted.size == EXPECTED_RECIPES) { "Acquisition recipes were not registered" }
        var checked = 0
        for (target in accepted) checked += enumerateInputs(target, 0, ArrayList())
        ModLog.info("Validated {} acquisition input bundles against finalized recipe types using native IO simulation", checked)
    }

    private fun enumerateInputs(target: GTRecipeDefinition, index: Int, chosen: MutableList<ItemStack>): Int {
        if (index == target.itemInputs.size()) {
            checkBundle(target, chosen, false)
            checkBundle(target, chosen, true)
            return 2
        }
        val alternatives = target.itemInputs.ingredient(index).items
        check(alternatives.isNotEmpty()) { "Empty acquisition ingredient/tag: ${target.id} #$index" }
        var checked = 0
        for (alternative in alternatives) {
            val stack = alternative.copy()
            stack.count = Math.toIntExact(target.itemInputs.amount(index))
            chosen.add(stack)
            checked += enumerateInputs(target, index + 1, chosen)
            chosen.removeAt(chosen.lastIndex)
        }
        return checked
    }

    private fun checkBundle(target: GTRecipeDefinition, chosen: List<ItemStack>, bulk: Boolean) {
        val items = KeyInventory.items(chosen.size, Long.MAX_VALUE, false)
        for ((slot, stack) in chosen.withIndex()) {
            val count = if (bulk) stack.count.coerceAtLeast(stack.maxStackSize) else stack.count
            items.set(slot, AEItemKey.of(stack), count.toLong())
        }
        val fluids = KeyInventory.fluids(target.fluidInputs.size(), Long.MAX_VALUE)
        for (slot in 0 until target.fluidInputs.size()) {
            val required = target.fluidInputs.amount(slot)
            val amount = if (bulk) required.coerceAtLeast(64000) else required
            val stack = target.fluidInputs.ingredient(slot).getFluids(1).single()
            fluids.set(slot, Keys.fluid(stack), amount)
        }
        val unit = RecipeHandlerUnit.of(IO.IN, object : IRecipeHandler {
            override fun storage(type: AEKeyType<*>): KeyInventory<*>? = when (type) {
                AEKeyTypes.ITEMS -> items
                AEKeyTypes.FLUIDS -> fluids
                else -> null
            }
        })
        check(unit.matchInputs(target.toRuntime())) {
            "Acquisition recipe does not match its own input bundle: ${target.id}"
        }
        for (candidate in target.recipeType.recipes.values) {
            if (candidate === target || candidate.id == target.id) continue
            check(!unit.matchInputs(candidate.toRuntime())) {
                val mode = if (bulk) "bulk" else "exact"
                "Acquisition input conflict ($mode): ${target.id} also matches ${candidate.id}"
            }
        }
    }

    private fun createSpecs(): List<Spec> = listOf(
                Spec(SolarStationRegistration.id.toString(), GTORecipeTypes.ASSEMBLER_RECIPES, 30L, 400,
                        listOf(
                                item("gtceu:lv_machine_hull", 1),
                                item(SolarStationRegistration.PANEL, 2),
                                part(GTBlocks.CASING_STEEL_PIPE.get(), 1),
                                part(GTItems.ELECTRIC_PUMP_LV.get(), 2),
                                circuit(CustomTags.LV_CIRCUITS, 2)),
                        emptyList()),
                Spec("gtohjs:liquid_sterilizing_filter_casing", GTORecipeTypes.ASSEMBLER_RECIPES, 1920L, 200,
                        listOf(
                                part(GTBlocks.FILTER_CASING.get(), 4),
                                part(GTOItems.ACTIVATED_CARBON_FILTER_MESH.get(), 8),
                                material(TagPrefix.foil, GTMaterials.Titanium, 8)),
                        listOf(GTMaterials.Chlorine.getFluid(1000)), outputCount = 8),
                Spec(WaterPurificationPlantRegistration.machineId.toString(), GTORecipeTypes.ASSEMBLER_RECIPES, 1920L, 400,
                        listOf(
                                item("gtceu:ev_machine_hull", 1),
                                item("gtohjs:liquid_sterilizing_filter_casing", 4),
                                part(GTItems.ELECTRIC_PUMP_EV.get(), 4),
                                part(GTItems.ELECTRIC_MOTOR_EV.get(), 2),
                                part(GTItems.SENSOR_EV.get(), 2),
                                circuit(CustomTags.EV_CIRCUITS, 4),
                                material(TagPrefix.pipeLargeFluid, GTMaterials.StainlessSteel, 4)),
                        listOf(GTMaterials.SolderingAlloy.getFluid(576))),
                Spec("gtocore:mana_converter", GTORecipeTypes.ASSEMBLER_RECIPES, 120L, 400,
                        listOf(
                                item("gtceu:mv_machine_hull", 1),
                                material(TagPrefix.plate, GTOMaterials.Manasteel, 8),
                                item("botania:mana_diamond", 4),
                                item("botania:mana_pearl", 4),
                                circuit(CustomTags.MV_CIRCUITS, 2),
                                part(GTItems.VOLTAGE_COIL_MV.get(), 2),
                                part(GTItems.SENSOR_MV.get(), 1),
                                part(GTItems.EMITTER_MV.get(), 1)),
                        listOf(GTMaterials.SolderingAlloy.getFluid(288))),
                Spec("gtocore:chemical_distort", GTORecipeTypes.ASSEMBLER_RECIPES, 480L, 4800,
                        listOf(
                                item("gtceu:hv_chemical_reactor", 16),
                                item("gtceu:hv_extractor", 16),
                                circuit(CustomTags.HV_CIRCUITS, 64),
                                part(GTItems.ELECTRIC_MOTOR_HV.get(), 32),
                                part(GTItems.ELECTRIC_PUMP_HV.get(), 32),
                                material(TagPrefix.plateDouble, GTMaterials.StainlessSteel, 32),
                                material(TagPrefix.plate, GTMaterials.Polytetrafluoroethylene, 64),
                                material(TagPrefix.pipeLargeFluid, GTMaterials.Polytetrafluoroethylene, 32),
                                material(TagPrefix.cableGtQuadruple, GTMaterials.Gold, 32)),
                        listOf(GTMaterials.SolderingAlloy.getFluid(4608))),
                Spec("gtocore:hyperdimensional_biochemical_factory", GTORecipeTypes.ASSEMBLY_LINE_RECIPES, 122880L, 1200,
                        listOf(
                                item("gtocore:biochemical_extraction", 4),
                                item("gtocore:biochemical_reaction", 4),
                                item("gtocore:large_incubator", 4),
                                circuit(CustomTags.ZPM_CIRCUITS, 16),
                                part(GTItems.ELECTRIC_MOTOR_ZPM.get(), 8),
                                part(GTItems.ELECTRIC_PUMP_ZPM.get(), 8),
                                part(GTItems.CONVEYOR_MODULE_ZPM.get(), 4),
                                part(GTItems.ROBOT_ARM_ZPM.get(), 4),
                                part(GTItems.SENSOR_ZPM.get(), 4),
                                part(GTItems.EMITTER_ZPM.get(), 4),
                                part(GTItems.FIELD_GENERATOR_LuV.get(), 4),
                                material(TagPrefix.plateDouble, GTMaterials.NaquadahAlloy, 32),
                                material(TagPrefix.pipeLargeFluid, GTMaterials.Polytetrafluoroethylene, 16),
                                material(TagPrefix.cableGtQuadruple, GTMaterials.VanadiumGallium, 16),
                                material(TagPrefix.foil, GTMaterials.Polytetrafluoroethylene, 64),
                                item("gtceu:laminated_glass", 32)),
                        listOf(GTMaterials.SolderingAlloy.getFluid(5760), GTMaterials.Polybenzimidazole.getFluid(4608), GTMaterials.Polytetrafluoroethylene.getFluid(4608))),
                Spec("gtocore:neutron_control_factory", GTORecipeTypes.ASSEMBLER_RECIPES, 7680L, 600,
                        listOf(
                                item("gtocore:neutron_activator", 1),
                                circuit(CustomTags.IV_CIRCUITS, 4),
                                part(GTItems.ELECTRIC_MOTOR_EV.get(), 4),
                                part(GTItems.ELECTRIC_PISTON_EV.get(), 4),
                                part(GTItems.SENSOR_EV.get(), 4),
                                part(GTItems.NEUTRON_REFLECTOR.get(), 8),
                                material(TagPrefix.plateDouble, GTMaterials.Lead, 16),
                                material(TagPrefix.pipeSmallFluid, GTMaterials.StainlessSteel, 8),
                                material(TagPrefix.cableGtDouble, GTMaterials.Aluminium, 16)),
                        listOf(GTMaterials.SolderingAlloy.getFluid(1152))),
                Spec("gtocore:platinum_refining_matrix", GTORecipeTypes.ASSEMBLER_RECIPES, 1920L, 1200,
                        listOf(
                                item("gtceu:hv_electrolyzer", 2),
                                item("gtceu:mv_centrifuge", 2),
                                circuit(CustomTags.EV_CIRCUITS, 4),
                                part(GTItems.ELECTRIC_MOTOR_HV.get(), 4),
                                part(GTItems.ELECTRIC_PUMP_HV.get(), 4),
                                part(GTItems.SENSOR_HV.get(), 2),
                                material(TagPrefix.plateDouble, GTMaterials.StainlessSteel, 16),
                                material(TagPrefix.pipeSmallFluid, GTMaterials.StainlessSteel, 8),
                                material(TagPrefix.cableGtDouble, GTMaterials.Copper, 8)),
                        listOf(GTMaterials.SolderingAlloy.getFluid(576))),
                Spec("gtocore:plasma_machine_tool", GTORecipeTypes.ASSEMBLER_RECIPES, 1920L, 1200,
                        listOf(
                                item("gtceu:ev_lathe", 2),
                                part(GTItems.ELECTRIC_MOTOR_EV.get(), 8),
                                part(GTItems.ELECTRIC_PISTON_EV.get(), 8),
                                part(GTItems.CONVEYOR_MODULE_EV.get(), 4),
                                circuit(CustomTags.EV_CIRCUITS, 8),
                                material(TagPrefix.plate, GTMaterials.Titanium, 16),
                                material(TagPrefix.plateDouble, GTMaterials.StainlessSteel, 8),
                                material(TagPrefix.pipeSmallFluid, GTMaterials.StainlessSteel, 8),
                                material(TagPrefix.cableGtQuadruple, GTMaterials.Aluminium, 8)),
                        listOf(GTMaterials.SolderingAlloy.getFluid(1152))),
                Spec("gtocore:hadron_catalytic_refinery", GTORecipeTypes.ASSEMBLER_RECIPES, 1920L, 1200,
                        listOf(
                                item("gtceu:ev_mixer", 2),
                                part(GTItems.ELECTRIC_PUMP_EV.get(), 8),
                                part(GTItems.ELECTRIC_MOTOR_EV.get(), 4),
                                circuit(CustomTags.EV_CIRCUITS, 8),
                                material(TagPrefix.plate, GTMaterials.Polytetrafluoroethylene, 16),
                                material(TagPrefix.foil, GTMaterials.StainlessSteel, 32),
                                material(TagPrefix.pipeNormalFluid, GTMaterials.StainlessSteel, 16),
                                material(TagPrefix.pipeLargeFluid, GTMaterials.Polytetrafluoroethylene, 8),
                                material(TagPrefix.cableGtDouble, GTMaterials.Aluminium, 16)),
                        listOf(GTMaterials.SolderingAlloy.getFluid(1152))),
                Spec("gtocore:quantum_mass_spectrum_array", GTORecipeTypes.ASSEMBLER_RECIPES, 1920L, 1200,
                        listOf(
                                item("gtceu:ev_macerator", 2),
                                part(GTItems.SENSOR_EV.get(), 4),
                                part(GTItems.EMITTER_EV.get(), 4),
                                circuit(CustomTags.EV_CIRCUITS, 8),
                                material(TagPrefix.plate, GTMaterials.Titanium, 16),
                                material(TagPrefix.plateDouble, GTMaterials.Titanium, 8),
                                material(TagPrefix.pipeSmallFluid, GTMaterials.Titanium, 16),
                                material(TagPrefix.pipeNormalFluid, GTMaterials.StainlessSteel, 8),
                                material(TagPrefix.cableGtSingle, GTMaterials.Aluminium, 16)),
                        listOf(GTMaterials.SolderingAlloy.getFluid(1152))),
                Spec("gtocore:superconducting_fusion_assembler", GTORecipeTypes.ASSEMBLER_RECIPES, 1920L, 1200,
                        listOf(
                                item("gtceu:ev_assembler", 2),
                                item("gtceu:hv_circuit_assembler", 2),
                                part(GTItems.ROBOT_ARM_EV.get(), 8),
                                part(GTItems.FIELD_GENERATOR_EV.get(), 2),
                                circuit(CustomTags.EV_CIRCUITS, 8),
                                material(TagPrefix.plateDouble, GTMaterials.Titanium, 16),
                                material(TagPrefix.plate, GTMaterials.StainlessSteel, 16),
                                material(TagPrefix.pipeLargeFluid, GTMaterials.StainlessSteel, 8),
                                material(TagPrefix.cableGtQuadruple, GTMaterials.Aluminium, 8)),
                        listOf(GTMaterials.SolderingAlloy.getFluid(1152))),
                Spec("gtocore:adaptive_net_energy_input_hatch", GTORecipeTypes.ASSEMBLER_RECIPES, 480L, 400,
                        listOf(
                                item("gtocore:hv_wireless_input_hatch", 1),
                                circuit(CustomTags.HV_CIRCUITS, 2),
                                part(GTItems.SENSOR_HV.get(), 1),
                                part(GTItems.VOLTAGE_COIL_HV.get(), 1),
                                material(TagPrefix.pipeSmallFluid, GTMaterials.StainlessSteel, 2),
                                material(TagPrefix.cableGtSingle, GTMaterials.Gold, 4),
                                material(TagPrefix.wireFine, GTMaterials.RedAlloy, 8),
                                material(TagPrefix.plate, GTMaterials.StainlessSteel, 4),
                                material(TagPrefix.foil, GTMaterials.Aluminium, 8)),
                        listOf(GTMaterials.SolderingAlloy.getFluid(288))),
                Spec("gtocore:adaptive_net_energy_output_hatch", GTORecipeTypes.ASSEMBLER_RECIPES, 480L, 400,
                        listOf(
                                item("gtocore:hv_wireless_output_hatch", 1),
                                circuit(CustomTags.HV_CIRCUITS, 2),
                                part(GTItems.EMITTER_HV.get(), 1),
                                part(GTItems.VOLTAGE_COIL_HV.get(), 1),
                                material(TagPrefix.pipeNormalFluid, GTMaterials.StainlessSteel, 2),
                                material(TagPrefix.cableGtQuadruple, GTMaterials.Gold, 2),
                                material(TagPrefix.wireFine, GTMaterials.RedAlloy, 8),
                                material(TagPrefix.plateDouble, GTMaterials.StainlessSteel, 2),
                                material(TagPrefix.foil, GTMaterials.Aluminium, 8)),
                        listOf(GTMaterials.SolderingAlloy.getFluid(288))),
                Spec("gtocore:adaptive_net_laser_target_hatch", GTORecipeTypes.ASSEMBLER_RECIPES, 480L, 400,
                        listOf(
                                item("gtocore:adaptive_net_energy_input_hatch", 1),
                                part(GTItems.SENSOR_HV.get(), 2),
                                part(GTItems.EMITTER_HV.get(), 1),
                                circuit(CustomTags.HV_CIRCUITS, 2),
                                material(TagPrefix.pipeSmallFluid, GTMaterials.StainlessSteel, 2),
                                material(TagPrefix.cableGtSingle, GTMaterials.Gold, 4),
                                material(TagPrefix.wireFine, GTMaterials.Gold, 8),
                                material(TagPrefix.plateDouble, GTMaterials.StainlessSteel, 2),
                                material(TagPrefix.foil, GTMaterials.Aluminium, 8)),
                        listOf(GTMaterials.SolderingAlloy.getFluid(288))),
                Spec("gtocore:adaptive_net_laser_source_hatch", GTORecipeTypes.ASSEMBLER_RECIPES, 480L, 400,
                        listOf(
                                item("gtocore:adaptive_net_energy_output_hatch", 1),
                                part(GTItems.EMITTER_HV.get(), 2),
                                part(GTItems.SENSOR_HV.get(), 1),
                                circuit(CustomTags.HV_CIRCUITS, 2),
                                material(TagPrefix.pipeNormalFluid, GTMaterials.StainlessSteel, 2),
                                material(TagPrefix.cableGtQuadruple, GTMaterials.Gold, 2),
                                material(TagPrefix.wireFine, GTMaterials.Gold, 8),
                                material(TagPrefix.plateDouble, GTMaterials.StainlessSteel, 2),
                                material(TagPrefix.foil, GTMaterials.Aluminium, 8)),
                        listOf(GTMaterials.SolderingAlloy.getFluid(288))),
                Spec("gtocore:adaptive_net_energy_terminal", GTORecipeTypes.ASSEMBLER_RECIPES, 480L, 400,
                        listOf(
                                item("gtceu:hv_machine_hull", 1),
                                part(CustomItems.WIRELESS_ENERGY_RECEIVE_COVER_HV.get(), 1),
                                part(GTItems.COVER_SCREEN.get(), 1),
                                circuit(CustomTags.HV_CIRCUITS, 4),
                                part(GTItems.RANDOM_ACCESS_MEMORY.get(), 4),
                                material(TagPrefix.pipeSmallFluid, GTMaterials.StainlessSteel, 2),
                                material(TagPrefix.cableGtSingle, GTMaterials.Gold, 4),
                                material(TagPrefix.wireFine, GTMaterials.RedAlloy, 8),
                                material(TagPrefix.plate, GTMaterials.Aluminium, 4)),
                        listOf(GTMaterials.SolderingAlloy.getFluid(288))),
                Spec("gtocore:net_data_stick", GTORecipeTypes.ASSEMBLER_RECIPES, 480L, 200,
                        listOf(
                                part(GTItems.TOOL_DATA_STICK.get(), 1),
                                part(CustomItems.WIRELESS_ENERGY_RECEIVE_COVER_HV.get(), 1),
                                circuit(CustomTags.HV_CIRCUITS, 1),
                                material(TagPrefix.wireFine, GTMaterials.Gold, 4),
                                material(TagPrefix.foil, GTMaterials.Aluminium, 4)),
                        listOf(GTMaterials.SolderingAlloy.getFluid(72))),
                Spec("gtocore:auto_radiation_hatch", GTORecipeTypes.ASSEMBLER_RECIPES, 1920L, 400,
                        listOf(
                                item("gtocore:radiation_hatch", 1),
                                part(GTItems.ROBOT_ARM_HV.get(), 2),
                                part(GTItems.CONVEYOR_MODULE_HV.get(), 2),
                                part(GTItems.SENSOR_HV.get(), 1),
                                circuit(CustomTags.HV_CIRCUITS, 2),
                                material(TagPrefix.plateDouble, GTMaterials.Lead, 8),
                                material(TagPrefix.pipeSmallFluid, GTMaterials.StainlessSteel, 2),
                                material(TagPrefix.cableGtSingle, GTMaterials.Copper, 4),
                                material(TagPrefix.wireFine, GTMaterials.Copper, 8)),
                        listOf(GTMaterials.SolderingAlloy.getFluid(144)))
        )
}
