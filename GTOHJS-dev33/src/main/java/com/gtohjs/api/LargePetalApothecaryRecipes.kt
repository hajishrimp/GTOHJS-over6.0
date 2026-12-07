package com.gtohjs.api

import appeng.api.stacks.AEItemKey
import com.gregtechceu.gtceu.api.recipe.GTRecipeDefinition
import com.gregtechceu.gtceu.api.recipe.GTRecipeType
import com.gtohjs.GTOHJS
import com.gtohjs.compat.PetalRecipeAccess
import com.gtohjs.util.ModLog
import com.gtolib.api.recipe.RecipeBuilder
import com.gtolib.api.recipe.RecipeType
import net.minecraft.core.RegistryAccess
import net.minecraft.core.registries.BuiltInRegistries
import net.minecraft.resources.ResourceLocation
import net.minecraft.server.MinecraftServer
import net.minecraft.world.Container
import net.minecraft.world.item.ItemStack
import net.minecraft.world.item.crafting.Recipe
import net.minecraft.world.item.crafting.RecipeManager
import net.minecraft.world.item.crafting.RecipeType as VanillaRecipeType

/** Converts Botania petal-apothecary recipes without a compile-time Botania dependency. */
class LargePetalApothecaryRecipes(
    val type: RecipeType,
    val proxyType: VanillaRecipeType<*>
) {
    fun convert(sourceId: ResourceLocation, source: Recipe<*>): GTRecipeDefinition {
        // Use the GTM builder for runtime proxies, as in the original conversion.
        val builder = (type as GTRecipeType).recipeBuilder(rawRecipeId(sourceId))
        for (ingredient in source.ingredients) {
            builder.inputItems(ingredient)
        }

        val reagent = PetalRecipeAccess.getReagent(source)
        check(!reagent.isEmpty) { "Empty petal-apothecary reagent: $sourceId" }
        builder.inputItems(reagent)

        val registryAccess = RegistryAccess.fromRegistryOfRegistries(BuiltInRegistries.REGISTRY)
        val output: ItemStack? = source.getResultItem(registryAccess)
        check(output != null && !output.isEmpty) { "Empty petal-apothecary output: $sourceId" }

        return builder.outputItems(output.copy())
            .EUt(EU_PER_TICK)
            .duration(DURATION_TICKS)
            .build()
    }

    @Synchronized
    fun synchronizeClientRecipes(manager: RecipeManager): List<GTRecipeDefinition> {
        val synchronizedRecipes = rebuildRepresentativeRecipes(manager)
        check(synchronizedRecipes.isNotEmpty()) { "No synchronized petal-apothecary recipes were found" }
        return java.util.List.copyOf(synchronizedRecipes)
    }

    private fun rebuildRepresentativeRecipes(manager: RecipeManager): List<GTRecipeDefinition> {
        val representatives = (type.recipes.values +
            getProxyRecipes(manager).map { (id, source) -> convert(id, source) })
            .distinctBy { it.id }
            .sortedBy { it.id.toString() }
        PetalRecipeAccess.removeCategory(type, type.category)
        representatives.forEach(type::addToMainCategory)
        return representatives
    }

    @Synchronized
    fun validateProxyRecipes(server: MinecraftServer): Int {
        val proxyEntries = getProxyRecipes(server.recipeManager).entries.sortedBy { it.key.toString() }
        check(proxyEntries.isNotEmpty()) { "No Botania petal-apothecary recipes were found" }

        for ((id, source) in proxyEntries) {
            val converted = convert(id, source)
            validateConvertedRecipe(id, source, converted)
        }

        val validated = proxyEntries.size
        ModLog.info(
            "Validated {} Botania petal-apothecary proxy recipes for {}",
            validated, type.registryName
        )
        return validated
    }

    private fun validateConvertedRecipe(sourceId: ResourceLocation, source: Recipe<*>, converted: GTRecipeDefinition?) {
        check(converted != null && converted.recipeType === type) {
            "Invalid converted petal-apothecary recipe: $sourceId"
        }
        val expectedId = RecipeBuilder.getTypeID(rawRecipeId(sourceId), type)
        check(expectedId == converted.id) {
            "Unexpected converted recipe id for $sourceId: expected=$expectedId, actual=${converted.id}"
        }
        check(converted.eut == EU_PER_TICK && converted.duration == DURATION_TICKS) {
            "Unexpected power or duration for $sourceId: EUt=${converted.eut}, duration=${converted.duration}"
        }

        val expectedInputs = source.ingredients.size + 1
        val inputs = converted.itemInputs
        val actualInputs = (0 until inputs.size()).sumOf { inputs.amount(it) }
        check(expectedInputs <= 17 && actualInputs == expectedInputs.toLong()) {
            "Unexpected item input count for $sourceId: expected=$expectedInputs, actual=$actualInputs"
        }
        val outputs = converted.itemOutputs
        check(outputs.size() == 1 && outputs.outputKey(0) is AEItemKey && outputs.amount(0) > 0L) {
            "Missing converted item output: $sourceId"
        }
        check(converted.fluidInputs.isEmpty() && converted.fluidOutputs.isEmpty()) {
            "Unexpected fluid content in $sourceId"
        }

        check(converted.recipeExtensions.isEmpty() && converted.tickRecipeExtensions.isEmpty()) {
            "Converted petal-apothecary recipe contains unexpected extensions: $sourceId"
        }
    }

    private fun getProxyRecipes(manager: RecipeManager): Map<ResourceLocation, Recipe<*>> {
        @Suppress("UNCHECKED_CAST")
        val recipeType = proxyType as VanillaRecipeType<Recipe<Container>>
        return manager.getAllRecipesFor(recipeType).associateBy { it.id }
    }

    companion object {
        const val EU_PER_TICK = 16L
        const val DURATION_TICKS = 100

        private fun rawRecipeId(sourceId: ResourceLocation): ResourceLocation =
            GTOHJS.id("${sourceId.namespace}/${sourceId.path}")

    }
}
