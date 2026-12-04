package com.gtohjs.machine

import com.gregtechceu.gtceu.api.blockentity.MetaMachineBlockEntity
import com.gtocore.common.machine.multiblock.part.ae.PatternBufferType

/** Configurable high-capacity ME pattern buffer that retains GTO's native AE behavior. */
class MESuperPatternBufferPartMachine(holder: MetaMachineBlockEntity, type: PatternBufferType) :
    MEOutputCapablePatternBufferPartMachine(holder, type)
