package com.gtohjs.api

import com.gregtechceu.gtceu.api.recipe.GTRecipeDefinition
import com.gregtechceu.gtceu.api.registry.GTRegistries
import com.gto.datasynclib.datastream.DataComponentKey
import com.gto.datasynclib.datastream.codec.StreamCodec
import com.gtocore.config.GTORules
import com.gtolib.api.recipe.RecipeBuilder
import com.gtolib.api.recipe.RecipeType
import io.netty.buffer.Unpooled
import net.minecraft.nbt.TagParser
import net.minecraft.network.FriendlyByteBuf
import net.minecraft.resources.ResourceLocation
import net.minecraft.world.item.ItemStack
import net.minecraftforge.fluids.FluidStack
import net.minecraftforge.registries.ForgeRegistries
import java.util.Base64

/** Runtime helpers used by Java classes written by the in-game recipe generator. */
object RecipeSourceSupport {
    /** Matches dev33 RecipeBuilder.save() for recipes that do not generate mana. */
    internal fun matchesNativeDuration(recipe: GTRecipeDefinition, baseTicks: Int): Boolean {
        val type = recipe.recipeType as RecipeType
        val expectedTicks = if (type.`ㅤ࣯ࣴ࣪` || type.isNoSearch || type.isScanner || recipe.eut < 0) {
            baseTicks
        } else {
            (baseTicks * GTORules.RECIPE_DURATION.`ㅤࣦࣵࣥ`()).toInt().coerceAtLeast(1)
        }
        return recipe.duration == expectedTicks
    }

    /** Temporarily opts one save out of the native duration rule. */
    internal fun preserveFinalDuration(type: RecipeType): RecipeType? {
        if (type.`ㅤ࣯ࣴ࣪`) return null
        type.`ㅤ࣯ࣴ࣪` = true
        return type
    }

    internal fun restoreDurationRule(type: RecipeType?) {
        type?.`ㅤ࣯ࣴ࣪` = false
    }

    // GTO's .gtrb codec represents complete definitions rather than references to registered recipes.
    private val draftCodec: StreamCodec<FriendlyByteBuf, List<GTRecipeDefinition>> by lazy {
        val type = Class.forName("com.gtolib.ㅤ࣭ࣨࣷ")
        @Suppress("UNCHECKED_CAST")
        (type.getField("ㅤࣺ࣬ࣾ").get(null) as StreamCodec<FriendlyByteBuf, List<GTRecipeDefinition>>)
    }

    internal fun encodeDraft(definition: GTRecipeDefinition): String {
        val buffer = FriendlyByteBuf(Unpooled.buffer())
        try {
            draftCodec.encode(buffer, listOf(definition))
            val bytes = ByteArray(buffer.readableBytes())
            buffer.readBytes(bytes)
            return Base64.getEncoder().encodeToString(bytes)
        } finally {
            buffer.release()
        }
    }

    /** Configures the registry's builder from the complete native recipe embedded in a draft class. */
    @JvmStatic
    fun configureDraft(builder: RecipeBuilder, payload: String) {
        val buffer = FriendlyByteBuf(Unpooled.wrappedBuffer(Base64.getDecoder().decode(payload)))
        val definition = try {
            draftCodec.decode(buffer).single()
        } finally {
            buffer.release()
        }
        require(definition.recipeType === builder.recipeType) { "Draft recipe type does not match builder" }
        require(definition.id == RecipeBuilder.getTypeID(builder.id, builder.recipeType)) {
            "Draft recipe ID ${definition.id} does not match builder ID ${builder.id}"
        }

        builder.itemInputs.clear().addAll(definition.itemInputs)
        builder.itemOutputs.clear().addAll(definition.itemOutputs)
        builder.fluidInputs.clear().addAll(definition.fluidInputs)
        builder.fluidOutputs.clear().addAll(definition.fluidOutputs)
        if (builder.conditions.isNotEmpty()) builder.conditions.clear()
        if (builder.recipeExtensions.isNotEmpty()) builder.recipeExtensions.clear()
        if (builder.tickRecipeExtensions.isNotEmpty()) builder.tickRecipeExtensions.clear()
        if (builder.modifiers.isNotEmpty()) builder.modifiers.clear()
        if (builder.data.isNotEmpty()) builder.data.clear()
        definition.conditions.forEach(builder::addCondition)
        definition.recipeExtensions.forEach(builder::addExtension)
        definition.tickRecipeExtensions.forEach(builder::addTickExtension)
        definition.recipeModifiers.forEach(builder::addModifier)
        definition.data.fastForEach { key, value ->
            @Suppress("UNCHECKED_CAST")
            builder.addData(key as DataComponentKey<Any?>, value)
        }
        builder.category(definition.recipeCategory)
            .chanceFunction(definition.chanceFunction)
            .EUt(definition.eut)
            .tier(definition.tier)
            .duration(definition.duration)
            .priority(definition.priority)
    }

    /** Indexes successfully registered draft outputs for GTO's recipe scanning and wildcard matching. */
    @JvmStatic
    fun indexDraftOutputs(definition: GTRecipeDefinition) {
        val type = definition.recipeType as RecipeType
        for (slot in 0 until definition.itemOutputs.size()) {
            type.itemsCanBeProduced.add(definition.itemOutputs.ingredient(slot).outputKey().uid)
        }
        for (slot in 0 until definition.fluidOutputs.size()) {
            type.fluidsCanBeProduced.add(definition.fluidOutputs.ingredient(slot).outputKey().uid)
        }
    }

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
