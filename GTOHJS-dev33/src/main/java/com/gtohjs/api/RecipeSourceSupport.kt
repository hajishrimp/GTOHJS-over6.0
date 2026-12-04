package com.gtohjs.api

import com.gregtechceu.gtceu.api.registry.GTRegistries
import com.gtolib.api.recipe.RecipeType
import net.minecraft.nbt.TagParser
import net.minecraft.resources.ResourceLocation
import net.minecraft.world.item.ItemStack
import net.minecraftforge.fluids.FluidStack
import net.minecraftforge.registries.ForgeRegistries

/** Runtime helpers used by Java classes written by the in-game recipe generator. */
object RecipeSourceSupport {
    /** Resolves an existing GTO/GTCEu recipe type without guessing a Java constant name. */
    @JvmStatic
    fun recipeType(id: String): RecipeType {
        val key = ResourceLocation.tryParse(id)
        val resolved = key?.let { GTRegistries.RECIPE_TYPES[it] }
        return resolved as? RecipeType ?: error("Recipe type is not a GTO RecipeType: $id")
    }

    @JvmStatic
    fun itemStack(id: String, amount: Int, snbt: String?): ItemStack {
        val item = ResourceLocation.tryParse(id)?.let { ForgeRegistries.ITEMS.getValue(it) }
        require(item != null && amount > 0) { "Invalid generated item stack: $id x$amount" }
        return ItemStack(item, amount).apply {
            if (!snbt.isNullOrBlank()) {
                try {
                    tag = TagParser.parseTag(snbt)
                } catch (error: Exception) {
                    throw IllegalArgumentException("Invalid generated item NBT for $id", error)
                }
            }
        }
    }

    @JvmStatic
    fun fluidStack(id: String, amount: Int, snbt: String?): FluidStack {
        val fluid = ResourceLocation.tryParse(id)?.let { ForgeRegistries.FLUIDS.getValue(it) }
        require(fluid != null && amount > 0) { "Invalid generated fluid stack: $id x$amount" }
        return FluidStack(fluid, amount).apply {
            if (!snbt.isNullOrBlank()) {
                try {
                    tag = TagParser.parseTag(snbt)
                } catch (error: Exception) {
                    throw IllegalArgumentException("Invalid generated fluid NBT for $id", error)
                }
            }
        }
    }
}
