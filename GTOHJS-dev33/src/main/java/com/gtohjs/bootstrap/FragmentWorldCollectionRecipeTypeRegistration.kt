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

/** Registers the GTO recipe page used by the fragment-world collection machines. */
object FragmentWorldCollectionRecipeTypeRegistration {
    enum class State {
        NOT_STARTED,
        REGISTERING,
        REGISTERED,
        FAILED
    }

    const val RECIPE_TYPE_PATH = "fragment_world_collection"
    @JvmField
    val RECIPE_TYPE_ID: ResourceLocation = GTCEu.id(RECIPE_TYPE_PATH)

    @Volatile
    private var state = State.NOT_STARTED

    @Volatile
    private var definition: RecipeType? = null

    /** Called immediately before GTO finishes registering its own recipe types. */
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
                                "碎片世界采集",
                                GTRecipeTypes.MULTIBLOCK).apply {
                    setEUIO(IO.IN)
                    setMaxIOSize(3, 12, 1, 1)
                    setMaxTooltips(1)
                    setProgressBar(GuiTextures.PROGRESS_BAR_MACERATE, LEFT_TO_RIGHT)
                    setSound(GTSoundEntries.MINER)
                }
            }

            validate(definition)
            state = State.REGISTERED
            ModLog.info("Registered recipe type {}; itemIO=3/12, fluidIO=1/1", RECIPE_TYPE_ID)
        } catch (error: Exception) {
            state = State.FAILED
            definition = null
            ModLog.error("Fragment-world collection recipe type registration failed", error)
            if (error is RuntimeException) {
                throw error
            }
            throw IllegalStateException("Fragment-world collection recipe type registration failed", error)
        }
    }

    private fun validate(candidate: RecipeType?) {
        if (candidate == null || !RECIPE_TYPE_ID.equals(candidate.registryName)) {
            throw IllegalStateException("Unexpected fragment-world recipe type: " + candidate)
        }
        if (!GTRecipeTypes.MULTIBLOCK.equals(candidate.group)) {
            throw IllegalStateException("Fragment-world recipes are not in the multiblock group")
        }
        if (candidate.getMaxInputs(ItemRecipeInfo.INSTANCE) != 3 ||
                candidate.getMaxOutputs(ItemRecipeInfo.INSTANCE) != 12 ||
                candidate.getMaxInputs(FluidRecipeInfo.INSTANCE) != 1 ||
                candidate.getMaxOutputs(FluidRecipeInfo.INSTANCE) != 1 ||
                candidate.getRecipeUI() == null) {
            throw IllegalStateException("Unexpected fragment-world recipe UI configuration")
        }
    }

    @JvmStatic
    @Synchronized
    fun validateLoaded() {
        val definition = definition
        if (state != State.REGISTERED || definition == null) {
            throw IllegalStateException("Fragment-world recipe type was not registered; state=" + state)
        }
        validate(definition)
    }

    @JvmStatic
    fun definition(): RecipeType {
        val definition = definition
        if (definition == null) {
            throw IllegalStateException("Fragment-world recipe type is not registered; state=" + state)
        }
        return definition
    }

    @JvmStatic
    fun state(): State = state
}
