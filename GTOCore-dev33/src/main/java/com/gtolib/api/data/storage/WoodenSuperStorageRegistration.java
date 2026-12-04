package com.gtolib.api.data.storage;

import com.gregtechceu.gtceu.GTCEu;
import com.gregtechceu.gtceu.api.block.SuperStorageBlock;
import com.gregtechceu.gtceu.api.blockentity.MetaMachineBlockEntity;
import com.gregtechceu.gtceu.api.item.QuantumTankMachineItem;
import com.gregtechceu.gtceu.api.item.SuperStorageItem;
import com.gregtechceu.gtceu.api.machine.MachineDefinition;
import com.gregtechceu.gtceu.api.machine.MetaMachine;
import com.gregtechceu.gtceu.api.tooltip.Tips;
import com.gregtechceu.gtceu.common.data.GTCreativeModeTabs;
import com.gregtechceu.gtceu.common.data.machines.GTMachineUtils;
import com.gregtechceu.gtceu.common.machine.storage.QuantumChestMachine;
import com.gregtechceu.gtceu.common.machine.storage.QuantumTankMachine;
import com.gto.registrate.providers.ProviderType;
import com.gtolib.ㅤࣱࣱࣾ;
import com.gtolib.ㅤࣳࣤ࣬;
import com.gtolib.api.machine.BasicMachineDefinition;
import com.gtolib.api.registries.GTOMachineBuilder;
import com.gtolib.api.registries.GTORegistration;
import com.lowdragmc.lowdraglib.client.renderer.IRenderer;
import net.minecraft.network.chat.Component;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;

public final class WoodenSuperStorageRegistration {
    public static final long ㅤࣦࣵࣥ = 65536L;
    public static final long ㅤࣺ࣬ࣾ = 128000L;
    public static final MachineDefinition CHEST = ㅤࣦࣵࣥ(false);
    public static final MachineDefinition TANK = ㅤࣦࣵࣥ(true);

    private WoodenSuperStorageRegistration() {
    }

    public static void ㅤࣦࣵࣥ() {
    }

    private static MachineDefinition ㅤࣦࣵࣥ(boolean var0) {
        String var1 = var0 ? "oak_super_tank" : "oak_super_chest";
        MachineDefinition var2 = new GTOMachineBuilder(
                GTORegistration.GTM,
                var1,
                BasicMachineDefinition::createDefinition,
                var1x -> (MetaMachine)(var0
                    ? new QuantumTankMachine(var1x, 0, 128000L, new Object[0])
                    : new QuantumChestMachine(var1x, 0, 65536L, new Object[0])),
                SuperStorageBlock::new,
                var0 ? QuantumTankMachineItem::create : (var0x, var1x) -> new SuperStorageItem(var0x, var1x, 65536L),
                MetaMachineBlockEntity::createBlockEntity
            )
            .tier(0)
            .ㅤࣦࣵࣥ("Wooden" + (var0 ? " Super Tank" : " Super Chest"))
            .ㅤ࣮࣭ࣺ("\u6728\u8d28" + (var0 ? "\u8d85\u7ea7\u7f38" : "\u8d85\u7ea7\u7bb1"))
            .blockProp(var0x -> var0x.dynamicShape().sound(SoundType.WOOD).strength(2.5F))
            .itemBuilder(var0x -> var0x.tab(GTCreativeModeTabs.MACHINE.getKey()))
            .allRotation()
            .allowExtendedFacing(true)
            .renderer(() -> (IRenderer)(var0 ? ㅤࣳࣤ࣬.ㅤࣺ࣬ࣾ() : ㅤࣳࣤ࣬.ㅤࣦࣵࣥ()))
            .hasTESR(true)
            .tooltipBuilder(var0 ? GTMachineUtils.TANK_TOOLTIPS : GTMachineUtils.CHEST_TOOLTIPS)
            .tips(
                new Component[]{
                    Tips.lore(Component.translatable(var0 ? "gtocore.machine.wood_quantum_tank.tooltip" : "gtocore.machine.wood_quantum_chest.tooltip"))
                }
            )
            .tooltipBuilder((var1x, var2x) -> ㅤࣱࣱࣾ.ㅤࣦࣵࣥ(var1x, var2x, var0 ? 128000L : 65536L, var0))
            .register();
        if (var0) {
            QuantumTankMachine.TANK_CAPACITY.put(var2, 128000L);
        } else {
            QuantumChestMachine.CHEST_CAPACITY.put(var2, 65536L);
        }

        return var2;
    }

    static {
        if (GTCEu.isDataGen()) {
            GTORegistration.GTO
                .addDataGenerator(ProviderType.BLOCK_TAGS, var0 -> var0.addTag(BlockTags.MINEABLE_WITH_AXE).add(new Block[]{CHEST.get(), TANK.get()}));
        }
    }
}
