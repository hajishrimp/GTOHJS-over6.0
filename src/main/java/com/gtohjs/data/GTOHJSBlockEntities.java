package com.gtohjs.data;

import com.gtocore.common.blockentity.WirelessEnergyUnitBlockEntity;
import com.gtohjs.GTOHJS;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

/** The native unit block entity, registered for the addon's own block. */
public final class GTOHJSBlockEntities {
    private static final DeferredRegister<BlockEntityType<?>> TYPES =
            DeferredRegister.create(ForgeRegistries.BLOCK_ENTITY_TYPES, GTOHJS.MOD_ID);

    public static final RegistryObject<BlockEntityType<WirelessEnergyUnitBlockEntity>> INFINITE_WIRELESS_ENERGY_UNIT =
            TYPES.register("infinite_wireless_energy_unit", () -> BlockEntityType.Builder.of(
                    GTOHJSBlockEntities::create,
                    GTOHJSBlocks.INFINITE_WIRELESS_ENERGY_UNIT.get()).build(null));

    private GTOHJSBlockEntities() {}

    private static WirelessEnergyUnitBlockEntity create(BlockPos pos, BlockState state) {
        return new WirelessEnergyUnitBlockEntity(INFINITE_WIRELESS_ENERGY_UNIT.get(), pos, state);
    }

    public static void register(IEventBus bus) {
        TYPES.register(bus);
    }
}
