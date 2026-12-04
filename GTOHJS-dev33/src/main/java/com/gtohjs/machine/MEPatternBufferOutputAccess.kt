package com.gtohjs.machine

import com.gregtechceu.gtceu.api.recipe.handler.IRecipeHandler

/** Exposes the shared ME output handler to a bound super pattern-buffer proxy. */
interface MEPatternBufferOutputAccess {
    fun `gtohjs$getOutputHandler`(): IRecipeHandler?
}
