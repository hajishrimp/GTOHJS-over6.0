package com.gtohjs.recipes

import com.gregtechceu.gtceu.data.recipe.VanillaRecipeHelper
import com.gregtechceu.gtceu.data.recipe.builder.ShapedRecipeBuilder
import com.gtohjs.GTOHJS
import com.gtohjs.api.CraftingRecipeSource
import com.gtohjs.util.ModLog
import net.minecraft.resources.ResourceLocation
import net.minecraft.server.MinecraftServer
import net.minecraft.world.entity.player.Player
import net.minecraft.world.inventory.AbstractContainerMenu
import net.minecraft.world.inventory.TransientCraftingContainer
import net.minecraft.world.item.ItemStack
import net.minecraft.world.item.crafting.CraftingRecipe
import net.minecraft.world.item.crafting.RecipeType

/** Three machine-to-marker recipes in the established shaped-crafting lifecycle. */
object AcquisitionCraftingRecipes : CraftingRecipeSource {
    private data class Marker(val path: String, val machine: String) {
        fun rawId(): ResourceLocation = GTOHJS.id("acquisition/$path")
        fun finalId(): ResourceLocation = ShapedRecipeBuilder(rawId()).id
        fun output(): String = "gtohjs:$path"
    }

    private val markers = listOf(
        Marker("biochemical_extraction_marker", "gtocore:biochemical_extraction"),
        Marker("biochemical_reaction_marker", "gtocore:biochemical_reaction"),
        Marker("incubator_marker", "gtocore:large_incubator")
    )
    private var registered = false

    override fun rawIds(): Collection<ResourceLocation> = markers.map(Marker::rawId)

    override fun register() {
        check(!registered) { "Acquisition marker recipes registered twice" }
        for (marker in markers) {
            VanillaRecipeHelper.addShapedRecipe(
                marker.rawId(), AcquisitionRecipes.requireStack(marker.output(), 1),
                "M", 'M', AcquisitionRecipes.requireStack(marker.machine, 1)
            )
        }
        registered = true
        ModLog.info("Registered three approved machine-to-marker crafting recipes")
    }

    override fun validateLoaded() {
        check(registered) { "Acquisition marker recipes were not registered" }
    }

    override fun validateServerRecipes(server: MinecraftServer) {
        validateLoaded()
        val menu = object : AbstractContainerMenu(null, -1) {
            override fun quickMoveStack(player: Player, index: Int): ItemStack = ItemStack.EMPTY
            override fun stillValid(player: Player): Boolean = false
        }
        val grid = TransientCraftingContainer(menu, 3, 3)
        val recipes = server.recipeManager.getAllRecipesFor(RecipeType.CRAFTING)
        for (marker in markers) {
            val loaded = server.recipeManager.byKey(marker.finalId()).orElse(null)
            val expected = AcquisitionRecipes.requireStack(marker.output(), 1)
            val own = loaded as? CraftingRecipe ?: error("Invalid finalized marker recipe: ${marker.finalId()}")
            val output = own.getResultItem(server.registryAccess())
            check(ItemStack.isSameItemSameTags(output, expected) && output.count == 1) {
                "Invalid finalized marker recipe: ${marker.finalId()}"
            }
            for (slot in 0 until 9) {
                grid.clearContent()
                grid.setItem(slot, AcquisitionRecipes.requireStack(marker.machine, 1))
                check(own.matches(grid, server.overworld())) {
                    "Marker recipe does not match single-cell input: ${own.id}"
                }
                for (candidate in recipes) {
                    check(candidate.id == own.id || !candidate.matches(grid, server.overworld())) {
                        "Marker crafting conflict: ${own.id} also matches ${candidate.id}"
                    }
                }
            }
        }
        AcquisitionRecipes.validateServerConflicts()
        ModLog.info("Validated three marker recipes and all nine single-cell crafting positions")
    }
}
