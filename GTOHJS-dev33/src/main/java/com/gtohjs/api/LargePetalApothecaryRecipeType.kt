package com.gtohjs.api

import appeng.api.stacks.AEItemKey
import com.gregtechceu.gtceu.GTCEu
import com.gregtechceu.gtceu.api.recipe.GTRecipeDefinition
import com.gregtechceu.gtceu.api.recipe.GTRecipeType
import com.gtohjs.GTOHJS
import com.gtohjs.compat.PetalRecipeAccess
import com.gtohjs.util.ModLog
import com.gtolib.api.recipe.RecipeBuilder
import net.minecraft.client.Minecraft
import net.minecraft.core.RegistryAccess
import net.minecraft.core.registries.BuiltInRegistries
import net.minecraft.resources.ResourceLocation
import net.minecraft.server.MinecraftServer
import net.minecraft.world.Container
import net.minecraft.world.item.ItemStack
import net.minecraft.world.item.crafting.Recipe
import net.minecraft.world.item.crafting.RecipeManager
import net.minecraft.world.item.crafting.RecipeType as VanillaRecipeType
import net.minecraftforge.fml.loading.FMLEnvironment

/** Converts Botania petal-apothecary recipes without a compile-time Botania dependency. */
class LargePetalApothecaryRecipeType(
    id: ResourceLocation,
    group: String,
    private val proxyType: VanillaRecipeType<*>
) : GTRecipeType(id, group, proxyType) {
    @Volatile
    private var representativeRecipeCount = 0

    @Volatile
    private var validatedProxyRecipeCount = 0

    override fun toGTrecipe(id: ResourceLocation?, recipe: Recipe<*>?): GTRecipeDefinition {
        val sourceId = id ?: throw NullPointerException("id")
        val source = recipe ?: throw NullPointerException("recipe")
        val builder = recipeBuilder(rawRecipeId(sourceId))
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
    override fun buildRepresentativeRecipes() {
        rebuildRepresentativeRecipes(currentRecipeManager())
    }

    @Synchronized
    fun synchronizeClientRecipes(manager: RecipeManager): List<GTRecipeDefinition> {
        rebuildRepresentativeRecipes(manager)
        val synchronizedRecipes = getRecipesInCategory(category)
            .filter { it.recipeType === this }
            .sortedBy { it.id.toString() }
        check(synchronizedRecipes.isNotEmpty()) { "No synchronized petal-apothecary recipes were found" }
        return java.util.List.copyOf(synchronizedRecipes)
    }

    private fun rebuildRepresentativeRecipes(manager: RecipeManager?) {
        PetalRecipeAccess.removeCategory(this, category)
        val addedIds = HashSet<ResourceLocation>()

        for (recipe in recipes.values.sortedBy { it.id.toString() }) {
            addRepresentativeRecipe(recipe, addedIds)
        }
        if (manager != null) {
            for ((id, recipe) in getProxyRecipes(manager).entries.sortedBy { it.key.toString() }) {
                addRepresentativeRecipe(toGTrecipe(id, recipe), addedIds)
            }
        }

        representativeRecipeCount = addedIds.size
        super.buildRepresentativeRecipes()
    }

    @Synchronized
    override fun clear() {
        super.clear()
        db = null
    }

    @Synchronized
    fun validateProxyRecipes(server: MinecraftServer): Int {
        val proxyEntries = getProxyRecipes(server.recipeManager).entries.sortedBy { it.key.toString() }
        check(proxyEntries.isNotEmpty()) { "No Botania petal-apothecary recipes were found" }

        for ((id, source) in proxyEntries) {
            val converted = toGTrecipe(id, source)
            validateConvertedRecipe(id, source, converted)
        }

        val validated = proxyEntries.size
        validatedProxyRecipeCount = validated
        rebuildRepresentativeRecipes(server.recipeManager)
        val categoryCount = getRecipesInCategory(category).size
        check(representativeRecipeCount >= validated && categoryCount >= validated) {
            "Incomplete petal-apothecary representatives for $registryName: proxy=$validated, " +
                "tracked=$representativeRecipeCount, category=$categoryCount"
        }

        ModLog.info(
            "Validated {} Botania petal-apothecary proxy recipes for {}; representatives={}, categoryRecipes={}",
            validated, registryName, representativeRecipeCount, categoryCount
        )
        return validated
    }

    fun proxyType(): VanillaRecipeType<*> = proxyType

    fun representativeRecipeCount(): Int = representativeRecipeCount

    fun validatedProxyRecipeCount(): Int = validatedProxyRecipeCount

    private fun addRepresentativeRecipe(recipe: GTRecipeDefinition?, addedIds: MutableSet<ResourceLocation>) {
        val id = recipe?.id ?: throw IllegalStateException("Null representative petal-apothecary recipe")
        if (addedIds.add(id)) addToMainCategory(recipe)
    }

    private fun validateConvertedRecipe(sourceId: ResourceLocation, source: Recipe<*>, converted: GTRecipeDefinition?) {
        check(converted != null && converted.recipeType === this) {
            "Invalid converted petal-apothecary recipe: $sourceId"
        }
        val expectedId = RecipeBuilder.getTypeID(rawRecipeId(sourceId), this)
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
        val type = proxyType as VanillaRecipeType<Recipe<Container>>
        return manager.getAllRecipesFor(type).associateBy { it.id }
    }

    /** Dedicated servers do not load Minecraft client classes. */
    private object ClientAccess {
        fun recipeManager(): RecipeManager? = Minecraft.getInstance().level?.recipeManager
    }

    companion object {
        const val EU_PER_TICK = 16L
        const val DURATION_TICKS = 100

        private fun rawRecipeId(sourceId: ResourceLocation): ResourceLocation =
            GTOHJS.id("${sourceId.namespace}/${sourceId.path}")

        private fun currentRecipeManager(): RecipeManager? {
            if (FMLEnvironment.dist.isClient) {
                ClientAccess.recipeManager()?.let { return it }
            }
            return GTCEu.getMinecraftServer()?.recipeManager
        }
    }
}
