package com.gtohjs.machine

import kotlin.math.min

/** Caps a startup batch before native ingredient/output parallel calculation. */
object SteamParallelBudget {
    const val MAX_PARALLEL: Int = 2000

    @JvmStatic
    fun maximum(storedEU: Long, recipeEUt: Long): Int {
        if (storedEU <= 0 || recipeEUt <= 0) return 0
        return min(MAX_PARALLEL.toLong(), storedEU / recipeEUt).toInt()
    }
}
