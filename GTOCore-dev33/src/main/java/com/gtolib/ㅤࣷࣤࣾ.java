package com.gtolib;

import com.gregtechceu.gtceu.api.blockentity.MetaMachineBlockEntity;
import com.gregtechceu.gtceu.api.machine.MachineDefinition;
import com.gregtechceu.gtceu.api.machine.MetaMachine;
import com.gregtechceu.gtceu.api.machine.TieredMachine;
import com.gregtechceu.gtceu.api.transfer.key.IKeyHandler;
import com.gregtechceu.gtceu.common.machine.storage.QuantumChestMachine;
import com.gregtechceu.gtceu.common.machine.storage.QuantumTankMachine;
import com.gtolib.api.annotation.DataGeneratorScanned;
import com.gtolib.api.annotation.language.RegisterLanguage;
import com.gtolib.api.capability.ISuperStorage;
import com.gtolib.api.data.storage.CompartmentStorageRegistration;
import com.gtolib.api.data.storage.WoodenSuperStorageRegistration;
import com.gtolib.api.item.IMachineUpgraderBehavior;
import com.gtolib.api.machine.storage.CompartmentStorageMachine;
import com.gtolib.api.wireless.energy.GridBinding;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;

@DataGeneratorScanned
public final class ㅤࣷࣤࣾ implements IMachineUpgraderBehavior {
    @RegisterLanguage(
        cn = "\u53f3\u952e\u5176\u4ed6\u7b49\u7ea7\u7684\u8d85\u7ea7\u7bb1/\u7f38\uff0c\u66ff\u6362\u4e3a\u672c\u7b49\u7ea7\u5e76\u4fdd\u7559\u4fdd\u7559\u5185\u5bb9\u7269\u3001\u914d\u7f6e\u4e0e\u63a7\u5236\u5668\u8fde\u63a5",
        en = "Right-click on a super chest/tank of a different tier to replace it with this tier, keeping contents, settings and controller links"
    )
    public static final Component ㅤࣦࣵࣥ = Component.translatable("gtocore.super_storage.replacer.help");
    @RegisterLanguage(cn = "\u5185\u5bb9\u8d85\u51fa\u76ee\u6807\u5bb9\u91cf\u65f6\u65e0\u6cd5\u66ff\u6362", en = "Contents must fit the target capacity")
    public static final Component ㅤࣺ࣬ࣾ = Component.translatable("gtocore.super_storage.replacer.contents");
    @RegisterLanguage(
        cn = "\u5185\u5bb9\u7269\u8d85\u51fa\u76ee\u6807\u7b49\u7ea7\u7684\u5355\u683c\u5bb9\u91cf\uff0c\u65e0\u6cd5\u66ff\u6362",
        en = "Contents exceed the target tier's compartment capacity"
    )
    private static final Component ㅤ࣮࣭ࣺ = Component.translatable("gtocore.super_storage.replacer.too_full");
    @RegisterLanguage(
        cn = "\u53ea\u6709\u6240\u6709\u8005\u3001\u540c\u961f\u6210\u5458\u6216\u7ba1\u7406\u5458\u53ef\u4ee5\u66ff\u6362\u8d85\u7ea7\u7bb1/\u7f38",
        en = "Only the owner, teammates or operators may replace this storage"
    )
    private static final Component ㅤࣦࣨࣻ = Component.translatable("gtocore.super_storage.replacer.denied");
    private final int ㅤ࣯ࣴ࣪;
    private final boolean ㅤࣱࣳࣥ;

    public ㅤࣷࣤࣾ(int var1, boolean var2) {
        this.ㅤ࣯ࣴ࣪ = var1;
        this.ㅤࣱࣳࣥ = var2;
    }

    public boolean sneakBypassUse(ItemStack var1, LevelReader var2, BlockPos var3, Player var4) {
        return true;
    }

    public InteractionResult onItemUseFirst(ItemStack var1, UseOnContext var2) {
        Player var3;
        if ((var3 = var2.getPlayer()) == null) {
            return InteractionResult.PASS;
        }

        Level var4;
        MetaMachine var15 = MetaMachine.getMachine(var4 = var2.getLevel(), var2.getClickedPos());
        MachineDefinition var5;
        if ((var5 = this.ㅤࣦࣵࣥ(var15)) == null) {
            return InteractionResult.PASS;
        }

        if (var4.isClientSide) {
            return InteractionResult.SUCCESS;
        }

        if (!GridBinding.ㅤࣦࣵࣥ(var3, var15.getOwnerUUID())) {
            var3.displayClientMessage(ㅤࣦࣨࣻ, true);
            return InteractionResult.FAIL;
        }

        ㅤࣴࣨ࣪ var6;
        IKeyHandler var7 = (var6 = ((ISuperStorage)var15).gtolib$getStorageLink()).ㅤࣱࣳࣥ();
        long var9 = CompartmentStorageRegistration.ㅤࣦࣵࣥ(this.ㅤ࣯ࣴ࣪, this.ㅤࣱࣳࣥ, false);

        for (int var8 = 0; var8 < var7.size(); var8++) {
            if (var7.amountAt(var8) > var9 / var7.size() + (var8 < var9 % var7.size() ? 1 : 0)) {
                var3.displayClientMessage(ㅤ࣮࣭ࣺ, true);
                return InteractionResult.FAIL;
            }
        }

        BlockPos var20 = var15.getPos();
        BlockState var19 = this.copyBlockStateProperties(var15.getBlockState(), var5.defaultBlockState());
        MetaMachineBlockEntity var16 = (MetaMachineBlockEntity)var5.get().newBlockEntity(var20, var19);
        long var11 = ㅤࣺ࣬ࣾ(var15);
        long var13 = ㅤ࣮࣭ࣺ(var15);
        ㅤࣹࣥࣥ var18 = var6.ㅤࣦࣨࣻ();
        this.replaceBlockEntityWithNBTHook(var4, var20, var15.holder, var16, var19, null);
        MetaMachine var17;
        ㅤࣦࣵࣥ(var17 = var16.getMetaMachine(), var13 == var11 ? var9 : Math.min(var13, var9));
        ㅤࣴࣨ࣪ var21 = ((ISuperStorage)var17).gtolib$getStorageLink();
        if (var18 != null) {
            var21.ㅤࣦࣨࣻ();
        }

        var17.onChanged();
        var17.requestSync();
        var17.notifyNeighborsUpdate();
        var4.updateNeighborsAt(var20, var19.getBlock());
        Block.popResource(var4, var20, var15.getDefinition().asStack());
        if (!var3.isCreative()) {
            var1.shrink(1);
        }

        return InteractionResult.CONSUME;
    }

    private MachineDefinition ㅤࣦࣵࣥ(MetaMachine var1) {
        if (var1 instanceof TieredMachine var2) {
            MachineDefinition var3 = var1.getDefinition();
            MachineDefinition[] var4 = this.ㅤࣱࣳࣥ ? CompartmentStorageRegistration.NORMAL_TANKS : CompartmentStorageRegistration.NORMAL_CHESTS;
            MachineDefinition[][] var5 = this.ㅤࣱࣳࣥ ? CompartmentStorageRegistration.TANKS : CompartmentStorageRegistration.CHESTS;
            if (var3 == (this.ㅤࣱࣳࣥ ? WoodenSuperStorageRegistration.TANK : WoodenSuperStorageRegistration.CHEST)) {
                return var4[this.ㅤ࣯ࣴ࣪];
            }

            if (var3 == (this.ㅤࣱࣳࣥ ? CompartmentStorageRegistration.WOODEN_TANK_1X2 : CompartmentStorageRegistration.WOODEN_CHEST_1X2)) {
                return var5[0][this.ㅤ࣯ࣴ࣪];
            }

            if (var3 == (this.ㅤࣱࣳࣥ ? CompartmentStorageRegistration.WOODEN_TANK_2X2 : CompartmentStorageRegistration.WOODEN_CHEST_2X2)) {
                return var5[1][this.ㅤ࣯ࣴ࣪];
            }

            if (var2.getTier() == this.ㅤ࣯ࣴ࣪) {
                return null;
            }

            int var6 = var2.getTier();
            if (var3 == var4[var6]) {
                return var4[this.ㅤ࣯ࣴ࣪];
            }

            CompartmentStorageMachine var7;
            if (var1 instanceof CompartmentStorageMachine && (var7 = (CompartmentStorageMachine)var1).ㅤࣦࣨࣻ() == this.ㅤࣱࣳࣥ) {
                int var8 = var7.ㅤࣺ࣬ࣾ() == 2 ? 0 : 1;
                if (var1.getDefinition() == var5[var8][var6]) {
                    return var5[var8][this.ㅤ࣯ࣴ࣪];
                }
            }

            return null;
        } else {
            return null;
        }
    }

    private static long ㅤࣺ࣬ࣾ(MetaMachine var0) {
        if (var0 instanceof CompartmentStorageMachine) {
            CompartmentStorageMachine var2;
            return (var2 = (CompartmentStorageMachine)var0).getMax();
        } else {
            QuantumChestMachine var1;
            return var0 instanceof QuantumChestMachine ? (var1 = (QuantumChestMachine)var0).getMax() : ((QuantumTankMachine)var0).getMax();
        }
    }

    private static long ㅤ࣮࣭ࣺ(MetaMachine var0) {
        if (var0 instanceof CompartmentStorageMachine) {
            CompartmentStorageMachine var2;
            return (var2 = (CompartmentStorageMachine)var0).ㅤ࣮࣭ࣺ();
        } else {
            QuantumChestMachine var1;
            return var0 instanceof QuantumChestMachine ? (var1 = (QuantumChestMachine)var0).getMaxAmount() : ((QuantumTankMachine)var0).getMaxAmount();
        }
    }

    private static void ㅤࣦࣵࣥ(MetaMachine var0, long var1) {
        if (var0 instanceof CompartmentStorageMachine) {
            CompartmentStorageMachine var4;
            (var4 = (CompartmentStorageMachine)var0).ㅤࣦࣵࣥ(var1);
        } else if (var0 instanceof QuantumChestMachine) {
            QuantumChestMachine var3;
            (var3 = (QuantumChestMachine)var0).setMaxAmount(var1);
        } else {
            ((QuantumTankMachine)var0).setMaxAmount(var1);
        }
    }
}
