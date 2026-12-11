package com.gtohjs.machine

import com.gregtechceu.gtceu.api.blockentity.MetaMachineBlockEntity
import com.gregtechceu.gtceu.api.item.MetaMachineItem
import com.gregtechceu.gtceu.api.machine.MachineDefinition
import com.gregtechceu.gtceu.api.recipe.GTRecipe
import com.gregtechceu.gtceu.api.recipe.GTRecipeDefinition
import com.gregtechceu.gtceu.api.recipe.handler.ICustomRecipeLogicHolder
import com.gregtechceu.gtceu.api.recipe.handler.RecipeHandlerUnit
import com.gregtechceu.gtceu.api.recipe.modifier.ParallelLogic
import com.gregtechceu.gtceu.common.data.GTMaterials
import com.gregtechceu.gtceu.config.ConfigHolder
import com.gregtechceu.gtceu.utils.GTUtil
import com.gtolib.api.machine.feature.multiblock.IArrayMachine
import com.gtolib.api.machine.multiblock.StorageMultiblockMachine
import com.gtolib.utils.MachineUtils
import net.minecraft.resources.ResourceLocation
import net.minecraft.world.item.Item
import net.minecraft.world.item.ItemStack
import net.minecraft.world.level.material.Fluid
import net.minecraft.world.level.material.Fluids
import java.util.function.Predicate
import kotlin.math.max
import kotlin.math.min

/** Runs the recipes and steam-production behavior of the boiler stored in its array slot. */
class SteamBoilerArrayMachine(
    holder: MetaMachineBlockEntity?,
    storageLimit: Int,
    private val advanced: Boolean
) : StorageMultiblockMachine(holder!!, storageLimit, Predicate { stack: ItemStack? ->
    Companion.acceptsBoiler(
        stack!!,
        advanced
    )
}), IArrayMachine, ICustomRecipeLogicHolder {
    private var machineDefinitionCache: MachineDefinition? = null
    private var solarRecipePending = false

    private val boilerKind: BoilerKind?
        get() {
            val definition = getMachineDefinition()
            val kind = if (definition == null) null else BoilerKind.Companion.from(definition.getId())
            if (kind == null || (!advanced && kind != BoilerKind.LP_SOLID && kind != BoilerKind.LP_LIQUID)) {
                return null
            }
            return kind
        }

    private val storedBoilerCount: Int
        get() = min(getSlotLimit(), getStorageStack().getCount())

    override fun onMachineChanged() {
        onStorageChanged()
    }

    override fun onStorageChanged() {
        solarRecipePending = false
        super<IArrayMachine>.onStorageChanged()
    }

    override fun onStructureInvalid() {
        super.onStructureInvalid()
        solarRecipePending = false
    }

    override fun getStorageItem(): Item {
        return getStorageStack().getItem()
    }

    override fun setMachineDefinitionCache(definition: MachineDefinition?) {
        machineDefinitionCache = definition
    }

    override fun getMachineDefinitionCache(): MachineDefinition? {
        return machineDefinitionCache
    }

    override fun getRealRecipe(unit: RecipeHandlerUnit, recipe: GTRecipe): GTRecipe? {
        val kind = this.boilerKind
        val boilerCount = this.storedBoilerCount
        if (kind == null || boilerCount <= 0) {
            solarRecipePending = false
            return null
        }

        if (kind.solar) {
            if (!solarRecipePending) {
                return null
            }
            solarRecipePending = false
            return recipe
        }

        solarRecipePending = false
        if ((kind.fuelType == FuelType.ITEM && recipe.itemInputs.isEmpty()) ||
            (kind.fuelType == FuelType.FLUID && recipe.fluidInputs.isEmpty())
        ) {
            return null
        }

        val copiedRecipe = recipe.copy()
        if (kind.highPressure) {
            copiedRecipe.durationMultiplier(0.5)
        }
        return ParallelLogic.accurateContentParallel(this, unit, copiedRecipe, boilerCount.toLong())
    }

    override fun matchTickRecipe(recipe: GTRecipe?): Boolean {
        val kind = this.boilerKind
        return kind != null && (!kind.solar || canRunSolarRecipe()) && super<StorageMultiblockMachine>.matchTickRecipe(recipe)
    }

    override fun handleTickRecipe(recipe: GTRecipe): Boolean {
        val kind = this.boilerKind
        if (kind == null) {
            return false
        }
        if (kind.solar && !canRunSolarRecipe()) {
            return false
        }
        if (!super<StorageMultiblockMachine>.handleTickRecipe(recipe)) {
            return false
        }
        if (getOffsetTimer() % STEAM_INTERVAL != 0) {
            return true
        }

        val activeBoilers = if (kind.solar) this.storedBoilerCount.toLong() else max(
            1L, min(
                this.storedBoilerCount.toLong(), recipe.parallels
            )
        )
        val waterAmount = activeBoilers
        val steamAmount: Long = getBoostedSteamBurst(kind) * activeBoilers
        if (steamAmount <= 0 || !matchFluid(Fluids.WATER, waterAmount) || !simulateOutputFluid(STEAM, steamAmount)) {
            return false
        }
        return inputFluid(Fluids.WATER, waterAmount) && outputFluid(STEAM, steamAmount)
    }

    override fun createCustomRecipe(unit: RecipeHandlerUnit?): GTRecipeDefinition? {
        solarRecipePending = false
        val kind = this.boilerKind
        val boilerCount = this.storedBoilerCount
        if (kind == null || !kind.solar || boilerCount <= 0 || !canRunSolarRecipe()) {
            return null
        }

        solarRecipePending = true
        // The array consumes water and emits steam in handleTickRecipe, so the
        // synthetic solar recipe must be an empty cadence recipe. Including
        // those fluids here would consume and emit them a second time.
        return getRecipeBuilder().duration(STEAM_INTERVAL).build()
    }

    override fun searchRecipe(): Boolean {
        return true
    }

    override fun alwaysSearchRecipe(): Boolean {
        return true
    }

    override fun keepSubscribing(): Boolean {
        return true
    }

    private fun canRunSolarRecipe(): Boolean {
        val level = getLevel()
        if (level == null || !advanced) {
            return false
        }
        val collector = MachineUtils.getOffsetPos(1, 2, 0, getFrontFacing(), getPos())
        return GTUtil.canSeeSunClearly(level, collector)
    }

    private enum class FuelType {
        ITEM,
        FLUID,
        SOLAR
    }

    private enum class BoilerKind(path: String, fuelType: FuelType, highPressure: Boolean, solar: Boolean) {
        LP_SOLID("lp_steam_solid_boiler", FuelType.ITEM, false, false),
        HP_SOLID("hp_steam_solid_boiler", FuelType.ITEM, true, false),
        LP_LIQUID("lp_steam_liquid_boiler", FuelType.FLUID, false, false),
        HP_LIQUID("hp_steam_liquid_boiler", FuelType.FLUID, true, false),
        LP_SOLAR("lp_steam_solar_boiler", FuelType.SOLAR, false, true),
        HP_SOLAR("hp_steam_solar_boiler", FuelType.SOLAR, true, true);

        private val id: ResourceLocation
        val fuelType: FuelType?
        val highPressure: Boolean
        val solar: Boolean

        init {
            this.id = ResourceLocation.parse("gtceu:$path")
            this.fuelType = fuelType
            this.highPressure = highPressure
            this.solar = solar
        }

        companion object {
            fun from(id: ResourceLocation?): BoilerKind? {
                for (kind in entries) {
                    if (kind.id == id) {
                        return kind
                    }
                }
                return null
            }
        }
    }

    companion object {
        private const val STEAM_INTERVAL = 10
        private val STEAM: Fluid? = GTMaterials.Steam.getFluid()

        private fun acceptsBoiler(stack: ItemStack, advanced: Boolean): Boolean {
            val machineItem = stack.getItem() as? MetaMachineItem ?: return false
            val definition: MachineDefinition? = machineItem.getDefinition()
            val kind = if (definition == null) null else BoilerKind.Companion.from(definition.getId())
            return kind != null && (advanced || kind == BoilerKind.LP_SOLID || kind == BoilerKind.LP_LIQUID)
        }

        /** Native boilers emit baseOutput / 2 every ten ticks at full temperature; this applies 1.5x. */
        private fun getBoostedSteamBurst(kind: BoilerKind): Long {
            val baseOutput = when (kind) {
                BoilerKind.LP_SOLID -> ConfigHolder.INSTANCE.machines.smallBoilers.solidBoilerBaseOutput
                BoilerKind.HP_SOLID -> ConfigHolder.INSTANCE.machines.smallBoilers.hpSolidBoilerBaseOutput
                BoilerKind.LP_LIQUID -> ConfigHolder.INSTANCE.machines.smallBoilers.liquidBoilerBaseOutput
                BoilerKind.HP_LIQUID -> ConfigHolder.INSTANCE.machines.smallBoilers.hpLiquidBoilerBaseOutput
                BoilerKind.LP_SOLAR -> ConfigHolder.INSTANCE.machines.smallBoilers.solarBoilerBaseOutput
                BoilerKind.HP_SOLAR -> ConfigHolder.INSTANCE.machines.smallBoilers.hpSolarBoilerBaseOutput
            }
            return baseOutput * 3L / 4L
        }
    }
}
