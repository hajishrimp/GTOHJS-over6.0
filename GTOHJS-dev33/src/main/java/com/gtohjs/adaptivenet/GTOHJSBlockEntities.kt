package com.gtohjs.adaptivenet

import com.gtohjs.GTOHJS
import com.gtohjs.block.GTOHJSBlocks
import net.minecraft.world.level.block.entity.BlockEntityType
import net.minecraftforge.eventbus.api.IEventBus
import net.minecraftforge.registries.DeferredRegister
import net.minecraftforge.registries.ForgeRegistries
import net.minecraftforge.registries.RegistryObject

/** The old Core has no unit block entity, so the HJS unit owns its saved charge. */
object GTOHJSBlockEntities {
    private val TYPES = DeferredRegister.create(ForgeRegistries.BLOCK_ENTITY_TYPES, GTOHJS.MOD_ID)

    @JvmField
    @Suppress("NULL_FOR_NONNULL_TYPE")
    val INFINITE_WIRELESS_ENERGY_UNIT: RegistryObject<BlockEntityType<InfiniteWirelessEnergyUnitBlockEntity>> =
        TYPES.register("infinite_wireless_energy_unit") {
            BlockEntityType.Builder.of(
                ::InfiniteWirelessEnergyUnitBlockEntity,
                GTOHJSBlocks.INFINITE_WIRELESS_ENERGY_UNIT.get()
            ).build(null)
        }

    @JvmStatic
    fun register(bus: IEventBus?) {
        TYPES.register(bus)
    }
}
