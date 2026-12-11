package com.gtohjs.machine

import com.gregtechceu.gtceu.api.blockentity.MetaMachineBlockEntity
import com.gregtechceu.gtceu.api.gui.fancy.ConfiguratorPanel
import com.gregtechceu.gtceu.api.gui.fancy.IFancyConfigurator
import com.gregtechceu.gtceu.api.recipe.GTRecipe
import com.gregtechceu.gtceu.api.recipe.handler.RecipeHandlerUnit
import com.gregtechceu.gtceu.uiwidgets.number.NumberSettingPage
import com.gto.datasynclib.annotations.SaveToDisk
import com.gto.datasynclib.annotations.SyncToClient
import com.gtolib.api.machine.feature.IVacuumMachine
import com.gtolib.api.machine.multiblock.CoilCrossRecipeMultiblockMachine
import com.lowdragmc.lowdraglib.gui.texture.IGuiTexture
import com.lowdragmc.lowdraglib.gui.texture.ItemStackTexture
import com.lowdragmc.lowdraglib.gui.widget.Widget
import net.minecraft.network.chat.Component
import net.minecraft.resources.ResourceLocation
import net.minecraft.world.item.ItemStack
import net.minecraft.world.item.Items
import net.minecraftforge.registries.ForgeRegistries
import java.util.function.ToLongFunction
import kotlin.math.max
import kotlin.math.min

/** Coil controller shared by the custom smelter and chemical factory. */
class HyperdimensionalCoilMachine(holder: MetaMachineBlockEntity?, checkTemperature: Boolean) :
    CoilCrossRecipeMultiblockMachine(
        holder!!, false, true, false, checkTemperature,
        ToLongFunction { machine: CoilCrossRecipeMultiblockMachine? -> MAX_CUSTOM_PARALLEL }), IVacuumMachine {
    // Default to the full API parallel range and one real thread. Existing saved
    // selections remain valid because the field names and codecs are unchanged.
    @field:SaveToDisk
    @field:SyncToClient
    private var configuredParallel: Long = MAX_CUSTOM_PARALLEL

    @field:SaveToDisk
    @field:SyncToClient
    private var configuredThread = 1

    private fun parallelLimitForUi(): Long {
        return MAX_CUSTOM_PARALLEL
    }

    private fun threadLimitForUi(): Int {
        return MAX_CUSTOM_THREAD
    }

    private fun clampedParallelSelection(): Long {
        return clampLong(configuredParallel, 1L, parallelLimitForUi())
    }

    private fun clampedThreadSelection(): Int {
        return clampInt(configuredThread, 1, threadLimitForUi())
    }

    /** Returns the visible and executable parallel selection. */
    fun getConfiguredParallel(): Long {
        val selectedParallel = clampedParallelSelection()
        val productSafeParallel = Long.MAX_VALUE / max(1L, clampedThreadSelection().toLong())
        return min(selectedParallel, productSafeParallel)
    }

    /** Returns the visible and executable thread selection. */
    fun getConfiguredThread(): Int {
        return clampedThreadSelection()
    }

    /**
     * The last edited setting wins. If it would overflow CrossRecipeTrait's
     * parallel-times-thread budget, lower the other setting deterministically.
     */
    fun setConfiguredParallel(requestedParallel: Long) {
        if (isRemote()) {
            return
        }
        val acceptedParallel: Long = clampLong(requestedParallel, 1L, parallelLimitForUi())
        val safeThreadLimit = max(
            1L, min(
                threadLimitForUi().toLong(),
                Long.MAX_VALUE / acceptedParallel
            )
        )
        val acceptedThread = min(clampedThreadSelection(), safeThreadLimit.toInt())
        if (configuredParallel == acceptedParallel && configuredThread == acceptedThread) {
            return
        }
        configuredParallel = acceptedParallel
        configuredThread = acceptedThread
        onChanged()
        markFieldsForSync("configuredParallel", "configuredThread")
        requestSync()
    }

    /** See [.setConfiguredParallel] for the pair-overflow rule. */
    fun setConfiguredThread(requestedThread: Int) {
        if (isRemote()) {
            return
        }
        val acceptedThread: Int = clampInt(requestedThread, 1, threadLimitForUi())
        val safeParallelLimit = max(
            1L, min(
                parallelLimitForUi(),
                Long.MAX_VALUE / acceptedThread
            )
        )
        val acceptedParallel = min(clampedParallelSelection(), safeParallelLimit)
        if (configuredParallel == acceptedParallel && configuredThread == acceptedThread) {
            return
        }
        configuredParallel = acceptedParallel
        configuredThread = acceptedThread
        onChanged()
        markFieldsForSync("configuredParallel", "configuredThread")
        requestSync()
    }

    override fun getMaxParallel(): Long {
        return MAX_CUSTOM_PARALLEL
    }

    override fun getMinParallel(): Long {
        return if (isFormed()) 1L else 0L
    }

    override fun getParallel(): Long {
        return if (isFormed()) getConfiguredParallel() else 0L
    }

    override fun setParallel(parallel: Long) {
        setConfiguredParallel(parallel)
    }

    override fun getThread(): Int {
        return if (isFormed()) getConfiguredThread() else 0
    }

    override fun attachConfigurators(panel: ConfiguratorPanel) {
        super.attachConfigurators(panel)
        panel.attachConfigurators(ParallelLimitConfigurator(this), ThreadLimitConfigurator(this))
    }

    override fun getVacuumTier(): Int {
        return 4
    }

    override fun getRealRecipe(unit: RecipeHandlerUnit, recipe: GTRecipe): GTRecipe? {
        if (HyperdimensionalRecipeSupport.hasOverclockHatch(this)) {
            return null
        }
        val modified = super.getRealRecipe(unit, recipe)
        if (modified != null) {
            modified.duration = 1
        }
        return modified
    }

    private class ParallelLimitConfigurator(private val machine: HyperdimensionalCoilMachine) : IFancyConfigurator {
        override fun getTitle(): Component = Component.translatable("gtohjs.machine.hyperdimensional.parallel_setting")

        override fun getIcon(): IGuiTexture = settingIcon(PARALLEL_ICON_ITEM)

        override fun getTooltips(): List<Component> = listOf(
            title, Component.translatable("gtohjs.machine.hyperdimensional.parallel_limit", machine.parallelLimitForUi())
        )

        override fun createConfigurator(): Widget = NumberSettingPage.compact(
            machine::getConfiguredParallel, machine::setConfiguredParallel, { 1L }, machine::parallelLimitForUi
        )
    }

    private class ThreadLimitConfigurator(private val machine: HyperdimensionalCoilMachine) : IFancyConfigurator {
        override fun getTitle(): Component = Component.translatable("gtohjs.machine.hyperdimensional.thread_setting")

        override fun getIcon(): IGuiTexture = settingIcon(THREAD_ICON_ITEM)

        override fun getTooltips(): List<Component> = listOf(
            title, Component.translatable("gtohjs.machine.hyperdimensional.thread_limit", machine.threadLimitForUi())
        )

        override fun createConfigurator(): Widget = NumberSettingPage.compact(
            { machine.getConfiguredThread().toLong() },
            { machine.setConfiguredThread(it.toInt()) },
            { 1L },
            { machine.threadLimitForUi().toLong() }
        )
    }

    companion object {
        @JvmField
        val MAX_CUSTOM_PARALLEL: Long = MAX_PARALLEL
        @JvmField
        val MAX_CUSTOM_THREAD: Int = Int.MAX_VALUE
        private const val PARALLEL_ICON_ITEM = "gtocore:infinite_parallel_hatch"
        private const val THREAD_ICON_ITEM = "gtocore:max_thread_hatch"

        private fun settingIcon(itemId: String): IGuiTexture {
            val item = ForgeRegistries.ITEMS.getValue(ResourceLocation.parse(itemId)) ?: Items.AIR
            return ItemStackTexture(ItemStack(item))
        }

        private fun clampLong(value: Long, minimum: Long, maximum: Long): Long {
            return max(minimum, min(maximum, value))
        }

        private fun clampInt(value: Int, minimum: Int, maximum: Int): Int {
            return max(minimum, min(maximum, value))
        }
    }
}
