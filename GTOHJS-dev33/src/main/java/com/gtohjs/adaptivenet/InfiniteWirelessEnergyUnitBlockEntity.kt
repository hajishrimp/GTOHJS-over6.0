package com.gtohjs.adaptivenet

import net.minecraft.core.BlockPos
import net.minecraft.nbt.CompoundTag
import net.minecraft.world.level.block.entity.BlockEntity
import net.minecraft.world.level.block.state.BlockState
import java.math.BigInteger

/** Energy carried by the HJS unit while it is outside a formed 0.5.6 tower. */
class InfiniteWirelessEnergyUnitBlockEntity(pos: BlockPos, state: BlockState) :
    BlockEntity(GTOHJSBlockEntities.INFINITE_WIRELESS_ENERGY_UNIT.get(), pos, state) {
    private var stored: BigInteger = BigInteger.ZERO
    private var towerPos: BlockPos? = null

    fun stored(): BigInteger {
        return stored
    }

    fun towerPos(): BlockPos? {
        return towerPos
    }

    fun setTowerPos(next: BlockPos?) {
        towerPos = next
        setChanged()
    }

    fun setStored(next: BigInteger) {
        stored = next.max(BigInteger.ZERO).min(InfiniteWirelessEnergyUnitBlock.CAPACITY)
        setChanged()
    }

    override fun saveAdditional(tag: CompoundTag) {
        super.saveAdditional(tag)
        tag.putString("gtohjsEnergy", stored.toString())
        if (towerPos != null) tag.putLong("gtohjsTower", towerPos!!.asLong())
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
        towerPos = if (tag.contains("gtohjsTower")) BlockPos.of(tag.getLong("gtohjsTower")) else null
    }
}
