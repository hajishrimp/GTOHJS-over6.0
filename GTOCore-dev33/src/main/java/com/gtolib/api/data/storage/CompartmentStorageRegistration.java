package com.gtolib.api.data.storage;

import com.gregtechceu.gtceu.GTCEu;
import com.gregtechceu.gtceu.api.GTValues;
import com.gregtechceu.gtceu.api.block.SuperStorageBlock;
import com.gregtechceu.gtceu.api.blockentity.MetaMachineBlockEntity;
import com.gregtechceu.gtceu.api.machine.MachineDefinition;
import com.gregtechceu.gtceu.api.registry.registrate.MachineBuilder;
import com.gregtechceu.gtceu.api.tooltip.TipRole;
import com.gregtechceu.gtceu.api.tooltip.Tips;
import com.gregtechceu.gtceu.common.data.GTCreativeModeTabs;
import com.gregtechceu.gtceu.common.data.GTMachines;
import com.gregtechceu.gtceu.common.data.machines.GTMachineUtils;
import com.gregtechceu.gtceu.common.machine.storage.QuantumChestMachine;
import com.gregtechceu.gtceu.common.machine.storage.QuantumTankMachine;
import com.gto.registrate.providers.ProviderType;
import com.gtolib.ㅤ࣮ࣨࣽ;
import com.gtolib.ㅤ࣪ࣥࣤ;
import com.gtolib.ㅤࣱࣱࣾ;
import com.gtolib.ㅤࣲ࣯࣫;
import com.gtolib.api.machine.BasicMachineDefinition;
import com.gtolib.api.machine.storage.CompartmentStorageMachine;
import com.gtolib.api.registries.GTOMachineBuilder;
import com.gtolib.api.registries.GTORegistration;
import java.util.Locale;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;

public final class CompartmentStorageRegistration {
    public static final MachineDefinition[] NORMAL_CHESTS = ㅤࣦࣵࣥ(false);
    public static final MachineDefinition[] NORMAL_TANKS = ㅤࣦࣵࣥ(true);
    public static final MachineDefinition[][] CHESTS = new MachineDefinition[2][GTValues.TIER_COUNT];
    public static final MachineDefinition[][] TANKS = new MachineDefinition[2][GTValues.TIER_COUNT];
    public static final MachineDefinition WOODEN_CHEST_1X2 = ㅤࣦࣵࣥ(0, 2, false, true);
    public static final MachineDefinition WOODEN_TANK_1X2 = ㅤࣦࣵࣥ(0, 2, true, true);
    public static final MachineDefinition WOODEN_CHEST_2X2 = ㅤࣦࣵࣥ(0, 4, false, true);
    public static final MachineDefinition WOODEN_TANK_2X2 = ㅤࣦࣵࣥ(0, 4, true, true);

    private CompartmentStorageRegistration() {
    }

    public static void ㅤࣦࣵࣥ() {
    }

    private static MachineDefinition[] ㅤࣦࣵࣥ(boolean var0) {
        MachineDefinition[] var1 = var0 ? GTMachines.SUPER_TANK : GTMachines.SUPER_CHEST;
        MachineDefinition[] var4 = var0 ? GTMachines.QUANTUM_TANK : GTMachines.QUANTUM_CHEST;
        MachineDefinition[] var2 = new MachineDefinition[GTValues.TIER_COUNT];

        for (int var3 = 0; var3 < var2.length; var3++) {
            var2[var3] = var1[var3] == null ? var4[var3] : var1[var3];
        }

        return var2;
    }

    public static long ㅤࣦࣵࣥ(int var0, boolean var1, boolean var2) {
        return var1
            ? QuantumTankMachine.TANK_CAPACITY.getLong(var2 ? WoodenSuperStorageRegistration.TANK : NORMAL_TANKS[var0])
            : QuantumChestMachine.CHEST_CAPACITY.getLong(var2 ? WoodenSuperStorageRegistration.CHEST : NORMAL_CHESTS[var0]);
    }

    private static MachineDefinition ㅤࣦࣵࣥ(int var0, int var1, boolean var2, boolean var3) {
        String var4 = var1 == 2 ? "1x2" : "2x2";
        String var5 = var3 ? "oak" : GTValues.VN[var0].toLowerCase(Locale.ROOT);
        String var6 = var0 >= 5 ? (var2 ? "\u91cf\u5b50\u7f38" : "\u91cf\u5b50\u7bb1") : (var2 ? "\u8d85\u7ea7\u7f38" : "\u8d85\u7ea7\u7bb1");
        String var7 = var0 >= 5 ? (var2 ? "Quantum Tank" : "Quantum Chest") : (var2 ? "Super Tank" : "Super Chest");
        var5 = var5 + (var2 ? "_super_tank_" : "_super_chest_") + var4;
        String var8 = !var3 ? (var0 == 0 ? "\u9752\u6625\u7248" : " %s ".formatted(GTValues.LVT[var0])) : "";
        String var9 = !var3 ? (var0 == 0 ? " Lite " : " %s ".formatted(GTValues.LVT[var0])) : "";
        var8 = (var3 ? "\u6728\u8d28" : "") + var6 + var8;
        var9 = (var3 ? "Wooden " : "") + var7 + var9;
        long var11 = ㅤࣦࣵࣥ(var0, var2, var3);
        MutableComponent var10 = !var3
            ? Component.translatable(var2 ? "gtceu.machine.quantum_tank.tooltip" : "gtceu.machine.quantum_chest.tooltip")
            : Component.translatable(var2 ? "gtocore.machine.wood_quantum_tank.tooltip" : "gtocore.machine.wood_quantum_chest.tooltip");
        MachineBuilder var13 = new GTOMachineBuilder(
                GTORegistration.GTM,
                var5,
                BasicMachineDefinition::createDefinition,
                var5x -> new CompartmentStorageMachine(var5x, var0, var11, var1, var2),
                SuperStorageBlock::new,
                var2 ? (var3x, var4x) -> new ㅤࣲ࣯࣫(var3x, var4x, var11, var1) : (var3x, var4x) -> new ㅤ࣮ࣨࣽ(var3x, var4x, var11, var1),
                MetaMachineBlockEntity::createBlockEntity
            )
            .tier(var0)
            .ㅤࣦࣵࣥ(var9.trim() + " (" + var4 + ")")
            .ㅤ࣮࣭ࣺ(var8.trim() + "\uff08" + var4 + "\uff09")
            .ㅤࣦࣵࣥ(TipRole.FEATURE, "\u6709\u4e1d\u5206\u88c2\u7684" + var6, "A " + var7 + " that divides its contents into compartments")
            .ㅤࣦࣵࣥ(
                TipRole.CONTROL,
                "GUI\u4e2d\u8bbe\u7f6e\u7684\u5bb9\u91cf\u4e3a\u6240\u6709\u5206\u9694\u95f4\u7684\u603b\u5bb9\u91cf",
                "The capacity set in the GUI is the total capacity of all compartments"
            )
            .blockProp(Properties::dynamicShape)
            .itemBuilder(var0x -> var0x.tab(GTCreativeModeTabs.MACHINE.getKey()))
            .allRotation()
            .allowExtendedFacing(true)
            .renderer(() -> new ㅤ࣪ࣥࣤ(var0, var1, var2, var3, var11))
            .hasTESR(true)
            .tooltipBuilder(var2 ? GTMachineUtils.TANK_TOOLTIPS : GTMachineUtils.CHEST_TOOLTIPS)
            .tips(new Component[]{Tips.lore(var10)})
            .tooltipBuilder((var3x, var4x) -> ㅤࣱࣱࣾ.ㅤࣦࣵࣥ(var3x, var4x, var11, var2));
        if (var3) {
            var13.blockProp(var0x -> var0x.sound(SoundType.WOOD).strength(2.5F));
        }

        return var13.register();
    }

    static {
        for (int var0 = 0; var0 < 2; var0++) {
            int var1 = var0 == 0 ? 2 : 4;

            for (int var2 = 0; var2 < GTValues.TIER_COUNT; var2++) {
                if (NORMAL_CHESTS[var2] != null) {
                    CHESTS[var0][var2] = ㅤࣦࣵࣥ(var2, var1, false, false);
                }

                if (NORMAL_TANKS[var2] != null) {
                    TANKS[var0][var2] = ㅤࣦࣵࣥ(var2, var1, true, false);
                }
            }
        }

        if (GTCEu.isDataGen()) {
            GTORegistration.GTO
                .addDataGenerator(
                    ProviderType.BLOCK_TAGS,
                    var0x -> var0x.addTag(BlockTags.MINEABLE_WITH_AXE)
                        .add(new Block[]{WOODEN_CHEST_1X2.get(), WOODEN_TANK_1X2.get(), WOODEN_CHEST_2X2.get(), WOODEN_TANK_2X2.get()})
                );
        }
    }
}
