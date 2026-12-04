package com.gtohjs.gtl

import com.gregtechceu.gtceu.api.recipe.modifier.ParallelLogic
import com.gregtechceu.gtceu.api.recipe.modifier.RecipeModifier
import com.gtocore.common.data.GTORecipeDataKeys

/** Up to 2048 neutron recipes with one recipe's EVT-to-EU power cost. */
object NeutronFactoryRecipeSupport {
    const val PARALLEL = 2048L
    private const val EU_PER_EVT = 2L

    @JvmField
    val NEUTRON_FACTORY = RecipeModifier { machine, unit, source ->
        val recipe = source.copy()
        val evt = recipe.data.getInt(GTORecipeDataKeys.EVT).toLong().coerceAtLeast(0L)
        try {
            recipe.setEUt(Math.multiplyExact(evt, EU_PER_EVT))
        } catch (_: ArithmeticException) {
            return@RecipeModifier null
        }
        val parallel = ParallelLogic.getMaxContentParallelAmount(machine, unit, recipe, PARALLEL)
        if (parallel < 1L) return@RecipeModifier null
        recipe.modifier(parallel, false)
        recipe
    }
}
