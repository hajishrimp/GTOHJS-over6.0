package com.gtohjs.machine.wildcard

/** Separates the requested recipe mode from the type learned during one wildcard rebuild. */
@JvmRecord
data class WildcardRecipeSelection<T>(val requestedType: T?) {
    fun isAutomaticResult(resolvedType: T?): Boolean {
        return requestedType == null && resolvedType != null
    }

    companion object {
        @JvmStatic
        fun <T> forRebuild(effectiveType: T?, autoDetected: Boolean): WildcardRecipeSelection<T> =
            WildcardRecipeSelection(if (autoDetected) null else effectiveType)
    }
}
