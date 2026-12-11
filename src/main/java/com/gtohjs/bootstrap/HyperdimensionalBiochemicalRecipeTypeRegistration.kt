package com.gtohjs.bootstrap

import com.gregtechceu.gtceu.GTCEu
import com.gregtechceu.gtceu.api.gui.GuiTextures
import com.gregtechceu.gtceu.api.recipe.handler.IO
import com.gregtechceu.gtceu.api.recipe.info.FluidRecipeInfo
import com.gregtechceu.gtceu.api.recipe.info.ItemRecipeInfo
import com.gregtechceu.gtceu.api.registry.GTRegistries
import com.gregtechceu.gtceu.common.data.GTRecipeTypes
import com.gregtechceu.gtceu.common.data.GTSoundEntries
import com.gtohjs.util.ModLog
import com.gtolib.api.recipe.RecipeType
import com.gtolib.utils.register.RecipeTypeRegisterUtils
import net.minecraft.resources.ResourceLocation

import com.lowdragmc.lowdraglib.gui.texture.ProgressTexture.FillDirection.LEFT_TO_RIGHT

/** Registers the independent recipe page for the hyperdimensional biochemical factory. */
object HyperdimensionalBiochemicalRecipeTypeRegistration {
    enum class State { NOT_STARTED, REGISTERING, REGISTERED, FAILED }

    const val RECIPE_TYPE_PATH = "hyperdimensional_biochemical_processing"
    @JvmField
    val RECIPE_TYPE_ID: ResourceLocation = GTCEu.id(RECIPE_TYPE_PATH)
    const val ITEM_INPUTS = 9
    const val ITEM_OUTPUTS = 18
    const val FLUID_INPUTS = 9
    const val FLUID_OUTPUTS = 3

    @Volatile
    private var state = State.NOT_STARTED

    @Volatile
    private var definition: RecipeType? = null

    /** Called before GTO freezes its recipe-type registry. */
    @JvmStatic
    @Synchronized
    fun register() {
        if (state == State.REGISTERED || state == State.REGISTERING) {
            return
        }
        state = State.REGISTERING
        try {
            val existing = GTRegistries.RECIPE_TYPES.get(RECIPE_TYPE_ID)
            if (existing != null) {
                val recipeType = existing as? RecipeType
                    ?: throw IllegalStateException("Existing recipe type is not a GTO RecipeType: " + existing)
                definition = recipeType
            } else {
                definition = RecipeTypeRegisterUtils.register(
                                RECIPE_TYPE_PATH,
                                "超维度生化处理",
                                GTRecipeTypes.MULTIBLOCK).apply {
                    setEUIO(IO.IN)
                    setMaxIOSize(ITEM_INPUTS, ITEM_OUTPUTS, FLUID_INPUTS, FLUID_OUTPUTS)
                    setProgressBar(GuiTextures.PROGRESS_BAR_ARROW_MULTIPLE, LEFT_TO_RIGHT)
                    setSound(GTSoundEntries.CHEMICAL)
                }
            }
            validate(definition)
            state = State.REGISTERED
            ModLog.info("Registered recipe type {}; itemIO={}/{}, fluidIO={}/{}",
                    RECIPE_TYPE_ID, ITEM_INPUTS, ITEM_OUTPUTS, FLUID_INPUTS, FLUID_OUTPUTS)
        } catch (error: Exception) {
            state = State.FAILED
            definition = null
            ModLog.error("Hyperdimensional biochemical recipe type registration failed", error)
            if (error is RuntimeException) {
                throw error
            }
            throw IllegalStateException("Hyperdimensional biochemical recipe type registration failed", error)
        }
    }

    private fun validate(candidate: RecipeType?) {
        if (candidate == null || !RECIPE_TYPE_ID.equals(candidate.registryName)) {
            throw IllegalStateException("Unexpected hyperdimensional biochemical recipe type: " + candidate)
        }
        if (!GTRecipeTypes.MULTIBLOCK.equals(candidate.group)) {
            throw IllegalStateException("Hyperdimensional biochemical recipes are not multiblock recipes")
        }
        if (candidate.getMaxInputs(ItemRecipeInfo.INSTANCE) != ITEM_INPUTS ||
                candidate.getMaxOutputs(ItemRecipeInfo.INSTANCE) != ITEM_OUTPUTS ||
                candidate.getMaxInputs(FluidRecipeInfo.INSTANCE) != FLUID_INPUTS ||
                candidate.getMaxOutputs(FluidRecipeInfo.INSTANCE) != FLUID_OUTPUTS ||
                candidate.getRecipeUI() == null ||
                GTRegistries.RECIPE_TYPES.get(RECIPE_TYPE_ID) !== candidate) {
            throw IllegalStateException("Unexpected hyperdimensional biochemical recipe UI configuration")
        }
    }

    @JvmStatic
    @Synchronized
    fun validateLoaded() {
        val definition = definition
        if (state != State.REGISTERED || definition == null) {
            throw IllegalStateException(
                    "Hyperdimensional biochemical recipe type was not registered; state=" + state)
        }
        validate(definition)
    }

    @JvmStatic
    fun definition(): RecipeType {
        val definition = definition
        if (definition == null) {
            throw IllegalStateException(
                    "Hyperdimensional biochemical recipe type is not registered; state=" + state)
        }
        return definition
    }

    @JvmStatic
    fun state(): State = state
}
