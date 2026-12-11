package com.gtohjs.bootstrap

import com.gregtechceu.gtceu.GTCEu
import com.gregtechceu.gtceu.api.gui.GuiTextures
import com.gregtechceu.gtceu.api.recipe.GTRecipeDefinition
import com.gregtechceu.gtceu.api.recipe.GTRecipeType
import com.gregtechceu.gtceu.api.recipe.handler.IO
import com.gregtechceu.gtceu.api.recipe.info.EURecipeInfo
import com.gregtechceu.gtceu.api.recipe.info.FluidRecipeInfo
import com.gregtechceu.gtceu.api.recipe.info.ItemRecipeInfo
import com.gregtechceu.gtceu.api.registry.GTRegistries
import com.gregtechceu.gtceu.common.data.GTSoundEntries
import com.gtohjs.api.LargePetalApothecaryRecipes
import com.gtohjs.util.ModLog
import com.gtolib.api.recipe.RecipeType as GtoRecipeType
import com.gtolib.utils.register.RecipeTypeRegisterUtils
import net.minecraft.resources.ResourceLocation
import net.minecraftforge.registries.ForgeRegistries
import net.minecraft.server.MinecraftServer
import net.minecraft.world.item.crafting.Recipe
import net.minecraft.world.item.crafting.RecipeManager
import net.minecraft.world.item.crafting.RecipeType

import java.lang.reflect.Modifier

import com.lowdragmc.lowdraglib.gui.texture.ProgressTexture.FillDirection.LEFT_TO_RIGHT

/** Registers the GT recipe type that proxies Botania petal-apothecary recipes. */
object LargePetalApothecaryRecipeTypeRegistration {
    enum class State {
        NOT_STARTED,
        REGISTERING,
        REGISTERED,
        FAILED
    }

    const val PATH = "large_petal_apothecary"
    @JvmField
    val ID: ResourceLocation = GTCEu.id(PATH)
    @JvmField
    val BOTANIA_PROXY_ID: ResourceLocation =
            ResourceLocation.parse("botania:petal_apothecary")
    const val ITEM_INPUTS = 17
    const val ITEM_OUTPUTS = 1
    const val FLUID_INPUTS = 0
    const val FLUID_OUTPUTS = 0

    @Volatile
    private var state = State.NOT_STARTED

    @Volatile
    private var recipes: LargePetalApothecaryRecipes? = null

    /** Called from GTO's recipe-type registration window before the registry freezes. */
    @JvmStatic
    @Synchronized
    fun register() {
        if (state == State.REGISTERED || state == State.REGISTERING) {
            return
        }

        state = State.REGISTERING
        try {
            val proxy = resolvePetalProxy()
            val existing = GTRegistries.RECIPE_TYPES.get(ID)
            val type = if (existing != null) {
                existing as? GtoRecipeType
                    ?: throw IllegalStateException(
                                "Existing recipe type has the wrong class: " + ID + " -> " +
                                        existing.javaClass.name)
            } else {
                val created = RecipeTypeRegisterUtils.register(PATH, "大型花药台", RecipeTypeRegisterUtils.MAGIC)
                created.getProxyRecipes().add(proxy)
                created.setEUIO(IO.IN)
                        .setMaxIOSize(ITEM_INPUTS, ITEM_OUTPUTS,
                                FLUID_INPUTS, FLUID_OUTPUTS)
                        .setProgressBar(GuiTextures.PROGRESS_BAR_BATH, LEFT_TO_RIGHT)
                        .setSound(GTSoundEntries.ARC)

                created
            }

            validate(type, proxy)
            recipes = LargePetalApothecaryRecipes(type, proxy)
            state = State.REGISTERED
            ModLog.info("Registered recipe type {}; proxy={}; itemIO={}/{}; fluidIO={}/{}",
                    ID, BOTANIA_PROXY_ID, ITEM_INPUTS, ITEM_OUTPUTS,
                    FLUID_INPUTS, FLUID_OUTPUTS)
        } catch (error: Exception) {
            state = State.FAILED
            recipes = null
            ModLog.error("Large petal apothecary recipe type registration failed", error)
            if (error is RuntimeException) {
                throw error
            }
            throw IllegalStateException(
                    "Large petal apothecary recipe type registration failed", error)
        }
    }

    @JvmStatic
    @Synchronized
    fun validateLoaded() {
        val current = recipes
        if (state != State.REGISTERED || current == null) {
            throw IllegalStateException(
                    "Large petal apothecary recipe type was not registered; state=" + state)
        }
        validate(current.type, resolvePetalProxy())
    }

    @JvmStatic
    @Synchronized
    fun validateProxyRecipes(server: MinecraftServer): Int {
        validateLoaded()
        return registeredRecipes().validateProxyRecipes(server)
    }

    @JvmStatic
    fun synchronizeClientRecipes(manager: RecipeManager): List<GTRecipeDefinition> =
        registeredRecipes().synchronizeClientRecipes(manager)

    /** The GTM proxy converter calls this before its default conversion. */
    @JvmStatic
    fun convertProxy(type: GTRecipeType, id: ResourceLocation, source: Recipe<*>): GTRecipeDefinition? {
        val current = recipes ?: return null
        if (type !== current.type || source.type !== current.proxyType) return null
        return current.convert(id, source)
    }

    @JvmStatic
    fun definition(): GtoRecipeType = registeredRecipes().type

    private fun registeredRecipes(): LargePetalApothecaryRecipes =
        checkNotNull(recipes) { "Large petal apothecary recipe type is not registered; state=$state" }

    @JvmStatic
    fun state(): State = state

    private fun validate(
        candidate: GtoRecipeType,
        proxy: RecipeType<*>
    ) {
        if (!ID.equals(candidate.registryName)) {
            throw IllegalStateException("Unexpected recipe type: " + candidate)
        }
        if (!RecipeTypeRegisterUtils.MAGIC.equals(candidate.group)) {
            throw IllegalStateException("Unexpected recipe group: " + candidate.group)
        }
        if (candidate.getProxyRecipes().size != 1 || !candidate.getProxyRecipes().contains(proxy)) {
            throw IllegalStateException("Unexpected Botania proxy recipe type")
        }
        if (candidate.getMaxInputs(ItemRecipeInfo.INSTANCE) != ITEM_INPUTS ||
                candidate.getMaxOutputs(ItemRecipeInfo.INSTANCE) != ITEM_OUTPUTS ||
                candidate.getMaxInputs(FluidRecipeInfo.INSTANCE) != FLUID_INPUTS ||
                candidate.getMaxOutputs(FluidRecipeInfo.INSTANCE) != FLUID_OUTPUTS ||
                candidate.getMaxInputs(EURecipeInfo.INSTANCE) != 1 ||
                candidate.getMaxOutputs(EURecipeInfo.INSTANCE) != 0) {
            throw IllegalStateException("Unexpected large petal apothecary recipe UI limits")
        }
        if (candidate.getRecipeUI() == null) {
            throw IllegalStateException("Large petal apothecary recipe UI was not created")
        }
        if (GTRegistries.RECIPE_TYPES.get(ID) !== candidate) {
            throw IllegalStateException("GT recipe registry entry does not match: " + ID)
        }
    }

    private fun resolvePetalProxy(): RecipeType<*> {
        val registered = ForgeRegistries.RECIPE_TYPES.getValue(BOTANIA_PROXY_ID)
        if (registered != null) {
            val registeredId = ForgeRegistries.RECIPE_TYPES.getKey(registered)
            if (!BOTANIA_PROXY_ID.equals(registeredId)) {
                throw IllegalStateException("Recipe type lookup returned " + registeredId +
                        " for " + BOTANIA_PROXY_ID)
            }
            return registered
        }

        try {
            val recipeTypes = Class.forName(
                    "vazkii.botania.common.crafting.BotaniaRecipeTypes")
            val field = recipeTypes.getField("PETAL_TYPE")
            if (!Modifier.isStatic(field.getModifiers())) {
                throw IllegalStateException("BotaniaRecipeTypes.PETAL_TYPE is not static")
            }
            val value = field.get(null)
            val proxy = value as? RecipeType<*>
                ?: throw IllegalStateException(
                            "BotaniaRecipeTypes.PETAL_TYPE is not a RecipeType")

            val registeredId = ForgeRegistries.RECIPE_TYPES.getKey(proxy)
            if (registeredId != null && !BOTANIA_PROXY_ID.equals(registeredId)) {
                throw IllegalStateException("Botania PETAL_TYPE is registered as " +
                        registeredId + " instead of " + BOTANIA_PROXY_ID)
            }
            return proxy
        } catch (error: ReflectiveOperationException) {
            throw IllegalStateException(
                    "Unable to resolve BotaniaRecipeTypes.PETAL_TYPE", error)
        }
    }
}
