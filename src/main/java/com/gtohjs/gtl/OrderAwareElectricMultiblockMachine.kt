package com.gtohjs.gtl

import com.gregtechceu.gtceu.api.blockentity.MetaMachineBlockEntity
import com.gtolib.api.machine.multiblock.CrossRecipeMultiblockMachine
import com.gtolib.utils.MachineUtils

/** Keeps native execution and the controller's independent, persisted recipe-type selector. */
class OrderAwareElectricMultiblockMachine(holder: MetaMachineBlockEntity) :
    CrossRecipeMultiblockMachine(holder, false, true, MachineUtils::getHatchParallel)
