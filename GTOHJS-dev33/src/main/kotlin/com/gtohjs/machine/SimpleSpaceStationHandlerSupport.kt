package com.gtohjs.machine

import com.gregtechceu.gtceu.api.recipe.handler.RecipeHandlerUnit

object SimpleSpaceStationHandlerSupport {
    /** Only handlers with a part can be matched to a hatch position. */
    @JvmStatic
    fun hasPart(handler: RecipeHandlerUnit): Boolean = handler.part != null
}
