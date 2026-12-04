package com.gtohjs.machine

import appeng.api.stacks.AEKey
import appeng.api.stacks.AEKeyType
import com.gregtechceu.gtceu.api.recipe.handler.IO
import com.gregtechceu.gtceu.api.recipe.handler.IRecipeHandler
import com.gregtechceu.gtceu.api.recipe.handler.PlanScratch
import com.gregtechceu.gtceu.api.recipe.handler.RecipeHandlerUnit
import com.gtocore.common.machine.multiblock.part.ae.MEPatternBufferProxyPartMachine
import com.gtohjs.bootstrap.MESuperPatternBufferRegistration

/** Coremod bridge exposing the main super buffer's existing persistent output storage. */
object MEPatternBufferProxyOutput {
    @JvmStatic
    fun appendOutput(
        nativeHandlers: List<RecipeHandlerUnit>,
        proxy: MEPatternBufferProxyPartMachine
    ): List<RecipeHandlerUnit> {
        if (MESuperPatternBufferRegistration.PROXY_ID != proxy.getDefinition().getId()) {
            return nativeHandlers
        }
        // The proxy can be bound after its controller has collected handlers.
        // Keep the forwarding handler present and validate the binding per operation.
        val handlers = ArrayList(nativeHandlers)
        handlers.add(RecipeHandlerUnit.of(IO.OUT, proxy, listOf(BoundOutputHandler(proxy))))
        return java.util.List.copyOf(handlers)
    }

    /** Resolves the binding for every operation so an unbound proxy cannot short-circuit output checks. */
    private class BoundOutputHandler(private val proxy: MEPatternBufferProxyPartMachine) : IRecipeHandler {
        private fun target(): IRecipeHandler? =
            (proxy.getBuffer() as? MEPatternBufferOutputAccess)?.`gtohjs$getOutputHandler`()

        override fun handlesItems(): Boolean = true

        override fun handlesFluids(): Boolean = true

        override fun isInfiniteCapacity(type: AEKeyType<*>): Boolean =
            target()?.isInfiniteCapacity(type) == true

        override fun reserveOutput(
            plan: PlanScratch, member: Int, type: AEKeyType<*>, entry: Int, key: AEKey, amount: Long
        ): Long = target()?.reserveOutput(plan, member, type, entry, key, amount) ?: 0L

        override fun insertOutput(type: AEKeyType<*>, key: AEKey, amount: Long): Long =
            target()?.insertOutput(type, key, amount) ?: 0L
    }
}
