package com.gtohjs.adaptivenet

import net.minecraft.core.BlockPos
import net.minecraft.nbt.CompoundTag
import net.minecraft.world.level.block.entity.BlockEntity
import net.minecraft.world.level.block.state.BlockState
import java.math.BigInteger

/** Energy carried by the HJS unit between tower formations. */
class InfiniteWirelessEnergyUnitBlockEntity(pos: BlockPos, state: BlockState) :
    BlockEntity(GTOHJSBlockEntities.INFINITE_WIRELESS_ENERGY_UNIT.get(), pos, state) {
    private var stored: BigInteger = BigInteger.ZERO

    fun stored(): BigInteger {
        return stored
    }

    fun setStored(next: BigInteger) {
        stored = next.max(BigInteger.ZERO).min(InfiniteWirelessEnergyUnitBlock.CAPACITY)
        setChanged()
    }

    override fun saveAdditional(tag: CompoundTag) {
        super.saveAdditional(tag)
        tag.putString("gtohjsEnergy", stored.toString())
    }

    override fun load(tag: CompoundTag) {
        super.load(tag)
        val value = tag.getString("gtohjsEnergy")
        try {
            stored = if (value.length <= 40) BigInteger(value).max(BigInteger.ZERO)
                .min(InfiniteWirelessEnergyUnitBlock.CAPACITY) else BigInteger.ZERO
        } catch (ignored: NumberFormatException) {
            stored = BigInteger.ZERO
        }
    }
}
