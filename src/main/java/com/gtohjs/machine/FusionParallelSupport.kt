package com.gtohjs.machine

import com.gregtechceu.gtceu.api.machine.MultiblockMachineDefinition
import com.gregtechceu.gtceu.api.machine.feature.multiblock.IWorkableMultiController
import com.gregtechceu.gtceu.api.machine.multiblock.PartAbility
import com.gregtechceu.gtceu.api.pattern.Predicates
import com.gregtechceu.gtceu.api.pattern.TraceabilityPredicate
import com.gregtechceu.gtceu.api.recipe.GTRecipe
import com.gregtechceu.gtceu.api.recipe.handler.IRecipeHandlerHolder
import com.gregtechceu.gtceu.api.recipe.handler.RecipeHandlerUnit
import com.gregtechceu.gtceu.api.recipe.modifier.ParallelLogic
import com.gregtechceu.gtceu.api.recipe.modifier.RecipeModifier
import com.gregtechceu.gtceu.api.registry.GTRegistries
import com.gtohjs.util.ModLog.info
import com.gtohjs.util.ModLog.warn
import net.minecraft.resources.ResourceLocation
import java.math.BigInteger
import kotlin.concurrent.Volatile
import kotlin.math.max
import kotlin.math.min

/** Decorates the five native fusion definitions without replacing their controllers or heat logic. */
object FusionParallelSupport {
    private val TARGETS = setOf(
        ResourceLocation.parse("gtceu:luv_fusion_reactor"),
        ResourceLocation.parse("gtceu:zpm_fusion_reactor"),
        ResourceLocation.parse("gtceu:uv_fusion_reactor"),
        ResourceLocation.parse("gtocore:uhv_fusion_reactor"),
        ResourceLocation.parse("gtocore:uev_fusion_reactor")
    )
    private val TWENTY_FIVE: BigInteger = BigInteger.valueOf(25)
    private val MAX_PARALLEL: BigInteger = BigInteger.valueOf(ParallelLogic.MAX_PARALLEL)
    @Volatile
    private var installedTargets: Set<ResourceLocation> = emptySet()

    @JvmStatic
    fun withParallelHatch(casing: TraceabilityPredicate): TraceabilityPredicate {
        val ability = PartAbility.PARALLEL_HATCH
        // Dev33's abilities() returns an unrestricted predicate for an empty ability.
        if (ability.getAllBlocks().isEmpty()) return casing
        val hatch = Predicates.abilities(ability).setMaxGlobalLimited(1).setPreviewCount(1)
        return casing.or(hatch)
    }

    @JvmStatic
    fun supports(id: ResourceLocation?): Boolean {
        return id != null && id in installedTargets
    }

    @Synchronized
    @JvmStatic
    fun install() {
        if (installedTargets.size == TARGETS.size) return
        val definitions = ArrayList<MultiblockMachineDefinition>()
        for (id in TARGETS) {
            if (supports(id)) continue
            val definition = GTRegistries.MACHINES.get(id) as? MultiblockMachineDefinition
                ?: throw IllegalStateException("Native fusion definition missing: $id")
            check(definition.getRecipeModifier() != null && definition.hasStructure()) {
                "Native fusion extension points missing: $id"
            }
            definitions.add(definition)
        }
        val hatchBlocks = PartAbility.PARALLEL_HATCH.getAllBlocks()
        for (definition in definitions) {
            val structure = definition.getStructure()
            val allowsHatch = structure?.predicates()?.any { predicate ->
                predicate.limited.any { simple ->
                    simple.maxCount == 1 && NativePatternBlockSupport.candidates(simple)?.any { it in hatchBlocks } == true
                }
            } == true
            if (!allowsHatch) {
                warn(
                    "Native fusion structure has no optional parallel hatch position on {}",
                    definition.getId()
                )
                continue
            }
            val nativeModifier = definition.getRecipeModifier()
            definition.setRecipeModifier(RecipeModifier { holder: IRecipeHandlerHolder?, unit: RecipeHandlerUnit?, recipe: GTRecipe? ->
                val result = nativeModifier.applyModifier(holder!!, unit!!, recipe!!)
                if (result == null) null else FusionParallelSupport.parallel(holder, unit, result)
            })
            installedTargets = installedTargets + definition.getId()
            info("Installed fusion parallel adapter {}; native startup energy retained", definition.getId())
        }
    }

    private fun parallel(holder: IRecipeHandlerHolder?, unit: RecipeHandlerUnit, recipe: GTRecipe): GTRecipe? {
        if (holder !is IWorkableMultiController || holder.getParallelHatch() == null) {
            return recipe
        }
        val originalParallel = max(1, recipe.parallels)
        val maxPricedParallel = if (recipe.eut <= 0)
            ParallelLogic.MAX_PARALLEL
        else
            BigInteger.valueOf(Long.MAX_VALUE).multiply(TWENTY_FIVE)
                .divide(BigInteger.valueOf(recipe.eut)).subtract(TWENTY_FIVE)
                .min(MAX_PARALLEL).max(BigInteger.ZERO).longValueExact()
        val limit = min(
            maxPricedParallel / originalParallel,
            max(1, holder.getParallelHatch()!!.getCurrentParallel() / originalParallel)
        )
        if (limit < 1) return null
        val multiplier = ParallelLogic.getMaxContentParallelAmount(holder, unit, recipe, limit)
        if (multiplier < 1) return null
        recipe.modifier(multiplier, false)
        if (recipe.eut > 0) {
            recipe.eut = BigInteger.valueOf(recipe.eut)
                .multiply(TWENTY_FIVE.add(BigInteger.valueOf(recipe.parallels)))
                .add(TWENTY_FIVE.subtract(BigInteger.ONE)).divide(TWENTY_FIVE).longValueExact()
        }
        return recipe
    }
}
