package com.gtohjs.recipes

import com.gregtechceu.gtceu.data.recipe.VanillaRecipeHelper
import com.gregtechceu.gtceu.data.recipe.builder.ShapedRecipeBuilder
import com.gtohjs.GTOHJS
import com.gtohjs.api.CraftingRecipeSource
import com.gtohjs.bootstrap.SolarStationRegistration
import com.gtohjs.util.ModLog
import net.minecraft.resources.ResourceLocation
import net.minecraft.server.MinecraftServer
import net.minecraft.world.entity.player.Player
import net.minecraft.world.inventory.AbstractContainerMenu
import net.minecraft.world.inventory.TransientCraftingContainer
import net.minecraft.world.item.ItemStack
import net.minecraft.world.item.crafting.CraftingRecipe
import net.minecraft.world.item.crafting.RecipeType

/** Machine markers and the vertical solar panel assembly. */
object AcquisitionCraftingRecipes : CraftingRecipeSource {
    private val panelId = GTOHJS.id("acquisition/ad_astra_solar_panel")
    private const val COLLECTOR = "gtocore:solar_heat_collector_pipe_casing"
    private const val FRAME = "gtceu:steel_frame"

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

    override fun rawIds(): Collection<ResourceLocation> = markers.map(Marker::rawId) + panelId

    override fun register() {
        check(!registered) { "Acquisition crafting recipes registered twice" }
        for (marker in markers) {
            VanillaRecipeHelper.addShapedRecipe(
                marker.rawId(), AcquisitionRecipes.requireStack(marker.output(), 1),
                "M", 'M', AcquisitionRecipes.requireStack(marker.machine, 1)
            )
        }
        VanillaRecipeHelper.addShapedRecipe(
            panelId, AcquisitionRecipes.requireStack(SolarStationRegistration.PANEL, 1),
            "C", "F",
            'C', AcquisitionRecipes.requireStack(COLLECTOR, 1),
            'F', AcquisitionRecipes.requireStack(FRAME, 1)
        )
        registered = true
        ModLog.info("Registered three machine markers and the Ad Astra solar panel recipe")
    }

    override fun validateLoaded() {
        check(registered) { "Acquisition crafting recipes were not registered" }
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
        val panel = server.recipeManager.byKey(ShapedRecipeBuilder(panelId).id).orElse(null) as? CraftingRecipe
            ?: error("Missing solar panel recipe: $panelId")
        val result = panel.getResultItem(server.registryAccess())
        val expected = AcquisitionRecipes.requireStack(SolarStationRegistration.PANEL, 1)
        check(ItemStack.isSameItemSameTags(result, expected) && result.count == 1) {
            "Incorrect solar panel output: ${panel.id}"
        }
        val collector = AcquisitionRecipes.requireStack(COLLECTOR, 1)
        val frame = AcquisitionRecipes.requireStack(FRAME, 1)
        for (slot in 0 until 6) {
            grid.clearContent()
            grid.setItem(slot, collector.copy())
            grid.setItem(slot + 3, frame.copy())
            check(panel.matches(grid, server.overworld())) { "Solar panel must have the collector above the frame" }
            for (candidate in recipes) {
                check(candidate.id == panel.id || !candidate.matches(grid, server.overworld())) {
                    "Solar panel crafting conflict with ${candidate.id}"
                }
            }
        }
        grid.clearContent()
        grid.setItem(0, frame.copy())
        grid.setItem(3, collector.copy())
        check(!panel.matches(grid, server.overworld())) { "Inverted solar panel recipe" }
        grid.clearContent()
        grid.setItem(0, collector)
        grid.setItem(1, frame)
        check(!panel.matches(grid, server.overworld())) { "Horizontal solar panel recipe" }
        AcquisitionRecipes.validateServerConflicts()
        ModLog.info("Validated three machine markers and all six solar panel crafting positions")
    }
}
