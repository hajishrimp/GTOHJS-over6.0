package com.gtohjs.gtl

import com.gregtechceu.gtceu.GTCEu
import com.gregtechceu.gtceu.api.gui.GuiTextures
import com.gregtechceu.gtceu.api.recipe.GTRecipeType
import com.gregtechceu.gtceu.api.recipe.handler.IO
import com.gregtechceu.gtceu.api.recipe.info.FluidRecipeInfo
import com.gregtechceu.gtceu.api.recipe.info.ItemRecipeInfo
import com.gregtechceu.gtceu.api.registry.GTRegistries
import com.gregtechceu.gtceu.api.sound.SoundEntry
import com.gregtechceu.gtceu.common.data.GTRecipeTypes
import com.gregtechceu.gtceu.common.data.GTSoundEntries

import com.gtohjs.util.ModLog
import com.gtolib.api.recipe.RecipeType
import com.gtolib.utils.register.RecipeTypeRegisterUtils

import net.minecraft.resources.ResourceLocation

import com.lowdragmc.lowdraglib.gui.texture.ProgressTexture.FillDirection.LEFT_TO_RIGHT

/**
 * GTL-EnhancedCore 移植所需的专属配方类型。
 *
 * <p>上游没有这些类型，故按本工程既有范式
 * （见 {@link OneStopRareEarthRecipeTypeRegistration}）新建：
 * <ul>
 *   <li>{@code gtceu:platinum_refining} —— 铂系精炼矩阵</li>
 *   <li>{@code gtceu:exotic_proliferation} —— 龙式场约束增殖核心</li>
 * </ul>
 *
 * <p>其余机器用到的类型上游均已存在，直接从 {@code GTRecipeTypes} / {@code GTORecipeTypes}
 * 引用，不在此重复注册。
 */
object GtlPortedRecipeTypeRegistration {

    enum class State { NOT_STARTED, REGISTERING, REGISTERED, FAILED }

    /** GTL source: one item input and six item outputs; no fluids. */
    @JvmField
    val PLATINUM_REFINING_ID: ResourceLocation = GTCEu.id("platinum_refining")
    /** GTL source: two item inputs, one item output and one fluid input. */
    @JvmField
    val EXOTIC_PROLIFERATION_ID: ResourceLocation = GTCEu.id("exotic_proliferation")

    private const val PLATINUM_REFINING_PATH = "platinum_refining"
    private const val EXOTIC_PROLIFERATION_PATH = "exotic_proliferation"

    @Volatile
    private var state = State.NOT_STARTED
    @Volatile
    private var platinumRefining: GTRecipeType? = null
    @Volatile
    private var exoticProliferation: GTRecipeType? = null
    @JvmField
    val CHEMICAL_DISTORT_ID: ResourceLocation = GTCEu.id("chemical_distort")
    @Volatile
    private var chemicalDistort: RecipeType? = null

    /** 必须在 GTCEu 的 GTRecipeType 注册事件里调用；注册表冻结后再注册会崩。 */
    @JvmStatic
    @Synchronized
    fun register() {
        if (state == State.REGISTERED || state == State.REGISTERING) {
            return
        }
        state = State.REGISTERING
        try {
            val distort = registerOrReuse(CHEMICAL_DISTORT_ID, "chemical_distort",
                    GtlPortedMachineText.recipeNameCn("chemical_distort"), 9, 9, 9, 9, GTSoundEntries.CHEMICAL) as RecipeType
            chemicalDistort = distort
            distort.addDataInfo(RecipeTypeRegisterUtils.TEMPERATURE)
                    .addDataInfo(RecipeTypeRegisterUtils.COIL)
                    .setUiBuilder(RecipeTypeRegisterUtils.COIL_UI)
            validate(chemicalDistort, CHEMICAL_DISTORT_ID, 9, 9, 9, 9)
            platinumRefining = registerOrReuse(PLATINUM_REFINING_ID, PLATINUM_REFINING_PATH,
                    GtlPortedMachineText.recipeNameCn(PLATINUM_REFINING_PATH), 1, 6, 0, 0, GTSoundEntries.CHEMICAL)
            exoticProliferation = registerOrReuse(EXOTIC_PROLIFERATION_ID, EXOTIC_PROLIFERATION_PATH,
                    GtlPortedMachineText.recipeNameCn(EXOTIC_PROLIFERATION_PATH), 2, 1, 1, 0, GTSoundEntries.CHEMICAL)

            validate(platinumRefining, PLATINUM_REFINING_ID, 1, 6, 0, 0)
            validate(exoticProliferation, EXOTIC_PROLIFERATION_ID, 2, 1, 1, 0)

            state = State.REGISTERED
            ModLog.info("Registered GTL ported recipe types: {}, {}, {}",
                    PLATINUM_REFINING_ID, EXOTIC_PROLIFERATION_ID, CHEMICAL_DISTORT_ID)
        } catch (error: Exception) {
            state = State.FAILED
            platinumRefining = null
            exoticProliferation = null
            chemicalDistort = null
            ModLog.error("GTL ported recipe type registration failed", error)
            if (error is RuntimeException) {
                throw error
            }
            throw IllegalStateException("GTL ported recipe type registration failed", error)
        }
    }

    private fun registerOrReuse(id: ResourceLocation, path: String, cnName: String, itemIn: Int, itemOut: Int, fluidIn: Int, fluidOut: Int, sound: SoundEntry): GTRecipeType {
        val existing = GTRegistries.RECIPE_TYPES.get(id)
        if (existing != null) {
            val recipeType = existing as? RecipeType
                ?: throw IllegalStateException("Existing recipe type is not a GTO RecipeType: " + existing)
            return recipeType
        }
        return RecipeTypeRegisterUtils.register(path, cnName, GTRecipeTypes.MULTIBLOCK)
                .setEUIO(IO.IN)
                .setMaxIOSize(itemIn, itemOut, fluidIn, fluidOut)
                .setProgressBar(GuiTextures.PROGRESS_BAR_ARROW_MULTIPLE, LEFT_TO_RIGHT)
                .setSound(sound)
    }

    private fun validate(candidate: GTRecipeType?, expected: ResourceLocation, itemIn: Int, itemOut: Int, fluidIn: Int, fluidOut: Int) {
        if (candidate == null || !expected.equals(candidate.registryName)) {
            throw IllegalStateException("Unexpected recipe type: " + candidate + ", expected " + expected)
        }
        if (!GTRecipeTypes.MULTIBLOCK.equals(candidate.group)) {
            throw IllegalStateException("Expected multiblock recipe group for " + expected
                    + ", got " + candidate.group)
        }
        if (candidate.getMaxInputs(ItemRecipeInfo.INSTANCE) != itemIn
                || candidate.getMaxOutputs(ItemRecipeInfo.INSTANCE) != itemOut
                || candidate.getMaxInputs(FluidRecipeInfo.INSTANCE) != fluidIn
                || candidate.getMaxOutputs(FluidRecipeInfo.INSTANCE) != fluidOut) {
            throw IllegalStateException("Unexpected IO limits for " + expected)
        }
        if (candidate.getRecipeUI() == null) {
            throw IllegalStateException("Recipe UI was not created for " + expected)
        }
    }

    @JvmStatic
    @Synchronized
    fun validateLoaded() {
        if (state != State.REGISTERED) {
            throw IllegalStateException("GTL ported recipe types were not registered; state=" + state)
        }
        validate(platinumRefining, PLATINUM_REFINING_ID, 1, 6, 0, 0)
        validate(exoticProliferation, EXOTIC_PROLIFERATION_ID, 2, 1, 1, 0)
        validate(chemicalDistort, CHEMICAL_DISTORT_ID, 9, 9, 9, 9)
    }

    @JvmStatic
    fun platinumRefining(): GTRecipeType { return require(platinumRefining, PLATINUM_REFINING_ID) }

    @JvmStatic
    fun exoticProliferation(): GTRecipeType { return require(exoticProliferation, EXOTIC_PROLIFERATION_ID) }

    @JvmStatic
    fun chemicalDistort(): RecipeType { return require(chemicalDistort, CHEMICAL_DISTORT_ID) as RecipeType }

    private fun require(value: GTRecipeType?, id: ResourceLocation): GTRecipeType {
        if (value == null) {
            throw IllegalStateException("Recipe type not registered: " + id + "; state=" + state)
        }
        return value
    }

    @JvmStatic
    fun state(): State = state
}
