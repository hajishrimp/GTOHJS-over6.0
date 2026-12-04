package com.gtohjs.recipes

import com.gtohjs.api.CraftingRecipeSource
import net.minecraft.resources.ResourceLocation
import net.minecraft.server.MinecraftServer

/** Existing shaped recipes presented through the unified method-mode catalog. */
object BuiltinCraftingRecipes : CraftingRecipeSource {
    override fun rawIds(): Collection<ResourceLocation> = CustomCraftingRecipeRegistration.rawRecipeIds()

    override fun register() = CustomCraftingRecipeRegistration.register()

    override fun validateLoaded() = CustomCraftingRecipeRegistration.validateLoaded()

    override fun validateServerRecipes(server: MinecraftServer) = CustomCraftingRecipeRegistration.validateServerRecipes(server)
}
