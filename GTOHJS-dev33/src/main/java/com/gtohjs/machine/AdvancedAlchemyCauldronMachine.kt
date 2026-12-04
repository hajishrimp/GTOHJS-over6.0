package com.gtohjs.machine

import com.gregtechceu.gtceu.api.blockentity.MetaMachineBlockEntity
import com.gregtechceu.gtceu.api.recipe.GTRecipe
import com.gregtechceu.gtceu.api.recipe.content.ContentList
import com.gregtechceu.gtceu.api.recipe.handler.RecipeHandlerUnit
import com.gtocore.common.machine.mana.multiblock.ElectricManaMultiblockMachine

/** Applies the advanced cauldron's lossless-input and guaranteed-output rules. */
class AdvancedAlchemyCauldronMachine(holder: MetaMachineBlockEntity?) : ElectricManaMultiblockMachine(holder) {
    /** The stock mana garden produces mana; this machine consumes it. */
    override fun isGeneratorMana(): Boolean {
        return false
    }

    override fun getRealRecipe(unit: RecipeHandlerUnit, recipe: GTRecipe): GTRecipe? {
        recipe.itemInputs = replaceChances(recipe.itemInputs, 0)
        recipe.fluidInputs = replaceChances(recipe.fluidInputs, 0)
        recipe.itemOutputs = replaceChances(recipe.itemOutputs, ContentList.MAX_CHANCE)
        recipe.fluidOutputs = replaceChances(recipe.fluidOutputs, ContentList.MAX_CHANCE)
        return super.getRealRecipe(unit, recipe)
    }

    companion object {
        private fun replaceChances(contents: ContentList, replacement: Int): ContentList {
            var builder: ContentList.Builder? = null
            for (index in 0 until contents.size()) {
                val chance = contents.chance(index)
                if (chance == ContentList.MAX_CHANCE || chance == replacement) continue
                val updated = builder ?: contents.toBuilder().also { builder = it }
                updated.set(index, contents.ingredient(index), contents.amount(index), replacement, 0)
            }
            return builder?.build() ?: contents
        }
    }
}
