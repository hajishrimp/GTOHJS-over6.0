package com.gtolib.implant;

import com.gregtechceu.gtceu.api.blockentity.MetaMachineBlockEntity;
import com.gregtechceu.gtceu.api.blockentity.PipeBlockEntity;
import com.gregtechceu.gtceu.api.item.tool.GTToolType;
import com.gregtechceu.gtceu.api.item.tool.ToolHelper;
import com.gtolib.ㅤࣦ࣬ࣳ;
import com.mojang.datafixers.util.Pair;
import java.util.Collections;
import java.util.Set;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraftforge.common.ForgeHooks;

public final class ToolArm {
    public static final int RANGE = 8;

    private ToolArm() {
    }

    public static void ㅤࣦࣵࣥ(ServerPlayer var0, ㅤࣦ࣬ࣳ.ㅤ࣯ࣩࣥ var1, GTToolType var2) {
        BlockPos var3 = var1.pos();
        ServerLevel var4 = var0.serverLevel();
        if (var3 != null
            && var1.face() != null
            && var1.point() != null
            && var4.mayInteract(var0, var3)
            && Implants.ㅤࣦࣵࣥ(var0, Implants.TOOL, Implants.TOOL.use())) {
            BlockHitResult var5 = new BlockHitResult(var1.point(), var1.face(), var3, false);
            if (!ForgeHooks.onRightClickBlock(var0, InteractionHand.MAIN_HAND, var3, var5).isCanceled()) {
                UseOnContext var6 = new UseOnContext(var0, InteractionHand.MAIN_HAND, var5);
                Set var8 = Collections.singleton(var2);
                Pair var7;
                BlockEntity var9;
                if ((var9 = var4.getBlockEntity(var3)) instanceof MetaMachineBlockEntity) {
                    MetaMachineBlockEntity var10;
                    var7 = (var10 = (MetaMachineBlockEntity)var9).getMetaMachine().onToolClick(var8, ItemStack.EMPTY, var6);
                } else {
                    if (!(var9 instanceof PipeBlockEntity)) {
                        return;
                    }

                    PipeBlockEntity var11;
                    var7 = (var11 = (PipeBlockEntity)var9).onToolClick(var8, ItemStack.EMPTY, var6);
                }

                if (((InteractionResult)var7.getSecond()).consumesAction() && var7.getFirst() != null) {
                    Implants.ㅤࣺ࣬ࣾ(var0, Implants.TOOL, Implants.TOOL.use());
                    ToolHelper.playToolSound((GTToolType)var7.getFirst(), var0);
                }
            }
        }
    }
}
